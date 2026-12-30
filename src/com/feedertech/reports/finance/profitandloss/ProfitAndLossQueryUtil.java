package com.feedertech.reports.finance.profitandloss;

public class ProfitAndLossQueryUtil {
	
	public static String GET_PL_HDR_C0017 = " select gh.group_head_code as groupHeadCode,gh.group_head_name as groupHeadName,gh.group_head_code groupHeadType,  "
			 +" COALESCE(sum(gl.LOCAL_CREDIT),0) as creditAmount, "
			+ " COALESCE(sum(gl.LOCAL_DEBIT),0) as debitAmount,     ,  "
			+" COALESCE(sum(gl.CREDIT),0) as creditAmount1, "
			+ " COALESCE(sum(gl.DEBIT),0) as debitAmount1     ,  "
					+ " ,gl.company_code from (sub_group_acct_master sga inner join " + " group_head_master gh on sga.group_head_code =gh.group_head_code) inner join general_ledger gl " + " on sga.sub_group_acct_code = gl.SUB_GROUP_CODE where gl.ledger_dt::date between   TO_DATE(?,'DD/MM/YYYY') and TO_DATE(?,'DD/MM/YYYY') and trim(gl.company_code) = ? and "
			 +" (gh. group_head_code='I' or gh. group_head_code='E') " + " group by gh.group_head_code,gh.group_head_name,gh.group_head_code,gl.company_code " + " order by gh.group_head_code ";

	public static String GET_PL_HDR = " select gh.group_head_code as groupHeadCode,gh.group_head_name as groupHeadName,gh.group_head_code groupHeadType, " + " COALESCE(sum(gl.credit),0) as creditAmount, COALESCE(sum(gl.debit),0)  as debitAmount  " + " ,gl.company_code from (sub_group_acct_master sga inner join " + " group_head_master gh on sga.group_head_code =gh.group_head_code) inner join general_ledger gl " + " on sga.sub_group_acct_code = gl.SUB_GROUP_CODE where gl.ledger_dt::date between   TO_DATE(?,'DD/MM/YYYY') and TO_DATE(?,'DD/MM/YYYY') and trim(gl.company_code) = ? and "
			+ " (gh. group_head_code='I' or gh. group_head_code='E') " + " group by gh.group_head_code,gh.group_head_name,gh.group_head_code,gl.company_code " + " order by gh.group_head_code ";

	public static String GET_PL_DTL_C0017 = " select SUB_GROUP_CODE as groupHeadCode ,sga.sub_group_acct_name as groupHeadname ,"
			//COALESCE(sum(gl.credit),0) as creditAmount, " + " COALESCE(sum(gl.debit),0) as debitAmount ,
			+" COALESCE(sum(gl.LOCAL_CREDIT),0) as creditAmount, "
			+ " COALESCE(sum(gl.LOCAL_DEBIT),0) as debitAmount,     ,  " 
			+" COALESCE(sum(gl.CREDIT),0) as creditAmount1, "
			+ " COALESCE(sum(gl.DEBIT),0) as debitAmount1     ,  " 
			+" gl.company_code from (sub_group_acct_master sga inner join " + " group_head_master gh on sga.group_head_code =gh.group_head_code) inner join general_ledger gl " + " on sga.sub_group_acct_code = gl.SUB_GROUP_CODE where gl.ledger_dt::date between   TO_DATE(?,'DD/MM/YYYY') and TO_DATE(?,'DD/MM/YYYY') and trim(gl.company_code) = ? "
			+ " and  (gh. group_head_code='I' or gh. group_head_code='E') and  trim(gl.SUB_GROUP_CODE) like ? " + " group by SUB_GROUP_CODE,sga.sub_group_acct_name,gl.company_code order by gl.SUB_GROUP_CODE ";
	
	public static String GET_PL_DTL = " select SUB_GROUP_CODE as groupHeadCode ,sga.sub_group_acct_name as groupHeadname ,COALESCE(sum(gl.credit),0) as creditAmount, " + " COALESCE(sum(gl.debit),0) as debitAmount ,gl.company_code from (sub_group_acct_master sga inner join " + " group_head_master gh on sga.group_head_code =gh.group_head_code) inner join general_ledger gl " + " on sga.sub_group_acct_code = gl.SUB_GROUP_CODE where gl.ledger_dt::date between   TO_DATE(?,'DD/MM/YYYY') and TO_DATE(?,'DD/MM/YYYY') and trim(gl.company_code) = ? "
			+ " and  (gh. group_head_code='I' or gh. group_head_code='E') and  trim(gl.SUB_GROUP_CODE) like ? " + " group by SUB_GROUP_CODE,sga.sub_group_acct_name,gl.company_code order by gl.SUB_GROUP_CODE ";

	public static String GET_COMPANY_LIST = "select COMPANY_CODE as id,COMPANY_NAME as text from COMPANY_MASTER";
	
