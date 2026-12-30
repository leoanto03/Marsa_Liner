package com.feedertech.operations.loading.transhipmentloading;

public class TransLoadingQueryUtil {
	
	
	public final static String FIND_TRANSHIPMENT_DETAILID="select rotation,columnsrota,exvoyage_no from (select  rotation,columnsrota,array_to_string(array_agg(distinct voyage_no), ',') exvoyage_no from ( "
			+ "select  td.transhipment_dtl_id,booking_req_dtl_id,td.POL||'-'||td.POT1 || case when td.POT2 is not null and "
			+ "coalesce(trim(td.POT2),'')<>'' then '-'||td.POT2 "
			+ "when td.POT3 is not null and coalesce(trim(td.POT3),'')<>'' then '-'||td.POT3 "
			+ "when td.POT4 is not null and coalesce(trim(td.POT4),'')<>'' then '-'||td.POT4 "
			+ "ELSE '' END ||'-'||td.FPOD rotation, "
			+ "'POL'||'-'||'POT1' || case when POT2 is not null and "
			+ "coalesce(trim(td.POT2),'')<>'' then '-'||'POT2' "
			+ "when td.POT3 is not null and coalesce(trim(td.POT3),'')<>'' then '-'||'POT3' "
			+ "when td.POT4 is not null and coalesce(trim(td.POT4),'')<>'' then '-'||'POT4' "
			+ "ELSE '' END ||'-'||'FPOD' columnsrota ,bh.voyage_no "
			+ "from transhipment_request_header th, "
			+ "transhipment_request_detail td,booking_request_header bh,booking_request_detail bd  where th.book_req_id=  td.book_req_id and "
			+ "bd.book_req_id=  bh.book_req_id and  (td.booking_req_dtl_id=bd.book_dtl_id or td.transhipment_dtl_id=bd.transhipment_dtl_id) "
			+ "order by bd.book_dtl_id)a group by rotation,columnsrota)  b where array_length(regexp_split_to_array(rotation, '-'),1)-1<>array_length(regexp_split_to_array(exvoyage_no, ','),1) and  rotation is not null ";

	public final static String CHECK_ASSIGN_VOYAGE = " select count(*) countdata from   BOOKING_REQUEST_DETAIL   "
			+ "			INNER JOIN TRANSHIPMENT_REQUEST_DETAIL  "
			+ " on (BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID  "
			+ " or BOOKING_REQUEST_DETAIL.book_dtl_id =TRANSHIPMENT_REQUEST_DETAIL.booking_req_dtl_id)"
			+ " where TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=? and BOOKING_REQUEST_DETAIL.APPROVED_BY is not null "
			+ " and BOOKING_REQUEST_DETAIL.APPROVED_DATE is not null";

	public final static String UPDATE_BOOKING_DETAIL = "UPDATE BOOKING_REQUEST_DETAIL set fpod=?,M20 =?,M40=?,M45=?, D20=?,D40=?, D45=?,R20=?,R40=?,OOG20 =?,OOG40=?,RI20=?,RI40=?,MH40=?,DH40=?,RH40 = ?,DI20=?, DI40=?,MI20=?,MI40=?,TOTAL_TUES = ? ,WEIGHT = ?,OOG_SLOT_LOSS=?,WO_NO=?,IMCHARGE=?,INVOICE_TO =SIMCOMPANYCODE(?),SHIPMENT=?,SHIPPER=?,FLEXI_20=?,FLEXI_40=?,IM51_20=?,IM51_40=?,SPECIAL=?,MODIFIED_BY=?,MODIFIED_DATE=now(),status='P'  where  BOOKING_REQUEST_DETAIL.BOOK_DTL_ID in(select BOOKING_REQUEST_DETAIL.BOOK_DTL_ID "
			+ " from  BOOKING_REQUEST_DETAIL "
			+ " INNER JOIN TRANSHIPMENT_REQUEST_DETAIL on  "
			+ " BOOKING_REQUEST_DETAIL.BOOK_DTL_ID =TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID  where TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=?)";

	public final static String CHECK_PORT_ISO_POL_POD = " select count(*) from ( " + "select port_iso_code from port_master where port_code=?) a,"
			+ " (" + "select port_iso_code from port_master where port_code=?) b " + " where a.port_iso_code=b.port_iso_code";

	public final static String UPDATE_TRANSHIPMENT_BOOKING_DETAIL = "UPDATE TRANSHIPMENT_REQUEST_DETAIL set MLO=?, POT2=?,POT3=?,POT4=?,FPOD=? ,SLOT=?,M20 =?,M40=?,M45=?, D20=?,D40=?, D45=?,R20=?,R40=?,OOG20 =?,OOG40=?,RI20=?,RI40=?,MH40=?,DH40=?,RH40 = ?,DI20=?, DI40=?,MI20=?,MI40=?,TOTAL_TUES = ? ,WEIGHT = ?,OOG_SLOT_LOSS=?,REMARKS = ?,WO_NO=?,STACK = ?,IMCHARGE=?,INVOICE_TO =SIMCOMPANYCODE(?),SHIPMENT=?,SHIPPER=?, FLAG23=?,FLAG34=?,FLAG4F=?,FLEXI_20=?,FLEXI_40=?,IM51_20=?,IM51_40=?,SPECIAL=?,MODIFIED_BY=?,MODIFIED_DATE=now(),TRANSHIPMENTSELECT=?,ex_voyage=? where TRANSHIPMENT_DTL_ID = ?";

	public final static String UPDATE_TRANSHIPMENT_BOOKING_EXISTING = "UPDATE TRANSHIPMENT_REQUEST_DETAIL set POT2=?,"
			+ "POT3=?,POT4=?,FPOD=?, MODIFIED_BY=?,MODIFIED_DATE=now(),TRANSHIPMENTSELECT=?,REMARKS = ?,FLAG23=?,FLAG34=?,FLAG4F=? where TRANSHIPMENT_DTL_ID= ?";

	public final static String SLOT_CHANGE = "update slot_msg_dtl set FPOD=? where slot_msg_id in (select slot_msg_id from slot_msg_hdr where voyage_no=? and PORT=?) and POL=? and POD=? and FPOD=? and MLO_CODE=? ";

	public final static String CHECKING_POL = "select fpod,port_iso_code,Flag23, Flag34, Flag4F,TranShipmentselect from TRANSHIPMENT_REQUEST_DETAIL Inner join port_master on port_code=fpod where TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =?";

	public final static String UPDATE_LOADING_SUMMARY = "update loading_summary set  pot2=? , pot3=? , pot4=?,fpod=?,MODIFIED_BY=?,MODIFIED_DT=now(),remarks=?  where  book_dtl_id in (select TRANSHIPMENT_REQUEST_Detail.BOOKING_REQ_DTL_ID from TRANSHIPMENT_REQUEST_Detail where   TRANSHIPMENT_DTL_ID =? limit 1)";

	public final static String UPDATE_BILL_OF_LOADING = "update  BILL_OF_LADING_HDR set fpod=? where loading_no in ( "
			+ " select  loading_summary.loading_id from TRANSHIPMENT_REQUEST_Detail,loading_summary where TRANSHIPMENT_REQUEST_Detail.BOOKING_REQ_DTL_ID =loading_summary.book_dtl_id and  TRANSHIPMENT_DTL_ID =?)   ";

	public final static String FIRST_LEG_BOOKING = "update booking_request_detail set fpod=? ,remarks=? where book_dtl_id in (select TRANSHIPMENT_REQUEST_Detail.BOOKING_REQ_DTL_ID from TRANSHIPMENT_REQUEST_Detail where   TRANSHIPMENT_DTL_ID =? limit 1)";

	public final static String POPUPDATA = "select * from (select  (case when COMPLETED_TRANS='1' then  POT1  when (COMPLETED_TRANS='2') then POT2   when (COMPLETED_TRANS='3') then POT3   when (COMPLETED_TRANS='4') then POT4  else '' end) as pol, (case when COMPLETED_TRANS='1' then  POT2  when (COMPLETED_TRANS='2' and TOTAL_TRANSACTIONS='3') then fpod when (COMPLETED_TRANS='2' and TOTAL_TRANSACTIONS<>'3' ) then POT3 when (COMPLETED_TRANS='3' and TOTAL_TRANSACTIONS='4') then fpod when (COMPLETED_TRANS='3'  and TOTAL_TRANSACTIONS='5' ) then POT4 when (COMPLETED_TRANS='4' and COMPLETED_TRANS='5') then fpod  else '' end) as POD from TRANSHIPMENT_REQUEST_DETAIL  where COMPLETED_STATUS ='I' and TOTAL_TRANSACTIONS <> COMPLETED_TRANS)where pol=? and pod= ?";
	public static final String GET_PORTS = "select port_code,port_name  from port_master where upper(port_status)='Y' order by port_code asc";
	public static final String GET_VESSEL = "select distinct a.vessel_id as vesselName, a.vessel_id as id, a.vessel_id||'-'||vessel_name as text from voyage_POL_POD_SEQ a, vessel_master where pod = ? and pol_seq<pod_seq and a.vessel_id = vessel_code ";

	public static final String GET_PORT_SAME_ISO = "select distinct port_code from port_master where  port_iso_code in (select port_iso_code from port_master where port_code=?) and port_code<>?";

	public static final String GET_VOYAGE = "select distinct a.voyage_id AS voyageNo ,a.voyage_id AS id,a.voyage_id AS text from voyage_POL_POD_SEQ a where a.vessel_id = ?  and pod = ?  and pol_seq<pod_seq  ";
	public final static String GET_TRANS_LOADING_LIST = " SELECT bd.TRANSHIPMENT_DTL_ID as transDetailId,bh.SECTOR_ID as sector ,bd.BOOK_REQ_ID as bookingRequestId, bh.TRANSHIPMENTSELECT transhipmentSelect, bd.MLO,ml.MLO_SHORT_NAME as slotshortName,bd.pol,bd.FPOD,bd.pot1 as pot1,bd.pot2 as pot2,bd.pot3 as pot3,bd.pot4 as pot4,bd.SLOT, bd.M20, bd.M40,bd.M45,bd.D20,  bd.D40,bd.D45,bd.R20, bd.R40,bd.OOG20, bd.OOG40,bd.RI20, bd.RI40, bd.MH40, bd.DH40, bd.RH40, bd.DI20,bd.DI40,bd.MI20,bd.MI40, bd.FLEXI, bd.TOTAL_TUES, bd.WEIGHT,bd.OOG_SLOT_LOSS,bd.REMARKS, bd.WO_NO, bd.IM51,bd.STACK, bd.IMCHARGE, bd.INVOICE_TO, bd.SHIPMENT, bd.STATUS,bh.vessel_id vesselId,ve.vessel_name,bh.VOYAGE_NO voyageNo,(bd.M20+bd.D20+bd.R20+bd.OOG20+bd.RI20) as total20 ,(bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.RI40+bd.OOG40)as total40  from  TRANSHIPMENT_REQUEST_DETAIL bd INNER JOIN TRANSHIPMENT_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID inner join  mlo_master ml  on ml.mlo_code =bd.MLO inner join vessel_master ve on ve.VESSEL_CODE = bh.VESSEL_ID where ";

	public final static String updateFlag = "update TRANSHIPMENT_REQUEST_DETAIL set flag =1 where TRANSHIPMENT_DTL_ID=?";
	public final static String GET_INSERT_TRANSHIPMENT_BOOKING = "INSERT INTO TRANSHIPMENT_BOOKING_NEW (TRANSHIPMENT_DTL_ID,BOOK_REQ_ID,BOOK_DTL_ID ,MLO,POL,POD,FPOD,SLOT,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40,MH40,DH40, RH40, DI20,DI40, MI20, MI40,FLEXI,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IM51,STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,SHIPPER,CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE,PORT_SEQUENCE,POD_SEQ,BOOK_REQ_DT,VESSEL_ID,VOYAGE_NO,SECTOR_ID,EX_VOYAGE ) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),null,null,?,?,?,?,?,?,?)";
	public final static String GET_EXVOYAGE = "select voyage_no as voyageNo,TRANSHIPMENT_DTL_ID from TRANSHIPMENT_BOOKING_NEW  where pod =? and TRANSHIPMENT_DTL_ID= ?";
	public static final String MLO_SHORTNAME = "select MLO_SHORT_NAME  from mlo_master  where MLO_OR_PAYER = 'MLO'and  MLO_CODE = ? order by MLO_SHORT_NAME asc";

	// TEST
	public static final String GET_PODSEQ = "select distinct PORT_SEQUENCE ||'-'|| FROM_PORT_ID as text,PORT_SEQUENCE  as id,PORT_SEQUENCE as podSequence, FROM_PORT_ID as pod  from voyage_port  where voyage_id = ? ";
	public static final String GET_ITTPORT = "select port_code as text,port_code as id from port_master where port_iso_code in (select port_iso_code from port_master where port_code =?)";
	//public static final String GET_POLSEQ = "select distinct PORT_SEQUENCE ||'-'|| FROM_PORT_ID as text,PORT_SEQUENCE as id,PORT_SEQUENCE as polSequence, FROM_PORT_ID as pol  from voyage_port  where voyage_id = ? ";
/*	public static final String GET_POLSEQ =    "  select distinct PORT_SEQUENCE ||'-'|| FROM_PORT_ID as text,PORT_SEQUENCE as"
			                                  +   " id,PORT_SEQUENCE as polSequence, "
			                                  +   " FROM_PORT_ID as pol , eta , (eta + interval '1h' * berth_hour +  interval '1h' * stay_hrs + "
					                          +   " interval '1h' * stay_hrs_con + interval '1m' * berth_min  "
					                          +   " + interval '1m' * stay_min) as etd  from voyage_port  where voyage_id = ? ";*/
	
	
	public static final String GET_POLSEQ = "select distinct PORT_SEQUENCE ||'-'|| FROM_PORT_ID as text,PORT_SEQUENCE as id,PORT_SEQUENCE as polSequence, FROM_PORT_ID as pol  from voyage_port  where voyage_id = ? ";
/*	public static final String GET_POLSEQ_ETA =   "select distinct PORT_SEQUENCE ||'-'|| FROM_PORT_ID as text,PORT_SEQUENCE as id,"
			+ " PORT_SEQUENCE as polSequence,  FROM_PORT_ID as pol "
	        + ", to_char (eta ,'dd/mm/yyyy hh24:mi:ss') as eta  , to_char((eta + interval '1h' * berth_hour +  interval '1h' * stay_hrs + "
	        + " interval '1h' * stay_hrs_con + interval '1m' * berth_min " 
	        + " + interval '1m' * stay_min), 'dd/mm/yyyy hh24:mi:ss') as etd  from voyage_port  where voyage_id = ? and PORT_SEQUENCE = ? ";*/
	//public static final String GET_POLSEQ = "select distinct PORT_SEQUENCE ||'-'|| FROM_PORT_ID as text,PORT_SEQUENCE as id,PORT_SEQUENCE as polSequence, FROM_PORT_ID as pol  from voyage_port  where voyage_id = ? ";

	
	public static final String GET_POLSEQ_ETA  =   "  select distinct PORT_SEQUENCE ||'-'|| FROM_PORT_ID as text,PORT_SEQUENCE as id,"
			                                       + " PORT_SEQUENCE as polSequence, "
	                                              +  " FROM_PORT_ID as pol , to_char (eta ,'dd/mm/yyyy hh24:mi:ss') as eta  "
	                                              + ", coalesce(to_char((eta + interval '1h' * berth_hour +  interval '1h' * stay_hrs + "
	                                              +  " interval '1h' * stay_hrs_con + interval '1m' * berth_min  + interval '1m' * stay_min),"
	                                               + "  'dd/mm/yyyy hh24:mi:ss'),to_char (eta ,'dd/mm/yyyy hh24:mi:ss')) as etd ,rotation_no rotationno from voyage_port  "
                                            	+  "  where voyage_id = ? and PORT_SEQUENCE = ? ";
	public static final String GET_EX_VOYAGE = "select coalesce(BOOKING_REQUEST_DETAIL.EX_VOYAGE,'') as id ,coalesce(BOOKING_REQUEST_DETAIL.EX_VOYAGE,'')  as text from BOOKING_REQUEST_HEADER ,BOOKING_REQUEST_DETAIL where "
			+ " BOOKING_REQUEST_HEADER.BOOK_REQ_ID =   BOOKING_REQUEST_DETAIL.BOOK_REQ_ID and  BOOKING_REQUEST_DETAIL.Book_dtl_id in ("
			+ " select  max(BOOKING_REQUEST_DETAIL.Book_dtl_id) from BOOKING_REQUEST_DETAIL"
			+ " INNER join TRANSHIPMENT_REQUEST_DETAIL on (TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID"
			+ " or TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID=BOOKING_REQUEST_DETAIL.Book_dtl_id))";

	// CODE MODIFICATIONv

