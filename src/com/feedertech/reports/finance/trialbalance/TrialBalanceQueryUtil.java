package com.feedertech.reports.finance.trialbalance;

public class TrialBalanceQueryUtil {
	
	public static String  GET_APPLICATION_LIST= "select application_id as id,application_name as text from application_hdr";
	
	public static String  GET_APPLICATIONCOMPANY_LIST= "select appcompid as id,application_companyname as text from application_dtl";
	
	public static String  GET_APPLICATIONCOMPANY_LISTALL= "select appcompid as id,application_companyname as text,application_id as appid from application_dtl";


	public static String  GET_COMPANY_LIST= "select company_code as id,company_code || ' - ' || company_name as text,location as company from company_master";
	
	public static String GET_AccountHead_LIST = "select acct_head_code as id,acct_head_code || ' - ' || acct_head_name as text from account_head_master order by acct_head_code";

	public static String GET_SUBGRP_LIST = "select SUB_GROUP_ACCT_CODE as id,SUB_GROUP_ACCT_CODE || ' - ' || SUB_GROUP_ACCT_NAME as text from SUB_GROUP_ACCT_MASTER order by SUB_GROUP_ACCT_CODE";
	
	public static String GET_SUBGRP_LIST_MYRA = "select SUB_GROUP_ACCT_CODE as id,SUB_GROUP_ACCT_CODE || ' - ' || SUB_GROUP_ACCT_NAME as text from SUB_GROUP_ACCT_MASTER where sub_group_acct_code  in('1008','1009','2002','2004') order by SUB_GROUP_ACCT_NAME";

	public static String GET_TB_SG_LEVEL_LIST = "select SUB_GROUP_CODE as subGroupCode, sub_group_name as subGroupName, openingbalancebc as openingBalance, totalbcdebit as debitAmount, totalbccredit as creditAmount, closingbalancebc as currentBalance, localopeningbalancebc, localtotalbcdebit, localtotalbccredit, localclosingbalancebc, usdopeningbaldebit as usdOpeningBalDebit, usdopeningbalcredit as usdOpeningBalCredit, usdclosingbaldebit as usdClosingBalDebit, usdclosingbalcredit as usdClosingBalCredit";

	
	public static String GET_TB_AH_LEVEL_LIST = " select acct_head_code as acctHeadCode, acct_head_name as acctHeadName,openingbalancebc as openingBalance, "
												+ " totalbcdebit as debitAmount, totalbccredit as creditAmount, closingbalancebc as currentBalance,localopeningbalancebc,localtotalbcdebit,localtotalbccredit,localclosingbalancebc,usdopeningbaldebit as usdOpeningBalDebit, usdopeningbalcredit as usdOpeningBalCredit, usdclosingbaldebit as usdClosingBalDebit, usdclosingbalcredit as usdClosingBalCredit";
	
	public static String GET_TB_AH_LEVEL_LIST_ACCOUNT = " select acct_head_code as entitycode,acct_head_code as coa, acct_head_name as acctHeadName,"
    + "totalbcdebit as debitAmount, totalbccredit as creditAmount, totalbcdebit-totalbccredit as currentBalance";
	
	public static String GET_TB_SA_LEVEL_LIST =" select accountheadcode as acctHeadCode,subaccountcode as subAccountCode,subaccountname as subAccountName , "
			+ " openingbalancebc as openingBalance, totalbcdebit as debitAmount, totalbccredit as creditAmount, closingbalancebc as currentBalance,localopeningbalancebc,localtotalbcdebit,localtotalbccredit,localclosingbalancebc,usdopeningbaldebit as usdOpeningBalDebit, usdopeningbalcredit as usdOpeningBalCredit, usdclosingbaldebit as usdClosingBalDebit, usdclosingbalcredit as usdClosingBalCredit ";
	
