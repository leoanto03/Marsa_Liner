package com.feedertech.operations.voyage.actualVoyage;

public class ActualVoyageQueryUtil {

	public static final String GET_ACTUAL_VOYAGE_LIST =
		    "with ori as "
		    + "(select v.voyage_id as voyageId, s.sector_name AS sectorName, ve.vessel_code as vesselCode, ve.vessel_name vesselName, (select avt.status from actual_voyage_time avt where avt.voyage_no = v.voyage_id) as status, created_date "
		    + " from voyage v, sector_master s, vessel_master ve "
		    + " where v.sector_id = s.sector_code and v.vessel_id = ve.vessel_code "
		    + "   and voyage_id in (select voyage_no from vessel_departure_hdr) "
		    + "   and created_date is not NULL "
		    + " order by v.voyage_id), "
		    + "exceptionVoyage as ( "
		    + " select v.voyage_id as voyageId, s.sector_name AS sectorName, ve.vessel_code as vesselCode, ve.vessel_name vesselName, (select avt.status from actual_voyage_time avt where avt.voyage_no = v.voyage_id) as status, created_date "
		    + " from voyage v, sector_master s, vessel_master ve "
		    + " where v.third_party = 'S' "
		    + "   and v.sector_id = s.sector_code and v.vessel_id = ve.vessel_code "
		    + "   and voyage_id not in (select voyageid from ori)), "
		    + "completedDate as (select voyage_no, completion_date as completiondate from ACTUAL_VOYAGE_TIME), "
		    + "f as "
		    + " (select * from ori union select * from exceptionVoyage) "
		    + "select f.*, c.completiondate, "
		    + "  to_char(v.sch_start_date,'dd/mm/yyyy hh24:mi') as actualStartDate, "
		    + "  to_char(v.sch_end_date,'dd/mm/yyyy hh24:mi')   as actualEndDate "
		    + "from f "
		    + "inner join voyage v        on v.voyage_id        = f.voyageId "
		    + "left  join completedDate c on c.voyage_no        = f.voyageid "
		    + "where 1=1";

	public static final String GET_ACTUAL_VOYAGE_LIST_OPTMZ =
		    "with ori as "
		    + "(select v.voyage_id as voyageId, s.sector_name AS sectorName,ve.vessel_code as vesselCode,ve.vessel_name vesselName, (select avt.status from actual_voyage_time avt where avt.voyage_no = v.voyage_id) as status,created_date from voyage v,sector_master s,vessel_master ve where v.sector_id = s.sector_code and v.vessel_id = ve.vessel_code and voyage_id in "
		    + "(select voyage_no from vessel_departure_hdr) and created_date is not NULL order by v.voyage_id ), "
		    + "exceptionVoyage as ( "
		    + "select v.voyage_id as voyageId, s.sector_name AS sectorName,ve.vessel_code as vesselCode,ve.vessel_name vesselName, (select avt.status from actual_voyage_time avt where avt.voyage_no = v.voyage_id) as status,created_date from voyage v,sector_master s,vessel_master ve where v.third_party='S' and v.sector_id = s.sector_code and v.vessel_id = ve.vessel_code and voyage_id not in(select voyageid from ori)) , "
		    + "completedDate as (select voyage_no,completion_date as completiondate from ACTUAL_VOYAGE_TIME), "
		    + "f as "
		    + "(select * from ori union select * from exceptionVoyage) "
		    + "select f.*,c.completiondate, v.third_party as thirdParty, "
		    + "  to_char(v.sch_start_date,'dd/mm/yyyy hh24:mi') as actualStartDate, "
		    + "  to_char(v.sch_end_date,'dd/mm/yyyy hh24:mi')   as actualEndDate "
		    + "from f "
		    + "inner join voyage v        on v.voyage_id        = f.voyageId "
		    + "left  join completedDate c on c.voyage_no        = f.voyageid "
		    + "where 1=1";
	
	
	
	public static final String GET_ACTUAL_START_END_DATE = "select " + "to_char(min(va.vessel_arrived_harbour),'dd/mm/yyyy hh24:mi') actualStartDate,"
			+ "to_char(max(vd.vessel_sailed),'dd/mm/yyyy hh24:mi') actualEndDate " + "from "
			+ "vessel_arrival_hdr va,VESSEL_DEPARTURE_HDR vd,voyage v " + "where " + "v.voyage_id = va.VOYAGE_ID and "
			+ "v.VOYAGE_ID = vd.VOYAGE_NO and " + "va.VOYAGE_ID = vd.VOYAGE_NO and " + "va.PORT_SEQUENCE = vd.PORT_SEQUENCE and "
			+ "va.VOYAGE_ID = ? and " + "va.port_sequence in " + "(select port_sequence from VESSEL_DEPARTURE_HDR where voyage_no=? order by vd.PORT_SEQUENCE)";

	public static final String GET_VOYAGE_LIST = "select v.voyage_id  from  voyage v,sector_master s,vessel_master ve  where  v.sector_id = s.sector_code and  v.vessel_id = ve.vessel_code and   created_date is not NULL and "
			+ " v.voyage_id in  (select voyage_no from vessel_departure_hdr union select voyage_id  from voyage where third_party ='S' ) order by v.voyage_id ";

	public static final String GET_VOYAGE_HDR_LIST = "select " + "v.voyage_id as voyageId, " + "a.activity_name as activityType, "
			+ "ve.flag as flag, " + "ve.vessel_name as vesselName, " + "ve.vessel_code as vesselCode, " + "s.sector_name as sectorName, "
			+ "to_char(min(va.vessel_arrived_harbour),'dd/mm/yyyy hh24:mi') actualStartDate, to_char(max(vd.vessel_sailed),'dd/mm/yyyy hh24:mi') actualEndDate, (select delay_reason from actual_voyage_time where voyage_no = v.voyage_id) as voyageclosingdelayreason , coalesce((select emp_id||'-'||emp_name from employee_master where emp_id in (select created_by from actual_voyage_time where voyage_no = v.voyage_id)),'-') as closedBy,coalesce((select emp_id||'-'||emp_name from employee_master where emp_id = v.modified_by),'-') as lastModifiedBy,to_char(v.modified_dt,'dd/mm/yyyy hh24:mi:ss') lastModifiedDt " + "from "
			+ "voyage v,vessel_master ve,sector_master s,activity_master a," + "vessel_arrival_hdr va, " + "VESSEL_DEPARTURE_HDR vd "
			+ "where v.vessel_id = ve.vessel_code and " + "v.sector_id = s.sector_code " + "and a.activity_code = v.activity_code "
			+ "and v.VOYAGE_ID = vd.VOYAGE_NO " + "and va.VOYAGE_ID = vd.VOYAGE_NO " + "and va.PORT_SEQUENCE = vd.PORT_SEQUENCE "
			+ "and v.voyage_id = ? " + "group by v.voyage_id,a.activity_name,ve.flag,ve.vessel_name,s.sector_name,ve.vessel_code";

	public static final String GET_VOYAGE_HDR_LIST_1 = " select v.voyage_id as voyageId, a.activity_name as activityType, ve.flag as flag, ve.vessel_name as vesselName, "
			+ "ve.vessel_code as vesselCode, s.sector_name as sectorName, to_char(min(eta),'dd/mm/yyyy hh24:mi') actualStartDate, to_char(max(eta),'dd/mm/yyyy hh24:mi') actualEndDate, (select delay_reason from actual_voyage_time where voyage_no = v.voyage_id) as voyageclosingdelayreason, coalesce((select emp_id||'-'||emp_name from employee_master where emp_id in (select created_by from actual_voyage_time where voyage_no = v.voyage_id)),'-') as closedBy,coalesce((select emp_id||'-'||emp_name from employee_master where emp_id = v.modified_by),'-') as lastModifiedBy,to_char(v.modified_dt,'dd/mm/yyyy hh24:mi:ss') lastModifiedDt "
			+ " from voyage v,vessel_master ve,sector_master s,activity_master a,voyage_port va  where v.vessel_id = ve.vessel_code and v.sector_id = s.sector_code and a.activity_code = v.activity_code "
			+ " and va.VOYAGE_ID = v.VOYAGE_ID  and v.voyage_id = ? group by v.voyage_id,a.activity_name,ve.flag,ve.vessel_name,s.sector_name,ve.vessel_code ";
	
	/*public static final String GET_VOYAGE_DTL_PORT = "select " + "PORT_ID as fromPort, " + "NEXT_PORT as toPort, "
			+ "to_char(vessel_sailed,'dd/mm/yyyy hh24:mi') etd, " + "port_sequence as portSequence, "
			+ "(select distance from distance_master where from_port = PORT_ID and to_port=NEXT_PORT) as distance " + "from "
			+ "VESSEL_DEPARTURE_HDR " + "where voyage_no = ? order by abs(cast(port_sequence as integer))";*/
	
	public static final String GET_VOYAGE_DTL_PORT = "select " + "PORT_ID as fromPort, " + "NEXT_PORT as toPort, "
			+ "to_char(vessel_sailed,'dd/mm/yyyy hh24:mi') etd, " + "port_sequence as portSequence, "
			+ "(select distance from distance_master where from_port = PORT_ID and to_port=NEXT_PORT) as distance " + "from "
			+ "VESSEL_DEPARTURE_HDR " + "where voyage_no = ? order by abs(cast(port_sequence as integer))";
	
	public static final String GET_VOYAGE_DTL_PORT_OPS ="select  DISTINCT abs(cast(port_sequence as integer)),PORT_ID as fromPort,  NEXT_PORT as toPort, "
			+ "	to_char(vessel_sailed,'dd/mm/yyyy hh24:mi') etd, "
			+ "	(select distance from distance_master where from_port = PORT_ID and to_port=NEXT_PORT) as distance  from "
			+ "	VESSEL_DEPARTURE_HDR  where voyage_no = ? "
			+ "			  "
			+ "UNION "
			+ "			 "
			+ "	select DISTINCT abs(cast(port_sequence as integer)),from_port_id as fromPort,to_port_id as toPort,null as etd, "
			+ "	null::numeric as distance from voyage_port where voyage_id  = ? and abs(cast(port_sequence as integer)) not in (select  DISTINCT abs(cast(port_sequence as integer))  from "
			+ "	VESSEL_DEPARTURE_HDR  where voyage_no = ?) "
			+ "order by ABS";

	public static final String GET_VOYAGE_DTL_PORT_1 = "select from_port_id as fromPort, to_port_id as toPort, "
			+ "(eta+interval '1h'*stay_hrs+interval '1 minute'*stay_min+interval '1h'*berth_hour+interval '1 minute'*berth_min) etd, port_sequence as portSequence, "
			+ "(select distance from distance_master where from_port = from_port_id and to_port=to_port_id) as distance from voyage_port where null_or_empty(to_port_id)=false  "
			+ "and voyage_id = ? order by abs(cast(port_sequence as integer))";
			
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
	
