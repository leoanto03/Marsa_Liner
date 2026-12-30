package com.feedertech.operations.loading.transhipmentLoadingSummary;

public class TransshipmentLoadingSummaryQueryUtil {

	public final static String GET_VESSEL = "select distinct VESSEL_CODE as id , vessel_name as text from  vessel_master where VESSEL_ACTIVE = 'Y' order by vessel_name";

	public final static String GET_VOYAGE = "select voyage_id AS id, voyage_id AS text  from voyage where vessel_id = ? order by voyage_id";

	public final static String GET_Port = " select distinct port_code as id,port_code as text from port_master where port_STATUS='Y' order by port_code ";

	// public final static String GET_Customer = " select CUST_CODE as
	// id,SHORT_NAME AS TEXT from customer_master ORDER BY CUST_CODE ASC ";

	public final static String GET_Customer = " select mlo_code as id,mlo_SHORT_NAME AS TEXT from mlo_master where mlo_code is not null and mlo_short_name is not null ORDER BY mlo_code ASC  ";

	public final static String insertSeqNo = " insert into  ts_seq_dpw_new(create_date) values(current_date)";
	
	public final static String SeqQry = "select coalesce(max(dpw_seq_no),0) as dpw_seq_no from ts_seq_dpw_new ";

	public final static String exportcsv = "select ROTATION_NO,PART_LINE_CODE,CONTAINER_NUMBER1,CHECK_DIGIT,'' ISOCODE, "
			+ "TRADE_CODE ||'/'||TRANSHIP_MODE  as TRANS_TYPE,77 as constant,POL_ORGIN,POL_LOADING,POL,FPOD,Total_Gross_100Weight Total_Gross_Weight,"
			+ "cons_cargo_ind,rotation_no from TS_DPW_EDI_MANIFEST_VIEW_NEW";
}





	// public final static String GET_Customer = " select CUST_CODE as
	// id,SHORT_NAME AS TEXT from customer_master ORDER BY CUST_CODE ASC ";


