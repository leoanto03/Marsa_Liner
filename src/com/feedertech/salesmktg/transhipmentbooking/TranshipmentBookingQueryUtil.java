package com.feedertech.salesmktg.transhipmentbooking;

public class TranshipmentBookingQueryUtil {

//	public final static String GET_BOOKING_DETAIL_ROWID = "select 'BD'|| nextval('booking_detail_id_seq') as bookingDetailId ";
	
	public final static String GET_BOOKING_DETAIL_ROWID =
		    "SELECT 'MOBK' || ? || ? || nextval('booking_detail_id_seq') AS bookingDetailId";

	public final static String UPADTE_TRANSHIPMENT_BOOKINGDATA = "update TRANSHIPMENT_REQUEST_DETAIL set  M20 = ?,M40=?,M45=?, D20=?,D40=?, D45=?,R20=?,R40=?, OOG20=?,OOG40=?,RI20=?,RI40=?,MH40=?,DH40=?,RH40=?,DI20=?, DI40=?, DI45=?, MI20=?,MI40=?, ODO20=?,ODO40=?, OOGI20=?,OOGI40=?, FLEXI =?,WEIGHT = ?,TOTAL_TUES =?,OOG_SLOT_LOSS=?,WO_NO=?,REMARKS = ?,IM51 =?,STACK = ?,IMCHARGE=?,INVOICE_TO = ?,SHIPMENT=?,SHIPPER=?,FLAG01= ?,FLAG12 =?,FLAG23 = ?,FLAG34 = ?,FLAG4F = ? where BOOK_DTL_ID = ? AND TRANSHIPMENT_DTL_ID = ?";

	
	public static String GET_TRANSHIPMENT_BOOKING_LIST(String portLists) {
		if (portLists != null) {
			return "select * from (select hdr.book_req_id bookingRequestNo ,hdr.voyage_no,hdr.VESSEL_ID vesselId,dtl.book_dtl_id bookingDetailId,dtl.POL pol,dtl.POT1 pot,dtl.FPOD fpod,mlo_name mloname from ( "
					+ " select a.book_req_id,b.book_dtl_id,pol,pot1,fpod,mlo,a.CREATED_DATE from TRANSHIPMENT_REQUEST_DETAIL a  Inner join  "
					+ " (select max(book_dtl_id) book_dtl_id,book_req_id from TRANSHIPMENT_REQUEST_DETAIL where BOOKING_REQ_DTL_ID is not null and    (TRANSHIPMENT_REQUEST_DETAIL.pol " + "IN(" + portLists + ")  or TRANSHIPMENT_REQUEST_DETAIL.pot1 " + "IN(" + portLists + ") or TRANSHIPMENT_REQUEST_DETAIL.pot2 " + "IN(" + portLists + ") or TRANSHIPMENT_REQUEST_DETAIL.pot3 " + "IN(" + portLists + ")) group by book_req_id ) b "
					+ " on a.book_req_id=b.book_req_id and  a.book_dtl_id=b.book_dtl_id) dtl,mlo_master, TRANSHIPMENT_REQUEST_HEADER hdr where mlo_code=mlo and hdr.book_req_id=dtl.book_req_id and dtl.POT1 is not null order by dtl.CREATED_DATE desc ) a ";
 
		} else {
			return "select * from (select hdr.book_req_id bookingRequestNo ,hdr.voyage_no,hdr.VESSEL_ID vesselId,dtl.book_dtl_id bookingDetailId,dtl.POL pol,dtl.POT1 pot,dtl.FPOD fpod,mlo_name mloname from ( "
					+ " select a.book_req_id,b.book_dtl_id,pol,pot1,fpod,mlo,a.CREATED_DATE from TRANSHIPMENT_REQUEST_DETAIL a  Inner join  "
					+ " (select max(book_dtl_id) book_dtl_id,book_req_id from TRANSHIPMENT_REQUEST_DETAIL where BOOKING_REQ_DTL_ID is not null  group by book_req_id ) b "
					+ " on a.book_req_id=b.book_req_id and  a.book_dtl_id=b.book_dtl_id) dtl,mlo_master, TRANSHIPMENT_REQUEST_HEADER hdr where mlo_code=mlo and hdr.book_req_id=dtl.book_req_id and dtl.POT1 is not null order by dtl.CREATED_DATE desc ) a ";

		}

	}
	
