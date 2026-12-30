package com.feedertech.salesmktg.shiftBooking;

public class ShiftBookingQueryUtil {

	public final static String getPollist = "select DISTINCT d.POL,d.POLSEQ from booking_request_header h , booking_request_detail d "
			+ " where h.BOOK_REQ_ID = d.BOOK_REQ_ID and h.VOYAGE_NO= ? order by d.POLSEQ ";
	
	public final static String getPollist_Agent = "select DISTINCT d.POL,d.POLSEQ from booking_request_header h , booking_request_detail d "
			+ " where h.BOOK_REQ_ID = d.BOOK_REQ_ID and h.VOYAGE_NO= ? ";

	public final static String getPodlist = "select DISTINCT d.POD,d.PODSEQ from booking_request_header h , booking_request_detail d "
			+ " where h.BOOK_REQ_ID = d.BOOK_REQ_ID and h.VOYAGE_NO= ? order by d.PODSEQ ";

	public final static String getfPodlist = "select DISTINCT d.FPOD from booking_request_header h , booking_request_detail d "
			+ " where h.BOOK_REQ_ID = d.BOOK_REQ_ID and h.VOYAGE_NO= ? ";

	public final static String getslotlist = "select DISTINCT d.SLOT,m.mlo_short_name from booking_request_header h , booking_request_detail d, "
			+ "  mlo_master m where h.BOOK_REQ_ID = d.BOOK_REQ_ID and m.mlo_code = d.slot and h.VOYAGE_NO= ? order by m.mlo_short_name";

	public final static String getcustomerlist = "select DISTINCT d.mlo,m.mlo_short_name from booking_request_header h , booking_request_detail d, "
			+ " mlo_master m where h.BOOK_REQ_ID = d.BOOK_REQ_ID and m.mlo_code = d.mlo and h.VOYAGE_NO= ? order by m.mlo_short_name ";

	public final static String updatebunkerrequest = "update booking_request_header set vessel_id="
			+ "?, voyage_no=?,sector_id=?, pol=?,pod=? where book_req_id =?";

	public final static String addBooking = "INSERT INTO BOOKING_REQUEST_HEADER (BOOK_REQ_ID, BOOK_REQ_DT, VESSEL_ID, VOYAGE_NO, SECTOR_ID,TRANSHIPMENT_TYPE,BOOKING_MODE,CREATED_BY,CREATED_DATE,MODIFIED_BY,MODIFIED_DATE) VALUES (?,to_date(?,'dd-mm-yyyy'),?,?,?,?,?,?,now(),null,null)";

	public final static String addBooking1 = "insert into booking_request_header " + "values(?,to_date(?, 'mm/dd/yyyy hh:mi:ss AM'),?,?,?,?,"
			+ "to_date(?, 'mm/dd/yyyy'),to_date(?, 'mm/dd/yyyy'),?,?,?,?,?,?," + "to_date(?, 'mm/dd/yyyy'),?,?,?,"
			+ "to_date(?, 'mm/dd/yyyy hh:mi:ss AM'),?,now(),?,?,'N')";

	public final static String GET_BOOKING_DETAILS = "select * from booking_request_detail where book_dtl_id =?";
	public final static String GET_ALL_BOOKING_DETAILS = "select * from booking_request_detail where book_req_id=?";

	public final static String bookingDetails = "select to_char(BOOK_REQ_DT, 'mm/dd/yyyy hh:mi:ssam') as bookReqDt, VESSEL_ID as vesselId,SECTOR_ID as sectorId,"
			+ "ROTATION_NO,to_char(ETA,'mm/dd/yyyy') as ETA,"
			+ "to_char(ETD,'mm/dd/yyyy') as ETD,"
			+ "TRANSHIPMENT_TYPE as transhipmentType,"
			+ "to_char(AVAILABILITY_DT,'mm/dd/yyyy') as AVAILABILITY_DT,BOOKING_MODE,SLOT_AC,"
			+ "CREATED_BY,to_char(CREATED_DATE, 'mm/dd/yyyy hh:mi:ssam') as CREATED_DATE" + " from booking_request_header " + "where book_req_id =? ";

	//public final static String bookingId = "select 'B'|| to_char(BOOK_REQ_HDR_ID_SEQ.nextval) as BookingRequestId from dual";
	
	public final static String bookingId = 	  "select 'B'|| nextval('booking_header_id_seq') AS BookingRequestId" ;
//	public final static String GET_BOOKING_DETAIL_ROWID =     "select 'BD'|| nextval('booking_detail_id_seq') AS bookingDetailId" ;
	public final static String GET_BOOKING_DETAIL_ROWID =
		    "SELECT 'MOBK' || ? || ? || nextval('booking_detail_id_seq') AS bookingDetailId";

