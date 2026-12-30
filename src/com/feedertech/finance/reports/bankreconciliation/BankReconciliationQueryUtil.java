package com.feedertech.finance.reports.bankreconciliation;

public class BankReconciliationQueryUtil {
 
	public static String GET_DRAFT_COUNT = "select count(*) from bank_reconcile_stmt_draft where transaction_no  = ?";
		// id = account head (e.g. 10030308) so it flows through as the bankCode and is
		// stored in bank_stmt.bank_account_code; text shows "AcctHead - BankName" in the dropdown.
       	public static String GETBANKLIST = "select bank_acct_head as id, "
       			+ "coalesce(bank_acct_head::text || ' - ', '') || bank_name as text "
       			+ "from cash_bank_hdr where bank_acct_head is not null";

	public static String INSERTBANKSTATEMENT = " Insert into bank_stmt (TRANSACTION_DATE,CHEQUE_NO,VALUE_DATE,DEBIT_AMT,CREDIT_AMT,"
			+ "CLOSING_BAL,NARRATION,STATEMENT,BANK_ACCOUNT_CODE)" + "values (TO_DATE (?, 'DD-MM-YYYY'),?,TO_DATE (?, 'DD-MM-YYYY'),?,?,?,?,?,?)";

	public static String GET_STATEMENT_AVAILABLITY = "select * from bank_stmt where (value_date  between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY')) and bank_account_code =?";

	public static String GET_DIFFERENCE_LIST = "select * from BANK_RECONCILE where"
			+ " BANK_STMT_ID NOT IN(select BOOK_STATEMENT_ID from BANK_RECONCILE_STMT)"
			+ " AND BANK_STMT_ID NOT IN(select BOOK_STATEMENT_ID from bank_reconcile_stmt_draft)"
			+ " and BANK_DATE between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY')";

	public static String GET_DIFFERENCE_LIST_WITH_BANK = "select * from BANK_RECONCILE where  BANK_STMT_ID NOT IN(select BOOK_STATEMENT_ID from BANK_RECONCILE_STMT) "
			+ "AND BANK_STMT_ID NOT IN(select BOOK_STATEMENT_ID from bank_reconcile_stmt_draft) "
			+ "AND BANK_DATE between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY') "
			+ "AND BOOK_DATE between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY') "
			+ "and BANK_ACCOUNT_CODE=?";

	public static String INSERT_RECONCILE_STMT = "INSERT INTO BANK_RECONCILE_STMT(transaction_no, book_cheque_date, book_cheque_no, book_debit_amt, "
			+ "book_credit_amt, bank_cheque_no, bank_date, bank_debit_amt, bank_credit_amt, remarks, book_statement_id,bank_account_code) "
			+ " VALUES(?,?::date,?,?,?,?,?::date,?,?,?,?,?)";
	
	public static String  INSERT_RECONCILE_STMT_DRAFTS = "INSERT INTO bank_reconcile_stmt_draft(transaction_no, book_cheque_date, book_cheque_no, book_debit_amt, "
			+ "book_credit_amt, bank_cheque_no, bank_date, bank_debit_amt, bank_credit_amt, remarks, book_statement_id,bank_account_code) "
			+ " VALUES(?,?::date,?,?,?,?,?::date,?,?,?,?,?)";

	public static String GET_RECONCILE_LIST = "select transaction_no, book_cheque_date, book_cheque_no, book_debit_amt, book_credit_amt, bank_cheque_no, bank_date, bank_debit_amt, bank_credit_amt, remarks, book_statement_id from BANK_RECONCILE_STMT"
			+ " where bank_date between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY') ";
	
	public static String GET_RECONCILE_LIST_Draft  = "select transaction_no, book_cheque_date, book_cheque_no, book_debit_amt, book_credit_amt, bank_cheque_no, bank_date, bank_debit_amt, bank_credit_amt, remarks, book_statement_id as bank_stmt_id, bank_account_code from bank_reconcile_stmt_draft"
			+ " where bank_date between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY') ";

