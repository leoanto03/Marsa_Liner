package com.feedertech.mis.utilization;

public class UtilizationQueryUtil {

//	public static final String SELECT_LOADING_VESSEL_LIST = "select vessel_code as id, vessel_code || ' - ' || vessel_name as text from( "
//			+ "select distinct ve.vessel_code, ve.vessel_name, count(ls.voyage_id) as voy_count from (select distinct ls.voyage_id from loading_summary ls " 
//			+ "where ls.sailing_dt between (now()-interval '90 days')::date and now()::date) ls "
//			+ "inner join voyage v on v.voyage_id = ls.voyage_id "
//			+ "inner join vessel_master ve on ve.vessel_code = v.vessel_id "
//			+ "inner join vessel_service_master vsm on vsm.vessel_code = v.vessel_id "
//			+ "where vessel_capacity >0 or total_capacity > 0  " 
//			+ "group by ve.vessel_code) as t where t.voy_count>5 "
//			+ "order by vessel_name "; 
	
	public static final String SELECT_LOADING_VESSEL_LIST = "select vessel_code as id, vessel_code || ' - ' || vessel_name as text from( " 
			+ " select distinct ve.vessel_code, ve.vessel_name, count(ls.voyage_id) as voy_count from (select distinct ls.voyage_id from loading_summary ls " 
			+ " where ls.sailing_dt::date <= now()::date) ls  "
			+ " inner join voyage v on v.voyage_id = ls.voyage_id " 
			+ " inner join vessel_master ve on ve.vessel_code = v.vessel_id " 
			+ " inner join vessel_service_master vsm on vsm.vessel_code = v.vessel_id " 
			+ " group by ve.vessel_code) as t   "
			+ " order by vessel_name ";
			
	public static final String SELECT_LOADING_VESSEL_VOYAGE_LIST = "select distinct v.voyage_id voyage,ve.vessel_capacity,net_reg_ton as vesselWeight from loading_summary ls "
			+ "inner join voyage v on v.voyage_id = ls.voyage_id "
			+ "inner join vessel_master ve on ve.vessel_code = v.vessel_id "
			+ "where ls.sailing_dt <= now() and ve.vessel_code = ? order by v.voyage_id desc ";// limit 12";
	
	public static final String SELECT_LOADING_VESSEL_VOYAGE_LIST_with_sector = "select distinct v.voyage_id voyage,ve.vessel_capacity,net_reg_ton as vesselWeight from loading_summary ls "
			+ "inner join voyage v on v.voyage_id = ls.voyage_id "
			+ "inner join vessel_master ve on ve.vessel_code = v.vessel_id "
			+ "where ls.sailing_dt <= now() and ve.vessel_code = ? and v.sector_id = ? order by v.voyage_id desc ";
	
	public static final String SELECT_PORT_LIST="select vp.from_port_id pol,vp.port_sequence portSequence,COALESCE(vwpr.revenue,0)as revenue,COALESCE(vwpr.cost,0) as cost,(COALESCE(vwpr.revenue,0) -COALESCE(vwpr.cost,0) ) as PandL from " 
	        + " voyage_port vp inner join vw_wpr_performance_sailing_report_test_pol_wise vwpr on vp.port_sequence::text = vwpr.port_sequence and vp.voyage_id=vwpr.voyage_no " 
			 + " where vp.voyage_id=? AND vp.is_next_voyage !='Y' order by portSequence";
	
	public static final String SELECT_PORT_LIST_NEW="select vp.from_port_id pol,vp.port_sequence portSequence,COALESCE(vwpr.revenue,0)as revenue,COALESCE(vwpr.cost,0) as cost,(COALESCE(vwpr.revenue,0) -COALESCE(vwpr.cost,0) ) as PandL from " 
	        + " voyage_port vp inner join vw_wpr_performance_sailing_report_test_pol_wise(?) vwpr on vp.port_sequence::text = vwpr.port_sequence and vp.voyage_id=vwpr.voyage_no " 
			 + " where vp.is_next_voyage !='Y' order by portSequence";
	