	public static String GET_TRANSHIPMENT_BOOKING_LIST_SIN_USER(String portLists) {
		if (portLists != null) {
			return "select * from (select hdr.book_req_id bookingRequestNo ,hdr.voyage_no,hdr.VESSEL_ID vesselId,dtl.book_dtl_id bookingDetailId,dtl.POL pol,dtl.POT1 pot,dtl.FPOD fpod,mlo_name mloname from ( "
					+ " select a.book_req_id,b.book_dtl_id,pol,pot1,fpod,mlo,a.CREATED_DATE from TRANSHIPMENT_REQUEST_DETAIL a  Inner join  "
					+ " (select max(book_dtl_id) book_dtl_id,book_req_id from TRANSHIPMENT_REQUEST_DETAIL where BOOKING_REQ_DTL_ID is not null and    (TRANSHIPMENT_REQUEST_DETAIL.pol " + "IN(" + portLists + ")  or TRANSHIPMENT_REQUEST_DETAIL.pot1 " + "IN(" + portLists + ") or TRANSHIPMENT_REQUEST_DETAIL.pot2 " + "IN(" + portLists + ") or TRANSHIPMENT_REQUEST_DETAIL.pot3 " + "IN(" + portLists + ")) group by book_req_id ) b "
					+ " on a.book_req_id=b.book_req_id and  a.book_dtl_id=b.book_dtl_id) dtl,mlo_master, TRANSHIPMENT_REQUEST_HEADER hdr where hdr.voyage_no in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA'))) "
					+ " and mlo_code=mlo and hdr.book_req_id=dtl.book_req_id and dtl.POT1 is not null order by dtl.CREATED_DATE desc ) a ";
 
		} else {
			return "select * from (select hdr.book_req_id bookingRequestNo ,hdr.voyage_no,hdr.VESSEL_ID vesselId,dtl.book_dtl_id bookingDetailId,dtl.POL pol,dtl.POT1 pot,dtl.FPOD fpod,mlo_name mloname from ( "
					+ " select a.book_req_id,b.book_dtl_id,pol,pot1,fpod,mlo,a.CREATED_DATE from TRANSHIPMENT_REQUEST_DETAIL a  Inner join  "
					+ " (select max(book_dtl_id) book_dtl_id,book_req_id from TRANSHIPMENT_REQUEST_DETAIL where BOOKING_REQ_DTL_ID is not null  group by book_req_id ) b "
					+ " on a.book_req_id=b.book_req_id and  a.book_dtl_id=b.book_dtl_id) dtl,mlo_master, TRANSHIPMENT_REQUEST_HEADER hdr where  hdr.voyage_no in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA'))) "
					+ " and mlo_code=mlo and hdr.book_req_id=dtl.book_req_id and dtl.POT1 is not null order by dtl.CREATED_DATE desc ) a ";

		}

	}
	
	public static String GET_TRANSHIPMENT_BOOKING_LIST_MY_USER(String portLists) {
		if (portLists != null) {
			return "select * from (select hdr.book_req_id bookingRequestNo ,hdr.voyage_no,hdr.VESSEL_ID vesselId,dtl.book_dtl_id bookingDetailId,dtl.POL pol,dtl.POT1 pot,dtl.FPOD fpod,mlo_name mloname from ( "
					+ " select a.book_req_id,b.book_dtl_id,pol,pot1,fpod,mlo,a.CREATED_DATE from TRANSHIPMENT_REQUEST_DETAIL a  Inner join  "
					+ " (select max(book_dtl_id) book_dtl_id,book_req_id from TRANSHIPMENT_REQUEST_DETAIL where BOOKING_REQ_DTL_ID is not null and    (TRANSHIPMENT_REQUEST_DETAIL.pol " + "IN(" + portLists + ")  or TRANSHIPMENT_REQUEST_DETAIL.pot1 " + "IN(" + portLists + ") or TRANSHIPMENT_REQUEST_DETAIL.pot2 " + "IN(" + portLists + ") or TRANSHIPMENT_REQUEST_DETAIL.pot3 " + "IN(" + portLists + ")) group by book_req_id ) b "
					+ " on a.book_req_id=b.book_req_id and  a.book_dtl_id=b.book_dtl_id) dtl,mlo_master, TRANSHIPMENT_REQUEST_HEADER hdr where hdr.voyage_no in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG'))) "
					+ " and mlo_code=mlo and hdr.book_req_id=dtl.book_req_id and dtl.POT1 is not null order by dtl.CREATED_DATE desc ) a ";
 
		} else {
			return "select * from (select hdr.book_req_id bookingRequestNo ,hdr.voyage_no,hdr.VESSEL_ID vesselId,dtl.book_dtl_id bookingDetailId,dtl.POL pol,dtl.POT1 pot,dtl.FPOD fpod,mlo_name mloname from ( "
					+ " select a.book_req_id,b.book_dtl_id,pol,pot1,fpod,mlo,a.CREATED_DATE from TRANSHIPMENT_REQUEST_DETAIL a  Inner join  "
					+ " (select max(book_dtl_id) book_dtl_id,book_req_id from TRANSHIPMENT_REQUEST_DETAIL where BOOKING_REQ_DTL_ID is not null  group by book_req_id ) b "
					+ " on a.book_req_id=b.book_req_id and  a.book_dtl_id=b.book_dtl_id) dtl,mlo_master, TRANSHIPMENT_REQUEST_HEADER hdr where  hdr.voyage_no in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG'))) "
					+ " and mlo_code=mlo and hdr.book_req_id=dtl.book_req_id and dtl.POT1 is not null order by dtl.CREATED_DATE desc ) a ";

		}

	}
	
	
	 
