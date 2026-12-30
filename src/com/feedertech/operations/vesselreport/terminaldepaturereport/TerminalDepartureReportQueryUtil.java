package com.feedertech.operations.vesselreport.terminaldepaturereport;

public class TerminalDepartureReportQueryUtil {
	public final static String GET_VESSEL = "select distinct v.vessel_code as id ,v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ?";

	// public final static String GET_VESSEL =
	// "select vessel_code as id,vessel_name as text from vessel_master order by vessel_name asc";

	public static String GET_POL(String portList) {
		if (portList != null) {
			return "select PORT_SEQUENCE||'-'||from_port_id id,PORT_SEQUENCE||'-'||from_port_id text ,PORT_SEQUENCE||'-'||from_port_id  polwithSeq from voyage_port,port_master where from_port_id = port_code and voyage_id = ?  AND from_port_id in("
					+ portList + ") order by port_sequence";
		} else {
			return "select PORT_SEQUENCE||'-'||from_port_id id,PORT_SEQUENCE||'-'||from_port_id text ,PORT_SEQUENCE||'-'||from_port_id  polwithSeq from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";
		}

	}

	public static String GET_POD(String portList) {
		if (portList != null) {
			return "select PORT_SEQUENCE||'-'||from_port_id id,PORT_SEQUENCE||'-'||from_port_id text ,PORT_SEQUENCE||'-'||from_port_id  podwithSeq from voyage_port,port_master where from_port_id = port_code and voyage_id = ?  AND from_port_id in("
					+ portList + ") order by port_sequence";
		} else {
			return "select PORT_SEQUENCE||'-'||from_port_id id,PORT_SEQUENCE||'-'||from_port_id text ,PORT_SEQUENCE||'-'||from_port_id  podwithSeq from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";
		}

	}

	public final static String GET_POD = "select PORT_SEQUENCE||'-'||from_port_id id,PORT_SEQUENCE||'-'||from_port_id text ,PORT_SEQUENCE||'-'||from_port_id  podwithSeq from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";

	public final static String GET_SERVICE = "select sector_id,sector_name from sector_master,voyage " + "where voyage_id=?"
			+ " and sector_id=sector_code order by sector_name";

	public final static String GET_VOYAGE = "select voyage_id id,voyage_id text from voyage where vessel_id = ? order by voyage_id";

	final static String vesselDetailsQuery = " select vessel_name as vesselName,voyage_no voyageNo,port_id as portCode,to_char(COMMENCED_DISCHARGE,'dd/mm/yyyy HH24:MI:SS') as commencedOpr,"
			+ " to_char(completed_loading,'dd/mm/yyyy HH24:MI:SS') as completedOpr,  to_char(vessel_sailed,'dd/mm/yyyy HH24:MI:SS') as sldPort,  NEXT_PORT as nextPort,"
			+ " to_char(ETA_NEXT_PORT,'dd/mm/yyyy HH24:MI:SS') etaNextPort,  DRAFT_FWD as sailingDraftFwd,DRAFT_AFT sailingDraftAft,tdr_remarks as tdrRemarks,remarks from VESSEL_DEPARTURE_HDR "
			+ " where vessel_sailed is not null  ";

	public final static String vesselDetailsQuery_tp = "  select v.vessel_id as vesselName,v.voyage_id voyageNo,vp.from_port_id as portCode,'' as commencedOpr,  '' as completedOpr,  "
			+ " to_char(get_sailing_date(vp.voyage_id, vp.from_port_id, vp.port_sequence::text),'dd/mm/yyyy HH24:MI:SS') as sldPort, "
			+ " to_port_id as nextPort, get_eta_voyageport(vp.voyage_id, vp.to_port_id, (vp.port_sequence+1)::int) etaNextPort,  ''  as sailingDraftFwd,'' sailingDraftAft,'' as tdrRemarks, "
			+ " vp.voyage_remarks remarks from voyage_port vp join voyage v on v.voyage_id =vp.voyage_id where v.third_party ='T' and vp.eta is not null ";
	
	final static String bunkerDetails = "select  bunker_id,bunker_description from bunker_type where active_flag = 'Y'";

	final static String VESSEL_NAME_DETAILS = "SELECT VESSEL_NAME,VOYAGE_ID,SECTOR_NAME FROM VESSEL_MASTER VM INNER JOIN VOYAGE V ON VM.VESSEL_CODE=V.VESSEL_ID INNER JOIN SECTOR_MASTER SM ON V.SECTOR_ID=SM.SECTOR_CODE WHERE VM.VESSEL_CODE= ? and VOYAGE_ID = ? ";

	// Query to get bunker Arrival Details from DB
	final static String bunkerListArrQuery = "select quantity,bunker_TYPE_id from vessel_arrival_rob_dtl,vessel_arrival_hdr "
			+ " where vessel_arrival_id=arrival_rpt_id ";

	final static String vesselTimeQuery = "select to_char(now(),'dd/mm/yyyy') as currentDate,"
			+ "to_char(vessel_arrived_harbour,'dd/mm/yyyy HH24:MI:SS') as vesselArrivalTime,"
			+ "to_char(berthed,'dd/mm/yyyy HH24:MI:SS') as vesselDeparuretime," + "COMMENTS" + " from vessel_arrival_hdr ";
	
	final static String vesselTimeQuery_tp = "select to_char(now(),'dd/mm/yyyy') as currentDate, to_char(eta,'dd/mm/yyyy HH24:MI:SS') as vesselArrivalTime, "
			+ " to_char((eta + interval '1 HOUR'*( berth_hour) + interval '1 minute'*(berth_min)) ::timestamp ,'dd/mm/yyyy HH24:MI:SS') as vesselDeparuretime, '' as COMMENTS"
			+ "  from voyage_port vp join voyage v on v.voyage_id =vp.voyage_id ";

}
