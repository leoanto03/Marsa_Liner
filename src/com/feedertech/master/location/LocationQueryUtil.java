package com.feedertech.master.location;

public class LocationQueryUtil {

	public static String sGetLocationValues = "SELECT  location_code as locationCode, location_name as locationName, l.country_id as countryId,cm.country_name as countryName from location_master l join country_master cm on cm.country_id= l.country_id order by location_code desc";

	
	public static String sAddLocation = "INSERT INTO  location_master(location_code, location_name, country_id, created_by, created_dt ) VALUES (?,?, ?, ?, now())";

	public static String sUpdateDistance = "update location_master set location_name =? ,country_id = ? , modified_by = ?,modified_dt= now() where location_code = ?";

	public static String sDeleteDistanceDetail = " delete from location_master where location_code = ? ";

	public static String getAutoIncrement = "  SELECT CASE WHEN MAX(location_code) IS NULL  THEN 'L0001' ELSE rpad(MAX(location_code),1,'L')|| lpad(cast(cast((SUBSTRING(MAX(location_code),3)) as int)+1  as text),4,'0') END FROM location_master";

	public static String sEditLocation = "SELECT  location_code as locationCode, location_name as locationName,country_id as countryId from location_master  where location_code = ?";
	

}
