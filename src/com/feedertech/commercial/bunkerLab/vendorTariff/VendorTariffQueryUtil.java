package com.feedertech.commercial.bunkerLab.vendorTariff;

public class VendorTariffQueryUtil {

	public static final String GET_DUPLICATE_CHECK = "select count(*) from vendor_tariff where (from_date,to_date) overlaps (to_date(?,'dd/mm/yyyy')-interval '1' day,to_date(?,'dd/mm/yyyy')+interval '1' day) and vendor=? and vt_type=?";
	
	public static final String GENERATE_CODE = "SELECT CASE WHEN MAX(vt_code) IS NULL  THEN 'VT00001' ELSE rpad(MAX(vt_code),2,'VT')|| lpad(cast(cast((SUBSTRING(MAX(vt_code),3)) as int)+1  as text),5,'0') END as vt_code FROM vendor_tariff";
	
	public static String GET_TENDER_LIST = "select vt_code as code, vt_type as type,v.vendor_name as vendor,currency as currency,vendor_fee as vendorFee,to_char(from_date,'dd/mm/yyyy HH24:MI') as fromDate,to_char(to_date,'dd/mm/yyyy HH24:MI') as toDate from vendor_tariff  join vendor_master v on v.vendor_code=vendor_tariff.vendor order by vt_code desc ";
	
	public static String ADD_TENDER_CALENDAR = "insert into vendor_tariff(vt_code,vt_type,vendor,vendor_fee,from_date,to_date,currency,created_by,created_on) values (?,?,?,?,to_timestamp(?,'dd/mm/yyyy HH24:MI'),to_timestamp(?,'dd/mm/yyyy HH24:MI'),?,?,now())";
	
	public static String EDIT = "select vt_code as code, vt_type as type,vendor as vendor ,to_char(from_date,'dd/mm/yyyy HH24:MI') as fromDate,to_char(to_date,'dd/mm/yyyy HH24:MI') as toDate,vendor_fee as vendorFee, currency as currency  from vendor_tariff where vt_code=?";
	
	public static String UPDATE_TENDER_CALENDAR = "update vendor_tariff set vt_code = ? ,vt_type = ? ,vendor = ?,vendor_fee=?,from_date = to_timestamp(?,'dd/mm/yyyy HH24:MI'),to_date = to_timestamp(?,'dd/mm/yyyy HH24:MI'),currency= ?, modified_by =? ,modified_on= now() where vt_code = ?";
	
	public static String delete = "delete from vendor_tariff where vt_code=?";
	
	

}
