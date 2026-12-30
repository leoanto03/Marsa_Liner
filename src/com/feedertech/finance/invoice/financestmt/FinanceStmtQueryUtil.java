package com.feedertech.finance.invoice.financestmt;

public class FinanceStmtQueryUtil {
	public static String GET_PROFIT_LOSS_CURRENT ="select TO_CHAR (max(gl.ledger_dt), 'YYYY') as year,(COALESCE(sum(coalesce(credit,0.0))-sum(coalesce(debit,0.0)),0.0)) as amount ,"
			+ "sub_group_code as subGroupCode,account_head accountHeadCode, "
			+ "ah.acct_head_name as accountHeadName from general_ledger gl "
			+ "left join account_head_master ah on ah.acct_head_code = gl.account_head "
			+ "where (gl.ledger_dt between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY')) ";
	
	public static String GET_PROFIT_LOSS_PREVIOUS ="select TO_CHAR (max(gl.ledger_dt), 'YYYY') as year,(COALESCE(sum(coalesce(credit,0.0))-sum(coalesce(debit,0.0)),0.0)) as amount ,"
			+ "sub_group_code as subGroupCode,account_head accountHeadCode, "
			+ "ah.acct_head_name as accountHeadName from general_ledger gl "
			+ "left join account_head_master ah on ah.acct_head_code = gl.account_head "
			+ "where (gl.ledger_dt between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY')) ";
	
	public static String GET_RELATED_CUST=  "select distinct party_id,party_name,id  from related_party_map order by id asc";//"select related_party,mlo_name,mlo_short_name,mlo_code,acct_head_code from mlo_master  where  related_party='Y' order by MLO_NAME";
	public static String GET_RELATED_PARTY_COST ="select (COALESCE(sum(coalesce(credit,0.0))-sum(coalesce(debit,0.0)),0.0)) as amount ,"
			+ "get_company_master_sht_name(gl.company_code) companytype,sub_group_code as subGroupCode,account_head accountHeadCode, "
			+ "ah.acct_head_name as accountHeadName from general_ledger gl "
			+ "left join account_head_master ah on ah.acct_head_code = gl.account_head "
			+ "where (gl.ledger_dt between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY')) and  gl.sub_account_code in (select related_party_acct from  related_party_map where party_id=? ) ";

	
	public static String GET_BALANCE_SHEET_CURRENT ="select TO_CHAR (max(gl.ledger_dt), 'YYYY') as year,(COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0)) as amount ,sub_group_code as subGroupCode,account_head accountHeadCode, "
			+ " ah.acct_head_name as accountHeadName from general_ledger gl "
			+ " left join account_head_master ah on ah.acct_head_code = gl.account_head "
			+ " where  (gl.ledger_dt between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY'))";
	

	public static String GET_BALANCE_SHEET_PREVIOUS ="select TO_CHAR (max(gl.ledger_dt), 'YYYY') as year,(COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0)) as amount ,sub_group_code as subGroupCode,account_head accountHeadCode, "
			+ " ah.acct_head_name as accountHeadName from general_ledger gl "
			+ " left join account_head_master ah on ah.acct_head_code = gl.account_head "
			+ " where  (gl.ledger_dt between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY'))";
	
	public static String GET_VENDOR_ACCOUNT="select acct_head_code from vendor_cust_mapping,vendor_master where vendor_master.vendor_code=vendor_cust_mapping.vendor and customer=?";
}
