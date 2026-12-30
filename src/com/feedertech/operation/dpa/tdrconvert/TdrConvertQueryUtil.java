package com.feedertech.operation.dpa.tdrconvert;

public class TdrConvertQueryUtil {

	public static String GET_TDR_DATA = "select portnet_msg_id,FT_MLO, FT_SLOT_AC,subslot,tdr_covert_flag,COALESCE(REPLACE(UPPER(stack_type),' ',''),'') CHECK_STACK_TYPE, COALESCE(stack_type,' ') STACK_TYPE,    REMARKS_TDR,ETD,POL_CODE,POD_CODE,POT_CODE,FPOD_CODE,POL_SEQ,POD_SEQ, "
			+ "   weight,M20,M40,M45,MI20,MI40,D45+OGDI45 as D45,D20+OGDI20 as D20,D40+OGDI40 as D40,DI20,DI40 as DI40,DI45 as DI45,ODO20 as ODO20,ODO40 as ODO40,OOGI20 as OOGI20 ,OOGI40 as OOGI40,R20,R40,RI40,RI20,OOG20,OOG40,   DH40,MH40,RH40,(M20+D20+R20+OOG20+RI20+OGDI20+coalesce(OOG_SLOT_LOSS,0)+flexi20+IMC5120)+2*(M40+M45+D40+R40+OOG40+RI40+OGDI40+D45+OGDI45+flexi40+IMC5140) tEu,(M20+D20+R20+OOG20+RI20+OGDI20+flexi20+IMC5120+M40+M45+D40+R40+OOG40+RI40+OGDI40+D45+OGDI45+flexi40+IMC5140) totalmoves ,sailing_date, "
			+ "CASE WHEN trim(FT_SLOT_AC) like 'MARSALINER' THEN  ( CASE WHEN "
			+ "( SIMCOMPANYCODE(FT_MLO) is not null OR  SIMCOMPANYCODE(FT_MLO) <> '') then  FT_MLO ELSE  FT_MLO  END) ELSE  FT_MLO END FT_MLO_Name , "
			+ "CASE WHEN trim(FT_SLOT_AC) like 'MARSALINER' THEN  ( CASE WHEN ( SIMCOMPANYCODE(FT_MLO) "
			+ " is not null OR  SIMCOMPANYCODE(FT_MLO) <> '')  then  SIMCOMPANYCODE(FT_MLO) ELSE  SIMCOMPANYCODE(FT_MLO) END) ELSE "
			+ " SIMCOMPANYCODE(FT_MLO) END FT_MLO_CODE,slot_loss,flexi20,flexi40,IMC5140,IMC5120,COALESCE(OOG_SLOT_LOSS,0) OOG_SLOT_LOSS,special_type,shipment_term_dpa "
			+ "    from       (select trim(replace(FT_MLO,'  ','')) as FT_MLO, FT_SLOT_AC,subslot, "
			+ "ETD,sailing_date,tdr_covert_flag,stack_type,POL_CODE,sum(cast(slot_loss as double precision)) slot_loss,POD_CODE,POT_CODE,FPOD_CODE,POL_SEQ,POD_SEQ, "
			+ "    COUNT(CASE WHEN CTR_SIZE='20'  AND (SET_TEMP IS NULL or coalesce(trim(SET_TEMP),'')='') AND (getEmptyIfValZero(slot_loss) IS NULL or coalesce(trim(getEmptyIfValZero(slot_loss)),'')='')   and (getZeroIfValEmpty(CLASS) like '0' or coalesce(trim(CLASS),'')='' or CLASS is NULL) AND UPPER(CAPACITY_TYPE)='FULL' and (UPPER(REMARKS_TDR) not LIKE '%FLEXI%' and LOWER(REMARKS_TDR) not LIKE '%flexi%')   THEN CAPACITY_TYPE  END) D20 ,    "
			+ "COUNT(CASE WHEN (CTR_SIZE='40' )  AND (SET_TEMP IS NULL or coalesce(trim(SET_TEMP),'')='') AND (getEmptyIfValZero(slot_loss) IS NULL or coalesce(trim(getEmptyIfValZero(slot_loss)),'')='') and (getZeroIfValEmpty(CLASS) like '0' or coalesce(trim(CLASS),'')='' or CLASS is NULL) AND UPPER(CAPACITY_TYPE)='FULL' and (UPPER(REMARKS_TDR) not LIKE '%FLEXI%' and LOWER(REMARKS_TDR) not LIKE '%flexi%')  THEN CAPACITY_TYPE  END) D40, "
			+ "COUNT(CASE WHEN (CTR_SIZE='45' )  AND (SET_TEMP IS NULL or coalesce(trim(SET_TEMP),'')='') AND (getEmptyIfValZero(slot_loss) IS NULL "
			+ "or coalesce(trim(getEmptyIfValZero(slot_loss)),'')='')  and (getZeroIfValEmpty(CLASS) like '0' "
			+ "or coalesce(trim(CLASS),'')='' or CLASS is NULL) AND UPPER(CAPACITY_TYPE)='FULL' and"
			+ " (UPPER(REMARKS_TDR) not LIKE '%FLEXI%' and LOWER(REMARKS_TDR) not LIKE '%flexi%') THEN CAPACITY_TYPE  END) D45, "
			
