package com.feedertech.operations.report.portschedules;

public class PortschedulesReportQueryUtil {
	
	
	//public static String VIEW_LIST = "select * from vw_get_portwise_schedule(?, ?, ?,?,?)";
	
	
	public static String VIEW_LIST =""
	+ "select * from vw_get_portwise_schedule(?,?,?, ?,?)";
	/*public static String VIEW_LIST = 	""
			+ "with a as(select * from ( "
			+ "												 select v.vessel_id as vesselCode, sector_id  as serviceCode,v.voyage_id as voyageId,vp.from_port_id as startPort, coalesce(vp.rotation_no,'-') rotationNo, vp.to_port_id as endPort, to_char(nvl_tmpstmp(va.Vessel_Arrived_Harbour,vp.eta),'dd/mm/yyyy hh24:mi') as eta, to_char(nvl_tmpstmp(va.berthed, nvl_tmpstmp(eta  +interval '1h' * berth_hour + interval '1m' * berth_min, eta ) ),'dd/mm/yyyy hh24:mi') as etb, to_char(nvl_tmpstmp(vd.bosp_dt, nvl_tmpstmp((eta  +interval '1h' * berth_hour   +interval '1h' * stay_hrs + interval '1m' * berth_min  + interval '1m' * stay_min),vp.eta) ),'dd/mm/yyyy hh24:mi') as ets, vp.port_sequence::text as portSequence, '-' remark, coalesce(vp.leg_dec,'-') as leg,a.activity_code||'-'||a.activity_name as activityname "
			+ "												 from voyage v "
			+ "												 inner join voyage_port vp on v.voyage_id = vp.voyage_id "
			+ "												 left join activity_master a on a.activity_code=v.activity_code "
			+ "												 left join VESSEL_ARRIVAL_HDR va on va.voyage_id=vp.voyage_id and va.to_port=vp.from_port_id and va.port_sequence::int=vp.port_sequence "
			+ "												 left join VESSEL_DEPARTURE_HDR vd on vd.voyage_no=vp.voyage_id and vd.port_id=vp.from_port_id and vd.port_sequence::int=vp.port_sequence "
			+ "												 left join vendor_master vm on vm.vendor_code=(select owners from vessel_master where vessel_code=v.vessel_id) "
			+ "												 where (vp.from_port_id in (?) and vp.to_port_id in (?) ) and  v.voyage_id in (select distinct voyage_id from voyage_port "
			+ "												 where (vp.from_port_id in (?) and vp.to_port_id in (?) )  ) and to_port_id is not null and is_next_voyage='N' "
			+ "												 union "
			+ "												 select vs.vessel_code as vesselCode, vs.service_code  as serviceCode,vvs.voyage_id as voyageId,vvsd.port_code as startPort, coalesce(vvsd.rotation_no,'-') rotationNo, vvsd.end_port as endPort, to_char(vvsd.eta,'dd/mm/yyyy hh24:mi') eta, coalesce(to_char(eta  +interval '1h' * berth_hour + interval '1m' * berth_min,'dd/mm/yyyy hh24:mi'),to_char (eta ,'dd/mm/yyyy hh24:mi')) etb,  coalesce(to_char((eta  +interval '1h' * berth_hour   +interval '1h' * port_stay_hour + interval '1m' * berth_min + interval '1m' * port_stay_min), 'dd/mm/yyyy hh24:mi'),to_char (eta ,'dd/mm/yyyy hh24:mi'))  as ets, vvsd.port_sequence::text as portSequence, coalesce(vvsd.vsl_voy_sch_dtl_rmks,'-') remark , coalesce(vvsd.leg_dec,'-') as leg,a.activity_code||'-'||a.activity_name as activityname "
			+ "												 from vessel_schedule vs "
			+ "												 inner join vsl_voyage_schedule vvs on vvs.vessel_schedule_id=vs.vessel_schedule_id "
			+ "												   left join voyage v on v.voyage_id=vvs.voyage_id "
			+ "												  left join activity_master a on a.activity_code=v.activity_code "
			+ "												 inner join vsl_voyage_schedule_dtl vvsd on vvsd.vsl_voyage_schedule_id=vvs.vsl_voyage_schedule_id "
			+ "												 where vvsd.vsl_voyage_schedule_id in (select distinct vsl_voyage_schedule_id from vsl_voyage_schedule_dtl where  vvsd.eta>=(select date_trunc('month', current_date)) and (vvsd.port_code in (?) and  vvsd.end_port in (?)  )  and vvs.voyage_id not in (select distinct v.voyage_id from voyage v inner join voyage_port vp on v.voyage_id = vp.voyage_id "
			+ "												 left join vendor_master vm on vm.vendor_code=(select owners from vessel_master where vessel_code=v.vessel_id) "
			+ "												 where  (vp.from_port_id in (?) and vp.to_port_id in (?) ))) "
			+ "												 ) x ), "
			+ "previous_records as ( "
			+ "select * from a where (eta::date <= TO_DATE(?, 'DD/MM/YYYY') AND ets::date <= TO_DATE(?, 'DD/MM/YYYY')) ORDER BY eta DESC LIMIT 2 "
			+ ") "
			+ "select *,eta::date as eta1 from previous_records "
			+ "UNION ALL "
			+ "select *,eta::date as eta1 from a where (eta::date >= TO_DATE(?, 'DD/MM/YYYY') AND ets::date >= TO_DATE(?, 'DD/MM/YYYY')) order by eta1 asc";*/
	
	
	public static String VIEW_LIST_POL=	""
			+ "with a as(select * from ( "
			+ "												 select v.vessel_id as vesselCode, sector_id  as serviceCode,v.voyage_id as voyageId,vp.from_port_id as startPort, coalesce(vp.rotation_no,'-') rotationNo, vp.to_port_id as endPort, to_char(nvl_tmpstmp(va.Vessel_Arrived_Harbour,vp.eta),'dd/mm/yyyy hh24:mi') as eta, to_char(nvl_tmpstmp(va.berthed, nvl_tmpstmp(eta  +interval '1h' * berth_hour + interval '1m' * berth_min, eta ) ),'dd/mm/yyyy hh24:mi') as etb, to_char(nvl_tmpstmp(vd.bosp_dt, nvl_tmpstmp((eta  +interval '1h' * berth_hour   +interval '1h' * stay_hrs + interval '1m' * berth_min  + interval '1m' * stay_min),vp.eta) ),'dd/mm/yyyy hh24:mi') as ets, vp.port_sequence::text as portSequence, '-' remark, coalesce(vp.leg_dec,'-') as leg,a.activity_code||'-'||a.activity_name as activityname "
			+ "												 from voyage v "
			+ "												 inner join voyage_port vp on v.voyage_id = vp.voyage_id "
			+ "												 left join activity_master a on a.activity_code=v.activity_code "
			+ "												 left join VESSEL_ARRIVAL_HDR va on va.voyage_id=vp.voyage_id and va.to_port=vp.from_port_id and va.port_sequence::int=vp.port_sequence "
			+ "												 left join VESSEL_DEPARTURE_HDR vd on vd.voyage_no=vp.voyage_id and vd.port_id=vp.from_port_id and vd.port_sequence::int=vp.port_sequence "
			+ "												 left join vendor_master vm on vm.vendor_code=(select owners from vessel_master where vessel_code=v.vessel_id) "
			+ "												 where (vp.from_port_id in (?) ) and  v.voyage_id in (select distinct voyage_id from voyage_port "
			+ "												 where (vp.from_port_id in (?) )  ) and to_port_id is not null and is_next_voyage='N' "
			+ "												 union "
			+ "												 select vs.vessel_code as vesselCode, vs.service_code  as serviceCode,vvs.voyage_id as voyageId,vvsd.port_code as startPort, coalesce(vvsd.rotation_no,'-') rotationNo, vvsd.end_port as endPort, to_char(vvsd.eta,'dd/mm/yyyy hh24:mi') eta, coalesce(to_char(eta  +interval '1h' * berth_hour + interval '1m' * berth_min,'dd/mm/yyyy hh24:mi'),to_char (eta ,'dd/mm/yyyy hh24:mi')) etb,  coalesce(to_char((eta  +interval '1h' * berth_hour   +interval '1h' * port_stay_hour + interval '1m' * berth_min + interval '1m' * port_stay_min), 'dd/mm/yyyy hh24:mi'),to_char (eta ,'dd/mm/yyyy hh24:mi'))  as ets, vvsd.port_sequence::text as portSequence, coalesce(vvsd.vsl_voy_sch_dtl_rmks,'-') remark , coalesce(vvsd.leg_dec,'-') as leg,a.activity_code||'-'||a.activity_name as activityname "
			+ "												 from vessel_schedule vs "
			+ "												 inner join vsl_voyage_schedule vvs on vvs.vessel_schedule_id=vs.vessel_schedule_id "
			+ "												   left join voyage v on v.voyage_id=vvs.voyage_id "
			+ "												  left join activity_master a on a.activity_code=v.activity_code "
			+ "												 inner join vsl_voyage_schedule_dtl vvsd on vvsd.vsl_voyage_schedule_id=vvs.vsl_voyage_schedule_id "
			+ "												 where vvsd.vsl_voyage_schedule_id in (select distinct vsl_voyage_schedule_id from vsl_voyage_schedule_dtl where  vvsd.eta>=(select date_trunc('month', current_date)) and (vvsd.port_code in (?)  )  and vvs.voyage_id not in (select distinct v.voyage_id from voyage v inner join voyage_port vp on v.voyage_id = vp.voyage_id "
			+ "												 left join vendor_master vm on vm.vendor_code=(select owners from vessel_master where vessel_code=v.vessel_id) "
			+ "												 where  (vp.from_port_id in (?)  ))) "
			+ "												 ) x ), "
			+ "previous_records as ( "
			+ "select * from a where (eta::date <= TO_DATE(?, 'DD/MM/YYYY') AND ets::date <= TO_DATE(?, 'DD/MM/YYYY')) ORDER BY eta DESC LIMIT 2 "
			+ ") "
			+ "select *,eta::date as eta1 from previous_records "
			+ "UNION ALL "
			+ "select *,eta::date as eta1 from a where (eta::date >= TO_DATE(?, 'DD/MM/YYYY') AND ets::date >= TO_DATE(?, 'DD/MM/YYYY')) order by eta1 asc";
	
