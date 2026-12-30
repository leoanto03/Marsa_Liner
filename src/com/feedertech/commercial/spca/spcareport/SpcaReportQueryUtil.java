package com.feedertech.commercial.spca.spcareport;

public class SpcaReportQueryUtil {

	final static String GET_ACTIVE_VESSEL = "select distinct(VESSEL_CODE||'-'||VESSEL_NAME) as text,VESSEL_CODE as id from vessel_master vm,CM_EOSP cm where vm.VESSEL_CODE=cm.VESSEL and cm.STATUS='1' order by VESSEL_CODE||'-'||VESSEL_NAME";
	final static String GET_INACTIVE_VESSEL = "select distinct(VESSEL_NAME) as text ,VESSEL_CODE as id from vessel_master vm,CM_EOSP cm where vm.VESSEL_CODE=cm.VESSEL and cm.STATUS='0'";
	final static String GET_VESSEL = "select vessel_code as id,vessel_name as text,gt_nt as grt,net_reg_ton as nrt,flag as vessel_flag from vessel_master order by vessel_name";

	final static String GET_VESSEL_BY_TYPE = "select vessel_code as id,vessel_name as text,gt_nt as grt,net_reg_ton as nrt from vessel_master where flag = ? order by vessel_name";
	//final static String GET_VOYAGE = "select voyage_id as id,voyage_id as text from voyage where vessel_id = ? order by voyage_id";
	
	final static String GET_VOYAGE = " select distinct(VESSEL||'-'||VOYAGE) as id,(VESSEL||'-'||VOYAGE) as text from vessel_master vm,CM_EOSP cm  where vm.VESSEL_CODE=cm.VESSEL and cm.EOSP_DATETIME is not null and vm.VESSEL_CODE =? order by VESSEL||'-'||VOYAGE ";
	
	final static String GET_VOYAGE_BY_VESSEL = "select voyage_id AS voyageNo,split_part(voyage_id,'-',2) AS id,voyage_id AS text  from voyage where vessel_id = ? order by voyage_id";
	
	final static String GET_SPCA_REPORT = "		select '' as col1,'' as col2,'' as col3,EOSP_DATETIME as arrivalDate,ARRIVED_PORT as arrivalPort,COUNTRY as country,DISTANCE_COVERED as distanceCover,SPEED as speed,'' as col9," + "STEAMING_PER_DAY_FO as perDayFO,TCPSPEED as tcpSpeed,STEAMING_GMT as timeGMT,ACT as timeACTHrs,NO_OF_DAYES as timeACTDays," + "TCP as timeTCP,FO_ROB_IN_MT as fuelOilROB,FUEL_OIL_ACT as fuelOilACT,STEAMING_FUEL_OIL_TCP as fuelOilTCP,DO_ROB_IN_MT gasOilROB,STEAMING_GAS_OIL_ACT as gasOilACT,"
			+ "STEAMING_GAS_OIL_TCP as gasOilTCP,WIND_FORCE seaStateDirection,SEA_CONDITION as seaStateSEA,BOSP_TIME as seaStateDepatureDt,DEPARTURE_GMT as seaStateGMT," + "NO_OF_HOURS as seaStateHrs,BUNK_NO_OF_DAYS as seaStateDays,PORTSTAY_PER_DAY_FO as seaStatePerDayFO,BUNKER_SUPPLIED_HFO as bunkerFO,BUNKER_SUPPLIED_MGO as bunkerGO," + "BOSP_ROB fuelOilROB1,BUNK_FUEL_OIL_ACT as fuelOilACT1,BUNK_FUEL_OIL_TCP as fuelOilTCP1,POB_ROB_GO as gasOilROB1,BUNK_GAS_OIL_ACT as gasOilACT1,BUNK_GAS_OIL_TCP as gasOilTCP1,REEFERS_A as reeferA,"
			+ "RFRS_DISCHARED as reeferD,RFRS_LOADED as reeferL,REEFERS_T as reeferT,CARGO_WEIGHT_A as cargoWeightA,CARGO_WEIGHT_ONBOARD as cargoWeightD,CARGO_WEIGHT_LOADED as cargoWeightL," + "CARGO_WEIGHT_T as cargoWeightT,UNDEC_CARGO_ONBOARD_CALCULATED as undescCargo from " + " table(FN_EOSP1(?,?,'',''))";
	final static String GET_VOYAGE_LIST = "select distinct(VESSEL||'-'||VOYAGE) as vesselName,VOYAGE as voyageNo from vessel_master vm,CM_SPCA cm " + "where vm.VESSEL_CODE=cm.VESSEL and cm.EOSP_DEPT_DATETIME is not null and vm.VESSEL_CODE =? order by VOYAGE";
	final static String GET_SPCA_AVG_REPORT = "select v.VOYAGE_ID as voyageNo,v.SECTOR_ID as sectorId, sum(DISTANCE_COVERED) as distanceCover,sum(SPEED) as speed,sum(ACT) as timeACTHrs ," + "sum(FUEL_OIL_ACT) as fuelOilACT,sum(STEAMING_GAS_OIL_ACT) as gasOilACT,sum(STEAMING_GAS_OIL_TCP) as gasOilTCP,sum(NO_OF_HOURS)as seaStateHrs" + " ,sum(BUNK_FUEL_OIL_ACT) as fuelOilACT1 ,sum(BUNK_GAS_OIL_ACT) as gasOilACT1" + " from 	 table(FN_EOSP1(?,?,'',''))  s join voyage v on (s.vessel||'-'||s.voyage)=v.VOYAGE_ID " + " where s.voyage=? group by v.VOYAGE_ID,v.SECTOR_ID ";
	final static String GET_SECTOR = "select SECTOR_ID as sectorId,VOYAGE_ID as voyageNo from voyage where VOYAGE_ID=?";

