package com.feedertech.operations.voyage.actualVoyageSlotSwap;

public class ActualVoyageSlotSwapQueryUtil {

	public static final String GET_ACTUAL_VOYAGE_LIST = "select v.voyage_id as voyageId, s.sector_name AS sectorName,ve.vessel_code as vesselCode,"
			+ "	ve.vessel_name vesselName,to_char(max(v.sch_start_date),'dd/mm/yyyy hh24:mi') scheduleStartDate,"
			+ "	to_char(max(v.sch_end_date),'dd/mm/yyyy hh24:mi') scheduleEndDate,am.activity_name as activityType,get_voyage_status(v.voyage_id) as status,avt.completion_date"
			+ "	from voyage v  inner join sector_master s on v.sector_id = s.sector_code  "
			+ "	inner join  vessel_master ve on v.vessel_id = ve.vessel_code inner join activity_master am on am.activity_code = v.activity_code "
			+ "	left join ACTUAL_VOYAGE_TIME avt on avt.voyage_no = v.voyage_id where ";
			
			
	
	/*public static final String GET_ACTUAL_VOYAGE_LIST = "select " + "v.voyage_id as voyageId, " + "s.sector_name AS sectorName,"
			+ "ve.vessel_code as vesselCode,ve.vessel_name vesselName " + "from " + "voyage v,sector_master s,vessel_master ve " + "where "
			+ "v.sector_id = s.sector_code and " + "v.vessel_id = ve.vessel_code ";*/

	public static final String GET_ACTUAL_START_END_DATE = "select " + "to_char(min(va.berthed),'dd/mm/yyyy hh24:mi') actualStartDate,"
			+ "to_char(max(vd.vessel_sailed),'dd/mm/yyyy hh24:mi') actualEndDate " + "from "
			+ "vessel_arrival_hdr va,VESSEL_DEPARTURE_HDR vd,voyage v " + "where " + "v.voyage_id = va.VOYAGE_ID and "
			+ "v.VOYAGE_ID = vd.VOYAGE_NO and " + "va.VOYAGE_ID = vd.VOYAGE_NO and " + "va.PORT_SEQUENCE = vd.PORT_SEQUENCE and "
			+ "va.VOYAGE_ID = ? and " + "va.port_sequence in " + "(select port_sequence from VESSEL_DEPARTURE_HDR where voyage_no=? order by vd.PORT_SEQUENCE)";

	public static final String GET_VOYAGE_LIST = "select   v.voyage_id   from   voyage v,sector_master s,vessel_master ve   where "
			+ " v.sector_id = s.sector_code and   v.vessel_id = ve.vessel_code and "
			+ "created_date is not NULL  and v.activity_code ='A0004' order by voyage_id asc";
	
	public static final String GET_VOYAGE_LIST_DF = "select   v.voyage_id   from   voyage v,sector_master s,vessel_master ve   where "
			+ " v.sector_id = s.sector_code and   v.vessel_id = ve.vessel_code and "
			+ "created_date is not NULL  and v.activity_code ='A0009' order by voyage_id asc";
	
	public static final String GET_VOYAGE_LIST_DFP = "select   v.voyage_id   from   voyage v,sector_master s,vessel_master ve   where "
			+ " v.sector_id = s.sector_code and   v.vessel_id = ve.vessel_code and "
			+ "created_date is not NULL  and v.activity_code ='A0014' order by voyage_id asc";
	
	public static final String GET_VOYAGE_LIST_JV = "select   v.voyage_id   from   voyage v,sector_master s,vessel_master ve   where "
			+ " v.sector_id = s.sector_code and   v.vessel_id = ve.vessel_code and "
			+ "created_date is not NULL  and v.activity_code ='A0008' order by voyage_id asc";
	
