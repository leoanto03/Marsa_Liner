package com.feedertech.operations.vesselreport.arrivalcorrectionreport;

public class ArrivalCorrectionReportQueryUtil {

	public static final String SELECT_ACTIVE_VESSELS = "SELECT " + "vessel_code AS id, " + "vessel_code || '-' || vessel_name AS text " + "FROM "
			+ "vessel_master " + "WHERE " + "vessel_active='Y' " + "AND vessel_name is not null " + "ORDER BY " + "vessel_code || '-' || vessel_name";

	public static final String getActiveVessels(String userPort) {
		String SELECT_ACTIVE_VESSELS = "select distinct vessel_code as id, vessel_code || '-' || vessel_name as text from vessel_master ve, voyage vo, voyage_port vp "
				+ "where ve.vessel_code = vo.vessel_id and vo.voyage_id = vp.voyage_id ";
		if (userPort != null) {
			SELECT_ACTIVE_VESSELS += " and vp.from_port_id in (" + userPort + ")";
		}
		return SELECT_ACTIVE_VESSELS;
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
	
	public static final String getVesselArrivalReport(ArrivalCorrectionReportBean arrivalReport, String portCode) {

		String SELECT_VESSEL_ARRIVAL_REPORT = "SELECT arrival_rpt_id AS arrivalId,arrival_rpt_id_cr as correctionId ,voyage_id_cr AS voyageId, vessel_cr AS vesselName, "
				+ "to_port_cr AS portCode, port_sequence_cr AS portSeq, vessel_flag_cr AS vesselFlag,(select * from estimate_arrival_check(arrival_rpt_id)) as estimatestatus,(select * from correction_count_check(arrival_rpt_id)) as crcount "
				+ "FROM "
				+ " vessel_arrival_hdr_crt_req h "
				+ "inner join vessel_master v on h.vessel_cr=v.vessel_code where";
		
		String SELECT_VESSEL_ARRIVAL_REPORT1 = "SELECT arrival_rpt_id AS arrivalId,arrival_rpt_id_cr as correctionId ,voyage_id_cr AS voyageId, vessel_cr AS vesselName, "
				+ "to_port_cr AS portCode, port_sequence_cr AS portSeq, vessel_flag_cr AS vesselFlag,(select * from estimate_arrival_check(arrival_rpt_id)) as estimatestatus,(select * from correction_count_check(arrival_rpt_id)) as crcount "
				+ "FROM "
				+ " vessel_arrival_hdr_crt_req h "
				+ "inner join vessel_master v on h.vessel_cr=v.vessel_code ";
				/*+ " join estimates e on h.voyage_id_cr = e.voyage_code";*/
		
		String whereCond = "";
		
		try {
			if((arrivalReport.getFromDate() != null && !arrivalReport.getFromDate().isEmpty())&&
					(arrivalReport.getToDate() != null && !arrivalReport.getToDate().isEmpty())){
				if (whereCond == "" && whereCond.isEmpty())
				{
					whereCond += "  (h.created_date_cr::date >= to_date('" + arrivalReport.getFromDate() + "','dd/mm/yyyy')";
					whereCond += " and h.created_date_cr::date <= to_date('" + arrivalReport.getToDate() + "','dd/mm/yyyy'))";

				}
				else
				{
					whereCond += " and (h.created_date_cr::date >= to_date('" + arrivalReport.getFromDate() + "','dd/mm/yyyy')";
					whereCond += " and h.created_date_cr::date <= to_date('" + arrivalReport.getToDate() + "','dd/mm/yyyy'))";

				}
				
			}else if (arrivalReport.getFromDate() != null && !arrivalReport.getFromDate().isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
					whereCond += " and h.created_date_cr::date >= to_date('" + arrivalReport.getFromDate() + "','dd/mm/yyyy')";

				}
				else
				{
				whereCond += "  h.created_date_cr::date >= to_date('" + arrivalReport.getFromDate() + "','dd/mm/yyyy')";
				}
				
			}else if (arrivalReport.getToDate() != null && !arrivalReport.getToDate().isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
				whereCond += " and h.created_date_cr::date <= to_date('" + arrivalReport.getToDate() + "','dd/mm/yyyy')";
			}
				else
				{
					whereCond += "  h.created_date_cr::date <= to_date('" + arrivalReport.getToDate() + "','dd/mm/yyyy')";

				}
			}
			
			
			if (arrivalReport.getVesselCode() != null && !arrivalReport.getVesselCode().isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
				whereCond += " and h.vessel_cr = '"+ arrivalReport.getVesselCode() + "'";
				
				}
				else
				{
					whereCond += "  h.vessel_cr = '"+ arrivalReport.getVesselCode() + "'";
				}
			}
			

