package com.feedertech.finance.controlscreen.controltower;

/**
 * Where a voucher keeps the TC and local AED amounts that a ledger line was posted from.
 * Ledger line 0 comes from the voucher's header, line N from its detail line N.
 * Every table and column name used in SQL comes from here, never from the request.
 */
final class ControlTowerDocument {

	final String table;
	final String key;
	/** Null for a header. */
	final String lineColumn;
	/** One column, or debit and credit. */
	final String[] tc;
	final String[] aed;
	/** The exchange rate column, null where the voucher keeps none. */
	final String rate;

	private ControlTowerDocument(String table, String key, String lineColumn, String[] tc, String[] aed, String rate) {
		this.table = table;
		this.key = key;
		this.lineColumn = lineColumn;
		this.tc = tc;
		this.aed = aed;
		this.rate = rate;
	}

	/** Null when the voucher type has no such line. */
	static ControlTowerDocument of(String kind, long line) {
		boolean header = line == 0;
		switch (kind) {
		case "Journal":
			return new ControlTowerDocument("journalvoucher_dtl", "journal_no", "sl_no",
					new String[] { "journal_debit", "journal_credit" }, new String[] { "local_debit_amt", "local_credit_amt" },
					"journal_exchange_rate");
		case "Payment":
			return header ? header("cashbank_pay_hdr", "voucher_no", "tc_amount", "local_amt_aed", "exchange_rate")
					: detail("cashbank_pay_dtl", "voucher_no", "sl_no", "tc_amount", "local_amt_aed", "conversion_rate");
		case "Receipt":
			return header ? header("cashbank_receipt_hdr", "voucher_no", "tc_amount", "local_amt_aed", "exchange_rate")
					: detail("cashbank_receipt_dtl", "voucher_no", "sl_no", "tc_amount", "local_amt_aed", "conversion_rate");
		case "Sales invoice":
			return header ? header("singleinvoice_hdr", "invoice_no", "amttotal", "amt_aed", "exchange_rate")
					: detail("singleinvoice_dtl", "invoice_no", "sl_no", "amount", "amt_aed", null);
		case "Purchase invoice":
			return header ? header("purchase_invoice_hdr", "invoice_no", "tc_amount", "local_amt_aed", "exchange_rate")
					: detail("purchase_invoice_dtl", "purchase_inv_no", "sl_no", "tc_amount", "local_amt_aed", "exchange_rate");
		case "General invoice":
			return header ? header("generalinvoice_hdr", "invoice_no", "tc_amount", "local_amt_aed", "exchange_rate")
					: detail("generalinvoice_dtl", "invoice_no", "sl_no", "tc_amount", "local_amt_aed", null);
		case "Credit note":
			return header ? header("creditnote_hdr", "creditnote_no", "tc_amount", "local_amt_aed", "creditnote_exchange_rate")
					: detail("creditnote_dtl", "creditnote_no", "creditnote_slno", "creditnote_amount", "local_amt_aed",
							"creditnote_exchnage_rate");
		case "Debit note":
			return header ? header("debitnote_hdr", "debitnote_no", "tc_amount", "local_amt_aed", "debitnote_exchange_rate")
					: detail("debitnote_dtl", "debitnote_no", "debitnote_slno", "debitnote_amount", "local_amt_aed",
							"debitnote_exchange_rate");
		case "Purchase credit note":
			return header ? header("purchase_creditnote_hdr", "pur_creditnote_no", "tc_amount", "local_amt_aed", "pur_creditnote_rate")
					: detail("purchase_creditnote_dtl", "pur_creditnote_no", "pur_creditnote_slno", "pur_creditnote_amount",
							"local_amt_aed", "pur_creditnote_rate");
		case "Provisional invoice":
			return header ? header("voyage_provi_alloc", "invoice_no", "tc_amount", "local_amount", "exchange_rate")
					: detail("voyage_provi_alloc_dtl", "ia_no", "sl_no", "tc_amount", "local_amount", "exchange_rate");
		default:
			return null;
		}
	}

	private static ControlTowerDocument header(String table, String key, String tc, String aed, String rate) {
		return new ControlTowerDocument(table, key, null, new String[] { tc }, new String[] { aed }, rate);
	}

	private static ControlTowerDocument detail(String table, String key, String lineColumn, String tc, String aed,
			String rate) {
		return new ControlTowerDocument(table, key, lineColumn, new String[] { tc }, new String[] { aed }, rate);
	}

	/** The currency column, null where the voucher keeps none. */
	String currencyColumn() {
		switch (table) {
		case "journalvoucher_dtl":
			return "journal_currency";
		case "creditnote_hdr":
		case "creditnote_dtl":
			return "creditnote_currency";
		case "debitnote_hdr":
		case "debitnote_dtl":
			return "debitnote_currency";
		case "purchase_creditnote_hdr":
		case "purchase_creditnote_dtl":
			return "pur_creditnote_currency";
		case "cashbank_pay_hdr":
		case "singleinvoice_dtl":
		case "generalinvoice_dtl":
			return null;
		default:
			return "currency";
		}
	}

