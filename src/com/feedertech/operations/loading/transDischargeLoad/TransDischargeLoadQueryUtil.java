package com.feedertech.operations.loading.transDischargeLoad;

public class TransDischargeLoadQueryUtil {

	public static final String INSERT_HDR = "INSERT INTO TRANS_DISCHARGE_LOAD_HDR " + "  ( " + "    DIS_HDR_ID,    LINE_CODE,    VOYAGE_AGENT_CODE, "
			+ "    VESSEL_NAME,    AGENT_VOYAGE_NUMBER,    PORT_CODE_DIS, " + "    EXP_ARRIVE_DATE,    ROTATION_NUMBER,    MESS_TYPE, "
			+ "    NO_OF_INSTALMENT,Created_by,created_dt,file_name,filepath " + "  ) " + "  VALUES "
			+ "  (    ?,    ?,    ?,    ?,    ?,    ?,    ?, " + "    ?,    ?,    ?,?,now(),?,?  )";

	public static String CHECK_ROTATION_NO = "select count(*) from voyage_port  where trim(from_port_id)=trim(?) and trim(ROTATION_NO)=trim(?) and trim(VOYAGE_ID)=trim(?)";

	public static String GET_ROTATION_NO = "select ROTATION_NO,PORT_SEQUENCE,PORT_SEQUENCE||'-'||FROM_PORT_ID||'('||ROTATION_NO||')' rotation,FROM_PORT_ID  from voyage_port where voyage_id=?";

	public static final String GET_SEQ = " select 'TDL'|| nextval('TRANS_DIS_LOAD_ID_SEQ')  ";

	public static final String INSERT_DTL = "INSERT INTO TRANS_DISCHARGE_LOAD " + "  ( " + "    DIS_LOAD_ID,        SHIPMENT_TERM,    STACK_USAGE, "
			+ "    MLO,    CONTAINER_NO,    CHECK_DIGIT,    ISO_CODE,    DESIGNATION,    STOWAGE,    SEAL_NO, "
			+ "    CONT_CODE,    ORIGIN_PORT,    LOAD_PORT,    POT1,    POT2,    POT3,    DISTINATION_PORT, "
			+ "    CONSIGNEE,    TOTAL_WEIGHT,    IMCO,    UNNO,    IMCO_CODE_2,    UNNO_2, "
			+ "    IMCO_CODE_3,    UNNO_3,    "
			+ "    IMCO_CODE_4,    UNNO_4, IMCO_CODE_5,    UNNO_5, IMCO_CODE_6,    UNNO_6,"
			+ "    REEFER_SET_TEMP,    UNIT_OF_TEMP,    OUT_OF_GUAGE_IND, "
			+ "    OVER_HEIGHT,    OVER_WIDTH_LEFT,    OVER_WIDTH_RIGHT,    OVER_LENGTH_FRONT, "
			+ "    OVER_LENGTH_BACK,    BILL_OF_LOADING,    SHIPPER_NAME,    SHIPPER_ADDDRESS, "
			+ "    CONSIGNEE_NAME,    CONSIGNEE_ADDRESS,    NORIFY_NAME,    NOTIFY_ADDRESS,    MASRKS_NUMER, "
			+ "    COMMODITY_DESC,    TARE_WEIGHT,    SIZE_TYPE,    CARGO_CONSIGN_WEIHT ,created_by,created_dt , "
			+ "        LINE_CODE,    VOYAGE_AGENT_CODE, " + "    VESSEL_NAME,    AGENT_VOYAGE_NUMBER,    PORT_CODE_DIS, "
			+ "    EXP_ARRIVE_DATE,    ROTATION_NUMBER,    MESS_TYPE, " + "    NO_OF_INSTALMENT, file_name,filepath  ,"
			+ " load_vessel,load_rotation,remarks,CURR_VESSEL,CURR_VOYAGE,CURR_ROTATION,payer_id,sub_slot,ts_thc_payer,mrn_no,acknowledge,Stackusg_type,"
			+ "Origin_port_iso,Load_port_iso,Pot1_iso,Pot2_iso,Pot3_iso,Destination_port_iso,Agent_name,Contact,Agent_email,book_agent, Out_of_list_control,special_remarks "
			+ ") " + "  VALUES " + "  ( "
			+ "       ?,    ?,    ?,    ?,    upper(?),    ?,    ?,    ?, " + "    ?,    ?,    ?,    ?,    ?,   ?,    ?,    ?, "
			+ "    ?,    ?,    ?,    ?,    ?,    ?,   ?,    ?, " + "    ?,  ?,?,?,?,?,? ,     ?,    ?,    ?,    ?,    ?,    ?, "
			+ "    ?,    ?,    ?,    ?,    ?,    ?,    ?,    ?, " + "    ?,    ?,    ?,    ?,    ?,    ?,?,now(),    "
			+ "    ?,    ?,    ?,    (trim(replace(?,'/','-'))),    ?,    ?, " + "    ?,    ?,    ?, ?,? , ?,?,?, ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, ?, ?,?)";

//	public static final String CHECK_CONTAINERS="select count(*) from TRANS_DISCHARGE_LOAD where CONTAINER_NO=? and VESSEL_NAME=? and AGENT_VOYAGE_NUMBER=? and CHECK_DIGIT=? and ORIGIN_PORT=? and SHIPMENT_TERM=?";
	
	public static final String CHECK_CONTAINERS="select count(*) from TRANS_DISCHARGE_LOAD where CONTAINER_NO=? and CHECK_DIGIT=? and ROTATION_NUMBER=? and line_code=? and (reversed is null or  reversed='' or reversed='N') ";
	
	public static final String CHECK_CONTAINERS_STACK_USAGE="select count(*) from TRANS_DISCHARGE_LOAD where CONTAINER_NO=? and ROTATION_NUMBER=? and (reversed is null or  reversed='' or reversed='N')  and SHIPMENT_TERM='STACKUSAGE'";
	