	public static final String GET_COB(String slotId){
		String sqlQuery =null;
		if(slotId.equals("0")){
			sqlQuery= " with x as ("
					+ "select sum(no_of_teus) t1, sum(total_weight) w1 from loading_summary where voyage_id =? and  pol in(select from_port_id from voyage_port where voyage_id=? and port_sequence <=?  and port_sequence::int <= ?  AND is_next_voyage !='Y')  and port_sequence::int <= ? "
					+ "),y as("
					+ "select sum(no_of_teus) t2, sum(total_weight) w2 from loading_summary where voyage_id =? and  pod in(select from_port_id from voyage_port where voyage_id=? and port_sequence <=? AND is_next_voyage !='Y' ) and pod_seq::int <= ? )"
					+ "select coalesce(coalesce(x.t1,0)-coalesce(y.t2,0),0) as count, round(coalesce(coalesce(x.w1,0)-coalesce(y.w2,0),0),3) as weight from x,y";
		}else{
			if(!slotId.contains(",") && !slotId.contains("'")) {
			sqlQuery= " with x as ("
					+ "select sum(no_of_teus) t1, sum(total_weight) w1 from loading_summary where slot_code= '"+slotId+"' and voyage_id =? and  pol in(select from_port_id from voyage_port where voyage_id=? and port_sequence <=?  and port_sequence::int <= ?  AND is_next_voyage !='Y')  and port_sequence::int <= ? "
					+ "),y as("
					+ "select sum(no_of_teus) t2, sum(total_weight) w2 from loading_summary where  slot_code='"+slotId+"' and voyage_id =? and  pod in(select from_port_id from voyage_port where voyage_id=? and port_sequence <=? AND is_next_voyage !='Y' ) and pod_seq::int <= ? )"
					+ "select coalesce(coalesce(x.t1,0)-coalesce(y.t2,0),0) as count, round(coalesce(coalesce(x.w1,0)-coalesce(y.w2,0),0),3) as weight from x,y";
			} else {
				sqlQuery= " with x as ("
						+ "select sum(no_of_teus) t1, sum(total_weight) w1 from loading_summary where slot_code in ("+slotId+") and voyage_id =? and  pol in(select from_port_id from voyage_port where voyage_id=? and port_sequence <=?  and port_sequence::int <= ?  AND is_next_voyage !='Y')  and port_sequence::int <= ? "
						+ "),y as("
						+ "select sum(no_of_teus) t2, sum(total_weight) w2 from loading_summary where  slot_code in ("+slotId+") and voyage_id =? and  pod in(select from_port_id from voyage_port where voyage_id=? and port_sequence <=? AND is_next_voyage !='Y' ) and pod_seq::int <= ? )"
						+ "select coalesce(coalesce(x.t1,0)-coalesce(y.t2,0),0) as count, round(coalesce(coalesce(x.w1,0)-coalesce(y.w2,0),0),3) as weight from x,y";
			}
		}
		
		
		return sqlQuery;
	}
			
	
	public static final String GET_ROB_EACH_VOYAGE(String voyage,String port,String slot){
		String 	sqlQuery="";
		if(port == null){
			sqlQuery="with robVoyageWthPort as ( "
					+"	select voyage_id,port_sequence,from_port_id from voyage_port where voyage_id in ( "
					+"  select pre_voyage from voyage where voyage_id = '"+voyage+"'  and pre_voyage is not null) and is_next_voyage='Y') "
					+"  select SUM((COALESCE(lo.OOG_SLOT_LOSS,0) + COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20, 0) + COALESCE(lo.OOG20, 0) + COALESCE(lo.RI20, 0) + COALESCE(lo.FLEXI_20, 0) + COALESCE(lo.IMCO_20, 0))) + " 
					+"	2 * (SUM((COALESCE(lo.M40, 0) + COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40, 0) + COALESCE(lo.OOG40, 0) + COALESCE(lo.RI40, 0) + COALESCE(lo.FLEXI_40, 0) + "
					+"	COALESCE(lo.IMCO_40, 0)))) AS totalRob ,SUM(lo.total_WEIGHT)  AS totalRobWeight  "
					+" from loading_summary lo where approved_by is not null and (voyage_id,pod,pod_Seq::int) in (select voyage_id,from_port_id,port_sequence from robVoyageWthPort) ";
			
			if(!slot.contains(",") && !slot.contains("'")) {
			sqlQuery += !slot.equals("0") ?  "and slot_code = '"+slot+"'" :"";
			} else {
				sqlQuery += !slot.equals("0") ?  "and slot_code in ("+slot+")" :"";
			}
		
		}else{
			sqlQuery=" with robVoyageWthPort as ( "
					+"	select voyage_id,port_sequence,from_port_id from voyage_port where voyage_id in ( "
					+"  select pre_voyage from voyage where voyage_id = '"+voyage+"'  and pre_voyage is not null) and from_port_id='"+port+"' and is_next_voyage='Y') "
					+"  select SUM((COALESCE(lo.OOG_SLOT_LOSS,0) + COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20, 0) + COALESCE(lo.OOG20, 0) + COALESCE(lo.RI20, 0) + COALESCE(lo.FLEXI_20, 0) + COALESCE(lo.IMCO_20, 0))) + " 
					+"	2 * (SUM((COALESCE(lo.M40, 0) + COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40, 0) + COALESCE(lo.OOG40, 0) + COALESCE(lo.RI40, 0) + COALESCE(lo.FLEXI_40, 0) + "
					+"	COALESCE(lo.IMCO_40, 0)))) AS totalRob,SUM(lo.total_WEIGHT)  AS totalRobWeight  "
					+" from loading_summary lo where approved_by is not null and (voyage_id,pod,pod_Seq::int) in (select voyage_id,from_port_id,port_sequence from robVoyageWthPort) ";

			if(!slot.contains(",") && !slot.contains("'")) {
				sqlQuery += !slot.equals("0") ?  "and slot_code = '"+slot+"'" :"";
				} else {
					sqlQuery += !slot.equals("0") ?  "and slot_code in ("+slot+")" :"";
				}
			
		}
		return sqlQuery;
	}	
			
