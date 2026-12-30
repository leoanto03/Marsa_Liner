package com.feedertech.salesmktg.provBkgRequest;


public class ProvBookingRequestQueryUtil {
	
	public static String GETBOOKINGREQUESTLIST(String portLists) {
		if (portLists != null) {
			return " select  * from ( select hdr.prov_book_req_id provBookingRequestNo ,hdr.voyage_no, hdr.VESSEL_ID vesselId, "
					+ "dtl.prov_book_dtl_id provBookingDetailId,is_delete urIsDelete,is_modify urIsEdit,is_view urIsView,is_print usIsPrint, "
					+ "dtl.POL pol,dtl.POD pod,mlo_name mloname, to_char(dtl.PROV_BOOK_REQ_DT,'dd/MM/yyyy') AS provBookReqDt, "
					+ "hdr.book_req_id bookingRequestNo ,case when book_req_id is not null then 'false' else 'true' end as approved    from "
					+ "PROV_BOOKING_REQUEST_DETAIL dtl,mlo_master, PROV_BOOKING_REQUEST_HEADER hdr,sector_master s, "
					+ "VIEW_USER_RIGHTS_FOR_LIST ur where mlo_code=mlo " + "and hdr.prov_book_req_id=dtl.prov_book_req_id "
					+ "and dtl.POD is not null " + "AND s.sector_code = hdr.sector_id " + "and ur.company_code = s.sec_company_code "
					+ "and form_code = ? and user_id = ?" + "AND (" + "dtl.pol " + "IN(" + portLists + ")) and hdr.draft_status is null"
					+ " and dtl.POL not in (select POL from BOOKING_REQUEST_DETAIL where book_req_id  =hdr.book_req_id) "
					+ " ORDER BY hdr.CREATED_DATE DESC ) TEMP ";
		} else {
			return "select  * from ( select hdr.prov_book_req_id bookingRequestNo ,hdr.voyage_no, hdr.VESSEL_ID vesselId, dtl.prov_book_dtl_id bookingDetailId,is_delete urIsDelete,is_modify urIsEdit,is_view urIsView,is_print usIsPrint,"
					+ "dtl.POL pol,dtl.POD pod,mlo_name mloname, to_char(dtl.prov_BOOK_REQ_DT,'dd/MM/yyyy') AS bookReqDt,case when book_req_id is not null then 'false' else 'true' end as approved  from"
					+ " PROV_BOOKING_REQUEST_DETAIL dtl,mlo_master, PROV_BOOKING_REQUEST_HEADER hdr,sector_master s,VIEW_USER_RIGHTS_FOR_LIST ur where mlo_code=mlo"
					+ " and hdr.PROV_BOOK_REQ_ID=dtl.prov_book_req_id"
					+ " and dtl.POD is not null"
					+ " AND s.sector_code = hdr.sector_id"
					+ " and ur.company_code = s.sec_company_code"
					+ " and form_code = ? and user_id = ? and hdr.draft_status is null"
					+ " and dtl.POL not in (select POL from BOOKING_REQUEST_DETAIL where book_req_id  =hdr.book_req_id) "
					+ " ORDER BY hdr.CREATED_DATE DESC ) TEMP ";
		}

	}

	public final static String GET_SLOT = "select mlo_CODE ,mlo_NAME,MLO_SHORT_NAME from mlo_master where SLOT_TYPE='Y' order by mlo_NAME asc";

	public final static String GET_VESSEL = "select distinct a.vessel_id as id ,a.vessel_id||'-'||v.vessel_name as text from voyage_POL_POD_SEQ a, vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where a.vessel_id = v.vessel_code and vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ? order by a.vessel_id";
	
	public final static String GET_VOYAGE_SERVICE = "select voyage_id AS id, voyage_id AS text,vessel_id AS vesselId,sector_name AS sectorName,sector_id AS sectorId from voyage "
			+ " inner join sector_master sm on sm.SECTOR_CODE = voyage.SECTOR_ID where vessel_id = ? "
			+ " and voyage.VOYAGE_ID not in "
			+ " (select ACTUAL_VOYAGE_TIME.VOYAGE_NO  from ACTUAL_VOYAGE_TIME where status !='Close') order by voyage_id ";
	
	public final static String VESSELCAPACITY = "select TOTAL_CAPACITY, TOTAL_WEIGHT from VESSEL_SERVICE_MASTER  where VESSEL_CODE= ? AND SECTOR_CODE= ?";
	
	public final static String WEIGHT = "select TOTAL_WEIGHT from VESSEL_SERVICE_MASTER  where VESSEL_CODE= ? AND SECTOR_CODE= ?";

	public final static String GET_MLO = "select MLO_CODE,MLO_SHORT_NAME  from mlo_master  where MLO_OR_PAYER = 'MLO'   order by MLO_SHORT_NAME asc";

	public static String GET_POL(String portLists) {
		if (portLists != null) {
			return "  select distinct from_port_id ,port_sequence,"
					+ " IS_POL_BOOKING_EXISTS(from_port_id,port_sequence,voyage_id) as isBooking " 
					+ " from voyage_port,port_master "
					+ " where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
					+ " and voyage_id = ? AND from_port_id in(" + portLists + ") order by port_sequence";
		} else {
			return " select distinct from_port_id ,port_sequence,"
					+ " IS_POL_BOOKING_EXISTS(from_port_id,port_sequence,voyage_id) as isBooking " 
					+ " from voyage_port,port_master "
					+ " where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
					+ " and voyage_id = ? order by port_sequence";
		}

	}
	
