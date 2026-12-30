package com.feedertech.operation.report.coprarReport;

public class CoprarReportQueryUtil {

	public static final String GETVESSELCAPACITY = "select min(avaialable) avaialable from table(fn_Vessel_Utilization( ? )) where SEQ between ? and ?";
	
	public static final String CHK_VSL_VOY_SER = "select count(*) from voyage v where voyage_id=? and vessel_id=? ";

	public final static String GET_STACK = "select code ,description from STACK_TBL where stack_active in ('Y') order by code asc";

	public final static String GET_STACK_AGENT = "select code ,description from STACK_TBL where  code in('MARSALINER','TGX','TASS') and stack_active in ('Y') ";

	public static final String CHK_VSL = "select count(*) from vessel_master  where vessel_name=? ";

	public static final String CHK_fileExist = "select count(*) from coprar_csv_details  where upper(filename)=? ";

	public static final String GET_VSL_CODE = "select vessel_code from vessel_master  where vessel_name=? ";

	public static final String get_coprar_list = " select distinct vessel as vessel,voyage_code as voyageCode from coprar_details ";

	public static final String get_coprar_csv_list = " select distinct vessel as vessel,voyage as voyageCode from coprar_csv_details ";

	public final static String INSERT_COPRAR_DETAIL = "INSERT INTO coprar_details(vessel, vessel_code, voyage, voyage_code, ex_voyage, ex_voyage_code, sender, port, operator, pol, pod, booking_id, \"number\", type, f_e, weight, prefix, container_id, dg_cl, unno, sec_lab, t_set, t_min,t_max, commodity, oh, owl, owr, olf, ola, uc_l, uc_w, uc_h, remark, spec, lost_tue, length, ishc, reefp, isdg, isoog, isunco, full_1, empty, weight_2, specrem, vgm, fdest, odest1, odest2, odest3, created_by, created_dt, filename, filepath) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now(), ?, ?); ";

	public final static String INSERT_COPRAR_CSV_DETAIL = " INSERT INTO coprar_csv_details(vessel, voyage, rotation_number, line_code, container_no, check_digit, iso_code, designation, stowage, seal_no, content_code, original_port, load_port, discharge_port, designation_port, consignee_name, weight, imco_code, un_no_of_imco, imco_code_2, un_no_of_imco_2, imco_code_3, un_no_of_imco_3, reefer_temp, unit_temp, oog_indicator, oog_cms_top, oog_cms_right, oog_cms_left, oog_cms_front, oog_cms_back, source_code, vessel_code, agent_voyage, outbount_rotation, ipt_indicator, damage_indicator, terminal_id, container_category, container_category_status, sea_air_cargo_indicator, stack_group_code, consignee_code, created_by, created_dt, filename, filepath) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now(), ?, ?); ";

	public final static String get_coprar_excel_details = " select * from coprar_details  where voyage=? ";
	
	public final static String get_coprar_CSV_excel_details = " select vm.vessel_name,split_part(voyage, '-', 2) as voyageNo,* from coprar_csv_details left join vessel_master vm on vm.vessel_code=vessel where voyage=? ";

}
