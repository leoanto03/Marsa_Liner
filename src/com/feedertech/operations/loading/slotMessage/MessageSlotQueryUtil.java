package com.feedertech.operations.loading.slotMessage;

public class MessageSlotQueryUtil {

	/*public static String GET_MESSAGE_SLOT_LIST = "select * " + "from " + "(select slot_msg_dtl_id as slotMessageDetailId," + "DT.mlo_code ,"
			+ "container_no as containerNumber," + "pol," + "pod," + "weight," + "SLOT_SIZE," + "contr_type as containerType," + "STOWAGE,"
			+ "MAP.MLO_ISO_CODE " + "from " + "slot_msg_dtl dt " + "INNER JOIN " + "slot_msg_hdr hdr " + "ON hdr.SLOT_MSG_ID=dt.SLOT_MSG_ID "
			+ " INNER JOIN " + "MLO_SLOT_MAPPING MAP "
			+ "ON (MAP.MLO_CODE=DT.MLO_CODE AND MAP.PORT_ISO_CODE=DT.POL and map.mlo_iso_code=dt.MLO_SHRT_NAME and map.slot_code=dt.slot) "
			+ "order by dt.SLOT_MSG_ID desc) sm limit 20";*/

	public static String GET_MESSAGE_SLOT_LIST = "select slot_msg_dtl_id as slotMessageDetailId, mlo_code ,container_no as containerNumber,  pol,  pod,  weight,  SLOT_SIZE,  contr_type as containerType,  STOWAGE ,mlo_code as MLO_ISO_CODE from  slot_msg_dtl limit 20";
	
	public static String GET_SERVICE_LIST = "select SECTOR_CODE" + " as id,(SECTOR_CODE || chr(45)||SECTOR_NAME) as text " + "from sector_master";

	public static String GET_MLO_LIST = "select mlo_code as id,(MLO_SHORT_NAME || chr(45) ||MLO_NAME) " + "as text from mlo_master where mlo_active = 'Y'";

	public static String GET_VESSEL_LIST = "select VESSEL_CODE as vesselCode,(VESSEL_MASTER.VESSEL_CODE ||chr(45)||VESSEL_MASTER.VESSEL_NAME) as vesselName from VESSEL_MASTER order by VESSEL_MASTER.VESSEL_NAME ";

	/*
	 * public static String GET_VESSEL_LIST =
	 * "select VESSEL_MASTER.VESSEL_CODE as vesselCode," +
	 * " (VESSEL_MASTER.VESSEL_CODE ||chr(45)||VESSEL_MASTER.VESSEL_NAME) as vesselName from "
	 * + " VESSEL_SECTOR,VESSEL_MASTER where " +
	 * " VESSEL_MASTER.VESSEL_CODE = VESSEL_SECTOR.VESSEL order by VESSEL_MASTER.VESSEL_NAME "
	 * ;
	 */

	public static String CHECK_SLOT = "select count(*) from mlo_master where slot_type='Y' and  mlo_short_name=?";
	public static String CHECK_SUB_SLOT = "select count(*) from mlo_master where IS_SUB_SLOT='Y' and  mlo_short_name=?";
	public static String GET_VOYAGE_LIST = "select " + "VOYAGE_ID " + "from " + "voyage " + "where " + "VESSEL_ID =?  " + "order by VOYAGE_ID";
	public static String CHECK_VOYAGE = "select count(*) from voyage where voyage_id=?";
	public static String CHECK_VOYAGE_SLOT = "select count(*) from  vessel_master vsl, voyage v where vsl.vessel_code = v.vessel_id	and (upper(vsl.vessel_code) = upper(?) or upper(vsl.vessel_name)=upper(?)) and upper(v.voyage_id)=upper(?)";
	public static String CHECK_VESSEL = "select count(*) from vessel_master where (VESSEL_CODE=? or VESSEL_NAME=?) and VESSEL_ACTIVE='Y'";
	public static String GET_VESSEL_CODE = "select DISTINCT VESSEL_CODE from vessel_master where (VESSEL_CODE=? or VESSEL_NAME=?) and VESSEL_ACTIVE='Y'";
	
