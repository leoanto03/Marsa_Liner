package com.feedertech.operations.vesselreport.arrivalreport;

public class VesselArrivalReportQueryUtil {

	public static final String SELECT_ACTIVE_VESSELS = "SELECT " + "vessel_code AS id, " + "vessel_code || '-' || vessel_name AS text " + "FROM "
			+ "vessel_master " + "WHERE " + "vessel_active='Y' " + "AND vessel_name is not null " + "ORDER BY " + "vessel_code || '-' || vessel_name";

	public static final String getActiveVessels(String userPort) {
		String SELECT_ACTIVE_VESSELS = "select distinct vessel_code as id, vessel_code || '-' || vessel_name as text from vessel_master ve, voyage vo, voyage_port vp "
				+ "where ve.vessel_code = vo.vessel_id and vo.voyage_id = vp.voyage_id ";
		if (userPort != null) {
			SELECT_ACTIVE_VESSELS += " and vp.from_port_id in (" + userPort + ")";
		}
		return SELECT_ACTIVE_VESSELS+" order by vessel_code || '-' || vessel_name ";
	}

	public static final String getVoyageByVesselId(String userPort) {
		String SELECT_VOYAGE_BY_VESSEL_ID = "select distinct vo.voyage_id as id, vo.voyage_id as text from voyage vo, voyage_port vp where vo.voyage_id = vp.voyage_id ";
		SELECT_VOYAGE_BY_VESSEL_ID += " and vessel_id=? ";
		if (userPort != null) {
			SELECT_VOYAGE_BY_VESSEL_ID += " and vp.from_port_id in (" + userPort + ")";
		}

		return SELECT_VOYAGE_BY_VESSEL_ID;
	}

	public static final String SELECT_VOYAGE_BY_VESSEL_ID = "SELECT " + "voyage_id AS id, " + "voyage_id AS text " + "FROM " + "voyage " + "WHERE "
			+ "vessel_id=? " + "AND voyage_id is not null " + "ORDER BY " + "voyage_id ";

	public static final String getPortByVoyageId(String portCodes) {
		String SELECT_PORT_BY_VOYAGE_ID = "SELECT " + "vp.port_sequence || ' - ' || vp.from_port_id AS id, "
				+ "vp.port_sequence || ' - ' || p.port_name AS text " + "FROM " + "voyage_port vp, " + "port_master p " + "WHERE "
				+ "vp.from_port_id = p.port_code " + "AND vp.voyage_id=? " + "AND vp.from_port_id is not null ";
		if (portCodes != null) {
			SELECT_PORT_BY_VOYAGE_ID += "AND vp.from_port_id in(" + portCodes + ")";
		}
		SELECT_PORT_BY_VOYAGE_ID += "ORDER BY vp.port_sequence";
		return SELECT_PORT_BY_VOYAGE_ID;
	}

	public static final String getPortByVoyageId_SINGAPORE_TEAM(String portCodes) {
		String SELECT_PORT_BY_VOYAGE_ID = "SELECT " + "vp.port_sequence || ' - ' || vp.from_port_id AS id, "
				+ "vp.port_sequence || ' - ' || p.port_name AS text " + "FROM " + "voyage_port vp, " + "port_master p " + "WHERE "
				+ "vp.from_port_id = p.port_code " + "AND vp.voyage_id=? " + "AND vp.from_port_id is not null ";
		SELECT_PORT_BY_VOYAGE_ID += portCodes + "ORDER BY vp.port_sequence";
		return SELECT_PORT_BY_VOYAGE_ID;
	}
	
	public static final String getVesselArrivalReport(VesselArrivalReportBean arrivalReport, String portCode) {

		String SELECT_VESSEL_ARRIVAL_REPORT = "SELECT " + "arrival_rpt_id AS arrivalId, " + "voyage_id AS voyageId, " + "vessel_name AS vesselName, "
				+ "to_port AS portCode, " + "h.port_sequence AS portSeq, " + "vessel_flag AS vesselFlag,case when COALESCE(est.jv_count,0)>0  then 'A' else 'P' end as estimatestatus,(select case when status ='Approved' or status='Rejected' then 'true' else 'false' end as status from vessel_arrival_hdr_crt_req vahct where vahct.arrival_rpt_id= h.arrival_rpt_id order by arrival_rpt_id_cr desc limit 1)  as status "
						 	+ " FROM " 
				+ "vessel_arrival_hdr h "
				+ "inner join vessel_master v on h.vessel=v.vessel_code " 
				+ "left join estimates e on h.voyage_id = e.voyage_code "
				+ "left join (select voyage_code,port,port_sequence,count(journal_no) jv_count from estimates_dtl  "
				+ " group by voyage_code,port,port_sequence order by voyage_code,port,port_sequence)  est on  est.voyage_code=h.voyage_id and est.port=h.to_port and est.port_sequence::int=h.port_sequence::int ";
		boolean isWhere = false;
		if (arrivalReport.getVoyageId() != null && !arrivalReport.getVoyageId().trim().isEmpty()) {
			isWhere = true;
			SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " where h.Voyage_Id = '" + arrivalReport.getVoyageId() + "'";
		}
		if (arrivalReport.getPortCode() != null && !arrivalReport.getPortCode().trim().isEmpty()) {
			SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " and h.To_Port = '" + arrivalReport.getPortCode() + "'";
		}
		if (arrivalReport.getPortSeq() != null && !arrivalReport.getPortSeq().trim().isEmpty() && !arrivalReport.getPortSeq().trim().equals("0")) {
			SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " and h.port_sequence = '" + arrivalReport.getPortSeq() + "'";
		}
		if (portCode != null) {
			if(!isWhere){
				SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " where ";
			}else{
				SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " and ";
			}
			SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " h.To_Port in (" + portCode + ")";
		}
		SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " order by Arrival_Rpt_Id desc";
//		System.out.println("SELECT_VESSEL_ARRIVAL_REPORT : "+SELECT_VESSEL_ARRIVAL_REPORT);
		return SELECT_VESSEL_ARRIVAL_REPORT;
	}
	
	
	public static final String checkEstimateApproved = " with a as "+
	" ( "+
	" select voyage_id,to_port,port_sequence from vessel_arrival_hdr where arrival_rpt_id= ?   "+
	" ),b as "+
	" ( "+
	"   select voyage_id,from_port_id,port_sequence,jv_count from check_estimate_approved((select voyage_id from a)) where completion_dt is not null "+
	" ) "+
	" select  case when count(jv_count)>0 then 'A' else 'P' end as estatus "+
	" from a left join b on a.voyage_id=b.voyage_id and b.from_port_id=  a.to_port and a.port_sequence::int=b.port_sequence::int "+
	" group by a.voyage_id,to_port,a.port_sequence ";
	
	
	public static final String CHECK_CLOSING_PRE_VOY = "with a as "
			+ "	 ( "
			+ "	 select  va.voyage_id,va.to_port,va.port_sequence,v.pre_voyage from vessel_arrival_hdr va left join voyage v using (voyage_id)   where arrival_rpt_id= ? "
			+ "	 ) "
			+ "       select case when port_sequence::int=1 then case when "
			+ "       (select count(*) from actual_voyage_time  where voyage_no =(select pre_voyage from a where pre_voyage not in ( select distinct voyage_id from voyage where third_party ilike '%T%') limit 1) and nullif(completion_date,'') is not null)>0 "
			+ "       then true else false end  else false end as status  from a";

	/*public static final String getVesselArrivalReport(VesselArrivalReportBean arrivalReport, String portCode) {

		String SELECT_VESSEL_ARRIVAL_REPORT = "SELECT " + "arrival_rpt_id AS arrivalId, " + "voyage_id AS voyageId, " + "vessel_name AS vesselName, "
				+ "to_port AS portCode, " + "port_sequence AS portSeq, " + "vessel_flag AS vesselFlag,case when (select count(*) from voyagecompletionDate where (status ='A' or status='PA')"
						+ " and completion_date is not null and h.Voyage_Id= Voyage_Id) >0 then 'A' else '' end eStatus " 
				+ "FROM " 
				+ "vessel_arrival_hdr h "
				+ "inner join vessel_master v on h.vessel=v.vessel_code " 
				+ "left join estimates e on h.voyage_id = e.voyage_code ";
		boolean isWhere = false;
		if (arrivalReport.getVoyageId() != null && !arrivalReport.getVoyageId().trim().isEmpty()) {
			isWhere = true;
			SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " where h.Voyage_Id = '" + arrivalReport.getVoyageId() + "'";
		}
		if (arrivalReport.getPortCode() != null && !arrivalReport.getPortCode().trim().isEmpty()) {
			SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " and h.To_Port = '" + arrivalReport.getPortCode() + "'";
		}
		if (arrivalReport.getPortSeq() != null && !arrivalReport.getPortSeq().trim().isEmpty() && !arrivalReport.getPortSeq().trim().equals("0")) {
			SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " and h.port_sequence = '" + arrivalReport.getPortSeq() + "'";
		}
		if (portCode != null) {
			if(!isWhere){
				SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " where ";
			}else{
				SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " and ";
			}
			SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " h.To_Port in (" + portCode + ")";
		}
		SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " order by Arrival_Rpt_Id desc";
		return SELECT_VESSEL_ARRIVAL_REPORT;
	}*/

	public static final String SELECT_BUNKER_TYPE_LIST = "SELECT bunker_id AS bunkerId, bunker_description AS bunkerDescription FROM  bunker_type WHERE active_flag='Y' ORDER BY  bunker_id ";

	public static final String SELECT_MAX_PORT_SEQUENCE = "SELECT " + "MAX(port_sequence) as maxportsequence " + "FROM " + "voyage_port " + "WHERE "
			+ "voyage_id=?";

	public static final String SELECT_MIN_PORT_SEQUENCE = "SELECT " + "MIN(port_sequence) as minportsequence " + "FROM " + "voyage_port " + "WHERE "
			+ "voyage_id=?";

	public static final String SELECT_TEMP_SEQUENCE = "SELECT  MAX(pod_seq) FROM loading_summary WHERE voyage_id=? and (pod= ? or pot= ?) and approved_by is not null";

	/*
	 * public static final String SELECT_PRE_VOYAGE_SEQUENCE = "SELECT " +
	 * "MAX(port_sequence) " + "FROM " + "voyage_port " + "WHERE " +
	 * "voyage_id=(SELECT " + "voyage_id " + "FROM " + "voyage " + "WHERE " +
	 * "PRE_VOYAGE=(SELECT " + "CASE WHEN MAX(pre_voyage) IS NULL " +
	 * "THEN vessel_id||'1' ELSE vessel_id||MAX(TO_NUMBER(SUBSTR(PRE_VOYAGE,LENGTH(VESSEL_ID)+1))-1) "
	 * + "END AS PREV_VOYAGE FROM voyage " +
	 * "where VOYAGE_ID=? GROUP BY VESSEL_ID))";
	 * 
	 * public static final String SELECT_PRE_VOYAGE =
	 * "SELECT voyage_id FROM voyage " +
	 * "WHERE PRE_VOYAGE=(SELECT CASE WHEN MAX(PRE_VOYAGE) IS NULL " +
	 * "THEN VESSEL_ID||'1' ELSE VESSEL_ID||MAX(TO_NUMBER(SUBSTR(PRE_VOYAGE,LENGTH(VESSEL_ID)+1))-1) "
	 * + "END AS PREV_VOYAGE FROM voyage where VOYAGE_ID=? GROUP BY VESSEL_ID)";
	 */
	public static final String SELECT_PRE_VOYAGE = "SELECT V.VOYAGE_ID,MAX(PORT_SEQUENCE) as portSeq FROM VOYAGE V,VOYAGE_PORT VP WHERE V.VOYAGE_ID IN (select PRE_VOYAGE from voyage where VOYAGE_ID= ? ) AND V.VOYAGE_ID=VP.VOYAGE_ID GROUP BY V.VOYAGE_ID";
	public static final String SELECT_PRE_VOYAGE_PORT = "SELECT " + "from_port_id " + "FROM " + "voyage_port " + "WHERE " + "voyage_id = ? "
			+ "AND port_sequence = ?";

	public static final String containersdischargePreVoyageelse(String prevoyage, String pervoyagePort, int tempseq) {
		String dischargequery;

		dischargequery = "select sum((COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0))) as total20 , "
				+ " sum((COALESCE(M40, 0) +  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)))  AS TOTAL40 "
				+ " from loading_summary  WHERE  voyage_id='"
				+ prevoyage
				+ "' and "
				+ "pod='"
				+ pervoyagePort
				+ "' and pod_seq = '"
				+ tempseq
				+ "' AND approved_by IS NOT NULL ";
		/*
		 * dischargequery = "select lcsum20,LCSUM40,LCSUM45 from " +
		 * "(select COALESCE(sum(Quantity),0) as lcsum20 from loading_container_type lc,"
		 * +
		 * "container_type c where substr(c.container_type,length(c.container_type)-1,2) = '20'"
		 * + " and loading_id in (select loading_id from loading where" +
		 * " voyage_id='" + prevoyage + "' and (" + "pod='" + pervoyagePort +
		 * "' or pot='" + pervoyagePort + "') and pod_seq = '" + tempseq + "'" +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id),"
		 * +
		 * " (select COALESCE(sum(Quantity),0) as lcsum40 from loading_container_type lc,container_type c"
		 * +
		 * " where substr(c.container_type,length(c.container_type)-1,2) = '40' "
		 * + "and loading_id in (select loading_id from loading where " +
		 * "voyage_id='" + prevoyage + "' and (" + "pod='" + pervoyagePort +
		 * "' or pot='" + pervoyagePort + "') and pod_seq = '" + tempseq + "'" +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id),"
		 * +
		 * "  (select COALESCE(sum(Quantity),0) as lcsum45 from loading_container_type lc,container_type c "
		 * +
		 * " where substr(c.container_type,length(c.container_type)-1,2) = '45'"
		 * + " and loading_id in (select loading_id from loading where " +
		 * "voyage_id='" + prevoyage + "' and (" + "pod='" + pervoyagePort +
		 * "' or pot='" + pervoyagePort + "') and pod_seq = '" + tempseq + "'" +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id)"
		 * ;
		 */

		return dischargequery;
	}

	public static final String containersdischargeif(VesselArrivalReportBean vesselArrivalReport, Integer tempseq) {
		String dischargequery;
		dischargequery = "select sum((COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0))) as total20 , "
				+ " sum((COALESCE(M40, 0) +  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)))  AS TOTAL40 "
				+ " from loading_summary  WHERE  voyage_id='"
				+ vesselArrivalReport.getVoyageId()
				+ "' and "
				+ "pod='"
				+ vesselArrivalReport.getPortCode() + "' and pod_seq = '" + tempseq + "' AND approved_by IS NOT NULL ";

		/*
		 * dischargequery = "select lcsum20,LCSUM40,LCSUM45 from " +
		 * "(select COALESCE(sum(Quantity),0) as lcsum20 from loading_container_type lc,"
		 * +
		 * "container_type c where substr(c.container_type,length(c.container_type)-1,2) = '20'"
		 * + " and loading_id in (select loading_id from loading where" +
		 * " voyage_id='" + vesselArrivalReport.getVoyageId() + "' and (" +
		 * "pod='" + vesselArrivalReport.getPortCode() + "' or pot='" +
		 * vesselArrivalReport.getPortCode() + "') and pod_seq = '" + tempseq +
		 * "'" +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id),"
		 * +
		 * " (select COALESCE(sum(Quantity),0) as lcsum40 from loading_container_type lc,container_type c"
		 * +
		 * " where substr(c.container_type,length(c.container_type)-1,2) = '40' "
		 * + "and loading_id in (select loading_id from loading where " +
		 * "voyage_id='" + vesselArrivalReport.getVoyageId() + "' and (" +
		 * "pod='" + vesselArrivalReport.getPortCode() + "' or pot='" +
		 * vesselArrivalReport.getPortCode() + "') and pod_seq = '" + tempseq +
		 * "'" +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id),"
		 * +
		 * "  (select COALESCE(sum(Quantity),0) as lcsum45 from loading_container_type lc,container_type c "
		 * +
		 * " where substr(c.container_type,length(c.container_type)-1,2) = '45'"
		 * + " and loading_id in (select loading_id from loading where " +
		 * "voyage_id='" + vesselArrivalReport.getVoyageId() + "' and (" +
		 * "pod='" + vesselArrivalReport.getPortCode() + "' or pot='" +
		 * vesselArrivalReport.getPortCode() + "') and pod_seq = '" + tempseq +
		 * "'" +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id)"
		 * ;
		 */
		return dischargequery;
	}

	public static final String containersdischargeelse(VesselArrivalReportBean vesselArrivalReport, int j) {
		String dischargequery;
		dischargequery = "select sum((COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0))) as total20 , "
				+ " sum((COALESCE(M40, 0) +  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)))  AS TOTAL40 "
				+ " from loading_summary  WHERE  voyage_id='"
				+ vesselArrivalReport.getVoyageId()
				+ "' and "
				+ "pod='"
				+ vesselArrivalReport.getPortCode() + "' and pod_seq = '" + j + "' AND approved_by IS NOT NULL ";

		/*
		 * dischargequery = "select lcsum20,LCSUM40,LCSUM45 from " +
		 * "(select COALESCE(sum(Quantity),0) as lcsum20 from loading_container_type lc,"
		 * +
		 * "container_type c where substr(c.container_type,length(c.container_type)-1,2) = '20'"
		 * + " and loading_id in (select loading_id from loading where" +
		 * " voyage_id='" + vesselArrivalReport.getVoyageId() + "' and (" +
		 * "pod='" + vesselArrivalReport.getPortCode() + "' or pot='" +
		 * vesselArrivalReport.getPortCode() + "') and pod_seq = " + j +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id),"
		 * +
		 * " (select COALESCE(sum(Quantity),0) as lcsum40 from loading_container_type lc,container_type c"
		 * +
		 * " where substr(c.container_type,length(c.container_type)-1,2) = '40' "
		 * + "and loading_id in (select loading_id from loading where " +
		 * "voyage_id='" + vesselArrivalReport.getVoyageId() + "' and (" +
		 * "pod='" + vesselArrivalReport.getPortCode() + "' or pot='" +
		 * vesselArrivalReport.getPortCode() + "') and  pod_seq = " + j +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id),"
		 * +
		 * "  (select COALESCE(sum(Quantity),0) as lcsum45 from loading_container_type lc,container_type c "
		 * +
		 * " where substr(c.container_type,length(c.container_type)-1,2) = '45'"
		 * + " and loading_id in (select loading_id from loading where " +
		 * "voyage_id='" + vesselArrivalReport.getVoyageId() + "' and (" +
		 * "pod='" + vesselArrivalReport.getPortCode() + "' or pot='" +
		 * vesselArrivalReport.getPortCode() + "') and  pod_seq = " + j +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id)"
		 * ;
		 */
		return dischargequery;
	}

	public static String checkNext_voyage = "SELECT  count(*) FROM  voyage_port vp,  port_master p  WHERE vp.is_next_voyage  ='N' and vp.from_port_id = p.port_code  AND vp.voyage_id=?  AND vp.from_port_id =? and vp.port_sequence =?::int ";
	