	public static final String CHECK_CONTAINERS_CONTAINER_MOVES="select count(*) from container_moves where container_no=? and rotation=? and line=?";

	
	public static final String GET_DATA = "SELECT Stackusg_type stackusgtype,case when SHIPMENT_TERM='STACKUSAGE' or SHIPMENT_TERM='FICY'  then load_rotation else  VOYPORT.rotation_no end as load_rotation,SHIPMENT_TERM,  STACK_USAGE, SIMCOMPANYNAME(MLO) MLO,  CONTAINER_NO,  CHECK_DIGIT, "
			+ "  ISO_CODE,  DESIGNATION,  STOWAGE,  SEAL_NO,  CONT_CODE,  ORIGIN_PORT, "
			+ "  LOAD_PORT,  POT1,  POT2,  POT3,  DISTINATION_PORT,  CONSIGNEE,  TOTAL_WEIGHT, "
			+ "  IMCO,  UNNO,  IMCO_CODE_2,  UNNO_2,  IMCO_CODE_3,  UNNO_3,IMCO_CODE_4,  UNNO_4,  IMCO_CODE_5,  UNNO_5, IMCO_CODE_6,  UNNO_6, REEFER_SET_TEMP, "
			+ "  UNIT_OF_TEMP,  OUT_OF_GUAGE_IND,  OVER_HEIGHT,  OVER_WIDTH_LEFT,  OVER_WIDTH_RIGHT,  OVER_LENGTH_FRONT, "
			+ "  OVER_LENGTH_BACK,  BILL_OF_LOADING,  SHIPPER_NAME,  SHIPPER_ADDDRESS,  CONSIGNEE_NAME,  CONSIGNEE_ADDRESS, "
			+ "  NORIFY_NAME,  NOTIFY_ADDRESS,  MASRKS_NUMER,  COMMODITY_DESC,  TARE_WEIGHT,  SIZE_TYPE,  CARGO_CONSIGN_WEIHT, "
			+ "  CREATED_DT,  CREATED_BY,  VOYAGE_AGENT_CODE,  VESSEL_NAME,  AGENT_VOYAGE_NUMBER,  PORT_CODE_DIS,  EXP_ARRIVE_DATE, "
			+ "  ROTATION_NUMBER,  MESS_TYPE,  NO_OF_INSTALMENT,  FILE_NAME,  FILEPATH,  DIS_LOAD_ID,  LINE_CODE,  BOOK_DTL_ID, "
			+ "  CURR_VOYAGE,  LOAD_VESSEL,     STACK_USAGE_ID,  REMARKS,  CURR_ROTATION,  MODIFIED_BY,  MODIFIED_DATE, "
			+ "  CURR_VESSEL,  CURR_PORTSEQ, case when PAYER_ID is null or PAYER_ID ='' then '' else SIMPAYERNAME(PAYER_ID) end PAYER_ID, "
			+ " case when SUB_SLOT is null or SUB_SLOT ='' then '' else SIMCOMPANYNAME(SUB_SLOT) end  SUB_SLOT FROM TRANS_DISCHARGE_LOAD  "
			+ "       LEFT JOIN (SELECT av.port_sequence, "
			+ "                                 av.from_port_id, "
			+ "                                 av.rotation_no, "
			+ "                                 av.eta, "
			+ "                                 av.voyage_id "
			+ "                          FROM   voyage_port av "
			+ "                                 INNER JOIN (SELECT Min(port_sequence) "
			+ "                                                    Port_sequence, "
			+ "                                                    voyage_id, "
			+ "                                                    from_port_id "
			+ "                                             FROM   voyage_port "
			+ "                                             GROUP  BY from_port_id, "
			+ "                                                       voyage_id) bv "
			+ "                                         ON bv.voyage_id = av.voyage_id "
			+ "                                            AND "
			+ "                                 av.from_port_id = bv.from_port_id "
			+ "                                            AND "
			+ "                                 av.port_sequence = bv.port_sequence) "
			+ "                         VOYPORT "
			+ "                      ON VOYPORT.voyage_id = curr_voyage "
			+ "                         AND from_port_id = trans_discharge_load.pot1 "
			+ "                         AND VOYPORT.rotation_no IS NOT NULL  where VESSEL_NAME is not null  ";
	
	
	public static final String GET_DATA_NEW = "SELECT    Stackusg_type stackusgtype,case when SHIPMENT_TERM='STACKUSAGE' or SHIPMENT_TERM='FICY'  then load_rotation else  VOYPORT.rotation_no end as load_rotation,SHIPMENT_TERM,  STACK_USAGE, SIMCOMPANYNAME(MLO) MLO,  CONTAINER_NO,  CHECK_DIGIT,"
			+"						  ISO_CODE,  DESIGNATION,  STOWAGE,  SEAL_NO,  CONT_CODE,  ORIGIN_PORT,  "
			+"						  LOAD_PORT,  POT1,  POT2,  POT3,  DISTINATION_PORT,  CONSIGNEE,  TOTAL_WEIGHT,  "
			+"						  IMCO,  UNNO,  IMCO_CODE_2,  UNNO_2,  IMCO_CODE_3,  UNNO_3, IMCO_CODE_4,  UNNO_4,  IMCO_CODE_5,  UNNO_5,IMCO_CODE_6,  UNNO_6, REEFER_SET_TEMP,  "
			+"						  UNIT_OF_TEMP,  OUT_OF_GUAGE_IND,  OVER_HEIGHT,  OVER_WIDTH_LEFT,  OVER_WIDTH_RIGHT,  OVER_LENGTH_FRONT,  "
			+"						  OVER_LENGTH_BACK,  BILL_OF_LOADING,  SHIPPER_NAME,  SHIPPER_ADDDRESS,  CONSIGNEE_NAME,  CONSIGNEE_ADDRESS,  "
			+"						  NORIFY_NAME,  NOTIFY_ADDRESS,  MASRKS_NUMER,  COMMODITY_DESC,  TARE_WEIGHT,  SIZE_TYPE,  CARGO_CONSIGN_WEIHT,  "
			+"						  CREATED_DT,  CREATED_BY,  VOYAGE_AGENT_CODE,  VESSEL_NAME,  AGENT_VOYAGE_NUMBER,  PORT_CODE_DIS,  EXP_ARRIVE_DATE,  "
			+"						  ROTATION_NUMBER,  MESS_TYPE,  NO_OF_INSTALMENT,  FILE_NAME,  FILEPATH,  DIS_LOAD_ID,  LINE_CODE,  BOOK_DTL_ID,  "
			+"						  CURR_VOYAGE,  LOAD_VESSEL,     STACK_USAGE_ID,  REMARKS,  CURR_ROTATION,  MODIFIED_BY,  MODIFIED_DATE,  "
			+"						  CURR_VESSEL,  CURR_PORTSEQ, case when PAYER_ID is null or PAYER_ID ='' then '' else SIMPAYERNAME(PAYER_ID) end PAYER_ID, "
			+"						  case when coalesce(date_part('day',age(to_date(customer_trans_discharge_load.exp_arrive_date,'dd-MON-yyyy') ,created_dt )) ,0):: numeric <= 1:: numeric then 'red' else case when coalesce(date_part('day',age(to_date(customer_trans_discharge_load.exp_arrive_date,'dd-MON-yyyy') ,created_dt )) ,0) :: numeric > 1:: numeric and coalesce(date_part('day',age(to_date(customer_trans_discharge_load.exp_arrive_date,'dd-MON-yyyy') ,created_dt )) ,0)  :: numeric  <= 2:: numeric then 'orange' else case when coalesce(date_part('day',age(to_date(customer_trans_discharge_load.exp_arrive_date,'dd-MON-yyyy') ,created_dt )) ,0) :: numeric > 2:: numeric and coalesce(date_part('day',age(to_date(customer_trans_discharge_load.exp_arrive_date,'dd-MON-yyyy') ,created_dt )) ,0) :: numeric >= 3:: numeric then 'green' else 'BLUE' end end end as color, "
			+"						 case when SUB_SLOT is null or SUB_SLOT ='' then '' else SIMCOMPANYNAME(SUB_SLOT) end  SUB_SLOT FROM customer_trans_discharge_load   "
			+"						       LEFT JOIN (SELECT av.port_sequence,  "
			+"						                                 av.from_port_id,  "
			+"						                                 av.rotation_no,  "
			+"						                                 av.eta,  "
			+"						                                 av.voyage_id  "
			+"						                          FROM   voyage_port av  "
			+"						                                 INNER JOIN (SELECT Min(port_sequence)  "
			+"						                                                    Port_sequence,  "
			+"						                                                    voyage_id,  "
			+"						                                                    from_port_id  "
			+"						                                             FROM   voyage_port  "
			+"						                                             GROUP  BY from_port_id,  "
			+"						                                                       voyage_id) bv  "
			+"						                                         ON bv.voyage_id = av.voyage_id  "
			+"						                                            AND  "
			+"						                                 av.from_port_id = bv.from_port_id  "
			+"						                                            AND  "
			+"						                                 av.port_sequence = bv.port_sequence)  "
			+"						                         VOYPORT  "
			+"						                      ON VOYPORT.voyage_id = curr_voyage  "
			+"						                         AND from_port_id = customer_trans_discharge_load.pot1  "
			+"						                         AND VOYPORT.rotation_no IS NOT NULL  where VESSEL_NAME is not null  ";
	

