package com.feedertech.finance.controlscreen.controltower;

/**
 * SQL of the Finance Control Tower.
 *
 * A ledger line holds three amounts: TC (local_debit/credit), BC in USD (debit/credit) and
 * Local Amount in AED (local_amt_*_aed). USD is taken as the reliable one; the AED rate is 3.6725.
 * A difference of up to 1% (at least 1) is accepted, because older entries use rates such as 3.673.
 *
 * Not checked for currency: the Malaysia companies (C0029, C0033), and lines with no USD amount at all,
 * such as AED-only adjustments, where there is nothing to calculate from.
 */
public final class ControlTowerQueryUtil {

	private ControlTowerQueryUtil() {
	}

	/** Ledger lines picked by the filter that follows. */
	private static final String LINES_HEAD = "WITH l AS ("
			+ " SELECT ledger_no, particulars AS voucher_no, account_head, trim(company_code) AS company_code, "
			+ " ledger_dt::date AS ledger_dt, narration, upper(trim(coalesce(currency_code,''))) AS currency, conversion_rate, "
			+ " coalesce(local_debit,0) AS tc_dr, coalesce(local_credit,0) AS tc_cr, "
			+ " coalesce(debit,0) AS bc_dr, coalesce(credit,0) AS bc_cr, "
			+ " coalesce(local_amt_debit_aed,0) AS aed_dr, coalesce(local_amt_credit_aed,0) AS aed_cr, "
			+ " round(coalesce(debit,0)*3.6725,3) AS x_dr, round(coalesce(credit,0)*3.6725,3) AS x_cr, "
			+ " coalesce(trim(company_code),'') IN ('C0029','C0033') AS myr "
			+ " FROM general_ledger WHERE ";

	/** Adds the expected AED and TC amounts and whether the stored ones are wrong. */
	private static final String LINES_TAIL = "), e AS ("
			+ " SELECT l.*, "
			+ " CASE WHEN myr OR (bc_dr=0 AND bc_cr=0) THEN aed_dr "
			+ "  WHEN currency='AED' AND tc_dr<>0 AND abs(tc_dr-x_dr) <= greatest(1,abs(x_dr)*0.01) THEN tc_dr ELSE x_dr END AS exp_dr, "
			+ " CASE WHEN myr OR (bc_dr=0 AND bc_cr=0) THEN aed_cr "
			+ "  WHEN currency='AED' AND tc_cr<>0 AND abs(tc_cr-x_cr) <= greatest(1,abs(x_cr)*0.01) THEN tc_cr ELSE x_cr END AS exp_cr, "
			+ " (NOT myr AND (bc_dr<>0 OR bc_cr<>0) AND ((abs(aed_dr-x_dr) > greatest(1,abs(x_dr)*0.01) AND NOT (currency='AED' AND tc_dr<>0 AND abs(aed_dr-tc_dr) <= 1)) "
			+ "  OR (abs(aed_cr-x_cr) > greatest(1,abs(x_cr)*0.01) AND NOT (currency='AED' AND tc_cr<>0 AND abs(aed_cr-tc_cr) <= 1)))) AS aed_wrong, "
			// TC is the USD amount x the rate posted on the line
			+ " CASE WHEN conversion_rate>0 THEN round(bc_dr*conversion_rate,3) END AS tc_ref_dr, "
			+ " CASE WHEN conversion_rate>0 THEN round(bc_cr*conversion_rate,3) END AS tc_ref_cr "
			+ " FROM l), f AS ("
			+ " SELECT e.*, CASE WHEN myr OR (bc_dr=0 AND bc_cr=0) THEN NULL "
			+ "  WHEN coalesce(conversion_rate,0)<=0 THEN 'norate' "
			// a rate the currency cannot have, so no TC can be worked out from it
			+ "  WHEN (currency='USD' AND abs(conversion_rate-1)>0.001) OR (currency='AED' AND abs(conversion_rate-3.6725)>0.05) THEN 'oddrate' "
			+ "  WHEN (tc_dr<>0 AND bc_dr<>0 AND abs(tc_dr-tc_ref_dr) > greatest(1,abs(tc_ref_dr)*0.01)) "
			+ "    OR (tc_cr<>0 AND bc_cr<>0 AND abs(tc_cr-tc_ref_cr) > greatest(1,abs(tc_ref_cr)*0.01)) THEN 'tc' END AS tc_issue "
			+ " FROM e) ";

	private static final String PERIOD = "trim(company_code) = ? AND ledger_dt::date BETWEEN TO_DATE(?,'DD/MM/YYYY') AND TO_DATE(?,'DD/MM/YYYY')";

	/** Every line, in any company and on any date, of vouchers that touch the chosen company and period. */
	private static final String WHOLE_VOUCHERS = "particulars IN (SELECT particulars FROM general_ledger WHERE " + PERIOD + ")";

	private static final String LINE_COLUMNS = "SELECT f.ledger_no, f.voucher_no, to_char(f.ledger_dt,'DD/MM/YYYY') AS ledger_date, "
			+ " f.account_head, (SELECT a.acct_head_name FROM account_head_master a WHERE a.acct_head_code = f.account_head LIMIT 1) AS account_name, f.company_code, f.currency, f.conversion_rate, f.narration, "
			+ " f.tc_dr, f.tc_cr, f.bc_dr, f.bc_cr, f.aed_dr, f.aed_cr, f.exp_dr, f.exp_cr, f.tc_ref_dr, f.tc_ref_cr, "
			+ " f.aed_wrong, f.tc_issue, f.myr "
			+ " FROM f ";

	/** Parameters: company, from, to. */
	public static final String WRONG_LINES = LINES_HEAD + PERIOD + LINES_TAIL + LINE_COLUMNS
			+ " WHERE f.aed_wrong OR f.tc_issue IS NOT NULL ORDER BY f.ledger_dt, f.voucher_no, f.ledger_no";

	/** Parameter: voucher number. */
	public static final String VOUCHER_LINES = LINES_HEAD + "particulars = ?" + LINES_TAIL + LINE_COLUMNS + " ORDER BY f.ledger_no";

	/** Parameters: ledger no, voucher no, account head, company. */
	public static final String ONE_LINE = LINES_HEAD + "ledger_no = ? AND particulars = ? AND account_head = ? AND trim(company_code) = ?"
			+ LINES_TAIL + LINE_COLUMNS;