	public static final String GET_VOYAGE_DTL_LIST = "select vp.from_port_id as fromPort, vp.rotation_no rotationNo, round((abs(COALESCE(date_part('epoch'::text,vd.vessel_sailed- va.Vessel_Arrived_Harbour) / 86400::double precision, 0::double precision)) * 24)::numeric,2) as " + 
			"portStayHour,vp.stay_min as portStayMin, vp.stay_hrs_con as portStayContHour,vp.steaming_hour as steamingHour,vp.steaming_min as steamingMin,vp.steaming_cont_hour as steamingContHour,vp.to_port_id as toPort,  coalesce(extract(hour from vd.bosp_dt-va.Vessel_Arrived_Harbour),'0') as speed, to_char(va.Vessel_Arrived_Harbour,'dd/mm/yyyy hh24:mi') eta,va.port_sequence as portSequence,to_char(va.BERTHED,'dd/mm/yyyy hh24:mi') berth from voyage v,voyage_port vp, VESSEL_ARRIVAL_HDR va,vessel_departure_hdr vd where v.voyage_id = vp.voyage_id and v.voyage_id = va.voyage_id and v.voyage_id=vd.voyage_no and  vp.from_port_id = va.to_port and vp.PORT_SEQUENCE = cast(va.PORT_SEQUENCE as bigint)  and vp.from_port_id = vd.PORT_ID and vp.PORT_SEQUENCE = cast(vd.PORT_SEQUENCE as bigint)  and v.voyage_id =? and va.port_sequence = ?";
	
	public static final String GET_VOYAGE_DTL_LIST_OPS = "select vp.from_port_id as fromPort, vp.rotation_no rotationNo, round((abs(COALESCE(date_part('epoch'::text,vd.vessel_sailed- va.Vessel_Arrived_Harbour) / 86400::double precision, 0::double precision)) * 24)::numeric,2) as " + 
			"portStayHour,vp.stay_min as portStayMin, vp.stay_hrs_con as portStayContHour,vp.steaming_hour as steamingHour,vp.steaming_min as steamingMin,vp.steaming_cont_hour as steamingContHour,vp.to_port_id as toPort,  coalesce(extract(hour from vd.bosp_dt-va.Vessel_Arrived_Harbour),'0') as speed, to_char(va.Vessel_Arrived_Harbour,'dd/mm/yyyy hh24:mi') eta,abs(cast(va.port_sequence as integer)) as portSequence,to_char(va.BERTHED,'dd/mm/yyyy hh24:mi') berth,(select distance from distance_master where from_port = PORT_ID and to_port=NEXT_PORT) as distance  from voyage v,voyage_port vp, VESSEL_ARRIVAL_HDR va,vessel_departure_hdr vd where v.voyage_id = vp.voyage_id and v.voyage_id = va.voyage_id and v.voyage_id=vd.voyage_no and  vp.from_port_id = va.to_port and vp.PORT_SEQUENCE = cast(va.PORT_SEQUENCE as bigint)  and vp.from_port_id = vd.PORT_ID and vp.PORT_SEQUENCE = cast(vd.PORT_SEQUENCE as bigint)  and v.voyage_id =? "
			+ "union "
			+ " "
			+ "	select from_port_id as fromPort, rotation_no rotationNo, null as "
			+ "	portStayHour, null as portStayMin, null as portStayContHour,null as steamingHour,null as steamingMin,null as steamingContHour,to_port_id as toPort,  '0' as speed, null eta, abs(cast(port_sequence as integer)) as portSequence ,null as berth,null as distance from voyage_port where voyage_id =? and  abs(cast(port_sequence as integer)) not in (select  DISTINCT abs(cast(port_sequence as integer))  from "
			+ "	VESSEL_DEPARTURE_HDR  where voyage_no = ?) order by portSequence";

	public static final String GET_VOYAGE_DTL_LIST_1 = "select vp.from_port_id as fromPort, vp.rotation_no rotationNo, stay_hrs as  portStayHour,vp.stay_min as portStayMin, vp.stay_hrs_con as portStayContHour,vp.steaming_hour as steamingHour,vp.steaming_min as steamingMin,vp.steaming_cont_hour as steamingContHour, "
			+ " vp.to_port_id as toPort, speed as speed, eta eta,vp.port_sequence as portSequence,to_char(eta+interval '1h'*berth_hour+interval '1 minute'*berth_min,'dd/mm/yyyy hh24:mi') berth,0 as distance from voyage v,voyage_port vp  where v.voyage_id = vp.voyage_id      and v.voyage_id =? and vp.port_sequence = ?::integer ";
	
	public static final String GET_COMPLETION_DATE = "select " + "COMPLETION_DATE, delay_reason, " + "STATUS " + "from " + "ACTUAL_VOYAGE_TIME "
			+ "where voyage_no =?";

//	public static final String GET_SCH_END_DATE = "select " + "to_char(sch_end_date,'dd/mm/yyyy hh24:mi') sch_end_date " + "from " + "voyage "
//			+ "where voyage_id=?";
	
	public static final String GET_SCH_END_DATE = "select case when (select count(*) from voyage_port where voyage_id = ? and is_next_voyage = 'Y')>0 then "
			+ "(select to_char( min(eta),'dd/mm/yyyy hh24:mi') sch_end_date from voyage_port where voyage_id = ? and is_next_voyage = 'Y') "
			+ "else "
			+ "(select to_char( max(eta),'dd/mm/yyyy hh24:mi') sch_end_date from voyage_port where voyage_id = ?) "
			+ "end";

	public static final String INSERT_ACTUAL_VOYAGE_TIME = "insert " + "into " + "ACTUAL_VOYAGE_TIME " + "(VOYAGE_NO,completion_date,status,created_by,created_on, ref_screen,from_fo,from_fo_rate,from_do,from_to_rate,from_lsmgo,from_lsmgo_rate,from_vlsfo,from_vlsfo_rate, delay_reason) "
			+ "values (?,?,?,?,now(),?,?,?,?,?,?,?,?,?,?)";
	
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

		public static final String Get_actual_check_count ="select count(*) from ACTUAL_VOYAGE_TIME where voyage_no =?";
		
		public static final String Get_actual_check="select COMPLETION_DATE as completionDate,case when not COMPLETION_DATE is not null then 'True' else 'True' end as completionStatus from ACTUAL_VOYAGE_TIME where voyage_no =?";
		
		public static final String Get_arrived_rpt_count ="select count(*) from vessel_arrival_hdr where voyage_id=(select voyage_id from voyage where pre_voyage=?  limit 1 ) and port_sequence::integer=1  limit 1";
		
		public static final String Get_arrived_rpt="select vessel_arrived_harbour as completionDate,case when not vessel_arrived_harbour is not null then 'False' else 'False' end as completionStatus from vessel_arrival_hdr where voyage_id=(select voyage_id from voyage where pre_voyage=?  limit 1 ) and port_sequence::integer=1  limit 1";
		
		public static final String getActualVoyageLists="with wpr as ( select * from vw_wpr_prf_cmpl_dt " + 
				" ), fo as ( select * from (SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party, (case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wpr.port_rotation else wpr.port_rotation end) as port_rotation,wpr.vessel_optr as vesselOptr,v.activity_code,case when wprt.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end completionFlag  FROM wpr  wpr join (select voyage_id,string_agg(pol::text, '- '::text ORDER BY port_sequence) as port_rotation ,sum(teus) as teus,vessel_optr,third_party from vw_wpr_performance_third_party    group by voyage_id,vessel_optr,third_party) wprt on wpr.voyage_no=wprt.voyage_id inner join voyage v on v.voyage_id=voyage_no where wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC' and wpr.sector_id not in('GALEX')  " + 
				"  union   " + 
				"   select * from (SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party,  port_rotation, wpr.vessel_optr as vesselOptr,v.activity_code,case when wpr.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end  as completionFlag  FROM wpr   inner join voyage v on v.voyage_id=voyage_no where ( wpr.third_party='S'  or wpr.vessel_optr in ('YML','EMC')) and wpr.sector_id not in('IG1','CIX' )  )intt  where (completionFlag='C' or  vesseloptr in ('YML','EMC') ) ) aa  where ((sector_id,vesseloptr)not in(select'UAE-UMQ'::text,'TEHEMA'::text) ) and (sector_id in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX') or third_party='S' or(third_party='T' and activity_code='A0002')) and (sector_id not in('IWCS') ) and ( (activity_code!='A0003' or sector_id in( 'CIX') ) or ( activity_code!='A0003' and sector_id in('GALEX')) )  " + 
				"   ),  wpr2 as (  " + 
				"       select * from vw_wpr_prf_POL_cmpl_dt" + 
				"       ),    result as ( " + 
				"                    select temp1.voyage_no,temp1.vessel_optr,temp1.completion_date::date,temp1.year,temp1.week,temp1.vessel_name,temp1.sector_id,temp1.company_code,temp1.location,temp1.third_party, string_agg(temp2.port_rotation,'-'  order by temp2.port_sequence)  as port_rotation,temp1.port_sequence from wpr2 as temp1   left join wpr2 temp2 on temp2.voyage_no=temp1.voyage_no group by temp1.voyage_no,temp1.vessel_optr,temp1.completion_date::date,temp1.year,temp1.week,temp1.vessel_name,temp1.sector_id,temp1.company_code,temp1.location,temp1.third_party,temp1.port_sequence" + 
				"   ),f1 as ( " + 
				"        SELECT * FROM   (  SELECT result.*,   ROW_NUMBER() OVER ( PARTITION BY (voyage_no) ORDER BY voyage_no desc,port_rotation DESC) rn,activity_code   FROM result inner join voyage v on v.voyage_id=voyage_no where null_or_empty(result.week)=false ) tmp  where    ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' and third_party='S') )  and COMPANY_CODE in ('C0001','C0028') and sector_id not in( 'CIX')  and case when sector_id in('GALEX','IG1') then activity_code='A0003' else 1= 1 end  and rn = 1 and ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' and third_party='S') ) and (sector_id not in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX') or   ((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'TEHEMA'::text)) or((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'EMC'::text)) or((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'YML'::text)) or activity_code='A0003' ) and  (sector_id not in('IWCS')) and ( (voyage_no in (select distinct voyage  From bill_of_lading_hdr))  )" + 
				"   ) ,f2 as (" + 
				"       select * from fo  where fo.completion_date is not null and fo.completion_date::date>(now()-interval '360 day')::date" + 
				"   )" + 
				"    select * from (" + 
				"        select vm.vessel_name as vesselName,vm.vessel_code as vesselCode,v.voyage_id as voyageId, f2.sector_id , s.sector_name AS sectorName,v.sch_start_date as actualStartDate, f2.completion_date actualEndDate,a.activity_name as activityType,(select 'WK'  || '-' ||  get_week_no from get_week_no( f2.completion_date )) as weekdays,case when v.third_party='S' then 'MARSALINER' else 'Third Party Voyage' end as thirdpartyName,concat(emp.emp_id,' - ',emp.emp_name) as createdBy, v.vessel_optr as vesselOptr,(select case when count(*) > 0 then 'true' else 'false' end from assignedVoyge where voyage_id = v.voyage_id and status in (?)) as status from f2 inner join  voyage v on  f2.voyage_no=v.voyage_id   inner join vessel_master vm on vm.vessel_code=v.vessel_id  inner join activity_master a on a.activity_code = v.activity_code inner join employee_master emp on emp.emp_id = v.created_by inner join sector_master s on v.sector_id = s.sector_code  " + 
				"    union  " + 
				"   select vm.vessel_name as vesselName,vm.vessel_code as vesselCode,v.voyage_id as voyageId, f1.sector_id, s.sector_name AS sectorName,v.sch_start_date as actualStartDate,to_date(to_char(f1.completion_date,'dd/mm/yyyy'),'dd/mm/yyyy') actualEndDate,a.activity_name as activityType,(select 'WK'  || '-' ||  get_week_no from get_week_no(to_date(to_char(f1.completion_date,'dd/mm/yyyy'),'dd/mm/yyyy'))) as weekdays, case when v.third_party='S' then 'MARSALINER' else 'Third Party Voyage' end as thirdpartyName ,concat(emp.emp_id,' - ',emp.emp_name) as createdBy, v.vessel_optr as vesselOptr, (select case when count(*) > 0 then 'true' else 'false' end from assignedVoyge where voyage_id = v.voyage_id and status in (?)) as status from voyage v inner join vessel_master vm on vm.vessel_code=v.vessel_id inner join (Select max(approved_dt) approved_dt,voyage_id from loading_summary group by voyage_id) ls on v.voyage_id =ls.voyage_id inner join activity_master a on a.activity_code = v.activity_code inner join employee_master emp on emp.emp_id = v.created_by inner join sector_master s on v.sector_id = s.sector_code join f1 on f1.voyage_no=v.voyage_id where  f1.completion_date is not null     and f1.completion_date::date >(now()-interval '360 day')::date and (v.third_party like 'T')  " + 
				"      )v1 order by actualEndDate desc,weekdays desc";	

		
		