	public static String GET_VESSEL_CODE_VOY = "select DISTINCT VESSEL_CODE from vessel_master where (VESSEL_CODE=? or VESSEL_NAME=?) and VESSEL_ACTIVE='Y' and VESSEL_CODE in (select VESSEL_ID from voyage where voyage_id =?)";

	public static String GET_POL_LIST(String portList) {
		if (portList != null) {
			return "select  (FROM_PORT_ID ||chr(45)||voyage_port.PORT_SEQUENCE) as "
					+ "port_seq_code from voyage_port , port_master where  voyage_id= ? and"
					+ " port_code=FROM_PORT_ID and port_iso_code is not null AND from_port_id in(" + portList + ") ORDER BY PORT_SEQUENCE";
		} else {
			return "select  (FROM_PORT_ID ||chr(45)||voyage_port.PORT_SEQUENCE) as "
					+ "port_seq_code from voyage_port , port_master where  voyage_id= ? and"
					+ " port_code=FROM_PORT_ID and port_iso_code is not null " + "ORDER BY PORT_SEQUENCE ";
		}

	}

	/*
	 * public static String GET_POD_LIST = "select  " +
	 * "distinct port_iso_code " + "from voyage_port ," + "port_master   " +
	 * "where " + "voyage_id=? and " + "port_code=FROM_PORT_ID and " +
	 * "port_iso_code is not null " + "ORDER BY port_iso_code";
	 */

	/*
	 * public static String GET_POD_LIST = "select  " + " FROM_PORT_ID " +
	 * "from voyage_port ," + "port_master   " + "where " + "voyage_id=? and " +
	 * "port_code=FROM_PORT_ID  ORDER BY PORT_SEQUENCE";
	 */

	public static String GET_POD_LIST = "select port_code  from   port_master where port_status='Y'";
	public static String CHECK_PORT = "SELECT count(*) FROM port_master where PORT_CODE=? and port_status='Y'";

	public static String CHECK_PORT_SEQ = "select count(*) from voyage_port where voyage_id=? and PORT_SEQUENCE=? and FROM_PORT_ID=?";

	/*
	 * public static String GET_POD_LIST(String portList) { if (portList !=
	 * null) { return "select  " + "distinct FROM_PORT_ID " +
	 * "from voyage_port ," + "port_master   " + "where " + "voyage_id=? and " +
	 * "port_code=FROM_PORT_ID and " +
	 * "port_iso_code is not null  AND from_port_id in(" + portList +
	 * ") ORDER BY port_iso_code"; } else { return "select  " +
	 * "distinct FROM_PORT_ID " + "from voyage_port ," + "port_master   " +
	 * "where " + "voyage_id=? and " + "port_code=FROM_PORT_ID and " +
	 * "port_iso_code is not null " + "ORDER BY port_iso_code"; }
	 * 
	 * }
	 */

	public static String GET_POD_LIST(String portList) {
		if (portList != null) {
			return "select  " + "FROM_PORT_ID " + "from voyage_port ," + "port_master   " + "where " + "voyage_id=? and "
					+ "port_code=FROM_PORT_ID  " + "  AND from_port_id in(" + portList + ") ORDER BY PORT_SEQUENCE";
		} else {
			return "select  " + "FROM_PORT_ID " + "from voyage_port ," + "port_master   " + "where " + "voyage_id=? and "
					+ "port_code=FROM_PORT_ID  ORDER BY PORT_SEQUENCE";
		}

	}

	/*
	 * "select  " + "distinct port_iso_code " + "from voyage_port ," +
	 * "port_master   " + "where " + "voyage_id=? and " +
	 * "port_code=FROM_PORT_ID and " + "port_iso_code is not null " +
	 * "ORDER BY port_iso_code";
	 */

	/*
	 * "SELECT " + "PORT_SEQUENCE " + "FROM " + "voyage_port " + "WHERE " +
	 * "VOYAGE_ID = ? " + "AND  " +
	 * "FROM_PORT_ID = (SELECT PORT_CODE FROM port_master WHERE PORT_ISO_CODE = ?) "
	 * + "ORDER BY PORT_SEQUENCE ";
	 */

	public static String DELETE_SLOT_MESSAGE = "delete " + "from " + "SLOT_MSG_DTL " + "where " + "SLOT_MSG_DTL_ID=? and status is null ";
	
