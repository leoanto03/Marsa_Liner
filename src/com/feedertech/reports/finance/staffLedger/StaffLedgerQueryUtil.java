package com.feedertech.reports.finance.staffLedger;

public class StaffLedgerQueryUtil {

	public static String GET_STAFF_LEDGER_LIST_HDR = "SELECT employeeCode,employeeName,SUM(COALESCE(bcDebit,0.0)) as bcDebit,SUM(COALESCE(tcDebit,0.0)) as tcDebit, "
			+ "SUM(COALESCE(bcCredit,0.0)) as bcCredit,SUM(COALESCE(tcCredit,0.0)) as tcCredit,(SUM(COALESCE(bcDebit,0.0)) - SUM(COALESCE(bcCredit,0.0))) as currentBalance "
			+ "FROM (select SUB_ACCOUNT_CODE employeeCode,EM.NAME as employeeName,VOUCHER_NO as transactionNo, "
			+ "BC_AMOUNT bcDebit,TC_AMOUNT as tcDebit,0.0 as bcCredit,0.0 as tcCredit,CURRENCY as currency, "
			+ "CONVERSION_RATE as exchangeRate,ALLOCATED_BILL as narration,CHEQUE_NO as chequeNo from CASHBANK_PAY_DTL "
			+ "LEFT JOIN STAFF_MASTER EM ON EM.ACCT_CODE = SUB_ACCOUNT_CODE where SUB_ACCOUNT_CODE like 'ST%'  UNION "
			+ "select SUB_ACCOUNT_CODE employeeCode,EM.NAME as employeeName,PURCHASE_INV_NO as transactionNo, "
			+ "BC_AMOUNT bcDebit,TC_AMOUNT as tcDebit,0.0 as bcCredit,0.0 as tcCredit,CURRENCY as currency, "
			+ "EXCHANGE_RATE as exchangeRate,SHT_DETAILS as narration,'' as chequeNo from PURCHASE_INVOICE_DTL "
			+ "LEFT JOIN STAFF_MASTER EM ON EM.ACCT_CODE = SUB_ACCOUNT_CODE where SUB_ACCOUNT_CODE like 'ST%'  UNION "
			+ "select SUB_ACCOUNT_CODE employeeCode,EM.NAME as employeeName,VOUCHER_NO as transactionNo, "
			+ "0.0 as bcDebit, 0.0 as tcDebit,BC_AMOUNT as bcCredit,TC_AMOUNT as tcCredit,CURRENCY as currency, "
			+ "CONVERSION_RATE as exchangeRate,SHORT_DTL as narration,CHEQUE_NO as chequeNo from CASHBANK_RECEIPT_DTL "
			+ "LEFT JOIN STAFF_MASTER EM ON EM.ACCT_CODE = SUB_ACCOUNT_CODE where SUB_ACCOUNT_CODE like 'ST%' UNION "
			+ "select SUB_ACCOUNT_CODE employeeCode,EM.NAME as employeeName,JOURNAL_NO as transactionNo,JOURNAL_DEBITUSD as bcDebit, "
			+ "JOURNAL_DEBIT as tcDebit,JOURNAL_CREDITUSD as bcCredit,JOURNAL_CREDIT as tcCredit,JOURNAL_CURRENCY as currency, "
			+ "JOURNAL_EXCHANGE_RATE as exchangeRate,JOURNAL_NARRATION as narration,'' as chequeNo from JOURNALVOUCHER_DTL "
			+ "LEFT JOIN STAFF_MASTER EM ON EM.ACCT_CODE = SUB_ACCOUNT_CODE where SUB_ACCOUNT_CODE like 'ST%' AND EM.COMPANY_CODE=?) ";

	public static String GET_EMPLOYEE_LIST = "select ACCT_CODE as id,name as text from STAFF_MASTER where upper(company)=? order by name";