		public static final String saveactualVoyageList="insert into assignedVoyge(voyage_id,created_by,created_date,status) values (?,?,now(),?)";

//		public static final String getActualVoyage_DashBoard="select vm.vessel_name as vesselName,vm.vessel_code as vesselCode,v.voyage_id as voyageId, sector_id , s.sector_name AS sectorName,"
//				+ "v.sch_start_date as actualStartDate,to_date(avt.completion_date,'dd/mm/yyyy') actualEndDate,(select 'WK'  || '-' ||  get_week_no from get_week_no(to_date(avt.completion_date,'dd/mm/yyyy'))) as weekdays"
//				+ ",a.activity_name as activityType,case when v.third_party='S' then 'MARSALINER' else 'Third Party Voyage' end as thirdpartyName,concat(emp.emp_id,' - ',emp.emp_name) as createdBy, v.vessel_optr as vesselOptr, "
// +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E785')) as status1,"
// +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E766')) as status2,"
// +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E917')) as status3,"
//// +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E675')) as status4,"
// +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E484','E559')) as status5, "
// +"  (select case when count(*)=4 then 'REMOVE' else 'SHOW'  end from assignedVoyge where voyage_id = v.voyage_id ) as statusMg "
//
// +"   from voyage v inner join vessel_master vm on vm.vessel_code=v.vessel_id inner join actual_voyage_time avt on v.voyage_id =avt.voyage_no inner join activity_master a on a.activity_code = v.activity_code inner join employee_master emp on emp.emp_id = v.created_by inner join sector_master s on v.sector_id = s.sector_code where avt.completion_date is not null  "
// +"   and to_date(avt.completion_date,'dd/mm/yyyy')>to_date('27/01/2020','dd/mm/yyyy') and (v.third_party not like 'T')"
//  +"  union  "
//
//  +"  select vm.vessel_name as vesselName,vm.vessel_code as vesselCode,v.voyage_id as voyageId, sector_id, s.sector_name AS sectorName,v.sch_start_date as actualStartDate,to_date(to_char(ls.approved_dt,'dd/mm/yyyy'),'dd/mm/yyyy') actualEndDate,(select 'WK'  || '-' ||  get_week_no from get_week_no(to_date(to_char(ls.approved_dt,'dd/mm/yyyy'),'dd/mm/yyyy'))) as weekdays,"
//  + "a.activity_name as activityType, case when v.third_party='S' then 'MARSALINER' else 'Third Party Voyage' end as thirdpartyName ,concat(emp.emp_id,' - ',emp.emp_name) as createdBy, v.vessel_optr as vesselOptr, "
// +"  (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E785')) as status1,"
// +"  (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E766')) as status2,"
// +"  (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E917')) as status3,"
//// +"  (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E675')) as status4,"
// +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E484','E559')) as status5,"
// +"  (select case when count(*)=4 then 'REMOVE' else 'SHOW'  end from assignedVoyge where voyage_id = v.voyage_id ) as statusMg "
//
//  +"  from voyage v inner join vessel_master vm on vm.vessel_code=v.vessel_id inner join (Select max(approved_dt) approved_dt,voyage_id from loading_summary group by voyage_id) ls on v.voyage_id =ls.voyage_id inner join activity_master a on a.activity_code = v.activity_code inner join employee_master emp on emp.emp_id = v.created_by inner join sector_master s on v.sector_id = s.sector_code where (v.voyage_id not in (select voyage_no from actual_voyage_time)) and ls.approved_dt is not null"
//  + "   and ls.approved_dt::date >to_date('27/01/2020','dd/mm/yyyy') and (v.third_party like 'T')"
//  + " order by weekdays desc";	
		
//		public static final String getActualVoyage_DashBoardparam="with param as (select (select get_week_no from get_week_no(to_date(avt.completion_date,'dd/mm/yyyy'))) as weekNo,(select get_year_by_date from get_year_by_date(to_date(avt.completion_date,'dd/mm/yyyy')))  as yeardate,vm.vessel_name as vesselName,vm.vessel_code as vesselCode,v.voyage_id as voyageId, sector_id , s.sector_name AS sectorName,"
//				+ "v.sch_start_date as actualStartDate,to_date(avt.completion_date,'dd/mm/yyyy') actualEndDate,(select 'WK'  || '-' ||  get_week_no from get_week_no(to_date(avt.completion_date,'dd/mm/yyyy'))) as weekdays"
//				+ ",a.activity_name as activityType,case when v.third_party='S' then 'MARSALINER' else 'Third Party Voyage' end as thirdpartyName,concat(emp.emp_id,' - ',emp.emp_name) as createdBy, v.vessel_optr as vesselOptr, "
//				+" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E785')) as status1,"
//				 +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E766')) as status2,"
//				 +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E917')) as status3,"
//				// +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E675')) as status4,"
//				 +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E484','E559')) as status5, "
//				 +"  (select case when count(*)=4 then 'REMOVE' else 'SHOW'  end from assignedVoyge where voyage_id = v.voyage_id ) as statusMg "
//
// +"   from voyage v inner join vessel_master vm on vm.vessel_code=v.vessel_id inner join actual_voyage_time avt on v.voyage_id =avt.voyage_no inner join activity_master a on a.activity_code = v.activity_code inner join employee_master emp on emp.emp_id = v.created_by inner join sector_master s on v.sector_id = s.sector_code where avt.completion_date is not null  "
// +"   and to_date(avt.completion_date,'dd/mm/yyyy')>to_date('27/06/2020','dd/mm/yyyy') and (v.third_party not like 'T')"
//  +"  union  "
//
//  +"  select (select get_week_no from get_week_no(to_date(to_char(ls.approved_dt,'dd/mm/yyyy'),'dd/mm/yyyy'))) as weekNo,(select get_year_by_date from get_year_by_date(to_date(to_char(ls.approved_dt,'dd/mm/yyyy'),'dd/mm/yyyy')))  as yeardate,vm.vessel_name as vesselName,vm.vessel_code as vesselCode,v.voyage_id as voyageId, sector_id, s.sector_name AS sectorName,v.sch_start_date as actualStartDate,to_date(to_char(ls.approved_dt,'dd/mm/yyyy'),'dd/mm/yyyy') actualEndDate,(select 'WK'  || '-' ||  get_week_no from get_week_no(to_date(to_char(ls.approved_dt,'dd/mm/yyyy'),'dd/mm/yyyy'))) as weekdays,"
//  + "a.activity_name as activityType, case when v.third_party='S' then 'MARSALINER' else 'Third Party Voyage' end as thirdpartyName ,concat(emp.emp_id,' - ',emp.emp_name) as createdBy, v.vessel_optr as vesselOptr, "
//  +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E785')) as status1,"
//	 +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E766')) as status2,"
//	 +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E917')) as status3,"
//	// +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E675')) as status4,"
//	 +" (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E484','E559')) as status5, "
//	 +"  (select case when count(*)=4 then 'REMOVE' else 'SHOW'  end from assignedVoyge where voyage_id = v.voyage_id ) as statusMg "
//
//  +"  from voyage v inner join vessel_master vm on vm.vessel_code=v.vessel_id inner join (Select max(approved_dt) approved_dt,voyage_id from loading_summary group by voyage_id) ls on v.voyage_id =ls.voyage_id inner join activity_master a on a.activity_code = v.activity_code inner join employee_master emp on emp.emp_id = v.created_by inner join sector_master s on v.sector_id = s.sector_code where (v.voyage_id not in (select voyage_no from actual_voyage_time)) and ls.approved_dt is not null"
//  + "   and ls.approved_dt::date >to_date('27/06/2020','dd/mm/yyyy') and (v.third_party like 'T') " 
//  + " order by weekdays desc ) select * from param";	
		
		
	public static final String getActualVoyage_DashBoardparam = "	with wpr as ( select * from vw_wpr_prf_cmpl_dt ), fo as ( select * from (SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party, (case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wpr.port_rotation else wpr.port_rotation end) as port_rotation,wpr.vessel_optr as vesselOptr,v.activity_code,case when wprt.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end completionFlag  FROM wpr  wpr join (select voyage_id,string_agg(pol::text, '- '::text ORDER BY port_sequence) as port_rotation ,sum(teus) as teus,vessel_optr,third_party from vw_wpr_performance_third_party    group by voyage_id,vessel_optr,third_party) wprt on wpr.voyage_no=wprt.voyage_id inner join voyage v on v.voyage_id=voyage_no where wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC' and wpr.sector_id not in('GALEX') "
			+ "	 union   "
			+ "	  select * from (SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party,  port_rotation, wpr.vessel_optr as vesselOptr,v.activity_code,case when wpr.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end  as completionFlag  FROM wpr   inner join voyage v on v.voyage_id=voyage_no where ( wpr.third_party='S'  or wpr.vessel_optr in ('YML','EMC')) and wpr.sector_id not in('IG1','CIX' )  )intt  where (completionFlag='C' or  vesseloptr in ('YML','EMC') ) ) aa  where ((sector_id,vesseloptr)not in(select'UAE-UMQ'::text,'TEHEMA'::text) ) and (sector_id in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX') or third_party='S' or(third_party='T' and activity_code='A0002')) and (sector_id not in('IWCS') ) and ( (activity_code!='A0003' or sector_id in( 'CIX') ) or ( activity_code!='A0003' and sector_id in('GALEX')) )  ), "
			+ "	   wpr2 as (  select * from vw_wpr_prf_POL_cmpl_dt),   temp1 as (select * from wpr2   ),   temp2 as (select * from wpr2),    result as (  select voyage_no,vessel_optr,completion_date::date,year,week,vessel_name,sector_id,company_code,location,third_party, (select string_agg(port_rotation,'-'  order by port_sequence) from temp2 where voyage_no=temp1.voyage_no ) as port_rotation, port_sequence from temp1   ),f1 as (  SELECT * FROM   (  SELECT result.*,   ROW_NUMBER() OVER ( PARTITION BY (voyage_no) ORDER BY voyage_no desc,port_rotation DESC) rn,activity_code   FROM result inner join voyage v on v.voyage_id=voyage_no where null_or_empty(result.week)=false ) tmp  where    ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' and third_party='S') )  and COMPANY_CODE in ('C0001','C0028') and sector_id not in( 'CIX')  and case when sector_id in('GALEX','IG1') then activity_code='A0003' else 1= 1 end  and rn = 1 and ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' and third_party='S') ) and (sector_id not in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX') or   ((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'TEHEMA'::text)) or((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'EMC'::text)) or((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'YML'::text)) or activity_code='A0003' ) and  (sector_id not in('IWCS')) ),  "
			+ "	   f2 as ("
			+ "	select voyage_no voyageId, completion_date::date actualEndDate, year yeardate, week , vessel_name vesselName,  sector_id sectorName, company_code,location,third_party,port_rotation,vesseloptr,activity_code from fo "
			+ "	   union "
			+ "	   select voyage_no, completion_date::date, year , week, vessel_name,  sector_id sectorName, company_code,location,third_party,port_rotation,vessel_optr,activity_code   from f1), "
			+ "	  f3 as ( select f2.*,('WK'  || '-'||week) as weekdays,a.activity_name as activityType,v.sch_start_date as actualStartDate,case when v.third_party='S' then 'MARSALINER' else 'Third Party Voyage' end as thirdpartyName,concat(emp.emp_id,' - ',emp.emp_name) as createdBy,(select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E785')) as status1, (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E766')) as status2, (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E917')) as status3, (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E831')) as status4, (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge where voyage_id = v.voyage_id and status in ('E484','E559','E898')) as status5,   (select case when count(*)=4 then 'REMOVE' else 'SHOW'  end from assignedVoyge where voyage_id = v.voyage_id ) as statusMg   from f2 inner join voyage v on v.voyage_id=f2.voyageId inner join activity_master a on a.activity_code = f2.activity_code inner join employee_master emp on emp.emp_id = v.created_by inner join sector_master s on v.sector_id = s.sector_code where actualEndDate is not null and actualEndDate::date >to_date('27/03/2020','dd/mm/yyyy'))select * from f3  ";
	
	
	public static final String getActualVoyage_DashBoardparamWpr_FN = "select * from vw_pending_wpr_pending_list(?,?,?)  ";
	
