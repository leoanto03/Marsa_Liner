package com.feedertech.commercial.spca.spcaerrorreport;

public class SpcaErrorReportQueryUtil {

	final static String GET_ACTIVE_VESSEL = "select distinct(VESSEL_CODE||'-'||VESSEL_NAME) as text,VESSEL_CODE as id from vessel_master vm,CM_EOSP cm where vm.VESSEL_CODE=cm.VESSEL and cm.STATUS='1' order by VESSEL_CODE||'-'||VESSEL_NAME";
	
	final static String GET_INACTIVE_VESSEL = "select distinct(VESSEL_NAME) as text ,VESSEL_CODE as id from vessel_master vm,CM_EOSP cm where vm.VESSEL_CODE=cm.VESSEL and cm.STATUS='0'";

	final static String GET_VOYAGE = " select distinct(VESSEL||'-'||VOYAGE) as id,(VESSEL||'-'||VOYAGE) as text from vessel_master vm,CM_EOSP cm  where vm.VESSEL_CODE=cm.VESSEL and cm.EOSP_DATETIME is not null and vm.VESSEL_CODE =? order by VESSEL||'-'||VOYAGE ";

	final static String delete =" delete from CM_SPCA where ID= ? ";

	final static String sgetvesselVoy = " select vessel,voyage from cm_spca where id =? ";

	final static String UPDATE_SPCA ="  update  cm_spca set vessel =? ,EOSP_DEPT_DATETIME=TO_DATE(?,'DD-MM-YY hh24mi'), "+  
			 " VOYAGE =?, REPORT_TYPE =? ,ARR_NEXT_PORT =? , country =?, DISTANCE_COVERED =?, gmt =TO_DATE(?,'DD-MM-YY hh24mi'), BUNKER_SUPPLIED_HFO  =?, BUNKER_SUPPLIED_MGO = ?,  "+
			 "EOSP_DEPT_FO_ROB =?,EOSP_DEPT_DO_ROB =?,  WIND_FORCE =?,SEA_CONDITION =?,RFRS_ARRVL =?,RFRS_DISCHARED =?,RFRS_LOADED =?, TTL_RFRS =?, "+
			 " DWT_ON_SAILING =?,BALLAST_ON_BOARD =?,CARGO_WEIGHT_ONBOARD =?, CARGO_WEIGHT_LOADED  =?, UNDEC_CARGO_ONBOARD_CALCULATED  =?, EOSP_DARFT_FWD =?, "+
			  " EOSP_DARFT_AFT =?,DEPT_DARFT_FWD =?,DEPT_DARFT_AFT =?   where id= ?::int ";
	
	final static String sInsertCM_MAIL_SUBJECT = " INSERT INTO  CM_MAIL_SUBJECT (  Sch_Datetime, from_Mailid, to_Mailid, Msg_Content) "+
			" VALUES (   now()::date  ,'NA','NA',?) " ;

	
	final static String sgetGMT = "select COUNTRY,coalesce(gmt,'0') gmt from PORT_COUNTRY_GMT where port= ?  ";