	public static final String GET_VESSEL = "SELECT vessel_code as vesselCode,vessel_code AS id,vessel_name AS text FROM vessel_master order by vessel_name asc ";

	public final static String GET_SLOT = "select mlo_CODE as id ,mlo_NAME as text ,mlo_short_name slotName from mlo_master where SLOT_TYPE='Y' order by mlo_CODE asc";

	public final static String GET_SlOT_ID = "select mlo_CODE  from mlo_master where SLOT_TYPE='Y' and mlo_NAME = ?";

	public final static String GET_MLO = "select MLO_CODE,MLO_SHORT_NAME  from mlo_master  where MLO_OR_PAYER = 'MLO' order by MLO_SHORT_NAME asc";

	public final static String GET_PORT = "select distinct from_port_id ,port_sequence from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";

	public final static String GET_SERVICE = "select sector_id as sectorId,sector_code as id,sector_name as sectorName from sector_master,voyage "
			+ "where voyage_id=?" + " and sector_id=sector_code order by sector_name";

	public static final String GET_VOYAGE = "SELECT  voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  FROM  voyage  WHERE  vessel_id=? AND voyage_id is not null  ORDER BY voyage_id ";

	public static final String GET_ALL_VOYAGE = "SELECT  voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  FROM  voyage  WHERE   voyage_id is not null  ORDER BY voyage_id ";

	public final static String GET_BOOKING_REQUEST_ROWID = "select 'B'|| to_char(TRANS_BOOK_REQ_HDR_ID_SEQ.nextval) BookingRequestId from dual";

	public final static String GET_TRANSHIPMENT_DETAIL_ROWID = "select 'BD'|| to_char(TRANS_BOOK_REQ_DTL_ID_SEQ.nextval) bookingDetailId from dual";

	public static final String getTRansReqId = "select BOOK_REQ_ID from TRANSHIPMENT_REQUEST_HEADER where VESSEL_ID= ? and VOYAGE_NO= ? and slot_ac=?  limit=1";

	public final static String INSERT_TRANSHIPMENT_BOOKING_DETAIL = "INSERT INTO TRANSHIPMENT_REQUEST_DETAIL" + "(BOOK_DTL_ID,TRANSHIPMENT_DTL_ID,"
			+ " BOOK_REQ_ID, MLO,POL,POLSEQ,POT1,POT2,POT3,POT4,FPOD,M20," + " M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, "
			+ "RI40,MH40,DH40, RH40, DI20,DI40,DI45, MI20, MI40, ODO20, ODO40,OOGI20, OOGI40, FLEXI_20,FLEXI_40," + "TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IM51_20,IM51_40,"
			+ "STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,SHIPPER,TOTAL_TRANSACTIONS,"
			+ "COMPLETED_TRANS,COMPLETED_STATUS,POT1_SEQ,TRANSHIPMENT_FLAG_COMBO,CREATED_BY, "
			+ "CREATED_DATE, MODIFIED_BY,MODIFIED_DATE,FLAG01,FLAG12,FLAG23,FLAG34,"
			+ "FLAG4F,SLOT,BOOKING_REQ_DTL_ID,SPECIAL,BILLING_TERMS, TRANSHIPMENTSELECT,ex_voyage,sub_slot,quotation_no ) VALUES(" + "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?"
			+ ",?,?,?,?,?,?,?,?,?,?,?,?," + "?,?,?,?,?,?,?,?,?,?,?,?," + "?,?,?,?,?,?,?,?,?,?,?,?,?"
			+ ",?,?,now(),null,null,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public final static String INSERT_TRANSHIPMENT_BOOKING_HDR = "INSERT INTO TRANSHIPMENT_REQUEST_HEADER (BOOK_REQ_ID, BOOK_REQ_DT, VESSEL_ID, VOYAGE_NO, SECTOR_ID,SLOT_AC,TRANSHIPMENT_TYPE,TRANSHIPMENTSELECT,BOOKING_MODE,CREATED_BY,CREATED_DATE,MODIFIED_BY,MODIFIED_DATE ) VALUES (?,?,?,?,?,?,?,?,?,?,now(),null,null)";

	public final static String GET_mloid = "select mlo_code from MLO_MASTER WHERE MLO_SHORT_NAME = ?";

	public final static String GET_SERVICECODE = "select sector_code  from sector_master where sector_name = ?";

