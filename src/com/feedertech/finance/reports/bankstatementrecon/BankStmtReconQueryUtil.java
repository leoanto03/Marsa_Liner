package com.feedertech.finance.reports.bankstatementrecon;

public final class BankStmtReconQueryUtil {

	private BankStmtReconQueryUtil() {
	}

	/** The currency is the one of the bank's account head, for the Currency filter. */
	public static final String GET_BANKS = "select h.bank_acct_head as id, h.bank_acct_head || ' - ' || h.bank_name as text, "
			+ "coalesce(a.acct_currency, '') as currency from cash_bank_hdr h "
			+ "left join account_head_master a on a.acct_head_code = h.bank_acct_head "
			+ "where h.bank_acct_head is not null order by h.bank_acct_head";

	public static final String GET_CURRENCY_ACCOUNTS = "select acct_head_code from account_head_master where acct_currency = ?";

	public static final String GET_BANK_ACCOUNT_NO = "select coalesce(bank_acct_no, '') from cash_bank_hdr where bank_acct_head = ?";

	/** Serialises uploads and reconciliations of one bank until the transaction ends. */
	public static final String LOCK_BANK = "select pg_advisory_xact_lock(hashtext('bank_stmt_recon:' || ?))";

	private static final String TXN_COLUMNS = "select t.txn_id, i.match_id, t.bank_acct, to_char(t.txn_date, 'YYYY-MM-DD') as txn_date, "
			+ "to_char(t.value_date, 'YYYY-MM-DD') as value_date, t.narration, t.debit, t.credit, t.running_balance, t.seq "
			+ "from bank_stmt_txn t left join bank_recon_match_item i on i.txn_id = t.txn_id ";

	private static final String TXN_ORDER = " order by t.txn_date, t.bank_acct, t.upload_id, t.seq";

	/** A blank bank account means every bank. */
	public static final String GET_TXNS = TXN_COLUMNS
			+ "where (? = '' or t.bank_acct = ?) and t.txn_date between ?::date and ?::date" + TXN_ORDER;

	public static final String GET_TXNS_BY_MATCH = TXN_COLUMNS + "where i.match_id = ?" + TXN_ORDER;

	public static final String GET_TXN = TXN_COLUMNS + "where t.bank_acct = ? and t.txn_id = ?";

	/**
	 * A reversal leaves two vouchers: the original, flagged, and a negative "Reversal..." one.
	 * Both are left out, as neither ever appears on a bank statement.
	 */
	private static final String REVERSED_PAY = "(coalesce(reverse_bb, '') = 'Y' or (tc_amount < 0 and coalesce(narration, '') ilike 'Reversal%'))";
	private static final String REVERSED_RECEIPT = "(coalesce(reverse_br, '') = 'Y' or (tc_amount < 0 and coalesce(narration, '') ilike 'Reversal%'))";

	/** Payments and receipts of the bank account, one shape for both. */
	private static final String VOUCHERS = "select 'CBP' as voucher_type, voucher_no, voucher_dt, bank_acct, "
			+ "paid_to as party, narration, cheque_no, tc_amount, " + REVERSED_PAY + " as reversed, payment_type as pay_type "
			+ "from cashbank_pay_hdr "
			+ "union all select 'CBR', voucher_no, voucher_dt, bank_acct, received_from, narration, cheque_no, tc_amount, "
			+ REVERSED_RECEIPT + ", receipt_type from cashbank_receipt_hdr";

	private static final String BOOK_COLUMNS = "select v.voucher_type, v.voucher_no, v.bank_acct, to_char(v.voucher_dt, 'YYYY-MM-DD') as voucher_date, "
			+ "v.party, v.narration, v.cheque_no, round(v.tc_amount, 2) as amount, v.reversed, i.match_id "
			+ "from (" + VOUCHERS + ") v left join bank_recon_match_item i on i.voucher_no = v.voucher_no ";

	public static final String GET_BOOK_ENTRIES = BOOK_COLUMNS
			// for every bank, only bank vouchers (type B): cash and adjustments never appear on a statement
			+ "where ((? = '' and v.pay_type = 'B') or v.bank_acct = ?) "
			+ "and v.voucher_dt >= ?::date and v.voucher_dt < ?::date + 1 and not v.reversed "
			+ "order by v.voucher_dt, v.voucher_no";

	public static final String GET_BOOK_ENTRY = BOOK_COLUMNS + "where v.bank_acct = ? and v.voucher_no = ?";

