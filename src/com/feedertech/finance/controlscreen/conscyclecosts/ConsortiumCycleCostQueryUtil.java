package com.feedertech.finance.controlscreen.conscyclecosts;

public class ConsortiumCycleCostQueryUtil {
	
	
	public static String INSERT_HDR="insert into cycle_cost (narration,service,cycle_number,commenceMent,allocateddt,charterhire,bunker,portcharges,mainvoyage,created_by,created_dt,save_status,allocated_status) values(?,?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,?,now(),?,?)";
	
	public static String INSERT_DTL="insert into cycle_cost_dtl (cycle_number,vessel_optr,vessel,voyage,percentage)	values(?,?,?,?,? )";
	
	public static String CHECK_CYCLE="select count(*) from cycle_cost where cycle_number=? ";
	
	public static String GET_HDR="select service,cycle_number as number,to_char(commenceMent,'dd/mm/yyyy') commenceMent,to_char(allocateddt,'dd/mm/yyyy') allocatedDt,charterhire,bunker,portcharges,"
			+ "mainvoyage,created_by,created_dt,save_status savestatus,allocated_status allocationstatus,journal_no as jounalNo from cycle_cost";
	 
	
	public static String EDIT_HDR="select narration,service,cycle_number as number,to_char(commenceMent,'dd/mm/yyyy') commenceMent,to_char(allocateddt,'dd/mm/yyyy') allocatedDt,charterhire,bunker,portcharges,"
			+ "mainvoyage,created_by,created_dt,save_status savestatus,allocated_status allocationstatus,journal_no as jounalNo from cycle_cost where cycle_number=? ";
	
	public static String EDIT_DTL="select vessel_optr as vesselOptr,vessel,voyage,percentage from cycle_cost_dtl where cycle_number=?";
	 
	
	public static String UPDATE_HDR="update cycle_cost set narration = ?,service=?,cycle_number=?,commenceMent=to_date(?,'dd/mm/yyyy'),allocateddt=to_date(?,'dd/mm/yyyy'),charterhire=?,bunker=?,portcharges=?,mainvoyage=?,created_by=?,created_dt=now(),save_status=?,allocated_status=? where cycle_number=?";
			 
	
	public static String  UPDATE_DTL="update cycle_cost_dtl set  cycle_number=?,vessel_optr=?,vessel=?,voyage=?,percentage=? where cycle_number=? and vessel_optr =?";
	
	public static String   sDeleteData = "delete from cycle_cost where cycle_number = ?";
	
	public static String sDeleteDataDtl = "delete from cycle_cost_dtl where cycle_number = ? ";
	
	public static String ADD_CYCLE_COST_HEADER =  "update  cycle_cost  set journal_no = ? where cycle_number = ?";

}