	public static final String getActualVoyage_DashBoardparamWpr_FN_ALL = "select * from vw_pending_wpr_pending_list_all(?,?,?)  ";
	
	public static final String getActualVoyage_DashBoardparamWpr = "with wpr as ( select * from vw_wpr_prf_cmpl_dt ), fo as ( select * from ( "
			+ " "
			+ "SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, "
			+ "	location, wpr.third_party, (case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wpr.port_rotation else wpr.port_rotation end) as "
			+ "	port_rotation,wpr.vessel_optr as vesselOptr,v.activity_code,case when wprt.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no "
			+ "	 =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE "
			+ "	 where "
			+ "	  voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end completionFlag  FROM wpr  wpr join "
			+ "	  (select voyage_id,string_agg(pol::text, '- '::text ORDER BY port_sequence) as port_rotation ,sum(teus) as teus,vessel_optr,third_party from vw_wpr_performance_third_party "
			+ "	    group by voyage_id,vessel_optr,third_party) wprt on wpr.voyage_no=wprt.voyage_id inner join voyage v on v.voyage_id=voyage_no where wprt.third_party='T' "
			+ "	    and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC' and wpr.sector_id != 'GALEX' "
			+ "	 union "
			+ "	  select * from (SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party,  port_rotation, wpr.vessel_optr "
			+ "	   as vesselOptr,v.activity_code,case when wpr.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when "
			+ "	   (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID "
			+ "	   and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end  as completionFlag  FROM wpr   inner join voyage v on v.voyage_id=voyage_no where ( wpr.third_party='S' "
			+ "	     or wpr.vessel_optr in ('YML','EMC')) and wpr.sector_id not in('IG1','CIX' )  )intt  where (completionFlag='C' or  vesseloptr in ('YML','EMC') ) "
			+ " "
			+ "	      ) aa "
			+ "	     where ((sector_id,vesseloptr)not in(select'UAE-UMQ'::text,'TEHEMA'::text) ) and (sector_id in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX') or third_party='S' "
			+ "	      or(third_party='T' and activity_code='A0002')) and (sector_id != 'IWCS' ) and ( (activity_code!='A0003' or sector_id != 'CIX') or ( activity_code!='A0003' "
			+ "	      and sector_id != 'GALEX') )  ), "
			+ "	   wpr2 as (  select * from vw_wpr_prf_POL_cmpl_dt),   temp1 as (select * from wpr2   ),   temp2 as (select * from wpr2), "
			+ " "
			+ "	    result as (  select voyage_no,vessel_optr, "
			+ "	   completion_date::date,year,week,vessel_name,sector_id,company_code,location,third_party, (select string_agg(port_rotation,'-'  order by port_sequence) from temp2 where "
			+ "	    voyage_no=temp1.voyage_no ) as port_rotation, port_sequence from temp1 ), "
			+ " "
			+ "	    f1 as ( "
			+ " "
			+ "	    SELECT * FROM   (  SELECT result.*,   ROW_NUMBER() OVER ( PARTITION BY (voyage_no) "
			+ "	    ORDER BY voyage_no desc,port_rotation DESC) rn,activity_code   FROM result inner join voyage v on v.voyage_id=voyage_no  ) tmp "
			+ "	     where    ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' and third_party='S') )  and COMPANY_CODE in ('C0001','C0028') and sector_id != 'CIX' "
			+ "	      and case when sector_id in('GALEX','IG1') then activity_code='A0003' else 1= 1 end  and rn = 1 and ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' "
			+ "	       and third_party='S') ) and (sector_id not in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX') or   ((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'TEHEMA'::text)) "
			+ "	       or((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'EMC'::text)) or((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'YML'::text)) or activity_code='A0003' ) "
			+ "	        and  (sector_id !='IWCS')   ),   "
			+ "	    f2 as ( "
			+ "	select voyage_no voyageId, completion_date::date actualEndDate, year yeardate, week , vessel_name vesselName,  sector_id sectorName, company_code,location,third_party, "
			+ "	port_rotation,vesseloptr,activity_code from fo  "
			+ "	   union "
			+ "	   select voyage_no, completion_date::date, year , week, vessel_name,  sector_id sectorName, company_code,location,third_party,port_rotation,vessel_optr,activity_code   from f1 "
			+ "	   ), "
			+ "	  f3 as ( select f2.*,('WK'  || '-'||week) as weekdays,a.activity_name as activityType,v.sch_start_date as actualStartDate,case when v.third_party='S' "
			+ "	  then 'MARSALINER' else 'Third Party Voyage' end as thirdpartyName,concat(emp.emp_id,' - ',emp.emp_name) as createdBy,(select case when count(*) > 0 then 'DONE' else 'PENDING' end "
			+ "	  from assignedVoyge where voyage_id = v.voyage_id and status = 'E785') as status1, (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge "
			+ "	  where voyage_id = v.voyage_id and status = 'E766') as status2, (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge "
			+ "	  where voyage_id = v.voyage_id and status ='E917') as status3, (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge "
			+ "	   where voyage_id = v.voyage_id and status ='E831') as status4, (select case when count(*) > 0 then 'DONE' else 'PENDING' end from assignedVoyge "
			+ "	   where voyage_id = v.voyage_id and status in ('E484','E559','E898')) as status5,   (select case when count(*)=4 then 'REMOVE' else 'SHOW'  end "
			+ "	   from assignedVoyge where voyage_id = v.voyage_id ) as statusMg   from f2 inner join voyage v on v.voyage_id=f2.voyageId "
			+ "	   inner join activity_master a on a.activity_code = f2.activity_code inner join employee_master emp on emp.emp_id = v.created_by "
			+ "	   inner join sector_master s on v.sector_id = s.sector_code where actualEndDate is not null and actualEndDate::date >to_date('27/03/2020','dd/mm/yyyy') "
			+ "	   ) "
			+ "	   "
			+ "	  , final1 as (select f3.*,case when pending.voyage is null or pending.voyage='' then 'Pending' else 'Approved' end as pendingWprStatus,pending.pending_wpr_id as pendingId "
			+ "	   from f3 "
			+ "	  left join pending_wpr pending  on  pending.voyage =f3.voyageId "
			+ "	  )select distinct * from final1  where (actualEndDate  between (select W_START_DATE from WEEK_DATE where FIN_YEAR_ID=? and WEEK_NO=? limit 1) "
			+ "	  and (select W_END_DATE from WEEK_DATE where FIN_YEAR_ID=? and WEEK_NO=? limit 1))  ";
	
	
	public static final String VIEW_PENDING_WPR_COMPLETED_LIST = " select * from vw_pending_wpr_completed_list(?::int,?::int,?) " ;
	 
