package com.feedertech.operation.report.schedulesimulator;

public class ScheduleSimulatorQueryUtil {

	/*public static final String GET_LIST_SEARCH = "select vah.vessel as vesselCode,v.sector_id as service,vp.voyage_id as voyageCode,vp.from_port_id as port, "
			+ "to_char(vp.eta,'dd/mm/yyyy hh24:mi') as eta, "
			+ "to_char((eta + interval '1 HOUR'*(berth_hour) + "
			+ " interval '1 minute'*(berth_min)),'dd/mm/yyyy hh24:mi')  as etb, "
			+ "to_char((eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + "
			+ " interval '1 minute'*(stay_min+berth_min)),'dd/mm/yyyy hh24:mi')  as etd,vah.berth_no as terminal, "
			+ "to_char(vah.vessel_pilot_station,'dd/mm/yyyy hh24:mi') as idletime,to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi') as pilottime, "
			+ "ls.total_moves as moves,vp.stay_hrs as portstay,vah.pilot_away as pilottimeout "
			+ "from voyage_port vp left join voyage v on v.voyage_id = vp.voyage_id "
			+ "left join vessel_arrival_hdr vah on vah.voyage_id = vp.voyage_id "
			+ "left join loading_summary ls on ls.voyage_id = vah.voyage_id";*/
	
	public static final String GET_LIST_SEARCH = "select voyage_id as voyageCode,  port, terminal, to_char(eta,'dd/mm/yyyy hh24:mi') as eta,to_char(pilot_time_in,'dd/mm/yyyy hh24:mi') as pilottime, to_char(etb,'dd/mm/yyyy hh24:mi') as etb,deplayetb as delayvsproformaETB, to_char(etd,'dd/mm/yyyy hh24:mi') as etd,deplayetd as delayvsproformaETD,to_char(pilot_time_out,'dd/mm/yyyy hh24:mi') as pilottimeout, COALESCE(moves,0) as moves,COALESCE(berth_productivity,0) as berthProductivity ,port_stay as portstay, COALESCE(distance_next_port,0) as distancetonextport, COALESCE(proformaspeed,0) as proformaport, COALESCE(speed,0) as plannedport,vessel_min_speed as vesselsminsp,vessel_max_speed as vesselsmaxsp,COALESCE(Buffer_time,0) as buffertime,COALESCE(idle_time,0) as idletime,COALESCE(profromafulecon,'0') as proformafuel,COALESCE(plannedfulecon,0) as plannedfuel,COALESCE(estimatedadditional,0) as estimatedadditional,COALESCE(preflag,'-') as simulatorPreVoy from get_schedule_simulator(?,?) order by voyage_id,port_sequence";
	
//	public static final String Exportexcel = "select vah.vessel as vesselCode,v.sector_id as service,vp.voyage_id as voyageCode,vp.from_port_id as port,to_char(vp.eta,'dd/mm/yyyy hh24:mi') as eta,to_char(vah.etd,'dd/mm/yyyy hh24:mi') "
//			+ "as etd ,vah.arrival_rpt_id as terminal,to_char(vah.vessel_pilot_station,'dd/mm/yyyy hh24:mi') as idletime,to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi') "
//			+ "as pilottime,ls.total_moves as moves,vp.stay_hrs as portstay,vah.berth_no as berthProductivity,vah.pilot_away as pilottimeout "
//			+ "from voyage_port vp "
//			+ "left join voyage v on v.voyage_id = vp.voyage_id "
//			+ "left join vessel_arrival_hdr vah on vah.voyage_id = vp.voyage_id "
//			+ "left join loading_summary ls on ls.voyage_id = vah.voyage_id";
	public static final String GET_SERVICE_ON_VESSEL = "select vm.vessel_code as id, vm.vessel_name as text from vessel_service_master vsm left join vessel_master vm on vm.vessel_code = vsm.vessel_code where sector_code = ? ;";
	public static final String add = "insert into ScheduleSimulatorDetail (proformaName,fuelPrice,vesselCode,service,voyageCode,port,terminal,idletime,eta,pilottime,etb,delayvsproformaETB,etd,delayvsproformaETD,moves,portstay,berthProductivity,pilottimeout,buffertime,distancetonextport,proformaport,plannedport,vesselsminsp,vesselsmaxsp,proformafuel,plannedfuel,estimatedadditional,estimatedfuelcost,created_by,created_date) "
			+ "values (?,?,?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),?,?,?,?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),?,?,?,?,?,?,?,?,?,?,now(),now())";
	
