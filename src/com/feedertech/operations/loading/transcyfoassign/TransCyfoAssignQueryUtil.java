package com.feedertech.operations.loading.transcyfoassign;

public class TransCyfoAssignQueryUtil {


	public static final String GET_PODSEQ = "select distinct PORT_SEQUENCE ||'-'|| FROM_PORT_ID as text,PORT_SEQUENCE  as id,PORT_SEQUENCE as podSequence, FROM_PORT_ID as pod  from voyage_port  where voyage_id = ? ";
	public static final String GET_POLSEQ = "select distinct PORT_SEQUENCE ||'-'|| FROM_PORT_ID as text,PORT_SEQUENCE as id,PORT_SEQUENCE as polSequence, FROM_PORT_ID as pol  from voyage_port  where voyage_id = ? ";

	 
	public static final String GET_TRANS_SUMMARY =" SELECT line_code,countcontainer,STACK_USAGE,DIS_LOAD_ID,get_cyfo_tdl_special(DIS_LOAD_ID) as special,SHIPMENT_TERM,MLOSHORTNAME,MLO,ORIGIN_PORT,LOAD_PORT,pot1,pot2,pot3,DISTINATION_PORT, "+
			" LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER,load_vessel,load_rotation,remarks,ITT_changes,CY.BOOK_DTL_ID,payer_id,SIMCOMPANYNAME(sub_slot) subslotname,sub_slot,coalesce((CY.MH40),0) CMH40,coalesce((CY.DH40),0) CDH40,coalesce((CY.RH40),0) CRH40,coalesce((CY.DI20),0) CDI20,coalesce((CY.DI40),0) CDI40,"+
" coalesce((CY.M20),0) CM20,coalesce((CY.M40),0) CM40,coalesce((CY.M45),0) CM45, coalesce((CY.D20),0) CD20,coalesce((CY.D40),0) CD40,coalesce((CY.D45 ),0) CD45,"+
" coalesce((CY.R20),0) CR20,coalesce((CY.R40),0) CR40,"+
" coalesce((CY.OOG20),0) COOG20,coalesce((CY.OOG40),0) COOG40,coalesce((CY.RI20),0) CRI20,coalesce((CY.RI40),0) CRI40,0 CFLEXI_20,0 CFLEXI_40,"+
" coalesce((CY.IMC5120),0) CIMCO_20,coalesce((CY.IMC5140),0) CIMCO_40,CY.weight,CY.exp_arrive_date,rotation_number FROM  vw_cyfo_assign CY"+
 " where  AGENT_VOYAGE_NUMBER is not null and (book_dtl_id is null or coalesce(trim(book_dtl_id),'')='') ";
	
	public static final String GET_TRANS_SUMMARY_cycy =" SELECT line_code,countcontainer,STACK_USAGE,DIS_LOAD_ID,SHIPMENT_TERM,MLOSHORTNAME,MLO,ORIGIN_PORT,LOAD_PORT,pot1,pot2,pot3,DISTINATION_PORT, "+
			" LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER,load_vessel,load_rotation,remarks,ITT_changes,CY.BOOK_DTL_ID,payer_id,SIMCOMPANYNAME(sub_slot) subslotname,sub_slot,coalesce((CY.MH40),0) CMH40,coalesce((CY.DH40),0) CDH40,coalesce((CY.RH40),0) CRH40,coalesce((CY.DI20),0) CDI20,coalesce((CY.DI40),0) CDI40,"+
" coalesce((CY.M20),0) CM20,coalesce((CY.M40),0) CM40,coalesce((CY.M45),0) CM45, coalesce((CY.D20),0) CD20,coalesce((CY.D40),0) CD40,coalesce((CY.D45 ),0) CD45,"+
" coalesce((CY.R20),0) CR20,coalesce((CY.R40),0) CR40,"+
" coalesce((CY.OOG20),0) COOG20,coalesce((CY.OOG40),0) COOG40,coalesce((CY.RI20),0) CRI20,coalesce((CY.RI40),0) CRI40,0 CFLEXI_20,0 CFLEXI_40,"+
" coalesce((CY.IMC5120),0) CIMCO_20,coalesce((CY.IMC5140),0) CIMCO_40,CY.weight,CY.exp_arrive_date,rotation_number FROM  vw_cycy_assign CY"+
 " where  AGENT_VOYAGE_NUMBER is not null and (book_dtl_id is null or coalesce(trim(book_dtl_id),'')='') ";
	