	public static final String GET_PORT_MIN_SEQ="Select MIN(port_sequence) from voyage_port where voyage_id = ? and  from_port_id= ? ";
	
	public static final String CHECK_ROB_WISE ="select count(*) from voyage_port where voyage_id in ( " 
			 		+" select pre_voyage from voyage where voyage_id = ?  and pre_voyage is not null)  "
			 		+" and from_port_id = ? and is_next_voyage='Y' ";
	
	public static final String GET_VESSEL_SERVICE_CAPACITY=" with voyTemp as ( "
						+" select vessel_id,sector_id from voyage voy inner join sector_master sm on voy.sector_id=sm.sector_code where voyage_id = ?) "
						+" select total_capacity,total_weight,sector_code from vessel_service_master where (vessel_code,sector_Code) = (select vessel_id,sector_id from voyTemp)";

	public static final String GET_SERVICE_ALLOCATION = "SELECT SA.WEIGHT as slotallocweight,"
			+ " SA.TEUS as slotallocteus,SA.PERCENTAGE AS slotallocpercentage  "
			+ " FROM SERVICE_ALLOCATION SA  inner join vessel_service_master VSM  on SA.service_id=VSM.service_id where vessel_code= ?  and SA.MLO_CODE = ?  and  Alloc_type='V'   AND now()::Date"
			+ " BETWEEN SA.FROM_DATE AND SA.TO_DATE  ";

