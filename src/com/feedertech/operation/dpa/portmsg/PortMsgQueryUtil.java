package com.feedertech.operation.dpa.portmsg;

public class PortMsgQueryUtil {

	public static String GET_VESSEL = "select * from vessel_master order by vessel_name";

	public static String GET_VOYAGE = "select * from voyage where vessel_id=? order by voyage_id";

	public static String GET_SLOT = "select mlo_short_name from mlo_master where slot_type='Y'";

	public static String GET_PORT = "select port_sequence||'-'||from_port_id as portdetails ,port_sequence||'-'||port_iso_code portisocode from voyage_port ,port_master where port_master.port_code=voyage_port.from_port_id and voyage_id=? order by port_sequence ";

	public static String GET_PORTNET_DATA ="SELECT MSG_ID, "
			+ "			  PORTNET_MSG_IN_OBOP.LOAD_VESSEL,   PORTNET_MSG_IN_OBOP.LOAD_VOYAGE,   PORTNET_MSG_IN_OBOP.SECTOR,   PORTNET_MSG_IN_OBOP.PORT_SEQUENCE, "
			+ "			    PORTNET_MSG_IN_OBOP.POL,   to_char(PORTNET_MSG_IN_OBOP.SAILING_DATE,'DD-MM-YYYY HH24:MI:SS') as SAILING_DATE,   PORTNET_MSG_IN_OBOP.LINE,   PORTNET_MSG_IN_OBOP.BOX_NO, "
			+ "			    PORTNET_MSG_IN_OBOP.CHK_DIGIT,   PORTNET_MSG_IN_OBOP.ISO,   PORTNET_MSG_IN_OBOP.DES,   PORTNET_MSG_IN_OBOP.STATUS,   PORTNET_MSG_IN_OBOP.WEIGHT,   PORTNET_MSG_IN_OBOP.IMCO, "
			+ "			    PORTNET_MSG_IN_OBOP.LOADING_PORT,   PORTNET_MSG_IN_OBOP.DISC_PORT,   PORTNET_MSG_IN_OBOP.DESC_PORT,   PORTNET_MSG_IN_OBOP.CURR_TERM, "
			+ "			    PORTNET_MSG_IN_OBOP.LOAD_TERM,   PORTNET_MSG_IN_OBOP.LOC,  PORTNET_MSG_IN_OBOP.STOWAGE,   PORTNET_MSG_IN_OBOP.BOE,   PORTNET_MSG_IN_OBOP.BOE_TYPE, "
			+ "			    PORTNET_MSG_IN_OBOP.ED,   PORTNET_MSG_IN_OBOP.STORAGE_DAYS,   PORTNET_MSG_IN_OBOP.UN_NO, "
			+ "			   DRY_REEFER,  TEMP,  OG,  PORTNET_MSG_IN_OBOP.SEAL_NO, "
			+ "			    PORTNET_MSG_IN_OBOP.SHIPPER,   PORTNET_MSG_IN_OBOP.ID,   PORTNET_MSG_IN_OBOP.SLOT,   PORTNET_MSG_IN_OBOP.SLOT_LOSS,  PORTNET_MSG_IN_OBOP.REMARKS, "
			+ "			   PORTNET_MSG_IN_OBOP.SLOT_SIZE,   PORTNET_MSG_IN_OBOP.CONTR_TYPE,   PORTNET_MSG_IN_OBOP.CLAS,   PORTNET_MSG_IN_OBOP.POT,   PORTNET_MSG_IN_OBOP.STACK_TYPE,   PORTNET_MSG_IN_OBOP.FILE_PATH,   PORTNET_MSG_IN_OBOP.POD_SEQ, "
			+ "			    PORTNET_MSG_IN_OBOP.SUBSLOT,   PORTNET_MSG_IN_OBOP.CREATED_BY,   PORTNET_MSG_IN_OBOP.CREATED_DT, "
			+ "			   case when  PORTNET_MSG_IN_OBOP.LINE in ('VERESK','TASS','MARSALINER') THEN SIMCOMPANYNAME(TRANS_DISCHARGE_LOAD.mlo) ELSE (Case when SLOT like 'MARSALINER' THEN (case when SIMCOMPANYCODE( PORTNET_MSG_IN_OBOP.LINE) is null then "
			+ "			    (select SIMCOMPANYNAME(mlo_code) from mlo_slot_mapping "
			+ "			  where PORT_ISO_CODE=POL and MLO_ISO_CODE=LINE and slot_code=SIMCOMPANYCODE(SLOT)  limit 1) ELSE "
			+ "			  (select MLO_ISO_CODE from mlo_slot_mapping "
			+ "			  where PORT_ISO_CODE=POL and MLO_CODE=SIMCOMPANYCODE(LINE) and slot_code=SIMCOMPANYCODE(SLOT)  limit 1) END ) "
			+ "			  ELSE LINE END) END FT_MLO,VGM,Signing_Party,Weighing_Method,Ref_number,special_type,PORTNET_MSG_IN_OBOP.shipment_term, PORTNET_MSG_IN_OBOP.un_no "
			+ "			 FROM PORTNET_MSG_IN_OBOP left join TRANS_DISCHARGE_LOAD on load_voyage=curr_voyage and desc_port= distination_port and (LOADING_PORT in('AEJE1','AEJE2','AEJE3','AEJE4') )  and line_code= stack_type and CONTAINER_NO||CHECK_DIGIT= BOX_NO where PORTNET_MSG_IN_OBOP.load_voyage=? and PORTNET_MSG_IN_OBOP.PORT_SEQUENCE||'-'||PORTNET_MSG_IN_OBOP.LOADING_PORT=? and PORTNET_MSG_IN_OBOP.Load_vessel=?";
/*	public static String GET_PORTNET_DATA = "SELECT MSG_ID, "
			+ "  LOAD_VESSEL,  LOAD_VOYAGE,  SECTOR,  PORT_SEQUENCE, "
			+ "  POL,  SAILING_DATE,  LINE,  BOX_NO, "
			+ "  CHK_DIGIT,  ISO,  DES,  STATUS,  WEIGHT,  IMCO, "
			+ "  LOADING_PORT,  DISC_PORT,  DESC_PORT,  CURR_TERM, "
			+ "  LOAD_TERM,  LOC,  STOWAGE,  BOE,  BOE_TYPE, "
			+ "  ED,  STORAGE_DAYS,  UN_NO, "
			+ "  DRY_REEFER,  TEMP,  OG,  SEAL_NO, "
			+ "  SHIPPER,  ID,  SLOT,  SLOT_LOSS,  REMARKS, "
			+ "  SLOT_SIZE,  CONTR_TYPE,  CLAS,  POT,  STACK_TYPE,  FILE_PATH,  POD_SEQ, "
			+ "  SUBSLOT,  CREATED_BY,  CREATED_DT,Case when SLOT like 'SSF' THEN (case when SIMCOMPANYCODE(LINE) is null then (select SIMCOMPANYNAME(mlo_code) from mlo_slot_mapping "
			+ " where PORT_ISO_CODE=POL and MLO_ISO_CODE=LINE and slot_code=SIMCOMPANYCODE(SLOT)  limit 1) ELSE "
			+ " (select MLO_ISO_CODE from mlo_slot_mapping "
			+ " where PORT_ISO_CODE=POL and MLO_CODE=SIMCOMPANYCODE(LINE) and slot_code=SIMCOMPANYCODE(SLOT)  limit 1) END ) ELSE LINE END FT_MLO "
			+ "FROM PORTNET_MSG_IN_OBOP  where load_voyage=? and PORT_SEQUENCE||'-'||LOADING_PORT=? and Load_vessel=?";
*/
	

