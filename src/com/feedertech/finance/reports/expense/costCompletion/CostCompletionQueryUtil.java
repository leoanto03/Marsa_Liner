package com.feedertech.finance.reports.expense.costCompletion;

public class CostCompletionQueryUtil {

	public static final String insertJVDtl = "insert into journalvoucher_dtl (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,"
			+ "	JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT,JOURNAL_CREDIT, JOURNAL_NARRATION ,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,"
			+ "	JOURNAL_VESSEL ,JOURNAL_SECTOR ,SUB_GROUP_CODE,SUB_ACCOUNT_CODE,journal_debitusd,journal_creditusd, sl_no,COMPANY,ref_no,port,port_sequence) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static final String saveRemarks = "insert into cost_compl_remarks(voyage,port,sail_dt,acc_head,month,year,cc_remarks,created_by,created_dt,opp_acc_head) values(?,?,to_timestamp(?,'dd/mm/yyyy'),?,?,?,?,?,now(),?)";

	public static final String getremcount = "select count(*) from cost_compl_remarks where voyage = ? and port = ? and acc_head = ?";

	public static final String hideVoyage = "insert into cost_compl_hide_voy(voy_id,hide_by,hide_dt) values(?,?,now())";

	public static final String unHideVoyage = "delete from cost_compl_hide_voy where voy_id = ?";

	public static final String getAcchead = "select distinct journal_account_head from journalvoucher_dtl jd where journal_no = ? and journal_narration like ? and port = ? and port_sequence = null_or_empty(?,0) and journal_account_head not in (?)";

	public static final String insertPostData = "insert into cost_compl_posted_voy(post_voyage_no,post_ah,post_port,post_voucher,posted_amt,posted_dt,posted_by,post_opp_ah,narration,is_others) values(?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy'),?,?,?,?)";

	public static final String insertBreakUpApprove = "update other_expenses_charge_amount set pia_no = ?, is_approved = true where voyage = ? and port_sequence||'-'||port = ? and charge_type = ?";

	public static final String getNarration = "select distinct journal_narration from journalvoucher_dtl where journal_no = ? and port_sequence||'-'||port = ? and journal_account_head = ?";

	public static final String insertBreakUpApproveAgency = "update agency_tariff_charge_amount set pia_no = ?, is_approved = true where voyage = ? and port_sequence||'-'||port = ? and charge_type = ?";

	public static final String insertBreakUpApproveVoyage = "update port_tariff_charge_amount set pia_no = ?, is_approved = true where voyage = ? and port_sequence||'-'||port = ? and charge_type = ?";

	public static final String ADD_JOURNAL_VOUCHER_HEADER_DRAFT_JV_MODULE = "INSERT INTO journalvoucher_hdr_temp(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO,draft_mode, LOSS_ENTRY,journal_trade_flag,cost_compl_mod) VALUES(?,to_date(?,'dd/MM/yyyy'), ?, ?, now(), ?,?,?,?,?,'Y') ";

	public static String updateRemarks = "update cost_compl_remarks set cc_remarks = ?,modified_by = ?,modified_dt = now() where voyage = ? and port = ? and acc_head = ? and opp_acc_head = ?";

}