	public final static String GET_POD = "select from_port_id, port_sequence from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";

	public final static String INSERT_PROV_BOOKING_REQUEST_HEADER = "INSERT INTO PROV_BOOKING_REQUEST_HEADER (PROV_BOOK_REQ_ID,VESSEL_ID, VOYAGE_NO, SECTOR_ID,TRANSHIPMENT_TYPE,BOOKING_MODE,CREATED_BY,TOTALMOVES,CREATED_DATE,MODIFIED_BY,MODIFIED_DATE) VALUES (?,?,?,?,?,?,?,?,NOW(),null,null)";
	
	public final static String INSERT_PROV_BOOKING_REQUEST_DETAIL = "INSERT INTO PROV_BOOKING_REQUEST_DETAIL(PROV_BOOK_DTL_ID,PROV_BOOK_REQ_ID,"
			+ " MLO,POL,POD,FPOD,SLOT,SUBSLOT,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, "
			+ "RI20, RI40,MH40,DH40, RH40, DI20,DI40, MI20, MI40,FLEXI_20,FLEXI_40,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,I"
			+ "M51_20 ,IM51_40,STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,FLAG,SHIPPER,CREATED_BY, CREATED_DATE, "
			+ "MODIFIED_BY,MODIFIED_DATE,POLSEQ,PODSEQ,PROV_BOOK_REQ_DT,SPECIAL,di45,odo20,odo40,oogi20,oogi40,billing_terms) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?"
			+ ",?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,NOW(),null,null,?,?,?,?,?,?,?,?,?,?)";
	
	public final static String GET_QUOTATION = "SELECT DISTINCT Q1.QUOTATION_NO ,Q2.M20,Q2.M40,Q2.M45,Q2.D20,Q2.D40,Q2.D45 FROM QUOTATION Q,QUOTATION_PORT_PAIR Q1,QUOTATION_CONTAINER_CHARGES Q2  WHERE Q.QUOTATION_NO = Q1.QUOTATION_NO AND Q1.QUOTATION_NO = Q2.QUOTATION_NO  AND NOW()::date < Q1.VALID_TILL::date AND Q.MLO_ID= ? AND Q1.POL= ? AND Q1.POD= ?";

	public final static String GET_invoiceCode = "select get_payer_code(payer_short_name) as invoiceTo, payer_short_name from payer_master where payer_short_name = ?";
	
	public final static String GET_invoiceShort = "select get_payer_shortname(PAYER_CODE) as invoiceToShort,PAYER_CODE from payer_master where PAYER_CODE = ?";
	
	public final static String GET_SlOT_CODE = "select mlo_CODE  from mlo_master where SLOT_TYPE='Y' and MLO_SHORT_NAME = ?";

	public final static String GET_SLOT_SHORT = "select MLO_SHORT_NAME  from mlo_master where SLOT_TYPE='Y' and  mlo_CODE = ?";

	public final static String GET_PROV_BOOKING_REQUEST_ROWHDRID = "select 'B' || nextval('prov_book_REQ_id_Seq') AS provBookingRequestId";
	
	public final static String GET_PROV_BOOKING_DETAIL_ROWID = "select 'BD' || nextval('prov_book_dtl_id_Seq') AS provBookingDetailId";

	public final static String GET_mloid = "select mlo_code from MLO_MASTER WHERE MLO_SHORT_NAME = ";

	public final static String DELETE_PROV_BOOKING_REQUEST_DETAIL_INFO = "delete from PROV_BOOKING_REQUEST_DETAIL where PROV_BOOK_DTL_ID = ?";

	public final static String DELETE_PROV_BOOKING_REQUEST_HEADER_INFO = "delete from PROV_BOOKING_REQUEST_HEADER where PROV_BOOK_REQ_ID = ?";


	public static final String DELETE_PROV_BOOKING_REQUEST_DETAIL_FOR_VOYAGE = "delete from prov_booking_request_detail where "
			+ "prov_book_req_id =(select prov_book_req_id from prov_booking_request_header where voyage_no=?)";
	
	public static final String DELETE_PROV_BOOKING_REQUEST_HEADER_FOR_VOYAGE = "delete from " + "prov_booking_request_header where voyage_no=?";
	
