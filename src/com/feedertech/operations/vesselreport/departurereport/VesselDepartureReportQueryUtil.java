package com.feedertech.operations.vesselreport.departurereport;

public class VesselDepartureReportQueryUtil {

	public static final String SELECT_ACTIVE_VESSELS = "SELECT " + "DISTINCT bkr.vessel_id as id, "
			+ "bkr.vessel_id || '-' || v.vessel_name as text " + "FROM " + "booking_request_header bkr, " + "vessel_master v " + "WHERE "
			+ "bkr.vessel_id = v.vessel_code " + "AND vessel_name is not null " + "ORDER BY " + "bkr.vessel_id || '-' || v.vessel_name ";

	public static final String SELECT_VOYAGE_BY_VESSEL_ID = "SELECT " + "DISTINCT voyage_id as id, " + "voyage_id as text " + "FROM " + "voyage "
			+ "WHERE " + "vessel_id= ? " + "AND voyage_id is not null " + "ORDER BY " + "voyage_id";

	public static final String getPortByVoyageId(String portCodes) {
		String SELECT_PORT_BY_VOYAGE_ID = "SELECT " + "COALESCE(vp.port_sequence,0) || ' - ' || vp.from_port_id AS id, "
				+ "COALESCE(vp.port_sequence,0) || ' - ' || p.port_name AS text, p.country_id as country_id " + "FROM " + "voyage_port vp, " + "port_master p " + "where "
				+ "vp.from_port_id = p.port_code " + "AND vp.voyage_id=? " + "AND vp.from_port_id is not null ";
		if (portCodes != null) {
			SELECT_PORT_BY_VOYAGE_ID += "AND vp.from_port_id in(" + portCodes + ")";
		}
		SELECT_PORT_BY_VOYAGE_ID += "ORDER BY vp.port_sequence";
		return SELECT_PORT_BY_VOYAGE_ID;
	}
	
	public static final String getPortByVoyageId_SINGAPORE_TEAM(String portCodes) {
		String SELECT_PORT_BY_VOYAGE_ID = "SELECT " + "COALESCE(vp.port_sequence,0) || ' - ' || vp.from_port_id AS id, "
				+ "COALESCE(vp.port_sequence,0) || ' - ' || p.port_name AS text, p.country_id as country_id " + "FROM " + "voyage_port vp, " + "port_master p " + "where "
				+ "vp.from_port_id = p.port_code " + "AND vp.voyage_id=? " + "AND vp.from_port_id is not null ";
		SELECT_PORT_BY_VOYAGE_ID += portCodes + "ORDER BY vp.port_sequence";
		return SELECT_PORT_BY_VOYAGE_ID;
	}
	
	public static final String searchDepartureReport(VesselDepartureReportBean departureReport, String userPort) {
		String searchdepartureReport = "select departure_id as departureId,voyage_no as voyageId, port_id as portCode, d.port_sequence as portSeq, v.vessel_name as vesselName, "
				+ "TO_CHAR(contacted_pilot_for_sail,'dd/mm/yyyy hh24:mi') as vesselReadyForSail,TO_CHAR(vessel_sailed,'dd/mm/yyyy hh24:mi') as vesselUnberthed, "
				+ "case when COALESCE(est.jv_count,0)>0  then 'A' else 'P' end as estimatestatus, "
				+ "(select case when status ='Approved' or status='Rejected'  then 'true' else 'false' end as status "
				+ "from vessel_departure_hdr_crt_req vdhct where vdhct.departure_id= d.departure_id order by departure_id_cr desc limit 1)  as status "
				+ "from vessel_departure_hdr d inner join vessel_master v on upper(v.VESSEL_code)=upper(d.VESSEL_NAME) "
				+ "left join estimates e on d.voyage_no = e.voyage_code "
				+ "left join (select voyage_code,port,port_sequence,count(journal_no) jv_count from estimates_dtl "
				+ "group by voyage_code,port,port_sequence order by voyage_code,port,port_sequence)  est on "
				+ "est.voyage_code=d.voyage_no and est.port=d.port_id and est.port_sequence::int=d.port_sequence::int "
				+ " ";
		boolean isWhere = false;
		if (departureReport.getVoyageId() != null && !departureReport.getVoyageId().trim().isEmpty()) {
			isWhere = true;
			searchdepartureReport = searchdepartureReport + " where d.VOYAGE_NO = '" + departureReport.getVoyageId() + "'";
		}
		if (departureReport.getPortCode() != null && !departureReport.getPortCode().trim().isEmpty()) {
			searchdepartureReport = searchdepartureReport + " and d.port_id = '" + departureReport.getPortCode() + "'";
		}
		if (departureReport.getPortSeq() != null && !departureReport.getPortSeq().trim().isEmpty()
				&& !departureReport.getPortSeq().trim().equals("0")) {
			searchdepartureReport = searchdepartureReport + " and d.PORT_SEQUENCE = '" + departureReport.getPortSeq() + "'";
		}
		if (userPort != null) {
			if(!isWhere){
				searchdepartureReport = searchdepartureReport + " where "; 
			}else{
				searchdepartureReport = searchdepartureReport + " and "; 
			}
			searchdepartureReport = searchdepartureReport + " d.port_id in (" + userPort + ")";
		}
		searchdepartureReport = searchdepartureReport + " order by departure_id desc";
		return searchdepartureReport;
	}

	/*public static final String searchDepartureReport(VesselDepartureReportBean departureReport, String userPort) {
		String searchdepartureReport = "select departure_id as departureId," + "voyage_no as voyageId, port_id as portCode, "
				+ "port_sequence as portSeq, v.vessel_name as vesselName,"
				+ "TO_CHAR(contacted_pilot_for_sail,'dd/mm/yyyy hh24:mi') as vesselReadyForSail,"
				+ "TO_CHAR(vessel_sailed,'dd/mm/yyyy hh24:mi') as vesselUnberthed, case when (select count(*) from voyagecompletionDate where (status ='A' or status='PA')"
						 +" and completion_date is not null and d.VOYAGE_NO=voyage_id) >0 then 'A' else '' end  eStatus  " 
				+ "from vessel_departure_hdr d "
				+ "inner join vessel_master v on upper(v.VESSEL_code)=upper(d.VESSEL_NAME) "
				+ "left join estimates e on d.voyage_no = e.voyage_code ";
		boolean isWhere = false;
		if (departureReport.getVoyageId() != null && !departureReport.getVoyageId().trim().isEmpty()) {
			isWhere = true;
			searchdepartureReport = searchdepartureReport + " where d.VOYAGE_NO = '" + departureReport.getVoyageId() + "'";
		}
		if (departureReport.getPortCode() != null && !departureReport.getPortCode().trim().isEmpty()) {
			searchdepartureReport = searchdepartureReport + " and d.port_id = '" + departureReport.getPortCode() + "'";
		}
		if (departureReport.getPortSeq() != null && !departureReport.getPortSeq().trim().isEmpty()
				&& !departureReport.getPortSeq().trim().equals("0")) {
			searchdepartureReport = searchdepartureReport + " and d.PORT_SEQUENCE = '" + departureReport.getPortSeq() + "'";
		}
		if (userPort != null) {
			if(!isWhere){
				searchdepartureReport = searchdepartureReport + " where "; 
			}else{
				searchdepartureReport = searchdepartureReport + " and "; 
			}
			searchdepartureReport = searchdepartureReport + " d.port_id in (" + userPort + ")";
		}
		searchdepartureReport = searchdepartureReport + " order by departure_id desc";
		return searchdepartureReport;
	}*/

	public static final String CHECK_DEPARTURE_REPORT = "select COUNT(departure_id)  from VESSEL_DEPARTURE_HDR "
			+ "where voyage_no =? and port_id =? and port_sequence = ?";
	
	public static final String CHECK_DEPARTURE_REPORT_PORT_SEQ = "select COUNT(departure_id)  from VESSEL_DEPARTURE_HDR "
			+ "where voyage_no =? AND port_sequence = ?";

	public static final String CHECK_ARRIVAL_REPORT = "select count(*) from VESSEL_ARRIVAL_HDR where  "
			+ " voyage_id= ? and To_Port=? and port_sequence = ? ";

	public static final String SELECT_NEXT_PORT = "select port_code from voyage_port,port_master"
			+ " where from_port_id = port_code and voyage_id = ? and port_sequence = ?";

	public static final String SELECT_VESSEL_SPEED_BY_VESSEL_CODE = "select vessel_name, vessel_speed from vessel_master where vessel_code=?";

//	public static final String SELECT_BUNKER_ROB_ARRIVAL = "select  distinct c.bunker_id as bunkerId," + "c.bunker_description as bunkerDescription,"
//			+ "COALESCE(b.quantity,0) as robArrival, 'Y' as robStatus from vessel_arrival_hdr a," + "vessel_arrival_rob_dtl b,bunker_type c where "
//			+ "a.arrival_rpt_id=b.vessel_arrival_id and b.bunker_type_id=c.bunker_id "
//			+ "and a.voyage_id=? and a.vessel=? and a.to_port=? and a.port_sequence = ? and c.active_flag='Y' order by c.bunker_id";
	
	public static final String SELECT_BUNKER_ROB_ARRIVAL =
		    "select distinct c.bunker_id as bunkerId, c.bunker_description as bunkerDescription, "
		  + " coalesce(case c.bunker_id when 'BT012' then a.eosp_fo_qty "
		  + "                           when 'BT010' then a.eosp_do_qty "
		  + "                           else b.quantity end, 0) as robArrival, 'Y' as robStatus "
		  + "from vessel_arrival_hdr a "
		  + "cross join bunker_type c "
		  + "left join vessel_arrival_rob_dtl b on b.vessel_arrival_id = a.arrival_rpt_id and b.bunker_type_id = c.bunker_id "
		  + "where a.voyage_id = ? and a.vessel = ? and a.to_port = ? and a.port_sequence = ? "
		  + "and (c.bunker_id in ('BT012','BT010') or b.bunker_type_id is not null)  and c.active_flag='Y' "
		  + "order by c.bunker_id";

	public static final String SELECT_BUNKER_TYPE = "select bunker_id as bunkerId,bunker_description as bunkerDescription from  BUNKER_TYPE  where active_flag='Y' and bunker_id in('BT001','BT002','BT003','BT004','BT010','BT012')order by bunker_id";
	/*
	 * public static final String SELECT_LOAD_COUNT =
	 * "select  count(*) from loading a," +
	 * "loading_container_type b,container_type c where a.loading_id=b.loading_id "
	 * +
	 * "and b.container_type_id=c.container_type_id and a.voyage_id=? and a.pol=? "
	 * + " and a.port_sequence = ? and approved_by is not null";
	 */
	public static final String SELECT_LOAD_COUNT = "select  count(*) from loading_summary where voyage_id=? and pol=?  and port_sequence = ? and approved_by is not null";

	public static final String SELECT_DISCHARGE_COUNT = "select count(*)  from loading_summary where voyage_id =? and pod =? and cast(port_sequence as int) < ?";

	public static final String selectContainerLoading(VesselDepartureReportBean departureReport) {
		String query = "select sum((COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0))) as total20 , "
				+ " sum((COALESCE(M40, 0) +  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)))  AS TOTAL40 "
				+ " from loading_summary  WHERE  voyage_id='"
				+ departureReport.getVoyageId()
				+ "' and "
				+ "pol='"
				+ departureReport.getPortCode()
				+ "' and port_sequence = '" + departureReport.getPortSeq() + "' AND approved_by IS NOT NULL ";

		/*
		 * String query = "select lcsum20,LCSUM40,LCSUM45 from " +
		 * "(select COALESCE(sum(Quantity),0) as lcsum20 from loading_container_type lc,"
		 * +
		 * "container_type c where substr(c.container_type,length(c.container_type)-1,2) = '20'"
		 * + " and loading_id in (select loading_id from loading where" +
		 * " voyage_id='" + departureReport.getVoyageId() + "' and " + "pol='" +
		 * departureReport.getPortCode() + "'" + " and port_sequence = '" +
		 * departureReport.getPortSeq() + "'" +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id),"
		 * +
		 * " (select COALESCE(sum(Quantity),0) as lcsum40 from loading_container_type lc,container_type c"
		 * +
		 * " where substr(c.container_type,length(c.container_type)-1,2) = '40' "
		 * + "and loading_id in (select loading_id from loading where " +
		 * "voyage_id='" + departureReport.getVoyageId() + "' and " + "pol='" +
		 * departureReport.getPortCode() + "'" + " and port_sequence = '" +
		 * departureReport.getPortSeq() + "'" +
		 * "and approved_by is not Null) and lc.container_type_id=c.container_type_id),"
		 * +
		 * "  (select COALESCE(sum(Quantity),0) as lcsum45 from loading_container_type lc,container_type c "
		 * +
		 * " where substr(c.container_type,length(c.container_type)-1,2) = '45'"
		 * + " and loading_id in (select loading_id from loading where " +
		 * "voyage_id='" + departureReport.getVoyageId() + "' and " + "pol='" +
		 * departureReport.getPortCode() + "'" + " and port_sequence = '" +
		 * departureReport.getPortSeq() + "'" +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id)"
		 * ;
		 */return query;
	}
	
	public static final String selectContainerLoading1(VesselDepartureReportBean departureReport) {
		String query = "select loadtotal20 as total20,loadtotal40 as total40 from fn_load_discharge_moves_without_slotloss('"+departureReport.getVoyageId()+"','"+departureReport.getPortCode()+"','"+departureReport.getPortSeq()+"')";
		
		return query;
	}

	public static final String SELECT_MAX_PORT_SEQUENCE_BY_VOYAGE = "select Max(port_sequence) as maxportsequence from voyage_port "
			+ "where voyage_id =?";

	/*
	 * public static final String SELECT_PRE_VOYAGE =
	 * "SELECT V.VOYAGE_ID,MAX(PORT_SEQUENCE) as portSeq FROM VOYAGE V,VOYAGE_PORT VP  "
	 * +
	 * "WHERE PRE_VOYAGE IN (SELECT  CASE WHEN MAX(PRE_VOYAGE) IS NULL THEN VESSEL_ID||'1' ELSE VESSEL_ID||MAX(TO_NUMBER(SUBSTR(PRE_VOYAGE,LENGTH(VESSEL_ID)+1))-1) END AS PREV_VOYAGE "
	 * +
	 * "FROM voyage where VOYAGE_ID=?  GROUP BY VESSEL_ID) AND V.VOYAGE_ID=VP.VOYAGE_ID GROUP BY V.VOYAGE_ID"
	 * ;
	 */
	public static final String SELECT_PRE_VOYAGE = "SELECT V.VOYAGE_ID,MAX(PORT_SEQUENCE) as portSeq FROM VOYAGE V,VOYAGE_PORT VP WHERE V.VOYAGE_ID IN (select PRE_VOYAGE from voyage where VOYAGE_ID= ? ) AND V.VOYAGE_ID=VP.VOYAGE_ID GROUP BY V.VOYAGE_ID";

	public static final String SELECT_MAX_PORT_PRE_VOYAGE_BY_VOYAGE_PORT = "select FROM_PORT_ID from voyage_port where port_sequence=? and voyage_id =?";

	public static final String containersdischargeprevvoyage(String prevvoyage, String tempportcode, int prevseq) {
		String dischargequery;
		dischargequery = "select sum((COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0))) as total20 , "
				+ " sum((COALESCE(M40, 0) +  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)))  AS TOTAL40 "
				+ " from loading_summary  WHERE  voyage_id='"
				+ prevvoyage
				+ "' and "
				+ "pod='"
				+ tempportcode
				+ "' and pod_seq = '"
				+ prevseq
				+ "' AND approved_by IS NOT NULL ";

		/*
		 * dischargequery = "select lcsum20,LCSUM40,LCSUM45 from " +
		 * "(select COALESCE(sum(Quantity),0) as lcsum20 from loading_container_type lc,"
		 * +
		 * "container_type c where substr(c.container_type,length(c.container_type)-1,2) = '20'"
		 * + " and loading_id in (select loading_id from loading where" +
		 * " voyage_id='" + prevvoyage + "' and (" + "pod='" + tempportcode +
		 * "' or pot='" + tempportcode + "') and pod_seq = " + prevseq +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id),"
		 * +
		 * " (select COALESCE(sum(Quantity),0) as lcsum40 from loading_container_type lc,container_type c"
		 * +
		 * " where substr(c.container_type,length(c.container_type)-1,2) = '40' "
		 * + "and loading_id in (select loading_id from loading where " +
		 * "voyage_id='" + prevvoyage + "' and (" + "pod='" + tempportcode +
		 * "' or pot='" + tempportcode + "') and pod_seq = " + prevseq +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id),"
		 * +
		 * "  (select COALESCE(sum(Quantity),0) as lcsum45 from loading_container_type lc,container_type c "
		 * +
		 * " where substr(c.container_type,length(c.container_type)-1,2) = '45'"
		 * + " and loading_id in (select loading_id from loading where " +
		 * "voyage_id='" + prevvoyage + "' and (" + "pod='" + tempportcode +
		 * "' or pot='" + tempportcode + "') and pod_seq = " + prevseq +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id)"
		 * ;
		 */

		return dischargequery;
	}

	public static final String SELECT_TEMP_SEQUENCE = "select Port_sequence from loading_summary where"
			+ " voyage_id=? and ( pod= ? or pot= ? )  and approved_by is not null";

	public static final String containersdischargeif(VesselDepartureReportBean departureReportHdr, int tempseq) {
		String dischargequery;
		dischargequery = "select sum((COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0))) as total20 , "
				+ " sum((COALESCE(M40, 0) +  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)))  AS TOTAL40 "
				+ " from loading_summary  WHERE  voyage_id='"
				+ departureReportHdr.getVoyageId()
				+ "' and "
				+ "pod='"
				+ departureReportHdr.getPortCode() + "' and pod_seq = '" + tempseq + "' AND approved_by IS NOT NULL ";

		/*
		 * dischargequery = "select lcsum20,LCSUM40,LCSUM45 from " +
		 * "(select COALESCE(sum(Quantity),0) as lcsum20 from loading_container_type lc,"
		 * +
		 * "container_type c where substr(c.container_type,length(c.container_type)-1,2) = '20'"
		 * + " and loading_id in (select loading_id from loading where" +
		 * " voyage_id='" + departureReportHdr.getVoyageId() + "' and (" +
		 * "pod='" + departureReportHdr.getPortCode() + "' or pot='" +
		 * departureReportHdr.getPortCode() + "') and pod_seq = '" + tempseq +
		 * "'" +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id),"
		 * +
		 * " (select COALESCE(sum(Quantity),0) as lcsum40 from loading_container_type lc,container_type c"
		 * +
		 * " where substr(c.container_type,length(c.container_type)-1,2) = '40' "
		 * + "and loading_id in (select loading_id from loading where " +
		 * "voyage_id='" + departureReportHdr.getVoyageId() + "' and (" +
		 * "pod='" + departureReportHdr.getPortCode() + "' or pot='" +
		 * departureReportHdr.getPortCode() + "') and pod_seq = '" + tempseq +
		 * "'" +
		 * "and approved_by is not Null) and lc.container_type_id=c.container_type_id),"
		 * +
		 * "  (select COALESCE(sum(Quantity),0) as lcsum45 from loading_container_type lc,container_type c "
		 * +
		 * " where substr(c.container_type,length(c.container_type)-1,2) = '45'"
		 * + " and loading_id in (select loading_id from loading where " +
		 * "voyage_id='" + departureReportHdr.getVoyageId() + "' and (" +
		 * "pod='" + departureReportHdr.getPortCode() + "' or pot='" +
		 * departureReportHdr.getPortCode() + "') and pod_seq = '" + tempseq +
		 * "'" +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id)"
		 * ;
		 */return dischargequery;
	}
	