	public static final String CHECK_VESSEL_ARRIVAL_BY_VOYAGE_PORT = "SELECT " + "COUNT(*) " + "FROM " + "vessel_arrival_hdr " + "WHERE voyage_id=? "
			+ "and to_port=? " + "and port_sequence =?";
	
	public static final String CHECK_VESSEL_ARRIVAL_BY_VOYAGE_PORT_SEQ = "SELECT " + "COUNT(*) " + "FROM " + "vessel_arrival_hdr " + "WHERE voyage_id=? "
			 + "and port_sequence =?";

	public static final String SELECT_PORT_ID_BY_VOYAGE_PORTSEQ = "SELECT " + "from_port_id " + "FROM " + "voyage_port " + "WHERE "
			+ "voyage_id = ? " + "AND port_sequence = ?";

	public static final String CHECK_VESSEL_DEPARTURE_BY_VOYAGE_PORT = "SELECT " + "COUNT(*) " + "FROM " + "vessel_departure_hdr " + "WHERE "
			+ "voyage_no=? " + "AND port_id=? " + "AND port_sequence =?";

//	public static final String INSERT_VESSEL_ARRIVAL_HDR = "INSERT "
//			+ "INTO "
//			+ "vessel_arrival_hdr "
//			+ "(arrival_rpt_id, "
//			+ "voyage_id, "
//			+ "vessel, "
//			+ "to_port, "	
//			+ "vessel_flag, "
//			+ "vessel_arrived_harbour, "
//			+ "vessel_pilot_station, "
//			+ "anchored, anchored_away,"
//			+ "pilot_on_board, "
//			+ "pilot_away, "
//			+ "berthed, "
//			+ "berth_no, "
//			+ "draff_fwd, "
//			+ "draff_aft, "
//			+ "etd, "
//			+ "sailing_delay_hrs, sailing_delay_min, "
//			+ "comments, "
//			+ "port_sequence, "
//			+ "created_by, "
//			+ "tug_1_hour, "
//			+ "tug_1_min, "
//			+ "tug_2_hour, "
//			+ "tug_2_min, "
//			+ "tug_3_hour, "
//			+ "tug_3_min, "
//			+ "tug_4_hour, "
//			+ "tug_4_min, "
//			+ "no_of_tugs, "
//			+ "tug_berthing_hrs,"
//			+ "created_date, "
//			+ "pilot_hrs ,"
//			+ "tug_1_hp ,"
//			+ "tug_2_hp ,"
//			+ "tug_3_hp ,"
//			+ "tug_4_hp,"
//			+ "holiday,"
//			+ "tugOvertime,"
//			+ "diesel_price,"
//			+ "wfm,"
//			+ "wdu,"
//			+ "wmv,"
//			+ "first_line_ashore,"
//			+ "arrival_speedboat_hrs,"
//			+ "no_of_ropes_used,"
//			+ "additional_tug_used,"
//			+ "neaping_priority"
//			+ ") "
//			+ "Values(:arrivalRptId,:voyageId,:vesselCode,:portCode,:vesselFlag,to_timestamp(:harbourDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:pilotStationDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:anchoredDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:anchoredAwayDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:pilotOnBoardDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:pilotAway,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:berthedOnDate,'dd/mm/yyyy hh24:mi'),"
//			+ ":berthNo,:draftFwd,:draftAft,to_timestamp(:etdDate,'dd/mm/yyyy hh24:mi'),"
//			+ ":sailingDelayHrs,:sailingDelaryMins,:comments,:portSequence,:createdBy,:tug1Hour,:tug1Min,:tug2Hour,:tug2Min,:tug3Hour,:tug3Min,:tug4Hour,:tug4Min,:noOfTugs,:tugBerthingTime,now(),:pilotHrs ,:tug1hp,:tug2hp,:tug3hp,:tug4hp,:holiday,:tugOvertime,:dieselPrice,to_timestamp(:wfm,'dd/mm/yyyy hh24:mi'),:wdu,:wmv,to_timestamp(:firstLineAshore,'dd/mm/yyyy hh24:mi'),:arrivalSpeedBoatHrs,:numberOfRopesUsed,:additionalTugUsed,:neapingPriority)";
//	
//	public static final String INSERT_VESSEL_ARRIVAL_HDRW = "INSERT "
//			+ "INTO "
//			+ "vessel_arrival_hdr "
//			+ "(arrival_rpt_id, "
//			+ "voyage_id, "
//			+ "vessel, "
//			+ "to_port, "
//			+ "vessel_flag, "
//			+ "vessel_arrived_harbour, "
//			+ "vessel_pilot_station, "
//			+ "anchored, anchored_away,"
//			+ "pilot_on_board, "
//			+ "pilot_away, "
//			+ "berthed, "
//			+ "berth_no, "
//			+ "draff_fwd, "
//			+ "draff_aft, "
//			+ "etd, "
//			+ "sailing_delay_hrs, sailing_delay_min, "
//			+ "comments, "
//			+ "port_sequence, "
//			+ "created_by, "
//			+ "tug_1_hour, "
//			+ "tug_1_min, "
//			+ "tug_2_hour, "
//			+ "tug_2_min, "
//			+ "tug_3_hour, "
//			+ "tug_3_min, "
//			+ "tug_4_hour, "
//			+ "tug_4_min, "
//			+ "no_of_tugs, "
//			+ "tug_berthing_hrs,"
//			+ "created_date, "
//			+ "pilot_hrs ,"
//			+ "tug_1_hp ,"
//			+ "tug_2_hp ,"
//			+ "tug_3_hp ,"
//			+ "tug_4_hp,"
//			+ "holiday,"
//			+ "tugOvertime,"
//			+ "diesel_price,"
//			+ "wfm,"
//			+ "wdu,"
//			+ "wmv,"
//			+ "first_line_ashore,"
//			+ "arrival_speedboat_hrs,"
//			+ "nsd_idle_berth_dt,"
//			+ "nsd_idle_unberth_dt,"
//			+ "no_of_ropes_used,"
//			+ "additional_tug_used,"
//			+ "neaping_priority"
//			+ ") "
//			+ "Values(:arrivalRptId,:voyageId,:vesselCode,:portCode,:vesselFlag,to_timestamp(:harbourDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:pilotStationDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:anchoredDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:anchoredAwayDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:pilotOnBoardDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:pilotAway,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:berthedOnDate,'dd/mm/yyyy hh24:mi'),"
//			+ ":berthNo,:draftFwd,:draftAft,to_timestamp(:etdDate,'dd/mm/yyyy hh24:mi'),"
//			+ ":sailingDelayHrs,:sailingDelaryMins,:comments,:portSequence,:createdBy,:tug1Hour,:tug1Min,:tug2Hour,:tug2Min,:tug3Hour,:tug3Min,:tug4Hour,:tug4Min,:noOfTugs,:tugBerthingTime,now(),:pilotHrs ,:tug1hp,:tug2hp,:tug3hp,:tug4hp,:holiday,:tugOvertime,:dieselPrice,null,:wdu,:wmv,to_timestamp(:firstLineAshore,'dd/mm/yyyy hh24:mi'),:arrivalSpeedBoatHrs,to_timestamp(:nsdIdleBerthDate,'dd/mm/yyyy hh24:mi'),to_timestamp(:nsdIdleUnberthDate,'dd/mm/yyyy hh24:mi'),:numberOfRopesUsed,:additionalTugUsed,:neapingPriority)";
//	
	
	
	public static final String INSERT_VESSEL_ARRIVAL_HDRW = "INSERT "
			+ "INTO "
			+ "vessel_arrival_hdr "
			+ "(arrival_rpt_id, voyage_id, vessel, to_port, vessel_flag, "
			+ "vessel_arrived_harbour, vessel_pilot_station, anchored, anchored_away, "
			+ "pilot_on_board, pilot_away, berthed, berth_no, draff_fwd, draff_aft, etd, "
			+ "sailing_delay_hrs, sailing_delay_min, comments, port_sequence, created_by, "
			+ "tug_1_hour, tug_1_min, tug_2_hour, tug_2_min, tug_3_hour, tug_3_min, tug_4_hour, tug_4_min, "
			+ "no_of_tugs, tug_berthing_hrs, created_date, pilot_hrs, tug_1_hp, tug_2_hp, tug_3_hp, tug_4_hp, "
			+ "holiday, tugOvertime, diesel_price, wfm, wdu, wmv, first_line_ashore, arrival_speedboat_hrs, "
			+ "nsd_idle_berth_dt, nsd_idle_unberth_dt, no_of_ropes_used, additional_tug_used, neaping_priority, "
			
			// 33 COLUMNS FOR ROB EVENTS
			+ "eosp_fo_qty, eosp_do_qty, eosp_do_dt, "
			+ "pilot_station_fo_qty, pilot_station_do_qty, pilot_station_do_dt, "
			+ "anchor_drop_dt, anchor_drop_fo_qty, anchor_drop_do_qty, anchor_drop_do_dt, "
			+ "anchored_fo_qty, anchored_do_qty, anchored_do_dt, "
			+ "anchored_away_fo_qty, anchored_away_do_qty, anchored_away_do_dt, "
			+ "pob_fo_qty, pob_do_qty, pob_do_dt, "
			+ "berthing_pob_dt, berthing_pob_fo_qty, berthing_pob_do_qty, berthing_pob_do_dt, "
			+ "berthed_fo_qty, berthed_do_qty, berthed_do_dt, "
			+ "all_fast_dt, all_fast_fo_qty, all_fast_do_qty, all_fast_do_dt, "
			+ "pilot_away_fo_qty, pilot_away_do_qty, pilot_away_do_dt"
			+ ") "
			+ "Values(:arrivalRptId,:voyageId,:vesselCode,:portCode,:vesselFlag,to_timestamp(:harbourDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotStationDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:anchoredDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:anchoredAwayDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotOnBoardDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotAway,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:berthedOnDate,'dd/mm/yyyy hh24:mi'),"
			+ ":berthNo,:draftFwd,:draftAft,to_timestamp(:etdDate,'dd/mm/yyyy hh24:mi'),"
			+ ":sailingDelayHrs,:sailingDelaryMins,:comments,:portSequence,:createdBy,:tug1Hour,:tug1Min,:tug2Hour,:tug2Min,:tug3Hour,:tug3Min,:tug4Hour,:tug4Min,:noOfTugs,:tugBerthingTime,now(),:pilotHrs ,:tug1hp,:tug2hp,:tug3hp,:tug4hp,:holiday,:tugOvertime,:dieselPrice,null,:wdu,:wmv,to_timestamp(:firstLineAshore,'dd/mm/yyyy hh24:mi'),:arrivalSpeedBoatHrs,to_timestamp(:nsdIdleBerthDate,'dd/mm/yyyy hh24:mi'),to_timestamp(:nsdIdleUnberthDate,'dd/mm/yyyy hh24:mi'),:numberOfRopesUsed,:additionalTugUsed,:neapingPriority, "
			
			// CHANGED HERE: Added CAST(NULLIF(..., '') AS numeric) to all 20 Qty fields
			+ "CAST(NULLIF(:harbourDateFoQty, '') AS numeric), CAST(NULLIF(:harbourDateDoQty, '') AS numeric), to_timestamp(:harbourDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:pilotStationDateFoQty, '') AS numeric), CAST(NULLIF(:pilotStationDateDoQty, '') AS numeric), to_timestamp(:pilotStationDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "to_timestamp(:anchorDropDate,'dd/mm/yyyy hh24:mi'), CAST(NULLIF(:anchorDropFoQty, '') AS numeric), CAST(NULLIF(:anchorDropDoQty, '') AS numeric), to_timestamp(:anchorDropDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:anchoredDateFoQty, '') AS numeric), CAST(NULLIF(:anchoredDateDoQty, '') AS numeric), to_timestamp(:anchoredDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:anchoredAwayDateFoQty, '') AS numeric), CAST(NULLIF(:anchoredAwayDateDoQty, '') AS numeric), to_timestamp(:anchoredAwayDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:pilotOnBoardDateFoQty, '') AS numeric), CAST(NULLIF(:pilotOnBoardDateDoQty, '') AS numeric), to_timestamp(:pilotOnBoardDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "to_timestamp(:berthingPobDate,'dd/mm/yyyy hh24:mi'), CAST(NULLIF(:berthingPobFoQty, '') AS numeric), CAST(NULLIF(:berthingPobDoQty, '') AS numeric), to_timestamp(:berthingPobDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:birthedOnDateFoQty, '') AS numeric), CAST(NULLIF(:birthedOnDateDoQty, '') AS numeric), to_timestamp(:birthedOnDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "to_timestamp(:allFastDate,'dd/mm/yyyy hh24:mi'), CAST(NULLIF(:allFastFoQty, '') AS numeric), CAST(NULLIF(:allFastDoQty, '') AS numeric), to_timestamp(:allFastDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:pilotAwayFoQty, '') AS numeric), CAST(NULLIF(:pilotAwayDoQty, '') AS numeric), to_timestamp(:pilotAwayDoDate,'dd/mm/yyyy hh24:mi')"
			+ ")";


	public static final String INSERT_VESSEL_ARRIVAL_HDR = "INSERT "
			+ "INTO "
			+ "vessel_arrival_hdr "
			+ "(arrival_rpt_id, voyage_id, vessel, to_port, vessel_flag, "
			+ "vessel_arrived_harbour, vessel_pilot_station, anchored, anchored_away, "
			+ "pilot_on_board, pilot_away, berthed, berth_no, draff_fwd, draff_aft, etd, "
			+ "sailing_delay_hrs, sailing_delay_min, comments, port_sequence, created_by, "
			+ "tug_1_hour, tug_1_min, tug_2_hour, tug_2_min, tug_3_hour, tug_3_min, tug_4_hour, tug_4_min, "
			+ "no_of_tugs, tug_berthing_hrs, created_date, pilot_hrs, tug_1_hp, tug_2_hp, tug_3_hp, tug_4_hp, "
			+ "holiday, tugOvertime, diesel_price, wfm, wdu, wmv, first_line_ashore, arrival_speedboat_hrs, "
			+ "nsd_idle_berth_dt, nsd_idle_unberth_dt, no_of_ropes_used, additional_tug_used, neaping_priority, "
			
			// 33 COLUMNS FOR ROB EVENTS
			+ "eosp_fo_qty, eosp_do_qty, eosp_do_dt, "
			+ "pilot_station_fo_qty, pilot_station_do_qty, pilot_station_do_dt, "
			+ "anchor_drop_dt, anchor_drop_fo_qty, anchor_drop_do_qty, anchor_drop_do_dt, "
			+ "anchored_fo_qty, anchored_do_qty, anchored_do_dt, "
			+ "anchored_away_fo_qty, anchored_away_do_qty, anchored_away_do_dt, "
			+ "pob_fo_qty, pob_do_qty, pob_do_dt, "
			+ "berthing_pob_dt, berthing_pob_fo_qty, berthing_pob_do_qty, berthing_pob_do_dt, "
			+ "berthed_fo_qty, berthed_do_qty, berthed_do_dt, "
			+ "all_fast_dt, all_fast_fo_qty, all_fast_do_qty, all_fast_do_dt, "
			+ "pilot_away_fo_qty, pilot_away_do_qty, pilot_away_do_dt"
			+ ") "
			+ "Values(:arrivalRptId,:voyageId,:vesselCode,:portCode,:vesselFlag,to_timestamp(:harbourDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotStationDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:anchoredDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:anchoredAwayDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotOnBoardDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotAway,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:berthedOnDate,'dd/mm/yyyy hh24:mi'),"
			+ ":berthNo,:draftFwd,:draftAft,to_timestamp(:etdDate,'dd/mm/yyyy hh24:mi'),"
			+ ":sailingDelayHrs,:sailingDelaryMins,:comments,:portSequence,:createdBy,:tug1Hour,:tug1Min,:tug2Hour,:tug2Min,:tug3Hour,:tug3Min,:tug4Hour,:tug4Min,:noOfTugs,:tugBerthingTime,now(),:pilotHrs ,:tug1hp,:tug2hp,:tug3hp,:tug4hp,:holiday,:tugOvertime,:dieselPrice,to_timestamp(:wfm,'dd/mm/yyyy hh24:mi'),:wdu,:wmv,to_timestamp(:firstLineAshore,'dd/mm/yyyy hh24:mi'),:arrivalSpeedBoatHrs,to_timestamp(:nsdIdleBerthDate,'dd/mm/yyyy hh24:mi'),to_timestamp(:nsdIdleUnberthDate,'dd/mm/yyyy hh24:mi'),:numberOfRopesUsed,:additionalTugUsed,:neapingPriority, "
			
			// CHANGED HERE: Added CAST(NULLIF(..., '') AS numeric) to all 20 Qty fields
			+ "CAST(NULLIF(:harbourDateFoQty, '') AS numeric), CAST(NULLIF(:harbourDateDoQty, '') AS numeric), to_timestamp(:harbourDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:pilotStationDateFoQty, '') AS numeric), CAST(NULLIF(:pilotStationDateDoQty, '') AS numeric), to_timestamp(:pilotStationDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "to_timestamp(:anchorDropDate,'dd/mm/yyyy hh24:mi'), CAST(NULLIF(:anchorDropFoQty, '') AS numeric), CAST(NULLIF(:anchorDropDoQty, '') AS numeric), to_timestamp(:anchorDropDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:anchoredDateFoQty, '') AS numeric), CAST(NULLIF(:anchoredDateDoQty, '') AS numeric), to_timestamp(:anchoredDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:anchoredAwayDateFoQty, '') AS numeric), CAST(NULLIF(:anchoredAwayDateDoQty, '') AS numeric), to_timestamp(:anchoredAwayDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:pilotOnBoardDateFoQty, '') AS numeric), CAST(NULLIF(:pilotOnBoardDateDoQty, '') AS numeric), to_timestamp(:pilotOnBoardDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "to_timestamp(:berthingPobDate,'dd/mm/yyyy hh24:mi'), CAST(NULLIF(:berthingPobFoQty, '') AS numeric), CAST(NULLIF(:berthingPobDoQty, '') AS numeric), to_timestamp(:berthingPobDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:birthedOnDateFoQty, '') AS numeric), CAST(NULLIF(:birthedOnDateDoQty, '') AS numeric), to_timestamp(:birthedOnDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "to_timestamp(:allFastDate,'dd/mm/yyyy hh24:mi'), CAST(NULLIF(:allFastFoQty, '') AS numeric), CAST(NULLIF(:allFastDoQty, '') AS numeric), to_timestamp(:allFastDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:pilotAwayFoQty, '') AS numeric), CAST(NULLIF(:pilotAwayDoQty, '') AS numeric), to_timestamp(:pilotAwayDoDate,'dd/mm/yyyy hh24:mi')"
			+ ")";
	
	
