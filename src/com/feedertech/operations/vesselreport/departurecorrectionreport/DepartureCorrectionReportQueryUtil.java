package com.feedertech.operations.vesselreport.departurecorrectionreport;

public class DepartureCorrectionReportQueryUtil {

	public static final String SELECT_ACTIVE_VESSELS = "SELECT " + "DISTINCT bkr.vessel_id as id, "
			+ "bkr.vessel_id || '-' || v.vessel_name as text " + "FROM " + "booking_request_header bkr, " + "vessel_master v " + "WHERE "
			+ "bkr.vessel_id = v.vessel_code " + "AND vessel_name is not null " + "ORDER BY " + "bkr.vessel_id || '-' || v.vessel_name ";

	public static final String SELECT_VOYAGE_BY_VESSEL_ID = "SELECT " + "DISTINCT voyage_id as id, " + "voyage_id as text " + "FROM " + "voyage "
			+ "WHERE " + "vessel_id= ? " + "AND voyage_id is not null " + "ORDER BY " + "voyage_id";

	public static final String getPortByVoyageId(String portCodes) {
		String SELECT_PORT_BY_VOYAGE_ID = "SELECT " + "COALESCE(vp.port_sequence,0) || ' - ' || vp.from_port_id AS id, "
				+ "COALESCE(vp.port_sequence,0) || ' - ' || p.port_name AS text " + "FROM " + "voyage_port vp, " + "port_master p " + "where "
				+ "vp.from_port_id = p.port_code " + "AND vp.voyage_id=? " + "AND vp.from_port_id is not null ";
		if (portCodes != null) {
			SELECT_PORT_BY_VOYAGE_ID += "AND vp.from_port_id in(" + portCodes + ")";
		}
		SELECT_PORT_BY_VOYAGE_ID += "ORDER BY vp.port_sequence";
		return SELECT_PORT_BY_VOYAGE_ID;
	}
	