			+ "  COUNT(CASE WHEN (CTR_SIZE='40' )  AND (SET_TEMP IS NULL or coalesce(trim(SET_TEMP),'')='') "
			+ "AND (getEmptyIfValZero(slot_loss) IS NULL or coalesce(trim(getEmptyIfValZero(slot_loss)),'')='')  "
			+ " AND UPPER(CAPACITY_TYPE)='FULL' and (ISO_SIZE_TYPE='45G0' or ISO_SIZE_TYPE='45G1' or ISO_SIZE_TYPE='4500.0'"
			+ " or ISO_SIZE_TYPE='4510.0' or ISO_SIZE_TYPE='4532.0' or ISO_SIZE_TYPE='4500' or ISO_SIZE_TYPE='4510' or ISO_SIZE_TYPE='4532')  "
			+ "and (getZeroIfValEmpty(CLASS) like '0' or CLASS is null or   coalesce(trim(CLASS),'')='') THEN CAPACITY_TYPE  END) DH40, "
			
			+ "   COUNT(CASE WHEN CTR_SIZE='20'AND UPPER(CAPACITY_TYPE)='FULL' and  "
			+ " SET_TEMP IS NULL and  (getZeroIfValEmpty(CLASS) not like '0' and CLASS is not null) THEN CLASS  END) D20_IMCO, "
			+ "  COUNT(CASE WHEN CTR_SIZE='20'AND UPPER(CAPACITY_TYPE)='FULL'   "
			+ " and  (getZeroIfValEmpty(CLASS) not like '0' and CLASS is not null and coalesce(trim(CLASS),'')<>'' and CLASS not like '5.1')"
			+ " and (SET_TEMP IS NULL or coalesce(trim(SET_TEMP),'')='') AND (getEmptyIfValZero(slot_loss) IS NULL "
			+ "or coalesce(trim(getEmptyIfValZero(slot_loss)),'')='') and (UPPER(REMARKS_TDR) not LIKE '%FLEXI%'"
			+ " and LOWER(REMARKS_TDR) not LIKE '%flexi%') THEN CLASS  END) OGDI20, "
			+ ""
			+ "  COUNT(CASE WHEN CTR_SIZE='20'AND UPPER(CAPACITY_TYPE)='FULL'   "
			+ " and  (getZeroIfValEmpty(CLASS) not like '0' and CLASS is not null and CLASS not like '5.1' and coalesce(trim(CLASS),'')<>'') and (SET_TEMP IS NULL or coalesce(trim(SET_TEMP),'')='') and (UPPER(REMARKS_TDR) not LIKE '%FLEXI%' and LOWER(REMARKS_TDR) not LIKE '%flexi%')  and  (getEmptyIfValZero(slot_loss) IS NULL or coalesce(trim(getEmptyIfValZero(slot_loss)),'')='')  THEN CLASS  END) DI20,  "
			+ " COUNT(CASE WHEN CTR_SIZE='20'AND UPPER(CAPACITY_TYPE)='FULL'    and  (getZeroIfValEmpty(CLASS) not like '0' and CLASS is not null and CLASS not like '5.1' and coalesce(trim(CLASS),'')<>'') and (SET_TEMP IS NULL or coalesce(trim(SET_TEMP),'')='') and (UPPER(REMARKS_TDR) not LIKE '%FLEXI%' and LOWER(REMARKS_TDR) not LIKE '%flexi%')  and  (getEmptyIfValZero(slot_loss) IS not NULL and coalesce(trim(getEmptyIfValZero(slot_loss)),'')<>'')  THEN CLASS  END) OOGI20,  "
			+ "  COUNT(CASE WHEN CTR_SIZE='40'  AND UPPER(CAPACITY_TYPE)='FULL' and  SET_TEMP IS NULL and (getZeroIfValEmpty(CLASS) not like '0' and CLASS is not null and CLASS not like '5.1') and (UPPER(REMARKS_TDR) not LIKE '%FLEXI%' and LOWER(REMARKS_TDR) not LIKE '%flexi%') THEN CLASS  END) D40_IMCO,  "
			+ " COUNT(CASE WHEN CTR_SIZE='40'  AND UPPER(CAPACITY_TYPE)='FULL'  and (getZeroIfValEmpty(CLASS) not like '0' and CLASS is not null and coalesce(trim(CLASS),'')<>'' and CLASS not like '5.1') and (SET_TEMP IS NULL or coalesce(trim(SET_TEMP),'')='') AND (getEmptyIfValZero(slot_loss) IS NULL or coalesce(trim(getEmptyIfValZero(slot_loss)),'')='') and (UPPER(REMARKS_TDR) not LIKE '%FLEXI%' and LOWER(REMARKS_TDR) not LIKE '%flexi%') THEN CLASS  END)  OGDI40, "
			+ "  COUNT(CASE WHEN CTR_SIZE='45'  AND UPPER(CAPACITY_TYPE)='FULL'  and (getZeroIfValEmpty(CLASS) not like '0' and CLASS is not null and coalesce(trim(CLASS),'')<>'' and CLASS not like '5.1') and (SET_TEMP IS NULL or coalesce(trim(SET_TEMP),'')='') AND (getEmptyIfValZero(slot_loss) IS NULL or coalesce(trim(getEmptyIfValZero(slot_loss)),'')='') and (UPPER(REMARKS_TDR) not LIKE '%FLEXI%' and LOWER(REMARKS_TDR) not LIKE '%flexi%') THEN CLASS  END)  OGDI45,   "
			+ "COUNT(CASE WHEN CTR_SIZE='40'  AND UPPER(CAPACITY_TYPE)='FULL'  and (getZeroIfValEmpty(CLASS) not like '0' and CLASS is not null and coalesce(trim(CLASS),'')<>'' and CLASS not like '5.1') and (SET_TEMP IS NULL or coalesce(trim(SET_TEMP),'')='')  and (UPPER(REMARKS_TDR) not LIKE '%FLEXI%' and LOWER(REMARKS_TDR) not LIKE '%flexi%')  and  (getEmptyIfValZero(slot_loss) IS NULL or coalesce(trim(getEmptyIfValZero(slot_loss)),'')='')  THEN CLASS  END)  DI40,  "
			+ "COUNT(CASE WHEN CTR_SIZE in ('40','45')  AND UPPER(CAPACITY_TYPE)='FULL'  and (getZeroIfValEmpty(CLASS) not like '0' and CLASS is not null and coalesce(trim(CLASS),'')<>'' and CLASS not like '5.1') and (SET_TEMP IS NULL or coalesce(trim(SET_TEMP),'')='')  and (UPPER(REMARKS_TDR) not LIKE '%FLEXI%' and LOWER(REMARKS_TDR) not LIKE '%flexi%')  and  (getEmptyIfValZero(slot_loss) IS not NULL and coalesce(trim(getEmptyIfValZero(slot_loss)),'')<>'')  THEN CLASS  END)  OOGI40,  "
			+ " COUNT(CASE WHEN CTR_SIZE='45'  AND UPPER(CAPACITY_TYPE)='FULL'  and (getZeroIfValEmpty(CLASS) not like '0' and CLASS is not null and coalesce(trim(CLASS),'')<>'' and CLASS not like '5.1') and (SET_TEMP IS NULL or coalesce(trim(SET_TEMP),'')='') and (UPPER(REMARKS_TDR) not LIKE '%FLEXI%' and LOWER(REMARKS_TDR) not LIKE '%flexi%')  and  (getEmptyIfValZero(slot_loss) IS NULL or coalesce(trim(getEmptyIfValZero(slot_loss)),'')='')  THEN CLASS  END)  DI45,   COUNT(CASE WHEN (CTR_SIZE='40' or  CTR_SIZE='45')  AND UPPER(CAPACITY_TYPE)='FULL'  and (getZeroIfValEmpty(CLASS) not like '0' and CLASS is not null and  CLASS like '5.1') and (SET_TEMP IS NULL or coalesce(trim(SET_TEMP),'')='') THEN CLASS  END)  IMC5140, "
			+ "   COUNT(CASE WHEN CTR_SIZE='20'  AND UPPER(CAPACITY_TYPE)='FULL'  and (getZeroIfValEmpty(CLASS) not like '0' and CLASS is not null and coalesce(trim(CLASS),'')<>'' and  CLASS like '5.1') and (SET_TEMP IS NULL or coalesce(trim(SET_TEMP),'')='') THEN CLASS  END)  IMC5120,   COUNT(CASE WHEN CTR_SIZE='20' AND (getZeroIfValEmpty(CLASS) like '0' or coalesce(trim(CLASS),'')='') and   (SET_TEMP IS NOT NULL and  coalesce(trim(SET_TEMP),'')<>'') THEN SET_TEMP  END) R20,    COUNT(CASE WHEN CTR_SIZE='40' AND (getZeroIfValEmpty(CLASS) not like '0' and coalesce(trim(CLASS),'')<>'') and UPPER(CAPACITY_TYPE)='FULL' and (SET_TEMP IS NOT NULL and  coalesce(trim(SET_TEMP),'')<>'') THEN SET_TEMP  END) RI40, "
			+ "COUNT(CASE WHEN CTR_SIZE='20' AND (getZeroIfValEmpty(CLASS) not like '0' and coalesce(trim(CLASS),'')<>'') and UPPER(CAPACITY_TYPE)='FULL' and (SET_TEMP IS NOT NULL and  coalesce(trim(SET_TEMP),'')<>'') THEN SET_TEMP  END) RI20, "
			+ "COUNT(CASE WHEN CTR_SIZE='40' AND (getZeroIfValEmpty(CLASS) like '0' or coalesce(trim(CLASS),'')='') and (SET_TEMP IS NOT NULL and  coalesce(trim(SET_TEMP),'')<>'')  THEN SET_TEMP  END) R40,  COUNT(CASE WHEN CTR_SIZE='40' AND (getZeroIfValEmpty(CLASS) like '0' or coalesce(trim(CLASS),'')='') and (ISO_SIZE_TYPE='4530.0'  or ISO_SIZE_TYPE='4532.0' or ISO_SIZE_TYPE='4530'  or ISO_SIZE_TYPE='4532' or ISO_SIZE_TYPE='45R1' or ISO_SIZE_TYPE='45R8') and (SET_TEMP IS NOT NULL and  coalesce(trim(SET_TEMP),'')<>'') THEN SET_TEMP  END) RH40, "
			+ "COUNT(CASE WHEN CTR_SIZE='20' and (getEmptyIfValZero(slot_loss)  IS NOT NULL and coalesce(trim(getEmptyIfValZero(slot_loss)),'')<>'')  THEN SLOT_LOSS  END)  OOG20, "
			+ "COUNT(CASE WHEN CTR_SIZE='40' and (getEmptyIfValZero(slot_loss)  IS NOT NULL and coalesce(trim(getEmptyIfValZero(slot_loss)),'')<>'')  THEN SLOT_LOSS  END)  OOG40, "
			+ "   COUNT(CASE WHEN CTR_SIZE='20' and UPPER(CAPACITY_TYPE)='MT' THEN CAPACITY_TYPE  END) M20, "
			+ " COUNT(CASE WHEN (CTR_SIZE='40') and UPPER(CAPACITY_TYPE)='MT' THEN CAPACITY_TYPE  END) M40, "
			+ " COUNT(CASE WHEN (CTR_SIZE='45') and UPPER(CAPACITY_TYPE)='MT' THEN CAPACITY_TYPE  END) M45, "
			+ " COUNT(CASE WHEN (CTR_SIZE='40') and (ISO_SIZE_TYPE='45G0' or ISO_SIZE_TYPE='45G1' or ISO_SIZE_TYPE='4500.0' or ISO_SIZE_TYPE='4510.0'  or ISO_SIZE_TYPE='4532.0'  or ISO_SIZE_TYPE='4500' or ISO_SIZE_TYPE='4510'  or ISO_SIZE_TYPE='4532')   and UPPER(CAPACITY_TYPE)='MT' THEN CAPACITY_TYPE  END) MH40, "
			+ "   COUNT(CASE WHEN CTR_SIZE='20' and UPPER(CAPACITY_TYPE)='MT' and CLASS IS NOT NULL and CLASS not like '5.1'  and coalesce(trim(CLASS),'')<>''  THEN CAPACITY_TYPE  END) MI20, "
			+ "  COUNT(CASE WHEN (CTR_SIZE='40'OR CTR_SIZE='45') and UPPER(CAPACITY_TYPE)='MT' "
			+ " and CLASS IS NOT NULL and CLASS not like '5.1' and coalesce(trim(CLASS),'')<>'' THEN CAPACITY_TYPE  END) MI40, "
			+ "  COUNT(CASE WHEN (CTR_SIZE='40') and (UPPER(REMARKS_TDR) "
			+ "LIKE '%FLEXI%' or LOWER(REMARKS_TDR)  LIKE '%flexi%') THEN REMARKS_TDR  END) flexi40,   COUNT(CASE WHEN (CTR_SIZE='20') "
			+ "and (UPPER(REMARKS_TDR)  LIKE '%FLEXI%' or LOWER(REMARKS_TDR)  LIKE '%flexi%') THEN REMARKS_TDR  END) flexi20, "
			+ "  COUNT(CASE WHEN (CTR_SIZE='40') and (UPPER(REMARKS_TDR) "
			+ "LIKE '%ODO%' or LOWER(REMARKS_TDR)  LIKE '%odo%') THEN REMARKS_TDR  END) ODO40,   COUNT(CASE WHEN (CTR_SIZE='20') "
			+ "and (UPPER(REMARKS_TDR)  LIKE '%ODO%' or LOWER(REMARKS_TDR)  LIKE '%odo%') THEN REMARKS_TDR  END) ODO20 , "
			+ "SUM(Weight)as weight, array_to_string(array_agg(container_no), ',') AS portnet_msg_id, array_to_string(array_agg(distinct REMARKS_TDR), ' ') AS REMARKS_TDR   ,  sum(cast(SLOT_LOSS as double precision))  OOG_SLOT_LOSS,special_type,shipment_term_dpa "
			+ " from   (select MSG_ID,  VESSEL_ID,  VOYAGE_ID,     SLOT_AC,  ETD,  POL_CODE, "
			+ "POD_CODE,  POT_CODE, FPOD_CODE,  POL_SEQ,  POD_SEQ, CONTAINER_NO,  STOWAGE,  CTR_SIZE,  WEIGHT,  CAPACITY_TYPE,   CLASS,  SET_TEMP, "
			+ " CASE    WHEN SLOT_LOSS like 'Y%' THEN '1'  WHEN SLOT_LOSS like  'N%' THEN '0'  else SLOT_LOSS  END AS  SLOT_LOSS, "
			+ "  REMARKS_TDR,  REMARKS_SLOT, "
			+ " RF_FLAG,  OOG_FLAG,  LOCAL_TS_IND,  THRU_BL_FLAG,  DF_FLAG,  HIGHCUBE_FLAG,  FT_CTR_SIZE,  FT_CTR_TYPE,  DG_FLAG,  FT_MLO,  FT_SLOT_AC, "
			+ "BUNDLE_FLAG,  ORIG_REM_SLOT,  ISO_SIZE_TYPE,  CREATED_DATE,  PORTNET_MSG_ID,  SLOT_SIZE,  to_char(SAILING_DATE,'DD-MM-YYYY HH24:MI:SS') as SAILING_DATE,subslot, STACK_TYPE,  TDR_COVERT_FLAG,special_type,shipment_term_dpa "
			+ "  from     FT_CTR_DTL where VESSEL_ID =  ?  and VOYAGE_ID =? and POL_SEQ||'-'||POL_CODE=? ";