	public static final String GET_VOYAGE_HDR_LIST = "select   v.voyage_id as voyageId,   a.activity_name as activityType, "
			+ "ve.flag as flag,   ve.vessel_name as vesselName,   ve.vessel_code as vesselCode, "
			+ "s.sector_name as sectorName, to_char(max(v.sch_start_date),'dd/mm/yyyy hh24:mi') scheduleStartDate, "
			+ "to_char(max(v.sch_end_date),'dd/mm/yyyy hh24:mi') scheduleEndDate, (select delay_reason from actual_voyage_time where voyage_no = v.voyage_id) as voyageclosingdelayreason, coalesce((select emp_id||'-'||emp_name from employee_master where emp_id in (select created_by from actual_voyage_time where voyage_no = v.voyage_id)),'-') as closedBy,coalesce((select emp_id||'-'||emp_name from employee_master where emp_id = v.modified_by),'-') as lastModifiedBy,to_char(v.modified_dt,'dd/mm/yyyy hh24:mi:ss') lastModifiedDt from "
			+ "voyage v,vessel_master ve,sector_master s,activity_master a "
			+ "where v.vessel_id = ve.vessel_code and   v.sector_id = s.sector_code   and a.activity_code = v.activity_code and v.voyage_id = ? "
			+ "group by v.voyage_id,a.activity_name,ve.flag,ve.vessel_name,s.sector_name,ve.vessel_code";
	
	/*public static final String GET_VOYAGE_HDR_LIST = "select " + "v.voyage_id as voyageId, " + "a.activity_name as activityType, "
			+ "ve.flag as flag, " + "ve.vessel_name as vesselName, " + "ve.vessel_code as vesselCode, " + "s.sector_name as sectorName, "
			+ "to_char(min(va.berthed),'dd/mm/yyyy hh24:mi') actualStartDate, to_char(max(vd.vessel_sailed),'dd/mm/yyyy hh24:mi') actualEndDate " + "from "
			+ "voyage v,vessel_master ve,sector_master s,activity_master a," + "vessel_arrival_hdr va, " + "VESSEL_DEPARTURE_HDR vd "
			+ "where v.vessel_id = ve.vessel_code and " + "v.sector_id = s.sector_code " + "and a.activity_code = v.activity_code "
			+ "and v.VOYAGE_ID = vd.VOYAGE_NO " + "and va.VOYAGE_ID = vd.VOYAGE_NO " + "and va.PORT_SEQUENCE = vd.PORT_SEQUENCE "
			+ "and v.voyage_id = ? " + "group by v.voyage_id,a.activity_name,ve.flag,ve.vessel_name,s.sector_name,ve.vessel_code";*/

	public static final String GET_VOYAGE_DTL_PORT = "select " + "PORT_ID as fromPort, " + "NEXT_PORT as toPort, "
			+ "to_char(vessel_sailed,'dd/mm/yyyy hh24:mi') etd, " + "port_sequence as portSequence, "
			+ "(select distance from distance_master where from_port = PORT_ID and to_port=NEXT_PORT) as distance " + "from "
			+ "VESSEL_DEPARTURE_HDR " + "where voyage_no = ? order by abs(cast(port_sequence as integer))";