	public static final String GET_VOYAGE_ALLOCATION = "SELECT VSA.WEIGHT as slotallocweight,  "
			+ " VSA.TOTAL_TUES AS slotallocteus,     VSA.PERCENTAGE AS slotallocpercentage 	"
			+ " FROM VOYAGE_SERVICE_ALLOCATION VSA   WHERE VOYAGE_ID= ? and CUSTOMER_CODE = ? "
			+ " AND now()::Date BETWEEN (VSA.FROM_DATE) AND (VSA.TO_DATE) and upper(VSA.Alloc_type)='V'  ";

	public static final String GET_PORT(String slotId){
		String sqlQuery =null;
		if(slotId.equals("0")){
			sqlQuery= "select SUM((COALESCE(lo.OOG_SLOT_LOSS,0) + COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20, 0) + COALESCE(lo.OOG20, 0) + COALESCE(lo.RI20, 0) + COALESCE(lo.FLEXI_20, 0) + COALESCE(lo.IMCO_20, 0))) + " 
					+"	2 * (SUM((COALESCE(lo.M40, 0) + COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40, 0) + COALESCE(lo.OOG40, 0) + COALESCE(lo.RI40, 0) + COALESCE(lo.FLEXI_40, 0) + "
					+"	COALESCE(lo.IMCO_40, 0)))) AS totalTeus "
					+" from loading_summary lo where approved_by is not null and voyage_id = ? and  pol = ? and port_Sequence::int = ?  ";
		}else{
			
			if(!slotId.contains(",") && !slotId.contains("'")) {
			sqlQuery= "select SUM((COALESCE(lo.OOG_SLOT_LOSS,0) + COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20, 0) + COALESCE(lo.OOG20, 0) + COALESCE(lo.RI20, 0) + COALESCE(lo.FLEXI_20, 0) + COALESCE(lo.IMCO_20, 0))) + " 
					+"	2 * (SUM((COALESCE(lo.M40, 0) + COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40, 0) + COALESCE(lo.OOG40, 0) + COALESCE(lo.RI40, 0) + COALESCE(lo.FLEXI_40, 0) + "
					+"	COALESCE(lo.IMCO_40, 0)))) AS totalTeus "
					+" from loading_summary lo where approved_by is not null and slot_code= '"+slotId+"' and voyage_id = ? and  pol = ? and port_Sequence::int = ?  " ;
			} else {
				sqlQuery= "select SUM((COALESCE(lo.OOG_SLOT_LOSS,0) + COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20, 0) + COALESCE(lo.OOG20, 0) + COALESCE(lo.RI20, 0) + COALESCE(lo.FLEXI_20, 0) + COALESCE(lo.IMCO_20, 0))) + " 
						+"	2 * (SUM((COALESCE(lo.M40, 0) + COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40, 0) + COALESCE(lo.OOG40, 0) + COALESCE(lo.RI40, 0) + COALESCE(lo.FLEXI_40, 0) + "
						+"	COALESCE(lo.IMCO_40, 0)))) AS totalTeus "
						+" from loading_summary lo where approved_by is not null and slot_code in ("+slotId+") and voyage_id = ? and  pol = ? and port_Sequence::int = ?  " ;
			}
		}
		return sqlQuery;
	}
	
	public static final String GET_EW_BOUND(String port) {
		String query = null;
		if(port.equals("POL")) {
			query =" SELECT DISTINCT RIGHT(get_port_iso(pol),3) last_3_port,get_port_iso(pol) port,max(SAILING_DT) SAILING_DT,TO_CHAR(max(SAILING_DT),'DD/mm') sail_dt FROM loading_Summary  WHERE voyage_id= ? and pol not in (select port_code from port_master   where  country_id='C0017') \r\n"
					+ "			 and pod   in (select port_code from port_master   where  country_id='C0017') group by pol ";
		}else {
			query =" SELECT DISTINCT RIGHT(get_port_iso(pol),3) last_3_port,get_port_iso(pol) port,max(SAILING_DT) SAILING_DT,TO_CHAR(max(SAILING_DT),'DD/mm') sail_dt FROM loading_Summary  WHERE voyage_id= ? and pod not in (select port_code from port_master   where  country_id='C0017') \r\n"
					+ "			 and pol   in (select port_code from port_master   where  country_id='C0017') group by pol";
		}
		return query;
	}
	