	public static final String GET_POPUP_DATA = " select distinct pol,pod,fpod from ( "
			+ " select TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID, TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect,FLAG12,FLAG23,FLAG34,FLAG4F, "
			+ " CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '1' Then (CASE WHEN FLAG12 =0 Then pot1 END ) ELSE "
			+ " (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect  like '2' Then (CASE WHEN FLAG12 =0 Then pot1 ELSE  (CASE WHEN FLAG23 =0 Then pot2 END)  END ) "
			+ " ELSE ( CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect  like '3' Then  (CASE WHEN FLAG12 =0 Then pot1 ELSE  (CASE WHEN FLAG23 =0 Then pot2 ELSE  (CASE WHEN FLAG34 =0 Then pot3 END) END)  END )"
			+ " ELSE (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '4' Then (CASE WHEN FLAG12 =0 Then pot1 ELSE  (CASE WHEN FLAG23 =0 Then pot2 ELSE  (CASE WHEN FLAG34 =0"
			+ " Then pot3 ELSE (CASE WHEN FLAG4F =0 Then pot4 END) END) END)  END ) end) end) end) end  As pol"
			+ " ,CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '1' Then (CASE WHEN FLAG12 =0 Then fpod END ) ELSE "
			+ " (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '2' Then (CASE WHEN FLAG12 =0 Then pot2 ELSE  (CASE WHEN FLAG23 =0 Then fpod END)  END ) "
			+ " ELSE ( CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '3' Then  (CASE WHEN FLAG12 =0 Then pot2 ELSE  (CASE WHEN FLAG23 =0 Then pot3 ELSE"
			+ " (CASE WHEN FLAG34 =0 Then fpod END) END)  END ) "
			+ " ELSE (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '4' Then (CASE WHEN FLAG12 =0 Then pot2 ELSE  (CASE WHEN FLAG23 =0 Then pot3 ELSE  (CASE WHEN FLAG34 =0  "
			+ " Then pot4 ELSE (CASE WHEN FLAG4F =0 Then fpod END) END) END)  END ) end) end) end) end  As pod,fpod "
			+ "from TRANSHIPMENT_REQUEST_DETAIL ,TRANSHIPMENT_REQUEST_HEADER  "
			+ "  where TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID=TRANSHIPMENT_REQUEST_DETAIL.BOOK_REQ_ID) a where (FLAG12 = 0 or  FLAG23 = 0 or  FLAG34 = 0 or  FLAG4F = 0 ) and pol<>pod order by pol";

	public static final String GET_POPUP_DATA_WHERE ="select distinct  pol,pod,TRANSHIPMENT_DTL_ID,fpod,curflag from ( "
			+ "			 select slot,sub_slot,TRANSHIPMENT_REQUEST_HEADER.voyage_no,TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID,TRANSHIPMENT_DTL_ID, TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect,FLAG12,FLAG23,FLAG34,FLAG4F, "
			+ "			 CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '1' Then (CASE WHEN FLAG12 =0 Then pot1 END ) ELSE "
			+ "			 (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '2' Then (CASE WHEN FLAG12 =0 Then pot1 ELSE  (CASE WHEN FLAG23 =0 Then pot2 END)  END ) "
			+ "			 ELSE ( CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '3' Then  (CASE WHEN FLAG12 =0 Then pot1 ELSE  (CASE WHEN FLAG23 =0 Then pot2 ELSE  (CASE WHEN FLAG34 =0 Then pot3 END) END)  END ) "
			+ "			 ELSE (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '4' Then (CASE WHEN FLAG12 =0 Then pot1 ELSE  (CASE WHEN FLAG23 =0 Then pot2 ELSE  (CASE WHEN FLAG34 =0 "
			+ "			 Then pot3 ELSE (CASE WHEN FLAG4F =0 Then pot4 END) END) END)  END ) end) end) end) end  As pol "
			+ "			 ,CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '1' Then (CASE WHEN FLAG12 =0 Then fpod END ) ELSE "
			+ "			 (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '2' Then (CASE WHEN FLAG12 =0 Then pot2 ELSE  (CASE WHEN FLAG23 =0 Then fpod END)  END ) "
			+ "			 ELSE ( CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '3' Then  (CASE WHEN FLAG12 =0 Then pot2 ELSE  (CASE WHEN FLAG23 =0 Then pot3 ELSE "
			+ "			 (CASE WHEN FLAG34 =0 Then fpod END) END)  END ) "
			+ "			 ELSE (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '4' Then (CASE WHEN FLAG12 =0 Then pot2 ELSE  (CASE WHEN FLAG23 =0 Then pot3 ELSE  (CASE WHEN FLAG34 =0 "
			+ "			 Then pot4 ELSE (CASE WHEN FLAG4F =0 Then fpod END) END) END)  END ) end) end) end) end  As pod,fpod, "
			+ "			  CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '1' Then (CASE WHEN FLAG12 =0 Then 'FLAG12' END ) ELSE "
			+ "			 (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '2' Then (CASE WHEN FLAG12 =0 Then 'FLAG12' ELSE  (CASE WHEN FLAG23 =0 Then 'FLAG23' END)  END ) "
			+ "			 ELSE ( CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '3' Then  (CASE WHEN FLAG12 =0 Then 'FLAG12' ELSE  (CASE WHEN FLAG23 =0 Then 'FLAG23' ELSE  (CASE WHEN FLAG34 =0 Then 'FLAG34' END) END)  END ) "
			+ "			 ELSE (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '4' Then (CASE WHEN FLAG12 =0 Then 'FLAG12' ELSE  (CASE WHEN FLAG23 =0 Then 'FLAG23' ELSE  (CASE WHEN FLAG34 =0 "
			+ "			 Then 'FLAG34' ELSE (CASE WHEN FLAG4F =0 Then 'FLAG4F' END) END) END)  END ) end) end) end) end  As curflag "
			+ "			from TRANSHIPMENT_REQUEST_DETAIL ,TRANSHIPMENT_REQUEST_HEADER "
			+ "			  where TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID=TRANSHIPMENT_REQUEST_DETAIL.BOOK_REQ_ID and (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.sub_slot::text = 'C01225'::text THEN (TRANSHIPMENT_REQUEST_DETAIL.stack in ('VERESK','PRMOC','TASS','MARSALINER','TGX') or null_or_empty(TRANSHIPMENT_REQUEST_DETAIL.stack)=true ) ELSE true END) and (FLAG12 = 0 or  FLAG23 = 0 or  FLAG34 = 0 or  FLAG4F = 0 )  ) a where  pol<>pod";

	public static final String PREVIOUS_VOYAGE = "select voyage_no from (select voyage_no,BOOKING_REQUEST_DETAIL.book_dtl_id from BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL where "
			+ "			 BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID  and BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =? and voyage_no not like 'ITT' ) a "
			+ "			 inner join "
			+ "			 ( "
			+ "			 select max(BOOKING_REQUEST_DETAIL.book_dtl_id) book_dtl_id from BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL where "
			+ "			 BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID  and BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =? and voyage_no not like 'ITT'  ) b "
			+ "			 on  a.book_dtl_id=b.book_dtl_id";
	
	public static final String PREVIOUS_EX_VOYAGE=" select  fetch_trans_exvoyage(?) voyage_no ";
	
	
	public static final String GET_PREVIOUS_VOYAGE = "select voyage_no from (select voyage_no,BOOKING_REQUEST_DETAIL.created_date from BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL where "
			+ "			 BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID  and BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =? and voyage_no not like 'ITT' and flag::int=? ) a "
			+ "			 inner join "
			+ "			 ( "
			+ "			 select max(BOOKING_REQUEST_DETAIL.created_date) created_date from BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL where "
			+ "			 BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID  and BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =? and voyage_no not like 'ITT' and flag::int=?  ) b "
			+ "			 on  a.created_date=b.created_date";
	
	public static final String GET_PREVIOUS_REMARKS = "select null_or_empty(remarks,'') remarks from (select remarks,BOOKING_REQUEST_DETAIL.created_date from BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL where "
			+ "			 BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID  and BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =? and voyage_no not like 'ITT'  ) a "
			+ "			 inner join "
			+ "			 ( "
			+ "			 select max(BOOKING_REQUEST_DETAIL.created_date) created_date from BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL where "
			+ "			 BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID  and BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =? and voyage_no not like 'ITT'  ) b "
			+ "			 on  a.created_date=b.created_date";

	public static final String PREVIOUS_VOYAGE_ITT = "select voyage_no from (select voyage_no,BOOKING_REQUEST_DETAIL.created_date from BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL where "
			+ "			 BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID  and BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =? ) a "
			+ "			 inner join "
			+ "			 ( "
			+ "			 select max(BOOKING_REQUEST_DETAIL.created_date) created_date from BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL where "
			+ "			 BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID  and BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =?  ) b "
			+ "			 on  a.created_date=b.created_date";

	public static final String GET_COUNT_REQ = "select count(*) from REQUEST_ALLOCATE_DTL where pol=? and pod=? and TRANSHIPMENT_DTL_ID =?";

	public static final String GET_HANDSON_DATA_oLD = "select transhipvoyage,a.BOOK_REQ_ID,  TO_CHAR(a.BOOK_REQ_DT,'dd/mm/yyyy') BOOK_REQ_DT,a.VOYAGE_NO,a.BOOK_REQ_ID,a.TRANSHIPMENT_DTL_ID,a.slotname,a.mlo,a.mloname,a.POL,a.POT1,a.POT2,a.POT3,a.POT4,a.FPOD,a.POLSEQ, "
			+ "			 coalesce(a.M20,0)-coalesce(bM20,0) M20,coalesce(M40,0)-coalesce(bM40,0) M40,coalesce(M45,0)-coalesce(bM45,0) M45,coalesce(D20,0)-coalesce(bD20,0) D20,coalesce(D40,0)-coalesce(bD40,0) D40,coalesce(D45,0)-coalesce(bD45,0) D45, "
			+ "			 coalesce(a.R20,0)-coalesce(bR20,0) R20,coalesce(R40,0)-coalesce(bR40,0) R40,coalesce(OOG20,0)-coalesce(bOOG20,0) OOG20,coalesce(OOG40,0)-coalesce(bOOG40,0) OOG40,coalesce(RI20,0)-coalesce(bRI20,0) RI20,coalesce(RI40,0)-coalesce(bRI40,0) RI40, "
			+ "			 coalesce(a.MH40,0)-coalesce(bMH40,0) MH40,coalesce(DH40,0)-coalesce(bDH40,0) DH40,coalesce(RH40,0)-coalesce(bRH40,0) RH40,coalesce(DI20,0)-coalesce(bDI20,0) DI20,coalesce(DI40,0)-coalesce(bDI40,0) DI40,coalesce(MI20,0)-coalesce(bMI20,0) MI20, "
			+ "			 coalesce(a.MI40,0)-coalesce(bMI40,0) MI40, coalesce(FLEXI_20,0)-coalesce(bFLEXI20,0) FLEXI20,coalesce(FLEXI_40,0)-coalesce(bFLEXI40,0) FLEXI40,coalesce(WEIGHT,0)-coalesce(bWEIGHT,0) WEIGHT,coalesce(IM51_20,0)-coalesce(bIM51_20,0) IM5120,coalesce(IM51_40,0)-coalesce(bIM51_40,0) IM5140 ,bSPECIAL SPECIAL   ,coalesce(oog_slot_loss,0)-coalesce(boog_slot_loss,0) oog_slot_loss,STACK,a.REMARKS,a.WO_NO,a.SHIPPER,a.IMCHARGE,SIMCOMPANYNAME(a.INVOICE_TO) INVOICE_TO,total_tues,a.shipment,coalesce(get_company(a.sub_slot),'MARSALINER') sub_slot, "
			+ "			 a.STATUS,a.TRANSHIPMENT_FLAG_COMBO,a.FLAG01,  a.FLAG12, a.FLAG23,  a.FLAG34,  a.FLAG4F,a.SLOT_AC,a.TRANSHIPMENT_TYPE,a.SECTOR_ID "
			+ "			 from (select dtl.sub_slot,hdr.voyage_no transhipvoyage, hdr.BOOK_REQ_ID,  hdr.BOOK_REQ_DT,  hdr.VESSEL_ID,  hdr.VOYAGE_NO, "
			+ " hdr.SECTOR_ID,  hdr.ROTATION_NO,  hdr.ETA,  hdr.ETD,  hdr.TRANSHIPMENT_TYPE, "
			+ " hdr.AVAILABILITY_DT,  hdr.BOOKING_MODE, dtl.slot SLOT_AC,sm.mlo_short_name as slotname,"
			+ " dtl.TRANSHIPMENTSELECT, dtl.POL,  dtl.POT1,  dtl.POT2, "
			+ " dtl.POT3,  dtl.POT4,  dtl.FPOD,  dtl.POLSEQ,   dtl.TRANSHIPMENT_DTL_ID,"
			+ " dtl.MLO,m.mlo_short_name mloname, LS.M20,  LS.M40,  LS.M45,  LS.D20,  LS.D40,  LS.D45,  LS.R20,  LS.R40,  LS.OOG20,  LS.OOG40,  LS.RI20,  LS.RI40, "
			+ " LS.MH40,  LS.DH40,  LS.RH40,  LS.DI20,  LS.DI40,  LS.MI20,  LS.MI40,  LS.FLEXI_20,LS.FLEXI_40,dtl.SPECIAL,  LS.NO_OF_TEUS TOTAL_TUES,  LS.TOTAL_WEIGHT WEIGHT,"
			+ " LS.OOG_SLOT_LOSS,  dtl.REMARKS,  dtl.WO_NO,  dtl.SHIPPER,  LS.IMCO_20 IM51_20, LS.IMCO_40 IM51_40,  dtl.STACK,  dtl.IMCHARGE,  dtl.INVOICE_TO, "
			+ " dtl.SHIPMENT,  dtl.CREATED_BY,  dtl.CREATED_DATE,  dtl.MODIFIED_BY,  dtl.MODIFIED_DATE,  dtl.APPROVED_BY, "
			+ " dtl.APPROVED_DATE,  dtl.STATUS,  dtl.SLOT,  dtl.FLAG,  dtl.COMPLETED_STATUS,  dtl.POT1_SEQ, "
			+ " dtl.POT2_SEQ,  dtl.POT3_SEQ,  dtl.POT4_SEQ, dtl.FLAG01,  dtl.FLAG12, dtl.FLAG23,  dtl.FLAG34,  dtl.FLAG4F,"
			+ " dtl.TOTAL_TRANSACTIONS,  dtl.COMPLETED_TRANS,  dtl.TRANSHIPMENT_FLAG_COMBO from "
			+ " TRANSHIPMENT_REQUEST_DETAIL dtl,TRANSHIPMENT_REQUEST_HEADER hdr,mlo_master m ,mlo_master sm,LOADING_SUMMARY LS"
			+ " 			 where hdr.BOOK_REQ_ID=dtl.BOOK_REQ_ID and m.mlo_code=dtl.MLO and LS.BOOK_DTL_ID=DTL.BOOKING_REQ_DTL_ID "
			+ " and (sm.mlo_code=hdr.SLOT_AC or sm.mlo_code=dtl.SLOT)  and TRANSHIPMENT_DTL_ID =?) A "
			+ "			 left join "
			+ "			 (select TRANSHIPMENT_DTL_ID,sum(coalesce(M20,0)) bM20,sum(M40) bM40,sum(M45) bM45,sum(D20) bD20,sum(D40) bD40,sum(D45) bD45, "
			+ "			 sum(R20) bR20,sum(R40) bR40,sum(OOG20) bOOG20,sum(OOG40) bOOG40,sum(RI20) bRI20,sum(RI40) bRI40,sum(MH40) bMH40, "
			+ "			 sum(DH40) bDH40,sum(RH40) bRH40,sum(DI20) bDI20,sum(DI40) bDI40,sum(MI20) bMI20,sum(MI40) bMI40,sum(FLEXI_20) bflexi20,sum(FLEXI_40) bflexi40, "
			+ "			 sum(weight) bweight,sum(oog_slot_loss) boog_slot_loss,sum(IM51_20) bIM51_20,sum(IM51_40) bIM51_40,sum(SPECIAL) bSPECIAL "
			+ "			 from REQUEST_ALLOCATE_HDR,REQUEST_ALLOCATE_DTL where  REQUEST_ALLOCATE_HDR.BOOK_REQ_ID=REQUEST_ALLOCATE_DTL.BOOK_REQ_ID "
			+ "			 and   REQUEST_ALLOCATE_DTL.TRANSHIPMENT_DTL_ID =? AND REQUEST_ALLOCATE_DTL.POL=? AND REQUEST_ALLOCATE_DTL.POD=? "
			+ "			 group by TRANSHIPMENT_DTL_ID  ) B   on B.TRANSHIPMENT_DTL_ID=A.TRANSHIPMENT_DTL_ID";