	final  static String GETsearchLIST = "    select  id, REPORT_TYPE reportType,to_char(EOSP_DEPT_DATETIME,'dd/mm/yyyy hh:mi:ss') eospDeptDatetime ,   "+
			 " ARR_NEXT_PORT arrivalPort,  speed,  BUNKER_SUPPLIED_HFO  bunkerFO, EOSP_DEPT_FO_ROB eospFoDeptRob,FUEL_OIL_ACT fuelOilACT, REEFERS_T reeferT   "+
			 "  from table(FN_SPCA(?,?))  ";

	
	
	final static String delete =" delete from CM_SPCA where ID= ? ";
	
	final static String GETEditData = " select id,to_char(EOSP_DEPT_DATETIME,'dd/mm/yyyy hh:mi:ss') eospDeptDatetime , "+
			" vessel, VOYAGE voyageNo, REPORT_TYPE reportType,ARR_NEXT_PORT arrivalPort, country , DISTANCE_COVERED distanceCover, to_char(gmt,'dd/mm/yyyy hh:mi:ss')  gmt, "+ 
 " BUNKER_SUPPLIED_HFO  bunkerFO, BUNKER_SUPPLIED_MGO bunkerGO,EOSP_DEPT_FO_ROB eospFoDeptRob,EOSP_DEPT_DO_ROB eospGoDeptRob,  "+
 " WIND_FORCE windForce,SEA_CONDITION seaCondition,REEFERS_A reeferA,RFRS_DISCHARED reeferD,RFRS_LOADED reeferL,  "+
 " REEFERS_T reeferT,CARGO_WEIGHT_ONBOARD CragoWeightONBoard, CARGO_WEIGHT_A cargoWeightA, "+
 " CARGO_WEIGHT_LOADED  cargoWeightL, UNDEC_CARGO_ONBOARD_CALCULATED  undescCargo, speed,tcpSpeed,act,tcp, NO_OF_DAYES timeACTDays, "+
 " FUEL_OIL_ACT fuelOilACT,FUEL_OIL_TCP fuelOilTCP,GAS_OIL_ACT gasOilACT,GAS_OIL_TCP gasOilTCP,NO_OF_HOURS timeACTHrs,PER_DAY_FO perDayFO, "+
 "  EOSP_DARFT_FWD eospDraftFwd,  EOSP_DARFT_AFT eospDraftAft,DEPT_DARFT_FWD deptDraftFwd,DEPT_DARFT_AFT deptDraftAft "+
  " from table(FN_SPCA(? ,?)) where id= ? ";
	
	final static String UPDATE_SPCA ="  update  cm_spca set vessel =? ,EOSP_DEPT_DATETIME=TO_DATE(?,'DD-MM-YY hh24mi'), "+  
			 " VOYAGE =?, REPORT_TYPE =? ,ARR_NEXT_PORT =? , country =?, DISTANCE_COVERED =?, gmt =TO_DATE(?,'DD-MM-YY hh24mi'), BUNKER_SUPPLIED_HFO  =?, BUNKER_SUPPLIED_MGO = ?,  "+
			 "EOSP_DEPT_FO_ROB =?,EOSP_DEPT_DO_ROB =?,  WIND_FORCE =?,SEA_CONDITION =?,RFRS_ARRVL =?,RFRS_DISCHARED =?,RFRS_LOADED =?, TTL_RFRS =?, "+
			 " DWT_ON_SAILING =?,BALLAST_ON_BOARD =?,CARGO_WEIGHT_ONBOARD =?, CARGO_WEIGHT_LOADED  =?, UNDEC_CARGO_ONBOARD_CALCULATED  =?, EOSP_DARFT_FWD =?, "+
			  " EOSP_DARFT_AFT =?,DEPT_DARFT_FWD =?,DEPT_DARFT_AFT =?   where id= ?::int ";
	
	final static String GetSpcaReport = " select   REPORT_TYPE reportType,to_char(EOSP_DEPT_DATETIME,'dd/mm/yyyy hh:mi:ss') eospDeptDatetime ,  to_char(gmt,'dd/mm/yyyy hh:mi:ss')  gmt, "+
			" ARR_DEPT_DRAFT adDraft,ARR_NEXT_PORT arrivalPort,country , DISTANCE_COVERED distanceCover,speed,tcpSpeed,round(coalesce(act,'0')/21,2)  perDayFO,act,tcp, NO_OF_DAYES timeACTDays, "+
" NO_OF_HOURS timeACTHrs,BUNKER_SUPPLIED_HFO  bunkerFO, EOSP_DEPT_FO_ROB eospFoDeptRob,FUEL_OIL_ACT fuelOilACT,FUEL_OIL_TCP fuelOilTCP, "+
 "  BUNKER_SUPPLIED_MGO bunkerGO,EOSP_DEPT_DO_ROB eospGoDeptRob,  GAS_OIL_ACT gasOilACT,GAS_OIL_TCP gasOilTCP,WIND_FORCE windForce, SEA_CONDITION seaCondition, "+
 " REEFERS_A reeferA,RFRS_DISCHARED reeferD,RFRS_LOADED reeferL,REEFERS_T reeferT,CARGO_WEIGHT_A cargoWeightA, CARGO_WEIGHT_LOADED  cargoWeightL, CARGO_WEIGHT_T cargoWeightT, "+
 " UNDEC_CARGO_ONBOARD_CALCULATED  undescCargo  from table(FN_SPCA(?,?)) ";
	
	
	final static String sgetGMT = "select COUNTRY,coalesce(gmt,'0') gmt from PORT_COUNTRY_GMT where port= ?  ";
	