	public static String DELETE_SLOT_MESSAGE_ALL = "delete " + "from " + "SLOT_MSG_DTL " + "where " + "SLOT_MSG_DTL_ID=? ";

	public static String GET_FILTERED_SLOT_MESSAGE_LIST_OLD = "select row_number() over() as serialNo,slot_msg_dtl_id as slotMessageDetailId,"
			+ "vm.VESSEL_NAME,hdr.VESSEL_ID AS vesselCode,hdr.VOYAGE_NO voyageCode,dt.POL_SEQ AS polSeqNumber,DT.mlo_code,m.mlo_name as mloName,container_no as containerNumber,"
			+ "pol,pod,weight,SLOT_SIZE,contr_type as containerType,STOWAGE,"
			+ "MAP.MLO_ISO_CODE,MAP.PORT_ISO_CODE,sl.mlo_short_name as slot,ssl.mlo_short_name as subSlot,dt.stack_type as stack from slot_msg_dtl dt INNER JOIN slot_msg_hdr hdr  ON "
			+ "hdr.SLOT_MSG_ID=dt.SLOT_MSG_ID INNER JOIN MLO_SLOT_MAPPING MAP ON "
			+ "(MAP.MLO_CODE=DT.MLO_CODE AND MAP.PORT_ISO_CODE=DT.POL and map.mlo_iso_code=dt.MLO_SHRT_NAME and map.slot_code=dt.slot) INNER JOIN VESSEL_MASTER vm on "
			+ "vm.VESSEL_CODE = hdr.VESSEL_ID join mlo_master m on DT.mlo_code=m.mlo_code  left join mlo_master sl on sl.mlo_code=dt.slot "
			+ " left join mlo_master ssl on ssl.mlo_code=dt.subslot  WHERE SLOT_MSG_DTL_ID IS NOT NULL  ";

	public static String GET_FILTERED_SLOT_MESSAGE_LIST = "with loadingdtls as (select distinct voyage_id,pol,port_sequence ,sailing_dt  from loading_summary  where  sailing_dt ::date>=(now()-interval'360 day')::date order by voyage_id,pol )"
			+ " select row_number() over() as serialNo,* from (select distinct to_char( lss.sailing_dt  ,'dd/mm/yyyy hh24:mi') sailingSlotDt, slot_msg_dtl_id as slotMessageDetailId,POD_AGENT as podAgent,"
			+ "vm.VESSEL_NAME,hdr.VESSEL_ID AS vesselCode,hdr.VOYAGE_NO voyageCode,dt.POL_SEQ AS polSeqNumber,DT.mlo_code,m.mlo_name as mloName,container_no as containerNumber,"
			+ "dt.pol,pod,fpod,weight,SLOT_SIZE,contr_type as containerType,STOWAGE,"
			+ " dt.MLO_SHRT_NAME as mloIsoCode,msm.PORT_ISO_CODE,sl.mlo_short_name as slot,ssl.mlo_short_name as subSlot,dt.stack_type as stack,CLAS,SETTING ,SLOT_LOSS as slotLoss,REMARKS, "
			+ " dt.vgm,dt.signing_party as signingParty,dt.weighing_method as weightMethod,dt.ref_number as refNumber, dt.shipment_term as shipmentTerm, dt.un_no as unNo, dt.book_dtl_id as bookDtlId, dt.status as invoiceId, dt.bill_no blNo from slot_msg_dtl dt INNER JOIN slot_msg_hdr hdr  ON "
			+ " hdr.SLOT_MSG_ID=dt.SLOT_MSG_ID "
			+ " left join (select distinct * from mlo_slot_mapping) msm  on dt.MLO_SHRT_NAME=msm.mlo_iso_code and dt.SLOT=msm.SLOT_CODE and dt.pol=msm.PORT_ISO_CODE and dt.mlo_code=msm.mlo_code "
			+ " left join loadingdtls lss on lss.voyage_id=hdr.VOYAGE_NO and lss.pol=dt.pol and lss.port_sequence=dt.POL_SEQ  "
			+ " inner JOIN VESSEL_MASTER vm on  vm.VESSEL_CODE = hdr.VESSEL_ID left join mlo_master m on DT.mlo_code=m.mlo_code "
			+ " left join mlo_master sl on sl.mlo_code=dt.slot "
			+ " left join mlo_master ssl on ssl.mlo_code=dt.subslot  WHERE SLOT_MSG_DTL_ID IS NOT NULL ";