	public final static String VESSELCAPACITY = "select TOTAL_CAPACITY from VESSEL_SERVICE_MASTER  where VESSEL_CODE= ? AND SECTOR_CODE= ?";

	public final static String EDIT_TRANSHIPMENT_BOOKING = "select get_company(bd.sub_slot) subslotname,bd.FLEXI_20,bd.FLEXI_40,bd.IM51_20,bd.IM51_40,bd.SPECIAL,bd.billing_terms as billingTerms ,bd.BOOK_DTL_ID bookingDetailId,bd.MLO,MM.MLO_SHORT_NAME,bd.pol,bd.fpod,bh.SLOT_AC,bhm.mlo_short_name slot_sht_name,sl.mlo_NAME,bd.m20,bd.m40,bd.m45,bd.d20,bd.d40,bd.d45,bd.r20,bd.r40,bd.oog20,bd.oog40,bd.ri20,bd.ri40,bd.mh40,bd.dh40,bd.rh40,bd.di20,bd.di40,bd.di45, bd.mi20,bd.mi40, bd.odo20,bd.odo40, bd.oogi20,bd.oogi40, bd.total_tues,bd.weight,bd.oog_slot_loss,bd.remarks,bd.wo_no,bd.stack,bd.imcharge,bd.invoice_to,bd.shipment,bd.POLSEQ,bd.POT1_SEQ,bd.POT2_SEQ,bd.POT3_SEQ,bd.POT4_SEQ,to_char(bh.book_req_dt,'dd/MM/yyyy') AS bkdate,bh.vessel_id,bh.voyage_no,bh.sector_id,bd.pot1,bd.pot2,bd.pot3,bd.pot4,bh.transhipmentSelect,bh.BOOK_REQ_ID,bd.transhipment_dtl_id from TRANSHIPMENT_REQUEST_DETAIL bd INNER JOIN TRANSHIPMENT_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE  LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE  LEFT OUTER JOIN MLO_MASTER bhm on bh.SLOT_AC = bhm.mlo_CODE  LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE where bd.BOOKING_REQ_DTL_ID is not null and  bh.book_req_id = ";

	public final static String EDIT_USER_LOG = "select get_company(bd.sub_slot) subslotname,bd.FLEXI_20,bd.FLEXI_40,bd.IM51_20,bd.IM51_40,bd.SPECIAL,bd.billing_terms as billingTerms,bd.BOOK_DTL_ID bookingDetailId,bd.MLO,MM.MLO_SHORT_NAME,bd.pol,bd.fpod,bh.SLOT_AC,bhm.mlo_short_name slot_sht_name,sl.mlo_NAME,bd.m20,bd.m40,bd.m45,bd.d20,bd.d40,bd.d45,bd.r20,bd.r40,bd.oog20,bd.oog40,bd.ri20,bd.ri40,bd.mh40,bd.dh40,bd.rh40,bd.di20,bd.di40,bd.di45, bd.mi20,bd.mi40, bd.odo20,bd.odo40, bd.oogi20,bd.oogi40, bd.total_tues,bd.weight,bd.oog_slot_loss,bd.remarks,bd.wo_no,bd.stack,bd.imcharge,bd.invoice_to,bd.shipment,bd.POLSEQ,bd.POT1_SEQ,bd.POT2_SEQ,bd.POT3_SEQ,bd.POT4_SEQ,to_char(bh.book_req_dt,'dd/MM/yyyy') AS bkdate,bh.vessel_id,bh.voyage_no,bh.sector_id,bd.pot1,bd.pot2,bd.pot3,bd.pot4,bh.transhipmentSelect,bh.BOOK_REQ_ID,bd.transhipment_dtl_id from TRANSHIPMENT_REQUEST_DETAIL bd INNER JOIN TRANSHIPMENT_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE  LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE  LEFT OUTER JOIN MLO_MASTER bhm on bh.SLOT_AC = bhm.mlo_CODE  LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE where bd.BOOKING_REQ_DTL_ID is not null and  bd.book_dtl_id = ";