	public static final String GET_REQUEST_HANDSON_DATA = "select RDTL.BOOK_DTL_ID,RDTL.BOOK_REQ_ID,RHDR.BOOK_REQ_DT,RDTL.TRANSHIPMENT_DTL_ID,RDTL.EX_voyage,TDTL.POL,TDTL.POT1,TDTL.POT2,TDTL.POT3, "
			+ "TDTL.POT4,TDTL.FPOD,RDTL.remarks,RDTL.STACK,RDTL.IMCHARGE,RDTL.INVOICE_TO,RDTL.SHIPMENT,TDTL.FLAG01,TDTL.FLAG12,TDTL.FLAG23,TDTL.FLAG34,TDTL.FLAG4F, "
			+ "coalesce(RDTL.M20,0) M20,coalesce(RDTL.M40,0) M40,coalesce(RDTL.M45,0) M45,coalesce(RDTL.D20,0) D20,coalesce(RDTL.D40,0) D40,coalesce(RDTL.D45,0) D45, "
			+ "						 coalesce(RDTL.R20,0) R20,coalesce(RDTL.R40,0) R40,coalesce(RDTL.OOG20,0) OOG20,coalesce(RDTL.OOG40,0) OOG40,coalesce(RDTL.RI20,0) RI20,coalesce(RDTL.RI40,0) RI40,coalesce(RDTL.MH40,0) MH40, "
			+ "						 coalesce(RDTL.DH40,0) DH40,coalesce(RDTL.RH40,0) RH40,coalesce(RDTL.DI20,0) bDI20,coalesce(RDTL.DI40,0) DI40,coalesce(RDTL.MI20,0) MI20,coalesce(RDTL.MI40,0) MI40,coalesce(RDTL.FLEXI_20,0) flexi20, "
			+ "             coalesce(RDTL.FLEXI_40,0) flexi40, m.mlo_short_name,RDTL.mlo,RDTL.slot slotcode,RDTL.subslot, "
			+ "						coalesce(RDTL.weight,0) weight,coalesce(RDTL.oog_slot_loss,0) oog_slot_loss,coalesce(RDTL.IM51_20,0) bIM51_20,coalesce(RDTL.IM51_40,0) IM51_40,RDTL.SPECIAL bSPECIAL "
			+ "						 from REQUEST_ALLOCATE_HDR RHDR,REQUEST_ALLOCATE_DTL RDTL,TRANSHIPMENT_REQUEST_DETAIL TDTL,mlo_master m "
			+ "             where  RHDR.BOOK_REQ_ID=RDTL.BOOK_REQ_ID "
			+ "             and TDTL.TRANSHIPMENT_DTL_ID=RDTL.TRANSHIPMENT_DTL_ID and m.mlo_code=RDTL.mlo and RDTL.pol=? and RDTL.pod=? ";// and
														
	
	
	
	// RDTL.EX_voyage=?
	
	public static final String CHECK_COUNT_BOOKING="select TRANSHIPMENT_DTL_ID,sum(coalesce(ls.bM20,0)) bM20,coalesce(sum(ls.bM40),0) bM40, "
			+ "coalesce(sum(ls.bM45),0) bM45, "
			+ "coalesce(sum(ls.bD20),0) bD20,coalesce(sum(ls.bD40),0) bD40,coalesce(sum(ls.bD45),0) bD45, "
			+ "coalesce(sum(ls.bR20),0) bR20,coalesce(sum(ls.bR40),0) bR40,coalesce(sum(ls.bOOG20),0) bOOG20,coalesce(sum(ls.bOOG40),0) bOOG40,coalesce(sum(ls.bRI20),0) bRI20,coalesce(sum(ls.bRI40),0) bRI40,coalesce(sum(ls.bMH40),0) bMH40, "
			+ "coalesce(sum(ls.bDH40),0) bDH40,coalesce(sum(ls.bRH40),0) bRH40,coalesce(sum(ls.bDI20),0) bDI20,coalesce(sum(ls.bDI40),0) bDI40,coalesce(sum(ls.bDI45),0) bDI45,coalesce(sum(ls.bMI20),0) bMI20,coalesce(sum(ls.bMI40),0) bMI40 "
			+ ",coalesce(sum(ls.bweight),0) bweight,coalesce(sum(ls.bFLEXI20),0) bFLEXI20,coalesce(sum(ls.bFLEXI40),0) bFLEXI40,coalesce(sum(ls.boog_slot_loss),0) boog_slot_loss ,sum(ls.bIM51_20) bIM51_20,sum(ls.bIM51_40) bIM51_40,ls.bSPECIAL bSPECIAL "
			+ "from ( "
			+ "select BOOKING_REQUEST_DETAIL.approved_by ,TRANSHIPMENT_DTL_ID,sum(coalesce(ls.M20,0)) bM20,coalesce(sum(ls.M40),0) bM40, "
			+ "coalesce(sum(ls.M45),0) bM45, "
			+ "coalesce(sum(ls.D20),0) bD20,coalesce(sum(ls.D40),0) bD40,coalesce(sum(ls.D45),0) bD45, "
			+ "coalesce(sum(ls.R20),0) bR20,coalesce(sum(ls.R40),0) bR40,coalesce(sum(ls.OOG20),0) bOOG20,coalesce(sum(ls.OOG40),0) bOOG40,coalesce(sum(ls.RI20),0) bRI20,coalesce(sum(ls.RI40),0) bRI40,coalesce(sum(ls.MH40),0) bMH40, "
			+ "coalesce(sum(ls.DH40),0) bDH40,coalesce(sum(ls.RH40),0) bRH40,coalesce(sum(ls.DI20),0) bDI20,coalesce(sum(ls.DI40),0) bDI40,coalesce(sum(ls.DI45),0) bDI45,coalesce(sum(ls.MI20),0) bMI20,coalesce(sum(ls.MI40),0) bMI40 "
			+ ",coalesce(sum(ls.TOTAL_WEIGHT),0) bweight,coalesce(sum(ls.flexi_20),0) bFLEXI20,coalesce(sum(ls.flexi_40),0) bFLEXI40,coalesce(sum(ls.oog_slot_loss),0) boog_slot_loss ,sum(ls.imco_20) bIM51_20,sum(ls.imco_40) bIM51_40,ls.SPECIAL bSPECIAL "
			+ "from BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL,LOADING_SUMMARY ls where  BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID "
			+ "and ls.book_dtl_id=BOOKING_REQUEST_DETAIL.book_dtl_id and    BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =? AND  ls.flag::int=? "
			+ "group by TRANSHIPMENT_DTL_ID,ls.SPECIAL ,BOOKING_REQUEST_DETAIL.approved_by "
			+ "UNION "
			+ "select approved_by,TRANSHIPMENT_DTL_ID,sum(coalesce(bd.M20,0)) bM20,coalesce(sum(bd.M40),0) bM40, "
			+ "coalesce(sum(bd.M45),0) bM45, "
			+ "coalesce(sum(bd.D20),0) bD20,coalesce(sum(bd.D40),0) bD40,coalesce(sum(bd.D45),0) bD45, "
			+ "coalesce(sum(bd.R20),0) bR20,coalesce(sum(bd.R40),0) bR40,coalesce(sum(bd.OOG20),0) bOOG20,coalesce(sum(bd.OOG40),0) bOOG40,coalesce(sum(bd.RI20),0) bRI20,coalesce(sum(bd.RI40),0) bRI40,coalesce(sum(bd.MH40),0) bMH40, "
			+ "coalesce(sum(bd.DH40),0) bDH40,coalesce(sum(bd.RH40),0) bRH40,coalesce(sum(bd.DI20),0) bDI20,coalesce(sum(bd.DI40),0) bDI40,coalesce(sum(bd.DI45),0) bDI45,coalesce(sum(bd.MI20),0) bMI20,coalesce(sum(bd.MI40),0) bMI40 "
			+ ",coalesce(sum(bd.WEIGHT),0) bweight,coalesce(sum(bd.flexi_20),0) bFLEXI20,coalesce(sum(bd.flexi_40),0) bFLEXI40,coalesce(sum(bd.oog_slot_loss),0) boog_slot_loss ,sum(bd.im51_20) bIM51_20,sum(bd.im51_40) bIM51_40,bd.SPECIAL bSPECIAL "
			+ "from BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL bd where  BOOKING_REQUEST_HEADER.BOOK_REQ_ID=bd.BOOK_REQ_ID and BOOKING_REQUEST_HEADER.voyage_no not like 'ITT' "
			+ "and (approved_by is null or approved_by='') and (approved_date is null) and    bd.TRANSHIPMENT_DTL_ID =? AND  bd.flag::int=? "
			+ "group by TRANSHIPMENT_DTL_ID,bd.SPECIAL,approved_by  ) ls   group by TRANSHIPMENT_DTL_ID,bSPECIAL";
	
	public static final String CHECK_COUNT_BOOKING_NEWSPLIT="select TRANSHIPMENT_DTL_ID,sum(coalesce(ls.bM20,0)) bM20,coalesce(sum(ls.bM40),0) bM40, "
			+ "coalesce(sum(ls.bM45),0) bM45, "
			+ "coalesce(sum(ls.bD20),0) bD20,coalesce(sum(ls.bD40),0) bD40,coalesce(sum(ls.bD45),0) bD45, "
			+ "coalesce(sum(ls.bR20),0) bR20,coalesce(sum(ls.bR40),0) bR40,coalesce(sum(ls.bOOG20),0) bOOG20,coalesce(sum(ls.bOOG40),0) bOOG40,coalesce(sum(ls.bRI20),0) bRI20,coalesce(sum(ls.bRI40),0) bRI40,coalesce(sum(ls.bMH40),0) bMH40, "
			+ "coalesce(sum(ls.bDH40),0) bDH40,coalesce(sum(ls.bRH40),0) bRH40,coalesce(sum(ls.bDI20),0) bDI20,coalesce(sum(ls.bDI40),0) bDI40,coalesce(sum(ls.bDI45),0) bDI45,coalesce(sum(ls.bMI20),0) bMI20,coalesce(sum(ls.bMI40),0) bMI40 "
			+ ",coalesce(sum(ls.bweight),0) bweight,coalesce(sum(ls.bFLEXI20),0) bFLEXI20,coalesce(sum(ls.bFLEXI40),0) bFLEXI40,coalesce(sum(ls.boog_slot_loss),0) boog_slot_loss ,sum(ls.bIM51_20) bIM51_20,sum(ls.bIM51_40) bIM51_40,ls.bSPECIAL bSPECIAL,sum(LS.btotal_tues) btotal_tues "
			+ "from ( "
			+ "select BOOKING_REQUEST_DETAIL.approved_by ,TRANSHIPMENT_DTL_ID,sum(coalesce(ls.M20,0)) bM20,coalesce(sum(ls.M40),0) bM40, "
			+ "coalesce(sum(ls.M45),0) bM45, "
			+ "coalesce(sum(ls.D20),0) bD20,coalesce(sum(ls.D40),0) bD40,coalesce(sum(ls.D45),0) bD45, "
			+ "coalesce(sum(ls.R20),0) bR20,coalesce(sum(ls.R40),0) bR40,coalesce(sum(ls.OOG20),0) bOOG20,coalesce(sum(ls.OOG40),0) bOOG40,coalesce(sum(ls.RI20),0) bRI20,coalesce(sum(ls.RI40),0) bRI40,coalesce(sum(ls.MH40),0) bMH40, "
			+ "coalesce(sum(ls.DH40),0) bDH40,coalesce(sum(ls.RH40),0) bRH40,coalesce(sum(ls.DI20),0) bDI20,coalesce(sum(ls.DI40),0) bDI40,coalesce(sum(ls.DI45),0) bDI45,coalesce(sum(ls.MI20),0) bMI20,coalesce(sum(ls.MI40),0) bMI40 "
			+ ",coalesce(sum(ls.TOTAL_WEIGHT),0) bweight,coalesce(sum(ls.flexi_20),0) bFLEXI20,coalesce(sum(ls.flexi_40),0) bFLEXI40,coalesce(sum(ls.oog_slot_loss),0) boog_slot_loss ,sum(ls.imco_20) bIM51_20,sum(ls.imco_40) bIM51_40,ls.SPECIAL bSPECIAL,sum(LS.no_of_teus)  btotal_tues "
			+ "from BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL,LOADING_SUMMARY ls where  BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID "
			+ "and ls.book_dtl_id=BOOKING_REQUEST_DETAIL.book_dtl_id and    BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =? AND  ls.flag::int=? and voyage_no!=? "
			+ "group by TRANSHIPMENT_DTL_ID,ls.SPECIAL ,BOOKING_REQUEST_DETAIL.approved_by "
			+ "UNION "
			+ "select approved_by,TRANSHIPMENT_DTL_ID,sum(coalesce(bd.M20,0)) bM20,coalesce(sum(bd.M40),0) bM40, "
			+ "coalesce(sum(bd.M45),0) bM45, "
			+ "coalesce(sum(bd.D20),0) bD20,coalesce(sum(bd.D40),0) bD40,coalesce(sum(bd.D45),0) bD45, "
			+ "coalesce(sum(bd.R20),0) bR20,coalesce(sum(bd.R40),0) bR40,coalesce(sum(bd.OOG20),0) bOOG20,coalesce(sum(bd.OOG40),0) bOOG40,coalesce(sum(bd.RI20),0) bRI20,coalesce(sum(bd.RI40),0) bRI40,coalesce(sum(bd.MH40),0) bMH40, "
			+ "coalesce(sum(bd.DH40),0) bDH40,coalesce(sum(bd.RH40),0) bRH40,coalesce(sum(bd.DI20),0) bDI20,coalesce(sum(bd.DI40),0) bDI40,coalesce(sum(bd.DI45),0) bDI45,coalesce(sum(bd.MI20),0) bMI20,coalesce(sum(bd.MI40),0) bMI40 "
			+ ",coalesce(sum(bd.WEIGHT),0) bweight,coalesce(sum(bd.flexi_20),0) bFLEXI20,coalesce(sum(bd.flexi_40),0) bFLEXI40,coalesce(sum(bd.oog_slot_loss),0) boog_slot_loss ,sum(bd.im51_20) bIM51_20,sum(bd.im51_40) bIM51_40,bd.SPECIAL bSPECIAL,sum(bd.total_tues) btotal_tues "
			+ "from BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL bd where  BOOKING_REQUEST_HEADER.BOOK_REQ_ID=bd.BOOK_REQ_ID and BOOKING_REQUEST_HEADER.voyage_no not like 'ITT' "
			+ "and (approved_by is null or approved_by='') and (approved_date is null) and    bd.TRANSHIPMENT_DTL_ID =? AND  bd.flag::int=? and voyage_no!=? "
			+ "group by TRANSHIPMENT_DTL_ID,bd.SPECIAL,approved_by  ) ls   group by TRANSHIPMENT_DTL_ID,bSPECIAL";
	