	public static String GET_TB_SG_LEVEL_LIST_AED = "select SUB_GROUP_CODE as subGroupCode, sub_group_name as subGroupName, openingbalancebc as openingBalance, totalbcdebit as debitAmount, totalbccredit as creditAmount, closingbalancebc as currentBalance, localopeningbalancebc, localtotalbcdebit, localtotalbccredit, localclosingbalancebc, usdopeningbaldebit as usdOpeningBalDebit, usdopeningbalcredit as usdOpeningBalCredit, usdclosingbaldebit as usdClosingBalDebit, usdclosingbalcredit as usdClosingBalCredit";

	public static String GET_TB_AH_LEVEL_LIST_AED = " select acct_head_code as acctHeadCode, acct_head_name as acctHeadName,openingbalancebc as openingBalance, "
												+ " totalbcdebit as debitAmount, totalbccredit as creditAmount, closingbalancebc as currentBalance,localopeningbalancebc,localtotalbcdebit,localtotalbccredit,localclosingbalancebc,usdopeningbaldebit as usdOpeningBalDebit, usdopeningbalcredit as usdOpeningBalCredit, usdclosingbaldebit as usdClosingBalDebit, usdclosingbalcredit as usdClosingBalCredit";

	public static String GET_TB_SA_LEVEL_LIST_AED =" select accountheadcode as acctHeadCode,subaccountcode as subAccountCode,subaccountname as subAccountName , "
			+ " openingbalancebc as openingBalance, totalbcdebit as debitAmount, totalbccredit as creditAmount, closingbalancebc as currentBalance,localopeningbalancebc,localtotalbcdebit,localtotalbccredit,localclosingbalancebc,usdopeningbaldebit as usdOpeningBalDebit, usdopeningbalcredit as usdOpeningBalCredit, usdclosingbaldebit as usdClosingBalDebit, usdclosingbalcredit as usdClosingBalCredit ";

	public static String GET_TB_Payer_LEVEL_LIST = " select payercode as subGroupCode, payername as subGroupName ,openingbalancebc as openingBalance, "
			+ " totalbcdebit as debitAmount, totalbccredit as creditAmount, closingbalancebc as currentBalance,localopeningbalancebc,localtotalbcdebit,localtotalbccredit,localclosingbalancebc,usdopeningbaldebit as usdOpeningBalDebit, usdopeningbalcredit as usdOpeningBalCredit, usdclosingbaldebit as usdClosingBalDebit, usdclosingbalcredit as usdClosingBalCredit";
	
	public static String GET_TB_TRANSACTION_LEVEL_LIST = "  WITH T1 as (select   particulars, Dt,  sum(Dr) DR,  sum(Cr) CR  from ( "
			+ "  select  particulars ,  LEDGER_DT  as Dt, coalesce(DEBIT,0) Dr, coalesce(CREDIT,0) Cr "
			+ " from general_ledger  where company_code = ?  and account_head = ? ) T "
			+ " group by particulars, Dt ), T2 as (SELECT  particulars, Dt, Dr,  Cr,  SUM(Dr-Cr) over (order by Dt, particulars)  Cb "
			+ "  FROM T1 ),T3 as (select particulars, Dt,  coalesce( LAG(Cb) over( ORDER BY Dt, particulars),0) Ob,  Dr,  Cr, Cb from T2 ) "
			+ " select particulars as transactionNo,TO_CHAR(DT,'DD/MM/YYYY') as ledgerDate,OB as OpeningBalance,DR as debitAmount,CR as creditAmount, "
			+ " CB as currentBalance from T3 where Dt between TO_DATE (?, 'DD-MM-YYYY') and  TO_DATE (?, 'DD-MM-YYYY') ";

	public static String GET_TB_TRANSACTION_LEVEL_LIST_ALL_COMPANY = "  WITH T1 as (select   particulars, Dt,  sum(Dr) DR,  sum(Cr) CR  from ( "
			+ "  select  particulars ,  LEDGER_DT  as Dt, coalesce(DEBIT,0) Dr, coalesce(CREDIT,0) Cr "
			+ " from general_ledger  where account_head = ? ) T "
			+ " group by particulars, Dt ), T2 as (SELECT  particulars, Dt, Dr,  Cr,  SUM(Dr-Cr) over (order by Dt, particulars)  Cb "
			+ "  FROM T1 ),T3 as (select particulars, Dt,  coalesce( LAG(Cb) over( ORDER BY Dt, particulars),0) Ob,  Dr,  Cr, Cb from T2 ) "
			+ " select particulars as transactionNo,TO_CHAR(DT,'DD/MM/YYYY') as ledgerDate,OB as OpeningBalance,DR as debitAmount,CR as creditAmount, "
			+ " CB as currentBalance from T3 where Dt between TO_DATE (?, 'DD-MM-YYYY') and  TO_DATE (?, 'DD-MM-YYYY') ";

