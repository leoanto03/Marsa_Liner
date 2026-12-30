package com.feedertech.operations.loading.tsslotMessage;

public class TsSlotMessageQueryUtil {
	public static String insertTsslothdr = "insert into TS_SLOT_MSG_DPW_HDR (DPW_SLOT_MSG_ID,DPW_SLOT_MSG_DT,"
			+ "LINECODE,VOYAGENTCODE,VESSEL_ID,VOYAGE_NO,PORT,SAILING_DT,CREATED_BY,CREATED_DT,ROTATION_NO,MESSAGE_TYPE,NO_OF_INSTALMENT) values"
			+ " (?,now(),?,?,?,?,?,?,?,now(),?,?,?)";

	public static String insertTsslotdtl = "insert into  TS_SLOT_MSG_DPW_DTL(SLOT_MSG_DTL_ID,SLOT_MSG_ID,"
			+ " BOL_NO,PART_LINE_CODE,PART_AGENT_CODE,POL_ORGIN,POL_LOADING,"
			+ " POL,FPOD,DATE_OF_LOADING,MANIFES_REG_NO,TRADE_CODE,TRANSHIP_MODE,CONTAINER_SIZE1,BOL_OWNER_NAME,BOL_OWNER_ADD,CARGO_CODE,CONS_CARGO_IND,STORAGE_REQ_CODE,CONT_SER_TYPE, "
			+ "COUNTRY_OF_ORGIN,ORG_CNEE_NAME,ORG_CNEE_ADD,ORG_VESSEL_NAME,ORG_VOY_NO,ORGINAL_BOL_NO,ORG_SHIPPER_NAME,ORG_SHIPPER_ADD,SHIPPER_NAME, "
			+ " SHIPPER_ADD,SHIPPER_COUNTRY_CODE,CNEE_CODE,CNEE_NAME,CNEE_ADD,NOTIFY1CODE,NOTIFY1NAME,NOTIFY1ADD,NOTIFY2CODE,NOTIFY2NAME,NOTIFY2ADD ,"
			+ " NOTIFY3CODE,NOTIFY3NAME,NOTIFY3ADD,MARKS_NUMBERS,COMMODITY_CODE,COMMODITY_DESCRIPTION, "
			+ " PACKAGES ,PACKAGE_TYPE,PACKAGE_TYPE_CODE,CONTAINER_NUMBER,CHECKDIGIT_NO,CARGO_VOLUME_CUBE,TOTAL_QTY,FRIGHT_TONNE, "
			+ " NO_OF_PALLETS ,SLAC_IND,CARR_COND,REMARKS,CONTAINER_NUMBER1,CHECK_DIGIT,TARE_WEIGHT,SEAL_NO,MARKS_NUMBERS1,CARGO_DESC,NEW_INDICATOR,COMMODITY_CODE1, "
			+ "CONSMENT_PACKAGE ,PACKAGE_TYPE1,PACKAGE_TYPE_CODE1,NO_OF_PALLETS1,CONS_WEIGHT_KG,CONS_VOLUME_CUBE,DANG_GOODS_IND,IMO_CLASS_NO,NO_OF_DANG_GOODS, "
			+ "FLASH_POINT,TEMP_UNIT,STORAGE_REQ_CODE1,REFG_REQ,MIN_TEMP_REFG,MAX_TEMP_REG,TEMP_UNIT1) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	/*public static String Ts_slot_msg_dpw_id = "SELECT CASE WHEN MAX(DPW_SLOT_MSG_ID) IS NULL THEN 'SM00001'"
			+ "  ELSE rpad(to_char(rPAD('SM',2)),2)||" + "lpad(to_char(MAX(TO_NUMBER(SUBSTR(DPW_SLOT_MSG_ID,3))+1)),5,0) END"
			+ "  FROM TS_SLOT_MSG_DPW_HDR";*/
	public static String Ts_slot_msg_dpw_id = "SELECT CASE WHEN MAX(DPW_SLOT_MSG_ID) IS NULL  THEN 'SM00001' ELSE 'SM'||"
			+"lpad(cast(max(cast(SUBSTRING(DPW_SLOT_MSG_ID,3) as int)+1) as text),5,'0') END AS DPW_SLOT_MSG_ID "
			+" from TS_SLOT_MSG_DPW_HDR ";

/*	public static String TS_SLOT_MSG_DPW_DTL = "select 'SMD'|| nvl(lpad(to_char(max(to_number(substr(SLOT_MSG_DTL_ID,4)))+1), "
			+ "decode(length(to_char(max(to_number(substr(SLOT_MSG_DTL_ID,4)))+1)),2,5,3,5,4,5,5,5,5,5,"
			+ " length(to_char(max(to_number(substr(SLOT_MSG_DTL_ID,4)))+1))),'0'),'000001')"
			+ " from TS_SLOT_MSG_DPW_DTL  where SLOT_MSG_DTL_ID like 'SMD%'";*/
	public static String TS_SLOT_MSG_DPW_DTL = "SELECT CASE WHEN MAX(SLOT_MSG_DTL_ID) IS NULL  THEN 'SMD00001' ELSE 'SMD'||"
			+"lpad(cast(max(cast(SUBSTRING(SLOT_MSG_DTL_ID,4) as int)+1) as text),5,'0') END AS SLOT_MSG_DTL_ID " 
			+" from TS_SLOT_MSG_DPW_DTL ";