	public static final String GET_HANDSON_DATA = 
			"select voyage_no,DI45,ODO20,ODO40,OOGI20,OOGI40,tSPECIAL,transhipvoyage,TRANSHIPMENT_DTL_ID,slotname,mlo,mloname,POL,POT1,POT2,POT3,POT4,FPOD,POLSEQ, "
					+ "M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,MI20,MI40,FLEXI20,FLEXI40,WEIGHT,IM5120,IM5140,oog_slot_loss, "
					+ "STACK,REMARKS,WO_NO,SHIPPER,IMCHARGE,INVOICE_TO,total_tues,shipment,sub_slot,STATUS,TRANSHIPMENT_FLAG_COMBO,FLAG01,FLAG12,FLAG23,FLAG34,FLAG4F,SLOT_AC,TRANSHIPMENT_TYPE,SECTOR_ID,billing_terms from ( "
					+ " select coalesce(DI45,0) DI45, coalesce(ODO20,0) ODO20,coalesce(ODO40,0) ODO40, coalesce(OOGI20,0) OOGI20, coalesce(OOGI40,0) OOGI40 ,tSPECIAL,transhipvoyage,a.BOOK_REQ_ID,SPECIAL, "
					+ " TO_CHAR(a.BOOK_REQ_DT,'dd/mm/yyyy') BOOK_REQ_DT,a.VOYAGE_NO,a.BOOK_REQ_ID,a.TRANSHIPMENT_DTL_ID,a.slotname,a.mlo,a.mloname,a.POL,a.POT1,a.POT2,a.POT3,a.POT4,a.FPOD,a.POLSEQ, "
					+ "coalesce(a.M20,0)-coalesce(bM20,0) M20,coalesce(M40,0)-coalesce(bM40,0) M40,coalesce(M45,0)-coalesce(bM45,0) M45,coalesce(D20,0)-coalesce(bD20,0) D20,coalesce(D40,0)-coalesce(bD40,0) D40,coalesce(D45,0)-coalesce(bD45,0) D45, "
					+ "coalesce(a.R20,0)-coalesce(bR20,0) R20,coalesce(R40,0)-coalesce(bR40,0) R40,coalesce(OOG20,0)-coalesce(bOOG20,0) OOG20,coalesce(OOG40,0)-coalesce(bOOG40,0) OOG40,coalesce(RI20,0)-coalesce(bRI20,0) RI20,coalesce(RI40,0)-coalesce(bRI40,0) RI40, "
					+ "coalesce(a.MH40,0)-coalesce(bMH40,0) MH40,coalesce(DH40,0)-coalesce(bDH40,0) DH40,coalesce(RH40,0)-coalesce(bRH40,0) RH40,coalesce(DI20,0)-coalesce(bDI20,0) DI20,coalesce(DI40,0)-coalesce(bDI40,0) DI40,coalesce(MI20,0)-coalesce(bMI20,0) MI20, "
					+ "coalesce(a.MI40,0)-coalesce(bMI40,0) MI40, coalesce(FLEXI_20,0)-coalesce(bFLEXI20,0) FLEXI20,coalesce(FLEXI_40,0)-coalesce(bFLEXI40,0) FLEXI40,coalesce(WEIGHT,0)-coalesce(bWEIGHT,0) WEIGHT,coalesce(IM51_20,0)-coalesce(bIM51_20,0) IM5120,coalesce(IM51_40,0)-coalesce(bIM51_40,0) IM5140 ,bSPECIAL SPECIAL, "
					+ "coalesce(oog_slot_loss,0)-coalesce(boog_slot_loss,0) oog_slot_loss,STACK,a.REMARKS,a.WO_NO,a.SHIPPER,a.IMCHARGE,SIMCOMPANYNAME(a.INVOICE_TO) INVOICE_TO,total_tues,a.shipment,coalesce(get_company(a.sub_slot),'MARSALINER') sub_slot, "
					+ "a.STATUS,a.TRANSHIPMENT_FLAG_COMBO,a.FLAG01,  a.FLAG12, a.FLAG23,  a.FLAG34,  a.FLAG4F,a.SLOT_AC,a.TRANSHIPMENT_TYPE,a.SECTOR_ID,a.billing_terms "
					+ "			 from (select dtl.sub_slot,hdr.voyage_no transhipvoyage, hdr.BOOK_REQ_ID,  hdr.BOOK_REQ_DT,  hdr.VESSEL_ID,  hdr.VOYAGE_NO, "
					+ "			 hdr.SECTOR_ID,  hdr.ROTATION_NO,  hdr.ETA,  hdr.ETD,  hdr.TRANSHIPMENT_TYPE, "
					+ "			 hdr.AVAILABILITY_DT,  hdr.BOOKING_MODE, dtl.slot SLOT_AC,sm.mlo_short_name as slotname, "
					+ "			 dtl.TRANSHIPMENTSELECT, dtl.POL,  dtl.POT1,  dtl.POT2,dtl.SPECIAL tSPECIAL, "
					+ "			 dtl.POT3,  dtl.POT4,  dtl.FPOD,  dtl.POLSEQ,   dtl.TRANSHIPMENT_DTL_ID, "
					+ "			 dtl.MLO,m.mlo_short_name mloname, LS.M20,  LS.M40,  LS.M45,  LS.D20,  LS.D40,  LS.D45,  LS.R20,  LS.R40,  LS.OOG20,  LS.OOG40,  LS.RI20,  LS.RI40, "
					+ "			 LS.MH40,  LS.DH40,  LS.RH40,  LS.DI20,  LS.DI40,  LS.MI20,  LS.MI40,  LS.FLEXI_20,LS.FLEXI_40,dtl.SPECIAL,  LS.NO_OF_TEUS TOTAL_TUES,  LS.TOTAL_WEIGHT WEIGHT, "
					+ "			 LS.OOG_SLOT_LOSS,  LS.REMARKS,  dtl.WO_NO,  dtl.SHIPPER,  LS.IMCO_20 IM51_20, LS.IMCO_40 IM51_40,  dtl.STACK,  dtl.IMCHARGE,  dtl.INVOICE_TO, "
					+ "			 dtl.SHIPMENT,  dtl.CREATED_BY,  dtl.CREATED_DATE,  dtl.MODIFIED_BY,  dtl.MODIFIED_DATE,  dtl.APPROVED_BY, "
					+ "			 dtl.APPROVED_DATE,  dtl.STATUS,  dtl.SLOT,  dtl.FLAG,  dtl.COMPLETED_STATUS,  dtl.POT1_SEQ, "
					+ "			 dtl.POT2_SEQ,  dtl.POT3_SEQ,  dtl.POT4_SEQ, dtl.FLAG01,  dtl.FLAG12, dtl.FLAG23,  dtl.FLAG34,  dtl.FLAG4F, "
					+ "			 dtl.TOTAL_TRANSACTIONS,  dtl.COMPLETED_TRANS,  dtl.TRANSHIPMENT_FLAG_COMBO, dtl.DI45, dtl.ODO20,dtl.ODO40, dtl.OOGI20 , dtl.OOGI40,ls.billing_terms "
					+ "			 from TRANSHIPMENT_REQUEST_DETAIL dtl,TRANSHIPMENT_REQUEST_HEADER hdr,mlo_master m ,mlo_master sm,LOADING_SUMMARY LS "
					+ "			 where hdr.BOOK_REQ_ID=dtl.BOOK_REQ_ID and m.mlo_code=dtl.MLO and LS.BOOK_DTL_ID=DTL.BOOKING_REQ_DTL_ID "
					+ "			 and (sm.mlo_code=dtl.SLOT)  and dtl.TRANSHIPMENT_DTL_ID =?"
					+" UNION"
					+" select dtl.sub_slot,hdr.voyage_no transhipvoyage, hdr.BOOK_REQ_ID,  hdr.BOOK_REQ_DT,  hdr.VESSEL_ID,  hdr.VOYAGE_NO, "
					+ "			 hdr.SECTOR_ID,  hdr.ROTATION_NO,  hdr.ETA,  hdr.ETD,  hdr.TRANSHIPMENT_TYPE, "
					+ "			 hdr.AVAILABILITY_DT,  hdr.BOOKING_MODE, dtl.slot SLOT_AC,sm.mlo_short_name as slotname, "
					+ "			 dtl.TRANSHIPMENTSELECT, dtl.POL,  dtl.POT1,  dtl.POT2,dtl.SPECIAL tSPECIAL, "
					+ "			 dtl.POT3,  dtl.POT4,  dtl.FPOD,  dtl.POLSEQ,   dtl.TRANSHIPMENT_DTL_ID, "
					+ "			 dtl.MLO,m.mlo_short_name mloname, LS.M20,  LS.M40,  LS.M45,  LS.D20,  LS.D40,  LS.D45,  LS.R20,  LS.R40,  LS.OOG20,  LS.OOG40,  LS.RI20,  LS.RI40, "
					+ "			 LS.MH40,  LS.DH40,  LS.RH40,  LS.DI20,  LS.DI40,  LS.MI20,  LS.MI40,  LS.FLEXI_20,LS.FLEXI_40,dtl.SPECIAL,  LS.TOTAL_TUES,  LS.WEIGHT, "
					+ "			 LS.OOG_SLOT_LOSS,  dtl.REMARKS,  dtl.WO_NO,  dtl.SHIPPER,  LS.IM51_20, LS.IM51_40,  dtl.STACK,  dtl.IMCHARGE,  dtl.INVOICE_TO, "
					+ "			 dtl.SHIPMENT,  dtl.CREATED_BY,  dtl.CREATED_DATE,  dtl.MODIFIED_BY,  dtl.MODIFIED_DATE,  dtl.APPROVED_BY, "
					+ "			 dtl.APPROVED_DATE,  dtl.STATUS,  dtl.SLOT,  dtl.FLAG,  dtl.COMPLETED_STATUS,  dtl.POT1_SEQ, "
					+ "			 dtl.POT2_SEQ,  dtl.POT3_SEQ,  dtl.POT4_SEQ, dtl.FLAG01,  dtl.FLAG12, dtl.FLAG23,  dtl.FLAG34,  dtl.FLAG4F, "
					+ "			 dtl.TOTAL_TRANSACTIONS,  dtl.COMPLETED_TRANS,  dtl.TRANSHIPMENT_FLAG_COMBO, dtl.DI45, dtl.ODO20,dtl.ODO40, dtl.OOGI20 , dtl.OOGI40,ls.billing_terms "
							+ "			 from TRANSHIPMENT_REQUEST_DETAIL dtl,TRANSHIPMENT_REQUEST_HEADER hdr,mlo_master m ,mlo_master sm,BOOKING_REQUEST_DETAIL LS "
							+ "			 where LS.approved_by is null and  hdr.BOOK_REQ_ID=dtl.BOOK_REQ_ID and m.mlo_code=dtl.MLO and LS.BOOK_DTL_ID=DTL.BOOKING_REQ_DTL_ID "
							+ "			 and (sm.mlo_code=dtl.SLOT)  and dtl.TRANSHIPMENT_DTL_ID =? ) A "
					+ "			 left join "
					+ "			 ( "+CHECK_COUNT_BOOKING+" ) B   on B.TRANSHIPMENT_DTL_ID=A.TRANSHIPMENT_DTL_ID) T "
					+ "			 			 where m20>0 or m40>0  or m45>0  or d20>0  or d40>0  or d45>0  or r20>0  or r40>0 "
					+ "			 			 or oog20>0  or oog40>0  or ri20>0  or ri40>0 "
					+ "			 			 or flexi20>0  or flexi40>0  or IM5120>0  or IM5140>0";
	
	public static final String GET_HANDSON_DATA_NEWSPLIT = 
			"select distinct voyage_no,DI45,ODO20,ODO40,OOGI20,OOGI40,tSPECIAL,transhipvoyage,TRANSHIPMENT_DTL_ID,slotname,mlo,mloname,POL,POT1,POT2,POT3,POT4,FPOD,POLSEQ, "
					+ "M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,MI20,MI40,FLEXI20,FLEXI40,WEIGHT,IM5120,IM5140,oog_slot_loss, "
					+ "STACK,REMARKS,WO_NO,SHIPPER,IMCHARGE,INVOICE_TO,total_tues,shipment,sub_slot,STATUS,TRANSHIPMENT_FLAG_COMBO,FLAG01,FLAG12,FLAG23,FLAG34,FLAG4F,SLOT_AC,TRANSHIPMENT_TYPE,SECTOR_ID,null_or_empty(billing_terms,'') billing_terms from ( "
					+ " select coalesce(DI45,0) DI45, coalesce(ODO20,0) ODO20,coalesce(ODO40,0) ODO40, coalesce(OOGI20,0) OOGI20, coalesce(OOGI40,0) OOGI40 ,tSPECIAL,transhipvoyage,a.BOOK_REQ_ID,SPECIAL, "
					+ " TO_CHAR(a.BOOK_REQ_DT,'dd/mm/yyyy') BOOK_REQ_DT,a.VOYAGE_NO,a.BOOK_REQ_ID,a.TRANSHIPMENT_DTL_ID,a.slotname,a.mlo,a.mloname,a.POL,a.POT1,a.POT2,a.POT3,a.POT4,a.FPOD,a.POLSEQ, "
					+ "coalesce(a.M20,0)-coalesce(bM20,0) M20,coalesce(M40,0)-coalesce(bM40,0) M40,coalesce(M45,0)-coalesce(bM45,0) M45,coalesce(D20,0)-coalesce(bD20,0) D20,coalesce(D40,0)-coalesce(bD40,0) D40,coalesce(D45,0)-coalesce(bD45,0) D45, "
					+ "coalesce(a.R20,0)-coalesce(bR20,0) R20,coalesce(R40,0)-coalesce(bR40,0) R40,coalesce(OOG20,0)-coalesce(bOOG20,0) OOG20,coalesce(OOG40,0)-coalesce(bOOG40,0) OOG40,coalesce(RI20,0)-coalesce(bRI20,0) RI20,coalesce(RI40,0)-coalesce(bRI40,0) RI40, "
					+ "coalesce(a.MH40,0)-coalesce(bMH40,0) MH40,coalesce(DH40,0)-coalesce(bDH40,0) DH40,coalesce(RH40,0)-coalesce(bRH40,0) RH40,coalesce(DI20,0)-coalesce(bDI20,0) DI20,coalesce(DI40,0)-coalesce(bDI40,0) DI40,coalesce(MI20,0)-coalesce(bMI20,0) MI20, "
					+ "coalesce(a.MI40,0)-coalesce(bMI40,0) MI40, coalesce(FLEXI_20,0)-coalesce(bFLEXI20,0) FLEXI20,coalesce(FLEXI_40,0)-coalesce(bFLEXI40,0) FLEXI40,coalesce(WEIGHT,0)-coalesce(bWEIGHT,0) WEIGHT,coalesce(IM51_20,0)-coalesce(bIM51_20,0) IM5120,coalesce(IM51_40,0)-coalesce(bIM51_40,0) IM5140 ,bSPECIAL SPECIAL, "
					+ "coalesce(oog_slot_loss,0)-coalesce(boog_slot_loss,0) oog_slot_loss,STACK,a.REMARKS,a.WO_NO,a.SHIPPER,a.IMCHARGE,SIMCOMPANYNAME(a.INVOICE_TO) INVOICE_TO,coalesce(total_tues,0)-coalesce(btotal_tues,0) total_tues,a.shipment,coalesce(get_company(a.sub_slot),'MARSALINER') sub_slot, "
					+ "a.STATUS,a.TRANSHIPMENT_FLAG_COMBO,a.FLAG01,  a.FLAG12, a.FLAG23,  a.FLAG34,  a.FLAG4F,a.SLOT_AC,a.TRANSHIPMENT_TYPE,a.SECTOR_ID,a.billing_terms "
					+ "			 from (select dtl.sub_slot,hdr.voyage_no transhipvoyage, hdr.BOOK_REQ_ID,  hdr.BOOK_REQ_DT,  hdr.VESSEL_ID,  hdr.VOYAGE_NO, "
					+ "			 hdr.SECTOR_ID,  hdr.ROTATION_NO,  hdr.ETA,  hdr.ETD,  hdr.TRANSHIPMENT_TYPE, "
					+ "			 hdr.AVAILABILITY_DT,  hdr.BOOKING_MODE, dtl.slot SLOT_AC,sm.mlo_short_name as slotname, "
					+ "			 dtl.TRANSHIPMENTSELECT, dtl.POL,  dtl.POT1,  dtl.POT2,dtl.SPECIAL tSPECIAL, "
					+ "			 dtl.POT3,  dtl.POT4,  dtl.FPOD,  dtl.POLSEQ,   dtl.TRANSHIPMENT_DTL_ID, "
					+ "			 dtl.MLO,m.mlo_short_name mloname, LS.M20,  LS.M40,  LS.M45,  LS.D20,  LS.D40,  LS.D45,  LS.R20,  LS.R40,  LS.OOG20,  LS.OOG40,  LS.RI20,  LS.RI40, "
					+ "			 LS.MH40,  LS.DH40,  LS.RH40,  LS.DI20,  LS.DI40,  LS.MI20,  LS.MI40,  LS.FLEXI_20,LS.FLEXI_40,dtl.SPECIAL,  LS.NO_OF_TEUS TOTAL_TUES,  LS.TOTAL_WEIGHT WEIGHT, "
					+ "			 LS.OOG_SLOT_LOSS,  LS.REMARKS,  dtl.WO_NO,  dtl.SHIPPER,  LS.IMCO_20 IM51_20, LS.IMCO_40 IM51_40,  dtl.STACK,  dtl.IMCHARGE,  dtl.INVOICE_TO, "
					+ "			 dtl.SHIPMENT,  dtl.CREATED_BY,  dtl.CREATED_DATE,  dtl.MODIFIED_BY,  dtl.MODIFIED_DATE,  dtl.APPROVED_BY, "
					+ "			 dtl.APPROVED_DATE,  dtl.STATUS,  dtl.SLOT,  dtl.FLAG,  dtl.COMPLETED_STATUS,  dtl.POT1_SEQ, "
					+ "			 dtl.POT2_SEQ,  dtl.POT3_SEQ,  dtl.POT4_SEQ, dtl.FLAG01,  dtl.FLAG12, dtl.FLAG23,  dtl.FLAG34,  dtl.FLAG4F, "
					+ "			 dtl.TOTAL_TRANSACTIONS,  dtl.COMPLETED_TRANS,  dtl.TRANSHIPMENT_FLAG_COMBO, dtl.DI45, dtl.ODO20,dtl.ODO40, dtl.OOGI20 , dtl.OOGI40,ls.billing_terms "
					+ "			 from TRANSHIPMENT_REQUEST_DETAIL dtl,TRANSHIPMENT_REQUEST_HEADER hdr,mlo_master m ,mlo_master sm,LOADING_SUMMARY LS "
					+ "			 where hdr.BOOK_REQ_ID=dtl.BOOK_REQ_ID and m.mlo_code=dtl.MLO and LS.BOOK_DTL_ID=DTL.BOOKING_REQ_DTL_ID "
					+ "			 and (sm.mlo_code=dtl.SLOT)  and dtl.TRANSHIPMENT_DTL_ID =?"
					+" UNION"
					+" select dtl.sub_slot,hdr.voyage_no transhipvoyage, hdr.BOOK_REQ_ID,  hdr.BOOK_REQ_DT,  hdr.VESSEL_ID,  hdr.VOYAGE_NO, "
					+ "			 hdr.SECTOR_ID,  hdr.ROTATION_NO,  hdr.ETA,  hdr.ETD,  hdr.TRANSHIPMENT_TYPE, "
					+ "			 hdr.AVAILABILITY_DT,  hdr.BOOKING_MODE, dtl.slot SLOT_AC,sm.mlo_short_name as slotname, "
					+ "			 dtl.TRANSHIPMENTSELECT, dtl.POL,  dtl.POT1,  dtl.POT2,dtl.SPECIAL tSPECIAL, "
					+ "			 dtl.POT3,  dtl.POT4,  dtl.FPOD,  dtl.POLSEQ,   dtl.TRANSHIPMENT_DTL_ID, "
					+ "			 dtl.MLO,m.mlo_short_name mloname, LS.M20,  LS.M40,  LS.M45,  LS.D20,  LS.D40,  LS.D45,  LS.R20,  LS.R40,  LS.OOG20,  LS.OOG40,  LS.RI20,  LS.RI40, "
					+ "			 LS.MH40,  LS.DH40,  LS.RH40,  LS.DI20,  LS.DI40,  LS.MI20,  LS.MI40,  LS.FLEXI_20,LS.FLEXI_40,dtl.SPECIAL,  LS.TOTAL_TUES,  LS.WEIGHT, "
					+ "			 LS.OOG_SLOT_LOSS,  dtl.REMARKS,  dtl.WO_NO,  dtl.SHIPPER,  LS.IM51_20, LS.IM51_40,  dtl.STACK,  dtl.IMCHARGE,  dtl.INVOICE_TO, "
					+ "			 dtl.SHIPMENT,  dtl.CREATED_BY,  dtl.CREATED_DATE,  dtl.MODIFIED_BY,  dtl.MODIFIED_DATE,  dtl.APPROVED_BY, "
					+ "			 dtl.APPROVED_DATE,  dtl.STATUS,  dtl.SLOT,  dtl.FLAG,  dtl.COMPLETED_STATUS,  dtl.POT1_SEQ, "
					+ "			 dtl.POT2_SEQ,  dtl.POT3_SEQ,  dtl.POT4_SEQ, dtl.FLAG01,  dtl.FLAG12, dtl.FLAG23,  dtl.FLAG34,  dtl.FLAG4F, "
					+ "			 dtl.TOTAL_TRANSACTIONS,  dtl.COMPLETED_TRANS,  dtl.TRANSHIPMENT_FLAG_COMBO, dtl.DI45, dtl.ODO20,dtl.ODO40, dtl.OOGI20 , dtl.OOGI40,ls.billing_terms "
							+ "			 from TRANSHIPMENT_REQUEST_DETAIL dtl join TRANSHIPMENT_REQUEST_HEADER hdr on hdr.BOOK_REQ_ID=dtl.BOOK_REQ_ID \n"
							+ "join mlo_master m on m.mlo_code=dtl.MLO join mlo_master sm on (sm.mlo_code=dtl.SLOT)  join BOOKING_REQUEST_DETAIL LS on LS.BOOK_DTL_ID=DTL.BOOKING_REQ_DTL_ID "
							+ "left join LOADING_SUMMARY lss on lss.book_dtl_id=DTL.BOOKING_REQ_DTL_ID  where LS.approved_by is null and lss.loading_id is null and dtl.TRANSHIPMENT_DTL_ID =? ) A "
					+ "			 left join "
					+ "			 ( "+CHECK_COUNT_BOOKING_NEWSPLIT+" ) B   on B.TRANSHIPMENT_DTL_ID=A.TRANSHIPMENT_DTL_ID) T "
					+ "			 			 where m20>0 or m40>0  or m45>0  or d20>0  or d40>0  or d45>0  or r20>0  or r40>0 "
					+ "			 			 or oog20>0  or oog40>0  or ri20>0  or ri40>0 "
					+ "			 			 or flexi20>0  or flexi40>0  or IM5120>0  or IM5140>0";
	
	
	
