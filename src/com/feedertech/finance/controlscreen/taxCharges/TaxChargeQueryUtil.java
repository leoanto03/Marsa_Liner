package com.feedertech.finance.controlscreen.taxCharges;

public class TaxChargeQueryUtil {

	public static String SELECT_TAX_LIST = "SELECT tax_id taxId,tax_code taxCode, tax_name taxName,tax_percentage taxpercentage,to_char(from_date,'dd/mm/yyyy') fromDate,to_char(to_date,'dd/mm/yyyy') toDate, is_active isactive FROM tax order by tax_id desc";
	
	
	public static String select_previous_id = "select max(tax_id) as taxid from tax";

	public static String INSERT_TAX = "INSERT INTO tax(tax_code,tax_name,tax_type,tax_account_id,tax_method,tax_amount,tax_percentage,is_active,from_date,to_date,currency) VALUES (:code,:taxName,:taxTypeId,:taxAccount,:taxMethodId,:taxFixedAmount,:taxPercentage,:isActive,to_date(:fromDate,'dd/mm/yyyy'),to_date(:toDate,'dd/mm/yyyy'),:currency)";

	public static String INSERT_TAX_SUBTAX = "INSERT INTO tax_subtax(tax_id,sub_tax_id) VALUES(:taxId,:subTaxId)";

	public static final String DELETE_TAX_SUBTAX = "delete from tax_subtax where tax_id=:taxId";

	public static String CHECK_COUNT_TAX_name = "SELECT count(*) FROM tax WHERE lower(tax_name)=?";

	public static String CHECK_COUNT_TAX_code = "SELECT count(*) FROM tax WHERE lower(tax_code)=?";

	public static String CHECK_UPDATE_COUNT_TAX = "SELECT count(*) FROM tax WHERE tax_id<>? and tax_name=?";

	public static String SELECT_VALUE_LIST = "select value taxMethod, def_table_id taxMethodId from def_table where form_field_id=3";

	public static String SELECT_TYPE_LIST = "select value taxType,def_table_id taxTypeId from def_table where form_field_id=4";

	public static String SELECT_SUBTAX_LIST = "select sub_tax_id subTaxId,sub_tax_id as id,sub_tax_name subTaxName,sub_tax_name as text from sub_tax order by sub_tax_name asc";

	public static String DELETE_TAX = "delete from tax where tax_id=?";

	public static String DELETE_TAX_SUB = "delete from tax_subtax where tax_id=?";

	public static String SELECT_EDIT_LIST = "select tax.tax_id taxId,tax_code code,tax_name taxName,tax_method taxMethodId, "
			+ "tax_method as taxMethod,coalesce(tax_type,0) taxTypeId, "
			+ "			 COALESCE(tax_account_id,'') taxAccount,tax.is_active isActive, CASE WHEN tax_method='9' THEN tax_percentage ELSE tax_amount END AS taxMethodAmount, "
			+ "			to_char(from_date,'dd/mm/yyyy') fromDate, to_char(to_date,'dd/mm/yyyy') toDate,currency currency  from tax  where tax.tax_id= ? ";

	public static String SELECT_EDIT_SUBTAX_LIST = "select sub_tax_id subTaxId from tax_subtax where tax_id=?";

	public static String UPDATE_TAX = "update tax set tax_code=:code,tax_name=:taxName,tax_type=:taxTypeId,tax_account_id=:taxAccount,tax_method=:taxMethodId,tax_amount=:taxFixedAmount,tax_percentage=:taxPercentage,is_active=:isActive,from_date=to_date(:fromDate,'dd/mm/yyyy'),to_date=to_date(:toDate,'dd/mm/yyyy'),currency=:currency where tax_id=:taxId";

	public static String DELETE_DETAIL = "delete from tax_subtax where tax_id =?";

	public static final String ACCT_HEAD_COMBO = "select acct_head_code as id,acct_head_code || ' - ' || acct_head_name as text  from account_head_master";

	public static final String TAX_ACCT_HEAD = "select tax_Account_id from tax where tax_type =? order by tax_id desc limit 1";

	public static final String SUB_TAX_ACCT_HEAD = "select tax_Account_id from sub_tax where sub_tax_type =? order by sub_tax_id desc limit 1";

	public static final String SELECT_CHILD_TAX_DETAILS = "select value as subTaxMethod, sub_tax_percentage subTaxPercentage, sub_tax_amount subTaxAmount from sub_tax "
			+ "left join def_table on def_Table_id = sub_tax_method where sub_tax_id=?";
}