	public static String VIEW_LIST_POD=""
			+ "with a as(select * from ( "
			+ "												 select v.vessel_id as vesselCode, sector_id  as serviceCode,v.voyage_id as voyageId,vp.from_port_id as startPort, coalesce(vp.rotation_no,'-') rotationNo, vp.to_port_id as endPort, to_char(nvl_tmpstmp(va.Vessel_Arrived_Harbour,vp.eta),'dd/mm/yyyy hh24:mi') as eta, to_char(nvl_tmpstmp(va.berthed, nvl_tmpstmp(eta  +interval '1h' * berth_hour + interval '1m' * berth_min, eta ) ),'dd/mm/yyyy hh24:mi') as etb, to_char(nvl_tmpstmp(vd.bosp_dt, nvl_tmpstmp((eta  +interval '1h' * berth_hour   +interval '1h' * stay_hrs + interval '1m' * berth_min  + interval '1m' * stay_min),vp.eta) ),'dd/mm/yyyy hh24:mi') as ets, vp.port_sequence::text as portSequence, '-' remark, coalesce(vp.leg_dec,'-') as leg,a.activity_code||'-'||a.activity_name as activityname "
			+ "												 from voyage v "
			+ "												 inner join voyage_port vp on v.voyage_id = vp.voyage_id "
			+ "												 left join activity_master a on a.activity_code=v.activity_code "
			+ "												 left join VESSEL_ARRIVAL_HDR va on va.voyage_id=vp.voyage_id and va.to_port=vp.from_port_id and va.port_sequence::int=vp.port_sequence "
			+ "												 left join VESSEL_DEPARTURE_HDR vd on vd.voyage_no=vp.voyage_id and vd.port_id=vp.from_port_id and vd.port_sequence::int=vp.port_sequence "
			+ "												 left join vendor_master vm on vm.vendor_code=(select owners from vessel_master where vessel_code=v.vessel_id) "
			+ "												 where (vp.to_port_id in (?) ) and  v.voyage_id in (select distinct voyage_id from voyage_port "
			+ "												 where (vp.to_port_id in (?) )  ) and to_port_id is not null and is_next_voyage='N' "
			+ "												 union "
			+ "												 select vs.vessel_code as vesselCode, vs.service_code  as serviceCode,vvs.voyage_id as voyageId,vvsd.port_code as startPort, coalesce(vvsd.rotation_no,'-') rotationNo, vvsd.end_port as endPort, to_char(vvsd.eta,'dd/mm/yyyy hh24:mi') eta, coalesce(to_char(eta  +interval '1h' * berth_hour + interval '1m' * berth_min,'dd/mm/yyyy hh24:mi'),to_char (eta ,'dd/mm/yyyy hh24:mi')) etb,  coalesce(to_char((eta  +interval '1h' * berth_hour   +interval '1h' * port_stay_hour + interval '1m' * berth_min + interval '1m' * port_stay_min), 'dd/mm/yyyy hh24:mi'),to_char (eta ,'dd/mm/yyyy hh24:mi'))  as ets, vvsd.port_sequence::text as portSequence, coalesce(vvsd.vsl_voy_sch_dtl_rmks,'-') remark , coalesce(vvsd.leg_dec,'-') as leg,a.activity_code||'-'||a.activity_name as activityname "
			+ "												 from vessel_schedule vs "
			+ "												 inner join vsl_voyage_schedule vvs on vvs.vessel_schedule_id=vs.vessel_schedule_id "
			+ "												   left join voyage v on v.voyage_id=vvs.voyage_id "
			+ "												  left join activity_master a on a.activity_code=v.activity_code "
			+ "												 inner join vsl_voyage_schedule_dtl vvsd on vvsd.vsl_voyage_schedule_id=vvs.vsl_voyage_schedule_id "
			+ "												 where vvsd.vsl_voyage_schedule_id in (select distinct vsl_voyage_schedule_id from vsl_voyage_schedule_dtl where  vvsd.eta>=(select date_trunc('month', current_date)) and (vvsd.end_port in (?)  )  and vvs.voyage_id not in (select distinct v.voyage_id from voyage v inner join voyage_port vp on v.voyage_id = vp.voyage_id "
			+ "												 left join vendor_master vm on vm.vendor_code=(select owners from vessel_master where vessel_code=v.vessel_id) "
			+ "												 where  (vp.to_port_id in (?)  ))) "
			+ "												 ) x ), "
			+ "previous_records as ( "
			+ "select * from a where (eta::date <= TO_DATE(?, 'DD/MM/YYYY') AND ets::date <= TO_DATE(?, 'DD/MM/YYYY')) ORDER BY eta DESC LIMIT 2 "
			+ ") "
			+ "select *,eta::date as eta1 from previous_records "
			+ "UNION ALL "
			+ "select *,eta::date as eta1 from a where (eta::date >= TO_DATE(?, 'DD/MM/YYYY') AND ets::date >= TO_DATE(?, 'DD/MM/YYYY')) order by eta1 asc";
	



}