	public static final String containersdischargeif1(VesselDepartureReportBean departureReportHdr, int tempseq) {
		String dischargequery;
		dischargequery = "select dischargetotal20 as total20,dischargetotal40 as total40 from fn_load_discharge_moves_without_slotloss('"+departureReportHdr.getVoyageId()+"','"+departureReportHdr.getPortCode()+"','"+departureReportHdr.getPortSeq()+"')";
		return dischargequery;
	}
	public static final String containersdischargeelse1(VesselDepartureReportBean departureReportHdr, int k) {
		String dischargequery;

		dischargequery = "select dischargetotal20 as total20,dischargetotal40 as total40 from fn_load_discharge_moves_without_slotloss('"+departureReportHdr.getVoyageId()+"','"+departureReportHdr.getPortCode()+"','"+departureReportHdr.getPortSeq()+"')";
		return dischargequery;
	}
	public static final String containersdischargeelse(VesselDepartureReportBean departureReportHdr, int k) {
		String dischargequery;

		dischargequery = "select sum((COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0))) as total20 , "
				+ " sum((COALESCE(M40, 0) +  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)))  AS TOTAL40 "
				+ " from loading_summary  WHERE  voyage_id='"
				+ departureReportHdr.getVoyageId()
				+ "' and "
				+ "pod='"
				+ departureReportHdr.getPortCode() + "' and pod_seq = '" + k + "' AND approved_by IS NOT NULL ";

		/*
		 * dischargequery = "select lcsum20,LCSUM40,LCSUM45 from " +
		 * "(select COALESCE(sum(Quantity),0) as lcsum20 from loading_container_type lc,"
		 * +
		 * "container_type c where substr(c.container_type,length(c.container_type)-1,2) = '20'"
		 * + " and loading_id in (select loading_id from loading where" +
		 * " voyage_id='" + departureReportHdr.getVoyageId() + "' and (" +
		 * "pod='" + departureReportHdr.getPortCode() + "' or pot='" +
		 * departureReportHdr.getPortCode() + "') and pod_seq = " + k +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id),"
		 * +
		 * " (select COALESCE(sum(Quantity),0) as lcsum40 from loading_container_type lc,container_type c"
		 * +
		 * " where substr(c.container_type,length(c.container_type)-1,2) = '40' "
		 * + "and loading_id in (select loading_id from loading where " +
		 * "voyage_id='" + departureReportHdr.getVoyageId() + "' and (" +
		 * "pod='" + departureReportHdr.getPortCode() + "' or pot='" +
		 * departureReportHdr.getPortCode() + "') and pod_seq = " + k +
		 * "and approved_by is not Null) and lc.container_type_id=c.container_type_id),"
		 * +
		 * "  (select COALESCE(sum(Quantity),0) as lcsum45 from loading_container_type lc,container_type c "
		 * +
		 * " where substr(c.container_type,length(c.container_type)-1,2) = '45'"
		 * + " and loading_id in (select loading_id from loading where " +
		 * "voyage_id='" + departureReportHdr.getVoyageId() + "' and (" +
		 * "pod='" + departureReportHdr.getPortCode() + "' or pot='" +
		 * departureReportHdr.getPortCode() + "') and pod_seq = " + k +
		 * " and approved_by is not Null) and lc.container_type_id=c.container_type_id)"
		 * ;
		 */return dischargequery;
	}

	public static final String SELECT_VESSEL_DEPARTURE_ID = "SELECT CASE WHEN MAX(DEPARTURE_ID) IS NULL THEN 'VD00001'"
			+ "	ELSE rpad(rPAD('VD',2),2)||lpad(MAX(cast(SUBSTR" + "(DEPARTURE_ID,3) as int)+1)::text,5,'0') END FROM VESSEL_DEPARTURE_HDR where DEPARTURE_ID like 'VD%'";

//	public static final String INSERT_DEPARTURE_REPORT = "insert into vessel_departure_hdr"
//			+ "(departure_id,tug_1_hp,tug_2_hp,tug_3_hp,tug_4_hp,no_of_tractor,active_status,departure_dt,port_id,voyage_no,vessel_name,commenced_discharge,"
//			+ "completed_discharge,commenced_loading,completed_loading,contacted_pilot_for_sail,pob_for_sailing,"
//			+ "vessel_sailed,cosp,eta_next_port,berthing_Delay,Operational_Delay,next_port,remarks,"
//			+ "created_by,created_dt,port_sequence,Draft_Aft,Draft_Fwd,VesselRelated_Delay,"
//			+ "Tugs_For_Sailing,TOTAL_MOVES,NET_PRODUCTIVITY,TOTAL_HRS_MIN,speed,hatch_cover_moves,total_hatch_cover_moves,MISC_COST,SLOT_LOSS,gear_box,portstay,Ancillaries,under_deck,on_deck,no_of_berth,"
//			+ "tug_1_hour, tug_1_min, tug_2_hour, tug_2_min, tug_3_hour, tug_3_min, tug_4_hour, tug_4_min,tug_unberthing_hrs, "
//			+ " foConsumpionQty,goConsumptionQty,fuelSuppliedDate,foSuppliedQty,foSuppliedRate,"
//			+ " goSuppliedQty ,goSuppliedRate,estimate_over_time,pilot_hrs,moorBoattHrs,lsFuelOilqty,lsFuelOilrate,lsmgoilqty,lsmgoilrate,hsFueloilQty,hsFueloilRate,vlsFueloilQty,vlsFueloilRate,tonnage_dues,holiday,tugOvertime,gear_box_20,gear_box_40,no_of_pilotage,diesel_price,sdremarks,opremarks,customs_overtime_hrs_loading,customs_overtime_hrs_discharge,lashing_unlashing_empty_container,lashing_unlashing_full_container,shifting,additional_shifting,itt_20_container,itt_40_container,itt_45_container,hkg_tugin_time,hkg_tugout_time,dardanelles_passage,bunker_adj_hours,tug_service_without_ship_aid,tug_pushing,lashing_unlashing,nm_over_ten_miles,no_of_watchman,no_of_shift,double_banging,nsd_idle_berth_dt,nsd_idle_unberth_dt,"
//			+ " re_stow_cost,reefer_plug,hazardous_surcharge,crane_ot_hours,others,lashing_unlashing_charges,ittCost,suez_canal_transit_charges,last_line_ashore,berth_one_and_two,departure_speedboat_hrs,shore_power_usage,lashing_unlashing_container_count_on_holiday,re_hatch_cover,additional_tug_used,motor_boat_used_days,lashing_unlashing_container_count_after_midnight,hatch_cover_moves_during_the_holiday,hatch_cover_moves_after_midnight,no_of_gangs_used,number_of_marine_event_alert,ship_garbage_volume,ets_emission_trading_scheme,no_of_ropes_used,total_oil_consumption, scnt, sdr_rate, south_bond_vessel, north_bond_vessel, tires_on_deck, berth_to_berth_shifting,hatch_cover_cbm_m3,itt_empty_20_container,itt_empty_40_container,"
//			+ " fuel_price_for_mgo,lashing_unlashing_ctnr,hatch_cover_overtime_shift,no_of_overtime_hatches_shift_1,no_of_overtime_hatches_shift_2,no_of_overtime_hatches_shift_3,no_of_overtime_hatches_shift_4)"
//			+ " values (:departureId,:tug1hp,:tug2hp,:tug3hp,:tug4hp,:noofTractor,:tuesCheck ,to_timestamp(:departureDate,'dd/mm/yyyy hh24:mi'),:portCode,:voyageId,:vesselCode,"
//			+ "to_timestamp(:commencedDischarge,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:completedDischarge,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:commencedLoading,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:completedLoading,'dd/mm/yyyy hh24:mi'),to_timestamp(:contactedPilotForSail,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:pobForSail,'dd/mm/yyyy hh24:mi'),to_timestamp(:vesselSailed,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:cosp,'dd/mm/yyyy hh24:mi'),to_timestamp(:etaNextPort,'dd/mm/yyyy hh24:mi'),"
//			+ ":birthingDelay,:operationalDelay,:nextPort,:remarks,:createdBy,now(),:portSequence, :draftAft,:draftFwd,"
//			+ ":vesselRelatedDelay,:tugsForSail,:totalMoves,:netProductivity,:totalHrsMins,:speed,:hatchCoverMoves,:totalHatchCoverMoves,'0.00',:slotLoss, :gearBox, :portStay,:ancellaries,:underDeck,:onDeck, "
//			+ ":numOfBerth,:tug1Hour,:tug1Min,:tug2Hour,:tug2Min,:tug3Hour,:tug3Min,:tug4Hour,:tug4Min,:tugUnBerthTime ,"
//			+ " :foConsumpionQty,:goConsumptionQty,to_timestamp(:fuelSuppliedDate,'dd/mm/yyyy hh24:mi'),:foSuppliedQty,:foSuppliedRate,"
//			+ " :goSuppliedQty ,:goSuppliedRate,:estimatesOverTime,:pilotHrs,:moorBoattHrs,:lsFoqty,:lsFoRate,:lsMgoQty,:lsMgoRate,:hsFoQty,:hsFoRate,:vlsFoQty,:vlsFoRate,:tonnageDues,:holiday,:tugOvertime,:gearBox20,:gearBox40,:noOfPilotage,:dieselPrice,:sdremarks,:opremarks,:customsOvertimeHrsLoading,:customsOvertimeHrsDischarge,:lashingUnlashingEmptyCont,:lashingUnlashingFullCont,:shifting,:additionalShifting,:itt20Container,:itt40Container,:itt45Container,:hkgTugInTime,:hkgTugOutTime,:dardanellesPassage,:bunkerAdjHours,:tugServiceWithoutShipAid,:tugPushing,:lashingUnlashing,:nmOverTenMiles,:noOfWatchman,:noOfShift,:doubleBanging,to_timestamp(:nsdIdleBerthDate,'dd/mm/yyyy hh24:mi'),to_timestamp(:nsdIdleUnberthDate,'dd/mm/yyyy hh24:mi'),"
//			+ " :reStowCost,:reeferPlug,:hazardousSurcharge,:craneOtHours,:others,:lashingunlashingCharge,:ittCost,:suezCanalTransitCharges,to_timestamp(:lastLineAshore,'dd/mm/yyyy hh24:mi'),:berthOneAndTwo,:departureSpeedBoatHrs,:shorePowerUsage,:lashingUnlashingContainerCountOnHoliday,:reHatchCover,:additionalTugUsed,:motorBoatUsedDays,:lashingUnlashingContainerCountAfterMidNight,:hatchCoverMovesDuringTheHoliday,:hatchCoverMovesAfterMidNight,:noOfGangsUsed,:numberOfMarineEventAlert,:shipGarbageVolume,:etsEmissionTradingScheme,:numberOfRopesUsed,:totalOilConsumption,:scnt,:sdrRate,:southBondVessel,:northBondVessel,:tiresOnDeck,:berthToBerthShifting,:hatchCoverCbmM3,:ittEmpty20Container,:ittEmpty40Container,"
//			+ " :fuelPriceForMgo,:lashingUnlashingCtnr,:hatchCoverOvertimeShift,:noOfOvertimeHatchesShift1,:noOfOvertimeHatchesShift2,:noOfOvertimeHatchesShift3,:noOfOvertimeHatchesShift4)";

	
	public static final String INSERT_DEPARTURE_REPORT = "insert into vessel_departure_hdr"
			+ "(departure_id,tug_1_hp,tug_2_hp,tug_3_hp,tug_4_hp,no_of_tractor,active_status,departure_dt,port_id,voyage_no,vessel_name,commenced_discharge,"
			+ "completed_discharge,commenced_loading,completed_loading,contacted_pilot_for_sail,pob_for_sailing,"
			+ "vessel_sailed,cosp,eta_next_port,berthing_Delay,Operational_Delay,next_port,remarks,"
			+ "created_by,created_dt,port_sequence,Draft_Aft,Draft_Fwd,VesselRelated_Delay,"
			+ "Tugs_For_Sailing,TOTAL_MOVES,NET_PRODUCTIVITY,TOTAL_HRS_MIN,speed,hatch_cover_moves,total_hatch_cover_moves,MISC_COST,SLOT_LOSS,gear_box,portstay,Ancillaries,under_deck,on_deck,no_of_berth,"
			+ "tug_1_hour, tug_1_min, tug_2_hour, tug_2_min, tug_3_hour, tug_3_min, tug_4_hour, tug_4_min,tug_unberthing_hrs, "
			+ " foConsumpionQty,goConsumptionQty,fuelSuppliedDate,foSuppliedQty,foSuppliedRate,"
			+ " goSuppliedQty ,goSuppliedRate,estimate_over_time,pilot_hrs,moorBoattHrs,lsFuelOilqty,lsFuelOilrate,lsmgoilqty,lsmgoilrate,hsFueloilQty,hsFueloilRate,vlsFueloilQty,vlsFueloilRate,tonnage_dues,holiday,tugOvertime,gear_box_20,gear_box_40,no_of_pilotage,diesel_price,sdremarks,opremarks,customs_overtime_hrs_loading,customs_overtime_hrs_discharge,lashing_unlashing_empty_container,lashing_unlashing_full_container,shifting,additional_shifting,itt_20_container,itt_40_container,itt_45_container,hkg_tugin_time,hkg_tugout_time,dardanelles_passage,bunker_adj_hours,tug_service_without_ship_aid,tug_pushing,lashing_unlashing,nm_over_ten_miles,no_of_watchman,no_of_shift,double_banging,nsd_idle_berth_dt,nsd_idle_unberth_dt,"
			+ " re_stow_cost,reefer_plug,hazardous_surcharge,crane_ot_hours,others,lashing_unlashing_charges,ittCost,suez_canal_transit_charges,last_line_ashore,berth_one_and_two,departure_speedboat_hrs,shore_power_usage,lashing_unlashing_container_count_on_holiday,re_hatch_cover,additional_tug_used,motor_boat_used_days,lashing_unlashing_container_count_after_midnight,hatch_cover_moves_during_the_holiday,hatch_cover_moves_after_midnight,no_of_gangs_used,number_of_marine_event_alert,ship_garbage_volume,ets_emission_trading_scheme,no_of_ropes_used,total_oil_consumption, scnt, sdr_rate, south_bond_vessel, north_bond_vessel, tires_on_deck, berth_to_berth_shifting,hatch_cover_cbm_m3,itt_empty_20_container,itt_empty_40_container,"
			+ " fuel_price_for_mgo,lashing_unlashing_ctnr,hatch_cover_overtime_shift,no_of_overtime_hatches_shift_1,no_of_overtime_hatches_shift_2,no_of_overtime_hatches_shift_3,no_of_overtime_hatches_shift_4, "
			+ "bunker_supply_dt, bunker_supply_fo_qty, bunker_supply_do_qty, bunker_supply_do_dt, "
			+ "ready_for_sail_fo_qty, ready_for_sail_do_qty, ready_for_sail_do_dt, "
			+ "pob_sailing_fo_qty, pob_sailing_do_qty, pob_sailing_do_dt, "
			+ "unberthed_fo_qty, unberthed_do_qty, unberthed_do_dt, "
			+ "bosp_dt, bosp_fo_qty, bosp_do_qty, bosp_do_dt"
			+ ")"
			+ " values (:departureId,:tug1hp,:tug2hp,:tug3hp,:tug4hp,:noofTractor,:tuesCheck ,to_timestamp(:departureDate,'dd/mm/yyyy hh24:mi'),:portCode,:voyageId,:vesselCode,"
			+ "to_timestamp(:commencedDischarge,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:completedDischarge,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:commencedLoading,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:completedLoading,'dd/mm/yyyy hh24:mi'),to_timestamp(:contactedPilotForSail,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pobForSail,'dd/mm/yyyy hh24:mi'),to_timestamp(:vesselSailed,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:cosp,'dd/mm/yyyy hh24:mi'),to_timestamp(:etaNextPort,'dd/mm/yyyy hh24:mi'),"
			+ ":birthingDelay,:operationalDelay,:nextPort,:remarks,:createdBy,now(),:portSequence, :draftAft,:draftFwd,"
			+ ":vesselRelatedDelay,:tugsForSail,:totalMoves,:netProductivity,:totalHrsMins,:speed,:hatchCoverMoves,:totalHatchCoverMoves,'0.00',:slotLoss, :gearBox, :portStay,:ancellaries,:underDeck,:onDeck, "
			+ ":numOfBerth,:tug1Hour,:tug1Min,:tug2Hour,:tug2Min,:tug3Hour,:tug3Min,:tug4Hour,:tug4Min,:tugUnBerthTime ,"
			+ " :foConsumpionQty,:goConsumptionQty,to_timestamp(:fuelSuppliedDate,'dd/mm/yyyy hh24:mi'),:foSuppliedQty,:foSuppliedRate,"
			+ " :goSuppliedQty ,:goSuppliedRate,:estimatesOverTime,:pilotHrs,:moorBoattHrs,:lsFoqty,:lsFoRate,:lsMgoQty,:lsMgoRate,:hsFoQty,:hsFoRate,:vlsFoQty,:vlsFoRate,:tonnageDues,:holiday,:tugOvertime,:gearBox20,:gearBox40,:noOfPilotage,:dieselPrice,:sdremarks,:opremarks,:customsOvertimeHrsLoading,:customsOvertimeHrsDischarge,:lashingUnlashingEmptyCont,:lashingUnlashingFullCont,:shifting,:additionalShifting,:itt20Container,:itt40Container,:itt45Container,:hkgTugInTime,:hkgTugOutTime,:dardanellesPassage,:bunkerAdjHours,:tugServiceWithoutShipAid,:tugPushing,:lashingUnlashing,:nmOverTenMiles,:noOfWatchman,:noOfShift,:doubleBanging,to_timestamp(:nsdIdleBerthDate,'dd/mm/yyyy hh24:mi'),to_timestamp(:nsdIdleUnberthDate,'dd/mm/yyyy hh24:mi'),"
			+ " :reStowCost,:reeferPlug,:hazardousSurcharge,:craneOtHours,:others,:lashingunlashingCharge,:ittCost,:suezCanalTransitCharges,to_timestamp(:lastLineAshore,'dd/mm/yyyy hh24:mi'),:berthOneAndTwo,:departureSpeedBoatHrs,:shorePowerUsage,:lashingUnlashingContainerCountOnHoliday,:reHatchCover,:additionalTugUsed,:motorBoatUsedDays,:lashingUnlashingContainerCountAfterMidNight,:hatchCoverMovesDuringTheHoliday,:hatchCoverMovesAfterMidNight,:noOfGangsUsed,:numberOfMarineEventAlert,:shipGarbageVolume,:etsEmissionTradingScheme,:numberOfRopesUsed,:totalOilConsumption,:scnt,:sdrRate,:southBondVessel,:northBondVessel,:tiresOnDeck,:berthToBerthShifting,:hatchCoverCbmM3,:ittEmpty20Container,:ittEmpty40Container,"
			+ " :fuelPriceForMgo,:lashingUnlashingCtnr,:hatchCoverOvertimeShift,:noOfOvertimeHatchesShift1,:noOfOvertimeHatchesShift2,:noOfOvertimeHatchesShift3,:noOfOvertimeHatchesShift4, "
			+ "to_timestamp(:bunkerSupplyDate,'dd/mm/yyyy hh24:mi'), CAST(NULLIF(:bunkerSupplyFoQty, '') AS numeric), CAST(NULLIF(:bunkerSupplyDoQty, '') AS numeric), to_timestamp(:bunkerSupplyDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:vesselReadyForSailFoQty, '') AS numeric), CAST(NULLIF(:vesselReadyForSailDoQty, '') AS numeric), to_timestamp(:vesselReadyForSailDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:pobForSailingFoQty, '') AS numeric), CAST(NULLIF(:pobForSailingDoQty, '') AS numeric), to_timestamp(:pobForSailingDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:vesselUnberthedFoQty, '') AS numeric), CAST(NULLIF(:vesselUnberthedDoQty, '') AS numeric), to_timestamp(:vesselUnberthedDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "to_timestamp(:bospDate,'dd/mm/yyyy hh24:mi'), CAST(NULLIF(:bospFoQty, '') AS numeric), CAST(NULLIF(:bospDoQty, '') AS numeric), to_timestamp(:bospDoDate,'dd/mm/yyyy hh24:mi')"
			+ ")";
	