	public static String GET_SUB_GROUP_ACCT_NAME = "select SUB_GROUP_ACCT_CODE,SUB_GROUP_ACCT_NAME from SUB_GROUP_ACCT_MASTER where type=? order by SUB_GROUP_ACCT_NAME asc";

	
	public static String GET_TB_TRANSACTION_LEVEL_EXCL_RP = "WITH T1 as (select   particulars, Dt,  sum(Dr) DR,  sum(Cr) CR  from ( "
			+ "  select  particulars ,  TO_CHAR(LEDGER_DT,'DD/MM/YYYY')  as Dt, coalesce(DEBIT,0) Dr, coalesce(CREDIT,0) Cr "
			+ " from general_ledger  where company_code = ?  and account_head = ? "
			+ "  AND (SUB_ACCOUNT_CODE NOT IN (select MLO_CODE FROM MLO_MASTER WHERE RELATED_PARTY='Y') " + " OR SUB_ACCOUNT_CODE IS NULL )) T "
			+ " group by particulars, Dt ), T2 as (SELECT  particulars, Dt, Dr,  Cr,  SUM(Dr-Cr) over (order by Dt, particulars)  Cb "
			+ "  FROM T1 ),T3 as (select particulars, Dt,  coalesce( LAG(Cb) over( ORDER BY Dt, particulars),0) Ob,  Dr,  Cr, Cb from T2 ) "
			+ " select particulars as transactionNo,DT as ledgerDate,OB as OpeningBalance,DR as debitAmount,CR as creditAmount, "
			+ " CB as currentBalance from T3 " + " where Dt between TO_DATE (?, 'DD-MM-YYYY') and  TO_DATE (?, 'DD-MM-YYYY')";

	public static String GET_TB_TRANSACTION_LEVEL_EXCL_RP_ALL_COMPANY = "WITH T1 as (select   particulars, Dt,  sum(Dr) DR,  sum(Cr) CR  from ( "
			+ "  select  particulars ,  TO_CHAR(LEDGER_DT,'DD/MM/YYYY')  as Dt, coalesce(DEBIT,0) Dr, coalesce(CREDIT,0) Cr "
			+ " from general_ledger  where company_code = ?  and account_head = ? "
			+ "  AND (SUB_ACCOUNT_CODE NOT IN (select MLO_CODE FROM MLO_MASTER WHERE RELATED_PARTY='Y') " + " OR SUB_ACCOUNT_CODE IS NULL )) T "
			+ " group by particulars, Dt ), T2 as (SELECT  particulars, Dt, Dr,  Cr,  SUM(Dr-Cr) over (order by Dt, particulars)  Cb "
			+ "  FROM T1 ),T3 as (select particulars, Dt,  coalesce( LAG(Cb) over( ORDER BY Dt, particulars),0) Ob,  Dr,  Cr, Cb from T2 ) "
			+ " select particulars as transactionNo,DT as ledgerDate,OB as OpeningBalance,DR as debitAmount,CR as creditAmount, "
			+ " CB as currentBalance from T3 " + " where Dt between TO_DATE (?, 'DD-MM-YYYY') and  TO_DATE (?, 'DD-MM-YYYY')";

