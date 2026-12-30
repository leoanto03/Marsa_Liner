package com.feedertech.finance.invoice.expresssync;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The JSON documents sent to the Express functions fn_ocean_sync_invoice / fn_ocean_sync_creditnote. Amounts stay as
 * the text Ocean stores (decision D6: copied exactly).
 */
final class ExpressSyncPayloads {

	private ExpressSyncPayloads() {
	}

	static Map<String, Object> invoice(Map<String, Object> header, List<Map<String, Object>> bls, List<Map<String, Object>> containers) {
		Map<String, Object> p = new LinkedHashMap<String, Object>();
		p.put("ocean_invoice_no", header.get("invoice_no"));
		p.put("invoice_date", header.get("invoice_dt"));
		p.put("currency", header.get("currency"));
		p.put("exchange_rate", header.get("exchange_rate"));
		p.put("total_bc", header.get("total"));
		p.put("total_tc", header.get("amttotal"));
		p.put("amt_aed", header.get("amt_aed"));
		p.put("payer_account", header.get("payer_acct"));
		p.put("payer_name", header.get("payer_name"));
		p.put("payer_id", header.get("payer_code"));
		p.put("payer_short_name", header.get("payer_short_name"));
		p.put("mlo_account", header.get("customer"));
		p.put("mlo_name", header.get("mlo_name"));
		p.put("mlo_id", header.get("mlo_code"));
		p.put("mlo_short_name", header.get("mlo_short_name"));
		p.put("created_by", header.get("created_by"));
		p.put("created_by_name", header.get("created_by_name"));
		p.put("quotation_no", header.get("quotation_no"));
		p.put("bl_no", distinct(bls, "bl_no"));
		p.put("vessel_name", distinct(bls, "vessel_name"));
		p.put("voyage", distinct(bls, "voyage"));
		p.put("pol", distinct(bls, "bl_pol"));
		p.put("pod", distinct(bls, "bl_pod"));
		List<Map<String, Object>> lines = new ArrayList<Map<String, Object>>();
		for (Map<String, Object> c : containers) {
			Map<String, Object> l = new LinkedHashMap<String, Object>();
			l.put("ocean_line_id", ExpressSyncChecks.text(c.get("seq")));
			l.put("charge_code", c.get("sur_id"));
			l.put("charge_name", c.get("sur_name"));
			l.put("account", c.get("sur_no"));
			l.put("container_type", c.get("container_type"));
			l.put("qty", c.get("qty"));
			l.put("unit_rate_bc", c.get("rate"));
			l.put("lumpsum", c.get("lumpsum_rate"));
			l.put("amount_bc", c.get("amount_bc"));
			l.put("amount_tc", c.get("amount_tc"));
			l.put("vat_pct", c.get("vat_perc"));
			l.put("vat_bc", c.get("vat_bc"));
			l.put("vat_tc", c.get("vat_tc"));
			l.put("pol", c.get("pol"));
			l.put("pod", c.get("pod"));
			lines.add(l);
		}
		p.put("lines", lines);
		return p;
	}

	static Map<String, Object> creditNote(String invoiceNo, Map<String, Object> creditNote, List<Map<String, Object>> lines) {
		Map<String, Object> p = new LinkedHashMap<String, Object>();
		p.put("ocean_creditnote_no", creditNote.get("creditnote_no"));
		p.put("ocean_invoice_no", invoiceNo);
		p.put("approve_status", ExpressSyncChecks.APPROVED.equals(ExpressSyncChecks.approvalState(creditNote)) ? "Y" : "N");
		p.put("creditnote_date", creditNote.get("approved_date"));
		p.put("currency", creditNote.get("creditnote_currency"));
		p.put("exchange_rate", creditNote.get("exchange_rate"));
		p.put("total_bc", creditNote.get("bc_amount"));
		p.put("total_tc", creditNote.get("tc_amount"));
		p.put("party_account", creditNote.get("creditnote_account_head"));
		p.put("created_by", creditNote.get("created_by"));
		p.put("created_by_name", creditNote.get("created_by_name"));
		p.put("approved_by", creditNote.get("approved_by"));
		p.put("narration", creditNote.get("creditnote_narration"));
		List<Map<String, Object>> out = new ArrayList<Map<String, Object>>();
		for (Map<String, Object> line : lines) {
			Map<String, Object> l = new LinkedHashMap<String, Object>();
			l.put("sl_no", ExpressSyncChecks.text(line.get("sl_no")));
			l.put("account", line.get("account"));
			l.put("amount_bc", line.get("amount_bc"));
			l.put("amount_tc", line.get("amount_tc"));
			l.put("vat_pct", line.get("vat_perc"));
			l.put("vat_bc", line.get("vat_bc"));
			l.put("vat_tc", line.get("vat_tc"));
			out.add(l);
		}
		p.put("lines", out);
		return p;
	}

	/** Who started it, from which database, and whether it is only a check. */
	static void addRequest(Map<String, Object> payload, String userId, String userName, String sourceDb, boolean checkOnly) {
		payload.put("initiated_by", userId);
		payload.put("initiated_by_name", userName);
		payload.put("source_db", sourceDb);
		payload.put("dry_run", checkOnly);
	}

	private static String distinct(List<Map<String, Object>> rows, String column) {
		Set<String> values = new LinkedHashSet<String>();
		for (Map<String, Object> row : rows) {
			String v = ExpressSyncChecks.text(row.get(column));
			if (!v.isEmpty()) {
				values.add(v);
			}
		}
		StringBuilder out = new StringBuilder();
		for (String v : values) {
			out.append(out.length() == 0 ? "" : ", ").append(v);
		}
		return out.toString();
	}
}