	final static String sgetvesselVoy = " select vessel,voyage from cm_spca where id =? ";
	
	public final static String MAIL_SUBJECT_ID = "select max(id)+1 from CM_MAIL_SUBJECT";
	
	public final static String MAIL_RECEIVD_ID = "select max(id)+1 from cm_received_mails";
	
	public final static String SPCA_ID = "select max(id)+1 from cm_spca";
	
	public final static String sInsertCM_MAIL_SUBJECT = " INSERT INTO  CM_MAIL_SUBJECT ( id, Sch_Datetime, from_Mailid, to_Mailid, Msg_Content) "+
	" VALUES (  ?, current_timestamp  ,?,?,?) " ;

	
	final static String sInsertSPca = "INSERT INTO CM_SPCA(ID,VESSEL, VOYAGE, direction,ARR_NEXT_PORT,EOSP_DEPT_DATETIME, "
			+ "DISTANCE_COVERED, "
			+ "steaming_time_in_hrs,EOSP_DEPT_FO_ROB, "
			+ "EOSP_DEPT_DO_ROB,fo_consumption_in_mt, "
			+ "do_consumption_in_mt,pilot_boarding_datetime, "
			+ "rob_pilot_boarding_fo,rob_pilot_boarding_do, "
			+ "sea_condition,arrival_berth_date_time,rob_fwe_berth_fo, "
			+ "rob_fwe_berth_do,eosp_darft_aft, "
			+ "eosp_darft_fwd,average_speed,rpm_slip,pitch,slip,wind_direction, "
			+ "wind_force,country,gmt, "
			+ "SCH_DATETIME,REPORT_TYPE,BUNKER_SUPPLIED_HFO,BUNKER_SUPPLIED_MGO, "
			+ "RFRS_ARRVL,RFRS_DISCHARED,RFRS_LOADED,TTL_RFRS, "
			+ "DWT_ON_SAILING,BALLAST_ON_BOARD,CARGO_WEIGHT_ONBOARD, "
			+ "CARGO_WEIGHT_LOADED,UNDEC_CARGO_ONBOARD_CALCULATED,DEPT_DARFT_AFT,DEPT_DARFT_FWD,STATUS) "
			+ "values(?,?,?,?,?,to_timestamp(?, 'dd-mm-yyyy HH24:mi'),?,?,?,?,?,?,to_timestamp(?, 'dd-mm-yyyy HH24:mi'),?,?,?,to_timestamp(?, 'dd-mm-yyyy HH24:mi'),?,?,?,?,?,?,?,?,?,?,?,to_timestamp(?, 'dd-mm-yyyy HH24:mi'), "
			+ "current_timestamp,'Arr','0','0','0','0','0','0','0','0','0','0','0','0','0','1')";
	
	
	
	public final static String sInsertSPcaDept = "insert into cm_spca(id,vessel,voyage,direction, "
			+ "port,completed_cargo_ops_datetime,fuel_consumed_port_stay, "
			+ "bunker_supplied_hfo,bunker_supplied_mgo,pob_datetime, "
			+ "pob_rob_fo,pob_rob_go,unberth_datetime, "
			+ "unberthed_rob_fo,unberthed_rob_go,eosp_dept_datetime, "
			+ "eosp_dept_fo_rob,eosp_dept_do_rob,ARR_NEXT_PORT, "
			+ "distance_to_go,dept_darft_fwd,dept_darft_aft, "
			+ "dwt_on_sailing,ballast_on_board,cargo_weight_onboard, "
			+ "cargo_weight_loaded,ave_per_teu,totalteus, "
			+ "rfrs_arrvl,rfrs_dischared,ttl_rfrs, "
			+ "rfrs_loaded ,undec_cargo_onboard_calculated,no_of_tugs_used_unberthing, "
			+ "no_of_tugs_used_workinghrs,stevedore_damage_reportno,no_of_hatch_cover_moves, "
			+ "economical_speed, eta,gm, "
			+ "bm,tm,country,gmt, "
			+ "SCH_DATETIME,REPORT_TYPE,distance_covered,status) "
			+ "values(?,?,?,?,?,to_timestamp(?, 'dd-mm-yyyy HH24:mi'),?,?,?,to_timestamp(?, 'dd-mm-yyyy HH24:mi'),?, "
			+ "?,to_timestamp(?, 'dd-mm-yyyy HH24:mi'),?,?,to_timestamp(?, 'dd-mm-yyyy HH24:mi'),?,?,?,?,?, "
			+ "?,?,?,?,?,?,?,?,?,?, "
			+ "?,?,?,?,?,?,?,to_timestamp(?, 'dd-mm-yyyy HH24:mi'),?,?, "
			+ "?,?,to_timestamp(?, 'dd-mm-yyyy HH24:mi'),current_timestamp,'Dep',0,'1')";