	public static final String DELETE_CONTAINERS = "DELETE FROM  TRANS_DISCHARGE_LOAD WHERE DIS_LOAD_ID=?";
	
	public static final String GET_LOADING ="Select count(*) from loading_summary where book_dtl_id in (select book_dtl_id from TRANS_DISCHARGE_LOAD WHERE DIS_LOAD_ID=?)";
	
	public static final String DELETE_BOOKING ="delete from booking_request_detail where book_dtl_id in (select book_dtl_id from TRANS_DISCHARGE_LOAD WHERE DIS_LOAD_ID=?)";
	
	public static final String DELETE_STACK ="delete from STACK_USAGE where stack_usage_id in (select stack_usage_id from TRANS_DISCHARGE_LOAD WHERE DIS_LOAD_ID=?)";
	
	
	public static final String GET_FLAG="select trans_flag,TRANSHIPMENT_DTL_ID,flag from BOOKING_REQUEST_DETAIL where book_dtl_id in (select book_dtl_id from TRANS_DISCHARGE_LOAD WHERE DIS_LOAD_ID=?)";
	
	
	
	public static final String CHECK_CURR = "select count(*) countdata from  TRANS_DISCHARGE_LOAD WHERE DIS_LOAD_ID=? and (book_dtl_id is not null or  stack_usage_id is not null)";

	public static final String GET_MLO_CODE = "select mlo_code from mlo_master where mlo_short_name like  ?";

	public static final String getslotcode = "select mlo_code from mlo_master where mlo_short_name = ?  and IS_SUB_SLOT='Y'";

	public static final String getMlocode = "select mlo_code from mlo_master where mlo_short_name = ?";

	public static final String getmlobabli = "select  mlo_code from mlo_slot_mapping where MLO_ISO_CODE = ? and PORT_ISO_CODE=? and SLOT_CODE = GET_COMPANY_CODE(?) ";

	public static final String getMloPortSlotList = " select mlo_code as mloCode,PORT_ISO_CODE as portIsoCode,MLO_ISO_CODE as mloIsoCode,get_company(slot_code) as slot  from mlo_slot_mapping ";