	public static final String INSERT_DEPARTURE_REPORT_LOG = "insert into vessel_departure_hdr_log"
			+ "(departure_id_cr_log,departure_id_log,departure_dt_log,port_id_log,voyage_no_log,vessel_name_log,commenced_discharge_log,"
			+ "completed_discharge_log,commenced_loading_log,completed_loading_log,contacted_pilot_for_sail_log,pob_for_sailing_log,"
			+ "vessel_sailed_log,cosp_log,eta_next_port_log,berthing_Delay_log,Operational_Delay_log,next_port_log,remarks_log,"
			+ "created_by_log,created_dt_log,port_sequence_log,Draft_Aft_log,Draft_Fwd_log,VesselRelated_Delay_log,"
			+ "Tugs_For_Sailing_log,TOTAL_MOVES_log,NET_PRODUCTIVITY_log,TOTAL_HRS_MIN_log,speed_log,hatch_cover_moves_log,total_hatch_cover_moves_log,MISC_COST_log,SLOT_LOSS_log,gear_box_log,portstay_log,Ancillaries_log,under_deck_log,on_deck_log,no_of_berth_log,"
			+ "tug_1_hour_log, tug_1_min_log, tug_2_hour_log, tug_2_min_log, tug_3_hour_log, tug_3_min_log, tug_4_hour_log, tug_4_min_log,tug_unberthing_hrs_log, "
			+ " foConsumpionQty_log,goConsumptionQty_log,fuelSuppliedDate_log,foSuppliedQty_log,foSuppliedRate_log,"
			+ " goSuppliedQty_log ,goSuppliedRate_log,estimate_over_time_log,pilot_hrs_log,moorBoattHrs_log,lsFuelOilqty,lsFuelOilrate,lsmgoilqty,lsmgoilrate,hsFueloilQty,hsFueloilRate,vlsFueloilQty,vlsFueloilRate,gear_box_20_log,gear_box_40_log,no_of_pilotage,diesel_price,sdremarks_log,opremarks_log,customs_overtime_hrs_loading,customs_overtime_hrs_discharge,lashing_unlashing_empty_container,lashing_unlashing_full_container,shifting_log,additional_shifting_log,itt_20_container_log,itt_40_container_log,itt_45_container_log,hkg_tugin_time_log,hkg_tugout_time_log,dardanelles_passage_log,bunker_adj_hours_log,tug_service_without_ship_aid_log,tug_pushing_log,lashing_unlashing_log,nm_over_ten_miles_log,no_of_watchman_log,no_of_shift_log,double_banging_log,nsd_idle_berth_dt_log,nsd_idle_unberth_dt_log,crane_ot_hours,suez_canal_transit_charges,last_line_ashore,berth_one_and_two,departure_speedboat_hrs,shore_power_usage,lashing_unlashing_container_count_on_holiday,re_hatch_cover,additional_tug_used,motor_boat_used_days,lashing_unlashing_container_count_after_midnight,hatch_cover_moves_during_the_holiday,hatch_cover_moves_after_midnight,no_of_gangs_used,number_of_marine_event_alert,ship_garbage_volume,no_of_ropes_used,total_oil_consumption,scnt, sdr_rate, south_bond_vessel, north_bond_vessel, tires_on_deck,berth_to_berth_shifting,hatch_cover_cbm_m3,itt_empty_20_container,itt_empty_40_container,"
			+ " fuel_price_for_mgo,lashing_unlashing_ctnr,hatch_cover_overtime_shift,no_of_overtime_hatches_shift_1,no_of_overtime_hatches_shift_2,no_of_overtime_hatches_shift_3,no_of_overtime_hatches_shift_4)"
			+ " values (:departureIdCR,:departureId,to_timestamp(:departureDate,'dd/mm/yyyy hh24:mi'),:portCode,:voyageId,:vesselCode,"
			+ "to_timestamp(:commencedDischarge,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:completedDischarge,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:commencedLoading,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:completedLoading,'dd/mm/yyyy hh24:mi'),to_timestamp(:contactedPilotForSail,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pobForSail,'dd/mm/yyyy hh24:mi'),to_timestamp(:vesselSailed,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:cosp,'dd/mm/yyyy hh24:mi'),to_timestamp(:etaNextPort,'dd/mm/yyyy hh24:mi'),"
			+ ":birthingDelay,:operationalDelay,:nextPort,:remarks,:createdBy,now(),:portSequence, :draftAft,:draftFwd,"
			+ ":vesselRelatedDelay,:tugsForSail,:totalMoves,:netProductivity,:totalHrsMins,:speed,:hatchCoverMoves,:totalHatchCoverMoves,:miscCost,:slotLoss, :gearBox, :portStay,:ancellaries,:underDeck,:onDeck, "
			+ ":numOfBerth,:tug1Hour,:tug1Min,:tug2Hour,:tug2Min,:tug3Hour,:tug3Min,:tug4Hour,:tug4Min,:tugUnBerthTime ,"
			+ " :foConsumpionQty,:goConsumptionQty,to_timestamp(:fuelSuppliedDate,'dd/mm/yyyy hh24:mi'),:foSuppliedQty,:foSuppliedRate,"
			+ " :goSuppliedQty ,:goSuppliedRate,:estimatesOverTime,:pilotHrs,:moorBoattHrs,:lsFoqty,:lsFoRate,:lsMgoQty,:lsMgoRate,:hsFoQty,:hsFoRate,:vlsFoQty,:vlsFoRate,:gearBox20,:gearBox40,:noOfPilotage,:dieselPrice,:sdremarks,:opremarks,:customsOvertimeHrsLoading,:customsOvertimeHrsDischarge,:lashingUnlashingEmptyCont,:lashingUnlashingFullCont,:shifting,:additionalShifting,:itt20Container,:itt40Container,:itt45Container,:hkgTugInTime,:hkgTugOutTime,:dardanellesPassage,:bunkerAdjHours,:tugServiceWithoutShipAid,:tugPushing,:lashingUnlashing,:nmOverTenMiles,:noOfWatchman,:noOfShift,:doubleBanging,to_timestamp(:nsdIdleBerthDate,'dd/mm/yyyy hh24:mi'),to_timestamp(:nsdIdleUnberthDate,'dd/mm/yyyy hh24:mi'),:craneOtHours,:suezCanalTransitCharges,to_timestamp(:lastLineAshore,'dd/mm/yyyy hh24:mi'),:berthOneAndTwo,:departureSpeedBoatHrs,:shorePowerUsage,:lashingUnlashingContainerCountOnHoliday,:reHatchCover,:additionalTugUsed,:motorBoatUsedDays,:lashingUnlashingContainerCountAfterMidNight,:hatchCoverMovesDuringTheHoliday,:hatchCoverMovesAfterMidNight,:noOfGangsUsed,:numberOfMarineEventAlert,:shipGarbageVolume,:numberOfRopesUsed,:totalOilConsumption,:scnt,:sdrRate,:southBondVessel,:northBondVessel,:tiresOnDeck,:berthToBerthShifting,:hatchCoverCbmM3,:ittEmpty20Container,:ittEmpty40Container,"
			+ " :fuelPriceForMgo,:lashingUnlashingCtnr,:hatchCoverOvertimeShift,:noOfOvertimeHatchesShift1,:noOfOvertimeHatchesShift2,:noOfOvertimeHatchesShift3,:noOfOvertimeHatchesShift4)";
	
//	public static final String INSERT_DEPARTURE_REPORT_CR_REQ = "insert into vessel_departure_hdr_crt_req"
//			+ "(departure_id,departure_id_cr,departure_dt_cr,port_id_cr,  tug_1_hp_cr ,tug_2_hp_cr ,tug_3_hp_cr ,tug_4_hp_cr,no_of_tractor_cr,active_status,voyage_no_cr,vessel_name_cr,commenced_discharge_cr,"
//			+ "completed_discharge_cr,commenced_loading_cr,completed_loading_cr,contacted_pilot_for_sail_cr,pob_for_sailing_cr,"
//			+ "vessel_sailed_cr,cosp_cr,eta_next_port_cr,berthing_Delay_cr,Operational_Delay_cr,next_port_cr,remarks_cr,"
//			+ "created_by_cr,created_dt_cr,port_sequence_cr,Draft_Aft_cr,Draft_Fwd_cr,VesselRelated_Delay_cr,"
//			+ "Tugs_For_Sailing_cr,TOTAL_MOVES_cr,NET_PRODUCTIVITY_cr,TOTAL_HRS_MIN_cr,speed_cr,hatch_cover_moves_cr,total_hatch_cover_moves_cr,MISC_COST_cr,SLOT_LOSS_cr,gear_box_cr,portstay_cr,Ancillaries_cr,under_deck_cr,on_deck_cr,no_of_berth_cr,"
//			+ "tug_1_hour_cr, tug_1_min_cr, tug_2_hour_cr, tug_2_min_cr, tug_3_hour_cr, tug_3_min_cr, tug_4_hour_cr, tug_4_min_cr,tug_unberthing_hrs_cr, "
//			+ " foConsumpionQty_cr,goConsumptionQty_cr,fuelSuppliedDate_cr,foSuppliedQty_cr,foSuppliedRate_cr,"
//			+ " goSuppliedQty_cr ,goSuppliedRate_cr,estimate_over_time_cr,pilot_hrs_cr,moorBoattHrs_cr,lsFuelOilqty,lsFuelOilrate,lsmgoilqty,lsmgoilrate,hsFueloilQty,hsFueloilRate,vlsFueloilQty,vlsFueloilRate,tonnage_dues,holiday,tugOvertime,gear_box_20,gear_box_40,pilotage_river_hrs,pilotage_sea_hrs, no_of_pilotage, diesel_price,sdremarks_cr,opremarks_cr,customs_overtime_hrs_loading,customs_overtime_hrs_discharge,lashing_unlashing_empty_container,lashing_unlashing_full_container,shifting,additional_shifting,itt_20_container,itt_40_container,itt_45_container,hkg_tugin_time,hkg_tugout_time,dardanelles_passage,bunker_adj_hours,tug_service_without_ship_aid,tug_pushing,lashing_unlashing,nm_over_ten_miles,no_of_watchman,no_of_shift,double_banging,nsd_idle_berth_dt,nsd_idle_unberth_dt,crane_ot_hours,suez_canal_transit_charges,last_line_ashore,berth_one_and_two,departure_speedboat_hrs,shore_power_usage,lashing_unlashing_container_count_on_holiday,re_hatch_cover,additional_tug_used,motor_boat_used_days,lashing_unlashing_container_count_after_midnight,hatch_cover_moves_during_the_holiday,hatch_cover_moves_after_midnight,no_of_gangs_used,number_of_marine_event_alert,ship_garbage_volume,no_of_ropes_used,total_oil_consumption, scnt, sdr_rate, south_bond_vessel, north_bond_vessel, tires_on_deck,berth_to_berth_shifting,hatch_cover_cbm_m3,cr_reason,itt_empty_20_container,itt_empty_40_container,"
//			+ " fuel_price_for_mgo,lashing_unlashing_ctnr,hatch_cover_overtime_shift,no_of_overtime_hatches_shift_1,no_of_overtime_hatches_shift_2,no_of_overtime_hatches_shift_3,no_of_overtime_hatches_shift_4)"
//			+ " values (:departureId,:departureIdCR,to_timestamp(:departureDate,'dd/mm/yyyy hh24:mi'),:portCode,:tug1hp,:tug2hp,:tug3hp,:tug4hp,:noofTractor, :tuesCheck, :voyageId,:vesselCode,"
//			+ "to_timestamp(:commencedDischarge,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:completedDischarge,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:commencedLoading,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:completedLoading,'dd/mm/yyyy hh24:mi'),to_timestamp(:contactedPilotForSail,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:pobForSail,'dd/mm/yyyy hh24:mi'),to_timestamp(:vesselSailed,'dd/mm/yyyy hh24:mi'),"
//			+ "to_timestamp(:cosp,'dd/mm/yyyy hh24:mi'),to_timestamp(:etaNextPort,'dd/mm/yyyy hh24:mi'),"
//			+ ":birthingDelay,:operationalDelay,:nextPort,:remarks,:createdBy,now(),:portSequence, :draftAft,:draftFwd,"
//			+ ":vesselRelatedDelay,:tugsForSail,:totalMoves,:netProductivity,:totalHrsMins,:speed,:hatchCoverMoves,:totalHatchCoverMoves,'0.00',:slotLoss, :gearBox, :portStay,:ancellaries,:underDeck,:onDeck, "
//			+ ":numOfBerth,:tug1Hour,:tug1Min,:tug2Hour,:tug2Min,:tug3Hour,:tug3Min,:tug4Hour,:tug4Min,:tugUnBerthTime ,"
//			+ " :foConsumpionQty,:goConsumptionQty,to_timestamp(:fuelSuppliedDate,'dd/mm/yyyy hh24:mi'),:foSuppliedQty,:foSuppliedRate,"
//			+ " :goSuppliedQty ,:goSuppliedRate,:estimatesOverTime,:pilotHrs,:moorBoattHrs,:lsFoqty,:lsFoRate,:lsMgoQty,:lsMgoRate,:hsFoQty,:hsFoRate,:vlsFoQty,:vlsFoRate,:tonnageDues,:holiday,:tugOvertime,:gearBox20,:gearBox40,:pilotageRiverHrs,:pilotageSeaHrs,:noOfPilotage,:dieselPrice,:sdremarks,:opremarks,:customsOvertimeHrsLoading,:customsOvertimeHrsDischarge,:lashingUnlashingEmptyCont,:lashingUnlashingFullCont,:shifting,:additionalShifting,:itt20Container,:itt40Container,:itt45Container,:hkgTugInTime,:hkgTugOutTime,:dardanellesPassage,:bunkerAdjHours,:tugServiceWithoutShipAid,:tugPushing,:lashingUnlashing,:nmOverTenMiles,:noOfWatchman,:noOfShift,:doubleBanging,to_timestamp(:nsdIdleBerthDate,'dd/mm/yyyy hh24:mi'),to_timestamp(:nsdIdleUnberthDate,'dd/mm/yyyy hh24:mi'),:craneOtHours,:suezCanalTransitCharges,to_timestamp(:lastLineAshore,'dd/mm/yyyy hh24:mi'),:berthOneAndTwo,:departureSpeedBoatHrs,:shorePowerUsage,:lashingUnlashingContainerCountOnHoliday,:reHatchCover,:additionalTugUsed,:motorBoatUsedDays,:lashingUnlashingContainerCountAfterMidNight,:hatchCoverMovesDuringTheHoliday,:hatchCoverMovesAfterMidNight,:noOfGangsUsed,:numberOfMarineEventAlert,:shipGarbageVolume,:numberOfRopesUsed,:totalOilConsumption,:scnt,:sdrRate,:southBondVessel,:northBondVessel,:tiresOnDeck,:berthToBerthShifting,:hatchCoverCbmM3,:reason,:ittEmpty20Container,:ittEmpty40Container,"
//			+ " :fuelPriceForMgo,:lashingUnlashingCtnr,:hatchCoverOvertimeShift,:noOfOvertimeHatchesShift1,:noOfOvertimeHatchesShift2,:noOfOvertimeHatchesShift3,:noOfOvertimeHatchesShift4)";

	
	public static final String INSERT_DEPARTURE_REPORT_CR_REQ = "insert into vessel_departure_hdr_crt_req"
			+ "(departure_id,departure_id_cr,departure_dt_cr,port_id_cr,  tug_1_hp_cr ,tug_2_hp_cr ,tug_3_hp_cr ,tug_4_hp_cr,no_of_tractor_cr,active_status,voyage_no_cr,vessel_name_cr,commenced_discharge_cr,"
			+ "completed_discharge_cr,commenced_loading_cr,completed_loading_cr,contacted_pilot_for_sail_cr,pob_for_sailing_cr,"
			+ "vessel_sailed_cr,cosp_cr,eta_next_port_cr,berthing_Delay_cr,Operational_Delay_cr,next_port_cr,remarks_cr,"
			+ "created_by_cr,created_dt_cr,port_sequence_cr,Draft_Aft_cr,Draft_Fwd_cr,VesselRelated_Delay_cr,"
			+ "Tugs_For_Sailing_cr,TOTAL_MOVES_cr,NET_PRODUCTIVITY_cr,TOTAL_HRS_MIN_cr,speed_cr,hatch_cover_moves_cr,total_hatch_cover_moves_cr,MISC_COST_cr,SLOT_LOSS_cr,gear_box_cr,portstay_cr,Ancillaries_cr,under_deck_cr,on_deck_cr,no_of_berth_cr,"
			+ "tug_1_hour_cr, tug_1_min_cr, tug_2_hour_cr, tug_2_min_cr, tug_3_hour_cr, tug_3_min_cr, tug_4_hour_cr, tug_4_min_cr,tug_unberthing_hrs_cr, "
			+ " foConsumpionQty_cr,goConsumptionQty_cr,fuelSuppliedDate_cr,foSuppliedQty_cr,foSuppliedRate_cr,"
			+ " goSuppliedQty_cr ,goSuppliedRate_cr,estimate_over_time_cr,pilot_hrs_cr,moorBoattHrs_cr,lsFuelOilqty,lsFuelOilrate,lsmgoilqty,lsmgoilrate,hsFueloilQty,hsFueloilRate,vlsFueloilQty,vlsFueloilRate,tonnage_dues,holiday,tugOvertime,gear_box_20,gear_box_40,pilotage_river_hrs,pilotage_sea_hrs, no_of_pilotage, diesel_price,sdremarks_cr,opremarks_cr,customs_overtime_hrs_loading,customs_overtime_hrs_discharge,lashing_unlashing_empty_container,lashing_unlashing_full_container,shifting,additional_shifting,itt_20_container,itt_40_container,itt_45_container,hkg_tugin_time,hkg_tugout_time,dardanelles_passage,bunker_adj_hours,tug_service_without_ship_aid,tug_pushing,lashing_unlashing,nm_over_ten_miles,no_of_watchman,no_of_shift,double_banging,nsd_idle_berth_dt,nsd_idle_unberth_dt,crane_ot_hours,suez_canal_transit_charges,last_line_ashore,berth_one_and_two,departure_speedboat_hrs,shore_power_usage,lashing_unlashing_container_count_on_holiday,re_hatch_cover,additional_tug_used,motor_boat_used_days,lashing_unlashing_container_count_after_midnight,hatch_cover_moves_during_the_holiday,hatch_cover_moves_after_midnight,no_of_gangs_used,number_of_marine_event_alert,ship_garbage_volume,no_of_ropes_used,total_oil_consumption, scnt, sdr_rate, south_bond_vessel, north_bond_vessel, tires_on_deck,berth_to_berth_shifting,hatch_cover_cbm_m3,cr_reason,itt_empty_20_container,itt_empty_40_container,"
			+ " fuel_price_for_mgo,lashing_unlashing_ctnr,hatch_cover_overtime_shift,no_of_overtime_hatches_shift_1,no_of_overtime_hatches_shift_2,no_of_overtime_hatches_shift_3,no_of_overtime_hatches_shift_4, "

