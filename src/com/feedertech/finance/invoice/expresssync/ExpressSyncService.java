package com.feedertech.finance.invoice.expresssync;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.util.CustomException;

/**
 * Sync of ONE Ocean single invoice and its approved credit notes to Marsa Express (Ocean to Express only): by hand from
 * the screens, or by itself right after a save (ExpressAutoSync). Both run the same checks.
 *
 * Eligible: the invoice was created by a member of the SOA agent group (express.sync.agentGroupId, default 1 =
 * "Marsa Express") and is posted in Ocean. Express posts each document in its own transaction: when a credit note
 * fails, the invoice and the other credit notes stay, and the failed one can be synced again later without
 * duplicating anything (Express keeps the status of every document).
 */
@Service
public class ExpressSyncService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ExpressSyncService.class);

	static final String INVOICE = "INV";
	static final String CREDIT_NOTE = "CN";

	static final String PENDING = "Pending";
	static final String SUCCESS = "Success";
	static final String FAILED = "Failed";
	static final String NOT_APPROVED = "Not approved";
	static final String REVERSED = "Reversed in Express";
	static final String MISSING = "Missing in Express";
	static final String UNKNOWN = "Unknown";

	@Autowired
	private ExpressSyncOceanDAO ocean;

	@Autowired
	private ExpressSyncExpressDAO express;

	/** soa_agent_group.group_id of the group whose invoices go to Express. */
	@Value("${express.sync.agentGroupId:1}")
	private int agentGroupId;

	private final ObjectMapper mapper = new ObjectMapper().enable(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS);

	/** What one load of the screen read, so a sync works on exactly what it showed the checks. */
	private static final class Snapshot {
		private final ExpressSyncViewBean view = new ExpressSyncViewBean();
		private Map<String, Object> header;
		private List<Map<String, Object>> bls;
		private List<Map<String, Object>> containers;
		private final Map<String, Map<String, Object>> creditNotes = new LinkedHashMap<String, Map<String, Object>>();
		private boolean invoiceSynced; // Express has a successful record for the invoice
		private String expressDatabase;
	}

	/** The button on the invoice view: only for single invoices created by the sync agent group. */
	public boolean showButton(String invoiceNo) throws CustomException {
		Map<String, Object> header = ocean.invoice(normalise(invoiceNo));
		return header != null && ocean.inAgentGroup(agentGroupId, ExpressSyncChecks.text(header.get("created_by")));
	}

	public ExpressSyncViewBean view(String invoiceNo) throws CustomException {
		return load(normalise(invoiceNo)).view;
	}

	/**
	 * Checks (checkOnly: Express validates and rolls back) or syncs the invoice, then each approved credit note that is
	 * not in Express yet. Returns the refreshed screen with one result per document.
	 */
	public ExpressSyncViewBean run(String invoiceNo, boolean checkOnly, String userId) throws CustomException {
		return run(invoiceNo, checkOnly, userId, checkOnly ? "CHECK" : "SYNC");
	}

	/** The automatic sync after a save: the same as the Sync button, logged with the action AUTO. */
	ExpressSyncViewBean runAutomatically(String invoiceNo, String userId) throws CustomException {
		return run(invoiceNo, false, userId, "AUTO");
	}

	private ExpressSyncViewBean run(String invoiceNo, boolean checkOnly, String userId, String action) throws CustomException {
		String no = normalise(invoiceNo);
		Timestamp started = new Timestamp(System.currentTimeMillis());
		Snapshot s = load(no);
		if (s.header == null) {
			return s.view;
		}
		String userName = ocean.employeeName(userId);
		String sourceDb = ocean.databaseName();
		List<ExpressSyncResultBean> results = new ArrayList<ExpressSyncResultBean>();
		if (!s.view.isExpressAvailable()) {
			results.add(new ExpressSyncResultBean(INVOICE, no, "ERROR", null, s.view.getExpressError()));
		} else {
			boolean[] expressDown = { false };
			boolean invoiceReady = syncInvoice(s, checkOnly, userId, userName, sourceDb, results, expressDown);
			syncCreditNotes(s, checkOnly, invoiceReady, userId, userName, sourceDb, results, expressDown);
		}
		for (ExpressSyncResultBean r : results) {
			ocean.log(no, action, r.getDocType(), r.getDocNo(), r.getStatus(), r.getExpressNo(), logText(r),
					userId, userName, sourceDb, s.expressDatabase, started);
		}
		ExpressSyncViewBean after;
		try {
			after = load(no).view;
		} catch (CustomException e) {
			LOGGER.error("Express sync of {}: the screen could not be refreshed", no, e);
			after = s.view;
		}
		after.setResults(results);
		return after;
	}

	// ---- loading the screen ----------------------------------------------------------------------------------------

	private Snapshot load(String invoiceNo) throws CustomException {
		Snapshot s = new Snapshot();
		ExpressSyncViewBean view = s.view;
		Map<String, Object> header = ocean.invoice(invoiceNo);
		if (header == null) {
			view.setMessage(invoiceNo.isEmpty() ? "Enter an invoice number." : invoiceNo + " is not a single invoice in Ocean.");
			return s;
		}
		s.header = header;
		List<Map<String, Object>> lines = ocean.invoiceLines(invoiceNo);
		s.containers = ocean.containerLines(invoiceNo);
		s.bls = ocean.blLines(invoiceNo);
		List<Map<String, Object>> ledger = ocean.ledger(invoiceNo);
		List<Map<String, Object>> creditNotes = ocean.creditNotes(invoiceNo);

		List<String> posting = ExpressSyncChecks.postingProblems(header, lines, s.containers, ledger);
		String createdBy = ExpressSyncChecks.text(header.get("created_by"));
		boolean inGroup = ocean.inAgentGroup(agentGroupId, createdBy);
		String groupName = ocean.agentGroupName(agentGroupId);
		boolean reversed = ExpressSyncChecks.reversedInOcean(s.bls, creditNotes);

		ExpressSyncDocumentBean invoice = document(INVOICE, header, "invoice_no", displayDate(header.get("invoice_dt")), "total", "amttotal",
				"currency");
		invoice.setApproved(posting.isEmpty());
		invoice.setApprovalStatus(posting.isEmpty() ? "Posted" : "Not posted");
		view.setInvoice(invoice);
		view.setCreatorInGroup(inGroup);
		view.setRequiredGroup(groupName);
		view.setAgentGroups(ocean.agentGroupsOf(createdBy));
		view.setPayerName(ExpressSyncChecks.text(header.get("payer_name")));
		view.setCustomerName(ExpressSyncChecks.text(header.get("mlo_name")));
		view.setExchangeRate(ExpressSyncChecks.text(header.get("exchange_rate")));
		view.setBlNo(ExpressSyncChecks.text(ExpressSyncPayloads.invoice(header, s.bls, s.containers).get("bl_no")));

		Map<String, Object> status = null;
		try {
			status = parse(express.status(invoiceNo));
			view.setExpressAvailable(true);
			s.expressDatabase = ExpressSyncChecks.text(status.get("database"));
		} catch (CustomException e) {
			view.setExpressError(e.getMessage());
		}
		Map<String, Map<String, Object>> synced = documentsOf(status);
		Map<String, Object> invoiceRecord = synced.get(INVOICE + ":" + invoice.getDocNo());
		applyExpressRecord(invoice, invoiceRecord, view.isExpressAvailable());
		s.invoiceSynced = isRecordedSuccess(invoiceRecord);

		for (Map<String, Object> row : creditNotes) {
			ExpressSyncDocumentBean cn = document(CREDIT_NOTE, row, "creditnote_no",
					displayDate(row.get("approved_date") != null ? row.get("approved_date") : row.get("created_on")), "bc_amount", "tc_amount",
					"creditnote_currency");
			String state = ExpressSyncChecks.approvalState(row);
			cn.setApproved(ExpressSyncChecks.APPROVED.equals(state));
			cn.setApprovalStatus(approvalText(state));
			Map<String, Object> record = synced.get(CREDIT_NOTE + ":" + cn.getDocNo());
			applyExpressRecord(cn, record, view.isExpressAvailable());
			if (record == null && !cn.isApproved()) {
				cn.setSyncStatus(NOT_APPROVED);
			}
			view.getCreditNotes().add(cn);
			s.creditNotes.put(cn.getDocNo(), row);
		}

		// why the invoice cannot be synced (only matters until it is in Express)
		if (!s.invoiceSynced) {
			if (!inGroup) {
				view.getBlockers().add("Created by " + createdBy + " " + ExpressSyncChecks.text(header.get("created_by_name"))
						+ ", who is not in the SOA agent group " + (groupName == null ? "number " + agentGroupId : "'" + groupName + "'") + ".");
			}
			view.getBlockers().addAll(posting);
			if (reversed) {
				view.getBlockers().add("The invoice was reversed in Ocean before it was synced (its BL numbers carry an 'A'), so it is not synced.");
			}
		} else {
			if (reversed) {
				view.getNotes().add("The invoice was reversed in Ocean after it was synced. Express is not changed until the reversal credit note "
						+ "is approved in Ocean and synced.");
			}
			String changed = changedAfterSync(invoice, invoiceRecord);
			if (changed != null) {
				view.getNotes().add(changed);
			}
		}
		if (status != null) {
			String vouchers = ExpressSyncChecks.text(status.get("booked_by_jv"));
			if (!vouchers.isEmpty()) {
				view.getNotes().add(s.invoiceSynced
						? "Express journal voucher(s) " + vouchers + " also name this invoice: check that it is not booked twice."
						: "Express journal voucher(s) " + vouchers + " already name this invoice: Express refuses it until they are reversed or allowed.");
			}
			Object setup = status.get("setup_pending");
			if (setup instanceof List) {
				for (Object item : (List<?>) setup) {
					view.getNotes().add("Express setup: " + item);
				}
			}
		}
		boolean waiting = !s.invoiceSynced;
		for (ExpressSyncDocumentBean cn : view.getCreditNotes()) {
			waiting = waiting || (cn.isApproved() && !SUCCESS.equals(cn.getSyncStatus()) && !REVERSED.equals(cn.getSyncStatus()));
		}
		boolean allowed = view.isExpressAvailable() && (s.invoiceSynced || view.getBlockers().isEmpty());
		view.setCanCheck(allowed && waiting);
		view.setCanSync(allowed && waiting);
		if (view.isExpressAvailable() && !waiting) {
			view.getNotes().add("Everything that is approved is already in Express.");
		}
		view.setSuccess(true);
		return s;
	}

	private static ExpressSyncDocumentBean document(String type, Map<String, Object> row, String noColumn, String date, String bcColumn,
			String tcColumn, String currencyColumn) {
		ExpressSyncDocumentBean d = new ExpressSyncDocumentBean();
		d.setDocType(type);
		d.setDocNo(ExpressSyncChecks.text(row.get(noColumn)));
		d.setDocDate(date);
		d.setCreatedBy(ExpressSyncChecks.text(row.get("created_by")));
		d.setCreatedByName(ExpressSyncChecks.text(row.get("created_by_name")));
		d.setCurrency(ExpressSyncChecks.text(row.get(currencyColumn)));
		d.setTotalBc(ExpressSyncChecks.text(row.get(bcColumn)));
		d.setTotalTc(ExpressSyncChecks.text(row.get(tcColumn)));
		return d;
	}

	private static void applyExpressRecord(ExpressSyncDocumentBean doc, Map<String, Object> record, boolean expressAvailable) {
		if (!expressAvailable) {
			doc.setSyncStatus(UNKNOWN);
			return;
		}
		if (record == null) {
			doc.setSyncStatus(PENDING);
			return;
		}
		doc.setExpressNo(ExpressSyncChecks.text(record.get("express_no")));
		BigDecimal attempts = ExpressSyncChecks.decimal(record.get("attempts"));
		doc.setAttempts(attempts == null ? 0 : attempts.intValue());
		doc.setLastAttemptAt(displayDateTime(record.get("last_attempt_at")));
		doc.setLastInitiatedBy(ExpressSyncChecks.text(record.get("initiated_by")));
		if (!isRecordedSuccess(record)) {
			doc.setSyncStatus(FAILED);
			doc.setReason(ExpressSyncChecks.text(record.get("failure_reason")));
			return;
		}
		String state = ExpressSyncChecks.text(record.get("express_state"));
		if ("MISSING".equals(state)) {
			doc.setSyncStatus(MISSING);
			doc.setReason("It was synced as " + doc.getExpressNo() + ", but that document is no longer in Express: Accounts must check it.");
		} else if ("REVERSED".equals(state)) {
			doc.setSyncStatus(REVERSED);
		} else {
			doc.setSyncStatus(SUCCESS);
		}
	}

	private static String changedAfterSync(ExpressSyncDocumentBean invoice, Map<String, Object> record) {
		BigDecimal bc = ExpressSyncChecks.decimal(record.get("express_total_bc"));
		BigDecimal tc = ExpressSyncChecks.decimal(record.get("express_total_tc"));
		BigDecimal oceanBc = ExpressSyncChecks.decimal(invoice.getTotalBc());
		BigDecimal oceanTc = ExpressSyncChecks.decimal(invoice.getTotalTc());
		if (bc == null || tc == null || oceanBc == null || oceanTc == null || bc.compareTo(oceanBc) == 0 && tc.compareTo(oceanTc) == 0) {
			return null;
		}
		return "The invoice was changed in Ocean after the sync: Express has BC " + ExpressSyncChecks.plain(bc) + " / TC " + ExpressSyncChecks.plain(tc)
				+ ", Ocean now has BC " + ExpressSyncChecks.plain(oceanBc) + " / TC " + ExpressSyncChecks.plain(oceanTc)
				+ ". Express is not changed automatically.";
	}

	@SuppressWarnings("unchecked")
	private static Map<String, Map<String, Object>> documentsOf(Map<String, Object> status) {
		Map<String, Map<String, Object>> out = new LinkedHashMap<String, Map<String, Object>>();
		if (status != null && status.get("documents") instanceof List) {
			for (Object o : (List<Object>) status.get("documents")) {
				Map<String, Object> d = (Map<String, Object>) o;
				out.put(d.get("doc_type") + ":" + d.get("ocean_no"), d);
			}
		}
		return out;
	}

	private static boolean isRecordedSuccess(Map<String, Object> record) {
		return record != null && "SUCCESS".equals(record.get("status"));
	}

	// ---- check and sync --------------------------------------------------------------------------------------------

	/** @return true when credit notes can be sent: the invoice is in Express (or was just saved there). */
	private boolean syncInvoice(Snapshot s, boolean checkOnly, String userId, String userName, String sourceDb,
			List<ExpressSyncResultBean> results, boolean[] expressDown) {
		ExpressSyncDocumentBean invoice = s.view.getInvoice();
		String no = invoice.getDocNo();
		if (s.invoiceSynced) {
			if (MISSING.equals(invoice.getSyncStatus())) {
				results.add(new ExpressSyncResultBean(INVOICE, no, "FAILED", invoice.getExpressNo(), invoice.getReason()));
				return false;
			}
			results.add(new ExpressSyncResultBean(INVOICE, no, "ALREADY_SYNCED", invoice.getExpressNo(), "Already in Express as " + invoice.getExpressNo()
					+ (REVERSED.equals(invoice.getSyncStatus()) ? " (reversed there since)." : ".")));
			return true;
		}
		if (!s.view.getBlockers().isEmpty()) {
			results.add(new ExpressSyncResultBean(INVOICE, no, "NOT_ELIGIBLE", null, join(s.view.getBlockers())));
			return false;
		}
		Map<String, Object> payload = ExpressSyncPayloads.invoice(s.header, s.bls, s.containers);
		ExpressSyncPayloads.addRequest(payload, userId, userName, sourceDb, checkOnly);
		ExpressSyncResultBean result = send(INVOICE, no, payload, expressDown);
		results.add(result);
		return "SUCCESS".equals(result.getStatus()) || "ALREADY_SYNCED".equals(result.getStatus());
	}

	private void syncCreditNotes(Snapshot s, boolean checkOnly, boolean invoiceReady, String userId, String userName, String sourceDb,
			List<ExpressSyncResultBean> results, boolean[] expressDown) {
		for (ExpressSyncDocumentBean cn : s.view.getCreditNotes()) {
			String no = cn.getDocNo();
			if (SUCCESS.equals(cn.getSyncStatus()) || REVERSED.equals(cn.getSyncStatus())) {
				results.add(new ExpressSyncResultBean(CREDIT_NOTE, no, "ALREADY_SYNCED", cn.getExpressNo(), "Already in Express as " + cn.getExpressNo() + "."));
				continue;
			}
			if (MISSING.equals(cn.getSyncStatus())) {
				results.add(new ExpressSyncResultBean(CREDIT_NOTE, no, "FAILED", cn.getExpressNo(), cn.getReason()));
				continue;
			}
			if (!cn.isApproved()) {
				results.add(new ExpressSyncResultBean(CREDIT_NOTE, no, "SKIPPED", null, "Not synced: " + cn.getApprovalStatus() + " in Ocean."));
				continue;
			}
			Map<String, Object> row = s.creditNotes.get(no);
			try {
				List<Map<String, Object>> lines = ocean.creditNoteLines(no);
				List<String> problems = ExpressSyncChecks.creditNoteProblems(row, lines);
				if (!problems.isEmpty()) {
					results.add(new ExpressSyncResultBean(CREDIT_NOTE, no, "FAILED", null, join(problems)));
					continue;
				}
				if (expressDown[0]) {
					results.add(new ExpressSyncResultBean(CREDIT_NOTE, no, "SKIPPED", null, "Not tried: Express could not be reached."));
					continue;
				}
				if (!invoiceReady) {
					results.add(new ExpressSyncResultBean(CREDIT_NOTE, no, "SKIPPED", null,
							checkOnly && !s.invoiceSynced && s.view.getBlockers().isEmpty()
									? "Checked after the invoice is synced (a credit note check needs the Express invoice)."
									: "Not synced: the invoice is not in Express."));
					continue;
				}
				Map<String, Object> payload = ExpressSyncPayloads.creditNote(s.view.getInvoice().getDocNo(), row, lines);
				ExpressSyncPayloads.addRequest(payload, userId, userName, sourceDb, checkOnly);
				results.add(send(CREDIT_NOTE, no, payload, expressDown));
			} catch (CustomException e) {
				results.add(new ExpressSyncResultBean(CREDIT_NOTE, no, "ERROR", null, e.getMessage()));
			}
		}
	}

	/** One document to Express: its own transaction there; the answer becomes the result line. */
	@SuppressWarnings("unchecked")
	private ExpressSyncResultBean send(String docType, String docNo, Map<String, Object> payload, boolean[] expressDown) {
		Map<String, Object> answer;
		try {
			String text = mapper.writeValueAsString(payload);
			answer = parse(INVOICE.equals(docType) ? express.syncInvoice(text) : express.syncCreditNote(text));
		} catch (CustomException e) {
			expressDown[0] = true;
			return new ExpressSyncResultBean(docType, docNo, "ERROR", null, e.getMessage());
		} catch (IOException e) {
			LOGGER.error("Express sync of {} {}: the document could not be written as JSON", docType, docNo, e);
			return new ExpressSyncResultBean(docType, docNo, "ERROR", null, "The document could not be prepared: " + e.getMessage());
		}
		String status = ExpressSyncChecks.text(answer.get("status"));
		String expressNo = answer.get("express_no") == null ? null : answer.get("express_no").toString();
		ExpressSyncResultBean result = new ExpressSyncResultBean(docType, docNo, status, expressNo, null);
		Map<String, Object> saved = answer;
		if ("SUCCESS".equals(status)) {
			result.setMessage("Saved in Express as " + expressNo + ".");
		} else if ("DRY_RUN".equals(status)) {
			result.setStatus("CHECKED");
			result.setMessage("Check passed. Nothing was saved.");
			saved = answer.get("preview") instanceof Map ? (Map<String, Object>) answer.get("preview") : answer;
		} else {
			Object text = answer.get("reason") != null ? answer.get("reason") : answer.get("message");
			result.setMessage(ExpressSyncChecks.text(text));
		}
		if (saved.get("warnings") instanceof List) {
			for (Object w : (List<Object>) saved.get("warnings")) {
				result.getWarnings().add(String.valueOf(w));
			}
		}
		if (saved.get("ledger") instanceof List) {
			result.setLedger((List<Map<String, Object>>) saved.get("ledger"));
		}
		return result;
	}

	private Map<String, Object> parse(String text) throws CustomException {
		try {
			return mapper.readValue(text, new TypeReference<LinkedHashMap<String, Object>>() {
			});
		} catch (IOException e) {
			LOGGER.error("Express sync: unreadable answer from Express", e);
			throw new CustomException("Express answered something that could not be read.");
		}
	}

	private static String approvalText(String state) {
		if (ExpressSyncChecks.APPROVED.equals(state)) {
			return "Approved";
		}
		if (ExpressSyncChecks.REJECTED.equals(state)) {
			return "Rejected";
		}
		if (ExpressSyncChecks.APPROVAL_INCOMPLETE.equals(state)) {
			return "Approval not completed";
		}
		if (ExpressSyncChecks.APPROVED_WITHOUT_COPY.equals(state)) {
			return "Approved (lines not found)";
		}
		return "Pending approval";
	}

	private static String logText(ExpressSyncResultBean r) {
		return r.getWarnings().isEmpty() ? r.getMessage() : r.getMessage() + "\n" + join(r.getWarnings());
	}

	private static String join(List<String> items) {
		StringBuilder out = new StringBuilder();
		for (String item : items) {
			out.append(out.length() == 0 ? "" : "\n").append(item);
		}
		return out.toString();
	}

	static String normalise(String invoiceNo) {
		return invoiceNo == null ? "" : invoiceNo.trim().toUpperCase();
	}

	/** yyyy-MM-dd -> dd/MM/yyyy (other text is left as it is). */
	private static String displayDate(Object value) {
		String s = ExpressSyncChecks.text(value);
		return s.matches("\\d{4}-\\d{2}-\\d{2}.*") ? s.substring(8, 10) + "/" + s.substring(5, 7) + "/" + s.substring(0, 4) : s;
	}

	/** 2026-11-26T10:08:07.904 -> 26/11/2026 10:08 */
	private static String displayDateTime(Object value) {
		String s = ExpressSyncChecks.text(value);
		return s.matches("\\d{4}-\\d{2}-\\d{2}[T ]\\d{2}:\\d{2}.*") ? displayDate(s.substring(0, 10)) + " " + s.substring(11, 16) : s;
	}
}
