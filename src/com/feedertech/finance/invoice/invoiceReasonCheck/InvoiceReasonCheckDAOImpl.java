package com.feedertech.finance.invoice.invoiceReasonCheck;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;

/**
 * Reason engine for the Invoice Reason Check screen.
 *
 * <p>{@link #findReason} loads the BL-side and quotation-side detail, then walks
 * an ordered cascade of structural checks distilled from
 * {@code PendingBLDaoImpl.getShowList}/{@code getMessage} and returns the first
 * failing reason (or "matched"). Departments map to the same routing the
 * Pending-BL report uses (PRICING / OPERATIONS / BILLING).</p>
 *
 * <p>Coverage note: the structural / port-pair / validity / payer / sector /
 * container-type / transhipment checks are reproduced in full. The surcharge
 * long-tail (50+ messages in getMessage) is represented here by the IMCO
 * surcharge check; add the remaining {@code AccountsConstants.SURCHARGE_CODE_*}
 * codes against {@link InvoiceReasonCheckQuery#CHK_SURCHARGE_PRESENT} the same
 * way as the business requires.</p>
 */
@Repository
public class InvoiceReasonCheckDAOImpl implements InvoiceReasonCheckDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<SelectivityBean> getBlList() throws CustomException {
		try {
			return toSelectivity(jdbcTemplate.queryForList(InvoiceReasonCheckQuery.GET_BL_LIST));
		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public List<SelectivityBean> getQuotationList(String blNo) throws CustomException {
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceReasonCheckQuery.GET_QUOTATION_LIST_BY_MLO, blNo);
			if (rows == null || rows.isEmpty()) {
				// Fall back to quotations sharing the BL's POL when the MLO match is empty.
				rows = jdbcTemplate.queryForList(InvoiceReasonCheckQuery.GET_QUOTATION_LIST_BY_PORT, blNo);
			}
			return toSelectivity(rows);
		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public InvoiceReasonCheckResultBean findReason(InvoiceReasonCheckBean bean) throws CustomException {
		InvoiceReasonCheckResultBean res = new InvoiceReasonCheckResultBean();
		String blNo = bean.getBlNo() == null ? "" : bean.getBlNo().trim();
		String quotNo = bean.getQuotationNo() == null ? "" : bean.getQuotationNo().trim();
		res.setBlNo(blNo);
		res.setQuotationNo(quotNo);

		if (blNo.isEmpty() || quotNo.isEmpty()) {
			res.setMatched(false);
			res.setReason("Please select both a BL and a Quotation.");
			return res;
		}

		try {
			/* ---------------------------------------------------- BL / loading side */
			List<Map<String, Object>> blRows = jdbcTemplate.queryForList(InvoiceReasonCheckQuery.GET_BL_DETAILS, blNo);
			if (blRows.isEmpty()) {
				res.setMatched(false);
				res.setReason("Bill of Lading " + blNo + " not found.");
				return res;
			}
			Map<String, Object> bl = blRows.get(0);
			res.setVessel(str(bl, "vessel"));
			res.setVoyage(str(bl, "voyage"));
			res.setSector(str(bl, "sector_name"));
			res.setPol(str(bl, "pol"));
			res.setPolIso(str(bl, "pol_iso"));
			res.setPod(str(bl, "pod"));
			res.setPodIso(str(bl, "pod_iso"));
			res.setFpod(str(bl, "fpod"));
			res.setFpodIso(str(bl, "fpod_iso"));
			res.setCustomer(nameWithCode(str(bl, "customer"), str(bl, "customer_code")));
			res.setSlot(str(bl, "slot"));
			res.setSubSlot(str(bl, "sub_slot"));
			res.setStack(str(bl, "stack"));
			res.setBillingTerms(str(bl, "billing_terms"));
			res.setSpecialTerms(str(bl, "special_terms"));
			res.setSailingDate(str(bl, "sailing_date"));

			String blPol = str(bl, "pol");
			String blFpod = str(bl, "fpod"); // already coalesced fpod -> pod
			String sailing = str(bl, "sailing_date");
			String blSector = str(bl, "sector");
			String blSectorName = str(bl, "sector_name");
			String special = str(bl, "special_terms");
			String billing = str(bl, "billing_terms");
			String imcoFlag = str(bl, "imco_flag");
			String transFlag = str(bl, "trans_flag");
			String podIso = str(bl, "pod_iso");

			// Invoice payer = the loading's invoice-to (CURRENT Marsa flow), NOT the quotation shipper.
			// Mirrors InvoiceGenerateDAOImpl.getShowList -> getInvoiceToPayer() and samplequery's
			// "b.invoice_to as SHIPPER_ID". This is the payer used for every payer-keyed check in the
			// cascade below (active / sub-slot map / exchange rate / finance email) and for display.
			String invoiceToPayer = valueAt(InvoiceReasonCheckQuery.GET_INVOICE_TO_PAYER, "invoice_to", blNo);
			Map<String, Object> payerInfo = invoiceToPayer.isEmpty() ? new HashMap<String, Object>()
					: single(InvoiceReasonCheckQuery.GET_PAYER_INFO, invoiceToPayer);
			String payerDisp = str(payerInfo, "name").isEmpty() ? invoiceToPayer : str(payerInfo, "name");
			res.setQuotePayer(nameWithCode(payerDisp, invoiceToPayer));

			/* ---------------------------------------------------- quotation side */
			List<Map<String, Object>> qhRows = jdbcTemplate.queryForList(InvoiceReasonCheckQuery.GET_QUOTE_HEADER, quotNo);
			if (qhRows.isEmpty()) {
				res.setMatched(false);
				res.setReason("Quotation " + quotNo + " not found.");
				return res;
			}
			Map<String, Object> qh = qhRows.get(0);
			res.setQuoteType(str(qh, "quote_type"));
			res.setQuoteContainerType(str(qh, "container_type"));
			String quoteContainerBilling = str(qh, "container_type_billing");

			List<Map<String, Object>> qpRows = jdbcTemplate.queryForList(
					InvoiceReasonCheckQuery.GET_QUOTE_PORTPAIR_FOR_BL, quotNo, blPol, blFpod);
			if (qpRows.isEmpty()) {
				qpRows = jdbcTemplate.queryForList(InvoiceReasonCheckQuery.GET_QUOTE_PORTPAIR_ANY, quotNo);
			}
			if (!qpRows.isEmpty()) {
				Map<String, Object> qp = qpRows.get(0);
				res.setQuotePol(str(qp, "quote_pol"));
				res.setQuotePolIso(str(qp, "quote_pol_iso"));
				res.setQuotePod(str(qp, "quote_pod"));
				res.setQuotePodIso(str(qp, "quote_pod_iso"));
				res.setQuotePot(str(qp, "quote_pot"));
				res.setQuotePotIso(str(qp, "quote_pot_iso"));
				res.setQuoteTerms(str(qp, "terms"));
				res.setValidFrom(str(qp, "valid_from"));
				res.setValidTill(str(qp, "valid_till"));
			}

			/* ---------------------------------------------------- reason cascade */

			List<String> reasons = new ArrayList<String>();
			List<String> depts = new ArrayList<String>();

			// 1. already invoiced
			if (countOf(InvoiceReasonCheckQuery.CHK_ALREADY_INVOICED, blNo) > 0) {
				addReason(reasons, depts, "BILLING", "BL " + blNo + " is already single-invoiced.");
			}

			// 2. active port-pair matching the BL's POL/POD (ISO)
			int activeMatch = countOf(InvoiceReasonCheckQuery.CHK_PORTPAIR_ACTIVE_MATCH, quotNo, blPol, blFpod);
			if (activeMatch == 0) {
				int anyMatch = countOf(InvoiceReasonCheckQuery.CHK_PORTPAIR_ANY_MATCH, quotNo, blPol, blFpod);
				if (anyMatch == 0) {
					addReason(reasons, depts, "PRICING",
							"Quotation has no port pair matching the BL's POL/POD (ISO " + str(bl, "pol_iso")
									+ " / " + str(bl, "fpod_iso") + ").");
				} else {
					addReason(reasons, depts, "PRICING",
							"Quotation port pair for the BL's POL/POD exists but is marked inactive.");
				}
			}

			// 3. validity window vs sailing date
			if (countOf(InvoiceReasonCheckQuery.CHK_VALIDITY, quotNo, blPol, blFpod, sailing) == 0) {
				addReason(reasons, depts, "PRICING",
						"Quotation is not valid for the BL sailing date " + sailing + " (valid "
								+ str0(res.getValidFrom()) + " - " + str0(res.getValidTill()) + ").");
			}

			// 4. payer = the loading's invoice-to (resolved above)
			String payer = invoiceToPayer;
			// payerDisp + payerInfo resolved above (single payer_master fetch)
			boolean hasPayer = !payer.isEmpty();
			if (!hasPayer) {
				addReason(reasons, depts, "OPERATIONS",
						"This BL has no Invoice-To payer set on the loading - set the Invoice To party before it can be invoiced.");
			}

			// 5. payer active (only when a payer exists)
			if (hasPayer && !"Y".equalsIgnoreCase(str(payerInfo, "payer_active"))) {
				addReason(reasons, depts, "PRICING", "Invoice-To payer (" + payerDisp + ") is inactive.");
			}

			// 6. sector match (skipped for QT/sector-rate quotations, mirroring getMessage)
			String quoteSector = valueAt(InvoiceReasonCheckQuery.GET_QUOTE_SECTOR_AT_PORTS, "sector", quotNo, blPol, blFpod);
			if (!quotNo.contains("QT") && !blSector.isEmpty() && !quoteSector.isEmpty()
					&& !blSector.equalsIgnoreCase(quoteSector)) {
				addReason(reasons, depts, "PRICING",
						"FLS sector (" + blSectorName + ") and Quotation sector (" + sectorName(quoteSector) + ") do not match.");
			}

			// 7. authoritative BL <-> quotation link (VW_BL_QT_DTLS_iso); subslot map only for transhipment
			boolean transhipment = transFlag.equalsIgnoreCase("Yes") || transFlag.equalsIgnoreCase("T") || transFlag.equals("1");
			if (countOf(InvoiceReasonCheckQuery.CHK_PRIMARY_MATCH, blNo, quotNo) == 0) {
				if (hasPayer && transhipment && countOf(InvoiceReasonCheckQuery.CHK_SUBSLOT_PAYER_MAP, blNo, payer) == 0) {
					addReason(reasons, depts, "OPERATIONS",
							"Invoice-To payer (" + payerDisp + ") is not mapped to the BL's sub-slot.");
				} else {
					addReason(reasons, depts, "PRICING",
							"BL and Quotation are not linked for invoicing - verify the payer / sector / sub-slot setup for this loading.");
				}
			}

			// 7b. No exchange rate defined for the sailing date (needs payer)
			if (hasPayer && computeExRate(payer, str(payerInfo, "payment_country"), str(payerInfo, "payer_curr_code"), sailing, blSector).isEmpty()) {
				addReason(reasons, depts, "BILLING", "No Exchange Rate defined for this Sailing Date. ");
			}

			// 7c. Payer has no finance email on file (needs payer)
			if (hasPayer && str(payerInfo, "payer_finance_email").isEmpty()) {
				addReason(reasons, depts, "PRICING",
						"Payer " + payerDisp + " not having email ids to send mail, Please update the same. ");
			}

			// 8. quotation-type / loading-type matrix (first applicable type message)
			String typeReason = block1Reason(bl, res, quoteContainerBilling, qh);
			if (typeReason != null) {
				addReason(reasons, depts, "PRICING", typeReason);
			}

			// 8b. WO-number not available (operations) for specific customers
			String woReason = woReason(bl, quoteSector);
			if (woReason != null) {
				addReason(reasons, depts, "OPERATIONS", woReason);
			}

			// 9. shipment-routing reasons (CYFO / Direct / Transhipment quotation, POT mismatch)
			String routing = routingReason(bl, res, quotNo);
			if (routing != null) {
				addReason(reasons, depts, "PRICING", routing);
			}

			// 10. own-slot (BA1000) slot variance + surcharge / rate checks
			if ("BA1000".equalsIgnoreCase(str(bl, "slot"))) {
				String slotVar = slotVarianceReason(bl);
				if (slotVar != null) {
					addReason(reasons, depts, "OPERATIONS", slotVar);
				}
				String surcharge = surchargeReason(bl, blNo, quotNo, blPol, blFpod);
				if (surcharge != null) {
					addReason(reasons, depts, "PRICING", surcharge);
				}
			}

			// 13. proforma invoice generated but receipt not allocated
			String proforma = proformaReason(blNo);
			if (proforma != null) {
				addReason(reasons, depts, "CREDIT CONTROL", proforma);
			}

			// consolidate: report EVERY applicable reason (no early-out after the first)
			if (reasons.isEmpty()) {
				return done(res, true, "BILLING",
						"This quotation matches the BL on all checked conditions and appears eligible for invoicing. "
								+ "If it is still not invoiced, the remaining cause is a surcharge or rate definition "
								+ "(for example a required surcharge missing from the quotation) that this screen does not "
								+ "yet check in full - please verify the quotation's surcharges and rates.");
			}
			return done(res, false, joinDistinct(depts), buildConsolidatedReason(reasons));
		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	/* ============================================================ helpers */

	/** Append a (department, message) reason to the running accumulators (consolidation, not early-out). */
	private void addReason(List<String> reasons, List<String> depts, String dept, String msg) {
		reasons.add(msg == null ? "" : msg.trim());
		depts.add(dept);
	}

	/** Number and line-break join every collected reason so all of them are shown. */
	private String buildConsolidatedReason(List<String> reasons) {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < reasons.size(); i++) {
			if (i > 0) {
				sb.append("\n");
			}
			sb.append(i + 1).append(") ").append(reasons.get(i));
		}
		return sb.toString();
	}

	/** Distinct departments in first-seen order, comma-joined. */
	private String joinDistinct(List<String> depts) {
		java.util.LinkedHashSet<String> set = new java.util.LinkedHashSet<String>();
		for (String d : depts) {
			if (d != null && !d.isEmpty()) {
				set.add(d);
			}
		}
		StringBuilder sb = new StringBuilder();
		for (String d : set) {
			if (sb.length() > 0) {
				sb.append(", ");
			}
			sb.append(d);
		}
		return sb.toString();
	}

	private InvoiceReasonCheckResultBean done(InvoiceReasonCheckResultBean res, boolean matched, String dept, String reason) {
		res.setMatched(matched);
		res.setDepartment(dept);
		res.setReason(reason);
		return res;
	}

	private List<SelectivityBean> toSelectivity(List<Map<String, Object>> rows) {
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();
		for (Map<String, Object> row : rows) {
			SelectivityBean sb = new SelectivityBean();
			sb.setId(str(row, "id"));
			sb.setText(str(row, "text"));
			list.add(sb);
		}
		return list;
	}

	private int countOf(String sql, Object... args) {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, args);
		if (!rows.isEmpty() && rows.get(0).get("cnt") != null) {
			return ((Number) rows.get(0).get("cnt")).intValue();
		}
		return 0;
	}

	private String valueAt(String sql, String column, Object... args) {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, args);
		if (!rows.isEmpty()) {
			return str(rows.get(0), column);
		}
		return "";
	}