	public static String GET_TRANSHIPMENT_DATA="select VOYAGE_NO,DI45,ODO20,ODO40,OOGI20,OOGI40,tSPECIAL,transhipvoyage,TRANSHIPMENT_DTL_ID,slotname,mlo,mloname,POL,POT1,POT2,POT3,POT4,FPOD,POLSEQ, "
			+ "M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,MI20,MI40,FLEXI20,FLEXI40,WEIGHT,IM5120,IM5140,oog_slot_loss, "
			+ "STACK,REMARKS,WO_NO,SHIPPER,IMCHARGE,INVOICE_TO,total_tues,shipment,sub_slot,STATUS,TRANSHIPMENT_FLAG_COMBO,FLAG01,FLAG12,FLAG23,FLAG34,FLAG4F,SLOT_AC,TRANSHIPMENT_TYPE,SECTOR_ID,billing_terms from ( "
			+ " select coalesce(DI45,0) DI45, coalesce(ODO20,0) ODO20,coalesce(ODO40,0) ODO40, coalesce(OOGI20,0) OOGI20, coalesce(OOGI40,0) OOGI40 ,tSPECIAL,transhipvoyage,a.BOOK_REQ_ID,SPECIAL, "
			+ " TO_CHAR(a.BOOK_REQ_DT,'dd/mm/yyyy') BOOK_REQ_DT,a.VOYAGE_NO,a.BOOK_REQ_ID,a.TRANSHIPMENT_DTL_ID,a.slotname,a.mlo,a.mloname,a.POL,a.POT1,a.POT2,a.POT3,a.POT4,a.FPOD,a.POLSEQ, "
			+ "coalesce(a.M20,0)  M20,coalesce(M40,0)  M40,coalesce(M45,0)  M45,coalesce(D20,0)  D20,coalesce(D40,0) D40,coalesce(D45,0)  D45, "
			+ "coalesce(a.R20,0) R20,coalesce(R40,0)  R40,coalesce(OOG20,0) OOG20,coalesce(OOG40,0)  OOG40,coalesce(RI20,0)  RI20,coalesce(RI40,0)  RI40, "
			+ "coalesce(a.MH40,0) MH40,coalesce(DH40,0) DH40,coalesce(RH40,0) RH40,coalesce(DI20,0)  DI20,coalesce(DI40,0) DI40,coalesce(MI20,0)  MI20, "
			+ "coalesce(a.MI40,0) MI40, coalesce(FLEXI_20,0) FLEXI20,coalesce(FLEXI_40,0)  FLEXI40,coalesce(WEIGHT,0)  WEIGHT,coalesce(IM51_20,0)  IM5120,coalesce(IM51_40,0) IM5140 , SPECIAL, "
			+ "coalesce(oog_slot_loss,0) oog_slot_loss,STACK,a.REMARKS,a.WO_NO,a.SHIPPER,a.IMCHARGE,SIMCOMPANYNAME(a.INVOICE_TO) INVOICE_TO,total_tues,a.shipment,coalesce(get_company(a.sub_slot),'MARSALINER') sub_slot, "
			+ "a.STATUS,a.TRANSHIPMENT_FLAG_COMBO,a.FLAG01,  a.FLAG12, a.FLAG23,  a.FLAG34,  a.FLAG4F,a.SLOT_AC,a.TRANSHIPMENT_TYPE,a.SECTOR_ID,a.billing_terms "
			+ "			 from (select dtl.sub_slot,hdr.voyage_no transhipvoyage, hdr.BOOK_REQ_ID,  hdr.BOOK_REQ_DT,  hdr.VESSEL_ID,  hdr.VOYAGE_NO, "
			+ "			 hdr.SECTOR_ID,  hdr.ROTATION_NO,  hdr.ETA,  hdr.ETD,  hdr.TRANSHIPMENT_TYPE, "
			+ "			 hdr.AVAILABILITY_DT,  hdr.BOOKING_MODE, dtl.slot SLOT_AC,sm.mlo_short_name as slotname, "
			+ "			 dtl.TRANSHIPMENTSELECT, dtl.POL,  dtl.POT1,  dtl.POT2,dtl.SPECIAL tSPECIAL, "
			+ "			 dtl.POT3,  dtl.POT4,  dtl.FPOD,  dtl.POLSEQ,   dtl.TRANSHIPMENT_DTL_ID, "
			+ "			 dtl.MLO,m.mlo_short_name mloname, LS.M20,  LS.M40,  LS.M45,  LS.D20,  LS.D40,  LS.D45,  LS.R20,  LS.R40,  LS.OOG20,  LS.OOG40,  LS.RI20,  LS.RI40, "
			+ "			 LS.MH40,  LS.DH40,  LS.RH40,  LS.DI20,  LS.DI40,  LS.MI20,  LS.MI40,  LS.FLEXI_20,LS.FLEXI_40,dtl.SPECIAL,  LS.NO_OF_TEUS TOTAL_TUES,  LS.TOTAL_WEIGHT WEIGHT, "
			+ "			 LS.OOG_SLOT_LOSS,  LS.REMARKS,  dtl.WO_NO,  dtl.SHIPPER,  LS.IMCO_20 IM51_20, LS.IMCO_40 IM51_40,  dtl.STACK,  dtl.IMCHARGE,  dtl.INVOICE_TO, "
			+ "			 dtl.SHIPMENT,  dtl.CREATED_BY,  dtl.CREATED_DATE,  dtl.MODIFIED_BY,  dtl.MODIFIED_DATE,  dtl.APPROVED_BY, "
			+ "			 dtl.APPROVED_DATE,  dtl.STATUS,  dtl.SLOT,  dtl.FLAG,  dtl.COMPLETED_STATUS,  dtl.POT1_SEQ, "
			+ "			 dtl.POT2_SEQ,  dtl.POT3_SEQ,  dtl.POT4_SEQ, dtl.FLAG01,  dtl.FLAG12, dtl.FLAG23,  dtl.FLAG34,  dtl.FLAG4F, "
			+ "			 dtl.TOTAL_TRANSACTIONS,  dtl.COMPLETED_TRANS,  dtl.TRANSHIPMENT_FLAG_COMBO, dtl.DI45, dtl.ODO20,dtl.ODO40, dtl.OOGI20 , dtl.OOGI40,ls.billing_terms "
			+ "			 from TRANSHIPMENT_REQUEST_DETAIL dtl,TRANSHIPMENT_REQUEST_HEADER hdr,mlo_master m ,mlo_master sm,LOADING_SUMMARY LS "
			+ "			 where hdr.BOOK_REQ_ID=dtl.BOOK_REQ_ID and m.mlo_code=dtl.MLO and LS.BOOK_DTL_ID=DTL.BOOKING_REQ_DTL_ID "
			+ "			 and (sm.mlo_code=dtl.SLOT)  and dtl.TRANSHIPMENT_DTL_ID =?"
			+" UNION"
			+" select dtl.sub_slot,hdr.voyage_no transhipvoyage, hdr.BOOK_REQ_ID,  hdr.BOOK_REQ_DT,  hdr.VESSEL_ID,  hdr.VOYAGE_NO, "
					+ "			 hdr.SECTOR_ID,  hdr.ROTATION_NO,  hdr.ETA,  hdr.ETD,  hdr.TRANSHIPMENT_TYPE, "
					+ "			 hdr.AVAILABILITY_DT,  hdr.BOOKING_MODE, dtl.slot SLOT_AC,sm.mlo_short_name as slotname, "
					+ "			 dtl.TRANSHIPMENTSELECT, dtl.POL,  dtl.POT1,  dtl.POT2,dtl.SPECIAL tSPECIAL, "
					+ "			 dtl.POT3,  dtl.POT4,  dtl.FPOD,  dtl.POLSEQ,   dtl.TRANSHIPMENT_DTL_ID, "
					+ "			 dtl.MLO,m.mlo_short_name mloname, LS.M20,  LS.M40,  LS.M45,  LS.D20,  LS.D40,  LS.D45,  LS.R20,  LS.R40,  LS.OOG20,  LS.OOG40,  LS.RI20,  LS.RI40, "
					+ "			 LS.MH40,  LS.DH40,  LS.RH40,  LS.DI20,  LS.DI40,  LS.MI20,  LS.MI40,  LS.FLEXI_20,LS.FLEXI_40,dtl.SPECIAL,  LS.TOTAL_TUES,  LS.WEIGHT, "
					+ "			 LS.OOG_SLOT_LOSS,  dtl.REMARKS,  dtl.WO_NO,  dtl.SHIPPER,  LS.IM51_20, LS.IM51_40,  dtl.STACK,  dtl.IMCHARGE,  dtl.INVOICE_TO, "
					+ "			 dtl.SHIPMENT,  dtl.CREATED_BY,  dtl.CREATED_DATE,  dtl.MODIFIED_BY,  dtl.MODIFIED_DATE,  dtl.APPROVED_BY, "
					+ "			 dtl.APPROVED_DATE,  dtl.STATUS,  dtl.SLOT,  dtl.FLAG,  dtl.COMPLETED_STATUS,  dtl.POT1_SEQ, "
					+ "			 dtl.POT2_SEQ,  dtl.POT3_SEQ,  dtl.POT4_SEQ, dtl.FLAG01,  dtl.FLAG12, dtl.FLAG23,  dtl.FLAG34,  dtl.FLAG4F, "
					+ "			 dtl.TOTAL_TRANSACTIONS,  dtl.COMPLETED_TRANS,  dtl.TRANSHIPMENT_FLAG_COMBO, dtl.DI45, dtl.ODO20,dtl.ODO40, dtl.OOGI20 , dtl.OOGI40,ls.billing_terms "
					+ "			 from TRANSHIPMENT_REQUEST_DETAIL dtl,TRANSHIPMENT_REQUEST_HEADER hdr,mlo_master m ,mlo_master sm,BOOKING_REQUEST_DETAIL LS,BOOKING_REQUEST_HEADER BH "
					+ "			 where LS.approved_by is null and  hdr.BOOK_REQ_ID=dtl.BOOK_REQ_ID and m.mlo_code=dtl.MLO and LS.BOOK_DTL_ID=DTL.BOOKING_REQ_DTL_ID and BH.book_req_id=LS.book_req_id and BH.voyage_no not like 'ITT' "
					+ "			 and (sm.mlo_code=dtl.SLOT)  and dtl.TRANSHIPMENT_DTL_ID =?"
			+ ") A "
			+ "			 ) T "
			+ "			 			 where m20>0 or m40>0  or m45>0  or d20>0  or d40>0  or d45>0  or r20>0  or r40>0 "
			+ "			 			 or oog20>0  or oog40>0  or ri20>0  or ri40>0 "
			+ "			 			 or flexi20>0  or flexi40>0  or IM5120>0  or IM5140>0";
	public static String INSERT_LOADING = "INSERT INTO LOADING_SUMMARY (LOADING_ID,BOOK_DTL_ID,VOYAGE_ID,SAILING_DT,MLO,POL,PORT_SEQUENCE,POD,POD_SEQ,FPOD,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,MI20,MI40,FLEXI,NO_OF_TEUS,TOTAL_WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IM51,STACK_TYPE,INCHARGE,INVOICE_TO,SHIPMENT,BL_GENERATED,EXVOYAGE,SLOT_CODE,CREATED_BY,flag,CREATED_DT,LOADING_DT,SUBSLOT) VALUES"
			+ " (?,?,?,now(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),now(),?)";

	public final static String INSERT_BOOKING_HEADER = "INSERT INTO BOOKING_REQUEST_HEADER (BOOK_REQ_ID,  VESSEL_ID, VOYAGE_NO, SECTOR_ID,TRANSHIPMENT_TYPE,BOOKING_MODE,CREATED_BY,CREATED_DATE,MODIFIED_BY,MODIFIED_DATE) VALUES (?,?,?,?,?,?,?,now(),null,null)";

	public final static String GET_VOYAGE_SECTOR = "select sector_id,company_wise from voyage where voyage_id=?";

	public final static String INSERT_RQUEST_ALLOCATION = "INSERT INTO REQUEST_ALLOCATE_HDR (BOOK_REQ_ID,  VESSEL_ID, VOYAGE_NO, SECTOR_ID,TRANSHIPMENT_TYPE,BOOKING_MODE, "
			+ " CREATED_BY,CREATED_DATE,MODIFIED_BY,MODIFIED_DATE) VALUES (?,?,?,?,?,?,?,now(),null,null)";

	public final static String INSERT_BOOK_HDR = "insert into  BOOKING_REQUEST_HEADER (BOOK_REQ_ID,  VESSEL_ID, VOYAGE_NO, SECTOR_ID,TRANSHIPMENT_TYPE,BOOKING_MODE,CREATED_BY,CREATED_DATE,MODIFIED_BY,MODIFIED_DATE) "
			+ "select BOOK_REQ_ID,  ?, ?, ?,TRANSHIPMENT_TYPE,BOOKING_MODE,CREATED_BY,CREATED_DATE,MODIFIED_BY,MODIFIED_DATE "
			+ "from REQUEST_ALLOCATE_HDR where BOOK_REQ_ID=?";

	public final static String DELETE_BOOK_HDR = "delete from REQUEST_ALLOCATE_HDR where BOOK_REQ_ID=?";

