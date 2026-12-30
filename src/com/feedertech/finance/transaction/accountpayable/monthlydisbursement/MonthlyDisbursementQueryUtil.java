package com.feedertech.finance.transaction.accountpayable.monthlydisbursement;

public class MonthlyDisbursementQueryUtil {
	final static String GET_VENDOR = "select vendor_code as id,vendor_name as text from vendor_master order by vendor_name";
	final static String GET_MONTHLY_DISBUR_GROUP = " select VENDOR_NAME as vendorName, VENDOR_CODE as vendorCode,sum(CASE"
			  +" WHEN SUBSTR(DISBURSE_NO,0,2)  = 'DC' or SUBSTR(DISBURSE_NO,0,3)  = 'PIN'  THEN DEBIT_LOCAL "
			  +" else 0 END) as debitLocal,sum(CASE  WHEN SUBSTR(DISBURSE_NO,0,2)  = 'DC' or SUBSTR(DISBURSE_NO,0,3)  = 'PIN'  THEN DEBIT_USD "
			  +" else 0 END) as debitUsd,sum(CASE  WHEN  SUBSTR(DISBURSE_NO,0,3)  = 'PCN'  THEN CREDIT_LOCAL "
			  +" else 0 END) as creditLocal,sum(CASE  WHEN  SUBSTR(DISBURSE_NO,0,3)  = 'PCN'  THEN CREDIT_USD "
			  +" else 0 END) as creditUsd,sum(op) as opLocal,sum(op_usd)as opUsd from VIEW_MONTHLY_DISBURSEMENT where ";
	final static String GET_MONTHLY_DISBUR_LIST = "SELECT  VENDOR_NAME as vendorName, VENDOR_CODE as  vendorCode,PREPARED_BY , CASE "
			  +" WHEN SUBSTR(DISBURSE_NO,0,2)  = 'DC' or SUBSTR(DISBURSE_NO,0,3)  = 'PIN'  THEN DEBIT_LOCAL "
			  +" else 0 END as debitLocal,CASE  WHEN SUBSTR(DISBURSE_NO,0,2)  = 'DC' or SUBSTR(DISBURSE_NO,0,3)  = 'PIN'  THEN DEBIT_USD "
			  +" else 0 END as debitUsd,CASE  WHEN  SUBSTR(DISBURSE_NO,0,3)  = 'PCN'  THEN CREDIT_LOCAL "
			  +" else 0END as creditLocal,CASE  WHEN  SUBSTR(DISBURSE_NO,0,3)  = 'PCN'  THEN CREDIT_USD "
			  +" else 0 END as creditUsd, DISBURSE_NO as disbursementNo, OP, OP_USD  FROM    VIEW_MONTHLY_DISBURSEMENT where  vendor_code=?";
}
