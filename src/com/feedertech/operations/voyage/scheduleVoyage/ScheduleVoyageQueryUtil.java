package com.feedertech.operations.voyage.scheduleVoyage;

public class ScheduleVoyageQueryUtil {
	
	
   public static final String mappingSql = "SELECT DISTINCT vessel_code FROM vessel_service_master WHERE sector_code IN (:serviceList) and vessel_code IN (:vesselList) ";

	public static final String SELECT_SCHEDULE_VOYAGE_LIST = "	select * from (select vs.vessel_schedule_id vesselScheduleId, vs.vessel_code vesselCode, \r\n" + 
			"			v.vessel_name vesselName, v.flag AS vesselType,vs.service_code serviceCode,  vsl.vsl_voyage_schedule_id vesselVoyageScheduleId,\r\n" + 
			"			vsl.voyage_id voyageId,  case  when vsl.published_by is not null then 'Published' \r\n" + 
			"			when vsl.approved_by is not null then 'Approved'  else  'Pending' end as voyageStatus , vs.ves_sch_rmks remark, \r\n" + 
			"			case  when vsl.published_dt is not null then to_char(vsl.published_dt,'dd/mm/yyyy hh24:mi')  \r\n" + 
			"			when vsl.approved_dt is not null then to_char(vsl.approved_dt,'dd/mm/yyyy hh24:mi') \r\n" + 
			"			else  null end as dateOfStatus, \r\n" + 
			"		    (SELECT to_char(MIN(eta),'dd/mm/yyyy hh24:mi') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id=vsl.vsl_voyage_schedule_id) schstartdate, \r\n" + 
			"		    (SELECT to_char(MAX(eta),'dd/mm/yyyy hh24:mi') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id=vsl.vsl_voyage_schedule_id) schenddate  \r\n" + 
			"			from vessel_schedule vs inner join \r\n" + 
			"			vsl_voyage_schedule vsl on vs.vessel_schedule_id=vsl.vessel_schedule_id \r\n" + 
			"			inner join vessel_master v on v.vessel_code=vs.vessel_code  inner join sector_master sm on sm.SECTOR_CODE = vs.SERVICE_CODE \r\n" + 
			"			inner join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = sm.sec_company_code\r\n" + 
			"			 and ur.form_code = ? and ur.user_id = ? ) temp order by to_date(schstartdate,'dd/mm/yyyy hh24:mi') desc\r\n" + 
			"			";
	
	
	public static final String SELECT_SCHEDULE_VOYAGE_LIST_search = "			\r\n" + 
			"			select * from (select vs.vessel_schedule_id vesselScheduleId, vs.vessel_code vesselCode, \r\n" + 
			"			v.vessel_name vesselName, v.flag AS vesselType,vs.service_code serviceCode,  vsl.vsl_voyage_schedule_id vesselVoyageScheduleId,\r\n" + 
			"			vsl.voyage_id voyageId,  case  when vsl.published_by is not null then 'Published' \r\n" + 
			"			when vsl.approved_by is not null then 'Approved'  else  'Pending' end as voyageStatus , vs.ves_sch_rmks remark, \r\n" + 
			"			case  when vsl.published_dt is not null then to_char(vsl.published_dt,'dd/mm/yyyy hh24:mi')  \r\n" + 
			"			when vsl.approved_dt is not null then to_char(vsl.approved_dt,'dd/mm/yyyy hh24:mi') \r\n" + 
			"			else  null end as dateOfStatus, \r\n" + 
			"		    (SELECT to_char(MIN(eta),'dd/mm/yyyy hh24:mi') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id=vsl.vsl_voyage_schedule_id) schstartdate, \r\n" + 
			"		    (SELECT to_char(MAX(eta),'dd/mm/yyyy hh24:mi') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id=vsl.vsl_voyage_schedule_id) schenddate  \r\n" + 
			"			from vessel_schedule vs inner join \r\n" + 
			"			vsl_voyage_schedule vsl on vs.vessel_schedule_id=vsl.vessel_schedule_id \r\n" + 
			"			inner join vessel_master v on v.vessel_code=vs.vessel_code  inner join sector_master sm on sm.SECTOR_CODE = vs.SERVICE_CODE \r\n" + 
			"			inner join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = sm.sec_company_code\r\n" + 
			"			 and ur.user_id = :userId\r\n" + 
			"  "+
			"			 WHERE  v.vessel_code IN (:vesselList) \r\n" + 
			"			      AND vs.service_code IN (:serviceList) \r\n" + 
			"			) temp order by to_date(schstartdate,'dd/mm/yyyy hh24:mi') desc\r\n" + 
			"			";
	
	

	public static final String SELECT_SCHEDULE_VOYAGE_LIST_SINGAPORE = "select * from (select vs.vessel_schedule_id vesselScheduleId,vs.vessel_code vesselCode, v.vessel_name vesselName,vs.service_code serviceCode, vsl.vsl_voyage_schedule_id vesselVoyageScheduleId,vsl.voyage_id voyageId, case when vsl.published_by is not null then 'Published' when vsl.approved_by is not null then 'Approved' else 'Pending' end as voyageStatus ,vs.ves_sch_rmks remark, case when vsl.published_dt is not null then to_char(vsl.published_dt,'dd/mm/yyyy hh24:mi') when vsl.approved_dt is not null then to_char(vsl.approved_dt,'dd/mm/yyyy hh24:mi') else null end as dateOfStatus, (SELECT to_char(MIN(eta),'dd/mm/yyyy hh24:mi') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id=vsl.vsl_voyage_schedule_id) schstartdate, (SELECT to_char(MAX(eta),'dd/mm/yyyy hh24:mi') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id=vsl.vsl_voyage_schedule_id) schenddate from vessel_schedule vs inner join vsl_voyage_schedule vsl on vs.vessel_schedule_id=vsl.vessel_schedule_id inner join vessel_master v on v.vessel_code=vs.vessel_code inner join voyage voy on v.vessel_code=voy.vessel_id and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA')))"
			+ " inner join sector_master sm on sm.SECTOR_CODE = vs.SERVICE_CODE inner join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = sm.sec_company_code inner join employee_master emp on emp.emp_id = ur.user_id  and ur.form_code =? and ur.user_id = ? and voy.company_wise=emp.company_code and v.vessel_code=voy.vessel_id ) temp order by to_date(schstartdate,'dd/mm/yyyy hh24:mi') desc";
	
	public static final String SELECT_SCHEDULE_VOYAGE_LIST_MALAYSIA = "select * from (select vs.vessel_schedule_id vesselScheduleId,vs.vessel_code vesselCode, v.vessel_name vesselName,vs.service_code serviceCode, vsl.vsl_voyage_schedule_id vesselVoyageScheduleId,vsl.voyage_id voyageId, case when vsl.published_by is not null then 'Published' when vsl.approved_by is not null then 'Approved' else 'Pending' end as voyageStatus ,vs.ves_sch_rmks remark, case when vsl.published_dt is not null then to_char(vsl.published_dt,'dd/mm/yyyy hh24:mi') when vsl.approved_dt is not null then to_char(vsl.approved_dt,'dd/mm/yyyy hh24:mi') else null end as dateOfStatus, (SELECT to_char(MIN(eta),'dd/mm/yyyy hh24:mi') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id=vsl.vsl_voyage_schedule_id) schstartdate, (SELECT to_char(MAX(eta),'dd/mm/yyyy hh24:mi') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id=vsl.vsl_voyage_schedule_id) schenddate from vessel_schedule vs inner join vsl_voyage_schedule vsl on vs.vessel_schedule_id=vsl.vessel_schedule_id inner join vessel_master v on v.vessel_code=vs.vessel_code inner join voyage voy on v.vessel_code=voy.vessel_id and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG')) )"
			+ " inner join sector_master sm on sm.SECTOR_CODE = vs.SERVICE_CODE inner join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = sm.sec_company_code inner join employee_master emp on emp.emp_id = ur.user_id  and ur.form_code =? and ur.user_id = ? and voy.company_wise='C0028' and v.vessel_code=voy.vessel_id ) temp order by to_date(schstartdate,'dd/mm/yyyy hh24:mi') desc";

	
	public static final String GET_VESSEL_LIST = "  \r\n" + 
			" select distinct v.vessel_code, v.vessel_name,v.vessel_speed \r\n" + 
			"from vessel_master v  left join vessel_service_master vsm on vsm.vessel_code = v.vessel_code\r\n" + 
			"left join sector_master sm on vsm.sector_code = sm.sector_code\r\n" + 
			"left join VIEW_USER_RIGHTS_FOR_LIST ur on sm.sec_company_code = ur.company_code and ur.form_code =? and ur.user_id =?\r\n" + 
			" where  v.VESSEL_ACTIVE = 'Y'\r\n" + 
			"order by vessel_name; ";
	
	
	public static final String GET_VESSEL = "  \r\n" + 
			" select distinct v.vessel_code, v.vessel_name,v.vessel_speed \r\n" + 
			"from vessel_master v  left join vessel_service_master vsm on vsm.vessel_code = v.vessel_code\r\n" + 
			"left join sector_master sm on vsm.sector_code = sm.sector_code\r\n" + 
			"left join VIEW_USER_RIGHTS_FOR_LIST ur on sm.sec_company_code = ur.company_code and ur.form_code =? and ur.user_id =?\r\n" + 
			" where  v.VESSEL_ACTIVE = 'Y' and vsm.sector_code=? \r\n" + 
			"order by vessel_name; ";
	
	
	
	public static final String GET_CYCLES_WITH_DATES = "select distinct gfs_cycle as id , gfs_cycle as text from swap_declar_gfs where gfs_sector = ? order by gfs_cycle\r\n" + 
			"";
	
	

	public static final String GET_VESSEL_LIST_SINGAPORE = " select distinct v.vessel_code as vessel_code , v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed  from vessel_master v, vessel_service_master vsm, sector_master sm,voyage voy, VIEW_USER_RIGHTS_FOR_LIST ur inner join employee_master emp on emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA')))"
			+ " and  voy.vessel_id=v.vessel_code and ur.form_code = ? and ur.user_id = ? and v.FLAG!='T' and v.VESSEL_ACTIVE='Y' order by vessel_name";
	public static final String GET_VESSEL_LIST_MALAYSIA = " select distinct v.vessel_code as vessel_code ,v.vessel_code || '-' || v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed  from vessel_master v, vessel_service_master vsm, sector_master sm,voyage voy, VIEW_USER_RIGHTS_FOR_LIST ur inner join employee_master emp on emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG')) )"
			+ " and  voy.vessel_id=v.vessel_code and ur.form_code = ? and ur.user_id = ? and v.FLAG!='T' and v.VESSEL_ACTIVE='Y' order by vessel_name";

	public static final String GET_PORT_LIST = " 	\r\n" + 
			"			select   pm.port_iso_code as pol ,sp.PORT_ID startPort,  sp.TO_PORT endPort,  sp.SL_NO portSequence, \r\n" + 
			"						coalesce(sp.berth_hour,0) berthingHour,coalesce(sp.berth_min,0) berthingMin, \r\n" + 
			"						coalesce(sp.port_stay_hour,0) portHour,coalesce(sp.port_stay_min,0) portMin, \r\n" + 
			"						sp.steaming_hour steamingHour,sp.steaming_min steamingMin, \r\n" + 
			"						case when distance is null then \r\n" + 
			"						(select coalesce(distance,0)  from distance_master where from_port=sp.PORT_ID and to_port=sp.TO_PORT) else \r\n" + 
			"						coalesce(sp.distance,0) end as distance, \r\n" + 
			"						round(coalesce(sp.speed,14)::numeric,2) speed,\r\n" + 
			"						sp.out_value outValue, \r\n" + 
			"						sp.zone_value zoneValue,\r\n" + 
			"						    CASE \r\n" + 
			"			        WHEN sp.leg_dec IS NULL OR sp.leg_dec = '0' THEN ''  \r\n" + 
			"			        ELSE sp.leg_dec \r\n" + 
			"			    END AS leg\r\n" + 
			"						from   SECTOR_PORT sp \r\n" + 
			"						left join port_master pm on pm. port_code = sp.port_id\r\n" + 
			"						where   SECTOR_ID =?   ORDER BY SL_NO\r\n" + 
			"						\r\n" + 
			"					 ";
	
	
	public static final String GET_PORT_LIST1 = "\r\n" + 
			"			select   sp.PORT_ID startPort,  sp.TO_PORT endPort,  sp.SL_NO portSequence, \r\n" + 
			"			coalesce(sp.berth_hour,0) berthingHour,coalesce(sp.berth_min,0) berthingMin, \r\n" + 
			"			coalesce(sp.port_stay_hour,0) portHour,coalesce(sp.port_stay_min,0) portMin, \r\n" + 
			"			sp.steaming_hour steamingHour,sp.steaming_min steamingMin, \r\n" + 
			"			case when distance is null then \r\n" + 
			"			(select coalesce(distance,0)  from distance_master where from_port=sp.PORT_ID and to_port=sp.TO_PORT) else \r\n" + 
			"			coalesce(sp.distance,0) end as distance, \r\n" + 
			"			round(coalesce(sp.speed,14)::numeric,2) speed,\r\n" + 
			"			sp.out_value outValue, \r\n" + 
			"			sp.zone_value zoneValue,\r\n" + 
			"			    CASE \r\n" + 
			"        WHEN sp.leg_dec IS NULL OR sp.leg_dec = '0' THEN ''  \r\n" + 
			"        ELSE sp.leg_dec \r\n" + 
			"    END AS leg\r\n" + 
			"			from   SECTOR_PORT sp \r\n" + 
			"			where   SECTOR_ID IN (:serviceList)  ORDER BY SL_NO";
	