	public final static String EDIT_TRASHIPMENT = "SELECT BOOK_DTL_ID,  BOOK_REQ_ID,  POL, POlSEQ ||'-'|| POT1 pot1,  case when POT2 is not null then  POT1_SEQ||'-'||POT2 ELSE POT2 end POT2, "
			+ "POT3,  POT4,  case when POT2 is  null and POT1_SEQ is not null then  POT1_SEQ||'-'||FPOD ELSE FPOD  end FPOD,  POLSEQ,  TRANSHIPMENT_DTL_ID,  EX_VOYAGE, "
			+ "MLO,mlo_master.mlo_short_name,  M20,  M40,  M45,  D20,  D40,  D45, "
			+ "  R20,  R40,  OOG20,  OOG40,  RI20,  RI40,  MH40,  DH40,  RH40,  DI20,  DI40,DI45, MI20,MI40, ODO20, ODO40, OOGI20, OOGI40, "
			+ "  TOTAL_TUES,  OOG_SLOT_LOSS,  REMARKS,  WO_NO,  SHIPPER,   STACK,  IMCHARGE,  INVOICE_TO, "
			+ "  SHIPMENT,   "
			+ "  STATUS,  SLOT,  FLAG,  COMPLETED_STATUS,  POT1_SEQ,  POT2_SEQ,  POT3_SEQ,  POT4_SEQ,  FLAG01,  FLAG12, "
			+ "  FLAG23,  FLAG34,  FLAG4F,  TOTAL_TRANSACTIONS,  COMPLETED_TRANS,  TRANSHIPMENT_FLAG_COMBO, "
			+ "  BOOKING_REQ_DTL_ID,   IM51_20,  SPECIAL,bd.billing_terms as billingTerms,  IM51_40,  FLEXI_20,  FLEXI_40,  TRANSHIPMENTSELECT,  WEIGHT,nvl(sub.mlo_short_name,'MARSALINER') sub_slot "
			+ "FROM TRANSHIPMENT_REQUEST_DETAIL "
			+ " Inner join mlo_master on  mlo_master.mlo_code =TRANSHIPMENT_REQUEST_DETAIL.mlo"
			+ " left join mlo_master sub on  sub.mlo_code =TRANSHIPMENT_REQUEST_DETAIL.sub_slot"
			+ " where BOOK_REQ_ID in ( select BOOK_REQ_ID from  TRANSHIPMENT_REQUEST_HEADER where voyage_no=?) and TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID is  null";

	// update
	public final static String IS_AVILABLE_BOOKING_DETAIL = "SELECT count(*) FROM TRANSHIPMENT_REQUEST_DETAIL WHERE UPPER(BOOK_REQ_ID)=";
	public final static String UPADTE_TRANSHIPMENT_REQUEST_HEADER = "UPDATE TRANSHIPMENT_REQUEST_HEADER SET  BOOK_REQ_DT = ?,VESSEL_ID = ?, VOYAGE_NO = ?, SECTOR_ID = ?,SLOT_AC = ?,TRANSHIPMENTSELECT=?  WHERE BOOK_REQ_ID = ? and TRANSHIPMENTSELECT::int<?";
	public final static String DELETE_TRANSHIPMENT_BOOKING_DTL = "delete  from TRANSHIPMENT_REQUEST_DETAIL where BOOK_REQ_ID =?";
	// delete
	public final static String GET_BKId = "select BOOK_DTL_ID from TRANSHIPMENT_REQUEST_DETAIL where BOOK_REQ_ID = ? ";
	public final static String DELETE_TRANSHIPMENT_BOOKING_DETAIL_INFO = "delete from TRANSHIPMENT_REQUEST_DETAIL where BOOK_DTL_ID = ?";

	public final static String SELETE_TRASHIPMENT_BOOKING =  "select BOOKING_REQUEST_DETAIL.BOOK_DTL_ID "
			+ " from  BOOKING_REQUEST_DETAIL "
			+ " INNER JOIN TRANSHIPMENT_REQUEST_DETAIL on BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID  "
			+ "   where TRANSHIPMENT_REQUEST_DETAIL.BOOK_DTL_ID=?  ";

	public final static String CHECK_LOADING_EXISTS = " select count(*) countdata from LOADING_SUMMARY "
			+ " INNER JOIN BOOKING_REQUEST_DETAIL on BOOKING_REQUEST_DETAIL.BOOK_DTL_ID =LOADING_SUMMARY.BOOK_DTL_ID"
			+ " INNER JOIN TRANSHIPMENT_REQUEST_DETAIL on BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID or "
			+ " BOOKING_REQUEST_DETAIL.BOOK_DTL_ID =TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID  where TRANSHIPMENT_REQUEST_DETAIL.BOOK_DTL_ID=?";

	public final static String CHECK_ASSIGN_VOYAGE = " select count(*) countdata from   BOOKING_REQUEST_DETAIL   "
			+ "			INNER JOIN TRANSHIPMENT_REQUEST_DETAIL  "
			+ " on (BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID  "
			+ " or BOOKING_REQUEST_DETAIL.book_dtl_id =TRANSHIPMENT_REQUEST_DETAIL.booking_req_dtl_id)"
			+ " where TRANSHIPMENT_REQUEST_DETAIL.BOOK_DTL_ID=? and BOOKING_REQUEST_DETAIL.APPROVED_BY is not null "
			+ " and BOOKING_REQUEST_DETAIL.APPROVED_DATE is not null";
	/*
	 * "select count(*) countdata from   BOOKING_REQUEST_DETAIL   " +
	 * "	INNER JOIN TRANSHIPMENT_REQUEST_DETAIL  " +
	 * " on BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID where TRANSHIPMENT_REQUEST_DETAIL.BOOK_DTL_ID=?"
	 * ;
	 */