	public static final String UPDATE_SUMMARY = "UPDATE TRANS_DISCHARGE_LOAD SET  CURR_VOYAGE=?,curr_vessel=?,curr_rotation=?,modified_by=?,modified_date=now(),BOOK_DTL_ID=?,curr_portseq=? ";

	public static final String GET_BOOKING_DETAIL = "select  BD.BOOK_DTL_ID from BOOKING_REQUEST_DETAIL BD,BOOKING_REQUEST_HEADER BH "
			+ " where BD.BOOK_REQ_ID=BH.BOOK_REQ_ID and BD.SHIPMENT='CY/FO' and "
			+ " POL=? and POD=? and FPOD=? and BD.POLSEQ=? and BD.D20=? and BD.D40=?"
			+ " and BD.M20=? and BD.M40=? and BH.VOYAGE_NO=? and   BD.r20=? "
			+ "and  BD.r40=? and  BD.oog20=? and  BD.oog40=? and  BD.ri20=? and  BD.ri40=? and mlo=? ";

	public static final String FIND_PORT_COUNTRY = " select  ''''|| (select listagg(column_value, ''',''') within group (order by column_value) from  table(coll_names)) || '''' countryname  from"
			+ " ("
			+ " select collect(distinct c.country_name) as coll_names from port_master  p "
			+ " INNER join COUNTRY_MASTER c on p.country_id=c.country_id " + " where port_code in (";

	public static final String GET_CUST_EMAIL = "select array_to_string(array_agg(email), ',') as MLO_FINANCE_EMAIL  from email_bank_service where sector_code in ";

	public static final String FIND_PAYER = "Select payer_code from payer_master where payer_short_name=?";
	
	public static final String GET_COUNT_TRANS="select count(*) countdata from booking_request_header,booking_request_detail,transhipment_request_detail where "
			+ " booking_request_detail.book_req_id=booking_request_header.book_req_id and (transhipment_request_detail.booking_req_dtl_id=booking_request_detail.book_dtl_id or transhipment_request_detail.transhipment_dtl_id=booking_request_detail.transhipment_dtl_id) and transhipment_request_detail.pol=? and booking_request_header.voyage_no=? "
			+ "  and booking_request_detail.mlo=? and booking_request_detail.pol=? and booking_request_detail.pod=? and booking_request_detail.fpod =? and (upper(booking_request_header.vessel_id)=upper(?) or booking_request_header.vessel_id in (select vessel_code from vessel_master where upper(vessel_name)=upper(?))) and null_or_empty(sub_slot,'BA1000')=null_or_empty(?,'BA1000')";
	public static final String GET_ROTATION_EXIST="select count(*) countdata from booking_request_detail,booking_request_header,transhipment_request_header,transhipment_request_detail,voyage_port "
			+ " where booking_request_detail.transhipment_dtl_id=transhipment_request_detail.transhipment_dtl_id "
			+ " and transhipment_request_header.book_req_id=transhipment_request_detail.book_req_id and "
			+ " booking_request_header.book_req_id=booking_request_detail.book_req_id  and  booking_request_header.voyage_no= voyage_port.VOYAGE_ID AND voyage_port.ROTATION_NO=? AND FROM_PORT_ID=? "
			+ " AND transhipment_request_header.voyage_no=? and transhipment_request_detail.POL=? AND "
			+ "  transhipment_request_detail.MLO=? AND transhipment_request_detail.FPOD=?";
	
	public static final String CHECK_BL="select distinct AGENT_VOYAGE_NUMBER,shipment_term from trans_discharge_load where  BILL_OF_LOADING =?  ";
	
	public static final String CHECK_SLOT_MSG="select replace(container_no, ' ', '') container_no,contr_type,slot_size from slot_msg_dtl,slot_msg_hdr where slot_msg_hdr.slot_msg_id =slot_msg_dtl.slot_msg_id and voyage_no=? and pol=? and pod=? and fpod=? and mlo_code=? ";
	
	public static final String INSERT_DTL_NEW = "INSERT INTO customer_trans_discharge_load " + "  ( " + "    DIS_LOAD_ID,        SHIPMENT_TERM,    STACK_USAGE, "
			+ "    MLO,    CONTAINER_NO,    CHECK_DIGIT,    ISO_CODE,    DESIGNATION,    STOWAGE,    SEAL_NO, "
			+ "    CONT_CODE,    ORIGIN_PORT,    LOAD_PORT,    POT1,    POT2,    POT3,    DISTINATION_PORT, "
			+ "    CONSIGNEE,    TOTAL_WEIGHT,    IMCO,    UNNO,    IMCO_CODE_2,    UNNO_2, "
			+ "    IMCO_CODE_3,    UNNO_3, IMCO_CODE_4,    UNNO_4, IMCO_CODE_5,    UNNO_5, IMCO_CODE_6,    UNNO_6,   REEFER_SET_TEMP,    UNIT_OF_TEMP,    OUT_OF_GUAGE_IND, "
			+ "    OVER_HEIGHT,    OVER_WIDTH_LEFT,    OVER_WIDTH_RIGHT,    OVER_LENGTH_FRONT, "
			+ "    OVER_LENGTH_BACK,    BILL_OF_LOADING,    SHIPPER_NAME,    SHIPPER_ADDDRESS, "
			+ "    CONSIGNEE_NAME,    CONSIGNEE_ADDRESS,    NORIFY_NAME,    NOTIFY_ADDRESS,    MASRKS_NUMER, "
			+ "    COMMODITY_DESC,    TARE_WEIGHT,    SIZE_TYPE,    CARGO_CONSIGN_WEIHT ,created_by,created_dt , "
			+ "        LINE_CODE,    VOYAGE_AGENT_CODE, " + "    VESSEL_NAME,    AGENT_VOYAGE_NUMBER,    PORT_CODE_DIS, "
			+ "    EXP_ARRIVE_DATE,    ROTATION_NUMBER,    MESS_TYPE, " + "    NO_OF_INSTALMENT, file_name,filepath  ,"
			+ " load_vessel,load_rotation,remarks,CURR_VESSEL,CURR_VOYAGE,CURR_ROTATION,payer_id,sub_slot,ts_thc_payer,mrn_no,acknowledge,Stackusg_type,"
			+ "Origin_port_iso,Load_port_iso,Pot1_iso,Pot2_iso,Pot3_iso,Destination_port_iso,Agent_name,Contact,Agent_email,book_agent, Out_of_list_control,special_remarks "  
			+ "  ) " + "  VALUES " + "  ( "
			+ "       ?,    ?,    ?,    ?,    ?,    ?,    ?,    ?, " + "    ?,    ?,    ?,    ?,    ?,   ?,    ?,    ?, "
			+ "    ?,    ?,    ?,    ?,    ?,    ?,   ?,    ?, " + "    ?,       ?,?,?,?,?,? ,    ?,    ?,    ?,    ?,    ?,    ?, "
			+ "    ?,    ?,    ?,    ?,    ?,    ?,    ?,    ?, " + "    ?,    ?,    ?,    ?,    ?,    ?,?,now(),    "
			+ "    ?,    ?,    ?,    ?,    ?,    ?, " + "    ?,    ?,    ?, ?,? , ?,?,?, ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static final String CUSTOMER_CHECK_CONTAINERS="select count(*) from customer_trans_discharge_load where CONTAINER_NO=? and VESSEL_NAME=? and AGENT_VOYAGE_NUMBER=? and CHECK_DIGIT=? and ORIGIN_PORT=? and SHIPMENT_TERM=? and LINE_CODE=?";
	
