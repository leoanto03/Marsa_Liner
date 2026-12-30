package com.feedertech.finance.controlscreen.estimatesAfterCorrection;

public class EstimatesAfterCorrectionQueryUtil {

	public static final String GET_LIST = "select * from estimates_after_correction_list(?, ?, ?, ?, ?)";
	public static final String DELETE_ENTRY = "update estimates_after_correction set is_deleted = true, deleted_by = ?, deleted_dt = now() where id = ?";
	public static final String CHECK_IF_COST_APPROVED = "select count(*) > 0 from estimates_dtl ed where ed.voyage_code = ? and ed.port = ? and ed.port_sequence = ? and costtype = ? and journal_no is not null";
	public static final String CHECK_JV_EXIST = "select count(*) > 0 from journalvoucher_hdr jh where jh.journal_no = ?";
	public static final String UPDATE_ESTIMATES_AFTER_CORRECTION = "update estimates_after_correction set status = 'APPROVED', journal_no = ?, approved_dt = now(), approved_by = ? where voyage = ? and port = ? and port_sequence = ? and acct_head_cr = ? and is_deleted = false";
	public static final String INSERT_CORRECTION = "INSERT INTO public.estimates_after_correction (voyage, port, port_sequence, acct_head_cr, acct_head_dr, expense_cr, expense_dr, est_amount, corrected_est_amount, difference, created_dt, status, cr_reason, refresh_by) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now(), 'PENDING', ?, ?)";
	public static final String CHECK_IF_CORRECTION_APPROVED = "select count(*) > 0 from estimates_after_correction eac where eac.voyage = ? and eac.port = ? and eac.port_sequence = ? and eac.acct_head_cr = ? and eac.status = 'APPROVED'";
	public static final String GET_ENTRY_ID = "select coalesce(max(id), 0) from estimates_after_correction eac where eac.voyage = ? and eac.port = ? and eac.port_sequence = ? and eac.acct_head_cr = ? and eac.journal_no is null and eac.is_deleted = false";
	public static final String GET_REMARKS_BY_ID = "select cr_reason from estimates_after_correction where id = ?";
	public static final String GET_COST_OLD = " select coalesce(sum(charges),0) as cost from estimates_dtl where voyage_code = ? and acct_head_code_cr = ? and null_or_empty(journal_no) = false and port = ? and port_sequence = ? ";
	public static final String GET_ESTIMATE_SLNO = "select max(sl_no)+1 from estimates_dtl where estimatecode = ?";
	public static final String ESTIMATES_DTL_UPDATE = "update estimates_dtl set charges = ?, debit = ?, credit = ?, approved_amount = ?, journal_no = ?, is_approved = 'Y' where estimatecode = ? and sl_no = ? ";
	
}
