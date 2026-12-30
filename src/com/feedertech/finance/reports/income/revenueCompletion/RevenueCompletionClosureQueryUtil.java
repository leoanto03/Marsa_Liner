package com.feedertech.finance.reports.income.revenueCompletion;

public class RevenueCompletionClosureQueryUtil {

	public static String GET_VESSEL_DATA = "select * from vessel_master where vessel_active='Y' order by VESSEL_name";

	public static String GET_VOYAGE_DATA = "select * from voyage where vessel_id=? order by voyage_id";

	public static String GET_PORT_DATA = "select distinct from_port_id port_code from voyage_port where voyage_id=? order by from_port_id";// "select port_code from port_master order by port_code";

	public static String GET_SERVICE_DATA = "select sector_code,sector_name from sector_master order by sector_code";

	public static String GET_SLOT_DATA = "select mlo_code,mlo_short_name,mlo_name from mlo_master where MLO_ACTIVE='Y' AND SLOT_TYPE='Y' order by mlo_short_name";

	public static String GET_DYNAMICS_ADD_DATA = "select LOADING_SUMMARY.BILLING_TERMS,LOADING_SUMMARY.SPECIAL,LOADING_SUMMARY.SHIPMENT,LOADING_SUMMARY.VOYAGE_ID,VOYAGE.vessel_id,LOADING_SUMMARY.LOADING_ID,to_char(LOADING_SUMMARY.SAILING_DT,'dd/mm/yyyy') SAILING_DT,simcompanyname(LOADING_SUMMARY.subslot) as subslotname, simcompanyname(LOADING_SUMMARY.SLOT_CODE) as slotname,simcompanyname(LOADING_SUMMARY.SLOT_CODE) as slotname,LOADING_SUMMARY.POL,LOADING_SUMMARY.POD,LOADING_SUMMARY.FPOD, "
			+ " LOADING_SUMMARY.MH40,  LOADING_SUMMARY.DH40,  LOADING_SUMMARY.RH40,  LOADING_SUMMARY.DI20,  LOADING_SUMMARY.DI40,  LOADING_SUMMARY.M20, LOADING_SUMMARY.M40,simcompanyname(LOADING_SUMMARY.mlo) as mloname, "
			+ " LOADING_SUMMARY.M45,  LOADING_SUMMARY.D20,  LOADING_SUMMARY.D40,  LOADING_SUMMARY.D45,  LOADING_SUMMARY.R20,  LOADING_SUMMARY.R40,  LOADING_SUMMARY.OOG20,  LOADING_SUMMARY.OOG40,"
			+ " LOADING_SUMMARY.RI20,LOADING_SUMMARY.Remarks ,b.bl_no,LOADING_SUMMARY.TOTAL_WEIGHT,LOADING_SUMMARY.OOG_SLOT_LOSS,"
			+ " LOADING_SUMMARY.RI40,M20+D20+R20+OOG20+RI20 teus20,M40+M45+D40+D45+OOG40+RI40+R40 teus40,(M20+D20+R20+OOG20+RI20)+2*(M40+M45+D40+D45+OOG40+RI40) total_teus,"
			+ " PORT_SEQUENCE,PORT_SEQUENCE, VOYAGE.VESSEL_ID, VOYAGE.SECTOR_ID  FROM  VOYAGE ,LOADING_SUMMARY,bill_of_lading_hdr b"
			+ " where VOYAGE.VOYAGE_ID = LOADING_SUMMARY.VOYAGE_ID  "
			+ " AND LOADING_SUMMARY.APPROVED_BY IS NOT NULL  AND B.LOADING_NO = LOADING_SUMMARY.LOADING_ID AND B.BL_NO NOT IN "
			+ "(select bl_no from singleinvoice_bl_dtl"
			+ " union select bl_no from general_invoice_bl) and b.bl_no not in (select distinct bl_no from REVENUE_COMPLETION) and LOADING_SUMMARY.BL_GENERATED in('B','T') ";

	public static String GET_DYNAMICS_EDIT_DATA = "select LOADING_SUMMARY.BILLING_TERMS,LOADING_SUMMARY.SPECIAL,LOADING_SUMMARY.SHIPMENT,LOADING_SUMMARY.VOYAGE_ID,VOYAGE.vessel_id,LOADING_SUMMARY.LOADING_ID,to_char(LOADING_SUMMARY.SAILING_DT,'dd/mm/yyyy') SAILING_DT,simcompanyname(LOADING_SUMMARY.subslot) as subslotname,simcompanyname(LOADING_SUMMARY.SLOT_CODE) as slotname,LOADING_SUMMARY.POL,LOADING_SUMMARY.POD,LOADING_SUMMARY.FPOD, "
			+ " LOADING_SUMMARY.MH40,  LOADING_SUMMARY.DH40,  LOADING_SUMMARY.RH40,  LOADING_SUMMARY.DI20,  LOADING_SUMMARY.DI40,  LOADING_SUMMARY.M20, LOADING_SUMMARY.M40,simcompanyname(LOADING_SUMMARY.mlo) as mloname, "
			+ " LOADING_SUMMARY.M45,  LOADING_SUMMARY.D20,  LOADING_SUMMARY.D40,  LOADING_SUMMARY.D45,  LOADING_SUMMARY.R20,  LOADING_SUMMARY.R40,  LOADING_SUMMARY.OOG20,  LOADING_SUMMARY.OOG40,"
			+ " LOADING_SUMMARY.RI20,LOADING_SUMMARY.Remarks ,b.bl_no,LOADING_SUMMARY.TOTAL_WEIGHT,LOADING_SUMMARY.OOG_SLOT_LOSS,"
			+ " LOADING_SUMMARY.RI40,M20+D20+R20+OOG20+RI20 teus20,M40+M45+D40+D45+OOG40+RI40+R40 teus40,(M20+D20+R20+OOG20+RI20)+2*(M40+M45+D40+D45+OOG40+RI40) total_teus,"
			+ " PORT_SEQUENCE,PORT_SEQUENCE, VOYAGE.VESSEL_ID, VOYAGE.SECTOR_ID  FROM  VOYAGE ,LOADING_SUMMARY,bill_of_lading_hdr b"
			+ " where VOYAGE.VOYAGE_ID = LOADING_SUMMARY.VOYAGE_ID "
			+ " AND LOADING_SUMMARY.APPROVED_BY IS NOT NULL  AND B.LOADING_NO = LOADING_SUMMARY.LOADING_ID AND B.BL_NO NOT IN (select bl_no from singleinvoice_bl_dtl"
			+ " union select bl_no from general_invoice_bl) and b.bl_no  in (select distinct bl_no from REVENUE_COMPLETION) and LOADING_SUMMARY.BL_GENERATED in('B','T')";