	public static String getExPol = "select pol   from transhipment_request_detail  where transhipment_dtl_id  in(select transhipment_dtl_id from booking_request_detail  where book_dtl_id  =? )";
	
	public final static String getExPolFPOD = "select pol, fpod from transhipment_request_detail  where transhipment_dtl_id  in(select transhipment_dtl_id from booking_request_detail  where book_dtl_id  =? )";
	
	/*
	 * public final static String GET_BOOK_REQ_ID =
	 * "select distinct h.book_req_id from booking_request_header h, booking_request_detail d "
	 * +
	 * " where h.book_req_id= d.book_req_id and h.voyage_no =? and d.pol =? and"
	 * + " d.pod=? and d.polseq=? and d.fpod is null ";
	 */

	public final static String GET_BOOK_REQ_ID = "select  book_req_id  from booking_request_header   where voyage_no =?  and vessel_id=?";

	public final static String UPDATE_BOOKING_DTL = "update booking_request_detail set remarks=?,book_req_id=?,pol=?,pod=?,polseq=?,podseq=? where book_dtl_id =? ";

	public final static String GET_TS_BOOK_REQ_HDR_ID = "select BOOK_REQ_ID as TS_BOOK_REQ_ID from TRANSHIPMENT_REQUEST_HEADER where voyage_no =? and BOOK_REQ_ID = "
			+ " ( select BOOK_REQ_ID from TRANSHIPMENT_REQUEST_DETAIL where BOOKING_REQ_DTL_ID =? )";
	public final static String GET_TS_BOOK_REQ_HDR_ID1 = " select BOOK_REQ_ID AS TS_BOOK_REQ_ID from (select BOOK_REQ_ID from TRANSHIPMENT_REQUEST_HEADER where voyage_no =?) aa  limit 1 ";

	public final static String GET_TS_BOOK_REQ_HDR = " select to_char(BOOK_REQ_DT,'dd/mm/yyyy') as BOOK_REQ_DT ,TRANSHIPMENT_TYPE,BOOKING_MODE,SLOT_AC,TRANSHIPMENTSELECT from TRANSHIPMENT_REQUEST_HEADER "
			+ " where BOOK_REQ_ID=(select BOOK_REQ_ID from TRANSHIPMENT_REQUEST_DETAIL where BOOKING_REQ_DTL_ID=?)";
	public final static String INSERT_TRANSHIPMENT_BOOKING_HDR = "INSERT INTO TRANSHIPMENT_REQUEST_HEADER (BOOK_REQ_ID, BOOK_REQ_DT, VESSEL_ID, VOYAGE_NO, SECTOR_ID,SLOT_AC,TRANSHIPMENT_TYPE,TRANSHIPMENTSELECT,BOOKING_MODE,CREATED_BY,CREATED_DATE ) VALUES (?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,now())";

	public final static String GET_SECTOR_ID = "select sector_id from voyage where voyage_id=?";

	/*
	 * public final static String GETBOOKINGREQUEST_SEARCH_LIST =
	 * "select hdr.book_req_id bookingRequestNo ,hdr.voyage_no, hdr.VESSEL_ID vesselId, dtl.book_dtl_id bookingDetailId, dtl.POL||'-'||dtl.polseq as pol,dtl.POD||'-'||dtl.podseq as pod,fpod,mlo_name mloname,get_company(dtl.SLOT) slotName,dtl.WEIGHT weight,dtl.TOTAL_TUES teus from BOOKING_REQUEST_DETAIL dtl,mlo_master, BOOKING_REQUEST_HEADER hdr"
	 * +
	 * " where (dtl.approved_by = '' OR dtl.approved_by IS NULL) and mlo_code=mlo and hdr.book_req_id=dtl.book_req_id and dtl.POD is not null  "
	 * ;
	 */
	public final static String GETBOOKINGREQUEST_SEARCH_LIST = "select distinct hdr.book_req_id bookingRequestNo ,hdr.voyage_no, hdr.VESSEL_ID vesselId, dtl.book_dtl_id bookingDetailId,"
			+ "dtl.POL||'-'||dtl.polseq as pol,dtl.POD||'-'||dtl.podseq as pod,dtl.fpod,dtl.ex_voyage exvoyage,m.mlo_short_name mloname,get_company(dtl.SLOT) slotName, dtl.stack as stackName,"
			+ "dtl.WEIGHT weight,dtl.TOTAL_TUES teus,dtl.remarks as remarks ,dtl.flag,lo.approved_by,lo.loading_id,tdtl.TRANSHIPMENT_DTL_ID,hdr.CREATED_DATE from BOOKING_REQUEST_DETAIL dtl "
			+ " join BOOKING_REQUEST_HEADER hdr on hdr.book_req_id=dtl.book_req_id "
			+ " left join TRANSHIPMENT_REQUEST_DETAIL tdtl on tdtl.BOOKING_REQ_DTL_ID=dtl.book_dtl_id "
			+ " left join TRANSHIPMENT_REQUEST_DETAIL tdtlEx on tdtlEx.transhipment_dtl_id=dtl.transhipment_dtl_id "
			+ " left join transhipment_request_header tdhd on tdtlEx.book_req_id=tdhd.book_req_id "
			+ " left join loading_summary lo on lo.BOOK_DTL_ID=dtl.BOOK_DTL_ID "
			+ " join mlo_master m on  m.mlo_code=dtl.mlo "
			+ " where (lo.approved_by = '' OR lo.approved_by IS NULL)  ";