	public static final String GET_PLAN_PORT_LIST = "select vp.from_port_id startPort, vp.to_port_id endPort, vp.port_sequence portSequence,    \r\n" + 
			"			coalesce(vp.berth_hour,0) berthingHour,coalesce(vp.berth_min,0) berthingMin, \r\n" + 
			"			coalesce(vp.stay_hrs,0) portHour,coalesce(vp.stay_min,0) portMin, \r\n" + 
			"			vp.steaming_hour::int steamingHour,vp.steaming_min steamingMin, \r\n" + 
			"			(select distance from distance_master where from_port=vp.from_port_id and to_port=vp.to_port_id) as distance, \r\n" + 
			"			round(coalesce(vp.speed,14)::numeric,2) speed,\r\n" + 
			"			vp.out_value outValue, \r\n" + 
			"			vp.zone_value zoneValue, \r\n" + 
			"			 CASE \r\n" + 
			"        WHEN vp.leg_dec IS NULL OR vp.leg_dec = '0' THEN ''  \r\n" + 
			"        ELSE vp.leg_dec \r\n" + 
			"    END AS leg \r\n" + 
			"			from voyage_port vp \r\n" + 
			"			where vp.voyage_id = (select voyage_id from voyage where vessel_id like ? and SECTOR_ID =? order by created_date desc limit 1) \r\n" + 
			"			order by vp.port_sequence";
	
	
	public static final String GET_PLAN_PORT_LIST1 = "select vp.from_port_id startPort, vp.to_port_id endPort, vp.port_sequence portSequence,   \r\n" + 
			"					coalesce(vp.berth_hour,0) berthingHour,coalesce(vp.berth_min,0) berthingMin,\r\n" + 
			"					coalesce(vp.stay_hrs,0) portHour,coalesce(vp.stay_min,0) portMin,\r\n" + 
			"					vp.steaming_hour::int steamingHour,vp.steaming_min steamingMin,\r\n" + 
			"					(select distance from distance_master where from_port=vp.from_port_id and to_port=vp.to_port_id) as distance,\r\n" + 
			"					round(coalesce(vp.speed,14)::numeric,2) speed,\r\n" + 
			"					vp.out_value outValue,\r\n" + 
			"					vp.zone_value zoneValue,\r\n" + 
			"					 CASE\r\n" + 
			"		        WHEN vp.leg_dec IS NULL OR vp.leg_dec = '0' THEN '' \r\n" + 
			"		        ELSE vp.leg_dec\r\n" + 
			"		    END AS leg\r\n" + 
			"					from voyage_port vp\r\n" + 
			"					where vp.voyage_id = (select voyage_id from voyage where vessel_id IN (:vesselList) and SECTOR_ID IN (:serviceList) order by created_date desc limit 1)\r\n" + 
			"					order by vp.port_sequence;";


	/*
	 * public static final String GET_SECTOR_LIST ="select " + "SECTOR " +
	 * "from VESSEL_SECTOR " + "where VESSEL=? " + "order by sector";
	 */

	public static final String GET_SECTOR_LIST = "select distinct " + "vs.SECTOR_CODE AS sector,s.sec_company_code " + "from vessel_service_master vs,sector_master s,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "where vs.VESSEL_code in (:vesselList) and vs.sector_code=s.sector_code and s.sec_company_code = ur.company_code " + "order by vs.sector_code";
	
	public static final String GET_Service_LIST = "select distinct " + "vs.SECTOR_CODE AS sector,s.sec_company_code " + "from vessel_service_master vs,sector_master s,VIEW_USER_RIGHTS_FOR_LIST ur "
			+ "where vs.vessel_code IN (:vesselList) and vs.sector_code=s.sector_code and s.sec_company_code = ur.company_code " + "order by vs.sector_code";

	
	public static final String GET_Service = "select distinct vs.SECTOR_CODE AS sector,s.sec_company_code from vessel_service_master vs \r\n" + 
			"join sector_master s on s.sector_code = vs.SECTOR_CODE \r\n" + 
			"join VIEW_USER_RIGHTS_FOR_LIST ur on s.sec_company_code = ur.company_code \r\n" + 
			"order by vs.sector_code";

	
	public static final String GET_DISTANCE = "select "
			+ "case when distance is null then "
			+ "(select coalesce(distance,0)  from distance_master where from_port=sp.PORT_ID and to_port=sp.TO_PORT) else "
			+ "sp.distance end as distance, "
			+ "round(coalesce(sp.speed,14)::numeric,2) speed, "
			+ "sp.out_value outValue, "
			+ "sp.zone_value zoneValue, "
			+ "sp.leg_dec leg "
			+ "from   SECTOR_PORT sp "
			+ "where port_id=? and to_port=? and SECTOR_ID=?";
	
	

	public static final String GET_DISTANCE1 = "select "
			+ "case when distance is null then "
			+ "(select coalesce(distance,0)  from distance_master where from_port=sp.PORT_ID and to_port=sp.TO_PORT) else "
			+ "sp.distance end as distance, "
			+ "round(coalesce(sp.speed,14)::numeric,2) speed, "
			+ "sp.out_value outValue, "
			+ "sp.zone_value zoneValue, "
			+ "sp.leg_dec leg "
			+ "from   SECTOR_PORT sp "
			+ "where port_id=:fromPort and to_port=:toPort and SECTOR_ID IN (:serviceList)";
	
	public static final String GET_DISTANCE_IN_MASTER = "with param as (" + 
			"select ?::text from_port,?::text as to_port " + 
			"),distance as ( " + 
			"select distance from  distance_master where (from_port,to_port) in(select from_port,to_port from param) " + 
			"),sectorleg as (" + 
			"select null_or_empty(leg_dec,'') leg_dec  from sector_port  where port_id=(select from_port from param) and sector_id=? limit 1" + 
			")select leg_dec as leg,distance from sectorleg,distance";
	
	
	public static final String GET_DISTANCE_IN_MASTER1 = "with param as (" + 
			"select :fromPort::text from_port,:toPort::text as to_port " + 
			"),distance as ( " + 
			"select distance from  distance_master where (from_port,to_port) in(select from_port,to_port from param) " + 
			"),sectorleg as (" + 
			"select null_or_empty(leg_dec,'') leg_dec  from sector_port  where port_id=(select from_port from param) and sector_id IN (:serviceList) limit 1" + 
			")select leg_dec as leg,distance from sectorleg,distance";


	public static final String INSERT_VESSEL_SCHEDULE = "insert " + "into " + "VESSEL_SCHEDULE(VESSEL_CODE,SERVICE_CODE,VES_SCH_RMKS) "
			+ "values(?,?,?)";

	public static final String GET_VESSEL_SCHEDULE_ID = "select " + "max(vessel_schedule_id) as vessel_schedule_id " + "from " + "VESSEL_SCHEDULE";

	public static final String INSERT_VOYAGE_SCHEDULE = "insert " + "into " + "VSL_VOYAGE_SCHEDULE(VESSEL_SCHEDULE_ID,VOYAGE_ID) " + "values(?,?)";

	public static final String GET_VOYAGE_SCHEDULE_ID = "select " + "max(vsl_voyage_schedule_id) as vsl_voyage_schedule_id " + "from "
			+ "VSL_VOYAGE_SCHEDULE";

	public static final String GET_VOYAGE_SCHEDULE_DTL_ID = "select " + "max(VSL_VOYAGE_SCHEDULE_DTL_ID) as vsl_voyage_schedule_dtl_id " + "from "
			+ "VSL_VOYAGE_SCHEDULE_DTL";

	public static final String INSERT_VOYAGE_SCHEDULE_DTL = "insert " + "into " + "VSL_VOYAGE_SCHEDULE_DTL"
			+ "(VSL_VOYAGE_SCHEDULE_ID,portisocode,PORT_CODE,PORT_SEQUENCE,ROTATION_NO,ETA,VSL_VOY_SCH_DTL_RMKS,"
			+ "BERTH_HOUR,BERTH_MIN,PORT_STAY_HOUR,PORT_STAY_MIN,DISTANCE," + "SPEED,STEAMING_HOUR,STEAMING_MIN," 
			+ "END_PORT,IS_HIDE,out_value,zone_value,leg_dec,sendmail) " 
			+ "values "
			+ "(?,?,?,?,?,TO_TIMESTAMP(?, 'dd/mm/yyyy hh24:mi')," + "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";


	public static final String UPDATE_VOYAGE_SCHEDULE_DTL = "update " + "VSL_VOYAGE_SCHEDULE_DTL " + "set " + "portisocode =?, " + "PORT_CODE =?, " + "PORT_SEQUENCE=?,"
	        + "ETA =TO_TIMESTAMP(?, 'dd/mm/yyyy hh24:mi'), " + "BERTH_HOUR=?, " + "BERTH_MIN=?, " + "PORT_STAY_HOUR=?, " + "PORT_STAY_MIN=?, "
	        + "DISTANCE=?, " + "SPEED=?, " + "STEAMING_HOUR=?, " + "STEAMING_MIN=?," + "END_PORT=?," + "ROTATION_NO=?," 
	        + "VSL_VOY_SCH_DTL_RMKS=?, "
	        + "IS_HIDE=?,out_value=?,zone_value=?,leg_dec=?, sendmail=? " 
	        + "where " + "VSL_VOYAGE_SCHEDULE_DTL_ID =?";