	public final static String GET_Vessel_by_voyage= " select vessel_id from voyage where voyage_id =? ";

	public static final String GET_LOADING_LIST = "select distinct voyage_id,pol,port_sequence as polsequence from loading_summary where (modified_dt is null) and approved_dt is not null and approved_dt::date< (now() -INTERVAL'1 day')::date and (voyage_id,pol,port_sequence) not in (select distinct e.voyage_code,ed.port,ed.port_sequence::text from estimates e inner join estimates_dtl ed on ed.estimatecode = e.estimate_code ) and  voyage_id in (select voyage_id from voyage where third_party = 'T') order by voyage_id,port_sequence,pol";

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

	public static final String COUNT_FOR_VOYAGE = "SELECT count(*) FROM estimates where voyage_code = ?";

	public static final String Planning_list = "select emp_id as id,emp_id ||  ' - ' || emp_name as text from employee_master where dept = 'DP002'";

	public static final String Operation_list = "select emp_id as id, emp_id ||  ' - ' || emp_name as text  from employee_master where dept = 'DP002'";
	
	public static final String Trade_list = "select emp_id as id,emp_id ||  ' - ' || emp_name as text from employee_master where dept = 'DP015'";
	
	public static final String Transhipment_list = "select emp_id as id,emp_id ||  ' - ' || emp_name as text from employee_master where dept = 'DP014'";

	public static final String Commerical_list = "select emp_id as id,emp_id ||  ' - ' || emp_name as text from employee_master where dept = 'DP007'";

	public static final String SAVE_FEEDBACK_VOYAGE = "insert into feedback_closevoyage (booking,booking_rate,planning,planning_rate,operation,operation_rate,trade,trade_rate,transhipment,transhipment_rate,commerical,commerical_rate,agent,agent_rate,voyage,created_by,created_date) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now())";

	public static final String UPDATE_FEEDBACK_VOYAGE = "update ACTUAL_VOYAGE_TIME set status = 'Close' where VOYAGE_NO = ?";

	public static final String DELETE_FEEDBACK_VOYAGE = "delete from feedback_closevoyage where voyage = ?";

	public static final String GET_REVIEW_ACTUAL_VOYAGE = "select feedback_closevoyage_id as feedback_id,booking,booking_rate as bookingratingCode,planning,planning_rate as planningratingCode,operation,operation_rate as operationratingCode,trade,trade_rate as traderatingCode,transhipment,transhipment_rate as transhipmentratingCode,"
+"commerical as bunker,commerical_rate as bunkerratingCode,agent,agent_rate as agentratingCode,voyage as voyage from feedback_closevoyage where voyage = ?";

	public static final String CheckVoyageCount_feedback = " select count(*) cnt  from feedback_closevoyage where voyage=?";
	
	public static final String GET_ACTUAL_VOYAGE="select from_fo as bunkerOffHireFromFo,from_fo_rate as bunkerOffHireFromFoRate,from_do as bunkerOffHireFromDo,from_to_rate as bunkerOffHireFromDoRate,from_lsmgo as bunkerOffHireFromLsmgo,"
+"from_lsmgo_rate as bunkerOffHireFromLsmgoRate,from_vlsfo as bunkerOffHireFromVlsfo,from_vlsfo_rate as bunkerOffHireFromVlsfoRate from actual_voyage_time  where voyage_no=?";

	public static final String Insert_OPS_REMARKS = " INSERT INTO ops_remarks(vessel, voyage, from_port, actual_arrival, actual_berthing,  port_stay_hrs, portstay_min, portstay_cont, actual_departure,    to_port, distance, speed, steaming_hours, steaming_mins, steaming_count_hours,  rotation_no, remarks ,portSequence,created_by, created_date ) VALUES (?, ?, ?, to_timestamp(?,'dd-mm-yyyy  HH24:mi'), to_timestamp(?,'dd-mm-yyyy  HH24:mi'), ?, ?, ?, to_timestamp(?,'dd-mm-yyyy  HH24:mi'), ?, ?, ?, ?, ?, ?, ?, ? ,? ,?,now()) ";

	/*public static final String GET_COUNT_OPS_REMARKS = " select count(*) from ops_remarks  where voyage = ? ";

	public static final String Delete_OPS_REMARKS = "delete from ops_remarks  where voyage = ? ";
	public static final String GET_OPS_REMARKS_COUNT = "select COUNT(*) from ops_remarks  where voyage = ? and from_port = ? ";

	public static final String GET_OPS_REMARKS = "select remarks from ops_remarks  where voyage = ? and from_port = ? and portsequence=?  limit 1";

	//public static final String GET_OPS_REMARKS_1 = "select voyage as voyageId1,to_port as fromPort,actual_arrival as actualArrival,actual_berthing as actualBerthing , actual_departure as actualDeparture ,rotation_no as rotationNo, remarks as remarks from  ops_remarks where 1=1 ";
	
	public static final String GET_OPS_REMARKS_1 ="select distinct vy.vessel_id vName,v.voyage_id as voyageId1,v.port_sequence, v.from_port_id as fromPort,actual_arrival as actualArrival,actual_berthing as actualBerthing , actual_departure as actualDeparture ,ops.rotation_no as rotationNo, ops.remarks as remarks, "
			+ "coalesce(sum(l.total_moves),0) loadMoves,coalesce(sum(ll.total_moves),0) disMoves, (coalesce(sum(l.total_moves),0)+coalesce(sum(ll.total_moves),0)) as ttlMoves,coalesce(ops.port_stay_hrs,0) as portStay,"
			+ "case when (ops.port_stay_hrs=null or ops.port_stay_hrs=0.0) then 0 else coalesce(round(((coalesce(sum(l.total_moves),0)+coalesce(sum(ll.total_moves),0))/ ops.port_stay_hrs)),0) end as berthProd "
			+ "from voyage_port v "
			+ "left join voyage vy on vy.voyage_id = v.voyage_id "
			+ "left join ops_remarks ops on ops.voyage=v.voyage_id and v.from_port_id=ops.from_port and v.to_port_id=ops.to_port "
			+ "left join loading_summary l on l.voyage_id=voyage and l.pol=from_port "
			+ "left join loading_summary ll on ll.voyage_id=voyage and ll.pod=from_port "
			+ "where 1=1 and v.is_next_voyage='N' ";*/
	
	/*public static final String GET_OPS_REMARKS_2 =" select distinct vy.vessel_id vName,v.voyage_id as voyageId1,v.port_sequence::int portSequence , v.from_port_id as fromPort,   to_char(Vessel_Arrived_Harbour,'dd/mm/yyyy hh24:mi:ss') as actualArrival, to_char(BERTHED,'dd/mm/yyyy hh24:mi:ss') as actualBerthing , to_char(vessel_sailed,'dd/mm/yyyy hh24:mi:ss') as actualDeparture   ,to_char(COMMENCED_DISCHARGE,'dd/mm/yyyy HH24:MI:SS') as commencedDischarge, " + 
			" to_char(completed_loading,'dd/mm/yyyy HH24:MI:SS') as completedDischarge, " + 
			" round((abs(COALESCE(date_part('epoch'::text,completed_loading-COMMENCED_DISCHARGE) / 86400::double precision, 0::double precision)) * 24)::numeric,2)::double precision as  " + 
			" totalOPS, ops.rotation_no as rotationNo, ops.remarks as remarks  "+
			" from voyage vy left join voyage_port v on vy.voyage_id = v.voyage_id  "+
			" left join ops_remarks ops on ops.voyage=v.voyage_id and v.from_port_id=ops.from_port and v.to_port_id=ops.to_port and v.port_sequence::int=ops.portsequence::int "+
			" left join VESSEL_ARRIVAL_HDR va on  v.voyage_id = va.voyage_id  and v.from_port_id = va.to_port and v.PORT_SEQUENCE = cast(va.PORT_SEQUENCE as bigint)   " + 
			" left join vessel_departure_hdr vd on  v.voyage_id = vd.voyage_no  and v.from_port_id = vd.PORT_ID and v.PORT_SEQUENCE = cast(vd.PORT_SEQUENCE as bigint)  where 1=1  and v.is_next_voyage='N' ";*/

	public static final String getmoves = " select export_moves,discharge_moves,export_tonnage,discharge_tonnage,export_teus,discharge_teus from vw_loading_moves_tonnage(?) r where   port=?   and   port_sequence::int= ?  "; 

	public static final String CHECK_TDR_COUNT = " with V as (       select vessel_id ,sector_name, created_date,sch_end_date, voyage_id, lead(voyage_id) OVER (partition by vessel_id  ORDER BY created_date ASC ) as next_voy       from voyage inner join sector_master on sector_id=sector_code where created_date>=to_date('01/01/2017','dd/mm/yyyy') and voyage_id=? )   ,OV as (       select voyage_id voyage_no,sector_name, to_char(created_date,'dd/mm/yyyy hh24:mi') as created_date, 'Voyage Open'::text voyage_status,  to_char(sch_end_date,'dd/mm/yyyy hh24:mi')  sch_end_date   from  V       )   ,"
			+ " B as (   select distinct voyage_no,pol,polseq,pod,podseq, 'booking done'::text booking_status from  booking_request_header  inner join booking_request_detail using (book_req_id)  where approved_by is not null and voyage_no in(select voyage_id from voyage where created_date>=to_date('01/01/2017','dd/mm/yyyy')) and voyage_no=?   )   , "
			+ "TDR as (      select distinct voyage_id,pol,port_sequence,pod,pod_seq  from loading_summary where approved_by is not null  and voyage_id=? ),"
			+ "final as (   select sector_name ,voyage_no ,pol,polseq::int as polSeq,pod,podseq,booking_status ,created_date,voyage_status, 'No TDR'::text tdr_status,sch_end_date    	from B left join OV using (voyage_no)    where voyage_status is not null and  (voyage_no,pol,polseq::int,pod,podseq) not in  (select voyage_id,pol,port_sequence::int,pod,pod_seq::int from TDR) "
			+ " ) "
			+ " select count(*) from final where ((voyage_no,pol,polSeq) not in(select except_voyage_no,exp_pol,exp_pol_seq from voyage_close_exception))  and voyage_no= ? ";
	
	public static final String GET_TARIFF_OPS = "select * from vw_ops_remarks_tariff where port=?";
	
	public static final String GET_COUNT_OPS_REMARKS = " select count(*) from ops_remarks  where voyage = ? ";	
	