	public static String GET_PORTNET_DATA_O = "SELECT MSG_ID msgId, "
			+ "				  LOAD_VESSEL vessel,  LOAD_VOYAGE voyage,  SECTOR,  PORT_SEQUENCE polseq, "
			+ "				  POL,  SAILING_DATE sailedDate,  LINE mlo,  BOX_NO containerNo, "
			+ "				  CHK_DIGIT,  ISO isocode,  DES,  STATUS,  WEIGHT weight,  IMCO, "
			+ "				  LOADING_PORT pol,  DISC_PORT pod,  DESC_PORT fpod,  CURR_TERM, "
			+ "				  LOAD_TERM,  LOC,  STOWAGE stowage,  BOE,  BOE_TYPE, "
			+ "				  ED,  STORAGE_DAYS,  UN_NO, "
			+ "				  DRY_REEFER,  TEMP temp,  OG og,  SEAL_NO, "
			+ "				  SHIPPER,  ID,  SLOT slotact,  SLOT_LOSS slotLoss,  REMARKS remarks, "
			+ "				  SLOT_SIZE size,  CONTR_TYPE contType,  CLAS clas,  POT pot,  STACK_TYPE stack,  FILE_PATH,  POD_SEQ podseq, "
			+ "				  SUBSLOT subslot,  CREATED_BY,  CREATED_DT,Case when SLOT like 'MARSALINER' THEN (case when SIMCOMPANYCODE(LINE) is null then (select SIMCOMPANYNAME(mlo_code) from mlo_slot_mapping "
			+ "				 where PORT_ISO_CODE=POL and MLO_ISO_CODE=LINE and slot_code=SIMCOMPANYCODE(SLOT) and rownum=1) ELSE "
			+ "				 (select MLO_ISO_CODE from mlo_slot_mapping "
			+ "				 where PORT_ISO_CODE=POL and MLO_CODE=SIMCOMPANYCODE(LINE) and slot_code=SIMCOMPANYCODE(SLOT) and rownum=1) END ) ELSE SLOT END ftMlo "
			+ "				FROM PORTNET_MSG_IN_OBOP where load_voyage=? and PORT_SEQUENCE||'-'||LOADING_PORT=? and Load_vessel=?";