	/** The vouchers of a match, including ones since changed, reversed or deleted. */
	public static final String GET_MATCH_VOUCHERS = "select coalesce(v.voucher_type, i.voucher_type) as voucher_type, i.voucher_no, "
			+ "to_char(v.voucher_dt, 'YYYY-MM-DD') as voucher_date, v.party, v.narration, v.cheque_no, "
			+ "round(coalesce(v.tc_amount, i.amount), 2) as amount, coalesce(v.reversed, false) as reversed, i.match_id, "
			+ "i.amount as matched_amount, coalesce(v.bank_acct, m.bank_acct) as bank_acct,v.voucher_no is null as missing, coalesce(v.bank_acct, '') <> m.bank_acct as moved "
			+ "from bank_recon_match_item i join bank_recon_match m on m.match_id = i.match_id "
			+ "left join (" + VOUCHERS + ") v on v.voucher_no = i.voucher_no "
			+ "where i.match_id = ? and i.voucher_no is not null order by i.voucher_no";

	public static final String GET_MATCH_IDS = "select i.match_id from bank_recon_match_item i "
			+ "join bank_stmt_txn t on t.txn_id = i.txn_id "
			+ "where (? = '' or t.bank_acct = ?) and t.txn_date between ?::date and ?::date "
			+ "union select i.match_id from bank_recon_match_item i join bank_recon_match m on m.match_id = i.match_id "
			+ "join (" + VOUCHERS + ") v on v.voucher_no = i.voucher_no "
			+ "where (? = '' or m.bank_acct = ?) and v.voucher_dt >= ?::date and v.voucher_dt < ?::date + 1 order by 1";

	public static final String GET_MATCH = "select bank_acct, match_type, matched_by, to_char(matched_dt, 'DD/MM/YYYY HH24:MI') as matched_date "
			+ "from bank_recon_match where match_id = ?";

	public static final String NEXT_MATCH_ID = "select nextval(pg_get_serial_sequence('bank_recon_match', 'match_id'))";

	public static final String INSERT_MATCH = "insert into bank_recon_match (match_id, bank_acct, match_type, matched_by) values (?, ?, ?, ?)";

	public static final String INSERT_TXN_ITEM = "insert into bank_recon_match_item (match_id, txn_id, amount) values (?, ?, ?)";

	public static final String INSERT_VOUCHER_ITEM = "insert into bank_recon_match_item (match_id, voucher_no, voucher_type, amount) values (?, ?, ?, ?)";

	public static final String DELETE_MATCH = "delete from bank_recon_match where match_id = ? and bank_acct = ?";

	public static final String INSERT_UPLOAD = "insert into bank_stmt_upload (bank_acct, from_date, to_date, "
			+ "total_debit, total_credit, file_name, lines_in_file, lines_added, uploaded_by) "
			+ "values (?, ?::date, ?::date, ?, ?, ?, ?, ?, ?) returning upload_id";

	public static final String INSERT_TXN = "insert into bank_stmt_txn (upload_id, bank_acct, txn_date, value_date, narration, debit, credit, "
			+ "running_balance, seq) values (?, ?, ?::date, ?::date, ?, ?, ?, ?, ?)";

	public static final String GET_UPLOADS = "select u.upload_id, u.file_name, to_char(u.from_date, 'DD/MM/YYYY') as from_date, "
			+ "to_char(u.to_date, 'DD/MM/YYYY') as to_date, u.lines_added,u.uploaded_by, "
			+ "to_char(u.uploaded_dt, 'DD/MM/YYYY HH24:MI') as uploaded_date, "
			+ "(select count(*) from bank_stmt_txn t join bank_recon_match_item i on i.txn_id = t.txn_id "
			+ "  where t.upload_id = u.upload_id) as lines_matched "
			+ "from bank_stmt_upload u where u.bank_acct = ? order by u.from_date desc, u.upload_id desc";

	public static final String GET_UPLOAD_MATCHED_COUNT = "select count(i.item_id) from bank_stmt_upload u "
			+ "left join bank_stmt_txn t on t.upload_id = u.upload_id left join bank_recon_match_item i on i.txn_id = t.txn_id "
			+ "where u.upload_id = ? and u.bank_acct = ? group by u.upload_id";

	public static final String DELETE_UPLOAD_TXNS = "delete from bank_stmt_txn where upload_id = ?";

	public static final String DELETE_UPLOAD = "delete from bank_stmt_upload where upload_id = ?";

	/** Days whose first line does not continue from any balance of the previous uploaded day. */
	public static final String GET_GAPS = "with t as (select txn_date, running_balance, running_balance + debit - credit as opening "
			+ "from bank_stmt_txn where bank_acct = ?), "
			+ "d as (select txn_date, lag(txn_date) over (order by txn_date) as previous from (select distinct txn_date from t) x) "
			+ "select to_char(d.previous, 'DD/MM/YYYY') || ' and ' || to_char(d.txn_date, 'DD/MM/YYYY') from d "
			+ "where d.previous is not null and d.txn_date between ?::date and ?::date "
			+ "and not exists (select 1 from t n join t p on p.txn_date = d.previous and p.running_balance = n.opening "
			+ "where n.txn_date = d.txn_date) order by d.txn_date";
}