	/*
	 * public static final String GET_VOYAGE_DTL_LIST =
	 * "select vp.from_port_id as fromPort, " + "vp.rotation_no rotationNo, " +
	 * "vp.stay_hrs as portStayHour, " + "vp.stay_min as portStayMin, " +
	 * "vp.stay_hrs_con as portStayContHour, " +
	 * "vp.steaming_hour as steamingHour, " + "vp.steaming_min as steamingMin, "
	 * + "vp.steaming_cont_hour as steamingContHour, " +
	 * "vp.to_port_id as toPort, " + "vp.speed as speed, " +
	 * "to_char(va.Vessel_Arrived_Harbour,'dd/mm/yyyy hh24:mi') eta," +
	 * "va.port_sequence as portSequence, " +
	 * "to_char(va.BERTHED,'dd/mm/yyyy hh24:mi') berth " +
	 * "from voyage v,voyage_port vp, VESSEL_ARRIVAL_HDR va " + "where " +
	 * "v.voyage_id = vp.voyage_id and v.voyage_id = va.voyage_id and " +
	 * "vp.from_port_id = va.to_port and vp.PORT_SEQUENCE = va.PORT_SEQUENCE " +
	 * "and v.voyage_id =? and va.port_sequence = ? ";
	 */
	public static final String GET_VOYAGE_DTL_LIST = "select vp.from_port_id as fromPort, vp.rotation_no rotationNo, vp.stay_hrs as portStayHour,vp.stay_min as portStayMin, vp.stay_hrs_con as portStayContHour,vp.steaming_hour as steamingHour,vp.steaming_min as steamingMin,vp.steaming_cont_hour as steamingContHour,vp.to_port_id as toPort,  coalesce(extract(hour from vd.bosp_dt-va.Vessel_Arrived_Harbour),'0') as speed, to_char(va.Vessel_Arrived_Harbour,'dd/mm/yyyy hh24:mi') eta,va.port_sequence as portSequence,to_char(va.BERTHED,'dd/mm/yyyy hh24:mi') berth from voyage v,voyage_port vp, VESSEL_ARRIVAL_HDR va,vessel_departure_hdr vd where v.voyage_id = vp.voyage_id and v.voyage_id = va.voyage_id and v.voyage_id=vd.voyage_no and  vp.from_port_id = va.to_port and vp.PORT_SEQUENCE = cast(va.PORT_SEQUENCE as bigint)  and vp.from_port_id = vd.PORT_ID and vp.PORT_SEQUENCE = cast(vd.PORT_SEQUENCE as bigint)  and v.voyage_id =? and va.port_sequence = ?";

	public static final String GET_COMPLETION_DATE = "select " + "COMPLETION_DATE, " + "STATUS " + "from " + "actual_voyage_time "
			+ "where voyage_no =?";
	
	public static final String GET_COMPLETION_DATE_DF = "select " + "COMPLETION_DATE, " + "STATUS " + "from " + "actual_voyage_time "
			+ "where voyage_no =?";

	public static final String GET_SCH_END_DATE_NOt_NEXT_Voy = "select " + "to_char(sch_end_date,'dd/mm/yyyy hh24:mi') sch_end_date " + "from " + "voyage "
			+ "where voyage_id=?";

	public static final String GET_SCH_END_DATE = "select to_char(min(eta),'dd/mm/yyyy hh24:mi') sch_end_date from voyage_port  where voyage_id=? and is_next_voyage='Y'";

	public static final String INSERT_ACTUAL_VOYAGE_TIME = "insert " + "into " + "actual_voyage_time " + "(VOYAGE_NO,completion_date,status,created_by,created_on,ref_screen,from_fo,from_fo_rate,from_do,from_to_rate,from_lsmgo,from_lsmgo_rate,from_vlsfo,from_vlsfo_rate, delay_reason) "
			+ "values (?,?,?,?,now(),?,?,?,?,?,?,?,?,?,?)";
	
	public static final String GET_ACTUAL_VOYAGE="select from_fo as bunkerOffHireFromFo,from_fo_rate as bunkerOffHireFromFoRate,from_do as bunkerOffHireFromDo,from_to_rate as bunkerOffHireFromDoRate,from_lsmgo as bunkerOffHireFromLsmgo,"
			+"from_lsmgo_rate as bunkerOffHireFromLsmgoRate,from_vlsfo as bunkerOffHireFromVlsfo,from_vlsfo_rate as bunkerOffHireFromVlsfoRate from actual_voyage_time  where voyage_no=?";


	public static final String GET_AVG_SPEED ="select v.vessel_id,v.voyage_id, coalesce(extract(hour from vd.bosp_dt-va.Vessel_Arrived_Harbour),'0') as speed from voyage v,voyage_port vp, VESSEL_ARRIVAL_HDR va,vessel_departure_hdr vd where v.voyage_id = vp.voyage_id and v.voyage_id = va.voyage_id and v.voyage_id=vd.voyage_no and vp.from_port_id = va.to_port and vp.PORT_SEQUENCE = cast(va.PORT_SEQUENCE as bigint)  and vp.from_port_id = vd.PORT_ID and  v.voyage_id=?   order by va.berthed desc";

