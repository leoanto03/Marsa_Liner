package com.feedertech.finance.controlscreen.closingaccounts;

public class ClosingAccountsInExQueryUtil {

	public static final String GETCLOSINGACCOUNTLIST = "select * from(select distinct closing_acc_code as closingAccountCode,to_char(from_date,'dd/mm/yyyy') as fromDate, to_char(to_date,'dd/mm/yyyy') as toDate,acct_type as accountType from  closing_account_head )";

	public static final String DELETECLOSINGACCOUNT = "delete from closing_account_head where closing_acc_code=?";

	public static String GET_GROUP_HEAD_ID = "select group_head_id from group_head_master where UPPER(group_head_code) =?";

	public static String GET_SUB_GROUP_DATA = "select acct_head_code,acct_head_name,nvl(debit,0) debit,"
			+ " nvl(credit,0) credit,nvl(credit,0)-nvl(debit,0) as balance,sub_group_code,nvl(local_debit,0) localdebit,"
			+ " nvl(local_credit,0) localcredit,nvl(local_credit,0)-nvl(local_debit,0) as local_balance from "
			+ "new_opening_balance where  company_code=? and sub_group_code in ( select sub_group_acct_code from sub_group_acct_master where group_head_code in ('I','CS','E','OR','OE','FC')) ";
	
	public static String GET_SUB_GROUP_DATA_MALAYSIA ="select acct_head_code,acct_head_name,nvl(local_debit,0) debit," 
			+ " nvl(local_credit,0) credit,nvl(local_credit,0)-nvl(local_debit,0) as balance,sub_group_code,nvl(debit,0) localdebit,"
			+ " nvl(credit,0) localcredit,nvl(credit,0)-nvl(debit,0) as local_balance from "
			+ " new_opening_balance where  company_code=? and sub_group_code in ( select sub_group_acct_code from sub_group_acct_master where group_head_code in ('I','CS','E','OR','OE','FC')) ";
	
	public static String UPDATE_VOYAGE = "update voyage set status='C' where voyage_id=?";

	public static String COUNT_WEEK_QUERY = "select count(*) from closing_account_week where from_date=" + "to_date(?,'dd/mm/yyyy') and"
			+ " to_date=to_date(?,'dd/mm/yyyy')";

	public static String CLOSE_WEEK = "INSERT INTO CLOSING_ACCOUNT_WEEK(FROM_DATE,TO_DATE,LOCKED,CREATED_BY,CREATED_DT,COMPANY_CODE) VALUES(to_date(?,'dd/mm/yyyy'),"
			+ "to_date(?,'dd/mm/yyyy'),'YES',?,now(),?)";

	public static String INSERT_ACCOUNT_DETAILS = "insert into closing_account_head (Acct_head_code,"
			+ "income_exp_debit,income_exp_credit,income_exp_bal," + "acct_head_status,closing_acc_code,acct_type,"
			+ "from_date,to_date,created_by,created_dt,company_code)" + " values(?,?,?,?,'C',?,?,to_date(?,'dd/mm/yyyy'),"
			+ "to_date(?,'dd/mm/yyyy'),?,now(),?)";

	public static String GET_JV_NUMBER = " nvl(lpad(to_char(max(to_number(substr(" + "JOURNAL_NO,7)))+1), decode(length(to_char(max(to_number("
			+ "substr(JOURNAL_NO,7)))+1)),1,4,2,4,3,4,4,4, length(to_char" + "(max(to_number(substr(JOURNAL_NO,7)))+1))),'0'),'0001')  as jvnumber "
			+ "from journalvoucher_hdr where JOURNAL_NO like ";

	public static String INSERT_ACCOUNT_ENTRY = "insert into CLOSING_ACCOUNT (CLOSING_ACC_CODE, ACCT_HEAD_CODE,"
			+ "DEBIT,CREDIT,COMPANY_CODE,CREATED_BY,CREATED_DT,JV_NUMBER) " + "values(?,?,?,?,?,?,now(),?)";

	public static String INSERT_JV_HEADER = "insert into journalvoucher_hdr " + "(journal_no,journal_date,journal_narration,journal_company_code"
			+ ",journal_created_by," + " journal_created_dt,journal_approved_by) values(?,to_date(?,'dd/mm/yyyy'),?,?,'M001',now(),?)";
	
	public static final String ADD_JOURNAL_VOUCHER_DTL = " INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
			+ " JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
			+ " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER,DESIGNATION, "
			+ " COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,ASSET_CODE)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	

	public static String INSERT_JV_DETAILS = "insert into journalvoucher_dtl " + "(JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,"
			+ "JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT,JOURNAL_CREDIT," + "JOURNAL_NARRATION,SUB_GROUP_CODE,journal_debitusd,"
			+ "journal_creditusd, sl_no,COMPANY) " + "values(?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String CLOSING_ACCOUNT_CODE = " || nvl(lpad(to_char(max(to_number(substr("
			+ "CLOSING_ACC_CODE,7)))+1), decode(length(to_char(max(to_number("
			+ "substr(CLOSING_ACC_CODE,7)))+1)),1,4,2,4,3,4,4,4, length(to_char"
			+ "(max(to_number(substr(CLOSING_ACC_CODE,7)))+1))),'0'),'0001') as CLOSINGACCCODE from closing_account_head where  CLOSING_ACC_CODE like";

	public static final String groupHeadList = "select group_head_code as id,group_head_name as text from group_head_master order by group_head_name";
}
