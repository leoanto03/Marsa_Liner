package com.feedertech.finance.invoice.expresssync;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The Ocean side rules of the sync, on rows as the queries return them (no database access here).
 *
 * Posted (decision D1, there is no approval step for single invoices): the invoice is saved (status SI) and its header,
 * lines, container lines and general ledger agree to the last cent.
 */
final class ExpressSyncChecks {

	static final String APPROVED = "APPROVED";
	static final String APPROVED_WITHOUT_COPY = "APPROVED_WITHOUT_COPY";
	static final String APPROVAL_INCOMPLETE = "APPROVAL_INCOMPLETE";
	static final String PENDING = "PENDING";
	static final String REJECTED = "REJECTED";

	private ExpressSyncChecks() {
	}

	static List<String> postingProblems(Map<String, Object> header, List<Map<String, Object>> lines, List<Map<String, Object>> containers,
			List<Map<String, Object>> ledger) {
		List<String> problems = new ArrayList<String>();
		if (!"SI".equals(text(header.get("status")))) {
			problems.add("The invoice is not a saved single invoice (status " + text(header.get("status")) + ").");
			return problems;
		}
		if (lines.isEmpty() || containers.isEmpty()) {
			problems.add("The invoice has no " + (lines.isEmpty() ? "invoice lines" : "container detail lines") + ".");
			return problems;
		}
		BigDecimal total = decimal(header.get("total"));
		BigDecimal totalTc = decimal(header.get("amttotal"));
		if (total == null || totalTc == null) {
			problems.add("The invoice header has no total.");
			return problems;
		}
		check(problems, total, sum(lines, "amount_bc"), "The invoice lines (BC %s) do not add up to the invoice total (BC %s).");
		check(problems, totalTc, sum(lines, "amount_tc"), "The invoice lines (TC %s) do not add up to the invoice total (TC %s).");

		// container lines per income account must give the invoice lines of that account
		Map<String, BigDecimal[]> byAccount = new LinkedHashMap<String, BigDecimal[]>();
		Set<String> seen = new LinkedHashSet<String>();
		for (Map<String, Object> c : containers) {
			String id = text(c.get("seq"));
			String account = text(c.get("sur_no"));
			if (!seen.add(id)) {
				problems.add("Container line " + id + " is listed twice (check the surcharge and container type masters).");
			}
			if (account.isEmpty() || text(c.get("container_type")).isEmpty() || text(c.get("sur_id")).isEmpty()) {
				problems.add("Container line " + id + " has no charge account or container type.");
				continue;
			}
			if (decimal(c.get("amount_bc")) == null || decimal(c.get("amount_tc")) == null || decimal(c.get("qty")) == null) {
				problems.add("Container line " + id + " (" + text(c.get("sur_id")) + ") has no quantity or amount.");
				continue;
			}
			BigDecimal[] a = byAccount.get(account);
			if (a == null) {
				a = new BigDecimal[] { BigDecimal.ZERO, BigDecimal.ZERO };
				byAccount.put(account, a);
			}
			a[0] = a[0].add(decimal(c.get("amount_bc")));
			a[1] = a[1].add(decimal(c.get("amount_tc")));
		}
		for (Map.Entry<String, BigDecimal[]> e : byAccount.entrySet()) {
			BigDecimal bc = sum(rows(lines, "particulars", e.getKey()), "amount_bc");
			BigDecimal tc = sum(rows(lines, "particulars", e.getKey()), "amount_tc");
			if (bc.compareTo(e.getValue()[0]) != 0 || tc.compareTo(e.getValue()[1]) != 0) {
				problems.add("Account " + e.getKey() + ": the container lines (BC " + plain(e.getValue()[0]) + ", TC " + plain(e.getValue()[1])
						+ ") differ from the invoice lines (BC " + plain(bc) + ", TC " + plain(tc) + ").");
			}
		}
		for (Map<String, Object> line : lines) {
			if (!byAccount.containsKey(text(line.get("particulars"))) && (nonZero(line.get("amount_bc")) || nonZero(line.get("amount_tc")))) {
				problems.add("Invoice line " + text(line.get("sl_no")) + " (account " + text(line.get("particulars"))
						+ ") has an amount but no container detail (VAT or manual line): it is not supported yet.");
			}
		}
		problems.addAll(ledgerProblems(header, lines, ledger, total, totalTc));
		return problems;
	}

	private static List<String> ledgerProblems(Map<String, Object> header, List<Map<String, Object>> lines, List<Map<String, Object>> ledger,
			BigDecimal total, BigDecimal totalTc) {
		List<String> problems = new ArrayList<String>();
		if (ledger.isEmpty()) {
			problems.add("The invoice is not posted to the Ocean general ledger.");
			return problems;
		}
		if (ledger.size() != lines.size() + 1) {
			problems.add("The Ocean general ledger has " + ledger.size() + " rows for this invoice instead of " + (lines.size() + 1) + ".");
		}
		int debtors = 0;
		for (Map<String, Object> g : ledger) {
			if (isLine(g, "0") && text(g.get("sub_account_code")).equals(text(header.get("payer_acct"))) && same(g.get("debit"), total)
					&& same(g.get("local_debit"), totalTc) && !nonZero(g.get("credit"))) {
				debtors++;
			}
		}
		if (debtors != 1) {
			problems.add("The customer line of the Ocean general ledger does not match the invoice.");
		}
		for (Map<String, Object> line : lines) {
			int found = 0;
			for (Map<String, Object> g : ledger) {
				if (isLine(g, text(line.get("sl_no"))) && text(g.get("account_head")).equals(text(line.get("particulars")))
						&& same(g.get("credit"), zeroIfNull(decimal(line.get("amount_bc"))))
						&& same(g.get("local_credit"), zeroIfNull(decimal(line.get("amount_tc"))))) {
					found++;
				}
			}
			if (found != 1) {
				problems.add("Invoice line " + text(line.get("sl_no")) + " is not posted correctly in the Ocean general ledger.");
			}
		}
		if (sum(ledger, "debit").compareTo(sum(ledger, "credit")) != 0 || sum(ledger, "local_debit").compareTo(sum(ledger, "local_credit")) != 0) {
			problems.add("The Ocean general ledger of this invoice does not balance.");
		}
		return problems;
	}