	// "select * from PORTNET_MSG_IN_OBOP where load_voyage=? and PORT_SEQUENCE||'-'||LOADING_PORT=? and Load_vessel=?";

	public static String GET_FTCTRL_DATA = "select msg_id,vessel_id,voyage_id,mlo,pol_code,pod_code,fpod_code,pol_seq,POT_code,CONTAINER_NO,STOWAGE, "
			+ " CTR_SIZE,WEIGHT,CAPACITY_TYPE,CLASS,SET_TEMP,SLOT_LOSS,REMARKS_TDR,FT_MLO,FT_SLOT_AC,SAILING_DATE,ISO_SIZE_TYPE,stack_type,portnet_msg_id,pod_seq,subslot,OOG_FLAG,VGM,Signing_Party,Weighing_Method,Ref_number,special_type,shipment_term_dpa shipmentTermDpa "
			+ "	from FT_CTR_DTL where voyage_id=? and pol_seq||'-'||pol_code=? and vessel_id=?";

	public static String GET_PORTMSG_EXISTS = "select count(*) as count from FT_CTR_DTL  where voyage_id=? and pol_seq||'-'||pol_code=?";

	public static String GET_MLO_PORT_NET = "select distinct line as mlo from PORTNET_MSG_IN_OBOP  ";// where
																										// load_voyage=?
																										// and
																										// PORT_SEQUENCE||'-'||LOADING_PORT=?

	public static String INSERT_PORT_MSG = "insert into FT_CTR_DTL (msg_id,vessel_id,voyage_id,mlo,pol_code, "
			+ " pod_code,pot_code,fpod_code,pol_seq,container_no," + "stowage,ctr_size,weight,capacity_type,class,"
			+ "set_Temp,slot_loss,remarks_tdr,ft_mlo,ft_slot_ac,"
			+ " stack_type,PORTNET_MSG_ID,TDR_COVERT_FLAG,SAILING_DATE,ISO_SIZE_TYPE,pod_seq,subslot,OOG_FLAG,"
			+ "VGM,Signing_Party,Weighing_Method,Ref_number,special_type,shipment_term_dpa,un_no)" + "values(?,?,?,?,?" + " ,?,?,?,?,?,"
			+ " ?,?,?,?,?," + " ?,?,?,?,?," + " ?,?,'N',to_timestamp(?,'DD-MM-YYYY HH24:MI:ss'),?,?,?,?,?,?,?,?,?,?,?)";

	public static String DELETE_PORT_MSG = "Delete from FT_CTR_DTL where voyage_id=? and pol_seq=? ";

	public static String GET_MAX_MSG_ID = "select coalesce(max(msg_id),0)+1 from FT_CTR_DTL";

}