	public final static String CALL_FUNCTION_SPCA=" SELECT * FROM fn_spca(?,?)";
	
	
	public final static String Filter_list(int id){
			String sql= "	SELECT ID as id,Report_Type AS reportType ,Eosp_Dept_DateTime AS  eospDeptDatetime ,GMT AS gmt,Arr_Dept_Draft AS adDraft,Arr_Next_Port AS arrivalPort "
			+"	,Country AS country,round(distance_covered, 2) AS distanceCover,speed AS speed,TCPSPEED AS tcpSpeed ,PER_DAY_FO AS perDayFO "
			+"	,ACT AS act,TCP AS tcp,NO_OF_HOURS AS timeACTHrs,NO_OF_DAYS AS timeACTDays,round(Bunker_Supplied_HFO, 2) AS bunkerFO "
			+"	,round(Eosp_Dept_FO_ROB, 2) AS eospFoDeptRob,FUEL_OIL_ACT AS fuelOilACT,FUEL_OIL_TCP AS fuelOilTCP,round(Bunker_Supplied_MGO, 2) AS bunkerGO "
			+"	,round(Eosp_Dept_DO_ROB, 2) AS eospGoDeptRob,GAS_OIL_ACT AS gasOilACT,GAS_OIL_TCP AS gasOilTCP,wind_force AS windForce,sea_condition AS seaCondition "
			+"	,RFRS_ARRVL AS reeferA,RFRS_DISCHARED AS reeferD,RFRS_LOADED AS reeferL,TTL_RFRS AS reeferT,DWT_On_sailing AS cargoWeightA "
			+"	,round(Ballast_On_Board, 2) AS cargoWeightD,round(Cargo_WEIGHT_Onboard, 2) AS cargoWeightL,round(CARGO_WEIGHT_LOADED, 2) AS cargoWeightT "
			+"	,round(Undec_Cargo_OnBoard_Calculated, 2) AS undescCargo "
			+ " FROM ( "
			+ "	SELECT * "
			+ "	FROM ( "
			+ "		SELECT ID,VESSEL,VOYAGE,Report_Type,Eosp_Dept_DateTime,lag(Eosp_Dept_DateTime) OVER (ORDER BY EOSP_DEPT_DATETIME) AS prev_Eosp_Dept_DateTime "
			+ "			,GMT,lag(gmt) OVER (ORDER BY EOSP_DEPT_DATETIME) AS prevGmt,Arr_Next_Port,Country,distance_covered "
			+ "			,Bunker_Supplied_HFO,Bunker_Supplied_MGO,Eosp_Dept_FO_ROB,lag(Eosp_Dept_FO_ROB) OVER (ORDER BY EOSP_DEPT_DATETIME) AS prev_eosp_dept_fo_rob "
			+ "			,Eosp_Dept_DO_ROB,lag(Eosp_Dept_DO_ROB) OVER (ORDER BY EOSP_DEPT_DATETIME) AS prev_Eosp_Dept_DO_ROB "
			+ "			,wind_force,sea_condition,RFRS_ARRVL,RFRS_DISCHARED,RFRS_LOADED,TTL_RFRS,DWT_On_sailing,Ballast_On_Board "
			+ "			,Cargo_WEIGHT_Onboard,CARGO_WEIGHT_LOADED,Undec_Cargo_OnBoard_Calculated,EOSP_DARFT_AFT,EOSP_DARFT_FWD "
			+ "			,DEPT_DARFT_AFT,DEPT_DARFT_FWD,Arr_Dept_Draft,ACT,speed,TCPSPEED,NO_OF_DAYS,NO_OF_HOURS,GAS_OIL_TCP "
			+ "			,FUEL_OIL_ACT,FUEL_OIL_TCP,GAS_OIL_ACT,TCP,PER_DAY_FO,rownumber FROM CM_SPCA WHERE RTRIM(LTRIM(VESSEL, ' '), ' ') = ? "
			+ "			AND RTRIM(LTRIM(VOYAGE, ' '), ' ') LIKE ? 	AND Eosp_Dept_DateTime IS NOT NULL ORDER BY EOSP_DEPT_DATETIME "
			+ "		) AS T4 "
			+ "	 "
			+ "	UNION ALL "
			+ " "
			+ "	SELECT * "
			+ "	FROM ( "
			+ "		SELECT ID,VESSEL,VOYAGE,Report_Type,Eosp_Dept_DateTime,prev_Eosp_Dept_DateTime,GMT,prevGmt "
			+ "			,Arr_Next_Port,Country,distance_covered,Bunker_Supplied_HFO,Bunker_Supplied_MGO "
			+ "			,Eosp_Dept_FO_ROB,prev_eosp_dept_fo_rob,Eosp_Dept_DO_ROB,prev_Eosp_Dept_DO_ROB "
			+ "			,wind_force,sea_condition,RFRS_ARRVL,RFRS_DISCHARED,RFRS_LOADED,TTL_RFRS,DWT_On_sailing "
			+ "			,Ballast_On_Board,Cargo_WEIGHT_Onboard,CARGO_WEIGHT_LOADED,Undec_Cargo_OnBoard_Calculated "
			+ "			,EOSP_DARFT_AFT,EOSP_DARFT_FWD,DEPT_DARFT_AFT,DEPT_DARFT_FWD,Arr_Dept_Draft "
			+ "			,ACT,speed,TCPSPEED,NO_OF_DAYS,NO_OF_HOURS,GAS_OIL_TCP,FUEL_OIL_ACT,FUEL_OIL_TCP "
			+ "			,GAS_OIL_ACT,TCP,PER_DAY_FO,rownumber "
			+ "		FROM ( "
			+ "			SELECT ID,VESSEL,VOYAGE,Report_Type,Eosp_Dept_DateTime,lag(Eosp_Dept_DateTime) OVER (ORDER BY EOSP_DEPT_DATETIME) AS prev_Eosp_Dept_DateTime "
			+ "				,GMT,lag(gmt) OVER (ORDER BY EOSP_DEPT_DATETIME) AS prevGmt,Arr_Next_Port,Country "
			+ "				,distance_covered,Bunker_Supplied_HFO,Bunker_Supplied_MGO,Eosp_Dept_FO_ROB "
			+ "				,lag(Eosp_Dept_FO_ROB) OVER (ORDER BY EOSP_DEPT_DATETIME) AS prev_eosp_dept_fo_rob "
			+ "				,Eosp_Dept_DO_ROB,lag(Eosp_Dept_DO_ROB) OVER (ORDER BY EOSP_DEPT_DATETIME) AS prev_Eosp_Dept_DO_ROB "
			+ "				,wind_force,sea_condition,RFRS_ARRVL,RFRS_DISCHARED,RFRS_LOADED,TTL_RFRS,DWT_On_sailing "
			+ "				,Ballast_On_Board,Cargo_WEIGHT_Onboard,CARGO_WEIGHT_LOADED,Undec_Cargo_OnBoard_Calculated "
			+ "				,EOSP_DARFT_AFT,EOSP_DARFT_FWD,DEPT_DARFT_AFT,DEPT_DARFT_FWD,Arr_Dept_Draft "
			+ "				,ACT,speed,TCPSPEED,NO_OF_DAYS,NO_OF_HOURS,GAS_OIL_TCP,FUEL_OIL_ACT,FUEL_OIL_TCP "
			+ "				,GAS_OIL_ACT,TCP,PER_DAY_FO,rownumber FROM CM_SPCA "
			+ "			WHERE RTRIM(LTRIM(VESSEL, ' '), ' ') = ? "
			+ "				AND Eosp_Dept_DateTime IS NOT NULL "
			+ "				AND Eosp_Dept_DateTime > ( "
			+ "					SELECT Eosp_Dept_DateTime "
			+ "					FROM ( "
			+ "						SELECT * "
			+ "						FROM CM_SPCA "
			+ "						WHERE RTRIM(LTRIM(VESSEL, ' '), ' ') = ? "
			+ "							AND RTRIM(LTRIM(VOYAGE, ' '), ' ') LIKE ? "
			+ "							AND Eosp_Dept_DateTime IS NOT NULL "
			+ "						ORDER BY EOSP_DEPT_DATETIME DESC "
			+ "						) AS T1 limit 1 "
			+ "					) "
			+ "			ORDER BY EOSP_DEPT_DATETIME "
			+ "			) AS T2 "
			+ "		WHERE RTRIM(LTRIM(VESSEL, ' '), ' ') = ? "
			+ "			AND Eosp_Dept_DateTime IS NOT NULL limit 1 "
			+ "		) AS T3 "
			+ "	) AS T4 ";
	if(id >0){
		sql+=" where T4.id="+id;
	}
	return sql;
	}
	