	/** Vouchers whose debits and credits differ, in USD or (when USD agrees) in AED. Parameters: company, from, to. */
	/*
	 * Every voucher that puts the company's Trial Balance out in USD: all its lines up to the To date, as
	 * fn_trial_balance_sg reads them (the Malaysia companies by their local amounts). The differences are
	 * listed however small, so that they add up to the Trial Balance difference.
	 * Parameters: company, to, company, company, to, company.
	 */
	public static final String TRIAL_BALANCE = "WITH t AS ("
			+ " SELECT particulars, ledger_dt::date AS dt, coalesce(debit,0) AS dr, coalesce(credit,0) AS cr FROM general_ledger "
			+ "  WHERE trim(company_code) = ? AND trim(company_code) NOT IN ('C0029','C0033') AND ledger_dt::date <= to_date(?,'DD/MM/YYYY') "
			+ " UNION ALL "
			+ " SELECT particulars, ledger_dt, coalesce(local_debit,0), coalesce(local_credit,0) FROM vw_general_ledger_myr() "
			+ "  WHERE ? IN ('C0029','C0033') AND trim(company_code) = ? AND ledger_dt <= to_date(?,'DD/MM/YYYY')), "
			+ " v AS (SELECT particulars, min(dt) AS dt, count(*) AS lines, sum(dr) AS dr, sum(cr) AS cr FROM t "
			+ "  GROUP BY particulars HAVING abs(sum(dr-cr)) > 0.0005) "
			+ "SELECT particulars AS voucher_no, to_char(dt,'DD/MM/YYYY') AS ledger_date, lines, dr AS bc_debit, cr AS bc_credit, "
			+ " dr-cr AS bc_difference, "
			+ " (SELECT string_agg(DISTINCT trim(g.company_code), ', ') FROM general_ledger g "
			+ "   WHERE g.particulars = v.particulars AND trim(g.company_code) <> ?) AS other_company "
			+ "FROM v ORDER BY abs(dr-cr) DESC, dt, particulars";

	public static final String UNBALANCED_VOUCHERS = LINES_HEAD + WHOLE_VOUCHERS + LINES_TAIL
			+ "SELECT voucher_no, to_char(min(ledger_dt),'DD/MM/YYYY') AS ledger_date, count(*) AS lines, "
			+ " sum(bc_dr-bc_cr) AS bc_difference, sum(CASE WHEN myr THEN 0 ELSE aed_dr-aed_cr END) AS aed_difference, "
			// what would remain after correcting only the wrong lines, and after recalculating every line
			+ " sum(CASE WHEN myr THEN 0 WHEN aed_wrong THEN exp_dr-exp_cr ELSE aed_dr-aed_cr END) AS after_wrong_lines, "
			+ " sum(CASE WHEN myr THEN 0 ELSE exp_dr-exp_cr END) AS after_all_lines "
			+ " FROM f GROUP BY voucher_no "
			+ " HAVING abs(sum(bc_dr-bc_cr)) > 0.05 OR abs(sum(CASE WHEN myr THEN 0 ELSE aed_dr-aed_cr END)) > 1 "
			+ " ORDER BY min(ledger_dt), voucher_no";

	/*
	 * Each voucher against its ledger posting. Ledger line 0 carries the voucher's header and line N its detail
	 * line N. One row per thing that differs: TC, USD and AED amount, account, sub account, currency, rate,
	 * date, company, voyage, narration, supplier invoice number, a missing or extra line, a voucher that never
	 * posted, and a ledger entry with no voucher.
	 */
	private static final String VOUCHER_HEAD = "WITH h AS ( "
			+ "  SELECT 'Journal' AS kind, journal_no AS voucher_no, journal_date::date AS dt, trim(journal_company_code) AS co, "
			+ "         NULL::text AS side, NULL::text AS acct, NULL::text AS sub, NULL::text AS cur, NULL::numeric AS rate, "
			+ "         NULL::numeric AS tc, NULL::numeric AS bc, NULL::numeric AS aed, NULL::text AS status, NULL::text AS narr, NULL::text AS pinv FROM journalvoucher_hdr "
			+ "  UNION ALL SELECT 'Payment', voucher_no, voucher_dt::date, trim(company_code), 'C', bank_acct, NULL, NULL, NULL, tc_amount, bc_amount, local_amt_aed, NULL, narration, NULL FROM cashbank_pay_hdr "
			+ "  UNION ALL SELECT 'Receipt', voucher_no, voucher_dt::date, trim(company_code), 'D', bank_acct, NULL, currency, NULL, tc_amount, bc_amount, local_amt_aed, NULL, narration, NULL FROM cashbank_receipt_hdr "
			+ "  UNION ALL SELECT 'Sales invoice', invoice_no, invoice_dt::date, trim(si_company_code), 'D', NULL, NULL, currency, exchange_rate, amttotal, total, amt_aed, status, NULL, NULL FROM singleinvoice_hdr "
			+ "  UNION ALL SELECT 'Purchase invoice', invoice_no, invoice_dt::date, trim(company_code), 'C', main_account_code, supplier, currency, exchange_rate, tc_amount, bc_amount, local_amt_aed, status, NULL, partyinvoice_no FROM purchase_invoice_hdr "
			+ "  UNION ALL SELECT 'General invoice', invoice_no, invoice_dt::date, trim(gi_company_code), 'D', main_account_code, NULL, currency, exchange_rate, tc_amount, bc_amount, local_amt_aed, NULL, NULL, NULL FROM generalinvoice_hdr "
			+ "  UNION ALL SELECT 'Credit note', creditnote_no, creditnote_date::date, trim(company_code), 'C', NULL, creditnote_account_head, creditnote_currency, creditnote_exchange_rate, tc_amount, bc_amount, local_amt_aed, NULL, NULL, NULL FROM creditnote_hdr "
			+ "  UNION ALL SELECT 'Debit note', debitnote_no, debitnote_date::date, trim(company_code), 'D', NULL, debitnote_account_head, debitnote_currency, debitnote_exchange_rate, tc_amount, bc_amount, local_amt_aed, NULL, NULL, NULL FROM debitnote_hdr "
			+ "  UNION ALL SELECT 'Purchase credit note', pur_creditnote_no, pur_creditnote_date::date, trim(pur_company_code), 'D', main_acct_head_code, pur_creditnote_acct_head, pur_creditnote_currency, pur_creditnote_rate, tc_amount, bc_amount, local_amt_aed, NULL, NULL, NULL FROM purchase_creditnote_hdr "
			+ "  UNION ALL SELECT 'Provisional invoice', invoice_no, invoice_dt::date, trim(company_code), 'C', main_account_code, supplier, currency, exchange_rate, tc_amount, bc_amount, local_amount, status, NULL, NULL FROM voyage_provi_alloc "
			+ "), scope AS ( "
			+ "  SELECT * FROM h WHERE co = ? AND dt BETWEEN TO_DATE(?,'DD/MM/YYYY') AND TO_DATE(?,'DD/MM/YYYY') "
			;