	public static final String GET_SCHEDULE_DTL1 = " WITH cycle_voyage_map AS (\r\n" + 
			"\r\n" + 
			"    -- OWN voyages\r\n" + 
			"    SELECT DISTINCT sgv.gfs_voyage AS voyageid, sd.gfs_cycle AS cycle\r\n" + 
			"    FROM swap_master_gfs_voyage_det sgv\r\n" + 
			"    JOIN swap_declar_gfs sd \r\n" + 
			"      ON sd.swap_id = sgv.swap_id\r\n" + 
			"     AND sd.dec_gfs_ves_id = sgv.dec_gfs_ves_id\r\n" + 
			"     AND sd.gfs_cycle = sgv.dec_gfs_voy_id       \r\n" + 
			"    WHERE sd.gfs_sector IN (:serviceList) \r\n" + 
			"      AND sd.gfs_vessel IN (:vesselList)\r\n" + 
			"\r\n" + 
			"    UNION\r\n" + 
			"\r\n" + 
			"    -- Partner voyages\r\n" + 
			"    SELECT DISTINCT sgv.non_gfs_voyage AS voyageid, sd.non_gfs_cycle AS cycle\r\n" + 
			"    FROM swap_master_partner_voyage_det sgv\r\n" + 
			"    JOIN swap_declar_partner sd\r\n" + 
			"      ON sd.swap_id = sgv.swap_id\r\n" + 
			"     AND sd.dec_non_gfs_ves_id = sgv.dec_non_gfs_ves_id\r\n" + 
			"     AND sd.non_gfs_cycle = sgv.dec_non_gfs_voy_id      \r\n" + 
			"    WHERE sd.non_gfs_sector IN (:serviceList)\r\n" + 
			"      AND sd.non_gfs_vessel IN (:vesselList)\r\n" + 
			"),\r\n" + 
			"\r\n" + 
			"schedule_voyages_combined AS (\r\n" + 
			"\r\n" + 
			"    -- ================= OWN VOYAGE =================\r\n" + 
			"    SELECT \r\n" + 
			"        cvm.cycle,\r\n" + 
			"        v.sector_id AS serviceCode, \r\n" + 
			"        SUBSTRING(vp.voyage_id FROM 1 FOR 4) AS vesselCode,\r\n" + 
			"        vm.vessel_name AS vesselName,\r\n" + 
			"        vp.voyage_id AS voyageId,\r\n" + 
			"        vp.from_port_id AS startPort,\r\n" + 
			"        CASE WHEN vp.leg_dec = '0' THEN '' ELSE vp.leg_dec END AS leg,\r\n" + 
			"        vp.rotation_no AS rotationNo,\r\n" + 
			"\r\n" + 
			"        -- 🔥 ETA PRIORITY LOGIC\r\n" + 
			"        COALESCE(vah.vessel_arrived_harbour, vp.eta) AS ETA,\r\n" + 
			"\r\n" + 
			"        -- ETB\r\n" + 
			"        COALESCE(vah.vessel_arrived_harbour, vp.eta)\r\n" + 
			"          + (COALESCE(vp.berth_hour,0) || ' hour')::interval\r\n" + 
			"          + (COALESCE(vp.berth_min,0) || ' minute')::interval\r\n" + 
			"          AS ETB,\r\n" + 
			"\r\n" + 
			"        -- ETD\r\n" + 
			"        COALESCE(vah.vessel_arrived_harbour, vp.eta)\r\n" + 
			"          + (COALESCE(vp.berth_hour,0) || ' hour')::interval\r\n" + 
			"          + (COALESCE(vp.berth_min,0) || ' minute')::interval\r\n" + 
			"          + (COALESCE(vp.stay_hrs,0) || ' hour')::interval\r\n" + 
			"          + (COALESCE(vp.stay_min,0) || ' minute')::interval\r\n" + 
			"          AS ETS,\r\n" + 
			"\r\n" + 
			"        vp.port_sequence,\r\n" + 
			"        vp.voyage_remarks AS remark,\r\n" + 
			"        pm.port_iso_code AS PORTISO,\r\n" + 
			"          CASE \r\n" + 
			"        WHEN vah.voyage_id IS NOT NULL THEN 'actualVoyage'\r\n" + 
			"        ELSE NULL\r\n" + 
			"    END AS voyageFlag\r\n" + 
			"\r\n" + 
			"    FROM cycle_voyage_map cvm\r\n" + 
			"    JOIN voyage_port vp \r\n" + 
			"         ON cvm.voyageid = vp.voyage_id\r\n" + 
			"    LEFT JOIN vessel_arrival_hdr vah\r\n" + 
			"         ON vah.voyage_id = vp.voyage_id\r\n" + 
			"        AND vah.to_port = vp.from_port_id\r\n" + 
			"    JOIN vessel_master vm \r\n" + 
			"         ON SUBSTRING(vp.voyage_id FROM 1 FOR 4) = vm.vessel_code\r\n" + 
			"    JOIN voyage v \r\n" + 
			"         ON vp.voyage_id = v.voyage_id\r\n" + 
			"    INNER JOIN port_master pm \r\n" + 
			"         ON pm.port_code = vp.from_port_id\r\n" + 
			"    WHERE vp.is_next_voyage = 'N'\r\n" + 
			"\r\n" + 
			"    UNION ALL\r\n" + 
			"\r\n" + 
			"    -- ================= PARTNER VOYAGE =================\r\n" + 
			"    SELECT \r\n" + 
			"        cvm.cycle,\r\n" + 
			"        vs.service_code AS serviceCode, \r\n" + 
			"        vs.vessel_code AS vesselCode,\r\n" + 
			"        vm.vessel_name AS vesselName,\r\n" + 
			"        vvs.voyage_id AS voyageId,\r\n" + 
			"        vvsd.port_code AS startPort,\r\n" + 
			"        CASE WHEN vvsd.leg_dec = '0' THEN '' ELSE vvsd.leg_dec END AS leg,\r\n" + 
			"        vvsd.rotation_no,\r\n" + 
			"\r\n" + 
			"        -- 🔥 ETA PRIORITY LOGIC\r\n" + 
			"        COALESCE(vah.vessel_arrived_harbour, vvsd.eta) AS ETA,\r\n" + 
			"\r\n" + 
			"        -- ETB\r\n" + 
			"        COALESCE(vah.vessel_arrived_harbour, vvsd.eta)\r\n" + 
			"          + (COALESCE(vvsd.berth_hour,0) || ' hour')::interval\r\n" + 
			"          + (COALESCE(vvsd.berth_min,0) || ' minute')::interval\r\n" + 
			"          AS ETB,\r\n" + 
			"\r\n" + 
			"        -- ETD\r\n" + 
			"        COALESCE(vah.vessel_arrived_harbour, vvsd.eta)\r\n" + 
			"          + (COALESCE(vvsd.berth_hour,0) || ' hour')::interval\r\n" + 
			"          + (COALESCE(vvsd.berth_min,0) || ' minute')::interval\r\n" + 
			"          + (COALESCE(vvsd.port_stay_hour,0) || ' hour')::interval\r\n" + 
			"          + (COALESCE(vvsd.port_stay_min,0) || ' minute')::interval\r\n" + 
			"          AS ETS,\r\n" + 
			"\r\n" + 
			"        vvsd.port_sequence,\r\n" + 
			"        vvsd.vsl_voy_sch_dtl_rmks AS remark,\r\n" + 
			"        pm.port_iso_code AS PORTISO,\r\n" + 
			"        CASE \r\n" + 
			"   WHEN vah.voyage_id IS NOT NULL THEN 'actualVoyage'\r\n" + 
			"   ELSE NULL\r\n" + 
			"END AS voyageFlag\r\n" + 
			"\r\n" + 
			"    FROM cycle_voyage_map cvm\r\n" + 
			"    JOIN vsl_voyage_schedule vvs \r\n" + 
			"         ON cvm.voyageid = vvs.voyage_id\r\n" + 
			"    JOIN vessel_schedule vs \r\n" + 
			"         ON vs.vessel_schedule_id = vvs.vessel_schedule_id\r\n" + 
			"    JOIN vsl_voyage_schedule_dtl vvsd \r\n" + 
			"         ON vvs.vsl_voyage_schedule_id = vvsd.vsl_voyage_schedule_id\r\n" + 
			"    LEFT JOIN vessel_arrival_hdr vah\r\n" + 
			"         ON vah.voyage_id = vvs.voyage_id\r\n" + 
			"        AND vah.to_port = vvsd.port_code\r\n" + 
			"    JOIN vessel_master vm \r\n" + 
			"         ON vs.vessel_code = vm.vessel_code\r\n" + 
			"    INNER JOIN port_master pm \r\n" + 
			"         ON pm.port_code = vvsd.port_code\r\n" + 
			"    WHERE NOT EXISTS (\r\n" + 
			"        SELECT 1 \r\n" + 
			"        FROM voyage_port vp  \r\n" + 
			"        WHERE vvs.voyage_id = vp.voyage_id\r\n" + 
			"    )\r\n" + 
			")\r\n" + 
			"\r\n" + 
			"SELECT *\r\n" + 
			"FROM schedule_voyages_combined\r\n" + 
			"ORDER BY \r\n" + 
			"    cycle ASC,\r\n" + 
			"    CASE \r\n" + 
			"        WHEN vesselCode = 'KRTA' THEN 1 \r\n" + 
			"        WHEN vesselCode = 'MARI' THEN 2 \r\n" + 
			"        WHEN vesselCode = 'GFMQ' THEN 3 \r\n" + 
			"        WHEN vesselCode = 'FOJA' THEN 4 \r\n" + 
			"        ELSE 5 \r\n" + 
			"    END,\r\n" + 
			"    voyageId ASC,\r\n" + 
			"    port_sequence ASC\r\n" + 
			"\r\n" + 
			"  ";
	
	

public static final String GET_SCHEDULE_DTL1NonIMR = " \r\n" + 
			"select * from (select  vs.vessel_schedule_id as vesselScheduleId, \r\n" + 
			"			vvs.vsl_voyage_schedule_id as vesselVoyageScheduleId, vs.service_code as serviceCode,  vvsd.VSL_VOYAGE_SCHEDULE_DTL_ID as vesselVoyageScheduleDtlId, \r\n" + 
			"			vs.VESSEL_CODE as vesselCode, vvs.APPROVED_BY as approvedBy, vvs.PUBLISHED_BY as publishedBy, vvs.VOYAGE_ID as voyageId,\r\n" + 
			"			vvsd.PORT_CODE as startPort, vvsd.ETA as eta, vvsd.BERTH_HOUR as berthingHour, vvsd.BERTH_MIN as berthingMin,\r\n" + 
			"			vvsd.PORT_STAY_HOUR as portHour, vvsd.PORT_STAY_MIN as portMin, vvsd.END_PORT as endPort,\r\n" + 
			"			vvsd.port_sequence as portSequence, vvsd.DISTANCE as distance, round(vvsd.SPEED::numeric,2) as speed, vvsd.STEAMING_HOUR as steamingHour,\r\n" + 
			"			vvsd.STEAMING_MIN as steamingMin, vvsd.ROTATION_NO as rotationNo,  \r\n" + 
			"			vvsd.VSL_VOY_SCH_DTL_RMKS as remark, \r\n" + 
			"			is_hide as hidePortFlag,\r\n" + 
			"			out_value outValue,\r\n" + 
			"			zone_value zoneValue,\r\n" + 
			"			CASE \r\n" + 
			"			        WHEN leg_dec = '0' THEN ''   \r\n" + 
			"			        ELSE leg_dec \r\n" + 
			"			    END AS leg    \r\n" + 
			"			from \r\n" + 
			"			vessel_schedule vs,  VSL_VOYAGE_SCHEDULE vvs,  VSL_VOYAGE_SCHEDULE_DTL vvsd  where \r\n" + 
			"			vs.vessel_schedule_id = vvs.vessel_schedule_id and  vvs.VSL_VOYAGE_SCHEDULE_ID = vvsd.VSL_VOYAGE_SCHEDULE_ID \r\n" + 
			"			and vvs.VOYAGE_ID in(\r\n" + 
			"			with curVoyages as (select voyageId from (select   \r\n" + 
			"			VS.voyage_id voyageId,min(ETA) eta from VSL_VOYAGE_SCHEDULE VS INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL ON VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID \r\n" + 
			"			where vessel_schedule_id IN (select vessel_schedule_id from vessel_schedule where \r\n" + 
			"			VESSEL_CODE in (:vesselList) and SERVICE_CODE in (:serviceList) ) AND ETA::DATE < NOW()::DATE AND \r\n" + 
			"			voyage_id not in(select  VS.voyage_id from VSL_VOYAGE_SCHEDULE VS INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL ON VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID \r\n" + 
			"			where vessel_schedule_id in (select vessel_schedule_id from vessel_schedule where \r\n" + 
			"			VESSEL_CODE in (:vesselList) and SERVICE_CODE in (:serviceList) ) AND ETA::DATE >= NOW()::DATE) group by VS.voyage_id ) t1 order by eta desc ), \r\n" + 
			"			preVoyages as (select  VS.voyage_id voyageId from VSL_VOYAGE_SCHEDULE VS INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL \r\n" + 
			"			ON VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID \r\n" + 
			"			where vessel_schedule_id IN (select vessel_schedule_id from vessel_schedule where \r\n" + 
			"			VESSEL_CODE in (:vesselList) and SERVICE_CODE in (:serviceList) ) AND ETA::DATE >= NOW()::DATE) \r\n" + 
			"			select voyageId from curVoyages union select voyageId from preVoyages) ";
	


	
	public static final String GET_SCHEDULE_DTL = "select * from (select " + "vs.vessel_schedule_id as vesselScheduleId, "
			+ "vvs.vsl_voyage_schedule_id as vesselVoyageScheduleId, " + "vvsd.VSL_VOYAGE_SCHEDULE_DTL_ID as vesselVoyageScheduleDtlId, "
			+ "vs.VESSEL_CODE as vesselCode," + "vvs.APPROVED_BY as approvedBy," + "vvs.PUBLISHED_BY as publishedBy," + "vvs.VOYAGE_ID as voyageId,"
			+ "vvsd.PORT_CODE as startPort," + "vvsd.portisocode as pol,"+ "vvsd.ETA as eta," + "vvsd.BERTH_HOUR as berthingHour," + "vvsd.BERTH_MIN as berthingMin,"
			+ "vvsd.PORT_STAY_HOUR as portHour," + "vvsd.PORT_STAY_MIN as portMin," + "vvsd.END_PORT as endPort,"
			+ "vvsd.port_sequence as portSequence," + "vvsd.DISTANCE as distance," + "round(vvsd.SPEED::numeric,2) as speed," + "vvsd.STEAMING_HOUR as steamingHour,"
			+ "vvsd.STEAMING_MIN as steamingMin," + "vvsd.ROTATION_NO as rotationNo,vvsd.sendmail as sendmail ," 
			+ "vvsd.VSL_VOY_SCH_DTL_RMKS as remark, "
			+ "is_hide as hidePortFlag,"
			+ "out_value outValue,"
			+ "zone_value zoneValue,"
			+ "CASE \r\n" + 
			"        WHEN leg_dec = '0' THEN ''   \r\n" + 
			"        ELSE leg_dec \r\n" + 
			"    END AS leg   " 
			+ "from "
			+ "vessel_schedule vs, " + "VSL_VOYAGE_SCHEDULE vvs, " + "VSL_VOYAGE_SCHEDULE_DTL vvsd " + "where "
			+ "vs.vessel_schedule_id = vvs.vessel_schedule_id and " + "vvs.VSL_VOYAGE_SCHEDULE_ID = vvsd.VSL_VOYAGE_SCHEDULE_ID "
			+ "and vvs.VOYAGE_ID in("
			+ "with curVoyages as (select voyageId from (select   "
			+ "VS.voyage_id voyageId,min(ETA) eta from VSL_VOYAGE_SCHEDULE VS INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL ON VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID "
			+ "where vessel_schedule_id=(select vessel_schedule_id from vessel_schedule where "
			+ "VESSEL_CODE =? and SERVICE_CODE =? ) AND ETA::DATE < NOW()::DATE AND "
			+ "voyage_id not in(select DISTINCT VS.voyage_id from VSL_VOYAGE_SCHEDULE VS INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL ON VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID "
			+ "where vessel_schedule_id=(select vessel_schedule_id from vessel_schedule where "
			+ "VESSEL_CODE =? and SERVICE_CODE =? ) AND ETA::DATE >= NOW()::DATE) group by VS.voyage_id ) t1 order by eta desc limit 2), "
			+ "preVoyages as (select DISTINCT VS.voyage_id voyageId from VSL_VOYAGE_SCHEDULE VS INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL "
			+ "ON VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID "
			+ "where vessel_schedule_id=(select vessel_schedule_id from vessel_schedule where "
			+ "VESSEL_CODE =? and SERVICE_CODE =? ) AND ETA::DATE >= NOW()::DATE) "
			+ "select voyageId from curVoyages union select voyageId from preVoyages) ";