	public static final String GET_TRANS_SUMMARY_cytk =" SELECT line_code,countcontainer,STACK_USAGE,DIS_LOAD_ID,SHIPMENT_TERM,MLOSHORTNAME,MLO,ORIGIN_PORT,LOAD_PORT,pot1,pot2,pot3,DISTINATION_PORT, "+
			" LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER,load_vessel,load_rotation,remarks,ITT_changes,CY.BOOK_DTL_ID,payer_id,SIMCOMPANYNAME(sub_slot) subslotname,sub_slot,coalesce((CY.MH40),0) CMH40,coalesce((CY.DH40),0) CDH40,coalesce((CY.RH40),0) CRH40,coalesce((CY.DI20),0) CDI20,coalesce((CY.DI40),0) CDI40,"+
" coalesce((CY.M20),0) CM20,coalesce((CY.M40),0) CM40,coalesce((CY.M45),0) CM45, coalesce((CY.D20),0) CD20,coalesce((CY.D40),0) CD40,coalesce((CY.D45 ),0) CD45,"+
" coalesce((CY.R20),0) CR20,coalesce((CY.R40),0) CR40,"+
" coalesce((CY.OOG20),0) COOG20,coalesce((CY.OOG40),0) COOG40,coalesce((CY.RI20),0) CRI20,coalesce((CY.RI40),0) CRI40,0 CFLEXI_20,0 CFLEXI_40,"+
" coalesce((CY.IMC5120),0) CIMCO_20,coalesce((CY.IMC5140),0) CIMCO_40,CY.weight,CY.exp_arrive_date,rotation_number FROM  vw_cytk_assign CY"+
 " where  AGENT_VOYAGE_NUMBER is not null and (book_dtl_id is null or coalesce(trim(book_dtl_id),'')='') ";

	public static final String CHECK_BOOKING_COUNT =" select count(*) from ( "+
			" SELECT countcontainer,STACK_USAGE,DIS_LOAD_ID,SHIPMENT_TERM,MLOSHORTNAME,MLO,ORIGIN_PORT,LOAD_PORT,pot1,pot2,pot3,DISTINATION_PORT, "+
			" LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER,load_vessel,load_rotation,remarks,BOOK_DTL_ID,payer_id,SIMCOMPANYNAME(sub_slot) subslotname,sub_slot,coalesce((CY.MH40-coalesce(LO.MH40,0)),0) CMH40,coalesce((CY.DH40-coalesce(LO.DH40,0)),0) CDH40,coalesce((CY.RH40-coalesce(LO.RH40,0)),0) CRH40,coalesce((CY.DI20-coalesce(LO.DI20,0)),0) CDI20,coalesce((CY.DI40-coalesce(LO.DI40,0)),0) CDI40, "+
			" coalesce((CY.M20-coalesce(LO.M20,0)),0) CM20,coalesce((CY.M40-coalesce(LO.M40,0)),0) CM40,coalesce((CY.M45-coalesce(LO.M45,0)),0) CM45, coalesce((CY.D20-coalesce(LO.D20,0)),0) CD20,coalesce((CY.D40-coalesce(LO.D40,0)),0) CD40,coalesce((CY.D45-coalesce(LO.D45,0)),0) CD45, "+
			" coalesce((CY.R20-coalesce(LO.R20,0)),0) CR20,coalesce((CY.R40-coalesce(LO.R40,0)),0) CR40, "+
			" coalesce((CY.OOG20-coalesce(LO.OOG20,0)),0) COOG20,coalesce((CY.OOG40-coalesce(LO.OOG40,0)),0) COOG40,coalesce((CY.RI20-coalesce(LO.RI20,0)),0) CRI20,coalesce((CY.RI40-LO.RI40),0) CRI40,coalesce((LO.FLEXI_20),0) CFLEXI_20,coalesce((LO.FLEXI_40),0) CFLEXI_40, "+
			" coalesce((CY.IMC5120-coalesce(LO.IMCO_20,0)),0) CIMCO_20,coalesce((CY.IMC5140-coalesce(LO.IMCO_40,0)),0) CIMCO_40,coalesce((CY.weight-coalesce(LO.total_weight,0)),0) Cweight FROM  ( ";
			
			
			
public static final String CHECK_BOOKING_COUNT2 =" ,(SELECT coalesce(MH40,0) MH40,coalesce(DH40,0) DH40,coalesce(RH40,0) RH40,coalesce(DI20,0) DI20,coalesce(DI40,0) DI40,coalesce(M20,0) M20, "+
			" coalesce(M40,0) M40,coalesce(M45,0) M45,coalesce(D20,0) D20,coalesce(D40,0) D40,coalesce(D45,0) D45,coalesce(R20,0) R20,coalesce(R40,0) R40, "+
			" coalesce(OOG20,0) OOG20,coalesce(OOG40,0) OOG40,coalesce(RI20,0) RI20,coalesce(RI40,0) RI40,coalesce(FLEXI_20,0) FLEXI_20,coalesce(FLEXI_40,0) FLEXI_40, "+
			" coalesce(IM51_20,0) IMCO_20,coalesce(IM51_40,0) IMCO_40,BOOK_DTL_ID,WEIGHT total_weight FROM BOOKING_REQUEST_DETAIL  where  BOOK_DTL_ID=?) LO ) A "+
			" where  CM20 <=0 and CM40 <=0 and  CM45 <=0 and  CD20 <=0 and  CD40 <=0 and  CD45 <=0 and  CR20 <=0 and  CR40 <=0 and  CRI20 <=0 and  CRI40 <=0  "+
			" and  COOG20 <=0 and  COOG40 <=0  AND CIMCO_20<=0 AND CIMCO_40<=0 ";