	public final static String EDIT_ARRIVAL = "select id id,vessel vessel,voyage voyageNo,direction direction,arr_next_port arrivalPort, "
			+ "to_char(eosp_dept_datetime,'dd/mm/yyyy hh:mm ') eosp,distance_covered distanceCoveredPilot, "
			+ "steaming_time_in_hrs timetakenPilot,EOSP_DEPT_FO_ROB hfoRob,EOSP_DEPT_DO_ROB mgoRob, "
			+ "fo_consumption_in_mt hfoConsump,do_consumption_in_mt mgoConsump,to_char(pilot_boarding_datetime,'dd/mm/yyyy hh:mm') pilotBoardDateTime, "
			+ "rob_pilot_boarding_fo hFoRobPilotBoard,rob_pilot_boarding_do hGoRobPilotBoard,sea_condition seaCondition, "
			+ "to_char(arrival_berth_date_time,'dd/mm/yyyy hh:mm ') pilotArrivalBerth,rob_fwe_berth_fo hfoRobArrivalBerth, "
			+ "rob_fwe_berth_do hgoRobArrivalBerth,eosp_darft_aft drafAft,eosp_darft_fwd draftFwd,average_speed averageSpeed, "
			+ "rpm_slip rpm,pitch pitch,slip slip,wind_direction windDirection,wind_force windForce,country country, "
			+ "to_char(gmt,'dd/mm/yyyy hh:mm ') gmt from cm_spca where id=?";
	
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
			+ "from cm_spca where id=?";
	
	public final static String UPDATE_ARRIVAL = "update CM_SPCA set VESSEL=?,VOYAGE=?,direction=?,ARR_NEXT_PORT=?,EOSP_DEPT_DATETIME=to_timestamp(?, 'dd-mm-yyyy HH24:mi'),DISTANCE_COVERED=?, "
			+ "steaming_time_in_hrs=?,EOSP_DEPT_FO_ROB=?,EOSP_DEPT_DO_ROB=?,fo_consumption_in_mt=?,do_consumption_in_mt=?, "
			+ "pilot_boarding_datetime=to_timestamp(?, 'dd-mm-yyyy HH24:mi'),rob_pilot_boarding_fo=?,rob_pilot_boarding_do=?,sea_condition=?, "
			+ "arrival_berth_date_time=to_timestamp(?, 'dd-mm-yyyy HH24:mi'),rob_fwe_berth_fo=?,rob_fwe_berth_do=?,eosp_darft_aft=?,eosp_darft_fwd=?, "
			+ "average_speed=?,rpm_slip=?,pitch=?,slip=?,wind_direction=?,wind_force=?,country=?,gmt=to_timestamp(?, 'dd-mm-yyyy HH24:mi') "
			+ "where id=?";
	