	public static final String GET_CurLIST_SEARCH = "select voyage_id as voyageCode,  port, terminal, to_char(eta,'dd/mm/yyyy hh24:mi') as eta,to_char(pob,'dd/mm/yyyy hh24:mi') as pilottime, to_char(etb,'dd/mm/yyyy hh24:mi') as etb, delayvsproformaETB, to_char(etd,'dd/mm/yyyy hh24:mi') as etd, delayvsproformaETD,to_char(bosp,'dd/mm/yyyy hh24:mi') as pilottimeout, COALESCE(moves,0) as moves ,COALESCE(beth_proectivety,0) as berthProductivity , portstay::numeric(10,2), COALESCE(CAST(distance AS character varying),'0') as distancetonextport, COALESCE(CAST(proformaspeed AS character varying),'0') as proformaport,streaming_hrs,vessel_min_speed as vesselsminsp,vessel_max_speed as vesselsmaxsp,COALESCE(Buffer_time,0) as buffertime,COALESCE(idle_time,0) as idletime,COALESCE(plannedspeed,0)::int as plannedport,COALESCE(proformalfulecon::numeric(10,2),'0') as proformafuel,COALESCE(plannedfulecon,0) as plannedfuel,COALESCE(estimatedadditional,'0')::numeric(10,2) as estimatedadditional,pilot_in_hrs,pilot_out_hrs,window_hrs,STD as std,DST as dst,TO_CHAR(COALESCE(DSTStartDate, NOW()), 'DD/MM/YYYY HH24:MI') AS dstStartDate,TO_CHAR(COALESCE(DSTEndDate, NOW()), 'DD/MM/YYYY HH24:MI') AS dstEndDate,COALESCE(preflag,'-') as simulatorPreVoy from get_schedule_simulator1(?,?) order by voyage_id,port_sequence";

	public static final String GET_LIST_INSERT = "insert into ScheduleSimulatorDetailAct(vesselCode,service,vesselsminsp,vesselsmaxsp,proformaName,fuelPrice,voyageCode,port,terminal,eta,idletime,pilottime,etb,delayvsproformaETB,etd,delayvsproformaETD,moves,portstay,berthProductivity,pilottimeout,buffertime,distancetonextport,proformaport,plannedport,plannedfuel,proformafuel,estimatedadditional,estimatedfuelcost,created_by,created_date,simulatorPreVoy) "
			+ "values (?,?,?,?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),?,?,?,?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),?,?,?,?,?,?,?,?,now(),now(),?)";

	public static final String GET_CurLIST_INSERT = "insert into ScheduleSimulatorDetail(vesselCode,service,vesselsminsp,vesselsmaxsp,proformaName,fuelPrice,voyageCode,port,terminal,eta,idletime,pilottime,etb,delayvsproformaETB,etd,delayvsproformaETD,moves,portstay,berthProductivity,pilottimeout,buffertime,distancetonextport,proformaport,plannedport,plannedfuel,proformafuel,estimatedadditional,estimatedfuelcost,created_by,created_date,simulatorPreVoy,streaming_hrs,pilot_in_hrs,pilot_out_hrs,window_hrs,std,dst,dstStartDate,dstEndDate) "
			+ "values (?,?,?,?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),?,?,?,?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),?,?,?,?,?,?,?,?,now(),now(),?,?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'),to_timestamp(?,'dd/mm/yyyy hh24:mi:ss'))";

	public static final String addhdr = "insert into ScheduleSimulatorheader(proformaName,vesselCode,fuelPrice,service,vesselsminsp,vesselsmaxsp,remarks) values (?,?,?,?,?,?,?)";

	public static final String addconunt = "SELECT count(*) FROM ScheduleSimulatorheader WHERE proformaName=? ";

