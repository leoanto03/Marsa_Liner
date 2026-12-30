package com.feedertech.finance.invoice.expresssync;

/**
 * SQL of the Ocean to Express sync (26-Nov-2026): reads from Ocean (named parameters) and calls the three entry
 * functions of the Express database (backup/2026-11-26_Ocean_Express_Invoice_CreditNote_Sync.sql). Amounts, rates and
 * quantities are read as text so they reach Express exactly as Ocean stores them.
 */
final class ExpressSyncQueryUtil {

	private ExpressSyncQueryUtil() {
	}

	private static final String EMP_NAME_OF = "(select regexp_replace(trim(e.emp_name), '\\s+', ' ', 'g') from employee_master e where e.emp_id = ";

	static final String INVOICE_HDR = "select h.invoice_no, to_char(h.invoice_dt, 'YYYY-MM-DD') as invoice_dt, h.customer, h.agent as payer_acct, "
			+ "h.currency, h.exchange_rate::text as exchange_rate, h.total::text as total, h.amttotal::text as amttotal, h.amt_aed::text as amt_aed, "
			+ "h.status, h.created_by, to_char(h.created_dt, 'DD/MM/YYYY HH24:MI') as created_on, h.quotation_no, h.si_company_code, "
			+ EMP_NAME_OF + "h.created_by) as created_by_name, "
			// payer and customer (MLO): name, code (id) and short name, each from the same master row
			+ "(select p.payer_name from payer_master p where p.acct_head_code = h.agent order by p.payer_name, p.payer_code limit 1) as payer_name, "
			+ "(select p.payer_code from payer_master p where p.acct_head_code = h.agent order by p.payer_name, p.payer_code limit 1) as payer_code, "
			+ "(select p.payer_short_name from payer_master p where p.acct_head_code = h.agent order by p.payer_name, p.payer_code limit 1) as payer_short_name, "
			+ "(select m.mlo_name from mlo_master m where m.acct_head_code = h.customer order by m.mlo_name, m.mlo_code limit 1) as mlo_name, "
			+ "(select m.mlo_code from mlo_master m where m.acct_head_code = h.customer order by m.mlo_name, m.mlo_code limit 1) as mlo_code, "
			+ "(select m.mlo_short_name from mlo_master m where m.acct_head_code = h.customer order by m.mlo_name, m.mlo_code limit 1) as mlo_short_name "
			+ "from singleinvoice_hdr h where h.invoice_no = :invoiceNo";

	static final String INVOICE_DTL = "select d.sl_no, d.particulars, d.amount_usd::text as amount_bc, d.amount::text as amount_tc "
			+ "from singleinvoice_dtl d where d.invoice_no = :invoiceNo order by d.sl_no";

	// one row per charge and container type: the Express invoice gets one line for each (decision D7)
	static final String CONTAINER_LINES = "select c.invoice_con_dtl_seq_no as seq, c.sur_id, s.sur_name, s.sur_no, ct.container_type, c.qty::text as qty, "
			+ "c.rate::text as rate, c.lumpsum_rate::text as lumpsum_rate, c.amount_bc::text as amount_bc, c.amount_tc::text as amount_tc, "
			+ "c.vat_perc::text as vat_perc, c.vat_bc::text as vat_bc, c.vat_tc::text as vat_tc, c.pol, c.pod "
			+ "from invoice_con_dtl c left join surcharge_master s on s.sur_code = c.sur_id "
			+ "left join container_type_master ct on ct.container_type_id = c.container_id "
			+ "where c.invoice_no = :invoiceNo order by c.sur_id, ct.container_type, c.invoice_con_dtl_seq_no";

	// bl_exists / base_exists: Ocean's Reverse button renames the invoice's BL numbers with a trailing 'A'
	static final String BL_LINES = "select b.sl_no, b.bl_no, b.voyage, vm.vessel_name, bl.pol as bl_pol, bl.pod as bl_pod, "
			+ "(select count(*) from bill_of_lading_hdr x where x.bl_no = b.bl_no) as bl_exists, "
			+ "(select count(*) from bill_of_lading_hdr y where right(b.bl_no, 1) = 'A' and y.bl_no = left(b.bl_no, length(b.bl_no) - 1)) as base_exists "
			+ "from singleinvoice_bl_dtl b left join voyage v on v.voyage_id = b.voyage "
			+ "left join vessel_master vm on vm.vessel_code = coalesce(nullif(b.vessel, ''), v.vessel_id) "
			+ "left join bill_of_lading_hdr bl on bl.bl_no = b.bl_no where b.invoice_no = :invoiceNo order by b.sl_no";

	static final String LEDGER = "select g.sl_no, g.account_head, g.sub_account_code, g.debit::text as debit, g.credit::text as credit, "
			+ "g.local_debit::text as local_debit, g.local_credit::text as local_credit "
			+ "from general_ledger g where g.particulars = :invoiceNo order by g.sl_no, g.account_head";