	public static final String CHECK_LOADING_APPROVE = "select count(*) countdata from loading_summary where book_dtl_id =? and APPROVED_BY is not null and APPROVED_DT is not null";

	public static final String INSERT_BOOKING_DETAIL = "INSERT INTO BOOKING_REQUEST_DETAIL "
			+ "  (BOOK_DTL_ID,    BOOK_REQ_ID,    POL,    POD,    POLSEQ,    PODSEQ, "
			+ "    FPOD,    TRANSHIPMENT_DTL_ID,    EX_VOYAGE,    MLO,    M20, "
			+ "    M40,    M45,    D20,    D40,    D45,    R20,    R40,    OOG20, "
			+ "    OOG40,    RI20,    RI40,    MH40,    DH40,    RH40,    DI20, " + "    DI40,    MI20,    MI40,    TOTAL_TUES,    OOG_SLOT_LOSS, "
			+ "    REMARKS,    WO_NO,    SHIPPER,       STACK, " + "    IMCHARGE,    INVOICE_TO,    SHIPMENT,    CREATED_BY,    CREATED_DATE, "
			+ "    STATUS,    SLOT,    FLAG,    SUBSLOT,    IS_DPA,    BOOK_REQ_DT, "
			+ "    IM51_20,    SPECIAL,    IM51_40,    FLEXI_20,    FLEXI_40,    WEIGHT " + "  ) " + "  VALUES " + "  ( " + "    ?,?,?,?,?,?, "
			+ "    ?,?,?,?,?, " + "    ?,?,?,?,?,?,?,?, " + "    ?,?,?,?,?,?,?, " + "    ?,?,?,?,?, " + "    ?,?,?,?, " + "    ?,?,?,?,now(), "
			+ "    'B',SIMCOMPANYCODE('MARSALINER'),?,SIMCOMPANYCODE('MARSALINER'),'N',now(), " + "    ?,?,?,?,?,?)";

	public static final String INSERT_TRANS_BOOKING = "INSERT INTO TRANSHIPMENT_REQUEST_DETAIL "
			+ "  ( BOOK_DTL_ID,    BOOK_REQ_ID,    POL,    POT1,    POT2,    POT3,    POT4, "
			+ "    FPOD,    POLSEQ,    TRANSHIPMENT_DTL_ID,        MLO,    M20, "
			+ "    M40,    M45,    D20,    D40,    D45,    R20,    R40,    OOG20,    OOG40, "
			+ "    RI20,    RI40,    MH40,    DH40,    RH40,    DI20,    DI40,    MI20,    MI40, "
			+ "    TOTAL_TUES,    OOG_SLOT_LOSS,    REMARKS,    WO_NO,    SHIPPER,    STACK, "
			+ "    IMCHARGE,    INVOICE_TO,    SHIPMENT,    CREATED_BY,    CREATED_DATE, " + "    STATUS,    SLOT,       POT1_SEQ,     "
			+ "       FLAG01,    FLAG12,    FLAG23,    FLAG34,    FLAG4F, "
			+ "    TOTAL_TRANSACTIONS,    COMPLETED_TRANS,    TRANSHIPMENT_FLAG_COMBO,    BOOKING_REQ_DTL_ID, "
			+ "    IM51_20,    SPECIAL,    IM51_40,    TRANSHIPMENTSELECT, " + "    WEIGHT,      SUB_SLOT " + "  )  VALUES  ( " + "  ?,?,?,?,?,?,?, "
			+ "  ?,?,?,?,?,? " + "  ?,?,?,?,?,?,?,?, " + "  ?,?,?,?,?,?,?,?,?, " + "   ?,?,?,?,?,?," + "  ?,?,?,?,now(), "
			+ "  'T',SIMCOMPANYCODE('MARSALINER'),?,  " + "  1,0,6,6,6, " + "  1,1,'nosplit',?, " + "  ?,?,?,?,?,SIMCOMPANYCODE('MARSALINER') " + "  )";