	public final static String GETBOOKINGREQUESTLIST = "select * from ( select hdr.book_req_id bookingRequestNo ,hdr.voyage_no, hdr.VESSEL_ID vesselId, dtl.book_dtl_id bookingDetailId, dtl.POL pol,dtl.POD pod,dtl.ex_voyage exvoyage,mlo_name mloname from BOOKING_REQUEST_DETAIL dtl,mlo_master, BOOKING_REQUEST_HEADER hdr"
			+ " where mlo_code=mlo and hdr.book_req_id=dtl.book_req_id and dtl.POD is not null ORDER BY hdr.CREATED_DATE DESC ) WHERE  rownum <= 100 ";

	public final static String GET_VESSEL = "select distinct a.vessel_id id, vessel_name text from voyage_POL_POD_SEQ a, vessel_master where a.vessel_id = vessel_code order by vessel_name";

	// public final static String GET_QUOTATION =
	// "SELECT DISTINCT Q1.QUOTATION_NO,Q2.RATE FROM QUOTATION Q,QUOTATION_PORT_PAIR Q1,QUOTATION_CHARGES Q2  WHERE Q.QUOTATION_NO = Q1.QUOTATION_NO AND Q1.QUOTATION_NO = Q2.QUOTATION_NO  AND TO_DATE(now(),'DD/MM/YYYY')<TO_DATE(Q1.VALID_TILL,'DD/MM/YYYY' ) AND Q.MLO_ID='ML4481' AND Q1.POL='JAL' AND Q1.POD= 'BIK'";
	public final static String GET_QUOTATION = "SELECT DISTINCT Q1.QUOTATION_NO ,Q2.RATE FROM QUOTATION Q,QUOTATION_PORT_PAIR Q1,QUOTATION_CHARGES Q2  WHERE Q.QUOTATION_NO = Q1.QUOTATION_NO AND Q1.QUOTATION_NO = Q2.QUOTATION_NO  AND TO_DATE(now(),'DD/MM/YYYY')<TO_DATE(Q1.VALID_TILL,'DD/MM/YYYY' ) AND Q.MLO_ID= ? AND Q1.POL= ? AND Q1.POD= ?";
	public final static String GET_invoiceCode = "select get_payer_code(payer_short_name) as invoiceTo, payer_short_name from payer_master where payer_short_name = ?";
	public final static String GET_invoiceShort = "select get_payer_shortname(PAYER_CODE) as invoiceToShort,PAYER_CODE from payer_master where PAYER_CODE = ?";
	// public static String GET_VESSEL =
	// "select vessel_code id,vessel_name text from vessel_master   order by vessel_name";
	public final static String PAYER_CODE = "select ms.MLO_CODE,dtl.payer_id,ms.MLO_SHORT_NAME from MLO_MASTER_DTL dtl inner join mlo_master ms on ms.MLO_CODE=dtl.MLO_CODE where dtl.MLO_CODE = ?";

	public final static String GET_VESSEL_CODE = "select VESSEL_CODE from VESSEL_MASTER where VESSEL_NAME = ?";

	public final static String GET_SLOT = "select mlo_CODE ,mlo_NAME,MLO_SHORT_NAME from mlo_master where SLOT_TYPE='Y' order by mlo_NAME asc";

	public final static String GET_STACK = "select code ,description from STACK_TBL where stack_active in ('Y') order by code asc";

	public final static String GET_SlOT_CODE = "select mlo_CODE  from mlo_master where SLOT_TYPE='Y' and MLO_SHORT_NAME = ?";

