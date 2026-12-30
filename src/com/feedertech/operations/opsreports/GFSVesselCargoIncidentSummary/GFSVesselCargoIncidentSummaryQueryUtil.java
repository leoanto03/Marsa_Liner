package com.feedertech.operations.opsreports.GFSVesselCargoIncidentSummary;

public class GFSVesselCargoIncidentSummaryQueryUtil {

	public static final String GET_CUSTOMER_LIST = "SELECT DISTINCT customer FROM GFS_VESSEL_CARGO_INCIDENT_SUMMARY WHERE customer IS NOT NULL "
	        + " union "
	        + " select mlo_name as customer from Mlo_master order by customer asc ";
	
	public static final String GET_LIST = "SELECT slno, sector AS sector, INCIDENT_DATE AS incidentDate, VESSEL_ID AS vesselId, VOYAGE_NO AS voyageNo, POL AS pol, "
			+ " CUSTOMER AS customer, CLAIM_AMOUNT AS claimAmount, COMMODITY AS commodity, REMARK AS remark, coalesce(claimee,'') claimee, coalesce(isamountrec,'N') as isAmountRec, coalesce(amountrec,0) as amountRec FROM GFS_VESSEL_CARGO_INCIDENT_SUMMARY ORDER BY slno ASC";

	public static final String SAVE = "INSERT INTO GFS_VESSEL_CARGO_INCIDENT_SUMMARY (sector, incident_date, vessel_id, voyage_no, pol, customer, claim_amount, commodity, remark, created_by, created_dt, mode, claimee, isamountrec, amountrec) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now(),?, ?, ?, ?) returning slno";
	
	public static final String GET_BY_SLNO = "SELECT slno, sector AS sector, to_char(INCIDENT_DATE,'dd/mm/yyyy') AS incidentDate, VESSEL_ID AS vesselId, VOYAGE_NO AS voyageNo, POL AS pol, "
		    + " CUSTOMER AS customer, CLAIM_AMOUNT AS claimAmount, COMMODITY AS commodity, REMARK AS remark, coalesce(claimee,'') claimee, isamountrec as isAmountRec, coalesce(amountrec,0) as amountRec FROM GFS_VESSEL_CARGO_INCIDENT_SUMMARY WHERE slno = ?";
	
	public static final String UPDATE = "UPDATE GFS_VESSEL_CARGO_INCIDENT_SUMMARY SET sector=?, incident_date=?, vessel_id=?, voyage_no=?, pol=?, customer=?, claim_amount=?, commodity=?, remark=?, modified_by=?, modified_dt=now(), claimee = ?, isamountrec = ?, amountrec = ? WHERE slno=?";

    public static final String DELETE = "DELETE FROM GFS_VESSEL_CARGO_INCIDENT_SUMMARY WHERE slno = ?";

	public static final String INSERT_FILES = "insert into cargo_incident_files(pr_sl_no,file_name,file_path) values(?,?,?)";

	public static final String DELETE_files = "DELETE FROM cargo_incident_files WHERE pr_sl_no = ?";

	public static final String getFileList = "select file_name as filename,pr_sl_no slno from cargo_incident_files where pr_sl_no = ?";

	public static String get_customer_name = "select coalesce(mlo_name,'') from mlo_master where (mlo_short_name = ? or mlo_name = ?)";

}
