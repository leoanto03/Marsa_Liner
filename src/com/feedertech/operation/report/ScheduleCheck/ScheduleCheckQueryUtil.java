package com.feedertech.operation.report.ScheduleCheck;

public class ScheduleCheckQueryUtil {

	public final static String get_details(String dateCondition, String dateSchedCondition, String portCondition, String portSchedCondition) {
		return "  select * from ( "
				+ " with loadCount as (select count (*) countLoad,port_sequence,pol,voyage_id from loading_summary  where voyage_id in ( select vp.voyage_id from voyage_port vp where 1=1 "+dateCondition+" and 1=1 "+portCondition+") group by port_sequence,pol,voyage_id), "
				+ "  loadApprCount as (select count (*) countLoadAppr,port_sequence,pol,voyage_id from loading_summary ls  where ls.approved_by is not null and ls.approved_dt is not null and ls.voyage_id in ( select vp.voyage_id from voyage_port vp where  1=1 "+dateCondition+" and 1=1 "+portCondition+") group by port_sequence,pol,voyage_id) "
				+ " select v.vessel_id as vessel, vm2.imo_no as vesselIMO,sector_id  as sector, v.voyage_id as voyage,vp.from_port_id as startPort, vp.rotation_no rotationNo, "
				+ " vp.to_port_id as endPort,  to_char(nvl_tmpstmp(va.Vessel_Arrived_Harbour,vp.eta),'dd/mm/yyyy hh24:mi') as eta, 	to_char(nvl_tmpstmp(va.berthed, nvl_tmpstmp(eta  +interval '1h' * berth_hour + interval '1m' * berth_min, eta ) ),'dd/mm/yyyy hh24:mi') as etb, "
				+ " to_char(nvl_tmpstmp(vd.bosp_dt, nvl_tmpstmp((eta  +interval '1h' * berth_hour   +interval '1h' * stay_hrs + interval '1m' * berth_min  + interval '1m' * stay_min),vp.eta) ),'dd/mm/yyyy hh24:mi') as ets, "
				+ " vp.port_sequence::text as portSequence, '' remark,v.vessel_optr as operator, "
				//+ " case when ((select count(*) from loading_summary  where port_sequence=vp.PORT_SEQUENCE::text and pol=vp.from_port_id and voyage_id =v.voyage_id)>0) then 'Y' else 'N' end as loadingsAva, "
				//+ " (select count(*) from loading_summary  where port_sequence=vp.PORT_SEQUENCE::text and pol=vp.from_port_id and voyage_id =v.voyage_id) as loadingsCount, case when ((select count(*) from loading_summary  where port_sequence=vp.PORT_SEQUENCE::text "
				//+ " and pol=vp.from_port_id and voyage_id =v.voyage_id)>0 and ((select count(*) from loading_summary  where port_sequence=vp.PORT_SEQUENCE::text and pol=vp.from_port_id and voyage_id =v.voyage_id)= (select count(*) from loading_summary "
				//+ " where approved_by  is not null and approved_dt is not null and port_sequence=vp.PORT_SEQUENCE::text and pol=vp.from_port_id and voyage_id =v.voyage_id))) then 'Y' else 'N' end as loadingsApprv, (select count(*) from loading_summary "
				//+ " where approved_by  is not null and approved_dt is not null and port_sequence=vp.PORT_SEQUENCE::text and pol=vp.from_port_id and voyage_id =v.voyage_id) as loadingsApprvCount, "
				+ " case when (coalesce(lc.countLoad,0)>0) then 'Y' else 'N' end as loadingsAva, coalesce(lac.countLoadAppr,0) as loadingsCount, case when (coalesce(lc.countLoad,0)>0 and (coalesce(lc.countLoad,0)= coalesce(lac.countLoadAppr,0))) then 'Y' else 'N' end as loadingsApprv, (coalesce(lac.countLoadAppr,0)) as loadingsApprvCount, "
				+ " pm.port_name as portName "
				+ " from voyage v "
				+ " inner join voyage_port vp on v.voyage_id = vp.voyage_id "
				+ " left join vessel_master vm2 on vm2.vessel_code =v.vessel_id "
				+ " left join vendor_master vm on vm.vendor_code=vm2.owners "
				+ " left join port_master pm on pm.port_code=vp.from_port_id "
				+ " left join VESSEL_ARRIVAL_HDR va on va.voyage_id=vp.voyage_id and va.to_port=vp.from_port_id and va.port_sequence::int=vp.port_sequence "
				+ " left join VESSEL_DEPARTURE_HDR vd on vd.voyage_no=vp.voyage_id and vd.port_id=vp.from_port_id and vd.port_sequence::int=vp.port_sequence "
				+ " left join loadcount lc on lc.voyage_id =v.voyage_id and lc.port_sequence=vp.PORT_SEQUENCE::text and lc.pol=vp.from_port_id "
				+ " left join loadApprCount lac on lac.voyage_id =v.voyage_id and lac.port_sequence=vp.PORT_SEQUENCE::text and lac.pol=vp.from_port_id "
				+ " where 1=1 "+dateCondition+" and 1=1 "+portCondition+" and to_port_id is not null and is_next_voyage='N' "
				+ " union "
				+ " select vs.vessel_code as vessel, vm3.imo_no as vesselIMO,vs.service_code  as sector, vvs.voyage_id as voyage,vvsd.port_code as startPort, vvsd.rotation_no rotationNo, vvsd.end_port as endPort, to_char(vvsd.eta,'dd/mm/yyyy hh24:mi') eta, coalesce(to_char(eta  +interval '1h' * berth_hour + interval '1m' * berth_min,'dd/mm/yyyy hh24:mi'),to_char (eta ,'dd/mm/yyyy hh24:mi')) etb,  coalesce(to_char((eta  +interval '1h' * berth_hour   +interval '1h' * port_stay_hour + interval '1m' * berth_min  + interval '1m' * port_stay_min), 'dd/mm/yyyy hh24:mi'),to_char (eta ,'dd/mm/yyyy hh24:mi'))  as ets, vvsd.port_sequence::text as portSequence, vvsd.vsl_voy_sch_dtl_rmks remark,'' as operator, "
				//+ " case when (select count(*) from loading_summary  where port_sequence=vvsd.PORT_SEQUENCE::text and pol=vvsd.port_code and voyage_id =vvs.voyage_id)>0 then 'Y' else 'N' end as loadingsAva , "
				//+ " (select count(*) from loading_summary  where port_sequence=vvsd.PORT_SEQUENCE::text and pol=vvsd.port_code and voyage_id =vvs.voyage_id) as loadingsCount , "
				//+ " case when ((select count(*) from loading_summary  where port_sequence=vvsd.PORT_SEQUENCE::text and pol=vvsd.port_code and voyage_id =vvs.voyage_id)>0 and ((select count(*) from loading_summary  where port_sequence=vvsd.PORT_SEQUENCE::text and pol=vvsd.port_code and voyage_id =vvs.voyage_id)= (select count(*) from loading_summary  where approved_by  is not null and approved_dt is not null and port_sequence=vvsd.PORT_SEQUENCE::text and pol=vvsd.port_code and voyage_id =vvs.voyage_id))) then 'Y' else 'N' end as loadingsApprv, "
				//+ " (select count(*) from loading_summary  where approved_by  is not null and approved_dt is not null and port_sequence=vvsd.PORT_SEQUENCE::text and pol=vvsd.port_code and voyage_id =vvs.voyage_id) as loadingsApprvCount, 
				+ " case when (coalesce(lc.countLoad,0)>0) then 'Y' else 'N' end as loadingsAva, coalesce(lac.countLoadAppr,0) as loadingsCount, case when (coalesce(lc.countLoad,0)>0 and (coalesce(lc.countLoad,0)= coalesce(lac.countLoadAppr,0))) then 'Y' else 'N' end as loadingsApprv, (coalesce(lac.countLoadAppr,0)) as loadingsApprvCount, "
				+ " pm1.port_name as portName  "
				+ " from vessel_schedule vs "
				+ " inner join vsl_voyage_schedule vvs on vvs.vessel_schedule_id=vs.vessel_schedule_id "  
				+ " inner join vsl_voyage_schedule_dtl vvsd on vvsd.vsl_voyage_schedule_id=vvs.vsl_voyage_schedule_id "  
				+ " left join vessel_master vm3 on vm3.vessel_code =vs.vessel_code "
				+ " left join port_master pm1 on pm1.port_code=vvsd.port_code "
				+ " left join loadcount lc on lc.voyage_id =vvs.voyage_id and lc.port_sequence=vvsd.PORT_SEQUENCE::text and lc.pol=vvsd.port_code "
				+ " left join loadApprCount lac on lac.voyage_id =vvs.voyage_id and lac.port_sequence=vvsd.PORT_SEQUENCE::text and lac.pol=vvsd.port_code "
				+ " where 1=1 "+dateSchedCondition+" and 1=1 "+portSchedCondition+" and vvs.voyage_id not in (select distinct v.voyage_id from voyage v inner join voyage_port vp on v.voyage_id = vp.voyage_id where 1=1 "+dateCondition+" and 1=1 "+portCondition+"  ) "
				+ " ) x order by voyage,portSequence::int"; 
	}
	
}
