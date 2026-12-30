package com.feedertech.mis.uploadreport;

public class UploadReportQueryUtil {

	public static final String ContainerNoList = "select voyage_id as id, voyage_id as text from voyage";
	public static final String POPUPLIST = "with smdtl as ( "
			+ "select slot_msg_dtl_id,slot_msg_id,mlo_shrt_name,pol,pod,fpod from slot_msg_dtl where container_no =? ), "
			+ "smcntr_dtl as( "
			+ "select smdtl.slot_msg_id,smdtl.slot_msg_dtl_id,voyage_no,mlo_shrt_name,pol,pod,fpod,to_date(to_char(created_dt,'DD/MM/YYY HH:mm'),'DD/MM/YYY HH:mm') as created_date,created_dt from slot_msg_hdr smh inner join smdtl on smh.slot_msg_id=smdtl.slot_msg_id) , "
			+ "voyage_dtl as( "
			+ "select voyage_id,string_agg( (port_sequence||' - '|| from_port_id || ' - '||rotation_no),',') as vp_rotn from voyage_port where voyage_id in (select voyage_no from smcntr_dtl) and upper(from_port_id) like '%JEA%' group by voyage_id "
			+ ") "
			+ "select smcntr_dtl.slot_msg_id,smcntr_dtl.slot_msg_dtl_id,voyage_no,vp_rotn,mlo_shrt_name,pol,pod,fpod,to_char(created_date,'dd/mm/yyyy') as created_date from smcntr_dtl inner join voyage_dtl on smcntr_dtl.voyage_no=voyage_dtl.voyage_id order by created_dt asc";	public static final String POPUPLIST1 = "select agent_voyage_number,curr_voyage,curr_vessel,load_vessel,rotation_number,curr_rotation,load_rotation,shipment_term,get_company(mlo), designation,origin_port,load_port,distination_port,pot1,pot2,pot3,to_char(created_dt,'dd/mm/yyyy') created_date  from trans_discharge_load where   (container_no||check_digit)=?";
	public static final String Date = "select to_char(created_dt,'dd/mm/yyyy') as createdDate from slot_msg_hdr hdr inner join slot_msg_dtl dtl on hdr.slot_msg_id = dtl.slot_msg_id where dtl.container_no=?";
	public static String list ="select * from vw_pending_tdl_upload ";
	public static String onloadlist="select * from vw_pending_tdl_upload ";
	

}