	public static String GET_BOOKING_FOR_VOYAGE ="select coalesce(pol,'') pol,coalesce(pod,'') pod, POLSEQ, podseq,coalesce(mlo,'') mlo,M20,M40,M45,D20,  D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,MI20,MI40,coalesce(slot,'') slot,coalesce(stack,'') stack,remarks,coalesce(OOG_SLOT_LOSS,'0') OOG_SLOT_LOSS from BOOKING_REQUEST_DETAIL where book_req_id in "
			+ " (select BOOK_REQ_ID from BOOKING_REQUEST_HEADER where  VOYAGE_NO=? ) and  pol=? and POLSEQ=? and pod=? and mlo=? and slot=?   and subslot=? and fpod=? and podseq=? ";

	public static String GET_ALL_BOOKING_FOR_VOYAGE = "select coalesce(pol,'') pol,coalesce(pod,'') pod,coalesce(POLSEQ,'') POLSEQ,coalesce(podseq,'') podseq,coalesce(mlo,'') mlo,M20,M40,M45,D20 "
			+ " D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,MI20,MI40,coalesce(slot,'') slot,coalesce(stack,'') stack,remarks"
			+ " from BOOKING_REQUEST_DETAIL where book_req_id in (select BOOK_REQ_ID from BOOKING_REQUEST_HEADER"
			+ " where  VOYAGE_NO=? ) and  pol=? and POLSEQ=? ";