	public static final String CheckPinCount = " select count(*) cnt  from po_bunker_supplied where voyage_id=? and nullif(po_cancel ,'') is null   and nullif(purchase_inv_no ,'') is null ";

		public static final String CheckVoyageCount = " select count(*) cnt  from po_bunker_supplied where voyage_id=? and nullif(po_cancel ,'') is null ";

		public static final String getEmail =" 	select email_id from employee_master where emp_id=(select created_by from voyage where voyage_id= ? ) ";
		
		public static final String mail="select email_id from employee_master where emp_id=?";

		public static final String CHECK_ESTIMATES_COUNT = "select count(*) from estimates  where voyage_code  = ?";

		public static final String ESTIMATES_CODE = "select estimate_code from estimates  where voyage_code  = ?";

		public static final String VOYAGE_OPERATOR1 = "select vessel_optr from voyage where voyage_id = ?";
		
		public static final String COMPANY_CODE = "select company_code  from estimates  where voyage_code  = ?";

		
		public static final String VOYAGE_OPERATOR ="select case when v.vsl_operation_flag='T' then 'Third Party' when v.vsl_operation_flag = 'J' "
				+ " then 'Chartered - JV' when v.vsl_operation_flag = 'O' then 'Owned - Chartered out' "
				+ "when v.vsl_operation_flag = 'C' then 'Chartered - MARSALINER'  when v.vsl_operation_flag = 'S' "
				+ " then 'Owned - MARSALINER' when v.vsl_operation_flag = 'R' then 'Owners Trading' "
				+ "when v.vsl_operation_flag = 'U' then 'Owners - ThirdParty' when v.vsl_operation_flag = 'V' "
				+ " then 'Owned Tonnage' else '' END  as vesselOwner from voyage v   where v.voyage_id = ?";

		public static String checkVoyageReport = "select count(*) as cnt from voyage  where voyage_id =? and third_party = 'T' ";
		public static final String CREATED_DATE = "select to_char(created_on,'DD/MM/YYYY')  from estimates  where voyage_code  = ?";

		
		public static final String getActualVoyageListfordash="select v.voyage_id as voyageId, s.sector_name AS sectorName,ve.vessel_code as vesselCode,ve.vessel_name vesselName from voyage v,sector_master s,vessel_master ve where   v.sector_id = s.sector_code and v.vessel_id = ve.vessel_code and voyage_id in  (select voyage_no from vessel_departure_hdr) and created_date is not NULL  and v.third_party = 'S' and EXTRACT(MONTH FROM v.sch_start_date)  >= 6 order by created_date desc";

		public static final String Get_actual_check_count ="select count(*) from actual_voyage_time where voyage_no =?";
		
		public static final String Get_actual_check="select COMPLETION_DATE as completionDate,case when not COMPLETION_DATE is not null then 'True' else 'True' end as completionStatus from ACTUAL_VOYAGE_TIME where voyage_no =?";
		
		public static final String Get_arrived_rpt_count ="select count(*) from vessel_arrival_hdr where voyage_id=(select voyage_id from voyage where pre_voyage=?  limit 1 ) and port_sequence::integer=1  limit 1";
		
		public static final String Get_arrived_rpt="select vessel_arrived_harbour as completionDate,case when not vessel_arrived_harbour is not null then 'False' else 'False' end as completionStatus from vessel_arrival_hdr where voyage_id=(select voyage_id from voyage where pre_voyage=?  limit 1 ) and port_sequence::integer=1  limit 1";
		