	/** Ocean's Reverse button renames the invoice's BL numbers (adds 'A') and raises a credit note for the whole invoice. */
	static boolean reversedInOcean(List<Map<String, Object>> bls, List<Map<String, Object>> creditNotes) {
		if (creditNotes.isEmpty()) {
			return false;
		}
		for (Map<String, Object> b : bls) {
			String no = text(b.get("bl_no"));
			if (no.endsWith("A") && count(b.get("bl_exists")) == 0 && count(b.get("base_exists")) > 0) {
				return true;
			}
		}
		return false;
	}

	/** APPROVED only when approved in the pending table and posted to creditnote_hdr (decision D8). */
	static String approvalState(Map<String, Object> creditNote) {
		String status = text(creditNote.get("approve_status"));
		boolean posted = !text(creditNote.get("main_no")).isEmpty();
		if (status.isEmpty()) {
			return posted ? APPROVED_WITHOUT_COPY : PENDING;
		}
		if ("Y".equals(status)) {
			return posted ? APPROVED : APPROVAL_INCOMPLETE;
		}
		return "R".equals(status) ? REJECTED : PENDING;
	}

	/** Reasons an approved credit note cannot be sent as it is. */
	static List<String> creditNoteProblems(Map<String, Object> creditNote, List<Map<String, Object>> lines) {
		List<String> problems = new ArrayList<String>();
		String state = approvalState(creditNote);
		if (APPROVED_WITHOUT_COPY.equals(state)) {
			problems.add("The approved credit note has no pending copy to read its lines from.");
			return problems;
		}
		if (!APPROVED.equals(state)) {
			problems.add("The credit note is not approved in Ocean.");
			return problems;
		}
		// 24-Dec-2026: Ocean keeps N (with an invoice number) or Y (without one) in this column - every real credit note has one of the two, so the test is for Y
		// (it was "not empty", which refused every credit note, also those of a single invoice)
		if ("Y".equalsIgnoreCase(text(creditNote.get("without_inv_no")))) {
			problems.add("The credit note is marked as raised without an invoice number.");
		}
		if (lines.isEmpty()) {
			problems.add("The credit note has no lines.");
		}
		if (!same(creditNote.get("copy_bc"), zeroIfNull(decimal(creditNote.get("main_bc"))))
				|| !same(creditNote.get("copy_tc"), zeroIfNull(decimal(creditNote.get("main_tc"))))) {
			problems.add("The approved credit note lines differ from the lines that were sent for approval.");
		}
		return problems;
	}

	// ---- small helpers ---------------------------------------------------------------------------------------------

	static String text(Object value) {
		return value == null ? "" : value.toString().trim();
	}

	static BigDecimal decimal(Object value) {
		String s = text(value);
		if (s.isEmpty()) {
			return null;
		}
		try {
			return new BigDecimal(s);
		} catch (NumberFormatException e) {
			return null;
		}
	}

	private static BigDecimal zeroIfNull(BigDecimal value) {
		return value == null ? BigDecimal.ZERO : value;
	}

	private static boolean nonZero(Object value) {
		BigDecimal d = decimal(value);
		return d != null && d.signum() != 0;
	}

	private static boolean same(Object value, BigDecimal expected) {
		return zeroIfNull(decimal(value)).compareTo(expected) == 0;
	}

	private static boolean isLine(Map<String, Object> ledgerRow, String slNo) {
		BigDecimal a = decimal(ledgerRow.get("sl_no"));
		BigDecimal b = decimal(slNo);
		return a != null && b != null && a.compareTo(b) == 0;
	}

	private static int count(Object value) {
		BigDecimal d = decimal(value);
		return d == null ? 0 : d.intValue();
	}

	private static BigDecimal sum(List<Map<String, Object>> rows, String column) {
		BigDecimal total = BigDecimal.ZERO;
		for (Map<String, Object> row : rows) {
			total = total.add(zeroIfNull(decimal(row.get(column))));
		}
		return total;
	}

	private static List<Map<String, Object>> rows(List<Map<String, Object>> rows, String column, String value) {
		List<Map<String, Object>> out = new ArrayList<Map<String, Object>>();
		for (Map<String, Object> row : rows) {
			if (value.equals(text(row.get(column)))) {
				out.add(row);
			}
		}
		return out;
	}

	private static void check(List<String> problems, BigDecimal expected, BigDecimal actual, String message) {
		if (expected.compareTo(actual) != 0) {
			problems.add(String.format(message, plain(actual), plain(expected)));
		}
	}

	static String plain(BigDecimal value) {
		return value == null ? "" : value.stripTrailingZeros().toPlainString();
	}
}
