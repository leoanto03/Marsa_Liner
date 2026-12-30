package com.feedertech.finance.asset.assetsale;

public class AssetSaleQueryUtil {

	
	public static final String GET_COMPANY_LIST="select company_code as id,company_code || ' - ' || short_name as text from company_master  order by company_code";
	
	public static final String GET_ASSET_LIST = "select asset_no as id,asset_name as text from asset_master_new  where is_invoiced='Y' and is_sale_scrapped is null";

	public static final String GET_ASSET_CURRENT_VALUE="with x as(select total_bc_amount from asset_master_new where asset_no  =?),y as (select (credit-debit) as acc_dep_value from ( "
			+ "select COALESCE(sum(credit),0.0) as credit,COALESCE(sum(debit),0.0) as debit from general_ledger  where asset_code=? and sub_group_code='1001') as temp) "
			+ "select (x.total_bc_amount - y.acc_dep_value) as current_asset_value from x,y";

	public static final String SAVE_ASSET_SALE ="INSERT INTO ASSET_SALE (date_of_sale,company_code,asset_code,customer_code,contact_person,current_value,sale_value) VALUES(TO_DATE(?,'DD-MM-YYYY'),?,?,?,?,?,?) returning asset_sale_id";

	public static final String UPDATE_ASSET_MASTER="update asset_master_new  set is_sale_scrapped  ='Y' where asset_no=?";

	public static final String GET_ASSET_ACCOUNT_CODE =" select account_code,acc_depreciation_code from asset_depreciation_mapping where account_code =("
			+ " select account_head_code from asset_master_new  where asset_no=?)";

	public static final String UPDATE_JV_NO_ASSET_SALE ="update asset_sale set jv_no=? where asset_code=?";

	public static final String GET_ASSET_SALE_LIST=" select asset_name as assetName ,to_char(date_of_sale,'DD-MM-YYYY') as saleDate,current_value as currentValue,sale_value as saleValue,jv_no as journalNo from asset_sale "
			+ " left join asset_master_new on asset_master_new.asset_no=asset_sale.asset_code";

	public static final String SAVE_ASSET_SCRAP ="INSERT INTO asset_scrap (date_of_scrap,company_code,asset_code,current_value) values(to_date(?,'DD-MM-YYYY'),?,?,?)";

	public static final String GET_ASSET_INITIAL_COST="select total_bc_amount from asset_master_new  where asset_no  =?";

	public static final String UPDATE_JV_NO_ASSET_SCRAP="update asset_scrap set jv_no=? where asset_code=?";

	public static final String GET_ASSET_SCRAP_LIST=" select asset_name as assetName ,to_char(date_of_scrap,'DD-MM-YYYY') as scrapDate,current_value as currentValue,jv_no as journalNo from asset_scrap "
			+ " left join asset_master_new on asset_master_new.asset_no=asset_scrap.asset_code ";

}