			if (arrivalReport.getVoyageId() != null && !arrivalReport.getVoyageId().isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
					whereCond += " and  h.voyage_id_cr = '"+ arrivalReport.getVoyageId()+ "'";
				}
				else
				{
					whereCond += "  h.voyage_id_cr = '"+ arrivalReport.getVoyageId()+ "'";

				}
			}
		
			
			if (arrivalReport.getCorrectionId() != null && !arrivalReport.getCorrectionId().isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
					whereCond += " and  h.arrival_rpt_id_cr  = '"+ arrivalReport.getCorrectionId()+ "'";
				}
				else
				{
					whereCond += "  h.arrival_rpt_id_cr  = '"+ arrivalReport.getCorrectionId()+ "'";

				}
			}
			
			

			if (arrivalReport.getPortCode() != null && !arrivalReport.getPortCode().isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
					whereCond += " and  h.to_port_cr  = '"+ arrivalReport.getPortCode()+ "'";
				}
				else
				{
					whereCond += "  h.to_port_cr  = '"+ arrivalReport.getPortCode()+ "'";

				}
			}
			
			if (arrivalReport.getPortSeq() != null && !arrivalReport.getPortSeq().isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
					whereCond += " and  h.port_sequence_cr  = '"+ arrivalReport.getPortSeq()+ "'";
				}
				else
				{
					whereCond += "  h.port_sequence_cr  = '"+ arrivalReport.getPortSeq()+ "'";

				}
			}
			
			if (portCode != null && !portCode.isEmpty()) {
				if (whereCond != "" && !whereCond.isEmpty())
				{
					whereCond += " and  h.to_port_cr in (" + portCode + ")";
				}
				else
				{
					whereCond += "and  h.to_port_cr in (" + portCode + ")";

				}
			}
			
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (whereCond != "" && !whereCond.isEmpty())
		{
		SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + whereCond + " order by Arrival_Rpt_Id desc";
		}
		else
		{
			SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT1 + " order by Arrival_Rpt_Id desc";

		}
		/*if (portCode != null) {
			if(whereCond != "" && !whereCond.isEmpty()){
				SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + whereCond;
			}else{
				SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " and ";
			}
			SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " h.To_Port in (" + portCode + ")";
		}*/