	public final static String GET_SLOT_SHORT = "select MLO_SHORT_NAME  from mlo_master where SLOT_TYPE='Y' and  mlo_CODE = ?";

	public final static String GET_MLO = "select MLO_CODE,MLO_SHORT_NAME  from mlo_master  where MLO_OR_PAYER = 'MLO' order by MLO_SHORT_NAME asc";

	public final static String GET_PORT = "select from_port_id, port_sequence from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";
	public final static String GET_PORT_SEQ = "select from_port_id||'-'||port_sequence as id,from_port_id||'-'||port_sequence as text  from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";
	public final static String GET_PORT_SEQ_Agent = "select from_port_id||'-'||port_sequence as id,from_port_id||'-'||port_sequence as text  from voyage_port,port_master where from_port_id = port_code and voyage_id = ? ";

	public final static String GET_SINGLE_PORT = "select from_port_id||'-'||port_sequence as id,from_port_id||'-'||port_sequence as text  from  voyage_port where FROM_PORT_ID in ("
			+ " select port_code from PORT_MASTER where PORT_ISO_CODE=(select PORT_ISO_CODE from port_master where port_code=?)) and voyage_id=?";
//	public final static String GET_SINGLE_PORT_NIYATI = "select from_port_id||'-'||port_sequence as id,from_port_id||'-'||port_sequence as text  from  voyage_port where FROM_PORT_ID in ("
//			+ " select port_code from PORT_MASTER where PORT_ISO_CODE=(select PORT_ISO_CODE from port_master where port_code=?) and port_code='AEKHL') and voyage_id=?";
	
	public final static String GET_SINGLE_PORT_Agent = "select from_port_id||'-'||port_sequence as id,from_port_id||'-'||port_sequence as text  from  voyage_port where voyage_id=? and FROM_PORT_ID in (  select port_code from PORT_MASTER where PORT_ISO_CODE=(select PORT_ISO_CODE from port_master where port_code=?) ";
			
	
	public final static String GET_SERVICE = "select sector_id id,sector_name text from sector_master,voyage " + "where voyage_id=?"
			+ " and sector_id=sector_code order by sector_name";

	public final static String GET_VOYAGE = "select voyage_id id, voyage_id text,vessel_id  vesselId from voyage where vessel_id = ? order by voyage_id";

	public final static String GET_BOOKING_REQUEST_ROWID = "select 'B'|| nvl(lpad(to_char(max(to_number(substr(BOOK_REQ_ID,2)))+1),"
			+ "decode(length(to_char(max(to_number(substr(BOOK_REQ_ID,2)))+1)),2,5,3,5,4,5,5,5,5,5,"
			+ "length(to_char(max(to_number(substr(BOOK_REQ_ID,2)))+1))),'0'),'000001') As BookingRequestId from "
			+ "BOOKING_REQUEST_HEADER where BOOK_REQ_ID like 'B%'";

	//public final static String GET_BOOKING_DETAIL_ROWID = "select 'BD'|| nvl(lpad(to_char(max(to_number(substr(BOOK_DTL_ID,3)))+1),decode(length(to_char(max(to_number(substr(BOOK_DTL_ID,3)))+1)),2,5,3,5,4,5,5,5,5,5,length(to_char(max(to_number(substr(BOOK_DTL_ID,3)))+1))),'0'),'00001') As bookingDetailId from BOOKING_REQUEST_DETAIL  where BOOK_DTL_ID like 'BD%'";

	public final static String INSERT_BOOKING_REQUEST_DETAIL = "INSERT INTO BOOKING_REQUEST_DETAIL(BOOK_DTL_ID,BOOK_REQ_ID, MLO,POL,POD,SLOT,SUBSLOT,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40,MH40,DH40, RH40, DI20,DI40, MI20, MI40,FLEXI,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IM51,STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,SHIPPER,CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE,POLSEQ,PODSEQ) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),null,null,?,?)";