	public final static String DELETE_TRASHIPMENT_BOOKING = "delete from   BOOKING_REQUEST_DETAIL where  BOOKING_REQUEST_DETAIL.BOOK_DTL_ID in(select BOOKING_REQUEST_DETAIL.BOOK_DTL_ID "
			+ " from  BOOKING_REQUEST_DETAIL "
			+ " INNER JOIN TRANSHIPMENT_REQUEST_DETAIL on BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID  "
			+ "   where TRANSHIPMENT_REQUEST_DETAIL.BOOK_DTL_ID=?) ";

	public final static String RE_UPDATE_DATA = "UPDATE TRANS_DISCHARGE_LOAD SET  BOOK_DTL_ID =NULL,CURR_VOYAGE=NULL,CURR_ROTATION=NULL,CURR_VESSEL=NULL,CURR_PORTSEQ=NULL WHERE   TRANS_DISCHARGE_LOAD.BOOK_DTL_ID in(select TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_dtl_id " 
			+" from  TRANSHIPMENT_REQUEST_DETAIL "+ 			 
			 "  where TRANSHIPMENT_REQUEST_DETAIL.BOOK_DTL_ID=?) ";

	public final static String GET_BOOK_DTL = "select coalesce(BOOKING_REQUEST_DETAIL.BOOK_DTL_ID,'') bookingdata "
			+ " from  BOOKING_REQUEST_DETAIL "
			+ " INNER JOIN TRANSHIPMENT_REQUEST_DETAIL on  "
			+ " BOOKING_REQUEST_DETAIL.BOOK_DTL_ID =TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID  where TRANSHIPMENT_REQUEST_DETAIL.BOOK_DTL_ID=?  limit 1";

	public final static String DELETE_TRASHIPMENT_BOOKING_TRANS = "delete from   BOOKING_REQUEST_DETAIL where  BOOKING_REQUEST_DETAIL.BOOK_DTL_ID =?";

	public final static String DELETE_TRANSHIPMENT_BOOKING_HEADER_INFO = "delete from TRANSHIPMENT_REQUEST_HEADER where BOOK_REQ_ID = ?";
	// public static final String GET_DIRECT_PORT =
	// "select port_code id,port_name text,port_code portCode from port_master
	// where upper(port_status)='Y' order by port_code ";
	public static final String GET_DIRECT_PORT = "select distinct from_port_id ,port_sequence from voyage_port,port_master where from_port_id = port_code";

	public static final String GET_FPOD = "select port_code,port_name  from port_master where upper(port_status)='Y' order by port_code asc";
	
	public static final String GET_FPOD_COMPANY = "select port_code,port_name  from port_master where upper(port_status)='Y'  AND port_code NOT IN('IRBND','IRBIK') order by port_code asc";

	
	
	public static String GET_FPOD(String portList) {
		if (portList != null) {
			return "select port_code,port_name  from port_master where upper(port_status)='Y' AND port_code in(" + portList
					+ ")  order by port_code asc";
		} else {
			return "select port_code,port_name  from port_master where upper(port_status)='Y' order by port_code asc";
		}

	}

	public static final String GETALLOCATIONTEUS = "select vsd.TEUS as slotallocteus,vsd.WEIGHT as slotallocweight,vsd.PERCENTAGE as slotallocpercentage,mm.MLO_NAME as slotName from SERVICE_ALLOCATION vsd left join MLO_MASTER mm on mm.MLO_CODE = vsd.MLO_CODE where vsd.MLO_CODE=? and vsd.FROM_DATE <= to_date(?,'dd/mm/yyyy') and vsd.TO_DATE >= to_date(?,'dd/mm/yyyy') and vsd.ALLOC_TYPE='V'";

	public static final String GETSERVICEID = "select SERVICE_ID from VESSEL_SERVICE_MASTER where SECTOR_CODE=? and VESSEL_CODE=?";

	public static final String GETPRIORITYLOADING = "select sc.POL as pol,sc.TEUS as priorityallocteus,sc.WEIGHT as priorityallocweight,sc.PERCENTAGE as priorityallocpercentage,mm.MLO_SHORT_NAME as customer from SERVICE_ALLOCATION sc left join MLO_MASTER mm on mm.MLO_CODE = sc.MLO_CODE where sc.SERVICE_ID=? and sc.FROM_DATE <= to_date(?,'dd/mm/yyyy') and sc.TO_DATE >= to_date(?,'dd/mm/yyyy') and sc.ALLOC_TYPE='C'";
	public static final String GETTRANSHIPMENTDETAILID = "  select 'TD'|| nextval('trans_header_id_seq')  As transhipmentDetailId;";
	public final static String GET_TRANSHIPMENT_BOOKING_DETAIL_ID = "select GET_SEQ('BD',5,'BOOK_DTL_ID','BOOKING_REQUEST_DETAIL')  As bookingDetailId from dual";