	public final static String INSERT_BOOKING_DETAIL = "INSERT INTO BOOKING_REQUEST_DETAIL(BOOK_DTL_ID,TRANSHIPMENT_DTL_ID, BOOK_REQ_ID, MLO,"
			+ "POL,POD,SLOT,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40,MH40,DH40, RH40, DI20,DI40, MI20, MI40,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,"
			+ "REMARKS,WO_NO,STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,SHIPPER,CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE,POLSEQ,PODSEQ,EX_VOYAGE,"
			+ "APPROVED_BY,APPROVED_DATE,FLEXI_20,FLEXI_40,IM51_20,IM51_40,SPECIAL,BOOK_REQ_DT,FPOD,subslot,flag,DI45, ODO20,ODO40, OOGI20 , OOGI40,trans_flag,billing_terms)"
			+ " VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),null,null,?,?,?,null,null,?,?,?,?,?,now(),?,SIMCOMPANYCODE(?),?,?,?,?,?,?,?,?)";

	public final static String INSERT_BOOK_DTL = "INSERT INTO BOOKING_REQUEST_DETAIL(BOOK_DTL_ID,TRANSHIPMENT_DTL_ID, BOOK_REQ_ID, MLO,"
			+ "POL,POD,SLOT,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40,MH40,DH40, RH40, DI20,DI40, MI20, MI40,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,"
			+ "REMARKS,WO_NO,STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,SHIPPER,CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE,POLSEQ,PODSEQ,EX_VOYAGE,"
			+ "APPROVED_BY,APPROVED_DATE,FLEXI_20,FLEXI_40,IM51_20,IM51_40,SPECIAL,BOOK_REQ_DT,FPOD,subslot,flag)"
			+ "select ?,TRANSHIPMENT_DTL_ID, ?, MLO,"
			+ "POL,?,SLOT,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40,MH40,DH40, RH40, DI20,DI40, MI20, MI40,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,"
			+ "REMARKS,WO_NO,?,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,SHIPPER,?, now(), MODIFIED_BY,MODIFIED_DATE,?,?,EX_VOYAGE,"
			+ "APPROVED_BY,APPROVED_DATE,FLEXI_20,FLEXI_40,IM51_20,IM51_40,SPECIAL,BOOK_REQ_DT,FPOD,subslot,2 from REQUEST_ALLOCATE_DTL where BOOK_REQ_ID=? and BOOK_DTL_ID=? ";

	public final static String DELETE_BOOK_DTL = "delete from REQUEST_ALLOCATE_DTL where BOOK_REQ_ID=? and BOOK_DTL_ID=?";

	public final static String INSERT_REQUEST_DETAIL = "INSERT INTO REQUEST_ALLOCATE_DTL(BOOK_DTL_ID,TRANSHIPMENT_DTL_ID, BOOK_REQ_ID, MLO,"
			+ "POL,POD,SLOT,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40,MH40,DH40, RH40, DI20,DI40, MI20, MI40,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,"
			+ "REMARKS,WO_NO,STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,SHIPPER,CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE,POLSEQ,PODSEQ,EX_VOYAGE,"
			+ "APPROVED_BY,APPROVED_DATE,FLEXI_20,FLEXI_40,IM51_20,IM51_40,SPECIAL,BOOK_REQ_DT,FPOD,subslot)"
			+ " VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),null,null,?,?,?,null,null,?,?,?,?,?,now(),?,SIMCOMPANYCODE(?))";

	public final static String UPDATE_BOOKING_DEATILS = "update BOOKING_REQUEST_DETAIL set flag=? where Book_dtl_id=?";

	public final static String FIND_FLAG = " select distinct pol,pod,TRANSHIPMENT_DTL_ID,flag,FLAG12,FLAG23,FLAG34,FLAG4F from ( "
			+ "   select TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID,TRANSHIPMENT_DTL_ID, TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect,FLAG12,FLAG23,FLAG34,FLAG4F, "
			+ "  CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '1' Then (CASE WHEN FLAG12 =0 Then 'FLAG12' END ) ELSE "
			+ "  (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '2' Then (CASE WHEN FLAG12 =0 Then 'FLAG12' ELSE  (CASE WHEN FLAG23 =0 Then 'FLAG23' END)  END ) "
			+ "  ELSE ( CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '3' Then  (CASE WHEN FLAG12 =0 Then 'FLAG12' ELSE  (CASE WHEN FLAG23 =0 Then 'FLAG23' ELSE  (CASE WHEN FLAG34 =0 Then 'FLAG34' END) END)  END )"
			+ "  ELSE (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '4' Then (CASE WHEN FLAG12 =0 Then 'FLAG12' ELSE  (CASE WHEN FLAG23 =0 Then 'FLAG23' ELSE  (CASE WHEN FLAG34 =0"
			+ "  Then 'FLAG34' ELSE (CASE WHEN FLAG4F =0 Then 'FLAG4F' END) END) END)  END ) end) end) end) end  As flag,"
			+ " CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '1' Then (CASE WHEN FLAG12 =0 Then pot1 END ) ELSE "
			+ " (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '2' Then (CASE WHEN FLAG12 =0 Then pot1 ELSE  (CASE WHEN FLAG23 =0 Then pot2 END)  END )"
			+ "  ELSE ( CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '3' Then  (CASE WHEN FLAG12 =0 Then pot1 ELSE  (CASE WHEN FLAG23 =0 Then pot2 ELSE  (CASE WHEN FLAG34 =0 Then pot3 END) END)  END )"
			+ " ELSE (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '4' Then (CASE WHEN FLAG12 =0 Then pot1 ELSE  (CASE WHEN FLAG23 =0 Then pot2 ELSE  (CASE WHEN FLAG34 =0"
			+ " Then pot3 ELSE (CASE WHEN FLAG4F =0 Then pot4 END) END) END)  END ) end) end) end) end  As pol"
			+ " ,CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '1' Then (CASE WHEN FLAG12 =0 Then fpod END ) ELSE "
			+ " (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '2' Then (CASE WHEN FLAG12 =0 Then pot2 ELSE  (CASE WHEN FLAG23 =0 Then fpod END)  END )"
			+ " ELSE ( CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '3' Then  (CASE WHEN FLAG12 =0 Then pot2 ELSE  (CASE WHEN FLAG23 =0 Then pot3 ELSE"
			+ " (CASE WHEN FLAG34 =0 Then fpod END) END)  END ) "
			+ " ELSE (CASE WHEN TRANSHIPMENT_REQUEST_DETAIL.TranShipmentselect like '4' Then (CASE  WHEN FLAG12 =0 Then pot2 ELSE  (CASE WHEN FLAG23 =0 Then pot3 ELSE  (CASE WHEN FLAG34 =0"
			+ " Then pot4 ELSE (CASE WHEN FLAG4F =0 Then fpod END) END) END)  END ) end) end) end) end  As pod "
			+ " from TRANSHIPMENT_REQUEST_DETAIL ,TRANSHIPMENT_REQUEST_HEADER  "
			+ " 			   where TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID=TRANSHIPMENT_REQUEST_DETAIL.BOOK_REQ_ID and"
			+ " (FLAG12 = 0 or  FLAG23 = 0 or  FLAG34 = 0 or  FLAG4F = 0 )) a where pol=? and pod=? and TRANSHIPMENT_DTL_ID=?";

	public final static String GET_COUNT_CONTAINER = "select count(*) countdta,max(lflag) lflag from (select "
			+ "			lflag,coalesce(a.M20,0)-coalesce(bM20,0) M20,coalesce(M40,0)-coalesce(bM40,0) M40,coalesce(M45,0)-coalesce(bM45,0) M45,coalesce(D20,0)-coalesce(bD20,0) D20,coalesce(D40,0)-coalesce(bD40,0) D40,coalesce(D45,0)-coalesce(bD45,0) D45, "
			+ "			coalesce(a.R20,0)-coalesce(bR20,0) R20,coalesce(R40,0)-coalesce(bR40,0) R40,coalesce(OOG20,0)-coalesce(bOOG20,0) OOG20,coalesce(OOG40,0)-coalesce(bOOG40,0) OOG40,coalesce(RI20,0)-coalesce(bRI20,0) RI20,coalesce(RI40,0)-coalesce(bRI40,0) RI40, "
			+ "			coalesce(a.MH40,0)-coalesce(bMH40,0) MH40,coalesce(DH40,0)-coalesce(bDH40,0) DH40,coalesce(RH40,0)-coalesce(bRH40,0) RH40,coalesce(DI20,0)-coalesce(bDI20,0) DI20,coalesce(DI40,0)-coalesce(bDI40,0) DI40,coalesce(MI20,0)-coalesce(bMI20,0) MI20, "
			+ "			coalesce(a.MI40,0)-coalesce(bMI40,0) MI40,  coalesce(WEIGHT,0)-coalesce(bWEIGHT,0) WEIGHT, coalesce(oog_slot_loss,0)-coalesce(boog_slot_loss,0) oog_slot_loss, coalesce(a.flexi_20,0)-coalesce(bflexi_20,0) flexi20,  coalesce(a.flexi_40,0)-coalesce(bflexi_40,0) flexi40  "
			+ "			from (select TRANSHIPMENT_DTL_ID,ls.M20,  ls.M40,  ls.M45,  ls.D20,  ls.D40,  ls.D45,  ls.R20,  ls.R40,  ls.OOG20,  ls.OOG40,  ls.RI20,  ls.RI40, "
			+ "			ls.MH40,  ls.DH40,  ls.RH40,  ls.DI20,  ls.DI40,  ls.MI20,  ls.MI40,    ls.NO_OF_TEUS TOTAL_TUES,  ls.TOTAL_WEIGHT WEIGHT, "
			+ "			ls.OOG_SLOT_LOSS , ls.flexi_20, ls.flexi_40       from      TRANSHIPMENT_REQUEST_DETAIL dtl,TRANSHIPMENT_REQUEST_HEADER hdr,loading_summary ls "
			+ "			where hdr.BOOK_REQ_ID=dtl.BOOK_REQ_ID and dtl.booking_req_dtl_id=ls.book_dtl_id  and TRANSHIPMENT_DTL_ID =?) A     left join "
			+ "			(select TRANSHIPMENT_DTL_ID,coalesce(ls.flag,'0') lflag,sum(coalesce(ls.M20,0)) bM20,coalesce(sum(ls.M40),0) bM40, "
			+ "			coalesce(sum(ls.M45),0) bM45, "
			+ "			coalesce(sum(ls.D20),0) bD20,coalesce(sum(ls.D40),0) bD40,coalesce(sum(ls.D45),0) bD45, "
			+ "			coalesce(sum(ls.R20),0) bR20,coalesce(sum(ls.R40),0) bR40,coalesce(sum(ls.OOG20),0) bOOG20,coalesce(sum(ls.OOG40),0) bOOG40,coalesce(sum(ls.RI20),0) bRI20,coalesce(sum(ls.RI40),0) bRI40,coalesce(sum(ls.MH40),0) bMH40, "
			+ "			coalesce(sum(ls.DH40),0) bDH40,coalesce(sum(ls.RH40),0) bRH40,coalesce(sum(ls.DI20),0) bDI20,coalesce(sum(ls.DI40),0) bDI40,coalesce(sum(ls.DI45),0) bDI45,coalesce(sum(ls.MI20),0) bMI20,coalesce(sum(ls.MI40),0) bMI40 "
			+ "			,coalesce(sum(ls.TOTAL_WEIGHT),0) bweight,coalesce(sum(ls.oog_slot_loss),0) boog_slot_loss, sum(coalesce(ls.flexi_20,0)) bflexi_20, sum(coalesce(ls.flexi_40,0)) bflexi_40 "
			+ "			from BOOKING_REQUEST_HEADER BH,BOOKING_REQUEST_DETAIL BD,loading_summary ls "
			+ "			where   BH.BOOK_REQ_ID=BD.BOOK_REQ_ID and 	 ls.BOOK_DTL_ID=BD.BOOK_DTL_ID"
			+ "			and   BD.TRANSHIPMENT_DTL_ID =?   AND BD.POL=? AND BD.POD=? "
			+ "			group by TRANSHIPMENT_DTL_ID ,ls.flag  ) B    on B.TRANSHIPMENT_DTL_ID=A.TRANSHIPMENT_DTL_ID) R where m20 <=0 and m40 <=0   and m45 <=0 "
			+ "			and  d20 <=0 and d40 <=0   and d45 <=0 and r20<=0 and r40<=0 and oog20<=0 and oog40<=0 and ri20<=0 and ri40<=0 and flexi20<=0 and flexi40<=0 ";
	 
	public final static String INSERT_CONTAINER_DETAILS = "INSERT INTO TRANS_CONTAINER_DETAILS (PORT_ROTATION,POL,POD,EXVOYAGE,DISCHAGE_DATE,Delay_days,ASSIGN_VOYAGE,ACTUAL_VOYAGE,CONTAINER_NO)"
			+ " values (?,?,?,?,?,?,?,?,?) ";