	public static String GET_MESSAGE_SLOT_LIST = "select * " + "from " + "(select slot_msg_dtl_id as slotMessageDetailId," + "DT.mlo_code ,"
			+ "container_no as containerNumber," + "pol," + "pod," + "weight," + "SLOT_SIZE," + "contr_type as containerType," + "STOWAGE,"
			+ "MAP.MLO_ISO_CODE " + "from " + "slot_msg_dtl dt " + "INNER JOIN " + "slot_msg_hdr hdr " + "ON hdr.SLOT_MSG_ID=dt.SLOT_MSG_ID "
			+ " INNER JOIN " + "MLO_SLOT_MAPPING MAP "
			+ "ON (MAP.MLO_CODE=DT.MLO_CODE AND MAP.PORT_ISO_CODE=DT.POL and map.mlo_iso_code=dt.MLO_SHRT_NAME and map.slot_code=dt.slot) "
			+ "order by dt.SLOT_MSG_ID desc) limit 20";

	public static String CHECK_VOYAGE = "select count(*) from voyage where voyage_id=?";
	public static String CHECK_VESSEL = "select COUNT(*) from vessel_master where (VESSEL_CODE=upper(?) or VESSEL_NAME=upper(?))";
	public static String GET_VESSEL = "select vessel_code from vessel_master where (VESSEL_CODE=upper(?) or VESSEL_NAME=upper(?))";
	public static String CHECK_PORT = "SELECT count(*) FROM port_master where PORT_CODE=? and port_status='Y'";
	public static String GET_SERVICE_LIST = "select SECTOR_CODE" + " as id,(SECTOR_CODE || chr(45)||SECTOR_NAME) as text " + "from sector_master";

	public static String GET_MLO_LIST = "select mlo_code as id,(MLO_SHORT_NAME || chr(45) ||MLO_NAME) " + "as text from mlo_master ";

	public static String GET_VESSEL_LIST = "select VESSEL_CODE as vesselCode,(VESSEL_MASTER.VESSEL_CODE ||chr(45)||VESSEL_MASTER.VESSEL_NAME) as vesselName from VESSEL_MASTER order by VESSEL_MASTER.VESSEL_NAME ";

	public static String GET_VOYAGE_LIST = "select " + "VOYAGE_ID " + "from " + "voyage " + "where " + "VESSEL_ID =?  " + "order by VOYAGE_ID";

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
	