	public final static String EDIT_BOOKING_REQUEST_POL_SEQ(String portLists) {
		return "select  bd.PROV_BOOK_REQ_ID,bh.vessel_id,bh.voyage_no, " + "bd.MLO,bd.PROV_book_dtl_id provBookingDetailId, "
				+ "MM.MLO_SHORT_NAME, " + "bd.POL, " + "bd.POD,bd.FPOD, bd.SUBSLOT,get_company(bd.SUBSLOT) as subslotName,bd.slot,get_company(bd.slot) as slotName,bd.STACK, sl.mlo_NAME, "
				+ "COALESCE(bd.m20,0) as m20,COALESCE(bd.m40,0) as m40,COALESCE(bd.m45,0) as m45,COALESCE(bd.d20,0) as d20, "
				+ "COALESCE(bd.d40,0) as d40,COALESCE(bd.d45,0) as d45,COALESCE(bd.r20,0) as r20,COALESCE(bd.r40,0) as r40, "
				+ "COALESCE(bd.oog20,0) as oog20,COALESCE(bd.oog40,0) as oog40,COALESCE(bd.ri20,0) as ri20,COALESCE(bd.ri40,0) as ri40, "
				+ "COALESCE(bd.mh40,0) as mh40,COALESCE(bd.dh40,0) as dh40,COALESCE(bd.rh40,0) as rh40,COALESCE(bd.di20,0) as di20, "
				+ "COALESCE(bd.di40,0) as di40,COALESCE(bd.mi20,0) as mi20,COALESCE(bd.mi40,0) as mi40, "
				+ "COALESCE(bd.flexi_20,0) as flexi_20,COALESCE(bd.flexi_40,0) as flexi_40,COALESCE(bd.total_tues,0) as total_tues, "
				+ "COALESCE(bd.weight,0) as weight,COALESCE(bd.oog_slot_loss,0) as oog_slot_loss, "
				+ "bd.remarks,COALESCE(approved_by,'') as approved_by,bd.wo_no as wo_no,COALESCE(bd.IM51_20,0) "
				+ "as IM51_20,COALESCE(bd.IM51_40,0) as IM51_40, " + "bd.stack,bd.imcharge,bd.invoice_to,bd.shipment,bd.polseq, " + "bd.podseq, "
				+ "to_char(bd.prov_book_req_dt,'dd/MM/yyyy') AS bkdate,get_payer_shortname(bd.invoice_to) as invoiceToShort, "
				+ " bh.vessel_id,bh.voyage_no,bh.sector_id,COALESCE(bh.TOTALMOVES, 0) as totalMoves,bh.BOOK_REQ_ID,special ,"
				+ " COALESCE(bd.odo20,0) as odo20,COALESCE(bd.odo40,0) as odo40, COALESCE(bd.di45,0) as di45,"
				+ " COALESCE(bd.oogi20,0) as oogi20,COALESCE(bd.oogi40,0) as oogi40, "
				+ " billing_terms as billingTerms "
				+ " from PROV_BOOKING_REQUEST_DETAIL bd "
				+ "INNER JOIN PROV_BOOKING_REQUEST_HEADER bh on bh.PROV_BOOK_REQ_ID = bd.PROV_BOOK_REQ_ID "
				+ "LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE " + "LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
				+ "LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE  where bd.POLSEQ ||'-'||bd.POL IN (" + portLists + ") AND bh.prov_book_req_id = ? "
				+ " and bd.POL not in (select pol from booking_request_detail where book_req_id = bh.BOOK_REQ_ID)"
				+ " order by bd.polseq,bd.podseq,MM.MLO_SHORT_NAME ";
	
}
	public static final String getPortsUtilized = "SELECT pol, pod, MLO_SHORT_NAME, SUM(  M20 + D20 + R20+ OOG20 + RI20+FLEXI_20+IM51_20) T20, "
			+ "SUM(M40 + M45 + D40 + D45 + R40 + OOG40 + RI40+FLEXI_40+IM51_40) T40,  SUM(TOTAL_TUES) TOTAL_TUES, SUM(WEIGHT) WEIGHT "
			+ "from PROV_BOOKING_REQUEST_DETAIL D, PROV_BOOKING_REQUEST_HEADER H, MLO_MASTER M "
			+ "where D.prov_book_req_id = H.prov_book_req_id and D.SLOT = M.MLO_CODE and  ";
	
	public final static String UPADTE_PROV_BOOKING_REQUEST_HEADER = "UPDATE PROV_BOOKING_REQUEST_HEADER SET  VESSEL_ID = ?, VOYAGE_NO = ?, SECTOR_ID = ? WHERE PROV_BOOK_REQ_ID = ?";
	
	public static final String UPDATE_PROV_BOOKING_REQUEST_DETAIL = "UPDATE PROV_BOOKING_REQUEST_DETAIL set MLO=?,POL=?,POD=?,SLOT=?, SUBSLOT= ? , FPOD = ? ,M20 =?,M40=?,M45=?, D20=?,D40=?, D45=?,R20=?,R40=?,OOG20 =?,OOG40=?,RI20=?,RI40=?,MH40=?,DH40=?,RH40 = ?,DI20=?, DI40=?,MI20=?,MI40=?,FLEXI_20 =?,FLEXI_40 =?,TOTAL_TUES = ? ,WEIGHT = ?,OOG_SLOT_LOSS=?,REMARKS = ?,WO_NO=?,IM51_20=?,IM51_40 = ?,STACK = ?,IMCHARGE=?,INVOICE_TO =?,SHIPMENT=?,SHIPPER=?,POLSEQ = ?, PODSEQ=? , PROV_BOOK_REQ_DT =?,SPECIAL=?,MODIFIED_BY = ?,MODIFIED_DATE=NOW(), "
			+ " DI45=?, ODO20=?,ODO40=?,OOGI20=?,OOGI40=? , BILLING_TERMS = ? " 		
			+ "  where PROV_BOOK_DTL_ID = ?";

	public static final String GETVESSELCAPACITY = "select min(avaialable) avaialable from table(fn_Vessel_Utilization( ? )) where SEQ between ? and ?";
	
	public final static String GET_STACK = "select code ,description from STACK_TBL where stack_active in ('Y') order by code asc";

	public final static String PAYER_CODE = "select ms.MLO_CODE,dtl.payer_id,ms.MLO_SHORT_NAME from MLO_MASTER_DTL dtl inner join mlo_master ms on ms.MLO_CODE=dtl.MLO_CODE where dtl.MLO_CODE = ?";

