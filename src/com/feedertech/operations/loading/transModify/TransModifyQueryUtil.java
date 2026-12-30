package com.feedertech.operations.loading.transModify;

public class TransModifyQueryUtil {

	public static final String GET_DATA = "select (D20+M20+R20+RI20+OOG20+OOG_SLOT_LOSS+Flexi_20+im51_20)*1+(D40+D45+M40+M45+R40+OOG40+RI40+Flexi_40+im51_40)*2 totalteus, "
			+ " TD.BOOK_DTL_ID bookingDetailId,TD.BOOK_REQ_ID bookingRequestNo,TRANSHIPMENT_DTL_ID transDetailId,TH.VESSEL_ID vesselId,TH.VOYAGE_NO voyageNo,TD.POL,TD.POD,"
			+ " TD.FPOD,TD.POLSEQ,TD.PODSEQ,TD.MLO,GET_COMPANY(TD.MLO) MLONAME,TD.EX_VOYAGE EXVOYAGE,TD.FLAG"
			+ " from BOOKING_REQUEST_DETAIL TD,BOOKING_REQUEST_HEADER TH where TD.BOOK_REQ_ID=TH.BOOK_REQ_ID AND TD.TRANSHIPMENT_DTL_ID IS NOT NULL AND TD.EX_VOYAGE is not null AND cast(TD.FLAG as int)>=2 ";

	public static final String DELETE_SLOT_DATA = "delete from  SLOT_MSG_DTL where SLOT_MSG_ID in (select SLOT_MSG_ID from SLOT_MSG_HDR where VOYAGE_NO=? and PORT=?) and book_dtl_id=?";

	public static final String DELETE_BOOK_DATA = "DELETE FROM BOOKING_REQUEST_DETAIL WHERE BOOK_DTL_ID=?";
	
	public static final String GET_FLAG="select trans_flag from BOOKING_REQUEST_DETAIL WHERE BOOK_DTL_ID=?";
	
	
	public static final String LOADING_EXIST="select count(*) as count from loading_summary WHERE BOOK_DTL_ID=?";
	
//	public static final String  INSERT_DPW_TRANS ="insert into dpw_trans_burget(port,year,year_budget,month_budget,MM,month,dis_laden_20,dis_empty_20,dis_laden_40,dis_empty_40 "+
//" ,load_laden_20,load_empty_20,load_laden_40,load_empty_40,moves,budget,acutal_budget,created_by,created_dt) "+
//" values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now())";
	
	public static final String  INSERT_DPW_TRANS ="insert into dpw_trans_burget(port,year,year_budget,month_budget,MM,month,dis_laden_20,dis_empty_20,dis_laden_40,dis_empty_40 "
			+ " ,load_laden_20,load_empty_20,load_laden_40,load_empty_40,con_dis_laden_load_laden_20,con_dis_laden_load_laden_40,con_dis_empty_load_empty_20,con_dis_empty_load_empty__40,"
			+ " moves,budget,acutal_budget,cumulative_moves,pending_target,from_date,to_date,created_by,created_dt) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy'),?,now())";
	
	public static final String  DELETE_DPW_TRANS ="delete from dpw_trans_burget where port =? and year=? and mm=?::int";
	

	
//	public static final String GET_DPW_TRANS=" select port,year,month,MM,dis_laden_20,dis_laden_40,dis_empty_20,dis_empty_40 "+
//" ,load_laden_20,load_laden_40,load_empty_20,load_empty_40,moves,budget,cumulative_moves,pending_target,acutal_budget,year_budget,month_budget,to_char(from_date,'dd/mm/yyyy') from_date,to_char(to_date,'dd/mm/yyyy') to_date from dpw_trans_burget where port =? and from_date >=to_date(?,'dd-mm-yyyy') order by MM asc ";
	
//	public static final String GET_DPW_TRANS=" select port,year,month,MM,dis_laden_20,dis_laden_40,dis_empty_20,dis_empty_40 "+
//" ,load_laden_20,load_laden_40,load_empty_20,load_empty_40,moves,budget,cumulative_moves,pending_target,acutal_budget,year_budget,month_budget,to_char(from_date,'dd/mm/yyyy') from_date,to_char(to_date,'dd/mm/yyyy') to_date from dpw_trans_burget where port =? and (from_date <= TO_DATE(?, 'dd/mm/yyyy') AND to_date >= TO_DATE(?, 'dd/mm/yyyy')) order by MM asc ";

	
	public static final String GET_DPW_TRANS="select port,year,month,  row_number() over (order by year,EXTRACT(MONTH FROM TO_DATE(month, 'MON-YYYY'))) AS seq,mm,dis_laden_20,dis_laden_40,dis_empty_20,dis_empty_40, "
			+ " load_laden_20,load_laden_40,load_empty_20,load_empty_40,moves,budget,cumulative_moves,pending_target,acutal_budget,year_budget,month_budget, "
			+ " to_char(from_date,'dd/mm/yyyy') from_date,to_char(to_date,'dd/mm/yyyy') to_date "
			+ " from dpw_trans_burget where port =?   AND ((CAST(year AS INTEGER) * 12 + CAST(mm AS INTEGER)) BETWEEN (?::int * 12 + ?) AND (?::int * 12 + ? + 12)) ";
	