	public final static String IINSERT_BOOKING_REQUEST_DETAIL_SECEONDSPLIT = "INSERT INTO BOOKING_REQUEST_DETAIL(BOOK_DTL_ID,TRANSHIPMENT_DTL_ID, BOOK_REQ_ID, MLO,POL,POD,SLOT,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40,MH40,DH40, RH40, DI20,DI40, MI20, MI40,FLEXI,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IM51,STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,SHIPPER,CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE,POLSEQ,PODSEQ,EX_VOYAGE) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),null,null,?,?,?)";
	public final static String INSERT_FIRSTDIRECT_BOOKING_REQUEST_DETAIL_FIRSTSPLIT = "INSERT INTO BOOKING_REQUEST_DETAIL(BOOK_DTL_ID,TRANSHIPMENT_DTL_ID, BOOK_REQ_ID, MLO,POL,POD,SLOT,M20, M40, M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40,MH40,DH40, RH40, DI20,DI40, MI20, MI40,FLEXI,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IM51,STACK,IMCHARGE,INVOICE_TO,SHIPMENT,STATUS,SHIPPER,CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE,POLSEQ,PODSEQ) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),null,null,?,?)";
	public final static String INSERT_BOOKING_REQUEST_HEADER = "INSERT INTO BOOKING_REQUEST_HEADER (BOOK_REQ_ID, BOOK_REQ_DT, VESSEL_ID, VOYAGE_NO, SECTOR_ID,TRANSHIPMENT_TYPE,BOOKING_MODE,CREATED_BY,CREATED_DATE,MODIFIED_BY,MODIFIED_DATE) VALUES (?,?,?,?,?,?,?,?,now(),null,null)";

	public final static String GET_mloid = "select mlo_code from MLO_MASTER WHERE MLO_SHORT_NAME = ";

	public static String GET_VOYAGE_jj = "select voyage_id voyageCode from voyage where vessel_id=? order by voyage_id";
	public static String VOYAGEDIRECT = "select voyage_id id ,voyage_id text,vessel_id vesselId from voyage  order by voyage_id";

	public final static String GET_SERVICECODE = "select sector_code  from sector_master where sector_name = ";
	public final static String VESSELCAPACITY = "select TOTAL_CAPACITY from VESSEL_SERVICE_MASTER  where VESSEL_CODE= ? AND SECTOR_CODE= ?";

	public final static String EDIT_BOOKING_REQUEST = "select bd.MLO,bd.book_dtl_id bookingDetailId,MM.MLO_SHORT_NAME,bd.POL,bd.POD,bd.SUBSLOT,bd.slot,bd.STACK,sl.mlo_NAME,bd.m20,bd.m40,bd.m45,bd.d20,bd.d40,bd.d45,bd.r20,bd.r40,bd.oog20,bd.oog40,bd.ri20,bd.ri40,bd.mh40,bd.dh40,bd.rh40,bd.di20,bd.di40,bd.mi20,bd.mi40,bd.flexi,bd.total_tues,bd.weight,bd.oog_slot_loss,bd.remarks,bd.wo_no,bd.IM51,bd.stack,bd.imcharge,bd.invoice_to,bd.shipment,bd.polseq,bd.podseq,bd.book_dtl_id as bookingDetailId,to_char(bh.book_req_dt,'dd/MM/yyyy') AS bkdate,bh.vessel_id,bh.voyage_no,bh.sector_id,bh.BOOK_REQ_ID from BOOKING_REQUEST_DETAIL bd INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE  LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE  where bh.book_req_id = ";
	// update
	public final static String IS_AVILABLE_BOOKING_DETAIL = "SELECT count(*) FROM BOOKING_REQUEST_DETAIL WHERE UPPER(BOOK_REQ_ID)=";

	public final static String UPADTE_BOOKING_REQUEST_HEADER = "UPDATE BOOKING_REQUEST_HEADER SET  BOOK_REQ_DT =?,VESSEL_ID = ?, VOYAGE_NO = ?, SECTOR_ID = ? WHERE BOOK_REQ_ID = ?";

	public final static String DELETE_BOOKING_REQUEST_DTL_FOR_ADD_UPDATE = "delete  from BOOKING_REQUEST_DETAIL where BOOK_REQ_ID =?";

	// delete
	public final static String GET_BKId = "select BOOK_DTL_ID from BOOKING_REQUEST_DETAIL where BOOK_REQ_ID = ? ";

	public final static String DELETE_BOOKING_REQUEST_DETAIL_INFO = "delete from BOOKING_REQUEST_DETAIL where BOOK_DTL_ID = ?";

	public final static String DELETE_BOOKING_REQUEST_HEADER_INFO = "delete from BOOKING_REQUEST_HEADER where BOOK_REQ_ID = ?";

	public static final String GETVESSELCAPACITY = "select min(avaialable) avaialable from table(fn_Vessel_Utilization( ? )) where SEQ between ? and ?";

	public static final String deleteContainer = "delete from BOOKING_CONTAINER_TYPE where BOOKING_ID=?";

	public static final String deleteBookingRequest = " delete from BOOKING_REQUEST where BOOK_REQ_ID=?";

	public static final String getTranshipment = "select transhipment_no,transhipment_flag from BOOKING_REQUEST_hdr where BOOK_REQ_ID=?";