	public final static String UPDATE_DEPT = "update cm_spca set vessel=?,voyage=?,direction=?, "
			+ "port=?,completed_cargo_ops_datetime=to_timestamp(?, 'dd-mm-yyyy HH24:mi'),fuel_consumed_port_stay=?, "
			+ "bunker_supplied_hfo=?,bunker_supplied_mgo=?,pob_datetime=to_timestamp(?, 'dd-mm-yyyy HH24:mi'), "
			+ "pob_rob_fo=?,pob_rob_go=?,unberth_datetime=to_timestamp(?, 'dd-mm-yyyy HH24:mi'), "
			+ "unberthed_rob_fo=?,unberthed_rob_go=?,eosp_dept_datetime=to_timestamp(?, 'dd-mm-yyyy HH24:mi'), "
			+ "eosp_dept_fo_rob=?,eosp_dept_do_rob=?,ARR_NEXT_PORT=?, "
			+ "distance_to_go=?,dept_darft_fwd=?,dept_darft_aft=?, "
			+ "dwt_on_sailing=?,ballast_on_board=?,cargo_weight_onboard=?, "
			+ "cargo_weight_loaded=?,ave_per_teu=?,totalteus=?, "
			+ "rfrs_arrvl=?,rfrs_dischared=?,ttl_rfrs=?, "
			+ "rfrs_loaded=?,undec_cargo_onboard_calculated=?,no_of_tugs_used_unberthing=?, "
			+ "no_of_tugs_used_workinghrs=?,stevedore_damage_reportno=?,no_of_hatch_cover_moves=?, "
			+ "economical_speed=?,eta=to_timestamp(?, 'dd-mm-yyyy HH24:mi'),gm=?, "
			+ "bm=?,tm=?,country=?,gmt=to_timestamp(?, 'dd-mm-yyyy HH24:mi') where id=?";
	
	public final static String INVALIDERROR = " select id id,vessel vessel,voyage voyageNo,error_msg errorMsg,report_type reportType,subject subject,to_char(sch_datetime,'dd/mm/yyyy hh:mi:ss') eospDeptDatetime from cm_spca_invalidmsg where Report_Type in ('Dep','Arr') and is_invalid='f'";
	
	public final static String EDIT_ARR_INVALID = "select error_msg errorMsg,id id,vessel vessel,voyage voyageNo,direction direction,arr_next_port arrivalPort, "
			+ "			   to_char(eosp_dept_datetime,'dd/mm/yyyy hh:mm ') eosp,distance_covered distanceCoveredPilot, "
			+ "			   steaming_time_in_hrs timetakenPilot,EOSP_DEPT_FO_ROB hfoRob,EOSP_DEPT_DO_ROB mgoRob, "
			+ "			   fo_consumption_in_mt hfoConsump,do_consumption_in_mt mgoConsump,to_char(pilot_boarding_datetime,'dd/mm/yyyy hh:mm') pilotBoardDateTime, "
			+ "			   rob_pilot_boarding_fo hFoRobPilotBoard,rob_pilot_boarding_do hGoRobPilotBoard,sea_condition seaCondition, "
			+ "			   to_char(arrival_berth_date_time,'dd/mm/yyyy hh:mm ') pilotArrivalBerth,rob_fwe_berth_fo hfoRobArrivalBerth, "
			+ "			   rob_fwe_berth_do hgoRobArrivalBerth,eosp_darft_aft drafAft,eosp_darft_fwd draftFwd,average_speed averageSpeed, "
			+ "			   rpm_slip rpm,pitch pitch,slip slip,wind_direction windDirection,wind_force windForce,country country, "
			+ "			   to_char(gmt,'dd/mm/yyyy hh:mm ') gmt from cm_spca_invalidmsg where id=?";
	
	public final static String EDIT_DEP_INVALID = "select error_msg errorMsg,id id,vessel vessel,voyage voyageNo,direction direction, "
			+ "			   port arrivalPort,to_char(completed_cargo_ops_datetime,'dd/mm/yyyy hh:mm ') completedCargoOps,fuel_consumed_port_stay fuelConsumedDuringPortStay, "
			+ "			   bunker_supplied_hfo bunkerSuppliedHfo,bunker_supplied_mgo bunkerSuppliedMgo,to_char(pob_datetime,'dd/mm/yyyy hh:mm ') pob, "
			+ "			   pob_rob_fo pobRobFo,pob_rob_go pobRobGo,to_char(unberth_datetime,'dd/mm/yyyy hh:mm ') unberth, "
			+ "			   unberthed_rob_fo unberthedRobFo,unberthed_rob_go unberthedRobGo,to_char(eosp_dept_datetime,'dd/mm/yyyy hh:mm ') bospTime, "
			+ "			   eosp_dept_fo_rob bospHfoRob,eosp_dept_do_rob bospMgoRob,ARR_NEXT_PORT nextPort, "
			+ "			   distance_to_go distnceToGo,dept_darft_fwd draftFwd,dept_darft_aft draftAft, "
			+ "			   dwt_on_sailing dwtOnSailing,ballast_on_board ballastOnBoard,cargo_weight_onboard cragoWeightONBoard, "
			+ "			   cargo_weight_loaded cargoWeightL,ave_per_teu aveperTeu,totalteus cargoWeightT, "
			+ "			   rfrs_arrvl reeferA,rfrs_dischared reeferD,ttl_rfrs reeferT, "
			+ "			   rfrs_loaded reeferL,undec_cargo_onboard_calculated undescCargo,no_of_tugs_used_unberthing noOfTugsUnberthing, "
			+ "			   no_of_tugs_used_workinghrs noOfHoursUnberthing,stevedore_damage_reportno steveDoreDamage,no_of_hatch_cover_moves hatchCoverMoves, "
			+ "			   economical_speed economicalSpeed,to_char(eta,'dd/mm/yyyy hh:mm ') npETA,gm stabilityGm, "
			+ "			   bm stabilityBm,tm stabilityTm,country country,to_char(gmt,'dd/mm/yyyy hh:mm ') gmt "
			+ "			   from cm_spca_invalidmsg where id=?";
	
	public final static String UPDATE_INVALID_MSG = "update cm_spca_invalidmsg set is_invalid=true where id=?";
	