	public static String DELETE_FROM_DRAFT = "DELETE FROM bank_reconcile_stmt_draft WHERE book_statement_id = ?";

	public static String GET_RECONCILE_LIST_WITH_BANK = "select transaction_no, to_char(book_cheque_date,'dd/mm/yyyy'), book_cheque_no, book_debit_amt, book_credit_amt, bank_cheque_no,to_char(bank_date,'dd/mm/yyyy'),bank_debit_amt, bank_credit_amt, remarks, book_statement_id from BANK_RECONCILE_STMT"
			+ " where bank_date between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY')  and bank_account_code=?";

	public static String GET_UNRECONCILED_BANK_LIST = "select BANK_STMT_ID as bank_stmt_id,BANK_ACCOUNT_CODE as bank_account_code,TO_CHAR(TRANSACTION_DATE,'DD-MM-YYYY') as bank_date,CHEQUE_NO as bank_cheque_no,TO_CHAR(VALUE_DATE,'DD-MM-YYYY') as bank_approved_date, "
			+ "DEBIT_AMT as bank_debit_amt,CREDIT_AMT as bank_credit_amt from BANK_STMT "
			+ "where BANK_STMT_ID  not in (select BOOK_STATEMENT_ID from BANK_RECONCILE_STMT) AND TRANSACTION_DATE between TO_DATE (?, 'DD-MM-YYYY') AND TO_DATE (?, 'DD-MM-YYYY')";

	public static String GET_UNRECONCILED_BOOK_LIST = "select * from vw_unreconciled_transactiont() WHERE voucher_date between TO_DATE (?, 'DD-MM-YYYY') AND TO_DATE (?, 'DD-MM-YYYY')";

	public static String GET_UNRECONCILED_BANK_LIST_WITH_BANK = "select BANK_STMT_ID as bank_stmt_id,BANK_ACCOUNT_CODE as bank_account_code,TO_CHAR(TRANSACTION_DATE,'DD-MM-YYYY') as bank_date,CHEQUE_NO as bank_cheque_no,TO_CHAR(VALUE_DATE,'DD-MM-YYYY') as bank_approved_date, "
			+ "DEBIT_AMT as bank_debit_amt,CREDIT_AMT as bank_credit_amt from BANK_STMT "
			+ "where BANK_STMT_ID  not in (select BOOK_STATEMENT_ID from BANK_RECONCILE_STMT) AND TRANSACTION_DATE between TO_DATE (?, 'DD-MM-YYYY') AND TO_DATE (?, 'DD-MM-YYYY') AND BANK_ACCOUNT_CODE =?";

	public static String GET_UNRECONCILED_BOOK_LIST_WITH_BANK = "select * from vw_unreconciled_transactiont() WHERE voucher_date between TO_DATE (?, 'DD-MM-YYYY') AND TO_DATE (?, 'DD-MM-YYYY') AND BANK_CODE=?";

	// bankCode passed in is now the account head (bank_acct_head), not bank_id.
	public static String GET_BANK_DETAIL = "SELECT BANK_ACCT_NO as bankAccountNo,BANK_CURRENCY as bankCurrency FROM CASH_BANK_HDR WHERE BANK_ACCT_HEAD=?";

	public static String GET_UPLOADED_STATEMENTS = "select BANK_STMT_ID as bank_stmt_id, BANK_ACCOUNT_CODE as bank_account_code, "
			+ "TO_CHAR(TRANSACTION_DATE,'DD-MM-YYYY') as bank_date, CHEQUE_NO as bank_cheque_no, "
			+ "DEBIT_AMT as bank_debit_amt, CREDIT_AMT as bank_credit_amt, NARRATION as bank_narration "
			+ "from BANK_STMT "
			+ "WHERE TRANSACTION_DATE between TO_DATE(?, 'DD-MM-YYYY') AND TO_DATE(?, 'DD-MM-YYYY') "
			+ "AND BANK_ACCOUNT_CODE = ? "
			+ "ORDER BY TRANSACTION_DATE";
}