	public static final String GET_TOTAL_MOVES = "SELECT sum(m20+m40+M45+d20+d40+D45+r20+r40+oog20+oog40) as totalMoves, b.VOYAGE_NO FROM PROV_BOOKING_REQUEST_DETAIL a INNER JOIN PROV_BOOKING_REQUEST_HEADER b ON b.PROV_BOOK_REQ_ID=a.PROV_BOOK_REQ_ID where  pol in (:portIds) and b.VOYAGE_NO = :voyageNo GROUP BY VOYAGE_NO";

	public static final String checkAvailVoyage = "select count(*) from PROV_BOOKING_REQUEST_HEADER where VESSEL_ID= ? and VOYAGE_NO= ? and DRAFT_STATUS is null";
	
	public static final String getReqId = "select PROV_BOOK_REQ_ID from PROV_BOOKING_REQUEST_HEADER where VESSEL_ID= ? and VOYAGE_NO= ? and DRAFT_STATUS is null";
	
	public static final String checkAvailDraftVoyage = "select count(*) from PROV_BOOKING_REQUEST_HEADER where VESSEL_ID= ? and VOYAGE_NO= ? and  substr(prov_book_req_id,1,1) <> 'B'";
	
	public static final String getReqDraftId = "select PROV_BOOK_REQ_ID from PROV_BOOKING_REQUEST_HEADER where VESSEL_ID= ? and VOYAGE_NO= ? and substr(prov_book_req_id,1,1) <> 'B'";


	public final static String GET_POL = "select distinct from_port_id ,port_sequence from voyage_port,port_master "
			+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') " + "and voyage_id = ? order by port_sequence";
	
	public static final String LOADING_COUNT = "select count(*) " + "from " + "prov_booking_request_detail " + "where "
			+ "prov_book_req_id in(select prov_book_req_id from prov_booking_request_header where voyage_no=?) " + "and approved_by is not null ";

	public static final String SUB_LEG_COUNT = "select count(*) from booking_request_detail where transhipment_dtl_id in (select transhipment_dtl_id from transhipment_request_detail "
			+ "where booking_req_dtl_id in (select book_dtl_id from  booking_request_detail where book_req_id "
			+ "in(select book_req_id from booking_request_header where voyage_no=?)))";

	public final static String BOOKING_HEADER = "select PROV_BOOK_REQ_ID from PROV_BOOKING_REQUEST_HEADER where VESSEL_ID=? and VOYAGE_NO=?";
	
	
	public static final String CHK_VSL_VOY_SER = "select count(*) from voyage v where voyage_id=? and vessel_id=? and sector_id=? ";

	public static final String GET_BOOKING_COUNT = "select count(*) from PROV_BOOKING_REQUEST_DETAIL where PROV_BOOK_REQ_ID = ? ";
	
	public static final String GET_BOOKING_HDR_ID = "select PROV_BOOK_REQ_ID from PROV_BOOKING_REQUEST_DETAIL where PROV_BOOK_DTL_ID = ? ";

	public static final String updateBookingReqId = "update prov_booking_request_header set book_req_id=? where prov_book_req_id=?";

	
	public static final String CHECK_PROV_BOOK_REQ_EXSISTS = "select count(*) as count,PROV_BOOK_REQ_ID from PROV_BOOKING_REQUEST_HEADER where VESSEL_ID= ? and VOYAGE_NO= ? AND draft_status IS NULL group by PROV_BOOK_REQ_ID";
	