	public static final String CHECK_VESSEL_SCHEDULE = "SELECT " + "vessel_schedule_id " + "from " + "vessel_schedule " + "where " + "vessel_code=? "
			+ "and service_code=?";
	
	public static final String CHECK_VOYAGE_VESSEL_SCHEDULE_ID = "select max(vvs.vsl_voyage_schedule_id) as vesselScheduleId, String_agg(vs.service_code,',') as serviceCode from vsl_voyage_schedule vvs "
			+ "inner join vessel_schedule vs on vs.vessel_schedule_id = vvs.vessel_schedule_id where voyage_id =?";

	public static final String CHECK_VOYAGE_SCHEDULE_ID = "select " + "vsl_voyage_schedule_id " + "from " + "vsl_voyage_schedule " + "where "
			+ "vessel_schedule_id=? " + "and voyage_id=?";

	public static final String UPDATE_VOYAGE_SCHEDULE = "update " + "vsl_voyage_schedule " + "set " + "voyage_id=? " + "where "
			+ "vsl_voyage_schedule_id=?";
	public static final String DELETE_VSL_VOYAGE_SCHEDULE_DTL = "delete " + "from " + "vsl_voyage_schedule_dtl " + "where "
			+ "vsl_voyage_schedule_dtl_id=?";
	
	public static final String DELETE_VSL_VOYAGE_SCHEDULE_DTL_BY_VOYAGEID = "delete from vsl_voyage_schedule_dtl where vsl_voyage_schedule_id in (select vsl_voyage_schedule_id from vsl_voyage_schedule where voyage_id = ? and vessel_schedule_id in (select vessel_schedule_id from VESSEL_SCHEDULE where service_code=?))";
	
	public static final String DELETE_VSL_VOYAGE_SCHEDULE_BY_VOYAGEID = "delete from vsl_voyage_schedule where voyage_id = ? and vessel_schedule_id in (select vessel_schedule_id from VESSEL_SCHEDULE where service_code=?)";

	public static final String DELETE_VSL_VOYAGE_SCHEDULE = "delete " + "from " + "vsl_voyage_schedule " + "where " + "vsl_voyage_schedule_id=?";

	public static final String CHECK_VOYAGE_FOR_DELETE = "select " + "count(*) " + "from " + "VSL_VOYAGE_SCHEDULE_DTL " + "where "
			+ "VSL_VOYAGE_SCHEDULE_ID =?";

	public static final String CHECK_VESSEL_FOR_DELETE = "select " + "count(*) " + "from " + "VSL_VOYAGE_SCHEDULE " + "where "
			+ "VESSEL_SCHEDULE_ID =?";

	public static final String DELETE_VESSEL_SCHEDULE = "delete " + "from " + "vessel_schedule " + "where " + "vessel_schedule_id =?";

	public static final String SELECT_VESSEL_SCHEDULE = "select vessel_code vesselCode,service_code serviceCode,ves_sch_rmks remarks " + "from "
			+ "vessel_schedule " + "where " + "vessel_schedule_id =?";

	/*
	 * public static final String GET_ACTUAL_VOYAGE_DTL ="select * from (" +
	 * "select " + "vessel_name as vesselCode, " + "voyage_no as voyageId, " +
	 * "eta_next_port as eta, " + "port_id as startPort, " +
	 * "next_port as endPort, " + "speed as speed," +
	 * "port_sequence as portSequence, " + "remarks as remark, " +
	 * "berthing_delay as berthingTime, " +
	 * "(select distance from distance_master where from_port=port_id and to_port=next_port)as distance "
	 * + "from " + "VESSEL_DEPARTURE_HDR " + "where " +
	 * "voyage_no in (select voyage_id from voyage where vessel_id= ? and sector_id = ?) order by created_dt desc) "
	 * + "where rownum <100";
	 */

	public static final String GET_VOYAGE_DTL_PORT(String prevCrntVoyages) { 
		return "select "
			+ "	vessel_name as vesselCode,   voyage_no as voyageId,   PORT_ID as startPort, "
			+ "	NEXT_PORT as endPort,   to_char(bosp_dt,'dd/mm/yyyy hh24:mi') ets, "
			+ "	port_sequence as portSequence,   round(speed::numeric,2) as speed, "
			+ "	remarks as remark, "
			+ "	(select distance from distance_master where from_port = PORT_ID and to_port=NEXT_PORT) as distance "
			+ "	from "
			+ "	VESSEL_DEPARTURE_HDR  where voyage_no in( "
			+ "	 with actual as (select count(*) voyageLength,voyage_no voyage_id,'A' as flag "
			+ "	from VESSEL_DEPARTURE_HDR where "
			+ "	 VOYAGE_no in ("+prevCrntVoyages+") "
			+ "	group by voyage_no) , "
			+ "	plan as( "
			+ "	select count(*) as voyageLength,voyage_id,'P' as flag from voyage_port "
			+ "	where VOYAGE_ID in ("+prevCrntVoyages+") and "
			+ "	to_port_id is not null "
			+ " and is_next_voyage='N' "
			+ "	group by voyage_id) "
			+ "select actual.VOYAGE_ID from  actual inner join plan "
			//+ "	on  actual.voyage_id = plan.voyage_id) order by cast(regexp_replace(substring( voyage_no,position('-' in voyage_no)+1), '[^\\d]', '', 'g') as int) desc,vessel_sailed desc   ";
			+ "	on  actual.voyage_id = plan.voyage_id) order by vessel_sailed desc   ";
	}
			
	public static final String GET_PRE_CURRENT_VOYAGES="with curVoyages as (select voyageId from ( "
			+ "select   VS.voyage_id voyageId,min(ETA) eta from VSL_VOYAGE_SCHEDULE VS INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL ON "
			+ "VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID where vessel_schedule_id="
			+ "(select vessel_schedule_id from vessel_schedule where VESSEL_CODE =? and SERVICE_CODE =? ) AND "
			+ "ETA::DATE < NOW()::DATE AND voyage_id <> ('TOKO-0082A') AND voyage_id not in(select DISTINCT VS.voyage_id from VSL_VOYAGE_SCHEDULE VS "
			+ "INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL ON VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID "
			+ "where vessel_schedule_id=(select vessel_schedule_id from vessel_schedule where "
			+ "VESSEL_CODE =? and SERVICE_CODE =? ) AND ETA::DATE >= NOW()::DATE) "
			+ "group by VS.voyage_id ) t1 "
			+ "order by ETA desc,cast(regexp_replace(substring(voyageId,position('-' in voyageId)+1), '[^\\d]', '', 'g') as int) desc "
			+ "limit 8), "
			+ "preVoyages as (select DISTINCT VS.voyage_id voyageId from VSL_VOYAGE_SCHEDULE VS INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL  "
			+ "ON VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID "
			+ "where vessel_schedule_id=(select vessel_schedule_id from vessel_schedule where "
			+ "VESSEL_CODE =?  and SERVICE_CODE =? ) AND ETA::DATE >= NOW()::DATE and voyage_id not in('TOKO-0082A')) "
			+ "select string_agg(''''||voyageId||'''',',') from ("
			+ "select voyageId from curVoyages union select voyageId from preVoyages ) t1  "; 
	
	public static final String GET_PRE_CURRENT_VOYAGES1=" 		\r\n" + 
			"								\r\n" + 
			"				WITH curVoyages AS (\r\n" + 
			"    SELECT voyageId FROM (\r\n" + 
			"        SELECT VS.voyage_id AS voyageId, MIN(ETA) AS eta\r\n" + 
			"        FROM VSL_VOYAGE_SCHEDULE VS\r\n" + 
			"        INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL \r\n" + 
			"            ON VS.VSL_VOYAGE_SCHEDULE_ID = VSDTL.VSL_VOYAGE_SCHEDULE_ID\r\n" + 
			"        WHERE vessel_schedule_id IN (\r\n" + 
			"            SELECT vessel_schedule_id \r\n" + 
			"            FROM vessel_schedule \r\n" + 
			"            WHERE VESSEL_CODE IN (:vesselList) \r\n" + 
			"              AND SERVICE_CODE IN (:serviceList)\r\n" + 
			"        )\r\n" + 
			"        AND ETA::DATE < NOW()::DATE\r\n" + 
			"        AND voyage_id <> 'TOKO-0082A'\r\n" + 
			"        AND voyage_id NOT IN (\r\n" + 
			"            SELECT DISTINCT VS.voyage_id \r\n" + 
			"            FROM VSL_VOYAGE_SCHEDULE VS\r\n" + 
			"            INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL \r\n" + 
			"                ON VS.VSL_VOYAGE_SCHEDULE_ID = VSDTL.VSL_VOYAGE_SCHEDULE_ID\r\n" + 
			"            WHERE vessel_schedule_id IN (\r\n" + 
			"                SELECT vessel_schedule_id \r\n" + 
			"                FROM vessel_schedule \r\n" + 
			"                WHERE VESSEL_CODE IN (:vesselList) \r\n" + 
			"                  AND SERVICE_CODE IN (:serviceList)\r\n" + 
			"            )\r\n" + 
			"            AND ETA::DATE >= NOW()::DATE\r\n" + 
			"        )\r\n" + 
			"        GROUP BY VS.voyage_id\r\n" + 
			"    ) t1\r\n" + 
			"    ORDER BY ETA DESC,\r\n" + 
			"             CAST(regexp_replace(substring(voyageId, position('-' IN voyageId) + 1), '\\D', '', 'g') AS INT) DESC\r\n" + 
			"    LIMIT 8\r\n" + 
			"),\r\n" + 
			"\r\n" + 
			"preVoyages AS (\r\n" + 
			"    SELECT DISTINCT VS.voyage_id AS voyageId\r\n" + 
			"    FROM VSL_VOYAGE_SCHEDULE VS\r\n" + 
			"    INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL  \r\n" + 
			"        ON VS.VSL_VOYAGE_SCHEDULE_ID = VSDTL.VSL_VOYAGE_SCHEDULE_ID\r\n" + 
			"    WHERE vessel_schedule_id IN (\r\n" + 
			"        SELECT vessel_schedule_id \r\n" + 
			"        FROM vessel_schedule \r\n" + 
			"        WHERE VESSEL_CODE IN (:vesselList) \r\n" + 
			"          AND SERVICE_CODE IN (:serviceList)\r\n" + 
			"    )\r\n" + 
			"    AND ETA::DATE >= NOW()::DATE\r\n" + 
			"    AND voyage_id NOT IN ('TOKO-0082A')\r\n" + 
			")\r\n" + 
			"\r\n" + 
			"SELECT string_agg(quote_literal(voyageId), ',')\r\n" + 
			"FROM (\r\n" + 
			"    SELECT voyageId FROM curVoyages\r\n" + 
			"    UNION\r\n" + 
			"    SELECT voyageId FROM preVoyages\r\n" + 
			") t;\r\n" + 
			"\r\n" + 
			"\r\n" + 
			"				\r\n" + 
			"				\r\n" + 
			" "; 
	
	
	public static final String VOYAGES = "select string_agg(''''||voyageId||'''',',') from( select voyage_id as voyageid from voyage where voyage_id in ('INMU-0031','INMU-0030',"
			+ "'INMU-0029','INMU-0028','INMU-0027','INMU-0026','INMU-0025', "
			+ "'INMU-0024','INMU-0023','INMU-0022','INMU-0021','INMU-0020','INMU-0019','INMU-0018','INMU-0017','INMU-0016') "
			+ "order by cast(regexp_replace(substring(voyage_id,position('-' in voyage_id)+1), '[^\\d]', '', 'g') as int) desc ) t";

