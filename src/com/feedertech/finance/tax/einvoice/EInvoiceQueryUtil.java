package com.feedertech.finance.tax.einvoice;

/**
 * E-Invoice Export : every query returns one row per charge line, with the VAT
 * posted for that line beside it, under the same column names
 * (see {@link EInvoiceLineBean}).
 */
public final class EInvoiceQueryUtil {

	private EInvoiceQueryUtil() {
	}

	/** VAT accounts; a detail row on one of these is the VAT of the charge above it. */
	private static final String OUTPUT_VAT = " ('20020023','20020024','20020025','20020026','20020028','10090028') ";

	private static final String INPUT_VAT = " ('10090022','10090023','10090024','10090025','10090026','10090027','10090028') ";

	/** A UAE TRN: 15 digits starting with 1. */
	private static final String IS_TRN = " ~ '^1[0-9]{14}$' ";

	/**
	 * VAT numbers of the customer master (mlo_master), per company name and
	 * country. Where a company is there with several different numbers, none is
	 * taken.
	 */
	private static final String CUSTOMER_VAT = "with customer_vat as (select name_key, country_id, "
			+ "case when count(distinct vat) filter (where vat " + IS_TRN + ") = 1 "
			+ "  then min(vat) filter (where vat " + IS_TRN + ") end as trn, "
			+ "case when count(distinct vat) = 1 then min(vat) end as only_vat "
			+ "from (select regexp_replace(upper(mlo_name), '[^A-Z0-9]', '', 'g') as name_key, "
			+ "  mlo_country_id as country_id, nullif(regexp_replace(vat_no, '[ -]', '', 'g'), '') as vat "
			+ "  from mlo_master) m group by name_key, country_id) ";

	private static final String PAYER_JOINS = "left join country_master c on c.country_id = p.payer_country_id "
			+ "left join customer_vat cv on cv.country_id = p.payer_country_id "
			+ "  and cv.name_key = regexp_replace(upper(p.payer_name), '[^A-Z0-9]', '', 'g') ";

	/** The buyer is the payer: VAT number from the payer master, else the same company in the customer master. */
	private static final String PAYER_COLUMNS = " cu.mlo_name as customer_name, cv.trn as customer_trn, "
			+ "p.payer_code as party_code, p.payer_name as party_name, "
			+ "p.payer_address as party_address, c.country_name as party_country, "
			+ "case when regexp_replace(p.vat_no, '[ -]', '', 'g') " + IS_TRN + " then p.vat_no "
			+ "  else coalesce(cv.trn, nullif(trim(p.vat_no), ''), cv.only_vat) end as party_vat_no, "
			+ "p.tin as party_tin, p.city_name as party_city, p.state_code as party_state, "
			+ "p.mlo_city as party_area, cast(null as varchar) as party_bank_account, ";

	private static final String IN_PERIOD = " >= to_date(:fromDate, 'DD/MM/YYYY') ";

	private static final String UP_TO = " < to_date(:toDate, 'DD/MM/YYYY') + 1 ";

	private static final String FREIGHT_INVOICES = "select 1 as source_order, 'Freight Invoice' as doc_source, "
			+ "h.invoice_no as erp_no, h.invoice_no as doc_no, h.invoice_dt as sort_date, "
			+ "to_char(h.invoice_dt, 'DD/MM/YYYY') as doc_date, "
			+ "to_char(h.invoice_dt + p.credit_days * interval '1 day', 'DD/MM/YYYY') as due_date, "
			+ "h.currency, h.exchange_rate, "
			+ "coalesce(h.issuer_profile, get_invoice_issuer_profile(h.created_by)) as profile_code, " + PAYER_COLUMNS
			+ "cast(null as varchar) as remarks, cast(null as varchar) as preceding_no, cast(null as varchar) as preceding_date, true as verified, "
			+ "d.sl_no as line_no, a.acct_head_name as head_name, "
			+ "(select 'Voyage ' || string_agg(distinct b.voyage, ', ') from singleinvoice_bl_dtl b "
			+ "  where b.invoice_no = h.invoice_no) as line_text, "
			+ "d.amount as line_amount, v.particulars as vat_account, v.amount as vat_amount "
			+ "from singleinvoice_hdr h " + "join singleinvoice_dtl d on d.invoice_no = h.invoice_no "
			+ "left join mlo_master cu on cu.acct_head_code = h.customer "
			+ "left join payer_master p on p.acct_head_code = h.agent "
			+ PAYER_JOINS
			+ "left join account_head_master a on a.acct_head_code = d.particulars "
			+ "left join lateral (select x.particulars, x.amount from singleinvoice_dtl x "
			+ "  where x.invoice_no = d.invoice_no and x.sl_no > d.sl_no and x.description = d.particulars "
			+ "  and x.particulars in " + OUTPUT_VAT + " order by x.sl_no limit 1) v on true "
			+ "where h.si_company_code = :companyCode and h.invoice_dt " + IN_PERIOD + " and h.invoice_dt " + UP_TO
			+ " and d.particulars not in " + OUTPUT_VAT;

