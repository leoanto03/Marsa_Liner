package com.feedertech.finance.transaction.approvals.assetDepreciation;

public class AssetDepreciationQueryUtil {

	public static final String Excel = "select asset_depreciation_id as assetDepId,asset_code as assetCode,amn.asset_name as assetName,bc_amount as bcAmount,tc_amount as tcAmount,ad.currency_code as currencyCode,ad.exchange_rate as exchangeRate ,TO_CHAR(ad.dep_start_dt,'DD-MM-YYYY') as startDate, "
			+ "TO_CHAR(ad.dep_end_dt,'DD-MM-YYYY') as endDate,depreciation_code as depreciationCode,ahm1.acct_head_name as depreciationName,acc_depreciation_code as accDepreciationCode, "
			+ " ahm2.acct_head_name as accdepreciationName,ad.company_code as companyCode,cm.short_name as companyName from asset_depreciation ad "
			+ "left join account_head_master ahm1 on depreciation_code = ahm1.acct_head_code "
			+ "left join account_head_master ahm2 on acc_depreciation_code = ahm2.acct_head_code "
			+ "left join asset_master_new amn on asset_code= asset_no "
			+ "left join company_master cm on cm.company_code =ad.company_code where is_approved is null";

	public static String GET_ASSET_DEPRECAITION_LIST = "select asset_depreciation_id as assetDepId,asset_code as assetCode,amn.asset_name as assetName,bc_amount as bcAmount,tc_amount as tcAmount,ad.currency_code as currencyCode,ad.exchange_rate as exchangeRate ,TO_CHAR(ad.dep_start_dt,'DD-MM-YYYY') as startDate, "
			+ "TO_CHAR(ad.dep_end_dt,'DD-MM-YYYY') as endDate,depreciation_code as depreciationCode,ahm1.acct_head_name as depreciationName,acc_depreciation_code as accDepreciationCode, "
			+ " ahm2.acct_head_name as accdepreciationName,ad.company_code as companyCode,cm.short_name as companyName from asset_depreciation ad "
			+ "left join account_head_master ahm1 on depreciation_code = ahm1.acct_head_code "
			+ "left join account_head_master ahm2 on acc_depreciation_code = ahm2.acct_head_code "
			+ "left join asset_master_new amn on asset_code= asset_no "
			+ "left join company_master cm on cm.company_code =ad.company_code where is_approved is null";
	
	public static String UPDATE_STATUS_ASSET_DEP= "update asset_depreciation set is_approved='Y' where asset_depreciation_id=?";

}
