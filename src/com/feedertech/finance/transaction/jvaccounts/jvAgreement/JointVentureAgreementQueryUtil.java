package com.feedertech.finance.transaction.jvaccounts.jvAgreement;

public class JointVentureAgreementQueryUtil {

	public static final String GET_JV_AGREEMENT_HDR_LIST = "SELECT JV_ACCT_ID jvAgreementNo,JV_PARTNER_SHORT_NAME jvPartnerShortName,VESSEL_ID vesselName,to_char(COMMENCE_DATE,'dd/mm/yyyy') commencementDate, "
			+ "to_char(COMPLETION_DATE,'dd/mm/yyyy') completionDate FROM JV_ACCT_HDR ORDER BY JV_ACCT_ID DESC";

	public static final String getJVPartnerList = "select VENDOR_CODE as jvPartnerCode,VENDOR_NAME as  jvPartnerName,VENDOR_SHORT_NAME as  jvPartnerShortName,VENDOR_SHORT_NAME as id , VENDOR_SHORT_NAME as  name from vendor_master where vendor_type like '%JP%'";

	public static String GET_VOYAGE_LIST = "select VOYAGE_ID from voyage where VESSEL_ID=?  order by VOYAGE_ID";

	public static final String sGetContainerTypes = "select container_type_id,container_type from container_type order by container_type_id ";

	public static final String AUTO_GEN_JVAGREEMENT_NO = "SELECT CASE WHEN MAX(JV_ACCT_ID) IS NULL THEN 'JV00001' ELSE rpad (max(JV_ACCT_ID),2,'JV')||lpad(cast(cast((SUBSTRING(max(JV_ACCT_ID),5)) as int)+1 as text),5,'0') END AS JV_ACCT_ID FROM jv_acct_hdr";

	public static final String SAVE_JV_AGREEMENT_HDR = "INSERT INTO jv_acct_hdr (JV_ACCT_ID,VESSEL_ID,TYPE_ID,JV_CODE, "
			+ " COMMENCE_DATE,COMPLETION_DATE,CREATED_BY,CREATED_DATE,REMARKS,VOYAGE_ID,JV_PARTNER_SHORT_NAME) "
			+ " values(?,?,?,?,TO_DATE(?,'dd-mm-yyyy'),TO_DATE(?,'dd-mm-yyyy'),?,current_timestamp,?,?,?)";

	public static final String AUTO_GEN_JVAGREEMENT_DTL_NO = "SELECT CASE WHEN MAX(JV_DTL_ID) IS NULL THEN 'JD00001' ELSE rpad (max(JV_DTL_ID),2,'JD')||lpad(cast(cast((SUBSTRING(max(JV_DTL_ID),5)) as int)+1 as text),5,'0') END AS JV_DTL_ID FROM jv_acct_dtl_new";

	public static final String SAVE_JV_AGREEMENT_DTL = "insert into JV_ACCT_DTL_NEW (JV_DTL_ID,JV_ACCT_ID,FROM_PORT,TO_PORT,TUES_ALLOCATION,WEIGHT_ALLOCATION,LEG_DEC,TOTAL_TUES,COST_TUES,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40, "
			+ "RI20,RI40,MH40,DH40,RH40,DI20,DI40,OOG_SLOT_LOSS,TOTAL_20,TOTAL_40) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String SAVE_JV_AGREEMENT_SHARE = "insert into JV_AGREEMENT_SHARE (JV_AGREEMENT_CODE,JV_MLO_CODE,JV_MLO_SHORT_NAME,JV_SHARE) values(?,?,?,?)";

	public static final String SAVE_JV_AGREEMENT_VESSEL = "insert into JV_AGREEMENT_VESSEL (JV_HDR_CODE,JV_VESSEL_CODE) values(?,?)";

	public static final String SAVE_JV_AGREEMENT_VOYAGE = "insert into JV_AGREEMENT_VOYAGE (JV_HDR_CODE,JV_VOYAGE_ID) values(?,?)";

	/**
	 * View Data with jvAgreementNo
	 */
	public static final String GET_JV_AGREEMENT_HDR_DATA = "SELECT JV_ACCT_ID jvAgreementNo,VESSEL_ID jvVesselCode, TYPE_ID jvTypes, JV_CODE jvPartnerCode, "
			+ "to_char(COMMENCE_DATE,'dd/mm/yyyy') commencementDate, to_char(COMPLETION_DATE,'dd/mm/yyyy') completionDate, REMARKS jvRemarks, "
			+ "VOYAGE_ID jvVoyageCode, JV_PARTNER_SHORT_NAME jvPartnerShortName FROM JV_ACCT_HDR WHERE JV_ACCT_ID=? ";

	public static final String GET_JV_AGREEMENT_SHARE_DATA = "SELECT JV_AGREEMENT_CODE jvAgreementNo, JV_MLO_CODE jvPartnerCode,JV_MLO_SHORT_NAME jvPartnerShortName, JV_SHARE percentageOfShare "
			+ " FROM JV_AGREEMENT_SHARE WHERE JV_AGREEMENT_CODE=? ";

	public static final String GET_JV_AGREEMENT_VESSEL_DATA = "SELECT JV_HDR_CODE jvAgreementNo, JV_VESSEL_CODE jvVesselCode  FROM JV_AGREEMENT_VESSEL WHERE JV_HDR_CODE=? ";

	public static final String GET_JV_AGREEMENT_VOYAGE_DATA = "SELECT JV_HDR_CODE jvAgreementNo, JV_VOYAGE_ID jvVoyageCode FROM JV_AGREEMENT_VOYAGE WHERE JV_HDR_CODE=? ";

	public static final String GET_JV_AGREEMENT_DETAIL_DATA = "SELECT JV_DTL_ID jvAgreementDtlNo, JV_ACCT_ID jvAgreementNo, FROM_PORT fromPort, TO_PORT toPort, TUES_ALLOCATION tuesAllocation, "
			+ "WEIGHT_ALLOCATION weightAllocation, LEG_DEC legSelection, TOTAL_TUES grandTotal, COST_TUES costPerTue, M20 m20, M40 m40, M45 m45,  "
			+ "D20 d20,D40 d40,D45 d45,R20 r20,R40 r40, OOG20 oog20, OOG40 oog40, RI20 ri20,RI40 ri40, MH40 mh40, DH40 dh40,RH40 rh40,  "
			+ "DI20 di20, DI40 di40, OOG_SLOT_LOSS oogSlot,TOTAL_20 totalCon20s,TOTAL_40 totalCon40s " + "FROM JV_ACCT_DTL_NEW WHERE JV_ACCT_ID=? ";

	public static String GET_VESSEL_LIST = " select Vessel_code vesselCode,vessel_name vesselName from vessel_master order by vessel_name ASC ";

}