	public static String GET_MLO_DATA = "select mlo_short_name,mlo_code from MLO_MASTER order by mlo_short_name";

	public static String GET_PORT_DATA = "select port_iso_code,port_code from port_master order by port_code";

	public static String GET_COUNT_DATA = "select countdata,BOOK_DTL_ID as bookingdtldata , PODSEQ from("
			+ " select count(*) as countdata,array_to_string(array_agg(book_dtl_id), ',') as BOOK_DTL_ID ,max(PODSEQ) as PODSEQ "
			+ " from BOOKING_REQUEST_DETAIL where book_req_id in (select BOOK_REQ_ID from BOOKING_REQUEST_HEADER"
			+ " where  VOYAGE_NO=? ) and  pol=? and POLSEQ=? and pod=? and mlo=? and slot=? and subslot=? and fpod=? ";

	public static String INSERT_MULTIPLE_DATA = "insert into LOADING_SUMMARY(total_moves,LOADING_ID,LOADING_DT,VOYAGE_ID,BOOK_DTL_ID, "
			+ " POL,POD,FPOD, "
			+ " MLO,SHIPPER_ID,"
			+ " NO_OF_TEUS,TOTAL_WEIGHT,"
			+ " OOG_SLOT_LOSS,MH40,DH40,RH40,DI20,DI40,STATUS,PORT_SEQUENCE,REMARKS,"
			+ " CREATED_BY,CREATED_DT,"
			+ " TRANSSHIPMENT_COMPLETION_FLAG,EXVOYAGE,BL_GENERATED,"
			+ " SAILING_DT,POD_SEQ,SLOT_CODE,FLAG,"
			+ " MI20,MI40,STACK_TYPE,M20,"
			+ " M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,WO_NO,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,SPECIAL,"
			+ " INVOICE_TO,SUBSLOT,IS_DPA,SHIPMENT,di45,odo20,odo40,oogi20,oogi40,BILLING_TERMS)"
			+ " select (D20+D40+D45+R20+R40+OOG20+OOG40+RI20+RI40+FLEXI_20+FLEXI_40+IM51_20+IM51_40+M45+m40+m20) as total_moves,?,now(),VOYAGE_NO,BOOK_DTL_ID,POL,POD,FPOD,MLO,SHIPPER,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,"
			+ " MH40,DH40,RH40,DI20,DI40,1,POLSEQ,REMARKS,?,now(),'B',EX_VOYAGE,CASE WHEN FLAG in ('0','1') THEN 'B' ELSE 'C' END as bl_generated,to_timestamp(?,'dd-mm-yyyy hh24:mi:ss'),"
			+ " PODSEQ,SLOT,FLAG,MI20,MI40,STACK,M20,M40,M45,"
			+ " D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,"
			+ " WO_NO,FLEXI_20,FLEXI_40,IM51_20,IM51_40,SPECIAL,INVOICE_TO,SUBSLOT,'Y',SHIPMENT,di45,odo20,odo40,oogi20,oogi40,BILLING_TERMS "
			+ " from BOOKING_REQUEST_DETAIL,BOOKING_REQUEST_HEADER where BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID and  BOOK_DTL_ID =? and APPROVED_BY is null";

