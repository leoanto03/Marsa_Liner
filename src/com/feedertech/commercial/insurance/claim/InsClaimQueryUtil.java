package com.feedertech.commercial.insurance.claim;

public class InsClaimQueryUtil {

	//@formatter:off

	public static final String GET_INS_CLAIM =  "  SELECT INS_CLAIM_REF_ID as insClaimRefId, INS_CLAIM_REF_NO insClaimRefNo,  CLUB_CODE as clubCode,  CLAIM_VESSEL as claimVessel, "+  
"TO_CHAR(INCIDENT_DATE,'dd/mm/yyyy') AS incidentDate, CLAIMS_DESC as claimsDesc,  REMARKS as remarks,  TOTAL_LOSS as totalLoss,   "+
"CLUB_REIMBURSEMENT as clubReimbursement, SIMATECH_LOSS as simatechLoss, coalesce(TOTAL_ESTIMATION,0) AS totalEstimation,"+
"coalesce(CLAIM_OUTSTANDING,0) AS claimOutstanding, coalesce(SURVEY_FEES,0) AS surveyFees, "+			
"  STATUS_CODE as statusCode,FIN_YEAR as finYear FROM INSURANCE_CLAIMS "+
"WHERE INS_CLAIM_REF_ID = ?";


	public static final String GET_INS_CLAIM_LIST =  "SELECT INS_CLAIM_REF_ID, "
			+"  IC.INS_CLAIM_REF_NO, "
			+"  IC.CLUB_CODE, "
			+"  (SELECT DISTINCT CLUB_NAME "
			+"  FROM INSURANCE_CLUB_MASTER INC "
			+"  WHERE INC.CLUB_CODE = IC.CLUB_CODE "
			+"  ) AS CLUB_NAME, "
			+"  IC.CLAIM_VESSEL, "
			+"  TO_CHAR(IC.INCIDENT_DATE,'dd/mm/yyyy') AS INCIDENT_DATE, "
			+"  IC.CLAIMS_DESC, "
			+"  IC.REMARKS, "
			+"  IC.TOTAL_LOSS, "
			+"  IC.CLUB_REIMBURSEMENT, "
			+"  IC.SIMATECH_LOSS, "
			+"  IC.STATUS_CODE, "
			+"  (SELECT DISTINCT STATUS_NAME "
			+"  FROM INSURANCE_STATUS_MASTER "
			+"  WHERE STATUS_CODE = IC.STATUS_CODE "
			+"  ) STATUS_NAME, IC.FIN_YEAR "
			+"  FROM INSURANCE_CLAIMS IC "
			+ " ORDER BY INS_CLAIM_REF_ID DESC";


	public static void main(String[] args) {
		System.out.println(GET_INS_CLAIM_LIST);
	}


	public static final String ADD_INS_CLAIM =  "   INSERT "
													+"  INTO INSURANCE_CLAIMS "
													+"  ( "
													+"    INS_CLAIM_REF_NO, "
													+"    CLUB_CODE, "
													+"    CLAIM_VESSEL, "
													+"    INCIDENT_DATE, "
													+"    CLAIMS_DESC, "
													+"    REMARKS, "
													+"    TOTAL_LOSS, "
													+"    CLUB_REIMBURSEMENT, "
													+"    SIMATECH_LOSS, "
													+"    STATUS_CODE, "
													+"	  FIN_YEAR, TOTAL_ESTIMATION,"
													+ "	  CLAIM_OUTSTANDING, "
													+ "	  SURVEY_FEES,created_by,created_date"	
													+"  ) "
													+"  VALUES "
													+"  ( "
													+"    ?, "
													+"    ?, "
													+"    ?, "
													+"    ?, "
													+"    ?, "
													+"    ?, "
													+"    ?, "
													+"    ? , "
													+"    ? , "
													+"    ?,  "
													+"    ?,  "
													+"    ? , "
													+"    ?,  "
													+"    ?, ?, now()  "
													+"  )returning INS_CLAIM_REF_ID";

	public static final String UPDATE_INS_CLAIM =   "   UPDATE INSURANCE_CLAIMS "
													+"  SET CLUB_CODE          = ?, "
													+"  CLAIM_VESSEL          = ?, "
													+"  INCIDENT_DATE        = ?, "
													+"  CLAIMS_DESC          = ?, "
													+"  REMARKS              = ?, "
													+"  TOTAL_LOSS           = ?, "
													+"  CLUB_REIMBURSEMENT   = ?, "
													+"  SIMATECH_LOSS        = ?, "
													+"  STATUS_CODE          = ?, "
													+"	FIN_YEAR			 = ?,"
													+"  INS_CLAIM_REF_NO     = ?, "
													+"  TOTAL_ESTIMATION 	 = ?,"
													+"	CLAIM_OUTSTANDING	 = ?,"
													+"  SURVEY_FEES			 = ?," 
													+"  modified_by			 = ?,"  
													+"  modified_date		 = now()" 
													+"  WHERE INS_CLAIM_REF_ID = ?"
													+"returning INS_CLAIM_REF_ID";

	public static final String DELETE_INS_CLAIM ="DELETE FROM INSURANCE_CLAIMS WHERE INS_CLAIM_REF_ID = ?";


	public static final String GET_STATUS_CODES =  "select status_code as id,status_name as text from insurance_status_master ";

	public static final String GET_INS_CLAIM_LIST_FOR_REPORT ="SELECT "
			  +"INS_CLAIM_REF_ID, "
			  +"IC.INS_CLAIM_REF_NO, "
			  +"IC.CLUB_CODE, "
			  +"(SELECT DISTINCT CLUB_NAME "
			  +"FROM INSURANCE_CLUB_MASTER INC "
			  +"WHERE INC.CLUB_CODE = IC.CLUB_CODE "
			  +") AS CLUB_NAME, "
			  +"IC.CLAIM_VESSEL, "			  
			  +"TO_CHAR(IC.INCIDENT_DATE,'dd/mm/yyyy') AS INCIDENT_DATE, "
			  +"IC.CLAIMS_DESC, "
			  +"IC.REMARKS, "
			  +"IC.TOTAL_LOSS, "
			  +"IC.CLUB_REIMBURSEMENT, "
			  +"IC.SIMATECH_LOSS, "
			  +"IC.STATUS_CODE, "
			  +"(SELECT DISTINCT STATUS_NAME "
			  +"FROM INSURANCE_STATUS_MASTER "
			  +"WHERE STATUS_CODE = IC.STATUS_CODE "
			  +") STATUS_NAME "
			  +"FROM INSURANCE_CLAIMS IC ";


	public static final String GET_CLAIM_VESSEL_COUNT = "SELECT COUNT(VESSEL_NAME) FROM CLAIM_VESSEL where VESSEL_NAME=? ";


	public static final String INSERT_CLAIM_VESSEL = "INSERT INTO CLAIM_VESSEL (VESSEL_NAME) VALUES (?)";


}