	public static String GET_FILTERED_SLOT_MESSAGE_DTL = "with loadingdtls as (select distinct voyage_id,pol,port_sequence ,sailing_dt  from loading_summary  where  sailing_dt ::date>=(now()-interval'360 day')::date order by voyage_id,pol )"
			+ "select row_number() over() as serialNo,to_char( lss.sailing_dt  ,'dd/mm/yyyy hh24:mi') sailingSlotDt,slot_msg_dtl_id as slotMessageDetailId,"
			+ "vm.VESSEL_NAME,hdr.VESSEL_ID AS vesselCode,hdr.VOYAGE_NO voyageCode,dt.POL_SEQ AS polSeqNumber,DT.mlo_code,m.mlo_name as mloName,container_no as containerNumber,"
			+ "dt.pol,pod,fpod,weight,SLOT_SIZE,contr_type as containerType,STOWAGE,"
			+ " dt.MLO_SHRT_NAME as mloIsoCode,msm.PORT_ISO_CODE,sl.mlo_short_name as slot,ssl.mlo_short_name as subSlot,dt.stack_type as stack,CLAS,SETTING ,SLOT_LOSS as slotLoss,REMARKS,"
			+ "dt.vgm,dt.signing_party as signingParty,dt.weighing_method as weightMethod,dt.ref_number as refNumber, dt.shipment_term as shipmentTerm, dt.un_no as unNo from slot_msg_dtl dt INNER JOIN slot_msg_hdr hdr  ON "
			+ " hdr.SLOT_MSG_ID=dt.SLOT_MSG_ID "
			+ " left join (select distinct * from mlo_slot_mapping) msm  on dt.MLO_SHRT_NAME=msm.mlo_iso_code and dt.SLOT=msm.SLOT_CODE and dt.pol=msm.PORT_ISO_CODE and dt.mlo_code=msm.mlo_code "
			+ "  left join loadingdtls lss on lss.voyage_id=hdr.VOYAGE_NO and lss.pol=dt.pol and lss.port_sequence=dt.POL_SEQ  "
			+ " inner JOIN VESSEL_MASTER vm on  vm.VESSEL_CODE = hdr.VESSEL_ID left join mlo_master m on DT.mlo_code=m.mlo_code "
			+ " left join mlo_master sl on sl.mlo_code=dt.slot "
			+ " left join mlo_master ssl on ssl.mlo_code=dt.subslot  WHERE SLOT_MSG_DTL_ID IS NOT NULL and dt.status is null and slot_msg_dtl_id=? ";

	
	public static String GET_FILTERED_SLOT_MESSAGE_DTL_ALL = "with loadingdtls as (select distinct voyage_id,pol,port_sequence ,sailing_dt  from loading_summary  where  sailing_dt ::date>=(now()-interval'360 day')::date order by voyage_id,pol )"
			+ "select row_number() over() as serialNo,* from (select distinct to_char( lss.sailing_dt  ,'dd/mm/yyyy hh24:mi') sailingSlotDt,slot_msg_dtl_id as slotMessageDetailId,"
			+ "vm.VESSEL_NAME,hdr.VESSEL_ID AS vesselCode,hdr.VOYAGE_NO voyageCode,dt.POL_SEQ AS polSeqNumber,DT.mlo_code,m.mlo_name as mloName,container_no as containerNumber,"
			+ "dt.pol,pod,fpod,weight,SLOT_SIZE,contr_type as containerType,STOWAGE,"
			+ " dt.MLO_SHRT_NAME as mloIsoCode,msm.PORT_ISO_CODE,sl.mlo_short_name as slot,ssl.mlo_short_name as subSlot,dt.stack_type as stack,CLAS,SETTING ,SLOT_LOSS as slotLoss,REMARKS,"
			+ "dt.vgm,dt.signing_party as signingParty,dt.weighing_method as weightMethod,dt.ref_number as refNumber, dt.shipment_term as shipmentTerm, dt.un_no as unNo from slot_msg_dtl dt INNER JOIN slot_msg_hdr hdr  ON "
			+ " hdr.SLOT_MSG_ID=dt.SLOT_MSG_ID "
			+ " left join (select distinct * from mlo_slot_mapping) msm  on dt.MLO_SHRT_NAME=msm.mlo_iso_code and dt.SLOT=msm.SLOT_CODE and dt.pol=msm.PORT_ISO_CODE and dt.mlo_code=msm.mlo_code "
			+ "  left join loadingdtls lss on lss.voyage_id=hdr.VOYAGE_NO and lss.pol=dt.pol and lss.port_sequence=dt.POL_SEQ  "
			+ " inner JOIN VESSEL_MASTER vm on  vm.VESSEL_CODE = hdr.VESSEL_ID left join mlo_master m on DT.mlo_code=m.mlo_code "
			+ " left join mlo_master sl on sl.mlo_code=dt.slot "
			+ " left join mlo_master ssl on ssl.mlo_code=dt.subslot  WHERE SLOT_MSG_DTL_ID IS NOT NULL and slot_msg_dtl_id=? ) as temp";

	
	
