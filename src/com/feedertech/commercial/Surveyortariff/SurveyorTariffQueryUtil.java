package com.feedertech.commercial.Surveyortariff;

public class SurveyorTariffQueryUtil {

	public static final String GENERATE_CODE ="SELECT CASE WHEN MAX(surveyer_code) IS NULL  THEN 'ST00001' ELSE rpad(MAX(surveyer_code),2,'ST')|| lpad(cast(cast((SUBSTRING(MAX(surveyer_code),3)) as int)+1  as text),5,'0') END as surveyer_code FROM surveyor_tariff";

	public static final String GET_DUPLICATE_CHECK = "select count(*) from surveyor_tariff where (from_date,to_date) overlaps (to_date(?,'dd/mm/yyyy')-interval '1' day,to_date(?,'dd/mm/yyyy')+interval '1' day) and surveyor=? and surveyor_type=?";

	public static  String EDIT = "select surveyer_code as code, surveyor_type as type,surveyor as surveyor ,to_char(from_date,'dd/mm/yyyy HH24:MI') as fromDate,to_char(to_date,'dd/mm/yyyy HH24:MI') as toDate,surveyor_fee as surveyFee, currency as currency  from surveyor_tariff where surveyer_code=?";

	public static  String UPDATE_TENDER_CALENDAR = "update surveyor_tariff set surveyer_code = ? ,surveyor_type = ? ,surveyor = ?,surveyor_fee=?,from_date = to_timestamp(?,'dd/mm/yyyy HH24:MI'),to_date = to_timestamp(?,'dd/mm/yyyy HH24:MI'),currency= ?, modified_by =? ,modified_on= now() where surveyer_code = ?";


	public static  String GET_TENDER_LIST = "select surveyer_code as code,currency as currency, surveyor_type as type,v.vendor_name as surveyor ,to_char(from_date,'dd/mm/yyyy HH24:MI') as fromDate,to_char(to_date,'dd/mm/yyyy HH24:MI') as toDate,surveyor_fee as surveyFee from surveyor_tariff  join vendor_master v on v.vendor_code=surveyor_tariff.surveyor ";

	public static  String ADD_TENDER_CALENDAR = "insert into surveyor_tariff(surveyer_code,surveyor_type,surveyor,surveyor_fee,from_date,to_date,currency,created_by,created_on) values (?,?,?,?,to_timestamp(?,'dd/mm/yyyy HH24:MI'),to_timestamp(?,'dd/mm/yyyy HH24:MI'),?,?,now())";


	public static String delete="delete from surveyor_tariff where surveyer_code=?";


}