	/** What follows the choice of vouchers. */
	private static final String VOUCHER_BODY = ""
			+ "), l AS ( "
			+ "  SELECT s.kind, s.voucher_no, d.sl_no::bigint AS sl, CASE WHEN coalesce(d.journal_debit,0)<>0 OR coalesce(d.journal_debitusd,0)<>0 THEN 'D' ELSE 'C' END AS side, "
			+ "         d.journal_account_head AS acct, d.sub_account_code AS sub, d.journal_currency AS cur, d.journal_exchange_rate AS rate, "
			+ "         coalesce(d.journal_debit,0) AS tdr, coalesce(d.journal_credit,0) AS tcr, coalesce(d.journal_debitusd,0) AS bdr, coalesce(d.journal_creditusd,0) AS bcr, "
			+ "         greatest(abs(coalesce(d.local_debit_amt,0)),abs(coalesce(d.local_credit_amt,0))) AS aed, coalesce(nullif(trim(d.company),''), s.co) AS co, s.dt, d.journal_voyage AS voy, d.journal_narration AS narr, NULL::text AS pinv "
			+ "  FROM scope s JOIN journalvoucher_dtl d ON d.journal_no = s.voucher_no WHERE s.kind='Journal' "
			+ "  UNION ALL "
			+ "  SELECT s.kind, s.voucher_no, d.sl_no, 'D', d.acct_head, d.sub_account_code, d.currency, d.conversion_rate, coalesce(d.tc_amount,0), 0, coalesce(d.bc_amount,0), 0, "
			+ "         abs(coalesce(d.local_amt_aed,0)), coalesce(nullif(trim(d.company),''), s.co), s.dt, d.voyage_no, NULL, NULL "
			+ "  FROM scope s JOIN cashbank_pay_dtl d ON d.voucher_no = s.voucher_no WHERE s.kind='Payment' "
			+ "  UNION ALL "
			+ "  SELECT s.kind, s.voucher_no, d.sl_no, 'C', d.acct_head, d.sub_account_code, d.currency, d.conversion_rate, 0, coalesce(d.tc_amount,0), 0, coalesce(d.bc_amount,0), "
			+ "         abs(coalesce(d.local_amt_aed,0)), coalesce(nullif(trim(d.company),''), s.co), s.dt, d.voyage_no, NULL, NULL "
			+ "  FROM scope s JOIN cashbank_receipt_dtl d ON d.voucher_no = s.voucher_no WHERE s.kind='Receipt' "
			+ "  UNION ALL "
			+ "  SELECT s.kind, s.voucher_no, d.sl_no, 'C', d.particulars, NULL, s.cur, s.rate, 0, coalesce(d.amount,0), 0, coalesce(d.amount_usd,0), "
			+ "         abs(coalesce(d.amt_aed,0)), s.co, s.dt, NULL, NULL, NULL "
			+ "  FROM scope s JOIN singleinvoice_dtl d ON d.invoice_no = s.voucher_no WHERE s.kind='Sales invoice' "
			+ "  UNION ALL "
			+ "  SELECT s.kind, s.voucher_no, d.sl_no, 'D', d.act_name, d.sub_account_code, d.currency, d.exchange_rate, coalesce(d.tc_amount,0), 0, coalesce(d.bc_amount,0), 0, "
			+ "         abs(coalesce(d.local_amt_aed,0)), coalesce(nullif(trim(d.company),''), s.co), s.dt, d.voyage, NULL, NULL "
			+ "  FROM scope s JOIN purchase_invoice_dtl d ON d.purchase_inv_no = s.voucher_no WHERE s.kind='Purchase invoice' "
			+ "  UNION ALL "
			+ "  SELECT s.kind, s.voucher_no, d.sl_no, 'C', d.particulars, d.sub_account_code, s.cur, s.rate, 0, coalesce(d.tc_amount,0), 0, coalesce(d.bc_amount,0), "
			+ "         abs(coalesce(d.local_amt_aed,0)), coalesce(nullif(trim(d.company),''), s.co), s.dt, d.voyage, NULL, NULL "
			+ "  FROM scope s JOIN generalinvoice_dtl d ON d.invoice_no = s.voucher_no WHERE s.kind='General invoice' "
			+ "  UNION ALL "
			+ "  SELECT s.kind, s.voucher_no, d.creditnote_slno, 'D', d.creditnote_account_head, d.sub_account_code, d.creditnote_currency, d.creditnote_exchnage_rate, "
			+ "         coalesce(d.creditnote_amount,0), 0, coalesce(d.creditnote_amountusd,0), 0, abs(coalesce(d.local_amt_aed,0)), s.co, s.dt, NULL, NULL, NULL "
			+ "  FROM scope s JOIN creditnote_dtl d ON d.creditnote_no = s.voucher_no WHERE s.kind='Credit note' "
			+ "  UNION ALL "
			+ "  SELECT s.kind, s.voucher_no, d.debitnote_slno, 'C', d.debitnote_account_head, d.sub_account_code, d.debitnote_currency, d.debitnote_exchange_rate, "
			+ "         0, coalesce(d.debitnote_amount,0), 0, coalesce(d.debitnote_amountusd,0), abs(coalesce(d.local_amt_aed,0)), s.co, s.dt, NULL, NULL, NULL "
			+ "  FROM scope s JOIN debitnote_dtl d ON d.debitnote_no = s.voucher_no WHERE s.kind='Debit note' "
			+ "  UNION ALL "
			+ "  SELECT s.kind, s.voucher_no, d.pur_creditnote_slno, 'C', d.pur_creditnote_acct_head, d.sub_account_code, d.pur_creditnote_currency, d.pur_creditnote_rate, "
			+ "         0, coalesce(d.pur_creditnote_amount,0), 0, coalesce(d.pur_creditnote_amountusd,0), abs(coalesce(d.local_amt_aed,0)), coalesce(nullif(trim(d.company_code),''), s.co), s.dt, d.voyage, NULL, NULL "
			+ "  FROM scope s JOIN purchase_creditnote_dtl d ON d.pur_creditnote_no = s.voucher_no WHERE s.kind='Purchase credit note' "
			+ "  UNION ALL "
			+ "  SELECT s.kind, s.voucher_no, d.sl_no, CASE WHEN d.acct_code='10090030' THEN 'C' ELSE 'D' END, d.acct_code, d.sub_acct_code, d.currency, d.exchange_rate, "
			+ "         CASE WHEN d.acct_code='10090030' THEN 0 ELSE coalesce(d.tc_amount,0) END, CASE WHEN d.acct_code='10090030' THEN coalesce(d.tc_amount,0) ELSE 0 END, "
			+ "         CASE WHEN d.acct_code='10090030' THEN 0 ELSE coalesce(d.bc_amount,0) END, CASE WHEN d.acct_code='10090030' THEN coalesce(d.bc_amount,0) ELSE 0 END, "
			+ "         abs(coalesce(d.local_amount,0)), coalesce(nullif(trim(d.company),''), s.co), s.dt, d.voyage, NULL, NULL "
			+ "  FROM scope s JOIN voyage_provi_alloc_dtl d ON d.ia_no = s.voucher_no WHERE s.kind='Provisional invoice' "
			+ "  UNION ALL "
			+ "  SELECT kind, voucher_no, 0, side, acct, sub, cur, rate, "
			+ "         CASE WHEN side='D' THEN coalesce(tc,0) ELSE 0 END, CASE WHEN side='C' THEN coalesce(tc,0) ELSE 0 END, "
			+ "         CASE WHEN side='D' THEN coalesce(bc,0) ELSE 0 END, CASE WHEN side='C' THEN coalesce(bc,0) ELSE 0 END, "
			+ "         abs(coalesce(aed,0)), co, dt, NULL, narr, pinv "
			+ "  FROM scope WHERE kind <> 'Journal' "
			+ "), doc AS ( "
			+ "  SELECT kind, voucher_no, sl, count(*) AS n, min(side) AS side, min(acct) AS acct, min(sub) AS sub, min(cur) AS cur, min(rate)::numeric AS rate, "
			+ "         sum(tdr)::numeric AS tdr, sum(tcr)::numeric AS tcr, sum(bdr)::numeric AS bdr, sum(bcr)::numeric AS bcr, sum(aed)::numeric AS aed, min(co) AS co, min(dt) AS dt, min(voy) AS voy, min(narr) AS narr, min(pinv) AS pinv "
			+ "  FROM l GROUP BY kind, voucher_no, sl "
			+ "), gl AS ( "
			+ "  SELECT particulars AS voucher_no, coalesce(sl_no,0) AS sl, count(*) AS n, min(ledger_no) AS ledger_no, min(account_head) AS acct, min(sub_account_code) AS sub, "
			+ "         min(currency_code) AS cur, min(conversion_rate)::numeric AS rate, "
			+ "         sum(coalesce(local_debit,0))::numeric AS tdr, sum(coalesce(local_credit,0))::numeric AS tcr, sum(coalesce(debit,0))::numeric AS bdr, sum(coalesce(credit,0))::numeric AS bcr, "
			+ "         sum(coalesce(local_amt_debit_aed,0))::numeric AS adr, sum(coalesce(local_amt_credit_aed,0))::numeric AS acr, "
			+ "         min(trim(company_code)) AS co, min(ledger_dt::date) AS dt, min(voyage_code) AS voy, min(narration) AS narr, min(party_inv_no) AS pinv "
			+ "  FROM general_ledger WHERE particulars IN (SELECT voucher_no FROM scope) GROUP BY particulars, coalesce(sl_no,0) "
			+ "), posted AS ( "
			+ "  SELECT DISTINCT voucher_no FROM gl "
			+ "), pair AS ( "
			+ "  SELECT coalesce(d.kind, (SELECT x.kind FROM scope x WHERE x.voucher_no = g.voucher_no LIMIT 1)) AS kind, coalesce(d.voucher_no, g.voucher_no) AS voucher_no, coalesce(d.sl, g.sl) AS sl, "
			+ "         (d.voucher_no IS NULL) AS no_doc, (g.voucher_no IS NULL) AS no_gl, "
			+ "         d.side, d.acct AS d_acct, g.acct AS g_acct, d.sub AS d_sub, g.sub AS g_sub, d.cur AS d_cur, g.cur AS g_cur, d.rate AS d_rate, g.rate AS g_rate, "
			+ "         d.tdr AS d_tdr, g.tdr AS g_tdr, d.tcr AS d_tcr, g.tcr AS g_tcr, d.bdr AS d_bdr, g.bdr AS g_bdr, d.bcr AS d_bcr, g.bcr AS g_bcr, "
			+ "         d.aed AS d_aed, CASE WHEN d.side='D' THEN g.adr ELSE g.acr END AS g_aed, d.co AS d_co, g.co AS g_co, coalesce(d.dt, (SELECT x.dt FROM scope x WHERE x.voucher_no = g.voucher_no LIMIT 1)) AS d_dt, g.dt AS g_dt, "
			+ "         d.voy AS d_voy, g.voy AS g_voy, d.narr AS d_narr, g.narr AS g_narr, d.pinv AS d_pinv, g.pinv AS g_pinv, d.n AS d_n, g.n AS g_n, g.ledger_no "
			+ "  FROM doc d "
			+ "  FULL JOIN gl g ON g.voucher_no = d.voucher_no AND g.sl = d.sl "
			+ "  WHERE coalesce(d.voucher_no, g.voucher_no) IN (SELECT voucher_no FROM posted) "
			+ "), diff AS ( "
			+ "  SELECT p.kind, p.voucher_no, p.sl, p.d_dt, f.field, f.doc_value, f.gl_value, p.d_n, p.g_n "
			+ "  FROM pair p CROSS JOIN LATERAL (VALUES "
			+ "    ('Line missing in ledger', CASE WHEN p.no_gl AND abs(coalesce(p.d_bdr,0))+abs(coalesce(p.d_bcr,0))+abs(coalesce(p.d_tdr,0))+abs(coalesce(p.d_tcr,0))>0 "
			+ "        THEN p.d_acct||' '||round(coalesce(p.d_bdr,0)+coalesce(p.d_bcr,0),2)||' USD' END, NULL::text), "
			+ "    ('Extra line in ledger', NULL, CASE WHEN p.no_doc AND abs(p.g_bdr)+abs(p.g_bcr)+abs(p.g_tdr)+abs(p.g_tcr)>0 THEN p.g_acct||' '||round(p.g_bdr+p.g_bcr,2)||' USD' END), "
			+ "    ('TC amount', CASE WHEN NOT p.no_gl AND NOT p.no_doc AND (abs(p.d_tdr-p.g_tdr)>0.05 OR abs(p.d_tcr-p.g_tcr)>0.05) THEN round(p.d_tdr,2)||' Dr / '||round(p.d_tcr,2)||' Cr' END, "
			+ "        CASE WHEN NOT p.no_gl AND NOT p.no_doc AND (abs(p.d_tdr-p.g_tdr)>0.05 OR abs(p.d_tcr-p.g_tcr)>0.05) THEN round(p.g_tdr,2)||' Dr / '||round(p.g_tcr,2)||' Cr' END), "
			+ "    ('USD amount', CASE WHEN NOT p.no_gl AND NOT p.no_doc AND (abs(p.d_bdr-p.g_bdr)>0.05 OR abs(p.d_bcr-p.g_bcr)>0.05) THEN round(p.d_bdr,2)||' Dr / '||round(p.d_bcr,2)||' Cr' END, "
			+ "        CASE WHEN NOT p.no_gl AND NOT p.no_doc AND (abs(p.d_bdr-p.g_bdr)>0.05 OR abs(p.d_bcr-p.g_bcr)>0.05) THEN round(p.g_bdr,2)||' Dr / '||round(p.g_bcr,2)||' Cr' END), "
			+ "    ('AED amount', CASE WHEN NOT p.no_gl AND NOT p.no_doc AND p.d_aed<>0 AND p.d_co NOT IN ('C0029','C0033') AND abs(p.d_aed-abs(p.g_aed))>1 AND abs(abs(p.g_aed)-abs(p.d_bdr+p.d_bcr)*3.6725)>1 THEN round(p.d_aed,2)::text END, "
			+ "        CASE WHEN NOT p.no_gl AND NOT p.no_doc AND p.d_aed<>0 AND p.d_co NOT IN ('C0029','C0033') AND abs(p.d_aed-abs(p.g_aed))>1 AND abs(abs(p.g_aed)-abs(p.d_bdr+p.d_bcr)*3.6725)>1 THEN round(abs(p.g_aed),2)::text END), "
			+ "    ('Account', CASE WHEN NOT p.no_gl AND NOT p.no_doc AND nullif(trim(p.d_acct),'') IS NOT NULL AND trim(p.d_acct) IS DISTINCT FROM trim(p.g_acct) THEN p.d_acct END, "
			+ "        CASE WHEN NOT p.no_gl AND NOT p.no_doc AND nullif(trim(p.d_acct),'') IS NOT NULL AND trim(p.d_acct) IS DISTINCT FROM trim(p.g_acct) THEN p.g_acct END), "
			+ "    ('Sub account', CASE WHEN NOT p.no_gl AND NOT p.no_doc AND nullif(trim(p.d_sub),'') IS NOT NULL AND trim(p.d_sub) IS DISTINCT FROM trim(p.g_sub) THEN p.d_sub END, "
			+ "        CASE WHEN NOT p.no_gl AND NOT p.no_doc AND nullif(trim(p.d_sub),'') IS NOT NULL AND trim(p.d_sub) IS DISTINCT FROM trim(p.g_sub) THEN coalesce(p.g_sub,'(blank)') END), "
			+ "    ('Currency', CASE WHEN NOT p.no_gl AND NOT p.no_doc AND nullif(trim(p.d_cur),'') IS NOT NULL AND upper(trim(p.d_cur)) IS DISTINCT FROM upper(trim(p.g_cur)) THEN p.d_cur END, "
			+ "        CASE WHEN NOT p.no_gl AND NOT p.no_doc AND nullif(trim(p.d_cur),'') IS NOT NULL AND upper(trim(p.d_cur)) IS DISTINCT FROM upper(trim(p.g_cur)) THEN coalesce(p.g_cur,'(blank)') END), "
			+ "    ('Exchange rate', CASE WHEN NOT p.no_gl AND NOT p.no_doc AND p.d_rate IS NOT NULL AND abs(p.d_rate-coalesce(p.g_rate,0))>0.0001 THEN p.d_rate::text END, "
			+ "        CASE WHEN NOT p.no_gl AND NOT p.no_doc AND p.d_rate IS NOT NULL AND abs(p.d_rate-coalesce(p.g_rate,0))>0.0001 THEN coalesce(p.g_rate::text,'(blank)') END), "
			+ "    ('Date', CASE WHEN NOT p.no_gl AND p.d_dt IS DISTINCT FROM p.g_dt THEN to_char(p.d_dt,'DD/MM/YYYY') END, "
			+ "        CASE WHEN NOT p.no_gl AND p.d_dt IS DISTINCT FROM p.g_dt THEN to_char(p.g_dt,'DD/MM/YYYY') END), "
			+ "    ('Company', CASE WHEN NOT p.no_gl AND NOT p.no_doc AND p.d_co IS DISTINCT FROM p.g_co THEN p.d_co END, "
			+ "        CASE WHEN NOT p.no_gl AND NOT p.no_doc AND p.d_co IS DISTINCT FROM p.g_co THEN coalesce(p.g_co,'(blank)') END), "
			+ "    ('Voyage', CASE WHEN NOT p.no_gl AND NOT p.no_doc AND nullif(trim(p.d_voy),'') IS NOT NULL AND trim(p.d_voy) IS DISTINCT FROM trim(p.g_voy) THEN p.d_voy END, "
			+ "        CASE WHEN NOT p.no_gl AND NOT p.no_doc AND nullif(trim(p.d_voy),'') IS NOT NULL AND trim(p.d_voy) IS DISTINCT FROM trim(p.g_voy) THEN coalesce(p.g_voy,'(blank)') END), "
			+ "    ('Narration', CASE WHEN NOT p.no_gl AND NOT p.no_doc AND nullif(trim(p.d_narr),'') IS NOT NULL AND trim(p.d_narr) IS DISTINCT FROM trim(p.g_narr) THEN p.d_narr END, "
			+ "        CASE WHEN NOT p.no_gl AND NOT p.no_doc AND nullif(trim(p.d_narr),'') IS NOT NULL AND trim(p.d_narr) IS DISTINCT FROM trim(p.g_narr) THEN coalesce(nullif(p.g_narr,''),'(blank)') END), "
			+ "    ('Supplier invoice no', CASE WHEN NOT p.no_gl AND NOT p.no_doc AND nullif(trim(p.d_pinv),'') IS NOT NULL AND trim(p.d_pinv) IS DISTINCT FROM trim(p.g_pinv) THEN p.d_pinv END, "
			+ "        CASE WHEN NOT p.no_gl AND NOT p.no_doc AND nullif(trim(p.d_pinv),'') IS NOT NULL AND trim(p.d_pinv) IS DISTINCT FROM trim(p.g_pinv) THEN coalesce(nullif(p.g_pinv,''),'(blank)') END) "
			+ "  ) AS f(field, doc_value, gl_value) "
			+ "  WHERE f.doc_value IS NOT NULL OR f.gl_value IS NOT NULL "
			+ "  UNION ALL "
			+ "  SELECT x.kind, x.voucher_no, NULL, x.dt, 'Not posted to ledger', count(*)||' line(s), '||round(sum(x.bdr)::numeric,2)||' USD debit', NULL, NULL, NULL "
			+ "  FROM l x "
			+ "  WHERE x.voucher_no NOT IN (SELECT voucher_no FROM posted) "
			+ "  GROUP BY x.kind, x.voucher_no, x.dt "
			+ "  HAVING sum(abs(x.bdr)+abs(x.bcr)+abs(x.tdr)+abs(x.tcr)) > 0 "
			+ "  UNION ALL "
			+ "  SELECT 'Ledger entry', g.particulars, NULL, min(g.ledger_dt::date), 'No voucher for this entry', NULL, "
			+ "         count(*)||' line(s), '||round(sum(coalesce(g.debit,0))::numeric,2)||' USD debit', NULL, NULL "
			+ "  FROM general_ledger g "
			+ "  WHERE trim(g.company_code) = ? AND g.ledger_dt::date BETWEEN TO_DATE(?,'DD/MM/YYYY') AND TO_DATE(?,'DD/MM/YYYY') AND g.particulars NOT LIKE 'SET%' "
			+ "    AND g.particulars NOT IN (SELECT voucher_no FROM h WHERE voucher_no IS NOT NULL) "
			+ "    AND g.particulars NOT IN ( "
			+ "          SELECT voucher_no AS no FROM overduefreight_hdr WHERE voucher_no IS NOT NULL UNION ALL SELECT voucher_no FROM remittance_paid_hdr WHERE voucher_no IS NOT NULL "
			+ "          UNION ALL SELECT voucher_no FROM remittance_rpt_hdr WHERE voucher_no IS NOT NULL UNION ALL SELECT invoice_no FROM miscinvoice_hdr WHERE invoice_no IS NOT NULL "
			+ "          UNION ALL SELECT invoice_no FROM phc_invoice_hdr WHERE invoice_no IS NOT NULL UNION ALL SELECT invoice_no FROM safeen_invoice_hdr WHERE invoice_no IS NOT NULL "
			+ "          UNION ALL SELECT invoice_no FROM safeen_phc_invoice_hdr WHERE invoice_no IS NOT NULL UNION ALL SELECT invoice_no FROM safeen_sin_invoice_hdr WHERE invoice_no IS NOT NULL "
			+ "          UNION ALL SELECT invoice_no FROM safeen_sin_generalinvoice_hdr WHERE invoice_no IS NOT NULL UNION ALL SELECT safeen_creditnote_no FROM safeen_creditnote_hdr WHERE safeen_creditnote_no IS NOT NULL "
			+ "          UNION ALL SELECT creditnote_no FROM safeen_sin_creditnote_hdr WHERE creditnote_no IS NOT NULL) "
			+ "  GROUP BY g.particulars "
			+ ") "
			;