	public static String GET_STAFF_LEDGER_LIST_DTL = "select * from (select SUB_ACCOUNT_CODE employeeCode,EM.NAME as employeeName,VOUCHER_NO as transactionNo, "
			+ "BC_AMOUNT bcDebit,TC_AMOUNT as tcDebit,0.0 as bcCredit,0.0 as tcCredit,CURRENCY as currency, "
			+ "CONVERSION_RATE as exchangeRate,ALLOCATED_BILL as narration,CHEQUE_NO as chequeNo from CASHBANK_PAY_DTL "
			+ "LEFT JOIN STAFF_MASTER EM ON EM.ACCT_CODE = SUB_ACCOUNT_CODE where SUB_ACCOUNT_CODE like 'ST%'  UNION "
			+ "select SUB_ACCOUNT_CODE employeeCode,EM.NAME as employeeName,PURCHASE_INV_NO as transactionNo, "
			+ "BC_AMOUNT bcDebit,TC_AMOUNT as tcDebit,0.0 as bcCredit,0.0 as tcCredit,CURRENCY as currency, "
			+ "EXCHANGE_RATE as exchangeRate,SHT_DETAILS as narration,'' as chequeNo from PURCHASE_INVOICE_DTL "
			+ "LEFT JOIN STAFF_MASTER EM ON EM.ACCT_CODE = SUB_ACCOUNT_CODE where SUB_ACCOUNT_CODE like 'ST%'  UNION "
			+ "select SUB_ACCOUNT_CODE employeeCode,EM.NAME as employeeName,VOUCHER_NO as transactionNo, "
			+ "0.0 as bcDebit, 0.0 as tcDebit,BC_AMOUNT as bcCredit,TC_AMOUNT as tcCredit,CURRENCY as currency, "
			+ "CONVERSION_RATE as exchangeRate,SHORT_DTL as narration,CHEQUE_NO as chequeNo from CASHBANK_RECEIPT_DTL "
			+ "LEFT JOIN STAFF_MASTER EM ON EM.ACCT_CODE = SUB_ACCOUNT_CODE where SUB_ACCOUNT_CODE like 'ST%' UNION "
			+ "select SUB_ACCOUNT_CODE employeeCode,EM.NAME as employeeName,JOURNAL_NO as transactionNo,JOURNAL_DEBITUSD as bcDebit, "
			+ "JOURNAL_DEBIT as tcDebit,JOURNAL_CREDITUSD as bcCredit,JOURNAL_CREDIT as tcCredit,JOURNAL_CURRENCY as currency, "
			+ "JOURNAL_EXCHANGE_RATE as exchangeRate,JOURNAL_NARRATION as narration,'' as chequeNo from JOURNALVOUCHER_DTL "
			+ "LEFT JOIN STAFF_MASTER EM ON EM.ACCT_CODE = SUB_ACCOUNT_CODE where SUB_ACCOUNT_CODE like 'ST%') as t1 " + "WHERE employeeCode = ?";

	public static final String GET_STAFF_LEDGER_LIST_PRINT_HDR_FN ="select * from fn_staff_ledger(?, to_date(?,'DD/MM/YYYY'), to_date(?,'DD/MM/YYYY'))";
	
	public static final String GET_STAFF_LEDGER_LIST_PRINT_HDR_FN_STATUS ="select * from fn_staff_ledger_status(?, to_date(?,'DD/MM/YYYY'), to_date(?,'DD/MM/YYYY'))";
	
	public static final String GET_STAFF_LEDGER_LIST_PRINT_HDR_FN_CMPNAME_STATUS ="with gl as (select * from fn_staff_ledger_cmpname_status(?,to_date(?,'DD/MM/YYYY'),to_date(?,'DD/MM/YYYY'))) " + 
			" " + 
			" select case when null_or_empty(employeecode)=true then acct_code else employeecode end as employeecode,case when null_or_empty(employeename)=true then name else employeename end as employeename, " +
			" case when null_or_empty(gl.status)=true then sm.status else gl.status end as status,company,coalesce(openingbalancebc,0) openingbalancebc,coalesce(totalbcdebit,0) totalbcdebit,coalesce(totalbccredit,0) totalbccredit, " +
			" coalesce(closingbalancebc,0) closingbalancebc,coalesce(openingbalancetc,0) openingbalancetc,coalesce(totaltcdebit,0) totaltcdebit,coalesce(totaltccredit,0) totaltccredit,coalesce(closingbalancetc,0) closingbalancetc  " +
			" from staff_master sm left join  gl on sm.acct_code=employeecode ";
	
	public static final String GETCOMPANYUSERLISTSTAFFMAST = "select distinct company as id, company as text from staff_master";
	
