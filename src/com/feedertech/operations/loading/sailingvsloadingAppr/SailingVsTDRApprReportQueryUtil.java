package com.feedertech.operations.loading.sailingvsloadingAppr;

public class SailingVsTDRApprReportQueryUtil {
	
	public static String VIEW_LIST = " with a as ( select voyage_id,sailing_dt,pol,port_sequence,count(*) no_of_loadings,min(approved_dt) initial_approved_date,max(approved_dt) final_approved_date  from loading_summary where sailing_dt ::date>=to_date(?,'dd/mm/yyyy') and sailing_dt ::date<=to_date(?,'dd/mm/yyyy') and loading_id not in( select ref_loading_id  from correction_advise_detail  where null_or_empty(ref_loading_id)=false ) group by voyage_id,sailing_dt,pol,port_sequence order by sailing_dt ),b as ( select voyage_id,sailing_dt,pol,port_sequence,count(*) no_of_loadings,null,min(approved_dt) ca_intial_approved_date,max(approved_dt) ca_final_approved_date from loading_summary where sailing_dt ::date>=to_date(?,'dd/mm/yyyy') and sailing_dt ::date<=to_date(?,'dd/mm/yyyy') and loading_id  in( select ref_loading_id  from correction_advise_detail  where null_or_empty(ref_loading_id)=false ) group by voyage_id,sailing_dt,pol,port_sequence order by sailing_dt ) select a.voyage_id as voyage,a.sailing_dt as sailingDate,a.pol as pol,a.port_sequence as polSeq,a.no_of_loadings as noOfLoadings,coalesce(to_char(a.initial_approved_date,'DD/MM/YYYY hh24:MM'),'') as firstApprDate, coalesce(to_char(a.final_approved_date,'DD/MM/YYYY hh24:MM'),'') as lastApprDate, coalesce(to_char(ca_intial_approved_date,'DD/MM/YYYY hh24:MM'),'') as caFirstApprDate,coalesce(to_char(ca_final_approved_date,'DD/MM/YYYY hh24:MM'),'')  as caLastApprDate from a left join b using (voyage_id,sailing_dt,pol,port_sequence) order by sailing_dt,voyage ";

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


}