	public static String GET_TB_TRANSACTION_LEVEL_ONLY_RP = "WITH T1 as (select   particulars, Dt,  sum(Dr) DR,  sum(Cr) CR  from ( "
			+ "  select  particulars ,  TO_CHAR(LEDGER_DT,'DD/MM/YYYY')  as Dt, coalesce(DEBIT,0) Dr, coalesce(CREDIT,0) Cr "
			+ " from general_ledger  where company_code = ?  and account_head = ? "
			+ "  AND SUB_ACCOUNT_CODE IN (select MLO_CODE FROM MLO_MASTER WHERE RELATED_PARTY='Y')) T "
			+ " group by particulars, Dt ), T2 as (SELECT  particulars, Dt, Dr,  Cr,  SUM(Dr-Cr) over (order by Dt, particulars)  Cb "
			+ "  FROM T1 ),T3 as (select particulars, Dt,  coalesce( LAG(Cb) over( ORDER BY Dt, particulars),0) Ob,  Dr,  Cr, Cb from T2 ) "
			+ " select particulars as transactionNo,DT as ledgerDate,OB as OpeningBalance,DR as debitAmount,CR as creditAmount, "
			+ " CB as currentBalance from T3   where Dt between TO_DATE (?, 'DD-MM-YYYY') and  TO_DATE (?, 'DD-MM-YYYY')";

	public static String GET_TB_TRANSACTION_LEVEL_ONLY_RP_ALL_COMPANY = "WITH T1 as (select   particulars, Dt,  sum(Dr) DR,  sum(Cr) CR  from ( "
			+ "  select  particulars ,  TO_CHAR(LEDGER_DT,'DD/MM/YYYY')  as Dt, coalesce(DEBIT,0) Dr, coalesce(CREDIT,0) Cr "
			+ " from general_ledger  where account_head = ? "
			+ "  AND SUB_ACCOUNT_CODE IN (select MLO_CODE FROM MLO_MASTER WHERE RELATED_PARTY='Y')) T "
			+ " group by particulars, Dt ), T2 as (SELECT  particulars, Dt, Dr,  Cr,  SUM(Dr-Cr) over (order by Dt, particulars)  Cb "
			+ "  FROM T1 ),T3 as (select particulars, Dt,  coalesce( LAG(Cb) over( ORDER BY Dt, particulars),0) Ob,  Dr,  Cr, Cb from T2 ) "
			+ " select particulars as transactionNo,DT as ledgerDate,OB as OpeningBalance,DR as debitAmount,CR as creditAmount, "
			+ " CB as currentBalance from T3   where Dt between TO_DATE (?, 'DD-MM-YYYY') and  TO_DATE (?, 'DD-MM-YYYY')";

	public static String GET_TRANSACTION_LIST = "select particulars as transactionNo,"
			//COALESCE(debit,0.0) as debitAmount,COALESCE(credit,0.0) as creditAmount 
			+" case when company_code = 'C0017' then COALESCE(LOCAL_CREDIT,0.0) else COALESCE(credit,0.0) end as creditAmount,"
			+" case when company_code = 'C0017' then COALESCE(LOCAL_DEBIT,0.0) else COALESCE(debit,0.0) end as debitAmount,to_char(ledger_dt,'dd/mm/yyyy') as transactionDate,narration as narration  " 
			+" from general_ledger "
			+ "where account_head=? and sub_account_code =? and ledger_dt between to_date(?,'DD-MM-YYYY') and to_date(?,'DD-MM-YYYY')";
	
	public static String GET_TRANSACTION_LIST_SA = "select particulars as transactionNo,"
			//COALESCE(debit,0.0) as debitAmount,COALESCE(credit,0.0) as creditAmount 
			+" case when company_code = 'C0017' then COALESCE(LOCAL_CREDIT,0.0) else COALESCE(credit,0.0) end as creditAmount,"
			+" case when company_code = 'C0017' then COALESCE(LOCAL_DEBIT,0.0) else COALESCE(debit,0.0) end as debitAmount,to_char(ledger_dt,'dd/mm/yyyy') as transactionDate,narration as narration  " 
			+" from general_ledger "
			+ "where account_head=? and (sub_account_code ='' or sub_account_code is null) and ledger_dt between to_date(?,'DD-MM-YYYY') and to_date(?,'DD-MM-YYYY')";
	
