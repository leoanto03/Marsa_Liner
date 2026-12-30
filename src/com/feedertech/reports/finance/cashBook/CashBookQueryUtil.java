package com.feedertech.reports.finance.cashBook;

public class CashBookQueryUtil {

	public static String GET_CASH_ACCOUNT = "select GL.ACCOUNT_HEAD as accountCode, AM.ACCT_HEAD_NAME as accountName ,sum(DEBIT) as debit,SUM(CREDIT) as credit, sum(DEBIT)-SUM(CREDIT) as currentBalance from GENERAL_LEDGER GL LEFT JOIN ACCOUNT_HEAD_MASTER AM"
			+ " ON GL.ACCOUNT_HEAD = AM.ACCT_HEAD_CODE  where ACCOUNT_HEAD in (select trim(cc) cc from unnest(string_to_array(?, ',')) cc) and GL.LEDGER_DT "
			+ " between TO_DATE(?,'DD/MM/YYYY') and TO_DATE(?,'DD/MM/YYYY') ";

	public static String GET_SUB_DATA = "select Particulars as transactionNo, TO_CHAR(LEDGER_DT,'DD/MM/YYYY') as transactionDate,NARRATION as narration,COALESCE(DEBIT, 0) as bcDebit ,COALESCE(CREDIT, 0) as bcCredit,COALESCE(LOCAL_DEBIT, 0) as tcDebit,COALESCE(LOCAL_CREDIT, 0) as tcCredit from GENERAL_LEDGER "
			+ " where ACCOUNT_HEAD= ? AND LEDGER_DT  between TO_DATE(?,'DD/MM/YYYY') and TO_DATE(?,'DD/MM/YYYY') ";

	public static String GET_ACCOUNT_LIST = "select ACCT_HEAD_CODE as accountCode ,ACCT_HEAD_CODE||'-'||ACCT_HEAD_NAME as accountName from  ACCOUNT_HEAD_MASTER where SUBGROUP_ACCT_CODE = ? order by ACCT_HEAD_CODE";
	
	public static String GET_CONSOLIDATED_CASH_DATA = "select ACCOUNT_HEAD as mainAccountCode,ACCT_HEAD_NAME mainAccountName,Particulars as transactionNo, TO_CHAR(LEDGER_DT,'DD/MM/YYYY') as transactionDate,NARRATION as narration,COALESCE(DEBIT, 0) as bcDebit ,COALESCE(CREDIT, 0) as bcCredit,COALESCE(LOCAL_DEBIT, 0) as tcDebit,COALESCE(LOCAL_CREDIT, 0) as tcCredit from GENERAL_LEDGER LEFT JOIN ACCOUNT_HEAD_MASTER AH ON AH.ACCT_HEAD_CODE=GENERAL_LEDGER.ACCOUNT_HEAD"
			+ " where SUB_GROUP_CODE='1002' AND LEDGER_DT  between TO_DATE(?,'DD/MM/YYYY') and TO_DATE(?,'DD/MM/YYYY') ";
}