	private static final String VOUCHER_CTE = VOUCHER_HEAD + VOUCHER_BODY;

	/** The differences for the screen. Parameters: company, from, to, company, from, to. */
	public static final String VOUCHER_VS_LEDGER = VOUCHER_CTE
			// the ledger line's own figures go along, to work out the standard value of each difference
			+ "SELECT v.*, p.g_bdr AS bc_dr, p.g_bcr AS bc_cr, p.g_tdr AS tc_dr, p.g_tcr AS tc_cr, p.g_rate::text AS rate, "
			+ " p.g_cur AS currency_code, p.g_acct AS account_head, "
			+ " (SELECT m.acct_currency FROM account_head_master m WHERE m.acct_head_code = p.g_acct LIMIT 1) AS account_currency "
			+ "FROM (SELECT kind, voucher_no, sl, d_dt, to_char(d_dt,'DD/MM/YYYY') AS ledger_date, field, doc_value, gl_value, "
			// a TC corrected here in the ledger only: the screen offers to copy it into the voucher
			+ " (field = 'TC amount' AND EXISTS (SELECT 1 FROM finance_control_fix_log x "
			+ "   JOIN general_ledger g ON g.ledger_no = x.ledger_no AND g.particulars = x.voucher_no "
			+ "   WHERE x.voucher_no = diff.voucher_no AND coalesce(g.sl_no,0) = diff.sl AND x.fix_type = 'TC' AND x.undone_at IS NULL)) AS fixed_here, "
			// one voucher line against one ledger line, so that either side can take the other's value
			+ " coalesce(d_n = 1 AND g_n = 1, false) AS paired, "
			// whether the voucher's value can be copied into one ledger line
			+ " coalesce(d_n = 1 AND g_n = 1 AND field IN ('TC amount','USD amount','AED amount','Account','Sub account','Currency', "
			+ "   'Exchange rate','Date','Narration','Supplier invoice no') AND coalesce(doc_value,'') NOT LIKE '%NaN%', false) AS can_use "
			+ "FROM diff) v LEFT JOIN pair p ON p.voucher_no = v.voucher_no AND p.sl = v.sl "
			+ "ORDER BY v.d_dt, v.voucher_no, v.sl, v.field ";