			+ "bunker_supply_dt, bunker_supply_fo_qty, bunker_supply_do_qty, bunker_supply_do_dt, "
			+ "ready_for_sail_fo_qty, ready_for_sail_do_qty, ready_for_sail_do_dt, "
			+ "pob_sailing_fo_qty, pob_sailing_do_qty, pob_sailing_do_dt, "
			+ "unberthed_fo_qty, unberthed_do_qty, unberthed_do_dt, "
			+ "bosp_dt, bosp_fo_qty, bosp_do_qty, bosp_do_dt"
			+ ") "
			+ "values (:departureId,:departureIdCR,to_timestamp(:departureDate,'dd/mm/yyyy hh24:mi'),:portCode,:tug1hp,:tug2hp,:tug3hp,:tug4hp,:noofTractor, :tuesCheck, :voyageId,:vesselCode,"
			+ "to_timestamp(:commencedDischarge,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:completedDischarge,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:commencedLoading,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:completedLoading,'dd/mm/yyyy hh24:mi'),to_timestamp(:contactedPilotForSail,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pobForSail,'dd/mm/yyyy hh24:mi'),to_timestamp(:vesselSailed,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:cosp,'dd/mm/yyyy hh24:mi'),to_timestamp(:etaNextPort,'dd/mm/yyyy hh24:mi'),"
			+ ":birthingDelay,:operationalDelay,:nextPort,:remarks,:createdBy,now(),:portSequence, :draftAft,:draftFwd,"
			+ ":vesselRelatedDelay,:tugsForSail,:totalMoves,:netProductivity,:totalHrsMins,:speed,:hatchCoverMoves,:totalHatchCoverMoves,'0.00',:slotLoss, :gearBox, :portStay,:ancellaries,:underDeck,:onDeck, "
			+ ":numOfBerth,:tug1Hour,:tug1Min,:tug2Hour,:tug2Min,:tug3Hour,:tug3Min,:tug4Hour,:tug4Min,:tugUnBerthTime ,"
			+ " :foConsumpionQty,:goConsumptionQty,to_timestamp(:fuelSuppliedDate,'dd/mm/yyyy hh24:mi'),:foSuppliedQty,:foSuppliedRate,"
			+ " :goSuppliedQty ,:goSuppliedRate,:estimatesOverTime,:pilotHrs,:moorBoattHrs,:lsFoqty,:lsFoRate,:lsMgoQty,:lsMgoRate,:hsFoQty,:hsFoRate,:vlsFoQty,:vlsFoRate,:tonnageDues,:holiday,:tugOvertime,:gearBox20,:gearBox40,:pilotageRiverHrs,:pilotageSeaHrs,:noOfPilotage,:dieselPrice,:sdremarks,:opremarks,:customsOvertimeHrsLoading,:customsOvertimeHrsDischarge,:lashingUnlashingEmptyCont,:lashingUnlashingFullCont,:shifting,:additionalShifting,:itt20Container,:itt40Container,:itt45Container,:hkgTugInTime,:hkgTugOutTime,:dardanellesPassage,:bunkerAdjHours,:tugServiceWithoutShipAid,:tugPushing,:lashingUnlashing,:nmOverTenMiles,:noOfWatchman,:noOfShift,:doubleBanging,to_timestamp(:nsdIdleBerthDate,'dd/mm/yyyy hh24:mi'),to_timestamp(:nsdIdleUnberthDate,'dd/mm/yyyy hh24:mi'),:craneOtHours,:suezCanalTransitCharges,to_timestamp(:lastLineAshore,'dd/mm/yyyy hh24:mi'),:berthOneAndTwo,:departureSpeedBoatHrs,:shorePowerUsage,:lashingUnlashingContainerCountOnHoliday,:reHatchCover,:additionalTugUsed,:motorBoatUsedDays,:lashingUnlashingContainerCountAfterMidNight,:hatchCoverMovesDuringTheHoliday,:hatchCoverMovesAfterMidNight,:noOfGangsUsed,:numberOfMarineEventAlert,:shipGarbageVolume,:numberOfRopesUsed,:totalOilConsumption,:scnt,:sdrRate,:southBondVessel,:northBondVessel,:tiresOnDeck,:berthToBerthShifting,:hatchCoverCbmM3,:reason,:ittEmpty20Container,:ittEmpty40Container,"
			+ " :fuelPriceForMgo,:lashingUnlashingCtnr,:hatchCoverOvertimeShift,:noOfOvertimeHatchesShift1,:noOfOvertimeHatchesShift2,:noOfOvertimeHatchesShift3,:noOfOvertimeHatchesShift4, "

			+ "to_timestamp(:bunkerSupplyDate,'dd/mm/yyyy hh24:mi'), CAST(NULLIF(:bunkerSupplyFoQty, '') AS numeric), CAST(NULLIF(:bunkerSupplyDoQty, '') AS numeric), to_timestamp(:bunkerSupplyDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:vesselReadyForSailFoQty, '') AS numeric), CAST(NULLIF(:vesselReadyForSailDoQty, '') AS numeric), to_timestamp(:vesselReadyForSailDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:pobForSailingFoQty, '') AS numeric), CAST(NULLIF(:pobForSailingDoQty, '') AS numeric), to_timestamp(:pobForSailingDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "CAST(NULLIF(:vesselUnberthedFoQty, '') AS numeric), CAST(NULLIF(:vesselUnberthedDoQty, '') AS numeric), to_timestamp(:vesselUnberthedDoDate,'dd/mm/yyyy hh24:mi'), "
			+ "to_timestamp(:bospDate,'dd/mm/yyyy hh24:mi'), CAST(NULLIF(:bospFoQty, '') AS numeric), CAST(NULLIF(:bospDoQty, '') AS numeric), to_timestamp(:bospDoDate,'dd/mm/yyyy hh24:mi')"
			
			+ ")";
	
	
	public static final String INSERT_DEPARTURE_ROB_DTL = "insert into departure_rob_dtl "
			+ "(departure_id,fuel_type_id,rob_arrival_qty,rob_departure_qty," + "ROB_RECIEVED_QTY) values (?,?,?,?,?)";
	
	public static final String INSERT_DEPARTURE_ROB_DTL_LOG = "insert into departure_rob_dtl_log "
			+ "(departure_id_cr_log,departure_id_log,fuel_type_id_log,rob_arrival_qty_log,rob_departure_qty_log," + "ROB_RECIEVED_QTY_log) values (?,?,?,?,?,?)";
	
	public static final String INSERT_DEPARTURE_ROB_DTL_CR_REQ = "insert into departure_rob_dtl_crt_req "
			+ "(crt_req_id,departure_id_cr,fuel_type_id_cr,rob_arrival_qty_cr,rob_departure_qty_cr," + "ROB_RECIEVED_QTY_cr) values (?,?,?,?,?,?)";

	public static final String INSERT_DEPARTURE_CRANE_DTL = "INSERT INTO VESSEL_DEPARTURE_CRANE VALUES (?,?,?,?)";
	
	public static final String INSERT_DEPARTURE_CRANE_DTL_LOG = "INSERT INTO vessel_departure_crane_log VALUES (?,?,?,?,?)";

	
	
	public static final String INSERT_DEPARTURE_CRANE_DTL_CR_REQ = "INSERT INTO vessel_departure_crane_crt_req VALUES (?,?,?,?,?)";


	public static final String GENERATE_VESSEL_DEPARTURE_ID = "SELECT CASE WHEN MAX(DEPARTURE_ID) IS NULL THEN 'VD00001'"
			+ "	ELSE rpad(rPAD('VD',2),2)||lpad(MAX(cast(SUBSTR" + "(DEPARTURE_ID,3) as int)+1)::text,5,'0') END FROM VESSEL_DEPARTURE_HDR where DEPARTURE_ID like 'VD%'";

//	public static final String SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID = "select departure_id as departureId,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as departureDate,d.PORT_id as portCode,voyage_no as voyageId,V.vessel_name as vesselName, v.vessel_code as vesselCode, D.active_status as tuesCheck, "
//			+ "to_char(commenced_discharge, 'dd/mm/yyyy hh24:mi') as commencedDischarge,to_char(completed_discharge, 'dd/mm/yyyy hh24:mi') as completedDischarge,to_char(commenced_loading, 'dd/mm/yyyy hh24:mi') as commencedLoading,"
//			+ "to_char(completed_loading, 'dd/mm/yyyy hh24:mi') as completedLoading,to_char(contacted_pilot_for_sail, 'dd/mm/yyyy hh24:mi') as vesselReadyForSail,to_char(pob_for_sailing, 'dd/mm/yyyy hh24:mi') as pobForSailing,"
//			+ "to_char(vessel_sailed, 'dd/mm/yyyy hh24:mi') as vesselUnberthed,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as cosp,to_char(eta_next_port, 'dd/mm/yyyy hh24:mi') as etaNextPort,berthing_delay as sailingDelay,operational_delay as operationalDelay,"
//			+ "VesselRelated_Delay as vesselRelatedDelay,SIMPortName(next_port) as nextport ,"
//			+ "Draft_aft as dftAft,Draft_fwd as dftFwd,Tugs_For_Sailing as noOfTugsForSailing,Remarks as remarks,TOTAL_MOVES as totalMoves, tug_unberthing_hrs totalUnBerthingTime, "
//			+ "NET_PRODUCTIVITY as netProductvity,TOTAL_HRS_MIN as totalCraneWrkHrs,speed as speed,hatch_cover_moves as hatchCoverMoves,total_hatch_cover_moves as totalHatchCoverMoves,"
//			+ "port_sequence as portSeq,p.PORT_name as port,MISC_COST as miscellaneousCost,SLOT_LOSS as slotLoss,D.gear_box as gearBox, SUBSTR(PORTSTAY,0,position('.' in portstay)) AS portStayHours,REPLACE(SUBSTR(PORTSTAY,3,position('.' in portstay)),'.','') AS portStayMins,ancillaries,tug_1_hour as tug1Hour, tug_1_min as tug1Min,"
//			+ "tug_2_hour as tug2Hour, tug_2_min as tug2Min, tug_3_hour as tug3Hour, tug_3_min as tug3Min, tug_4_hour as tug4Hour, tug_4_min as tug4Min , active_status as tuesCheck, no_of_tractor as noofTractor,tug_1_hp as tug1hp,tug_2_hp as tug2hp,tug_3_hp as tug3hp,tug_4_hp as tug4hp,"
//			+ "foConsumpionQty,goConsumptionQty,(case when '01/01/0001 00:00'=to_char(fuelSuppliedDate, 'dd/mm/yyyy hh24:mi') then null else to_char(fuelSuppliedDate, 'dd/mm/yyyy hh24:mi') end)  as fuelSuppliedDate,foSuppliedQty,foSuppliedRate,"
//			+ " goSuppliedQty ,goSuppliedRate,lsFuelOilqty as lsFoqty,lsFuelOilrate as lsFoRate,lsmgoilqty as lsMgoQty,lsmgoilrate as lsMgoRate,hsFueloilQty as hsFoQty,hsFueloilRate as hsFoRate,vlsFueloilQty as vlsFoQty,vlsFueloilRate as vlsFoRate,tonnage_dues as tonnageDues,holiday as holiday,coalesce(tugOvertime,'NO') as tugOvertime,estimate_over_time estimateOverTime,D.pilot_hrs pilotHrs,D.moorBoattHrs,no_of_berth as numOfBerth,D.gear_box_20 as gearBox20,D.gear_box_40 as gearBox40,on_deck as onDeck ,under_deck as underDeck,D.pilotage_river_hrs pilotageRiverHrs, pilotage_sea_hrs pilotageSeaHrs, coalesce(no_of_pilotage,'0') as noOfPilotage, coalesce(diesel_price,'0') as dieselPrice,sdremarks,opremarks, coalesce(customs_overtime_hrs_loading,'0') as customsOvertimeHrsLoading, coalesce(customs_overtime_hrs_discharge,'0') as customsOvertimeHrsDischarge, coalesce(lashing_unlashing_empty_container,'0') as lashingUnlashingEmptyCont, coalesce(lashing_unlashing_full_container,'0') as lashingUnlashingFullCont,coalesce(shifting,'NO') as shifting,coalesce(additional_shifting,'NO') as additionalShifting, coalesce(itt_20_container,'0') as itt20Container, coalesce(itt_40_container,'0') as itt40Container, coalesce(itt_45_container,'0') as itt45Container, coalesce(hkg_tugin_time,'0') as hkgTugInTime, coalesce(hkg_tugout_time,'0') as hkgTugOutTime, coalesce(dardanelles_passage,'NO') as dardanellesPassage, coalesce(bunker_adj_hours,'0') as bunkerAdjHours, coalesce(tug_service_without_ship_aid,'NO') as tugServiceWithoutShipAid, coalesce(tug_pushing,'NO') as tugPushing, coalesce(lashing_unlashing,'0') as lashingUnlashing, coalesce(nm_over_ten_miles,'0') as nmOverTenMiles, coalesce(no_of_watchman,'0') as noOfWatchman, coalesce(no_of_shift,'0') as noOfShift, coalesce(double_banging,'NO') as doubleBanging, (case when '01/01/0001 00:00'=to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleBerthDate, (case when '01/01/0001 00:00'=to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleUnberthDate, coalesce(crane_ot_hours,'0') as craneOtHours, coalesce(suez_canal_transit_charges,'0') as suezCanalTransitCharges, (case when '01/01/0001 00:00'=to_char(last_line_ashore, 'dd/mm/yyyy hh24:mi') then null else to_char(last_line_ashore, 'dd/mm/yyyy hh24:mi') end) as lastLineAshore, coalesce(departure_speedboat_hrs,'0') as departureSpeedBoatHrs, coalesce(shore_power_usage,'0') as shorePowerUsage, coalesce(lashing_unlashing_container_count_on_holiday,'0') as lashingUnlashingContainerCountOnHoliday, coalesce(re_hatch_cover,'0') as reHatchCover, coalesce(additional_tug_used,'NO') as additionalTugUsed, coalesce(motor_boat_used_days,'0') as motorBoatUsedDays, coalesce(lashing_unlashing_container_count_after_midnight,'0') as lashingUnlashingContainerCountAfterMidNight, coalesce(hatch_cover_moves_during_the_holiday,'0') as hatchCoverMovesDuringTheHoliday, coalesce(hatch_cover_moves_after_midnight,'0') as hatchCoverMovesAfterMidNight, coalesce(no_of_gangs_used,'0') as noOfGangsUsed, coalesce(number_of_marine_event_alert,'0') as numberOfMarineEventAlert, coalesce(ship_garbage_volume,'0') as shipGarbageVolume, coalesce(no_of_ropes_used,'0') as numberOfRopesUsed, coalesce(total_oil_consumption,'0') as totalOilConsumption, coalesce(scnt,0) as scnt, coalesce(sdr_rate,0) as sdrRate, coalesce(south_bond_vessel,'NO') as southBondVessel, coalesce(north_bond_vessel,'NO') as northBondVessel, coalesce(tires_on_deck,0) as tiresOnDeck, coalesce(berth_to_berth_shifting,'NO') as berthToBerthShifting, coalesce(hatch_cover_cbm_m3,'0') as hatchCoverCbmM3, coalesce(itt_empty_20_container,'0') as ittEmpty20Container, coalesce(itt_empty_40_container,'0') as ittEmpty40Container,"
//			+ " coalesce(fuel_price_for_mgo,'0') as fuelPriceForMgo, coalesce(lashing_unlashing_ctnr,'0') as lashingUnlashingCtnr, coalesce(hatch_cover_overtime_shift,'') as hatchCoverOvertimeShiftStr, coalesce(no_of_overtime_hatches_shift_1,'0') as noOfOvertimeHatchesShift1, coalesce(no_of_overtime_hatches_shift_2,'0') as noOfOvertimeHatchesShift2, coalesce(no_of_overtime_hatches_shift_3,'0') as noOfOvertimeHatchesShift3, coalesce(no_of_overtime_hatches_shift_4,'0') as noOfOvertimeHatchesShift4 from vessel_departure_hdr D,"
//			+ " VESSEL_MASTER V , port_master p	where D.VESSEL_NAME=V.VESSEL_CODE AND" + " d.PORT_ID=p.PORT_CODE and departure_id= ?";
//	
	
	public static final String SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID = "select departure_id as departureId,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as departureDate,d.PORT_id as portCode,voyage_no as voyageId,V.vessel_name as vesselName, v.vessel_code as vesselCode, D.active_status as tuesCheck, "
			+ "to_char(commenced_discharge, 'dd/mm/yyyy hh24:mi') as commencedDischarge,to_char(completed_discharge, 'dd/mm/yyyy hh24:mi') as completedDischarge,to_char(commenced_loading, 'dd/mm/yyyy hh24:mi') as commencedLoading,"
			+ "to_char(completed_loading, 'dd/mm/yyyy hh24:mi') as completedLoading,to_char(contacted_pilot_for_sail, 'dd/mm/yyyy hh24:mi') as vesselReadyForSail,to_char(pob_for_sailing, 'dd/mm/yyyy hh24:mi') as pobForSailing,"
			+ "to_char(vessel_sailed, 'dd/mm/yyyy hh24:mi') as vesselUnberthed,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as cosp,to_char(eta_next_port, 'dd/mm/yyyy hh24:mi') as etaNextPort,berthing_delay as sailingDelay,operational_delay as operationalDelay,"
			+ "VesselRelated_Delay as vesselRelatedDelay,SIMPortName(next_port) as nextport ,"
			+ "Draft_aft as dftAft,Draft_fwd as dftFwd,Tugs_For_Sailing as noOfTugsForSailing,Remarks as remarks,TOTAL_MOVES as totalMoves, tug_unberthing_hrs totalUnBerthingTime, "
			+ "NET_PRODUCTIVITY as netProductvity,TOTAL_HRS_MIN as totalCraneWrkHrs,speed as speed,hatch_cover_moves as hatchCoverMoves,total_hatch_cover_moves as totalHatchCoverMoves,"
			+ "port_sequence as portSeq,p.PORT_name as port,MISC_COST as miscellaneousCost,SLOT_LOSS as slotLoss,D.gear_box as gearBox, SUBSTR(PORTSTAY,0,position('.' in portstay)) AS portStayHours,REPLACE(SUBSTR(PORTSTAY,3,position('.' in portstay)),'.','') AS portStayMins,ancillaries,tug_1_hour as tug1Hour, tug_1_min as tug1Min,"
			+ "tug_2_hour as tug2Hour, tug_2_min as tug2Min, tug_3_hour as tug3Hour, tug_3_min as tug3Min, tug_4_hour as tug4Hour, tug_4_min as tug4Min , active_status as tuesCheck, no_of_tractor as noofTractor,tug_1_hp as tug1hp,tug_2_hp as tug2hp,tug_3_hp as tug3hp,tug_4_hp as tug4hp,"
			+ "foConsumpionQty,goConsumptionQty,(case when '01/01/0001 00:00'=to_char(fuelSuppliedDate, 'dd/mm/yyyy hh24:mi') then null else to_char(fuelSuppliedDate, 'dd/mm/yyyy hh24:mi') end)  as fuelSuppliedDate,foSuppliedQty,foSuppliedRate,"
			+ " goSuppliedQty ,goSuppliedRate,lsFuelOilqty as lsFoqty,lsFuelOilrate as lsFoRate,lsmgoilqty as lsMgoQty,lsmgoilrate as lsMgoRate,hsFueloilQty as hsFoQty,hsFueloilRate as hsFoRate,vlsFueloilQty as vlsFoQty,vlsFueloilRate as vlsFoRate,tonnage_dues as tonnageDues,holiday as holiday,coalesce(tugOvertime,'NO') as tugOvertime,estimate_over_time estimateOverTime,D.pilot_hrs pilotHrs,D.moorBoattHrs,no_of_berth as numOfBerth,D.gear_box_20 as gearBox20,D.gear_box_40 as gearBox40,on_deck as onDeck ,under_deck as underDeck,D.pilotage_river_hrs pilotageRiverHrs, pilotage_sea_hrs pilotageSeaHrs, coalesce(no_of_pilotage,'0') as noOfPilotage, coalesce(diesel_price,'0') as dieselPrice,sdremarks,opremarks, coalesce(customs_overtime_hrs_loading,'0') as customsOvertimeHrsLoading, coalesce(customs_overtime_hrs_discharge,'0') as customsOvertimeHrsDischarge, coalesce(lashing_unlashing_empty_container,'0') as lashingUnlashingEmptyCont, coalesce(lashing_unlashing_full_container,'0') as lashingUnlashingFullCont,coalesce(shifting,'NO') as shifting,coalesce(additional_shifting,'NO') as additionalShifting, coalesce(itt_20_container,'0') as itt20Container, coalesce(itt_40_container,'0') as itt40Container, coalesce(itt_45_container,'0') as itt45Container, coalesce(hkg_tugin_time,'0') as hkgTugInTime, coalesce(hkg_tugout_time,'0') as hkgTugOutTime, coalesce(dardanelles_passage,'NO') as dardanellesPassage, coalesce(bunker_adj_hours,'0') as bunkerAdjHours, coalesce(tug_service_without_ship_aid,'NO') as tugServiceWithoutShipAid, coalesce(tug_pushing,'NO') as tugPushing, coalesce(lashing_unlashing,'0') as lashingUnlashing, coalesce(nm_over_ten_miles,'0') as nmOverTenMiles, coalesce(no_of_watchman,'0') as noOfWatchman, coalesce(no_of_shift,'0') as noOfShift, coalesce(double_banging,'NO') as doubleBanging, (case when '01/01/0001 00:00'=to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleBerthDate, (case when '01/01/0001 00:00'=to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleUnberthDate, coalesce(crane_ot_hours,'0') as craneOtHours, coalesce(suez_canal_transit_charges,'0') as suezCanalTransitCharges, (case when '01/01/0001 00:00'=to_char(last_line_ashore, 'dd/mm/yyyy hh24:mi') then null else to_char(last_line_ashore, 'dd/mm/yyyy hh24:mi') end) as lastLineAshore, coalesce(departure_speedboat_hrs,'0') as departureSpeedBoatHrs, coalesce(shore_power_usage,'0') as shorePowerUsage, coalesce(lashing_unlashing_container_count_on_holiday,'0') as lashingUnlashingContainerCountOnHoliday, coalesce(re_hatch_cover,'0') as reHatchCover, coalesce(additional_tug_used,'NO') as additionalTugUsed, coalesce(motor_boat_used_days,'0') as motorBoatUsedDays, coalesce(lashing_unlashing_container_count_after_midnight,'0') as lashingUnlashingContainerCountAfterMidNight, coalesce(hatch_cover_moves_during_the_holiday,'0') as hatchCoverMovesDuringTheHoliday, coalesce(hatch_cover_moves_after_midnight,'0') as hatchCoverMovesAfterMidNight, coalesce(no_of_gangs_used,'0') as noOfGangsUsed, coalesce(number_of_marine_event_alert,'0') as numberOfMarineEventAlert, coalesce(ship_garbage_volume,'0') as shipGarbageVolume, coalesce(no_of_ropes_used,'0') as numberOfRopesUsed, coalesce(total_oil_consumption,'0') as totalOilConsumption, coalesce(scnt,0) as scnt, coalesce(sdr_rate,0) as sdrRate, coalesce(south_bond_vessel,'NO') as southBondVessel, coalesce(north_bond_vessel,'NO') as northBondVessel, coalesce(tires_on_deck,0) as tiresOnDeck, coalesce(berth_to_berth_shifting,'NO') as berthToBerthShifting, coalesce(hatch_cover_cbm_m3,'0') as hatchCoverCbmM3, coalesce(itt_empty_20_container,'0') as ittEmpty20Container, coalesce(itt_empty_40_container,'0') as ittEmpty40Container,"
			+ " coalesce(fuel_price_for_mgo,'0') as fuelPriceForMgo, coalesce(lashing_unlashing_ctnr,'0') as lashingUnlashingCtnr, coalesce(hatch_cover_overtime_shift,'') as hatchCoverOvertimeShiftStr, coalesce(no_of_overtime_hatches_shift_1,'0') as noOfOvertimeHatchesShift1, coalesce(no_of_overtime_hatches_shift_2,'0') as noOfOvertimeHatchesShift2, coalesce(no_of_overtime_hatches_shift_3,'0') as noOfOvertimeHatchesShift3, coalesce(no_of_overtime_hatches_shift_4,'0') as noOfOvertimeHatchesShift4, "
			+ "to_char(bunker_supply_dt, 'dd/mm/yyyy hh24:mi') as bunkerSupplyDate, "
			+ "bunker_supply_fo_qty as bunkerSupplyFoQty, "
			+ "bunker_supply_do_qty as bunkerSupplyDoQty, "
			+ "to_char(bunker_supply_do_dt, 'dd/mm/yyyy hh24:mi') as bunkerSupplyDoDate, "
			