	public final static String FIND_BOOKING_REQ_ALL_CONTAINERS = "select count(*) countdata from ( "
			+ "						 select distinct (LOADING_SUMMARY.M20 -REQUEST_ALLOCATE_DTL.M20) as M20, "
			+ "						 (LOADING_SUMMARY.D20 -REQUEST_ALLOCATE_DTL.D20) as D20,(LOADING_SUMMARY.R20 -REQUEST_ALLOCATE_DTL.R20) as R20, "
			+ "						 (LOADING_SUMMARY.RI20 -REQUEST_ALLOCATE_DTL.RI20) as RI20 , "
			+ "						 (LOADING_SUMMARY.D40 -REQUEST_ALLOCATE_DTL.D40) as D40,(LOADING_SUMMARY.D45 -REQUEST_ALLOCATE_DTL.D45) as D45, "
			+ "						 (LOADING_SUMMARY.R40 -REQUEST_ALLOCATE_DTL.R40) as R40,(LOADING_SUMMARY.RI40 -REQUEST_ALLOCATE_DTL.RI40) as RI40, "
			+ "						  (LOADING_SUMMARY.M40 -REQUEST_ALLOCATE_DTL.M40) as M40, (LOADING_SUMMARY.M45 -REQUEST_ALLOCATE_DTL.M45) as M45, "
			+ "						   (LOADING_SUMMARY.OOG40 -REQUEST_ALLOCATE_DTL.OOG40) as OOG40,(LOADING_SUMMARY.OOG20 -REQUEST_ALLOCATE_DTL.OOG20) as OOG20 "
			+ "						 from REQUEST_ALLOCATE_DTL "
			+ "						 Inner Join REQUEST_ALLOCATE_HDR on REQUEST_ALLOCATE_DTL.BOOK_REQ_ID=REQUEST_ALLOCATE_HDR.BOOK_REQ_ID "
			+ "						 inner join TRANSHIPMENT_REQUEST_DETAIL on (TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=REQUEST_ALLOCATE_DTL.TRANSHIPMENT_DTL_ID "
			+ "						 or TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID=REQUEST_ALLOCATE_DTL.Book_dtl_id) "
			+ "						 Inner join TRANSHIPMENT_REQUEST_HEADER on TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID=TRANSHIPMENT_REQUEST_DETAIL.BOOK_REQ_ID "
			+ "             INNER JOIN LOADING_SUMMARY on LOADING_SUMMARY.Book_dtl_id=TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID "
			+ "						 where REQUEST_ALLOCATE_DTL.BOOK_DTL_ID=? ) where (M20>0 or M40>0 or M45>0 or D20 >0 or D40>0 or D45 >0 or R20 >0 or R40>0 or RI20>0 or RI40 >0 or OOG20>0 or OOG40>0)";
	public final static String FIND_BOOKING_CRE_ALL_CONTAINERS = "select count(*) countdata from ( "
			+ "			 select distinct (avg(LOADING_SUMMARY.M20)::int -sum(BOOKING_REQUEST_DETAIL.M20)) as M20, "
			+ "			 (avg(LOADING_SUMMARY.D20)::int -sum(BOOKING_REQUEST_DETAIL.D20)) as D20,(avg(LOADING_SUMMARY.R20)::int -sum(BOOKING_REQUEST_DETAIL.R20)) as R20, "
			+ "			 (avg(LOADING_SUMMARY.RI20)::int -sum(BOOKING_REQUEST_DETAIL.RI20)) as RI20 , "
			+ "			 (avg(LOADING_SUMMARY.D40)::int -sum(BOOKING_REQUEST_DETAIL.D40)) as D40,(avg(LOADING_SUMMARY.D45)::int -sum(BOOKING_REQUEST_DETAIL.D45)) as D45, "
			+ "			 (avg(LOADING_SUMMARY.R40)::int -sum(BOOKING_REQUEST_DETAIL.R40)) as R40,(avg(LOADING_SUMMARY.RI40)::int -sum(BOOKING_REQUEST_DETAIL.RI40)) as RI40, "
			+ "			  (avg(LOADING_SUMMARY.M40)::int -sum(BOOKING_REQUEST_DETAIL.M40)) as M40, (avg(LOADING_SUMMARY.M45)::int -sum(BOOKING_REQUEST_DETAIL.M45)) as M45, "
			+ "			   (avg(LOADING_SUMMARY.OOG40)::int -sum(BOOKING_REQUEST_DETAIL.OOG40)) as OOG40,(avg(LOADING_SUMMARY.OOG20)::int -sum(BOOKING_REQUEST_DETAIL.OOG20)) as OOG20, "
			+ "			   (avg(LOADING_SUMMARY.flexi_20)::int -sum(BOOKING_REQUEST_DETAIL.flexi_20)) as flexi_20,(avg(LOADING_SUMMARY.flexi_40)::int -sum(BOOKING_REQUEST_DETAIL.flexi_40)) as flexi_40, "
			+ "			   (avg(LOADING_SUMMARY.imco_20)::int -sum(BOOKING_REQUEST_DETAIL.im51_20)) as im51_20,(avg(LOADING_SUMMARY.imco_40)::int -sum(BOOKING_REQUEST_DETAIL.im51_40)) as im51_40 "
			+ "			 from BOOKING_REQUEST_DETAIL "
			+ "			 Inner Join BOOKING_REQUEST_HEADER on BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID "
			+ "			 inner join TRANSHIPMENT_REQUEST_DETAIL on (TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID "
			+ "			 ) "
			+ "			 Inner join TRANSHIPMENT_REQUEST_HEADER on TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID=TRANSHIPMENT_REQUEST_DETAIL.BOOK_REQ_ID "
			+ "       INNER JOIN LOADING_SUMMARY on LOADING_SUMMARY.BOOK_DTL_ID=TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID "
			+ "			 where BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=? "
//			+ "and BOOKING_REQUEST_DETAIL.Book_dtl_id=? "
			+ " UNION "
			+ " 		 select distinct (avg(LOADING_SUMMARY.M20)::int -sum(BOOKING_REQUEST_DETAIL.M20)) as M20, "
			+ "			 (avg(LOADING_SUMMARY.D20)::int -sum(BOOKING_REQUEST_DETAIL.D20)) as D20,(avg(LOADING_SUMMARY.R20)::int -sum(BOOKING_REQUEST_DETAIL.R20)) as R20, "
			+ "			 (avg(LOADING_SUMMARY.RI20)::int -sum(BOOKING_REQUEST_DETAIL.RI20)) as RI20 , "
			+ "			 (avg(LOADING_SUMMARY.D40)::int -sum(BOOKING_REQUEST_DETAIL.D40)) as D40,(avg(LOADING_SUMMARY.D45)::int -sum(BOOKING_REQUEST_DETAIL.D45)) as D45, "
			+ "			 (avg(LOADING_SUMMARY.R40)::int -sum(BOOKING_REQUEST_DETAIL.R40)) as R40,(avg(LOADING_SUMMARY.RI40)::int -sum(BOOKING_REQUEST_DETAIL.RI40)) as RI40, "
			+ "			  (avg(LOADING_SUMMARY.M40)::int -sum(BOOKING_REQUEST_DETAIL.M40)) as M40, (avg(LOADING_SUMMARY.M45)::int -sum(BOOKING_REQUEST_DETAIL.M45)) as M45, "
			+ "			   (avg(LOADING_SUMMARY.OOG40)::int -sum(BOOKING_REQUEST_DETAIL.OOG40)) as OOG40,(avg(LOADING_SUMMARY.OOG20)::int -sum(BOOKING_REQUEST_DETAIL.OOG20)) as OOG20, "
			+ "			   (avg(LOADING_SUMMARY.flexi_20)::int -sum(BOOKING_REQUEST_DETAIL.flexi_20)) as flexi_20,(avg(LOADING_SUMMARY.flexi_40)::int -sum(BOOKING_REQUEST_DETAIL.flexi_40)) as flexi_40, "
			+ "			   (avg(LOADING_SUMMARY.im51_20)::int -sum(BOOKING_REQUEST_DETAIL.im51_20)) as im51_20,(avg(LOADING_SUMMARY.im51_40)::int -sum(BOOKING_REQUEST_DETAIL.im51_40)) as im51_40 "
			+ "			 from BOOKING_REQUEST_DETAIL "
			+ "			 Inner Join BOOKING_REQUEST_HEADER on BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID "
			+ "			 inner join TRANSHIPMENT_REQUEST_DETAIL on (TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID "
			+ "			 ) "
			+ "			 Inner join TRANSHIPMENT_REQUEST_HEADER on TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID=TRANSHIPMENT_REQUEST_DETAIL.BOOK_REQ_ID "
			+ "       INNER JOIN BOOKING_REQUEST_DETAIL LOADING_SUMMARY on LOADING_SUMMARY.BOOK_DTL_ID=TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID "
			+ "			 where LOADING_SUMMARY.approved_by is null and BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=? "
//			+ "and BOOKING_REQUEST_DETAIL.Book_dtl_id=? "
			+ ") a where (M20>0 or M40>0 or M45>0 or D20 >0 or D40>0 or D45 >0 or R20 >0 or R40>0 or RI20>0 or RI40 >0 or OOG20>0 or OOG40>0 or flexi_20>0 or flexi_40>0 or im51_20>0 or im51_40>0)";
	public final static String GET_BOOKING_DATA = "  select distinct BOOKING_REQUEST_HEADER.VESSEL_ID vesselId,BOOKING_REQUEST_HEADER.VOYAGE_no voyageid,"
			+ "  BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID,TRANSHIPMENT_REQUEST_HEADER.Vessel_id firstvessel, "
			+ "  	 TRANSHIPMENT_REQUEST_HEADER.voyage_no firstVoyage,TRANSHIPMENT_REQUEST_DETAIL.POL firstpol,TRANSHIPMENT_REQUEST_DETAIL.FPOD firstfpod,"
			+ "   p.port_iso_code firstpolIso,TRANSHIPMENT_REQUEST_DETAIL.POLSEQ firstpolseq, "
			+ "  			 TRANSHIPMENT_REQUEST_DETAIL.POt1 firstpod,p1.port_iso_code firstpodIso,BOOKING_REQUEST_DETAIL.POL LPOL,  "
			+ "  		 BOOKING_REQUEST_DETAIL.POD LPOD,BOOKING_REQUEST_DETAIL.FPOD LFPOD,BOOKING_REQUEST_DETAIL.MLO,BOOKING_REQUEST_DETAIL.M20,BOOKING_REQUEST_DETAIL.M40,"
			+ "      BOOKING_REQUEST_DETAIL.M45,BOOKING_REQUEST_DETAIL.D20,BOOKING_REQUEST_DETAIL.D40,BOOKING_REQUEST_DETAIL.D45,"
			+ "  		BOOKING_REQUEST_DETAIL.DH40,BOOKING_REQUEST_DETAIL.DI20,BOOKING_REQUEST_DETAIL.DI40,BOOKING_REQUEST_DETAIL.R20,"
			+ "    BOOKING_REQUEST_DETAIL.R40,BOOKING_REQUEST_DETAIL.RH40,BOOKING_REQUEST_DETAIL.RI20,BOOKING_REQUEST_DETAIL.RI40,"
			+ "  		  BOOKING_REQUEST_DETAIL.MH40,BOOKING_REQUEST_DETAIL.MI20,BOOKING_REQUEST_DETAIL.MI40,BOOKING_REQUEST_DETAIL.OOG20,BOOKING_REQUEST_DETAIL.OOG40,"
			+ "       m.mlo_short_name mloshort,BOOKING_REQUEST_DETAIL.POLSEQ,"
			+ "      (BOOKING_REQUEST_DETAIL.M20+BOOKING_REQUEST_DETAIL.D20+BOOKING_REQUEST_DETAIL.R20+BOOKING_REQUEST_DETAIL.RI20+BOOKING_REQUEST_DETAIL.OOG20 +BOOKING_REQUEST_DETAIL.OOG_SLOT_LOSS +BOOKING_REQUEST_DETAIL.FLEXI_20+BOOKING_REQUEST_DETAIL.IM51_20) tues20,"
			+ "      (BOOKING_REQUEST_DETAIL.D40+BOOKING_REQUEST_DETAIL.D45+BOOKING_REQUEST_DETAIL.R40+BOOKING_REQUEST_DETAIL.RI40+BOOKING_REQUEST_DETAIL.M40+BOOKING_REQUEST_DETAIL.M45+BOOKING_REQUEST_DETAIL.OOG40+BOOKING_REQUEST_DETAIL.FLEXI_40+BOOKING_REQUEST_DETAIL.IM51_40) as  teus40,"
			+ "      (BOOKING_REQUEST_DETAIL.M20+BOOKING_REQUEST_DETAIL.D20+BOOKING_REQUEST_DETAIL.R20+BOOKING_REQUEST_DETAIL.RI20+BOOKING_REQUEST_DETAIL.OOG20+BOOKING_REQUEST_DETAIL.OOG_SLOT_LOSS+BOOKING_REQUEST_DETAIL.FLEXI_20+BOOKING_REQUEST_DETAIL.IM51_20)+2*(BOOKING_REQUEST_DETAIL.D40+BOOKING_REQUEST_DETAIL.D45"
			+ "  		   +BOOKING_REQUEST_DETAIL.R40+BOOKING_REQUEST_DETAIL.RI40+BOOKING_REQUEST_DETAIL.M40+BOOKING_REQUEST_DETAIL.M45+BOOKING_REQUEST_DETAIL.OOG40+BOOKING_REQUEST_DETAIL.FLEXI_40+BOOKING_REQUEST_DETAIL.IM51_40) as total_teus,"
			+ "       BOOKING_REQUEST_DETAIL.SLOT,BOOKING_REQUEST_DETAIL.subslot,BOOKING_REQUEST_DETAIL.STACK,BOOKING_REQUEST_DETAIL.trans_flag,TRANSHIPMENT_REQUEST_DETAIL.flag12,TRANSHIPMENT_REQUEST_DETAIL.flag23,TRANSHIPMENT_REQUEST_DETAIL.flag34,TRANSHIPMENT_REQUEST_DETAIL.flag4f,TRANSHIPMENT_REQUEST_DETAIL.remarks "
			+ "  		  from BOOKING_REQUEST_DETAIL "
			+ "       Inner Join BOOKING_REQUEST_HEADER on BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID"
			+ "  		  inner join TRANSHIPMENT_REQUEST_DETAIL on TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID"
			+ "  		  Inner join TRANSHIPMENT_REQUEST_HEADER on TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID=TRANSHIPMENT_REQUEST_DETAIL.BOOK_REQ_ID"
			+ "  		  left join mlo_master m on m.mlo_code=BOOKING_REQUEST_DETAIL.mlo"
			+ "  		  left join port_master p on p.port_code=TRANSHIPMENT_REQUEST_DETAIL.POL "
			+ "  		  left join port_master p1 on p1.port_code=TRANSHIPMENT_REQUEST_DETAIL.POt1 where BOOKING_REQUEST_DETAIL.BOOK_DTL_ID=? ";

	public final static String GET_REQUEST_DATA = "select distinct REQUEST_ALLOCATE_HDR.VESSEL_ID vesselId,REQUEST_ALLOCATE_HDR.VOYAGE_no voyageid, "
			+ "			  REQUEST_ALLOCATE_DTL.TRANSHIPMENT_DTL_ID,TRANSHIPMENT_REQUEST_HEADER.Vessel_id firstvessel, "
			+ "			  	 TRANSHIPMENT_REQUEST_HEADER.voyage_no firstVoyage,TRANSHIPMENT_REQUEST_DETAIL.POL firstpol, "
			+ "			   p.port_iso_code firstpolIso,TRANSHIPMENT_REQUEST_DETAIL.POLSEQ firstpolseq,TRANSHIPMENT_REQUEST_DETAIL.fpod firstfpod, "
			+ "			  			 TRANSHIPMENT_REQUEST_DETAIL.POt1 firstpod,p1.port_iso_code firstpodIso,REQUEST_ALLOCATE_DTL.POL LPOL, "
			+ "			  		 REQUEST_ALLOCATE_DTL.POD LPOD,REQUEST_ALLOCATE_DTL.FPOD LFPOD,REQUEST_ALLOCATE_DTL.MLO,REQUEST_ALLOCATE_DTL.M20,REQUEST_ALLOCATE_DTL.M40, "
			+ "			      REQUEST_ALLOCATE_DTL.M45,REQUEST_ALLOCATE_DTL.D20,REQUEST_ALLOCATE_DTL.D40,REQUEST_ALLOCATE_DTL.D45, "
			+ "			  		REQUEST_ALLOCATE_DTL.DH40,REQUEST_ALLOCATE_DTL.DI20,REQUEST_ALLOCATE_DTL.DI40,REQUEST_ALLOCATE_DTL.R20, "
			+ "			    REQUEST_ALLOCATE_DTL.R40,REQUEST_ALLOCATE_DTL.RH40,REQUEST_ALLOCATE_DTL.RI20,REQUEST_ALLOCATE_DTL.RI40, "
			+ "			  		  REQUEST_ALLOCATE_DTL.MH40,REQUEST_ALLOCATE_DTL.MI20,REQUEST_ALLOCATE_DTL.MI40,REQUEST_ALLOCATE_DTL.OOG20,REQUEST_ALLOCATE_DTL.OOG40, "
			+ "			       m.mlo_short_name mloshort,REQUEST_ALLOCATE_DTL.POLSEQ, "
			+ "			      (REQUEST_ALLOCATE_DTL.M20+REQUEST_ALLOCATE_DTL.D20+REQUEST_ALLOCATE_DTL.R20+REQUEST_ALLOCATE_DTL.RI20+REQUEST_ALLOCATE_DTL.OOG20 +REQUEST_ALLOCATE_DTL.OOG_SLOT_LOSS+REQUEST_ALLOCATE_DTL.FLEXI_20+REQUEST_ALLOCATE_DTL.IM51_20) tues20, "
			+ "			      (REQUEST_ALLOCATE_DTL.D40+REQUEST_ALLOCATE_DTL.D45+REQUEST_ALLOCATE_DTL.R40+REQUEST_ALLOCATE_DTL.RI40+REQUEST_ALLOCATE_DTL.M40+REQUEST_ALLOCATE_DTL.M45+REQUEST_ALLOCATE_DTL.OOG40+REQUEST_ALLOCATE_DTL.FLEXI_40+REQUEST_ALLOCATE_DTL.IM51_40) as  teus40, "
			+ "			      (REQUEST_ALLOCATE_DTL.M20+REQUEST_ALLOCATE_DTL.D20+REQUEST_ALLOCATE_DTL.R20+REQUEST_ALLOCATE_DTL.RI20+REQUEST_ALLOCATE_DTL.OOG20+REQUEST_ALLOCATE_DTL.OOG_SLOT_LOSS+REQUEST_ALLOCATE_DTL.FLEXI_20+REQUEST_ALLOCATE_DTL.IM51_20)+2*(REQUEST_ALLOCATE_DTL.D40+REQUEST_ALLOCATE_DTL.D45 "
			+ "			  		   +REQUEST_ALLOCATE_DTL.R40+REQUEST_ALLOCATE_DTL.RI40+REQUEST_ALLOCATE_DTL.M40+REQUEST_ALLOCATE_DTL.M45+REQUEST_ALLOCATE_DTL.OOG40+REQUEST_ALLOCATE_DTL.FLEXI_40+REQUEST_ALLOCATE_DTL.IM51_40) as total_teus, "
			+ "			       REQUEST_ALLOCATE_DTL.SLOT,REQUEST_ALLOCATE_DTL.subslot,REQUEST_ALLOCATE_DTL.STACK "
			+ "			  		  from REQUEST_ALLOCATE_DTL "
			+ "			       Inner Join REQUEST_ALLOCATE_HDR on REQUEST_ALLOCATE_HDR.BOOK_REQ_ID=REQUEST_ALLOCATE_DTL.BOOK_REQ_ID "
			+ "			  		  inner join TRANSHIPMENT_REQUEST_DETAIL on TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=REQUEST_ALLOCATE_DTL.TRANSHIPMENT_DTL_ID "
			+ "			  		  Inner join TRANSHIPMENT_REQUEST_HEADER on TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID=TRANSHIPMENT_REQUEST_DETAIL.BOOK_REQ_ID "
			+ "			  		  left join mlo_master m on m.mlo_code=REQUEST_ALLOCATE_DTL.mlo "
			+ "			  		  left join port_master p on p.port_code=TRANSHIPMENT_REQUEST_DETAIL.POL "
			+ "			  		  left join port_master p1 on p1.port_code=TRANSHIPMENT_REQUEST_DETAIL.POt1 where REQUEST_ALLOCATE_DTL.BOOK_DTL_ID=? ";

