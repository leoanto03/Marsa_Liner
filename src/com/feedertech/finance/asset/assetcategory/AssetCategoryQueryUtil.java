package com.feedertech.finance.asset.assetcategory;

public class AssetCategoryQueryUtil {

	public static final String GET_ASSET_CATEGORY_LIST = "select asset_category_id as assetCategoryId,CATEGORY_CODE as assetCategoryCode,CATEGORY_NAME as assetCategoryName from ASSET_CATEGORY";
	
	public static final String SAVE_ASSET_CATEGORY = "INSERT INTO asset_category(category_code,category_name) VALUES(?,?) returning asset_category_id";
	
	public static final String GET_ASSET_CATEGORY_NO ="SELECT CASE WHEN MAX(CATEGORY_CODE) IS NULL THEN 'AC00001'  ELSE 'AC' || lpad(cast(cast((SUBSTRING(MAX(CATEGORY_CODE),5)) as int)+1 as text),5,'0') END As CATEGORY_CODE FROM ASSET_CATEGORY where CATEGORY_CODE like 'AC%'";

	public static final String SAVE_DEPRECIATION_APPRECIATION = "INSERT INTO depreciation_appreciation_methods(item_category_id,valuation_type,computation_method_id,method, degressive_factor,no_of_depreciation, period_length,ending_date) VALUES (?,?, ?, ?, ?, ?, ?, ?)";

	public static final String sGetAssetCategoryEditList = "select asset_category_id as assetCategoryId,category_code as assetCategoryCode,category_name as assetCategoryName from asset_category where asset_category_id =?";

	public static final String sGetAssetCategoryDepreciationList = "select depreciation_method_id as depreciationMethodsId, CASE WHEN valuation_type='A' THEN 'Appreciation' WHEN valuation_type='D' THEN 'Depreciation' END as valuationType,dam.item_category_id as itemCategoryId,ic.category_name as itemCategory,dam.computation_method_id,dam.degressive_factor aggressiveFactor,dam.method as methodId,m.value as method,dam.no_of_depreciation noOfDepreciation,dam.period_length periodLength,to_char(dam.ending_date,'dd/MM/yyyy')  endingDate,cm.value as computationMethod,m.value from depreciation_appreciation_methods dam join asset_category ic on ic.asset_category_id=dam.item_category_id join def_table cm on cm.def_table_id=dam.computation_method_id join def_table m on m.def_table_id=dam.method where dam.item_category_id=?";
	
	public static final String sGetAssetCategoryDepreciationList2 = "select depreciation_method_id as depreciationMethodsId, CASE WHEN valuation_type='A' THEN 'Appreciation' WHEN valuation_type='D' THEN 'Depreciation' END as valuationType,dam.item_category_id as itemCategoryId,ic.category_name as itemCategory,dam.computation_method_id,dam.degressive_factor aggressiveFactor,dam.method as methodId,m.value as method,dam.no_of_depreciation noOfDepreciation,dam.period_length periodLength,to_char(dam.ending_date,'dd/MM/yyyy')  endingDate,cm.value as computationMethod,m.value from depreciation_appreciation_methods dam join asset_category ic on ic.asset_category_id=dam.item_category_id join def_table cm on cm.def_table_id=dam.computation_method_id join def_table m on m.def_table_id=dam.method";

	public static final String sDeleteAssetCategoryDepreciation = "delete from depreciation_appreciation_methods where depreciation_method_id=?";
	
	public static final String sUpdateAssetCategory = "update asset_category set category_name=? where asset_category_id = ?";
	
	public static final String sDeleteAssetDepreciationItems = "delete from depreciation_appreciation_methods where depreciation_method_id=?";
	
	public static final String sDeleteAssetCategory = "delete from asset_category where asset_category_id =?";
	
	public static final String sDeleteAssetDepreciation = "delete from depreciation_appreciation_methods where item_category_id=?";
}