	private static final String GENERAL_INVOICES = "select 2 as source_order, 'General Invoice' as doc_source, "
			+ "h.invoice_no as erp_no, h.invoice_no as doc_no, h.invoice_dt as sort_date, "
			+ "to_char(h.invoice_dt, 'DD/MM/YYYY') as doc_date, "
			+ "to_char(h.invoice_dt + p.credit_days * interval '1 day', 'DD/MM/YYYY') as due_date, "
			+ "h.currency, h.exchange_rate, get_invoice_issuer_profile(h.created_by) as profile_code, " + PAYER_COLUMNS
			+ "cast(null as varchar) as remarks, cast(null as varchar) as preceding_no, cast(null as varchar) as preceding_date, "
			+ "coalesce(h.is_verified, false) as verified, "
			+ "d.sl_no as line_no, a.acct_head_name as head_name, d.description as line_text, "
			+ "d.tc_amount as line_amount, v.particulars as vat_account, v.tc_amount as vat_amount "
			+ "from generalinvoice_hdr h " + "join generalinvoice_dtl d on d.invoice_no = h.invoice_no "
			+ "left join mlo_master cu on cu.mlo_code = h.customer "
			+ "left join payer_master p on p.acct_head_code = h.mlo "
			+ PAYER_JOINS
			+ "left join account_head_master a on a.acct_head_code = d.particulars "
			+ "left join lateral (select x.particulars, x.tc_amount from generalinvoice_dtl x "
			+ "  where x.invoice_no = d.invoice_no and x.sl_no > d.sl_no and x.description = d.particulars "
			+ "  and x.particulars in " + OUTPUT_VAT + " order by x.sl_no limit 1) v on true "
			+ "where h.gi_company_code = :companyCode and coalesce(h.is_rejected, false) = false "
			+ "and h.invoice_dt " + IN_PERIOD + " and h.invoice_dt " + UP_TO + " and d.particulars not in " + OUTPUT_VAT;

	/** Strips blanks and hidden characters typed or pasted around an invoice number. */
	private static final String EDGES = ", '^[^A-Za-z0-9]+|[^A-Za-z0-9]+$', '', 'g') ";

	/**
	 * Invoices raised before this system went live are only on the Opening Balance
	 * screen; its Invoice Date is used unless the number is there with several dates.
	 */
	private static final String OLD_INVOICE = "left join lateral (select case when count(distinct o.transaction_dt::date) = 1 "
			+ "  then min(o.transaction_dt) end as invoice_dt from transactions_in_old o "
			+ "  where o.company_code = h.company_code "
			+ "  and regexp_replace(o.transaction_no" + EDGES + " = regexp_replace(h.creditnote_invoice_no" + EDGES
			+ "  ) ob on true ";

	/**
	 * The VAT row of a credit note names its charge in the narration only on
	 * newer entries. On the others the next VAT row below the charge applies, and
	 * its amount is taken once, by the charge directly above it.
	 */
	private static final String CREDIT_NOTES = "select 3 as source_order, 'Credit Note' as doc_source, "
			+ "h.creditnote_no as erp_no, h.creditnote_no as doc_no, h.creditnote_date as sort_date, "
			+ "to_char(h.creditnote_date, 'DD/MM/YYYY') as doc_date, cast(null as varchar) as due_date, "
			+ "h.creditnote_currency as currency, h.creditnote_exchange_rate as exchange_rate, "
			+ "coalesce(si.issuer_profile, get_invoice_issuer_profile(coalesce(si.created_by, gi.created_by, h.created_by))) "
			+ "  as profile_code, " + PAYER_COLUMNS
			+ "h.creditnote_narration as remarks, nullif(regexp_replace(h.creditnote_invoice_no" + EDGES + ", '') as preceding_no, "
			+ "to_char(coalesce(si.invoice_dt, gi.invoice_dt, ob.invoice_dt), 'DD/MM/YYYY') as preceding_date, true as verified, "
			+ "d.creditnote_slno as line_no, a.acct_head_name as head_name, d.creditnote_narration as line_text, "
			+ "d.creditnote_amount as line_amount, v.creditnote_account_head as vat_account, "
			+ "v.creditnote_amount as vat_amount " + "from creditnote_hdr h "
			+ "join creditnote_dtl d on d.creditnote_no = h.creditnote_no "
			+ "left join singleinvoice_hdr si on si.invoice_no = trim(h.creditnote_invoice_no) "
			+ "left join generalinvoice_hdr gi on gi.invoice_no = trim(h.creditnote_invoice_no) "
			+ OLD_INVOICE + "left join mlo_master cu on cu.acct_head_code = si.customer or cu.mlo_code = gi.customer "
			+ "left join payer_master p on p.acct_head_code = h.creditnote_account_head "
			+ PAYER_JOINS
			+ "left join account_head_master a on a.acct_head_code = d.creditnote_account_head "
			+ "left join lateral (select x.creditnote_account_head, "
			+ "  case when x.creditnote_narration = d.creditnote_account_head or x.creditnote_slno = d.creditnote_slno + 1 "
			+ "    then x.creditnote_amount else 0 end as creditnote_amount from creditnote_dtl x "
			+ "  where x.creditnote_no = d.creditnote_no and x.creditnote_slno > d.creditnote_slno "
			+ "  and x.creditnote_account_head in " + OUTPUT_VAT
			+ "  order by case when x.creditnote_narration = d.creditnote_account_head then 0 else 1 end, "
			+ "  x.creditnote_slno limit 1) v on true "
			+ "where h.company_code = :companyCode and h.approved_by is not null " + "and h.creditnote_date "
			+ IN_PERIOD + " and h.creditnote_date " + UP_TO + " and d.creditnote_account_head not in " + OUTPUT_VAT;