	public static String getAutoGenerateLoadingId = "select 'LO' || nextval('LOADING_ID_SEQ')";

	public static String APPROVEBOOKING = "update BOOKING_REQUEST_DETAIL set approved_by = 'Y', approved_date = now(), status='C',MODIFIED_BY=?,MODIFIED_DATE=now() where BOOK_DTL_ID =?";

	
	public static String UNAPPROVEBOOKING = "update BOOKING_REQUEST_DETAIL set approved_by =null, approved_date = null, status='C',MODIFIED_BY=?,MODIFIED_DATE=now() where BOOK_DTL_ID =?";
	public static String DELETE_LOADING = "delete  from loading_summary where BOOK_DTL_ID =?";

	
	public static String CHECK_APPROVE_OR_NOT = "select count(*) exist from LOADING_SUMMARY where BOOK_DTL_ID =?";

	public static String GET_SLOT_LOSS = "select coalesce(OOG_SLOT_LOSS,0) as slotloss,SHIPMENT,flag,CASE WHEN FLAG in ('0','1') THEN 'B' ELSE 'C' END as bl_generated,IMCHARGE,INVOICE_TO,WO_NO,EX_VOYAGE,special,BILLING_TERMS from BOOKING_REQUEST_DETAIL  where book_dtl_id=?";

