package com.feedertech.finance.transaction.paymentorder;

public class PaymentOrderQueryUtil {

	public static String sGetOrderList = "SELECT payment_order_no,payment_dt,VENDOR_NAME,supplier,pay_amountusd,pay_amount from VIEW_PAYMENT_ORDER ";

	public static String getAccessStatus = "select * from employee_master where emp_id= ? and ACCESS_STATUS ='Y'";

	public static String getAcctHeadList = "select acct_head_code||'-'||acct_head_name as text , acct_head_code as id from account_head_master WHERE SUBGROUP_ACCT_CODE IN (?,?)";

	public static String accountCategoryList = "select nvl(acct_currency,'USD') currency, nvl(acct_exchange_rate,1) exchangeRate from ACCOUNT_HEAD_MASTER where Acct_Head_Code= ? ";

	public static String GET_PAYMENT_ORDER_LIST = "SELECT payment_order_no as paymentOrderNo, payment_dt as paymentOrderDate , vendor_name as supplierName ,"
			+ " supplier as supplierCode,pay_amountusd as paymentOrderBCAmount, pay_amount as paymentOrderTCAmount from view_payment_order";

	public static String GET_PAYMENT_ORDER_LIST_POR = "SELECT payment_order_no as paymentOrderNo, payment_dt as paymentOrderDate , vendor_name as supplierName , "
			+ "supplier as supplierCode,SUM(pay_amountusd) as paymentOrderTCAmount, SUM(pay_amount) as paymentOrderBCAmount,currency as pocurrency, "
			+ "COALESCE(EX_RATE,1.0) as poexchangeRate,COMPANY_CODE as poCompanyCode,localAmountAed from view_payment_order_new "
			+ "WHERE payment_order_no SIMILAR TO '(POR|HOPOR|MAPOR)%' GROUP BY payment_order_no,payment_dt,vendor_name,supplier,currency,EX_RATE,COMPANY_CODE,localAmountAed";
	
	public static String GET_PAYMENT_ORDER_LIST_POR_SI = "SELECT payment_order_no as paymentOrderNo, payment_dt as paymentOrderDate , vendor_name as supplierName , "
			+ "supplier as supplierCode,SUM(pay_amountusd) as paymentOrderTCAmount, SUM(pay_amount) as paymentOrderBCAmount,currency as pocurrency, "
			+ "COALESCE(EX_RATE,1.0) as poexchangeRate,COMPANY_CODE as poCompanyCode from view_payment_order "
			+ "WHERE payment_order_no LIKE 'SIPOR%' GROUP BY payment_order_no,payment_dt,vendor_name,supplier,currency,EX_RATE,COMPANY_CODE";


	public static String GET_PAYMENT_ORDER_LIST_POR_MA = "SELECT payment_order_no as paymentOrderNo, payment_dt as paymentOrderDate , vendor_name as supplierName , "
			+ "supplier as supplierCode,SUM(pay_amountusd) as paymentOrderTCAmount, SUM(pay_amount) as paymentOrderBCAmount,currency as pocurrency, "
			+ "COALESCE(EX_RATE,1.0) as poexchangeRate,COMPANY_CODE as poCompanyCode from view_payment_order "
			+ "WHERE payment_order_no LIKE 'MAPOR%' GROUP BY payment_order_no,payment_dt,vendor_name,supplier,currency,EX_RATE,COMPANY_CODE";
	
	
	public static String BANK_SG = "select  SUBGROUP_ACCT_CODE from ACCOUNT_HEAD_MASTER where ACCT_HEAD_CODE =?";
	
	public static String BANK_COMPANY= "select  comp_code from ACCOUNT_HEAD_MASTER where ACCT_HEAD_CODE =?";


	public static String GET_COMPANY_ID = "select COMPANY_CODE from employee_master where emp_id = ? ";

	public static String GET_LOCATION = "select COUNTRY as location from company_master where company_code = ?";

	public static String GET_CASH_BANK_PAYMENT_NO = "  select  ? || ABS(to_char(sysdate,'YY')) || "
			+ "  nvl(lpad(to_char(max(to_number(substr(VOUCHER_NO,LENGTH(?|| ABS(to_char(sysdate,'YY')))+1)))+1), "
			+ " decode(length(to_char(max(to_number(substr(VOUCHER_NO,LENGTH(?||  "
			+ " ABS(to_char(sysdate,'YY')))+1)))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char "
			+ " (max(to_number(substr(VOUCHER_NO,LENGTH('BP'|| ABS(to_char(sysdate,'YY')))+1)))+1))),'0'),'00001') as Payment_no "
			+ " from cashbank_pay_hdr	where VOUCHER_NO like ? || ABS(to_char(sysdate,'YY')) ||'%' "
			+ " and VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";

	public static String INSERT_CASH_BANK_PAYMENT_HDR = "insert into cashbank_pay_hdr (VOUCHER_NO,"
			+ "VOUCHER_DT,COMPANY_CODE,PAYMENT_TYPE,BANK_ACCT,EXCHANGE_RATE,narration," + "created_by,created_dt,CHEQUE_NO,TC_AMOUNT,BC_AMOUNT,"
			+ "CHEQUE_DT,Paid_to,REF_NO,local_amt_aed) " + " values(?,to_date(?,'DD/MM/YYYY'),?,?,?,?,?,?,now(),?,?,?," + "to_date(?,'DD/MM/YYYY'),?,?,?)";

	public static String INSERT_CASH_BANK_PAYMENT_DTL = "insert into cashbank_pay_dtl (VOUCHER_NO,ACCT_HEAD,CHEQUE_NO,CHEQUE_DT,ALLOCATED_BILL,CURRENCY,CONVERSION_RATE,TC_AMOUNT,BC_AMOUNT, "
			+ " SUB_GROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,COMPANY,REF_NO,local_amt_aed) values (?,?,?,to_date(?,'DD/MM/YYYY'),?,?,?,?,?,?,?,?,?,?,?)";

	public static String GET_ACCOUNT_CURRENCY = "select ACCT_CURRENCY as currency from ACCOUNT_HEAD_MASTER where ACCT_HEAD_CODE=?";

	public static String GET_EXCHANGE_RATE = "select CURRENCY_DEFAULT from CURRENCY_MASTER where CURRENCY_CODE=?";
	
	public static String CHK_VENDOR_AGENT = "select count(*) from vendor_agent_mapping where trim(acct_head_code) = ?";

}