	public static final String Delete_OPS_REMARKS = "delete from ops_remarks  where voyage = ? ";	
	
	public static final String GET_OPS_REMARKS_COUNT = "select COUNT(*) from ops_remarks  where voyage = ? and from_port = ? and portsequence=?  ";
	
	public static final String GET_OPS_REMARKS = "select remarks from ops_remarks  where voyage = ? and from_port = ? and portsequence=?  limit 1";
	
	public static final String GET_OPS_REMARKS_1 ="select distinct vy.vessel_id vName,v.voyage_id as voyageId1,v.port_sequence, v.from_port_id as fromPort,actual_arrival as actualArrival,actual_berthing as actualBerthing , actual_departure as actualDeparture ,ops.rotation_no as rotationNo, ops.remarks as remarks, "	
		+ "coalesce(sum(l.total_moves),0) loadMoves,coalesce(sum(ll.total_moves),0) disMoves, (coalesce(sum(l.total_moves),0)+coalesce(sum(ll.total_moves),0)) as ttlMoves,coalesce(ops.port_stay_hrs,0) as portStay,"	
		+ "case when (ops.port_stay_hrs=null or ops.port_stay_hrs=0.0) then 0 else coalesce(round(((coalesce(sum(l.total_moves),0)+coalesce(sum(ll.total_moves),0))/ ops.port_stay_hrs)),0) end as berthProd "	
		+ "from voyage_port v "	
		+ "left join voyage vy on vy.voyage_id = v.voyage_id "	
		+ "left join ops_remarks ops on ops.voyage=v.voyage_id and v.from_port_id=ops.from_port and v.to_port_id=ops.to_port "	
		+ "left join loading_summary l on l.voyage_id=voyage and l.pol=from_port "	
		+ "left join loading_summary ll on ll.voyage_id=voyage and ll.pod=from_port "	
		+ "where 1=1 and v.is_next_voyage='N' ";	
public static final String GET_OPS_REMARKS_2 =" select distinct to_char(v.eta,'dd/mm/yyyy hh24:mi:ss') as eta,vy.vessel_id vName,v.voyage_id as voyageId1,v.port_sequence::int portSequence , v.from_port_id as fromPort,   to_char(Vessel_Arrived_Harbour,'dd/mm/yyyy hh24:mi:ss') as actualArrival, to_char(BERTHED,'dd/mm/yyyy hh24:mi:ss') as actualBerthing , to_char(vessel_sailed,'dd/mm/yyyy hh24:mi:ss') as actualDeparture   ,to_char(vd.commenced_discharge,'dd/mm/yyyy hh24:mi:ss') as commencedDischarge,to_char(vd.completed_discharge,'dd/mm/yyyy hh24:mi:ss') as completedDischarge,round((abs(COALESCE(date_part('epoch'::text,vd.completed_discharge- vd.commenced_discharge) / 86400::double precision, 0::double precision)) * 24)::numeric,2)::double precision as " + 	
		" totalOPS, ops.rotation_no as rotationNo, ops.remarks as remarks,date_part('day',(BERTHED - Vessel_Arrived_Harbour))::text as delayDays,date_part('hour',(BERTHED - Vessel_Arrived_Harbour))::text as delayHrs,COALESCE(optrn_hrs,0) optrnHrs, COALESCE(pilot_in,0) pilotIn, "+	
		" COALESCE(pilot_out,0) pilotOut, COALESCE(sea_distance,0) seaDistance,COALESCE(sea_ts_day,0) seaTsDay, "+	
        " COALESCE(sea_speed,0) seaSpeed, COALESCE(sea_ts_speed,0) seaTsSpeed, COALESCE(port_in_days,0) portIndays, COALESCE(bunker_cons_speed,0) bunkerConsSpeed, "+	
        " COALESCE(bunker_cons_per_day_speed,0) bunkerConsPerDaySpeed, "+	
        " COALESCE(bunker_cons_per_day_at_port,0) bunkerConsPerDayatPort,COALESCE(proforma_moves,0) proformaMoves, "+	
        " round(COALESCE(((((COALESCE(sea_speed,0)*COALESCE(bunker_cons_per_day_speed,0))/bunker_cons_speed) * COALESCE(sea_ts_speed,0) ) +(COALESCE(bunker_cons_per_day_at_port,0)*COALESCE(port_in_days,0))),0),2) bunkerLegProfoma "+	
		" from voyage vy left join voyage_port v on vy.voyage_id = v.voyage_id  "+	
		" left join ops_remarks ops on ops.voyage=v.voyage_id and v.from_port_id=ops.from_port and v.to_port_id=ops.to_port and v.port_sequence::int=ops.portsequence::int "+	
		" left join VESSEL_ARRIVAL_HDR va on  v.voyage_id = va.voyage_id  and v.from_port_id = va.to_port and v.PORT_SEQUENCE = cast(va.PORT_SEQUENCE as bigint)   " + 	
		" left join vessel_departure_hdr vd on  v.voyage_id = vd.voyage_no  and v.from_port_id = vd.PORT_ID and v.PORT_SEQUENCE = cast(vd.PORT_SEQUENCE as bigint) left join vw_ops_remarks_tariff ort on ort.port = v.from_port_id  where 1=1  and v.is_next_voyage='N'";

public static final String Actual_Bunker_Cost = "select round(fovls_bunker_consumption_cost::numeric+gols_bunker_consumption_cost::numeric+fo_bunker_consumption_cost::numeric+go_bunker_consumption_cost::numeric,2) as actual_bunker,round(net_port_cost::numeric+COALESCE(misc_cost,0)::numeric,2) as net_port_cost from voyage_details where voyage = ? limit 1";

//public static final String CHECK_ACTUAL_WINDOW_DAY = "  select count(*) from actual_window_ops_remarks where week_day  in (SELECT LTRIM(RTRIM(to_char(timestamp ?,'Day'))) as day) and  port in(select from_port_id from voyage_port  where   voyage_id =? and port_sequence  ='1') ";

public static final String CHECK_ACTUAL_WINDOW_DAY = "  select count(*) from actual_window_ops_remarks where week_day in (select LTRIM(RTRIM(to_char(to_date(?,'dd/mm/yyyy'), 'Day'))) as day) and  port in(select (select regexp_replace(from_port_id, '[^a-zA-Z]', '', 'g') )  from voyage_port  where   voyage_id =? and port_sequence  ='1') ";

public static final String CHECK_ACTUAL_WINDOW_DAY_1 = "  select count(*) from actual_window_ops_remarks where week_day  in (select LTRIM(RTRIM(to_char(to_date(?,'dd/mm/yyyy'), 'Day'))) as day) and  port in(select from_port_id from voyage_port  where from_port_id=(select regexp_replace(?, '[^a-zA-Z]', '', 'g') ) and   voyage_id =? limit 1) ";

public static final String CHECK_ACTUAL_WINDOW_DAY_2 = "  select count(*) from actual_window_ops_remarks where week_day  in (select LTRIM(RTRIM(to_char(to_date(?,'dd/mm/yyyy'), 'Day'))) as day) and  port in(select from_port_id from voyage_port  where from_port_id=(select regexp_replace(?, '[^a-zA-Z]', '', 'g') ) and   voyage_id =? ) ";


/*public static final String CHECK_NEXT_ACTUAL_WINDOW = "with t as(" + 
		"			select extract(dow from  to_date(?,'dd-MM-yyyy')) as daynum, to_char(to_date(?,'dd-MM-yyyy') + interval '7 days','dd-mm-yyyy') nextweek" + 
		"		)" + 
		"		select "
		+ "case when daynum = 1 then 'Sunday' when daynum = 2 then 'Monday' when daynum = 3 then 'Tuesday' when daynum = 4 then 'Wednesday'" + 
		"		when daynum = 5 then 'Thursday' when daynum = 6 then 'Friday' when daynum = 7 then 'Saturday' end as day, "
		+ "nextweek from t ";*/

/*public static final String CHECK_NEXT_ACTUAL_WINDOW = "" +
		"with a as (select  'Today'::text as day," +
		"		(?) as windowday UNION" +
		"	select	 'Monday'::text as day, to_char(? ::date + cast((1 - extract(dow from ? ::date))  " +
		"		+ (case when extract(dow from ? ::date) < 1 then 0 else 7 end) || ' day' as interval),'dd/mm/yyyy') as NextMonday UNION" +
		"		" +
		"	select	 'Tuesday'::text as day, to_char(? ::date  ::date  + cast((2 - extract(dow from ? ::date  ::date ))  " +
		"		+ (case when extract(dow from ? ::date  ::date ) < 2 then 0 else 7 end) || ' day' as interval),'dd/MM/yyyy') as NextTuesday UNION  " +
		"		 " +
		"	select	'Wednesday'::text as day,to_char(? ::date  ::date  + cast((3 - extract(dow from ? ::date  ::date ))  " +
		"		+ (case when extract(dow from ? ::date  ::date ) < 3 then 0 else 7 end) || ' day' as interval),'dd/mm/yyyy') as NextWednesday UNION" +
		"	 " +
		"	select	'Thursday'::text as day,to_char(? ::date  ::date  + cast((4 - extract(dow from ? ::date  ::date ))  " +
		"		+ (case when extract(dow from ? ::date  ::date ) < 4 then 0 else 7 end) || ' day' as interval),'dd/mm/yyyy') as NextThursday UNION " +
		"		   " +
		"	select	'Friday'::text as day,to_char(? ::date  ::date  + cast((5 - extract(dow from ? ::date  ::date ))  " +
		"		+ (case when extract(dow from ? ::date  ::date ) < 5 then 0 else 7 end) || ' day' as interval),'dd/mm/yyyy') as NextFriday UNION  " +
		"		 " +
		"	select	'Saturday'::text as day,to_char(? ::date  ::date  + cast((6 - extract(dow from ? ::date  ::date ))  " +
		"		+ (case when extract(dow from ? ::date  ::date ) < 6 then 0 else 7 end) || ' day' as interval),'dd/mm/yyyy') as NextSaturday UNION " +
		"		   " +
		"	select	'Sunday'::text as day,to_char(? ::date  ::date  + cast((7 - extract(dow from ? ::date  ::date ))  " +
		"		+ (case when extract(dow from ? ::date  ::date ) < 7 then 0 else 7 end) || ' day' as interval),'dd/mm/yyyy') as NextSunday)" +
		"		select to_char(windowday::timestamp,'dd-mm-yyyy 00:00') from a " +
		"	left join actual_window_ops_remarks awo on awo.week_day= a.day" +
		"		where  awo.port=(select regexp_replace(?, '[^a-zA-Z]', '', 'g') ) limit 1";
*/

public static final String CHECK_NEXT_ACTUAL_WINDOW ="with a as (select  'Today'::text as day," + 
		"				(?) as date UNION" + 
		"			select	 'Monday'::text as day, to_char(? ::date + cast((1 - extract(dow from ? ::date))  " + 
		"				+ (case when extract(dow from ? ::date) < 1 then 0 else 7 end) || ' day' as interval),'dd-mm-yyyy') as NextMonday UNION" + 
		"				" + 
		"			select	 'Tuesday'::text as day, to_char(? ::date  ::date  + cast((2 - extract(dow from ? ::date  ::date ))  " + 
		"				+ (case when extract(dow from ? ::date  ::date ) < 2 then 0 else 7 end) || ' day' as interval),'dd-MM-yyyy') as NextTuesday UNION  " + 
		"				 " + 
		"			select	'Wednesday'::text as day,to_char(? ::date  ::date  + cast((3 - extract(dow from ? ::date  ::date ))  " + 
		"				+ (case when extract(dow from ? ::date  ::date ) < 3 then 0 else 7 end) || ' day' as interval),'dd-mm-yyyy') as NextWednesday UNION" + 
		"			 " + 
		"			select	'Thursday'::text as day,to_char(? ::date  ::date  + cast((4 - extract(dow from ? ::date  ::date ))  " + 
		"				+ (case when extract(dow from ? ::date  ::date ) < 4 then 0 else 7 end) || ' day' as interval),'dd-mm-yyyy') as NextThursday UNION " + 
		"				   " + 
		"			select	'Friday'::text as day,to_char(? ::date  ::date  + cast((5 - extract(dow from ? ::date  ::date ))  " + 
		"				+ (case when extract(dow from ? ::date  ::date ) < 5 then 0 else 7 end) || ' day' as interval),'dd-mm-yyyy') as NextFriday UNION  " + 
		"				 " + 
		"			select	'Saturday'::text as day,to_char(? ::date  ::date  + cast((6 - extract(dow from ? ::date  ::date ))  " + 
		"				+ (case when extract(dow from ? ::date  ::date ) < 6 then 0 else 7 end) || ' day' as interval),'dd-mm-yyyy') as NextSaturday UNION " + 
		"				   " + 
		"			select	'Sunday'::text as day,to_char(? ::date  ::date  + cast((7 - extract(dow from ? ::date  ::date ))  " + 
		"				+ (case when extract(dow from ? ::date  ::date ) < 7 then 0 else 7 end) || ' day' as interval),'dd-mm-yyyy') as NextSunday)" + 
		"				select to_char(date::timestamp,'dd-mm-yyyy 00:00') from a " + 
		"			left join actual_window_ops_remarks awo on awo.week_day= a.day" + 
		"				where  awo.port=(select regexp_replace(?, '[^a-zA-Z]', '', 'g') ) limit 1 ";

public static final String CHECK_NEXT_ACTUAL_WINDOW_PORT = "select count(*) from actual_window_ops_remarks where port=(select regexp_replace(?, '[^a-zA-Z]', '', 'g') ) limit 1";

public static final String GET_ACTUAL_WINDOW_CCG_SERVICE ="  select sector as service,slno as polSequence,port as pol,arrivaldate as arrivalDate, etbdt as etbdt from vw_ops_actual_window_ccg_service(?::character varying,to_timestamp(?,'dd/mm/yyyy hh24:mi')::timestamp without time zone) ";

public static final String GET_ACTUAL_WINDOW_IWCS_SERVICE ="  select sector as service,slno as polSequence,port as pol,arrivaldate as arrivalDate, etbdt as etbdt from vw_ops_actual_window_iwcs_service(?::character varying,to_timestamp(?,'dd/mm/yyyy hh24:mi')::timestamp without time zone) ";

public static final String getportswithSeq = "select voyage_id voyage, from_port_id portid,port_sequence pseq from voyage_port where voyage_id = ? and is_next_voyage in ('N') and from_port_id not in ('JEA ANCH')";

public static final String getLoadCount = " select count(*) as polcount from loading_summary where voyage_id = ? and pol = ? and port_sequence = ? ";

public static final String getlastportSeq = " with a as ( "
		+ " select max(port_sequence) seq from voyage_port where voyage_id = ? and is_next_voyage = 'N' "
		+ " ), b as ( "
		+ " select max(port_sequence) seq from voyage_port where voyage_id = ? "
		+ ") "
		+ " select case when a.seq = b.seq then  b.seq else 0 end as lastport from a,b ";

public static final String getNextVoyAvlFlag = "select coalesce(next_voyage_avl,'Y') from voyage where voyage_id = ?";

public static final String getpendingcount = "select count(*) from pending_wpr where voyage = ?";

public static final String getpendingid = "select pending_wpr_id from pending_wpr where voyage = ?";

public static final String saveRemarks = "Insert into pending_wpr_remarks(year,week,voyage_id,remarks,rem_date) values(?::int,?::int,?,?,now())";

public static final String deleteVoyagependingWPRSlot = "delete from pending_wpr_slot_tues where pending_wpr_id = ?";

public static final String deleteVoyagependingWPRRevCost = "delete from pending_wpr_rev_cost where pending_wpr_id = ?";

public static final String deleteVoyagependingWPR = "delete from pending_wpr where pending_wpr_id = ?";

public static final String get_wpr_approved_voyage_list = "select pending_wpr_id wprid,week,year,voyage voyageId,activity activityType,null_or_empty(locked_dt::varchar) as lock,null_or_empty(unlocked_dt::varchar) unlock from pending_wpr order by week desc,year desc";

public static final String updateLock = "update pending_wpr set locked_by = ?,locked_dt = now(),unlocked_by = null,unlocked_dt = null where pending_wpr_id = ?";

public static final String updateUnLock = "update pending_wpr set unlocked_by = ?,unlocked_dt = now(),locked_by = null,locked_dt = null where pending_wpr_id = ?";