	public static final String GET_CurLIST_Save_Scearch = "select vesselCode,service,vesselsminsp,vesselsmaxsp,proformaName,fuelPrice,voyageCode,port,terminal,to_char(eta,'dd/mm/yyyy hh24:mi') as eta,idletime,to_char(pilottime,'dd/mm/yyyy hh24:mi') as pilottime,to_char(etb,'dd/mm/yyyy hh24:mi') as etb,delayvsproformaETB,to_char(etd,'dd/mm/yyyy hh24:mi') as etd,delayvsproformaETD,moves,portstay,berthProductivity,to_char(pilottimeout,'dd/mm/yyyy hh24:mi') as pilottimeout,buffertime,distancetonextport,proformaport,plannedport,plannedfuel,proformafuel,estimatedadditional,estimatedfuelcost,simulatorPreVoy,streaming_hrs,pilot_in_hrs,pilot_out_hrs,window_hrs,std,dst,dstStartDate,dstEndDate from ScheduleSimulatorDetail where proformaName= ? ";

	public static final String ScheduleSimulatorlist = "select proformaName,vesselCode|| '-' || vessel_name as vesselCode,fuelPrice,service||'-'||sector_name as service,(select voyagecode as actvoyage from  ScheduleSimulatorDetailAct where simulatorprevoy = 'prevoy' limit 1) as actvoyage,(select voyagecode as provoyage from  ScheduleSimulatorDetail where simulatorprevoy = '-' limit 1) as provoyage,vesselsminsp,vesselsmaxsp from ScheduleSimulatorheader ssh inner join sector_master sm on ssh.service = sm.sector_code inner join vessel_master vm on ssh.vesselCode=vm.vessel_Code order by proformaname desc";

	public static final String GET_ActLIST_Save_Scearch = "select vesselCode,service,vesselsminsp,vesselsmaxsp,proformaName,fuelPrice,voyageCode,port,terminal,to_char(eta,'dd/mm/yyyy hh24:mi') as eta,idletime,to_char(pilottime,'dd/mm/yyyy hh24:mi') as pilottime,to_char(etb,'dd/mm/yyyy hh24:mi') as etb,delayvsproformaETB,to_char(etd,'dd/mm/yyyy hh24:mi') as etd,delayvsproformaETD,moves,portstay,berthProductivity,to_char(pilottimeout,'dd/mm/yyyy hh24:mi') as pilottimeout,buffertime,distancetonextport,proformaport,plannedport,plannedfuel,proformafuel,estimatedadditional,estimatedfuelcost,simulatorPreVoy from ScheduleSimulatorDetailAct where proformaName= ? ";

	public static final String GET_header_Save_Scearch = "select proformaName,vesselCode|| '-' || vessel_name as vesselCode,fuelPrice,service||'-'||sector_name as service,vesselsminsp,vesselsmaxsp,remarks from ScheduleSimulatorheader ssh inner join sector_master sm on ssh.service = sm.sector_code inner join vessel_master vm on ssh.vesselCode=vm.vessel_Code where proformaName= ?";

	//public static final String updatehdr = "update ScheduleSimulatorheader set proformaName = ?, ";

	public static final String GET_LIST_UPDATE = "update ScheduleSimulatorDetailAct set voyageCode=?,port=?,terminal=?,eta=to_timestamp(?,'dd/mm/yyyy hh24:mi'),idletime=?,pilottime=to_timestamp(?,'dd/mm/yyyy hh24:mi'),etb=to_timestamp(?,'dd/mm/yyyy hh24:mi'),delayvsproformaETB=?,etd=to_timestamp(?,'dd/mm/yyyy hh24:mi'),delayvsproformaETD=?,moves=?,portstay=?,berthProductivity=?,pilottimeout=to_timestamp(?,'dd/mm/yyyy hh24:mi'),buffertime=?,distancetonextport=?,proformaport=?,plannedport=?,plannedfuel=?,proformafuel=?,estimatedadditional=?,estimatedfuelcost=?,simulatorPreVoy=? where proformaName= ?";