	public static String INSERT_LOADING ="insert into LOADING_SUMMARY(LOADING_ID,LOADING_DT,VOYAGE_ID,BOOK_DTL_ID, "
			+ " POL,POD, "
			+ " MLO,"
			+ " NO_OF_TEUS,TOTAL_WEIGHT,"
			+ " OOG_SLOT_LOSS,MH40,DH40,RH40,DI20,DI40,STATUS,PORT_SEQUENCE,REMARKS,"
			+ " CREATED_BY,CREATED_DT,"
			+ " TRANSSHIPMENT_COMPLETION_FLAG,BL_GENERATED,"
			+ " SAILING_DT,POD_SEQ,SLOT_CODE,FLAG,"
			+ " MI20,MI40,STACK_TYPE,M20,"
			+ " M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,IS_DPA,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,SPECIAL,SHIPPER_ID,FPOD,subslot,SHIPMENT,INCHARGE,INVOICE_TO,WO_NO,EXVOYAGE,di45,odo20,odo40,oogi20,oogi40,BILLING_TERMS) "
			+ "values ( ?,now(),?,?,?,?,?,?,?,?,?,?,?,?,?,1,?,?,?,now(),'B',?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Y' ,?,?,?,?,?,?,"
			+ "?,?,?,?,?,?,?,?"
			+ ",?,?,?,?,?)";