	/*
	 * Booking / Loading / BL / freight invoice progress for the Actual Voyage list.
	 *
	 * Counting unit is the BOOKING LINE (book_dtl_id), not containers.
	 * Ports flagged as next-voyage are excluded, matching
	 * LoadingSummaryQueryUtil (IS_NEXT_VOYAGE is null or != 'Y').
	 * Loadings on flag 0/1 are first leg and carry a BL; flag 2 and above are
	 * later legs where no BL is raised, so they drop out of the BL denominator
	 * and are reported on loading approval instead.
	 *
	 * Freight invoice counts the first-leg loadings Marsa bills: slot BA1000,
	 * not DF / Not to be Invoiced / SWAP in billing terms or special terms, and a
	 * BL not closed as Not to be Invoiced on Revenue Completion. A loading is
	 * invoiced once its BL is on a freight invoice, directly or in OTHER_BL.
	 *
	 * Status codes: C = completed, A = partial, P = pending, NA = not applicable.
	 */
	private static final String VOYAGE_PROGRESS_BASE =
			  " WITH ports AS ( "
			+ "   SELECT vp.voyage_id, vp.port_sequence AS pseq, vp.from_port_id AS port "
			+ "   FROM   voyage_port vp "
			+ "   WHERE  vp.voyage_id IN (:voyageIds) "
			+ "     AND  (vp.is_next_voyage IS NULL OR vp.is_next_voyage <> 'Y') "
			+ " ), "
			+ " bk AS ( "
			+ "   SELECT h.voyage_no AS voyage_id, d.pol AS port, d.polseq AS pseq, d.book_dtl_id "
			+ "   FROM   booking_request_header h "
			+ "   JOIN   booking_request_detail d ON d.book_req_id = h.book_req_id "
			+ "   WHERE  h.voyage_no IN (:voyageIds) "
			+ " ), "
			+ " ld AS ( "
			+ "   SELECT l.book_dtl_id, l.loading_id, b.bl_no, "
			+ "          CASE WHEN COALESCE(TRIM(l.flag),'0') IN ('0','1') THEN 1 ELSE 0 END AS first_leg, "
			+ "          CASE WHEN l.approved_by IS NOT NULL THEN 1 ELSE 0 END AS appr, "
			+ "          CASE WHEN l.slot_code = 'BA1000' "
			+ "                AND UPPER(TRIM(COALESCE(l.billing_terms,''))) NOT IN ('DF','NOT TO BE INVOICED','SWAP') "
			+ "                AND UPPER(TRIM(COALESCE(l.special,''))) NOT IN ('DF','NOT TO BE INVOICED','SWAP') "
			+ "               THEN 1 ELSE 0 END AS billable "
			+ "   FROM   loading_summary l "
			+ "   LEFT   JOIN bill_of_lading_hdr b ON b.loading_no = l.loading_id "
			+ "   WHERE  l.voyage_id IN (:voyageIds) "
			+ " ), "
			+ " inv AS ( "
			+ "   SELECT DISTINCT TRIM(x.bl) AS bl_no "
			+ "   FROM   singleinvoice_bl_dtl d "
			+ "   CROSS  JOIN LATERAL unnest(array_append(string_to_array(d.other_bl, ','), d.bl_no::text)) AS x(bl) "
			+ "   WHERE  d.voyage IN (:voyageIds) "
			+ " ), "
			+ " ntbi AS ( "
			+ "   SELECT DISTINCT r.bl_no "
			+ "   FROM   revenue_completion_close r "
			+ "   WHERE  r.revenve_close LIKE 'Not to be Invoiced%' "
			+ "     AND  r.bl_no IN (SELECT ld.bl_no FROM ld WHERE ld.bl_no IS NOT NULL) "
			+ " ), "
			+ " estch AS ( "
			+ "   SELECT e.voyage_code, "
			+ "          bool_or(ROUND(COALESCE(d.approved_amount,0)::numeric,2) > 0 AND d.journal_no IS NOT NULL) AS posted "
			+ "   FROM   estimates e "
			+ "   JOIN   estimates_dtl d ON d.estimatecode = e.estimate_code "
			+ "   WHERE  e.voyage_code IN (:voyageIds) "
			+ "     AND  d.costtype = 'Charter Hire Cost' "
			+ "   GROUP  BY e.voyage_code "
			+ " ), "
			+ " estport AS ( "
			+ "   SELECT e.voyage_code AS voyage_id, d.port_sequence AS pseq, d.port, "
			+ "          count(*) AS est_lines, "
			+ "          count(*) FILTER (WHERE d.is_approved = 'Y' "
			+ "                              OR (d.costtype = 'Port Wise Charter Hire Cost' AND COALESCE(c.posted,false))) AS est_posted "
			+ "   FROM   estimates e "
			+ "   JOIN   estimates_dtl d ON d.estimatecode = e.estimate_code "
			+ "   LEFT   JOIN estch c ON c.voyage_code = e.voyage_code "
			+ "   WHERE  e.voyage_code IN (:voyageIds) "
			+ "     AND  d.port_sequence > 0 "
			+ "     AND  d.charges > 0 "
			+ "     AND  d.costtype IN ('Port Wise Bunker LSMGO','Port Wise Bunker VLSFO','Port Wise Charter Hire Cost') "
			+ "   GROUP  BY e.voyage_code, d.port_sequence, d.port "
			+ " ), "
			+ " portstat AS ( "
			+ "   SELECT p.voyage_id, p.pseq, p.port, "
			+ "          count(bk.book_dtl_id)                                     AS booked, "
			+ "          count(ld.loading_id)                                      AS loaded, "
			+ "          count(*) FILTER (WHERE ld.first_leg = 1)                  AS bl_expected, "
			+ "          count(ld.bl_no)                                           AS bl_created, "
			+ "          count(*) FILTER (WHERE ld.first_leg = 0)                  AS later_leg, "
			+ "          count(*) FILTER (WHERE ld.first_leg = 0 AND ld.appr = 1)  AS later_leg_appr, "
			+ "          count(*) FILTER (WHERE ld.first_leg = 1 AND ld.billable = 1 AND nt.bl_no IS NULL) AS inv_expected, "
			+ "          count(*) FILTER (WHERE ld.first_leg = 1 AND ld.billable = 1 AND nt.bl_no IS NULL "
			+ "                             AND iv.bl_no IS NOT NULL)                AS inv_done, "
			+ "          COALESCE(max(ep.est_lines),0)                             AS est_lines, "
			+ "          COALESCE(max(ep.est_posted),0)                            AS est_posted "
			+ "   FROM   ports p "
			+ "   LEFT   JOIN bk ON bk.voyage_id = p.voyage_id AND bk.port = p.port AND bk.pseq = p.pseq "
			+ "   LEFT   JOIN ld ON ld.book_dtl_id = bk.book_dtl_id "
			+ "   LEFT   JOIN inv iv  ON iv.bl_no = ld.bl_no "
			+ "   LEFT   JOIN ntbi nt ON nt.bl_no = ld.bl_no "
			+ "   LEFT   JOIN estport ep ON ep.voyage_id = p.voyage_id AND ep.pseq = p.pseq AND ep.port = p.port "
			+ "   GROUP  BY p.voyage_id, p.pseq, p.port "
			+ " ) ";

