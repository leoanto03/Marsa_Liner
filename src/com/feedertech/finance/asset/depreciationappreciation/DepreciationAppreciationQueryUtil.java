package com.feedertech.finance.asset.depreciationappreciation;

public class DepreciationAppreciationQueryUtil {

	public static final String GET_LIST = "select depreciation_method_id as depreciationMethodsId, CASE WHEN valuation_type='A' THEN 'Appreciation' " + " WHEN valuation_type='D' THEN 'Depreciation'" + " END as valuationType,dam.item_category_id as itemCategoryId," + "ic.category_name as itemCategory,dam.computation_method_id,dam.degressive_factor aggressiveFactor,dam.method as methodId,m.value as method,"
			+ "dam.no_of_depreciation noOfDepreciation,dam.period_length periodLength,to_char(dam.ending_date,'dd/MM/yyyy')  endingDate,cm.value as computationMethod,m.value " + " from depreciation_appreciation_methods dam join item_category ic on ic.item_category_id=dam.item_category_id" + " join def_table cm on cm.def_table_id=dam.computation_method_id" + " join def_table m on m.def_table_id=dam.method order by depreciation_method_id desc";

	public static final String SAVE_DTL = "INSERT INTO depreciation_appreciation_methods(item_category_id,valuation_type,computation_method_id,method, degressive_factor,no_of_depreciation, period_length,ending_date)   VALUES (?,?, ?, ?, ?, ?, ?,to_date(?,'dd/MM/yyyy'))";

	public static String GET_ITEM_LIST = "WITH RECURSIVE q AS (SELECT item_category_id ,cast(category_name as varchar(255)) as path FROM item_category WHERE parent_category_id is null and item_category.category_type=? UNION ALL SELECT ic.item_category_id,cast( q.path ||' / ' || cast(ic.category_name as varchar(255)) as  varchar(255)) FROM item_category ic JOIN q ON  ic.parent_category_id =  q.item_category_id where ic.category_type=15) SELECT item_category_id as parentCategoryId,path as parentCategoryName,  item_category_id as id,path as text  FROM q";

	public static String EDIT_LIST = "select depreciation_method_id depreciationMethodsId,item_category_id as id,item_category_id as itemCategoryId,valuation_type as valuationType,computation_method_id as computationMethodId,method as methodId,degressive_factor as aggressiveFactor,no_of_depreciation as noOfDepreciation,period_length as periodLength,TO_CHAR(ending_date,'dd/mm/YYYY') as endingDate from depreciation_appreciation_methods where depreciation_method_id= ?";

	public static String GET_APPRE_COMPUTATION_METHOD = "select  def_table_id as id,value as computationMethod from def_table where  form_field_id=? and is_active=true order by value asc";
	public static String GET_DEPRE_COMPUTATION_METHOD = "select  def_table_id as id,value as computationMethod from def_table where  form_field_id=? and is_active=true order by value asc";
	public static String GET_APPRE_METHODS = "select  def_table_id as id,value as method from def_table where  form_field_id=? and is_active=true order by value asc";
	public static String GET_DEPRE_METHODS = "select  def_table_id as id,value as method from def_table where  form_field_id=? and is_active=true order by value asc";

	public static final String UPDATE = "UPDATE depreciation_appreciation_methods   SET  item_category_id=?, valuation_type=?, computation_method_id=?, method=?," + "degressive_factor=?, no_of_depreciation=?,period_length=?,ending_date=to_date(?,'dd/MM/yyyy') WHERE depreciation_method_id=?";

	public static String Delete = "DELETE FROM depreciation_appreciation_methods WHERE depreciation_method_id = ?";

	public static final String getCheckCount = "SELECT count(*) FROM depreciation_appreciation_methods WHERE item_category_id = ? and valuation_type= ?";
}