	public static String CHECK_PORT_ISOCODE = "SELECT SUBSTR(port_iso_code,1,2) port_iso_code FROM port_master where PORT_CODE=? and port_status='Y'";

	public static String CHECK_CUSTOMER = "SELECT count(*) FROM mlo_master where mlo_short_name=?  ";


	public static String GET_POD_LIST = "select port_code  from   port_master where port_status='Y'";

	public static String GET_POD_LIST(String portList) {
		if (portList != null) {
			return "select  " + "FROM_PORT_ID " + "from voyage_port ," + "port_master   " + "where " + "voyage_id=? and "
					+ "port_code=FROM_PORT_ID  " + "  AND from_port_id in(" + portList + ") ORDER BY PORT_SEQUENCE";
		} else {
			return "select  " + "FROM_PORT_ID " + "from voyage_port ," + "port_master   " + "where " + "voyage_id=? and "
					+ "port_code=FROM_PORT_ID  ORDER BY PORT_SEQUENCE";
		}

	}

	public static String DELETE_SLOT_MESSAGE = "delete " + "from " + " TS_SLOT_MSG_DPW_DTL " + "where " + "SLOT_MSG_DTL_ID=?";
	
	public static String UPDATE_DELETED_USER_TS_DTL_BKUP="update ts_slot_msg_dpw_dtl_bk set operation_user=? where slot_msg_dtl_id=? ";
	public static String UPDATE_DELETED_USER_TS_HDRL_BKUP="update ts_slot_msg_dpw_hdr_bk set operation_user=? where dpw_slot_msg_id=?";

	public static String GET_FILTERED_SLOT_MESSAGE_LIST = "select row_number() over() as serialNo,vessel_id as vessel,voyage_no as voyage_id,SLOT_MSG_DTL_ID as slot_dtl_id,bol_no as billladingNo,POL_ORGIN as portCodeOfOrgin,POL_LOADING as portCodeOfLoading,"
			+ "pol as portCodeOfDischarge,fpod as portCodeOfDestination,container_size1 as dpwContainerSize, shipper_name as shipname,SHIPPER_ADD as shippaddress "
			+ " from TS_SLOT_MSG_DPW_DTL smd join TS_SLOT_MSG_DPW_HDR smh on smd.slot_msg_id =smh.dpw_slot_msg_id ";

	public static String getSlotMessageHDRId = "select SLOT_MSG_ID from TS_SLOT_MSG_DPW_DTL where SLOT_MSG_DTL_ID=?";
	public static String GET_COUNT_OF_SLOT_MSG_DTL = "select count(*) from TS_SLOT_MSG_DPW_DTL where SLOT_MSG_ID=?";

	public static final String DELETE_SLOT_MESSAGE_HDR = "delete from TS_SLOT_MSG_DPW_HDR where DPW_SLOT_MSG_ID=?";

	public static final String GETVESSELNAME = "select (VESSEL_MASTER.VESSEL_NAME) as vesselName from VESSEL_MASTER where VESSEL_CODE=?";