	final static String sInsertSPca = " INSERT INTO CM_SPCA( SCH_DATETIME, VESSEL, VOYAGE, REPORT_TYPE, EOSP_DEPT_DATETIME, ARR_NEXT_PORT, COUNTRY, DISTANCE_COVERED, "+
			" GMT, EOSP_DEPT_FO_ROB, EOSP_DEPT_DO_ROB, WIND_FORCE, SEA_CONDITION, EOSP_DARFT_AFT, EOSP_DARFT_FWD, BUNKER_SUPPLIED_HFO, BUNKER_SUPPLIED_MGO, RFRS_ARRVL, RFRS_DISCHARED, RFRS_LOADED, TTL_RFRS, "+
			" DWT_ON_SAILING, BALLAST_ON_BOARD, CARGO_WEIGHT_ONBOARD, CARGO_WEIGHT_LOADED, UNDEC_CARGO_ONBOARD_CALCULATED,   "+
			" DEPT_DARFT_AFT, DEPT_DARFT_FWD, STATUS) "+
			 " VALUES (now()::date,?,?,'Arr',to_date(?,'DD-MM-YYYY hh24mi'), "+
			" ?,?,?,to_date(?,'DD-MM-YYYY hh24mi'), ?,?,?,?,?,?,'0','0','0','0','0','0','0','0','0','0','0','0','0','1') ";
				
	
	final static String sInsertSPcaDept = " INSERT INTO CM_SPCA( SCH_DATETIME, VESSEL, VOYAGE, REPORT_TYPE, EOSP_DEPT_DATETIME, ARR_NEXT_PORT, COUNTRY,"
			+ " DISTANCE_COVERED, GMT, BUNKER_SUPPLIED_HFO, BUNKER_SUPPLIED_MGO, EOSP_DEPT_FO_ROB, EOSP_DEPT_DO_ROB, WIND_FORCE, SEA_CONDITION,RFRS_ARRVL,"
			+ " RFRS_DISCHARED, RFRS_LOADED, TTL_RFRS,DWT_ON_SAILING, BALLAST_ON_BOARD, CARGO_WEIGHT_ONBOARD, CARGO_WEIGHT_LOADED, "
			+ "UNDEC_CARGO_ONBOARD_CALCULATED, EOSP_DARFT_FWD, EOSP_DARFT_AFT, DEPT_DARFT_AFT,DEPT_DARFT_FWD,STATUS) "
			+ "VALUES (now()::date,?,?,'Dept',"
			+ "			TO_DATE(?,'DD-MM-YY hh24mi'),?, ?,?,TO_DATE(?,'DD-MM-YY hh24mi') ,"
			+ "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public final static String CALL_FUNCTION_SPCA= /*"select Id sectorId,vessel vessel,voyage voyageNo,report_type reportType,error_msg errorMsg,msgcontent msgContent,subject subject from cm_spca_invalidmsg";*/
			
"select id id,vessel vessel,voyage voyageNo,error_msg errorMsg,report_type reportType,subject subject from cm_spca_invalidmsg where Report_Type in ('Dep','Arr')";/*& vessel= ? & voyage=?";
*/
	public final static String EDIT_ARRIVAL = "select id id,vessel vessel,voyage voyageNo,direction direction,arr_next_port arrivalPort, "
			+ "to_char(eosp_dept_datetime,'dd/mm/yyyy hh:mm ') eosp,distance_covered distanceCoveredPilot, "
			+ "steaming_time_in_hrs timetakenPilot,EOSP_DEPT_FO_ROB hfoRob,EOSP_DEPT_DO_ROB mgoRob, "
			+ "fo_consumption_in_mt hfoConsump,do_consumption_in_mt mgoConsump,to_char(pilot_boarding_datetime,'dd/mm/yyyy hh:mm') pilotBoardDateTime, "
			+ "rob_pilot_boarding_fo hFoRobPilotBoard,rob_pilot_boarding_do hGoRobPilotBoard,sea_condition seaCondition, "
			+ "to_char(arrival_berth_date_time,'dd/mm/yyyy hh:mm ') pilotArrivalBerth,rob_fwe_berth_fo hfoRobArrivalBerth, "
			+ "rob_fwe_berth_do hgoRobArrivalBerth,eosp_darft_aft drafAft,eosp_darft_fwd draftFwd,average_speed averageSpeed, "
			+ "rpm_slip rpm,pitch pitch,slip slip,wind_direction windDirection,wind_force windForce,country country, "
			+ "to_char(gmt,'dd/mm/yyyy hh:mm ') gmt from cm_spca_invalidmsg where id=?";
	
	public final static String EDIT_DEPT = "select id id,vessel vessel,voyage voyageNo,direction direction, "
			+ "port arrivalPort,to_char(completed_cargo_ops_datetime,'dd/mm/yyyy hh:mm ') completedCargoOps,fuel_consumed_port_stay fuelConsumedDuringPortStay, "
			+ "bunker_supplied_hfo bunkerSuppliedHfo,bunker_supplied_mgo bunkerSuppliedMgo,to_char(pob_datetime,'dd/mm/yyyy hh:mm ') pob, "
			+ "pob_rob_fo pobRobFo,pob_rob_go pobRobGo,to_char(unberth_datetime,'dd/mm/yyyy hh:mm ') unberth, "
			+ "unberthed_rob_fo unberthedRobFo,unberthed_rob_go unberthedRobGo,to_char(eosp_dept_datetime,'dd/mm/yyyy hh:mm ') bospTime, "
			+ "eosp_dept_fo_rob bospHfoRob,eosp_dept_do_rob bospMgoRob,ARR_NEXT_PORT nextPort, "
			+ "distance_to_go distnceToGo,dept_darft_fwd draftFwd,dept_darft_aft draftAft, "
			+ "dwt_on_sailing dwtOnSailing,ballast_on_board ballastOnBoard,cargo_weight_onboard cragoWeightONBoard, "
			+ "cargo_weight_loaded cargoWeightL,ave_per_teu aveperTeu,totalteus cargoWeightT, "
			+ "rfrs_arrvl reeferA,rfrs_dischared reeferD,ttl_rfrs reeferT, "
			+ "rfrs_loaded reeferL,undec_cargo_onboard_calculated undescCargo,no_of_tugs_used_unberthing noOfTugsUnberthing, "
			+ "no_of_tugs_used_workinghrs noOfHoursUnberthing,stevedore_damage_reportno steveDoreDamage,no_of_hatch_cover_moves hatchCoverMoves, "
			+ "economical_speed economicalSpeed,to_char(eta,'dd/mm/yyyy hh:mm ') npETA,gm stabilityGm, "
			+ "bm stabilityBm,tm stabilityTm,country country,to_char(gmt,'dd/mm/yyyy hh:mm ') gmt "
			+ "from cm_spca_invalidmsg where id=?";
	



}