			+ "ready_for_sail_fo_qty as vesselReadyForSailFoQty, "
			+ "ready_for_sail_do_qty as vesselReadyForSailDoQty, "
			+ "to_char(ready_for_sail_do_dt, 'dd/mm/yyyy hh24:mi') as vesselReadyForSailDoDate, "
			
			+ "pob_sailing_fo_qty as pobForSailingFoQty, "
			+ "pob_sailing_do_qty as pobForSailingDoQty, "
			+ "to_char(pob_sailing_do_dt, 'dd/mm/yyyy hh24:mi') as pobForSailingDoDate, "
			
			+ "unberthed_fo_qty as vesselUnberthedFoQty, "
			+ "unberthed_do_qty as vesselUnberthedDoQty, "
			+ "to_char(unberthed_do_dt, 'dd/mm/yyyy hh24:mi') as vesselUnberthedDoDate, "
			
			+ "to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as bospDate, "
			+ "bosp_fo_qty as bospFoQty, "
			+ "bosp_do_qty as bospDoQty, "
			+ "to_char(bosp_do_dt, 'dd/mm/yyyy hh24:mi') as bospDoDate "
			+ "from vessel_departure_hdr D,"
			+ " VESSEL_MASTER V , port_master p	where D.VESSEL_NAME=V.VESSEL_CODE AND" + " d.PORT_ID=p.PORT_CODE and departure_id= ?";
	
	/*
	 * Details for the "departure entered late" alert mail. The sailing date is BOSP, falling back to the older COSP
	 * column when BOSP was not keyed in. A row comes back only when the record was created more than the threshold
	 * number of hours (2nd bind) after that sailing date - an empty result therefore means there is nothing to alert on.
	 */
	public static final String SELECT_DEPARTURE_DELAY_ALERT = "select d.departure_id as departureId, "
			+ "v.vessel_name as vesselName, "
			+ "d.voyage_no as voyageId, "
			+ "coalesce(s.sector_name, '') as sectorName, "
			+ "coalesce(p.port_name, d.port_id) as portName, "
			+ "coalesce(e.emp_name, d.created_by) as createdBy, "
			+ "to_char(d.created_dt, 'dd/mm/yyyy hh24:mi') as createdDate, "
			+ "to_char(coalesce(d.bosp_dt, d.cosp), 'dd/mm/yyyy hh24:mi') as sailingDate, "
			+ "case when d.bosp_dt is not null then 'BOSP' else 'COSP' end as sailingDateType, "
			+ "to_char(round((extract(epoch from (d.created_dt - coalesce(d.bosp_dt, d.cosp))) / 3600)::numeric, 2), 'FM999999990.00') as delayHours "
			+ "from vessel_departure_hdr d "
			+ "left join vessel_master v on v.vessel_code = d.vessel_name "
			+ "left join port_master p on p.port_code = d.port_id "
			+ "left join voyage vo on vo.voyage_id = d.voyage_no "
			+ "left join sector_master s on s.sector_code = vo.sector_id "
			+ "left join employee_master e on e.emp_id = d.created_by "
			+ "where d.departure_id = ? "
			+ "and coalesce(d.bosp_dt, d.cosp) is not null "
			+ "and (extract(epoch from (d.created_dt - coalesce(d.bosp_dt, d.cosp))) / 3600) > cast(? as numeric)";

	/*
	 * Trail for the delay alert - this runs on save rather than on a cron, so it has no schedulerinfo row to stamp
	 * and schedule_mail_log is the only record that it went out. Mirrors CustomerRateReqQueryUtil.INSERT_MAIL_LOG;
	 * is_to_do 'N' keeps it out of the dashboard To-Do list.
	 */
	public static final String INSERT_MAIL_LOG = "insert into schedule_mail_log "
			+ "(mail_subject, email_from, email_to, is_to_do, mail_sent_date) "
			+ "values (?, ?, ?, 'N', now())";

	public static final String SELECT_BUNKER_FO_COUNT = "SELECT count(*) from Estimates_Dtl ed inner join estimates e on e.estimate_code = ed.estimatecode "
			+ "where e.voyage_code = ? and costtype='Bunker FO Cost' and journal_no is not null and journal_no <> ''";
	
	public static final String SELECT_BUNKER_GO_COUNT = " SELECT count(*) from Estimates_Dtl ed inner join estimates e on e.estimate_code = ed.estimatecode "
			+ "where e.voyage_code = ? and costtype='Bunker GO Cost' and journal_no is not null and journal_no <> ''";

//	public static final String SELECT_BUNKER_TYPE_BY_DEPARTURE_ID = "select b.bunker_id as bunkerId, b.bunker_description as bunkerDescription,case when a.rob_arrival_qty is null  then 0 else a.rob_arrival_qty end as robArrival, "
//+"		case when a.rob_departure_qty is null  then 0 else a.rob_departure_qty end as bunkerDeparture, "
//+" case when a.rob_recieved_qty is null  then 0 else a.rob_recieved_qty end  as bunkerReceived from bunker_type b "
//+" left join departure_rob_dtl a on  a.fuel_type_id=b.bunker_id and a.departure_id=? where b.active_flag='Y' order by b.bunker_id";

	public static final String SELECT_BUNKER_TYPE_BY_DEPARTURE_ID =
		    "select b.bunker_id as bunkerId, b.bunker_description as bunkerDescription, "
		  + " coalesce(a.rob_arrival_qty,0) as robArrival, "
		  + " coalesce(case b.bunker_id when 'BT012' then h.bosp_fo_qty "
		  + "                           when 'BT010' then h.bosp_do_qty "
		  + "                           else a.rob_departure_qty end, 0) as bunkerDeparture, "
		  + " coalesce(case b.bunker_id when 'BT012' then h.bunker_supply_fo_qty "
		  + "                           when 'BT010' then h.bunker_supply_do_qty "
		  + "                           else a.rob_recieved_qty end, 0) as bunkerReceived "
		  + "from bunker_type b "
		  + "left join vessel_departure_hdr h on h.departure_id = ? "
		  + "left join departure_rob_dtl a on a.fuel_type_id = b.bunker_id and a.departure_id = h.departure_id "
		  + "where b.active_flag='Y' order by b.bunker_id";
	
	public static final String SELECT_DEPARTURE_TOTAL_CRANES = "select sl_no as slNo, cranes_hours as craneHours, cranes_mins as craneMins from vessel_departure_crane where departure_id=? order by slNo";

	public static final String SELECT_DEPARTURE_CRANE_LIST = "select sl_no,cranes_hours as craneHours, cranes_mins as craneMins from vessel_departure_crane where departure_id=? ORDER BY SL_NO";

//	public static final String UPDATE_VESSEL_DEPARTURE_REPORT = "update vessel_departure_hdr set  port_id=:portCode,  tug_1_hp =:tug1hp ,tug_2_hp =:tug2hp,tug_3_hp =:tug3hp ,tug_4_hp =:tug4hp ,no_of_tractor=:noofTractor, active_status = :tuesCheck ,"
//			+ "voyage_no=:voyageId, "
//			+ "vessel_name=:vesselCode, "
//			+ "departure_dt=to_timestamp(:departureDate,'dd/mm/yyyy hh24:mi'),"
//			+ "commenced_discharge = to_timestamp(:commencedDischarge,'dd/mm/yyyy hh24:mi'), "
//			+ "completed_discharge = to_timestamp(:completedDischarge,'dd/mm/yyyy hh24:mi'), "
//			+ "commenced_loading = to_timestamp(:commencedLoading,'dd/mm/yyyy hh24:mi'), "
//			+ "completed_loading = to_timestamp(:completedLoading,'dd/mm/yyyy hh24:mi'), "
//			+ "contacted_pilot_for_sail = to_timestamp(:contactedPilotForSail,'dd/mm/yyyy hh24:mi'),"
//			+ "pob_for_sailing = to_timestamp(:pobForSailing,'dd/mm/yyyy hh24:mi'), "
//			+ "vessel_sailed = to_timestamp(:vesselSailed,'dd/mm/yyyy hh24:mi'), "
//			+ "cosp = to_timestamp(:cosp,'dd/mm/yyyy hh24:mi'), "
//			+ "eta_next_port = to_timestamp(:etaNextPort,'dd/mm/yyyy hh24:mi'), "
//			+ "berthing_Delay =:berthingDelay, "
//			+ "Operational_Delay=:operationalDelay, "
//			+ "next_port=:nextPort, "
//			+ "remarks=:remarks, "
//			+ "modified_by=:modifiedBy, "
//			+ "modified_dt=now(), "
////			+ "port_sequence=:portSequence, "
//			+ "Draft_Aft= :draftAft, "
//			+ "Draft_Fwd= :draftFwd, "
//			+ "VesselRelated_Delay=:vesselRelatedDelay, "
//			+ "TOTAL_MOVES=:totalMoves, "
//			+ "NET_PRODUCTIVITY=:netProductivity, "
//			+ "TOTAL_HRS_MIN=:totalHrsMins, "
//			+ "speed=:speed, "
//			+ "on_deck=:onDeck, "
//			+ "tugOvertime=:tugOvertime, "
//			+ "under_deck=:underDeck, "
//			+ "no_of_berth=:numOfBerth, "
//			+ "hatch_cover_moves=:hatchCoverMoves, "
//			+ "total_hatch_cover_moves=:totalHatchCoverMoves, "
//			+ "MISC_COST='0.00',"
//			+ "slot_loss=:slotLoss, "
//			+ "gear_box=:gearBox, "
//			+ "Tugs_For_Sailing = :tugsForSail, "
//			+ "tug_unberthing_hrs = :tugUnBerthTime, "
//			+ "portstay =:portstay,ANCiLLARIES =:ancellaries, tug_1_hour = :tug1Hour, tug_1_min = :tug1Min, "
//			+ "tug_2_hour = :tug2Hour, tug_2_min = :tug2Min, tug_3_hour = :tug3Hour, tug_3_min = :tug3Min, tug_4_hour = :tug4Hour, tug_4_min = :tug4Min , "
//			+ " foConsumpionQty =:foConsumpionQty,goConsumptionQty =:goConsumptionQty,fuelSuppliedDate =to_timestamp(:fuelSuppliedDate,'dd/mm/yyyy hh24:mi'),foSuppliedQty =:foSuppliedQty,foSuppliedRate =:foSuppliedRate,"
//			+ " goSuppliedQty =:goSuppliedQty ,goSuppliedRate =:goSuppliedRate,estimate_over_time =:estimatesOverTime,pilot_hrs=:pilotHrs,moorBoattHrs=:moorBoattHrs,lsFuelOilqty =:lsFoqty,lsFuelOilrate=:lsFoRate,lsmgoilqty=:lsMgoQty,lsmgoilrate=:lsMgoRate,hsFueloilQty=:hsFoQty,hsFueloilRate=:hsFoRate,vlsFueloilQty=:vlsFoQty,vlsFueloilRate=:vlsFoRate,tonnage_dues=:tonnageDues,holiday=:holiday, gear_box_20=:gearBox20,gear_box_40=:gearBox40, pilotage_river_hrs=:pilotageRiverHrs, pilotage_sea_hrs=:pilotageSeaHrs, no_of_pilotage=:noOfPilotage, diesel_price=:dieselPrice,sdremarks=:sdremarks,opremarks=:opremarks, customs_overtime_hrs_loading=:customsOvertimeHrsLoading, customs_overtime_hrs_discharge=:customsOvertimeHrsDischarge, lashing_unlashing_empty_container=:lashingUnlashingEmptyCont, lashing_unlashing_full_container=:lashingUnlashingFullCont, shifting=:shifting, additional_shifting=:additionalShifting, itt_20_container=:itt20Container, itt_40_container=:itt40Container, itt_45_container=:itt45Container, hkg_tugin_time=:hkgTugInTime, hkg_tugout_time=:hkgTugOutTime, dardanelles_passage=:dardanellesPassage, bunker_adj_hours=:bunkerAdjHours, tug_service_without_ship_aid=:tugServiceWithoutShipAid, tug_pushing=:tugPushing, lashing_unlashing=:lashingUnlashing, nm_over_ten_miles=:nmOverTenMiles, no_of_watchman=:noOfWatchman, no_of_shift=:noOfShift, double_banging=:doubleBanging, nsd_idle_berth_dt=to_timestamp(:nsdIdleBerthDate,'dd/mm/yyyy hh24:mi'), nsd_idle_unberth_dt=to_timestamp(:nsdIdleUnberthDate,'dd/mm/yyyy hh24:mi'), crane_ot_hours=:craneOtHours,"
//			+ " re_stow_cost=:reStowCost,reefer_plug=:reeferPlug,hazardous_surcharge=:hazardousSurcharge,others=:others,lashing_unlashing_charges=:lashingunlashingCharge,ittCost=:ittCost, suez_canal_transit_charges=:suezCanalTransitCharges, last_line_ashore=to_timestamp(:lastLineAshore,'dd/mm/yyyy hh24:mi'), berth_one_and_two=:berthOneAndTwo, departure_speedboat_hrs=:departureSpeedBoatHrs, shore_power_usage=:shorePowerUsage, lashing_unlashing_container_count_on_holiday=:lashingUnlashingContainerCountOnHoliday, re_hatch_cover=:reHatchCover, additional_tug_used=:additionalTugUsed, motor_boat_used_days=:motorBoatUsedDays, lashing_unlashing_container_count_after_midnight=:lashingUnlashingContainerCountAfterMidNight, hatch_cover_moves_during_the_holiday=:hatchCoverMovesDuringTheHoliday, hatch_cover_moves_after_midnight=:hatchCoverMovesAfterMidNight, no_of_gangs_used=:noOfGangsUsed, number_of_marine_event_alert=:numberOfMarineEventAlert, ship_garbage_volume=:shipGarbageVolume, ets_emission_trading_scheme=:etsEmissionTradingScheme, no_of_ropes_used=:numberOfRopesUsed,total_oil_consumption=:totalOilConsumption,scnt=:scnt,sdr_rate=:sdrRate,south_bond_vessel=:southBondVessel,north_bond_vessel=:northBondVessel,tires_on_deck=:tiresOnDeck,berth_to_berth_shifting=:berthToBerthShifting,hatch_cover_cbm_m3=:hatchCoverCbmM3,itt_empty_20_container=:ittEmpty20Container,itt_empty_40_container=:ittEmpty40Container,"
//			+ " fuel_price_for_mgo=:fuelPriceForMgo,lashing_unlashing_ctnr=:lashingUnlashingCtnr,hatch_cover_overtime_shift=:hatchCoverOvertimeShift,no_of_overtime_hatches_shift_1=:noOfOvertimeHatchesShift1,no_of_overtime_hatches_shift_2=:noOfOvertimeHatchesShift2,no_of_overtime_hatches_shift_3=:noOfOvertimeHatchesShift3,no_of_overtime_hatches_shift_4=:noOfOvertimeHatchesShift4 " + "where " + "departure_id=:departureId";

	
	public static final String UPDATE_VESSEL_DEPARTURE_REPORT = "update vessel_departure_hdr set  port_id=:portCode,  tug_1_hp =:tug1hp ,tug_2_hp =:tug2hp,tug_3_hp =:tug3hp ,tug_4_hp =:tug4hp ,no_of_tractor=:noofTractor, active_status = :tuesCheck ,"
			+ "voyage_no=:voyageId, "
			+ "vessel_name=:vesselCode, "
			+ "departure_dt=to_timestamp(:departureDate,'dd/mm/yyyy hh24:mi'),"
			+ "commenced_discharge = to_timestamp(:commencedDischarge,'dd/mm/yyyy hh24:mi'), "
			+ "completed_discharge = to_timestamp(:completedDischarge,'dd/mm/yyyy hh24:mi'), "
			+ "commenced_loading = to_timestamp(:commencedLoading,'dd/mm/yyyy hh24:mi'), "
			+ "completed_loading = to_timestamp(:completedLoading,'dd/mm/yyyy hh24:mi'), "
			+ "contacted_pilot_for_sail = to_timestamp(:contactedPilotForSail,'dd/mm/yyyy hh24:mi'),"
			+ "pob_for_sailing = to_timestamp(:pobForSailing,'dd/mm/yyyy hh24:mi'), "
			+ "vessel_sailed = to_timestamp(:vesselSailed,'dd/mm/yyyy hh24:mi'), "
			+ "cosp = to_timestamp(:cosp,'dd/mm/yyyy hh24:mi'), "
			+ "eta_next_port = to_timestamp(:etaNextPort,'dd/mm/yyyy hh24:mi'), "
			+ "berthing_Delay =:berthingDelay, "
			+ "Operational_Delay=:operationalDelay, "
			+ "next_port=:nextPort, "
			+ "remarks=:remarks, "
			+ "modified_by=:modifiedBy, "
			+ "modified_dt=now(), "
//			+ "port_sequence=:portSequence, "
			+ "Draft_Aft= :draftAft, "
			+ "Draft_Fwd= :draftFwd, "
			+ "VesselRelated_Delay=:vesselRelatedDelay, "
			+ "TOTAL_MOVES=:totalMoves, "
			+ "NET_PRODUCTIVITY=:netProductivity, "
			+ "TOTAL_HRS_MIN=:totalHrsMins, "
			+ "speed=:speed, "
			+ "on_deck=:onDeck, "
			+ "tugOvertime=:tugOvertime, "
			+ "under_deck=:underDeck, "
			+ "no_of_berth=:numOfBerth, "
			+ "hatch_cover_moves=:hatchCoverMoves, "
			+ "total_hatch_cover_moves=:totalHatchCoverMoves, "
			+ "MISC_COST='0.00',"
			+ "slot_loss=:slotLoss, "
			+ "gear_box=:gearBox, "
			+ "Tugs_For_Sailing = :tugsForSail, "
			+ "tug_unberthing_hrs = :tugUnBerthTime, "
			+ "portstay =:portstay,ANCiLLARIES =:ancellaries, tug_1_hour = :tug1Hour, tug_1_min = :tug1Min, "
			+ "tug_2_hour = :tug2Hour, tug_2_min = :tug2Min, tug_3_hour = :tug3Hour, tug_3_min = :tug3Min, tug_4_hour = :tug4Hour, tug_4_min = :tug4Min , "
			+ " foConsumpionQty =:foConsumpionQty,goConsumptionQty =:goConsumptionQty,fuelSuppliedDate =to_timestamp(:fuelSuppliedDate,'dd/mm/yyyy hh24:mi'),foSuppliedQty =:foSuppliedQty,foSuppliedRate =:foSuppliedRate,"
			+ " goSuppliedQty =:goSuppliedQty ,goSuppliedRate =:goSuppliedRate,estimate_over_time =:estimatesOverTime,pilot_hrs=:pilotHrs,moorBoattHrs=:moorBoattHrs,lsFuelOilqty =:lsFoqty,lsFuelOilrate=:lsFoRate,lsmgoilqty=:lsMgoQty,lsmgoilrate=:lsMgoRate,hsFueloilQty=:hsFoQty,hsFueloilRate=:hsFoRate,vlsFueloilQty=:vlsFoQty,vlsFueloilRate=:vlsFoRate,tonnage_dues=:tonnageDues,holiday=:holiday, gear_box_20=:gearBox20,gear_box_40=:gearBox40, pilotage_river_hrs=:pilotageRiverHrs, pilotage_sea_hrs=:pilotageSeaHrs, no_of_pilotage=:noOfPilotage, diesel_price=:dieselPrice,sdremarks=:sdremarks,opremarks=:opremarks, customs_overtime_hrs_loading=:customsOvertimeHrsLoading, customs_overtime_hrs_discharge=:customsOvertimeHrsDischarge, lashing_unlashing_empty_container=:lashingUnlashingEmptyCont, lashing_unlashing_full_container=:lashingUnlashingFullCont, shifting=:shifting, additional_shifting=:additionalShifting, itt_20_container=:itt20Container, itt_40_container=:itt40Container, itt_45_container=:itt45Container, hkg_tugin_time=:hkgTugInTime, hkg_tugout_time=:hkgTugOutTime, dardanelles_passage=:dardanellesPassage, bunker_adj_hours=:bunkerAdjHours, tug_service_without_ship_aid=:tugServiceWithoutShipAid, tug_pushing=:tugPushing, lashing_unlashing=:lashingUnlashing, nm_over_ten_miles=:nmOverTenMiles, no_of_watchman=:noOfWatchman, no_of_shift=:noOfShift, double_banging=:doubleBanging, nsd_idle_berth_dt=to_timestamp(:nsdIdleBerthDate,'dd/mm/yyyy hh24:mi'), nsd_idle_unberth_dt=to_timestamp(:nsdIdleUnberthDate,'dd/mm/yyyy hh24:mi'), crane_ot_hours=:craneOtHours,"
			+ " re_stow_cost=:reStowCost,reefer_plug=:reeferPlug,hazardous_surcharge=:hazardousSurcharge,others=:others,lashing_unlashing_charges=:lashingunlashingCharge,ittCost=:ittCost, suez_canal_transit_charges=:suezCanalTransitCharges, last_line_ashore=to_timestamp(:lastLineAshore,'dd/mm/yyyy hh24:mi'), berth_one_and_two=:berthOneAndTwo, departure_speedboat_hrs=:departureSpeedBoatHrs, shore_power_usage=:shorePowerUsage, lashing_unlashing_container_count_on_holiday=:lashingUnlashingContainerCountOnHoliday, re_hatch_cover=:reHatchCover, additional_tug_used=:additionalTugUsed, motor_boat_used_days=:motorBoatUsedDays, lashing_unlashing_container_count_after_midnight=:lashingUnlashingContainerCountAfterMidNight, hatch_cover_moves_during_the_holiday=:hatchCoverMovesDuringTheHoliday, hatch_cover_moves_after_midnight=:hatchCoverMovesAfterMidNight, no_of_gangs_used=:noOfGangsUsed, number_of_marine_event_alert=:numberOfMarineEventAlert, ship_garbage_volume=:shipGarbageVolume, ets_emission_trading_scheme=:etsEmissionTradingScheme, no_of_ropes_used=:numberOfRopesUsed,total_oil_consumption=:totalOilConsumption,scnt=:scnt,sdr_rate=:sdrRate,south_bond_vessel=:southBondVessel,north_bond_vessel=:northBondVessel,tires_on_deck=:tiresOnDeck,berth_to_berth_shifting=:berthToBerthShifting,hatch_cover_cbm_m3=:hatchCoverCbmM3,itt_empty_20_container=:ittEmpty20Container,itt_empty_40_container=:ittEmpty40Container,"
			+ " fuel_price_for_mgo=:fuelPriceForMgo,lashing_unlashing_ctnr=:lashingUnlashingCtnr,hatch_cover_overtime_shift=:hatchCoverOvertimeShift,no_of_overtime_hatches_shift_1=:noOfOvertimeHatchesShift1,no_of_overtime_hatches_shift_2=:noOfOvertimeHatchesShift2,no_of_overtime_hatches_shift_3=:noOfOvertimeHatchesShift3,no_of_overtime_hatches_shift_4=:noOfOvertimeHatchesShift4, "
			