	public static final String EXPORT_EXCEL_TSSLOT_MSG = "select row_number() over() as serialNo,vessel_id as vessel,voyage_no as voyage_id,SLOT_MSG_DTL_ID as slot_dtl_id,bol_no as billladingNo,POL_ORGIN as portCodeOfOrgin,POL_LOADING as portCodeOfLoading,"
			+ " pol as portCodeOfDischarge,fpod as portCodeOfDestination,date_of_loading as DOL,smd.MANIFES_REG_NO as ManifestRegNo,"
			+ " smd.BOL_OWNER_NAME as BOLOwnerName,smd.BOL_OWNER_ADD as BOLOwnerAdd,smd.STORAGE_REQ_CODE as StorageReqCode,smd.CONT_SER_TYPE as ContServiceType,container_size1 as dpwContainerSize,"
			+ "shipper_name as shipname,SHIPPER_ADD as shippaddress,  part_line_code as PartneringLine,smd.PART_AGENT_CODE as PartneringAgentCode,smd.TRADE_CODE as tradecode,smd.TRANSHIP_MODE as TransMode,"
			+ "smd.CARGO_CODE as cargocode,smd.CONS_CARGO_IND as CargoInd,smd.COUNTRY_OF_ORGIN as CountryOforgin,smd.ORG_CNEE_NAME as OrgConsName,smd.ORG_CNEE_ADD as OrgConsAddress,"
			+ "smd.ORG_VESSEL_NAME as OrgVesselName,smd.ORG_VOY_NO as OrgVoyageNo,smd.ORGINAL_BOL_NO as OrgBolNo,smd.ORG_SHIPPER_NAME as OrgShipperName,smd.ORG_SHIPPER_ADD as OrgShipperAdd,"
			+ "smd.SHIPPER_COUNTRY_CODE as shippercountrycode,smd.CNEE_CODE as CNEECode,smd.CNEE_NAME as CNEEName,smd.CNEE_ADD as CNEEAddr,smd.NOTIFY1CODE as Notify1Code,smd.NOTIFY1NAME as Notify1Name,"
			+ "smd.NOTIFY1ADD as Notify1Addrress,smd.NOTIFY2CODE as Notify2Code,smd.NOTIFY2NAME as Notify2Name,smd.NOTIFY2ADD as Notify2Addr,"
			+ "smd.NOTIFY3CODE as Notify3Code,smd.NOTIFY3NAME as Notify3Name,smd.NOTIFY3ADD as Notify3Addr,smd.MARKS_NUMBERS as MarkNumber,"
			+ "smd.COMMODITY_CODE as CommCode,smd.COMMODITY_DESCRIPTION as CommDesc,smd.PACKAGES as Package,smd.PACKAGE_TYPE as packagetype,"
			+ "smd.PACKAGE_TYPE_CODE as packagetypecode,smd.CONTAINER_NUMBER as ContainerNo,smd.CHECKDIGIT_NO as checkdigit,smd.CARGO_VOLUME_CUBE as CargoVolumeCube,"
			+ "smd.TOTAL_QTY as TotalQnty,smd.FRIGHT_TONNE as FrightTonne,smd.NO_OF_PALLETS as NoOfPallets,smd.SLAC_IND as SlacInd,smd.CARR_COND as ContCarriage,"
			+ "smd.REMARKS as remarks,smd.CONTAINER_NUMBER1 as Containernumber1,smd.CHECK_DIGIT as CheckDigit1,smd.TARE_WEIGHT as TareWeightMT,"
			+ "smd.SEAL_NO as SealNo,smd.MARKS_NUMBERS1 as MarksNum1,smd.CARGO_DESC as CargoDesc1,smd.NEW_INDICATOR as NewIndicator,smd.COMMODITY_CODE1 as CommtyCode,"
			+ "smd.CONSMENT_PACKAGE as CNEEPackage,smd.PACKAGE_TYPE1 as PackageType1,smd.PACKAGE_TYPE_CODE1 as PackageTypeCode1,smd.NO_OF_PALLETS1 as NoofPallets1,"
			+ "smd.CONS_WEIGHT_KG as CNEEWeightKg,smd.CONS_VOLUME_CUBE as CNEEVolumeCube,smd.DANG_GOODS_IND as DangGoodsInd,"
			+ "smd.IMO_CLASS_NO as IMOClassNo,smd.NO_OF_DANG_GOODS  as UnDangGoodsInd,smd.FLASH_POINT as FlashPoint,smd.TEMP_UNIT as TempUnit,smd.STORAGE_REQ_CODE1 as StorageReqdangGoods,"
			+ "smd.REFG_REQ as Refgreq,smd.MIN_TEMP_REFG as MinTempreq,smd.MAX_TEMP_REG as MaxTempreq,smd.TEMP_UNIT1 "
			+ " from TS_SLOT_MSG_DPW_DTL smd join TS_SLOT_MSG_DPW_HDR smh on smd.slot_msg_id =smh.dpw_slot_msg_id ";

