package com.feedertech.salesmktg.bkgreport;

public class BookingReportQueryUtil {

	
	public final static String GET_PORT_DETAILS ="select port_Sequence as portSeq,from_port_id as port,to_char(eta,'dd/MM/yyyy') as eta from voyage_port where voyage_id = ? order by port_Sequence";
	
	public final static String GET_ROB_PORT_DETAILS="select port_Sequence as portSeq,from_port_id as port,to_char(eta,'dd/MM/yyyy') as eta from voyage_port where voyage_id IN(select PRE_VOYAGE from voyage where voyage_id=?) order by port_Sequence";
	
	public final static String GET_ROB_Voyage_DETAILS="select PRE_VOYAGE from voyage where voyage_id=?";	
	
	
	public final static String GET_TOTAL_TEUS_WEIGHT=" SELECT COALESCE(sum(total_tues),0) as teus,COALESCE(sum(weight),0) as weight,pol as pol,polseq as portSeq,pod as pod,podseq as podSeq FROM BOOKING_REQUEST_HEADER brh inner join BOOKING_REQUEST_DETAIL brd on brh.book_req_id=brd.book_req_id " 
										+ " where voyage_no= ? group by pol,polseq,pod,podseq order by polseq";
	
	
	public final static String GET_TOTAL_TEUS_WEIGHT_POD="SELECT COALESCE(sum(total_tues),0) as teus,COALESCE(sum(weight),0) as weight,pod,podseq as podSeq FROM BOOKING_REQUEST_HEADER brh " 
			+"	inner join BOOKING_REQUEST_DETAIL brd on brh.book_req_id=brd.book_req_id  "
			+"	where voyage_no=?  group by  pod,podseq order by podseq "; 
	
	
	public final static String GET_CONTAINER_DETAILS=" SELECT pol,polseq AS portSeq,sum(m20) as m20,sum(m40) as m40,sum(m45) as m45, "
							+ " (sum(d20) + sum(r20) + sum(oog20) + sum(ri20) + sum(flexi_20) + sum(IM51_20) ) as laden20, "
							+ " (sum(d40) + sum(r40) + sum(oog40) + sum(ri40) + sum(flexi_40)  + sum(IM51_40)) as laden40, "
							+ " sum(d45) as laden45,sum(oog20) as oog20,sum(oog40) as oog40, "
							+ " sum(oog_slot_loss) as oogsl, "
							+ " sum(weight) as weight , SUM(total_tues) AS teus, sum(weight)/SUM(total_tues) AS avgWgt, "
							+ " (sum(m20) + sum(m40)  + sum(m45) + sum(d20) + sum(d40) + sum(d45) + sum(r20) + sum(r40) + sum(oog20) "
							+ " + sum(oog40) + sum(ri20) + sum(ri40) + sum(flexi_20) + sum(flexi_40) + sum(IM51_20) + sum(IM51_40)) as totMoves "
							+ " FROM BOOKING_REQUEST_HEADER brh inner join BOOKING_REQUEST_DETAIL brd on brh.book_req_id=brd.book_req_id " 
							+ " where voyage_no= ? group by pol,polseq order by polseq ";  
	
//	public final static String GET_MLO_LIST="SELECT DISTINCT MLO,GET_COMPANY(MLO) AS MLO_NAME FROM BOOKING_REQUEST_HEADER brh inner join BOOKING_REQUEST_DETAIL brd on brh.book_req_id=brd.book_req_id where voyage_no= ?  ORDER BY MLO LIMIT 15";

	public static final String GET_TOTAL_TEUS_WEIGHT_MLO = "SELECT COALESCE(sum(total_tues),0) as teus,COALESCE(sum(weight),0) as weight,pol as pol,polseq as portSeq,pod as pod,podseq as podSeq,MLO as mlo,get_company(mlo) as mloName " 
					+" FROM BOOKING_REQUEST_HEADER brh inner join BOOKING_REQUEST_DETAIL brd on brh.book_req_id=brd.book_req_id " 
					+" where voyage_no= ? group by pol,polseq,pod,podseq,MLO order by polseq";
	