	public static final String GETCOMPANYUSERLISTSTAFFMAST2 = "select distinct cu.company_code as id, COALESCE(cu.IS_PRIMARY,0) as baseCompany, "
			+ " cm.SHORT_NAME as text from "
			+ " staff_master sm join company_user cu "
			+ " on cu.company_code = sm.company_code "
			+ " join company_master cm "
			+ " on cm.company_code = cu.company_code " 
			+ " join user_rights_new urn "
			+ " on urn.company_user_id = cu.company_user_id " 
			+ " join form_property fp on fp.form_property_id  = urn.form_property_id where fp.form_code = ? and cu.user_id = ?";
	
	public static final String GET_STAFF_LEDGER_LIST_PRINT_HDR =   "select * from (select employeeCode,employeeName, openingBalanceBC,openingBalanceTC,totalBCDebit, "
			+ "totalBCCredit,closingBalanceBC,closingBalanceTC  from ( "
			+ "WITH T1 as ( "
			+ "select ledger_dt, ACCOUNT_HEAD, PARTICULARS docRef, "
			+ "sub_account_code, coalesce(DEBIT,0) Dr, coalesce(CREDIT,0) Cr, "
			+ "CURRENCY_CODE, COALESCE(LOCAL_DEBIT,0) lDr, COALESCE(LOCAL_CREDIT,0) lCr from general_ledger  where sub_account_code like 'ST%'), "
			+ "TBWithClosing as( SELECT  ledger_dt, ACCOUNT_HEAD, docRef, sub_account_code, Dr,  Cr, SUM(Dr-Cr) "
			+ "over (partition by sub_account_code order by ledger_dt,docRef, sub_account_code)  Cb, "
			+ "CURRENCY_CODE, lDr,  lCr,SUM(lDr-lCr) over (partition by sub_account_code order by ledger_dt,docRef, sub_account_code)  lCb FROM T1), "
			+ "TBWithOpening as (select ledger_dt, ACCOUNT_HEAD, docRef, sub_account_code, COALESCE( LAG(Cb) over(partition by sub_account_code ORDER BY ledger_dt, "
			+ "docRef, sub_account_code),0) Ob,  Dr,  Cr, Cb,CURRENCY_CODE,COALESCE( LAG(lCb) over(partition by sub_account_code ORDER BY ledger_dt, "
			+ "docRef, sub_account_code),0) lOb,  lDr,  lCr, lCb from TBWithClosing ), "
			+ "T as (select T.*, RANK() OVER (PARTITION BY sub_account_code ORDER BY ledger_dt,docRef) sl "
			+ "from TBWithOpening T  where ledger_dt between to_date(?,'DD/MM/YYYY') and to_date(?,'DD/MM/YYYY') "
			+ "),Obal as( SELECT sub_account_code, OB, CURRENCY_CODE, LOB from T where sl = 1), "
			+ "Cbal as(SELECT sub_account_code, CB, CURRENCY_CODE, LCB from T where (sub_account_code, sl) in "
			+ "(select sub_account_code, max(sl) from T group by sub_account_code) GROUP BY sub_account_code,CB,CURRENCY_CODE,LCB ),CrDr as ( "
			+ "SELECT sub_account_code, sum(Dr) Dr , sum(Cr) Cr, sum(lDr) lDr, sum(lCr) lCr  from T group by sub_account_code "
			+ ")select Obal.sub_account_code as employeeCode, name as employeeName, OB as openingBalanceBC, ROUND((OB*3.674),2) as openingBalanceTC,Dr totalBCDebit , "
			+ "Cr as totalBCCredit, Cb as closingBalanceBC , ROUND((Cb*3.674),2) as closingBalanceTC "
			+ "from Obal left outer join Cbal on Obal.sub_account_code = Cbal.sub_account_code "
			+ "left outer join CrDr on Obal.sub_account_code = CrDr.sub_account_code "
			+ "left outer join staff_master on Obal.sub_account_code = ACCT_CODE "
			+ "WHERE COMPANY_CODE=? order by Obal.sub_account_code)  AS T1 union "
			+ "select employeeCode,employeeName, openingBalanceBC,openingBalanceTC,totalBCDebit, "
			+ "totalBCCredit,closingBalanceBC,closingBalanceTC  from ( "
			+ "WITH T1 as ( "
			+ "select ledger_dt, ACCOUNT_HEAD, PARTICULARS docRef, "
			+ "sub_account_code, coalesce(DEBIT,0) Dr, coalesce(CREDIT,0) Cr, "
			+ "CURRENCY_CODE, COALESCE(LOCAL_DEBIT,0) lDr, COALESCE(LOCAL_CREDIT,0) lCr from general_ledger  where sub_account_code like 'ST%'), "
			+ "TBWithClosing as( SELECT  ledger_dt, ACCOUNT_HEAD, docRef, sub_account_code, Dr,  Cr, SUM(Dr-Cr) "
			+ "over (partition by sub_account_code order by ledger_dt,docRef, sub_account_code)  Cb, "
			+ "CURRENCY_CODE, lDr,  lCr,SUM(lDr-lCr) over (partition by sub_account_code order by ledger_dt,docRef, sub_account_code)  lCb FROM T1), "
			+ "TBWithOpening as (select ledger_dt, ACCOUNT_HEAD, docRef, sub_account_code, COALESCE( LAG(Cb) over(partition by sub_account_code ORDER BY ledger_dt, "
			+ "docRef, sub_account_code),0) Ob,  Dr,  Cr, Cb,CURRENCY_CODE,COALESCE( LAG(lCb) over(partition by sub_account_code ORDER BY ledger_dt, "
			+ "docRef, sub_account_code),0) lOb,  lDr,  lCr, lCb from TBWithClosing ), "
			+ "T as (select T.*, RANK() OVER (PARTITION BY sub_account_code ORDER BY ledger_dt,docRef) sl "
			+ "from TBWithOpening T "
			+ "),Obal as( SELECT sub_account_code, OB, CURRENCY_CODE, LOB from T where sl = 1), "
			+ "Cbal as(SELECT sub_account_code, CB, CURRENCY_CODE, LCB from T where (sub_account_code, sl) in "
			+ "(select sub_account_code, max(sl) from T group by sub_account_code) GROUP BY sub_account_code,CB,CURRENCY_CODE,LCB ),CrDr as ( "
			+ "SELECT sub_account_code, sum(Dr) Dr , sum(Cr) Cr, sum(lDr) lDr, sum(lCr) lCr  from T group by sub_account_code "
			+ ")select Obal.sub_account_code as employeeCode, name as employeeName, Cb  as openingBalanceBC, ROUND((Cb*3.674),2) as openingBalanceTC,Dr totalBCDebit , "
			+ "Cr as totalBCCredit, Cb as closingBalanceBC , ROUND((Cb*3.674),2) as closingBalanceTC "
			+ "from Obal left outer join Cbal on Obal.sub_account_code = Cbal.sub_account_code "
			+ "left outer join CrDr on Obal.sub_account_code = CrDr.sub_account_code "
			+ "left outer join staff_master on Obal.sub_account_code = ACCT_CODE "
			+ "WHERE COMPANY_CODE=? and obal.sub_account_code not in (select sub_account_code "
			+ "from general_ledger WHERE  sub_account_code LIKE 'ST%' and ledger_dt BETWEEN To_date(?, 'DD/MM/YYYY') "
			+ "AND To_date(?, 'DD/MM/YYYY') ) order by Obal.sub_account_code )  AS T1 ) as final";
			