	public static final String GETSERVICEID = "select SERVICE_ID from VESSEL_SERVICE_MASTER where SECTOR_CODE=? and VESSEL_CODE=?";

	public static final String GETPRIORITYLOADING = "select sc.POL as pol,sc.TEUS as priorityallocteus,sc.WEIGHT as priorityallocweight,sc.PERCENTAGE as priorityallocpercentage,mm.MLO_SHORT_NAME as customer from SERVICE_ALLOCATION sc left join MLO_MASTER mm on mm.MLO_CODE = sc.MLO_CODE where sc.SERVICE_ID=? and sc.FROM_DATE <= to_date(?,'dd/mm/yyyy') and sc.TO_DATE >= to_date(?,'dd/mm/yyyy') and sc.ALLOC_TYPE='C'";

	public static final String GETALLOCATIONTEUS = "select vsd.TEUS as slotallocteus,vsd.WEIGHT as slotallocweight,vsd.PERCENTAGE as slotallocpercentage,mm.MLO_SHORT_NAME as slotName,mm.MLO_CODE as slotCode from SERVICE_ALLOCATION vsd left join MLO_MASTER mm on mm.MLO_CODE = vsd.MLO_CODE where vsd.SERVICE_ID=? and vsd.FROM_DATE <= to_date(?,'dd/mm/yyyy') and vsd.TO_DATE >= to_date(?,'dd/mm/yyyy') and vsd.ALLOC_TYPE='V'";

	public static final String UPDATE_BOOKING_REQUEST_DETAIL = "UPDATE BOOKING_REQUEST_DETAIL set MLO=?,POL=?,POD=?,SLOT=?, SUBSLOT= ? ,M20 =?,M40=?,M45=?, D20=?,D40=?, D45=?,R20=?,R40=?,OOG20 =?,OOG40=?,RI20=?,RI40=?,MH40=?,DH40=?,RH40 = ?,DI20=?, DI40=?,MI20=?,MI40=?,FLEXI =?,TOTAL_TUES = ? ,WEIGHT = ?,OOG_SLOT_LOSS=?,REMARKS = ?,WO_NO=?,IM51=?,STACK = ?,IMCHARGE=?,INVOICE_TO =?,SHIPMENT=?,SHIPPER=?,POLSEQ = ?, PODSEQ=?  where BOOK_DTL_ID = ?";

	public static final String GET_TOTAL_MOVES = "SELECT sum(m20+m40+M45+d20+d40+D45+r20+r40+oog20+oog40) as totalMoves, b.VOYAGE_NO FROM BOOKING_REQUEST_DETAIL a INNER JOIN BOOKING_REQUEST_HEADER b ON b.BOOK_REQ_ID=a.BOOK_REQ_ID where  pol in (:portIds) and b.VOYAGE_NO = :voyageNo GROUP BY VOYAGE_NO";

	public static final String CheeckIfBookingAvail = "SELECT  count(*) FROM (SELECT DISTINCT D.MLO,D.POL,D.POD,D.SLOT,H.VOYAGE_NO,D.STACK ,D.IM51 FROM BOOKING_REQUEST_DETAIL D INNER JOIN BOOKING_REQUEST_HEADER H ON D.BOOK_REQ_ID = H.BOOK_REQ_ID) where  MLO = ? and POL = ? and  POD = ? and SLOT = ?  and STACK = ?  and VOYAGE_NO = ?";
	public static final String getImco = "select count(D.IM51) FROM BOOKING_REQUEST_DETAIL D INNER JOIN BOOKING_REQUEST_HEADER H ON D.BOOK_REQ_ID = H.BOOK_REQ_ID where  MLO = ? and POL = ? and  POD = ? and  SLOT = ?  and STACK = ? and VOYAGE_NO = ? ";
	public static final String getIm = "select D.IM51 FROM BOOKING_REQUEST_DETAIL D INNER JOIN BOOKING_REQUEST_HEADER H ON D.BOOK_REQ_ID = H.BOOK_REQ_ID where  MLO = ? and POL = ? and  POD = ? and  SLOT = ?  and STACK = ? and VOYAGE_NO = ? ";