	/*
	 * One kind of difference on one voucher, with the voucher's own values as text (an amount may be NaN).
	 * Parameters: company, from, to, company, from, to, voucher, field.
	 */
	private static final String PAIR_COLUMNS = " p.sl, p.ledger_no, p.g_co, p.side, p.d_n, p.g_n, p.d_tdr::text AS d_tdr, p.d_tcr::text AS d_tcr, "
			+ " p.d_bdr::text AS d_bdr, p.d_bcr::text AS d_bcr, p.d_aed::text AS d_aed, p.d_acct, p.d_sub, p.d_cur, "
			+ " p.d_rate::text AS d_rate, p.d_dt::text AS d_dt, p.d_narr, p.d_pinv ";

	/*
	 * The voucher and ledger lines side by side, of the named vouchers only: the list of differences is not worked
	 * out again, which takes minutes on a full year. Parameters: company, from, to, vouchers joined by "|",
	 * company, from, to.
	 */
	public static final String VOUCHER_PAIRS = VOUCHER_HEAD + " AND voucher_no = ANY(string_to_array(?, '|')) "
			+ VOUCHER_BODY + "SELECT p.voucher_no," + PAIR_COLUMNS + "FROM pair p";

	public static final String VOUCHER_ROWS = VOUCHER_CTE
			+ "SELECT" + PAIR_COLUMNS
			+ "FROM diff x JOIN pair p ON p.voucher_no = x.voucher_no AND p.sl = x.sl "
			+ "WHERE x.voucher_no = ? AND x.field = ? ORDER BY p.sl";