	// every credit note of the invoice: the pending copy (with its approval state) and any record that has no pending copy
	static final String CREDIT_NOTES = "select t.creditnote_no, t.approve_status, to_char(t.created_date, 'DD/MM/YYYY') as created_on, t.created_by, "
			+ EMP_NAME_OF + "t.created_by) as created_by_name, t.creditnote_account_head, t.creditnote_currency, "
			+ "t.creditnote_exchange_rate::text as exchange_rate, t.bc_amount::text as bc_amount, t.tc_amount::text as tc_amount, "
			+ "t.creditnote_narration, t.without_inv_no, t.approved_by, h.creditnote_no as main_no, "
			+ "to_char(h.creditnote_date, 'YYYY-MM-DD') as approved_date, "
			+ "(select coalesce(sum(d.creditnote_amountusd), 0)::text from creditnote_temp_dtl d where d.creditnote_no = t.creditnote_no) as copy_bc, "
			+ "(select coalesce(sum(d.creditnote_amount), 0)::text from creditnote_temp_dtl d where d.creditnote_no = t.creditnote_no) as copy_tc, "
			+ "(select coalesce(sum(d.creditnote_amountusd), 0)::text from creditnote_dtl d where d.creditnote_no = h.creditnote_no) as main_bc, "
			+ "(select coalesce(sum(d.creditnote_amount), 0)::text from creditnote_dtl d where d.creditnote_no = h.creditnote_no) as main_tc "
			+ "from creditnote_temp_hdr t left join creditnote_hdr h on h.creditnote_no = t.creditnote_no "
			+ "where t.creditnote_invoice_no = :invoiceNo "
			+ "union all "
			+ "select h.creditnote_no, null, to_char(h.created_date, 'DD/MM/YYYY'), h.created_by, " + EMP_NAME_OF + "h.created_by), "
			+ "h.creditnote_account_head, h.creditnote_currency, h.creditnote_exchange_rate::text, h.bc_amount::text, h.tc_amount::text, "
			+ "h.creditnote_narration, h.without_inv_no, h.approved_by, h.creditnote_no, to_char(h.creditnote_date, 'YYYY-MM-DD'), "
			+ "null, null, null, null "
			+ "from creditnote_hdr h where h.creditnote_invoice_no = :invoiceNo "
			+ "and not exists (select 1 from creditnote_temp_hdr t where t.creditnote_no = h.creditnote_no) "
			+ "order by 1";

	static final String CREDIT_NOTE_LINES = "select d.creditnote_slno as sl_no, d.creditnote_account_head as account, "
			+ "d.creditnote_amountusd::text as amount_bc, d.creditnote_amount::text as amount_tc, d.vat_perc::text as vat_perc, "
			+ "d.vat_usd::text as vat_bc, d.vat_aed::text as vat_tc "
			+ "from creditnote_temp_dtl d where d.creditnote_no = :creditNoteNo order by d.creditnote_slno";

	// the SOA agent groups already in use on the SOA Customer screen decide who may be synced
	static final String AGENT_GROUP_NAME = "select group_name from soa_agent_group where group_id = :groupId";

	static final String IN_AGENT_GROUP = "select count(*) from soa_agent_group_member where group_id = :groupId and emp_id = :empId";

	static final String AGENT_GROUPS_OF = "select string_agg(g.group_name, ', ' order by g.group_name) from soa_agent_group_member m "
			+ "join soa_agent_group g on g.group_id = m.group_id where m.emp_id = :empId";

	static final String EMPLOYEE_NAME = "select regexp_replace(trim(emp_name), '\\s+', ' ', 'g') from employee_master where emp_id = :empId";

	static final String SOURCE_DB = "select current_database() || ' @ ' || coalesce(host(inet_server_addr()) || ':' || inet_server_port(), 'local')";

	static final String INSERT_LOG = "insert into express_sync_log (invoice_no, action, doc_type, doc_no, status, express_no, message, "
			+ "initiated_by, initiated_by_name, source_db, target_db, started_at, finished_at) values (:invoiceNo, :action, :docType, :docNo, "
			+ ":status, :expressNo, :message, :userId, :userName, :sourceDb, :targetDb, :startedAt, :finishedAt)";

	// ---- Express ---------------------------------------------------------------------------------------------------
	static final String EXPRESS_STATUS = "select public.fn_ocean_sync_status(:invoiceNo)::text";

	static final String EXPRESS_SYNC_INVOICE = "select public.fn_ocean_sync_invoice(cast(:payload as jsonb))::text";

	static final String EXPRESS_SYNC_CREDIT_NOTE = "select public.fn_ocean_sync_creditnote(cast(:payload as jsonb))::text";
}