	public static String EDIT_PROV_BOOKING_REQUEST_POL(String pol, String pod,String bookReqId) {
		String wherCondition="bd.POLSEQ ||'-'||bd.POL IN (  "+pol+"  )";
		if(!pod.equals("")){
		
			wherCondition += " AND bd.PODSEQ ||'-'||bd.POD IN (  "+pod+"  )";
		}
		
		return "select  bd.PROV_BOOK_REQ_ID,bh.vessel_id,bh.voyage_no, "
				+ "		 bd.MLO,bd.prov_book_dtl_id bookingDetailId, "
				+ "		 MM.MLO_SHORT_NAME, "
				+ "		 bd.POL, "
				+ "		 bd.POD,bd.FPOD, "
				+ "		 bd.SUBSLOT, "
				+ "		get_company(bd.SUBSLOT) as subslotName, "
				+ "		 bd.slot, "
				+ "		get_company(bd.slot) as slotName, "
				+ "		 bd.STACK, "
				+ "		 sl.mlo_NAME, "
				+ "		 EX_VOYAGE, "
				+ "		 COALESCE(bd.m20,0) as m20,COALESCE(bd.m40,0) as m40,COALESCE(bd.m45,0) as m45,COALESCE(bd.d20,0) as d20, "
				+ "		 COALESCE(bd.d40,0) as d40,COALESCE(bd.d45,0) as d45,COALESCE(bd.r20,0) as r20,COALESCE(bd.r40,0) as r40, "
				+ "		 COALESCE(bd.oog20,0) as oog20,COALESCE(bd.oog40,0) as oog40,COALESCE(bd.ri20,0) as ri20,COALESCE(bd.ri40,0) as ri40, "
				+ "		 COALESCE(bd.mh40,0) as mh40,COALESCE(bd.dh40,0) as dh40,COALESCE(bd.rh40,0) as rh40,COALESCE(bd.di20,0) as di20, "
				+ "		 COALESCE(bd.di40,0) as di40,COALESCE(bd.mi20,0) as mi20,COALESCE(bd.mi40,0) as mi40, "
				+ "		 COALESCE(bd.flexi_20,0) as flexi_20,COALESCE(bd.flexi_40,0) as flexi_40,COALESCE(bd.total_tues,0) as total_tues, "
				+ "		 COALESCE(bd.weight,0) as weight,COALESCE(bd.oog_slot_loss,0) as oog_slot_loss, "
				+ "		 bd.remarks,COALESCE(approved_by,'') as approved_by,bd.wo_no as wo_no,COALESCE(bd.IM51_20,0) as IM51_20,COALESCE(bd.IM51_40,0) as IM51_40, "
				+ "		 bd.stack,bd.imcharge,bd.invoice_to,bd.shipment,bd.polseq,get_payer_shortname(bd.invoice_to) as invoiceToShort, "
				+ "		 bd.podseq,bd.prov_book_dtl_id as bookingDetailId, "
				+ "		 to_char(bd.prov_book_req_dt,'dd/MM/yyyy') AS bkdate,bd.flag, "
				+ "		 bh.vessel_id,bh.voyage_no,bh.sector_id,COALESCE(bh.TOTALMOVES, 0) as totalMoves,bh.prov_BOOK_REQ_ID,bd.special,vm.VESSEL_NAME from PROV_BOOKING_REQUEST_DETAIL bd "
				+ "		 INNER JOIN PROV_BOOKING_REQUEST_HEADER bh on bh.prov_BOOK_REQ_ID = bd.PROV_BOOK_REQ_ID "
				+ "		 INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID   LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
				+ "		 LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
				+ "		 LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE  where "+wherCondition+" AND bd.draft_status IS NULL AND bh.prov_book_req_id =  "
				+ "		 '"+bookReqId+"' order by bd.polseq,bd.podseq,MM.MLO_SHORT_NAME ";
	}
	
	public static String EDIT_PROV_BOOKING_REQUEST_POL(String bookReqId) {
		return "select  bd.PROV_BOOK_REQ_ID,bh.vessel_id,bh.voyage_no, "
				+ "		 bd.MLO,bd.prov_book_dtl_id bookingDetailId, "
				+ "		 MM.MLO_SHORT_NAME, "
				+ "		 bd.POL, "
				+ "		 bd.POD,bd.FPOD, "
				+ "		 bd.SUBSLOT, "
				+ "		get_company(bd.SUBSLOT) as subslotName, "
				+ "		 bd.slot, "
				+ "		get_company(bd.slot) as slotName, "
				+ "		 bd.STACK, "
				+ "		 sl.mlo_NAME, "
				+ "		 EX_VOYAGE, "
				+ "		 COALESCE(bd.m20,0) as m20,COALESCE(bd.m40,0) as m40,COALESCE(bd.m45,0) as m45,COALESCE(bd.d20,0) as d20, "
				+ "		 COALESCE(bd.d40,0) as d40,COALESCE(bd.d45,0) as d45,COALESCE(bd.r20,0) as r20,COALESCE(bd.r40,0) as r40, "
				+ "		 COALESCE(bd.oog20,0) as oog20,COALESCE(bd.oog40,0) as oog40,COALESCE(bd.ri20,0) as ri20,COALESCE(bd.ri40,0) as ri40, "
				+ "		 COALESCE(bd.mh40,0) as mh40,COALESCE(bd.dh40,0) as dh40,COALESCE(bd.rh40,0) as rh40,COALESCE(bd.di20,0) as di20, "
				+ "		 COALESCE(bd.di40,0) as di40,COALESCE(bd.mi20,0) as mi20,COALESCE(bd.mi40,0) as mi40, "
				+ " COALESCE(bd.di45,0) as di45 ,  " 
					+ " COALESCE(bd.odo20,0) as odo20,COALESCE(bd.odo40,0) as odo40, "
					+ " COALESCE(bd.oogi20,0) as oogi20,COALESCE(bd.oogi40,0) as oogi40, "
					+ "  billing_terms as billingTerms , "
				+ "		 COALESCE(bd.flexi_20,0) as flexi_20,COALESCE(bd.flexi_40,0) as flexi_40,COALESCE(bd.total_tues,0) as total_tues, "
				+ "		 COALESCE(bd.weight,0) as weight,COALESCE(bd.oog_slot_loss,0) as oog_slot_loss, "
				+ "		 bd.remarks,COALESCE(approved_by,'') as approved_by,bd.wo_no as wo_no,COALESCE(bd.IM51_20,0) as IM51_20,COALESCE(bd.IM51_40,0) as IM51_40, "
				+ "		 bd.stack,bd.imcharge,bd.invoice_to,bd.shipment,bd.polseq,get_payer_shortname(bd.invoice_to) as invoiceToShort, "
				+ "		 bd.podseq,bd.prov_book_dtl_id as bookingDetailId, "
				+ "		 to_char(bd.prov_book_req_dt,'dd/MM/yyyy') AS bkdate,bd.flag, "
				+ "		 bh.vessel_id,bh.voyage_no,bh.sector_id,COALESCE(bh.TOTALMOVES, 0) as totalMoves,bh.prov_BOOK_REQ_ID,bd.special,vm.VESSEL_NAME from PROV_BOOKING_REQUEST_DETAIL bd "
				+ "		 INNER JOIN PROV_BOOKING_REQUEST_HEADER bh on bh.prov_BOOK_REQ_ID = bd.PROV_BOOK_REQ_ID "
				+ "		 INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID   LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
				+ "		 LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
				+ "		 LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE  where  bh.prov_book_req_id =  "
				+ "		 '"+bookReqId+"' order by bd.polseq,bd.podseq,MM.MLO_SHORT_NAME ";
	}