	public static String UPDATE_CONTAINERS = "update  LOADING_SUMMARY set where MH40=MH40+?,DH40=DH40+?,RH40=RH40+?,DI20=DI20+?,DI40=DI40+?,MI20=MI20+?,MI40=MI40+?,"
			+ "M20=M20+?,M40=M40+?,M45=M45+?,D20=D20+?,D40=D40+?,D45=D45+?,R20=R20+?,R40=R40+?,OOG20=OOG20+?,OOG40=OOG40+?,RI20=RI20+?,RI40 =RI40+?,OOG_SLOT_LOSS=OOG_SLOT_LOSS+? where BOOK_DTL_ID=?";

	public final static String GET_BOOKING_REQUEST_ROWID = "select 'B'|| nextval('booking_header_id_seq')";

//	public final static String GET_BOOKING_DETAIL_ROWID = "select 'BD'|| nextval('booking_detail_id_seq')";
	
	public final static String GET_BOOKING_DETAIL_ROWID =
		    "SELECT 'MOBK' || ? || ? || nextval('booking_detail_id_seq') AS bookingDetailId";

	public final static String INSERT_BOOKING_HEADER = "insert into BOOKING_REQUEST_HEADER(BOOK_REQ_ID,VESSEL_ID,VOYAGE_NO,SECTOR_ID,TRANSHIPMENT_TYPE,"
			+ " BOOKING_MODE,CREATED_BY,CREATED_DATE) values (?,?,?,?,'BOOKING','A',?,now())";

	public final static String BOOKING_HEADER = "select BOOK_REQ_ID from BOOKING_REQUEST_HEADER where VESSEL_ID=? and VOYAGE_NO=?";

	public final static String INSERT_BOOKING_DETAILS = "insert into BOOKING_REQUEST_DETAIL(BOOK_REQ_DT,BOOK_REQ_ID,BOOK_DTL_ID,POL,POD,FPOD,MLO,TOTAL_TUES,WEIGHT,"
			+ "OOG_SLOT_LOSS,"
			+ " MH40,DH40,RH40,DI20,DI40,STATUS,POLSEQ,REMARKS,CREATED_BY,CREATED_DATE,"
			+ " PODSEQ,SLOT,FLAG,MI20,MI40,STACK,M20,M40,M45,"
			+ " D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,FLEXI_20,FLEXI_40,IM51_20,IM51_40,SPECIAL,IS_DPA,shipper) "
			+ "values(now(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),"
			+ "?,?,?,?,?,"
			+ "?,?,?,?,?,"
			+ "?,?,?,?,?,"
			+ "?,?,?,?,?,"
			+ "?,?,?,'Y',?)";

	public final static String GET_SERVICE = "select sector_id from voyage where voyage_id=?";

	public final static String GET_SLOT_EXISTS = "select count(*) as countdata from slot_msg_dtl smd left outer join slot_msg_hdr smh on smd.slot_msg_id=smh.slot_msg_id where voyage_no=?	 and pol_seq=? and is_dpa='Y'";

	public final static String GET_FT_CTRL_EXISTS = "select count(*) as countdata from ft_ctr_dtl  where voyage_id=? and  pol_seq=? and pol_code=? and pod_code=?";

	public final static String GET_FT_CTRL_POL_EXISTS = "select count(*) as countdata from ft_ctr_dtl  where voyage_id=? and  pol_seq=? and pol_code=? ";

	public final static String INSERT_INTO_SLOT_HDR = "INSERT INTO SLOT_MSG_HDR (SLOT_MSG_ID, SLOT_MSG_DT, VESSEL_ID, VOYAGE_NO, PORT, SAILING_DT, CREATED_DT,CREATED_BY)"
			+ " VALUES(" + "	?,now(),?,?,?,now(),?,now())";