//	public static final String INSERT_VESSEL_ARRIVAL_HDR_CR = "INSERT "
//			+ "INTO "
//			+ "vessel_arrival_hdr_crt_req "
//			+ "(arrival_rpt_id, "
//			+ "arrival_rpt_id_cr, "
//			+ "voyage_id_cr, "
//			+ "vessel_cr, "
//			+ "to_port_cr, "
//			+ "vessel_flag_cr, "
//			+ "vessel_arrived_harbour_cr, "
//			+ "vessel_pilot_station_cr, "
//			+ "anchored_cr, anchored_away_cr,"
//			+ "pilot_on_board_cr, "
//			+ "pilot_away_cr, "
//			+ "berthed_cr, "
//			+ "berth_no_cr, "
//			+ "draff_fwd_cr, "
//			+ "draff_aft_cr, "
//			+ "etd_cr, "
//			+ "sailing_delay_hrs_cr, sailing_delay_min_cr, "
//			+ "comments_cr, "
//			+ "port_sequence_cr, "
//			+ "created_by_cr, "
//			+ "tug_1_hour_cr, "
//			+ "tug_1_min_cr, "
//			+ "tug_2_hour_cr, "
//			+ "tug_2_min_cr, "
//			+ "tug_3_hour_cr, "
//			+ "tug_3_min_cr, "
//			+ "tug_4_hour_cr, "
//			+ "tug_4_min_cr, "
//			+ "no_of_tugs_cr, "
//			+ "tug_berthing_hrs_cr,"
//			+ "created_date_cr, "
//			+ "pilot_hrs_cr ,"
//			+ "tug_1_hp_cr ,"
//			+ "tug_2_hp_cr ,"
//			+ "tug_3_hp_cr ,"
//			+ "tug_4_hp_cr ,"
//			+ "tugOvertime ,"
//			+ "diesel_price,"
//			+  "holiday,"
//			+  "wfm_cr,"
//			+  "wdu_cr,"
//			+  "wmv_cr,"
//			+  "first_line_ashore,"
//			+ "arrival_speedboat_hrs,"
//			+ "nsd_idle_berth_dt,"
//			+ "nsd_idle_unberth_dt,"
//			+ "no_of_ropes_used,"
//			+ "additional_tug_used,"
//			+ "neaping_priority,"
//			+ "cr_reason"
//			+ ") "
//			+ "Values(:arrivalId,:arrivalRptIdCR,:voyageId,:vesselCode,:portCode,:vesselFlag,to_timestamp(:harbourDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:pilotStationDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:anchoredDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:anchoredAwayDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:pilotOnBoardDate,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:pilotAway,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:berthedOnDate,'dd/mm/yyyy hh24:mi'),"
//			+ ":berthNo,:draftFwd,:draftAft,to_timestamp(:etdDate,'dd/mm/yyyy hh24:mi'),"
//			+ ":sailingDelayHrs,:sailingDelaryMins,:comments,:portSequence,"
//			+ ":createdBy,:tug1Hour,:tug1Min,:tug2Hour,:tug2Min,"
//			+ ":tug3Hour,:tug3Min,:tug4Hour,:tug4Min,:noOfTugs,:tugBerthingTime,now()"
//			+ ",:pilotHrs, :tug1hp ,:tug2hp ,:tug3hp ,:tug4hp,:tugOvertime,:dieselPrice,:holiday,to_timestamp(:wfm,'dd/mm/yyyy hh24:mi'),:wdu,:wmv,to_timestamp(:firstLineAshore,'dd/mm/yyyy hh24:mi'),:arrivalSpeedBoatHrs,to_timestamp(:nsdIdleBerthDate,'dd/mm/yyyy hh24:mi'),to_timestamp(:nsdIdleUnberthDate,'dd/mm/yyyy hh24:mi'),:numberOfRopesUsed,:additionalTugUsed,:neapingPriority,:reason)";

	
	public static final String INSERT_VESSEL_ARRIVAL_HDR_CR = "INSERT "
			+ "INTO "
			+ "vessel_arrival_hdr_crt_req "
			+ "(arrival_rpt_id, "
			+ "arrival_rpt_id_cr, "
			+ "voyage_id_cr, "
			+ "vessel_cr, "
			+ "to_port_cr, "
			+ "vessel_flag_cr, "
			+ "vessel_arrived_harbour_cr, "
			+ "vessel_pilot_station_cr, "
			+ "anchored_cr, anchored_away_cr,"
			+ "pilot_on_board_cr, "
			+ "pilot_away_cr, "
			+ "berthed_cr, "
			+ "berth_no_cr, "
			+ "draff_fwd_cr, "
			+ "draff_aft_cr, "
			+ "etd_cr, "
			+ "sailing_delay_hrs_cr, sailing_delay_min_cr, "
			+ "comments_cr, "
			+ "port_sequence_cr, "
			+ "created_by_cr, "
			+ "tug_1_hour_cr, "
			+ "tug_1_min_cr, "
			+ "tug_2_hour_cr, "
			+ "tug_2_min_cr, "
			+ "tug_3_hour_cr, "
			+ "tug_3_min_cr, "
			+ "tug_4_hour_cr, "
			+ "tug_4_min_cr, "
			+ "no_of_tugs_cr, "
			+ "tug_berthing_hrs_cr,"
			+ "created_date_cr, "
			+ "pilot_hrs_cr ,"
			+ "tug_1_hp_cr ,"
			+ "tug_2_hp_cr ,"
			+ "tug_3_hp_cr ,"
			+ "tug_4_hp_cr ,"
			+ "tugOvertime ,"
			+ "diesel_price,"
			+ "holiday,"
			+ "wfm_cr,"
			+ "wdu_cr,"
			+ "wmv_cr,"
			+ "first_line_ashore,"
			+ "arrival_speedboat_hrs,"
			+ "nsd_idle_berth_dt,"
			+ "nsd_idle_unberth_dt,"
			+ "no_of_ropes_used,"
			+ "additional_tug_used,"
			+ "neaping_priority,"
			+ "cr_reason, "
			
			// ==========================================
			// START: ADDED 33 COLUMNS FOR ROB EVENTS
			// ==========================================
			+ "anchor_drop_dt, berthing_pob_dt, all_fast_dt, "
			+ "eosp_fo_qty, eosp_do_qty, eosp_do_dt, "
			+ "pilot_station_fo_qty, pilot_station_do_qty, pilot_station_do_dt, "
			+ "anchor_drop_fo_qty, anchor_drop_do_qty, anchor_drop_do_dt, "
			+ "anchored_fo_qty, anchored_do_qty, anchored_do_dt, "
			+ "anchored_away_fo_qty, anchored_away_do_qty, anchored_away_do_dt, "
			+ "pob_fo_qty, pob_do_qty, pob_do_dt, "
			+ "berthing_pob_fo_qty, berthing_pob_do_qty, berthing_pob_do_dt, "
			+ "berthed_fo_qty, berthed_do_qty, berthed_do_dt, "
			+ "all_fast_fo_qty, all_fast_do_qty, all_fast_do_dt, "
			+ "pilot_away_fo_qty, pilot_away_do_qty, pilot_away_do_dt"
			// ==========================================
			// END: ADDED 33 COLUMNS FOR ROB EVENTS
			// ==========================================
			
			+ ") "
			+ "Values(:arrivalId,:arrivalRptIdCR,:voyageId,:vesselCode,:portCode,:vesselFlag,to_timestamp(:harbourDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotStationDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:anchoredDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:anchoredAwayDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotOnBoardDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotAway,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:berthedOnDate,'dd/mm/yyyy hh24:mi'),"
			+ ":berthNo,:draftFwd,:draftAft,to_timestamp(:etdDate,'dd/mm/yyyy hh24:mi'),"
			+ ":sailingDelayHrs,:sailingDelaryMins,:comments,:portSequence,"
			+ ":createdBy,:tug1Hour,:tug1Min,:tug2Hour,:tug2Min,"
			+ ":tug3Hour,:tug3Min,:tug4Hour,:tug4Min,:noOfTugs,:tugBerthingTime,now()"
			+ ",:pilotHrs, :tug1hp ,:tug2hp ,:tug3hp ,:tug4hp,:tugOvertime,:dieselPrice,:holiday,to_timestamp(:wfm,'dd/mm/yyyy hh24:mi'),:wdu,:wmv,to_timestamp(:firstLineAshore,'dd/mm/yyyy hh24:mi'),:arrivalSpeedBoatHrs,to_timestamp(:nsdIdleBerthDate,'dd/mm/yyyy hh24:mi'),to_timestamp(:nsdIdleUnberthDate,'dd/mm/yyyy hh24:mi'),:numberOfRopesUsed,:additionalTugUsed,:neapingPriority,:reason, "
			
			// ==========================================
			// START: ADDED 33 VALUES FOR ROB EVENTS
			// ==========================================
			+ "to_timestamp(:anchorDropDate,'dd/mm/yyyy hh24:mi'), to_timestamp(:berthingPobDate,'dd/mm/yyyy hh24:mi'), to_timestamp(:allFastDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:harbourDateFoQty, '') AS numeric), CAST(NULLIF(:harbourDateDoQty, '') AS numeric), to_timestamp(:harbourDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:pilotStationDateFoQty, '') AS numeric), CAST(NULLIF(:pilotStationDateDoQty, '') AS numeric), to_timestamp(:pilotStationDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:anchorDropFoQty, '') AS numeric), CAST(NULLIF(:anchorDropDoQty, '') AS numeric), to_timestamp(:anchorDropDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:anchoredDateFoQty, '') AS numeric), CAST(NULLIF(:anchoredDateDoQty, '') AS numeric), to_timestamp(:anchoredDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:anchoredAwayDateFoQty, '') AS numeric), CAST(NULLIF(:anchoredAwayDateDoQty, '') AS numeric), to_timestamp(:anchoredAwayDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:pilotOnBoardDateFoQty, '') AS numeric), CAST(NULLIF(:pilotOnBoardDateDoQty, '') AS numeric), to_timestamp(:pilotOnBoardDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:berthingPobFoQty, '') AS numeric), CAST(NULLIF(:berthingPobDoQty, '') AS numeric), to_timestamp(:berthingPobDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:birthedOnDateFoQty, '') AS numeric), CAST(NULLIF(:birthedOnDateDoQty, '') AS numeric), to_timestamp(:birthedOnDateDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:allFastFoQty, '') AS numeric), CAST(NULLIF(:allFastDoQty, '') AS numeric), to_timestamp(:allFastDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:pilotAwayFoQty, '') AS numeric), CAST(NULLIF(:pilotAwayDoQty, '') AS numeric), to_timestamp(:pilotAwayDoDate,'dd/mm/yyyy hh24:mi')"
			// ==========================================
			// END: ADDED 33 VALUES FOR ROB EVENTS
			// ==========================================
			+ ")";
	
	
	
	public static final String INSERT_VESSEL_ROB_DTL = "INSERT " + "INTO " + "vessel_arrival_rob_dtl " + "(vessel_arrival_id, " + "bunker_type_id, "
			+ "quantity) " + "VALUES(?,?,?)";
	
	public static final String INSERT_VESSEL_ROB_DTL_CR = "INSERT " + "INTO " + "vessel_arrival_rob_dtl_crt_req " + "(crt_req_id,vessel_arrival_id_cr, " + "bunker_type_id_cr, "
			+ "quantity_cr) " + "VALUES(?,?,?,?)";
	
	public static final String INSERT_VESSEL_ROB_DTL_CR_log = "INSERT " + "INTO " + "vessel_arrival_rob_dtl_crt_req_log " + "(crt_req_id_log ,vessel_arrival_id_cr_log, " + "bunker_type_id_cr_log, "
			+ "quantity_cr_log) " + "VALUES(?,?,?,?)";

	public static final String GENERATE_VESSEL_REPORT_ARRIVAL_ID = "SELECT " + "CASE WHEN MAX(Arrival_Rpt_Id) IS NULL THEN 'VAR00001' "
			+ "ELSE rpad(rPAD('VAR',3),3)||lpad(MAX(cast(SUBSTR" + "(Arrival_Rpt_Id,4) as numeric)+1)::text,5,'0') END FROM Vessel_Arrival_Hdr where Arrival_Rpt_Id like 'VAR%'";

	/*public static final String GENERATE_VESSEL_REPORT_ARRIVAL_CR_ID = "SELECT CASE WHEN MAX(arrival_rpt_id_cr) IS NULL THEN 'CA00001'	ELSE "
			+ "rpad(rPAD('CA',2),2)||lpad(MAX(cast(SUBSTR(arrival_rpt_id_cr,3) as int)+1)::text,5,'0') END "
			+ "FROM vessel_arrival_hdr_crt_req where arrival_rpt_id_cr like 'CA%'";*/

			
	public static final String GENERATE_VESSEL_REPORT_ARRIVAL_CR_ID = "SELECT CASE WHEN MAX(arrival_rpt_id_cr) IS NULL THEN 'CAR00001'	ELSE "
			+ "rpad(rPAD('CAR',3),3)||lpad(MAX(cast(SUBSTR(arrival_rpt_id_cr,4) as int)+1)::text,5,'0') END "
			+ "FROM vessel_arrival_hdr_crt_req where arrival_rpt_id_cr like 'CAR%'";


//	public static final String SELECT_ARRIVAL_REPORT_BY_ID = "SELECT "
//			+ "arrival_rpt_id as arrivalId, "
//			+ "voyage_id AS voyageId, "
//			+ "vessel AS vesselCode, "
//			+ "vessel_flag AS vesselFlag, "
//			+ "to_port AS port, "
//			+ "to_char(vessel_arrived_harbour,'dd/mm/yyyy hh24:mi') AS harbourDate,"
//			+ "to_char(vessel_pilot_station,'dd/mm/yyyy hh24:mi') AS pilotStationDate,"
//			+ "to_char(pilot_away,'dd/mm/yyyy hh24:mi') AS pilotAway,"
//			+ "to_char(anchored,'dd/mm/yyyy hh24:mi') AS anchoredDate,"
//			+ "to_char(anchored_away,'dd/mm/yyyy hh24:mi') AS anchoredAwayDate,"
//			+ "to_char(pilot_on_board,'dd/mm/yyyy hh24:mi') AS pilotOnBoardDate,"
//			+ "to_char(berthed,'dd/mm/yyyy hh24:mi') AS birthedOnDate,"
//			+ "berth_no AS birthNo, "
//			+ "no_of_tugs AS noOfTugs, "
//			+ "draff_fwd AS forward, "
//			+ "draff_aft AS after, "
//			+ "to_char(etd,'dd/mm/yyyy hh24:mi') AS expectDepartDate, "
//			+ "sailing_delay_hrs AS berthingDelayHour,"
//			+ "sailing_delay_min AS berthingDelayMin,"
//			+ "comments AS comments, "
//			+ "call_sign AS callSign, "
//			+ "call_sign AS callSign, "
//			+ "port_sequence AS portSeq, "
//			+ "v.tug_berthing_hrs AS tugBirthTime, tug_1_hour as tug1Hour, tug_1_min as tug1Min,tugOvertime, "
//			+ "tug_2_hour as tug2Hour, tug_2_min as tug2Min, tug_3_hour as tug3Hour, tug_3_min as tug3Min, tug_4_hour as tug4Hour, tug_4_min as tug4Min, "
//			+ "v.pilot_hrs pilotHrs ,v.tug_1_hp as tug1hp  , v.tug_2_hp as tug2hp , v.tug_3_hp as tug3hp, v.tug_4_hp as tug4hp ,holiday as holiday,tugOvertime as tugOvertime, "
//			+ "coalesce(diesel_price,'0') as dieselPrice,to_char(wfm,'dd/mm/yyyy hh24:mi') AS wfm,wdu,wmv, "
//			+ "(case when '01/01/0001 00:00' = to_char(first_line_ashore, 'dd/mm/yyyy hh24:mi') then null else to_char(first_line_ashore, 'dd/mm/yyyy hh24:mi') end) as firstLineAshore, "
//			+ "coalesce(arrival_speedboat_hrs,'0') as arrivalSpeedBoatHrs, (case when '01/01/0001 00:00' = to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleBerthDate, "
//			+ "(case when '01/01/0001 00:00' = to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleUnberthDate, coalesce(no_of_ropes_used,'0') as numberOfRopesUsed, coalesce(additional_tug_used,'NO') as additionalTugUsed, coalesce(neaping_priority,'NO') as neapingPriority FROM " + "vessel_arrival_hdr v, " + "vessel_master vm " + "WHERE " + "v.vessel=vm.vessel_code " + "AND arrival_rpt_id=?";

	
	public static final String SELECT_ARRIVAL_REPORT_BY_ID = "SELECT "
			+ "arrival_rpt_id as arrivalId, "
			+ "voyage_id AS voyageId, "
			+ "vessel AS vesselCode, "
			+ "vessel_flag AS vesselFlag, "
			+ "to_port AS port, "
			+ "to_char(vessel_arrived_harbour,'dd/mm/yyyy hh24:mi') AS harbourDate,"
			+ "to_char(vessel_pilot_station,'dd/mm/yyyy hh24:mi') AS pilotStationDate,"
			+ "to_char(pilot_away,'dd/mm/yyyy hh24:mi') AS pilotAway,"
			+ "to_char(anchored,'dd/mm/yyyy hh24:mi') AS anchoredDate,"
			+ "to_char(anchored_away,'dd/mm/yyyy hh24:mi') AS anchoredAwayDate,"
			+ "to_char(pilot_on_board,'dd/mm/yyyy hh24:mi') AS pilotOnBoardDate,"
			+ "to_char(berthed,'dd/mm/yyyy hh24:mi') AS birthedOnDate,"
			+ "berth_no AS birthNo, "
			+ "no_of_tugs AS noOfTugs, "
			+ "draff_fwd AS forward, "
			+ "draff_aft AS after, "
			+ "to_char(etd,'dd/mm/yyyy hh24:mi') AS expectDepartDate, "
			+ "sailing_delay_hrs AS berthingDelayHour,"
			+ "sailing_delay_min AS berthingDelayMin,"
			+ "comments AS comments, "
			+ "call_sign AS callSign, "
			+ "port_sequence AS portSeq, "
			+ "v.tug_berthing_hrs AS tugBirthTime, tug_1_hour as tug1Hour, tug_1_min as tug1Min,tugOvertime, "
			+ "tug_2_hour as tug2Hour, tug_2_min as tug2Min, tug_3_hour as tug3Hour, tug_3_min as tug3Min, tug_4_hour as tug4Hour, tug_4_min as tug4Min, "
			+ "v.pilot_hrs pilotHrs ,v.tug_1_hp as tug1hp  , v.tug_2_hp as tug2hp , v.tug_3_hp as tug3hp, v.tug_4_hp as tug4hp ,holiday as holiday,tugOvertime as tugOvertime, "
			+ "coalesce(diesel_price,'0') as dieselPrice,to_char(wfm,'dd/mm/yyyy hh24:mi') AS wfm,wdu,wmv, "
			+ "(case when '01/01/0001 00:00' = to_char(first_line_ashore, 'dd/mm/yyyy hh24:mi') then null else to_char(first_line_ashore, 'dd/mm/yyyy hh24:mi') end) as firstLineAshore, "
			+ "coalesce(arrival_speedboat_hrs,'0') as arrivalSpeedBoatHrs, (case when '01/01/0001 00:00' = to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleBerthDate, "
			+ "(case when '01/01/0001 00:00' = to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleUnberthDate, coalesce(no_of_ropes_used,'0') as numberOfRopesUsed, coalesce(additional_tug_used,'NO') as additionalTugUsed, coalesce(neaping_priority,'NO') as neapingPriority, "
			
			// ==========================================
			// ADDED 33 COLUMNS FOR ROB EVENTS
			// ==========================================
			+ "to_char(anchor_drop_dt,'dd/mm/yyyy hh24:mi') AS anchorDropDate, "
			+ "to_char(berthing_pob_dt,'dd/mm/yyyy hh24:mi') AS berthingPobDate, "
			+ "to_char(all_fast_dt,'dd/mm/yyyy hh24:mi') AS allFastDate, "
			
			+ "eosp_fo_qty AS harbourDateFoQty, eosp_do_qty AS harbourDateDoQty, to_char(eosp_do_dt,'dd/mm/yyyy hh24:mi') AS harbourDateDoDate, "
			+ "pilot_station_fo_qty AS pilotStationDateFoQty, pilot_station_do_qty AS pilotStationDateDoQty, to_char(pilot_station_do_dt,'dd/mm/yyyy hh24:mi') AS pilotStationDateDoDate, "
			+ "anchor_drop_fo_qty AS anchorDropFoQty, anchor_drop_do_qty AS anchorDropDoQty, to_char(anchor_drop_do_dt,'dd/mm/yyyy hh24:mi') AS anchorDropDoDate, "
			+ "anchored_fo_qty AS anchoredDateFoQty, anchored_do_qty AS anchoredDateDoQty, to_char(anchored_do_dt,'dd/mm/yyyy hh24:mi') AS anchoredDateDoDate, "
			+ "anchored_away_fo_qty AS anchoredAwayDateFoQty, anchored_away_do_qty AS anchoredAwayDateDoQty, to_char(anchored_away_do_dt,'dd/mm/yyyy hh24:mi') AS anchoredAwayDateDoDate, "
			+ "pob_fo_qty AS pilotOnBoardDateFoQty, pob_do_qty AS pilotOnBoardDateDoQty, to_char(pob_do_dt,'dd/mm/yyyy hh24:mi') AS pilotOnBoardDateDoDate, "
			+ "berthing_pob_fo_qty AS berthingPobFoQty, berthing_pob_do_qty AS berthingPobDoQty, to_char(berthing_pob_do_dt,'dd/mm/yyyy hh24:mi') AS berthingPobDoDate, "
			+ "berthed_fo_qty AS birthedOnDateFoQty, berthed_do_qty AS birthedOnDateDoQty, to_char(berthed_do_dt,'dd/mm/yyyy hh24:mi') AS birthedOnDateDoDate, "
			+ "all_fast_fo_qty AS allFastFoQty, all_fast_do_qty AS allFastDoQty, to_char(all_fast_do_dt,'dd/mm/yyyy hh24:mi') AS allFastDoDate, "
			+ "pilot_away_fo_qty AS pilotAwayFoQty, pilot_away_do_qty AS pilotAwayDoQty, to_char(pilot_away_do_dt,'dd/mm/yyyy hh24:mi') AS pilotAwayDoDate "
			
			+ "FROM vessel_arrival_hdr v, vessel_master vm " 
			+ "WHERE v.vessel=vm.vessel_code AND arrival_rpt_id=?";
	