	public static final String GET_ACTUAL_VOYAGE_DTL = " with VPP as ( \r\n" + 
			"			select distinct vs.voyage_id, vp.pol as pol, pod, vsd.vsl_voy_sch_dtl_rmks remark,vsd.sendmail,vsd.portisocode as poliso  from voyage_pol_pod_seq vp \r\n" + 
			"			inner join VSL_VOYAGE_SCHEDULE vs  on vp.voyage_id = vs.voyage_id \r\n" + 
			"			inner join VSL_VOYAGE_SCHEDULE_DTL vsd  on vs.vsl_voyage_schedule_id = vsd.vsl_voyage_schedule_id and  vp.pol=vsd.port_code and vp.pod=vsd.end_port \r\n" + 
			"			and vs.voyage_id =?) \r\n" + 
			"			select vp.from_port_id as startPort, vp.rotation_no rotationNo, vp.berth_hour berthingHour, vp.berth_min berthingMin,  \r\n" + 
			"			vp.stay_hrs as portHour, vp.stay_min as portMin, vp.stay_hrs_con as portStayContHour,  \r\n" + 
			"			vp.steaming_hour as steamingHour, \r\n" + 
			"			(select poliso  from VPP   where  VPP.pol = vp.from_port_id and VPP.pod = vp.to_port_id 	limit 1) as pol , \r\n" + 		
			"			vp.steaming_min as steamingMin, vp.steaming_cont_hour as steamingContHour,  \r\n" + 
			"			vp.to_port_id as endPort, round(vp.speed::numeric,2) as speed, to_char(va.Vessel_Arrived_Harbour,'dd/mm/yyyy hh24:mi') eta, to_char(va.berthed,'dd/mm/yyyy hh24:mi') etb, \r\n" + 
			"			va.port_sequence as portSequence, (select remark from VPP where VPP.pol = vp.from_port_id and VPP.pod=vp.to_port_id limit 1) remark,\r\n" + 
			"			(select sendmail  from VPP   where  VPP.pol = vp.from_port_id and VPP.pod = vp.to_port_id \r\n" + 
			"			limit 1) as sendmail from voyage v,voyage_port vp,  \r\n" + 
			"			VESSEL_ARRIVAL_HDR va  where v.voyage_id = vp.voyage_id and v.voyage_id = va.voyage_id and \r\n" + 
			"			vp.from_port_id = va.to_port and vp.PORT_SEQUENCE = cast(va.PORT_SEQUENCE as bigint) and v.voyage_id =? and sector_id = ? and va.port_sequence = ?\r\n" + 
			"";
	
	
	public static final String GET_ACTUAL_VOYAGE_DTL1 = " with VPP as ( "
			+ "select distinct vs.voyage_id, vp.pol, pod, vsd.vsl_voy_sch_dtl_rmks remark from voyage_pol_pod_seq vp "
			+ "inner join VSL_VOYAGE_SCHEDULE vs  on vp.voyage_id = vs.voyage_id "
			+ "inner join VSL_VOYAGE_SCHEDULE_DTL vsd  on vs.vsl_voyage_schedule_id = vsd.vsl_voyage_schedule_id and  vp.pol=vsd.port_code and vp.pod=vsd.end_port "
			+ "and vs.voyage_id =:voyageId1) "
			+ "select vp.from_port_id as startPort, vp.rotation_no rotationNo, vp.berth_hour berthingHour, vp.berth_min berthingMin,v.vessel_id as vesselcode,v.sector_id as sectorcode, " 
			+ "vp.stay_hrs as portHour, vp.stay_min as portMin, vp.stay_hrs_con as portStayContHour, " 
			+ "vp.steaming_hour as steamingHour, "
			+ "vp.steaming_min as steamingMin, vp.steaming_cont_hour as steamingContHour, " 
			+ "vp.to_port_id as endPort, round(vp.speed::numeric,2) as speed, to_char(va.Vessel_Arrived_Harbour,'dd/mm/yyyy hh24:mi') eta, to_char(va.berthed,'dd/mm/yyyy hh24:mi') etb," 
			+ "va.port_sequence as portSequence, (select remark from VPP where VPP.pol = vp.from_port_id and VPP.pod=vp.to_port_id limit 1) remark from voyage v,voyage_port vp, " 
			+ "VESSEL_ARRIVAL_HDR va  where v.voyage_id = vp.voyage_id and v.voyage_id = va.voyage_id and "
			+ "vp.from_port_id = va.to_port and vp.PORT_SEQUENCE = cast(va.PORT_SEQUENCE as bigint) and v.voyage_id =:voyageId2 and sector_id IN (:serviceList) and cast(va.port_sequence as int) = :portSeq";
	

	public static String getPlanVoyageDtl(String prevAndCrntVoyages, String lastVoyage, String sectorId){
	 String GET_PLAN_VOYAGE_DTL = "with VPP as ( "
				+ "select distinct vs.voyage_id, vp.pol, pod, vsd.vsl_voy_sch_dtl_rmks remark,vsd.sendmail,vsd.portisocode as poliso from voyage_pol_pod_seq vp "
				+ "inner join VSL_VOYAGE_SCHEDULE vs  on vp.voyage_id = vs.voyage_id "
				 + "inner join VSL_VOYAGE_SCHEDULE_DTL vsd  on vs.vsl_voyage_schedule_id = vsd.vsl_voyage_schedule_id "
				 + "and  vp.pol=vsd.port_code and vp.pod=vsd.end_port and  vp.voyage_id in ("+prevAndCrntVoyages+") AND vp.voyage_id not in (select distinct d.voyage_no from vessel_departure_hdr d where d.voyage_no in ("+prevAndCrntVoyages+") and d.voyage_no <> '"+lastVoyage+"')) " 
				 + "select   v.vessel_id  || '-' VesselCode, vp.voyage_id,   port_sequence as portSequence,  "
				 + "from_port_id as startPort,    to_char(eta,'dd/mm/yyyy hh24:mi') as eta, "
				 + "coalesce(berth_hour,0) berthingHour,coalesce(berth_min,0) berthingMin, "
				 + "stay_hrs as portHour,   stay_min as portMin,   stay_hrs_con as portStayContHour, "   
				 + "coalesce(to_char((eta  +interval '1h' * berth_hour   +interval '1h' * stay_hrs + interval '1m' * berth_min  + interval '1m' * stay_min), " 
				 + "'dd/mm/yyyy hh24:mi'),to_char (eta ,'dd/mm/yyyy hh24:mi'))  as ets, "
				 + "to_port_id as endPort,   vp.steaming_cont_hour as steamingContHour, "
				 + "vp.steaming_hour as steamingHour, "
				 + "vp.steaming_min as steamingMin, "
				 + "(with t as( "
			+ "select distinct distance,SECTOR_ID  from SECTOR_PORT sp where port_id=vp.from_port_id and to_port=vp.to_port_id and leg_dec=vp.leg_dec and SECTOR_ID=(select sector_id from voyage   where voyage_id =vp.voyage_id)  limit 1 ) " 
			+ "select  case when ((select distance from t) is null or (select count(*)from t) =0) then (select coalesce(distance,0)  from distance_master where from_port=vp.from_port_id and to_port=vp.to_port_id) else (select distance from t) end as distance) as distance, "
				 + "speed as speed, "
				 + "rotation_no as rotationNo,is_next_voyage as nextVoyage,out_value outValue,zone_value zoneValue,CASE \r\n" + 
				 "    WHEN leg_dec IS NULL OR leg_dec = '0' THEN '' \r\n" + 
				 "    ELSE leg_dec \r\n" + 
				 "END AS leg, "
				 + "(select  remark from VPP where VPP.voyage_id = vp.voyage_id and VPP.pol = vp.from_port_id and VPP.pod=vp.to_port_id limit 1 ) as remark, " 
				 +"			(select poliso  from VPP   where VPP.voyage_id = vp.voyage_id and VPP.pol = vp.from_port_id and VPP.pod = vp.to_port_id limit 1) as pol,\r\n" 					 
				 +"			(select sendmail  from VPP   where VPP.voyage_id = vp.voyage_id and VPP.pol = vp.from_port_id and VPP.pod = vp.to_port_id limit 1) as sendmail\r\n" 					 
				 + "from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				 + "where vp.voyage_id in ("+prevAndCrntVoyages+") " 
				 + "and (( vp.voyage_id <> '"+lastVoyage+"' and vp.voyage_id not in (select d.voyage_no from vessel_departure_hdr d where d.voyage_no in ("+prevAndCrntVoyages+")))) "
				 + "and vp.is_next_voyage = 'N'  and sector_id = '"+sectorId+"' and vp.voyage_id <> 'XPEUP-522N' "
				 + "order by eta::timestamp,cast(regexp_replace(substring(vp.voyage_id,position('-' in vp.voyage_id)+1), '[^\\d]', '', 'g') as int), port_sequence";
		return GET_PLAN_VOYAGE_DTL;
	}
	
	
	
