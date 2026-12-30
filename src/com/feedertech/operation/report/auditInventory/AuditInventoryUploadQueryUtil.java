package com.feedertech.operation.report.auditInventory;

public class AuditInventoryUploadQueryUtil {

	public static String CHECK_TRANS_ENTRY = "select count(*) from BOOKING_REQUEST_DETAIL BD,BOOKING_REQUEST_HEADER BH where "
			+ " BD.BOOK_REQ_ID=BH.BOOK_REQ_ID and EX_VOYAGE=? and POL=? and POD=? " + " and  BH.VOYAGE_NO=? and GET_COMPANY(mlo) =? and "
			+ " BD.D20=? and BD.D40=? and BD.M20=? and BD.M40=?";
	
	public static String INSERT =  "INSERT INTO audit_inventory_upload( "
	+ "            dischargerotation, uaeport, originport, finalport, dischargeVessel,discharmonth, "
	+ "            dischardate, customer, shipmentterms, breakdown, laden20, laden40, "
	+ "            empty20, empty40, totalmoves, totalteus, disinvoiceno, disinvoiceamt, "
	+ "            connvoyage,connmonth, conndate, conninvoiceno, conninvoiceamt, \"time\", "
	+ "            sailingport, etapod, dwelling_time, ageing_days, final_day_storage, "
	+ "            remarks, load_submit, remarks1, uploaded_by, uploaded_dt, filename, "
	+ "            filepath,connrotation) "
	+ "    VALUES (?, ?,?, ?, ?, ?, "
	+ "            ?, ?, ?, ?, ?, ?,?, "
	+ "            ?, ?, ?, ?, ?, ?, "
	+ "            ?, ?, ?, ?, ?, "
	+ "            ?, ?, ?, ?, ?, "
	+ "            ?, ?, ?, ?, now(), ?, "
	+ "            ?,?) ";
	
	
	public static String INSERT_CONT = " INSERT INTO yard_inventory_cont("
			+ "      port_code, terminal_id, agent_code, line_code, container_no," 
            + " iso_code, designation, category, category_status, discharge_date, "
            + "discharge_rotation, vessel_name, voyage_no, return_date, current_location," 
            + "days_stored, stop_flag, stop_reason, damaged, damage_reason, "
            + "load_rotation, load_vessel, load_voyage_no, discharge_destination_port," 
            + "status, reefer, consg, leakg, out_of_list, doc_type, doc_no, "
            + "agent_bkg_refno, seal_no, contr_weight, out_of_gaug, imco, un_no," 
            + "imdg_pageno, plan_load_rotation, heavy_duty_flag, inspection_status," 
            + "vgm_weight,created_by,created_date,file_name,file_path)"
    + "VALUES (?, ?, ?, ?, ?, "
       + "     ?, ?, ?, ?, ?, "
          + "  ?, ?, ?, ?, ?, "
            + "?, ?, ?, ?, ?, "
            + "?, ?, ?, ?, "
            + "?, ?, ?, ?, ?, ?, ?," 
            + "?, ?, ?, ?, ?, ?, "
            + "?, ?, ?, ?, "
            		+ "?,?,now(),?,?)";
	
	public static String CHECK_CONTAINERS ="select count(*) from yard_inventory_cont where container_no=? and discharge_rotation=?";
	
	public static String GET_DATA="select  id,dischargerotation, uaeport, originport, finalport, dischargeVessel,discharmonth, "
	+ "            dischardate, get_company(customer) customer, shipmentterms, breakdown, laden20, laden40, "
	+ "            empty20, empty40, totalmoves, totalteus, disinvoiceno, disinvoiceamt, "
	+ "            connvoyage,connmonth, conndate, conninvoiceno, conninvoiceamt, \"time\", "
	+ "            sailingport, etapod, dwelling_time, ageing_days, final_day_storage, "
	+ "            remarks, load_submit, remarks1, uploaded_by, uploaded_dt, filename, "
	+ "            filepath,connrotation  from audit_inventory_upload where dischargerotation is not null ";
	
	public static String GET_VOYAGE="select count(*) from voyage where voyage_id=?";
	
	public static String DELETE_DATA="delete from audit_inventory_upload where id::text =?";
	
	public static String MATCHING_DATA="select id,dischargerotation, uaeport, originport, finalport, dischargeVessel,discharmonth, "
	+ "            dischardate, get_company(customer) customer, shipmentterms, breakdown, laden20, laden40, "
	+ "            empty20, empty40, totalmoves, totalteus, disinvoiceno, disinvoiceamt, "
	+ "            connvoyage,connmonth, conndate, conninvoiceno, conninvoiceamt, \"time\", "
	+ "            sailingport, etapod, dwelling_time, ageing_days, final_day_storage, "
	+ "            remarks, load_submit, remarks1, uploaded_by, uploaded_dt, filename, "
	+ "            filepath,connrotation  from yardaudit_report_generation where dischargerotation is not null  ";
	
	public static String CHECK_CONTAINER="select count(*) from trans_discharge_load where container_no||check_digit=? ";//and (curr_voyage is null or curr_voyage='')";
	
	public static String GET_DATA_CONT="select * from ( SELECT case when trans_discharge_load.container_no is not null and trans_discharge_load.container_no<>'' then 'matching' else 'pending' end as type, yard_inventory_cont.* ,case when COALESCE(voyage_port.ETA::date,current_date) =current_date then '0' else  COALESCE(voyage_port.ETA::date,current_date)-to_timestamp(discharge_date, 'dd/mm/yyyy') end as  feedays, to_char(voyage_port.ETA, 'dd/mm/yyyy hh24:mi') loaddate, null_or_empty(booking_request_header.voyage_no,trans_discharge_load.load_vessel) currvoyage  FROM yard_inventory_cont left join trans_discharge_load on trans_discharge_load.container_no||trans_discharge_load.check_digit =yard_inventory_cont.container_no left join booking_request_detail on booking_request_detail.book_dtl_id =trans_discharge_load.book_dtl_id left join booking_request_header on booking_request_detail.book_req_id =booking_request_header.book_req_id left join voyage_port on voyage_port.voyage_id =booking_request_header.voyage_no   AND from_port_id = booking_request_detail.pol  AND voyage_port.port_sequence =booking_request_detail.polseq ) a  where 1=1 ";
	
}
