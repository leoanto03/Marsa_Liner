package com.feedertech.reports.finance.balanceSheet;

public class BalanceSheetQueryUtil {

	public static String GET_COMPANY_LIST = "select company_code as id, company_name as text from COMPANY_MASTER";
	
	public static String GET_PROFIT_OR_LOSS_C0017 = " SELECT coalesce((sum(debit)-sum(credit)),0) AS balance from "
			+ " (select gh.group_head_code,gh.group_head_name,gh.group_head_code,case when sum(gl.LOCAL_CREDIT) as credit, "
			+ "  sum(gl.LOCAL_DEBIT) as debit,gl.company_code from (sub_group_acct_master sga inner join "
			+ " group_head_master gh on sga.group_head_code =gh.group_head_code) "
			+ " inner join general_ledger gl on sga.sub_group_acct_code = gl.sub_group_code "
			+ " where gl.ledger_dt < TO_DATE (?, 'DD-MM-YYYY') and gl.company_code = ? and (gh. group_head_code='I' or gh. group_head_code='E') "
			+ "  group by gh.group_head_code,gh.group_head_name,gh.group_head_code,gl.company_code  " + "  order by gh.group_head_code) pl";

	public static String GET_PROFIT_OR_LOSS = " SELECT coalesce((sum(debit)-sum(credit)),0) AS balance from "
			+ " (select gh.group_head_code,gh.group_head_name,gh.group_head_code,sum(gl.credit) as credit, "
			+ " sum(gl.debit) as debit,gl.company_code from (sub_group_acct_master sga inner join "
			+ " group_head_master gh on sga.group_head_code =gh.group_head_code) "
			+ " inner join general_ledger gl on sga.sub_group_acct_code = gl.sub_group_code "
			+ " where gl.ledger_dt < TO_DATE (?, 'DD-MM-YYYY') and gl.company_code = ? and (gh. group_head_code='I' or gh. group_head_code='E') "
			+ "  group by gh.group_head_code,gh.group_head_name,gh.group_head_code,gl.company_code  " + "  order by gh.group_head_code) pl";
	
	public static String GET_BALANCE_SHEET_HDR_C0017 = "  SELECT group_head_master.group_head_code as groupHeadCode,group_head_master.group_head_name as groupHeadName, "
			+ " group_head_master.group_head_code as groupHeadType, " + " (sum(general_ledger.LOCAL_DEBIT) - sum(general_ledger.LOCAL_CREDIT)) as amount "
			+ " FROM   (general_ledger  INNER JOIN sub_group_acct_master ON "
			+ " general_ledger.sub_group_code=sub_group_acct_master.sub_group_acct_code) "
			+ " INNER JOIN group_head_master ON  sub_group_acct_master.group_head_code=group_head_master.group_head_code "
			+ " WHERE  (group_head_master.group_head_code='A' OR group_head_master.group_head_code='L') "
			+ " and general_ledger.ledger_dt< TO_DATE (?, 'DD-MM-YYYY') and general_ledger.company_code = ? "
			+ " group by  group_head_master.group_head_code,group_head_master.group_head_name,group_head_master.group_head_code"
			+ " order by group_head_master.group_head_code ";


	public static String GET_BALANCE_SHEET_HDR = "  SELECT group_head_master.group_head_code as groupHeadCode,group_head_master.group_head_name as groupHeadName, "
			+ " group_head_master.group_head_code as groupHeadType, " + " sum(general_ledger.debit) - sum(general_ledger.credit)  as amount "
			+ " FROM   (general_ledger  INNER JOIN sub_group_acct_master ON "
			+ " general_ledger.sub_group_code=sub_group_acct_master.sub_group_acct_code) "
			+ " INNER JOIN group_head_master ON  sub_group_acct_master.group_head_code=group_head_master.group_head_code "
			+ " WHERE  (group_head_master.group_head_code='A' OR group_head_master.group_head_code='L') "
			+ " and general_ledger.ledger_dt< TO_DATE (?, 'DD-MM-YYYY') and general_ledger.company_code = ? "
			+ " group by  group_head_master.group_head_code,group_head_master.group_head_name,group_head_master.group_head_code "
			+ " order by group_head_master.group_head_code ";


	public static String GET_PROFITLOSS_WITH_ACCOUNTCODE = " select '' AS groupHeadCode, case when balance >0 then 'Profit' else 'Loss' end as groupHeadName, "
			+ " coalesce(balance,0) AS balance from (select (sum(debit)-sum(credit)) balance from (select gh.group_head_code,gh.group_head_name, "
			+ " gh.group_head_code,sum(gl.bc_credit) as credit, sum(gl.bc_debit) as debit,gl.company_id from (sub_group_acct_master sga  "
			+ " inner join group_head_master gh on sga.group_head_code =gh.group_head_code) "
			+ " inner join general_ledger gl on sga.sub_group_acct_code = gl.parent_code "
			+ " where gl.ledger_date < TO_DATE (?, 'DD-MM-YYYY') and gl.company_id = ? and (gh. group_head_code='I' or gh. group_head_code='E') "
			+ " group by gh.group_head_code,gh.group_head_name,gh.group_head_code,gl.company_id order by gh.group_head_code) pl) plouter ";

