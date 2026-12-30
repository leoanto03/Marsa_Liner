package com.feedertech.salesmktg.vesselCharter;

public class VesselCharterQueryUtil {

	public static final String CHECK_VESSEL = "select count(*) from vessel_master where (VESSEL_CODE=? or VESSEL_NAME=?) and VESSEL_ACTIVE='Y'";

	public static final String CHECK_VESSEL_DATE = "select count(*) from rvc_manual_charter where  vessel_code=? and (chfrom_date,chto_date) overlaps (to_timestamp(?,'DD-MM-YYYY HH24:MI:SS')-interval '1 second',to_timestamp(?,'DD-MM-YYYY HH24:MI:SS')+interval '1 second') ";

	public static final String GET_USER_NAME = "select emp_name as userName from employee_master where emp_id = ?";

	public static final String INSERT_MEMO_HDR = "insert into port_memo_hdr(user_id,user_name,created_dt,port_iso,port_name,port_authority,terminal_mame,port_operator,stevedoring_comp,mlw_meters,gravity_of_water, "
			+ "  restrictions,tidal_range,bridge_name,tugs_available,min_tugs_req,bollard_tugs,avgBerth_delay,avgPilotage_time,restriction_to_pilot,berthing_side,no_of_berth, "
			+ " restrictions_on_nbr,between_each_bollards,certified_bollard,yard_area,reefer_plugs,RTG,empty_container,reach_tacker,fork_lifts,trailers,gate_cut_off,restrictions_on_LDT,discharge_directly,BB_or_OOG,current_window_charts,file_path,version_cnt,shift_change_time,night_operations_possible,bow_thruster_mandatory,overtime_normal_days,cabotage_restrictions,ship_crane_usable,accepted_at_general_cargo_berth,non_cellular_vessel_accepted,flag_restrictions,ballast_deballasting_restrictions,armed_guards_permitted,anchorage_charges_applicable,baplie_accepted,cut_off_discharge_submission) values (?,?,now(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) returning port_memo_id ";

	public static final String CHECK_PORT_ISO = "SELECT count(port_code) from port_master where port_code  = ?";

	public static final String GET_USER_PORT = "select port from employee_master where emp_id = ?";

	public static final String portMemoList = "select port_memo_id as id,user_name as userName, to_char(created_dt,'dd/mm/yyyy') as createdDate,port_iso as portName,file_path as filePath,version_cnt as versionCount from port_memo_hdr ";

	public static final String delete_PORT_MEMO = "delete from port_memo_dtl where port_memo_id = ?";

	public static final String delete_PORT_MEMO_HDR = "delete from port_memo_hdr where port_memo_id = ?";

	public static final String Load_List = "Select  h.VESSEL_CODE as vesselCode , VM.vessel_name as vesselName, coalesce(to_char(h.on_hire_date ,'dd/mm/yyyy'),'-') as onhireDate, "
			+ "								coalesce(to_char(onh.off_hire_from ,'dd/mm/yyyy'),'-') as offhiredate ,VACD.CHARTER_HIRE_AMOUNT  as charterAmount, "
			+ "								SUM((nvl(VACD.charter_hire_amount,0) + nvl(VACD.jv_charter_hire_amount,0) )+ (coalesce(VACD.COMMUNICATION,0)) + VACD.LASHING +  (nvl(VACD.OWNERS_EXPENSES,0)) ) as netAmount, "
			+ "								VM.vessel_capacity as vesselcapacity,VM.nominal_teus as nominalteus,VG.vessel_optr as vesseloptr,VG.sector_id as sectorid, "
			+ "								(case when h.charter_period_min_type  = 'M' then 'Min' else 'Max' end || '-' || h.charter_period_min_count || '-' ||  "
			+ "								case when h.charter_period_max_type = 'M' then 'Min' else 'Max' end || '-' || h.charter_period_max_count) as permonth, "
			+ "								OH.port_id as onhireportid,VAI.amount as ewriamount ,onh.to_port  as offhiretoportid,to_char(VACD.from_date ,'dd-mm-yyyy') as charfromdate,to_char(VACD.to_date ,'dd-mm-yyyy') as chartodate,"
			+ "					            (vm.steaming_fuel || '/' || vm.f_o_consum_speed) as consumhideling,charter_period_min_type as charterPeriodMinType,charter_period_min_count as charterPeriodMinCount,"
			+ "                             charter_period_max_type as charterPeriodMaxType,charter_period_max_count as charterPeriodMaxCount "
			+ "								from VESSEL_APPROVAL_CHRTRHIRE_HDR h  "
			+ "								INNER JOIN VESSEL_APPROVAL_CHRTRHIRE_DTL VACD ON h.CHARTER_HIRE_CODE=VACD.CHARTER_HIRE_CODE   "
			+ "								INNER JOIN VESSEL_MASTER VM ON VM.VESSEL_CODE = h.VESSEL_CODE  "
			+ "								INNER JOIN VOYAGE VG ON VG.VESSEL_ID = VM.VESSEL_CODE "
			+ "								left JOIN on_hire OH ON OH.voyage_id  = VG.voyage_id  "
			+ "								left JOIN off_hire onh ON onh.voyage_id  = VG.voyage_id    "
			+ "								left join (select * from VESSEL_APPROVAL_INSURANCE "
			+ "								where type in('EWRI') ) VAI on VAI.vessel_approval_id=h.vessel_approval_id  where  true and h.VESSEL_CODE =? and VG.sector_id=? "
			+ "                                group by h.VESSEL_CODE,VM.vessel_name,h.on_hire_date,onh.off_hire_from,VACD.CHARTER_HIRE_AMOUNT,VM.vessel_capacity,VM.nominal_teus,VG.vessel_optr, "
			+ "						        VG.sector_id,h.charter_period_min_type,h.charter_period_min_count,VACD.from_date,VACD.to_date,h.charter_period_max_type,h.charter_period_max_count,"
			+ "						        OH.port_id,VAI.amount,onh.to_port,vm.f_o_consum_speed,vm.steaming_fuel "
			+ "						        ORDER BY vesselCode";