	/** The stored line, locked. Parameters: ledger no, voucher, company. */
	public static final String LEDGER_LINE = "SELECT coalesce(sl_no,0) AS sl, account_head, sub_group_code, sub_account_code, currency_code, "
			+ " conversion_rate::text AS rate, ledger_dt::text AS dt, narration, party_inv_no, reconciliation_state, "
			+ " coalesce(debit,0) AS bc_dr, coalesce(credit,0) AS bc_cr, coalesce(local_debit,0) AS tc_dr, coalesce(local_credit,0) AS tc_cr, "
			+ " coalesce(local_amt_debit_aed,0) AS aed_dr, coalesce(local_amt_credit_aed,0) AS aed_cr "
			+ " FROM general_ledger WHERE ledger_no = ? AND particulars = ? AND trim(company_code) = ? FOR UPDATE";

	/*
	 * Keeping the voucher in step with a ledger fix. Updating a voucher line makes its posting triggers delete
	 * the ledger line and write a new one without, for example, the reconciliation mark. So the voucher's ledger
	 * lines are saved first and put back exactly afterwards.
	 */
	/** Trade creditor lines with no supplier, and bank or cash lines in a currency other than the account's. */
	private static final String PARTY_HEAD = "SELECT * FROM (SELECT g.ledger_no, g.particulars AS voucher_no, coalesce(g.sl_no,0) AS sl, "
			+ " to_char(g.ledger_dt,'DD/MM/YYYY') AS ledger_date, g.ledger_dt AS dt, g.account_head, a.acct_head_name AS account_name, "
			+ " upper(trim(coalesce(g.currency_code,''))) AS currency, upper(trim(coalesce(a.acct_currency,''))) AS account_currency, "
			+ " coalesce(g.local_debit,0) AS tc_dr, coalesce(g.local_credit,0) AS tc_cr, coalesce(g.debit,0) AS bc_dr, coalesce(g.credit,0) AS bc_cr, "
			+ " coalesce(g.local_amt_debit_aed,0) AS aed_dr, coalesce(g.local_amt_credit_aed,0) AS aed_cr, g.narration, "
			+ " CASE WHEN g.account_head = '20010001' AND trim(coalesce(g.sub_account_code,'')) = '' THEN 'supplier' "
			+ "  WHEN (g.account_head LIKE '1002%' OR g.account_head LIKE '1003%') AND trim(coalesce(g.currency_code,'')) <> '' "
			+ "   AND trim(coalesce(a.acct_currency,'')) <> '' AND upper(trim(g.currency_code)) <> upper(trim(a.acct_currency)) THEN 'bank' END AS party_issue "
			+ " FROM general_ledger g LEFT JOIN LATERAL (SELECT m.acct_head_name, m.acct_currency FROM account_head_master m "
			+ "   WHERE m.acct_head_code = g.account_head LIMIT 1) a ON true "
			+ " WHERE trim(g.company_code) = ? AND (g.account_head = '20010001' OR g.account_head LIKE '1002%' OR g.account_head LIKE '1003%') AND ";