	public static String GET_PLAH_DTL_C0017 = " select ACCOUNT_HEAD as groupHeadCode,AH.ACCT_HEAD_NAME as groupHeadname,"
			//COALESCE(sum(gl.credit),0) as creditAmount, " + " COALESCE(sum(gl.debit),0) as debitAmount 
			+" COALESCE(sum(gl.LOCAL_CREDIT),0)as creditAmount, "
			+ " COALESCE(sum(gl.LOCAL_DEBIT),0) as debitAmount,     ,  " 
			+" COALESCE(sum(gl.CREDIT),0)as creditAmount1, "
			+ " COALESCE(sum(gl.DEBIT),0) as debitAmount1     ,  " 
			+" from GENERAL_LEDGER gl " + " left join ACCOUNT_HEAD_MASTER AH on AH.ACCT_HEAD_CODE = gl.ACCOUNT_HEAD " + " where gl.ledger_dt::date between   TO_DATE(?,'DD/MM/YYYY') and TO_DATE(?,'DD/MM/YYYY') and trim(gl.company_code) = ? and  SUB_GROUP_CODE=? " + " group by gl.ACCOUNT_HEAD,AH.ACCT_HEAD_NAME ";


	public static String GET_PLAH_DTL = " select ACCOUNT_HEAD as groupHeadCode,AH.ACCT_HEAD_NAME as groupHeadname,COALESCE(sum(gl.credit),0) as creditAmount, " + " COALESCE(sum(gl.debit),0) as debitAmount from GENERAL_LEDGER gl " + " left join ACCOUNT_HEAD_MASTER AH on AH.ACCT_HEAD_CODE = gl.ACCOUNT_HEAD " + " where gl.ledger_dt::date between   TO_DATE(?,'DD/MM/YYYY') and TO_DATE(?,'DD/MM/YYYY') and trim(gl.company_code) = ? and  SUB_GROUP_CODE=? " + " group by gl.ACCOUNT_HEAD,AH.ACCT_HEAD_NAME ";

	public static String GET_PROFIT_LOSS_EXCEL_HDR_C0017 ="select (COALESCE(sum(coalesce(local_credit,0.0))-sum(coalesce(local_debit,0.0)),0.0)) as amount , (COALESCE(sum(coalesce(credit,0.0))-sum(coalesce(debit,0.0)),0.0)) as amount1, sub_group_code as subGroupCode,account_head accountHeadCode, "
					+ "ah.acct_head_name as accountHeadName from general_ledger gl "
					+ "left join account_head_master ah on ah.acct_head_code = gl.account_head "
					+ "where (gl.ledger_dt::date between TO_DATE (?, 'DD/MM/YYYY') and TO_DATE (?, 'DD/MM/YYYY')) ";
	
	public static String GET_PROFIT_LOSS_EXCEL_HDR ="select (COALESCE(sum(coalesce(credit,0.0))-sum(coalesce(debit,0.0)),0.0)) as amount ,sub_group_code as subGroupCode,account_head accountHeadCode, "
			+ "ah.acct_head_name as accountHeadName from general_ledger gl "
			+ "left join account_head_master ah on ah.acct_head_code = gl.account_head "
			+ "where (gl.ledger_dt::date between TO_DATE (?, 'DD/MM/YYYY') and TO_DATE (?, 'DD/MM/YYYY')) ";

	public static String GET_PROFIT_LOSS_EXCEL_HDR_AED ="select (COALESCE(sum(coalesce(local_amt_credit_aed,0.0))-sum(coalesce(local_amt_debit_aed,0.0)),0.0)) as amount ,sub_group_code as subGroupCode,account_head accountHeadCode, "
			+ "ah.acct_head_name as accountHeadName from general_ledger gl "
			+ "left join account_head_master ah on ah.acct_head_code = gl.account_head "
			+ "where (gl.ledger_dt::date between TO_DATE (?, 'DD/MM/YYYY') and TO_DATE (?, 'DD/MM/YYYY')) ";

	public static String GET_VOYAGE_ROUTE = "SELECT string_agg(voyage_id || ' -> ' || port_rotation,' | ') AS voyage_port_rotation FROM fn_pnl_voyage_port_rotation(?)";
	
	public static String GET_SAILING_DATE = "select * from fn_pnl_getsailing_date(?,?,?,?)";

	public static String GET_VOY_TOT_DAYS = "SELECT * from fn_pnl_getvoytotdays(?,?,?,?)";

	public static String GET_TOT_TEU_LOADED = "SELECT * from fn_pnl_gettotalteuloaded(?,?,?,?)";

	public static String GET_BUNKER_CONSUM = "SELECT * from fn_pnl_getbunkerconsumption(?,?,?,?)";
	
	public static String GET_REMARKS = "select * from fn_pnl_getremarks(?,?,?,?)";
	
}
 