	public static final String GET_SLOT ="select * from (select distinct get_company(SLOT_CODE) SLOT_NAME,SLOT_CODE from loading_Summary where voyage_id= ?) a order by SLOT_NAME";

	public static final String  GET_LOADING_TEUS(String port) {
		String query = null;
		if(port.equals("POL")) {
			query ="select port ,SLOT_CODE,sum(teus) teus,SUM(ROUND(TOTAL_WEIGHT)) WGT from (select get_port_iso(pol) port,SLOT_CODE,sum(ROUND((COALESCE(oog_slot_loss, 0)+COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) \r\n"
					+ "			+ COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )+2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + \r\n"
					+ "			COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) )) ) teus\r\n"
					+ "			,SUM(ROUND(TOTAL_WEIGHT)) TOTAL_WEIGHT from  loading_Summary where voyage_id= ?  and pod  in (select port_code from port_master   where  country_id='C0017') \r\n"
					+ "			 and pol not in (select port_code from port_master   where  country_id='C0017')  group by SLOT_CODE,get_port_iso(pol)) a group by port ,SLOT_CODE order by port ";
		}else {
			query ="select port ,SLOT_CODE,sum(teus) teus,SUM(ROUND(TOTAL_WEIGHT)) WGT from (select get_port_iso(pol) port,SLOT_CODE,sum(ROUND((COALESCE(oog_slot_loss, 0)+COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) \r\n"
					+ "			+ COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )+2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + \r\n"
					+ "			COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) )) ) teus\r\n"
					+ "		,SUM(ROUND(TOTAL_WEIGHT)) TOTAL_WEIGHT	 from  loading_Summary where voyage_id= ?  and pod not in (select port_code from port_master   where  country_id='C0017') \r\n"
					+ "			 and pol in (select port_code from port_master   where  country_id='C0017')  group by SLOT_CODE,get_port_iso(pol)) a group by port ,SLOT_CODE order by port ";
		}
		return query;
	}
	public static final String  GET_NHS_LOADING_TEUS(String port) {
		String query = null;
		if(port.equals("POL")) {
			query ="select SLOT_CODE,sum(teus) teus,SUM(ROUND(TOTAL_WEIGHT)) WGT from (select SLOT_CODE,sum(ROUND((COALESCE(oog_slot_loss, 0)+COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) \r\n"
					+ "			+ COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )+2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + "
					+ "			COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) )) ) teus\r\n"
					+ "			,SUM(ROUND(TOTAL_WEIGHT)) TOTAL_WEIGHT from  loading_Summary where voyage_id= ?  and pod  in (select port_code from port_master   where  country_id='C0017') "
					+ "			 and pol not in (select port_code from port_master   where  country_id='C0017') and get_port_iso(pod) ='INNSA'  group by SLOT_CODE) a group by SLOT_CODE  ";
		}else {
			query ="select SLOT_CODE,sum(teus) teus,SUM(ROUND(TOTAL_WEIGHT)) WGT from (select SLOT_CODE,sum(ROUND((COALESCE(oog_slot_loss, 0)+COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) \r\n"
					+ "			+ COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )+2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + "
					+ "			COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) )) ) teus\r\n"
					+ "		,SUM(ROUND(TOTAL_WEIGHT)) TOTAL_WEIGHT	 from  loading_Summary where voyage_id= ?  and pod not in (select port_code from port_master   where  country_id='C0017') "
					+ "			 and pol in (select port_code from port_master   where  country_id='C0017') and get_port_iso(pol) ='INNSA' group by SLOT_CODE) a group by SLOT_CODE ";
		}
		return query;
	}
	