//	public static final String SELECT_BUNKER_TYPE_BY_ARRIVAL_ID = "SELECT distinct b.bunker_id AS bunkerId, case when a.quantity is null  then 0 else a.quantity end AS quantityRate, " 
//  +" b.bunker_description AS bunkerDescription, ? as arrivalRptId FROM    "
//  +" bunker_type b "
//  +" left join vessel_arrival_rob_dtl a on  b.bunker_id=a.bunker_type_id     and a.vessel_arrival_id=? "
//  +" left join  vessel_arrival_hdr c on a.vessel_arrival_id = c.arrival_rpt_id WHERE b.active_flag='Y' order by b.bunker_id";
	
	public static final String SELECT_BUNKER_TYPE_BY_ARRIVAL_ID =
		    "SELECT distinct b.bunker_id AS bunkerId, "
		  + " coalesce(case b.bunker_id when 'BT012' then h.eosp_fo_qty "
		  + "                           when 'BT010' then h.eosp_do_qty "
		  + "                           else a.quantity end, 0) AS quantityRate, "
		  + " b.bunker_description AS bunkerDescription, ? as arrivalRptId "
		  + "FROM bunker_type b "
		  + "left join vessel_arrival_hdr h on h.arrival_rpt_id = ? "
		  + "left join vessel_arrival_rob_dtl a on b.bunker_id = a.bunker_type_id and a.vessel_arrival_id = h.arrival_rpt_id "
		  + "WHERE b.active_flag='Y' order by b.bunker_id";

	public static final String DELETE_VESSEL_ARRIVAL = "DELETE " + "FROM " + "vessel_arrival_hdr " + "WHERE " + "arrival_rpt_id= ?";
	public static final String DELETE_VESSEL_ROB_BUNKER = "DELETE " + "FROM " + "vessel_arrival_rob_dtl " + "WHERE " + "vessel_arrival_id= ?";

//	public static final String UPDATE_VESSEL_ARRIVAL_REPORT = "UPDATE " + "Vessel_arrival_hdr " + "SET " + "voyage_id=?, " + "Vessel=?, "
//			+ "to_port=?, " + "vessel_flag = ?, " + "vessel_arrived_harbour=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
//			+ "Vessel_Pilot_Station=to_timestamp(?,'dd/mm/yyyy hh24:mi'), " + "anchored = to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
//			+ " anchored_away = to_timestamp(?,'dd/mm/yyyy hh24:mi'), " + "pilot_on_board=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
//			+ "pilot_away=to_timestamp(?,'dd/mm/yyyy hh24:mi'), " + "berthed=to_timestamp(?,'dd/mm/yyyy hh24:mi'), " + "berth_no= ?, " + "draff_fwd=?, "
//			+ "draff_aft=?," + "etd=to_timestamp(?,'dd/mm/yyyy hh24:mi'), " + "sailing_delay_hrs =?, " + "sailing_delay_min =?, " + "comments = ?, "
//			+ "tug_1_hour=?, tug_1_min=?, tug_2_hour=?, tug_2_min=?, tug_3_hour=?, tug_3_min=?, tug_4_hour=?, "
//			+ "tug_4_min=?, no_of_tugs=?,tug_berthing_hrs=?,pilot_hrs=? ,tug_1_hp=?,tug_2_hp=?,tug_3_hp=?,tug_4_hp=?,holiday=?,tugOvertime=?,diesel_price=?,wfm=to_timestamp(?,'dd/mm/yyyy hh24:mi'),wdu=?,wmv=?,first_line_ashore=to_timestamp(?,'dd/mm/yyyy hh24:mi'),arrival_speedboat_hrs=?,nsd_idle_berth_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'),nsd_idle_unberth_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), no_of_ropes_used=?, additional_tug_used = ?,neaping_priority=? " + "WHERE " + "arrival_rpt_id=?";

	
	public static final String UPDATE_VESSEL_ARRIVAL_REPORT = "UPDATE Vessel_arrival_hdr SET " 
			+ "voyage_id=?, Vessel=?, to_port=?, vessel_flag = ?, " 
			+ "vessel_arrived_harbour=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "Vessel_Pilot_Station=to_timestamp(?,'dd/mm/yyyy hh24:mi'), " 
			+ "anchored = to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "anchored_away = to_timestamp(?,'dd/mm/yyyy hh24:mi'), " 
			+ "pilot_on_board=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "pilot_away=to_timestamp(?,'dd/mm/yyyy hh24:mi'), " 
			+ "berthed=to_timestamp(?,'dd/mm/yyyy hh24:mi'), " 
			+ "berth_no= ?, draff_fwd=?, draff_aft=?, "
			+ "etd=to_timestamp(?,'dd/mm/yyyy hh24:mi'), " 
			+ "sailing_delay_hrs =?, sailing_delay_min =?, comments = ?, "
			+ "tug_1_hour=?, tug_1_min=?, tug_2_hour=?, tug_2_min=?, tug_3_hour=?, tug_3_min=?, tug_4_hour=?, "
			+ "tug_4_min=?, no_of_tugs=?, tug_berthing_hrs=?, pilot_hrs=?, tug_1_hp=?, tug_2_hp=?, tug_3_hp=?, tug_4_hp=?, "
			+ "holiday=?, tugOvertime=?, diesel_price=?, wfm=to_timestamp(?,'dd/mm/yyyy hh24:mi'), wdu=?, wmv=?, "
			+ "first_line_ashore=to_timestamp(?,'dd/mm/yyyy hh24:mi'), arrival_speedboat_hrs=?, "
			+ "nsd_idle_berth_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), nsd_idle_unberth_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "no_of_ropes_used=?, additional_tug_used = ?, neaping_priority=?, "
			+ "anchor_drop_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "berthing_pob_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "all_fast_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "eosp_fo_qty=CAST(NULLIF(?, '') AS numeric), eosp_do_qty=CAST(NULLIF(?, '') AS numeric), eosp_do_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "pilot_station_fo_qty=CAST(NULLIF(?, '') AS numeric), pilot_station_do_qty=CAST(NULLIF(?, '') AS numeric), pilot_station_do_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "anchor_drop_fo_qty=CAST(NULLIF(?, '') AS numeric), anchor_drop_do_qty=CAST(NULLIF(?, '') AS numeric), anchor_drop_do_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "anchored_fo_qty=CAST(NULLIF(?, '') AS numeric), anchored_do_qty=CAST(NULLIF(?, '') AS numeric), anchored_do_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "anchored_away_fo_qty=CAST(NULLIF(?, '') AS numeric), anchored_away_do_qty=CAST(NULLIF(?, '') AS numeric), anchored_away_do_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "pob_fo_qty=CAST(NULLIF(?, '') AS numeric), pob_do_qty=CAST(NULLIF(?, '') AS numeric), pob_do_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "berthing_pob_fo_qty=CAST(NULLIF(?, '') AS numeric), berthing_pob_do_qty=CAST(NULLIF(?, '') AS numeric), berthing_pob_do_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "berthed_fo_qty=CAST(NULLIF(?, '') AS numeric), berthed_do_qty=CAST(NULLIF(?, '') AS numeric), berthed_do_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "all_fast_fo_qty=CAST(NULLIF(?, '') AS numeric), all_fast_do_qty=CAST(NULLIF(?, '') AS numeric), all_fast_do_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "pilot_away_fo_qty=CAST(NULLIF(?, '') AS numeric), pilot_away_do_qty=CAST(NULLIF(?, '') AS numeric), pilot_away_do_dt=to_timestamp(?,'dd/mm/yyyy hh24:mi') "
			+ "WHERE arrival_rpt_id=?";
	
	public static final String CHECK_DPT_FLAG = "SELECT " + "count(dh.departure_id) " + "FROM " + "vessel_arrival_hdr ah, "
			+ "vessel_departure_hdr dh " + "WHERE " + "ah.voyage_id = dh.voyage_no " + "AND ah.to_port=dh.port_id "
			+ "AND ah.port_sequence=dh.port_sequence " + "AND ah.arrival_rpt_id=? ";

	public static final String UPDATE_DEP_ROB = "UPDATE " + "departure_rob_dtl " + "SET " + "rob_arrival_qty=? " + "WHERE "
			+ "departure_id IN (SELECT dh.departure_id " + "from " + "vessel_arrival_hdr ah, " + "vessel_departure_hdr dh	" + "WHERE "
			+ "ah.voyage_id=dh.voyage_no " + "AND ah.to_port=dh.port_id " + "AND ah.port_sequence = dh.port_sequence " + "AND ah.arrival_rpt_id= ?) "
			+ "AND fuel_type_id = ? ";

	public static final String SELECT_VESSEL_BY_CODE = "SELECT " + "vessel_name, " + "flagofficial_no, " + "call_sign " + "FROM " + "vessel_master "
			+ "WHERE " + "vessel_code=?";

	public static final String SELECT_PORT_BY_CODE = "SELECT " + "port_name " + "FROM " + "port_master " + "WHERE " + "port_code=?";

	public static final String SELECT_VESSEL = "select vessel_code from vessel_master where trim(vessel_name) = ? or vessel_code=? ";

	public static final String SELECT_VOYAGE_CODE = "select voyage_id from voyage where voyage_id = ?";

	public static final String CHECK_POL_POD = "select count(*) from voyage_port where voyage_id = ? " + "and from_port_id = ?";

	public static final String CHECK_POL_SEQ = "select count(*) from voyage_port where voyage_id = ? " + "and from_port_id = ? and port_sequence=?";
	
	public static final String SELECT_DEPARTURE_QUANTITY = "select coalesce(rob_departure_qty) from vessel_departure_hdr d "
			+ "inner join departure_rob_dtl r on r.departure_id=d.departure_id " 
			+ "where r.fuel_type_id = 'BT001' and d.voyage_no = ? "
			+ "and port_sequence = ? limit 1 ";

//	public static final String SELECT_DEPARTURE_QUANTITY_WITH_BUNTYPID = "select coalesce(rob_departure_qty,0) from vessel_departure_hdr d "
//			+ "inner join departure_rob_dtl r on r.departure_id=d.departure_id " 
//			+ "where r.fuel_type_id = ? and d.voyage_no = ? "
//			+ "and port_sequence = ? limit 1 ";
	
	public static final String SELECT_DEPARTURE_QUANTITY_WITH_BUNTYPID =
		    "select coalesce(case when ?::text = 'BT012' then d.bosp_fo_qty "
		  + "                    when ?::text = 'BT010' then d.bosp_do_qty "
		  + "                    else (select r.rob_departure_qty from departure_rob_dtl r "
		  + "                          where r.departure_id = d.departure_id and r.fuel_type_id = ?) end, 0) "
		  + "from vessel_departure_hdr d "
		  + "where d.voyage_no = ? and d.port_sequence = ? limit 1";
	
	public static final String GET_ONHIRE_QUANTITY = "select onhire_fo_qty from on_hire where voyage_id = ?";

	public static final String GET_ONHIRE_QUANTITY_WITH_BUNTYPID = " with bunType as (select ? as bunkerTypeID) select case when bunType.bunkerTypeID='BT001' then onhire_fo_qty when bunType.bunkerTypeID='BT002' then onhire_do_qty when bunType.bunkerTypeID='BT012' then vlsfo_qty when bunType.bunkerTypeID='BT010' then lsmgo_qty else 0 end as bunQty from on_hire,bunType where voyage_id =? ";
	
	public static final String SELECT_PREV_VOYAGE_DEPT_QUANTITY = "SELECT V.VOYAGE_no voyage_id,MAX(PORT_SEQUENCE::int) as portSeq "
			+ "FROM vessel_departure_hdr V WHERE V.VOYAGE_no IN (select PRE_VOYAGE from voyage where VOYAGE_ID= ? ) " 
			+ "group by v.voyage_no";
	
	public static final String GET_PRE_VOYAGE (String voyage,String port,int portSeq){
		String query= "select (COALESCE(sum(M20),0)+COALESCE(sum(D20),0)+COALESCE(sum(R20),0)+COALESCE(sum(OOG20),0)+COALESCE(sum(RI20),0) "
				+" +COALESCE(sum(FLEXI_20),0)+COALESCE(sum(IMCO_20),0)+COALESCE(sum(OOG_SLOT_LOSS),0)) as total20, "
				+" ( COALESCE(sum(M40),0) + COALESCE(sum(M45),0)  + COALESCE(sum(D40),0)+COALESCE(sum(D45),0)+COALESCE(sum(R40),0) + "
				+" COALESCE(sum(OOG40),0) + COALESCE(sum(IMCO_40),0) +COALESCE(sum(FLEXI_40),0)) as total40  "
				+" from ( select * from loading_summary where  voyage_id ='"+voyage+"' and pod ='"+port+"'  and pod_SEQ::int="+portSeq+"  "
				+" and approved_by is  not null "
				+" union  "
				+" select * from  loading_summary where approved_by is  not null  and voyage_id in( " 
				+" select voyage_id from voyage_port where voyage_id in(  "
				+" select pre_voyage from voyage where voyage_id='"+voyage+"') and is_next_voyage='Y' " 
				+" and from_port_id='"+port+"') and pod='"+port+"' and pod_seq::int =(select  max(port_sequence) as pod_seq from voyage_port where voyage_id in( " 
				+" select pre_voyage from voyage where voyage_id='"+voyage+"') and is_next_voyage='Y'  and from_port_id='"+port+"')  "
				+" ) temp";
		return query;
	}
	
	public static final String GET_ARRIVAL_FROM_SPCA="select to_char(eosp_dept_datetime,'dd/mm/yyyy hh24:mi')  AS harbourDate, "
			+" to_char(arrival_berth_date_time,'dd/mm/yyyy hh24:mi') AS birthedOnDate, "
			+" to_char(pilot_boarding_datetime,'dd/mm/yyyy hh24:mi') AS pilotOnBoardDate,"
			+" eosp_darft_fwd as forward, eosp_darft_aft as after,eosp_dept_fo_rob, eosp_dept_do_rob " 
			+" from cm_spca where report_type='Arr' and vessel=? and (substring(voyage,0,length(voyage))=? or voyage=?) "
			+" and arr_next_port in(select port_code from port_master where port_code=?) ";

	public static final String GET_LIST_BY_SEARCH = "select  distinct vessel vesselCode,v.voyage_id voyageCode,v.sector_id service,v.vessel_optr as vesselOptr,to_port port,va.port_sequence portSeq,vessel_flag vesselFlag, "
			+ "to_char(vessel_arrived_harbour,'dd/mm/yyyy hh24:mi:ss') eosp, "
			+ "to_char(vessel_pilot_station,'dd/mm/yyyy hh24:mi:ss') pilotStation, "
			+ "to_char(vessel_arrived_harbour,'dd/mm/yyyy hh24:mi:ss') anchored, "
			+ "to_char(anchored_away,'dd/mm/yyyy hh24:mi:ss') anchoredAway, "
			+ "to_char(pilot_on_board,'dd/mm/yyyy hh24:mi:ss') pilotOnBoard, "
			+ "case when pilot_away = '0001-01-01 00:00:00 BC' then '' else to_char(pilot_away,'dd/mm/yyyy hh24:mi:ss') end as pilotAway, "
			+ "to_char(berthed,'dd/mm/yyyy hh24:mi:ss') berthed, "
			+ "berth_no berthNo,  no_of_tugs noOfTugs,draff_fwd draftFwd,draff_aft draftAwt,to_char(va.etd,'dd/mm/yyyy hh24:mi:ss') etd, "
			+ "COALESCE((date_part('epoch'::text, pilot_on_board-va.vessel_arrived_harbour ) / 3600::double precision)::numeric(18,2),0) berthingDelay, "
			+ "to_char(bosp_dt,'dd/mm/yyyy hh24:mi:ss') departureDate,to_char(commenced_loading,'dd/mm/yyyy hh24:mi:ss') comLoading, "
			+ "to_char(completed_loading,'dd/mm/yyyy hh24:mi:ss') compLoading,  to_char(commenced_discharge,'dd/mm/yyyy hh24:mi:ss') cmDischarged, "
			+ "to_char(pob_for_sailing,'dd/mm/yyyy hh24:mi:ss') pobForSail, "
			+ "to_char(contacted_pilot_for_sail,'dd/mm/yyyy hh24:mi:ss') vesselSail, "
			+ "to_char(completed_discharge,'dd/mm/yyyy hh24:mi:ss') compDischarge, "
			+ "to_char(bosp_dt,'dd/mm/yyyy hh24:mi:ss') cosp, "
			+ "to_char(vessel_sailed,'dd/mm/yyyy hh24:mi:ss') vesselUnBerth, "
			+ "next_port nxtPort,Draft_Aft draftAf,Draft_Fwd draftFw, "
			+ "to_char(eta_next_port,'dd/mm/yyyy hh24:mi:ss') etaNxtPort, "
			+ "vd.speed speed,vd.misc_cost miscCost, hatch_cover_moves noOfHatches, "
			+ "total_hatch_cover_moves totalHatches,gear_box gearBox, "
			+ "COALESCE((date_part('epoch'::text, bosp_dt - va.vessel_arrived_harbour ) / 3600::double precision)::numeric(18,2),0) portStay, "
			+ "ancillaries ancillaries,  slot_loss slotLoss,foConsumpionQty foConsumpionQty,goConsumptionQty goConsumptionQty, "
			+ "to_char(fuelSuppliedDate,'dd/mm/yyyy hh24:mi:ss') fuelSuppliedDate,foSuppliedQty foSuppliedQty, "
			+ "foSuppliedRate foSuppliedRate,goSuppliedQty goSuppliedQty,goSuppliedRate goSuppliedRate ,get_week_no(vessel_sailed::date) weekNo, "
			+ "COALESCE((date_part('epoch'::text, vd.vessel_sailed - (SELECT GREATEST(vd.completed_discharge, vd.completed_loading))) / 3600::double precision)::numeric(18,2),0) as idleBerth, "
			+ "COALESCE((date_part('epoch'::text, (SELECT LEAST(vd.commenced_discharge, vd.commenced_loading)) - berthed ) / 3600::double precision)::numeric(18,2),0) as idlePostTime, "
			+ "COALESCE((date_part('epoch'::text, vd.vessel_sailed - (SELECT GREATEST(vd.completed_discharge, vd.completed_loading))) / 3600::double precision)::numeric(18,2),0) as idleUnBerth, "
			+ "(COALESCE(COALESCE(t.totalmoves, 0) / NULLIF(CASE WHEN date_part('epoch'::text, vessel_sailed - berthed) / 3600::double precision = 0 THEN 1 ELSE date_part('epoch'::text,vessel_sailed - berthed) / 3600::double precision END, 0),0))::numeric(18,2) as berthProd,null_or_empty(t.totalladen,0) as totalladen,null_or_empty(t.totalmty,0) as totalmty, coalesce(vd.tugs_for_sailing,0) deptugsused, coalesce(mtd.mandtugsused,0) depmandtugused, coalesce(mtd.bowthrustused,0) depbowthrusters, "
			+ " coalesce(va.no_of_tugs,0) arrtugsused, coalesce(mta.mandtugsused,0) arrmandtugused, coalesce(mta.bowthrustused,0) arrbowthrusters, "
			// no. of cranes worked at the port call + CMPH (= moves per ops hr per crane), same formula as the With-Calls sheets
			+ " (select count(*) from vessel_departure_crane vdc where vdc.departure_id = vd.departure_id) crans, "
			+ " case when (select count(*) from vessel_departure_crane vdc where vdc.departure_id = vd.departure_id) = 0 "
			+ " or COALESCE((date_part('epoch'::text, (SELECT GREATEST(vd.completed_discharge, vd.completed_loading)) - (SELECT LEAST(vd.commenced_discharge, vd.commenced_loading))) / 3600::double precision),0) = 0 "
			+ " then 0 "
			+ " else ((COALESCE(t.totalmoves,0) / (date_part('epoch'::text, (SELECT GREATEST(vd.completed_discharge, vd.completed_loading)) - (SELECT LEAST(vd.commenced_discharge, vd.commenced_loading))) / 3600::double precision)) "
			+ " / (select count(*) from vessel_departure_crane vdc where vdc.departure_id = vd.departure_id))::numeric(18,2) end cmph "
			+ " from vessel_arrival_hdr va "
			+ " left join vessel_arrival_mand_tugs mta on  mta.arrival_id = va.arrival_rpt_id "
			+ "inner join vessel_departure_hdr vd on vd.vessel_name = va.vessel and vd.voyage_no = va.voyage_id and vd.port_id = va.to_port  and va.port_sequence = vd.port_sequence "
			+ " left join vessel_departure_mand_tugs mtd on mtd.departure_id = vd.departure_id  "
			+ "inner join vessel_master vm on vm.vessel_code = va.vessel "
			+ "inner join voyage v on v.voyage_id = va.voyage_id "
			+ "left join voyage_port vp on vp.voyage_id = va.voyage_id and vp.port_sequence = va.port_sequence::integer and vp.from_port_id = va.to_port "
			+ "LEFT join  (select voyage_no,port,portseq,sum(totalmoves) as totalmoves,totalladen as totalladen,totalmty as totalmty from fn_load_discharge_moves(null,null,null) group by voyage_no,port,portseq,totalladen,totalmty) t ON t.voyage_no = vd.voyage_no  and vp.from_port_id=t.port and t.portseq=va.port_sequence::integer ";
	
	public static final String GET_LIST_BY_SEARCH_REF = ""
			+ "with a as(select  row_number() over (ORDER BY vm.vessel_name) slNo,vm.vessel_name vesselName,  v.voyage_id voyageCode, 					                        to_port portCode, berth_no berthNo, "