	/** One row per port call of a single voyage — feeds the info-icon popup. */
	public static final String GET_VOYAGE_PORT_PROGRESS = VOYAGE_PROGRESS_BASE
			+ " SELECT voyage_id      AS voyageId, "
			+ "        pseq           AS portSequence, "
			+ "        port           AS portCode, "
			+ "        booked         AS bookedCount, "
			+ "        loaded         AS loadedCount, "
			+ "        bl_expected    AS blExpectedCount, "
			+ "        bl_created     AS blCreatedCount, "
			+ "        later_leg      AS laterLegCount, "
			+ "        later_leg_appr AS laterLegApprovedCount, "
			+ "        inv_expected   AS invExpectedCount, "
			+ "        inv_done       AS invDoneCount, "
			+ "        est_lines      AS estLinesCount, "
			+ "        est_posted     AS estPostedCount, "
			+ "        CASE WHEN est_lines = 0             THEN 'NA' "
			+ "             WHEN est_posted = 0            THEN 'P' "
			+ "             WHEN est_posted < est_lines    THEN 'A' "
			+ "             ELSE 'C' END                                          AS estimateStatus, "
			+ "        CASE WHEN booked = 0 THEN 'P' ELSE 'C' END                AS bookingStatus, "
			+ "        CASE WHEN booked = 0 OR loaded = 0 THEN 'P' "
			+ "             WHEN loaded < booked          THEN 'A' "
			+ "             ELSE 'C' END                                          AS loadingStatus, "
			+ "        CASE WHEN booked = 0 OR loaded = 0     THEN 'P' "
			+ "             WHEN bl_expected = 0              THEN 'NA' "
			+ "             WHEN bl_created = 0               THEN 'P' "
			+ "             WHEN bl_created < bl_expected     THEN 'A' "
			+ "             ELSE 'C' END                                          AS blStatus, "
			+ "        CASE WHEN booked = 0 OR loaded = 0     THEN 'P' "
			+ "             WHEN inv_expected = 0             THEN 'NA' "
			+ "             WHEN inv_done = 0                 THEN 'P' "
			+ "             WHEN inv_done < inv_expected      THEN 'A' "
			+ "             ELSE 'C' END                                          AS invoiceStatus "
			+ " FROM   portstat "
			+ " ORDER  BY voyage_id, pseq ";

	/**
	 * One row per voyage — drives the Ops. / Fin. Status columns and the colour of the info icon.
	 * Ops: P = nothing booked, A = some booking lines not loaded or without BL, C = all loaded with BL.
	 * Fin: C = every billable loading invoiced and the estimate fully posted, P = nothing invoiced and
	 * nothing of the estimate posted, A = anything in between. A voyage with nothing to bill counts as
	 * fully invoiced.
	 *
	 * The estimate is judged on its posted lines, not on estimates.status: that A/PA flag is only set
	 * when someone approves, is never refreshed by later port postings, and its rule
	 * (get_ch_approved_or_pendingapproved) also waits on ports with zero or negative bunker, which never
	 * get a line. Counted lines: the port-wise bunker and charter lines with an amount (charter counts as
	 * posted when it went through voyage-wise) plus the voyage-level insurance lines with an amount.
	 * Estimate status: N = no estimate, P = nothing posted, A = part posted, C = all posted. An estimate
	 * with no countable lines (older voyages costed voyage-wise) falls back to its A flag.
	 * The icon follows Ops: R = pending, A = partial, G = completed.
	 */
	public static final String GET_VOYAGE_PROGRESS_ROLLUP = VOYAGE_PROGRESS_BASE
			+ " , estvoy AS ( "
			+ "   SELECT e.voyage_code, "
			+ "          count(*) AS lines, "
			+ "          count(*) FILTER (WHERE d.journal_no IS NOT NULL) AS posted "
			+ "   FROM   estimates e "
			+ "   JOIN   estimates_dtl d ON d.estimatecode = e.estimate_code "
			+ "   WHERE  e.voyage_code IN (:voyageIds) "
			+ "     AND  d.charges > 0 "
			+ "     AND  d.costtype IN ('Charterers Liability Cover','AWRP','EWRI','KR','LOH','ARMED GUARDS','CREW BONUS') "
			+ "   GROUP  BY e.voyage_code "
			+ " ) "
			+ " , voy AS ( "
			+ "   SELECT voyage_id, "
			+ "          count(*) AS port_count, "
			+ "          count(*) FILTER (WHERE booked = 0 OR loaded = 0 "
			+ "                              OR (bl_expected > 0 AND bl_created = 0)) AS pending_ports, "
			+ "          count(*) FILTER (WHERE booked > 0 AND loaded > 0 "
			+ "                              AND (loaded < booked "
			+ "                               OR (bl_expected > 0 AND bl_created < bl_expected))) AS partial_ports, "
			+ "          sum(booked) AS booked, sum(loaded) AS loaded, "
			+ "          sum(bl_expected) AS bl_expected, sum(bl_created) AS bl_created, "
			+ "          sum(inv_expected) AS inv_expected, sum(inv_done) AS inv_done, "
			+ "          sum(est_lines) AS est_port_lines, sum(est_posted) AS est_port_posted "
			+ "   FROM   portstat "
			+ "   GROUP  BY voyage_id "
			+ " ), "
			+ " est AS ( "
			+ "   SELECT voy.*, "
			+ "          COALESCE(ev.lines,0)  AS est_voy_lines, "
			+ "          COALESCE(ev.posted,0) AS est_voy_posted, "
			+ "          voy.est_port_lines  + COALESCE(ev.lines,0)  AS est_lines, "
			+ "          voy.est_port_posted + COALESCE(ev.posted,0) AS est_posted, "
			+ "          CASE WHEN e.estimate_code IS NULL THEN 'N' "
			+ "               WHEN voy.est_port_lines + COALESCE(ev.lines,0) = 0 "
			+ "                    THEN CASE WHEN e.status = 'A' THEN 'C' ELSE 'P' END "
			+ "               WHEN voy.est_port_posted + COALESCE(ev.posted,0) = 0 THEN 'P' "
			+ "               WHEN voy.est_port_posted + COALESCE(ev.posted,0) "
			+ "                    < voy.est_port_lines + COALESCE(ev.lines,0) THEN 'A' "
			+ "               ELSE 'C' END AS estimate_status "
			+ "   FROM   voy "
			+ "   LEFT   JOIN estimates e ON e.voyage_code = voy.voyage_id "
			+ "   LEFT   JOIN estvoy ev   ON ev.voyage_code = voy.voyage_id "
			+ " ), "
			+ " st AS ( "
			+ "   SELECT est.*, "
			+ "          CASE WHEN est.booked = 0 THEN 'P' "
			+ "               WHEN est.loaded < est.booked OR est.bl_created < est.bl_expected THEN 'A' "
			+ "               ELSE 'C' END AS ops_status, "
			+ "          CASE WHEN est.inv_done >= est.inv_expected AND est.estimate_status = 'C' THEN 'C' "
			+ "               WHEN est.inv_done = 0 AND est.estimate_status IN ('N','P') THEN 'P' "
			+ "               ELSE 'A' END AS fin_status "
			+ "   FROM   est "
			+ " ) "
			+ " SELECT voyage_id        AS voyageId, "
			+ "        port_count       AS portCount, "
			+ "        pending_ports    AS pendingPorts, "
			+ "        partial_ports    AS partialPorts, "
			+ "        booked           AS bookedTotal, "
			+ "        loaded           AS loadedTotal, "
			+ "        bl_expected      AS blExpectedTotal, "
			+ "        bl_created       AS blCreatedTotal, "
			+ "        inv_expected     AS invExpectedTotal, "
			+ "        inv_done         AS invDoneTotal, "
			+ "        estimate_status  AS estimateStatus, "
			+ "        est_lines        AS estLinesTotal, "
			+ "        est_posted       AS estPostedTotal, "
			+ "        est_voy_lines    AS estVoyLines, "
			+ "        est_voy_posted   AS estVoyPosted, "
			+ "        ops_status       AS opsStatus, "
			+ "        fin_status       AS finStatus, "
			+ "        CASE ops_status WHEN 'P' THEN 'R' WHEN 'A' THEN 'A' ELSE 'G' END AS overallStatus "
			+ " FROM   st ";

}