	public static String GET_DYNAMICS_VIEW_DATA = "select LOADING_SUMMARY.BILLING_TERMS,LOADING_SUMMARY.SPECIAL,LOADING_SUMMARY.SHIPMENT,LOADING_SUMMARY.VOYAGE_ID,VOYAGE.vessel_id,LOADING_SUMMARY.LOADING_ID,to_char(LOADING_SUMMARY.SAILING_DT,'dd/mm/yyyy') SAILING_DT,simcompanyname(LOADING_SUMMARY.subslot) as subslotname,simcompanyname(LOADING_SUMMARY.SLOT_CODE) as slotname,LOADING_SUMMARY.POL,LOADING_SUMMARY.POD,LOADING_SUMMARY.FPOD, "
			+ " LOADING_SUMMARY.MH40,  LOADING_SUMMARY.DH40,  LOADING_SUMMARY.RH40,  LOADING_SUMMARY.DI20,  LOADING_SUMMARY.DI40,  LOADING_SUMMARY.M20, LOADING_SUMMARY.M40,simcompanyname(LOADING_SUMMARY.mlo) as mloname, "
			+ " LOADING_SUMMARY.M45,  LOADING_SUMMARY.D20,  LOADING_SUMMARY.D40,  LOADING_SUMMARY.D45,  LOADING_SUMMARY.R20,  LOADING_SUMMARY.R40,  LOADING_SUMMARY.OOG20,  LOADING_SUMMARY.OOG40,"
			+ " LOADING_SUMMARY.RI20,LOADING_SUMMARY.Remarks ,b.bl_no,LOADING_SUMMARY.TOTAL_WEIGHT,LOADING_SUMMARY.OOG_SLOT_LOSS,"
			+ " LOADING_SUMMARY.RI40,M20+D20+R20+OOG20+RI20 teus20,M40+M45+D40+D45+OOG40+RI40+R40 teus40,(M20+D20+R20+OOG20+RI20)+2*(M40+M45+D40+D45+OOG40+RI40) total_teus,"
			+ " PORT_SEQUENCE,PORT_SEQUENCE, VOYAGE.VESSEL_ID, VOYAGE.SECTOR_ID  FROM  VOYAGE ,LOADING_SUMMARY,bill_of_lading_hdr b"
			+ " where VOYAGE.VOYAGE_ID = LOADING_SUMMARY.VOYAGE_ID "
			+ " AND LOADING_SUMMARY.APPROVED_BY IS NOT NULL  AND B.LOADING_NO = LOADING_SUMMARY.LOADING_ID AND B.BL_NO NOT IN (select bl_no from singleinvoice_bl_dtl"
			+ " union select bl_no from general_invoice_bl)  and LOADING_SUMMARY.BL_GENERATED in('B','T')";

	public static String GET_BILLING_DATA = "select a.bill_remarks,b.REVENVE_CLOSE from revenue_completion a, revenue_completion_close b where a.BL_NO=b.BL_NO and a. bl_no=?";

	public static String GET_REVENVE_DATA = "SELECT CASE WHEN MAX(REV_ID) IS NULL THEN 'RCC0001'  ELSE 'RCC'  || lpad(cast(MAX(TO_NUMBER(SUBSTR(REV_ID,4),'999999999999'))+1 as text),6,'0') END revenclose  FROM REVENUE_COMPLETION";

	public static String GET_REVENVE_EXISTS = "select count(*) from REVENUE_COMPLETION where bl_no=?";

	public static String GET_REVENVE_CLOSE_EXISTS = "select count(*) from revenue_completion_close where bl_no=?";

	public static String INSERT_REVENVE = "insert into REVENUE_COMPLETION(REV_ID,BL_NO,REMARKS,BILL_REMARKS) values(?,?,?,?)";

	public static String INSERT_REVENVE_CLOSE = "insert into revenue_completion_close (BL_NO,REVENVE_CLOSE,REMARKS,CREATED_BY,CREATED_DATE) values(?,?,?,?,now())";

	public static String UPDATE_REVENVE = "update revenue_completion set remarks=?,BILL_REMARKS=? where bl_no =?";

	public static String UPDATE_REVENVE_CLOSE = "update revenue_completion_close set REMARKS=? , REVENVE_CLOSE=?  where bl_no =?";

}