+ "			v.sector_id service,v.vessel_optr as vesselOptr,rotation_no rotationNo,va.vessel_arrived_harbour arrived, "
+ "			berthed berthed, "
+ "			COALESCE((date_part('epoch'::text, va.pilot_on_board-va.vessel_arrived_harbour ) / 3600::double precision)::numeric(18,2),0) berthingDelay1, "
+ "			to_char(vessel_sailed,'Mon') as arrivedMonth,(SELECT LEAST(vd.commenced_discharge, vd.commenced_loading)) opsCommenced, "
+ "			(SELECT GREATEST(vd.completed_discharge, vd.completed_loading)) opsCompleted, "
+ "			vessel_sailed vesselUnBerth, "
+ "			COALESCE((date_part('epoch'::text, bosp_dt - va.vessel_arrived_harbour ) / 3600::double precision)::numeric(18,2),0) portStay, "
+ "			null_or_empty(t.totalMoves,0) totalMoves,va.port_sequence portSeq,departure_id arrivalId, "
+ "			COALESCE((date_part('epoch'::text, vessel_sailed - berthed ) / 3600::double precision)::numeric(18,2),0)  berthStay, "
+ "			vd.next_port nxtPort,va.pilot_on_board pilotboard,bosp_dt unberth, "
+ "			case when va.wfm is null then 'NO WINDOW' else to_char(va.wfm,'dd/mm/yyyy hh24:mi') end as wfmdt,va.comments as berthreson, "
+ "			vd.sdremarks as shiftremarks,vd.remarks as remarks, "
+ "			vd.opremarks as odremarks,( case when va.wfm is null then 0 else (COALESCE((date_part('epoch'::text, va.pilot_on_board-va.wfm ) / 3600::double precision)::numeric(18,2),0)) end ) outofwin, "
+ "			COALESCE((date_part('epoch'::text, (SELECT GREATEST(vd.completed_discharge, vd.completed_loading)) - (SELECT LEAST(vd.commenced_discharge, vd.commenced_loading)) ) / 3600::double precision)::numeric(18,2),0) as opshrs1,coalesce(wdu,'0') as winportstay,case when null_or_empty(wmv)=true then '0' else wmv end as winmoves, "
+ "			get_week_no(vessel_sailed::date) ProductWeekNo, "
+ "			COALESCE((date_part('epoch'::text, vd.vessel_sailed - (SELECT GREATEST(vd.completed_discharge, vd.completed_loading))) / 3600::double precision)::numeric(18,2),0) as idleBerth, "
+ "			COALESCE((date_part('epoch'::text, (SELECT LEAST(vd.commenced_discharge, vd.commenced_loading)) - berthed ) / 3600::double precision)::numeric(18,2),0) as idlePostTime, "
+ "			(COALESCE(COALESCE(t.totalmoves, 0) / NULLIF(CASE WHEN date_part('epoch'::text, vessel_sailed - berthed) / 3600::double precision = 0 THEN 1 ELSE date_part('epoch'::text,vessel_sailed - berthed) / 3600::double precision END, 0),0))::numeric(18,2) as berthProd , "
+ "			COALESCE((date_part('epoch'::text, vd.vessel_sailed - (SELECT GREATEST(vd.commenced_discharge, vd.commenced_loading))) / 3600::double precision)::numeric(18,2),0) as idleUnBerth "
+ "			,loadtotal20,loadtotal40,dischargetotal20,dischargetotal40,total20moves,total40moves,COALESCE((t.loadtotal20+t.loadtotal40),0) totLoad, COALESCE((t.dischargetotal20+t.dischargetotal40),0) totDischarge,COALESCE(((t.loadtotal20*1)+(t.loadtotal40*2)+t.loadslotloss),0) loadTeus,COALESCE(((t.dischargetotal20*1)+(t.dischargetotal40*2)+t.discslotloss),0) dischargeTeus, "
+ "			 COALESCE(((t.total20moves*1)+(t.total40moves*2)+t.loadslotloss+t.discslotloss),0) totalTeus, "
+ "			commenced_loading comLoading, "
+ "			 commenced_discharge cmDischarged, "
+ "             completed_loading compLoading, "
+ "             completed_discharge compDischarge,null_or_empty(loadladen,0) as loadladen,null_or_empty(loadmty,0) as loadmty,null_or_empty(disladen,0) as disladen,null_or_empty(dismty,0) as dismty,null_or_empty(totalladen,0) as totalladen,null_or_empty(totalmty,0) as totalmty,hatch_cover_moves as noOfHatches,total_hatch_cover_moves as totalHatches,gear_box as gearBox   from vessel_arrival_hdr va "
+ "			inner join vessel_departure_hdr vd on vd.vessel_name = va.vessel and vd.voyage_no = va.voyage_id and vd.port_id = va.to_port  and va.port_sequence = vd.port_sequence "
+ "			inner join vessel_master vm on vm.vessel_code = va.vessel "
+ "			inner join voyage v on v.voyage_id = va.voyage_id "
+ "			left join voyage_port vp on vp.voyage_id = va.voyage_id and vp.port_sequence = va.port_sequence::integer and vp.from_port_id = va.to_port "
+ "			LEFT join  (select voyage_no,port,portseq,sum(totalmoves) as totalmoves,loadtotal20,loadtotal40,dischargetotal20,dischargetotal40,total20moves,total40moves,loadladen,loadmty,disladen,dismty,totalladen,totalmty,sum(loadslotloss) loadslotloss, sum(discslotloss) discslotloss  "
+ "			from fn_load_discharge_moves(null,null,null) "
+ "			group by voyage_no,port,portseq,loadtotal20,loadtotal40,dischargetotal20,dischargetotal40,total20moves,total40moves,loadladen,loadmty,disladen,dismty,totalladen,totalmty ) t ON t.voyage_no = vd.voyage_no  and t.port = to_port and t.portseq=va.port_sequence::integer ";
	
	
	
	public static final String GET_WORST_PERFORMER = ""
			+ "with a as(select  row_number() over (ORDER BY vm.vessel_name) slNo,vm.vessel_name vesselName,  v.voyage_id voyageCode, 					                        to_port portCode, berth_no berthNo, "
+ "			v.sector_id service,v.vessel_optr as vesselOptr,rotation_no rotationNo,va.vessel_arrived_harbour arrived, "
+ "			berthed berthed, "
+ "			COALESCE((date_part('epoch'::text, va.pilot_on_board-va.vessel_arrived_harbour ) / 3600::double precision)::numeric(18,2),0) berthingDelay1, "
+ "			to_char(vessel_sailed,'Mon') as arrivedMonth,(SELECT LEAST(vd.commenced_discharge, vd.commenced_loading)) opsCommenced, "
+ "			(SELECT GREATEST(vd.completed_discharge, vd.completed_loading)) opsCompleted, "
+ "			vessel_sailed vesselUnBerth, "
+ "			COALESCE((date_part('epoch'::text, bosp_dt - va.vessel_arrived_harbour ) / 3600::double precision)::numeric(18,2),0) portStay, "
+ "			null_or_empty(t.totalMoves,0) totalMoves,va.port_sequence portSeq,departure_id arrivalId, "
+ "			COALESCE((date_part('epoch'::text, vessel_sailed - berthed ) / 3600::double precision)::numeric(18,2),0)  berthStay, "
+ "			vd.next_port nxtPort,va.pilot_on_board pilotboard,bosp_dt unberth, "
+ "			case when va.wfm is null then 'NO WINDOW' else to_char(va.wfm,'dd/mm/yyyy hh24:mi') end as wfmdt,va.comments as berthreson, "
+ "			vd.sdremarks as shiftremarks,vd.remarks as remarks, "
+ "			vd.opremarks as odremarks,( case when va.wfm is null then 0 else (COALESCE((date_part('epoch'::text, va.pilot_on_board-va.wfm ) / 3600::double precision)::numeric(18,2),0)) end ) outofwin, "
+ "			COALESCE((date_part('epoch'::text, (SELECT GREATEST(vd.completed_discharge, vd.completed_loading)) - (SELECT LEAST(vd.commenced_discharge, vd.commenced_loading)) ) / 3600::double precision)::numeric(18,2),0) as opshrs1,coalesce(wdu,'0') as winportstay,case when null_or_empty(wmv)=true then '0' else wmv end as winmoves, "
+ "			get_week_no(vessel_sailed::date) ProductWeekNo, "
+ "			COALESCE((date_part('epoch'::text, vd.vessel_sailed - (SELECT GREATEST(vd.completed_discharge, vd.completed_loading))) / 3600::double precision)::numeric(18,2),0) as idleBerth, "
+ "			COALESCE((date_part('epoch'::text, (SELECT LEAST(vd.commenced_discharge, vd.commenced_loading)) - berthed ) / 3600::double precision)::numeric(18,2),0) as idlePostTime, "
+ "			(COALESCE(COALESCE(t.totalmoves, 0) / NULLIF(CASE WHEN date_part('epoch'::text, vessel_sailed - berthed) / 3600::double precision = 0 THEN 1 ELSE date_part('epoch'::text,vessel_sailed - berthed) / 3600::double precision END, 0),0))::numeric(18,2) as berthProd , "
+ "			COALESCE((date_part('epoch'::text, vd.vessel_sailed - (SELECT GREATEST(vd.commenced_discharge, vd.commenced_loading))) / 3600::double precision)::numeric(18,2),0) as idleUnBerth "
+ "			,loadtotal20,loadtotal40,dischargetotal20,dischargetotal40,total20moves,total40moves,COALESCE((t.loadtotal20+t.loadtotal40),0) totLoad, COALESCE((t.dischargetotal20+t.dischargetotal40),0) totDischarge,COALESCE(((t.loadtotal20*1)+(t.loadtotal40*2)+t.loadslotloss),0) loadTeus,COALESCE(((t.dischargetotal20*1)+(t.dischargetotal40*2)+t.discslotloss),0) dischargeTeus, "
+ "			 COALESCE(((t.total20moves*1)+(t.total40moves*2)+t.loadslotloss+t.discslotloss),0) totalTeus, "
+ "			commenced_loading comLoading, "
+ "			 commenced_discharge cmDischarged, "
+ "             completed_loading compLoading, "
+ "             completed_discharge compDischarge   from vessel_arrival_hdr va "
+ "			inner join vessel_departure_hdr vd on vd.vessel_name = va.vessel and vd.voyage_no = va.voyage_id and vd.port_id = va.to_port  and va.port_sequence = vd.port_sequence "
+ "			inner join vessel_master vm on vm.vessel_code = va.vessel "
+ "			inner join voyage v on v.voyage_id = va.voyage_id "
+ "			left join voyage_port vp on vp.voyage_id = va.voyage_id and vp.port_sequence = va.port_sequence::integer and vp.from_port_id = va.to_port "
+ "			LEFT join  (select voyage_no,port,portseq,sum(totalmoves) as totalmoves,loadtotal20,loadtotal40,dischargetotal20,dischargetotal40,total20moves,total40moves, sum(loadslotloss) loadslotloss, sum(discslotloss) discslotloss "
+ "			from fn_load_discharge_moves(null,null,null) "
+ "			group by voyage_no,port,portseq,loadtotal20,loadtotal40,dischargetotal20,dischargetotal40,total20moves,total40moves) t ON t.voyage_no = vd.voyage_no  and t.port = to_port and t.portseq=va.port_sequence::integer ";
	
	
	
	public static final String GET_LIST_BY_SEARCH_REF1 =  ""
			+ "with departuredetails as ( "
			+ "select vdh.vessel_name,vdh.voyage_no,vdh.pob_for_sailing, vdh.departure_id,vdh.port_id ,vdh.next_port,vdh.port_sequence,vdh.commenced_loading,vdh.completed_loading,vdh.sdremarks,vdh.remarks,vdh.commenced_discharge,vdh.completed_discharge,vdh.vessel_sailed,vdh.total_moves,vdh.bosp_dt,vdh.opremarks,vdh.hatch_cover_moves,vdh.total_hatch_cover_moves,vdh.gear_box,count(vc.departure_id) cranecount from vessel_departure_hdr vdh left join vessel_departure_crane vc on vc.departure_id=vdh.departure_id group by vdh.departure_id,vdh.next_port,vdh.sdremarks,vdh.remarks "
			+ "),a as( "
			+ "select vm.vessel_name vesselName,v.voyage_id voyageCode, "
			+ "to_port portCode,berth_no berthNo, "
			+ "v.sector_id service,v.vessel_optr as vesselOptr, "
			+ "rotation_no rotationNo, "
			+ "va.vessel_arrived_harbour  arrived, "
			+ "berthed  berthed, "
			+ "to_char(vessel_sailed,'Mon') as arrivedMonth, "
			+ "vessel_sailed  vesselUnBerth, "
			+ "null_or_empty(t.totalMoves,0) totalMoves,va.port_sequence portSeq,departure_id arrivalId, "
			+ "vd.next_port nxtPort, va.pilot_on_board  pilotboard, "
			+ "bosp_dt  unberth, "
			+ "get_port_iso(to_port) portisocode,vd.remarks as remarks,anchored anc, "
			+ "case when va.wfm is null then 'NO WINDOW' else to_char(va.wfm,'dd/mm/yyyy hh24:mi') end as wfmdt, "
			+ "va.comments as berthreson,vd.sdremarks as shiftremarks, "
			+ "vd.opremarks as odremarks, "
			+ "coalesce(wdu,'0') as winportstay, "
			+ "case when null_or_empty(wmv)=true then '0' else wmv end as winmoves,cranecount as crans, "
			+ "get_week_no(vessel_sailed::date) productWeekNo, "
			+ "loadtotal20,loadtotal40,dischargetotal20,dischargetotal40,total20moves,total40moves, "
			+ "COALESCE((t.loadtotal20+t.loadtotal40),0) totLoad, "
			+ "COALESCE((t.dischargetotal20+t.dischargetotal40),0) "
			+ "totDischarge,COALESCE(((t.loadtotal20*1)+(t.loadtotal40*2)+t.loadslotloss),0) loadTeus, "
			+ "COALESCE(((t.dischargetotal20*1)+(t.dischargetotal40*2)+t.discslotloss),0) dischargeTeus, "
			+ "COALESCE(((t.total20moves*1)+(t.total40moves*2)+t.loadslotloss+t.discslotloss),0) totalTeus, "
			+ "vd.commenced_loading comLoading, "
			+ "vd.commenced_discharge  cmDischarged, "
			+ "vd.completed_loading compLoading, "
			+ "vd.completed_discharge  compDischarge, ( case when va.wfm is null then 0 else (COALESCE((date_part('epoch'::text, va.pilot_on_board-va.wfm ) / 3600::double precision)::numeric(18,2),0)) end ) outofwin, "
			+ "COALESCE((date_part('epoch'::text, (SELECT GREATEST(vd.completed_discharge, vd.completed_loading)) - (SELECT LEAST(vd.commenced_discharge, vd.commenced_loading)) ) / 3600::double precision)::numeric(18,2),0)::numeric(18,2) as opshrs, "
			+ " COALESCE((date_part('epoch'::text, vessel_sailed - berthed ) / 3600::double precision)::numeric(18,2),0) berthStay ,loadladen as loadladen,loadmty as loadmty,disladen as disladen,dismty as dismty,totalladen as totalladen,totalmty as totalmty, vd.hatch_cover_moves as noOfHatches,vd.total_hatch_cover_moves as totalHatches,vd.gear_box as gearBox "
			+ "from  vessel_arrival_hdr va "
			+ "inner join departuredetails vd on vd.vessel_name = va.vessel and vd.voyage_no = va.voyage_id and vd.port_id = va.to_port and va.port_sequence = vd.port_sequence "
			+ "inner join vessel_master vm on vm.vessel_code = va.vessel "
			+ "inner join voyage v on v.voyage_id = va.voyage_id "
			+ "left join voyage_port vp on vp.voyage_id = va.voyage_id and vp.port_sequence = va.port_sequence::integer  and vp.from_port_id = va.to_port "
			+ "LEFT join  (select voyage_no,port,portseq,sum(totalmoves) as totalmoves,loadtotal20,loadtotal40,dischargetotal20,dischargetotal40,total20moves,total40moves,loadladen,loadmty,disladen,dismty,totalladen,totalmty, sum(loadslotloss) loadslotloss, sum(discslotloss) discslotloss from fn_load_discharge_moves(null,null,null) "
			+ "group by voyage_no,port,portseq,loadtotal20,loadtotal40,dischargetotal20,dischargetotal40,total20moves,total40moves,loadladen,loadmty,disladen,dismty,totalladen,totalmty) t ON t.voyage_no = vd.voyage_no  and  t.port=to_port and t.portseq=va.port_sequence::integer ";
	
	public static final String GET_CRANES = "select count(*) count from vessel_departure_crane where departure_id in( select departure_id from vessel_departure_hdr where  voyage_no=? and port_id=? and port_sequence =?  ) ";
	
	public static final String CheckVoyageCount =" select count(*) cnt  from po_bunker_supplied where voyage_id= (select pre_voyage from voyage  where voyage_id=? and nullif(pre_voyage,'') is not null limit 1) and nullif(po_cancel ,'') is null  ";
  
	public static final String CheckPinCount = " select count(*) cnt  from po_bunker_supplied where voyage_id=(select pre_voyage from voyage  where voyage_id=? and nullif(pre_voyage,'') is not null limit 1) and nullif(po_cancel ,'') is null   and nullif(purchase_inv_no ,'') is null" ;

	public static final String getPreVoyage = " select pre_voyage  from voyage where voyage_id= ? ";
	
	public static final String  logdescription="select log_description from user_log where action_type ='UPDATE' order by log_date DESC LIMIT 1";
	
	public static final String count="select count(approved_by) from loading_summary  where voyage_id =?  and (pod_seq=? or port_sequence=?) and approved_by is not null and approved_dt is not null";
	
	public static final String CHECK_DEP_DT = "select case when bosp_dt<to_timestamp(?,'dd/mm/yyyy hh24:mi') then true else false end From vessel_departure_hdr where   voyage_no=? and port_sequence =?";
	
	public static final String GET_LAST_ID = "select max(crt_req_id) from vessel_arrival_hdr_crt_req";
	
	public static final String GET_DETAILS = "select created_by_cr as createdBy,coalesce(cost,0) as cost,cost_type as cntype,remarks_first_approval as remarks_first_approval,crt_req_id as rowId,level_one_approved as level1Approval,level_two_approved as level2Approval,crt_req_id as crreqid,arrival_rpt_id_cr as arrivalId,arrival_rpt_id as arrival_id,to_port_cr as portCode,voyage_id_cr as voyageId,vessel_cr as vesselName,port_sequence_cr as portSeq ,holiday as holiday,tugOvertime as tugOvertime from vessel_arrival_hdr_crt_req where crt_req_id = ?";
	