	public static final String GET_VOYAGE_DESC="select SECTOR_ID || ' - ' || VESSEL_NAME || ' VOY- ' || voyage_id as desc from voyage,vessel_master where vessel_code=vessel_id and voyage_id =?";
	
	public static final String GET_ALLOCATION_SLOT_WISE_DETAILS = "select SUM(COALESCE(TOTAL_TUES,0)) TOTAL_TUES,SUM(COALESCE(Weight,0)) Weight,customer_code  from  VOYAGE_SERVICE_ALLOCATION  where  alloc_type='V' and voyage_id =?";
	
	public static final String GET_SERVICEALLOCATION ="select distinct mlo_code,SUM(COALESCE(nhs_moves,0)) nhs_moves,SUM(COALESCE(teus,0)) teus,SUM(COALESCE(weight,0)) weight,max(created_datetime) from service_allocation where service_id in (select service_id from VESSEL_SERVICE_MASTER where sector_code in (select sector_id from voyage where voyage_id = ?)) and alloc_type ='V' group by mlo_code";
	
	
	public static final String SELECT_LOADING_VESSEL_SECTOR_LIST = "select vessel_code as id, vessel_code || ' - ' || vessel_name as text from( " 
			+ " select distinct ve.vessel_code, ve.vessel_name, count(ls.voyage_id) as voy_count from (select distinct ls.voyage_id from loading_summary ls " 
			+ " where ls.sailing_dt::date <= now()::date) ls  "
			+ " inner join voyage v on v.voyage_id = ls.voyage_id " 
			+ " inner join vessel_master ve on ve.vessel_code = v.vessel_id " 
			+ " inner join vessel_service_master vsm on vsm.vessel_code = v.vessel_id where v.sector_id=?" 
			+ " group by ve.vessel_code) as t   "
			+ " order by vessel_name ";
	
	public static final String SELECT_LOADING_VESSEL_SECTOR_VOYAGE_LIST = "select distinct v.sector_id sectorId,v.voyage_id voyageId,ve.vessel_code vesselCode from loading_summary ls "
			+ "inner join voyage v on v.voyage_id = ls.voyage_id "
			+ "inner join vessel_master ve on ve.vessel_code = v.vessel_id "
			+ "where ls.sailing_dt <= now()  ";