	public final static String GET_TRANS_ID_FOR_NEW_TRANS = " select GET_SEQ('BD',5,'BOOK_DTL_ID','TRANSHIPMENT_REQUEST_DETAIL')  As transhipmentDetailId from dual";

	public final static String GET_TRANSHIPMENT_DETAIL_ID = "select GET_SEQ('BD',5,'BOOK_DTL_ID','BOOKING_REQUEST_DETAIL')  As bookingDetailId from dual";

	public final static String INSERT_TRANSHIPMENT_BOOKING_DETAIL_withoutExtas = "INSERT INTO TRANSHIPMENT_REQUEST_DETAIL(BOOK_DTL_ID,TRANSHIPMENT_DTL_ID, BOOK_REQ_ID, MLO,POL,POLSEQ,POT1,POT2,POT3,POT4,FPOD,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40,MH40,DH40, RH40, DI20,DI40,DI45, MI20,MI40, ODO20, ODO40, OOGI20, OOGI40,FLEXI,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IM51,STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,SHIPPER,POT1_SEQ,TRANSHIPMENT_FLAG_COMBO,CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE,FLAG01,FLAG12,FLAG23,FLAG34,FLAG4F) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),null,null,?,?,?,?,?)";
	public final static String UPDATE_TRANSHIPMENT_BOOKING_DETAIL = "UPDATE TRANSHIPMENT_REQUEST_DETAIL set MLO=?,POL=?,"
			+ "POT1=?,POT2=?,POT3=?,POT4=?,FPOD=? ,SLOT=?,M20 =?,M40=?,M45=?, D20=?,D40=?,"
			+ " D45=?,R20=?,R40=?,OOG20 =?,OOG40=?,RI20=?,RI40=?,MH40=?,DH40=?,RH40 = ?,"
			+ "DI20=?, DI40=?, DI45=?, MI20=?,MI40=?, ODO20=?,ODO40=?, OOGI20=?,OOGI40=?,"
			+ "TOTAL_TUES = ? ,WEIGHT = ?,OOG_SLOT_LOSS=?,REMARKS = ?,WO_NO=?,STACK = ?,"
			+ "IMCHARGE=?,INVOICE_TO =?,SHIPMENT=?,SHIPPER=?,POLSEQ = ?, POT1_SEQ =?,"
			+ "FLAG01=?,FLAG12=?,FLAG23=?,FLAG34=?,FLAG4F=?,FLEXI_20=?,FLEXI_40=?,IM51_20=?,"
			+ "IM51_40=?,SPECIAL=?, BILLING_TERMS = ?,MODIFIED_BY=?,MODIFIED_DATE=now(),TRANSHIPMENTSELECT=?,"
			+ "ex_voyage=?,sub_slot=SIMCOMPANYCODE(?) where BOOK_DTL_ID = ?";

	public final static String UPDATE_TRANSHIPMENT_BOOKING_EXISTING = "UPDATE TRANSHIPMENT_REQUEST_DETAIL set POT2=?,"
			+ "POT3=?,POT4=?,FPOD=?, MODIFIED_BY=?,MODIFIED_DATE=now(),TRANSHIPMENTSELECT=?,REMARKS = ?,FLAG23=?,FLAG34=?,FLAG4F=? where BOOK_DTL_ID = ?";

	public final static String UPDATE_LOADING_SUMMARY_APPROVE = "update loading_summary set   pot2=? , pot3=? , pot4=?,fpod=?,MODIFIED_BY=?,MODIFIED_DT=now(),remarks=?  where  book_dtl_id in (select TRANSHIPMENT_REQUEST_Detail.BOOKING_REQ_DTL_ID from TRANSHIPMENT_REQUEST_Detail where   BOOK_DTL_ID =? limit 1 ) and APPROVED_BY IS NOT NULL ";

	public final static String UPDATE_BILL_OF_LOADING = "update  BILL_OF_LADING_HDR set fpod=? where loading_no in ( "
			+ " select  loading_summary.loading_id from TRANSHIPMENT_REQUEST_Detail,loading_summary where TRANSHIPMENT_REQUEST_Detail.BOOKING_REQ_DTL_ID =loading_summary.book_dtl_id and  TRANSHIPMENT_REQUEST_Detail.BOOK_DTL_ID =?)  ";

	public final static String FIRST_LEG_BOOKING = "update booking_request_detail set fpod=? ,remarks=? where book_dtl_id in (select TRANSHIPMENT_REQUEST_Detail.BOOKING_REQ_DTL_ID from TRANSHIPMENT_REQUEST_Detail where   BOOK_DTL_ID =? limit 1 )  ";