	public final String DownloadToExcel = " SELECT A.LOADING_ID as ALOADING_ID," + "	BRH.BOOK_REQ_ID as BRHBOOK_REQ_ID,"
			+ "	BRH.BOOK_REQ_DT as BRHBOOK_REQ_DT," + "	BRH.VESSEL_ID as BRHVESSEL_ID, BRH.VOYAGE_NO as BRHVOYAGE_NO,"
			+ "	A.VOYAGE_ID as AVOYAGEID, A.EXVOYAGE as AEXVOYAGE," + "	(SELECT VM.VESSEL_NAME " + "	FROM VESSEL_MASTER VM,VOYAGE V"
			+ "	WHERE V.VESSEL_ID = VM.VESSEL_CODE" + "	AND  V.VOYAGE_ID = A.EXVOYAGE" + "	) VESSELNAME1," + "	(SELECT VM.VESSEL_NAME"
			+ "	FROM VESSEL_MASTER VM,VOYAGE V" + "	WHERE V.VESSEL_ID = VM.VESSEL_CODE" + "	AND  V.VOYAGE_ID = A.VOYAGE_ID" + "	) VESSELNAME2,"
			+ "	BRH.ETA as BRHETA," + "	to_char(to_date(BRH.ETA,'DD/MM/YYYY'),'MONTH') as Month1,"
			+ "	to_char(to_date(BRH.ETA,'DD/MM/YYYY'),'DD-Mon') as Day1," + "	to_char(to_date(BRH.ETA,'DD/MM/YY'),'YYYY') as Year1,"
			+ "	to_char(to_date(BRH.ETA,'DD/MM/YY'),'DD-Mon-YYYY') as MDY1," + "	BRH.ETD as BRHETD,"
			+ "	to_char(to_date(BRH.ETD,'DD/MM/YYYY'),'MONTH') as Month2," + "	to_char(to_date(BRH.ETD,'DD/MM/YYYY'),'DD-Mon') as Day2,"
			+ "	to_char(to_date(BRH.ETD,'DD/MM/YY'),'YYYY') as Year2," + "	to_char(to_date(BRH.ETD,'DD/MM/YY'),'DD-Mon-YYYY') as MDY2,"
			+ "	BRH.ROTATION_NO as BRHROTATION_NO," + "	BRH.POL as BRHPOL, BRH.POD as BRHPOD, BRH.POT as BRHPOT,"
			+ "	BRH.FPOD as BRHFPOD, BRH.SLOT_AC as BRHSLOT_AC," + "	BRH.transhipment_flag as BRHtranshipment_flag,"
			+ "	BRD.BOOK_DTL_ID as BRDBOOK_DTL_ID,BRD.BOOK_REQ_ID as BRDBOOK_REQ_ID," + "	BRD.MLO as BRDMLO,"
			+ "	(SELECT MLO_SHORT_NAME FROM MLO_MASTER M" + "	WHERE M.MLO_CODE = BRD.MLO) BRDMLONAME," + "	BRD.REMARKS as BRDREMARKS,"
			+ "	A.SAILING_DT AS ASAILING_DT," + "	to_date(now(),'DD/MM/YY') AS SYSTEMDATE,"
			+ "	(to_date(now(),'DD/MM/YY') - to_date(A.SAILING_DT,'DD/MM/YY') ) AS AGEINGDAYS" + "	FROM booking_request_hdr BRH,"
			+ "	booking_request_dtl BRD," + "	LOADING A" + "	WHERE 1=1" + "	AND BRH.BOOK_REQ_ID = BRD.BOOK_REQ_ID"
			+ "	AND A.BOOK_DTL_ID = BRD.BOOK_DTL_ID" + "	AND A.approved_BY IS NOT NULL";
	
	public static String CHECK_PORT_ISO_CODE = "SELECT count(*) FROM port_master where PORT_CODE=? and port_iso_code=? and port_status='Y'";
}