	public static final String searchDepartureReport(DepartureCorrectionReportBean departureReport, String userPort) {
		/*String searchdepartureReport = "select departure_id as departureId," + "voyage_no as voyageId, port_id as portCode, "
				+ "port_sequence as portSeq, v.vessel_name as vesselName,"
				+ "TO_CHAR(contacted_pilot_for_sail,'dd/mm/yyyy hh24:mi') as vesselReadyForSail,"
				+ "TO_CHAR(vessel_sailed,'dd/mm/yyyy hh24:mi') as vesselUnberthed,(select * from estimate_departure_check(departure_id)) as estimatestatus     " 
				+ "from vessel_departure_hdr d "
				+ "inner join vessel_master v on upper(v.VESSEL_code)=upper(d.VESSEL_NAME) "
				+ "left join estimates e on d.voyage_no = e.voyage_code ";*/
		
		String searchdepartureReport = "select departure_id as departureId,departure_id_cr as departureIdCR,  voyage_no_cr as voyageId, port_id_cr as portCode, "
				+ "port_sequence_cr as portSeq, v.vessel_name as vesselName, "
				+ "TO_CHAR(contacted_pilot_for_sail_cr,'dd/mm/yyyy hh24:mi') as vesselReadyForSail, "
				+ "TO_CHAR(vessel_sailed_cr,'dd/mm/yyyy hh24:mi') as vesselUnberthed, "
				+ "(select * from estimate_departure_check(departure_id)) as estimatestatus "
				+ "from vessel_departure_hdr_crt_req d "
				+ "inner join vessel_master v on upper(v.VESSEL_code)=upper(d.VESSEL_NAME_CR) "
				+ "left join estimates e on d.voyage_no_cr = e.voyage_code where ";
		
		String searchdepartureReport1 =  "select departure_id as departureId,departure_id_cr as departureIdCR,  voyage_no_cr as voyageId, port_id_cr as portCode, "
				+ "port_sequence_cr as portSeq, v.vessel_name as vesselName, "
				+ "TO_CHAR(contacted_pilot_for_sail_cr,'dd/mm/yyyy hh24:mi') as vesselReadyForSail, "
				+ "TO_CHAR(vessel_sailed_cr,'dd/mm/yyyy hh24:mi') as vesselUnberthed, "
				+ "(select * from estimate_departure_check(departure_id)) as estimatestatus "
				+ "from vessel_departure_hdr_crt_req d "
				+ "inner join vessel_master v on upper(v.VESSEL_code)=upper(d.VESSEL_NAME_CR) "
				+ "left join estimates e on d.voyage_no_cr = e.voyage_code";
		
		
		String whereCond = "";
		
		try {
			if((departureReport.getFromDate() != null && !departureReport.getFromDate().isEmpty())&&
					(departureReport.getToDate() != null && !departureReport.getToDate().isEmpty())){
				if (whereCond == "" && whereCond.isEmpty())
				{
					whereCond += "  (d.bosp_dt::date >= to_date('" + departureReport.getFromDate() + "','dd/mm/yyyy')";
					whereCond += " and d.bosp_dt::date <= to_date('" + departureReport.getToDate() + "','dd/mm/yyyy'))";

				}
				else
				{
					whereCond += " and (d.bosp_dt::date >= to_date('" + departureReport.getFromDate() + "','dd/mm/yyyy')";
					whereCond += " and d.bosp_dt::date <= to_date('" + departureReport.getToDate() + "','dd/mm/yyyy'))";

				}
				
			}else if (departureReport.getFromDate() != null && !departureReport.getFromDate().isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
					whereCond += " and d.bosp_dt::date >= to_date('" + departureReport.getFromDate() + "','dd/mm/yyyy')";

				}
				else
				{
				whereCond += "  d.bosp_dt::date >= to_date('" + departureReport.getFromDate() + "','dd/mm/yyyy')";
				}
				
			}else if (departureReport.getToDate() != null && !departureReport.getToDate().isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
				whereCond += " and d.bosp_dt::date <= to_date('" + departureReport.getToDate() + "','dd/mm/yyyy')";
			}
				else
				{
					whereCond += " d.bosp_dt::date <= to_date('" + departureReport.getToDate() + "','dd/mm/yyyy')";

				}
			}
			
			
			if (departureReport.getVesselCode() != null && !departureReport.getVesselCode().isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
				whereCond += " and d.vessel_name_cr = '"+ departureReport.getVesselCode() + "'";
				
				}
				else
				{
					whereCond += "  d.vessel_name_cr = '"+ departureReport.getVesselCode() + "'";
				}
			}
			

			if (departureReport.getVoyageId() != null && !departureReport.getVoyageId().isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
					whereCond += " and  d.voyage_no_cr = '"+ departureReport.getVoyageId()+ "'";
				}
				else
				{
					whereCond += "  d.voyage_no_cr = '"+ departureReport.getVoyageId()+ "'";

				}
			}
		
			
			if (departureReport.getDepartureIdCR() != null && !departureReport.getDepartureIdCR().isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
					whereCond += " and  d.departure_id_cr  = '"+ departureReport.getDepartureIdCR()+ "'";
				}
				else
				{
					whereCond += "  d.departure_id_cr  = '"+ departureReport.getDepartureIdCR()+ "'";

				}
			}
			
			

			if (departureReport.getPortCode() != null && !departureReport.getPortCode().isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
					whereCond += " and  d.port_id_cr  = '"+ departureReport.getPortCode()+ "'";
				}
				else
				{
					whereCond += "  d.port_id_cr  = '"+ departureReport.getPortCode()+ "'";

				}
			}
			
			if (departureReport.getPortSeq() != null && !departureReport.getPortSeq().isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
					whereCond += " and  d.port_sequence_cr  = '"+ departureReport.getPortSeq()+ "'";
				}
				else
				{
					whereCond += "  d.port_sequence_cr  = '"+ departureReport.getPortSeq()+ "'";

				}
			}
			
			if (userPort != null && !userPort.isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
					whereCond += " and  h.port_id_cr in (" + userPort + ")";
				}
				else
				{
					whereCond += "and  h.port_id_cr in (" + userPort + ")";

				}
			}
			
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if (whereCond != "" && !whereCond.isEmpty())
		{
			searchdepartureReport = searchdepartureReport + whereCond + "  order by departure_id desc";
		}
		else
		{
			searchdepartureReport = searchdepartureReport1 + "  order by departure_id desc";

		}
		
		return searchdepartureReport;
		}
		/*boolean isWhere = false;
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
		}*/