   public static final String GET_JEA_SOH_DATA  = "select get_company(SLOT_CODE) SLOT_CODE,sum(teus) teus,SUM(ROUND(TOTAL_WEIGHT)) WGT, week::int from (select SLOT_CODE,sum(ROUND((COALESCE(oog_slot_loss, 0)+COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) \r\n"
   		+ "								+ COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )+2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0)\r\n"
   		+ "								+COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) )) ) teus\r\n"
   		+ "							,SUM(ROUND(TOTAL_WEIGHT)) TOTAL_WEIGHT,DATE_PART('week',sailing_dt) week	 from  loading_Summary where  get_port_iso(pod) ='OMSOH' and get_port_iso(pol) ='AEJEA' ";
   
   
   public static final String GET_EW_AVERAGE(String port) {
		String query = null;
		if(port.equals("POL")) {
			query =" \r\n"
					+ "select voyage_id,vessel_id,sector_id , MM,M,string_agg( distinct week::varchar,'/') Week,sum(ROUND(case when port ='AEJEA' then  teus else 0 end )) JEA_teus,sum(ROUND(case when port ='AEJEA' then  total_weight else 0 end)) JEA_total_weight\r\n"
					+ ",sum(ROUND(case when port ='OMSOH' then  teus else 0 end )) SOH_teus,sum(ROUND(case when port ='OMSOH' then  total_weight else 0 end)) SOH_total_weight\r\n"
					+ ",sum(ROUND(case when port ='AEKHL' then  teus else 0 end )) KHL_teus,sum(ROUND(case when port ='AEKHL' then  total_weight else 0 end)) KHL_total_weight from \r\n"
					+ "(select ls.voyage_id,v.vessel_id,v.sector_id,get_port_iso(pol) port ,TO_CHAR(sailing_dt,'MON') as MM,TO_CHAR(sailing_dt,'mm') as M,DATE_PART('week',sailing_dt) week,(COALESCE(oog_slot_loss, 0)+COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) \r\n"
					+ "        + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )+2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0)\r\n"
					+ "   	+COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)) teus\r\n"
					+ "   	,TOTAL_WEIGHT TOTAL_WEIGHT from loading_Summary  ls "
					+ "INNER JOIN voyage v on v.voyage_id = ls.voyage_id\r\n"
					+ "where pod  in (select port_code from port_master   where  country_id='C0017') and pol not in (select port_code from port_master   where  country_id='C0017') ) a where sector_id is not null";
					
		}else {
			query =" \r\n"
					+ "select voyage_id,vessel_id,sector_id , MM,M,string_agg( distinct week::varchar,'/') Week,sum(ROUND(case when port ='INMUN' then  teus else 0 end )) MUN_teus,sum(ROUND(case when port ='INMUN' then  total_weight else 0 end)) MUN_total_weight\r\n"
					+ ",sum(ROUND(case when port ='INNSA' then  teus else 0 end )) NHS_teus,sum(ROUND(case when port ='INNSA' then  total_weight else 0 end)) NHS_total_weight\r\n"
					+ ",sum(ROUND(case when port ='HZR' then  teus else 0 end )) HZR_teus,sum(ROUND(case when port ='HZR' then  total_weight else 0 end)) HZR_total_weight from \r\n"
					+ "(select ls.voyage_id,v.vessel_id,v.sector_id,get_port_iso(pol) port ,TO_CHAR(sailing_dt,'MON') as MM,TO_CHAR(sailing_dt,'mm') as M,DATE_PART('week',sailing_dt) week,(COALESCE(oog_slot_loss, 0)+COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) \r\n"
					+ "        + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )+2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0)\r\n"
					+ "   	+COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)) teus\r\n"
					+ "   	,TOTAL_WEIGHT TOTAL_WEIGHT from  loading_Summary ls \r\n"
					+ "INNER JOIN voyage v on v.voyage_id = ls.voyage_id\r\n"
					+ "where pod not in (select port_code from port_master   where  country_id='C0017') and pol in (select port_code from port_master   where  country_id='C0017') ) a where sector_id is not null";
		}
		return query;
	}
   public static final String  GET_NHS_LOADING_WITHOUT_SLOT_TEUS(String port) {
		String query = null;
		if(port.equals("POL")) {
			query ="select sum(teus) teus,SUM(ROUND(TOTAL_WEIGHT)) WGT from (select sum(ROUND((COALESCE(oog_slot_loss, 0)+COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) \r\n"
					+ "			+ COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )+2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + "
					+ "			COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) )) ) teus\r\n"
					+ "			,SUM(ROUND(TOTAL_WEIGHT)) TOTAL_WEIGHT from  loading_Summary where voyage_id= ?  and pod  in (select port_code from port_master   where  country_id='C0017') "
					+ "			 and pol not in (select port_code from port_master   where  country_id='C0017') and get_port_iso(pod) ='INNSA') a  ";
		}else {
			query ="select sum(teus) teus,SUM(ROUND(TOTAL_WEIGHT)) WGT from (select sum(ROUND((COALESCE(oog_slot_loss, 0)+COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) \r\n"
					+ "			+ COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )+2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + "
					+ "			COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) )) ) teus\r\n"
					+ "		,SUM(ROUND(TOTAL_WEIGHT)) TOTAL_WEIGHT	 from  loading_Summary where voyage_id= ?  and pod not in (select port_code from port_master   where  country_id='C0017') "
					+ "			 and pol in (select port_code from port_master   where  country_id='C0017') and get_port_iso(pol) ='INNSA') a  ";
		}
		return query;
	}
}