		public static final String getActualVoyageLists="select vm.vessel_name as vesselName,vm.vessel_code as vesselCode,v.voyage_id as voyageId, sector_id , s.sector_name AS sectorName,v.sch_start_date as actualStartDate,to_date(avt.completion_date,'dd/mm/yyyy') actualEndDate,a.activity_name as activityType,(select 'WK'  || '-' ||  get_week_no from get_week_no(to_date(avt.completion_date,'dd/mm/yyyy'))) as weekdays,case when v.third_party='S' then 'MARSALINER' else 'Thrid Party Voyage' end as thirdpartyName,concat(emp.emp_id,' - ',emp.emp_name) as createdBy, v.vessel_optr as vesselOptr,(select case when count(*) > 0 then 'true' else 'false' end from assignedVoyge where voyage_id = v.voyage_id and status in (?)) as status from voyage v inner join vessel_master vm on vm.vessel_code=v.vessel_id inner join actual_voyage_time avt on v.voyage_id =avt.voyage_no inner join activity_master a on a.activity_code = v.activity_code inner join employee_master emp on emp.emp_id = v.created_by inner join sector_master s on v.sector_id = s.sector_code where (v.vsl_operation_flag not like 'T') and avt.completion_date is not null and (select get_week_no::int from get_week_no(to_date(avt.completion_date,'dd/mm/yyyy')) ) >= 33  union select vm.vessel_name as vesselName,vm.vessel_code as vesselCode,v.voyage_id as voyageId, sector_id, s.sector_name AS sectorName,v.sch_start_date as actualStartDate,to_date(to_char(ls.approved_dt,'dd/mm/yyyy'),'dd/mm/yyyy') actualEndDate,a.activity_name as activityType,(select 'WK'  || '-' ||  get_week_no from get_week_no(to_date(to_char(ls.approved_dt,'dd/mm/yyyy'),'dd/mm/yyyy'))) as weekdays, case when v.third_party='S' then 'MARSALINER' else 'Thrid Party Voyage' end as thirdpartyName ,concat(emp.emp_id,' - ',emp.emp_name) as createdBy, v.vessel_optr as vesselOptr, (select case when count(*) > 0 then 'true' else 'false' end from assignedVoyge where voyage_id = v.voyage_id and status in (?)) as status from voyage v inner join vessel_master vm on vm.vessel_code=v.vessel_id inner join (Select max(approved_dt) approved_dt,voyage_id from loading_summary group by voyage_id) ls on v.voyage_id =ls.voyage_id inner join activity_master a on a.activity_code = v.activity_code inner join employee_master emp on emp.emp_id = v.created_by inner join sector_master s on v.sector_id = s.sector_code where sector_id not in ('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX') and (v.vsl_operation_flag like 'T') and (v.voyage_id not in (select voyage_no from actual_voyage_time)) and ls.approved_dt is not null "
				  + "   and (select get_week_no::int from get_week_no(to_date(to_char(ls.approved_dt,'dd/mm/yyyy'),'dd/mm/yyyy')))>= 33"
				  + " order by weekdays desc";	

		public static final String saveactualVoyageList="insert into assignedVoyge(voyage_id,created_by,created_date,status) values (?,?,now(),?)";

		public static final String getActualVoyage_DashBoard="select vm.vessel_name as vesselName,vm.vessel_code as vesselCode,v.voyage_id as voyageId, sector_id , s.sector_name AS sectorName,"
				+ "v.sch_start_date as actualStartDate,to_date(avt.completion_date,'dd/mm/yyyy') actualEndDate,(select 'WK'  || '-' ||  get_week_no from get_week_no(to_date(avt.completion_date,'dd/mm/yyyy'))) as weekdays"
				+ ",a.activity_name as activityType,case when v.third_party='S' then 'MARSALINER' else 'Thrid Party Voyage' end as thirdpartyName,concat(emp.emp_id,' - ',emp.emp_name) as createdBy, v.vessel_optr as vesselOptr, "
 +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E578')) as status1,"
 +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E488')) as status2,"
 +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E917')) as status3,"
 +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E675')) as status4,"
 +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E484','E898')) as status5, "
 +"  (select case when count(*)=5 then 'REMOVE' else 'SHOW'  end from assignedVoyge where voyage_id = v.voyage_id ) as statusMg "

 +"   from voyage v inner join vessel_master vm on vm.vessel_code=v.vessel_id inner join actual_voyage_time avt on v.voyage_id =avt.voyage_no inner join activity_master a on a.activity_code = v.activity_code inner join employee_master emp on emp.emp_id = v.created_by inner join sector_master s on v.sector_id = s.sector_code where (v.vsl_operation_flag not like 'T') and avt.completion_date is not null  "
 +"   and (select get_week_no::int from get_week_no(to_date(avt.completion_date,'dd/mm/yyyy')) ) >= 33 "
  +"  union  "