	public static String SUPDATE_DRAFT_BOOK_REQUEST="UPDATE PROV_BOOKING_REQUEST_DETAIL SET DRAFT_STATUS ='NON DRAFT' WHERE PROV_BOOK_DTL_ID = ? ";

	public static final String GET_VEESEL_VOYAGE_DRAFT = "select VESSEL_ID,VESSEL_ID ||'-'||SIMVESSELNAME(VESSEL_ID) as vessel,VOYAGE_NO  as voyage,SECTOR_ID,to_char(sysdate ,'dd/MM/yyyy') as reqDt from PROV_BOOKING_REQUEST_HEADER  where PROV_BOOK_REQ_ID = "
			+ "  ?  ";

	public final static String GET_BOOKING_REQUEST_ROWID_DRAFT = " select 'D' || nextval('prov_book_REQ_id_Seq') AS provBookingRequestId";
	
	public final static String GET_BOOKING_DETAIL_ROWID_DRAFT = "select 'DB' || nextval('prov_book_dtl_id_Seq') AS provBookingDetailId";
	
	public final static String INSERT_BOOKING_REQUEST_HEADER_DRAFT = "INSERT INTO PROV_BOOKING_REQUEST_HEADER (PROV_BOOK_REQ_ID,VESSEL_ID, VOYAGE_NO, SECTOR_ID,TRANSHIPMENT_TYPE,BOOKING_MODE,CREATED_BY,TOTALMOVES,CREATED_DATE,MODIFIED_BY,MODIFIED_DATE,draft_status) VALUES (?,?,?,?,?,?,?,?,NOW(),null,null,?)";
	
	public final static String INSERT_BOOKING_REQUEST_DETAIL_DRAFT = "INSERT INTO PROV_BOOKING_REQUEST_DETAIL(PROV_BOOK_DTL_ID,PROV_BOOK_REQ_ID, MLO,POL,POD,FPOD,SLOT,SUBSLOT,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40, " +
			"MH40,DH40, RH40, DI20,DI40,DI45, MI20, MI40,ODO20, ODO40,OOGI20, OOGI40, FLEXI_20,FLEXI_40,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,REMARKS, " +
			"WO_NO,IM51_20 ,IM51_40,STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,FLAG,SHIPPER,CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE,POLSEQ,PODSEQ, " +
			"PROV_BOOK_REQ_DT,SPECIAL,BILLING_TERMS , draft_status) " +
			" VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,NOW(),null,null,?,?,?,?,?,?)";
	
	public static String EDIT_BOOKING_REQUEST_POL_DRAFT(String pol, String bookReqId,String voyage,String userid) {
		return   "select bd.PROV_BOOK_REQ_ID as book_req_id, "
				+ "to_char(bd.prov_book_req_dt,'dd/MM/yyyy') AS bkdate, "
				+ "bh.vessel_id,vm.VESSEL_NAME,bh.voyage_no, bh.sector_id,COALESCE(bh.TOTALMOVES, 0) as totalMoves, "
				+ "			bd.mlo, MM.MLO_SHORT_NAME, "
				+ "         bd.POL, bd.polseq, "
				+ "         bd.POD,bd.podseq, "
				+ "         bd.slot,bd.FPOD,bd.SUBSLOT, "
				+ "		get_company(bd.SUBSLOT) as subslotName, "
				+ "		get_company(bd.slot) as slotName, "
				+ "         COALESCE(bd.m20,0) as m20,COALESCE(bd.m40,0) as m40,COALESCE(bd.m45,0) as m45,COALESCE(bd.d20,0) as d20, "
				+ "				 COALESCE(bd.d40,0) as d40,COALESCE(bd.d45,0) as d45,COALESCE(bd.r20,0) as r20,COALESCE(bd.r40,0) as r40, "
				+ "				 COALESCE(bd.oog20,0) as oog20,COALESCE(bd.oog40,0) as oog40,COALESCE(bd.ri20,0) as ri20,COALESCE(bd.ri40,0) as ri40, "
				+ "				 COALESCE(bd.mh40,0) as mh40,COALESCE(bd.dh40,0) as dh40,COALESCE(bd.rh40,0) as rh40,COALESCE(bd.di20,0) as di20, "
				+ "				 COALESCE(bd.di40,0) as di40,COALESCE(bd.mi20,0) as mi20,COALESCE(bd.mi40,0) as mi40, "
				+ "         bd.flag, "
				+ " COALESCE(bd.odo20,0) as odo20,COALESCE(bd.odo40,0) as odo40, COALESCE(bd.di45,0) as di45,"
				+ " COALESCE(bd.oogi20,0) as oogi20,COALESCE(bd.oogi40,0) as oogi40, "
				+ " billing_terms as billingTerms, "
				+ "         COALESCE(bd.flexi_20,0) as flexi_20,COALESCE(bd.flexi_40,0) as flexi_40, "
				+ "         bd.wo_no as wo_no,COALESCE(bd.total_tues,0) as total_tues, "
				+ "				 COALESCE(bd.weight,0) as weight,COALESCE(bd.oog_slot_loss,0) as oog_slot_loss, "
				+ "          "
				+ "				 bd.remarks,approved_by,bd.special,COALESCE(bd.IM51_20,0) as IM51_20,COALESCE(bd.IM51_40,0) as IM51_40, "
				+ "				 bd.stack,bd.imcharge,bd.invoice_to,bd.shipment,bd.prov_book_dtl_id as bookingDetailId,0 as IM51,EX_VOYAGE,get_payer_shortname(bd.invoice_to) as invoiceToShort "
				+ " "
				+ "from PROV_BOOKING_REQUEST_DETAIL bd "
				+ "				 		 INNER JOIN PROV_BOOKING_REQUEST_HEADER bh on bh.prov_BOOK_REQ_ID = bd.PROV_BOOK_REQ_ID "
				+ "				 		 INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID   LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
				+ "				 		 LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
				+ "				 		 LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE  where bd.POLSEQ ||'-'||bd.POL IN ( "+pol+"  ) "
				+ "             AND bd.draft_status='DRAFT' AND bh.CREATED_BY = '"+userid+"' AND bh.prov_book_req_id = "
				+ "				 		 '"+bookReqId+"'";
	}
	