	public static String GET_BALANCE_SHEET_DTL_C0017 = "  select sub_group_code as groupHeadCode, sub_group_acct_master.sub_group_acct_name as groupHeadName, "
			+ "  (coalesce((sum(general_ledger.local_debit) - sum(general_ledger.local_credit)),0)) as balance "
			+ "  from  (general_ledger INNER JOIN sub_group_acct_master ON "
			+ "  general_ledger.sub_group_code=sub_group_acct_master.sub_group_acct_code) "
			+ " INNER JOIN group_head_master ON  sub_group_acct_master.group_head_code=group_head_master.group_head_code "
			+ "  where sub_group_code like ? and general_ledger.ledger_dt < TO_DATE (?, 'DD-MM-YYYY') and general_ledger.company_code=? "
			+ " group by sub_group_code,sub_group_acct_master.sub_group_acct_name order by sub_group_code ";
	
	public static String GET_BALANCE_SHEET_DTL = "  select sub_group_code as groupHeadCode, sub_group_acct_master.sub_group_acct_name as groupHeadName, "
			+ "  coalesce((sum(general_ledger.debit) - sum(general_ledger.credit)),0)  as balance "
			+ "  from  (general_ledger INNER JOIN sub_group_acct_master ON "
			+ "  general_ledger.sub_group_code=sub_group_acct_master.sub_group_acct_code) "
			+ " INNER JOIN group_head_master ON  sub_group_acct_master.group_head_code=group_head_master.group_head_code "
			+ "  where sub_group_code like ? and general_ledger.ledger_dt < TO_DATE (?, 'DD-MM-YYYY') and general_ledger.company_code=? "
			+ " group by sub_group_code,sub_group_acct_master.sub_group_acct_name order by sub_group_code ";
	
	public static String GET_BALANCE_SHEETAH_DTL_C0017 = " select ACCOUNT_HEAD as groupHeadCode,AH.ACCT_HEAD_NAME as groupHeadname, "
			+ " coalesce((sum(coalesce(general_ledger.local_debit,0)) - sum(coalesce(general_ledger.local_credit,0))),0) as balance "
			+ " from general_ledger left join ACCOUNT_HEAD_MASTER AH on AH.ACCT_HEAD_CODE = general_ledger.ACCOUNT_HEAD "
			+ " where general_ledger.ledger_dt < ? and general_ledger.company_code = ? "
			+ " and  SUB_GROUP_CODE=? group by general_ledger.ACCOUNT_HEAD,AH.ACCT_HEAD_NAME ";


	public static String GET_BALANCE_SHEETAH_DTL = " select ACCOUNT_HEAD as groupHeadCode,AH.ACCT_HEAD_NAME as groupHeadname, "
			+ " coalesce((sum(coalesce(general_ledger.debit,0)) - sum(coalesce(general_ledger.credit,0))),0)  as balance "
			+ " from general_ledger left join ACCOUNT_HEAD_MASTER AH on AH.ACCT_HEAD_CODE = general_ledger.ACCOUNT_HEAD "
			+ " where general_ledger.ledger_dt < ? and general_ledger.company_code = ? "
			+ " and  SUB_GROUP_CODE=? group by general_ledger.ACCOUNT_HEAD,AH.ACCT_HEAD_NAME ";
	
	public static String GET_BALANCE_SHEET_EXCEL_HDR_C0017 ="select (COALESCE(sum(coalesce(local_debit,0.0))-sum(coalesce(local_credit,0.0)),0.0)) as amount ,sub_group_code as subGroupCode,account_head accountHeadCode, "
			+ " ah.acct_head_name as accountHeadName from general_ledger gl "
			+ " left join account_head_master ah on ah.acct_head_code = gl.account_head "
			+ " where gl.ledger_dt<= TO_DATE (?, 'DD-MM-YYYY') ";


	public static String GET_BALANCE_SHEET_EXCEL_HDR ="select (COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0)) as amount ,sub_group_code as subGroupCode,account_head accountHeadCode, "
			+ " ah.acct_head_name as accountHeadName from general_ledger gl "
			+ " left join account_head_master ah on ah.acct_head_code = gl.account_head "
			+ " where gl.ledger_dt<= TO_DATE (?, 'DD-MM-YYYY') ";
	

	public static String GET_BALANCE_SHEET_EXCEL_HDR_AED ="select (COALESCE(sum(coalesce(local_amt_debit_aed,0.0))-sum(coalesce(local_amt_credit_aed,0.0)),0.0)) as amount ,sub_group_code as subGroupCode,account_head accountHeadCode, "
			+ " ah.acct_head_name as accountHeadName from general_ledger gl "
			+ " left join account_head_master ah on ah.acct_head_code = gl.account_head "
			+ " where gl.ledger_dt<= TO_DATE (?, 'DD-MM-YYYY') ";

	public static String GET_BALANCE_SHEET_EXCEL_HDR_NEW =" select description,total from vw_balance_sheet_spl(?,?) ";
	public static String GET_BALANCE_SHEET_EXCEL_HDR_NEW_BEAN =" select * from vw_balance_sheet_spl(?,?) ";



}