	private String str(Map<String, Object> row, String key) {
		Object o = row.get(key);
		return o == null ? "" : o.toString().trim();
	}

	private String str0(String s) {
		return s == null ? "" : s;
	}

	/** "Name (CODE)" for display; falls back to just one when the other is blank or equal. */
	private String nameWithCode(String name, String code) {
		String n = str0(name).trim();
		String c = str0(code).trim();
		if (n.isEmpty()) {
			return c;
		}
		if (c.isEmpty() || n.equalsIgnoreCase(c)) {
			return n;
		}
		return n + " (" + c + ")";
	}

	/** Friendly payer name for a payer code (falls back to the code). */
	private String payerName(String code) {
		if (code == null || code.isEmpty()) {
			return "";
		}
		String name = valueAt(InvoiceReasonCheckQuery.GET_PAYER_NAME, "name", code);
		return name.isEmpty() ? code : name;
	}

	/** Friendly sector name for a sector code (falls back to the code). */
	private String sectorName(String code) {
		if (code == null || code.isEmpty()) {
			return "";
		}
		String name = valueAt(InvoiceReasonCheckQuery.GET_SECTOR_NAME, "name", code);
		return name.isEmpty() ? code : name;
	}

	private Map<String, Object> single(String sql, Object... args) {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, args);
		return rows.isEmpty() ? new HashMap<String, Object>() : rows.get(0);
	}

	private int intOf(Map<String, Object> row, String key) {
		Object o = row.get(key);
		if (o == null) {
			return 0;
		}
		if (o instanceof Number) {
			return ((Number) o).intValue();
		}
		try {
			return (int) Double.parseDouble(o.toString().trim());
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	private double dbl(Map<String, Object> row, String key) {
		Object o = row.get(key);
		if (o == null) {
			return 0d;
		}
		if (o instanceof Number) {
			return ((Number) o).doubleValue();
		}
		try {
			return Double.parseDouble(o.toString().trim());
		} catch (NumberFormatException e) {
			return 0d;
		}
	}

	private Map<String, Object> quoteRate(String quotNo, String pol, String pod, String surcharge) {
		return single(InvoiceReasonCheckQuery.GET_QUOTE_RATE, quotNo, pol, pod, surcharge, quotNo, pol, pod, surcharge);
	}

	private double lumpsumRate(String quotNo, String pol, String pod, int teus) {
		return dbl(single(InvoiceReasonCheckQuery.GET_LUMPSUM_RATE, teus, teus, teus, quotNo, pol, pod), "rate");
	}

	/**
	 * Sailing-date exchange rate for the payer, mirroring getShowList's computation
	 * (Lanka C0007 branch, the hard-coded payer overrides, USD = 1). Empty result =
	 * no rate defined = the "No Exchange Rate" reason.
	 */
	private String computeExRate(String payer, String payCenter, String payCurrency, String sailingDate, String blSector) {
		if (payer == null || payer.isEmpty()) {
			return "";
		}
		// payCenter passed in (single payer_master fetch in findReason)
		// payCurrency passed in (single payer_master fetch in findReason)
		String currency = "";
		String exRate = "";
		if ("C0007".equals(payCenter) && !payCurrency.equalsIgnoreCase("USD")) {
			Map<String, Object> row = single(InvoiceReasonCheckQuery.GET_EXRATE_LANKA, sailingDate);
			if (!row.isEmpty()) {
				currency = str(row, "currency");
				exRate = str(row, "round");
			}
		} else {
			Map<String, Object> row = single(InvoiceReasonCheckQuery.GET_EXRATE, sailingDate, payer);
			if (!row.isEmpty()) {
				currency = str(row, "currency");
				String round = str(row, "round");
				if (payer.equals("P00275")) {
					exRate = "3.685";
				} else if (payer.equals("P00046") || payer.equals("P01753")) {
					exRate = "3.67";
				} else if (payer.equals("P00290")) {
					exRate = "3.68";
				} else if (payer.equals("P01695") && "WEX".equalsIgnoreCase(blSector)) {
					exRate = "4.00";
				} else {
					exRate = round;
				}
			}
		}
		if ("USD".equalsIgnoreCase(currency)) {
			exRate = "1";
		}
		return exRate;
	}

	/**
	 * WO-number-not-available reasons (Block 2 of getMessage) for HMM/HAP/GSLINE, NYK/ONE and
	 * ADM customers on own sub-slot (MARSALINER). Customer short name = get_company(mlo); service =
	 * quotation sector. WO is "missing" when null, blank, " ", contains "tba", or equals "1".
	 */
	private String woReason(Map<String, Object> bl, String quoteSector) {
		String shortMlo = str(bl, "customer");
		String subSlot = str(bl, "sub_slot");
		String pol = str(bl, "pol");
		String service = str0(quoteSector);
		Object woObj = bl.get("wo_no");
		boolean woNull = (woObj == null);
		String wo = woNull ? "" : woObj.toString().trim();
		boolean woBlank = !woNull
				&& (wo.isEmpty() || wo.equals(" ") || wo.toLowerCase().contains("tba") || wo.equals("1"));
		String jebel = "AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH";

		if ((shortMlo.equals("HAP") || shortMlo.equals("GSLINE") || shortMlo.equals("HMM")) && subSlot.equals("MARSALINER")) {
			if (woNull) {
				return "WO number Not Available for HMM/HAP/GSLINE customers. ";
			}
			if (woBlank) {
				return "WO number Not Available for HMM/HAP customers. ";
			}
		}
		boolean nykGate = (!pol.matches(jebel) && (service.equals("IGI") || service.equals("NDX") || service.equals("ASX") || service.equals("CCG SERVICE")))
				|| service.equals("IWCS")
				|| service.equals("IGI") || service.equals("NDX") || service.equals("ASX");
		if (shortMlo.equals("NYK") && subSlot.equals("MARSALINER") && nykGate && (woNull || woBlank)) {
			return "WO number Not Available for NYK/ONE customers. ";
		}
		if (service.equals("UAE-UMQ") && shortMlo.equals("ADM") && subSlot.equals("MARSALINER") && (woNull || woBlank)) {
			return "WO number Not Available for ADM customers. ";
		}
		return null;
	}

	private boolean shipInSet(String s) {
		return s.equals("FI/FO") || s.equals("FIFO") || s.equals("FI/CY") || s.equals("FICY")
				|| s.equals("CY/FO") || s.equals("CYFO") || s.equals("CY/CY") || s.equals("CYCY");
	}

	private boolean chinaGermany(String pol, String pod) {
		String cn = "CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA";
		String de = "DEHAM|NLRTM";
		return (pol.matches(cn) && pod.matches(de)) || (pod.matches(cn) && pol.matches(de));
	}

	private boolean aejeaGermany(String pol, String pod) {
		String ae = "AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH";
		String de = "DEHAM|NLRTM|SOBBO";
		return (pol.matches(ae) && pod.matches(de)) || (pod.matches(ae) && pol.matches(de));
	}

	private boolean krpusGermany(String pol, String pod) {
		return (pol.matches("KRPUS") && pod.matches("DEHAM|NLRTM")) || (pod.matches("KRPUS") && pol.matches("DEHAM|NLRTM"));
	}

	/**
	 * Shipment / routing reasons (Block 3 of getMessage): CYFO and CYFO-T/S quotation selection,
	 * transhipment vs direct quotation selection, and the FLS-POT vs Quote-POT validity message,
	 * with the production port/shipment allow-list exceptions. Returns the first reason or null.
	 * trans = (loading flag '1' and not vessel-skipping); quote type from quote-no char (O=direct,
	 * T=transhipment). BBO is omitted (dormant in production).
	 */
	private String routingReason(Map<String, Object> bl, InvoiceReasonCheckResultBean res, String quotNo) {
		String bookShip = str(bl, "ship");
		String quotShip = str0(res.getQuoteTerms());
		String special = str(bl, "special_terms");
		String su = special.toUpperCase();
		String bu = str(bl, "billing_terms").toUpperCase();
		String hub = str(bl, "company_code");
		String subslotRaw = str(bl, "subslot_raw");
		String customer = str(bl, "customer");
		String blSector = str(bl, "sector");
		String pol = str(bl, "pol");
		String pod = str(bl, "pod");
		String fpod = str(bl, "fpod");
		String flsPot = str0(res.getPodIso());
		String quotPot = str0(res.getQuotePotIso());
		boolean vesselSkip = su.equals("VESSEL SKIPPING") || bu.equals("VESSEL SKIPPING");
		boolean trans = "1".equals(str(bl, "trans_flag")) && !vesselSkip;
		String UMQSAR = "IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST";

		boolean qDirect = false;
		boolean qTrans = false;
		if (quotNo != null && quotNo.length() >= 3) {
			char c1 = Character.toUpperCase(quotNo.charAt(1));
			char c2 = Character.toUpperCase(quotNo.charAt(2));
			qDirect = (c1 == 'O' || c2 == 'O');
			qTrans = (c1 == 'T' || c2 == 'T');
		}

		// 3A. CY/FO book shipment
		if (bookShip.equals("CY/FO") || bookShip.equals("CYFO")) {
			boolean cyfoQuote = quotShip.equals("CY/FO") || quotShip.equals("CYFO");
			if (cyfoQuote && qTrans) {
				// ok - CYFO transhipment quote
			} else if (cyfoQuote && qDirect && hub.equals("C0003") && pod.equals(fpod)) {
				// ok
			} else if (blSector.equals("GALEX") || blSector.equals("CSC")) {
				// ok
			} else if (!special.equals("Direct") && !subslotRaw.equals("FPL") && !special.equals("Stack Usage")) {
				if (hub.equals("C0003")) {
					return "Please select CYFO Quotation for this BL no. ";
				} else if ((pol.equals("QAHMD") && bookShip.equals("CY/FO")) || (pod.equals("QAHMD") && bookShip.equals("FI/CY"))) {
					// ok
				} else if (blSector.equals("AGI") && bookShip.equals("FI/HK") && (pol.equals("QAHMD") || pod.equals("QAHMD"))) {
					// ok
				} else if (customer.equals("LNL")
						&& (bookShip.equals("CYFO") || bookShip.equals("CY/FO") || bookShip.equals("FICY") || bookShip.equals("FI/CY"))
						&& (pol.matches(UMQSAR) || pol.equals("ICT") || pod.equals("ICT") || UMQSAR.indexOf(pod) > -1)) {
					// ok
				} else if (chinaGermany(pol, pod) && shipInSet(bookShip)) {
					// ok
				} else if (aejeaGermany(pol, pod) && shipInSet(bookShip)) {
					// ok
				} else if (krpusGermany(pol, pod) && (bookShip.equals("CY/TK") || bookShip.equals("CYTK"))) {
					// ok
				} else {
					return "Please select CYFO T/S Quotation for this BL no. ";
				}
			}
		}

		// 3C. transhipment branch
		if (trans) {
			if (qDirect) {
				if (special.equals("Direct")
						|| ((customer.equals("CARA") || customer.equals("IACC") || subslotRaw.equals("FPL")) && special.equals("Stack Usage"))) {
					// ok
				} else if (blSector.matches("GALEX|CSC")) {
					// ok
				} else if ((pol.matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && bookShip.equals("CY/FO"))
						|| (pod.matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && bookShip.equals("FI/CY"))) {
					// ok
				} else if ((pol.matches("IDJKT") && (bookShip.equals("CY/FO") || bookShip.equals("CY/HK")))
						|| (pod.matches("IDJKT") && (bookShip.equals("FI/CY") || bookShip.equals("CY/HK")))) {
					// ok
				} else if ((pol.matches("VNSGN|VNITC") && bookShip.equals("CY/HK")) || (pod.matches("VNSGN|VNITC") && bookShip.equals("CY/HK"))) {
					// ok
				} else if ((pol.matches("MYPKG|MYPKL") || pod.matches(" MYPKG|MYPKL")) && bookShip.equals("FI/CY")) {
					// ok
				} else if (blSector.equals("AGI") && bookShip.equals("FI/HK") && (pol.equals("QAHMD") || pod.equals("QAHMD"))) {
					// ok
				} else if (customer.equals("LNL")
						&& (bookShip.equals("CYFO") || bookShip.equals("CY/FO") || bookShip.equals("FICY") || bookShip.equals("FI/CY"))
						&& (pol.matches(UMQSAR) || pol.equals("ICT") || pod.equals("ICT") || pod.matches(UMQSAR))) {
					// ok
				} else if (subslotRaw.equals("FPL")) {
					// ok
				} else if (chinaGermany(pol, pod) && shipInSet(bookShip)) {
					// ok
				} else if (aejeaGermany(pol, pod) && shipInSet(bookShip)) {
					// ok
				} else if (krpusGermany(pol, pod) && (bookShip.equals("CY/TK") || bookShip.equals("CYTK"))) {
					// ok
				} else if (hub.equals("C0003") && pod.equals(fpod)) {
					// ok
				} else {
					return "Please select Transhipment Quotation for this BL. ";
				}
			} else if (!flsPot.equals(quotPot)) {
				boolean potShipSet = quotShip.equals("CY/FO") || quotShip.equals("FI/CY") || quotShip.equals("HK/CY")
						|| quotShip.equals("CY/HK") || quotShip.equals("TK/FO") || quotShip.equals("CY/TK") || quotShip.equals("CY/CY");
				String qp = quotPot.isEmpty() ? "Empty" : quotPot;
				if (quotPot.isEmpty() && potShipSet) {
					if (!pod.equals(fpod)) {
						return "FLS Pot is " + flsPot + " and Quotation Pot is " + qp
								+ ". So please check the quotation whether it is valid or not. ";
					}
				} else {
					return "FLS Pot is " + flsPot + " and Quotation Pot is " + qp
							+ ". So please check the quotation whether it is valid or not. ";
				}
			}
		} else {
			// non-transhipment BL carrying a transhipment quote -> direct quotation required
			if (qTrans && !bu.equals("VESSEL SKIPPING") && !su.equals("VESSEL SKIPPING")
					&& !bookShip.equals("CY/FO") && !bookShip.equals("CYFO") && !subslotRaw.equals("IWS")
					&& !bookShip.equals("FICY") && !bookShip.equals("FI/CY")) {
				if (!customer.equals("CMA")) {
					return "Please select Direct Quotation for this BL. ";
				}
				boolean cmaBbo = (pol.equals("AEJE1") || pol.equals("AEJE2") || pol.equals("AEJE3") || pol.equals("AEKLF")) && pod.equals("SOBBO");
				if (!cmaBbo) {
					return "Please select Direct Quotation for this BL. ";
				}
			}
		}
		return null;
	}

	/**
	 * Slot variance (RED) — loaded-vs-allotted container reconciliation via the vw_loading_vs_slot
	 * functions, mirroring getSlotStatusFlag. Any nonzero per-type variance (or &gt;1 view row) =
	 * "SLOT VARIANCE". Weight variance is omitted (it only applies to slot-swap/dead-freight
	 * activities in production).
	 */
	private String slotVarianceReason(Map<String, Object> bl) {
		String loadingId = str(bl, "loading_id");
		String stack = str(bl, "stack");
		if (loadingId.isEmpty()) {
			return null;
		}
		List<Map<String, Object>> rows;
		if (countOf(InvoiceReasonCheckQuery.CHK_SLOT_BLCOUNT, loadingId) > 0) {
			rows = jdbcTemplate.queryForList(InvoiceReasonCheckQuery.VW_SLOT_BL, loadingId);
		} else if (!stack.isEmpty() && !stack.equals("-")) {
			rows = jdbcTemplate.queryForList(InvoiceReasonCheckQuery.VW_SLOT_STACK, loadingId, stack);
		} else {
			rows = jdbcTemplate.queryForList(InvoiceReasonCheckQuery.VW_SLOT, loadingId);
		}
		if (rows.isEmpty()) {
			return null;
		}
		if (rows.size() > 1) {
			return "SLOT VARIANCE. ";
		}
		Map<String, Object> r = rows.get(0);
		String[] cols = { "d20", "d40", "m20", "m40", "r20", "r40", "oog20", "oog40", "ri20", "ri40",
				"di20", "di40", "im51_20", "im51_40", "flexi_20", "flexi_40", "mi20", "mi40" };
		for (String c : cols) {
			if (intOf(r, c) - intOf(r, "s_" + c) != 0) {
				return "SLOT VARIANCE. ";
			}
		}
		return null;
	}

	/** "Proforma Invoice (X) Generated, Receipt not Allocated." when a proforma exists with no allocated receipt. */
	private String proformaReason(String blNo) {
		List<Map<String, Object>> bd = jdbcTemplate.queryForList(InvoiceReasonCheckQuery.CHK_PROFORMA_BOOKING, blNo);
		if (bd.isEmpty()) {
			return null;
		}
		String bookDtlId = str(bd.get(0), "bl_no");
		if (bookDtlId.isEmpty()) {
			return null;
		}
		if (countOf(InvoiceReasonCheckQuery.CHK_PROFORMA_RECEIPT, bookDtlId) == 0) {
			String pno = valueAt(InvoiceReasonCheckQuery.GET_PROFORMA_INVOICE_NO, "invoice_no", bookDtlId);
			return "Proforma Invoice (" + pno + ") Generated, Receipt not Allocated.";
		}
		return null;
	}

	private boolean rx(String s, String regex) {
		return s != null && s.matches(regex);
	}

	/** Quote missing a rate for any loaded MT (m20/40/45) or laden (d20/40/45) size, for a surcharge code. */
	private boolean mdRateMissing(String q, String pol, String pod, String code,
			int m20, int m40, int m45, int d20, int d40, int d45) {
		Map<String, Object> r = quoteRate(q, pol, pod, code);
		return (m20 > 0 && dbl(r, "m20") <= 0) || (m40 > 0 && dbl(r, "m40") <= 0) || (m45 > 0 && dbl(r, "m45") <= 0)
				|| (d20 > 0 && dbl(r, "d20") <= 0) || (d40 > 0 && dbl(r, "d40") <= 0) || (d45 > 0 && dbl(r, "d45") <= 0);
	}

	/** Quote missing a rate for any loaded MT (m20/40/45) size, for a surcharge code. */
	private boolean mtRateMissing(String q, String pol, String pod, String code, int m20, int m40, int m45) {
		if ((m20 + m40 + m45) <= 0) {
			return false;
		}
		Map<String, Object> r = quoteRate(q, pol, pod, code);
		return (m20 > 0 && dbl(r, "m20") <= 0) || (m40 > 0 && dbl(r, "m40") <= 0) || (m45 > 0 && dbl(r, "m45") <= 0);
	}

	/** Quote missing a flexi rate (read from D20/D40) for a surcharge code. */
	private boolean flexiMissing(String q, String pol, String pod, String code, int f20, int f40) {
		Map<String, Object> r = quoteRate(q, pol, pod, code);
		return (f20 > 0 && dbl(r, "d20") <= 0) || (f40 > 0 && dbl(r, "d40") <= 0);
	}

	/** True when the port is one of the Iraq / Umm Qasr ports that require an OOG-THC surcharge. */
	private boolean inThcPortSet(String port) {
		if (port == null) {
			return false;
		}
		String p = port.trim().toUpperCase();
		return p.equals("IQSP") || p.equals("IQSS") || p.equals("BMT") || p.equals("ICT") || p.equals("IQSG")
				|| p.equals("IQSK") || p.equals("UQR") || p.equals("IQUQC") || p.equals("IQBGT");
	}

	/**
	 * Forward / inverse type-pair helper: the forward message when the loading is the type but
	 * the quote is not, the inverse message when the quote is the type but the loading is not.
	 */
	private String pair(boolean loadingIs, boolean quoteIs, String forwardMsg, String inverseMsg) {
		if (loadingIs && !quoteIs) {
			return forwardMsg;
		}
		if (quoteIs && !loadingIs) {
			return inverseMsg;
		}
		return null;
	}

	private boolean isYes(String s) {
		if (s == null) {
			return false;
		}
		String v = s.trim();
		return v.equalsIgnoreCase("Y") || v.equalsIgnoreCase("true") || v.equals("1") || v.equalsIgnoreCase("t");
	}

	/**
	 * Block-1 quotation-type / loading-type reasons: a faithful port of
	 * PendingBLDaoImpl.getMessage's type-mismatch chain (exact wording, both directions, source
	 * order). Returns the first applicable reason or null. Compares loading special / billing_terms
	 * against quote container_type / container_type_billing / quotation_type.
	 */
	private String block1Reason(Map<String, Object> bl, InvoiceReasonCheckResultBean res,
			String quoteContainerBilling, Map<String, Object> qh) {
		String su = str(bl, "special_terms").toUpperCase();
		String bu = str(bl, "billing_terms").toUpperCase();
		String stku = str(bl, "stack").toUpperCase();
		String subslotRaw = str(bl, "subslot_raw");
		String company = str(bl, "company_code");
		String qu = str0(res.getQuoteContainerType()).toUpperCase();
		String qbu = str0(quoteContainerBilling).toUpperCase();
		String qtu = str0(res.getQuoteType()).toUpperCase();
		String quotPrmoc = str(qh, "is_prmoc");
		String quoteVoyage = str(qh, "quote_voyage");
		boolean tsJal = isYes(str(qh, "t_s_jal_act"));
		String blVoyage = str0(res.getVoyage());
		String r;

		// Provisional
		if (qtu.equals("PROVISIONAL")) {
			return "Can't select Provisional Quotation for invoicing. ";
		}
		// PRMOC
		boolean loadPrmoc = su.equals("PRMOC") || stku.equals("PRMOC");
		boolean quotePrmocY = quotPrmoc.equalsIgnoreCase("Y");
		if (loadPrmoc) {
			if (!quotePrmocY && !subslotRaw.equalsIgnoreCase("IWS")) {
				return "Please select PRMOC Quotation for this BL. ";
			}
		} else if (quotePrmocY) {
			return "PRMOC Quotation cannot be selected for this BL. ";
		}
		// MUNTAJAT (quote literal is the short "MUNTAJAT CARGO")
		boolean loadMunt = su.equals("MUNTAJAT CARGO / Q TERMINAL") || bu.equals("MUNTAJAT");
		boolean quoteMunt = qu.equals("MUNTAJAT CARGO");
		if (loadMunt && !quoteMunt) {
			return "Please select the Quotation with Type MUNTAJAT CARGO / Q TERMINAL. ";
		}
		if (quoteMunt && !(su.equals("MUNTAJAT CARGO / Q TERMINAL") || bu.equals("MUNTAJAT CARGO / Q TERMINAL"))) {
			return "MUNTAJAT CARGO / Q TERMINAL Quotation can be invoiced only for MUNTAJAT CARGO / Q TERMINAL Loadings. ";
		}
		// One-Off (voyage-mismatch variant; no inverse)
		if (su.equals("ONE-OFF RATE") || bu.equals("ONE-OFF RATE")) {
			if (qtu.equals("ONEOFF")) {
				if (!blVoyage.equalsIgnoreCase(quoteVoyage)) {
					String qv = quoteVoyage.isEmpty() ? "EMPTY" : quoteVoyage;
					return "FLS voyage : " + blVoyage + " and One-Off Quotation voyage: " + qv + ". ";
				}
			} else {
				return "Please select One-Off Quotation. ";
			}
		}
		// Breakbulk / Lumpsum type (forward only, Dubai-group companies)
		if (company.matches("C0001|C0028")) {
			if (su.equals("BREAKBULK") && !qu.equals("BREAKBULK")) {
				return "Please select the Quotation with Type BREAKBULK. ";
			}
			if (su.equals("LUMPSUM") && !qu.equals("LUMPSUM")) {
				return "Please select the Quotation with Type LUMPSUM. ";
			}
		}
		// Special rate (quote: qct or qctb)
		r = pair(su.equals("SPECIAL RATE") || bu.equals("SPECIAL RATE"), qu.equals("SPECIAL RATE") || qbu.equals("SPECIAL RATE"),
				"Please select the Quotation with Type SPECIAL RATE. ", "SPECIAL RATE Quotation can be invoiced only for SPECIAL RATE Loadings. ");
		if (r != null) { return r; }
		// T/S (quote: qct or qctb)
		r = pair(su.equals("T/S") || bu.equals("T/S"), qu.equals("T/S") || qbu.equals("T/S"),
				"Please select the Quotation with Type T/S!", "T/S Quotation can be invoiced only for T/S Loadings. ");
		if (r != null) { return r; }
		// CAR (quote literal CARQUOTE; inverse loading = special only)
		if ((su.equals("CAR") || bu.equals("CAR")) && !qu.equals("CARQUOTE")) {
			return "Please select the Quotation with Type CAR!";
		}
		if (qu.equals("CARQUOTE") && !su.equals("CAR")) {
			return "CAR Quotation can be invoiced only for CAR Loadings. ";
		}
		// T/S Reefer
		r = pair(su.equals("T/S REEFER"), qu.equals("T/S REEFER"),
				"Please select the Quotation with Type T/S REEFER. ", "T/S REEFER Quotation can be invoiced only for T/S REEFER Loadings. ");
		if (r != null) { return r; }
		// OOG Special
		r = pair(su.equals("OOG SPECIAL"), qu.equals("OOG SPECIAL"),
				"Please select the Quotation with Type OOG SPECIAL.", "OOG SPECIAL Quotation can be invoiced only for OOG SPECIAL Loadings. ");
		if (r != null) { return r; }
		// Gwadar
		r = pair(su.equals("GWADAR") || bu.equals("GWADAR"), qu.equals("GWADAR"),
				"Please select the Quotation with Type GWADAR.", "GWADAR Quotation can be invoiced only for GWADAR Loadings. ");
		if (r != null) { return r; }
		// JV TBL (quote uses container_type_billing)
		r = pair(su.equals("JV TBL") || bu.equals("JV TBL"), qbu.equals("JV TBL"),
				"Please select the Quotation with Type JV TBL.", "JV TBL Quotation can be invoiced only for JV TBL Loadings. ");
		if (r != null) { return r; }
		// Pallet wide
		r = pair(su.equals("PALLET WIDE"), qu.equals("PALLET WIDE"),
				"Please select the Quotation with Type PALLET WIDE.", "PALLET WIDE Quotation can be invoiced only for PALLET WIDE Loadings. ");
		if (r != null) { return r; }
		// Qatalum cargo
		r = pair(su.equals("QATALUM CARGO"), qu.equals("QATALUM CARGO"),
				"Please select the Quotation with Type QATALUM CARGO.", "QATALUM CARGO Quotation can be invoiced only for QATALUM CARGO Loadings. ");
		if (r != null) { return r; }
		// Wet blue shipments
		r = pair(su.equals("WET BLUE SHIPMENTS") || bu.equals("WET BLUE SHIPMENTS"), qu.equals("WET BLUE SHIPMENTS"),
				"Please select the Quotation with Type WET BLUE SHIPMENTS.", "WET BLUE SHIPMENTS Quotation can be invoiced only for WET BLUE SHIPMENTS Loadings. ");
		if (r != null) { return r; }
		// Reefer+OOG (same message both directions)
		if (su.equals("REEFER+OOG") != qu.equals("REEFER+OOG")) {
			return "REEFER+OOG Quotation can be invoiced only for REEFER+OOG Loadings. ";
		}
		// Reefer special rate (same message both directions)
		if (su.equals("REEFER SPECIAL RATE") != qu.equals("REEFER SPECIAL RATE")) {
			return "REEFER SPECIAL RATE Quotation can be invoiced only for REEFER SPECIAL RATE Loadings. ";
		}
		// T/S on customer account - billing-terms variant (tsJalAct gate, same message both directions)
		boolean tsoBillLoad = bu.equals("T/S ON CUSTOMER ACCOUNT");
		boolean tsoBillQuote = qu.equals("T/S ON CUSTOMER ACCOUNT") || tsJal;
		if (tsoBillLoad != tsoBillQuote) {
			return "T/S ON CUSTOMER ACCOUNT Quotation can be invoiced only for T/S ON CUSTOMER ACCOUNT Loadings. ";
		}
		// LPG tanks (inverse loading = special only)
		if ((su.equals("LPG TANKS") || bu.equals("LPG TANKS")) && !qu.equals("LPG TANKS")) {
			return "Please select the Quotation with Type LPG TANKS!";
		}
		if (qu.equals("LPG TANKS") && !su.equals("LPG TANKS")) {
			return "LPG TANKS Quotation can be invoiced only for LPG TANKS Loadings. ";
		}
		// T/S on customer account - special variant (tsJalAct gate)
		boolean tsoLoad = su.equals("T/S ON CUSTOMER ACCOUNT") || bu.equals("T/S ON CUSTOMER ACCOUNT");
		boolean tsoQuote = qu.equals("T/S ON CUSTOMER ACCOUNT") || tsJal;
		if (tsoLoad && !tsoQuote) {
			return "Please select the Quotation with Type T/S ON CUSTOMER ACCOUNT!";
		}
		if (tsoQuote && !tsoLoad) {
			return "T/S ON CUSTOMER ACCOUNT Quotation can be invoiced only for T/S ON CUSTOMER ACCOUNT Loadings. ";
		}
		// Messaid cargo (inverse omits the word "Loadings")
		if ((su.equals("MESSAID CARGO") || bu.equals("MESSAID CARGO")) && !qu.equals("MESSAID CARGO")) {
			return "Please select the Quotation with Type MESSAID CARGO!";
		}
		if (qu.equals("MESSAID CARGO") && !su.equals("MESSAID CARGO")) {
			return "MESSAID CARGO Quotation can be invoiced only for MESSAID CARGO. ";
		}
		// Mixed IMCO
		if ((su.equals("MIXED IMCO") || bu.equals("MIXED IMCO")) && !qu.equals("MIXED IMCO")) {
			return "Please select the Quotation with Type MIXED IMCO!";
		}
		if (qu.equals("MIXED IMCO") && !su.equals("MIXED IMCO")) {
			return "MIXED IMCO Quotation can be invoiced only for MIXED IMCO. ";
		}
		// T/S HAZ
		if ((su.equals("T/S HAZ") || bu.equals("T/S HAZ")) && !qu.equals("T/S HAZ")) {
			return "Please select the Quotation with Type T/S HAZ!";
		}
		if (qu.equals("T/S HAZ") && !su.equals("T/S HAZ")) {
			return "T/S HAZ Quotation can be invoiced only for T/S HAZ. ";
		}
		// Helium tanks
		if ((su.equals("HELIUM TANKS") || bu.equals("HELIUM TANKS")) && !qu.equals("HELIUM TANKS")) {
			return "Please select the Quotation with Type HELIUM TANKS!";
		}
		if (qu.equals("HELIUM TANKS") && !su.equals("HELIUM TANKS")) {
			return "HELIUM TANKS Quotation can be invoiced only for HELIUM TANKS. ";
		}
		// Reefer BAF
		if ((su.equals("REEFER BAF") || bu.equals("REEFER BAF")) && !qu.equals("REEFER BAF")) {
			return "Please select the Quotation with Type REEFER BAF!";
		}
		if (qu.equals("REEFER BAF") && !su.equals("REEFER BAF")) {
			return "REEFER BAF Quotation can be invoiced only for REEFER BAF. ";
		}
		// Cashew (forward only)
		if (su.equals("CASHEW") && !qu.equals("CASHEW")) {
			return "Please select the Quotation with Type CASHEW. ";
		}
		// Animal feed (inverse omits the word "Loadings")
		if (su.equals("ANIMAL FEED") && !qu.equals("ANIMAL FEED")) {
			return "Please select the Quotation with Type ANIMAL FEED. ";
		}
		if (qu.equals("ANIMAL FEED") && !su.equals("ANIMAL FEED")) {
			return "ANIMAL FEED Quotation can be invoiced only for ANIMAL FEED. ";
		}
		// Diff Ex.Vsls (billing-terms loading; quote qct or qctb)
		if (bu.equals("DIFF EX.VSLS") && !(qu.equals("DIFF EX.VSLS") || qbu.equals("DIFF EX.VSLS"))) {
			return "Please select the Quotation with Type Diff Ex.Vsls. ";
		}
		if ((qu.equals("DIFF EX.VSLS") || qbu.equals("DIFF EX.VSLS")) && !bu.equals("DIFF EX.VSLS")) {
			return "Diff Ex.Vsls Quotation can be invoiced only for Diff Ex.Vsls Loadings. ";
		}
		// Canonical special-only / container-type-only combinations (source order)
		String[][] combos = {
			{ "T/S ON CUSTOMER ACCOUNT AND T/S CARGO", "Please select the Quotation with Type T/S ON CUSTOMER ACCOUNT AND T/S CARGO. ", "T/S ON CUSTOMER ACCOUNT AND T/S CARGO Quotation can be invoiced only for T/S ON CUSTOMER ACCOUNT AND T/S CARGO. " },
			{ "BITUTAINER", "Please select the Quotation with Type BITUTAINER.", "BITUTAINER Quotation can be invoiced only for BITUTAINER. " },
			{ "BOROUGE", "Please select the Quotation with Type BOROUGE.", "BOROUGE Quotation can be invoiced only for BOROUGE. " },
			{ "IKEA BIZ", "Please select the Quotation with Type IKEA BIZ.", "IKEA BIZ Quotation can be invoiced only for IKEA BIZ. " },
			{ "T/S REEFER AND IMCO", "Please select the Quotation with Type T/S REEFER AND IMCO.", "T/S REEFER AND IMCO Quotation can be invoiced only for T/S REEFER AND IMCO. " },
			{ "T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO", "Please select the Quotation with Type T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO. ", "T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO Quotation can be invoiced only for T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO. " },
			{ "T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO", "Please select the Quotation with Type T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO. ", "T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO Quotation can be invoiced only for T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO. " },
			{ "T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO", "Please select the Quotation with Type T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO. ", "T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO Quotation can be invoiced only for T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO. " },
			{ "T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO", "Please select the Quotation with Type T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO. ", "T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO Quotation can be invoiced only for T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO. " },
			{ "T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO", "Please select the Quotation with Type T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO. ", "T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO Quotation can be invoiced only for T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO. " },
			{ "T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL", "Please select the Quotation with Type T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL. ", "T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL Quotation can be invoiced only for T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL. " },
			{ "T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL", "Please select the Quotation with Type T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL. ", "T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL Quotation can be invoiced only for T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL. " }
		};
		for (String[] c : combos) {
			if (su.equals(c[0]) && !qu.equals(c[0])) {
				return c[1];
			}
			if (qu.equals(c[0]) && !su.equals(c[0])) {
				return c[2];
			}
		}
		return null;
	}

	/**
	 * Surcharge / rate reasons, distilled from InvoiceGenerateDAOImpl.getShowList. Returns the
	 * first missing-surcharge reason, or null when all applicable surcharge rates are present.
	 * Mirrors the production rule: reefer / OOG / flexi rates are read from the quote's D20/D40
	 * columns, not their own-named columns.
	 */
	private String surchargeReason(Map<String, Object> bl, String blNo, String quotNo, String blPol, String blFpod) {
		Map<String, Object> q = single(InvoiceReasonCheckQuery.GET_BL_CONTAINER_QTY, blNo);
		if (q.isEmpty()) {
			return null;
		}
		int m20 = intOf(q, "m20"), m40 = intOf(q, "m40"), m45 = intOf(q, "m45");
		int d20 = intOf(q, "d20"), d40 = intOf(q, "d40"), d45 = intOf(q, "d45");
		int r20 = intOf(q, "r20"), r40 = intOf(q, "r40"), ri20 = intOf(q, "ri20"), ri40 = intOf(q, "ri40");
		int oog20 = intOf(q, "oog20"), oog40 = intOf(q, "oog40");
		int flexi20 = intOf(q, "flexi_20"), flexi40 = intOf(q, "flexi_40");
		int teus = intOf(q, "no_of_teus");

		String special = str(bl, "special_terms").toUpperCase();
		String billing = str(bl, "billing_terms").toUpperCase();
		String company = str(bl, "company_code");
		String imcoFlag = str(bl, "imco_flag");

		// 1. Ocean freight (breakbulk / lumpsum are handled by the lumpsum-rate check instead)
		if (!special.equals("BREAKBULK") && !special.equals("LUMPSUM")) {
			Map<String, Object> r = quoteRate(quotNo, blPol, blFpod, AccountsConstants.SURCHARGE_CODE_OF);
			if ((m20 > 0 && dbl(r, "m20") <= 0) || (m40 > 0 && dbl(r, "m40") <= 0) || (m45 > 0 && dbl(r, "m45") <= 0)
					|| (d20 > 0 && dbl(r, "d20") <= 0) || (d40 > 0 && dbl(r, "d40") <= 0) || (d45 > 0 && dbl(r, "d45") <= 0)
					|| (r20 > 0 && dbl(r, "d20") <= 0) || (r40 > 0 && dbl(r, "d40") <= 0)
					|| (ri20 > 0 && dbl(r, "d20") <= 0) || (ri40 > 0 && dbl(r, "d40") <= 0)
					|| (oog20 > 0 && dbl(r, "d20") <= 0) || (oog40 > 0 && dbl(r, "d40") <= 0)) {
				return "Ocean freight rate is not defined in the quotation for this BL.";
			}
		}
		// 2. Refer
		if (!special.equals("RFDRY") && (r20 + r40 + ri20 + ri40) > 0) {
			Map<String, Object> r = quoteRate(quotNo, blPol, blFpod, AccountsConstants.SURCHARGE_CODE_RF);
			if (((r20 + ri20) > 0 && dbl(r, "d20") <= 0) || ((r40 + ri40) > 0 && dbl(r, "d40") <= 0)) {
				return "Refer surcharge is not defined in the quotation for this BL.";
			}
		}
		// 3. OOG (Singapore company C0003 follows a separate lumpsum path; skip there)
		if (!"C0003".equals(company) && !special.equals("BREAKBULK") && !special.equals("LUMPSUM") && (oog20 + oog40) > 0) {
			Map<String, Object> r = quoteRate(quotNo, blPol, blFpod, AccountsConstants.SURCHARGE_CODE_OOG);
			if ((oog20 > 0 && dbl(r, "d20") <= 0) || (oog40 > 0 && dbl(r, "d40") <= 0)) {
				return "OOG surcharge is not defined in the quotation for this BL.";
			}
		}
		// 4. OOG THC (OOG cargo via specific Iraq / Umm Qasr ports)
		if ((oog20 + oog40) > 0 && (inThcPortSet(blPol) || inThcPortSet(blFpod))) {
			Map<String, Object> r = quoteRate(quotNo, blPol, blFpod, AccountsConstants.SURCHARGE_CODE_OOG_THC);
			if ((oog20 > 0 && dbl(r, "d20") <= 0) || (oog40 > 0 && dbl(r, "d40") <= 0)) {
				return "OOG THC surcharge is not defined in the quotation for this BL.";
			}
		}
		// 5. Half-height
		if (special.equals("HALF HEIGHT")) {
			Map<String, Object> r = quoteRate(quotNo, blPol, blFpod, AccountsConstants.SURCHARGE_CODE_HALFHEIGHT);
			if (dbl(r, "d20") <= 0) {
				return "Half-Height surcharge is not defined in the quotation for this BL.";
			}
		}
		// 6. IMCO
		if ("Y".equalsIgnoreCase(imcoFlag)) {
			Map<String, Object> r = quoteRate(quotNo, blPol, blFpod, AccountsConstants.SURCHARGE_CODE_IMCO);
			if (dbl(r, "d20") <= 0 && dbl(r, "d40") <= 0 && dbl(r, "m20") <= 0 && dbl(r, "m40") <= 0) {
				return "IMCO surcharge is not defined in the quotation for this BL.";
			}
		}
		// 7. Breakbulk / Lumpsum lumpsum rate (Dubai-group companies)
		if ((special.equals("BREAKBULK") || special.equals("LUMPSUM"))
				&& ("C0001".equals(company) || "C0028".equals(company) || "C0029".equals(company))) {
			if (!(teus > 0 && lumpsumRate(quotNo, blPol, blFpod, teus) > 0)) {
				return "Lumpsum rate is not defined in the quotation for " + special + " loadings.";
			}
		}
		// 8. Flexi general
		if (special.equals("FLEXI GENERAL") || billing.equals("FLEXI GENERAL")) {
			Map<String, Object> r = quoteRate(quotNo, blPol, blFpod, AccountsConstants.SURCHARGE_CODE_FLEXI);
			if ((flexi20 > 0 && dbl(r, "d20") <= 0) || (flexi40 > 0 && dbl(r, "d40") <= 0)) {
				return "FLEXI General surcharge is not defined in the quotation for this BL.";
			}
		}

		// --- surcharge long-tail (THC family, IMCO 5.1 / THC, MT fee, named-port THCs, flexi variants) ---
		String customer = str(bl, "customer");
		int imco20 = intOf(q, "imco_20"), imco40 = intOf(q, "imco_40");
		int oogSlotLoss = intOf(q, "oog_slot_loss");
		String bookShip = str(bl, "ship");
		String umqThcPorts = "UQR|IQSS|IQSG|IQSK|IQSP|ICT|IQBGT";
		String ipaPorts = "UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST";
		String phcPorts = "IQSK|IQSJ|IQSS|IQSP|IQIST";
		String jea = "AEJE1|AEJE2|AEJE3|AEJE4";

		// 9. OOG slot-loss surcharge
		if (!"C0003".equals(company) && oogSlotLoss > 0 && !special.equals("BREAKBULK") && !special.equals("LUMPSUM")) {
			Map<String, Object> r = quoteRate(quotNo, blPol, blFpod, AccountsConstants.SURCHARGE_CODE_OOG);
			if (dbl(r, "d20") <= 0 && dbl(r, "d40") <= 0) {
				return "Missing OOG Surcharge. ";
			}
		}
		// 10. THC at Umm Qasr (ONE customer on UQR is exempt)
		if ((rx(blPol, umqThcPorts) || rx(blFpod, umqThcPorts))
				&& !(("UQR".equals(blPol) || "UQR".equals(blFpod)) && customer.equals("ONE"))
				&& mdRateMissing(quotNo, blPol, blFpod, "SC0014", m20, m40, m45, d20, d40, d45)) {
			return "Missing THC AT UMMQASR Surcharge. ";
		}
		// 11. IPA additional stevedoring (MT only)
		if ((rx(blPol, ipaPorts) || rx(blFpod, ipaPorts)) && mtRateMissing(quotNo, blPol, blFpod, "SC0074", m20, m40, m45)) {
			return "Missing IPA ADDITIONAL STEVEDORING CHARGES Surcharge. ";
		}
		// 12. THC at QAHMD
		if (("QAHMD".equals(blPol) || "QAHMD".equals(blFpod)) && mdRateMissing(quotNo, blPol, blFpod, "SC0045", m20, m40, m45, d20, d40, d45)) {
			return "Missing THC AT QAHMD Surcharge. ";
		}
		// 13. UMQ PHC
		if ((rx(blPol, phcPorts) || rx(blFpod, phcPorts)) && !customer.equals("LNL")
				&& !bookShip.equals("CYFO") && !bookShip.equals("CY/FO")
				&& mdRateMissing(quotNo, blPol, blFpod, "SC0012", m20, m40, m45, d20, d40, d45)) {
			return "Missing UMQ PHC Surcharge. ";
		}
		// 14. IMCO 5.1
		if (!"C0003".equals(company)) {
			Map<String, Object> r = quoteRate(quotNo, blPol, blFpod, "SC0005");
			if ((imco20 > 0 && dbl(r, "d20") <= 0) || (imco40 > 0 && dbl(r, "d40") <= 0)) {
				return "Missing IMCO 5.1 Surcharge is not defined in Quotation for this BL No. ";
			}
		}
		// 15. IMCO THC
		if ((rx(blPol, "IQSS|IQSG|IQSK") || rx(blFpod, "IQSS|IQSG|IQSK")) && (imco20 + imco40 + ri20 + ri40) > 0) {
			Map<String, Object> r = quoteRate(quotNo, blPol, blFpod, "SC0025");
			if (((imco20 + ri20) > 0 && dbl(r, "d20") <= 0) || ((imco40 + ri40) > 0 && dbl(r, "d40") <= 0)) {
				return "Missing IMCO THC Surcharge. ";
			}
		}
		// 16. MT container monitoring fee (UMQ-south <-> Jebel)
		if (((rx(blPol, ipaPorts) && rx(blFpod, jea)) || (rx(blFpod, ipaPorts) && rx(blPol, jea)))
				&& mtRateMissing(quotNo, blPol, blFpod, "SC0037", m20, m40, m45)) {
			return "Please check if MT Container Monitoring Fee are available in quotation. ";
		}
		// 17. named-port THCs
		if ((rx(blPol, "CNSHA") || rx(blFpod, "CNSHA")) && mdRateMissing(quotNo, blPol, blFpod, "SC0055", m20, m40, m45, d20, d40, d45)) {
			return "Please check if THC AT SHANGHAI Surcharge is available in quotation for the Records which are disabled";
		}
		if ((rx(blPol, "CNNGB") || rx(blFpod, "CNNGB")) && mdRateMissing(quotNo, blPol, blFpod, "SC0056", m20, m40, m45, d20, d40, d45)) {
			return "Please check if THC AT NINGBO Surcharge is available in quotation for the Records which are disabled";
		}
		if ((rx(blPol, "CNTAO") || rx(blFpod, "CNTAO")) && mdRateMissing(quotNo, blPol, blFpod, "SC0060", m20, m40, m45, d20, d40, d45)) {
			return "Please check if THC AT QINGDAO Surcharge is available in quotation for the Records which are disabled";
		}
		if ((rx(blPol, "QAMES") || rx(blFpod, "QAMES")) && mdRateMissing(quotNo, blPol, blFpod, "SC0078", m20, m40, m45, d20, d40, d45)) {
			return "Please check if THC AT MESAIEED Surcharge is available in quotation for the Records which are disabled";
		}
		if ((rx(blPol, "SDPZU") || rx(blFpod, "SDPZU")) && mdRateMissing(quotNo, blPol, blFpod, "SC0079", m20, m40, m45, d20, d40, d45)) {
			return "Please check if THC AT PORT SUDAN Surcharge is available in quotation for the Records which are disabled";
		}
		// 18. IMCO+OOG special
		if (special.equals("IMCO+OOG") && mdRateMissing(quotNo, blPol, blFpod, "SC0061", m20, m40, m45, d20, d40, d45)) {
			return "Please check if IMCO+OOG Surcharge is available in quotation for the Records which are disabled";
		}
		// 19. flexi variants
		if (special.equals("FLEXI AROMATIC WHITE SPIRIT") && flexiMissing(quotNo, blPol, blFpod, "SC0064", flexi20, flexi40)) {
			return "Please check if FLEXI WHITE SPIRIT Surcharge is available in quotation for the Records which are disabled";
		}
		if (special.equals("FLEXI BASE OIL") && flexiMissing(quotNo, blPol, blFpod, "SC0065", flexi20, flexi40)) {
			return "Please check if FLEXI BASE OIL Surcharge is available in quotation for the Records which are disabled";
		}
		if (special.equals("FLEXI BITUMEN") && flexiMissing(quotNo, blPol, blFpod, "SC0066", flexi20, flexi40)) {
			return "Please check if FLEXI BITUMEN Surcharge is available in quotation for the Records which are disabled";
		}
		if (special.equals("FLEXI FURNACE OIL") && flexiMissing(quotNo, blPol, blFpod, "SC0067", flexi20, flexi40)) {
			return "Please check if FLEXI FURNACE OIL Surcharge is available in quotation for the Records which are disabled";
		}
		if (special.equals("FLEXI LINEAR ALKYL BENZENE") && flexiMissing(quotNo, blPol, blFpod, "SC0068", flexi20, flexi40)) {
			return "Please check if FLEXIALKYL BENZENE Surcharge is available in quotation for the Records which are disabled";
		}
		return null;
	}

}