	public static final String CUSTOMER_CHECK_CONTAINERS_STACK_USAGE="select count(*) from customer_trans_discharge_load where CONTAINER_NO=? and ROTATION_NUMBER=? and LINE_CODE=? AND (reversed is null or  reversed='' or reversed='N')  and SHIPMENT_TERM='STACKUSAGE'";

	public static final String GET_DATA_NEW_BY_CUSTOMER = "SELECT Stackusg_type stackusgtype,case when SHIPMENT_TERM='STACKUSAGE' or SHIPMENT_TERM='FICY'  then load_rotation else  VOYPORT.rotation_no end as load_rotation,SHIPMENT_TERM,  STACK_USAGE, SIMCOMPANYNAME(MLO) MLO,  CONTAINER_NO,  CHECK_DIGIT,  "
			+"			  ISO_CODE,  DESIGNATION,  STOWAGE,  SEAL_NO,  CONT_CODE,  ORIGIN_PORT,  "
			+"			  LOAD_PORT,  POT1,  POT2,  POT3,  DISTINATION_PORT,  CONSIGNEE,  TOTAL_WEIGHT,  "
			+"			  IMCO,  UNNO,  IMCO_CODE_2,  UNNO_2,  IMCO_CODE_3,  UNNO_3,IMCO_CODE_4,  UNNO_4,  IMCO_CODE_5,  UNNO_5,IMCO_CODE_6,  UNNO_6,  REEFER_SET_TEMP,  "
			+"			  UNIT_OF_TEMP,  OUT_OF_GUAGE_IND,  OVER_HEIGHT,  OVER_WIDTH_LEFT,  OVER_WIDTH_RIGHT,  OVER_LENGTH_FRONT,  "
			+"			  OVER_LENGTH_BACK,  BILL_OF_LOADING,  SHIPPER_NAME,  SHIPPER_ADDDRESS,  CONSIGNEE_NAME,  CONSIGNEE_ADDRESS,  "
			+"			  NORIFY_NAME,  NOTIFY_ADDRESS,  MASRKS_NUMER,  COMMODITY_DESC,  TARE_WEIGHT,  SIZE_TYPE,  CARGO_CONSIGN_WEIHT,  "
			+"			  CREATED_DT,  CREATED_BY,  VOYAGE_AGENT_CODE,  VESSEL_NAME,  AGENT_VOYAGE_NUMBER,  PORT_CODE_DIS,  EXP_ARRIVE_DATE,  "
			+"			  ROTATION_NUMBER,  MESS_TYPE,  NO_OF_INSTALMENT,  FILE_NAME,  FILEPATH,  DIS_LOAD_ID,  LINE_CODE,  BOOK_DTL_ID,  "
			+"			  CURR_VOYAGE,  LOAD_VESSEL,     STACK_USAGE_ID,  REMARKS,  CURR_ROTATION,  MODIFIED_BY,  MODIFIED_DATE,  "
			+"			  CURR_VESSEL,  CURR_PORTSEQ, case when PAYER_ID is null or PAYER_ID ='' then '' else SIMPAYERNAME(PAYER_ID) end PAYER_ID, "
			+"			  case when coalesce(date_part('day',age(created_dt,to_date(customer_trans_discharge_load.exp_arrive_date,'dd-MON-yyyy')  )) ,0):: numeric <= 1:: numeric then 'red' else case when coalesce(date_part('day',age(created_dt,to_date(customer_trans_discharge_load.exp_arrive_date,'dd-MON-yyyy')  )) ,0) :: numeric > 1:: numeric and coalesce(date_part('day',age(created_dt,to_date(customer_trans_discharge_load.exp_arrive_date,'dd-MON-yyyy')  )) ,0) :: numeric  <= 2:: numeric then 'orange' else case when coalesce(date_part('day',age(created_dt,to_date(customer_trans_discharge_load.exp_arrive_date,'dd-MON-yyyy')  )) ,0) :: numeric > 2:: numeric and coalesce(date_part('day',age(created_dt,to_date(customer_trans_discharge_load.exp_arrive_date,'dd-MON-yyyy')  )) ,0) :: numeric >= 3:: numeric then 'green' else 'BLUE' end end end as color, "
			+"			 case when SUB_SLOT is null or SUB_SLOT ='' then '' else SIMCOMPANYNAME(SUB_SLOT) end  SUB_SLOT FROM customer_trans_discharge_load   "
			+"			       LEFT JOIN (SELECT av.port_sequence,  "
			+"			                                 av.from_port_id,  "
			+"			                                 av.rotation_no,  "
			+"			                                 av.eta,  "
			+"			                                 av.voyage_id  "
			+"			                          FROM   voyage_port av  "
			+"			                                 INNER JOIN (SELECT Min(port_sequence)  "
			+"			                                                    Port_sequence,  "
			+"			                                                    voyage_id,  "
			+"			                                                    from_port_id  "
			+"			                                             FROM   voyage_port  "
			+"			                                             GROUP  BY from_port_id,  "
			+"			                                                       voyage_id) bv  "
			+"			                                         ON bv.voyage_id = av.voyage_id  "
			+"			                                            AND  "
			+"			                                 av.from_port_id = bv.from_port_id  "
			+"			                                            AND  "
			+"			                                 av.port_sequence = bv.port_sequence)  "
			+"			                         VOYPORT  "
			+"			                      ON VOYPORT.voyage_id = curr_voyage  "
			+"			                         AND from_port_id = customer_trans_discharge_load.pot1  "
			+"			                         AND VOYPORT.rotation_no IS NOT NULL  where VESSEL_NAME is not null  and customer_trans_discharge_load.created_by=? ";