	public final static String GET_BOOKING_REQUEST(String portLists) {
		if (portLists != null) {
			return "select  bd.BOOK_REQ_ID,bh.vessel_id,bh.voyage_no, "
					+ "bd.MLO,bd.book_dtl_id bookingDetailId, "
					+ "MM.MLO_SHORT_NAME, "
					+ "bd.POL, "
					+ "bd.POD,bd.FPOD, "
					+ "bd.SUBSLOT, "
					+ "bd.slot, "
					+ "bd.STACK, "
					+ "sl.mlo_NAME, "
					+ "EX_VOYAGE, "
					+ "nvl(bd.m20,0) as m20,nvl(bd.m40,0) as m40,nvl(bd.m45,0) as m45,nvl(bd.d20,0) as d20, "
					+ "nvl(bd.d40,0) as d40,nvl(bd.d45,0) as d45,nvl(bd.r20,0) as r20,nvl(bd.r40,0) as r40, "
					+ "nvl(bd.oog20,0) as oog20,nvl(bd.oog40,0) as oog40,nvl(bd.ri20,0) as ri20,nvl(bd.ri40,0) as ri40, "
					+ "nvl(bd.mh40,0) as mh40,nvl(bd.dh40,0) as dh40,nvl(bd.rh40,0) as rh40,nvl(bd.di20,0) as di20, "
					+ "nvl(bd.di40,0) as di40,nvl(bd.mi20,0) as mi20,nvl(bd.mi40,0) as mi40, "
					+ "nvl(bd.flexi_20,0) as flexi_20,nvl(bd.flexi_40,0) as flexi_40,nvl(bd.total_tues,0) as total_tues, "
					+ "nvl(bd.weight,0) as weight,nvl(bd.oog_slot_loss,0) as oog_slot_loss, "
					+ "bd.remarks,IS_TRANSHIPMENT_EXISTS(bd.book_dtl_id) as approved_by,nvl(bd.wo_no,0) as wo_no,nvl(bd.IM51_20,0) as IM51_20,nvl(bd.IM51_40,0) as IM51_40, "
					+ "bd.stack,bd.imcharge,bd.invoice_to,bd.shipment,bd.polseq, "
					+ "bd.podseq,bd.book_dtl_id as bookingDetailId, "
					+ "to_char(bd.book_req_dt,'dd/MM/yyyy') AS bkdate,bd.flag, "
					+ "bh.vessel_id,bh.voyage_no,bh.sector_id,NVL(bh.TOTALMOVES, 0) as totalMoves,bh.BOOK_REQ_ID,bd.special,vm.VESSEL_NAME from BOOKING_REQUEST_DETAIL bd "
					+ "INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID "
					+ "INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID " + "LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
					+ "LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
					+ "LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE  where bd.pol IN (" + portLists + ") AND bd.book_dtl_id = ";
		} else {
			return "select  bd.BOOK_REQ_ID,bh.vessel_id,bh.voyage_no, "
					+ "bd.MLO,bd.book_dtl_id bookingDetailId, "
					+ "MM.MLO_SHORT_NAME, "
					+ "bd.POL, "
					+ "bd.POD,bd.FPOD, "
					+ "bd.SUBSLOT, "
					+ "bd.slot, "
					+ "bd.STACK, "
					+ "sl.mlo_NAME, "
					+ "nvl(bd.m20,0) as m20,nvl(bd.m40,0) as m40,nvl(bd.m45,0) as m45,nvl(bd.d20,0) as d20, "
					+ "nvl(bd.d40,0) as d40,nvl(bd.d45,0) as d45,nvl(bd.r20,0) as r20,nvl(bd.r40,0) as r40, "
					+ "nvl(bd.oog20,0) as oog20,nvl(bd.oog40,0) as oog40,nvl(bd.ri20,0) as ri20,nvl(bd.ri40,0) as ri40, "
					+ "nvl(bd.mh40,0) as mh40,nvl(bd.dh40,0) as dh40,nvl(bd.rh40,0) as rh40,nvl(bd.di20,0) as di20, "
					+ "nvl(bd.di40,0) as di40,nvl(bd.mi20,0) as mi20,nvl(bd.mi40,0) as mi40, "
					+ "nvl(bd.flexi_20,0) as flexi_20,nvl(bd.flexi_40,0) as flexi_40,nvl(bd.total_tues,0) as total_tues, "
					+ "nvl(bd.weight,0) as weight,nvl(bd.oog_slot_loss,0) as oog_slot_loss, "
					+ "bd.remarks,IS_TRANSHIPMENT_EXISTS(bd.book_dtl_id) as approved_by,nvl(bd.wo_no,0) as wo_no,nvl(bd.IM51_20,0) as IM51_20,nvl(bd.IM51_40,0) as IM51_40, "
					+ "bd.stack,bd.imcharge,bd.invoice_to,bd.shipment,bd.polseq, "
					+ "bd.podseq,bd.book_dtl_id as bookingDetailId, "
					+ "to_char(bd.book_req_dt,'dd/MM/yyyy') AS bkdate,bd.flag, "
					+ "bh.vessel_id,bh.voyage_no,bh.sector_id,NVL(bh.TOTALMOVES, 0) as totalMoves,bh.BOOK_REQ_ID,bd.special,vm.VESSEL_NAME from BOOKING_REQUEST_DETAIL bd "
					+ "INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID "
					+ "INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID " + "LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
					+ "LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
					+ "LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE where bd.book_dtl_id = ";
		}
	}