	/** Parameters: company, from, to. The day before From is taken too: opening balances are dated there. */
	public static final String PARTY_LINES = PARTY_HEAD
			+ " g.ledger_dt::date BETWEEN TO_DATE(?,'DD/MM/YYYY') - 1 AND TO_DATE(?,'DD/MM/YYYY')) x "
			+ " WHERE party_issue IS NOT NULL ORDER BY party_issue, account_head, dt, voucher_no, sl";

	/** Parameters: company, ledger number, voucher, account. */
	public static final String PARTY_LINE = PARTY_HEAD + " g.ledger_no = ? AND g.particulars = ? AND g.account_head = ?) x WHERE party_issue IS NOT NULL";

	public static final String SUPPLIERS = "SELECT trim(acct_head_code) AS code, trim(vendor_name) AS name FROM vendor_master "
			+ " WHERE trim(coalesce(acct_head_code,'')) <> '' ORDER BY 2, 1";

	/** The last day the company's accounts are closed up to, as yyyy-mm-dd. */
	public static final String CLOSED_UP_TO = "SELECT to_char(max(todate),'YYYY-MM-DD') FROM closing_account WHERE trim(company_code) = ?";

	public static final String ACCOUNT_CURRENCY = "SELECT upper(trim(coalesce(acct_currency,''))) FROM account_head_master WHERE acct_head_code = ? LIMIT 1";

	public static final String LEDGER_SNAPSHOT = "SELECT row_to_json(g)::text FROM general_ledger g WHERE particulars = ? ORDER BY ledger_no";

	public static final String LEDGER_DELETE = "DELETE FROM general_ledger WHERE particulars = ?";

	public static final String LEDGER_INSERT = "INSERT INTO general_ledger SELECT * FROM json_populate_record(NULL::general_ledger, CAST(? AS json))";

	/** Parameters: voucher, line. */
	public static final String LEDGER_TOTALS = "SELECT coalesce(sum(local_debit),0) AS tc_dr, coalesce(sum(local_credit),0) AS tc_cr, "
			+ " coalesce(sum(local_amt_debit_aed),0) AS aed_dr, coalesce(sum(local_amt_credit_aed),0) AS aed_cr, "
			+ " coalesce(sum(debit),0) AS bc_dr, coalesce(sum(credit),0) AS bc_cr "
			+ " FROM general_ledger WHERE particulars = ? AND coalesce(sl_no,0) = ?";

	/**
	 * Receipts and payments whose allocated invoices do not add up to the BC amount of the party's lines. Only
	 * allocated parties are looked at. A receipt records the account the invoices were allocated on; a payment does
	 * not, so the party's Trade Creditors lines are taken, or failing those every line except inter company ones.
	 * Parameters: company, from date, to date.
	 */
	public static final String ALLOCATION_MISMATCH = "WITH h AS ( "
			+ "  SELECT 'Receipt' AS kind, voucher_no, voucher_dt::date AS dt, trim(company_code) AS co FROM cashbank_receipt_hdr "
			+ "  UNION ALL SELECT 'Payment', voucher_no, voucher_dt::date, trim(company_code) FROM cashbank_pay_hdr), "
			+ "a AS ( "
			+ "  SELECT 'Receipt' AS kind, receipt_voucher_no AS voucher_no, trim(acct_head) AS party, trim(coalesce(acct_head_code,'')) AS code, invoice, coalesce(rcd_amt_usd,0)::numeric AS usd FROM cb_receipt_invoice_dtl "
			+ "  UNION ALL SELECT 'Payment', payment_voucher_no, trim(acct_head), '', invoice, coalesce(rcd_amt_usd,0)::numeric FROM cb_payment_invoice_dtl), "
			+ "al AS MATERIALIZED ( "
			+ "  SELECT a.kind, a.voucher_no, a.party, a.code, h.dt, sum(a.usd) AS allocated, count(*) AS invoices, string_agg(a.invoice, ', ' ORDER BY a.invoice) AS invoice_list "
			+ "  FROM a JOIN h ON h.kind = a.kind AND h.voucher_no = a.voucher_no "
			+ "  WHERE h.co = ? AND h.dt BETWEEN TO_DATE(?,'DD/MM/YYYY') AND TO_DATE(?,'DD/MM/YYYY') "
			+ "  GROUP BY a.kind, a.voucher_no, a.party, a.code, h.dt), "
			+ "d AS MATERIALIZED ( "
			+ "  SELECT 'Receipt' AS kind, voucher_no, sl_no, trim(coalesce(sub_account_code,'')) AS party, trim(acct_head) AS acct, coalesce(bc_amount,0)::numeric AS bc FROM cashbank_receipt_dtl WHERE voucher_no IN (SELECT voucher_no FROM al) "
			+ "  UNION ALL SELECT 'Payment', voucher_no, sl_no, trim(coalesce(sub_account_code,'')), trim(acct_head), coalesce(bc_amount,0)::numeric FROM cashbank_pay_dtl WHERE voucher_no IN (SELECT voucher_no FROM al)), "
			+ "m AS ( "
			+ "  SELECT al.*, d.sl_no, d.acct, d.bc, "
			+ "         CASE WHEN al.code <> '' THEN d.acct = al.code "
			+ "              WHEN bool_or(d.acct = '20010001') OVER (PARTITION BY al.kind, al.voucher_no, al.party) THEN d.acct = '20010001' "
			+ "              ELSE d.acct NOT LIKE '2008%' END AS counts "
			+ "  FROM al LEFT JOIN d ON d.kind = al.kind AND d.voucher_no = al.voucher_no AND d.party = al.party) "
			+ "SELECT kind, voucher_no, party, to_char(dt,'DD/MM/YYYY') AS ledger_date, "
			+ " string_agg(DISTINCT acct, ', ') FILTER (WHERE counts) AS account_head, "
			+ " string_agg(sl_no::text, ', ' ORDER BY sl_no) FILTER (WHERE counts) AS line_nos, "
			+ " coalesce(sum(bc) FILTER (WHERE counts),0) AS line_bc, allocated, "
			+ " coalesce(sum(bc) FILTER (WHERE counts),0) - allocated AS difference, invoices, invoice_list "
			+ "FROM m GROUP BY kind, voucher_no, party, code, dt, allocated, invoices, invoice_list "
			+ "HAVING abs(coalesce(sum(bc) FILTER (WHERE counts),0) - allocated) > 1 "
			+ "ORDER BY abs(coalesce(sum(bc) FILTER (WHERE counts),0) - allocated) DESC, voucher_no";

