package com.feedertech.master.country;

public class CountryQueryUtil {

	public static final String updateLog = "insert into user_log(employee_id,log_date,log_description) values (?,now(),?)";

	public static String sGetCountryValues = "SELECT country_id as conId, country_name as conName, country_desc as conAbb, port_abbrevation as portAbb, client_type as clientType ,coalesce(region_code,'') as region from country_master order by country_id desc";

	public static String getCountryIdAutoIncrement = "SELECT CASE WHEN MAX(country_id) IS NULL  THEN 'C0001' ELSE rpad(MAX(country_id),1,'C')|| lpad(cast(cast((SUBSTRING(MAX(country_id),3)) as int)+1  as text),4,'0') END FROM country_master";

	public static String sInsertCountryDetails = "insert into country_master (country_id , country_name , country_desc , port_abbrevation, client_type,region_code )  values (?,?,?,?,?,?)";

	public static String sUpdatecountry = "update country_master set country_name =? ,country_desc = ? , port_abbrevation = ?, client_type = ?,region_code = ? where country_id = ?";

	public static String sDeleteCountryDetail = " delete from country_master where country_id = ? ";

	public static String sCountryDropDown = "select country_name from COUNTRY_MASTER";

	public static String sEditCountry = "select country_id as conId, country_name as conName, country_desc as conAbb , port_abbrevation as portAbb, client_type as clientType ,region_code as region from country_master where country_id = ?";

	public static String sCheckCountryAdd = "SELECT count(*) FROM country_master WHERE country_name=?";
	public static String sCheckCountryUpdate = "SELECT count(*) FROM country_master WHERE country_id<>? and country_name=?";
}