	public final static String UPDATE_LOADING_SUMMARY = "update loading_summary set   pot2=? , pot3=? , pot4=?,fpod=?,MODIFIED_BY=?,MODIFIED_DT=now(),remarks=?  where  book_dtl_id in (select TRANSHIPMENT_REQUEST_Detail.BOOKING_REQ_DTL_ID from TRANSHIPMENT_REQUEST_Detail where   BOOK_DTL_ID =? limit 1 ) and APPROVED_BY IS NULL ";

	public final static String UPDATE_BOOKING_DETAIL = "UPDATE BOOKING_REQUEST_DETAIL set fpod=?,M20 =?,M40=?,M45=?, D20=?,D40=?, D45=?,"
			+ "R20=?,R40=?,OOG20 =?,OOG40=?,RI20=?,RI40=?,MH40=?,DH40=?,RH40 = ?,DI20=?, DI40=?, DI45=?, MI20=?,MI40=?, ODO20=?,ODO40=?, OOGI20=?,OOGI40=?,TOTAL_TUES = ? "
			+ ",WEIGHT = ?,OOG_SLOT_LOSS=?,WO_NO=?,IMCHARGE=?,INVOICE_TO =?,SHIPMENT=?,SHIPPER=?,FLEXI_20=?,FLEXI_40=?,IM51_20=?,"
			+ "IM51_40=?,SPECIAL=?,BILLING_TERMS = ? ,MODIFIED_BY=?,MODIFIED_DATE=now(),status='P',stack=?,subslot=SIMCOMPANYCODE(?)  where  BOOKING_REQUEST_DETAIL.BOOK_DTL_ID "
			+ "in(select BOOKING_REQUEST_DETAIL.BOOK_DTL_ID " + " from  BOOKING_REQUEST_DETAIL " + " INNER JOIN TRANSHIPMENT_REQUEST_DETAIL on  "
			+ " BOOKING_REQUEST_DETAIL.BOOK_DTL_ID =TRANSHIPMENT_REQUEST_DETAIL.BOOKING_REQ_DTL_ID  where TRANSHIPMENT_REQUEST_DETAIL.BOOK_DTL_ID=?)";

	public final static String CHECKING_POL = "select fpod,port_iso_code,Flag23, Flag34, Flag4F,TranShipmentselect from TRANSHIPMENT_REQUEST_DETAIL Inner join port_master on port_code=fpod where TRANSHIPMENT_REQUEST_DETAIL.BOOK_DTL_ID=?";

	public final static String PORT_ISO_CODE = "select port_iso_code from port_master where port_code=?";

	public final static String UPDATE_SECOND_BOOKING_DETAIL = "UPDATE BOOKING_REQUEST_DETAIL set mlo=?, POL=?,POD=?,FPOD=? ,POLSEQ=?,PODSEQ=?,EX_VOYAGE=?, M20 =?,M40=?,M45=?, D20=?,D40=?, D45=?,R20=?,R40=?,OOG20 =?,OOG40=?,RI20=?,RI40=?,MH40=?,DH40=?,RH40 = ?,DI20=?, DI40=?, DI45=?, MI20=?,MI40=?, ODO20=?,ODO40=?, OOGI20=?,OOGI40=?, TOTAL_TUES = ? ,WEIGHT = ?,OOG_SLOT_LOSS=?,WO_NO=?,IMCHARGE=?,INVOICE_TO =?,SHIPMENT=?,SHIPPER=?,FLEXI_20=?,FLEXI_40=?,IM51_20=?,IM51_40=?,REMARKS=?,SPECIAL=?,BILLING_TERMS = ? ,MODIFIED_BY=?,MODIFIED_DATE=now(),status='P'  where  BOOKING_REQUEST_DETAIL.BOOK_DTL_ID in(select BOOKING_REQUEST_DETAIL.BOOK_DTL_ID "
			+ " from  BOOKING_REQUEST_DETAIL "
			+ " INNER JOIN TRANSHIPMENT_REQUEST_DETAIL on  "
			+ " BOOKING_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID =TRANSHIPMENT_REQUEST_DETAIL.TRANSHIPMENT_DTL_ID  where TRANSHIPMENT_REQUEST_DETAIL.BOOK_DTL_ID=?)";

	public final static String INSERT_EXVOYAGE = "select count(*) countexvoyage from voyage  where voyage_id=?";
	
	public final static String CHECK_INVOICE_EXISTS ="select count(*)  from loading_summary ,bill_of_lading_hdr,singleinvoice_bl_dtl,transhipment_request_detail "+
	" where loading_summary.loading_id=bill_of_lading_hdr.loading_no and singleinvoice_bl_dtl.bl_no=bill_of_lading_hdr.bl_no"+
	" and loading_summary.book_dtl_id=transhipment_request_detail.booking_req_dtl_id  and transhipment_request_detail.book_dtl_id=?";
}
