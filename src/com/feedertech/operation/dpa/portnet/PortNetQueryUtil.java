package com.feedertech.operation.dpa.portnet;

public class PortNetQueryUtil {
	public static final String GET_CONTAINER_NO = "select distinct box_no from PORTNET_MSG_IN_OBOP where load_voyage =? and pol=? and port_sequence::int=?";

	public static String GET_VOYAGE = "Select * from voyage ";

	public static String CHECK_VESSEL_VOYAGE = "select count(*) countdata from voyage where  vessel_id=? and voyage_id=? ";

	public static String GET_VOYAGE_PORT = "Select port_sequence||'-'||from_port_id as portdata, port_sequence||'-'||from_port_id as portisodata,port_sequence from voyage_port,port_master  where from_port_id=port_code and voyage_id=? order by port_sequence";

	public static String GET_PORT = "select port_code,port_iso_code from port_master";

	public static String GET_SLOT_ACT = "select mlo_short_name,MLO_CODE from MLO_MASTER where MLO_ACTIVE='Y' AND SLOT_TYPE='Y'";

	public static String GET_SUB_SLOT_ACT = "select mlo_short_name,MLO_CODE  from mlo_master where MLO_ACTIVE='Y' AND is_sub_slot  ='Y'";

	public static String GET_STACK = "select code from STACK_TBL where stack_active in ('Y')";

	public static String GET_PORT_NET_DATA = "select distinct PORT_SEQUENCE as portseq,load_voyage,POD_SEQ podseq from PORTNET_MSG_IN_OBOP";

	public static String INSERT_PORTNET_MSG = "Insert into PORTNET_MSG_IN_OBOP(id,msg_id,Load_vessel,load_voyage,port_sequence,sailing_date,line,box_no,"
			+ "iso,weight,loading_port,disc_port,desc_port,stowage,temp,slot,slot_loss,remarks,slot_size,CONTR_TYPE,CLAS,pot,stack_type,pol,file_path,pod_seq,subslot,OG,created_by,created_dt,VGM,Signing_Party,Weighing_Method,Ref_number,shipment_term,special_type,un_no)"
			+ "values(?,?,?,?,?,to_timestamp(?,'DD-MM-YYYY HH24:MI:ss'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?)";

	public static String GET_MAX_MSG_ID = "select  coalesce(max(msg_id),1)+1 as   msgid from PORTNET_MSG_IN_OBOP";

	public static String GET_PORT_NET = "select distinct msg_id,load_vessel,load_voyage,LOADING_PORT,PORT_SEQUENCE from PORTNET_MSG_IN_OBOP order by msg_id desc";

	public static String DELETE_PORT_NET = "delete from PORTNET_MSG_IN_OBOP where load_voyage=? and LOADING_PORT=? and PORT_SEQUENCE=?";

	public static String DELETE_PORT_MSG = "delete from FT_CTR_DTL where voyage_id=? and pol_code=? and pol_seq=?";

	public static String SEARCH_PORT_NET = "select * from (select distinct msg_id,load_vessel,load_voyage,LOADING_PORT,PORT_SEQUENCE from PORTNET_MSG_IN_OBOP order by msg_id desc)  a";
}