	public static String GET_TB_WITH_PLAIN = "select sg as sg,ah as ah,sa as sa,openingbalancebc openingBalBC,totalbcdebit totalBCDebit,totalbccredit totalBCCredit,closingbalancebc closingBalBC,localopeningbalancebc,localtotalbcdebit,localtotalbccredit,localclosingbalancebc,usdopeningbaldebit as usdOpeningBalDebit, usdopeningbalcredit as usdOpeningBalCredit, usdclosingbaldebit as usdClosingBalDebit, usdclosingbalcredit as usdClosingBalCredit from fn_trial_balance(?,to_date(?,'DD/MM/YYYY'),to_date(?,'DD/MM/YYYY'))";

	public static final String PAYABLE_RECEIVABLE = "select * from get_trial_balance_with_sub_accounts(?,?,?,?)";
	/*
	 * ---------------------------------------------------------------
	 * Report Type : WITHNIL / WITHOUTNIL / CONCISE
	 * ---------------------------------------------------------------
	 * All three wrap fn_trial_balance_sg (or fn_trial_balance_sg_aed) in a CTE
	 * named "tb" so the set returning function is evaluated only once.
	 */

	/** Opens the CTE. Caller appends the function call + closing bracket. */
	public static String TB_TYPE_CTE_PREFIX = " with tb as ( select * from ";

	/** WITHOUTNIL : drop rows where every opening / period / closing figure is zero. */
	public static String GET_TB_NON_NIL_FILTER = " ( coalesce(usdopeningbaldebit,0) <> 0 or coalesce(usdopeningbalcredit,0) <> 0 or coalesce(totalbcdebit,0) <> 0 or coalesce(totalbccredit,0) <> 0 or coalesce(usdclosingbaldebit,0) <> 0 or coalesce(usdclosingbalcredit,0) <> 0 ) ";

	/**
	 * CONCISE : sub group figures tagged with their group head (Asset, Liabilities,
	 * Equity, Income, Cost of Sales, Expenses ...) so the service can emit the
	 * section / section total / grand total rows.
	 */
	public static String GET_TB_CONCISE_FROM_CTE = "select coalesce(gh.group_head_code,'ZZ') as groupHeadCode, coalesce(gh.group_head_name,'UNCLASSIFIED') as groupHeadName, coalesce(gh.group_head_id,99) as groupHeadId, trim(tb.sub_group_code) as subGroupCode, coalesce(sg.sub_group_acct_name, tb.sub_group_name) as subGroupName, tb.openingbalancebc as openingBalance, tb.totalbcdebit as debitAmount, tb.totalbccredit as creditAmount, tb.closingbalancebc as currentBalance, tb.localopeningbalancebc, tb.localtotalbcdebit, tb.localtotalbccredit, tb.localclosingbalancebc, tb.usdopeningbaldebit as usdOpeningBalDebit, tb.usdopeningbalcredit as usdOpeningBalCredit, tb.usdclosingbaldebit as usdClosingBalDebit, tb.usdclosingbalcredit as usdClosingBalCredit from tb left outer join sub_group_acct_master sg on trim(sg.sub_group_acct_code) = trim(tb.sub_group_code) left outer join group_head_master gh on trim(gh.group_head_code) = trim(sg.group_head_code)";

	/** Opens the CTE over the account head function. Caller appends the call + closing bracket. */
	public static String TB_TYPE_AH_CTE_PREFIX = " with ah as ( select * from ";

	/** DETAILED : WITHOUTNIL filter, qualified because the account head rows are joined out. */
	public static String GET_TB_AH_NON_NIL_FILTER = " ( coalesce(ah.usdopeningbaldebit,0) <> 0 or coalesce(ah.usdopeningbalcredit,0) <> 0 or coalesce(ah.totalbcdebit,0) <> 0 or coalesce(ah.totalbccredit,0) <> 0 or coalesce(ah.usdclosingbaldebit,0) <> 0 or coalesce(ah.usdclosingbalcredit,0) <> 0 ) ";