	public static final String GET_BOOKING_DETAIL= "select distinct BOOKING_REQUEST_HEADER.VESSEL_ID vesselId,BOOKING_REQUEST_HEADER.VOYAGE_no voyageid, "
			+ "			 BOOKING_REQUEST_DETAIL.POL LPOL, "
			+ "			 		 BOOKING_REQUEST_DETAIL.POD LPOD,BOOKING_REQUEST_DETAIL.FPOD LFPOD,BOOKING_REQUEST_DETAIL.MLO,BOOKING_REQUEST_DETAIL.M20,BOOKING_REQUEST_DETAIL.M40, "
			+ "			     BOOKING_REQUEST_DETAIL.M45,BOOKING_REQUEST_DETAIL.D20,BOOKING_REQUEST_DETAIL.D40,BOOKING_REQUEST_DETAIL.D45, "
			+ "			 		BOOKING_REQUEST_DETAIL.DH40,BOOKING_REQUEST_DETAIL.DI20,BOOKING_REQUEST_DETAIL.DI40,BOOKING_REQUEST_DETAIL.R20, "
			+ "			   BOOKING_REQUEST_DETAIL.R40,BOOKING_REQUEST_DETAIL.RH40,BOOKING_REQUEST_DETAIL.RI20,BOOKING_REQUEST_DETAIL.RI40, "
			+ "			 		  BOOKING_REQUEST_DETAIL.MH40,BOOKING_REQUEST_DETAIL.MI20,BOOKING_REQUEST_DETAIL.MI40,BOOKING_REQUEST_DETAIL.OOG20,BOOKING_REQUEST_DETAIL.OOG40, "
			+ "			      m.mlo_short_name mloshort,BOOKING_REQUEST_DETAIL.POLSEQ,BOOKING_REQUEST_DETAIL.IM51_20,BOOKING_REQUEST_DETAIL.IM51_40, "
			+ "			     (BOOKING_REQUEST_DETAIL.M20+BOOKING_REQUEST_DETAIL.D20+BOOKING_REQUEST_DETAIL.R20+BOOKING_REQUEST_DETAIL.RI20+BOOKING_REQUEST_DETAIL.OOG20 +BOOKING_REQUEST_DETAIL.FLEXI_20+BOOKING_REQUEST_DETAIL.IM51_20) tues20, "
			+ "			     (BOOKING_REQUEST_DETAIL.D40+BOOKING_REQUEST_DETAIL.D45+BOOKING_REQUEST_DETAIL.R40+BOOKING_REQUEST_DETAIL.RI40+BOOKING_REQUEST_DETAIL.M40+BOOKING_REQUEST_DETAIL.M45+BOOKING_REQUEST_DETAIL.OOG40+BOOKING_REQUEST_DETAIL.FLEXI_40+BOOKING_REQUEST_DETAIL.IM51_40) as  teus40, "
			+ "			     (BOOKING_REQUEST_DETAIL.M20+BOOKING_REQUEST_DETAIL.D20+BOOKING_REQUEST_DETAIL.R20+BOOKING_REQUEST_DETAIL.RI20+BOOKING_REQUEST_DETAIL.OOG20+BOOKING_REQUEST_DETAIL.FLEXI_20+BOOKING_REQUEST_DETAIL.IM51_20)+2*(BOOKING_REQUEST_DETAIL.D40+BOOKING_REQUEST_DETAIL.D45 "
			+ "			 		   +BOOKING_REQUEST_DETAIL.R40+BOOKING_REQUEST_DETAIL.RI40+BOOKING_REQUEST_DETAIL.M40+BOOKING_REQUEST_DETAIL.M45+BOOKING_REQUEST_DETAIL.OOG40+BOOKING_REQUEST_DETAIL.FLEXI_40+BOOKING_REQUEST_DETAIL.IM51_40) as total_teus, "
			+ "			      BOOKING_REQUEST_DETAIL.SLOT,BOOKING_REQUEST_DETAIL.subslot,BOOKING_REQUEST_DETAIL.STACK "
			+ "			 		  from BOOKING_REQUEST_DETAIL "
			+ "			      Inner Join BOOKING_REQUEST_HEADER on BOOKING_REQUEST_HEADER.BOOK_REQ_ID=BOOKING_REQUEST_DETAIL.BOOK_REQ_ID "
			+ "			 		  left join mlo_master m on m.mlo_code=BOOKING_REQUEST_DETAIL.mlo "
			+ "			 		 where BOOKING_REQUEST_DETAIL.BOOK_DTL_ID=? ";
	
	
	public static final String GET_CONTAINER_DETAILS="select * from trans_discharge_load where dis_load_id in ";
	
	public  static final String GET_PAYER="select get_payer_code(?)";
	public  static final String GET_PAYER_NAME="select get_payer_shortname(?)";
	

}
