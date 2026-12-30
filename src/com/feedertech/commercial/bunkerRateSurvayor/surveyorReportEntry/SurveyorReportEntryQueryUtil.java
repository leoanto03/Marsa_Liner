package com.feedertech.commercial.bunkerRateSurvayor.surveyorReportEntry;

public class SurveyorReportEntryQueryUtil {

	public static final String SAVE_SR_ENTRY_HDR = "INSERT INTO SURVEYOR_REPORT_ENTRY (SURVEYOR_ENTRY_CODE, SURVEYOR_DATE, CREATED_BY, CREATED_DT,BUN_CONF_NO) "
			+ "VALUES(?,TO_DATE(?,'dd-mm-yyyy'),?,current_timestamp,?)";
	public static final String SAVE_SR_ENTRY_DTL = "INSERT INTO SURVEYOR_REPORT_ENTRY_DETAIL (SURVEYOR_ENTRY_CODE, FUEL_TYPE, "
			+ "NOMINATED,AS_PER_BDN, AS_PER_SURVEYOR, SUPPLY_DATE) VALUES(?,?,?,?,?,TO_DATE(?,'DD/MM/YYYY'))";

	public static final String AUTO_GEN_SR_ENTRY_NO = "SELECT CASE WHEN MAX(SURVEYOR_ENTRY_CODE) IS NULL THEN ? ELSE rpad (max(SURVEYOR_ENTRY_CODE),2,?)||lpad(cast(cast((substring(max(SURVEYOR_ENTRY_CODE),5)) as int)+1 as text),5,'0') END AS SURVEYOR_ENTRY_CODE  FROM SURVEYOR_REPORT_ENTRY";

	/*
	 * public static final String GET_SURVEYREPORT_ENTRY_HDR_LIST =
	 * "SELECT Surveyor_Entry_Code AS surveyorEntryNo, sre.BUN_CONF_NO AS bunkerConfNo, TO_CHAR(Surveyor_Date,'DD/MM/YYYY') AS surveyorDate, "
	 * +
	 * "VESSEL_ID AS vesselCode, vess.vessel_name AS vesselName, voyage_id as voyage, "
	 * + "SUPPLIED_PORT portCode, supplier_id AS supplierCode,  " +
	 * "supp.Vendor_Name AS supplierName, ms.M_Name as surveyorName FROM SURVEYOR_REPORT_ENTRY sre "
	 * +
	 * "LEFT JOIN Po_Bunker_Supplied pohdr on pohdr.PURCHASE_REF_NO = sre.BUN_CONF_NO "
	 * +
	 * "LEFT JOIN Bunker_Surveyor bs on bs.bun_ref_no = pohdr.purchase_ref_no "
	 * + "LEFT JOIN MANAGE_SURVEYOR ms on ms.MANAGE_ID = bs.MANAGE_ID  " +
	 * "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = pohdr.vessel_id " +
	 * "LEFT JOIN VENDOR_MASTER supp on supp.vendor_code = pohdr.supplier_id " +
	 * "ORDER BY Surveyor_Entry_Code DESC";
	 */

	public static final String GET_SURVEYREPORT_ENTRY_HDR_LIST = "SELECT sre.Surveyor_Entry_Code AS surveyorEntryNo, sre.BUN_CONF_NO AS bunkerConfNo, dtl.AS_PER_BDN as asPerBDN,dtl.AS_PER_SURVEYOR as asPerSurveyor, "
			+ " TO_CHAR(sre.Surveyor_Date,'DD/MM/YYYY') AS surveyorDate,"
			+ " VESSEL_ID AS vesselCode, vess.vessel_name AS vesselName, voyage_id as voyage,"
			+ " supplier_id AS supplierCode,  "
			+ " supp.Vendor_Name AS supplierName, "
			+ " surname.vendor_name as surveyorName"
			+ " FROM SURVEYOR_REPORT_ENTRY sre "
			+ " LEFT JOIN SURVEYOR_REPORT_ENTRY_DETAIL dtl on  dtl.SURVEYOR_ENTRY_CODE = sre.SURVEYOR_ENTRY_CODE "
			+ " LEFT JOIN Po_Bunker_Supplied pohdr on pohdr.PURCHASE_REF_NO = sre.BUN_CONF_NO "
			+ " LEFT JOIN Bunker_Surveyor bs on bs.bun_ref_no = pohdr.purchase_ref_no "
			+ " LEFT JOIN MANAGE_SURVEYOR ms on ms.MANAGE_ID = bs.MANAGE_ID "
			+ " LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = pohdr.vessel_id "
			+ " LEFT JOIN VENDOR_MASTER supp on supp.vendor_code = pohdr.supplier_id "
			+ " LEFT JOIN VENDOR_MASTER surname on surname.vendor_code = ms.m_name " + " ORDER BY sre.Surveyor_Entry_Code DESC";