	public static final String GET_CurLIST_UPDATE = "update ScheduleSimulatorDetail set voyageCode=?,port=?,terminal=?,eta=to_timestamp(?,'dd/mm/yyyy hh24:mi'),idletime=?,pilottime=to_timestamp(?,'dd/mm/yyyy hh24:mi'),etb=to_timestamp(?,'dd/mm/yyyy hh24:mi'),delayvsproformaETB=?,etd=to_timestamp(?,'dd/mm/yyyy hh24:mi'),delayvsproformaETD=?,moves=?,portstay=?,berthProductivity=?,pilottimeout=to_timestamp(?,'dd/mm/yyyy hh24:mi'),buffertime=?,distancetonextport=?,proformaport=?,plannedport=?,plannedfuel=?,proformafuel=?,estimatedadditional=?,estimatedfuelcost=?,simulatorPreVoy=? where proformaName= ?";

	//public static final String updatehdr = "select ScheduleSimulatorheader set proformaName =?, fuelPrice=? where proformaName=?";

	public static final String updatehdr = "update ScheduleSimulatorheader set proformaName =?, fuelPrice=? ,remarks=? where proformaName=?";

	public static final String deletehr = "delete from ScheduleSimulatorheader where proformaname = ?";

	public static final String deletedlact = "delete from ScheduleSimulatorDetailAct where proformaname = ?";

	public static final String deletedlpro = "delete from ScheduleSimulatorDetail where proformaname = ?";

	public static final String GET_vessel_consumption = "select vessel_code ,speed,main_eng_cons  from vessel_consumption where vessel_code = ? ";

	public static final String GET_pro_act_value = "";

	public static final String GET_Time_list = "select now() ,port_code as portcode,DST,STD,CASE WHEN now() BETWEEN DSTStartDate AND DSTEndDate THEN DST "
			+ " else STD END AS Timezone,CASE WHEN NOW() BETWEEN DSTStartDate AND DSTEndDate THEN 'DST' ELSE 'STD' "
			+ " END AS Timezonestand FROM sector_proforma_schedule  sps inner join port_master pm on pm.port_code = sps.port "
			+ " left join Timezones tz ON sps.port = tz.CountryCode and year::numeric  = EXTRACT(YEAR FROM now()) where sector_code = ? order by sps.sequence_id";

	public static final String GET_Time_cal = "select TO_TIMESTAMP(? , 'DD-MM-YYYY') ,port_code as portcode,DST,STD,CASE WHEN TO_TIMESTAMP(?, 'DD-MM-YYYY') BETWEEN DSTStartDate AND DSTEndDate THEN DST "
			+ " else STD END AS Timezone,CASE WHEN TO_TIMESTAMP(?, 'DD-MM-YYYY') BETWEEN DSTStartDate AND DSTEndDate THEN 'DST' ELSE 'STD' "
			+ " END AS Timezonestand FROM sector_proforma_schedule  sps inner join port_master pm on pm.port_code = sps.port "
			+ " left join Timezones tz ON sps.port = tz.CountryCode and year::numeric  = EXTRACT(YEAR FROM TO_TIMESTAMP(? , 'DD-MM-YYYY')) where sector_code = ? order by sps.sequence_id";

	public static final String GET_request_no = "select request_no from po_bunker_supplied pbs where vessel_id = ? order by purchase_order_dt desc limit 1 ";

	public static final String GET_bunker_quot_id = "select bunker_quot_id from bunker_quotation where request_no = ? and supplier_id = ?";

	public static final String GET_bunker_rate_usd = "select ROUND(coalesce(RATE_LOCAL_CUR :: DECIMAL(9,4),'0')) from bunker_quotation_dtl WHERE BUNKER_TYPE_ID= ? and SUPPLIER_QUOT_ID=?";

	public static final String GET_Vessel_min_max = "SELECT min_speed AS vessel_min_speed, max_speed AS vessel_max_speed FROM vessel_speed WHERE vessel_code = ? ";

	public static final String GET_purchase_order_no = "select purchase_order_no from po_bunker_supplied pbs where vessel_id = ? order by purchase_order_dt desc limit 1";

	public static final String GET_supplier_id = "select supplier_id from po_bunker_supplied pbs where vessel_id = ? order by purchase_order_dt desc limit 1";

	public static final String GET_bunker_type_id = "select bunker_type_id  from po_bunker_supplied_dtl pbsd  where purchase_order_no = ?";



}