	public static String getPlanVoyageDtl1() {
	    return "with VPP as ( "
	         + "select distinct vs.voyage_id, vp.pol, pod, vsd.vsl_voy_sch_dtl_rmks remark "
	         + "from voyage_pol_pod_seq vp "
	         + "inner join VSL_VOYAGE_SCHEDULE vs on vp.voyage_id = vs.voyage_id "
	         + "inner join VSL_VOYAGE_SCHEDULE_DTL vsd on vs.vsl_voyage_schedule_id = vsd.vsl_voyage_schedule_id "
	         + "   and vp.pol=vsd.port_code and vp.pod=vsd.end_port "
	         + "   and vp.voyage_id in (:prevAndCrntVoyages) "
	         + "   and vp.voyage_id not in (select distinct d.voyage_no from vessel_departure_hdr d where d.voyage_no in (:prevAndCrntVoyages) and d.voyage_no <> :lastVoyage) "
	         + ") "
	         + "select v.vessel_id || '-' VesselCode, vp.voyage_id, port_sequence as portSequence, "
	         + "from_port_id as startPort, to_char(eta,'dd/mm/yyyy hh24:mi') as eta, "
	         + "coalesce(berth_hour,0) berthingHour, coalesce(berth_min,0) berthingMin, "
	         + "stay_hrs as portHour, stay_min as portMin, stay_hrs_con as portStayContHour, "
	         + "coalesce(to_char((eta + interval '1h' * berth_hour + interval '1h' * stay_hrs + interval '1m' * berth_min + interval '1m' * stay_min), 'dd/mm/yyyy hh24:mi'), to_char(eta ,'dd/mm/yyyy hh24:mi')) as ets, "
	         + "to_port_id as endPort, vp.steaming_cont_hour as steamingContHour, vp.steaming_hour as steamingHour, vp.steaming_min as steamingMin, "
	         + "(with t as ( "
	         + "    select distinct distance, SECTOR_ID from SECTOR_PORT sp where port_id=vp.from_port_id and to_port=vp.to_port_id and leg_dec=vp.leg_dec and SECTOR_ID=(select sector_id from voyage where voyage_id = vp.voyage_id) limit 1 "
	         + ") select case when ((select distance from t) is null or (select count(*) from t) = 0) then (select coalesce(distance,0) from distance_master where from_port=vp.from_port_id and to_port=vp.to_port_id) else (select distance from t) end as distance) as distance, "
	         + "speed as speed, rotation_no as rotationNo, is_next_voyage as nextVoyage, out_value outValue, zone_value zoneValue, "
	         + "CASE WHEN leg_dec IS NULL OR leg_dec = '0' THEN '' ELSE leg_dec END AS leg, "
	         + "(select remark from VPP where VPP.voyage_id = vp.voyage_id and VPP.pol = vp.from_port_id and VPP.pod=vp.to_port_id limit 1) as remark "
	         + "from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
	         + "where vp.voyage_id in (:prevAndCrntVoyages) "
	         + "and ((vp.voyage_id <> :lastVoyage and vp.voyage_id not in (select d.voyage_no from vessel_departure_hdr d where d.voyage_no in (:prevAndCrntVoyages)))) "
	         + "and vp.is_next_voyage = 'N' "
	         + "and sector_id IN (:serviceList) "
	         + "and vp.voyage_id <> 'XPEUP-522N' "
	         + "order by eta::timestamp, cast(regexp_replace(substring(vp.voyage_id, position('-' in vp.voyage_id)+1), '[^\\d]', '', 'g') as int), port_sequence";
	}

	
	public static String getPlanLastVoyageDtl(String prevAndCrntVoyages, String lastVoyage){
		 String GET_PLAN_VOYAGE_DTL = "with VPP as ( "
					+ "select distinct vs.voyage_id, vp.pol, pod, vsd.vsl_voy_sch_dtl_rmks remark,vsd.sendmail,vsd.portisocode as poliso from voyage_pol_pod_seq vp "
					+ "inner join VSL_VOYAGE_SCHEDULE vs  on vp.voyage_id = vs.voyage_id "
					 + "inner join VSL_VOYAGE_SCHEDULE_DTL vsd  on vs.vsl_voyage_schedule_id = vsd.vsl_voyage_schedule_id "
					 + "and  vp.pol=vsd.port_code and vp.pod=vsd.end_port and  vp.voyage_id in ("+prevAndCrntVoyages+") AND vp.voyage_id not in (select distinct d.voyage_no from vessel_departure_hdr d where d.voyage_no in ("+prevAndCrntVoyages+") and d.voyage_no <> '"+lastVoyage+"')) " 
					 + "select   v.vessel_id  || '-' VesselCode, vp.voyage_id,   port_sequence as portSequence,  "
					 + "from_port_id as startPort,    to_char(eta,'dd/mm/yyyy hh24:mi') as eta, "
					 + "coalesce(berth_hour,0) berthingHour,coalesce(berth_min,0) berthingMin, "
					 + "stay_hrs as portHour,   stay_min as portMin,   stay_hrs_con as portStayContHour, "   
					 + "coalesce(to_char((eta  +interval '1h' * berth_hour   +interval '1h' * stay_hrs + interval '1m' * berth_min  + interval '1m' * stay_min), " 
					 + "'dd/mm/yyyy hh24:mi'),to_char (eta ,'dd/mm/yyyy hh24:mi'))  as ets, "
					 + "to_port_id as endPort,   vp.steaming_cont_hour as steamingContHour, "
					 + "vp.steaming_hour as steamingHour, "
					 + "vp.steaming_min as steamingMin, "
					 + "(with t as( "
					 + "select distinct distance,SECTOR_ID  from SECTOR_PORT sp where port_id=vp.from_port_id and to_port=vp.to_port_id and leg_dec=vp.leg_dec and  SECTOR_ID=(select sector_id from voyage   where voyage_id =vp.voyage_id) limit 1 ) "
					 + "select  case when ((select distance from t) is null or (select count(*)from t) =0) then (select coalesce(distance,0)  from distance_master where from_port=vp.from_port_id and to_port=vp.to_port_id) else (select distance from t) end as distance) as distance, "
					 + "speed as speed, "
					 + "rotation_no as rotationNo,is_next_voyage as nextVoyage,out_value outValue,zone_value zoneValue,CASE \r\n" + 
					 "    WHEN leg_dec IS NULL OR leg_dec = '0' THEN '' \r\n" + 
					 "    ELSE leg_dec \r\n" + 
					 "END AS leg, "
					 + "(select  remark from VPP where VPP.voyage_id = vp.voyage_id and VPP.pol = vp.from_port_id and VPP.pod=vp.to_port_id limit 1 ) as remark, " 
					 +"			(select poliso from VPP where VPP.voyage_id = vp.voyage_id and VPP.pol = vp.from_port_id and VPP.pod = vp.to_port_id limit 1) as pol, \r\n" 					 

					 +"			(select sendmail from VPP where VPP.voyage_id = vp.voyage_id and VPP.pol = vp.from_port_id and VPP.pod = vp.to_port_id limit 1) as sendmail \r\n" 					 
					 + "from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
					 + "where vp.voyage_id in ("+prevAndCrntVoyages+") " 
					 + "and ((vp.voyage_id = '"+lastVoyage+"' and port_sequence not in (select port_sequence::integer from vessel_departure_hdr where voyage_no = '"+lastVoyage+"')))"
					 + "and vp.is_next_voyage = 'N'  "
					 + "order by eta::timestamp ,cast(regexp_replace(substring(vp.voyage_id,position('-' in vp.voyage_id)+1), '[^\\d]', '', 'g') as int), port_sequence";
			return GET_PLAN_VOYAGE_DTL;
		}
		

	


	public static final String CHECK_VESSEL = "select " + "vessel_schedule_id " + "from " + "vessel_schedule " + "where " + "vessel_code=? and "
			+ "service_code=?";

	public static final String APPROVE_VESSEL = "update " + "vsl_voyage_schedule " + "set " + "approved_by=?," + "approved_dt=now()  " + "where "
			+ "vessel_schedule_id=? and (approved_by is null or approved_by = '')";

	public static final String GET_VOYAGE_LENGTH = "select " + "count(*) " + "from " + "vsl_voyage_schedule " + "where "
			+ "vessel_schedule_id in (select vessel_schedule_id from vessel_schedule where vessel_code=?)";

	public static final String GET_VOYAGE_DTL_LENGTH = "select " + "count(*) " + "from " + "vessel_schedule vs, " + "VSL_VOYAGE_SCHEDULE vvs, "
			+ "VSL_VOYAGE_SCHEDULE_DTL vvsd " + "where " + "vs.vessel_schedule_id = vvs.vessel_schedule_id and "
			+ "vvs.VSL_VOYAGE_SCHEDULE_ID = vvsd.VSL_VOYAGE_SCHEDULE_ID " + "and vs.VESSEL_CODE =? and vs.SERVICE_CODE =? ";

	public static final String GET_EMAIL_BANK_SERV_DTL = "select " + "email as emailId,countryCode,type_of_email as typeofMails  " + "from " + "email_bank_service " + "where sector_code=?";

	public static final String GET_VESSEL_SCHEDULE_ID_FOR_MAIL = "select " + "vessel_schedule_id " + "from " + "vessel_schedule "
			+ "where vessel_code=? and service_code =?";

	public static final String INSERT_EMAIL_BANK_SERVICE_LOG = "insert " + "into "
			+ "email_bank_service_log(vessel_schedule_id,sector_code,email,send_on,send_by) " + "values(?,?,?,now(),?)";

	public static final String GET_EMAIL_BANK_SERV_LOG_DTL = "select * from(" + "select " + "email " + "from " + "email_bank_service_log "
			+ "where sector_code=?  order by send_on desc ) temp limit 1";

	public static final String UPDATE_PUBLISH_STATUS = "update " + "vsl_voyage_schedule " + "set " + "published_by=?," + "published_dt=now() "
			+ "where " + "vessel_schedule_id=? and " + "approved_by is not null";

	public static final String SELECT_TERMINAL_FOR_PORT = "select   port_code terminalCode   from port_master where PORT_ISO_CODE='AEJEA'";

	public static final String SELECT_VESSEL_NAME_BY_VESSEL_CODE = "select " + "vessel_name " + "from " + "vessel_master " + "where "
			+ "vessel_code=?";

	public static final String DELETE_VSL_VOYAGE_SCHEDULE_DTL_FOR_VOYAGE = "delete " + "from " + "vsl_voyage_schedule_dtl " + "where "
			+ "vsl_voyage_schedule_id=?";

	public static final String SELECT_VSL_VOYAGE_SCH_BY_ID = " select voyage_id as voyageId from VSL_VOYAGE_SCHEDULE where vsl_voyage_schedule_id=?";

	public static final String SELECT_VSL_VOYAGE_SCH_DTL_BY_ID = "select   vs.vessel_schedule_id as vesselScheduleId, "
	        + "vvs.vsl_voyage_schedule_id as vesselVoyageScheduleId,   vvsd.VSL_VOYAGE_SCHEDULE_DTL_ID as vesselVoyageScheduleDtlId, "
	        + "vs.VESSEL_CODE as vesselCode,  vvs.APPROVED_BY as approvedBy,  vvs.PUBLISHED_BY as publishedBy,  vvs.VOYAGE_ID as voyageId, "
	        + "vvsd.PORT_CODE as startPort, to_char(vvsd.ETA,'dd/mm/yyyy hh24:mi') as eta,  vvsd.BERTH_HOUR as berthingHour,  vvsd.BERTH_MIN as berthingMin, "
	        + "vvsd.PORT_STAY_HOUR as portHour,  vvsd.PORT_STAY_MIN as portMin,  vvsd.END_PORT as endPort, "
	        + "vvsd.port_sequence as portSequence,  vvsd.DISTANCE as distance,  round(vvsd.SPEED::numeric,2) as speed,  vvsd.STEAMING_HOUR as steamingHour, "
	        + "vvsd.STEAMING_MIN as steamingMin,  vvsd.ROTATION_NO as rotationNo,   vvsd.VSL_VOY_SCH_DTL_RMKS as remark,"
	        + "is_hide as hidePortFlag, vvsd.sendmail as sendmail " 
	        + " from "
	        + "vessel_schedule vs,   VSL_VOYAGE_SCHEDULE vvs,   VSL_VOYAGE_SCHEDULE_DTL vvsd   where "
	        + "vs.vessel_schedule_id = vvs.vessel_schedule_id and   vvs.VSL_VOYAGE_SCHEDULE_ID = vvsd.VSL_VOYAGE_SCHEDULE_ID "
	        + "and  vvsd.VSL_VOYAGE_SCHEDULE_DTL_ID=?";

	public static final String SELECT_PORT_LIST = "select   vvs.VOYAGE_ID as voyageId, CASE WHEN p.unece IS NOT NULL THEN p.unece ELSE p.port_code end as startPort, "
			 + "case when p.mol_port_name is not null then p.mol_port_name else p.port_name end as portName, CASE WHEN p.unece IS NOT NULL THEN p.unece ELSE p.port_code end as locQualifier,  vvsd.END_PORT as endPort, to_char(vvsd.ETA,'yyyy-mm-dd hh24:mi') as eta, "  
			 + "vvsd.port_sequence as portSequence,(select to_char(bosp_dt,'yyyy-mm-dd hh24:mi') from vessel_departure_hdr vd "
			 + "where vd.voyage_no = vvs.voyage_id and vd.port_id = vvsd.port_code and cast(vd.port_sequence as bigint) = vvsd.port_sequence) departure_date, "
			 + "(select to_char(vessel_arrived_harbour,'yyyy-mm-dd hh24:mi') from vessel_arrival_hdr vd "
			 + "where vd.voyage_id = vvs.voyage_id and vd.to_port = vvsd.port_code and cast(vd.port_sequence as bigint) = vvsd.port_sequence) as aad, "
			 + "(select to_char(etd,'yyyy-mm-dd hh24:mi') from vessel_arrival_hdr vd "
			 + "where vd.voyage_id = vvs.voyage_id and vd.to_port = vvsd.port_code and cast(vd.port_sequence as int) = vvsd.port_sequence) as etd "
			 + "from  VSL_VOYAGE_SCHEDULE vvs,   VSL_VOYAGE_SCHEDULE_DTL vvsd ,port_master p where "  
			 + "vvs.VSL_VOYAGE_SCHEDULE_ID = vvsd.VSL_VOYAGE_SCHEDULE_ID "  
			 + "and p.port_code = vvsd.port_code "
			 + "and vvs.voyage_id =?  and is_hide='N' order by voyage_id, port_sequence ";
	
	public static final String SELECT_VOYAGE_LIST = " select distinct vs.VESSEL_CODE as vesselCode, vvs.VOYAGE_ID as voyageId, vm.vessel_name , vm.call_sign callSign, vm.imo_no imoNumber, vs.ves_sch_rmks remarks "
			 + "from vessel_schedule vs,   VSL_VOYAGE_SCHEDULE vvs,   VSL_VOYAGE_SCHEDULE_DTL vvsd, vessel_master vm   where  "
			 + "vs.vessel_schedule_id = vvs.vessel_schedule_id and   vvs.VSL_VOYAGE_SCHEDULE_ID = vvsd.VSL_VOYAGE_SCHEDULE_ID " 
			 + "and vm.vessel_code =  vs.vessel_code "
			 + "and vs.VESSEL_CODE =? and vs.SERVICE_CODE =? and is_hide='N' order by voyage_id";
	
	public static final String VESSEL_SERVICE_COUNT="select count(*) from vessel_service_master where vessel_code =? and sector_code=?";