	public static String GET_NOT_MAPPED_SLOT_LIST = "with loadingdtls as (select distinct voyage_id,pol,port_sequence ,sailing_dt  from loading_summary  where  sailing_dt ::date>=(now()-interval'360 day')::date order by voyage_id,pol )"
			+ " select row_number() over() as serialNo,to_char( lss.sailing_dt  ,'dd/mm/yyyy hh24:mi') sailingSlotDt,"
			+ " slot_msg_dtl_id as slotMessageDetailId,"
			+ " vm.VESSEL_NAME,hdr.VESSEL_ID AS vesselCode,hdr.VOYAGE_NO voyageCode,dt.POL_SEQ AS polSeqNumber,DT.mlo_code,m.mlo_name as mloName,container_no as containerNumber, "
			+ " dt.pol,pod,weight,SLOT_SIZE,contr_type as containerType,STOWAGE, "
			+ " dt.MLO_SHRT_NAME as mloIsoCode,sl.mlo_short_name as slot,ssl.mlo_short_name as subSlot,dt.stack_type as stack "
			+ " from slot_msg_dtl dt INNER JOIN slot_msg_hdr hdr  ON " + " hdr.SLOT_MSG_ID=dt.SLOT_MSG_ID "
			+ "  left join loadingdtls lss on lss.voyage_id=hdr.VOYAGE_NO and lss.pol=dt.pol and lss.port_sequence=dt.POL_SEQ  "
			+ " inner JOIN VESSEL_MASTER vm on  vm.VESSEL_CODE = hdr.VESSEL_ID left join mlo_master m on DT.mlo_code=m.mlo_code "
			+ " left join mlo_master sl on sl.mlo_code=dt.slot "
			+ " left join mlo_master ssl on ssl.mlo_code=dt.subslot  WHERE SLOT_MSG_DTL_ID IS NOT NULL and dt.mlo_code is null ";
	
	public static String getSlotMessageHDRId = "select SLOT_MSG_ID from SLOT_MSG_DTL where SLOT_MSG_DTL_ID=?";

	public static String CHECK_SECTOR = "select count(*) from sector_master where (sector_code = ? or sector_name = ?) and sector_active = 'Y'";

	public static final String DELETE_SLOT_MESSAGE_HDR = "delete from SLOT_MSG_HDR where SLOT_MSG_ID=?";
	public static final String GET_COUNT_SLOT_MESSAGE_DTL = "select count(*) from slot_msg_dtl where SLOT_MSG_ID=?";
	public static final String CHCECK_INVOICE_GEN="select count(*) from slot_msg_dtl where  (status is null or status ='') and slot_msg_dtl_id=?";
	public static final String CHCECK_INVOICE_GEN_ALL="select count(*) from slot_msg_dtl where slot_msg_dtl_id=?";
	public static final String GETVESSELNAME = "select (VESSEL_MASTER.VESSEL_NAME) as vesselName from VESSEL_MASTER where VESSEL_CODE=?";
	public static final String UPDATE_MLO_CODE = "update slot_msg_dtl set mlo_code=? where slot_msg_dtl_id=? ";
	public static final String insertSlotMsgDeletedRecords = "insert into SLOT_DELETED_USER(slot_msg_dtl_id,user_id,deleted_date) values(?,?,now())";
}
