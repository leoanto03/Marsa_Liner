package com.feedertech.finance.controlscreen.Asset;

public class AssetMasterQueryUtil {

	public static final String GET_ASSET_CATEGORY_LIST = "select asset_category_id as id,CATEGORY_NAME as text from asset_category";

	public static final String GENERATE_ASSET_NO = " SELECT CASE WHEN MAX(ASSET_NO) IS NULL THEN 'AS00001'  ELSE 'AS' || lpad(cast(cast((SUBSTRING(MAX(ASSET_NO),3)) as int)+1 as text),5,'0') END As ASSET_NO "
			 +"FROM ASSET_MASTER_NEW where ASSET_NO like 'AS%'";

	public static String SAVE_ASSET = "INSERT INTO asset_master_new "
			+ "(asset_no,asset_name,category_no,no_similar,company_code,account_head_code,description,quantity, "
			+ "cap_date,supplier_code,purchase_type,party_invoice_no,party_inv_dt,currency_code, "
			+ "ex_rate,total_bc_amount,total_tc_amount,asset_use_period,dep_start_dt,dep_end_dt) "
			+ "VALUES  (?,?,?,?,?,?,?,?,TO_DATE(?,'dd-mm-yyyy'),?,?,?,TO_DATE(?,'dd-mm-yyyy'),?,?,?,?,?,TO_DATE(?,'dd-mm-yyyy'),TO_DATE(?,'dd-mm-yyyy'))";

	public static String GET_ASSET_MASTER_LIST = "SELECT ASSET_NO as assetNo, CATEGORY_NO as categoryNo, NO_SIMILAR as noOfSimilarAsset, "
			+ "COMPANY_CODE as companyId, ACCOUNT_HEAD_CODE as accountHeadCode, DESCRIPTION as description, "
			+ "QUANTITY as quantity, CAP_DATE as capitalisationDate, SUPPLIER_CODE as supplierCode, VM.VENDOR_NAME as supplierName, "
			+ "PURCHASE_TYPE as purchaseType, PARTY_INVOICE_NO as partyInvoiceNo, PARTY_INV_DT as partyInvoiceDate, "
			+ "CURRENCY_CODE as currencyCode, EX_RATE as exchangeRate, TOTAL_BC_AMOUNT as totalBCAmount, "
			+ "TOTAL_TC_AMOUNT as totalTCAmount, ASSET_USE_PERIOD as assetUsefulPeriod, TO_CHAR(DEP_START_DT,'DD-MM-YYYY') as depStartDate, "
			+ "TO_CHAR(DEP_END_DT,'DD-MM-YYYY') as depEndDate, ASSET_NAME as assetName FROM ASSET_MASTER_NEW "
			+ "LEFT JOIN VENDOR_MASTER VM ON VM.ACCT_HEAD_CODE=ASSET_MASTER_NEW.SUPPLIER_CODE "
			+ " ORDER BY ASSET_MASTER_NEW.ASSET_NO DESC ";
	
	public static String UPDATE_ASSET = "update asset_master_new  set category_no=?,no_similar=?,company_code=?,account_head_code=?,description=?,quantity=?,cap_date=to_date(?,'dd/mm/yyyy'), "+
 "supplier_code=?,purchase_type=?,party_invoice_no=?,party_inv_dt=to_date(?,'dd/mm/yyyy'), currency_code=?,ex_rate=?,total_bc_amount=?,total_tc_amount=?,asset_use_period=?,dep_start_dt=to_date(?,'dd/mm/yyyy'),dep_end_dt=to_date(?,'dd/mm/yyyy') "+
" where asset_no=?";
	
	public static String edit_ASSET = "select asset_no assetNo,asset_name assetName,category_no categoryNo,no_similar noOfSimilarAsset,company_code companyId,account_head_code accountHeadCode,description,quantity, " 
+ " to_char(cap_date,'dd/mm/yyyy') capitalisationDate,supplier_code supplierCode,purchase_type purchaseType,party_invoice_no partyInvoiceNo,to_char(party_inv_dt,'dd/mm/yyyy') partyInvoiceDate,currency_code currencyCode, " 
+ " ex_rate exchangeRate,total_bc_amount totalBCAmount,total_tc_amount totalTCAmount,asset_use_period assetUsefulPeriod,to_char(dep_start_dt,'dd/mm/yyyy') depStartDate,to_char(dep_end_dt,'dd/mm/yyyy') depEndDate   "
+ " from asset_master_new where asset_no=?";

	public static String GET_ASSETNO_LIST = "select ASSET_NO as id, ASSET_NO as text from ASSET_MASTER_NEW";
	public static String GET_ASSETNAME_LIST = "select ASSET_NAME as id, ASSET_NAME as text from ASSET_MASTER_NEW";
	public static String GET_SUPPLIER_LIST = "select SUPPLIER_CODE  as id, SUPPLIER_CODE as text from ASSET_MASTER_NEW where  SUPPLIER_CODE <> '' ";
	public static String GET_COMPANY_LIST = "select  distinct amn.COMPANY_CODE  as id, cm.COMPANY_CODE || ' - ' || cm.short_name as text from ASSET_MASTER_NEW amn left join company_master cm on cm.company_code = amn.company_code";
	public static String GET_PURCHASE_FROM_LIST = "";
	public static String GET_PURCHASE_TO_LIST = "";
	public static String SEARCH_ASSET_DTL= "select * from vw_get_asset_values()";
	public static String SEARCH_ASSET_DTL_OPTION= "select * from vw_get_asset_values(";

	

}
