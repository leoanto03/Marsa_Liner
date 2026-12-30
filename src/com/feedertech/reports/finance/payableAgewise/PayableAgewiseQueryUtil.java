package com.feedertech.reports.finance.payableAgewise;

public class PayableAgewiseQueryUtil {

	public final static String GET_PAYABLE_AGEWISE_HDR_1 = "WITH I AS (select * from ( "
			+ "select SUPPLIER as SUPPLIER,INVOICE_NO as INVOICENO,INVOICE_DT as INVOICEDATE,BC_AMOUNT as INVOICEAMOUNT,COMPANY_CODE companyCode "
			+ "from PURCHASE_INVOICE_HDR UNION "
			+ "select SUPPLIER_CODE as SUPPLIER,DISBURSEMENT_CODE as INVOICENO,DISBURSEMENT_DATE as INVOICEDATE,AMOUNT_USD as INVOICEAMOUNT, "
			+ "COMPANY_CODE companyCode from DISBURSEMENT_ACCOUNTING_HDR)  temp " + "WHERE ";
	
	public final static String GET_PAYABLE_AGEWISE_HDR_2 = "),R as("
	+ "select INVOICE, Sum(RCD_AMT_USD) RCDAMD from CB_PAYMENT_INVOICE_DTL CBI "
	+ "left join CASHBANK_PAY_HDR CBH ON CBH.VOUCHER_NO = CBI.PAYMENT_VOUCHER_NO "
	+ "WHERE  ";
	
	public final static String GET_PAYABLE_AGEWISE_HDR_3 = "( select SUPPLIER, INVOICEAMOUNT - NVL(RCDAMD,0) Balance, trunc(sysdate) - trunc(INVOICEDATE)  age_in_days "
	+ "  from I left outer join R on I.INVOICENO = R.INVOICE   where INVOICEAMOUNT != NVL(RCDAMD,0)),P as ( select SUPPLIER, "
	+ "  sum( case when age_in_days <=15 then  balance else 0 end) below15days, "
	+ "   sum(case when age_in_days between 16 and 30 then  balance else 0 end) days30, "
	+ "   sum(case when age_in_days between 31 and 45 then  balance else 0 end) days45, "
	+ "   sum(case when age_in_days between 46 and 90 then  balance else 0 end) days90, "
	+ "   sum(case when age_in_days between 91 and 180 then  balance else 0 end) days180, "
	+ "   sum(case when age_in_days > 180 then  balance else 0 end) above180days from T1 "
	+ "  group by SUPPLIER ) select V.ACCT_HEAD_CODE as supplierCode, VENDOR_NAME supplierName, below15days,days30, "
	+ "  days45,days90,days180,above180days " + "  from P , VENDOR_MASTER V where P.SUPPLIER = V.ACCT_HEAD_CODE";
	
	public final static String GET_PAYABLE_AGEWISE_HDR_OLD = "WITH I AS (select * from ( "
			+ "select SUPPLIER as SUPPLIER,INVOICE_NO as INVOICENO,INVOICE_DT as INVOICEDATE,BC_AMOUNT as INVOICEAMOUNT,COMPANY_CODE companyCode "
			+ "from PURCHASE_INVOICE_HDR UNION "
			+ "select SUPPLIER_CODE as SUPPLIER,DISBURSEMENT_CODE as INVOICENO,DISBURSEMENT_DATE as INVOICEDATE,AMOUNT_USD as INVOICEAMOUNT, "
			+ "COMPANY_CODE companyCode from DISBURSEMENT_ACCOUNTING_HDR)  temp " + "WHERE INVOICEDATE<TO_DATE(?,'DD-MM-YYYY') and companyCode in (?)),R as( "
			+ "select INVOICE, Sum(RCD_AMT_USD) RCDAMD from CB_PAYMENT_INVOICE_DTL CBI "
			+ "left join CASHBANK_PAY_HDR CBH ON CBH.VOUCHER_NO = CBI.PAYMENT_VOUCHER_NO "
			+ "WHERE CBH.VOUCHER_DT < TO_DATE(?,'DD-MM-YYYY') group by INVOICE),T1 as "
			+ "( select SUPPLIER, INVOICEAMOUNT - NVL(RCDAMD,0) Balance, trunc(sysdate) - trunc(INVOICEDATE)  age_in_days "
			+ "  from I left outer join R on I.INVOICENO = R.INVOICE   where INVOICEAMOUNT != NVL(RCDAMD,0)),P as ( select SUPPLIER, "
			+ "  sum( case when age_in_days <=15 then  balance else 0 end) below15days, "
			+ "   sum(case when age_in_days between 16 and 30 then  balance else 0 end) days30, "
			+ "   sum(case when age_in_days between 31 and 45 then  balance else 0 end) days45, "
			+ "   sum(case when age_in_days between 46 and 90 then  balance else 0 end) days90, "
			+ "   sum(case when age_in_days between 91 and 180 then  balance else 0 end) days180, "
			+ "   sum(case when age_in_days > 180 then  balance else 0 end) above180days from T1 "
			+ "  group by SUPPLIER ) select V.ACCT_HEAD_CODE as supplierCode, VENDOR_NAME supplierName, below15days,days30, "
			+ "  days45,days90,days180,above180days " + "  from P , VENDOR_MASTER V where P.SUPPLIER = V.ACCT_HEAD_CODE";