//		SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " order by Arrival_Rpt_Id desc";
//		System.out.println("SELECT_VESSEL_ARRIVAL_REPORT : "+SELECT_VESSEL_ARRIVAL_REPORT);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		/*boolean isWhere = false;
		if (arrivalReport.getVesselCode() != null && !arrivalReport.getVesselCode().trim().isEmpty()) {
			isWhere = true;
			SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " where h.vessel = '" + arrivalReport.getVesselCode() + "'";
		}
		if (arrivalReport.getCorrectionId() != null && !arrivalReport.getCorrectionId().trim().isEmpty()) {
			isWhere = true;
			SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " where h.arrival_rpt_id_cr = '" + arrivalReport.getCorrectionId() + "'";
		}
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
		if (arrivalReport.getFromDate() != null && !arrivalReport.getPortSeq().trim().isEmpty() && !arrivalReport.getPortSeq().trim().equals("0")) {
			SELECT_VESSEL_ARRIVAL_REPORT = SELECT_VESSEL_ARRIVAL_REPORT + " and h.port_sequence = '" + arrivalReport.getPortSeq() + "'";
		}
		
		if((arrivalReport.getFromDate() != null && !arrivalReport.getFromDate().isEmpty())&&
				(arrivalReport.getToDate() != null && !arrivalReport.getToDate().isEmpty())){
			if (whereCond == "" && objs.getFromDate().isEmpty())
			{
				whereCond += "  (sailing_date::date >= to_date('" + objs.getFromDate() + "','dd/mm/yyyy')";
				whereCond += " and sailing_date::date <= to_date('" + objs.getToDate() + "','dd/mm/yyyy'))";

			}
			else
			{
			SELECT_VESSEL_ARRIVAL_REPORT += " where (h.created_date_cr::date >= to_date('" + arrivalReport.getFromDate() + "','dd/mm/yyyy')";
			SELECT_VESSEL_ARRIVAL_REPORT += " and  h.created_date_cr::date <= to_date('" + arrivalReport.getToDate() + "','dd/mm/yyyy'))";

			//}
			
		}
		else if (arrivalReport.getFromDate() != null && !arrivalReport.getFromDate().isEmpty()) {
			if (whereCond != "" && !whereCond.isEmpty())
			{
			SELECT_VESSEL_ARRIVAL_REPORT += " where h.created_date_cr::date >= to_date('" + arrivalReport.getFromDate() + "','dd/mm/yyyy')";

			}
			else
			{
			whereCond += "  sailing_date::date >= to_date('" + objs.getFromDate() + "','dd/mm/yyyy')";
			}
			
		}else if (arrivalReport.getToDate() != null && !arrivalReport.getToDate().isEmpty()) {
			if (whereCond != "" && !whereCond.isEmpty())
			{
			SELECT_VESSEL_ARRIVAL_REPORT +=  " where h.created_date_cr::date <= to_date('" + arrivalReport.getToDate() + "','dd/mm/yyyy')";
		}
			else
			{
				whereCond += "  sailing_date::date <= to_date('" + objs.getToDate() + "','dd/mm/yyyy')";

			}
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
		System.out.println("SELECT_VESSEL_ARRIVAL_REPORT : "+SELECT_VESSEL_ARRIVAL_REPORT);*/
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

	public static final String SELECT_BUNKER_TYPE_LIST = "SELECT " + "bunker_id AS bunkerId, " + "bunker_description AS bunkerDescription " + "FROM "
			+ "bunker_type " + "WHERE " + "active_flag='Y'";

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

	public static final String containersdischargeif(ArrivalCorrectionReportBean vesselArrivalReport, Integer tempseq) {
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

	public static final String containersdischargeelse(ArrivalCorrectionReportBean vesselArrivalReport, int j) {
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

	public static final String CHECK_VESSEL_ARRIVAL_BY_VOYAGE_PORT = "SELECT " + "COUNT(*) " + "FROM " + "vessel_arrival_hdr " + "WHERE voyage_id=? "
			+ "and to_port=? " + "and port_sequence =?";
	
	public static final String CHECK_VESSEL_ARRIVAL_BY_VOYAGE_PORT_SEQ = "SELECT " + "COUNT(*) " + "FROM " + "vessel_arrival_hdr " + "WHERE voyage_id=? "
			 + "and port_sequence =?";

	public static final String SELECT_PORT_ID_BY_VOYAGE_PORTSEQ = "SELECT " + "from_port_id " + "FROM " + "voyage_port " + "WHERE "
			+ "voyage_id = ? " + "AND port_sequence = ?";

	public static final String CHECK_VESSEL_DEPARTURE_BY_VOYAGE_PORT = "SELECT " + "COUNT(*) " + "FROM " + "vessel_departure_hdr " + "WHERE "
			+ "voyage_no=? " + "AND port_id=? " + "AND port_sequence =?";

	public static final String INSERT_VESSEL_ARRIVAL_HDR = "INSERT "
			+ "INTO "
			+ "vessel_arrival_hdr "
			+ "(arrival_rpt_id, "
			+ "voyage_id, "
			+ "vessel, "
			+ "to_port, "
			+ "vessel_flag, "
			+ "vessel_arrived_harbour, "
			+ "vessel_pilot_station, "
			+ "anchored, anchored_away,"
			+ "pilot_on_board, "
			+ "pilot_away, "
			+ "berthed, "
			+ "berth_no, "
			+ "draff_fwd, "
			+ "draff_aft, "
			+ "etd, "
			+ "sailing_delay_hrs, sailing_delay_min, "
			+ "comments, "
			+ "port_sequence, "
			+ "created_by, "
			+ "tug_1_hour, "
			+ "tug_1_min, "
			+ "tug_2_hour, "
			+ "tug_2_min, "
			+ "tug_3_hour, "
			+ "tug_3_min, "
			+ "tug_4_hour, "
			+ "tug_4_min, "
			+ "no_of_tugs, "
			+ "tug_berthing_hrs,"
			+ "created_date, "
			+ "pilot_hrs"
			+ ") "
			+ "Values(:arrivalRptId,:voyageId,:vesselCode,:portCode,:vesselFlag,to_timestamp(:harbourDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotStationDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:anchoredDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:anchoredAwayDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotOnBoardDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotAway,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:berthedOnDate,'dd/mm/yyyy hh24:mi'),"
			+ ":berthNo,:draftFwd,:draftAft,to_timestamp(:etdDate,'dd/mm/yyyy hh24:mi'),"
			+ ":sailingDelayHrs,:sailingDelaryMins,:comments,:portSequence,:createdBy,:tug1Hour,:tug1Min,:tug2Hour,:tug2Min,:tug3Hour,:tug3Min,:tug4Hour,:tug4Min,:noOfTugs,:tugBerthingTime,now(),:pilotHrs)";
	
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
			+ "pilot_hrs_cr "
			+ ") "
			+ "Values(:arrivalId,:arrivalRptIdCR,:voyageId,:vesselCode,:portCode,:vesselFlag,to_timestamp(:harbourDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotStationDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:anchoredDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:anchoredAwayDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotOnBoardDate,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:pilotAway,'dd/mm/yyyy hh24:mi'),"
			+ "to_timestamp(:berthedOnDate,'dd/mm/yyyy hh24:mi'),"
			+ ":berthNo,:draftFwd,:draftAft,to_timestamp(:etdDate,'dd/mm/yyyy hh24:mi'),"
			+ ":sailingDelayHrs,:sailingDelaryMins,:comments,:portSequence,:createdBy,:tug1Hour,:tug1Min,:tug2Hour,:tug2Min,:tug3Hour,:tug3Min,:tug4Hour,:tug4Min,:noOfTugs,:tugBerthingTime,now(),:pilotHrs)";

	public static final String INSERT_VESSEL_ROB_DTL = "INSERT " + "INTO " + "vessel_arrival_rob_dtl " + "(vessel_arrival_id, " + "bunker_type_id, "
			+ "quantity) " + "VALUES(?,?,?)";
	
	public static final String INSERT_VESSEL_ROB_DTL_CR = "INSERT " + "INTO " + "vessel_arrival_rob_dtl_crt_req " + "(crt_req_id,vessel_arrival_id_cr, " + "bunker_type_id_cr, "
			+ "quantity_cr) " + "VALUES(?,?,?,?)";

	public static final String GENERATE_VESSEL_REPORT_ARRIVAL_ID = "SELECT " + "CASE WHEN MAX(Arrival_Rpt_Id) IS NULL THEN 'VAR00001' "
			+ "ELSE rpad(rPAD('VAR',3),3)||lpad(MAX(cast(SUBSTR" + "(Arrival_Rpt_Id,4) as numeric)+1)::text,5,'0') END FROM Vessel_Arrival_Hdr where Arrival_Rpt_Id like 'VAR%'";

	/*public static final String GENERATE_VESSEL_REPORT_ARRIVAL_CR_ID = "SELECT CASE WHEN MAX(arrival_rpt_id_cr) IS NULL THEN 'CA00001'	ELSE "
			+ "rpad(rPAD('CA',2),2)||lpad(MAX(cast(SUBSTR(arrival_rpt_id_cr,3) as int)+1)::text,5,'0') END "
			+ "FROM vessel_arrival_hdr_crt_req where arrival_rpt_id_cr like 'CA%'";*/

			
	public static final String GENERATE_VESSEL_REPORT_ARRIVAL_CR_ID = "SELECT CASE WHEN MAX(arrival_rpt_id_cr) IS NULL THEN 'CAR00001'	ELSE "
			+ "rpad(rPAD('CAR',3),3)||lpad(MAX(cast(SUBSTR(arrival_rpt_id_cr,4) as int)+1)::text,5,'0') END "
			+ "FROM vessel_arrival_hdr_crt_req where arrival_rpt_id_cr like 'CAR%'";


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
			+ "call_sign AS callSign, "
			+ "port_sequence AS portSeq, "
			+ "v.tug_berthing_hrs AS tugBirthTime, tug_1_hour as tug1Hour, tug_1_min as tug1Min, "
			+ "tug_2_hour as tug2Hour, tug_2_min as tug2Min, tug_3_hour as tug3Hour, tug_3_min as tug3Min, tug_4_hour as tug4Hour, tug_4_min as tug4Min, "
			+ "v.pilot_hrs pilotHrs FROM " + "vessel_arrival_hdr v, " + "vessel_master vm " + "WHERE " + "v.vessel=vm.vessel_code " + "AND arrival_rpt_id=?";

	
	
	public static final String SELECT_ARRIVAL_REPORT_BY_ID_CR ="SELECT  arrival_rpt_id_cr as correctionId, "
			+ "arrival_rpt_id as arrivalId, "
			+ "voyage_id_cr AS voyageIdCR, "
			+ "vessel_cr AS vesselCodeCR, "
			+ "vessel_flag_cr AS vesselFlagCR, "
			+ "to_port_cr AS portCR, "
			+ "to_char(vessel_arrived_harbour_cr,'dd/mm/yyyy hh24:mi') AS harbourDateCR, "
			+ "to_char(vessel_pilot_station_cr,'dd/mm/yyyy hh24:mi') AS pilotStationDateCR, "
			+ "to_char(pilot_away_cr,'dd/mm/yyyy hh24:mi') AS pilotAwayCR, "
			+ "to_char(anchored_cr,'dd/mm/yyyy hh24:mi') AS anchoredDateCR, "
			+ "to_char(anchored_away_cr,'dd/mm/yyyy hh24:mi') AS anchoredAwayDateCR, "
			+ "to_char(pilot_on_board_cr,'dd/mm/yyyy hh24:mi') AS pilotOnBoardDateCR, "
			+ "to_char(berthed_cr,'dd/mm/yyyy hh24:mi') AS birthedOnDateCR, "
			+ "berth_no_cr AS birthNoCR, "
			+ "no_of_tugs_cr AS noOfTugsCR, "
			+ "draff_fwd_cr AS forwardCR, "
			+ "draff_aft_cr AS afterCR, "
			+ "to_char(etd_cr,'dd/mm/yyyy hh24:mi') AS expectDepartDateCR, "
			+ "sailing_delay_hrs_cr AS berthingDelayHourCR, "
			+ "sailing_delay_min_cr AS berthingDelayMinCR, "
			+ "comments_cr AS commentsCR, "
			+ "call_sign AS callSignCR, "
			+ "port_sequence_cr AS portSeqCR, "
			+ "v.tug_berthing_hrs_cr AS tugBirthTimeCR, "
			+ "tug_1_hour_cr as tug1HourCR, tug_1_min_cr as tug1MinCR, "
			+ "tug_2_hour_cr as tug2HourCR, tug_2_min_cr as tug2MinCR, "
			+ "tug_3_hour_cr as tug3HourCR, tug_3_min_cr as tug3MinCR, "
			+ "tug_4_hour_cr as tug4HourCR, tug_4_min_cr as tug4MinCR, "
			+ "v.pilot_hrs_cr pilotHrsCR FROM   vessel_arrival_hdr_crt_req v, "
			+ "vessel_master vm   WHERE   v.vessel_cr=vm.vessel_code   AND arrival_rpt_id_cr=?";
	
//	public static final String SELECT_BUNKER_TYPE_BY_ARRIVAL_ID = "SELECT distinct b.bunker_id AS bunkerId, case when a.quantity is null  then 0 else a.quantity end AS quantityRate, " 
//  +" b.bunker_description AS bunkerDescription, ? as arrivalRptId FROM    "
//  +" bunker_type b "
//  +" left join vessel_arrival_rob_dtl a on  b.bunker_id=a.bunker_type_id     and a.vessel_arrival_id=? "
//  +" left join  vessel_arrival_hdr c on a.vessel_arrival_id = c.arrival_rpt_id order by b.bunker_id";
	
	public static final String SELECT_BUNKER_TYPE_BY_ARRIVAL_ID =
		    "SELECT distinct b.bunker_id AS bunkerId, "
		  + " coalesce(case b.bunker_id when 'BT012' then h.eosp_fo_qty "
		  + "                           when 'BT010' then h.eosp_do_qty "
		  + "                           else a.quantity end, 0) AS quantityRate, "
		  + " b.bunker_description AS bunkerDescription, ? as arrivalRptId "
		  + "FROM bunker_type b "
		  + "left join vessel_arrival_hdr h on h.arrival_rpt_id = ? "
		  + "left join vessel_arrival_rob_dtl a on b.bunker_id = a.bunker_type_id and a.vessel_arrival_id = h.arrival_rpt_id "
		  + " order by b.bunker_id";

	public static final String DELETE_VESSEL_ARRIVAL = "DELETE " + "FROM " + "vessel_arrival_hdr " + "WHERE " + "arrival_rpt_id= ?";
	public static final String DELETE_VESSEL_ROB_BUNKER = "DELETE " + "FROM " + "vessel_arrival_rob_dtl " + "WHERE " + "vessel_arrival_id= ?";

	public static final String UPDATE_VESSEL_ARRIVAL_REPORT = "UPDATE " + "Vessel_arrival_hdr " + "SET " + "voyage_id=?, " + "Vessel=?, "
			+ "to_port=?, " + "vessel_flag = ?, " + "vessel_arrived_harbour=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "Vessel_Pilot_Station=to_timestamp(?,'dd/mm/yyyy hh24:mi'), " + "anchored = to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ " anchored_away = to_timestamp(?,'dd/mm/yyyy hh24:mi'), " + "pilot_on_board=to_timestamp(?,'dd/mm/yyyy hh24:mi'), "
			+ "pilot_away=to_timestamp(?,'dd/mm/yyyy hh24:mi'), " + "berthed=to_timestamp(?,'dd/mm/yyyy hh24:mi'), " + "berth_no= ?, " + "draff_fwd=?, "
			+ "draff_aft=?," + "etd=to_timestamp(?,'dd/mm/yyyy hh24:mi'), " + "sailing_delay_hrs =?, " + "sailing_delay_min =?, " + "comments = ?, "
			+ "tug_1_hour=?, tug_1_min=?, tug_2_hour=?, tug_2_min=?, tug_3_hour=?, tug_3_min=?, tug_4_hour=?, "
			+ "tug_4_min=?, no_of_tugs=?,tug_berthing_hrs=?,pilot_hrs=? " + "WHERE " + "arrival_rpt_id=?";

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
	
	public static final String GET_ONHIRE_QUANTITY = "select onhire_fo_qty from on_hire where voyage_id = ?";
	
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

	public static final String GET_LIST_BY_SEARCH = "select vessel vesselCode,v.voyage_id voyageCode,to_port port,va.port_sequence portSeq,vessel_flag vesselFlag,to_char(vessel_arrived_harbour,'Dy dd-mm-yyyy hh24:mi') eosp,to_char(vessel_pilot_station,'Dy dd-mm-yyyy hh24:mi') pilotStation, "
			+ "to_char(anchored,'Dy dd-mm-yyyy hh24:mi') anchored,to_char(anchored_away,'Dy dd-mm-yyyy hh24:mi') anchoredAway,to_char(pilot_on_board,'Dy dd-mm-yyyy hh24:mi') pilotOnBoard,to_char(pilot_away,'Dy dd-mm-yyyy hh24:mi') pilotAway,to_char(berthed,'Dy dd-mm-yyyy hh24:mi') berthed,berth_no berthNo, "
			+ "no_of_tugs noOfTugs,draff_fwd draftFwd,draff_aft draftAwt,to_char(va.etd,'Dy dd-mm-yyyy hh24:mi') etd,ROUND(((extract(days from age(berthed,anchored))*24+extract(hour from age(berthed,anchored)) + 0.01*extract(MINUTE  from age(berthed,anchored))::int)-2)::numeric,1) berthingDelay, "
			+ " "
			+ "to_char(bosp_dt,'Dy dd-mm-yyyy hh24:mi') departureDate,to_char(commenced_loading,'Dy dd-mm-yyyy hh24:mi') comLoading,to_char(completed_loading,'Dy dd-mm-yyyy hh24:mi') compLoading, "
			+ "to_char(commenced_discharge,'Dy dd-mm-yyyy hh24:mi') cmDischarged,to_char(contacted_pilot_for_sail,'Dy dd-mm-yyyy hh24:mi') pobForSail,to_char(vessel_sailed,'Dy dd-mm-yyyy hh24:mi') vesselSail, "
			+ "to_char(completed_discharge,'Dy dd-mm-yyyy hh24:mi') compDischarge,to_char(bosp_dt,'Dy dd-mm-yyyy hh24:mi') cosp,to_char(vessel_sailed,'Dy dd-mm-yyyy hh24:mi') vesselUnBerth, "
			+ "next_port nxtPort,Draft_Aft draftAf,Draft_Fwd draftFw,to_char(eta_next_port,'Dy dd-mm-yyyy hh24:mi') etaNxtPort,vd.speed speed,vd.misc_cost miscCost, "
			+ "hatch_cover_moves noOfHatches,total_hatch_cover_moves totalHatches,gear_box gearBox,ROUND((extract(days from age(vessel_sailed,anchored))*24+extract(hour from age(vessel_sailed,anchored)) + 0.01*extract(MINUTE  from age(vessel_sailed,anchored))::int)::numeric,1) portStay,ancillaries ancillaries, "
			+ "slot_loss slotLoss,foConsumpionQty foConsumpionQty,goConsumptionQty goConsumptionQty,to_char(fuelSuppliedDate,'Dy dd-mm-yyyy hh24:mi') fuelSuppliedDate,foSuppliedQty foSuppliedQty, "
			+ " foSuppliedRate foSuppliedRate,goSuppliedQty goSuppliedQty,goSuppliedRate goSuppliedRate "
			+ "from "
			+ "vessel_arrival_hdr va "
			+ "                                                 inner join vessel_departure_hdr vd "
			+ "                                                 on vd.vessel_name = va.vessel and vd.voyage_no = va.voyage_id and vd.port_id = va.to_port  and va.port_sequence = vd.port_sequence "
			+ "                                                 inner join vessel_master vm on vm.vessel_code = va.vessel "
			+ "                                                 inner join voyage v on v.voyage_id = va.voyage_id "
			+ "                                                 left join voyage_port vp on vp.voyage_id = va.voyage_id and vp.port_sequence = va.port_sequence::integer "
			+ "                                                 and vp.from_port_id = va.to_port";
	
	public static final String GET_LIST_BY_SEARCH_REF =  "select  row_number() over (ORDER BY vm.vessel_name) slNo, "
			+ "                         vm.vessel_name vesselName, "
			+ "                         v.voyage_id voyageCode, "
			+ "                         to_port portCode, "
			+ "                         berth_no berthNo, "
			+ "                         v.sector_id service, "
			+ "                        rotation_no rotationNo, "
			+ "                        to_char(anchored,'Dy dd-mm-yyyy hh24:mi') arrived, "
			+ "                        to_char(berthed,'Dy dd-mm-yyyy hh24:mi') berthed, "
			+"           (extract(days from age(berthed,anchored))*24+extract(hour from age(berthed,anchored)) + 0.01*extract(MINUTE  from age(berthed,anchored))::int)-2 berthingDelay1,                 "
			/*+ "                        to_char(berthed,'hh24')::int -  to_char(anchored,'hh24')::int -2::int as hh, "
			+ "                        to_char(berthed,'mi')::int -  to_char(anchored,'mi')::int as mm , "*/
			
			+ "                        to_char(anchored,'Mon') as arrivedMonth, "
			+ "                        to_char(commenced_discharge,'Dy dd-mm-yyyy hh24:mi') cmDischarged, "
			+ "                        to_char(completed_discharge,'Dy dd-mm-yyyy hh24:mi') compDischarge, "
			+ "                        to_char(vessel_sailed,'Dy dd-mm-yyyy hh24:mi') vesselUnBerth, "
			+"(extract(days from age(vessel_sailed,anchored))*24+extract(hour from age(vessel_sailed,anchored)) + 0.01*extract(MINUTE  from age(vessel_sailed,anchored))::int) portStay, "
			/*+ "                        --portstay portStay, "*/
			/*+ "                        to_char(vessel_sailed,'hh24')::int -  to_char(anchored,'hh24')::int -2::int as phh, "
			+ "                        to_char(vessel_sailed,'mi')::int -  to_char(anchored,'mi')::int as pmm , "*/
			+ "                        total_moves totalMoves, "
			+ "                        va.port_sequence portSeq, "
			+ "                        departure_id arrivalId,get_week_no(anchored::date) weekNo, "
			/*+ "                        --vessel_sailed,berthed, "*/
			/*+ "                        to_char(vessel_sailed,'hh24')::int -  to_char(berthed,'hh24')::int -2::int as bhh, "
			+ "                        to_char(vessel_sailed,'mi')::int -  to_char(berthed,'mi')::int as bmm "*/
			+"(extract(days from age(vessel_sailed,berthed))*24+extract(hour from age(vessel_sailed,berthed)) + 0.01*extract(MINUTE  from age(vessel_sailed,berthed))::int)  berthStay"
			+ "                        from  vessel_arrival_hdr va "
			+ "                                                 inner join vessel_departure_hdr vd "
			+ "                                                 on vd.vessel_name = va.vessel and vd.voyage_no = va.voyage_id and vd.port_id = va.to_port  and va.port_sequence = vd.port_sequence"
			+ "                                                 inner join vessel_master vm on vm.vessel_code = va.vessel "
			+ "                                                 inner join voyage v on v.voyage_id = va.voyage_id "
			+ "                                                 left join voyage_port vp on vp.voyage_id = va.voyage_id and vp.port_sequence = va.port_sequence::integer "
			+ "                                                 and vp.from_port_id = va.to_port";
	
	public static final String GET_CRANES = "select count(*) count from vessel_departure_crane where departure_id = ?";
	
	public static final String CheckVoyageCount =" select count(*) cnt  from po_bunker_supplied where voyage_id= (select pre_voyage from voyage  where voyage_id=? and nullif(pre_voyage,'') is not null limit 1) and nullif(po_cancel ,'') is null  ";
  
	public static final String CheckPinCount = " select count(*) cnt  from po_bunker_supplied where voyage_id=(select pre_voyage from voyage  where voyage_id=? and nullif(pre_voyage,'') is not null limit 1) and nullif(po_cancel ,'') is null   and nullif(purchase_inv_no ,'') is null" ;

	public static final String getPreVoyage = " select pre_voyage  from voyage where voyage_id= ? ";
	
	public static final String  logdescription="select log_description from user_log where action_type ='UPDATE' order by log_date DESC LIMIT 1";
	
	public static final String count="select count(approved_by)from loading_summary  where voyage_id =?  and (pod_seq=? or port_sequence=?) and approved_by is not null and approved_dt is not null";
	
	public static final String CHECK_DEP_DT = "select case when bosp_dt<to_timestamp(?,'dd/mm/yyyy hh24:mi') then true else false end From vessel_departure_hdr where   voyage_no=? and port_sequence =?";
	
	public static final String GET_LAST_ID = "select max(crt_req_id) from vessel_arrival_hdr_crt_req";
	
	public static final String GET_DETAILS = "select level_one_approved as level1Approval,level_two_approved as level2Approval,crt_req_id as crreqid,arrival_rpt_id_cr as arrivalId,arrival_rpt_id as arrival_id,to_port_cr as portCode,voyage_id_cr as voyageId,vessel_cr as vesselName,port_sequence_cr as portSeq from vessel_arrival_hdr_crt_req where crt_req_id = ?";

	public static final String LEVEL1_APPROVE_STATUS = "select level_one_approved from vessel_arrival_hdr_crt_req where  crt_req_id = ?";
	
	public static final String UPDATE_APROVE_STATUS_PENDING_for_level = "update vessel_arrival_hdr_crt_req set level_two_approved='Pending',level_one_approved='Pending'  where crt_req_id = ?";

//	public static final String SELECT_BUNKER_TYPE_BY_ARRIVAL_ID_cr_req ="SELECT distinct b.bunker_id AS bunkerId, case when a.quantity_cr is null  then 0 else a.quantity_cr end AS quantityRate, "
//				+ "   b.bunker_description AS bunkerDescription, ? as arrivalRptId FROM "
//				+ "   bunker_type b "
//				+ "   left join vessel_arrival_rob_dtl_crt_req a on  b.bunker_id=a.bunker_type_id_cr     and a.vessel_arrival_id_cr=? "
//				+ "   left join  vessel_arrival_hdr_crt_req c on a.vessel_arrival_id_cr = c.arrival_rpt_id_cr order by b.bunker_id;";
	
	public static final String SELECT_BUNKER_TYPE_BY_ARRIVAL_ID_cr_req =
		    "SELECT distinct b.bunker_id AS bunkerId, "
		  + " coalesce(case b.bunker_id when 'BT012' then h.eosp_fo_qty "
		  + "                           when 'BT010' then h.eosp_do_qty "
		  + "                           else a.quantity_cr end, 0) AS quantityRate, "
		  + " b.bunker_description AS bunkerDescription, ? as arrivalRptId "
		  + "FROM bunker_type b "
		  + "left join vessel_arrival_hdr_crt_req h on h.crt_req_id = "
		  + "     (select max(x.crt_req_id) from vessel_arrival_hdr_crt_req x where x.arrival_rpt_id_cr = ?) "
		  + "left join vessel_arrival_rob_dtl_crt_req a on b.bunker_id = a.bunker_type_id_cr and a.crt_req_id = h.crt_req_id "
		  + " order by b.bunker_id";
	
    public static final String APROVE_STATUS_LEVEL1 = "update vessel_arrival_hdr_crt_req set level_one_approved='Level One Approved' where crt_req_id = ?";
    
    public static final String UPDATE_APROVE_STATUS_PENDING = "update vessel_arrival_hdr_crt_req set status='Pending' where crt_req_id = ?";

    public static final String UPDATE_REJECT_STATUS = "update vessel_arrival_hdr_crt_req set status='Rejected' where crt_req_id = ?";

    public static String  REJECT_STATUS_LEVEL1 = "update vessel_arrival_hdr_crt_req set level_one_approved='Level One Rejected' where crt_req_id = ?";
    
    public static String  UPDATE_APROVE_STATUS = "update vessel_arrival_hdr_crt_req set status='Approved' where crt_req_id = ?";

    public static String  APROVE_STATUS_LEVEL2 = "update vessel_arrival_hdr_crt_req set level_two_approved='Level Two Approved', level2_apprej_date = now() where crt_req_id = ?";
 
    public static String  REJECT_STATUS_LEVEL2 = "update vessel_arrival_hdr_crt_req set level_two_approved='Level Two Rejected', level2_apprej_date = now() where crt_req_id = ?";

    public static final String SELECT_ARRIVAL_REPORT_BY_ID_CR_REQ = "SELECT crt_req_id as crreqid, "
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
    + "port_sequence_cr AS portSeq, "
    + "v.tug_berthing_hrs_cr AS tugBirthTime, tug_1_hour_cr as tug1Hour, tug_1_min_cr as tug1Min, "
    + "tug_2_hour_cr as tug2Hour, tug_2_min_cr as tug2Min, tug_3_hour_cr as tug3Hour, tug_3_min_cr as tug3Min, tug_4_hour_cr as tug4Hour, tug_4_min_cr as tug4Min, "
    + "v.pilot_hrs_cr pilotHrs FROM  vessel_arrival_hdr_crt_req v,  vessel_master vm  WHERE  v.vessel_cr=vm.vessel_code  AND arrival_rpt_id=? order by v.created_date_cr desc limit 1 ";
    
    public static final String GET_CR_COUNT = "select count(arrival_rpt_id) from vessel_arrival_hdr_crt_req where arrival_rpt_id =?";
    
    public static final String GET_Arrival_id = "select arrival_rpt_id from vessel_arrival_hdr_crt_req where arrival_rpt_id_cr =?";
}