	/*public static final String GET_COUNT_TRANS_WTH_CNT="with t1 as (select dtl.ex_voyage,dtl.pol,dtl.pod,dtl.fpod,dtl.mlo,tdl.pol as tpol from booking_request_header hdr,booking_request_detail dtl,transhipment_request_detail tdl where dtl.book_req_id=hdr.book_req_id and (tdl.booking_req_dtl_id=dtl.book_dtl_id or tdl.transhipment_dtl_id=dtl.transhipment_dtl_id) and tdl.pol=? and hdr.voyage_no=? and dtl.mlo=? and dtl.pol=? and dtl.pod=? and dtl.fpod =? and (hdr.vessel_id=? or hdr.vessel_id in (select vessel_code from vessel_master where vessel_name=?)) and null_or_empty(sub_slot,'BA1000')=null_or_empty(?,'BA1000')) "
			+ "select count(*) countdata from booking_request_header,booking_request_detail where booking_request_detail.book_req_id=booking_request_header.book_req_id and booking_request_header.voyage_no= t1.ex_voyage and booking_request_detail.mlo= t1.mlo and booking_request_detail.pod=t1.tpol and booking_request_detail.pod=t1.pol and booking_request_detail.fpod = fpod and booking_request_detail.m20 >= ? and booking_request_detail.m40 >= ? and booking_request_detail.m45 >= ? and booking_request_detail.d20 >= ? and booking_request_detail.d40 >= ? and booking_request_detail.d45 >= ?";
	*/
	
	public static final String GET_COUNT_TRANS_WTH_CNT="select count(*) countdata from booking_request_header,booking_request_detail,transhipment_request_detail where "
			+ " booking_request_detail.book_req_id=booking_request_header.book_req_id and (transhipment_request_detail.booking_req_dtl_id=booking_request_detail.book_dtl_id or transhipment_request_detail.transhipment_dtl_id=booking_request_detail.transhipment_dtl_id) and transhipment_request_detail.pol=? and booking_request_header.voyage_no=? "
			+ "  and booking_request_detail.mlo=? and booking_request_detail.pol=? and booking_request_detail.pod=? and booking_request_detail.fpod =? and (booking_request_header.vessel_id=UPPER(?) or booking_request_header.vessel_id in (select vessel_code from vessel_master where vessel_name =upper(?))) and null_or_empty(sub_slot,'BA1000')=null_or_empty(?,'BA1000') "
			+ "  and booking_request_detail.m20 >= ? and booking_request_detail.m40 >= ? and booking_request_detail.m45 >= ? and (booking_request_detail.d20+booking_request_detail.r20+booking_request_detail.flexi_20) >= ? and "
			+ " (booking_request_detail.d40+booking_request_detail.r40+booking_request_detail.flexi_40) >= ? and booking_request_detail.d45 >= ? and booking_request_detail.oog20>=? and booking_request_detail.oog40>=? ";

	public static final String GET_COUNT_TRANS_WTH_CNT_LOADING = "select count(*) countdata from loading_summary ,booking_request_detail,transhipment_request_detail where  booking_request_detail.book_dtl_id=loading_summary.book_dtl_id "
			+ " and (transhipment_request_detail.booking_req_dtl_id=booking_request_detail.book_dtl_id or transhipment_request_detail.transhipment_dtl_id=booking_request_detail.transhipment_dtl_id)  "
			+ " and transhipment_request_detail.pol=? and loading_summary.voyage_id=?   and loading_summary.mlo=?  "
			+ " and loading_summary.pol=? and loading_summary.pod=? and loading_summary.fpod =?   "
			+ " and null_or_empty(transhipment_request_detail.sub_slot,'BA1000')=null_or_empty(?,'BA1000')   and loading_summary.m20 >= ? and loading_summary.m40 >= ? and loading_summary.m45 >= ? and (loading_summary.d20+loading_summary.r20+loading_summary.flexi_20) >= ? "
			+ " and  (loading_summary.d40+loading_summary.r40+loading_summary.flexi_40 ) >= ? and loading_summary.d45 >= ? and loading_summary.oog20>=? and loading_summary.oog40>=?  ";
	