	public static final String GET_SR_ENTRY_HDR = "SELECT Surveyor_Entry_Code AS surveyorEntryNo, sre.BUN_CONF_NO AS bunkerConfNo, TO_CHAR(Surveyor_Date,'DD/MM/YYYY') AS surveyorDate, "
			+ "VESSEL_ID AS vesselCode, vess.vessel_name AS vesselName, voyage_id as voyage, SUPPLIED_PORT portCode, supplier_id AS supplierCode, "
			+ "supp.Vendor_Name AS supplierName, surname.vendor_name as surveyorName "
			+ "FROM SURVEYOR_REPORT_ENTRY sre "
			+ "LEFT JOIN Po_Bunker_Supplied pohdr on pohdr.PURCHASE_REF_NO = sre.BUN_CONF_NO "
			+ "LEFT JOIN Bunker_Surveyor bs on bs.bun_ref_no = pohdr.purchase_ref_no "
			+ "LEFT JOIN MANAGE_SURVEYOR ms on ms.MANAGE_ID = bs.MANAGE_ID  "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = pohdr.vessel_id "
			+ "LEFT JOIN VENDOR_MASTER supp on supp.vendor_code = pohdr.supplier_id "
			+ "LEFT JOIN VENDOR_MASTER surname on surname.vendor_code = ms.m_name " + "WHERE Surveyor_Entry_Code=?";

	public static final String GET_SR_ENTRY_DTL = "SELECT Surveyor_Entry_Code AS surveyorEntryNo, FUEL_TYPE AS fueltype, NOMINATED AS nominated, "
			+ "AS_PER_BDN as asPerBDN,As_Per_Surveyor AS asPerSurveyor, TO_CHAR(SUPPLY_DATE,'DD/MM/YYYY') AS supplyDate  "
			+ "FROM SURVEYOR_REPORT_ENTRY_DETAIL WHERE  Surveyor_Entry_Code=?";

	public static final String UPDATE_SR_ENTRY_HDR = "UPDATE SURVEYOR_REPORT_ENTRY SET BUN_CONF_NO=?, SURVEYOR_DATE=TO_DATE(?,'dd-mm-yyyy'), "
			+ "MODIFIED_BY=?, MODIFIED_DT=current_timestamp WHERE SURVEYOR_ENTRY_CODE=?";

	public static final String UPDATE_SR_ENTRY_DTL = "UPDATE SURVEYOR_REPORT_ENTRY_DETAIL SET FUEL_TYPE=?, NOMINATED=?, AS_PER_SURVEYOR=?, SUPPLY_DATE=TO_DATE(?,'dd-mm-yyyy') WHERE SURVEYOR_ENTRY_CODE=?";

	public static final String DELETE_SR_ENTRY_DTL = "DELETE FROM SURVEYOR_REPORT_ENTRY_DETAIL WHERE SURVEYOR_ENTRY_CODE=?";

	public static final String DELETE_SR_ENTRY_HDR = "DELETE FROM SURVEYOR_REPORT_ENTRY WHERE SURVEYOR_ENTRY_CODE=?";

	public static final String GET_ARRANGED_BUNKER_CONF_LIST = "select bun_ref_no as id, bun_ref_no as text from bunker_surveyor "
			+ "where bun_ref_no not in (select BUN_CONF_NO from surveyor_Report_entry)";

	public static final String GET_BUNK_CONF_DETAILS_HDR = "SELECT bs.BUN_REF_NO as bunkerConfNo,pohdr.PURCHASE_ORDER_NO as purchaseOrderNo, pohdr.VESSEL_ID vesselCode, VESSEL_NAME as vesselName, "
			+ "SUPPLIED_PORT portCode, pohdr.supplier_id supplierCode, supp.VENDOR_NAME as supplierName, bs.Manage_Id surveyor, "
			+ "ms.m_name as surveyorCode, surname.vendor_name as surveyorName "
			+ "FROM Po_Bunker_Supplied pohdr "
			+ "LEFT JOIN Bunker_Surveyor bs on bs.bun_ref_no = pohdr.purchase_ref_no "
			+ "LEFT JOIN MANAGE_SURVEYOR ms on ms.MANAGE_ID = bs.MANAGE_ID "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = pohdr.vessel_id "
			+ "LEFT JOIN VENDOR_MASTER supp on supp.vendor_code = pohdr.supplier_id "
			+ "LEFT JOIN VENDOR_MASTER surname on surname.vendor_code = ms.m_name " + " where Purchase_Ref_No=?";

	public static final String GET_BUNK_CONF_DETAILS_DTL = " SELECT fueltype, nominated,supplyDate FROM (SELECT CASE WHEN (SELECT BUNKER_ID FROM BUNKER_TYPE WHERE BUNKER_ID=podtl.BUNKER_TYPE_ID)='BT001' THEN 'FO' "
			+ "WHEN (SELECT BUNKER_ID FROM BUNKER_TYPE WHERE BUNKER_ID=podtl.BUNKER_TYPE_ID)='BT002' THEN 'GO' "
			+ "WHEN (SELECT BUNKER_ID FROM BUNKER_TYPE WHERE BUNKER_ID=podtl.BUNKER_TYPE_ID)='BT012' THEN 'VLSFO' WHEN (SELECT BUNKER_ID FROM BUNKER_TYPE WHERE BUNKER_ID=podtl.BUNKER_TYPE_ID)='BT010' THEN 'LSMGO' END as fueltype,  "
			+ "QUANTITY as nominated, TO_CHAR(pohdr.SUPPLIED_DT,'DD/MM/YYYY') as supplyDate  "
			+ "FROM Po_Bunker_Supplied_Dtl podtl  "
			+ "LEFT JOIN Po_Bunker_Supplied pohdr on pohdr.PURCHASE_ORDER_NO = podtl.PURCHASE_ORDER_NO  where Purchase_Ref_No=?) T1 "
			+ "WHERE fueltype IS NOT NULL ";

}