	public static final String GET_DPW_TOTAL=" select sum(dis_laden_20) dis_laden_20,sum(dis_laden_40) dis_laden_40,sum(dis_empty_20) dis_empty_20,sum(dis_empty_40) dis_empty_40 "+
" ,sum(load_laden_20) load_laden_20,sum(load_laden_40) load_laden_40,sum(load_empty_20) load_empty_20,sum(load_empty_40) load_empty_40,sum(moves) moves,sum(budget) budget,sum(acutal_budget) acutal_budget  from dpw_trans_burget where port =? and year=?   ";
	
	
	public static final String GET_UNASSIGNED="select TRANS_DISCHARGE_LOAD.CONTAINER_NO||TRANS_DISCHARGE_LOAD.CHECK_DIGIT as CONTAINER_NO,TRANS_DISCHARGE_LOAD.AGENT_VOYAGE_NUMBER,TRANS_DISCHARGE_LOAD.CURR_VOYAGE,simcompanyname(TRANS_DISCHARGE_LOAD.mlo) customer,TRANS_DISCHARGE_LOAD.ORIGIN_PORT,TRANS_DISCHARGE_LOAD.POT1,TRANS_DISCHARGE_LOAD.distination_port as FPOD ,booking_request_detail.created_by,brdft.created_by created_byft "
			+ " from TRANS_DISCHARGE_LOAD join booking_request_detail  on  TRANS_DISCHARGE_LOAD.BOOK_DTL_ID=booking_request_detail.BOOK_DTL_ID join transhipment_request_detail trd on trd.transhipment_dtl_id=booking_request_detail.transhipment_dtl_id join booking_request_detail brdft on brdft.BOOK_DTL_ID=trd.booking_req_dtl_id  "
			+ " where  booking_request_detail.BOOK_DTL_ID=? ";
	
	public static final String GET_UNASSIGNED_NON_TBL ="select smd.CONTAINER_NO  as CONTAINER_NO, brd.ex_voyage AGENT_VOYAGE_NUMBER, brh.voyage_no CURR_VOYAGE,  smd.mlo_shrt_name  customer, trd.pol ORIGIN_PORT, brd.pol POT1, brd.fpod FPOD ,brd.created_by, brdft.created_by created_byft "
			+ " from  booking_request_detail brd join slot_msg_dtl smd on  smd.BOOK_DTL_ID=brd.BOOK_DTL_ID join booking_request_header brh on brh.book_req_id =brd.book_req_id join transhipment_request_detail trd on trd.transhipment_dtl_id=brd.transhipment_dtl_id join booking_request_detail brdft on brdft.BOOK_DTL_ID=trd.booking_req_dtl_id  "
			+ " where  brd.BOOK_DTL_ID= ? ";

	public static final String EMP_EMAIL_ID = " select string_agg(trim(email_id),',') from employee_master where    emp_id in( select unnest( string_to_array(?, ',') ) )";

	public static final String UPDATE_DPW_TRANS_NEW = " update dpw_trans_burget set dis_laden_20=?,dis_empty_20=?,dis_laden_40=?,dis_empty_40=?,load_laden_20=?,load_empty_20=?,load_laden_40=?,load_empty_40=?,moves=?,modified_by=?,modified_dt=now() where port =? and year=? and mm=?::int ";

	public static final String UPDATE_DPW_TRANS = " update dpw_trans_burget set year_budget=?,month_budget=?,dis_laden_20=?,dis_empty_20=?,dis_laden_40=?,dis_empty_40=?, "
			+ " load_laden_20=?,load_empty_20=?,load_laden_40=?,load_empty_40=?,con_dis_laden_load_laden_20=?,con_dis_laden_load_laden_40=?,con_dis_empty_load_empty_20=?,"
			+ " con_dis_empty_load_empty__40=?,moves=?,budget=?,acutal_budget=?,cumulative_moves=?,pending_target=?,modified_by=?,modified_dt=now() "
			+ " where port =? and year=? and mm=?::int ";
			

}