	public static final String GET_COUNT_TRANS_WTH_CNT_LOADING_BUNDLE = "select count(*) countdata from loading_summary l inner join booking_request_detail brd on brd.book_dtl_id=l.book_dtl_id  inner join  transhipment_request_detail trd on "
			+ "(trd.booking_req_dtl_id=brd.book_dtl_id or trd.transhipment_dtl_id=brd.transhipment_dtl_id) left join bill_of_lading_hdr bl on bl.loading_no=l.loading_id inner join slot_msg_dtl sd on (sd.bill_no=bl.bl_no or sd.book_dtl_id=brd.book_dtl_id ) "
			+ "where     replace(upper(sd.container_no),' ' ,'') in (select unnest(string_to_array(replace(upper(?),' ' ,''), ','))) and trd.pol=? and l.voyage_id=?   and l.mlo=?   and l.pol=? and l.pod=? and l.fpod =? "
			+ "   and null_or_empty(trd.sub_slot,'BA1000')=null_or_empty(?,'BA1000') ";
	
	
	public static final String INSERT_CONTAINER_MOVE="INSERT INTO container_moves(" + 
			"            container_no, agent_code, line, size, activity_type, cont_type, " + 
			"            date, \"time\", activity_log, rotation, vessel, voyage, pod, cargo," + 
			"            pol, stowage, seal, fpod, booking_no, terminal, damage, weight, " + 
			"            filename, filepath, created_by, created_date) " + 
			"    VALUES ( ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " + 
			"            ?, ?, ?, now())";
	//public static final String GET_CONTAINER_MOVE="select distinct container_no, agent_code, line, size, activity_type, cont_type,date, \"time\", activity_log, rotation, vessel, voyage, pod, cargo,pol, stowage, seal, fpod, booking_no, terminal, damage, weight,coalesce(GET_EMPNAME(created_by),'') created_by, to_char(coalesce(created_date),'dd/MM/YYYY') created_date,created_date as createdDt  from container_moves where 1=1 ";
	