	public final static String GET_PAYABLE_AGEWISE_DTL_1 =  "WITH I AS (select * from ( "
			+ "select SUPPLIER as SUPPLIER,INVOICE_NO as INVOICENO,INVOICE_DT as INVOICEDATE,BC_AMOUNT as INVOICEAMOUNT, COMPANY_CODE companyCode "
			+ "from PURCHASE_INVOICE_HDR UNION "
			+ "select SUPPLIER_CODE as SUPPLIER,DISBURSEMENT_CODE as INVOICENO,DISBURSEMENT_DATE as INVOICEDATE,AMOUNT_USD as INVOICEAMOUNT, "
			+ "COMPANY_CODE companyCode from DISBURSEMENT_ACCOUNTING_HDR)  temp " + "WHERE ";
	
	public final static String GET_PAYABLE_AGEWISE_DTL_2 = "),R as( "
		+ "select INVOICE, Sum(RCD_AMT_USD) RCDAMD from CB_PAYMENT_INVOICE_DTL CBI "
		+ "left join CASHBANK_PAY_HDR CBH ON CBH.VOUCHER_NO = CBI.PAYMENT_VOUCHER_NO "
		+ "WHERE ";
	
	public final static String GET_PAYABLE_AGEWISE_DTL_3 = " Pending as (select INVOICENO, INVOICEDATE, INVOICEAMOUNT, NVL(RCDAMD,0) RCDAMD , "
			+ "INVOICEAMOUNT - NVL(RCDAMD,0) Balance, trunc(sysdate) - trunc(INVOICEDATE)  age_in_days  from I "
			+ "left outer join R on I.INVOICENO = R.INVOICE   where INVOICEAMOUNT != NVL(RCDAMD,0)) "
			+ "select INVOICENO as invoiceNO, TO_CHAR(INVOICEDATE,'DD-MM-YYYY') as invoiceDate, INVOICEAMOUNT invoiceAmount, RCDAMD receivedAmount, "
			+ "Balance balanceAmount, age_in_days,   case when age_in_days <=15 then  balance else 0 end below15days, "
			+ "case when age_in_days between 16 and 30 then  balance else 0 end days30, "
			+ "case when age_in_days between 31 and 45 then  balance else 0 end days45, "
			+ "case when age_in_days between 46 and 90 then  balance else 0 end days90, "
			+ "case when age_in_days between 91 and 180 then  balance else 0 end days180, "
			+ "case when age_in_days > 180 then  balance else 0 end above180days from Pending";
	
	public final static String GET_PAYABLE_AGEWISE_DTL_OLD = "WITH I AS (select * from ( "
			+ "select SUPPLIER as SUPPLIER,INVOICE_NO as INVOICENO,INVOICE_DT as INVOICEDATE,BC_AMOUNT as INVOICEAMOUNT "
			+ "from PURCHASE_INVOICE_HDR UNION "
			+ "select SUPPLIER_CODE as SUPPLIER,DISBURSEMENT_CODE as INVOICENO,DISBURSEMENT_DATE as INVOICEDATE,AMOUNT_USD as INVOICEAMOUNT "
			+ "from DISBURSEMENT_ACCOUNTING_HDR)  temp " + "WHERE SUPPLIER = ? AND INVOICEDATE <TO_DATE(?,'DD-MM-YYYY')),R as( "
			+ "select INVOICE, Sum(RCD_AMT_USD) RCDAMD from CB_PAYMENT_INVOICE_DTL CBI "
			+ "left join CASHBANK_PAY_HDR CBH ON CBH.VOUCHER_NO = CBI.PAYMENT_VOUCHER_NO "
			+ "WHERE CBI.ACCT_HEAD =  ? AND CBH.VOUCHER_DT <TO_DATE(?,'DD-MM-YYYY') group by INVOICE), "
			+ "Pending as (select INVOICENO, INVOICEDATE, INVOICEAMOUNT, NVL(RCDAMD,0) RCDAMD , "
			+ "INVOICEAMOUNT - NVL(RCDAMD,0) Balance, trunc(sysdate) - trunc(INVOICEDATE)  age_in_days  from I "
			+ "left outer join R on I.INVOICENO = R.INVOICE   where INVOICEAMOUNT != NVL(RCDAMD,0)) "
			+ "select INVOICENO as invoiceNO, TO_CHAR(INVOICEDATE,'DD-MM-YYYY') as invoiceDate, INVOICEAMOUNT invoiceAmount, RCDAMD receivedAmount, "
			+ "Balance balanceAmount, age_in_days,   case when age_in_days <=15 then  balance else 0 end below15days, "
			+ "case when age_in_days between 16 and 30 then  balance else 0 end days30, "
			+ "case when age_in_days between 31 and 45 then  balance else 0 end days45, "
			+ "case when age_in_days between 46 and 90 then  balance else 0 end days90, "
			+ "case when age_in_days between 91 and 180 then  balance else 0 end days180, "
			+ "case when age_in_days > 180 then  balance else 0 end above180days from Pending";

}