			// ==========================================
			// START: ADDED 17 COLUMNS FOR ROB EVENTS
			// ==========================================
			+ "bunker_supply_dt=to_timestamp(:bunkerSupplyDate,'dd/mm/yyyy hh24:mi'), "
			+ "bunker_supply_fo_qty=CAST(NULLIF(:bunkerSupplyFoQty, '') AS numeric), "
			+ "bunker_supply_do_qty=CAST(NULLIF(:bunkerSupplyDoQty, '') AS numeric), "
			+ "bunker_supply_do_dt=to_timestamp(:bunkerSupplyDoDate,'dd/mm/yyyy hh24:mi'), "
			
			+ "ready_for_sail_fo_qty=CAST(NULLIF(:vesselReadyForSailFoQty, '') AS numeric), "
			+ "ready_for_sail_do_qty=CAST(NULLIF(:vesselReadyForSailDoQty, '') AS numeric), "
			+ "ready_for_sail_do_dt=to_timestamp(:vesselReadyForSailDoDate,'dd/mm/yyyy hh24:mi'), "
			
			+ "pob_sailing_fo_qty=CAST(NULLIF(:pobForSailingFoQty, '') AS numeric), "
			+ "pob_sailing_do_qty=CAST(NULLIF(:pobForSailingDoQty, '') AS numeric), "
			+ "pob_sailing_do_dt=to_timestamp(:pobForSailingDoDate,'dd/mm/yyyy hh24:mi'), "
			
			+ "unberthed_fo_qty=CAST(NULLIF(:vesselUnberthedFoQty, '') AS numeric), "
			+ "unberthed_do_qty=CAST(NULLIF(:vesselUnberthedDoQty, '') AS numeric), "
			+ "unberthed_do_dt=to_timestamp(:vesselUnberthedDoDate,'dd/mm/yyyy hh24:mi'), "
			
			+ "bosp_dt=to_timestamp(:bospDate,'dd/mm/yyyy hh24:mi'), "
			+ "bosp_fo_qty=CAST(NULLIF(:bospFoQty, '') AS numeric), "
			+ "bosp_do_qty=CAST(NULLIF(:bospDoQty, '') AS numeric), "
			+ "bosp_do_dt=to_timestamp(:bospDoDate,'dd/mm/yyyy hh24:mi') "
			// ==========================================
			// END: ADDED 17 COLUMNS FOR ROB EVENTS
			// ==========================================
			
			+ "where departure_id=:departureId";
	
	public static final String DELETE_VESSEL_ROB_BUNKER = "delete  from departure_rob_dtl where departure_id=?";
	public static final String DELETE_VESSEL_CRANES = "delete from  VESSEL_DEPARTURE_CRANE where departure_id =?";

	public static final String DELETE_VESSEL_DEPARTURE = "delete  from vessel_departure_hdr where departure_id= ?";

//	final static String bunkerROBArrival = "select  distinct c.bunker_id," + "c.bunker_description,COALESCE(b.quantity,0) from vessel_arrival_hdr a,"
//			+ "vessel_arrival_rob_dtl b,bunker_type c where " + "a.arrival_rpt_id=b.vessel_arrival_id and b.bunker_type_id=c.bunker_id "
//			+ "and a.voyage_id=? and a.vessel=? and a.to_port=? and a.port_sequence = ? order by c.bunker_id";
	
	final static String bunkerROBArrival =
		    "select distinct c.bunker_id, c.bunker_description, "
		  + " coalesce(case c.bunker_id when 'BT012' then a.eosp_fo_qty "
		  + "                           when 'BT010' then a.eosp_do_qty "
		  + "                           else b.quantity end, 0) "
		  + "from vessel_arrival_hdr a "
		  + "cross join bunker_type c "
		  + "left join vessel_arrival_rob_dtl b on b.vessel_arrival_id = a.arrival_rpt_id and b.bunker_type_id = c.bunker_id "
		  + "where a.voyage_id = ? and a.vessel = ? and a.to_port = ? and a.port_sequence = ? "
		  + "and (c.bunker_id in ('BT012','BT010') or b.bunker_type_id is not null) "
		  + "order by c.bunker_id";
	
	final static String bunkertype = "select BUNKER_ID,bunker_description from BUNKER_TYPE where active_flag='Y' order by bunker_id ";

	final static String getVessel = "select vessel_code from vessel_master where trim(vessel_name) = ?";
	final static String getVoyageCode = "select count(voyage_id) from voyage where voyage_id = ?";
	// String
	// getVoyageclose="select * from voyage where STATUS='C' AND VOYAGE_ID=?";
	final static String checkPolPod = "select count(*) from voyage_port where voyage_id = ? " + "and from_port_id = ?";
	final static String checkPolseq = "select count(*) from voyage_port where voyage_id = ? " + "and from_port_id = ? and port_sequence=?";

	final static String getNextVoyage = "SELECT PRE_VOYAGE FROM VOYAGE WHERE VOYAGE_ID=?";

	final static String alreadyexists = "select count(departure_id)  from VESSEL_DEPARTURE_HDR "
			+ "where voyage_no =? and port_id =? and port_sequence = ?";
	final static String arrivalisthere = "select count(*) from VESSEL_ARRIVAL_HDR where  " + " voyage_id= ? and To_Port=? and port_sequence = ? ";

	public static final String getPortByVoyageIdForAgent = "select PORT as id, port as text from employee_master where LOGIN_FLAG = 'A'and EMP_ID= ?";
	
	public static final String onBoardQuery(String voyage,int portSeq){
		return "with x as ( "
				+ "select sum((COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0))) as total20 , "
				+ " sum((COALESCE(M40, 0) +  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)))  AS TOTAL40 "
				+ " from loading_summary where voyage_id='"+voyage+"' and  pol in(select from_port_id from voyage_port "
				+ "where voyage_id='"+voyage+"' and port_sequence <="+portSeq+" )  AND  port_sequence::int in (select port_sequence from voyage_port where voyage_id='"+voyage+"' and port_sequence <="+portSeq+" ) and  approved_by IS NOT NULL "
				+ "),y as( "
				+ "select sum((COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )) as total20 , "
				+ " sum((COALESCE(M40, 0) +  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)))  AS TOTAL40 "
				+ "  from loading_summary where voyage_id='"+voyage+"' and  pod in(select from_port_id from voyage_port "
				+ "where voyage_id='"+voyage+"' and port_sequence <="+portSeq+" ) and pod_seq::int in (select port_sequence from voyage_port where voyage_id='"+voyage+"' and port_sequence <="+portSeq+" ) AND approved_by IS NOT NULL ) "
				+ "select coalesce(coalesce(x.total20,0)-coalesce(y.total20,0),0) as total20 ,coalesce(coalesce(x.total40,0)-coalesce(y.total40,0),0) as total40 from x,y";
	};
	
	public static final String GET_ROB_QUANTITY = "select coalesce(rob.quantity,0) from vessel_arrival_rob_dtl rob "
			+ "inner join vessel_arrival_hdr arh on arh.arrival_rpt_id = rob.vessel_arrival_id "
			+ "where rob.bunker_type_id = 'BT001' and voyage_id = ? and arh.port_sequence = ? ";
	
	public static final String GET_DEPATURE_FROM_SPCA="select vessel,voyage,arr_next_port,to_char(eosp_dept_datetime,'dd/mm/yyyy hh24:mi')  AS departureDate, "
			 + "to_char(unberth_datetime,'dd/mm/yyyy hh24:mi') AS vesselUnberthed, "
			 + "to_char(completed_cargo_ops_datetime, 'dd/mm/yyyy hh24:mi') as completedLoading, "
			 + "to_char(pob_datetime, 'dd/mm/yyyy hh24:mi') as pobForSailing, "
			 + "to_char(eta, 'dd/mm/yyyy hh24:mi') as etaNextPort, "
			 + "eosp_darft_fwd as dftFwd, eosp_darft_aft as dftAft,eosp_dept_fo_rob as foConsumpionQty, eosp_dept_do_rob as goConsumptionQty,economical_speed as speed ,"
			 + "no_of_hatch_cover_moves as hatchCoverMoves "
			 + "from cm_spca where report_type='Dept' and vessel=? and (substring(voyage,0,length(voyage))=? or voyage=?) " 
			 + "and arr_next_port in(select port_code from port_master where port_code=? ) limit 1";
	
	public static final String checkEstimateApproved = " with a as "+
	" ( "+
	" select voyage_no,port_id,port_sequence from vessel_departure_hdr where departure_id= ?   "+
	" ),b as "+
	" ( "+
	"   select voyage_id,from_port_id,port_sequence,jv_count from check_estimate_approved((select voyage_no from a)) where completion_dt is not null "+
	" ) "+
	" select  case when count(jv_count)>0 then 'A' else 'P' end as estatus "+
	" from a left join b on a.voyage_no=b.voyage_id and b.from_port_id=  a.port_id and a.port_sequence::int=b.port_sequence::int "+
	"   group by b.voyage_id,port_id,a.port_sequence ";
	
	public static final String CHECK_COUNT_ARR_DT = " select count(*) From vessel_arrival_hdr where voyage_id=? and to_port=? and port_sequence =? ";

	public static final String CHECK_ARR_DT = " select case when vessel_arrived_harbour<to_timestamp(?,'dd/mm/yyyy hh24:mi') then true else false end From vessel_arrival_hdr where voyage_id=? and to_port=? and port_sequence =? ";

	/*public static final String GENERATE_VESSEL_DEPARTURE_CR_ID = "SELECT CASE WHEN MAX(departure_id_cr) IS NULL THEN 'CD00001'"
			+ "	ELSE rpad(rPAD('CD',2),2)||lpad(MAX(cast(SUBSTR" + "(departure_id_cr,3) as int)+1)::text,5,'0') END FROM vessel_departure_hdr_crt_req where departure_id_cr like 'CD%'";*/

	public static final String GENERATE_VESSEL_DEPARTURE_CR_ID = "SELECT CASE WHEN MAX(departure_id_cr) IS NULL THEN 'CDR00001'	ELSE "
	+ "rpad(rPAD('CDR',3),3)||lpad(MAX(cast(SUBSTR(departure_id_cr,4) as int)+1)::text,5,'0') END "
	+ "FROM vessel_departure_hdr_crt_req where departure_id_cr like 'CDR%'";
	
	public static final String GET_LAST_ID = "select max(crt_req_id) from vessel_departure_hdr_crt_req";

	public static final String GET_LAST_ID_NEW = "select crt_req_id from vessel_departure_hdr_crt_req where departure_id_cr=?";

	public static final String GET_DETAILS = "select created_by_cr as createdBy,level_one_approved as level1Approval,level_two_approved as level2Approval,crt_req_id as crreqid,departure_id_cr as departureId,departure_id as departure_id,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as departureDate,PORT_id_cr as portCode,port_sequence_cr as portSeq,voyage_no_cr as voyageId,vessel_name_cr as vesselName,pilotage_river_hrs pilotageRiverHrs,pilotage_sea_hrs pilotageSeaHrs  from vessel_departure_hdr_crt_req where crt_req_id = ?";
	
	public static final String LEVEL1_APPROVE_STATUS = "select level_one_approved from vessel_departure_hdr_crt_req where  crt_req_id = ?";	

	public static final String LEVEL2_APPROVE_STATUS = "select level_two_approved from vessel_departure_hdr_crt_req where  crt_req_id = ?";	

	
	public static final String APROVE_STATUS_LEVEL1 = "update vessel_departure_hdr_crt_req set level_one_approved='Level One Approved' where crt_req_id = ?";
	
	

	public static final String UPDATE_APROVE_STATUS_PENDING = "update vessel_departure_hdr_crt_req set status='Pending',cost_type=?,remarks_first_approval=?,cost=? where crt_req_id = ?";
	
	
	public static final String UPDATE_COST_TYPE = "update vessel_departure_hdr_crt_req set cost_type=?,cost=? where crt_req_id = ?";
	

	public static final String UPDATE_REJECT_STATUS = "update vessel_departure_hdr_crt_req set status='Rejected' where crt_req_id = ?";
	

	public static final String UPDATE_APROVE_STATUS_PENDING_for_level = "update vessel_departure_hdr_crt_req set level_two_approved='Pending',level_one_approved='Pending'  where crt_req_id = ?";

	
	public static String  REJECT_STATUS_LEVEL2 = "update vessel_departure_hdr_crt_req set level_two_approved='Level Two Rejected', level2_apprej_date = now() where crt_req_id = ?";
	


	public static String  UPDATE_APROVE_STATUS = "update vessel_departure_hdr_crt_req set status='Approved' where crt_req_id = ?";
	

	public static String  REJECT_STATUS_LEVEL1 = "update vessel_departure_hdr_crt_req set level_one_approved='Level One Rejected' where crt_req_id = ?";
	

	public static String  APROVE_STATUS_LEVEL2 = "update vessel_departure_hdr_crt_req set level_two_approved='Level Two Approved', level2_apprej_date = now() where crt_req_id = ?";
	