//	public static final String GET_DETAILS_to_Reject = "select created_by_cr as createdBy,coalesce(cost,0) as cost,cost_type as cntype,remarks_first_approval as remarks_first_approval,crt_req_id as rowId,level_one_approved as level1Approval,level_two_approved as level2Approval,crt_req_id as crreqid,arrival_rpt_id_cr as arrivalIdCR,arrival_rpt_id as arrival_id,to_port_cr as portCode,voyage_id_cr as voyageId,vessel_cr as vesselName,port_sequence_cr as portSeq ,holiday as holiday,tugOvertime as tugOvertime from vessel_arrival_hdr_crt_req where arrival_rpt_id = ?";

	public static final String LEVEL1_APPROVE_STATUS = "select level_one_approved from vessel_arrival_hdr_crt_req where  crt_req_id = ?";
	
	public static final String LEVEL2_APPROVE_STATUS = "select level_two_approved from vessel_arrival_hdr_crt_req where  crt_req_id = ?";
	
	public static final String UPDATE_APROVE_STATUS_PENDING_for_level = "update vessel_arrival_hdr_crt_req set level_two_approved='Pending',level_one_approved='Pending'  where crt_req_id = ?";

//	public static final String SELECT_BUNKER_TYPE_BY_ARRIVAL_ID_cr_req ="SELECT distinct b.bunker_id AS bunkerId, case when a.quantity_cr is null  then 0 else a.quantity_cr end AS quantityRate, "
//				+ "   b.bunker_description AS bunkerDescription,  a.vessel_arrival_id_cr as arrivalRptId FROM "
//				+ "   bunker_type b "
//				+ "   left join vessel_arrival_rob_dtl_crt_req a on  b.bunker_id=a.bunker_type_id_cr      and a.crt_req_id=?  "
//				+ "   left join  vessel_arrival_hdr_crt_req c on a.vessel_arrival_id_cr = c.arrival_rpt_id_cr WHERE b.active_flag='Y' order by b.bunker_id;";
	
	public static final String SELECT_BUNKER_TYPE_BY_ARRIVAL_ID_cr_req =
		    "SELECT distinct b.bunker_id AS bunkerId, "
		  + " coalesce(case b.bunker_id when 'BT012' then h.eosp_fo_qty "
		  + "                           when 'BT010' then h.eosp_do_qty "
		  + "                           else a.quantity_cr end, 0) AS quantityRate, "
		  + " b.bunker_description AS bunkerDescription, "
		  + " coalesce(a.vessel_arrival_id_cr, h.arrival_rpt_id_cr) as arrivalRptId "
		  + "FROM bunker_type b "
		  + "left join vessel_arrival_hdr_crt_req h on h.crt_req_id = ? "
		  + "left join vessel_arrival_rob_dtl_crt_req a on b.bunker_id = a.bunker_type_id_cr and a.crt_req_id = h.crt_req_id "
		  + "WHERE b.active_flag='Y' order by b.bunker_id";
	
    public static final String APROVE_STATUS_LEVEL1 = "update vessel_arrival_hdr_crt_req set level_one_approved='Level One Approved' where crt_req_id = ?";
    
    public static final String UPDATE_APROVE_STATUS_PENDING = "update vessel_arrival_hdr_crt_req set status='Pending',cost_type=?,remarks_first_approval=?,cost=? where crt_req_id = ?";
    
    public static final String UPDATE_COST_TYPE = "update vessel_arrival_hdr_crt_req set cost_type=?,cost=? where crt_req_id = ?";

    public static final String UPDATE_REJECT_STATUS = "update vessel_arrival_hdr_crt_req set status='Rejected' where crt_req_id = ?";

    public static String  REJECT_STATUS_LEVEL1 = "update vessel_arrival_hdr_crt_req set level_one_approved='Level One Rejected' where crt_req_id = ?";
    
    public static String  UPDATE_APROVE_STATUS = "update vessel_arrival_hdr_crt_req set status='Approved' where crt_req_id = ?";

    public static String  APROVE_STATUS_LEVEL2 = "update vessel_arrival_hdr_crt_req set level_two_approved='Level Two Approved' where crt_req_id = ?";
 
    public static String  REJECT_STATUS_LEVEL2 = "update vessel_arrival_hdr_crt_req set level_two_approved='Level Two Rejected', level2_apprej_date = now() where crt_req_id = ?";