  +"  select vm.vessel_name as vesselName,vm.vessel_code as vesselCode,v.voyage_id as voyageId, sector_id, s.sector_name AS sectorName,v.sch_start_date as actualStartDate,to_date(to_char(ls.approved_dt,'dd/mm/yyyy'),'dd/mm/yyyy') actualEndDate,(select 'WK'  || '-' ||  get_week_no from get_week_no(to_date(to_char(ls.approved_dt,'dd/mm/yyyy'),'dd/mm/yyyy'))) as weekdays,"
  + "a.activity_name as activityType, case when v.third_party='S' then 'MARSALINER' else 'Thrid Party Voyage' end as thirdpartyName ,concat(emp.emp_id,' - ',emp.emp_name) as createdBy, v.vessel_optr as vesselOptr, "
 +"  (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E578')) as status1,"
 +"  (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E488')) as status2,"
 +"  (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E917')) as status3,"
 +"  (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E675')) as status4,"
 +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E484','E898')) as status5,"
 +"  (select case when count(*)=5 then 'REMOVE' else 'SHOW'  end from assignedVoyge where voyage_id = v.voyage_id ) as statusMg "

  +"  from voyage v inner join vessel_master vm on vm.vessel_code=v.vessel_id inner join (Select max(approved_dt) approved_dt,voyage_id from loading_summary group by voyage_id) ls on v.voyage_id =ls.voyage_id inner join activity_master a on a.activity_code = v.activity_code inner join employee_master emp on emp.emp_id = v.created_by inner join sector_master s on v.sector_id = s.sector_code where sector_id not in ('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX') and (v.vsl_operation_flag like 'T') and (v.voyage_id not in (select voyage_no from actual_voyage_time)) and ls.approved_dt is not null"
  + "   and (select get_week_no::int from get_week_no(to_date(to_char(ls.approved_dt,'dd/mm/yyyy'),'dd/mm/yyyy')))>= 33"
  + " order by weekdays desc";	
		
	public final static String GET_Vessel_by_voyage= " select vessel_id from voyage where voyage_id =? ";

	public static final String GET_LOADING_LIST = "select distinct voyage_id,pol,port_sequence as polsequence from loading_summary where (modified_dt is null) and approved_dt is not null and approved_dt::date< (now() -INTERVAL'1 day')::date and (voyage_id,pol,port_sequence) not in (select distinct e.voyage_code,ed.port,ed.port_sequence::text from estimates e inner join estimates_dtl ed on ed.estimatecode = e.estimate_code ) and  voyage_id in (select voyage_id from voyage where third_party = 'T') limit 2";

	public final static String CHECK_SHIFT_BOOKING_DONE = "with correctiondtls as ("
			+ " select loading_no  from correction_advise  where  voyage =? "
			+ "),a1 as ( "
			+ " select *  from voyage_port  where voyage_id =?"
			+ "),a3 as ("
			+ " select a1.from_port_id as pol,a1.port_sequence polseq,a2.from_port_id toport,a2.port_sequence podseq from a1 cross join a1 a2 where a1.port_sequence<a2.port_sequence"
			+ "),loaddtls as ("
			+ " select distinct pol as port,port_sequence::int,pod,pod_seq::int   From loading_summary"
			+ " where voyage_id =? and loading_id not in(select loading_no  from correctiondtls )"
			+ "),bookdtlsnotappr as ("
			+ " select distinct brd.pol as port,brd.polseq port_sequence,brd.pod,brd.podseq pod_seq  From booking_request_detail  brd join booking_request_header brh using(book_req_id)"
			+ " where null_or_empty(brd.approved_by) and brh.voyage_no=? "
			+ "),bookdtlsappr as ( "
			+ "select distinct brd.pol as port,brd.polseq port_sequence,brd.pod,brd.podseq pod_seq  From booking_request_detail  brd join booking_request_header brh using(book_req_id) join loading_summary ls on ls.book_dtl_id =brd.book_dtl_id "
			+ "where null_or_empty(brd.approved_by)=false and brh.voyage_no=? and loading_id not in(select loading_no  from correctiondtls) "
			+ "),t1 as ( "
			+ "select * from loaddtls union select * from bookdtlsnotappr union select * from bookdtlsappr "
			+ "),t2 as ( "
			+ "select * from t1 where (port,port_sequence::int,pod,pod_seq) not in (select pol, polseq, toport, podseq from a3) "
			+ ")select case when count(*)>0 then false else true end from t2";