	public static final String SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID_cr_req = "select cost_type as cntype,COALESCE(cost,0) as cost,remarks_first_approval as remarks_first_approval,crt_req_id as crreqid,departure_id as departureId,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as departureDate,d.PORT_id_cr as portCode,voyage_no_cr as voyageId,V.vessel_name as vesselName,"
			+ " v.vessel_code as vesselCode,D.active_status as tuesCheck,D.tug_1_hp_cr as  tug1hp,D.tug_2_hp_cr as tug2hp,D.tug_3_hp_cr as tug3hp ,D.tug_4_hp_cr as tug4hp, D.no_of_tractor_cr as noofTractor, "
			+ "to_char(commenced_discharge_cr, 'dd/mm/yyyy hh24:mi') as commencedDischarge,to_char(completed_discharge_cr, 'dd/mm/yyyy hh24:mi') as completedDischarge,to_char(commenced_loading_cr, 'dd/mm/yyyy hh24:mi') as commencedLoading, "
			+ "to_char(completed_loading_cr, 'dd/mm/yyyy hh24:mi') as completedLoading,to_char(contacted_pilot_for_sail_cr, 'dd/mm/yyyy hh24:mi') as vesselReadyForSail,to_char(pob_for_sailing_cr, 'dd/mm/yyyy hh24:mi') as pobForSailing, "
			+ "to_char(vessel_sailed_cr, 'dd/mm/yyyy hh24:mi') as vesselUnberthed,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as cosp,to_char(eta_next_port_cr, 'dd/mm/yyyy hh24:mi') as etaNextPort,berthing_delay_cr as sailingDelay,operational_delay_cr as operationalDelay, "
			+ "VesselRelated_Delay_cr as vesselRelatedDelay,SIMPortName(next_port_cr) as nextport , "
			+ "Draft_aft_cr as dftAft,Draft_fwd_cr as dftFwd,Tugs_For_Sailing_cr as noOfTugsForSailing,Remarks_cr as remarks,TOTAL_MOVES_cr as totalMoves, tug_unberthing_hrs_cr totalUnBerthingTime, "
			+ "NET_PRODUCTIVITY_cr as netProductvity,TOTAL_HRS_MIN_cr as totalCraneWrkHrs,speed_cr as speed,hatch_cover_moves_cr as hatchCoverMoves "
			+ ",total_hatch_cover_moves_cr as totalHatchCoverMoves, "
			+ "port_sequence_cr as portSeq,p.PORT_name as port,MISC_COST_cr as miscellaneousCost,SLOT_LOSS_cr as slotLoss,D.gear_box_cr as gearBox, "
			+ "SUBSTR(PORTSTAY_cr,0,position('.' in portstay_cr)) AS portStayHours,REPLACE(SUBSTR(PORTSTAY_cr,3,position('.' in portstay_cr)),'.','') AS portStayMins, "
			+ "ancillaries_cr as ancillaries ,tug_1_hour_cr as tug1Hour, tug_1_min_cr as tug1Min, "
			+ "tug_2_hour_cr as tug2Hour, tug_2_min_cr as tug2Min, tug_3_hour_cr as tug3Hour, tug_3_min_cr as tug3Min, tug_4_hour_cr as tug4Hour, tug_4_min_cr as tug4Min , "
			+ "foConsumpionQty_cr as foConsumpionQty,goConsumptionQty_cr as goConsumptionQty,(case when '01/01/0001 00:00'=to_char(fuelSuppliedDate_cr, 'dd/mm/yyyy hh24:mi') then null else to_char(fuelSuppliedDate_cr, 'dd/mm/yyyy hh24:mi') end)  as fuelSuppliedDate,foSuppliedQty_cr as foSuppliedQty, "
			+ "foSuppliedRate_cr as foSuppliedRate,lsmgoilqty as lsMgoQty,lsmgoilrate as lsMgoRate,vlsfueloilqty as vlsFoQty,vlsfueloilrate as vlsFoRate , "
			+ "goSuppliedQty_cr as goSuppliedQty ,goSuppliedRate_cr as goSuppliedRate,tonnage_dues as tonnageDues,holiday as holiday,tugOvertime as tugOvertime,estimate_over_time_cr estimateOverTime,D.pilot_hrs_cr pilotHrs,D.moorBoattHrs_cr as moorBoattHrs,no_of_berth_cr as numOfBerth,gear_box_20 as gearBox20,gear_box_40 as gearBox40,sdremarks_cr as sdremarks,opremarks_cr as opremarks"
			+ "from vessel_departure_hdr_crt_req D, "
			+ "VESSEL_MASTER V , port_master p	where D.VESSEL_NAME_cr=V.VESSEL_CODE AND "
			+ "d.PORT_ID_cr=p.PORT_CODE and departure_id= ? order by created_dt_cr desc limit 1  ";
	
//	public static final String SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID_cr_req1 = "select cost_type as cntype,COALESCE(cost,0) as cost,remarks_first_approval as remarks_first_approval,crt_req_id as crreqid,departure_id as departureId,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as departureDate,d.PORT_id_cr as portCode,voyage_no_cr as voyageId,V.vessel_name as vesselName,"
//			+ " v.vessel_code as vesselCode,D.active_status as tuesCheck,D.tug_1_hp_cr as  tug1hp,D.tug_2_hp_cr as tug2hp,D.tug_3_hp_cr as tug3hp ,D.tug_4_hp_cr as tug4hp, D.no_of_tractor_cr as noofTractor, "
//			+ "to_char(commenced_discharge_cr, 'dd/mm/yyyy hh24:mi') as commencedDischarge,to_char(completed_discharge_cr, 'dd/mm/yyyy hh24:mi') as completedDischarge,to_char(commenced_loading_cr, 'dd/mm/yyyy hh24:mi') as commencedLoading, "
//			+ "to_char(completed_loading_cr, 'dd/mm/yyyy hh24:mi') as completedLoading,to_char(contacted_pilot_for_sail_cr, 'dd/mm/yyyy hh24:mi') as vesselReadyForSail,to_char(pob_for_sailing_cr, 'dd/mm/yyyy hh24:mi') as pobForSailing, "
//			+ "to_char(vessel_sailed_cr, 'dd/mm/yyyy hh24:mi') as vesselUnberthed,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as cosp,to_char(eta_next_port_cr, 'dd/mm/yyyy hh24:mi') as etaNextPort,berthing_delay_cr as sailingDelay,operational_delay_cr as operationalDelay, "
//			+ "VesselRelated_Delay_cr as vesselRelatedDelay,SIMPortName(next_port_cr) as nextport , "
//			+ "Draft_aft_cr as dftAft,Draft_fwd_cr as dftFwd,Tugs_For_Sailing_cr as noOfTugsForSailing,Remarks_cr as remarks,TOTAL_MOVES_cr as totalMoves, tug_unberthing_hrs_cr totalUnBerthingTime, "
//			+ "NET_PRODUCTIVITY_cr as netProductvity,TOTAL_HRS_MIN_cr as totalCraneWrkHrs,speed_cr as speed,hatch_cover_moves_cr as hatchCoverMoves "
//			+ ",total_hatch_cover_moves_cr as totalHatchCoverMoves, "
//			+ "port_sequence_cr as portSeq,p.PORT_name as port,MISC_COST_cr as miscellaneousCost,SLOT_LOSS_cr as slotLoss,D.gear_box_cr as gearBox, "
//			+ "SUBSTR(PORTSTAY_cr,0,position('.' in portstay_cr)) AS portStayHours,REPLACE(SUBSTR(PORTSTAY_cr,3,position('.' in portstay_cr)),'.','') AS portStayMins, "
//			+ "ancillaries_cr as ancillaries ,tug_1_hour_cr as tug1Hour, tug_1_min_cr as tug1Min, "
//			+ "tug_2_hour_cr as tug2Hour, tug_2_min_cr as tug2Min, tug_3_hour_cr as tug3Hour, tug_3_min_cr as tug3Min, tug_4_hour_cr as tug4Hour, tug_4_min_cr as tug4Min , "
//			+ "foConsumpionQty_cr as foConsumpionQty,goConsumptionQty_cr as goConsumptionQty,(case when '01/01/0001 00:00'=to_char(fuelSuppliedDate_cr, 'dd/mm/yyyy hh24:mi') then null else to_char(fuelSuppliedDate_cr, 'dd/mm/yyyy hh24:mi') end)  as fuelSuppliedDate,foSuppliedQty_cr as foSuppliedQty, "
//			+ "foSuppliedRate_cr as foSuppliedRate,lsmgoilqty as lsMgoQty,lsmgoilrate as lsMgoRate,vlsfueloilqty as vlsFoQty,vlsfueloilrate as vlsFoRate , "
//			+ "goSuppliedQty_cr as goSuppliedQty ,goSuppliedRate_cr as goSuppliedRate,tonnage_dues as tonnageDues,holiday as holiday,tugOvertime as tugOvertime,estimate_over_time_cr estimateOverTime,D.pilot_hrs_cr pilotHrs,D.moorBoattHrs_cr as moorBoattHrs,no_of_berth_cr as numOfBerth,gear_box_20 as gearBox20,gear_box_40 as gearBox40, pilotage_river_hrs pilotageRiverHrs, pilotage_sea_hrs pilotageSeaHrs, coalesce(no_of_pilotage,'0') as noOfPilotage, coalesce(under_deck_cr,'0') as underDeck, coalesce(on_deck_cr,'0') as onDeck, coalesce(diesel_price,'0') as dieselPrice,sdremarks_cr as sdremarks,opremarks_cr as opremarks, coalesce(customs_overtime_hrs_loading,'0') as customsOvertimeHrsLoading, coalesce(customs_overtime_hrs_discharge,'0') as customsOvertimeHrsDischarge, coalesce(lashing_unlashing_empty_container,'0') as lashingUnlashingEmptyCont, coalesce(lashing_unlashing_full_container,'0') as lashingUnlashingFullCont,  shifting as shifting,  additional_shifting as additionalShifting, coalesce(itt_20_container,'0') as itt20Container, coalesce(itt_40_container,'0') as itt40Container, coalesce(itt_45_container,'0') as itt45Container, coalesce(hkg_tugin_time,'0') as hkgTugInTime, coalesce(hkg_tugout_time,'0') as hkgTugOutTime, dardanelles_passage as dardanellesPassage, coalesce(bunker_adj_hours,'0') as bunkerAdjHours, tug_service_without_ship_aid as tugServiceWithoutShipAid, tug_pushing as tugPushing, coalesce(lashing_unlashing,'0') as lashingUnlashing, coalesce(nm_over_ten_miles,'0') as nmOverTenMiles, coalesce(no_of_watchman,'0') as noOfWatchman, coalesce(no_of_shift,'0') as noOfShift, double_banging as doubleBanging, (case when '01/01/0001 00:00'=to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleBerthDate, (case when '01/01/0001 00:00'=to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleUnberthDate, coalesce(crane_ot_hours,'0') as craneOtHours, coalesce(suez_canal_transit_charges,'0') as suezCanalTransitCharges, (case when '01/01/0001 00:00'=to_char(last_line_ashore, 'dd/mm/yyyy hh24:mi') then null else to_char(last_line_ashore, 'dd/mm/yyyy hh24:mi') end) as lastLineAshore, coalesce(departure_speedboat_hrs,'0') as departureSpeedBoatHrs, coalesce(shore_power_usage,'0') as shorePowerUsage, coalesce(lashing_unlashing_container_count_on_holiday,'0') as lashingUnlashingContainerCountOnHoliday, coalesce(re_hatch_cover,'0') as reHatchCover, coalesce(additional_tug_used,'NO') as additionalTugUsed, coalesce(motor_boat_used_days,'0') as motorBoatUsedDays, coalesce(lashing_unlashing_container_count_after_midnight,'0') as lashingUnlashingContainerCountAfterMidNight, coalesce(hatch_cover_moves_during_the_holiday,'0') as hatchCoverMovesDuringTheHoliday, coalesce(hatch_cover_moves_after_midnight,'0') as hatchCoverMovesAfterMidNight, coalesce(no_of_gangs_used,'0') as noOfGangsUsed, coalesce(number_of_marine_event_alert,'0') as numberOfMarineEventAlert, coalesce(ship_garbage_volume,'0') as shipGarbageVolume, coalesce(no_of_ropes_used,'0') as numberOfRopesUsed, coalesce(total_oil_consumption,'0') as totalOilConsumption, coalesce(scnt,0) as scnt, coalesce(sdr_rate,0) as sdrRate, coalesce(south_bond_vessel,'NO') as southBondVessel, coalesce(north_bond_vessel,'NO') as northBondVessel, coalesce(tires_on_deck,0) as tiresOnDeck, coalesce(berth_to_berth_shifting,'NO') as berthToBerthShifting, coalesce(hatch_cover_cbm_m3,'0') as hatchCoverCbmM3, coalesce(itt_empty_20_container,'0') as ittEmpty20Container, coalesce(itt_empty_40_container,'0') as ittEmpty40Container,"
//			+ "coalesce(fuel_price_for_mgo,'0') as fuelPriceForMgo,coalesce(lashing_unlashing_ctnr,'0') as lashingUnlashingCtnr,coalesce(hatch_cover_overtime_shift,'') as hatchCoverOvertimeShiftStr,coalesce(no_of_overtime_hatches_shift_1,'0') as noOfOvertimeHatchesShift1,coalesce(no_of_overtime_hatches_shift_2,'0') as noOfOvertimeHatchesShift2,coalesce(no_of_overtime_hatches_shift_3,'0') as noOfOvertimeHatchesShift3,coalesce(no_of_overtime_hatches_shift_4,'0') as noOfOvertimeHatchesShift4 "
//			+ "from vessel_departure_hdr_crt_req D, "
//			+ "VESSEL_MASTER V , port_master p	where D.VESSEL_NAME_cr=V.VESSEL_CODE AND "
//			+ "d.PORT_ID_cr=p.PORT_CODE and crt_req_id= ? order by created_dt_cr desc limit 1  ";
	
	public static final String SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID_cr_req1 = "select cost_type as cntype,COALESCE(cost,0) as cost,remarks_first_approval as remarks_first_approval,crt_req_id as crreqid,departure_id as departureId,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as departureDate,d.PORT_id_cr as portCode,voyage_no_cr as voyageId,V.vessel_name as vesselName,"
	        + " v.vessel_code as vesselCode,D.active_status as tuesCheck,D.tug_1_hp_cr as  tug1hp,D.tug_2_hp_cr as tug2hp,D.tug_3_hp_cr as tug3hp ,D.tug_4_hp_cr as tug4hp, D.no_of_tractor_cr as noofTractor, "
	        + "to_char(commenced_discharge_cr, 'dd/mm/yyyy hh24:mi') as commencedDischarge,to_char(completed_discharge_cr, 'dd/mm/yyyy hh24:mi') as completedDischarge,to_char(commenced_loading_cr, 'dd/mm/yyyy hh24:mi') as commencedLoading, "
	        + "to_char(completed_loading_cr, 'dd/mm/yyyy hh24:mi') as completedLoading,to_char(contacted_pilot_for_sail_cr, 'dd/mm/yyyy hh24:mi') as vesselReadyForSail,to_char(pob_for_sailing_cr, 'dd/mm/yyyy hh24:mi') as pobForSailing, "
	        + "to_char(vessel_sailed_cr, 'dd/mm/yyyy hh24:mi') as vesselUnberthed,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as cosp,to_char(eta_next_port_cr, 'dd/mm/yyyy hh24:mi') as etaNextPort,berthing_delay_cr as sailingDelay,operational_delay_cr as operationalDelay, "
	        + "VesselRelated_Delay_cr as vesselRelatedDelay,SIMPortName(next_port_cr) as nextport , "
	        + "Draft_aft_cr as dftAft,Draft_fwd_cr as dftFwd,Tugs_For_Sailing_cr as noOfTugsForSailing,Remarks_cr as remarks,TOTAL_MOVES_cr as totalMoves, tug_unberthing_hrs_cr totalUnBerthingTime, "
	        + "NET_PRODUCTIVITY_cr as netProductvity,TOTAL_HRS_MIN_cr as totalCraneWrkHrs,speed_cr as speed,hatch_cover_moves_cr as hatchCoverMoves "
	        + ",total_hatch_cover_moves_cr as totalHatchCoverMoves, "
	        + "port_sequence_cr as portSeq,p.PORT_name as port,MISC_COST_cr as miscellaneousCost,SLOT_LOSS_cr as slotLoss,D.gear_box_cr as gearBox, "
	        + "SUBSTR(PORTSTAY_cr,0,position('.' in portstay_cr)) AS portStayHours,REPLACE(SUBSTR(PORTSTAY_cr,3,position('.' in portstay_cr)),'.','') AS portStayMins, "
	        + "ancillaries_cr as ancillaries ,tug_1_hour_cr as tug1Hour, tug_1_min_cr as tug1Min, "
	        + "tug_2_hour_cr as tug2Hour, tug_2_min_cr as tug2Min, tug_3_hour_cr as tug3Hour, tug_3_min_cr as tug3Min, tug_4_hour_cr as tug4Hour, tug_4_min_cr as tug4Min , "
	        + "foConsumpionQty_cr as foConsumpionQty,goConsumptionQty_cr as goConsumptionQty,(case when '01/01/0001 00:00'=to_char(fuelSuppliedDate_cr, 'dd/mm/yyyy hh24:mi') then null else to_char(fuelSuppliedDate_cr, 'dd/mm/yyyy hh24:mi') end)  as fuelSuppliedDate,foSuppliedQty_cr as foSuppliedQty, "
	        + "foSuppliedRate_cr as foSuppliedRate,lsmgoilqty as lsMgoQty,lsmgoilrate as lsMgoRate,vlsfueloilqty as vlsFoQty,vlsfueloilrate as vlsFoRate , "
	        + "goSuppliedQty_cr as goSuppliedQty ,goSuppliedRate_cr as goSuppliedRate,tonnage_dues as tonnageDues,holiday as holiday,tugOvertime as tugOvertime,estimate_over_time_cr estimateOverTime,D.pilot_hrs_cr pilotHrs,D.moorBoattHrs_cr as moorBoattHrs,no_of_berth_cr as numOfBerth,gear_box_20 as gearBox20,gear_box_40 as gearBox40, pilotage_river_hrs pilotageRiverHrs, pilotage_sea_hrs pilotageSeaHrs, coalesce(no_of_pilotage,'0') as noOfPilotage, coalesce(under_deck_cr,'0') as underDeck, coalesce(on_deck_cr,'0') as onDeck, coalesce(diesel_price,'0') as dieselPrice,sdremarks_cr as sdremarks,opremarks_cr as opremarks, coalesce(customs_overtime_hrs_loading,'0') as customsOvertimeHrsLoading, coalesce(customs_overtime_hrs_discharge,'0') as customsOvertimeHrsDischarge, coalesce(lashing_unlashing_empty_container,'0') as lashingUnlashingEmptyCont, coalesce(lashing_unlashing_full_container,'0') as lashingUnlashingFullCont,  shifting as shifting,  additional_shifting as additionalShifting, coalesce(itt_20_container,'0') as itt20Container, coalesce(itt_40_container,'0') as itt40Container, coalesce(itt_45_container,'0') as itt45Container, coalesce(hkg_tugin_time,'0') as hkgTugInTime, coalesce(hkg_tugout_time,'0') as hkgTugOutTime, dardanelles_passage as dardanellesPassage, coalesce(bunker_adj_hours,'0') as bunkerAdjHours, tug_service_without_ship_aid as tugServiceWithoutShipAid, tug_pushing as tugPushing, coalesce(lashing_unlashing,'0') as lashingUnlashing, coalesce(nm_over_ten_miles,'0') as nmOverTenMiles, coalesce(no_of_watchman,'0') as noOfWatchman, coalesce(no_of_shift,'0') as noOfShift, double_banging as doubleBanging, (case when '01/01/0001 00:00'=to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleBerthDate, (case when '01/01/0001 00:00'=to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleUnberthDate, coalesce(crane_ot_hours,'0') as craneOtHours, coalesce(suez_canal_transit_charges,'0') as suezCanalTransitCharges, (case when '01/01/0001 00:00'=to_char(last_line_ashore, 'dd/mm/yyyy hh24:mi') then null else to_char(last_line_ashore, 'dd/mm/yyyy hh24:mi') end) as lastLineAshore, coalesce(departure_speedboat_hrs,'0') as departureSpeedBoatHrs, coalesce(shore_power_usage,'0') as shorePowerUsage, coalesce(lashing_unlashing_container_count_on_holiday,'0') as lashingUnlashingContainerCountOnHoliday, coalesce(re_hatch_cover,'0') as reHatchCover, coalesce(additional_tug_used,'NO') as additionalTugUsed, coalesce(motor_boat_used_days,'0') as motorBoatUsedDays, coalesce(lashing_unlashing_container_count_after_midnight,'0') as lashingUnlashingContainerCountAfterMidNight, coalesce(hatch_cover_moves_during_the_holiday,'0') as hatchCoverMovesDuringTheHoliday, coalesce(hatch_cover_moves_after_midnight,'0') as hatchCoverMovesAfterMidNight, coalesce(no_of_gangs_used,'0') as noOfGangsUsed, coalesce(number_of_marine_event_alert,'0') as numberOfMarineEventAlert, coalesce(ship_garbage_volume,'0') as shipGarbageVolume, coalesce(no_of_ropes_used,'0') as numberOfRopesUsed, coalesce(total_oil_consumption,'0') as totalOilConsumption, coalesce(scnt,0) as scnt, coalesce(sdr_rate,0) as sdrRate, coalesce(south_bond_vessel,'NO') as southBondVessel, coalesce(north_bond_vessel,'NO') as northBondVessel, coalesce(tires_on_deck,0) as tiresOnDeck, coalesce(berth_to_berth_shifting,'NO') as berthToBerthShifting, coalesce(hatch_cover_cbm_m3,'0') as hatchCoverCbmM3, coalesce(itt_empty_20_container,'0') as ittEmpty20Container, coalesce(itt_empty_40_container,'0') as ittEmpty40Container,"
	        + "coalesce(fuel_price_for_mgo,'0') as fuelPriceForMgo,coalesce(lashing_unlashing_ctnr,'0') as lashingUnlashingCtnr,coalesce(hatch_cover_overtime_shift,'') as hatchCoverOvertimeShiftStr,coalesce(no_of_overtime_hatches_shift_1,'0') as noOfOvertimeHatchesShift1,coalesce(no_of_overtime_hatches_shift_2,'0') as noOfOvertimeHatchesShift2,coalesce(no_of_overtime_hatches_shift_3,'0') as noOfOvertimeHatchesShift3,coalesce(no_of_overtime_hatches_shift_4,'0') as noOfOvertimeHatchesShift4, "
	        