//		searchdepartureReport = searchdepartureReport + " order by departure_id desc";
	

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
//			+ "and a.voyage_id=? and a.vessel=? and a.to_port=? and a.port_sequence = ? order by c.bunker_id";
	
	public static final String SELECT_BUNKER_ROB_ARRIVAL =
		    "select distinct c.bunker_id as bunkerId, c.bunker_description as bunkerDescription, "
		  + " coalesce(case c.bunker_id when 'BT012' then a.eosp_fo_qty "
		  + "                           when 'BT010' then a.eosp_do_qty "
		  + "                           else b.quantity end, 0) as robArrival, 'Y' as robStatus "
		  + "from vessel_arrival_hdr a "
		  + "cross join bunker_type c "
		  + "left join vessel_arrival_rob_dtl b on b.vessel_arrival_id = a.arrival_rpt_id and b.bunker_type_id = c.bunker_id "
		  + "where a.voyage_id = ? and a.vessel = ? and a.to_port = ? and a.port_sequence = ? "
		  + "and (c.bunker_id in ('BT012','BT010') or b.bunker_type_id is not null) "
		  + "order by c.bunker_id";

	public static final String SELECT_BUNKER_TYPE = "select bunker_id as bunkerId,bunker_description as bunkerDescription from BUNKER_TYPE where active_flag='Y' order by bunker_id ";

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

	public static final String selectContainerLoading(DepartureCorrectionReportBean departureReport) {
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

	public static final String containersdischargeif(DepartureCorrectionReportBean departureReportHdr, int tempseq) {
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

	public static final String containersdischargeelse(DepartureCorrectionReportBean departureReportHdr, int k) {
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

	public static final String INSERT_DEPARTURE_REPORT = "insert into vessel_departure_hdr"
			+ "(departure_id,departure_dt,port_id,voyage_no,vessel_name,commenced_discharge,"
			+ "completed_discharge,commenced_loading,completed_loading,contacted_pilot_for_sail,pob_for_sailing,"
			+ "vessel_sailed,cosp,eta_next_port,berthing_Delay,Operational_Delay,next_port,remarks,"
			+ "created_by,created_dt,port_sequence,Draft_Aft,Draft_Fwd,VesselRelated_Delay,"
			+ "Tugs_For_Sailing,TOTAL_MOVES,NET_PRODUCTIVITY,TOTAL_HRS_MIN,speed,hatch_cover_moves,total_hatch_cover_moves,MISC_COST,SLOT_LOSS,gear_box,portstay,Ancillaries,under_deck,on_deck,no_of_berth,"
			+ "tug_1_hour, tug_1_min, tug_2_hour, tug_2_min, tug_3_hour, tug_3_min, tug_4_hour, tug_4_min,tug_unberthing_hrs, "
			+ " foConsumpionQty,goConsumptionQty,fuelSuppliedDate,foSuppliedQty,foSuppliedRate,"
			+ " goSuppliedQty ,goSuppliedRate,estimate_over_time,pilot_hrs,moorBoattHrs )"
			+ " values (:departureId,to_timestamp(:departureDate,'dd/mm/yyyy hh24:mi'),:portCode,:voyageId,:vesselCode,"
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
			+ " :goSuppliedQty ,:goSuppliedRate,:estimatesOverTime,:pilotHrs,:moorBoattHrs)";
	
	public static final String INSERT_DEPARTURE_REPORT_CR_REQ = "insert into vessel_departure_hdr_crt_req"
			+ "(departure_id,departure_id_cr,departure_dt_cr,port_id_cr,voyage_no_cr,vessel_name_cr,commenced_discharge_cr,"
			+ "completed_discharge_cr,commenced_loading_cr,completed_loading_cr,contacted_pilot_for_sail_cr,pob_for_sailing_cr,"
			+ "vessel_sailed_cr,cosp_cr,eta_next_port_cr,berthing_Delay_cr,Operational_Delay_cr,next_port_cr,remarks_cr,"
			+ "created_by_cr,created_dt_cr,port_sequence_cr,Draft_Aft_cr,Draft_Fwd_cr,VesselRelated_Delay_cr,"
			+ "Tugs_For_Sailing_cr,TOTAL_MOVES_cr,NET_PRODUCTIVITY_cr,TOTAL_HRS_MIN_cr,speed_cr,hatch_cover_moves_cr,total_hatch_cover_moves_cr,MISC_COST_cr,SLOT_LOSS_cr,gear_box_cr,portstay_cr,Ancillaries_cr,under_deck_cr,on_deck_cr,no_of_berth_cr,"
			+ "tug_1_hour_cr, tug_1_min_cr, tug_2_hour_cr, tug_2_min_cr, tug_3_hour_cr, tug_3_min_cr, tug_4_hour_cr, tug_4_min_cr,tug_unberthing_hrs_cr, "
			+ " foConsumpionQty_cr,goConsumptionQty_cr,fuelSuppliedDate_cr,foSuppliedQty_cr,foSuppliedRate_cr,"
			+ " goSuppliedQty_cr ,goSuppliedRate_cr,estimate_over_time_cr,pilot_hrs_cr,moorBoattHrs_cr )"
			+ " values (:departureId,:departureIdCR,to_timestamp(:departureDate,'dd/mm/yyyy hh24:mi'),:portCode,:voyageId,:vesselCode,"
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
			+ " :goSuppliedQty ,:goSuppliedRate,:estimatesOverTime,:pilotHrs,:moorBoattHrs)";

	public static final String INSERT_DEPARTURE_ROB_DTL = "insert into departure_rob_dtl "
			+ "(departure_id,fuel_type_id,rob_arrival_qty,rob_departure_qty," + "ROB_RECIEVED_QTY) values (?,?,?,?,?)";
	
	public static final String INSERT_DEPARTURE_ROB_DTL_CR_REQ = "insert into departure_rob_dtl_crt_req "
			+ "(crt_req_id,departure_id_cr,fuel_type_id_cr,rob_arrival_qty_cr,rob_departure_qty_cr," + "ROB_RECIEVED_QTY_cr) values (?,?,?,?,?,?)";

	public static final String INSERT_DEPARTURE_CRANE_DTL = "INSERT INTO VESSEL_DEPARTURE_CRANE VALUES (?,?,?,?)";
	
	public static final String INSERT_DEPARTURE_CRANE_DTL_CR_REQ = "INSERT INTO vessel_departure_crane_crt_req VALUES (?,?,?,?,?)";


	public static final String GENERATE_VESSEL_DEPARTURE_ID = "SELECT CASE WHEN MAX(DEPARTURE_ID) IS NULL THEN 'VD00001'"
			+ "	ELSE rpad(rPAD('VD',2),2)||lpad(MAX(cast(SUBSTR" + "(DEPARTURE_ID,3) as int)+1)::text,5,'0') END FROM VESSEL_DEPARTURE_HDR where DEPARTURE_ID like 'VD%'";

	public static final String SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID = "select departure_id as departureId,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as departureDate,d.PORT_id as portCode,voyage_no as voyageId,V.vessel_name as vesselName, v.vessel_code as vesselCode, "
			+ "to_char(commenced_discharge, 'dd/mm/yyyy hh24:mi') as commencedDischarge,to_char(completed_discharge, 'dd/mm/yyyy hh24:mi') as completedDischarge,to_char(commenced_loading, 'dd/mm/yyyy hh24:mi') as commencedLoading,"
			+ "to_char(completed_loading, 'dd/mm/yyyy hh24:mi') as completedLoading,to_char(contacted_pilot_for_sail, 'dd/mm/yyyy hh24:mi') as vesselReadyForSail,to_char(pob_for_sailing, 'dd/mm/yyyy hh24:mi') as pobForSailing,"
			+ "to_char(vessel_sailed, 'dd/mm/yyyy hh24:mi') as vesselUnberthed,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as cosp,to_char(eta_next_port, 'dd/mm/yyyy hh24:mi') as etaNextPort,berthing_delay as sailingDelay,operational_delay as operationalDelay,"
			+ "VesselRelated_Delay as vesselRelatedDelay,SIMPortName(next_port) as nextport ,"
			+ "Draft_aft as dftAft,Draft_fwd as dftFwd,Tugs_For_Sailing as noOfTugsForSailing,Remarks as remarks,TOTAL_MOVES as totalMoves, tug_unberthing_hrs totalUnBerthingTime, "
			+ "NET_PRODUCTIVITY as netProductvity,TOTAL_HRS_MIN as totalCraneWrkHrs,speed as speed,hatch_cover_moves as hatchCoverMoves,total_hatch_cover_moves as totalHatchCoverMoves,"
			+ "port_sequence as portSeq,p.PORT_name as port,MISC_COST as miscellaneousCost,SLOT_LOSS as slotLoss,D.gear_box as gearBox, SUBSTR(PORTSTAY,0,position('.' in portstay)) AS portStayHours,REPLACE(SUBSTR(PORTSTAY,3,position('.' in portstay)),'.','') AS portStayMins,ancillaries,tug_1_hour as tug1Hour, tug_1_min as tug1Min,"
			+ "tug_2_hour as tug2Hour, tug_2_min as tug2Min, tug_3_hour as tug3Hour, tug_3_min as tug3Min, tug_4_hour as tug4Hour, tug_4_min as tug4Min ,"
			+ "foConsumpionQty,goConsumptionQty,(case when '01/01/0001 00:00'=to_char(fuelSuppliedDate, 'dd/mm/yyyy hh24:mi') then null else to_char(fuelSuppliedDate, 'dd/mm/yyyy hh24:mi') end)  as fuelSuppliedDate,foSuppliedQty,foSuppliedRate,"
			+ " goSuppliedQty ,goSuppliedRate,estimate_over_time estimateOverTime,D.pilot_hrs pilotHrs,D.moorBoattHrs,no_of_berth as numOfBerth  from vessel_departure_hdr D,"
			+ " VESSEL_MASTER V , port_master p	where D.VESSEL_NAME=V.VESSEL_CODE AND" + " d.PORT_ID=p.PORT_CODE and departure_id= ?";
	
	public static final String SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID_CR = "select departure_id as departureId,departure_id_cr as departureIdCR,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as departureDateCR,d.PORT_id_cr as portCodeCR,voyage_no_cr as voyageIdCR,V.vessel_name as vesselNameCR, v.vessel_code as vesselCodeCR, "
			+ "to_char(commenced_discharge_cr, 'dd/mm/yyyy hh24:mi') as commencedDischargeCR,to_char(completed_discharge_cr, 'dd/mm/yyyy hh24:mi') as completedDischargeCR,to_char(commenced_loading_cr, 'dd/mm/yyyy hh24:mi') as commencedLoadingCR, "
			+ "to_char(completed_loading_cr, 'dd/mm/yyyy hh24:mi') as completedLoadingCR,to_char(contacted_pilot_for_sail_cr, 'dd/mm/yyyy hh24:mi') as vesselReadyForSailCR,to_char(pob_for_sailing_cr, 'dd/mm/yyyy hh24:mi') as pobForSailingCR, "
			+ "to_char(vessel_sailed_cr, 'dd/mm/yyyy hh24:mi') as vesselUnberthedCR,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as cospCR,to_char(eta_next_port_cr, 'dd/mm/yyyy hh24:mi') as etaNextPortCR,berthing_delay_cr as sailingDelayCR,operational_delay_cr as operationalDelayCR, "
			+ "VesselRelated_Delay_cr as vesselRelatedDelayCR,SIMPortName(next_port_cr) as nextportCR , "
			+ "Draft_aft_cr as dftAftCR,Draft_fwd_cr as dftFwdCR,Tugs_For_Sailing_cr as noOfTugsForSailingCR,Remarks_cr as remarksCR,TOTAL_MOVES_cr as totalMovesCR, tug_unberthing_hrs_cr totalUnBerthingTimeCR, "
			+ "NET_PRODUCTIVITY_cr as netProductvityCR,TOTAL_HRS_MIN_cr as totalCraneWrkHrsCR,speed_cr as speedCR,hatch_cover_moves_cr as hatchCoverMovesCR,total_hatch_cover_moves_cr as totalHatchCoverMovesCR, "
			+ "port_sequence_cr as portSeqCR,p.PORT_name as portCR,MISC_COST_cr as miscellaneousCostCR,SLOT_LOSS_cr as slotLossCR,D.gear_box_cr as gearBoxCR, SUBSTR(PORTSTAY_cr,0,position('.' in portstay_cr)) AS portStayHoursCR,REPLACE(SUBSTR(portstay_cr,3,position('.' in portstay_cr)),'.','') AS portStayMinsCR,ancillaries_cr, "
			+ "tug_1_hour_cr as tug1HourCR, tug_1_min_cr as tug1MinCR, "
			+ "tug_2_hour_cr as tug2HourCR, tug_2_min_cr as tug2MinCR, "
			+ "tug_3_hour_cr as tug3HourCR, tug_3_min_cr as tug3MinCR, "
			+ "tug_4_hour_cr as tug4HourCR, tug_4_min_cr as tug4MinCR , "
			+ "foConsumpionQty_cr,goConsumptionQty_cr, "
			+ "(case when '01/01/0001 00:00'=to_char(fuelSuppliedDate_cr, 'dd/mm/yyyy hh24:mi') then null else to_char(fuelSuppliedDate_cr, 'dd/mm/yyyy hh24:mi') end)  as fuelSuppliedDateCR,foSuppliedQty_cr,foSuppliedRate_cr, "
			+ "goSuppliedQty_cr ,goSuppliedRate_cr,estimate_over_time_cr estimateOverTimeCR,D.pilot_hrs_cr pilotHrsCR,D.moorBoattHrs_cr,no_of_berth_cr as numOfBerthCR  from vessel_departure_hdr_crt_req D, "
			+ "VESSEL_MASTER V , port_master p	where D.VESSEL_NAME_CR=V.VESSEL_CODE AND   d.PORT_ID_CR=p.PORT_CODE and departure_id_cr= ?";
	
	
	public static final String SELECT_BUNKER_FO_COUNT = "SELECT count(*) from Estimates_Dtl ed inner join estimates e on e.estimate_code = ed.estimatecode "
			+ "where e.voyage_code = ? and costtype='Bunker FO Cost' and journal_no is not null and journal_no <> ''";
	
	public static final String SELECT_BUNKER_GO_COUNT = " SELECT count(*) from Estimates_Dtl ed inner join estimates e on e.estimate_code = ed.estimatecode "
			+ "where e.voyage_code = ? and costtype='Bunker GO Cost' and journal_no is not null and journal_no <> ''";

//	public static final String SELECT_BUNKER_TYPE_BY_DEPARTURE_ID = "select b.bunker_id as bunkerId, b.bunker_description as bunkerDescription,case when a.rob_arrival_qty is null  then 0 else a.rob_arrival_qty end as robArrival, "
//+"		case when a.rob_departure_qty is null  then 0 else a.rob_departure_qty end as bunkerDeparture, "
//+" case when a.rob_recieved_qty is null  then 0 else a.rob_recieved_qty end  as bunkerReceived from bunker_type b "
//+" left join departure_rob_dtl a on  a.fuel_type_id=b.bunker_id and a.departure_id=? order by b.bunker_id";
	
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
		  + "order by b.bunker_id";

	public static final String SELECT_DEPARTURE_TOTAL_CRANES = "select sl_no as slNo, cranes_hours as craneHours, cranes_mins as craneMins from vessel_departure_crane where departure_id=? order by slNo";

	public static final String SELECT_DEPARTURE_CRANE_LIST = "select sl_no,cranes_hours as craneHours, cranes_mins as craneMins from vessel_departure_crane where departure_id=? ORDER BY SL_NO";

	public static final String UPDATE_VESSEL_DEPARTURE_REPORT = "update vessel_departure_hdr set  port_id=:portCode,"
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
			+ "under_deck=:underDeck, "
			+ "no_of_berth=:numOfBerth, "
			+ "hatch_cover_moves=:hatchCoverMoves, "
			+ "total_hatch_cover_moves=:totalHatchCoverMoves, "
			+ "MISC_COST=:miscCost,"
			+ "slot_loss=:slotLoss, "
			+ "gear_box=:gearBox, "
			+ "Tugs_For_Sailing = :tugsForSail, "
			+ "tug_unberthing_hrs = :tugUnBerthTime, "
			+ "portstay =:portstay,ANCiLLARIES =:ancellaries, tug_1_hour = :tug1Hour, tug_1_min = :tug1Min, "
			+ "tug_2_hour = :tug2Hour, tug_2_min = :tug2Min, tug_3_hour = :tug3Hour, tug_3_min = :tug3Min, tug_4_hour = :tug4Hour, tug_4_min = :tug4Min , "
			+ " foConsumpionQty =:foConsumpionQty,goConsumptionQty =:goConsumptionQty,fuelSuppliedDate =to_timestamp(:fuelSuppliedDate,'dd/mm/yyyy hh24:mi'),foSuppliedQty =:foSuppliedQty,foSuppliedRate =:foSuppliedRate,"
			+ " goSuppliedQty =:goSuppliedQty ,goSuppliedRate =:goSuppliedRate,estimate_over_time =:estimatesOverTime,pilot_hrs=:pilotHrs,moorBoattHrs=:moorBoattHrs " + "where " + "departure_id=:departureId";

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
	
	public static final String CHECK_ARR_DT = "select case when vessel_arrived_harbour<to_timestamp(?,'dd/mm/yyyy hh24:mi') then true else false end From vessel_arrival_hdr where   voyage_id=? and to_port=? and port_sequence =?";

	/*public static final String GENERATE_VESSEL_DEPARTURE_CR_ID = "SELECT CASE WHEN MAX(departure_id_cr) IS NULL THEN 'CD00001'"
			+ "	ELSE rpad(rPAD('CD',2),2)||lpad(MAX(cast(SUBSTR" + "(departure_id_cr,3) as int)+1)::text,5,'0') END FROM vessel_departure_hdr_crt_req where departure_id_cr like 'CD%'";*/

	public static final String GENERATE_VESSEL_DEPARTURE_CR_ID = "SELECT CASE WHEN MAX(departure_id_cr) IS NULL THEN 'CDR00001'	ELSE "
	+ "rpad(rPAD('CDR',3),3)||lpad(MAX(cast(SUBSTR(departure_id_cr,4) as int)+1)::text,5,'0') END "
	+ "FROM vessel_departure_hdr_crt_req where departure_id_cr like 'CDR%'";
	
	public static final String GET_LAST_ID = "select max(crt_req_id) from vessel_departure_hdr_crt_req";

	public static final String GET_DETAILS = "select level_one_approved as level1Approval,level_two_approved as level2Approval,crt_req_id as crreqid,departure_id_cr as departureId,departure_id as departure_id,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as departureDate,PORT_id_cr as portCode,port_sequence_cr as portSeq,voyage_no_cr as voyageId,vessel_name_cr as vesselName from vessel_departure_hdr_crt_req where crt_req_id = ?";

	public static final String LEVEL1_APPROVE_STATUS = "select level_one_approved from vessel_departure_hdr_crt_req where  crt_req_id = ?";

	public static final String APROVE_STATUS_LEVEL1 = "update vessel_departure_hdr_crt_req set level_one_approved='Level One Approved' where crt_req_id = ?";

	public static final String UPDATE_APROVE_STATUS_PENDING = "update vessel_departure_hdr_crt_req set status='Pending' where crt_req_id = ?";

	public static final String UPDATE_REJECT_STATUS = "update vessel_departure_hdr_crt_req set status='Rejected' where crt_req_id = ?";

	public static final String UPDATE_APROVE_STATUS_PENDING_for_level = "update vessel_departure_hdr_crt_req set level_two_approved='Pending',level_one_approved='Pending'  where crt_req_id = ?";

	
	public static String  REJECT_STATUS_LEVEL2 = "update vessel_departure_hdr_crt_req set level_two_approved='Level Two Rejected', level2_apprej_date = now() where crt_req_id = ?";


	public static String  UPDATE_APROVE_STATUS = "update vessel_departure_hdr_crt_req set status='Approved' where crt_req_id = ?";

	public static String  REJECT_STATUS_LEVEL1 = "update vessel_departure_hdr_crt_req set level_one_approved='Level One Rejected' where crt_req_id = ?";

	public static String  APROVE_STATUS_LEVEL2 = "update vessel_departure_hdr_crt_req set level_two_approved='Level Two Approved', level2_apprej_date = now() where crt_req_id = ?";

	public static final String SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID_cr_req = "select crt_req_id as crreqid,departure_id as departureId,to_char(bosp_dt, 'dd/mm/yyyy hh24:mi') as departureDate,d.PORT_id_cr as portCode,voyage_no_cr as voyageId,V.vessel_name as vesselName, v.vessel_code as vesselCode, "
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
			+ "foSuppliedRate_cr as foSuppliedRate, "
			+ "goSuppliedQty_cr as goSuppliedQty ,goSuppliedRate_cr as goSuppliedRate,estimate_over_time_cr estimateOverTime,D.pilot_hrs_cr pilotHrs,D.moorBoattHrs_cr as moorBoattHrs,no_of_berth_cr as numOfBerth "
			+ "from vessel_departure_hdr_crt_req D, "
			+ "VESSEL_MASTER V , port_master p	where D.VESSEL_NAME_cr=V.VESSEL_CODE AND "
			+ "d.PORT_ID_cr=p.PORT_CODE and departure_id= ? order by created_dt_cr desc limit 1  ";
	
	public static final String SELECT_DEPARTURE_TOTAL_CRANES_cr_req = "select sl_no_cr as slNo, cranes_hours_cr as craneHours, cranes_mins_cr as craneMins from vessel_departure_crane_crt_req where crt_req_id=? order by slNo";

//	public static final String SELECT_BUNKER_TYPE_BY_DEPARTURE_ID_cr_req = "select b.bunker_id as bunkerId, b.bunker_description as bunkerDescription,case when a.rob_arrival_qty_cr is null  then 0 else a.rob_arrival_qty_cr end as robArrival, "
//			+ "case when a.rob_departure_qty_cr is null  then 0 else a.rob_departure_qty_cr end as bunkerDeparture, "
//			+ "case when a.rob_recieved_qty_cr is null  then 0 else a.rob_recieved_qty_cr end  as bunkerReceived from bunker_type b "
//			+ "left join departure_rob_dtl_crt_req a on  a.fuel_type_id_cr=b.bunker_id and a.crt_req_id=? order by b.bunker_id";
	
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
		  + "order by b.bunker_id";
	
    public static final String GET_departure_id = "select departure_id from vessel_departure_hdr_crt_req where departure_id_cr =?";

}