	public static String EDI_PROV_BOOKING_REQUEST_POL_BOOK(String provBookdtlId) {
		return   "select bd.PROV_BOOK_REQ_ID as book_req_id, "
				+ "to_char(bd.prov_book_req_dt,'dd/MM/yyyy') AS bkdate, "
				+ "bh.vessel_id,vm.VESSEL_NAME,bh.voyage_no, bh.sector_id,COALESCE(bh.TOTALMOVES, 0) as totalMoves, "
				+ "			bd.mlo, MM.MLO_SHORT_NAME, "
				+ "         bd.POL, bd.polseq, "
				+ "         bd.POD,bd.podseq, "
				+ "         bd.slot,bd.FPOD,bd.SUBSLOT, "
				+ "		get_company(bd.SUBSLOT) as subslotName, "
				+ "		get_company(bd.slot) as slotName, "
				+ " COALESCE(bd.odo20,0) as odo20,COALESCE(bd.odo40,0) as odo40, COALESCE(bd.di45,0) as di45,"
				+ " COALESCE(bd.oogi20,0) as oogi20,COALESCE(bd.oogi40,0) as oogi40, "
				+ " billing_terms as billingTerms, "
				+ "         COALESCE(bd.m20,0) as m20,COALESCE(bd.m40,0) as m40,COALESCE(bd.m45,0) as m45,COALESCE(bd.d20,0) as d20, "
				+ "				 COALESCE(bd.d40,0) as d40,COALESCE(bd.d45,0) as d45,COALESCE(bd.r20,0) as r20,COALESCE(bd.r40,0) as r40, "
				+ "				 COALESCE(bd.oog20,0) as oog20,COALESCE(bd.oog40,0) as oog40,COALESCE(bd.ri20,0) as ri20,COALESCE(bd.ri40,0) as ri40, "
				+ "				 COALESCE(bd.mh40,0) as mh40,COALESCE(bd.dh40,0) as dh40,COALESCE(bd.rh40,0) as rh40,COALESCE(bd.di20,0) as di20, "
				+ "				 COALESCE(bd.di40,0) as di40,COALESCE(bd.mi20,0) as mi20,COALESCE(bd.mi40,0) as mi40, "
				+ "         bd.flag, "
				+ "         COALESCE(bd.flexi_20,0) as flexi_20,COALESCE(bd.flexi_40,0) as flexi_40, "
				+ "         bd.wo_no as wo_no,COALESCE(bd.total_tues,0) as total_tues, "
				+ "				 COALESCE(bd.weight,0) as weight,COALESCE(bd.oog_slot_loss,0) as oog_slot_loss, "
				+ "          "
				+ "				 bd.remarks,approved_by,bd.special,COALESCE(bd.IM51_20,0) as IM51_20,COALESCE(bd.IM51_40,0) as IM51_40, "
				+ "				 bd.stack,bd.imcharge,bd.invoice_to,bd.shipment,bd.prov_book_dtl_id as bookingDetailId,0 as IM51,EX_VOYAGE,get_payer_shortname(bd.invoice_to) as invoiceToShort "
				+ " "
				+ "from PROV_BOOKING_REQUEST_DETAIL bd "
				+ "				 		 INNER JOIN PROV_BOOKING_REQUEST_HEADER bh on bh.prov_BOOK_REQ_ID = bd.PROV_BOOK_REQ_ID "
				+ "				 		 INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID   LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
				+ "				 		 LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
				+ "				 		 LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE  where   bd.prov_book_dtl_id = "
				+ "				 		 '"+provBookdtlId+"'";
	}
	