	public static String GET_STAFF_LEDGER_LIST_PRINT_DTL ="SELECT to_Char(transactionDate,'DD/MM/YYYY') transactionDate,transactionNo, Narration, bcDebit, bcCredit,tcDebit,tcCredit,currency,exchangeRate, "
			+ "(bcDebit-bcCredit) as bcAmount,(tcDebit-tcCredit) as tcAmount "
			+ "FROM (WITH T1 as (select ledger_dt, ACCOUNT_HEAD, PARTICULARS docRef, sub_account_code, coalesce(DEBIT,0) Dr, coalesce(CREDIT,0) Cr, "
			+ "CURRENCY_CODE,"
//			+ " coalesce(LOCAL_DEBIT,0) lDr, coalesce(LOCAL_CREDIT,0) lCr,"
			+ "case when CURRENCY_CODE !='AED' then coalesce(DEBIT*3.674,0)  else coalesce(LOCAL_DEBIT, 0) end as lDr,"
			+ "case when CURRENCY_CODE !='AED' then coalesce(CREDIT*3.674,0) else coalesce(LOCAL_CREDIT, 0) end as lCr,"
			+ "Narration,CONVERSION_RATE as exchangeRate from general_ledger "
			+ "where sub_account_code like 'ST%' "
			+ "order by 1),TBWithClosing as( SELECT  ledger_dt, ACCOUNT_HEAD, docRef, sub_account_code, Dr,  Cr, "
			+ "SUM(Dr-Cr) over (partition by sub_account_code order by ledger_dt,docRef, sub_account_code)  Cb, "
			+ "CURRENCY_CODE, lDr,  lCr,Narration,exchangeRate, "
			+ "SUM(lDr-lCr) over (partition by sub_account_code order by ledger_dt,docRef, sub_account_code)  lCb "
			+ "FROM T1),TBWithOpening as( select ledger_dt, ACCOUNT_HEAD, docRef, sub_account_code, "
			+ "coalesce( LAG(Cb) over(partition by sub_account_code ORDER BY ledger_dt, docRef, sub_account_code),0) Ob,  Dr,  Cr, Cb, "
			+ "CURRENCY_CODE,Narration,exchangeRate, "
			+ "coalesce( LAG(lCb) over(partition by sub_account_code ORDER BY ledger_dt, docRef, sub_account_code),0) lOb,  lDr,  lCr, lCb "
			+ "from TBWithClosing )select ledger_dt as transactionDate,docRef as transactionNo,Narration,DR as bcDebit,CR as bcCredit, "
			+ "LDR as tcDebit,LCR as tcCredit,CURRENCY_CODE as currency ,exchangeRate "
			+ "from TBWithOpening where ledger_dt between to_date(?,'DD/MM/YYYY') and to_date(?,'DD/MM/YYYY') "
			+ " and sub_account_code = ? order by sub_account_code, ledger_dt, docRef,Narration) as t1";
	
