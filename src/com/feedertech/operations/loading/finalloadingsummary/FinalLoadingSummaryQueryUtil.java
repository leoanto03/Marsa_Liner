package com.feedertech.operations.loading.finalloadingsummary;

public class FinalLoadingSummaryQueryUtil {
	public final static String activityservice = "select v.sector_id as servicecode ,sector_name as service,activity_name as activity,VESSEL_OPTR as vesselOperator,location as companyLocation,vessel_name as vesselName from voyage v,sector_master s,activity_master a,company_master m,vessel_master vm where "
			+ "v.sector_id=s.sector_code and v.ACTIVITY_CODE=a.ACTIVITY_CODE AND m.company_code=s.SEC_COMPANY_CODE and v.vessel_id=vm.vessel_code AND voyage_ID=?";

	public static String VIEW_LS_HISTORY = "SELECT * FROM VIEW_FLS_HISTORY_SUB_NEW WHERE LOADING_ID= ?";

	/**
	 * Row level audit trail for the info icon on the Final Loading Summary grid.
	 * Booking approval is not read here - approving the booking is what creates
	 * the loading row, so LS.CREATED_DT is the same instant, and
	 * BRD.APPROVED_BY holds the flag 'Y' rather than a user.
	 */
	public final static String GET_ROW_AUDIT_TRAIL = "SELECT LS.LOADING_ID AS LOADINGID, "
			+ " COALESCE(LS.BOOK_DTL_ID, '-') AS BOOKDETAILID, "
			+ " COALESCE(BL.BL_NO, '-') AS BLNO, "
			+ " TO_CHAR(BRD.CREATED_DATE, 'dd/MM/yyyy hh24:mi') AS BOOKINGCREATEDDT, "
			+ " GET_EMPNAME(BRD.CREATED_BY) AS BOOKINGCREATEDBY, "
			+ " TO_CHAR(LS.CREATED_DT, 'dd/MM/yyyy hh24:mi') AS LOADINGCREATEDDT, "
			+ " GET_EMPNAME(LS.CREATED_BY) AS LOADINGCREATEDBY, "
			+ " TO_CHAR(LS.APPROVED_DT, 'dd/MM/yyyy hh24:mi') AS LOADINGAPPROVEDDT, "
			+ " GET_EMPNAME(LS.APPROVED_BY) AS LOADINGAPPROVEDBY, "
			+ " TO_CHAR(LS.SAILING_DT, 'dd/MM/yyyy hh24:mi') AS SAILINGDT "
			+ " FROM LOADING_SUMMARY LS "
			+ " LEFT JOIN BOOKING_REQUEST_DETAIL BRD ON BRD.BOOK_DTL_ID = LS.BOOK_DTL_ID "
			+ " LEFT JOIN BILL_OF_LADING_HDR BL ON BL.LOADING_NO = LS.LOADING_ID "
			+ " WHERE LS.LOADING_ID = :loadingId ";

	public final static String sGETContainerDetails = "select smd.SLOT_MSG_DTL_ID,smd.SLOT_MSG_ID,smd.MLO_CODE,smd.mlo_shrt_name,smd.slot,smd.CONTAINER_NO,smd.SLOT_SIZE,smd.STOWAGE,WEIGHT,smd.POL,smd.POD,smd.FPOD,smd.POL_SEQ,  SIMCOMPANYNAME(smd.SLOT) as SLOT_NAME,smd.contr_type,smd.clas,smd.setting,smd.stack_type,smd.SLOT_LOSS  from slot_msg_hdr smh join  slot_msg_dtl smd on smh.slot_msg_id=smd.slot_msg_id where smh.VESSEL_ID='SAXON' and  smh.VOYAGE_NO ='SAXON-0049'  and smd.MLO_CODE ='BA1564'  and (smd.SLOT ='BA0205' or smd.SLOT is null)  and (smd.STACK_TYPE in ('') or smd.STACK_TYPE is null)  and smd.pol=(select port_iso_code from port_master where port_code like'JAL')  and smd.pod =(select port_iso_code from port_master where port_code like 'SHB') and  bill_no is null   and (smd.fpod =(select port_iso_code from port_master where port_code = 'SHB') or smd.fpod is null ) order by smd.SLOT_SIZE ";

	//public final static String sUpdateContainerQuery = "update slot_msg_dtl set bill_no = ?  where SLOT_MSG_DTL_ID in ( ? )";

	public final static String GetTransOriginalPolandPod = " select trd.pol as origianlPol,trd.fpod as origianlfpod from BOOKING_REQUEST_DETAIL brd INNER JOIN TRANSHIPMENT_REQUEST_DETAIL TRD ON  brd.TRANSHIPMENT_DTL_ID=TRD.TRANSHIPMENT_DTL_ID  where brd.BOOK_DTL_ID=  ? ";
	
	public final static String checkCompanyCode="select distinct sec_company_code from sector_master s,voyage v WHERE v.sector_id=s.SECTOR_CODE AND voyage_id=?";

	public final static String checkBillNoExist=" select count(*) from slot_msg_dtl where bill_no = ?";
	
	public final static String checkBookDtlNoExist=" select count(*) from slot_msg_dtl where book_dtl_id = ?";
	
	public static String GET_FILTERED_SLOT_MESSAGE_DTL = "select row_number() over() as serialNo,slot_msg_dtl_id as slotMessageDetailId,"
			+ "vm.VESSEL_NAME,hdr.VESSEL_ID AS vesselCode,hdr.VOYAGE_NO voyageCode,dt.POL_SEQ AS polSeqNumber,DT.mlo_code,m.mlo_name as mloName,container_no as containerNumber,"
			+ "pol,pod,fpod,weight,SLOT_SIZE,contr_type as containerType,STOWAGE,"
			+ " dt.MLO_SHRT_NAME as mloIsoCode,msm.PORT_ISO_CODE,sl.mlo_short_name as slot,ssl.mlo_short_name as subSlot,dt.stack_type as stack,CLAS,SETTING ,SLOT_LOSS as slotLoss,REMARKS,dt.modified_by as modifiedBy,dt.modified_date as modifiedDt,dt.bill_no as  blNo "
			+ " from slot_msg_dtl dt INNER JOIN slot_msg_hdr hdr  ON "
			+ " hdr.SLOT_MSG_ID=dt.SLOT_MSG_ID "
			+ " left join (select distinct * from mlo_slot_mapping) msm  on dt.MLO_SHRT_NAME=msm.mlo_iso_code and dt.SLOT=msm.SLOT_CODE and dt.pol=msm.PORT_ISO_CODE and dt.mlo_code=msm.mlo_code "
			+ " inner JOIN VESSEL_MASTER vm on  vm.VESSEL_CODE = hdr.VESSEL_ID left join mlo_master m on DT.mlo_code=m.mlo_code "
			+ " left join mlo_master sl on sl.mlo_code=dt.slot "
			+ " left join mlo_master ssl on ssl.mlo_code=dt.subslot  WHERE SLOT_MSG_DTL_ID IS NOT NULL  and slot_msg_dtl_id=? ";

	public static String GET_COUNT_TS_CONTAINER = "select count(*) from trans_discharge_load  where curr_voyage=? and book_dtl_id=? and (container_no||check_digit) not in (?) ";
	
}
