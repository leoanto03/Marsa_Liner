package com.feedertech.reports.finance.cashFlowStatement;

public class CashFlowStatementQueryUtil {

	public static String GET_HDR_LIST = "select 'EXPENSE' as accountHeadName,COALESCE(sum(BC_AMOUNT),0)as Amount from CASHBANK_PAY_HDR "
			+ "WHERE CASHBANK_PAY_HDR.COMPANY_CODE =? and CASHBANK_PAY_HDR.VOUCHER_DT between TO_DATE(?,'DD/MM/YYYY') and TO_DATE(?,'DD/MM/YYYY') and  REVERSE_BB is null UNION "
			+ "select 'INCOME' as accountHeadName,COALESCE(sum(BC_AMOUNT),0) as Amount from CASHBANK_RECEIPT_HDR "
			+ "WHERE CASHBANK_RECEIPT_HDR.COMPANY_CODE=? and CASHBANK_RECEIPT_HDR.VOUCHER_DT between TO_DATE(?,'DD/MM-YYYY') and TO_DATE(?,'DD/MM/YYYY') and REVERSE_BR is null";

	public static String GET_DTL_LIST_EXPENSE = "select BANK_ACCT as accountHeadCode,AH.ACCT_HEAD_NAME as accountHeadName,SUM(CBPH.BC_AMOUNT) as AMOUNT from CASHBANK_PAY_HDR CBPH "
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER AH ON AH.ACCT_HEAD_CODE = CBPH.BANK_ACCT "
			+ "where REVERSE_BB is null AND CBPH.COMPANY_CODE =? and "
			+ "CBPH.VOUCHER_DT between TO_DATE(?,'DD/MM/YYYY') and TO_DATE(?,'DD/MM/YYYY') "
			+ "GROUP BY BANK_ACCT,AH.ACCT_HEAD_NAME ORDER BY BANK_ACCT";

	public static String GET_DTL_LIST_INCOME = "select BANK_ACCT as accountHeadCode,AH.ACCT_HEAD_NAME as accountHeadName,SUM(CBRH.BC_AMOUNT) as AMOUNT from CASHBANK_RECEIPT_HDR CBRH "
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER AH ON AH.ACCT_HEAD_CODE = CBRH.BANK_ACCT "
			+ "where REVERSE_BR is null AND CBRH.COMPANY_CODE=? and "
			+ "CBRH.VOUCHER_DT between TO_DATE(?,'DD/MM/YYYY') and TO_DATE(?,'DD/MM/YYYY') "
			+ "GROUP BY BANK_ACCT,AH.ACCT_HEAD_NAME ORDER BY BANK_ACCT";
	
	
	
	public static String GET_CASH_FLOW="select (COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0)) as amount ,sub_group_code as subaccountHeadCode,account_head accountHeadCode,"+ 
			" ah.acct_head_name as accountHeadName from general_ledger gl "+
			" left join account_head_master ah on ah.acct_head_code = gl.account_head "+  
			" where  ah.acct_head_name  is not null";
			
}