	/**
	 * DETAILED : account head figures tagged with their sub group and group head, so the
	 * service can print the statement as group head > sub group > account head > TOTAL.
	 */
	public static String GET_TB_DETAILED_FROM_CTE = "select coalesce(gh.group_head_code,'ZZ') as groupHeadCode, coalesce(gh.group_head_name,'UNCLASSIFIED') as groupHeadName, coalesce(gh.group_head_id,99) as groupHeadId, coalesce(trim(ahm.subgroup_acct_code),'ZZZZ') as subGroupCode, coalesce(sg.sub_group_acct_name,'UNCLASSIFIED') as subGroupName, trim(ah.acct_head_code) as acctHeadCode, ah.acct_head_name as acctHeadName, ah.openingbalancebc as openingBalance, ah.totalbcdebit as debitAmount, ah.totalbccredit as creditAmount, ah.closingbalancebc as currentBalance, ah.localopeningbalancebc, ah.localtotalbcdebit, ah.localtotalbccredit, ah.localclosingbalancebc, ah.usdopeningbaldebit as usdOpeningBalDebit, ah.usdopeningbalcredit as usdOpeningBalCredit, ah.usdclosingbaldebit as usdClosingBalDebit, ah.usdclosingbalcredit as usdClosingBalCredit from ah left outer join account_head_master ahm on trim(ahm.acct_head_code) = trim(ah.acct_head_code) left outer join sub_group_acct_master sg on trim(sg.sub_group_acct_code) = trim(ahm.subgroup_acct_code) left outer join group_head_master gh on trim(gh.group_head_code) = trim(sg.group_head_code)";

	/** DETAILED + WITHNIL : the account heads that never moved. */
	public static String GET_TB_DETAILED_NIL_PADDING = " union all select coalesce(gh.group_head_code,'ZZ') as groupHeadCode, coalesce(gh.group_head_name,'UNCLASSIFIED') as groupHeadName, coalesce(gh.group_head_id,99) as groupHeadId, coalesce(trim(ahm.subgroup_acct_code),'ZZZZ') as subGroupCode, coalesce(sg.sub_group_acct_name,'UNCLASSIFIED') as subGroupName, trim(ahm.acct_head_code) as acctHeadCode, ahm.acct_head_name as acctHeadName, 0 as openingBalance, 0 as debitAmount, 0 as creditAmount, 0 as currentBalance, 0 as localopeningbalancebc, 0 as localtotalbcdebit, 0 as localtotalbccredit, 0 as localclosingbalancebc, 0 as usdOpeningBalDebit, 0 as usdOpeningBalCredit, 0 as usdClosingBalDebit, 0 as usdClosingBalCredit from account_head_master ahm left outer join sub_group_acct_master sg on trim(sg.sub_group_acct_code) = trim(ahm.subgroup_acct_code) left outer join group_head_master gh on trim(gh.group_head_code) = trim(sg.group_head_code) where not exists ( select 1 from ah where trim(ah.acct_head_code) = trim(ahm.acct_head_code) )";

	/** CONCISE + WITHNIL : the untouched sub groups, already tagged with their group head. */
	public static String GET_TB_CONCISE_NIL_PADDING = " union all select coalesce(gh.group_head_code,'ZZ') as groupHeadCode, coalesce(gh.group_head_name,'UNCLASSIFIED') as groupHeadName, coalesce(gh.group_head_id,99) as groupHeadId, trim(sg.sub_group_acct_code) as subGroupCode, sg.sub_group_acct_name as subGroupName, 0 as openingBalance, 0 as debitAmount, 0 as creditAmount, 0 as currentBalance, 0 as localopeningbalancebc, 0 as localtotalbcdebit, 0 as localtotalbccredit, 0 as localclosingbalancebc, 0 as usdOpeningBalDebit, 0 as usdOpeningBalCredit, 0 as usdClosingBalDebit, 0 as usdClosingBalCredit from sub_group_acct_master sg left outer join group_head_master gh on trim(gh.group_head_code) = trim(sg.group_head_code) where not exists ( select 1 from tb where trim(tb.sub_group_code) = trim(sg.sub_group_acct_code) )";

}