	/** Freight invoices, general invoices and approved credit notes. */
	public static final String GET_AR_LINES = CUSTOMER_VAT + "select * from (" + FREIGHT_INVOICES + " union all " + GENERAL_INVOICES
			+ " union all " + CREDIT_NOTES + ") q order by source_order, sort_date, erp_no, line_no";

	/**
	 * Supplier invoices by booking date. A reversed invoice and the entry that
	 * reversed it are both left out. Lines may be keyed in another currency than
	 * the invoice, so those are brought to the invoice currency through USD.
	 */
	public static final String GET_AP_LINES = "select 'Purchase Invoice' as doc_source, h.invoice_no as erp_no, "
			+ "nullif(trim(h.partyinvoice_no), '') as doc_no, to_char(h.partyinvoice_dt, 'DD/MM/YYYY') as doc_date, "
			+ "to_char(h.due_dt, 'DD/MM/YYYY') as due_date, h.tc_amount as header_total, h.currency, h.exchange_rate, 'NORMAL' as profile_code, "
			+ "p.vendor_code as party_code, p.vendor_name as party_name, p.vendor_address as party_address, "
			+ "c.country_name as party_country, p.vat_no as party_vat_no, p.tin as party_tin, "
			+ "p.city_name as party_city, p.state_code as party_state, "
			+ "nullif(trim(p.bene_bank_acct_num), '') as party_bank_account, "
			+ "cast(null as varchar) as remarks, cast(null as varchar) as preceding_no, cast(null as varchar) as preceding_date, true as verified, "
			+ "d.sl_no as line_no, a.acct_head_name as head_name, d.sht_details as line_text, "
			+ "case when d.currency = h.currency then d.tc_amount else d.bc_amount * h.exchange_rate end as line_amount, "
			+ "v.act_name as vat_account, "
			+ "case when v.currency = h.currency then v.tc_amount else v.bc_amount * h.exchange_rate end as vat_amount "
			+ "from purchase_invoice_hdr h " + "join purchase_invoice_dtl d on d.purchase_inv_no = h.invoice_no "
			+ "left join vendor_master p on p.acct_head_code = h.supplier "
			+ "left join country_master c on c.country_id = p.vendor_country_id "
			+ "left join account_head_master a on a.acct_head_code = d.act_name "
			+ "left join lateral (select x.act_name, x.currency, x.tc_amount, x.bc_amount from purchase_invoice_dtl x "
			+ "  where x.purchase_inv_no = d.purchase_inv_no and x.sl_no > d.sl_no order by x.sl_no limit 1) v "
			+ "  on v.act_name in " + INPUT_VAT + "where h.company_code = :companyCode "
			+ "and coalesce(h.reverse_pin, '') <> 'Y' "
			+ "and not exists (select 1 from purchase_invoice_hdr r where r.actual_pin_no = h.invoice_no "
			+ "  and r.reverse_pin = 'Y') " + "and h.invoice_dt " + IN_PERIOD + " and h.invoice_dt " + UP_TO
			+ " and d.act_name not in " + INPUT_VAT + " order by h.invoice_dt, h.invoice_no, d.sl_no";

	/** Marsa's own details, as printed on the invoices. */
	public static final String GET_ISSUERS = "select p.profile_code, p.issuer_name, p.tax_registration_no, "
			+ "p.header_address, p.agent_profile, "
			+ "(select b.detail_value from invoice_issuer_bank_detail b where b.profile_code = p.profile_code "
			+ "  and b.active_flag = 'Y' and b.detail_label = 'Beneficiary Name' limit 1) as beneficiary_name, "
			+ "(select b.detail_value from invoice_issuer_bank_detail b where b.profile_code = p.profile_code "
			+ "  and b.active_flag = 'Y' and b.detail_label like '%IBAN%' and b.detail_label like '%AED%' limit 1) "
			+ "  as aed_account, "
			+ "(select b.detail_value from invoice_issuer_bank_detail b where b.profile_code = p.profile_code "
			+ "  and b.active_flag = 'Y' and b.detail_label like '%IBAN%' and b.detail_label like '%USD%' limit 1) "
			+ "  as usd_account, "
			+ "(select b.detail_value from invoice_issuer_bank_detail b where b.profile_code = p.profile_code "
			+ "  and b.active_flag = 'Y' and b.detail_label = 'INR Account Number' limit 1) as inr_account "
			+ "from invoice_issuer_profile p";
}