	public final static String GET_TOTAL_TEUS_WEIGHT_POD_MLO="SELECT COALESCE(sum(total_tues),0) as teus,COALESCE(sum(weight),0) as weight,trim(pod) as pod,podseq as podSeq,trim(MLO) as mlo,get_company(mlo) as mloName FROM BOOKING_REQUEST_HEADER brh "  
					+" inner join BOOKING_REQUEST_DETAIL brd on brh.book_req_id=brd.book_req_id "  
					+" Where voyage_no= ?  group by  pod,podseq,MLO order by podseq "; 

	public static final String GET_CONTAINER_DETAILS_MLO = " SELECT pol,polseq AS portSeq,sum(m20) as m20,sum(m40) as m40,sum(m45) as m45, " 
			+ " (sum(d20) + sum(r20) + sum(oog20) + sum(ri20) + sum(flexi_20) + sum(IM51_20) ) as laden20, "
			+ " (sum(d40) + sum(r40) + sum(oog40) + sum(ri40) + sum(flexi_40)  + sum(IM51_40)) as laden40, " 
			+ " sum(d45) as laden45,sum(oog20) as oog20,sum(oog40) as oog40, " 
			+ " sum(oog_slot_loss) as oogsl, "
			+ " sum(weight) as weight , SUM(total_tues) AS teus, sum(weight)/SUM(total_tues) AS avgWgt, "
			+ " (sum(m20) + sum(m40)  + sum(m45) + sum(d20) + sum(d40) + sum(d45) + sum(r20) + sum(r40) + sum(oog20) "
			+ " + sum(oog40) + sum(ri20) + sum(ri40) + sum(flexi_20) + sum(flexi_40) + sum(IM51_20) + sum(IM51_40)) as totMoves ,MLO as mlo,get_company(mlo) as mloName "
			+ " FROM BOOKING_REQUEST_HEADER brh inner join BOOKING_REQUEST_DETAIL brd on brh.book_req_id=brd.book_req_id "  
			+ " where voyage_no= ? group by pol,polseq,MLO order by polseq ";
	
	public static final String GET_VOYAGE_ALLOCATION="select  COALESCE(sum(total_tues),0) as teus,COALESCE(sum(weight),0) as weight from voyage_service_allocation where voyage_id =? and pol=? and alloc_type='V'"; 
	
	public final static String GET_MLO_LIST="select * from ( "
										+" with t as ( "
										+" SELECT DISTINCT MLO,GET_COMPANY(MLO) AS MLO_NAME FROM BOOKING_REQUEST_HEADER brh " 
										+" inner join BOOKING_REQUEST_DETAIL brd on brh.book_req_id=brd.book_req_id where voyage_no= ? "
										+" ) "
										+" select row_number() over (ORDER BY mlo_name) as rownum,mlo ,mlo_name from t ) temp where temp.rownum >=? and temp.rownum <= ?"; 
	public final static String GET_MLO_COUNT="with t as ( "
							+" SELECT DISTINCT MLO FROM BOOKING_REQUEST_HEADER brh inner join BOOKING_REQUEST_DETAIL brd on brh.book_req_id=brd.book_req_id "
							+" where voyage_no= ? ) "
							+" select count(*) from t ";
	
	/*
	public final static String GET_TOTA_TEUS_WEIGHT =" SELECT COALESCE(sum(total_tues),0) as teus,COALESCE(sum(weight),0) as weight FROM BOOKING_REQUEST_HEADER brh "
												+ "	inner join BOOKING_REQUEST_DETAIL brd on brh.book_req_id=brd.book_req_id " 
												+ "	where voyage_no=? and pol=? and polseq=? and pod=? and podseq= ? ";*/
	
	/*public final static String GET_TOTAl_TEUS_WEIGHT =" SELECT COALESCE(sum(total_tues),0) as teus,COALESCE(sum(weight),0) as weight FROM BOOKING_REQUEST_HEADER brh "
			+ "	inner join BOOKING_REQUEST_DETAIL brd on brh.book_req_id=brd.book_req_id " 
			+ "	where voyage_no=?  and pod=? and podseq= ? ";*/
}


