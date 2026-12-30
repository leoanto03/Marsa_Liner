package com.feedertech.salesmktg.reportBuilder;

public class ReportBuilderQueryUtil {

	public static String GET_VESSEL_DATA = "select distinct v.vessel_code as id ,v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ? and v.vessel_active='Y' order by v.vessel_code";

	public static String GET_ALL_VESSEL_DATA = "select distinct v.vessel_code as id ,v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ?  order by v.vessel_code";

	public static String GET_VOYAGE_DATA = "select * from voyage where vessel_id=? order by voyage_id";

	public static String GET_LOCATION_DATA = "select country_id,country_name from country_master order by country_name";

	public static String GET_ACTIVITY_DATA = "select activity_code,activity_name from activity_master order by activity_name";

	public static String GET_PORT_DATA = "select port_code from port_master order by port_code";

	public static String GET_COSTCENTER_DATA = "select cost_code,cost_centre_name from cost_centre";

	public static String GET_SERVICE_DATA = "select sector_code,sector_name from sector_master order by sector_code";

	public static String GET_SLOT_DATA = "select mlo_code,mlo_short_name,mlo_name from mlo_master where SLOT_TYPE='Y' order by mlo_short_name";

	public static String GET_CUSTOMER_MASTER_DATA = "select mlo_code,mlo_short_name,mlo_name from mlo_master  order by mlo_short_name";

	public static String GET_CHARTER_DETAILS = "select distinct CHARTERER_CODE as id,mlo_name as text from VESSEL_APPROVAL_CHRTRHIRE_HDR vach INNER JOIN mlo_master mlo on mlo.mlo_code=vach.CHARTERER_CODE ORDER BY mlo_name";
 
	public static String GET_NEW_LIST="Select  h.VESSEL_CODE as vesselCode , vessel_name as vesselName,CHARTERER_CODE as charterCode,VACD.from_Date as fromDate,VACD.to_Date as toDate,h.on_hire_date as onhireDate,VACD.CHARTER_HIRE_AMOUNT  as charterAmount, VACD.JV_CHARTER_HIRE_AMOUNT as jvAmount,SUM(nvl(VACD.charter_hire_amount,0) + nvl(VACD.jv_charter_hire_amount,0) ) as totalcharges,VACD.ADD_COMM as commission,SUM(coalesce(VACD.COMMUNICATION,0)) as communication, VACD.LASHING as lashing,SUM(nvl(VACD.OWNERS_EXPENSES,0)) as ownerExpnses ,SUM((nvl(VACD.charter_hire_amount,0) + nvl(VACD.jv_charter_hire_amount,0) )+ (coalesce(VACD.COMMUNICATION,0)) + VACD.LASHING +  (nvl(VACD.OWNERS_EXPENSES,0)) ) as netAmount from VESSEL_APPROVAL_CHRTRHIRE_HDR h INNER JOIN VESSEL_APPROVAL_CHRTRHIRE_DTL VACD ON h.CHARTER_HIRE_CODE=VACD.CHARTER_HIRE_CODE INNER JOIN VESSEL_MASTER VM ON VM.VESSEL_CODE = h.VESSEL_CODE  ";
			
	public static String GET_NEW_LIST_VESSEL="Select  h.VESSEL_CODE as vesselCode , vessel_name as vesselName,CHARTERER_CODE as charterCode,VACD.from_Date as fromDate,VACD.to_Date as toDate,h.on_hire_date as onhireDate,VACD.CHARTER_HIRE_AMOUNT  as charterAmount, VACD.JV_CHARTER_HIRE_AMOUNT as jvAmount,SUM(nvl(VACD.charter_hire_amount,0) + nvl(VACD.jv_charter_hire_amount,0) ) as totalcharges,VACD.ADD_COMM as commission,SUM(coalesce(VACD.COMMUNICATION,0)) as communication, VACD.LASHING as lashing,SUM(nvl(VACD.OWNERS_EXPENSES,0)) as ownerExpnses ,SUM((nvl(VACD.charter_hire_amount,0) + nvl(VACD.jv_charter_hire_amount,0) )+ (coalesce(VACD.COMMUNICATION,0)) + VACD.LASHING +  (nvl(VACD.OWNERS_EXPENSES,0)) ) as netAmount from VESSEL_APPROVAL_CHRTRHIRE_HDR h INNER JOIN VESSEL_APPROVAL_CHRTRHIRE_DTL VACD ON h.CHARTER_HIRE_CODE=VACD.CHARTER_HIRE_CODE INNER JOIN VESSEL_MASTER VM ON VM.VESSEL_CODE = h.VESSEL_CODE   where h.vessel_code = ?"
			+ "			 group by "
			+ "		 h.VESSEL_CODE , vessel_name,CHARTERER_CODE,VACD.from_Date,VACD.to_Date,on_hire_date,VACD.CHARTER_HIRE_AMOUNT,VACD.JV_CHARTER_HIRE_AMOUNT, "
			+ "			  VACD.ADD_COMM,h.communication, VACD.LASHING,VACD.OWNERS_EXPENSES ORDER BY vesselCode";


}
