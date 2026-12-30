package com.feedertech.operations.report.rvcdailyreport;

public class RVCdailyReportQueryUtil {

	
	// 26-Oct-2026: company list keyed on RVC Daily Report's own rights (F3752); was WPR Report (F0202), now deactivated
	public static final String getCompanys = "select d.company_code as id, short_name as text ,company_name as company from company_master d left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code where form_code = 'F3752' and user_id = ? order by d.company_code";

	public static String getYears="select distinct FIN_YEAR_ID as id,FIN_YEAR_ID as text  from  WEEK_DATE order by FIN_YEAR_ID";
	
	public static String getWeek  ="select FIN_YEAR_ID, WEEK_NO,to_char(W_START_DATE,'dd/mm/yyyy') as W_START_DATE, to_char(W_END_DATE,'dd/mm/yyyy') as W_END_DATE from WEEK_DATE where FIN_YEAR_ID=? and WEEK_NO=?";
	
	public static String getWeekUsignDate ="select * from WEEK_DATE where to_Date(?,'dd/mm/yyyy') between W_START_DATE and W_END_DATE "
			+" or to_Date(?,'dd/mm/yyyy') between  W_START_DATE and W_END_DATE";
	
	public static String RVC_VOYAGE_LIST = "SELECT voyage_no FROM vw_actual_voyage_completion_date where completion_date::date between to_date(?,'dd/mm/yyyy') and to_date(?,'dd/mm/yyyy')";
	
	public static String RVC_COMPANY_VOYAGE_LIST = "select voyage_id from voyage where company_wise = ?";
	
	public static String RVC_DAILY_REPORT_LIST = "WITH a " + 
			"   AS ( " + 
			"		SELECT v.sector_id as service,vm.vessel_name as vesselname,avt.completion_date as completion,'' as pic,vp.from_port_id as CompletedPort," + 
			"        rc.review_hod as review,um.user_name as hod,em.emp_name as voyageclosed,rc.review_capt as finalreview,'' as circulated,rc.approved_date::date - avt.completion_date::date as delay," + 
			"        rc.command_capt as reasodelay,rc.approved_date as approvedate,	" + 
			"		coalesce(nullif(proforma_days, ''), '0')::NUMERIC * 24 * 60 + coalesce(nullif(proforma_hours, ''), '0')::NUMERIC * 60 + coalesce(nullif(proforma_mins, ''), '0')::NUMERIC AS voy_profroma " + 
			"		,round(coalesce(SUM(STAY_HRS), '0') * 60 + coalesce(SUM(STEAMING_HOUR), '0') * 60 + coalesce(sum(STEAMING_MIN), '0') + coalesce(SUM(STAY_HRS_CON), '0') * 60 + coalesce(sum(stay_min), '0') + coalesce(SUM(STEAMING_CONT_HOUR), '0') * 60 + coalesce(sum(STEAMING_CONT_MIN), '0')) AS proforma_voy_days" + 
			"		,vsl.actual_voy_days as actual_voy_days,COALESCE( total_no_voy_days,0) as rvactual,rc.review_hod as reasonrvdays\r\n" + 
			"	    FROM voyage v " + 
			"		LEFT JOIN VOYAGE_PORT VP ON v.voyage_id = vp.voyage_id " + 
			"		LEFT JOIN VIEW_VOY_OFF_DAYS U ON V.VOYAGE_ID = U.VOYAGE_ID " + 
			"		LEFT JOIN OFF_HIRE_TIME o ON V.VOYAGE_ID = o.voyage_id" + 
			"		left join voyage_details vd on vd.voyage = v.voyage_id" + 
			"        left join actual_voyage_time avt on avt.voyage_no = v.voyage_id" + 
			"        left join voyage_rvc_review_command rc on rc.voyage = v.voyage_id" + 
			"        left join user_master um on um.user_id = rc.hod_review_by" + 
			"        left join employee_master em on em.emp_id = avt.created_by" + 
			"        left join vessel_master vm on vm.vessel_code = v.vessel_id" +
			"	    left join fn_statement_vsl_particulars(v.voyage_id) vsl on vsl.voyage_id = v.voyage_id" + 
			"		WHERE v.VOYAGE_ID in(select unnest(string_to_array(?, ',')) )  and is_next_voyage='N' " + 
			"		GROUP BY NOOFDAYS,v.voyage_id,WEEKS,DAYS,HOURS,MINUTES,proforma_days,proforma_hours,proforma_mins,service,vesselname,completion," + 
			"	    pic,CompletedPort,review,hod,voyageclosed,finalreview,circulated,delay,actual_voy_days,rvactual,reasodelay,reasonrvdays,vp.port_sequence,approvedate" + 
			"		ORDER BY vp.port_sequence desc " + 
			"	) " + 
			"	,b AS ( " + 
			"		SELECT CASE WHEN voy_profroma::NUMERIC <> 0 THEN voy_profroma ELSE proforma_voy_days END AS proforma_voy_days " + 
			"		,a.service,a.vesselname,a.completion,a.pic,a.CompletedPort,a.review,a.hod" + 
			"		,a.voyageclosed,a.finalreview,a.circulated,a.delay,a.actual_voy_days,a.rvactual,a.reasodelay,a.reasonrvdays,a.approvedate" + 
			"		FROM a" + 
			"	) " + 
			"	SELECT service,vesselname,completion,CompletedPort," + 
			"	pic,review,hod,voyageclosed,finalreview,circulated,delay,reasodelay," + 
			"	fun_days_hrs_min(proforma_voy_days::INT) AS proforma_voy_days ,trunc(proforma_voy_days / 1440, 2) AS rvproforma,actual_voy_days,rvactual," + 
			"	reasonrvdays,approvedate" + 
			"	FROM b ;";
	
	
}