	public final static String INSERT_INTO_SLOT_DTL = "INSERT INTO SLOT_MSG_DTL (SLOT_MSG_DTL_ID, SLOT_MSG_ID, MLO_CODE,SLOT, STOWAGE, CONTAINER_NO, SLOT_SIZE, POL, POD, WEIGHT, MLO_SHRT_NAME, CONTR_TYPE, CLAS, REFER_TEMP, SLOT_LOSS,"
			+ "FPOD, REMARKS,POL_SEQ,SETTING,stack_type,is_dpa,subslot,VGM,Signing_Party,Weighing_Method,Ref_number, un_no) select 'SMD'|| nextval('SLOT_MSG_DTL_SEQ') as seq   ,?,"
			+ "CASE WHEN trim(FT_SLOT_AC) like 'MARSALINER' THEN  ( CASE WHEN ( SIMCOMPANYCODE(FT_MLO) is not null OR  SIMCOMPANYCODE(FT_MLO) <> '') then  SIMCOMPANYCODE(FT_MLO) ELSE  SIMCOMPANYCODE(FT_MLO) END) ELSE  SIMCOMPANYCODE(FT_MLO) END,SIMCompanyCode(trim(FT_SLOT_AC)),case When COALESCE(btrim(stowage::text), ''::text)  = '' or stowage is null  then 101010 ELSE cast(stowage as double precision)  END STOWAGE ,Container_no,ctr_Size,POL_code,POD_code,Weight,CASE WHEN trim(FT_SLOT_AC) like 'SSF' THEN  ( CASE WHEN ( SIMCOMPANYCODE(FT_MLO) is not null OR  SIMCOMPANYCODE(FT_MLO) <> '') then  FT_MLO ELSE  FT_MLO END) ELSE  FT_MLO END,capacity_type,class,set_temp,Slot_loss,Fpod_code,REMARKS_TDR,POL_SEQ,"
			+ " set_temp,stack_type,'Y' dpaslot,SIMCOMPANYCODE(subslot),VGM,Signing_Party,Weighing_Method,Ref_number, un_no from ft_ctr_dtl where voyage_id=? and pol_seq=?";

	public final static String GET_SLOT_MSG_ID = "select 'SM'|| nextval('SLOT_MSG_HDR_ID_SEQ')";

	public final static String GET_SLOT_DTL_ID = "select 'SMD'||nextval('SLOT_MSG_DTL_SEQ')";

	public final static String UPDATE_FT_CTRL_DTL = "update FT_CTR_DTL set  tdr_covert_flag ='Y' where voyage_id=? and POL_CODE=? and POL_SEQ=? and pod_code=? and pod_seq=?";
	
	public final static String GET_FT_TRANS_DATA="select distinct voyage_id,pol_code,pod_code,ft_mlo from ft_ctr_dtl where stack_type in ('VERESK','TASS','MARSALINER') and voyage_id=?  and pol_seq=? and pol_code=? ";
	
	
	
	public static String RE_UPDATE_DATA = "UPDATE TRANS_DISCHARGE_LOAD SET  BOOK_DTL_ID =NULL,CURR_VOYAGE=NULL,CURR_ROTATION=NULL,CURR_VESSEL=NULL,CURR_PORTSEQ=NULL WHERE   dis_load_id in (select dis_load_id from  trans_disc_slot_msg(?,?,?,?))";
	
	public static String UPDATE_CONTAINER_TYPE="select * from update_container_type_variance (?,?)";
	
	public static String CHECK_LOADING_EXISTS="select count(*) from loading_summary where is_dpa='Y' and voyage_id=? and pol=?  and port_sequence=? and pod=?";
	
	public static String REMOVE_TRANS_CONTAINERS="delete from slot_msg_dtl  where slot_msg_id in (select slot_msg_id from slot_msg_hdr where voyage_no=?) and pol=? and pol_seq=? and is_trans='Y' ";
	
	
	public static String DELETE_DUPLICATE_CONTAINER= "delete from slot_msg_dtl where slot_msg_dtl_id in (select slot_msg_dtl_id from (select * from slot_msg_dtl,slot_msg_hdr  where  slot_msg_hdr.slot_msg_id=slot_msg_dtl.slot_msg_id )a "+
			" inner join ("+
		" select count(*),pol,pod,fpod,mlo_code,container_no,voyage_no from slot_msg_dtl,slot_msg_hdr where slot_msg_hdr.slot_msg_id=slot_msg_dtl.slot_msg_id"+
		 " and voyage_no=?"+
		 " group by  pol,pod,fpod,mlo_code,container_no,voyage_no having count(*)>1)b"+
 " using (pol,pod,fpod,mlo_code,container_no,voyage_no) where  voyage_no=? and (is_dpa is null or is_dpa ='' or is_dpa ='N'))";
	
	public static String GET_TDL_EXACT_COUNT = "select count(*) from trans_discharge_load  where  AGENT_VOYAGE_NUMBER=? and origin_port=?  and  MLO=? and  pot1::text  =  ? and DISTINATION_PORT=? and (book_dtl_id is null or book_dtl_id ='') and shipment_term='TBL'   and get_company(null_or_empty(sub_slot,'BA1000'))=? and line_code=? ";
	
	public static String TS_Duplicate_count = "select count(*) from booking_request_detail where  transhipment_dtl_id = ? and pol=? and pod=? and fpod=? and total_tues=? and weight=? and book_req_id=? ";

}