//    public static final String SELECT_ARRIVAL_REPORT_BY_ID_CR_REQ = "SELECT coalesce(cost,0) as cost,cost_type as cntype,remarks_first_approval as remarks_first_approval, crt_req_id as rowId, "
//    + "arrival_rpt_id as arrivalId, "
//    + "voyage_id_cr AS voyageId, "
//    + "vessel_cr AS vesselCode, "
//    + "vessel_flag_cr AS vesselFlag, "
//    + "to_port_cr AS port, "
//    + "to_char(vessel_arrived_harbour_cr,'dd/mm/yyyy hh24:mi') AS harbourDate, "
//    + "to_char(vessel_pilot_station_cr,'dd/mm/yyyy hh24:mi') AS pilotStationDate, "
//    + "to_char(pilot_away_cr,'dd/mm/yyyy hh24:mi') AS pilotAway, "
//    + "to_char(anchored_cr,'dd/mm/yyyy hh24:mi') AS anchoredDate, "
//    + "to_char(anchored_away_cr,'dd/mm/yyyy hh24:mi') AS anchoredAwayDate, "
//    + "to_char(pilot_on_board_cr,'dd/mm/yyyy hh24:mi') AS pilotOnBoardDate, "
//    + "to_char(berthed_cr,'dd/mm/yyyy hh24:mi') AS birthedOnDate, "
//    + "berth_no_cr AS birthNo, "
//    + "no_of_tugs_cr AS noOfTugs, "
//    + "draff_fwd_cr AS forward, "
//    + "draff_aft_cr AS after, "
//    + "to_char(etd_cr,'dd/mm/yyyy hh24:mi') AS expectDepartDate, "
//    + "sailing_delay_hrs_cr AS berthingDelayHour, "
//    + "sailing_delay_min_cr AS berthingDelayMin, "
//    + "comments_cr AS comments, "
//    + "call_sign AS callSign, "
//    + "port_sequence_cr AS portSeq, "
//    + "v.tug_berthing_hrs_cr AS tugBirthTime, tug_1_hour_cr as tug1Hour, tug_1_min_cr as tug1Min, "
//    + "tug_2_hour_cr as tug2Hour, tug_2_min_cr as tug2Min, tug_3_hour_cr as tug3Hour, tug_3_min_cr as tug3Min, tug_4_hour_cr as tug4Hour, tug_4_min_cr as tug4Min, "
//    + "v.pilot_hrs_cr pilotHrs , v.tug_1_hp_cr as tug1hp ,v.tug_2_hp_cr as  tug2hp,v.tug_3_hp_cr as  tug3hp,v.tug_4_hp_cr as tug4hp,holiday as holiday,"
//    + "tugOvertime as tugOvertime,coalesce(diesel_price,'0') as dieselPrice, (case when '01/01/0001 00:00' = to_char(first_line_ashore, 'dd/mm/yyyy hh24:mi') then null else to_char(first_line_ashore, 'dd/mm/yyyy hh24:mi') end) as firstLineAshore, "
//    + "coalesce(arrival_speedboat_hrs,'0') as arrivalSpeedBoatHrs, (case when '01/01/0001 00:00' = to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleBerthDate, "
//    + "(case when '01/01/0001 00:00' = to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleUnBerthDate, coalesce(no_of_ropes_used,'0') as numberOfRopesUsed, coalesce(additional_tug_used,'NO') as additionalTugUsed, coalesce(neaping_priority,'NO') as neapingPriority FROM  vessel_arrival_hdr_crt_req v,  vessel_master vm  WHERE  v.vessel_cr=vm.vessel_code  AND arrival_rpt_id=? order by v.created_date_cr desc limit 1 ";

    public static final String SELECT_ARRIVAL_REPORT_BY_ID_CR_REQ = "SELECT coalesce(cost,0) as cost,cost_type as cntype,remarks_first_approval as remarks_first_approval, crt_req_id as rowId, "
    	    + "arrival_rpt_id as arrivalId, "
    	    + "voyage_id_cr AS voyageId, "
    	    + "vessel_cr AS vesselCode, "
    	    + "vessel_flag_cr AS vesselFlag, "
    	    + "to_port_cr AS port, "
    	    + "to_char(vessel_arrived_harbour_cr,'dd/mm/yyyy hh24:mi') AS harbourDate, "
    	    + "to_char(vessel_pilot_station_cr,'dd/mm/yyyy hh24:mi') AS pilotStationDate, "
    	    + "to_char(pilot_away_cr,'dd/mm/yyyy hh24:mi') AS pilotAway, "
    	    + "to_char(anchored_cr,'dd/mm/yyyy hh24:mi') AS anchoredDate, "
    	    + "to_char(anchored_away_cr,'dd/mm/yyyy hh24:mi') AS anchoredAwayDate, "
    	    + "to_char(pilot_on_board_cr,'dd/mm/yyyy hh24:mi') AS pilotOnBoardDate, "
    	    + "to_char(berthed_cr,'dd/mm/yyyy hh24:mi') AS birthedOnDate, "
    	    + "berth_no_cr AS birthNo, "
    	    + "no_of_tugs_cr AS noOfTugs, "
    	    + "draff_fwd_cr AS forward, "
    	    + "draff_aft_cr AS after, "
    	    + "to_char(etd_cr,'dd/mm/yyyy hh24:mi') AS expectDepartDate, "
    	    + "sailing_delay_hrs_cr AS berthingDelayHour, "
    	    + "sailing_delay_min_cr AS berthingDelayMin, "
    	    + "comments_cr AS comments, "
    	    + "call_sign AS callSign, "
    	    + "port_sequence_cr AS portSeq, "
    	    + "v.tug_berthing_hrs_cr AS tugBirthTime, tug_1_hour_cr as tug1Hour, tug_1_min_cr as tug1Min, "
    	    + "tug_2_hour_cr as tug2Hour, tug_2_min_cr as tug2Min, tug_3_hour_cr as tug3Hour, tug_3_min_cr as tug3Min, tug_4_hour_cr as tug4Hour, tug_4_min_cr as tug4Min, "
    	    + "v.pilot_hrs_cr pilotHrs , v.tug_1_hp_cr as tug1hp ,v.tug_2_hp_cr as  tug2hp,v.tug_3_hp_cr as  tug3hp,v.tug_4_hp_cr as tug4hp,holiday as holiday,"
    	    + "tugOvertime as tugOvertime,coalesce(diesel_price,'0') as dieselPrice, (case when '01/01/0001 00:00' = to_char(first_line_ashore, 'dd/mm/yyyy hh24:mi') then null else to_char(first_line_ashore, 'dd/mm/yyyy hh24:mi') end) as firstLineAshore, "
    	    + "coalesce(arrival_speedboat_hrs,'0') as arrivalSpeedBoatHrs, (case when '01/01/0001 00:00' = to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleBerthDate, "
    	    + "(case when '01/01/0001 00:00' = to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleUnBerthDate, coalesce(no_of_ropes_used,'0') as numberOfRopesUsed, coalesce(additional_tug_used,'NO') as additionalTugUsed, coalesce(neaping_priority,'NO') as neapingPriority, "
    	    
    	    // ==========================================
    	    // ADDED 33 COLUMNS FOR ROB EVENTS (NEW VALUES)
    	    // ==========================================
    	    + "to_char(anchor_drop_dt,'dd/mm/yyyy hh24:mi') AS anchorDropDate, "
    	    + "to_char(berthing_pob_dt,'dd/mm/yyyy hh24:mi') AS berthingPobDate, "
    	    + "to_char(all_fast_dt,'dd/mm/yyyy hh24:mi') AS allFastDate, "
    	    + "eosp_fo_qty AS harbourDateFoQty, eosp_do_qty AS harbourDateDoQty, to_char(eosp_do_dt,'dd/mm/yyyy hh24:mi') AS harbourDateDoDate, "
    	    + "pilot_station_fo_qty AS pilotStationDateFoQty, pilot_station_do_qty AS pilotStationDateDoQty, to_char(pilot_station_do_dt,'dd/mm/yyyy hh24:mi') AS pilotStationDateDoDate, "
    	    + "anchor_drop_fo_qty AS anchorDropFoQty, anchor_drop_do_qty AS anchorDropDoQty, to_char(anchor_drop_do_dt,'dd/mm/yyyy hh24:mi') AS anchorDropDoDate, "
    	    + "anchored_fo_qty AS anchoredDateFoQty, anchored_do_qty AS anchoredDateDoQty, to_char(anchored_do_dt,'dd/mm/yyyy hh24:mi') AS anchoredDateDoDate, "
    	    + "anchored_away_fo_qty AS anchoredAwayDateFoQty, anchored_away_do_qty AS anchoredAwayDateDoQty, to_char(anchored_away_do_dt,'dd/mm/yyyy hh24:mi') AS anchoredAwayDateDoDate, "
    	    + "pob_fo_qty AS pilotOnBoardDateFoQty, pob_do_qty AS pilotOnBoardDateDoQty, to_char(pob_do_dt,'dd/mm/yyyy hh24:mi') AS pilotOnBoardDateDoDate, "
    	    + "berthing_pob_fo_qty AS berthingPobFoQty, berthing_pob_do_qty AS berthingPobDoQty, to_char(berthing_pob_do_dt,'dd/mm/yyyy hh24:mi') AS berthingPobDoDate, "
    	    + "berthed_fo_qty AS birthedOnDateFoQty, berthed_do_qty AS birthedOnDateDoQty, to_char(berthed_do_dt,'dd/mm/yyyy hh24:mi') AS birthedOnDateDoDate, "
    	    + "all_fast_fo_qty AS allFastFoQty, all_fast_do_qty AS allFastDoQty, to_char(all_fast_do_dt,'dd/mm/yyyy hh24:mi') AS allFastDoDate, "
    	    + "pilot_away_fo_qty AS pilotAwayFoQty, pilot_away_do_qty AS pilotAwayDoQty, to_char(pilot_away_do_dt,'dd/mm/yyyy hh24:mi') AS pilotAwayDoDate "
    	    // ==========================================
    	    
    	    + "FROM  vessel_arrival_hdr_crt_req v,  vessel_master vm  WHERE  v.vessel_cr=vm.vessel_code  AND arrival_rpt_id=? order by v.created_date_cr desc limit 1 ";

    public static final String Get_vessel_Arr_list = "select crt_req_id as rowId,arrival_rpt_id_cr arrivalIdCR,arrival_rpt_id arrivalId,vessel_arrived_harbour_cr as arrivedDate,to_port_cr as port,voyage_id_cr as voyageId,vessel_cr as vesselId,port_sequence_cr as portSeq,case when level_one_approved = 'Pending' then 'false' when level_one_approved = 'Level One Rejected' then 'Level One Rejected' else 'true' end  as status1,case when level_two_approved = 'Pending' then 'false' when level_two_approved = 'Level Two Rejected' then 'Level Two Rejected' else 'true' end  as status2 from vessel_arrival_hdr_crt_req order by  arrival_rpt_id_cr desc";

    public static final String GET_Payer = "select acct_head_code from vendor_agent_mapping where emp_id =? limit 1";

    public static final String GET_currency = "select payer_curr_code from payer_master  where acct_head_code = ?";

    public static final String GET_exchangerate = "select payer_exg_rate from payer_master  where acct_head_code = ?";
    
    public static final String GET_Vendor = "select payer_acct_code from payer_supplier_mapping where supplier_acct_code = ? limit 1";

	public static final String GET_VENDOR_MAPPING_COUNT = "select count(*) from vendor_agent_mapping vam inner join  payer_supplier_mapping psm on psm.supplier_acct_code = vam.acct_head_code  where emp_id = ?";
	
	public static final String GET_Arrival_createdBy = "select created_by_cr from vessel_arrival_hdr_crt_req where arrival_rpt_id_cr = ?";

	public static final String email_id = "select email_id from employee_master  where emp_id  = ?";
	
	public static final String getemp = "select emp_id ||'-'|| emp_name  from employee_master where emp_id =?";


	public static final String INSERT_VESSEL_ARRIVAL_HDR_LOG = "INSERT "
			+ "INTO "
			+ "vessel_arrival_hdr_log "
			+ "(crt_req_id_log,arrival_rpt_id_log, "
			+ "voyage_id_log, "
			+ "vessel_log, "
			+ "to_port_log, "
			+ "vessel_flag_log, "
			+ "vessel_arrived_harbour_log, "
			+ "vessel_pilot_station_log, "
			+ "anchored_log, anchored_away_log,"
			+ "pilot_on_board_log, "
			+ "pilot_away_log, "
			+ "berthed_log, "
			+ "berth_no_log, "
			+ "draff_fwd_log, "
			+ "draff_aft_log, "
			+ "etd_log, "
			+ "sailing_delay_hrs_log, sailing_delay_min_log, "
			+ "comments_log, "
			+ "port_sequence_log, "
			+ "created_by_log, "
			+ "tug_1_hour_log, "
			+ "tug_1_min_log, "
			+ "tug_2_hour_log, "
			+ "tug_2_min_log, "
			+ "tug_3_hour_log, "
			+ "tug_3_min_log, "
			+ "tug_4_hour_log, "
			+ "tug_4_min_log, "
			+ "no_of_tugs_log, "
			+ "tug_berthing_hrs_log,"
			+ "created_date_log, "
			+ "pilot_hrs_log,"
			+ "diesel_price,"
			+ "wfm_log,"
			+ "wdu_log,"
			+ "wmv_log,"
			+ "first_line_ashore,"
			+ "arrival_speedboat_hrs,"
			+ "nsd_idle_berth_dt,"
			+ "nsd_idle_unberth_dt,"
			+ "no_of_ropes_used,"
			+ "additional_tug_used,"
			+ "neaping_priority"
			+ ") "
			+ "Values(:arrivalRptIdCR,:arrivalRptId,:voyageId,:vesselCode,:portCode,:vesselFlag,to_timestamp(:harbourDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotStationDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:anchoredDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:anchoredAwayDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotOnBoardDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotAway,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:berthedOnDate,'dd/mm/yyyy hh24:mi'),"
			+ ":berthNo,:draftFwd,:draftAft,to_timestamp(:etdDate,'dd/mm/yyyy hh24:mi'),"
			+ ":sailingDelayHrs,:sailingDelaryMins,:comments,:portSequence,:createdBy,:tug1Hour,:tug1Min,:tug2Hour,:tug2Min,:tug3Hour,:tug3Min,:tug4Hour,:tug4Min,:noOfTugs,:tugBerthingTime,now(),:pilotHrs,:dieselPrice,to_timestamp(:wfm,'dd/mm/yyyy hh24:mi'),:wdu,:wmv,to_timestamp(:firstLineAshore,'dd/mm/yyyy hh24:mi'),:arrivalSpeedBoatHrs,to_timestamp(:nsdIdleBerthDate,'dd/mm/yyyy hh24:mi'),to_timestamp(:nsdIdleUnberthDate,'dd/mm/yyyy hh24:mi'),:numberOfRopesUsed,:additionalTugUsed,:neapingPriority)";

	public static final String INSERT_VESSEL_ROB_DTL_LOG = "";
	
	public static final String SELECT_ARRIVAL_REPORT_BY_ID_LOG = "SELECT "
			+ "arrival_rpt_id_log as arrivalId, "
			+ "voyage_id_log AS voyageId, "
			+ "vessel_log AS vesselCode, "
			+ "vessel_flag_log AS vesselFlag, "
			+ "to_port_log AS port, "
			+ "to_char(vessel_arrived_harbour_log,'dd/mm/yyyy hh24:mi') AS harbourDate,"
			+ "to_char(vessel_pilot_station_log,'dd/mm/yyyy hh24:mi') AS pilotStationDate,"
			+ "to_char(pilot_away_log,'dd/mm/yyyy hh24:mi') AS pilotAway,"
			+ "to_char(anchored_log,'dd/mm/yyyy hh24:mi') AS anchoredDate,"
			+ "to_char(anchored_away_log,'dd/mm/yyyy hh24:mi') AS anchoredAwayDate,"
			+ "to_char(pilot_on_board_log,'dd/mm/yyyy hh24:mi') AS pilotOnBoardDate,"
			+ "to_char(berthed_log,'dd/mm/yyyy hh24:mi') AS birthedOnDate,"
			+ "berth_no_log AS birthNo, "
			+ "no_of_tugs_log AS noOfTugs, "
			+ "draff_fwd_log AS forward, "
			+ "draff_aft_log AS after, "
			+ "to_char(etd_log,'dd/mm/yyyy hh24:mi') AS expectDepartDate, "
			+ "sailing_delay_hrs_log AS berthingDelayHour,"
			+ "sailing_delay_min_log AS berthingDelayMin,"
			+ "comments_log AS comments, "
			+ "call_sign AS callSign, "

			+ "port_sequence_log AS portSeq, "
			+ "v.tug_berthing_hrs_log AS tugBirthTime, tug_1_hour_log as tug1Hour, tug_1_min_log as tug1Min, "
			+ "tug_2_hour_log as tug2Hour, tug_2_min_log as tug2Min, tug_3_hour_log as tug3Hour, tug_3_min_log as tug3Min, tug_4_hour_log as tug4Hour, tug_4_min_log as tug4Min, "
			+ "v.pilot_hrs_log pilotHrs, (case when '01/01/0001 00:00' = to_char(first_line_ashore, 'dd/mm/yyyy hh24:mi') then null else to_char(first_line_ashore, 'dd/mm/yyyy hh24:mi') end) as firstLineAshore, "
			+ "coalesce(arrival_speedboat_hrs,'0') as arrivalSpeedBoatHrs, (case when '01/01/0001 00:00' = to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleBerthDate, "
			+ "(case when '01/01/0001 00:00' = to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleUnBerthDate, coalesce(no_of_ropes_used,'0') as numberOfRopesUsed, coalesce(additional_tug_used,'NO') as additionalTugUsed, coalesce(neaping_priority,'NO') as neapingPriority FROM " + "vessel_arrival_hdr_log v, " + "vessel_master vm " + "WHERE " + "v.vessel_log=vm.vessel_code " + "AND arrival_rpt_id_log=?";

	public static final String SELECT_BUNKER_TYPE_BY_ARRIVAL_ID_LOG = "SELECT distinct b.bunker_id AS bunkerId, case when a.quantity_cr_log is null  then 0 else a.quantity_cr_log end AS quantityRate, " 
			  +" b.bunker_description AS bunkerDescription, ? as arrivalRptId FROM    "
			  +" bunker_type b "
			  +" left join vessel_arrival_rob_dtl_crt_req_log a on  b.bunker_id=a.bunker_type_id_cr_log     and a.vessel_arrival_id_cr_log=? "
			  +" left join  vessel_arrival_hdr_log c on a.vessel_arrival_id_cr_log = c.arrival_rpt_id_log WHERE b.active_flag='Y' order by b.bunker_id";

	public static final String LOG_COUNT = "select count(*) as count from vessel_arrival_hdr_log where arrival_rpt_id_log = ?";

	public static final String GET_DETAILS_reject = "select crt_req_id_log as arrivalIdCR,arrival_rpt_id_log as arrivalId,arrival_rpt_id_log as arrival_id from vessel_arrival_hdr_log where arrival_rpt_id_log=?";

	public static final String REJECT_STATUS_LEVEL2_FINAL = "update vessel_arrival_hdr_crt_req set level_two_approved='Level Two Rejected', level2_apprej_date = now() where arrival_rpt_id = ?";
	
	
	public static final String CHECK_EXCLUDE ="select count(*) from arrival_departure_exclude_voyage   where voyage in (select distinct voyage_id from vessel_arrival_hdr    where   arrival_rpt_id  =?)";

	public static final String GET_PORT_SEQ="(SELECT PORT_SEQUENCE FROM VOYAGE_PORT WHERE  voyage_id=?"
			+ "	and get_port_iso(FROM_PORT_ID)<>get_port_iso(TO_PORT_ID) order by PORT_SEQUENCE   limit 1)";

	public static final String GET_VOYAGE_PORT_DETAILS="with p as \r\n"
			+ " (\r\n"
			+ " SELECT VOYAGE_ID,get_port_iso(FROM_PORT_ID) FROM_PORT_ID,COALESCE(get_port_iso(TO_PORT_ID),'NIL')  TO_PORT_ID,PORT_SEQUENCE,is_next_voyage FROM VOYAGE_PORT  where voyage_id=? order by port_sequence\r\n"
			+ " ) ,dp as\r\n"
			+ " (\r\n"
			+ " select *,ROW_NUMBER () OVER (\r\n"
			+ "		ORDER BY PORT_SEQUENCE \r\n"
			+ "	) from p where FROM_PORT_ID <>TO_PORT_ID \r\n"
			+ " ), s as\r\n"
			+ " (\r\n"
			+ " select * from p where FROM_PORT_ID=TO_PORT_ID \r\n"
			+ " )  ,f as\r\n"
			+ " (\r\n"
			+ " select VOYAGE_ID,is_next_voyage,ROW_NUMBER,dp.FROM_PORT_ID,dp.TO_PORT_ID,dp.PORT_SEQUENCE,(select string_agg(s.PORT_SEQUENCE::char,',')  from s where s.PORT_SEQUENCE<dp.PORT_SEQUENCE \r\n"
			+ " and s.FROM_PORT_ID=dp.FROM_PORT_ID and s.PORT_SEQUENCE> COALESCE((select PORT_SEQUENCE from dp ddp where  ddp.ROW_NUMBER=dp.ROW_NUMBER-1),PORT_SEQUENCE-1)\r\n"
			+ "   group by FROM_PORT_ID )  combin_column\r\n"
			+ "    from dp where FROM_PORT_ID<>TO_PORT_ID )\r\n"
			+ "    select VOYAGE_ID ,FROM_PORT_ID,PORT_SEQUENCE,TO_PORT_ID ,is_next_voyage,COALESCE(combin_column,'0') combin_column from f";
			
			//"SELECT VOYAGE_PORT.VOYAGE_ID, get_port_iso(FROM_PORT_ID) FROM_PORT_ID,PORT_SEQUENCE,get_port_iso(TO_PORT_ID) TO_PORT_ID ,is_next_voyage FROM VOYAGE,VOYAGE_PORT WHERE VOYAGE_PORT.VOYAGE_ID=VOYAGE.VOYAGE_ID";
	
	public static final String GET_VOYAGE_DETAILS  ="SELECT VESSEL_ID,VESSEL_NAME,VOYAGE_ID,to_char(SCH_START_DATE,'dd/mm/yyyy') SCH_START_DATE,to_char(SCH_END_DATE,'dd/mm/yyyy') SCH_END_DATE FROM VOYAGE,VESSEL_MASTER WHERE VESSEL_MASTER.VESSEL_CODE=VOYAGE.VESSEL_ID  ";
			 
	public static final String GET_LOADING_DETAILS=" SELECT VOYAGE_ID,sum(ROUND((COALESCE(oog_slot_loss, 0)+COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) \r\n"
			+ "+ COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )+2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + \r\n"
			+ "COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ))) Teus,SUM(ROUND(TOTAL_WEIGHT)) WGT,sum((COALESCE(R20, 0)+COALESCE(R40, 0))) Reffer \r\n"
			+ " FROM LOADING_SUMMARY WHERE APPROVED_BY IS NOT NULL ";
	
	public static final String GET_BOOOKING_DETAILS=" select VOYAGE_NO,POL,polseq, sum((COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IM51_20,0) ) \r\n"
			+ "+2 *(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) +\r\n"
			+ " COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IM51_40,0) )) as Teus,SUM(WEIGHT) as WEIGHT  from BOOKING_REQUEST_DETAIL,BOOKING_REQUEST_HEADER WHERE BOOKING_REQUEST_DETAIL.BOOK_REQ_ID=BOOKING_REQUEST_HEADER.BOOK_REQ_ID\r\n"
			+ " and BOOKING_REQUEST_DETAIL.APPROVED_BY IS NOT NULL ";
	
	public static final String GET_SLOT_LIST="SELECT distinct SLOT_CODE ,get_company(SLOT_CODE) AS slot_name FROM LOADING_SUMMARY WHERE SLOT_CODE IS NOT NULL ";
	
	public static final String GET_TOTAL_LOADING_DETAILS=" SELECT VOYAGE_ID,get_port_iso(POL) POL,PORT_SEQUENCE,sum(ROUND((COALESCE(oog_slot_loss, 0)+COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) \r\n"
			+ "+ COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )+2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + \r\n"
			+ "COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ))) Teus,SUM(ROUND(TOTAL_WEIGHT)) WGT,sum((COALESCE(R20, 0)+COALESCE(R40, 0))) Reffer\r\n"
			+ " FROM LOADING_SUMMARY WHERE APPROVED_BY IS NOT NULL ";
	
	public static final String GET_ROB_CONTAINER= "with pp as \r\n"
			+ "(\r\n"
			+ "SELECT VOYAGE_ID,get_port_iso(FROM_PORT_ID) FROM_PORT_ID,COALESCE(get_port_iso(TO_PORT_ID),'NIL')  TO_PORT_ID,PORT_SEQUENCE,is_next_voyage FROM VOYAGE_PORT  \r\n"
			+ "where is_next_voyage='N' and voyage_id=? order by port_sequence\r\n"
			+ "),p as(\r\n"
			+ "SELECT * FROM pp where  FROM_PORT_ID<>TO_PORT_ID\r\n"
			+ "), sas as(\r\n"
			+ "select get_port_iso(POD) POD,SLOT_CODE,ROUND((COALESCE(oog_slot_loss, 0)+COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) \r\n"
			+ "+ COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )+2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + \r\n"
			+ "COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) )) Teus,ROUND(TOTAL_WEIGHT) WGT \r\n"
			+ "from loading_summary\r\n"
			+ "inner join  (select loading_id from loading_summary where voyage_id in (select PRE_VOYAGE from voyage where voyage_id=?)) b on b.loading_id=loading_summary.loading_id\r\n"
			+ "inner join voyage_port on (loading_summary.voyage_id=voyage_port.voyage_id and POD=FROM_PORT_ID \r\n"
			+ "and POD_SEQ::int=voyage_port.PORT_SEQUENCE  ) where  is_next_voyage='Y' \r\n"
			+ "), f as (select Teus,WGT ,POD,(select MIN(PORT_SEQUENCE) from p where p.FROM_PORT_ID=sas.POD) CURR_PORT_SEQUENCE,SLOT_CODE from sas)\r\n"
			+ "select sum( Teus)  Teus,sum(WGT) WGT,CURR_PORT_SEQUENCE,POD from f  where 1=1 and CURR_PORT_SEQUENCE > (SELECT PORT_SEQUENCE FROM P order by PORT_SEQUENCE   limit 1) ";
	
	public static final String GET_ALLOCATION_DETAILS = "select SUM(COALESCE(TOTAL_TUES,0)) TOTAL_TUES,SUM(COALESCE(Weight,0)) Weight  from  VOYAGE_SERVICE_ALLOCATION  where  alloc_type='V'";
	public static final String GET_SERVICEALLOCATION ="select SUM(COALESCE(nhs_moves,0)) TOTAL_NHS_MOVES,SUM(COALESCE(teus,0)) TOTAL_TUES,SUM(COALESCE(weight,0)) Weight,max(created_datetime)  from service_allocation where alloc_type ='V' ";
	
	public static final String AGENT_EMAIL_PICK = " select email from email_bank_service where sector_code = ? and email not in ('appsupport@marsaocean.com') ";


	public static final String GET_LIST_BY_CHART_SEARCH =  
			          " vessel_sailed,va.voyage_id as voyagecode,COALESCE((date_part('epoch'::text, vd.vessel_sailed - (SELECT GREATEST(vd.completed_discharge, vd.completed_loading))) / 3600::double precision)::numeric(18,2),0) as idleBerth, "
					+ "COALESCE((date_part('epoch'::text, (SELECT LEAST(vd.commenced_discharge, vd.commenced_loading)) - berthed ) / 3600::double precision)::numeric(18,2),0) as idlePostTime, "
					+ "COALESCE((date_part('epoch'::text, vd.vessel_sailed - (SELECT GREATEST(vd.completed_discharge, vd.completed_loading))) / 3600::double precision)::numeric(18,2),0) as idleUnBerth, "
					+ "COALESCE((date_part('epoch'::text, va.pilot_on_board-va.vessel_arrived_harbour ) / 3600::double precision)::numeric(18,2),0) berthingDelay, COALESCE((date_part('epoch'::text, (SELECT GREATEST(vd.completed_discharge, vd.completed_loading)) - (SELECT LEAST(vd.commenced_discharge, vd.commenced_loading)) ) / 3600::double precision)::numeric(18,2),0) as opshrs, "
					+ "count(vc.departure_id) as crans, "
					+ "COALESCE(COALESCE(t.totalmoves, 0) / NULLIF(CASE WHEN date_part('epoch'::text, vessel_sailed - berthed) / 3600::double precision = 0 THEN 1 ELSE date_part('epoch'::text,vessel_sailed - berthed) / 3600::double precision END, 0),0)::numeric(18,2) as berthProd,"
					+ " t.loadtotal20,t.loadtotal40, t.dischargetotal20,t.dischargetotal40,totalmoves, total20moves, total40moves, coalesce((t.loadtotal20 + t.loadtotal40), 0) totLoad,coalesce((t.dischargetotal20 + t.dischargetotal40), 0) totDischarge,coalesce(((t.loadtotal20 * 1)+(t.loadtotal40 * 2)+t.loadslotloss),0) loadTeus,coalesce(((t.dischargetotal20 * 1)+(t.dischargetotal40 * 2)+t.discslotloss),"
					+ " 0) dischargeTeus,coalesce(((t.total20moves * 1)+(t.total40moves * 2)+t.loadslotloss+t.discslotloss),0) totalTeus, "
					+ " (loadtonnage)::numeric(18,0),(disctonnage)::numeric(18,0),(totaltonnage)::numeric(18,0), "
					+ "COALESCE((date_part('epoch'::text, bosp_dt - va.vessel_arrived_harbour ) / 3600::double precision)::numeric(18,2),0) portStay ,COALESCE((date_part('epoch'::text, vessel_sailed - berthed ) / 3600::double precision)::numeric(18,2),0) berthStay,totalladen as totalladen,totalmty as totalmty "
					+ ",loadmty20,loadmty40,loadladen20,loadladen40,dismty20,dismty40,disladen20,disladen40, vd.tugs_for_sailing deptugsused, mtd.mandtugsused depmandtugused, mtd.bowthrustused depbowthrusters, va.no_of_tugs arrtugsused, mta.mandtugsused arrmandtugused, mta.bowthrustused arrbowthrusters "
					+ "FROM   vessel_arrival_hdr va "
					+ "left join vessel_arrival_mand_tugs mta on  mta.arrival_id = va.arrival_rpt_id "
					+ "INNER JOIN vessel_departure_hdr vd ON vd.vessel_name = va.vessel AND vd.voyage_no = va.voyage_id AND vd.port_id = va.to_port AND va.port_sequence = vd.port_sequence "
					+ "left join vessel_departure_crane vc on vc.departure_id=vd.departure_id "
					+ "left join vessel_departure_mand_tugs mtd on mtd.departure_id = vd.departure_id "
					+ "INNER JOIN vessel_master vm ON vm.vessel_code = va.vessel "
					+ "INNER JOIN voyage v ON v.voyage_id = va.voyage_id "
					+ "left join voyage_port vp on vp.voyage_id = va.voyage_id and vp.port_sequence = va.port_sequence::integer and vp.from_port_id = va.to_port "
					+ "LEFT join (select voyage_no,port,portseq,sum(totalmoves) as totalmoves,loadtotal20,loadtotal40,dischargetotal20,dischargetotal40,total20moves,total40moves,loadtonnage,disctonnage,totaltonnage,totalladen,totalmty,loadmty20,loadmty40,loadladen20,loadladen40,dismty20,dismty40,disladen20,disladen40, sum(loadslotloss) loadslotloss, sum(discslotloss) discslotloss"
					+ " from fn_load_discharge_moves(null,null,null)  group by  voyage_no,port,portseq,loadtotal20,loadtotal40,dischargetotal20,dischargetotal40,total20moves,total40moves,loadtonnage,disctonnage,totaltonnage,totalladen,totalmty,loadmty20,loadmty40,loadladen20,loadladen40,dismty20,dismty40,disladen20,disladen40 ) t "
					+ "ON t.voyage_no = vd.voyage_no  and vp.from_port_id=t.port and t.portseq=va.port_sequence::integer ";


	public static final String GET_COMPILED_CHART_SEARCH = " string_agg(voyagecode||'~'||loadteus,',') voyageloadT, "
			+ "string_agg(voyagecode||'~'||dischargeteus,',') voyagediscT ,string_agg(voyagecode||'~'||totalteus,',') voyagetotalT, "
			+ "string_agg(voyagecode||'~'||idleBerth,',') voyageidleBerth, "
			+ "string_agg(voyagecode||'~'||idleUnBerth,',') voyageidleUnBerth, "
			+ "string_agg(voyagecode||'~'||idlePostTime,',') voyageidlePostTime, "
			+ "string_agg(voyagecode||'~'||berthingDelay,',') voyageberthingDelay, "
			+ "string_agg(voyagecode||'~'||opshrs,',') voyageopshrs, "
			+ "string_agg(voyagecode||'~'||berthProd,',') voyageberthProd, "
			+ "string_agg(voyagecode||'~'||arrtugsused,',') voyagearrtugused, "
			+ "string_agg(voyagecode||'~'||arrmandtugused,',') voyagearrmandtugused, "
			+ "string_agg(voyagecode||'~'||arrbowthrusters,',') voyagearrbowthrusters, "
			+ "string_agg(voyagecode||'~'||deptugsused,',') voyagedeptugused, "
			+ "string_agg(voyagecode||'~'||depmandtugused,',') voyagedepmandtugused, "
			+ "string_agg(voyagecode||'~'||depbowthrusters,',') voyagedepbowthrusters, "
			+ "string_agg(voyagecode||'~'||loadtotal20,',') voyageloadtotal20, "
			+ "string_agg(voyagecode||'~'||loadtotal40,',') voyageloadtotal40, "
			+ "string_agg(voyagecode||'~'||dischargetotal20,',') voyagedischargetotal20, "
			+ "string_agg(voyagecode||'~'||dischargetotal40,',') voyagedischargetotal40, "
			+ "string_agg(voyagecode||'~'||totalMoves,',') voyagetotalMoves, "
			+ "string_agg(voyagecode||'~'||totLoad,',') voyageidtotLoad, "
			+ "string_agg(voyagecode||'~'||totDischarge,',') voyagetotDischarge, "
			+ "string_agg(voyagecode||'~'||dismoves,',') voyagedismoves, "
			+ "string_agg(voyagecode||'~'||(bmph)::numeric(18,2),',') voyagebmph, "
			+ "string_agg(voyagecode||'~'||cmph,',') voyagecmph, "
			+ "string_agg(voyagecode||'~'||shiftingDelay,',') voyageshiftingDelay, "
			+ "string_agg(voyagecode||'~'||loadmoves,',') voyageloadmoves, "
			+ "string_agg(voyagecode||'~'||portStay,',') voyageportStay, "
			+ "string_agg(voyagecode||'~'||berthStay,',') voyageberthStay, "
			+ "string_agg(voyagecode||'~'||loadtonnage,',') voyageloadtonnage, "
			+ "string_agg(voyagecode||'~'||disctonnage,',') voyagedisctonnage, "
			+ "string_agg(voyagecode||'~'||totaltonnage,',') voyagetotaltonnage, "
			+ "string_agg(voyagecode||'~'||totalladen,',') voyagetotalladen, "
			+ "string_agg(voyagecode||'~'||totalmty,',') voyagetotalmty, "
			 + "string_agg(voyagecode||'~'||loadmty20,',') voyageloadmty20, "
			 + "string_agg(voyagecode||'~'||loadmty40,',') voyageloadmty40, "
			 + "string_agg(voyagecode||'~'||loadladen20,',') voyageloadladen20, "
			 + "string_agg(voyagecode||'~'||loadladen40,',') voyageloadladen40, "
			 + "string_agg(voyagecode||'~'||dismty20,',') voyagedismty20, "
			 + "string_agg(voyagecode||'~'||dismty40,',') voyagedismty40, "
			 + "string_agg(voyagecode||'~'||disladen20,',') voyagedisladen20, "
			 + "string_agg(voyagecode||'~'||disladen40,',') voyagedisladen40, "
			+ "GREATEST(sum(idleBerth)::numeric(18,2),0) idleBerth, "
			+ "GREATEST(avg(idleUnBerth)::numeric(18,2),0) idleUnBerth, "
			+ "GREATEST(sum(idlePostTime)::numeric(18,2),0) idlePostTime, "
			+ "GREATEST(sum(berthingDelay)::numeric(18,2),0) berthingDelay, "
			+ "GREATEST(avg(opshrs)::numeric(18,2),0) opshrs, "
			+ "GREATEST(avg(scrans)::numeric(18,2),0) scrans, "
			+ "GREATEST(avg(berthProd)::numeric(18,2),0) berthProd, "
			+ "GREATEST(sum(arrtugsused)::numeric(18,2),0) arrtugused, "
			+ "GREATEST(sum(arrmandtugused)::numeric(18,2),0) arrmandtugused, "
			+ "GREATEST(sum(arrbowthrusters)::numeric(18,2),0) arrbowthrusters, "
			+ "GREATEST(sum(deptugsused)::numeric(18,2),0) deptugused, "
			+ "GREATEST(sum(depmandtugused)::numeric(18,2),0) depmandtugused, "
			+ "GREATEST(sum(depbowthrusters)::numeric(18,2),0) depbowthrusters, "
			+ "GREATEST(sum(loadtotal20)::numeric(18,2),0) loadtotal20, "
			+ "GREATEST(sum(loadtotal40)::numeric(18,2),0) loadtotal40, "
			+ "GREATEST(sum(dischargetotal20)::numeric(18,2),0) dischargetotal20, "
			+ "GREATEST(sum(dischargetotal40)::numeric(18,2),0) dischargetotal40, "
			+ "GREATEST(sum(totalMoves)::numeric(18,2),0) totalMoves, "
			+ "GREATEST(sum(totLoad)::numeric(18,2),0) totLoad, "
			+ "GREATEST(sum(totDischarge)::numeric(18,2),0) totDischarge, "
			+ "GREATEST(sum(dismoves)::numeric(18,2),0) dismoves, "
			+ "GREATEST(avg(bmph)::numeric(18,2),0) bmph, "
			+ "GREATEST(avg(cmph)::numeric(18,2),0) cmph, "
			+ "GREATEST(avg(shiftingDelay)::numeric(18,2),0) shiftingDelay, "
			+ "GREATEST(sum(loadmoves)::numeric(18,2),0) loadmoves, "
			+ "GREATEST(sum(portStay)::numeric(18,2),0) portStay, "
			+ "GREATEST(sum(berthStay)::numeric(18,2),0) berthStay, "
			+ "GREATEST(sum(loadteus)::numeric(18,2),0) loadteus, "
			+ "GREATEST(sum(dischargeteus)::numeric(18,2),0) dischargeteus, "
			+ "GREATEST(sum(totalteus)::numeric(18,2),0) totalteus, "
			+ "GREATEST(sum(loadtonnage)::numeric(18,2),0) loadtonnage, "
			+ "GREATEST(sum(disctonnage)::numeric(18,2),0) disctonnage, "
			+ "GREATEST(sum(totaltonnage)::numeric(18,2),0) totaltonnage, "
			+ "GREATEST(sum(totalladen)::numeric(18,2),0) totalladen, "
			+ "GREATEST(sum(totalmty)::numeric(18,2),0) totalmty, " 
			+ "GREATEST(sum(loadmty20)::numeric(18,2),0) loadmty20, "
			 + "GREATEST(sum(loadmty40)::numeric(18,2),0) loadmty40, "
			 + "GREATEST(sum(loadladen20)::numeric(18,2),0) loadladen20, "
			 + "GREATEST(sum(loadladen40)::numeric(18,2),0) loadladen40, "
			 + "GREATEST(sum(dismty20)::numeric(18,2),0) dismty20, "
			 + "GREATEST(sum(dismty40)::numeric(18,2),0) dismty40, "
			 + "GREATEST(sum(disladen20)::numeric(18,2),0) disladen20, "
			 + "GREATEST(sum(disladen40)::numeric(18,2),0) disladen40, "
			+ "GREATEST(avg(idleBerth)::numeric(18,2),0) avgidleBerth, "
			+ "GREATEST(avg(idlePostTime)::numeric(18,2),0) avgidlePostTime, "
			+ "GREATEST(avg(berthingDelay)::numeric(18,2),0) avgberthingDelay, "
			+ "GREATEST(avg(loadtotal20)::numeric(18,2),0) avgloadtotal20, "
			+ "GREATEST(avg(loadtotal40)::numeric(18,2),0) avgloadtotal40, "
			+ "GREATEST(avg(dischargetotal20)::numeric(18,2),0) avgdischargetotal20, "
			+ "GREATEST(avg(dischargetotal40)::numeric(18,2),0) avgdischargetotal40, "
			+ "GREATEST(avg(totalMoves)::numeric(18,2),0) avgtotalMoves, "
			+ "GREATEST(avg(totLoad)::numeric(18,2),0) avgtotLoad, "
			+ "GREATEST(avg(totDischarge)::numeric(18,2),0) avgtotDischarge, "
			+ "GREATEST(avg(dismoves)::numeric(18,2),0) avgdismoves, "
			+ "GREATEST(avg(loadmoves)::numeric(18,2),0) avgloadmoves, "
			+ "GREATEST(avg(portStay)::numeric(18,2),0) avgportStay, "
			+ "GREATEST(avg(berthStay)::numeric(18,2),0) avgberthStay, "
			+ "GREATEST(avg(loadteus)::numeric(18,2),0) avgloadteus, "
			+ "GREATEST(avg(dischargeteus)::numeric(18,2),0) avgdischargeteus, "
			+ "GREATEST(avg(totalteus)::numeric(18,2),0) avgtotalteus, "
			+ "GREATEST(avg(loadtonnage)::numeric(18,2),0) avgloadtonnage, "
			+ "GREATEST(avg(disctonnage)::numeric(18,2),0) avgdisctonnage, "
			+ "GREATEST(avg(totaltonnage)::numeric(18,2),0) avgtotaltonnage, "
			+ "GREATEST(avg(totalladen)::numeric(18,2),0) avgtotalladen, "
			+ "GREATEST(avg(totalmty)::numeric(18,2),0) avgtotalmty, " 
			+ "GREATEST(avg(loadmty20)::numeric(18,2),0) avgloadmty20, "
			 + "GREATEST(avg(loadmty40)::numeric(18,2),0) avgloadmty40, "
			 + "GREATEST(avg(loadladen20)::numeric(18,2),0) avgloadladen20, "
			 + "GREATEST(avg(loadladen40)::numeric(18,2),0) avgloadladen40, "
			 + "GREATEST(avg(dismty20)::numeric(18,2),0) avgdismty20, "
			 + "GREATEST(avg(dismty40)::numeric(18,2),0) avgdismty40, "
			 + "GREATEST(avg(disladen20)::numeric(18,2),0) avgdisladen20, "
			 + "GREATEST(avg(disladen40)::numeric(18,2),0) avgdisladen40 "
			+ " from get_compiled_chart(?, ?, ?, ?, ?, ?) ";


	public static final String HARBOUR_ONHIRED = "select to_char(on_hire_from, 'dd/mm/yyyy hh24:mi') onhiredt from on_hire oh where oh.voyage_id = ?";

	public static final String INSERT_TUGS_Mandatory = "INSERT INTO vessel_arrival_mand_tugs (arrival_id,mandTugsUsed,isBowThrustOpr,bowThrustUsed,mandRemarks) VALUES (?,?,?,?,?)";

	public static final String INSERT_TUGS_Mandatory_CR_REQ = "INSERT INTO vessel_arrival_mand_tugs_cr_req (arrival_id,crt_req_id,mandTugsUsed,isBowThrustOpr,bowThrustUsed,mandRemarks) VALUES (?,?,?,?,?,?)";

	public static final String SELECT_TUGS_Mandatory = "select mandTugsUsed,isBowThrustOpr,bowThrustUsed,mandRemarks from vessel_arrival_mand_tugs where arrival_id = ?";

	public static final String DELETE_Tugs_Mandatory = "delete from vessel_arrival_mand_tugs where arrival_id = ?";

	public static final String UPDATE_TUGS_Mandatory = "update vessel_arrival_mand_tugs set mandTugsUsed = ?, isBowThrustOpr = ?, bowThrustUsed = ?, mandRemarks = ? where arrival_id = ?";

	public static final String SELECT_TUGS_Mandatory_CR_REQ = "select mandTugsUsed,isBowThrustOpr,bowThrustUsed,mandRemarks from vessel_arrival_mand_tugs_cr_req where crt_req_id = ?";

	public static final String INSERT_TUGS_Mandatory_Log = "INSERT INTO vessel_arrival_mand_tugs_log (arrival_id,arrival_cr_id,mandTugsUsed,isBowThrustOpr,bowThrustUsed,mandRemarks) VALUES (?,?,?,?,?,?)";

	public static final String SELECT_TUGS_Mandatory_Log =  "select mandTugsUsed,isBowThrustOpr,bowThrustUsed,mandRemarks from vessel_arrival_mand_tugs_log where arrival_cr_id = ?";
			
			/*
			 * + "GREATEST(avg(loadladen)::numeric(18,2),0) avgloadladen, " +
			 * "GREATEST(avg(loadmty)::numeric(18,2),0) avgloadmty, " +
			 * "GREATEST(avg(disladen)::numeric(18,2),0) avgdisladen, " +
			 * "GREATEST(avg(dismty)::numeric(18,2),0) avgdismty, "
			 */
			
			 

	public static String getActiveVesselByport(String port) {
		
		String SELECT_ACTIVE_VESSELS = "select distinct vsm.vessel_code as id, vm.vessel_code || '-' || vm.vessel_name as text from vessel_service_master vsm left join vessel_master vm on vm.vessel_code = vsm.vessel_code where sector_code in ( select sector_id from sector_port sp where port_id = '"+port+"') ";
 		 
		return SELECT_ACTIVE_VESSELS;
	}
	
	public static String checkPrevVoyageClose = " select count(*) from actual_voyage_time avt where avt.voyage_no in (select v.pre_voyage from voyage v where v.voyage_id=?) ";

	public static String getPrevVoyageClosingDate = " select avt.completion_date from actual_voyage_time avt where avt.voyage_no in (select v.pre_voyage from voyage v where v.voyage_id=?) ";

	public static String getPrevVoyageBunkerQty = " select coalesce(avt.from_fo,0) as from_fo,coalesce(avt.from_do,0) as from_do,coalesce(avt.from_lsmgo,0) as from_lsmgo,coalesce(avt.from_vlsfo,0) as from_vlsfo from actual_voyage_time avt where avt.voyage_no in (select v.pre_voyage from voyage v where v.voyage_id=?) ";

}