	public final static String GET_CONTAINER_DATA = "select SLOT_MSG_DTL.SLOT_MSG_DTL_ID,SLOT_MSG_DTL.CONTAINER_NO,SLOT_MSG_DTL.SLOT_SIZE,SLOT_MSG_DTL.POL,SLOT_MSG_DTL.POD,SLOT_MSG_DTL.STACK_TYPE,SLOT_MSG_DTL.Mlo_code"
			+ " from SLOT_MSG_DTL"
			+ " where   slot_msg_id in(select slot_msg_id from  SLOT_MSG_HDR"
			+ " where vessel_id=? and voyage_no=?) and SLOT_MSG_DTL.pol=? and SLOT_MSG_DTL.pod=? and SLOT_MSG_DTL.fpod=? and SLOT_MSG_DTL.mlo_code=? and SLOT_MSG_DTL.pol_seq=? and case when null_or_empty(SLOT_MSG_DTL.slot)=false then SLOT_MSG_DTL.slot=? else 1=1 end and case when null_or_empty(SLOT_MSG_DTL.subslot)=false then SLOT_MSG_DTL.subslot=? else 1=1 end";

	public final static String GET_CONTAINER_DATA_ISO = "select SLOT_MSG_DTL.SLOT_MSG_DTL_ID,SLOT_MSG_DTL.CONTAINER_NO,SLOT_MSG_DTL.SLOT_SIZE,SLOT_MSG_DTL.POL,SLOT_MSG_DTL.POD,SLOT_MSG_DTL.STACK_TYPE,SLOT_MSG_DTL.Mlo_code"
			+ " from SLOT_MSG_DTL"
			+ " where   slot_msg_id in(select slot_msg_id from  SLOT_MSG_HDR"
			+ " where vessel_id=? and voyage_no=?) and SLOT_MSG_DTL.pol=? and SLOT_MSG_DTL.pod=? and get_port_iso(SLOT_MSG_DTL.fpod)=get_port_iso(?) and SLOT_MSG_DTL.mlo_code=? and SLOT_MSG_DTL.pol_seq=? and case when null_or_empty(SLOT_MSG_DTL.slot)=false then SLOT_MSG_DTL.slot=? else 1=1 end and case when null_or_empty(SLOT_MSG_DTL.subslot)=false then SLOT_MSG_DTL.subslot=? else 1=1 end";
	
	public final static String GET_CONTAINER_DATA_JEA_ISO = " ";
	
	public final static String INSERT_SLOT_HDR = "Insert into SLOT_MSG_HDR (SLOT_MSG_ID,  SLOT_MSG_DT,  VESSEL_ID,  VOYAGE_NO,  PORT,  SAILING_DT,  CREATED_BY,  CREATED_DT)"
			+ " values (?,now(),?,?,?,?,?,now())";
	
	public final static String DELETE_SLOT_MSG = " delete from SLOT_MSG_DTL where  SLOT_MSG_DTL_ID=?";

	public final static String INT_REQ_SLOT_HDR = "Insert into SLOT_MSG_HDR (SLOT_MSG_ID,  SLOT_MSG_DT,  VESSEL_ID,  VOYAGE_NO,  PORT,  SAILING_DT,  CREATED_BY,  CREATED_DT)"
			+ "select  ?,  now(),  ?,  ?,  PORT,  SAILING_DT,  ?,  CREATED_DT from  REQUEST_ALLOCATE_SLOT_MSG_HDR where BOOK_DTL_ID=? ";

	public final static String INSERT_REQ_SLOT_HDR = "Insert into REQUEST_ALLOCATE_SLOT_MSG_HDR (BOOK_DTL_ID,SLOT_MSG_ID,  SLOT_MSG_DT,  VESSEL_ID,  VOYAGE_NO,  PORT,  SAILING_DT,  CREATED_BY,  CREATED_DT)"
			+ " values (?,?,now(),?,?,?,now(),?,now())";

	public final static String INSERT_SLOT_DTL = "Insert into SLOT_MSG_DTL (SLOT_MSG_DTL_ID,  SLOT_MSG_ID,  SL_NO,  MLO_CODE,  SLOT,  CONTAINER_NO,  SLOT_SIZE,  STATUS,  STOWAGE,  WEIGHT,  POL,"
			+ " POD,  FPOD,  THRU_BL,  REFER_TEMP,  IMCO_CLASS,  OOG_UN_NO,  OOG_L,  OOG_W,  OOG_H,  REMARKS,  CONTR_TYPE,"
			+ " CLAS,  SETTING,  HEIGHT,  OPT_PORT,  FULLOREMPTY,  MLO_SHRT_NAME,  SLOT_LOSS,  POL_SEQ,  BILL_NO,  STACK_TYPE,  IS_DPA,SUBSLOT,book_dtl_id,is_trans)"
			+ " SELECT 'SMD'||nextval('SLOT_MSG_DTL_SEQ'),  ?,  SL_NO,  ?,  SLOT,  ?,  ?,  STATUS,  STOWAGE,  WEIGHT,  ?,"
			+ " ?,  ?,  THRU_BL,  REFER_TEMP,  IMCO_CLASS,  OOG_UN_NO,  OOG_L,  OOG_W,  OOG_H,  REMARKS,  CONTR_TYPE,"
			+ " CLAS,  SETTING,  HEIGHT,  OPT_PORT,  FULLOREMPTY,  ?,  SLOT_LOSS,  ?,  BILL_NO,  ?,  'N',?,?,'Y'"
			+ " FROM SLOT_MSG_DTL where SLOT_MSG_DTL_id=?";
			
			//+ "CONTAINER_NO =?  and MLO_code=? and pol=? and pod=? and fpod=? and SLOT_SIZE=? and slot_msg_id in (select slot_msg_id from slot_msg_hdr where voyage_no=?)";

	public final static String INT_REQ_SLOT_DTL = "Insert into SLOT_MSG_DTL (SLOT_MSG_DTL_ID,  SLOT_MSG_ID,  SL_NO,  MLO_CODE,  SLOT,  CONTAINER_NO,  SLOT_SIZE,  STATUS,  STOWAGE,  WEIGHT,  POL,"
			+ " POD,  FPOD,  THRU_BL,  REFER_TEMP,  IMCO_CLASS,  OOG_UN_NO,  OOG_L,  OOG_W,  OOG_H,  REMARKS,  CONTR_TYPE,"
			+ " CLAS,  SETTING,  HEIGHT,  OPT_PORT,  FULLOREMPTY,  MLO_SHRT_NAME,  SLOT_LOSS,  POL_SEQ,  BILL_NO,  STACK_TYPE,  IS_DPA)"
			+ " SELECT 'SMD'||to_char(SLOT_MSG_DTL_SEQ.nextval),  ?,  SL_NO,  MLO_CODE,  SLOT,  CONTAINER_NO,  SLOT_SIZE,  STATUS,  STOWAGE,  WEIGHT,  POL,"
			+ " ?,  FPOD,  THRU_BL,  REFER_TEMP,  IMCO_CLASS,  OOG_UN_NO,  OOG_L,  OOG_W,  OOG_H,  REMARKS,  CONTR_TYPE,"
			+ " CLAS,  SETTING,  HEIGHT,  OPT_PORT,  FULLOREMPTY,  MLO_SHRT_NAME,  SLOT_LOSS,  ?,  BILL_NO,  STACK_TYPE,  IS_DPA from REQUEST_ALLOCATE_SLOT_MSG_DTL where BOOK_DTL_ID=?";
 

	public final static String INSERT_REQ_SLOT_DTL = "Insert into REQUEST_ALLOCATE_SLOT_MSG_DTL (BOOK_DTL_ID,SLOT_MSG_DTL_ID,  SLOT_MSG_ID,  SL_NO,  MLO_CODE,  SLOT,  CONTAINER_NO,  SLOT_SIZE,  STATUS,  STOWAGE,  WEIGHT,  POL,"
			+ " POD,  FPOD,  THRU_BL,  REFER_TEMP,  IMCO_CLASS,  OOG_UN_NO,  OOG_L,  OOG_W,  OOG_H,  REMARKS,  CONTR_TYPE,"
			+ " CLAS,  SETTING,  HEIGHT,  OPT_PORT,  FULLOREMPTY,  MLO_SHRT_NAME,  SLOT_LOSS,  POL_SEQ,  BILL_NO,  STACK_TYPE,  IS_DPA,subslot)"
			+ " SELECT ?,'SMD'||to_char(SLOT_MSG_DTL_SEQ.nextval),  ?,  SL_NO,  ?,  SLOT,  ?,  ?,  STATUS,  STOWAGE,  WEIGHT,  ?,"
			+ " ?,  ?,  THRU_BL,  REFER_TEMP,  IMCO_CLASS,  OOG_UN_NO,  OOG_L,  OOG_W,  OOG_H,  REMARKS,  CONTR_TYPE,"
			+ " CLAS,  SETTING,  HEIGHT,  OPT_PORT,  FULLOREMPTY,  ?,  SLOT_LOSS,  ?,  BILL_NO,  STACK_TYPE,  'N',?"
			+ " FROM SLOT_MSG_DTL where CONTAINER_NO =?  and MLO_code=? and pol=? and pod=? and Fpod=? and SLOT_SIZE=?";

	public final static String GET_PORT_ISO = "select port_iso_code  from port_master where port_code=?";

	public final static String UPDATE_TRANS_REASON = "update TRANSHIPMENT_REQUEST_DETAIL set REASON=? where  TRANSHIPMENT_DTL_ID=?";

	public final static String LOADING_APPROVE_COUNT = "select count(*) from LOADING_SUMMARY "
			+ "	  Inner Join BOOKING_REQUEST_DETAIL on LOADING_SUMMARY.BOOK_DTL_ID=BOOKING_REQUEST_DETAIL.BOOK_DTL_ID"
			+ "	  inner join TRANSHIPMENT_REQUEST_DETAIL on TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID"
			+ "	  Inner join TRANSHIPMENT_REQUEST_HEADER on TRANSHIPMENT_REQUEST_HEADER.BOOK_REQ_ID=TRANSHIPMENT_REQUEST_DETAIL.BOOK_REQ_ID  and LOADING_SUMMARY.POL=TRANSHIPMENT_REQUEST_DETAIL.POl"
			+ " and LOADING_SUMMARY.POD=TRANSHIPMENT_REQUEST_DETAIL.POT1 and TRANSHIPMENT_REQUEST_HEADER.voyage_no=LOADING_SUMMARY.VOYAGE_ID"
			+ " where LOADING_SUMMARY.APPROVED_BY is not null and LOADING_SUMMARY.APPROVED_DT is not null and BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=?";

	public final static String GET_LOADING_TRANS_APPROVE = "select count(*) countdta from loading_summary where book_dtl_id in (select book_dtl_id from BOOKING_REQUEST_DETAIL "
			+ " where BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =?) and loading_summary.APPROVED_BY is not null ";

	public final static String GET_TRANSH_APPROVE = "select  count(*) countdta from loading_summary where book_dtl_id in (select TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID from TRANSHIPMENT_REQUEST_DETAIL where TRANSHIPMENT_DTL_ID=?) and loading_summary.APPROVED_BY is not null";
	
	
	
	
	public final static String GET_TRANS_lOAD="select count(*) countdata,coalesce(get_tdl_rotation(?,?),max(rotation_number)) rotationno,line_code  from trans_discharge_load  where origin_port=? and  pot1=? and (pot2=? or pot3=? or distination_port=?) and mlo=? and agent_voyage_number=? and shipment_term='TBL' and (book_dtl_id is  null or book_dtl_id ='')  and rotation_number = (get_tdl_rotation(?,?) )";
	
	public final static String CHECK_LEG_DATA="select count(*) as countdata,coalesce(max(flag),'1') as flag  from booking_request_detail a inner join( "+
			" select  max(book_dtl_id) as book_dtl_id "+
			" from booking_request_detail bd,booking_request_header bh "+ 
			" where TRANSHIPMENT_DTL_ID =? and bd.book_req_id=bd.book_req_id  and bh.voyage_no not like 'ITT'"+
			" group by TRANSHIPMENT_DTL_ID) b on a.book_dtl_id=b.book_dtl_id";
	
	public final static String PERVIOUS_LEG_APPROVE= "select  count(*) countdta from loading_summary where book_dtl_id in "
			+ " (select max(booking_request_detail.book_dtl_id) as book_dtl_id "
			+ "from TRANSHIPMENT_REQUEST_DETAIL,booking_request_detail,booking_request_header where (booking_request_detail.book_dtl_id=TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID "
			+ " or booking_request_detail.TRANSHIPMENT_DTL_ID=TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID) "
			+ " and  TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID=?  "
			+ " and booking_request_header.book_req_id=booking_request_detail.book_req_id  and booking_request_header.voyage_no<>'ITT' "
			+ " and case when flag12=0 then booking_request_detail.flag::int<2 when flag23=0 then booking_request_detail.flag::int<3 when flag34=0 then booking_request_detail.flag::int<4 "
			+ " when flag4f=0 then booking_request_detail.flag::int<5  end ) "
			+ " and loading_summary.APPROVED_BY is not null";
	
	public final static String CA_WAITING = "select case when null_or_empty(ca.status,'')='W' then 1 else 0 end from transhipment_request_detail trd left join loading_summary l on l.book_dtl_id=trd.booking_req_dtl_id "
			+ " left join (select cc.loading_no,cc.status from correction_advise cc where status='W' ) ca on ca.loading_no=l.loading_id where trd.transhipment_dtl_id= ?";
			
	public final static String GET_FIND_ISO=" select count(*) from "+
			"(select port_iso_code from port_master p where port_code =?) a,"+
			"(select port_iso_code from port_master p1 where port_code=?)b where a.port_iso_code=b.port_iso_code";
	
	public final static String GET_MIN_ETA  =	  " select count(*) from voyage_port  inner join voyage v on voyage_port.voyage_id=v.voyage_id"
			+ "  where  to_timestamp(coalesce(to_char((eta + interval '1h' *berth_hour +  interval '1h'  *stay_hrs +"
					+"   interval '1h' * stay_hrs_con + interval '1m' * berth_min  + interval '1m' * stay_min),"
					+  " 'dd/mm/yyyy hh24:mi:ss'),to_char (eta ,'dd/mm/yyyy hh24:mi:ss')),'DD/MM/YYYY hh24:mi:ss')::timestamp = "
					+  " ( select min(etd) as etd from("
					+  " SELECT  to_timestamp(coalesce(to_char((eta + interval '1h' *berth_hour +  interval '1h'  *stay_hrs +"
					 + " interval '1h' * stay_hrs_con + interval '1m' * berth_min  + interval '1m' * stay_min),"
					+ "  'dd/mm/yyyy hh24:mi:ss'),to_char (eta ,'dd/mm/yyyy hh24:mi:ss')),'DD/MM/YYYY hh24:mi:ss')::timestamp "
					+ "   etd FROM voyage_port vp inner join voyage v on vp.voyage_id=v.voyage_id  ";
	
	public final static String GET_MAX_SAIL  = "select (sailing_dt) as sailingDt, pol as  prevpol , voyage_id as voyageId, trim(port_sequence) port_sequence   from loading_summary  ";
	
	public final static String GET_FIRST_MIN  =  "  select   etd as minEtd , vessel_id as minVessel, voyage_id as minVoyage from(       "
	              + "   SELECT  to_timestamp(coalesce(to_char((eta + interval '1h' *berth_hour +  interval '1h'  *stay_hrs +"
	              +  "   interval '1h' * stay_hrs_con + interval '1m' * berth_min  + interval '1m' * stay_min),"
	               + "  'dd/mm/yyyy hh24:mi:ss'),to_char (eta ,'dd/mm/yyyy hh24:mi:ss')),'DD/MM/YYYY hh24:mi:ss')::timestamp "
	                + "    etd  , vp.voyage_id ,V.vessel_id "
	                +  "   FROM voyage_port vp inner join voyage v on vp.voyage_id=v.voyage_id ";
             
	
	public final static String GET_CONTAINER_DATA_TO_HOLD = "select SLOT_MSG_DTL.SLOT_MSG_DTL_ID,SLOT_MSG_DTL.CONTAINER_NO,SLOT_MSG_DTL.SLOT_SIZE,SLOT_MSG_DTL.POL,SLOT_MSG_DTL.POD,SLOT_MSG_DTL.STACK_TYPE,SLOT_MSG_DTL.Mlo_code"
			+ " from SLOT_MSG_DTL"
			+ " where   book_dtl_id=?";
	
	public final static String GET_COUNT_CONT_BL="select d20,d40,di20,di40,di45,r20,r40,oog20,oog40,m20,m40,mi20,mi40,ri20,ri40,im51_20,im51_40,flexi_20,flexi_40 from slot_trans_hold_cont where book_dtl_id=?";
	
	public final static String UPDATE_BOOKING_CONTAINER="update booking_request_detail set d20=?,d40=?,di20=?,di40=?,di45=?,r20=?,r40=?,oog20=?,oog40=?,m20=?,m40=?,mi20=?,mi40=?,ri20=?,ri40=?,im51_20=?,im51_40=?,flexi_20=?,flexi_40=? where book_dtl_id=?";

	
	public  final static String GET_NEXT_LEG="select count(*) from booking_request_detail where TRANSHIPMENT_DTL_ID=? and upper(trans_flag)=?";

	public static String check_partial = "select total_tues-(select sum(total_tues) from booking_request_detail brd where flag=? and  brd.transhipment_dtl_id = trd.transhipment_dtl_id )   from transhipment_request_detail trd where  transhipment_dtl_id =? ";
}