	public static String GET_STAFF_LEDGER_EMP_LIST ="select name as employeeName, acct_code as employeeCode, company as companyName, department as department, "
			+ " position as position, company_code as companyCode, status as status from staff_master ";
	
	public static String EDIT_STAFF_LEDGER_EMP_LIST ="update staff_master set status = ? where acct_code = ?";

	public static String GET_CONSOLIDATED_STAFF_DATA = "with gl as( " + 
			" select ACCOUNT_HEAD as mainAccountCode,ACCT_HEAD_NAME mainAccountName,SUB_ACCOUNT_CODE as subAccountCode, SM.name as subAccountName ,Particulars as transactionNo,TO_CHAR(LEDGER_DT,'DD/MM/YYYY') as transactionDate, NARRATION as narration,coalesce(DEBIT, 0) as bcDebit ,coalesce(CREDIT, 0) as bcCredit,case when CURRENCY_CODE !='AED' then coalesce(DEBIT*3.674,0)  else coalesce(LOCAL_DEBIT, 0) end as tcDebit,case when CURRENCY_CODE !='AED' then coalesce(CREDIT*3.674,0) else coalesce(LOCAL_CREDIT, 0) end as tcCredit,CURRENCY_CODE as currency ,CONVERSION_RATE as exchangeRate from GENERAL_LEDGER  " + 
			" LEFT JOIN ACCOUNT_HEAD_MASTER AH ON AH.ACCT_HEAD_CODE=GENERAL_LEDGER.ACCOUNT_HEAD  " + 
			" LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE = SUB_ACCOUNT_CODE  " + 
			" where SUB_ACCOUNT_CODE LIKE 'ST%' AND LEDGER_DT  between TO_DATE(?,'DD/MM/YYYY') and to_date(?,'DD/MM/YYYY')  " + 
			" ) " + 
			" " + 
			" select sm.company company,mainAccountCode,mainAccountName,case when null_or_empty(subAccountCode)=true then sm.acct_code else subAccountCode end as subAccountCode,case when null_or_empty(subAccountName)=true then sm.name else subAccountName end as subAccountName,transactionNo,transactionDate,narration,coalesce(bcDebit, 0) as bcDebit,coalesce(bcCredit, 0) as bcCredit,coalesce(tcDebit,0) tcDebit from staff_master sm left join  gl on sm.acct_code=subaccountcode";
}