	/** The currencies of each voucher's ledger lines, "AED, USD". */
	public static final String VOUCHER_CURRENCIES = "SELECT particulars AS no, string_agg(DISTINCT trim(currency_code), ', ' ORDER BY trim(currency_code)) AS currencies "
			+ "FROM general_ledger WHERE particulars IN (:vouchers) AND trim(currency_code) <> '' GROUP BY particulars";

	/** Every voucher number with the screen it was entered on. */
	private static final String VOUCHER_NUMBERS = " SELECT 'Journal' AS kind, journal_no AS no FROM journalvoucher_hdr "
			+ " UNION ALL SELECT 'Payment', voucher_no FROM cashbank_pay_hdr "
			+ " UNION ALL SELECT 'Receipt', voucher_no FROM cashbank_receipt_hdr "
			+ " UNION ALL SELECT 'Sales invoice', invoice_no FROM singleinvoice_hdr "
			+ " UNION ALL SELECT 'Purchase invoice', invoice_no FROM purchase_invoice_hdr "
			+ " UNION ALL SELECT 'General invoice', invoice_no FROM generalinvoice_hdr "
			+ " UNION ALL SELECT 'Credit note', creditnote_no FROM creditnote_hdr "
			+ " UNION ALL SELECT 'Debit note', debitnote_no FROM debitnote_hdr "
			+ " UNION ALL SELECT 'Purchase credit note', pur_creditnote_no FROM purchase_creditnote_hdr "
			+ " UNION ALL SELECT 'Provisional invoice', invoice_no FROM voyage_provi_alloc";

	/** Which kind of voucher a number belongs to. */
	public static final String VOUCHER_KIND = "SELECT kind FROM (" + VOUCHER_NUMBERS + ") v WHERE no = ? LIMIT 1";

	/** The kinds of a list of vouchers. */
	public static final String VOUCHER_KINDS = "SELECT no, kind FROM (" + VOUCHER_NUMBERS + ") v WHERE no IN (:vouchers)";

	/** A line of the user's company whose TC was corrected on this screen. Parameters: voucher, line, company. */
	public static final String SCREEN_TC_FIX = "SELECT g.ledger_no, g.account_head FROM finance_control_fix_log x "
			+ " JOIN general_ledger g ON g.ledger_no = x.ledger_no AND g.particulars = x.voucher_no "
			+ " WHERE x.voucher_no = ? AND coalesce(g.sl_no,0) = ? AND trim(g.company_code) = ? AND x.fix_type = 'TC' "
			+ " AND x.undone_at IS NULL LIMIT 1";

	public static final String VOUCHER_BALANCE = "SELECT coalesce(sum(debit),0) - coalesce(sum(credit),0) FROM general_ledger WHERE particulars = ?";

	public static final String SUB_GROUP = "SELECT subgroup_acct_code FROM account_head_master WHERE acct_head_code = ? LIMIT 1";

	/** Marks a point inside the transaction that one voucher change can be taken back to. */
	public static final String SAVEPOINT = "SAVEPOINT control_tower_voucher";

	public static final String ROLLBACK_TO_SAVEPOINT = "ROLLBACK TO SAVEPOINT control_tower_voucher";

	public static final String LOCK_VOUCHER = "SELECT ledger_no FROM general_ledger WHERE particulars = ? FOR UPDATE";

	private static final String LINE_KEY = " WHERE ledger_no = ? AND particulars = ? AND account_head = ? AND trim(company_code) = ?";

	public static final String UPDATE_AED = "UPDATE general_ledger SET local_amt_debit_aed = ?, local_amt_credit_aed = ?" + LINE_KEY;

	public static final String UPDATE_TC = "UPDATE general_ledger SET local_debit = ?, local_credit = ?" + LINE_KEY;

	public static final String UPDATE_BC = "UPDATE general_ledger SET debit = ?, credit = ?" + LINE_KEY;

	public static final String UPDATE_ACCOUNT = "UPDATE general_ledger SET account_head = ?, sub_group_code = ?" + LINE_KEY;

	public static final String UPDATE_SUB_ACCOUNT = "UPDATE general_ledger SET sub_account_code = ?" + LINE_KEY;

	public static final String UPDATE_CURRENCY = "UPDATE general_ledger SET currency_code = ?" + LINE_KEY;

	public static final String UPDATE_RATE = "UPDATE general_ledger SET conversion_rate = CAST(? AS numeric)" + LINE_KEY;

	public static final String UPDATE_DATE = "UPDATE general_ledger SET ledger_dt = CAST(? AS timestamp)" + LINE_KEY;

	public static final String UPDATE_NARRATION = "UPDATE general_ledger SET narration = ?" + LINE_KEY;

	public static final String UPDATE_SUPPLIER_INV = "UPDATE general_ledger SET party_inv_no = ?" + LINE_KEY;

	public static final String INSERT_LOG = "INSERT INTO finance_control_fix_log (batch_id, company_code, ledger_no, voucher_no, account_head, "
			+ " fix_type, old_debit, old_credit, new_debit, new_credit, old_value, new_value, reason, fixed_by) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String HISTORY = "SELECT batch_id, voucher_no, account_head, ledger_no, fix_type, old_debit, old_credit, new_debit, new_credit, old_value, new_value, "
			+ " reason, fixed_by, to_char(fixed_at,'DD/MM/YYYY HH24:MI') AS fixed_at, undone_by, to_char(undone_at,'DD/MM/YYYY HH24:MI') AS undone_at "
			+ " FROM finance_control_fix_log WHERE company_code = ? ORDER BY fix_id DESC LIMIT 3000";

	public static final String BATCH_TO_UNDO = "SELECT fix_id, ledger_no, voucher_no, account_head, company_code, fix_type, old_debit, old_credit, new_debit, new_credit, old_value, new_value "
			+ " FROM finance_control_fix_log WHERE batch_id = ? AND undone_at IS NULL "
			+ " AND batch_id IN (SELECT batch_id FROM finance_control_fix_log WHERE company_code = ?) ORDER BY fix_id DESC FOR UPDATE";

	public static final String MARK_UNDONE = "UPDATE finance_control_fix_log SET undone_by = ?, undone_at = now() WHERE fix_id = ?";
}