	public static final String InsertCharterDetail = "INSERT INTO VESSEL_APPROVAL_CHRTRHIRE_DETAIL_HDR (vessel_code,sector_id,vessel_capacity,CHARTER_HIRE_AMOUNT,revised_charter_hire,no_of_days,charter_period_min_type,charter_period_min_count,charter_period_max_type,charter_period_max_count,ewriamount,from_date,to_date)VALUES(?,?,?,?,?,?,?,?,?,?,?,to_timestamp(?,'DD-MM-YYYY'),to_timestamp(?,'DD-MM-YYYY'))";

	public static final String EditCharterDetaillist = "select charter_arrival_id as charterid,to_char(from_date,'DD-MM-YYYY') as charfromdate,to_char(to_date,'DD-MM-YYYY') as chartodate, vessel_code as vesselid,charter_period_min_type as charterPeriodMinType,charter_period_min_count as charterPeriodMinCount ,charter_period_max_type as charterPeriodMaxType  ,charter_period_max_count as charterPeriodMaxCount,sector_id as sectorid,vessel_capacity as effcapacity,CHARTER_HIRE_AMOUNT as charterAmount,revised_charter_hire as revisehire,no_of_days as noticedays ,ewriamount as ewriamount from  VESSEL_APPROVAL_CHRTRHIRE_DETAIL_HDR where charter_arrival_id =?::int";

	public static final String UpdateCharterDetaillist = "update VESSEL_APPROVAL_CHRTRHIRE_DETAIL_HDR set vessel_code=?,sector_id=?,vessel_capacity=?,CHARTER_HIRE_AMOUNT=?,revised_charter_hire=?,no_of_days=?,charter_period_min_type = ?,charter_period_min_count  = ?,charter_period_max_type = ?,charter_period_max_count = ? ,ewriamount=?,from_date = to_timestamp(?,'DD-MM-YYYY'),to_date = to_timestamp(?,'DD-MM-YYYY')  where charter_arrival_id=?::int";

	public static final String get_version_count = "select count(port_iso)  from port_memo_hdr where port_iso = ?";

	public static final String CHECK_PORT_UPLOADED_FOR_TODAY = "SELECT COUNT(*) FROM port_memo_hdr WHERE port_iso = ? AND DATE(created_dt) = CURRENT_DATE";

	public static String InsertCharter = "INSERT INTO rvc_manual_charter(vessel_code,chfrom_date, chto_date, rvccharteramt)VALUES (?, to_timestamp(?,'DD-MM-YYYY HH24:MI:SS'), to_timestamp(?,'DD-MM-YYYY HH24:MI:SS'), ?)";

	public static String List = "select  rvc_mnl_charter_id as charterid,vessel_code as vesselCode,to_char(chfrom_date,'DD-MM-YYYY HH24:MI:SS') as charterfromdate,to_char(chto_date,'DD-MM-YYYY HH24:MI:SS') as chartertodate,"
			+ "rvccharteramt as charteramount from rvc_manual_charter order by rvc_mnl_charter_id desc";

	public static String UPDATE_HDR = " update rvc_manual_charter set vessel_code = ?,chfrom_date = to_timestamp(?,'DD-MM-YYYY HH24:MI:SS'),chto_date = to_timestamp(?,'DD-MM-YYYY HH24:MI:SS'),rvccharteramt = ? where rvc_mnl_charter_id = ?::int ";

	public static String editlist = "select  rvc_mnl_charter_id as charterid,vessel_code as vesselCode,to_char(chfrom_date,'DD-MM-YYYY HH24:MI:SS') as charterfromdate,to_char(chto_date,'DD-MM-YYYY HH24:MI:SS') as chartertodate,"
			+ "rvccharteramt as charteramount from rvc_manual_charter where rvc_mnl_charter_id=?::int";

	public static String delete_DTL = "delete from rvc_manual_charter where rvc_mnl_charter_id = ?::int";

	public static String getCharterDetaillist = "select charter_arrival_id as charterarrivalid,vessel_code as vesselid,sector_id as sectorid,vessel_capacity as effcapacity,CHARTER_HIRE_AMOUNT as dailyhire,revised_charter_hire as revisehire,no_of_days as noticedays ,ewriamount as ewriamount from  VESSEL_APPROVAL_CHRTRHIRE_DETAIL_HDR order by charter_arrival_id desc";

	public static String deleteCharterDetaillist = "delete from VESSEL_APPROVAL_CHRTRHIRE_DETAIL_HDR where charter_arrival_id=?::int";
			

}