	public static final String GET_SECTOR_PORTS = "select port_id from sector_port where sector_id =?";
	
	public static final String CHECK_VESSEL_CODE = "select count(*) from vessel_master where vessel_code=?";

	public static final String SELECT_LAST_ACTUAL_SEQ_ = "select count(*) from VESSEL_DEPARTURE_HDR where voyage_no = ?";
	
	public static final String UPDATE_PLAN_VOYAGE = "update voyage_port set from_port_id =:startport,portisocode =:pol,  "
			+ "eta =TO_TIMESTAMP(:eta, 'dd/mm/yyyy hh24:mi'), BERTH_HOUR=:berthhour, BERTH_MIN=:berthmin, stay_hrs=:porthour, stay_min=:portmin, "
			+ "SPEED=:speed, STEAMING_HOUR=:steamhour, STEAMING_MIN=:steammin,to_port_id=:endport, ROTATION_NO=:rotationno, out_value=:outvalue, zone_value=:zone, leg_dec=:legdesc "
			+ "where voyage_id =:voyageid and port_sequence=:portseq ";

	public static final String UPDATE_PLAN_VOYAGE_HDR_Sch_Strt_Dt = " update voyage set sch_start_date =TO_TIMESTAMP(:eta, 'dd/mm/yyyy hh24:mi') where voyage_id =:voyageid ";
	
	public static final String UPDATE_PLAN_VOYAGE_HDR_Sch_End_Dt = " update voyage set sch_end_date =TO_TIMESTAMP(:eta, 'dd/mm/yyyy hh24:mi') where voyage_id =:voyageid ";

	public static final String calculate_ets = " select to_char(((to_timestamp(?,'dd/mm/yyyy hh24:mi'))  + interval '1h' * (coalesce(?,0)) + interval '1h' * (coalesce(?,0)) + interval '1h' * (coalesce(?,0)) + interval '1h' * (coalesce(?,0)) + interval '1m' * (coalesce(?,0)) + interval '1m' * (coalesce(?,0)) + interval '1m' * (coalesce(?,0))),'dd/mm/yyyy hh24:mi') as ets  ";

	public static final String SELECT_PLAN_VOYAGE = "select voyage_id as voyageId, port_sequence as portSequence,portisocode as pol, from_port_id as startPort,to_char(eta,'dd/mm/yyyy hh24:mi') eta,BERTH_HOUR as berthingHour, BERTH_MIN berthingMin, "
			 + "stay_hrs as portHour,stay_min as portMin, SPEED as speed, STEAMING_HOUR as steamingHour, STEAMING_MIN as steamingMin, to_port_id as endPort,ROTATION_NO as rotationNo, stay_hrs_con portStayContHour, steaming_cont_hour steamingContHour, "
			 + "out_value as outValue, zone_value as zoneValue, leg_dec as leg from voyage_port vp where vp.voyage_id = ? and vp.port_sequence=?";

	public static final String SELECT_PLAN_VOYAGE_HDR = " select (select count(*) from voyage_port  where voyage_id=?) as countDtl, voyage_id as voyageId, vessel_id  as vesselCode,sector_id  as serviceId,to_char(sch_start_date,'dd/mm/yyyy hh24:mi') as schStartDate, to_char(sch_end_date,'dd/mm/yyyy hh24:mi') as schEndDate from voyage vp where voyage_id=? ";

	public static final String GET_PLAN_VOYAGE_DTL = "select " + "voyage_id as voyageId, " + "port_sequence as portSequence, "
			+ "from_port_id as fromPort, " + "(select distinct case when approved_by is not null then 'Y' else 'N' end "
			+ "from loading_summary where voyage_id=vp.voyage_id and POL=VP.FROM_PORT_ID  "
			+ "and cast(port_sequence as bigint)=vp.port_sequence and approved_by is not null) as loadingFlag," + "to_char(eta,'dd/mm/yyyy hh24:mi') as eta,"
			+ "coalesce(berth_hour,0) berthingHour,coalesce(berth_min,0) berthingMin, "
			+ "stay_hrs as portStayHour, " + "stay_min as portStayMin, " + "stay_hrs_con as portStayContHour, " + "etd as etd, "
			+ "to_port_id as toPort, "
			+ "portisocode as pol, "
			+ "(select distance from distance_master where from_port=vp.from_port_id and to_port=vp.to_port_id) as distance," + "speed as speed, "
			+ "rotation_no as rotationId,is_next_voyage as nextVoyage,out_value outValue,zone_value zoneValue,leg_dec leg " + "from voyage_port vp where vp.voyage_id=? and is_next_voyage='N' order by port_sequence ";
	
	public static final String DELETE_VOYAGE_PORT_DTL = "DELETE " + "FROM " + "VOYAGE_PORT " + "WHERE VOYAGE_ID=? and is_next_voyage='N'";

	
	public static final String SELECT_SCHEDULE_VOYAGE_LIST_MOBIL_SERV = " with schdtl as ( "
				+" select * from (select  vs.vessel_code vesselCode,  "
				+" v.vessel_name vesselName, vs.service_code serviceCode, "
				+" vsl.voyage_id voyageId,  "
				+" (SELECT to_char(MIN(eta),'dd/mm/yyyy hh24:mi') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id=vsl.vsl_voyage_schedule_id) schstartdate, "  
				+" (SELECT to_char(MAX(eta),'dd/mm/yyyy hh24:mi') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id=vsl.vsl_voyage_schedule_id) schenddate    "
				+" from vessel_schedule vs inner join "
				+" vsl_voyage_schedule vsl on vs.vessel_schedule_id=vsl.vessel_schedule_id "  
				+" inner join vessel_master v on v.vessel_code=vs.vessel_code  "
				+" inner join sector_master sm on sm.SECTOR_CODE = vs.SERVICE_CODE where vsl.approved_dt is not null "   
				+" ) temp  "
				+" where to_date(temp.schenddate,'dd/MM/yyyy') > now()::date " 
				+" order by to_date(schstartdate,'dd/mm/yyyy hh24:mi') desc), "
				+" schdtllist as ( select *, DENSE_RANK() OVER(PARTITION BY vesselCode,serviceCode ORDER BY to_date(schenddate,'dd/mm/yyyy hh24:mi') DESC) AS RowNum from schdtl ) "
				+" select vesselCode,vesselName,serviceCode,voyageId,schstartdate,schenddate from schdtllist where rownum=1 order by vesselCode " ;
	
	public static final String SELECT_YML_PORT_LIST = "select   vvs.VOYAGE_ID as voyageId, CASE WHEN p.unece IS NOT NULL THEN p.unece ELSE p.port_code end as startPort, " 
			 	+ "p.port_name as portName, vvsd.END_PORT as endPort, to_char(vvsd.ETA,'yyyy-mm-dd hh24:mi') as eta, "   
			 	+ "to_char(vd.bosp_dt,'yyyy-mm-dd hh24:mi') departure_date, to_char(vr.vessel_arrived_harbour,'yyyy-mm-dd hh24:mi') as aad, "
			 	+ "to_char(vr.etd,'yyyy-mm-dd hh24:mi') as etd,  to_char(vr.pilot_on_board,'yyyy-mm-dd hh24:mi') pilotOnBoard, to_char(vr.pilot_away,'yyyy-mm-dd hh24:mi') pilotOff, "
			 	+ "to_char(vr.berthed,'yyyy-mm-dd hh24:mi') atb "
			 	+ "from  VSL_VOYAGE_SCHEDULE vvs "
			 	+ "inner join VSL_VOYAGE_SCHEDULE_DTL vvsd on vvs.VSL_VOYAGE_SCHEDULE_ID = vvsd.VSL_VOYAGE_SCHEDULE_ID "   
			 	+ "inner join port_master p on p.port_code = vvsd.port_code "
			 	+ "left join vessel_arrival_hdr vr on  vr.voyage_id = vvs.voyage_id and vr.to_port = vvsd.port_code and cast(vr.port_sequence as int) = vvsd.port_sequence "
			 	+ "left join vessel_departure_hdr vd on vd.voyage_no = vvs.voyage_id and vd.port_id = vvsd.port_code and cast(vd.port_sequence as bigint) = vvsd.port_sequence "			 
			 	+ "where vvs.voyage_id =?  and is_hide='N' order by vvs.voyage_id, vvsd.port_sequence ";
	
	public static final String UPDATE_VOYAGE_SCHEDULE_DTL_RMK = "update VSL_VOYAGE_SCHEDULE_DTL set VSL_VOY_SCH_DTL_RMKS=?,portisocode=?,sendmail=? where vsl_voyage_schedule_id=(select vsl_voyage_schedule_id from VSL_VOYAGE_SCHEDULE where voyage_id=?) and  port_code=? and end_port=? and port_sequence=?";
	
	public static final String UPDATE_VOYAGE_SD_DTL_ActualVoy = "update VSL_VOYAGE_SCHEDULE_DTL set VSL_VOY_SCH_DTL_RMKS=?,portisocode=?,sendmail=? where vsl_voyage_schedule_id=(select vsl_voyage_schedule_id from VSL_VOYAGE_SCHEDULE where voyage_id=?) and  port_code=? and end_port=? and port_sequence=?";

	public static final String GET_SECTOR_COMAPNY = "select  s.sec_company_code " + "from sector_master s where  SECTOR_CODE=?";

	public static final String GET_VOYAGE_COUNT = "select count(*) from(select voyage_id from voyage  where voyage_id = ? union select voyage_no from booking_request_header  where voyage_no = ? )vt";

	public static final String GET_VOYAGE_GL_COUNT = " select count(*) from general_ledger where voyage_code =? ";
	
	public static final String EDI_TRSMR_LIST = " select distinct vs.VESSEL_CODE as vesselCode, vvs.VOYAGE_ID as voyageId, vm.vessel_name , vm.call_sign callSign, vm.imo_no imoNumber, vs.ves_sch_rmks remarks,vs.SERVICE_CODE serviceCode "
			 + "from vessel_schedule vs,   VSL_VOYAGE_SCHEDULE vvs,   VSL_VOYAGE_SCHEDULE_DTL vvsd, vessel_master vm   where  "
			 + "vs.vessel_schedule_id = vvs.vessel_schedule_id and   vvs.VSL_VOYAGE_SCHEDULE_ID = vvsd.VSL_VOYAGE_SCHEDULE_ID " 
			 + "and vm.vessel_code =  vs.vessel_code "
			 + "and vvs.VOYAGE_ID=? and is_hide='N' order by voyage_id";
	
	public static final String EDI_TRSMR_PORT_LIST = "select VOYAGE_ID as voyageId,startPort,startPort portname,dischargeport endport, to_char(ETA,'yyyy-mm-dd hh24:mi') eta, to_char(ets,'yyyy-mm-dd hh24:mi') departuredate, "
			+ " to_char(podarrival,'yyyy-mm-dd hh24:mi') podArrivalDate, to_char(podsailing,'yyyy-mm-dd hh24:mi') podsailingdate  from fn_schedule_edi(?) ";

	public static final String GET_VESSEL_LIST_SINGAPORE_USERS = " select vessel_Code as vesselCode ,vessel_Name as vesselName from  vessel_master vm where vessel_code in (select vessel_code from  vessel_service_master where sector_code in ('COSMOS','CSC','FAD','FAM','FMS','GALEX','SGS','SMX','FAS')) order by vessel_name asc ";

	public static final String SELECT_SCHEDULE_VOYAGE_LIST_SINGAPORE_SECTOR = "select * from (select vs.vessel_schedule_id vesselScheduleId," + "vs.vessel_code vesselCode, "
			+ "v.vessel_name vesselName," + "vs.service_code serviceCode, " + "vsl.vsl_voyage_schedule_id vesselVoyageScheduleId,"
			+ "vsl.voyage_id voyageId, " + "case " + "when vsl.published_by is not null then 'Published' "
			+ "when vsl.approved_by is not null then 'Approved' " + "else " + "'Pending' end as voyageStatus ," + "vs.ves_sch_rmks remark, "
			+ "case " + "when vsl.published_dt is not null then to_char(vsl.published_dt,'dd/mm/yyyy hh24:mi') " 
			+ "when vsl.approved_dt is not null then to_char(vsl.approved_dt,'dd/mm/yyyy hh24:mi') "
			+ "else " + "null end as dateOfStatus, "
		    + "(SELECT to_char(MIN(eta),'dd/mm/yyyy hh24:mi') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id=vsl.vsl_voyage_schedule_id) schstartdate, "
		    + "(SELECT to_char(MAX(eta),'dd/mm/yyyy hh24:mi') FROM vsl_voyage_schedule_dtl WHERE vsl_voyage_schedule_id=vsl.vsl_voyage_schedule_id) schenddate " 
			+ "from vessel_schedule vs inner join "
			+ "vsl_voyage_schedule vsl on vs.vessel_schedule_id=vsl.vessel_schedule_id "
			+ "inner join vessel_master v on v.vessel_code=vs.vessel_code " + "inner join sector_master sm on sm.SECTOR_CODE = vs.SERVICE_CODE "
			+ "inner join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = sm.sec_company_code and vs.service_code in ('COSMOS','CSC','FAD','FAM','FMS','GALEX','SGS','SMX','FAS') "
			+ " and ur.form_code = ? and ur.user_id = ? ) temp order by to_date(schstartdate,'dd/mm/yyyy hh24:mi') desc";
	
	
	public static final String GET_NON_IMR_SERVICE =
		    "select distinct vs.SECTOR_CODE AS sector " +
		    "from vessel_service_master vs " +
		    "join sector_master s on s.sector_code = vs.SECTOR_CODE " +
		    "join VIEW_USER_RIGHTS_FOR_LIST ur on s.sec_company_code = ur.company_code " +
		    "where upper(vs.SECTOR_CODE) <> 'IMR' " +
		    "order by vs.sector_code";
	
	
	