	public static String GET_ALL_BOOKING_REQ_DTL = "select  bd.BOOK_REQ_ID,bh.vessel_id,bh.voyage_no, "
			+ "bd.MLO,bd.book_dtl_id bookingDetailId,"
			+ "MM.MLO_SHORT_NAME,"
			+ "bd.POL,"
			+ "bd.POD,bd.FPOD,"
			+ "bd.SUBSLOT,"
			+ "bd.slot,"
			+ "bd.STACK,"
			+ "sl.mlo_NAME,"
			+ "nvl(bd.m20,0) as m20,nvl(bd.m40,0) as m40,nvl(bd.m45,0) as m45,nvl(bd.d20,0) as d20,"
			+ "nvl(bd.d40,0) as d40,nvl(bd.d45,0) as d45,nvl(bd.r20,0) as r20,nvl(bd.r40,0) as r40,"
			+ "nvl(bd.oog20,0) as oog20,nvl(bd.oog40,0) as oog40,nvl(bd.ri20,0) as ri20,nvl(bd.ri40,0) as ri40,"
			+ "nvl(bd.mh40,0) as mh40,nvl(bd.dh40,0) as dh40,nvl(bd.rh40,0) as rh40,nvl(bd.di20,0) as di20,"
			+ "nvl(bd.di40,0) as di40,nvl(bd.mi20,0) as mi20,nvl(bd.mi40,0) as mi40,"
			+ "nvl(bd.flexi_20,0) as flexi_20,nvl(bd.flexi_40,0) as flexi_40,nvl(bd.total_tues,0) as total_tues,"
			+ "nvl(bd.weight,0) as weight,nvl(bd.oog_slot_loss,0) as oog_slot_loss,"
			+ "bd.remarks,IS_TRANSHIPMENT_EXISTS(bd.book_dtl_id) as approved_by,nvl(bd.wo_no,0) as wo_no,nvl(bd.IM51_20,0) as IM51_20,nvl(bd.IM51_40,0) as IM51_40,"
			+ "bd.stack,bd.imcharge,bd.invoice_to,bd.shipment,bd.polseq," + "bd.podseq,bd.book_dtl_id as bookingDetailId,"
			+ "to_char(bd.book_req_dt,'dd/MM/yyyy') AS bkdate,bd.flag,"
			+ "bh.vessel_id,bh.voyage_no,bh.sector_id,NVL(bh.TOTALMOVES, 0) as totalMoves,bh.BOOK_REQ_ID,bd.special,"
			+ "vm.VESSEL_NAME from BOOKING_REQUEST_DETAIL bd " + " INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID "
			+ " INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID " + " LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
			+ " LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
			+ " LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE where bh.book_req_id =? "
			+ " and bd.POL=? and bd.POD=? and bd.POLSEQ=? and bd.PODSEQ=?  order by bd.polseq,bd.podseq,MM.MLO_SHORT_NAME";
	
	public static final String GET_TRANS_DETAIL_COUNT = "SELECT COUNT(*) FROM transhipment_request_detail WHERE booking_req_dtl_id = ?";
	
	public static final String GET_TRANS_ASSIGNED_COUNT = "SELECT COUNT(*) FROM booking_request_detail brd JOIN transhipment_request_detail trd ON brd.transhipment_dtl_id = trd.transhipment_dtl_id WHERE trd.booking_req_dtl_id = ?";

	public static final String GET_PROFORMA_DETAILS = "with bookingId as ( "
			+ " SELECT unnest(string_to_array(?, ',')) AS book_dtl_id "
			+ ")"
			+ "select pir.book_dtl_id as bookingDetailID,pibd.invoice_no as proformaInvoiceNo,coalesce(cridp.receipt_voucher_no,'-') as cbReceiptNo "
			+ "from proforma_invoice_request pir "
			+ "left join proforma_invoice_bl_dtl pibd on pibd.bl_no=pir.book_dtl_id "
			+ "left join cb_receipt_invoice_dtl_proforma cridp on cridp.invoice=pibd.invoice_no "
			+ " where pibd.bl_no in (SELECT book_dtl_id FROM bookingId) ";

}