	/** The column naming the account the line is posted to, null where it is not needed. */
	String accountColumn() {
		switch (table) {
		case "journalvoucher_dtl":
			return "journal_account_head";
		case "cashbank_pay_hdr":
		case "cashbank_receipt_hdr":
			return "bank_acct";
		case "cashbank_pay_dtl":
		case "cashbank_receipt_dtl":
			return "acct_head";
		default:
			return null;
		}
	}

	/** The columns holding one field of the ledger line, null where the voucher keeps none. */
	String[] columns(String type) {
		switch (type) {
		case "TC":
			return tc;
		case "AED":
			return aed;
		case "BC":
			return "journalvoucher_dtl".equals(table) ? new String[] { "journal_debitusd", "journal_creditusd" }
					: one(baseColumn());
		case "ACC":
			return one(ledgerAccountColumn());
		case "SUB":
			return one(partyColumn());
		case "CUR":
			return one(currencyColumn());
		case "RAT":
			return one(rate);
		case "NAR":
			return one("journalvoucher_dtl".equals(table) ? "journal_narration"
					: "cashbank_pay_hdr".equals(table) || "cashbank_receipt_hdr".equals(table) ? "narration" : null);
		case "PIN":
			return one("purchase_invoice_hdr".equals(table) ? "partyinvoice_no" : null);
		default:
			return null;
		}
	}

	private static String[] one(String column) {
		return column == null ? null : new String[] { column };
	}

	/** The base currency (USD) column of the vouchers with one amount. */
	private String baseColumn() {
		switch (table) {
		case "singleinvoice_hdr":
			return "total";
		case "singleinvoice_dtl":
			return "amount_usd";
		case "creditnote_dtl":
			return "creditnote_amountusd";
		case "debitnote_dtl":
			return "debitnote_amountusd";
		case "purchase_creditnote_dtl":
			return "pur_creditnote_amountusd";
		default:
			return "bc_amount";
		}
	}

	private String ledgerAccountColumn() {
		switch (table) {
		case "singleinvoice_dtl":
		case "generalinvoice_dtl":
			return "particulars";
		case "purchase_invoice_hdr":
		case "generalinvoice_hdr":
		case "voyage_provi_alloc":
			return "main_account_code";
		case "purchase_invoice_dtl":
			return "act_name";
		case "creditnote_dtl":
			return "creditnote_account_head";
		case "debitnote_dtl":
			return "debitnote_account_head";
		case "purchase_creditnote_hdr":
			return "main_acct_head_code";
		case "purchase_creditnote_dtl":
			return "pur_creditnote_acct_head";
		case "voyage_provi_alloc_dtl":
			return "acct_code";
		default:
			return accountColumn();
		}
	}

	private String partyColumn() {
		switch (table) {
		case "purchase_invoice_hdr":
		case "voyage_provi_alloc":
			return "supplier";
		case "creditnote_hdr":
			return "creditnote_account_head";
		case "debitnote_hdr":
			return "debitnote_account_head";
		case "purchase_creditnote_hdr":
			return "pur_creditnote_acct_head";
		case "voyage_provi_alloc_dtl":
			return "sub_acct_code";
		case "cashbank_pay_hdr":
		case "cashbank_receipt_hdr":
		case "singleinvoice_hdr":
		case "singleinvoice_dtl":
		case "generalinvoice_hdr":
			return null;
		default:
			return "sub_account_code";
		}
	}

	/** Whether the line carries the party code that the ledger's sub account is posted from. */
	boolean keepsSubAccount() {
		return "journalvoucher_dtl".equals(table) || "cashbank_pay_dtl".equals(table) || "cashbank_receipt_dtl".equals(table);
	}

	/** Locks the row and reads the columns as text. Parameters: voucher, then the line for a detail table. */
	String select(String[] columns) {
		StringBuilder sql = new StringBuilder("SELECT ");
		for (int i = 0; i < columns.length; i++) {
			sql.append(i == 0 ? "" : ", ").append(columns[i]).append("::text AS ").append(columns[i]);
		}
		return sql.append(" FROM ").append(table).append(where()).append(" FOR UPDATE").toString();
	}

	/** Parameters: one value per column, the voucher, then the line for a detail table. */
	String update(String[] columns) {
		StringBuilder sql = new StringBuilder("UPDATE ").append(table).append(" SET ");
		for (int i = 0; i < columns.length; i++) {
			sql.append(i == 0 ? "" : ", ").append(columns[i]).append(" = ?");
		}
		return sql.append(where()).toString();
	}

	private String where() {
		return " WHERE " + key + " = ?" + (lineColumn == null ? "" : " AND " + lineColumn + " = ?");
	}
}