	public static final String getIMRbasedSchedule = " \r\n" + 
			"WITH cycle_voyage_map AS ( \r\n" + 
			"			 \r\n" + 
			"			    -- OWN voyages \r\n" + 
			"			    SELECT DISTINCT sgv.gfs_voyage AS voyageid, sd.gfs_cycle AS cycle \r\n" + 
			"			    FROM swap_master_gfs_voyage_det sgv \r\n" + 
			"			    JOIN swap_declar_gfs sd  \r\n" + 
			"			      ON sd.swap_id = sgv.swap_id \r\n" + 
			"			     AND sd.dec_gfs_ves_id = sgv.dec_gfs_ves_id \r\n" + 
			"			     AND sd.gfs_cycle = sgv.dec_gfs_voy_id        \r\n" + 
			"			    WHERE sd.gfs_sector IN (:serviceList)  \r\n" + 
			"			      AND sd.gfs_vessel IN (:vesselList) \r\n" + 
			"			      AND sd.gfs_cycle IN (:cycleList)\r\n" + 
			"			 \r\n" + 
			"			    UNION \r\n" + 
			"			 \r\n" + 
			"			    -- Partner voyages \r\n" + 
			"			    SELECT DISTINCT sgv.non_gfs_voyage AS voyageid, sd.non_gfs_cycle AS cycle \r\n" + 
			"			    FROM swap_master_partner_voyage_det sgv \r\n" + 
			"			    JOIN swap_declar_partner sd \r\n" + 
			"			      ON sd.swap_id = sgv.swap_id \r\n" + 
			"			     AND sd.dec_non_gfs_ves_id = sgv.dec_non_gfs_ves_id \r\n" + 
			"			     AND sd.non_gfs_cycle = sgv.dec_non_gfs_voy_id       \r\n" + 
			"			    WHERE sd.non_gfs_sector IN (:serviceList) \r\n" + 
			"			      AND sd.non_gfs_vessel IN (:vesselList) \r\n" + 
			"			      AND sd.non_gfs_cycle IN (:cycleList)\r\n" + 
			"			), \r\n" + 
			"			 \r\n" + 
			"			schedule_voyages_combined AS ( \r\n" + 
			"			 \r\n" + 
			"			    -- ================= OWN VOYAGE ================= \r\n" + 
			"			    SELECT  \r\n" + 
			"			        cvm.cycle, \r\n" + 
			"			        v.sector_id AS serviceCode,  \r\n" + 
			"			        SUBSTRING(vp.voyage_id FROM 1 FOR 4) AS vesselCode, \r\n" + 
			"			        vm.vessel_name AS vesselName, 'VOYAGE_PORT' AS sourceType, \r\n" + 
			"					CAST(NULL AS varchar) AS vesselVoyageScheduleDtlId, "+
			"			        vp.voyage_id AS voyageId, \r\n" + 
			"			        vp.from_port_id AS startPort, \r\n" + 
			"			        CASE WHEN vp.leg_dec = '0' THEN '' ELSE vp.leg_dec END AS leg, \r\n" + 
			"			        vp.rotation_no AS rotationNo, \r\n" + 
			"			 \r\n" + 
			"			        -- 🔥 ETA PRIORITY LOGIC \r\n" + 
			"			        COALESCE(vah.vessel_arrived_harbour, vp.eta) AS ETA, \r\n" + 
			"			 \r\n" + 
			"        COALESCE(vp.berth_hour, 0)::text AS berthingHour, \r\n" + 
		    "        COALESCE(vp.berth_min, 0)::text AS berthingMin, \r\n" + 
		    "        COALESCE(vp.stay_hrs, 0)::text AS portHour, \r\n" + 
		    "        COALESCE(vp.stay_min, 0)::text AS portMin, \r\n" + 
		    "        COALESCE(vp.steaming_hour, 0)::text AS steamingHour, \r\n" + 
		    "        COALESCE(vp.steaming_min, 0)::text AS steamingMin, \r\n" +
			
			"			        -- ETB \r\n" + 
			"			        COALESCE(vah.vessel_arrived_harbour, vp.eta) \r\n" + 
			"			          + (COALESCE(vp.berth_hour,0) || ' hour')::interval \r\n" + 
			"			          + (COALESCE(vp.berth_min,0) || ' minute')::interval \r\n" + 
			"			          AS ETB, \r\n" + 
			"			 \r\n" + 
			"			        -- ETD \r\n" + 
			"			        COALESCE(vah.vessel_arrived_harbour, vp.eta) \r\n" + 
			"			          + (COALESCE(vp.berth_hour,0) || ' hour')::interval \r\n" + 
			"			          + (COALESCE(vp.berth_min,0) || ' minute')::interval \r\n" + 
			"			          + (COALESCE(vp.stay_hrs,0) || ' hour')::interval \r\n" + 
			"			          + (COALESCE(vp.stay_min,0) || ' minute')::interval \r\n" + 
			"			          AS ETS, \r\n" + 
			"			 \r\n" + 
			"			        vp.port_sequence, \r\n" + 
			"			        vp.voyage_remarks AS remark, \r\n" + 
			"			        pm.port_iso_code AS PORTISO, \r\n" + 
			"			          CASE  \r\n" + 
			"			        WHEN vah.voyage_id IS NOT NULL THEN 'actualVoyage' \r\n" + 
			"			        ELSE NULL \r\n" + 
			"			    END AS voyageFlag \r\n" + 
			"			 \r\n" + 
			"			    FROM cycle_voyage_map cvm \r\n" + 
			"			    JOIN voyage_port vp  \r\n" + 
			"			         ON cvm.voyageid = vp.voyage_id \r\n" + 
			"			    LEFT JOIN vessel_arrival_hdr vah \r\n" + 
			"			         ON vah.voyage_id = vp.voyage_id \r\n" + 
			"			        AND vah.to_port = vp.from_port_id \r\n" + 
			"			    JOIN vessel_master vm  \r\n" + 
			"			         ON SUBSTRING(vp.voyage_id FROM 1 FOR 4) = vm.vessel_code \r\n" + 
			"			    JOIN voyage v  \r\n" + 
			"			         ON vp.voyage_id = v.voyage_id \r\n" + 
			"			    INNER JOIN port_master pm  \r\n" + 
			"			         ON pm.port_code = vp.from_port_id \r\n" + 
			"			    WHERE vp.is_next_voyage = 'N' \r\n" + 
			"			 \r\n" + 
			"			    UNION ALL \r\n" + 
			"			 \r\n" + 
			"			    -- ================= PARTNER VOYAGE ================= \r\n" + 
			"			    SELECT  \r\n" + 
			"			        cvm.cycle, \r\n" + 
			"			        vs.service_code AS serviceCode,  \r\n" + 
			"			        vs.vessel_code AS vesselCode, \r\n" + 
			"			        vm.vessel_name AS vesselName, 'VSL_SCHEDULE' AS sourceType, \r\n" +
			"					vvsd.vsl_voyage_schedule_dtl_id ::text as vesselVoyageScheduleDtlId, "+
			"			        vvs.voyage_id AS voyageId, \r\n" + 
			"			        vvsd.port_code AS startPort, \r\n" + 
			"			        CASE WHEN vvsd.leg_dec = '0' THEN '' ELSE vvsd.leg_dec END AS leg, \r\n" + 
			"			        vvsd.rotation_no, \r\n" + 
			"			 \r\n" + 
			"			        -- 🔥 ETA PRIORITY LOGIC \r\n" + 
			"			        COALESCE(vah.vessel_arrived_harbour, vvsd.eta) AS ETA, \r\n" + 
			"			 \r\n" + 
			
			"        COALESCE(vvsd.berth_hour, 0)::text AS berthingHour, \r\n" + 
			"        COALESCE(vvsd.berth_min, 0)::text AS berthingMin, \r\n" + 
			"        COALESCE(vvsd.port_stay_hour, 0)::text AS portHour, \r\n" + 
			"        COALESCE(vvsd.port_stay_min, 0)::text AS portMin, \r\n" + 
			"        COALESCE(vvsd.steaming_hour, 0)::text AS steamingHour, \r\n" + 
			"        COALESCE(vvsd.steaming_min, 0)::text AS steamingMin, \r\n" +
						
			"			        -- ETB \r\n" + 
			"			        COALESCE(vah.vessel_arrived_harbour, vvsd.eta) \r\n" + 
			"			          + (COALESCE(vvsd.berth_hour,0) || ' hour')::interval \r\n" + 
			"			          + (COALESCE(vvsd.berth_min,0) || ' minute')::interval \r\n" + 
			"			          AS ETB, \r\n" + 
			"			 \r\n" + 
			"			        -- ETD \r\n" + 
			"			        COALESCE(vah.vessel_arrived_harbour, vvsd.eta) \r\n" + 
			"			          + (COALESCE(vvsd.berth_hour,0) || ' hour')::interval \r\n" + 
			"			          + (COALESCE(vvsd.berth_min,0) || ' minute')::interval \r\n" + 
			"			          + (COALESCE(vvsd.port_stay_hour,0) || ' hour')::interval \r\n" + 
			"			          + (COALESCE(vvsd.port_stay_min,0) || ' minute')::interval \r\n" + 
			"			          AS ETS, \r\n" + 
			"			 \r\n" + 
			"			        vvsd.port_sequence, \r\n" + 
			"			        vvsd.vsl_voy_sch_dtl_rmks AS remark, \r\n" + 
			"			        pm.port_iso_code AS PORTISO, \r\n" + 
			"			        CASE  \r\n" + 
			"			   WHEN vah.voyage_id IS NOT NULL THEN 'actualVoyage' \r\n" + 
			"			   ELSE NULL \r\n" + 
			"			END AS voyageFlag \r\n" + 
			"			 \r\n" + 
			"			    FROM cycle_voyage_map cvm \r\n" + 
			"			    JOIN vsl_voyage_schedule vvs  \r\n" + 
			"			         ON cvm.voyageid = vvs.voyage_id \r\n" + 
			"			    JOIN vessel_schedule vs  \r\n" + 
			"			         ON vs.vessel_schedule_id = vvs.vessel_schedule_id \r\n" + 
			"			    JOIN vsl_voyage_schedule_dtl vvsd  \r\n" + 
			"			         ON vvs.vsl_voyage_schedule_id = vvsd.vsl_voyage_schedule_id \r\n" + 
			"			    LEFT JOIN vessel_arrival_hdr vah \r\n" + 
			"			         ON vah.voyage_id = vvs.voyage_id \r\n" + 
			"			        AND vah.to_port = vvsd.port_code \r\n" + 
			"			    JOIN vessel_master vm  \r\n" + 
			"			         ON vs.vessel_code = vm.vessel_code \r\n" + 
			"			    INNER JOIN port_master pm  \r\n" + 
			"			         ON pm.port_code = vvsd.port_code \r\n" + 
			"			    WHERE NOT EXISTS ( \r\n" + 
			"			        SELECT 1  \r\n" + 
			"			        FROM voyage_port vp   \r\n" + 
			"			        WHERE vvs.voyage_id = vp.voyage_id \r\n" + 
			"			    ) \r\n" + 
			"			) \r\n" + 
			"			 \r\n" + 
			"			SELECT * \r\n" + 
			"			FROM schedule_voyages_combined \r\n" + 
			"			ORDER BY  \r\n" + 
			"			    cycle ASC, \r\n" + 
			"  		 	array_position(\r\n" + 
			"    		string_to_array(CAST(:vesselOrder AS text), ','),\r\n" + 
			"   	 	vesselCode), "+
			"			    voyageId ASC, \r\n" + 
			"			    port_sequence ASC ";
	
	
}