	public static final String GET_CONTAINER_MOVE= "with t as ( " + 
			"			select container_no, agent_code, line, activity_type,date, time, activity_log, rotation, vessel, voyage, pod, cargo,pol, stowage, seal, " + 
			"			fpod, booking_no, terminal, damage, weight,coalesce(GET_EMPNAME(created_by),'') created_by, " + 
			"			to_char(coalesce(created_date),'dd/MM/YYYY') created_date,created_date as createdDt,CASE " + 
			"			WHEN substring(container_moves.size::text, 0, 2) = '2'::text THEN '20'::text " + 
			"			WHEN substring(container_moves.size::text, 0, 2) = '4'::text THEN '40'::text " + 
			"			WHEN substring(container_moves.size::text, 0, 2) = '9'::text THEN '45'::text " + 
			"			WHEN substring(container_moves.size::text, 0, 2) = 'L'::text THEN '45'::text " + 
			"			ELSE container_moves.size::text END AS size, " + 
			"			CASE " + 
			"			WHEN container_moves.cont_type::text = 'T'::text THEN 'FULL'::text " + 
			"			WHEN container_moves.cont_type::text = 'F'::text THEN 'FULL'::text " + 
			"			WHEN container_moves.cont_type::text = 'E'::text THEN 'FULL'::text " + 
			"			WHEN container_moves.cont_type::text = 'M'::text THEN 'MT'::text " + 
			"			ELSE 'UN'::text " + 
			"			END AS cont_type, " + 
			"			substring(date,1,2) as yr,substring(date,3,2) as month,substring(date,5,2) as dt, " + 
			/*"			--concat('20',substring(date,1,2) ,'/', substring(date,3,2) ,'/', substring(date,5,2) )::date dt1,  " + */
			"			case when activity_type::text='LOAD'::text and null_or_empty(date)=false then concat('20',substring(date,1,2) ,'/', substring(date,3,2) ,'/', substring(date,5,2) )::date end as loaddt  " + 
			"			from container_moves where 1=1  and " + 
			"			activity_type like any(array['%LOAD%']) and (substring(upper(line),0,4)='MARSALINER' or substring(upper(line),0,4)='TGX' or substring(upper(line),0,4)='TASS') " + 
			"			order by container_no ,created_date desc " + 
			"		) " + 
			"			,t1 as( " + 
			"			select container_no, agent_code, line, activity_type,date, time, activity_log, rotation, vessel, voyage, pod, cargo,pol, stowage, seal, " + 
			"			fpod, booking_no, terminal, damage, weight,coalesce(GET_EMPNAME(created_by),'') created_by, " + 
			"			to_char(coalesce(created_date),'dd/MM/YYYY') created_date,created_date as createdDt,CASE " + 
			"			WHEN substring(container_moves.size::text, 0, 2) = '2'::text THEN '20'::text " + 
			"			WHEN substring(container_moves.size::text, 0, 2) = '4'::text THEN '40'::text " + 
			"			WHEN substring(container_moves.size::text, 0, 2) = '9'::text THEN '45'::text " + 
			"			WHEN substring(container_moves.size::text, 0, 2) = 'L'::text THEN '45'::text " + 
			"			ELSE container_moves.size::text END AS size, " + 
			"			CASE " + 
			"			WHEN container_moves.cont_type::text = 'T'::text THEN 'FULL'::text " + 
			"			WHEN container_moves.cont_type::text = 'F'::text THEN 'FULL'::text " + 
			"			WHEN container_moves.cont_type::text = 'E'::text THEN 'FULL'::text " + 
			"			WHEN container_moves.cont_type::text = 'M'::text THEN 'MT'::text " + 
			"			ELSE 'UN'::text " + 
			"			END AS cont_type, " + 
			"			substring(date,1,2) as yr,substring(date,3,2) as month,substring(date,5,2) as dt, " + 
			/*"			--concat('20',substring(date,1,2) ,'/', substring(date,3,2) ,'/', substring(date,5,2) )::date dt1,  " + */
			"			case when activity_type::text='DISCH'::text and null_or_empty(date)=false then concat('20',substring(date,1,2) ,'/', substring(date,3,2) ,'/', substring(date,5,2) )::date end as dischdt " + 
			"			from container_moves where 1=1  and " + 
			"			activity_type like any(array['%DISCH%']) and (substring(upper(line),0,4)='MARSALINER' or substring(upper(line),0,4)='TGX' or substring(upper(line),0,4)='TASS') " + 
			"			order by container_no ,created_date desc " + 
			"			) " + 
			"			,t2 as( " + 
			"			select simcompanyname(tdl.mlo) as mlo,tdl.shipment_term,t.loaddt,t1.* from t " + 
			"			join t1 on t.container_no=t1.container_no and t.weight =t1.weight " + 
			"			left join trans_discharge_load tdl on tdl.container_no || tdl.check_digit = t1.container_no and tdl.line_code = substring(t1.line,0,4) and tdl.rotation_number=t1.rotation " + 
			" " + 
			"			 " + 
			"			) " + 
			"			,res as ( " + 
			"			select mlo,shipment_term,container_no, cont_type,size,weight, max(dischdt) dischdt " + 
			"			,coalesce((LEAD (max(loaddt), 1) OVER (PARTITION BY container_no,weight ORDER BY weight)),max(loaddt)) AS loadt_dt, (coalesce((LEAD (max(loaddt), 1) OVER (PARTITION BY container_no,weight,line ORDER BY weight)),max(loaddt)) - max(dischdt)) + 1 as diff, (coalesce((LEAD (max(loaddt), 1) OVER (PARTITION BY container_no,weight ORDER BY weight)),max(loaddt)) - max(dischdt)) - 9 as prodt, " + 
			"			coalesce(case when size='20' and ((coalesce((LEAD (max(loaddt), 1) OVER (PARTITION BY container_no,weight ORDER BY weight)),max(loaddt)) - max(dischdt)) - 9) >=1 then ((coalesce((LEAD (max(loaddt), 1) OVER (PARTITION BY container_no,weight ORDER BY weight)),max(loaddt)) - max(dischdt)) - 9) * 12 " + 
			"			when size='40' and ((coalesce((LEAD (max(loaddt), 1) OVER (PARTITION BY container_no,weight ORDER BY weight)),max(loaddt)) - max(dischdt)) - 9) >=1 then ((coalesce((LEAD (max(loaddt), 1) OVER (PARTITION BY container_no,weight ORDER BY weight)),max(loaddt)) - max(dischdt)) - 9) * 24 " + 
			"			when size='45' and ((coalesce((LEAD (max(loaddt), 1) OVER (PARTITION BY container_no,weight ORDER BY weight)),max(loaddt)) - max(dischdt)) - 9) >=1 then ((coalesce((LEAD (max(loaddt), 1) OVER (PARTITION BY container_no,weight ORDER BY weight)),max(loaddt)) - max(dischdt)) - 9) * 24 " + 
			"			end , 0) as provision " + 
			"			,row_number() over (partition by container_no,weight order by weight) rank, " + 
			"			agent_code,line,activity_type,activity_log,rotation, vessel, voyage, pod, cargo,pol, stowage, seal, fpod, booking_no, terminal, damage, weight,created_by,t2.createdDt " + 
			"			from t2 group by container_no, cont_type,size,weight,activity_type,agent_code,line,activity_type,activity_log,rotation, vessel, voyage, pod, cargo, pol, stowage, seal, fpod, booking_no, terminal, damage, weight,created_by ,createdDt,mlo,shipment_term order by container_no " + 
			"			) " + 
			"			select * from res where rank=1 ";

	
	public static final String TDL_STACK_INV_COUNT = "Select count(*) from STACK_USAGE su WHERE su.stack_usage_id in(select tdl.stack_usage_id  from trans_discharge_load tdl where  tdl.dis_load_id =? ) and  ( (su.approved_by IS NOT NULL AND su.approved_by <> '')  OR (su.stack_invoice_id IS NOT NULL AND su.stack_invoice_id <> '') ) ";
	
	public static final String GET_COUNT_FICY_CNTR_IN_FLS=" select count(*) from slot_msg_dtl slotdtl" + 
			" join slot_msg_hdr slhdr on slhdr.slot_msg_id =slotdtl.slot_msg_id  " + 
			" where upper(container_no)  =? and pol=? and pod=? and mlo_code=? and voyage_no=? ";
			
	public static String GET_FICY_BOOK_DTL_WITHOUT_STCK_USG = "select book_dtl_id  from booking_request_detail  where slot='BA1000' and shipment  ='FI/CY' and mlo=? and pol=? and pod=? and book_req_id  in(select book_req_id from booking_request_header where voyage_no =? ) limit 1";
	
	public static String GET_FICY_BOOK_DTL_WITHOUT_STCK_USG_COUNT = "select count(*)  from booking_request_detail  where slot='BA1000' and shipment  ='FI/CY' and mlo=? and pol=? and pod=? and book_req_id  in(select book_req_id from booking_request_header where voyage_no =? )	";
	
	public static String UPDATE_FICY_BOOK_DTL_ID = "update trans_discharge_load  set  book_dtl_id =? where dis_load_id =?";
	
	public static final String FIND_CONTAINER ="select * from fn_find_container(?,?,?)";
	
	public static String getSurcharge = "select distinct line as id,line as text from container_moves where line is not null order by line ";
	
	public static String getShipmentTerm = "select distinct shipment_term as id,shipment_term as text from trans_discharge_load where shipment_term is not null  order by shipment_term  ";
	
	public static String cntMvFpod = "select distinct fpod as id,fpod as text from container_moves where fpod is not null order by fpod  ";
}