	public final static String schInsertSPcaDept = "insert into cm_spca (id,vessel,voyage,direction,  port,completed_cargo_ops_datetime,fuel_consumed_port_stay, bunker_supplied_hfo,bunker_supplied_mgo,  pob_datetime, pob_rob_fo,pob_rob_go,  unberth_datetime, unberthed_rob_fo,unberthed_rob_go, eosp_dept_datetime, eosp_dept_fo_rob,eosp_dept_do_rob,ARR_NEXT_PORT, eta,distance_to_go,dept_darft_aft,dept_darft_fwd, dwt_on_sailing,ballast_on_board,cargo_weight_onboard, cargo_weight_loaded,ave_per_teu,  totalteus,  gm, bm,tm,rfrs_arrvl, rfrs_dischared, rfrs_loaded ,ttl_rfrs,undec_cargo_onboard_calculated, no_of_tugs_used_unberthing, no_of_tugs_used_workinghrs,stevedore_damage_reportno,no_of_hatch_cover_moves, economical_speed,  country,gmt, SCH_DATETIME,REPORT_TYPE,distance_covered, status) values(?,?,?,?,?, to_timestamp(?,'dd-mm-yyyy HH24mi'),?,?, ?,to_timestamp(?,'dd-mm-yyyy HH24mi'),?,?,to_timestamp(?,'dd-mm-yyyy HH24mi'), ?,?,to_timestamp(?,'dd-mm-yyyy HH24mi'),?,  ?,?,to_timestamp(?,'dd-mm-yyyy HH24mi'),?,?, ?,?,?,?, ?,?,?,?,?,?, ?,?,?,?, ?,?,?, ?,?,? ,null,null,now(),'Dept',0.0,'1')";
	
	public final static String schInsertSPcaArr = " insert into cm_spca( ID,VESSEL, VOYAGE, direction,ARR_NEXT_PORT,EOSP_DEPT_DATETIME,   DISTANCE_COVERED, steaming_time_in_hrs,EOSP_DEPT_FO_ROB, EOSP_DEPT_DO_ROB,   fo_consumption_in_mt, do_consumption_in_mt,pilot_boarding_datetime,  rob_pilot_boarding_fo,rob_pilot_boarding_do,arrival_berth_date_time,  rob_fwe_berth_fo, rob_fwe_berth_do,eosp_darft_aft, eosp_darft_fwd,   average_speed,rpm_slip,pitch,slip,wind_direction, wind_force,sea_condition,country,gmt, SCH_DATETIME,REPORT_TYPE,BUNKER_SUPPLIED_HFO,  BUNKER_SUPPLIED_MGO, RFRS_ARRVL,RFRS_DISCHARED,RFRS_LOADED,TTL_RFRS, DWT_ON_SAILING,BALLAST_ON_BOARD,CARGO_WEIGHT_ONBOARD, CARGO_WEIGHT_LOADED,UNDEC_CARGO_ONBOARD_CALCULATED,  DEPT_DARFT_AFT,DEPT_DARFT_FWD,STATUS   )  values (?,?,?,?,?,to_timestamp(?,'dd-mm-yyyy HH24mi'), ?,?,?,?, ?,?,to_timestamp(?,'dd-mm-yyyy HH24mi'),  ?,?,to_timestamp(?,'dd-mm-yyyy HH24mi'), ?,?,?,?,  ?,?,?,?,?,   ?,?, ?,null, now(),'Arr',0, 0,0,0,0,0, 0,0,0,0,0, 0,0,'1') ";

	public final static String sInsertCM_RECIVD_MAILS ="insert into cm_received_mails(id,sch_datetime,from_mailid,to_mailid,msg_subject) values(?,now(),?,?,?)";
	
