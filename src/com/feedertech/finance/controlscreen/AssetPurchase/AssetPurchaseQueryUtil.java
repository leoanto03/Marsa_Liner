package com.feedertech.finance.controlscreen.AssetPurchase;

public class AssetPurchaseQueryUtil {

	public static String GET_ASSET_LIST = "select Asset_no as id,Asset_name as text from asset_master_new where is_invoiced is null";

	public static String GET_ASSET_INFO = "SELECT ASSET_NO as assetNo,COMPANY_CODE as company, ACCOUNT_HEAD_CODE as accountHeadCode, DESCRIPTION as description, "
			+ "SUPPLIER_CODE as supplier, VM.VENDOR_NAME as supplierName, PARTY_INVOICE_NO as partyInvoiceNo, "
			+ "TO_CHAR(PARTY_INV_DT,'DD/MM/YYYY') as partyInvoiceDate,CURRENCY_CODE as currency, EX_RATE as exchangeRate, TOTAL_BC_AMOUNT as bcAmount, "
			+ "TOTAL_TC_AMOUNT as tcAmount FROM ASSET_MASTER_NEW "
			+ "LEFT JOIN VENDOR_MASTER VM ON VM.ACCT_HEAD_CODE=ASSET_MASTER_NEW.SUPPLIER_CODE WHERE ASSET_NO =? ";

	public static String GENERATE_ASSET_PURCHASE_NO = "SELECT CASE WHEN MAX(ASSET_PUR_NO) IS NULL THEN 'AP00001'  ELSE 'AP' || lpad(cast(cast((SUBSTRING(MAX(ASSET_PUR_NO),3)) as int)+1 as text),5,'0') END As ASSET_PUR_NO "
			+ " FROM ASSET_PURCHASE where ASSET_PUR_NO like 'AP%'";

	public static String SAVE_ASSET_PURCHASE = "INSERT INTO ASSET_PURCHASE (ASSET_PUR_NO, ASSET_NO, INVOICE_DT,SUPPLIER, DUE_DT, CURRENCY, "
			+ "EXCHANGE_RATE, DESCRIPTION, TC_AMOUNT,BC_AMOUNT, PARTYINVOICE_NO, PARTYINVOICE_DT,COMPANY_CODE,ACCOUNT_CODE) "
			+ "VALUES ( ?,?,TO_DATE(?,'DD-MM-YYYY'),?,TO_DATE(?,'DD-MM-YYYY'),?,?,?,?,?,?,TO_DATE(?,'DD-MM-YYYY'),?,?)";

	public static String UPDATE_ASSET_INVOICE_STATUS = "UPDATE ASSET_MASTER_NEW SET IS_INVOICED='Y' WHERE ASSET_NO=?";

	public static String GET_ASSET_PURCHASE_LIST = "SELECT ASSET_PUR_NO as assetPurchaseNo ,AP.ASSET_NO as assetNo,AM.ASSET_NAME as assetName,SUPPLIER as supplier,VM.VENDOR_NAME as supplierName, "
			+ "BC_AMOUNT as bcAmount,AP.COMPANY_CODE as company,COMPANY_NAME as companyName FROM ASSET_PURCHASE AP "
			+ "LEFT JOIN VENDOR_MASTER VM ON VM.ACCT_HEAD_CODE =SUPPLIER " + "LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE =AP.COMPANY_CODE "
			+ "LEFT JOIN ASSET_MASTER_NEW AM ON AM.ASSET_NO =AP.ASSET_NO";
}
