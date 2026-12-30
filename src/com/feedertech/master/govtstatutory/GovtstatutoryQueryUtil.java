package com.feedertech.master.govtstatutory;

public class GovtstatutoryQueryUtil {

	public static String sGetGovtstatutoryValues = "select statutory_code as statutoryCode, name as name, desgn_code as designation, dept_code as deptName, country_id as countryName, nature as nature from GOVERNMENT_STATUTORY_MASTER";

	public static String sDepartmentDropDown = "select govt_dept_id as deptName,govt_dept_name as id,govt_dept_name as text  from GOVT_STATU_DEPT";

	public static String sCountryDropDown = "select country_id as countryName,country_name as id, country_name as text from country_master";

	public static String sNatureDropDown = "select govt_nature_id as nature,govt_nature_name as id,govt_nature_name as text from GOVT_STATU_NATURE";

	public static String getGovtStatIdAutoIncrement = "SELECT CASE WHEN MAX(statutory_code) IS NULL THEN 'GS0001' ELSE rpad(to_char(rpad('GS',2)),2)|| lpad(to_char(MAX(TO_NUMBER(SUBSTR(statutory_code,4))+1)),4,0) END from GOVERNMENT_STATUTORY_MASTER";

	public static String sInsertGovtStatDetails = "insert into GOVERNMENT_STATUTORY_MASTER (statutory_code , name , dept_code , desgn_code,  country_id, nature )  values (?,?,?,?,?,?)";

	public static String sDeleteGovtStatDetail = " delete from GOVERNMENT_STATUTORY_MASTER where statutory_code = ? ";

	public static String sUpdateGovtStat = "update GOVERNMENT_STATUTORY_MASTER set name =:name ,dept_code = :deptName, desgn_code = :designation, country_id = :countryName, nature = :nature  where statutory_code = :getstatId";

}