	public final static String schInsertSPcaAnchor = "INSERT INTO cm_anchorage(id, sch_datetime, from_mailid, to_mailid, msg_content, vessel,   voyage, anchorage_port, latitude, longitude, anch_rob, no_of_aux_running,   etb_from_port, voyagetrim)  VALUES (?, now(), ?, ?, ?, ?,  ?, ?, ?, ?, ?, ?,   to_timestamp(?,'dd-mm-yyyy HH24mi'), ?)";
	
	 
//	public final static String schInsertSPcaNoon = " INSERT INTO cm_noon_report(  id, sch_datetime, from_mailid, to_mailid, msg_content, vessel,    voyage, report_date, latitude, longitude, hrs_sea_pass_last_noon,      average_speed, distance_covered, distance_remaining,fo_consumption_in_mt,   fo_rob_in_mt, do_rob_in_mt, do_consumption_in_mt, wind_direction,       sea_condtion, eta_datetime, eta_next_port,fw_consumption_in_mt,   fw_rob_in_mt, scavenge_press_temp, fuel_index_ecr, power_ecr,          cpp_pitch, slip,rpm, no_of_aux_engine_hrs_first,    no_of_aux_engine_first,  no_of_aux_engine_hrs_second,no_of_aux_engine_second, no_of_aux_engine_hrs_third,           no_of_aux_engine_third, voyagetrim, owner_id,   company_code)    VALUES (?, now(), ?, ?, ?,    ?,  ?, to_timestamp(?,'dd-mm-yyyy HH24mi'),  ?, ?, ?,   ?, ?, ?,  ?, ?, ?, ?,  ?,  ?, to_timestamp(?,'dd-mm-yyyy HH24mi'), ?, ?,   ?, ?, ?,  ?,  ?, ?, ?, ?,   ?, ?, ?, ?,  ?, ?, null,  null ) ";
	public final static String schInsertSPcaNoon = "insert into cm_noon_report(id,sch_datetime,from_mailid, to_mailid, msg_content,	vessel,voyage,direction,report_date,latitude,longitude,hrs_sea_pass_last_noon ,present_speed,average_speed,distance_covered,distance_remaining,fo_consumption_in_mt,		fo_rob_in_mt,mgo_consumption_in_mt,mgo_rob_in_mt,lsmgo_consumption_in_mt,lsmgo_rob_in_mt,wind_direction,sea_condition,current_direction,current_speed,eta_datetime,eta_next_port,		fw_consumption_in_mt,fw_production,fw_rob_in_mt,scavenge_press_temp,scavenge_temp,fuel_index_ecr,power_ecr,cpp_pitch,slip,rpm,no_of_aux_engine_hrs_first ,no_of_aux_engine_cons_first ,	no_of_aux_engine_load_first, no_of_aux_engine_hrs_second ,no_of_aux_engine_cons_second ,no_of_aux_engine_load_second ,no_of_aux_engine_hrs_third ,no_of_aux_engine_cons_third ,			no_of_aux_engine_load_third,no_of_aux_engine_hrs_fourth ,no_of_aux_engine_cons_fourth ,no_of_aux_engine_load_fourth,live_reefer,ballast_mt,cargo_mt, displacement,draft_fwd,draft_aft,running_ae)\r\n" + 
"values(?,to_date(?,'dd/mm/yyyy'),?,?,?,	?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,	?,?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,	?,?,?,?,?,?,?,?,?,?,?,?,	?,?,?,?,?,?,	?,?,?,?,?,?,?,?,?,?,?)";
//vessel,voyage,report_date,latitude,longitude,hrs_sea_pass_last_noon ,present_speed,average_speed,distance_covered,distance_remaining,fo_consumption_in_mt,fo_rob_in_mt,mgo_consumption_in_mt,mgo_rob_in_mt,lsmgo_consumption_in_mt,lsmgo_rob_in_mt,wind_direction,sea_condition,current_direction,current_speed,eta_datetime,eta_next_port,fw_consumption_in_mt,fw_production,fw_rob_in_mt,scavenge_press_temp,scavenge_temp,fuel_index_ecr,power_ecr,cpp_pitch,slip,rpm,no_of_aux_engine_hrs_first ,no_of_aux_engine_cons_first ,no_of_aux_engine_load_first, no_of_aux_engine_hrs_second ,no_of_aux_engine_cons_second ,no_of_aux_engine_load_second ,no_of_aux_engine_hrs_third ,no_of_aux_engine_cons_third ,no_of_aux_engine_load_third,live_reefer,ballast_mt,cargo_mt, displacement,draft_fwd,draft_aft,running_ae
	public static final String schInsertSPcaBunker = "INSERT INTO cm_bunker_requisition(   id, sch_datetime, from_mailid, to_mailid, msg_content, vessel,     voyage, bunker_required_date, bunker_required_port, bunker_type,    bunker_quantity_in_mt, ifo_present_rob, go_present_rob, last_supply_made_date,    last_supply_made_port,      voyagetrim)   VALUES (?, now(), ?, ?, ?, ?,   ?, to_timestamp(?,'dd-mm-yyyy HH24mi'), ?, ?,    ?, ?, ?, ?,    ?,      ?) ";
	
	public static final String schInsertSPcaETA = "INSERT INTO cm_eta_message(  id, sch_datetime, from_mailid, to_mailid, msg_content, vessel,   voyage, eta_port, eta_datetime, max_draft_fwd, max_draft_aft,   owner_id, voyagetrim)     VALUES (?, now(), ?, ?, ?, ?,   ?, ?, to_timestamp(?,'dd-mm-yyyy HH24mi'), ?, ?,   null, ?)";
	
	public static final String schInsertSPcaInPort = "INSERT INTO cm_in_port_message(id, sch_datetime, from_mailid, to_mailid, msg_content, vessel,     voyage, port, moves_completed, moves_balance, gantry_cranes_deployed,     rob_in_port, no_of_aux_running, etd, voyagetrim)    VALUES (?, now(), ?, ?, ?,    ?,  ?, to_timestamp(?,'dd-mm-yyyy HH24mi'),  ?, ?, ?,   ?, ?, ?, ?, ?, ?, ?,  ?,  ?, to_timestamp(?,'dd-mm-yyyy HH24mi'), ?, ?,   ?, ?, ?,  ?,  ?, ?, ?, ?,   ?, ?, ?, ?, ?, null,  null )";
	
	public static final String get_noon_detail = "select id,sch_datetime,from_mailid, to_mailid, msg_content,	vessel,voyage,direction,report_date,latitude,longitude,hrs_sea_pass_last_noon ,present_speed,average_speed,distance_covered,distance_remaining,fo_consumption_in_mt,		fo_rob_in_mt,mgo_consumption_in_mt,mgo_rob_in_mt,lsmgo_consumption_in_mt,lsmgo_rob_in_mt,wind_direction,sea_condition,current_direction,current_speed,eta_datetime,eta_next_port,		fw_consumption_in_mt,fw_production,fw_rob_in_mt,scavenge_press_temp,scavenge_temp,fuel_index_ecr,power_ecr,cpp_pitch,slip,rpm,no_of_aux_engine_hrs_first ||'-'||no_of_aux_engine_cons_first ||'-'||no_of_aux_engine_load_first as no_of_aux_engine_hrs_first, no_of_aux_engine_hrs_second||'-'||no_of_aux_engine_cons_second ||'-'||no_of_aux_engine_load_second as no_of_aux_engine_hrs_second,no_of_aux_engine_hrs_third ||'-'||no_of_aux_engine_cons_third ||'-'|| no_of_aux_engine_load_third as no_of_aux_engine_hrs_third,no_of_aux_engine_hrs_fourth ||'-'||no_of_aux_engine_cons_fourth ||'-'||no_of_aux_engine_load_fourth as no_of_aux_engine_hrs_fourth,live_reefer,ballast_mt,cargo_mt, displacement,draft_fwd,draft_aft,running_ae from cm_noon_report where vessel ||'-'|| voyage =? and sch_datetime::date=to_date(?,'dd/mm/yyyy')";
}