	        // ==========================================
	        // REMOVED THE _cr SUFFIX FROM THESE 15 COLUMNS
	        // ==========================================
	        + "to_char(bunker_supply_dt, 'dd/mm/yyyy hh24:mi') as bunkerSupplyDate, "
	        + "bunker_supply_fo_qty as bunkerSupplyFoQty, "
	        + "bunker_supply_do_qty as bunkerSupplyDoQty, "
	        + "to_char(bunker_supply_do_dt, 'dd/mm/yyyy hh24:mi') as bunkerSupplyDoDate, "
	        
	        + "ready_for_sail_fo_qty as vesselReadyForSailFoQty, "
	        + "ready_for_sail_do_qty as vesselReadyForSailDoQty, "
	        + "to_char(ready_for_sail_do_dt, 'dd/mm/yyyy hh24:mi') as vesselReadyForSailDoDate, "
	        
	        + "pob_sailing_fo_qty as pobForSailingFoQty, "
	        + "pob_sailing_do_qty as pobForSailingDoQty, "
	        + "to_char(pob_sailing_do_dt, 'dd/mm/yyyy hh24:mi') as pobForSailingDoDate, "
	        
	        + "unberthed_fo_qty as vesselUnberthedFoQty, "
	        + "unberthed_do_qty as vesselUnberthedDoQty, "
	        + "to_char(unberthed_do_dt, 'dd/mm/yyyy hh24:mi') as vesselUnberthedDoDate, "
	        
	        + "to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as bospDate, "
	        + "bosp_fo_qty as bospFoQty, "
	        + "bosp_do_qty as bospDoQty, "
	        + "to_char(bosp_do_dt, 'dd/mm/yyyy hh24:mi') as bospDoDate "
	        // ==========================================
	        
	        + "from vessel_departure_hdr_crt_req D, "
	        + "VESSEL_MASTER V , port_master p	where D.VESSEL_NAME_cr=V.VESSEL_CODE AND "
	        + "d.PORT_ID_cr=p.PORT_CODE and crt_req_id= ? order by created_dt_cr desc limit 1  ";
	
	public static final String SELECT_DEPARTURE_TOTAL_CRANES_cr_req = "select sl_no_cr as slNo, cranes_hours_cr as craneHours, cranes_mins_cr as craneMins from vessel_departure_crane_crt_req where crt_req_id=? order by slNo";

//	public static final String SELECT_BUNKER_TYPE_BY_DEPARTURE_ID_cr_req = "select b.bunker_id as bunkerId, b.bunker_description as bunkerDescription,case when a.rob_arrival_qty_cr is null  then 0 else a.rob_arrival_qty_cr end as robArrival, "
//			+ "case when a.rob_departure_qty_cr is null  then 0 else a.rob_departure_qty_cr end as bunkerDeparture, "
//			+ "case when a.rob_recieved_qty_cr is null  then 0 else a.rob_recieved_qty_cr end  as bunkerReceived from bunker_type b "
//			+ "left join departure_rob_dtl_crt_req a on  a.fuel_type_id_cr=b.bunker_id and a.crt_req_id=? WHERE b.active_flag='Y' order by b.bunker_id";
	
	public static final String SELECT_BUNKER_TYPE_BY_DEPARTURE_ID_cr_req =
		    "select b.bunker_id as bunkerId, b.bunker_description as bunkerDescription, "
		  + " coalesce(a.rob_arrival_qty_cr,0) as robArrival, "
		  + " coalesce(case b.bunker_id when 'BT012' then h.bosp_fo_qty "
		  + "                           when 'BT010' then h.bosp_do_qty "
		  + "                           else a.rob_departure_qty_cr end, 0) as bunkerDeparture, "
		  + " coalesce(case b.bunker_id when 'BT012' then h.bunker_supply_fo_qty "
		  + "                           when 'BT010' then h.bunker_supply_do_qty "
		  + "                           else a.rob_recieved_qty_cr end, 0) as bunkerReceived "
		  + "from bunker_type b "
		  + "left join vessel_departure_hdr_crt_req h on h.crt_req_id = ? "
		  + "left join departure_rob_dtl_crt_req a on a.fuel_type_id_cr = b.bunker_id and a.crt_req_id = h.crt_req_id "
		  + "WHERE b.active_flag='Y' order by b.bunker_id";
	
	 public static final String GET_Departure_createdBy = "select created_by_cr from vessel_departure_hdr_crt_req where departure_id_cr = ?";

		public static final String LOG_COUNT = "select count(*) as count from vessel_departure_hdr_log where departure_id_cr_log = ?";

		
		public static final String SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID_log = "select departure_id_log as departureId,to_char(departure_dt_log, 'dd/mm/yyyy hh24:mi') as departureDate,d.PORT_id_log as portCode,voyage_no_log as voyageId,V.vessel_name as vesselName, v.vessel_code as vesselCode, "
				+ "to_char(commenced_discharge_log, 'dd/mm/yyyy hh24:mi') as commencedDischarge,to_char(completed_discharge_log, 'dd/mm/yyyy hh24:mi') as completedDischarge,to_char(commenced_loading_log, 'dd/mm/yyyy hh24:mi') as commencedLoading,"
				+ "to_char(completed_loading_log, 'dd/mm/yyyy hh24:mi') as completedLoading,to_char(contacted_pilot_for_sail_log, 'dd/mm/yyyy hh24:mi') as vesselReadyForSail,to_char(pob_for_sailing_log, 'dd/mm/yyyy hh24:mi') as pobForSailing,"
				+ "to_char(vessel_sailed_log, 'dd/mm/yyyy hh24:mi') as vesselUnberthed,to_char(cosp_log, 'dd/mm/yyyy hh24:mi') as cosp,to_char(eta_next_port_log, 'dd/mm/yyyy hh24:mi') as etaNextPort,berthing_delay_log as sailingDelay,operational_delay_log as operationalDelay,"
				+ "VesselRelated_Delay_log as vesselRelatedDelay,SIMPortName(next_port_log) as nextport ,"
				+ "Draft_aft_log as dftAft,Draft_fwd_log as dftFwd,Tugs_For_Sailing_log as noOfTugsForSailing,Remarks_log as remarks,TOTAL_MOVES_log as totalMoves, tug_unberthing_hrs_log totalUnBerthingTime, "
				+ "NET_PRODUCTIVITY_log as netProductvity,TOTAL_HRS_MIN_log as totalCraneWrkHrs,speed_log as speed,hatch_cover_moves_log as hatchCoverMoves,total_hatch_cover_moves_log as totalHatchCoverMoves,"
				+ "port_sequence_log as portSeq,p.PORT_name as port,MISC_COST_log as miscellaneousCost,SLOT_LOSS_log as slotLoss,D.gear_box_log as gearBox, SUBSTR(PORTSTAY_log,0,position('.' in portstay_log)) AS portStayHours,REPLACE(SUBSTR(PORTSTAY_log,3,position('.' in portstay_log)),'.','') AS portStayMins,ancillaries_log,tug_1_hour_log as tug1Hour, tug_1_min_log as tug1Min,"
				+ "tug_2_hour_log as tug2Hour, tug_2_min_log as tug2Min, tug_3_hour_log as tug3Hour, tug_3_min_log as tug3Min, tug_4_hour_log as tug4Hour, tug_4_min_log as tug4Min ,"
				+ "foConsumpionQty_log,goConsumptionQty_log,(case when '01/01/0001 00:00'=to_char(fuelSuppliedDate_log, 'dd/mm/yyyy hh24:mi') then null else to_char(fuelSuppliedDate_log, 'dd/mm/yyyy hh24:mi') end)  as fuelSuppliedDate,foSuppliedQty_log,foSuppliedRate_log,"
				+ " goSuppliedQty_log ,goSuppliedRate_log,lsmgoilqty,lsmgoilrate,vlsfueloilqty,vlsfueloilrate,estimate_over_time_log estimateOverTime,D.pilot_hrs_log pilotHrs,D.moorBoattHrs_log,no_of_berth_log as numOfBerth,D.gear_box_20_log as gearBox20,D.gear_box_40_log as gearBox40,sdremarks_log as sdremarks,opremarks_log as opremarks,shifing_log as shifting, additional_shifting_log as additionalShifting, COALESCE(itt_20_container_log,'0') as itt20Container, COALESCE(itt_40_container_log,'0') as itt40Container, COALESCE(itt_45_container_log,'0') as itt45Container, dardanelles_passage_log as dardanellesPassage, COALESCE(bunker_adj_hours_log,'0') as bunkerAdjHours, tug_service_without_ship_aid_log as tugServiceWithoutShipAid, tug_pushing_log as tugPushing, COALESCE(lashing_unlashing_log,'0') as lashingUnlashing, coalesce(nm_over_ten_miles_log,'0') as nmOverTenMiles, coalesce(no_of_watchman_log,'0') as noOfWatchman, coalesce(no_of_shift_log,'0') as noOfShift, double_banging as doubleBanging, (case when '01/01/0001 00:00'=to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_berth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleBerthDate, (case when '01/01/0001 00:00'=to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') then null else to_char(nsd_idle_unberth_dt, 'dd/mm/yyyy hh24:mi') end) as nsdIdleUnberthDate, coalesce(crane_ot_hours,'0') as craneOtHours, coalesce(suez_canal_transit_charges,'0') as suezCanalTransitCharges, (case when '01/01/0001 00:00'=to_char(last_line_ashore, 'dd/mm/yyyy hh24:mi') then null else to_char(last_line_ashore, 'dd/mm/yyyy hh24:mi') end) as lastLineAshore, coalesce(departure_speedboat_hrs,'0') as departureSpeedBoatHrs, coalesce(shore_power_usage,'0') as shorePowerUsage, coalesce(lashing_unlashing_container_count_on_holiday,'0') as lashingUnlashingContainerCountOnHoliday, coalesce(re_hatch_cover,'0') as reHatchCover, coalesce(additional_tug_used,'NO') as additionalTugUsed, coalesce(motor_boat_used_days,'0') as motorBoatUsedDays, coalesce(lashing_unlashing_container_count_after_midnight,'0') as lashingUnlashingContainerCountAfterMidNight, coalesce(hatch_cover_moves_during_the_holiday,'0') as hatchCoverMovesDuringTheHoliday, coalesce(hatch_cover_moves_after_midnight,'0') as hatchCoverMovesAfterMidNight, coalesce(no_of_gangs_used,'0') as noOfGangsUsed, coalesce(number_of_marine_event_alert,'0') as numberOfMarineEventAlert, coalesce(ship_garbage_volume,'0') as shipGarbageVolume, coalesce(no_of_ropes_used,'0') as numberOfRopesUsed, coalesce(total_oil_consumption,'0') as totalOilConsumption, coalesce(scnt,0) as scnt, coalesce(sdr_rate,0) as sdrRate, coalesce(south_bond_vessel,'NO') as southBondVessel, coalesce(north_bond_vessel,'NO') as northBondVessel, coalesce(tires_on_deck,0) as tiresOnDeck, coalesce(berth_to_berth_shifting,'NO') as berthToBerthShifting, coalesce(hatch_cover_cbm_m3,'0') as hatchCoverCbmM3, coalesce(itt_empty_20_container,'0') as ittEmpty20Container, coalesce(itt_empty_40_container,'0') as ittEmpty40Container,"
				+ " coalesce(fuel_price_for_mgo,'0') as fuelPriceForMgo,coalesce(lashing_unlashing_ctnr,'0') as lashingUnlashingCtnr,coalesce(hatch_cover_overtime_shift,'') as hatchCoverOvertimeShiftStr,coalesce(no_of_overtime_hatches_shift_1,'0') as noOfOvertimeHatchesShift1,coalesce(no_of_overtime_hatches_shift_2,'0') as noOfOvertimeHatchesShift2,coalesce(no_of_overtime_hatches_shift_3,'0') as noOfOvertimeHatchesShift3,coalesce(no_of_overtime_hatches_shift_4,'0') as noOfOvertimeHatchesShift4 from vessel_departure_hdr_log D,"
				+ " VESSEL_MASTER V , port_master p	where D.VESSEL_NAME_log=V.VESSEL_CODE AND" + " d.PORT_ID_log=p.PORT_CODE and departure_id_cr_log= ?";

		public static final String GET_DETAILS_LOG = "select departure_id_cr_log as departureIdCR,departure_id_log as departureId,departure_id_log as departure_id from vessel_departure_hdr_log where departure_id_log = ?";

		public static final String REJECT_STATUS_LEVEL2_FINAL = "update vessel_departure_hdr_crt_req set level_two_approved='Level Two Rejected',status='Rejected', level2_apprej_date = now() where voyage_no_cr = ? and port_id_cr =? and port_sequence_cr=?";
		
		public static final String GET_COMPANY_BY_PORT = " select country_id from port_master where port_code=? ";
		
		public static final String 	CHECK_EXCLUDE = "select count(*) from arrival_departure_exclude_voyage   where voyage in (select distinct voyage_no from vessel_departure_hdr   where  departure_id =?)";
		
		public static final String AGENT_EMAIL_PICK = " select email from email_bank_service where sector_code = ? and email not in ('appsupport@marsaocean.com') ";

		public static final String INSERT_DEPARTURE_MISCELL_DTL = "INSERT INTO departure_des_detail(description ,departure_id,cost,currency,exchange,amount,cost_type,remarks) VALUES (?,?,?,?,?,?,?,?) RETURNING departure_des_detail_id";
		
		public static final String SELECT_DEPARTURE_TOTAL_MISCEL = "select departure_des_detail_id as departureDetailId, description , departure_id ,cost,currency,exchange,amount,cost_type as costType, remarks as remarks from departure_des_detail where departure_id=? order by departureDetailId";

		public static final String DELETE_VESSEL_MISCELL = "delete from  departure_des_detail where departure_id =?";
		
		public static final String INSERT_DEPARTURE_MISCELL_DTL_CR_REQ = "INSERT INTO departure_des_detail_cr_req_change(description ,departure_id,cost,currency,exchange,amount,cost_type,remarks) VALUES (?,?,?,?,?,?,?,?) RETURNING departure_des_detail_cr_req_id";
		
		public static final String SELECT_DEPARTURE_TOTAL_MISCEL_CR = "select departure_des_detail_cr_req_id as departureDetailId, description , departure_id ,cost,currency,exchange,amount,cost_type as costType, remarks as remarks from departure_des_detail_cr_req_change where departure_id=? order by departureDetailId";
		
		public static String DELETE_MISC_COST_CR = "delete from departure_des_detail_cr_req_change where departure_id = ?";
		
		public static final String COUNT_DEPARTURE_MISCELL_DTL_CR ="select count(*) from departure_des_detail_cr_req_change  where departure_id =?";
		
		public final static String sgetSailedDt = " select to_char(vessel_sailed,'dd/mm/yyyy hh24:mi:ss') as VESSEL_SAILED from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ? limit 1 ";

		public static final String getExchangeRateCountSailed = "select count(*) from exchange_rate_table   where  currency  =? and ex_date =to_timestamp(?, 'dd/mm/yyyy')";
		
		public static final String getExchangeRateWithSailed = "select value as exchangeRate from exchange_rate_table   where  currency  =? and ex_date =to_timestamp(?, 'dd/mm/yyyy')";
		
		public static final String getExchangeRateWithOutSailed = "select value as exchangeRate from exchange_rate_table   where  currency  =? order by ex_date desc limit 1";

		public static final String GET_EXCHANGE_RATE_WITH_CURR = "select currency_conver_from AS fromCurrency,currency_conver_to AS toCurrency,currency_default AS defExchangeRate "
				+ "from CURRENCY_MASTER where CURRENCY_CODE=?";
		
		public static final String DELETE_DEPARTURE_DES_DETAILS = "delete  from departure_des_detail where departure_id= ?";
		
		public static final String INSERT_MISC_FILES = "INSERT INTO departure_misc_files (departure_id,departure_des_detail_id,description,file_name,file_path) VALUES (?,?,?,?,?)";
		
		public static final String MISC_FILE_LIST = "select dd.departure_des_detail_id as departureDetailId,mf.departure_id as departureId,mf.description as description,file_name as filename,file_path as filePath from departure_des_detail dd " + 
				"join departure_misc_files mf on dd.departure_id = mf.departure_id and dd.departure_des_detail_id = mf.departure_des_detail_id " + 
				"where dd.departure_des_detail_id = ? and mf.departure_id = ?";
		
		public static final String GET_MISC_FILES_CNT = " select count(*) from departure_misc_files where departure_id = ? ";
		
		public static String DELETE_MISC_FILES = " delete from departure_misc_files where departure_id = ? and file_name = ? ";
		
		//public static final String UPDATE_DEPARTURE_MISC_FILES = "update departure_misc_files set departure_des_detail_id = ? where departure_des_detail_id = ? and departure_id = ?";
		
		public static String DELETE_MISC_FILES_PATH = " delete from departure_misc_files where departure_id = ? ";

		public static final String INSERT_MISC_FILES_CR = "INSERT INTO departure_misc_files_cr (departure_id,departure_des_detail_cr_req_id,description,file_name,file_path) VALUES (?,?,?,?,?)";
		
		public static String DELETE_MISC_FILES_CR_PATH = " delete from departure_misc_files_cr where departure_id = ? ";
		
		public static final String MISC_CR_FILE_LIST = "select dcr.departure_des_detail_cr_req_id as departureDetailId,mfc.departure_id as departureId,mfc.description as description,file_name as filename,file_path as filePath from departure_des_detail_cr_req_change dcr " + 
				"join departure_misc_files_cr mfc on dcr.departure_id = mfc.departure_id and dcr.departure_des_detail_cr_req_id = mfc.departure_des_detail_cr_req_id " + 
				"where dcr.departure_des_detail_cr_req_id = ? and mfc.departure_id = ?";
		
		public static final String getVendorPortCount = "select count(*) from vendor_port_mapping where port ilike ?";
		
		public static final String getVendorCurrency = "select vendor_curr_code as currency from vendor_master where vendor_code in (select vendor_code from vendor_port_mapping where port ilike ? limit 1)";
 
		
		public static final String CHECK_COUNT_COMMENCED_DT = " select count(*) From vessel_arrival_hdr where voyage_id=? and to_port=? and port_sequence =? ";

		public static final String CHECK_COMMENCED_DT = " select case when pilot_away<to_timestamp(?,'dd/mm/yyyy hh24:mi') then true else false end From vessel_arrival_hdr where voyage_id=? and to_port=? and port_sequence =? ";

		public static final String GET_DETAILS_LOG_NEW = " select crt_req_id crreqid,departure_id_cr departure_id from  vessel_departure_hdr_crt_req where voyage_no_cr =? and port_id_cr =? and port_sequence_cr=? and level_two_approved='Pending' ";

		public static final String INSERT_TUGS_Mandatory = "INSERT INTO vessel_departure_mand_tugs (departure_id,mandTugsUsed,isBowThrustOpr,bowThrustUsed,mandRemarks) VALUES (?,?,?,?,?)";
		
		public static final String INSERT_TUGS_Mandatory_Log = "INSERT INTO vessel_departure_mand_tugs_log (departure_id,departure_cr_id,mandTugsUsed,isBowThrustOpr,bowThrustUsed,mandRemarks) VALUES (?,?,?,?,?,?)";

		public static final String INSERT_TUGS_Mandatory_CR_REQ = "INSERT INTO vessel_departure_mand_tugs_cr_req (departure_id,crt_req_id,mandTugsUsed,isBowThrustOpr,bowThrustUsed,mandRemarks) VALUES (?,?,?,?,?,?)";

		public static final String SELECT_TUGS_Mandatory = "select mandTugsUsed,isBowThrustOpr,bowThrustUsed,mandRemarks from vessel_departure_mand_tugs where departure_id = ?";

		public static final String DELETE_Tugs_Mandatory =  "delete from vessel_departure_mand_tugs where departure_id = ?";

		public static final String UPDATE_TUGS_Mandatory = "update vessel_departure_mand_tugs set mandTugsUsed = ?, isBowThrustOpr = ?, bowThrustUsed = ?, mandRemarks = ? where departure_id = ?";

		public static final String SELECT_TUGS_Mandatory_CR_REQ = "select mandTugsUsed,isBowThrustOpr,bowThrustUsed,mandRemarks from vessel_departure_mand_tugs_cr_req where crt_req_id = ?";

		public static final String SELECT_TUGS_Mandatory_Log = "select mandTugsUsed,isBowThrustOpr,bowThrustUsed,mandRemarks from vessel_departure_mand_tugs_log where departure_cr_id = ?";

}