	public static final String CHECK_BOOK_REQ_EXSISTS_DRAFT = "select count(*) as count,PROV_BOOK_REQ_ID from PROV_BOOKING_REQUEST_HEADER where VESSEL_ID= ? and VOYAGE_NO= ? and draft_status ='DRAFT' group by PROV_BOOK_REQ_ID";

	
	public static final String GET_PROV_SUMMARY="SELECT ((1 * COALESCE(SUM(M20),0)) + (2 * (COALESCE(Sum(M40),0) + COALESCE(sum(M45),0)))) as empty ,(1* COALESCE(sum(r20),0) + 2 * COALESCE(sum(r40),0)) as refer,(1* COALESCE(sum(im51_20),0) + 2 * COALESCE(sum(im51_40),0)) as IMCO from PROV_BOOKING_REQUEST_DETAIL  bd " 
			 							+" INNER JOIN PROV_BOOKING_REQUEST_HEADER bh on bh.prov_BOOK_REQ_ID = bd.PROV_BOOK_REQ_ID where bh.VOYAGE_NO= ? and bh.draft_status is null";

	public static final String GET_VOYAGE_PRIORITYLOADING(String voyageid,String bookingdate,String slot){
		String whercond="";
		if(slot.equals("")){
			whercond="sc.VOYAGE_ID= '"+voyageid+"' and ( to_date('"+bookingdate+"','dd/mm/yyyy')  BETWEEN  sc.FROM_DATE and sc.TO_DATE )";
		}else{
			whercond="sc.VOYAGE_ID= '"+voyageid+"' and ( to_date('"+bookingdate+"','dd/mm/yyyy')  BETWEEN  sc.FROM_DATE and sc.TO_DATE ) and pd.slot ='"+slot+"'";
		}
	
	return "  select DISTINCT sc.VOYAGE_ID,sc.TOTAL_TUES as priorityallocteus,get_company(sc.CUSTOMER_CODE) as customer, "
		+" ((1 * COALESCE(SUM(M20),0)) + (2 * (COALESCE(Sum(M40),0) + COALESCE(sum(M45),0)))) as provtotalmt ,(1* COALESCE(sum(r20),0) + 2 * COALESCE(sum(r40),0)) as provtotalrefer,(1* COALESCE(sum(im51_20),0) + 2 * COALESCE(sum(im51_40),0)) as provtotalimco " 
		+" 	from VOYAGE_SERVICE_ALLOCATION sc LEFT join PROV_BOOKING_REQUEST_HEADER ph on  "
		+" sc.VOYAGE_ID =ph.voyage_no LEFT join PROV_BOOKING_REQUEST_DETAIL pd on  "
		+"  ph.PROV_BOOK_REQ_ID=pd.PROV_BOOK_REQ_ID  where sc.ALLOC_TYPE='C' AND "+ whercond  
		+"  group by sc.VOYAGE_ID,sc.TOTAL_TUES,sc.CUSTOMER_CODE "; 
	}

	public static final String GETPRIORITYLOADING(int serviceid,String bookingdate,String voyage,String slot){
		String whercond="";
		if(slot.equals("")){
			whercond="sc.SERVICE_ID= '"+serviceid+"' and ( to_date('"+bookingdate+"','dd/mm/yyyy')  BETWEEN  sc.FROM_DATE and sc.TO_DATE ) AND ph.VOYAGE_NO='"+voyage+"'";
		}else{
			whercond="sc.SERVICE_ID= '"+serviceid+"' and ( to_date('"+bookingdate+"','dd/mm/yyyy')  BETWEEN  sc.FROM_DATE and sc.TO_DATE ) AND ph.VOYAGE_NO='"+voyage+"' and pd.slot ='"+slot+"'";
		}
		
		return  "select sc.TEUS as priorityallocteus,get_company(sc.MLO_CODE) as customer, "
					+" ((1 * COALESCE(SUM(M20),0)) + (2 * (COALESCE(Sum(M40),0) + COALESCE(sum(M45),0)))) as provtotalmt ,(1* COALESCE(sum(r20),0) + 2 * COALESCE(sum(r40),0)) as provtotalrefer,(1* COALESCE(sum(im51_20),0) + 2 * COALESCE(sum(im51_40),0)) as provtotalimco " 
					+" from SERVICE_ALLOCATION sc INNER join PROV_BOOKING_REQUEST_DETAIL pd  "
					+" ON sc.MLO_CODE =pd.mlo INNER JOIN PROV_BOOKING_REQUEST_HEADER ph on pd.PROV_BOOK_REQ_ID=ph.PROV_BOOK_REQ_ID "
					+" where sc.ALLOC_TYPE='C' AND " +whercond
					+" GROUP BY sc.TEUS,sc.MLO_CODE";
		
	}
		
		
		
	
	
	public static final String GET_SERVICE_ALLOCATION_LOADING = "SELECT SA.MLO_CODE as slotCode ,SA.TEUS as slotallocteus  FROM SERVICE_ALLOCATION SA   WHERE Alloc_type='V'   AND to_date(?,'dd/MM/yyyy') BETWEEN SA.FROM_DATE AND SA.TO_DATE  AND SA.SERVICE_ID=  ? ";

	public static final String GET_VOYAGE_ALLOCATION_LOADING = "SELECT VSA.CUSTOMER_CODE as slotCode, VSA.TOTAL_TUES AS slotallocteus 	FROM VOYAGE_SERVICE_ALLOCATION VSA   WHERE VOYAGE_ID= ? "
			+ " AND to_date(?,'dd/MM/yyyy') BETWEEN (VSA.FROM_DATE) AND (VSA.TO_DATE) and upper(VSA.Alloc_type)='V'  ";

	public static String EDIT_BOOKING_REQUEST_POL_DRAFT(String pol, String bookReqId, String voyageId, String userid, String subSlot) {
		// TODO Auto-generated method stub
		return null;
	}

	
}