	public static final String VOYAGE_ACTIVITY = "select am.activity_name from voyage v inner join activity_master am on am.activity_code =v.activity_code   where voyage_id = ?";
	
	public static final String GET_Voyage_dtl =  "select from_port_id as fromPort,rotation_no rotationNo,stay_hrs as portStayHour, "
			+ "stay_min as portStayMin, stay_hrs_con as portStayContHour, case when ((select distance from distance_master where from_port = from_port_id and to_port=to_port_id) % speed) = 0 then div((select distance from distance_master where from_port = from_port_id and to_port=to_port_id),speed) else div((select distance from distance_master where from_port = from_port_id and to_port=to_port_id),speed)+1 end as steamingHour, "
			+ "((select distance from distance_master where from_port = from_port_id and to_port=to_port_id) % speed) as steaming_min,steaming_cont_hour as steamingContHour,to_port_id as toPort,to_char(eta,'dd/mm/yyyy hh24:mi') as eta,  berth_hour as berthHour,berth_min as berthMin,speed, "
			+ "port_sequence as portSequence, (select distance from distance_master where from_port = from_port_id and to_port=to_port_id) as distance , stay_hrs + stay_hrs_con as stay  from voyage_port where voyage_id =? and is_next_voyage ='N'";
	
	public static final String GET_ETD_Date = "select to_char(to_timestamp(?,'dd/mm/yyyy hh24:mi')::timestamp + interval ' ?  hr' ,'dd/mm/yyyy hh24:mi')as etd";
	
	public static final String SELECT_PORT_MASTER="select PORT_CODE fromPort from PORT_MASTER where port_status='Y' and PORT_CODE is not null order by PORT_CODE";

	public static final String GET_PORT_LIST = " select sp.PORT_ID,sp.TO_PORT,sp.SL_NO,berth_hour,berth_min,port_stay_hour,port_stay_min, case when distance > 0 then  distance  else (select distance from distance_master where from_port=sp.PORT_ID and to_port=sp.TO_PORT)  end as distance,speed from SECTOR_PORT sp "
			+ "where " + "SECTOR_ID =? " + "ORDER BY SL_NO"; 
	
	public static final String GET_NextVoyage_Count ="select count(*) from voyage_port  where voyage_id=? and is_next_voyage='Y'";
	
	public static String getStartDate = "select   to_char(coalesce(to_timestamp(completion_date,'dd/mm/yyyy hh24:mi') ,  v.sch_start_date ),'dd/mm/yyyy hh24:mi') startdate from voyage v left join actual_voyage_time avt on avt.voyage_no=v.pre_voyage  where v.voyage_id=? ";
	
	public static String getVoyageType = " select v.third_party from voyage v where v.voyage_id=? " ;

	public static String checkDeptExist = " select count(*) from vessel_departure_hdr vdh where vdh.voyage_no =? " ;

	public static String checkDeptVoyageExist = "  with depart as (select count(*) from vessel_departure_hdr vdh inner join voyage_port vp on vp.voyage_id=vdh.voyage_no and vp.port_sequence=vdh.port_sequence::int and vp.from_port_id=vdh.port_id where vp.voyage_id=?), "
			+ "voyaport as (select count(*) from voyage_port vp where vp.voyage_id=? and vp.is_next_voyage='N') "
			+ "select (voyaport.count - depart.count) as count from voyaport,depart " ;

	public static String checkVoyageNextPrtSelected = " select count(*) from voyage_port vp where vp.voyage_id=? and vp.is_next_voyage='Y' " ;
	
}

