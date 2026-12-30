package com.feedertech.finance.transaction.cashbankpayment.petrasync;

/**
 * SQL for the Cash/Bank Payment -> Petra sync. The voucher logic lives in the database
 * (dbscripts/petraCbpSync); these read the view, call the function and track file uploads.
 */
public class PetraSyncQueryUtil {

	private static final String LIST_COLUMNS = " select voucher_no, voucher_dt, payment_type_code, payment_type, bank_acct, "
			+ " account_name, narration, tc_amount, bc_amount, created_by, file_count, file_sent_count, file_message, "
			+ " petra_voucher_no, sync_status, message, last_sync_dt, last_sync_by from vw_cbp_petra_sync_list ";

	public static final String GET_SYNC_LIST = LIST_COLUMNS + " order by voucher_dt_sort desc, voucher_no desc ";

	public static final String GET_SYNC_LIST_BY_TYPE = LIST_COLUMNS
			+ " where payment_type_code = ? order by voucher_dt_sort desc, voucher_no desc ";

	public static final String GET_SYNC_ROW = LIST_COLUMNS + " where voucher_no = ? ";

	public static final String SYNC_VOUCHER = "select * from fn_sync_cbp_to_petra(?, ?)";

	/** The Petra voucher number, but only while the voucher is actually Synced (files go nowhere else). */
	public static final String GET_SYNCED_PETRA_VOUCHER = "select petra_voucher_no from cbp_petra_sync_status "
			+ " where voucher_no = ? and sync_status = 'Synced'";

	/** Marsa attachments not yet sent to THIS Petra voucher (never sent, or failed last time). */
	public static final String GET_PENDING_FILES = " select f.quotation_files_seq_no as seq_no, f.file_name, f.file_path "
			+ " from quotation_files f where f.quotation_no = ? "
			+ " and not exists (select 1 from cbp_petra_file_sync s where s.file_seq_no = f.quotation_files_seq_no "
			+ "                  and s.petra_voucher_no = ? and s.status = 'Sent') "
			+ " order by f.quotation_files_seq_no ";

	public static final String RECORD_FILE_RESULT = " insert into cbp_petra_file_sync "
			+ " (file_seq_no, voucher_no, petra_voucher_no, file_name, status, message, sent_by, sent_dt, attempt_count) "
			+ " values (?, ?, ?, ?, ?, ?, ?, now(), 1) "
			+ " on conflict (file_seq_no) do update set voucher_no = excluded.voucher_no, "
			+ " petra_voucher_no = excluded.petra_voucher_no, file_name = excluded.file_name, status = excluded.status, "
			+ " message = excluded.message, sent_by = excluded.sent_by, sent_dt = now(), "
			+ " attempt_count = cbp_petra_file_sync.attempt_count + 1 ";
}
