package com.feedertech.danaos.migratedlpo;

public class migratedlpoQueryutill {

	public static String sGetmigratedlistValues = " select lpo_no as lpoNo,to_char(lpo_DaTe,'dd/mm/yyyy') as lpoDate,VENDOR_NAME as supplierName,description as description,p.created_by from LPO_HDR p,vendor_master where ACCT_HEAD_CODE=SUPPLIER and is_danaos='YES'";

	public static String viewQuery = "select distinct lpo_no,to_char(lpo_date,'dd/mm/yyyy') as lpo_date,VENDOR_NAME,pin.currency, pin.exchange_rate,amount_local,amount_usd,description,supplier,CURRENCY_CONVER_FROM,CURRENCY_CONVER_TO,c.company_name from LPO_HDR pin,vendor_master b, currency_master,company_master c where ACCT_HEAD_CODE=SUPPLIER and currency_code = pin.currency and  c.company_code=pin.company_code and lpo_no =? and is_danaos='YES' ";

	public static String sGetmigratedDetailValues = "select sub_group_acct_code subGrpAccCode,ACCT_NAME as accountHeadCode ,ACCT_DETAILS accDetails, CURRENCY currency,EXCHANGE_RATE exchangeRate,AMOUNT_LOCAL amt,AMOUNT_USD amtUsd,type,pd.sl_no slNo,CURRENCY_CONVER_FROM curFrm,CURRENCY_CONVER_TO curTo,SUB_GROUP_ACCT_NAME subGroupAccName,trim(VESSEL) vessel,trim(VOYAGE) voyage,trim(sector) sector,ah.ACCT_HEAD_NAME accHeadName from LPO_DTL pd,currency_master,SUB_GROUP_ACCT_MASTER,ACCOUNT_HEAD_MASTER ah  where currency_code=currency and subgroup_code=sub_group_acct_code and ah.ACCT_HEAD_CODE=pd.ACCT_NAME and LPO_NO=? order by pd.sl_no";

	// public static Object sGetmigratedlistValues1 =
	// " select lpo_no lpoNo,to_char(lpo_DaTe,'dd/mm/yyyy') lpoDate,VENDOR_NAME
	// Supplier,description description,p.created_by from LPO_HDR
	// p,vendor_master where VENDOR_CODE=SUPPLIER and is_danaos='YES' and
	// lpo_no=?";

}
