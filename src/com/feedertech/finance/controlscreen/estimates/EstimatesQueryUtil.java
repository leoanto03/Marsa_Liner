package com.feedertech.finance.controlscreen.estimates;


public class EstimatesQueryUtil {
	
	
	public static final String port_rotation =  "with v as ( " + 
			"select ? ::text as voyage_id " + 
			"),portrot as ( " + 
			"select port_rotation,vw.voyage_id from vw_voayge_port_rotation vw join v on v.voyage_id=vw.voyage_id " + 
			"),prov as ( " + 
			"select v.voyage_id,pfa.bl_no_pr ,(pfa.inv_amount::numeric) as provisionAmt from vw_prov_frt_amt_voyage pfa join v on v.voyage_id=pfa.voyage  " + 
			"union  " + 
			"select sbd.voyage,sbd.bl_no,case when null_or_empty(ch.creditnote_no)=true then -1*sh.total else 0 end  from singleinvoice_bl_dtl sbd join v on v.voyage_id=sbd.voyage join singleinvoice_hdr sh  on sh.invoice_no=sbd.invoice_no join bill_of_lading_hdr bolh using(bl_no) join loading_summary ls on ls.loading_id =bolh.loading_no left join creditnote_hdr ch on ch.creditnote_invoice_no =sbd.invoice_no where ls.no_of_teus =0   " + 
			"),prov_f as ( " + 
			"select voyage_id,bl_no_pr,sum(provisionAmt::numeric) inv_amount from prov group by voyage_id,bl_no_pr " + 
			")select port_rotation as portRotation,coalesce(sum(inv_amount::numeric)::character varying,'0') as provisionAmt from portrot left join prov_f using(voyage_id) group by port_rotation " + 
			" limit 1";
	
	public static String getFilePath ="select file_path as filePath,file_name as filename  from estimate_file  where estimate_code=? ";
	
	public static String DELETE_ESTIMATE_FILES = "delete from estimate_file where estimate_code = ?";
	
	public static String INSERT_FILES="insert into estimate_file(estimate_code,file_name,file_path) values(?,?,?)";
	
	
	public static final String LASHING_GALEX_CIX_NEW = "select round(bcAmountOpr,2) as bcAmount,round(tcAmountOpr,2) as tcAmount,? as port,? as polSeq from get_lashing_cost(?,?,?) order by  tcAmountOpr desc limit 1";
	
	public static final String GET_OVERTIME_CHARGES1 ="select  case  when ( select count(*) from voyage where voyage_id =? and vessel_optr='MARSALINER')>0 then case when ? in ('SAGT','CICT','JCT')  then 250 else 0 end else 0 end as bcAmount,? as port,? as polSeq";
	
	public static final String GET_OVERTIME_CHARGES ="select  case  when ( select count(*) from voyage where voyage_id =? and vessel_optr='MARSALINER')>0 then case when ? in ('SAGT','CICT','JCT')  then 250 else 0 end else 0 end as bcAmount ";


	/*
	 * public static final String SELECT_ESTIMATES_LIST =
	 * "select distinct e.estimate_code as estimateCode,vm.vessel_name as vesselName,"
	 * +
	 * "e.voyage_code as voyageId,s.sector_name as sectorName, ed.journal_no as jvNo,e.status "
	 * + "from estimates e,estimates_dtl ed,vessel_master vm,sector_master s " +
	 * "where e.vessel_code=vm.vessel_code and s.sector_code=e.sector_code " +
	 * "and ed.estimatecode=e.estimate_code	order by e.estimate_code desc";
	 */
/*	public final static String sgetPortPerformanceNCost = " select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,nvl(to_char(VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy HH24:MI:SS'),'-') as VESSEL_ARRIVED_HARBOUR ,nvl(to_char(BERTHED,'dd/mm/yyyy HH24:MI:SS'),'-')  as BERTHED ,nvl(to_char(to_date(VESSEL_SAILED,'dd/mm/yyyy HH24:MI:SS'),'dd/mm/yyyy HH24:MI:SS'),'-')  as VESSEL_SAILED, "
			+ " nvl(BERTH_NO,0) as BERTH_NO,nvl(STAY_HRS+STAY_HRS_CON,0) as Port_Stay,nvl(vpe.PORT_DUES,0) as PORT_DUES,nvl(A.TOTAL,0) as AGENCY_CHARGES , nvl(vpe.MIS_COST,0) as MIS_COST,nvl(PORT_TARIFF_USD+AGENCY_TARIFF_USD+MIS_COST,0) as total   ,nvl(vdh.TOTAL_MOVES,0) as TOTAL_MOVES,vp.PORT_SEQUENCE  , "
			+ " nvl(hours,0) as hours, nvl(no_of_cranes,0) as no_of_cranes  ,NVL(LOADING_MOVES,0)  AS   LOADING_MOVES ,nvl(AGENCY_TARIFF_USD,0) as AGENCY_TARIFF, nvl(PORT_TARIFF_USD,0) as PORT_TARIFF  from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE=VAH.PORT_SEQUENCE "
			+ " left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence=vdh.PORT_SEQUENCE    left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and    vp.PORT_SEQUENCE=vpe.PORT_SEQUENCE  left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE=r.PORT_SEQUENCE "
			+ " left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE=vv.PORT_SEQ  left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and    vp.PORT_SEQUENCE=A.PORT_SEQUENCE  WHERE  vp.voyage_id= ?   and vp.IS_NEXT_VOYAGE ='N' order by vp.voyage_id,vp.PORT_SEQUENCE asc ";
			
			
*/
/*	public final static String sgetPortPerformanceNCost =  " select  distinct vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod,COALESCE(to_char(VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy HH24:MI:SS'),'-') as VESSEL_ARRIVED_HARBOUR ,COALESCE(to_char(BERTHED,'dd/mm/yyyy HH24:MI:SS'),'-')  as BERTHED ,"
		+" COALESCE(to_char(to_date(VESSEL_SAILED,'dd/mm/yyyy HH24:MI:SS'),'dd/mm/yyyy HH24:MI:SS'),'-')  as VESSEL_SAILED, "  
		+" COALESCE(BERTH_NO,'0') as BERTH_NO,COALESCE(STAY_HRS+STAY_HRS_CON,0) as Port_Stay,COALESCE(vpe.PORT_DUES,0) as PORT_DUES, "
		+" coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES ,COALESCE(vpe.MIS_COST,0) as MIS_COST,COALESCE(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+MIS_COST,0) as total " 
	    +" ,COALESCE(vdh.TOTAL_MOVES,0) as TOTAL_MOVES,vp.PORT_SEQUENCE  , COALESCE(hours,0) as hours,COALESCE(no_of_cranes,0) as no_of_cranes "  
	    +" ,COALESCE(LOADING_MOVES,0)  AS   LOADING_MOVES ,COALESCE(AGENCY_TARIFF_USD,0) as AGENCY_TARIFF,COALESCE(PORT_TARIFF_USD,0) as PORT_TARIFF  from voyage_port vp " 
	    +" left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE::int=VAH.PORT_SEQUENCE::int "
	    +" left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence::int=vdh.PORT_SEQUENCE::int "
	    +" left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and    vp.PORT_SEQUENCE=vpe.PORT_SEQUENCE "  
	    +" left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE::int=r.PORT_SEQUENCE::int "
	    +" left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE=vv.PORT_SEQ " 
	    +" left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and    vp.PORT_SEQUENCE::int=A.PORT_SEQUENCE::int "  
	    +"  left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
	    +" WHERE  vp.voyage_id= ?  "
	    +" and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null) and vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer order by vp.voyage_id,vp.PORT_SEQUENCE asc";*/  
	
	//select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty),0) as thccost  from cal_thc_cost_optz(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)
	
	public final static String sgetPortPerformanceNCost = "select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod, "
			+ "coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
			+ "coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+ "coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ " (select round(bcAmountOpr,2) as ipaStevedoringcost from get_IPA_stevedoring_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text) order by  tcAmountOpr desc limit 1) as ipaStevedoringcost, "
			+ "(select case when vp.PORT_SEQUENCE::text is not null "
			+ "then (0) " 
			+ "else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost, "
			+ "(select case when vp.PORT_SEQUENCE::text is not null "
			+ "then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost),0) as thccost  from cal_thc_cost_psa_optz(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) else 0 end "
			+ "from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCostPsa, "
			+ "(select distinct sector_id from voyage where voyage_id = vp.voyage_id) as sector_id "
			+ "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "WHERE  vp.voyage_id= ?";
	
	/*public final static String sgetPortPerformanceNCostView =""
			+ "select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod, "
			+ "			coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "			coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
			+ "			coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+ "			coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "			coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ "			(select round(bcAmountOpr,2) as ipaStevedoringcost from get_IPA_stevedoring_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text) order by  tcAmountOpr desc limit 1) as ipaStevedoringcost, "
			+ "			coalesce((select case when vp.PORT_SEQUENCE::text is not null "
			+ "			then (select charges as thccost "
			+ "			from estimates_dtl where voyage_code = vp.voyage_id and costtype = 'THC Cost' and port = FROM_PORT_ID and port_sequence = vp.PORT_SEQUENCE) "
			+ "			else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID "
			+ "			and port_sequence=vp.PORT_SEQUENCE),0) as thcCost, "
			+ "			case when (select count(*) from (select distinct pol_code, pol_seq,voyage_no from outbound_tans_local_dtl union select distinct pol_code, pol_seq ,voyage_no from inbound_tans_local_dtl)t where voyage_no in (vp.voyage_id) and pol_code in (FROM_PORT_ID) and pol_seq in (vp.PORT_SEQUENCE)) > 0 then "
			+ "			(select case when vp.PORT_SEQUENCE::text is not null "
			+ "			then (select coalesce(sum(coalesce(cost,0)),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
			+ "			else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) else (select case when vp.PORT_SEQUENCE::text is not null then (select coalesce(sum(coalesce(cost,0)),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
			+ "			else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) end as thcCostPsa, "
			+ "			(select distinct sector_id from voyage where voyage_id = vp.voyage_id) as sector_id "
			+ "			from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "			left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "			left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "			left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "			left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "			left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "			left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "			WHERE  vp.voyage_id= ?";*/
	
	public final static String sgetPortPerformanceNCostView =""
			+ "         select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod, "
			+ "			coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "			coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
			+ "			coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total, "
			+ "			coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE, coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "			coalesce(export_moves+discharge_moves,'0') AS LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ "			(select round(bcAmountOpr,2) as ipaStevedoringcost from get_IPA_stevedoring_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text) order by  tcAmountOpr desc limit 1) as ipaStevedoringcost, "
			+ "			coalesce((select case when vp.PORT_SEQUENCE::text is not null then (select charges as thccost from estimates_dtl "
			+ "         where voyage_code = vp.voyage_id and costtype = 'THC Cost' and port = FROM_PORT_ID and port_sequence = vp.PORT_SEQUENCE) "
			+ "			else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID "
			+ "			and port_sequence=vp.PORT_SEQUENCE),0) as thcCost, 0 as thcCostPsa, "
			+ "			(select distinct sector_id from voyage where voyage_id = vp.voyage_id) as sector_id "
			+ "			from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "			left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "			left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "			left outer join vw_loading_moves(vp.voyage_id) r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "			left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "			left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "			left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "			WHERE  vp.voyage_id= ? ";
	
	public final static String sgetPortPerformanceNCostPSA = "select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod," 
			+" coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+" coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST,"
			+" coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+" coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , " 
			+" coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ " (select case when vp.PORT_SEQUENCE::text is not null "
			+ " then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
			+ " else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost  " 
			+" from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer " 
			+" left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer " 
			+" left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer " 
			+" left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "  
			+" left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer " 
			+" left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer " 
			+" left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "  
			+" WHERE  vp.voyage_id= ? ";
	
	public final static String sgetPortPerformanceNCostPSANew = "select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod," 
			+" coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+" coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST,"
			+" coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+" coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , " 
			+" coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ " (select case when vp.PORT_SEQUENCE::text is not null "
			+ " then (select coalesce(sum(coalesce(cost,0)),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
			+ " else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost  " 
			+" from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer " 
			+" left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer " 
			+" left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer " 
			+" left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "  
			+" left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer " 
			+" left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer " 
			+" left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "  
			+" WHERE  vp.voyage_id= ? ";
	
	public final static String sgetPortPerformanceNCostPSAPHC = "select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod," 
			+" coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+" coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST,"
			+" coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+" coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , " 
			+" coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ " (select case when vp.PORT_SEQUENCE::text is not null "
			+ " then (select coalesce(sum(coalesce(cost,0)),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
			+ " else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost  " 
			+" from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer " 
			+" left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer " 
			+" left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer " 
			+" left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "  
			+" left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer " 
			+" left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer " 
			+" left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "  
			+" WHERE  vp.voyage_id= ? ";
	
	public final static String sgetPortPerformanceNCostNew = "select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod," 
			+" coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+" coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST,"
			+" coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+" coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , " 
			+" coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ " (select case when vp.PORT_SEQUENCE::text is not null "
			+ " then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost),0) as thccost  from cal_thc_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
			+ " else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost  " 
			+" from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer " 
			+" left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer " 
			+" left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer " 
			+" left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "  
			+" left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer " 
			+" left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer " 
			+" left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "  
			+" WHERE  vp.voyage_id= ?  and vp.PORT_SEQUENCE :: integer =?";
	
	
	
/*	public static final String SELECT_ESTIMATES_LIST = " select distinct v.voyage_id as voyageId,v.VESSEL_ID as vesselCode,vm.VESSEL_NAME as vesselName,SECTOR_ID,s.SECTOR_NAME as sectorName,"
			+ "case when flag='T' then 'Third Party' when flag = 'J' then 'Chartered - JV' when flag = 'O' then 'Owned - Chartered out'  when flag = 'C' then 'Chartered - SSF'  when flag = 'S' then 'Owned - SSF' when flag = 'R' then 'Owners Trading' when flag = 'U' then 'Owners - ThirdParty' else '' END  as vesselOwner, vc.voyage,"
			+ "(case  when  vc.voyage is not null then 'Y' else 'N' end) as voyageCostingStatus, "
			+ " e.voyage_code,(case  when  e.voyage_code is not null then 'Y' else 'N' end) as estimatesStatus,e.ESTIMATE_CODE as estimateCode, "
			+ " ed.journal_no as jvNo,ed.journal_no as jvNoList,e.status,(select MAX(maxdate) from unnest(ARRAY[coalesce(e.created_on::date,DATE '0001-01-01'),coalesce(e.modified_on::date,DATE '0001-01-01'),coalesce(e.approved_on::date,DATE '0001-01-01')]) maxdate) as maximumdate from voyage v "
			+ " left join VOYAGE_DETAILS vc on v.voyage_id=vc.voyage "
			+ " left join ESTIMATES e on v.voyage_id=e.voyage_code "
			+ " join vessel_master vm on vm.VESSEL_CODE=v.VESSEL_ID "
			+ " join sector_master s on  s.sector_code=v.SECTOR_ID "
			+ " left join (select estimatecode,array_to_string(array_agg(distinct journal_no), ' ') as journal_no  from estimates_dtl group by estimatecode)   ed on e.estimate_code=ed.estimatecode "
			+ " where (THIRD_PARTY='S' or THIRD_PARTY='T')  order by maximumdate desc";*/
	
	

	/*
	 * Estimate lines posted, for the Status label on the Cost Validation list (display only).
	 * estimates.status (A / PA) is left alone: it is set only when someone approves, so it goes stale as
	 * ports are posted later, but the slot-cost auto-approval schedulers skip every voyage marked 'A'.
	 * Counted lines, as on the Actual Voyage list: port-wise bunker and charter lines with an amount
	 * (charter also counts as posted when it went through voyage-wise) plus the voyage-level insurance
	 * lines with an amount. Joined on e.estimate_code; the list's group by must carry ep.est_lines, ep.est_posted.
	 */
	private static final String ESTIMATE_POSTING_JOIN =
			  " left join (select x.estimatecode, count(*) as est_lines, count(*) filter (where x.posted) as est_posted "
			+ "   from (select d.estimatecode, "
			+ "                (d.is_approved = 'Y' or (d.costtype = 'Port Wise Charter Hire Cost' and coalesce(ch.posted,false))) as posted "
			+ "         from estimates_dtl d "
			+ "         left join (select estimatecode, "
			+ "                           bool_or(round(coalesce(approved_amount,0)::numeric,2) > 0 and journal_no is not null) as posted "
			+ "                    from estimates_dtl where costtype = 'Charter Hire Cost' group by estimatecode) ch "
			+ "                on ch.estimatecode = d.estimatecode "
			+ "         where d.port_sequence > 0 and d.charges > 0 "
			+ "           and d.costtype in ('Port Wise Bunker LSMGO','Port Wise Bunker VLSFO','Port Wise Charter Hire Cost') "
			+ "         union all "
			+ "         select d.estimatecode, d.journal_no is not null "
			+ "         from estimates_dtl d "
			+ "         where d.charges > 0 "
			+ "           and d.costtype in ('Charterers Liability Cover','AWRP','EWRI','KR','LOH','ARMED GUARDS','CREW BONUS')) x "
			+ "   group by x.estimatecode) ep on ep.estimatecode = e.estimate_code ";

	public static final String SELECT_ESTIMATES_LIST = "select distinct v.voyage_id as voyageId,v.VESSEL_ID as vesselCode,vm.VESSEL_NAME as vesselName,case when avt.status='Close' and avt.status is not null then 'Y' else 'N' end as voyageClose, "
			+ "			SECTOR_ID,s.SECTOR_NAME as sectorName, case when v.vsl_operation_flag='T' then 'Third Party' "
			+ "			when v.vsl_operation_flag = 'J' then 'Chartered - JV' when v.vsl_operation_flag = 'O' then "
			+ "			'Owned - Chartered out' when v.vsl_operation_flag = 'C' then 'Chartered - MARSALINER' "
			+ "			when v.vsl_operation_flag = 'S' then 'Owned - MARSALINER' when v.vsl_operation_flag = 'R' "
			+ "			then 'Owners Trading' when v.vsl_operation_flag = 'U' then 'Owners - ThirdParty' "
			+ "			 when v.vsl_operation_flag = 'V' then 'Owned Tonnage' else '' END as vesselOwner, "
			+ "			vc.voyage, (case when vc.voyage is not null then 'Y' else 'N' end) as voyageCostingStatus, "
			+ "			 e.voyage_code,(case when e.voyage_code is not null then 'Y' else 'N' end) as estimatesStatus, "
			+ "			e.ESTIMATE_CODE as estimateCode, array_to_string(array_agg(distinct ed.journal_no ), ' ') as jvNo "
			+ "			,array_to_string(array_agg(distinct ed.journal_no ), ' ') as jvNoList,e.status, "
			+ "                         jvd.jvno as jvCostPostJvNo, ep.est_lines as estLines, ep.est_posted as estPosted, "
			+ "                        (select MAX(maxdate) from unnest(ARRAY[coalesce(e.created_on,timestamp '0001-01-01 01:00:00'),  "
			+ "			coalesce(e.modified_on,timestamp '0001-01-01 01:00:00'),coalesce(e.approved_on,  "
			+ "			timestamp '0001-01-01 01:00:00')]) maxdate) as maximumdate "
			+ " "
			+ "			from voyage v "
			+ "			left join actual_voyage_time avt on avt.voyage_no = v.voyage_id "
			+ "			 "
			+ "			left join VOYAGE_DETAILS vc on v.voyage_id=vc.voyage "
			+ " "
			+ "			left join ESTIMATES e on "
			+ "			v.voyage_id=e.voyage_code join vessel_master vm on vm.VESSEL_CODE=v.VESSEL_ID "
			+ "			 join sector_master s on s.sector_code=v.SECTOR_ID "
			+ " "
			+ "			 left join (select array_to_string(array_agg(distinct journal_no), ' ') as jvno ,journal_voyage from journalvoucher_dtl where journal_narration like "
			+ "			'System JV Cost Allocation -%'  group by journal_voyage)  jvd on journal_voyage=e.voyage_code "
			+ " "
			+ "			 left join "
			+ "			(select distinct estimatecode, unnest(string_to_array(string_agg(journal_no,','), ',')) as journal_no "
			+ "			from (select estimatecode, journal_no as journal_no from estimates_dtl union "
			+ "			select estimatecode, journal_no1 as journal_no from estimates_dtl )t group by t.estimatecode) "
			+ "			ed on e.estimate_code=ed.estimatecode "
			+ ESTIMATE_POSTING_JOIN
			+ "			where "
			+ "			 (v.vsl_operation_flag not like 'T') and (v.vessel_id not in (select mapping_name from "
			+ "			estimates_third_voyages_mapping)) and s.sec_company_code in "
			+ "			(select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = ? and user_id = ?) "
			+ "			group by v.voyage_id,v.VESSEL_ID,vm.VESSEL_NAME,s.SECTOR_NAME,vm.flag,vc.voyage,SECTOR_ID, "
			+ "			e.voyage_code,e.estimate_code,avt.status,jvd.jvno,ep.est_lines,ep.est_posted order by maximumdate desc ";
	

	public static final String SELECT_ESTIMATES_THIRD_PARTY_LIST = "select distinct v.voyage_id as voyageId,v.VESSEL_ID as vesselCode,vm.VESSEL_NAME as vesselName,SECTOR_ID,s.SECTOR_NAME as sectorName,case when avt.status='Close' and avt.status is not null then 'Y' else 'N' end as voyageClose,"
		+" case when v.vsl_operation_flag='T' then 'Third Party' when v.vsl_operation_flag = 'J' then 'Chartered - JV' when v.vsl_operation_flag = 'O' then 'Owned - Chartered out'  when v.vsl_operation_flag = 'C' then 'Chartered - MARSALINER'  when v.vsl_operation_flag = 'S' then 'Owned - MARSALINER' when v.vsl_operation_flag = 'R' then 'Owners Trading' when v.vsl_operation_flag = 'U' then 'Owners - ThirdParty' else '' END  as vesselOwner, vc.voyage, "
		+" (case  when  vc.voyage is not null then 'Y' else 'N' end) as voyageCostingStatus, " 
		+" e.voyage_code,(case  when  e.voyage_code is not null then 'Y' else 'N' end) as estimatesStatus,e.ESTIMATE_CODE as estimateCode, " 
		+" ed.journal_no as jvNo,ed.journal_no as jvNoList,e.status,e.jv_cost_posting_no as jvCostPostJvNo, ep.est_lines as estLines, ep.est_posted as estPosted, "
		+"  (select MAX(maxdate) from unnest(ARRAY[coalesce(e.created_on,timestamp '0001-01-01 01:00:00'),coalesce(e.modified_on,timestamp '0001-01-01 01:00:00'),coalesce(e.approved_on,timestamp '0001-01-01 01:00:00')]) maxdate) as maximumdate from voyage v left join actual_voyage_time avt on avt.voyage_no = v.voyage_id" 
		+" left join VOYAGE_DETAILS vc on v.voyage_id=vc.voyage " 
		+" left join ESTIMATES e on v.voyage_id=e.voyage_code " 
		+" join vessel_master vm on vm.VESSEL_CODE=v.VESSEL_ID " 
		+" join sector_master s on  s.sector_code=v.SECTOR_ID " 
		+" left join (select distinct estimatecode,array_to_string(array_agg(distinct journal_no  ), ' ') as journal_no from (select estimatecode, journal_no as journal_no  from estimates_dtl  union select estimatecode, journal_no1 as journal_no  from estimates_dtl )t group by t.estimatecode) ed     on e.estimate_code=ed.estimatecode "
		+ ESTIMATE_POSTING_JOIN
		+" where (v.vsl_operation_flag='T' or v.vessel_id in (select mapping_name from estimates_third_voyages_mapping)) and s.sec_company_code in (select company_code from VIEW_USER_RIGHTS_FOR_LIST where form_code = ? and user_id = ?) group by  v.voyage_id,vm.VESSEL_NAME,s.SECTOR_NAME,vm.flag,vc.voyage,e.voyage_code,e.estimate_code,ed.journal_no,avt.status,ep.est_lines,ep.est_posted  "
		+" order by maximumdate desc ";
			
			
		//	e.ESTIMATE_CODE desc nulls last, (case  when  vc.voyage is not null then 'Y' else 'N' end) desc,  v.vessel_id,v.voyage_id,e.estimate_code  asc ";
//and flag in('J','S')
	public static final String SELECT_ALL_CURREENCY = "select CURRENCY_CODE as id, CURRENCY_NAME as text from currency_master";

	public static final String SELECT_ALL_COMPANY = "select company_code AS id, company_name as text from company_master where IS_OPERATION='Y' order by company_name";
	public final static String GET_PORT = "select distinct PORT_SEQUENCE||'-'||from_port_id as id,PORT_SEQUENCE||'-'||from_port_id as text,PORT_SEQUENCE from voyage_port,port_master "
			+ " where from_port_id = port_code and voyage_id = ? order by PORT_SEQUENCE";
	/*
	 * public static final String SELECT_ACTIVE_VESSELS = "SELECT " +
	 * "DISTINCT bkr.vessel_id as id, " + "v.VESSEL_NAME as text " + "FROM " +
	 * "booking_request_hdr bkr, " + "vessel_master v " + "WHERE " +
	 * "bkr.vessel_id = v.vessel_code " + "AND vessel_name is not null " +
	 * "ORDER BY " + "v.vessel_name";
	 */
	public static final String SELECT_ACTIVE_VESSELS = "select VESSEL_CODE as id,(VESSEL_MASTER.VESSEL_CODE ||chr(45)||VESSEL_MASTER.VESSEL_NAME) as text from VESSEL_MASTER order by VESSEL_MASTER.VESSEL_NAME";
	public static final String SELECT_VOYAGE_BY_VESSEL_ID = "select VOYAGE_ID as id,VOYAGE_ID as text from voyage where  VESSEL_ID =?  order by VOYAGE_ID";

	public static final String GET_VOYAGE_COSTING = "SELECT case when ed.narration is null or ed.narration = '' then 'CHARTER COST FOR - ' || ? else ed.narration end as charterRemarks, " + 
			"	'REEFER ALLOCATION ALLOCATION COST FOR - ' || ? as reeferAllowanceRemarks,  " + 
			"	round(COALESCE(FO_BUNKER_CONSUMPTION_COST,'0')::numeric,2) as fuelOilCost,round(COALESCE(fovls_bunker_consumption_cost,'0')::numeric,2) + round(COALESCE(gols_bunker_consumption_cost,'0')::numeric,2) as totalBunkerCost, 'FUEL OIL COST FOR - ' || ? as fuelRemarks,  " + 
			"	round(COALESCE(GO_BUNKER_CONSUMPTION_COST,'0')::numeric,2) as gasOilCost,'GAS OIL COST FOR - ' || ? as gastOilRemarks,  " + 
			"	round(COALESCE(fovls_bunker_consumption_cost,'0')::numeric,2) as vlsfoCost,'VLSFO COST FOR - ' || ? as vlsfoRemarks,  " + 
			"	round(COALESCE(gols_bunker_consumption_cost,'0')::numeric,2) as lsmgoCost,'LSMGO COST FOR - ' || ? as lsmgoRemarks,  " + 
			"	round(COALESCE(GO_BUNKER_CONSUMPTION_COST,'0')::numeric,2) as gasOilCost,'GAS OIL COST FOR - ' || ? as gastOilRemarks,  " + 
			"	NET_PORT_COST as portCost,'NET PORT COST FOR - ' || ? as portRemarks,round(COALESCE(cl,0)::numeric,2) as cl,round(COALESCE(awrp,0)::numeric,2) as  awrp,round(COALESCE(ewri,0)::numeric,2) as ewri,  " + 
			"	 round(COALESCE(kr,0)::numeric,2) as kr,round(COALESCE(loh,0)::numeric,2) as loh, " + 
			"	 round(COALESCE(armed_guard_cost,0)::numeric,2) as armed_guard_cost,round(COALESCE(crew_bonus,0)::numeric,2) as crew_bonus, " + 
			"	round(COALESCE(misc_cost,0)::numeric,2) as misc_cost,round(COALESCE(audit_cost,0)::numeric,2) as audit_cost, " + 
			"	 round(COALESCE(terminal_stevedore,0)::numeric,2) as terminal_stevedore, " + 
			"	 round(COALESCE(tally_cost,0)::numeric,2) as tally_cost, " + 
			"	 round(COALESCE(agency_crc,0)::numeric,2) as agency_crc, " + 
			"	round(COALESCE(charter_hire_cost,'0')::numeric,2) as charter_hire_cost, round(COALESCE(reefer_allowance_cost,'0')::numeric,2) as reefer_allowance_cost, " + 
			"	round(COALESCE(ed.approved_amount,0)::numeric,2) as charterHireCostApproved,ed.journal_no as jvNoCH,to_char(jvh.journal_created_dt,'dd/mm/yyyy hh.mm') as chApprovedDt, " + 
		    "    ed_vlsfo.journal_no as jvNoVLSFO, " +
		    "    to_char(jvh_vlsfo.journal_created_dt,'dd/mm/yyyy hh24:mi') as bukVLSFOApprovedDt, " +
		    "    ed_lsmgo.journal_no as jvNoLSMGO, " +
		    "    to_char(jvh_lsmgo.journal_created_dt,'dd/mm/yyyy hh24:mi') as bukLSMGOApprovedDt " +
			"FROM VOYAGE_DETAILS vd " + 
			"left join estimates_dtl ed on ed.voyage_code = vd.voyage and costtype = 'Charter Hire Cost' " + 
			"left join estimates e on e.estimate_code = ed.estimatecode  " + 
			"left join JOURNALVOUCHER_HDR jvh on jvh.journal_no = ed.journal_no  " + 
			"LEFT JOIN estimates_dtl ed_vlsfo ON ed_vlsfo.voyage_code = vd.voyage AND ed_vlsfo.costtype IN ('Bunker VLSFO Cost', 'Port Wise Bunker VLSFO') AND ed_vlsfo.is_approved = 'Y' " +
		    "LEFT JOIN JOURNALVOUCHER_HDR jvh_vlsfo ON jvh_vlsfo.journal_no = ed_vlsfo.journal_no " +
		    "LEFT JOIN estimates_dtl ed_lsmgo ON ed_lsmgo.voyage_code = vd.voyage AND ed_lsmgo.costtype IN ('Bunker LSMGO Cost', 'Port Wise Bunker LSMGO') AND ed_lsmgo.is_approved = 'Y' " +
		    "LEFT JOIN JOURNALVOUCHER_HDR jvh_lsmgo ON jvh_lsmgo.journal_no = ed_lsmgo.journal_no " +
			"WHERE VOYAGE=?";

	/*public static final String GET_CHARTER_HIRE_COST="select round(COALESCE(charter_hire_amount,0),2) as charterHireCost from VIEW_CHARTER_HIRE_MASTER_NEW where voyage_id=? limit 1";*/
	
	public static final String GET_CHARTER_HIRE_COST="select round(COALESCE(charter_hire_amount,0),2) as charterHireCost from VIEW_CHARTER_HIRE_MASTER_NEW where voyage_id=? "
			+ " union "
			+ " select 0 where NOT EXISTS(select round(COALESCE(charter_hire_amount,0),2) as charterHireCost from VIEW_CHARTER_HIRE_MASTER_NEW where voyage_id=?) "
			+ " limit 1";
			
/*	public static final String GET_CHARTER_HIRE_COST="select c.voyage_id,total_no_voy_days,actual_charter_amt,round(coalesce( total_no_voy_days,0)::numeric*COALESCE( actual_charter_amt,0),2) as charterHireCost from view_statement_vsl_particulars v join view_charter_hire_master_new c "
			+" on v.voyage_id=c.voyage_id where c.voyage_id=? ";*/
	
	
	/*
	 * public static final String SELECT_VOYAGE_BY_VESSEL_ID = "SELECT " +
	 * "DISTINCT voyage_no as id, " + "voyage_no as text " + "FROM " +
	 * "booking_request_hdr " + "WHERE " + "vessel_id= ? " +
	 * "AND voyage_no is not null " + "ORDER BY " + "voyage_no";
	 */
	/*
	 * public static final String SELECT_ACTUAL_DAYS =
	 * "select  to_date(sch_end_date,'dd/mm/yyyy')-" +
	 * "to_date(sch_start_date,'dd/mm/yyyy') AS actualRvDays " +
	 * "from voyage_actuals_rpt where voyage_id = ?";
	 */

	/*public static final String SELECT_EXPECTED_DAYS = "select sector_code as sectorCode,sector_name as sectorName,((to_char(sch_end_date,'yyyy/mm/dd')::date)-(to_char(sch_start_date,'yyyy/mm/dd') ::date)) as expectedRvDays "
			+ " from voyage,sector_master  where"
			+ " sector_code=sector_id and voyage_id = ?";*/
	
	public static final String SELECT_EXPECTED_DAYS = "select v.vsl_operation_flag as operationFlag,sector_code as sectorcode,sector_name as sectorname,"
			+" coalesce(date_part('epoch'::text, sch_end_date-sch_start_date) / 86400::double precision,'0')::numeric(18,3) AS expectedrvdays, "
			+" activity_name as activity,vessel_optr as vesseloperator,vn.acct_head_code as vesselopeatoracctcode,location as companylocation, vessel_id as vesselCode " 
			+" from voyage v " 
			+" left join sector_master s on  s.sector_code=v.sector_id " 
			+" left join activity_master a on v.activity_code=a.activity_code " 
			+" left join company_master m on m.company_code=s.sec_company_code " 
			+" left join vendor_master vn on v.vessel_optr =vn.vendor_short_name where v.voyage_id = ?";
	
	
	public static final String slot_tues =" select mlo_short_name as slot,sum as slotTues from vw_slot_based_tues  where voyage_id = ? ";
	
	public static final String SELECT_ACTUAL_DAYS = "SELECT  commence_date,completion_date,VOYAGE_ID,SECTOR_NAME, VESSEL_NAME,  VESSEL_CODE,  commence_date, completion_date ,"
			+ " total_no_voy_days,actual_voy_days from view_statement_vsl_particulars where voyage_id=?";

/*	final static String estimateCodeCreationQuery = "SELECT CASE WHEN MAX(estimate_code)" + " IS NULL THEN 'E0001' ELSE rpad(to_char(rPAD('E',1)),1)"
			+ "	||lpad(to_char(MAX(TO_NUMBER" + "	(SUBSTR(estimate_code,2))+1)),4,0) END as estimateCode FROM Estimates";
*/
	
	public final static String estimateCodeCreationQuery ="SELECT CASE WHEN MAX(estimate_code) IS NULL  THEN 'E0001' ELSE 'E'|| lpad(cast(max(cast(SUBSTRING(estimate_code,2,5) as int)+1) as text),5,'0') END as estimateCode from " 
			+" Estimates ";
	final static String insertEstimateQuery = "insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE,"
			+ "EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate)"
			+ " values(?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?,now(),?,?,?,?)";

	final static String countEstimateQuery = "select count(*) from estimates where " + "voyage_code =? and sector_code =? ";

	final static String insertJvQuery = "insert into JOURNALVOUCHER_HDR (journal_no,journal_date,journal_narration,"
			+ "journal_created_by,journal_created_dt,journal_company_code) values " + "(?,to_date(?,'dd/mm/yyyy'),?,?,now(),?)";

	// Query to insert the values into JV detail
	public static final String insertJvDetail = "INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT,"
			+ "JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE,"
			+ "JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public final static String insertEstimateDtlQuery = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE,pod,pod_sequence,sub_account_code_dr,purchase_quot) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	final static String insertBunkerQuery = "insert into estimates_dtl values (?,?,?,'0',?,?,?,?,'2')";

//	public static final String GET_ESTIMATES_HDR_ON_EDIT = "select Estimate_Code as estimateCode, e.Vessel_Code as vesselCode,v.VESSEL_NAME vesselName,e.Voyage_Code as voyageId,e.Sector_Code as sectorCode,"
//			+ " Expected_Days as expectedRvDays,Actual_Days as actualRvDays,e.Currency as currencyCode,cur.CURRENCY_NAME as currencyName ,to_char(ENTRY_DT,'DD/MM/YYYY') as entryDate,to_char(created_on,'DD/MM/YYYY') as created_date, "
//			+ " e.Remarks as remarks,e.company_code as companyCode,c.SHORT_NAME as companyName,port as portCode,exchange_rate as exchangeRate,e.status from Estimates e "
//			+ " left join VESSEL_MASTER v on v.Vessel_Code=e.Vessel_Code "
//			+ " left join COMPANY_MASTER c on c.company_code=e.company_code "
//			+ " left join CURRENCY_MASTER cur on cur.CURRENCY_CODE=e.Currency " + " WHERE Estimate_Code=? ";
	
	public static final String GET_ESTIMATES_HDR_ON_EDIT = "select Estimate_Code as estimateCode, e.Vessel_Code as vesselCode,v.VESSEL_NAME vesselName,e.Voyage_Code as voyageId,e.Sector_Code as sectorCode, "
			+ "			  coalesce(Expected_Days,'0') as expectedRvDays,null_or_empty(round(Actual_Days::numeric,2),0.0) as actualRvDays,e.Currency as currencyCode,cur.CURRENCY_NAME as currencyName ,to_char(ENTRY_DT,'DD/MM/YYYY') as entryDate,to_char(created_on,'DD/MM/YYYY') as created_date,  "
			+ "			  e.Remarks as remarks,e.company_code as companyCode,c.SHORT_NAME as companyName,port as portCode,exchange_rate as exchangeRate,e.status, "
			+ "vg.vsl_operation_flag as operationFlag,s.sector_code as sectorcode,s.sector_name as sectorname,  activity_name as activity, vessel_optr as vesseloperator,  "
			+ "vp.commence_date as voyCommenceDt, vp.completion_date as voyCompletionDt"
			+ "			   from Estimates e  "
			+ "			  left join VESSEL_MASTER v on v.Vessel_Code=e.Vessel_Code  "
			+ "			  left join voyage vg on e.voyage_code = vg.voyage_id "
			+ "			  left join COMPANY_MASTER c on c.company_code=e.company_code  "
			+ "			  left join CURRENCY_MASTER cur on cur.CURRENCY_CODE=e.Currency     "
			+ "			  left join sector_master s on  s.sector_code=vg.sector_id   "
			+ "			   left join activity_master a on vg.activity_code=a.activity_code   "
			/*+ "			   left join view_statement_vsl_particulars vp on vp.voyage_id = e.voyage_code "*/
			+ "			  left join fn_statement_vsl_particulars(e.voyage_code) vp on vp.voyage_id = e.voyage_code "
			+ "			  WHERE Estimate_Code=? ";

	public static final String GET_ESTIMATES_DTL_ON_EDIT = "select ed.Acct_Head_Code as accountHeadCode,ed.Acct_Head_Code_cr as crAccountHeadCode,ac.ACCT_HEAD_NAME as accountHeadName,ac1.ACCT_HEAD_NAME as crAccountHeadName, Costtype AS costType,charges as bcAmount,narration as otherRemarks,PORT_SEQUENCE||'-'||port as port,pod_SEQUENCE||'-'||pod as  pod," 
			  +" JOURNAL_NO journalNo,sl_no as slNo,ed.sub_account_code as crSubAccountCode,ed.sub_account_code_dr as drSubAccountCode from Estimates_Dtl ed " 
			  +" left join account_head_master ac on ed.ACCT_HEAD_CODE=ac.ACCT_HEAD_CODE " 
			  +" left join account_head_master ac1 on ed.ACCT_HEAD_CODE_cr=ac1.ACCT_HEAD_CODE " 
			  +" WHERE EstimateCode=? order by SL_NO,COSTTYPE ";
	
	public static final String GET_ESTIMATES_DTL_ON_EDIT_DT = "select purchase_quot as purchasequotno,ed.Acct_Head_Code as accountHeadCode,ed.Acct_Head_Code_cr as crAccountHeadCode,ac.ACCT_HEAD_NAME as accountHeadName,ac1.ACCT_HEAD_NAME as crAccountHeadName, Costtype AS costType,charges as bcAmount,narration as otherRemarks,PORT_SEQUENCE||'-'||port as port,pod_SEQUENCE||'-'||pod as  pod," 
			  +" ed.JOURNAL_NO journalNo,sl_no as slNo,ed.sub_account_code as crSubAccountCode,ed.sub_account_code_dr as drSubAccountCode,to_char(jd.journal_created_dt,'dd/MM/yyyy') as jvCreatedDate,ed.voyage_code as voyageCode,coalesce(approved_amount,0) approved_amount,PORT_SEQUENCE as polseqnew,port as portnew  from Estimates_Dtl ed " 
			  +" left join account_head_master ac on ed.ACCT_HEAD_CODE=ac.ACCT_HEAD_CODE " 
			  +" left join account_head_master ac1 on ed.ACCT_HEAD_CODE_cr=ac1.ACCT_HEAD_CODE " 
			  +" left join journalvoucher_hdr jd on ed.journal_no = jd.journal_no "
			  +" WHERE EstimateCode=? and charges >0 order by SL_NO,COSTTYPE ";

	public static final String UPDATE_ESTIMATE_DATA = "update Estimates set VESSEL_CODE=?,voyage_code=?,SECTOR_CODE=?,"
			+ "EXPECTED_DAYS=?,ACTUAL_DAYS=?,CURRENCY=?,ENTRY_DT=to_date(?,'dd/mm/yyyy'),REMARKS=?,MODIFIED_BY=?,MODIFIED_ON=now(),COMPANY_CODE=?,port=? where ESTIMATE_CODE=?";

	public static final String UPDATE_ESTIMATE_DTL="update estimates_dtl set CHARGES=?,DEBIT=?,CREDIT=?,NARRATION=?,ACCT_HEAD_CODE=?,port=?,ACCT_HEAD_CODE_CR=?,VOYAGE_CODE=?"
			+" ,PORT_SEQUENCE=?,SUB_ACCOUNT_CODE=?,pod=?,pod_sequence=?,sub_account_code_dr=? where estimatecode=? and sl_no=? and journal_no is null";
	
	public static final String UPDATE_ESTIMATE_INSU_DTL="update estimates_dtl set CHARGES=?,DEBIT=?,CREDIT=?,NARRATION=?,ACCT_HEAD_CODE=?,port=?,ACCT_HEAD_CODE_CR=?,VOYAGE_CODE=?"
			+" ,PORT_SEQUENCE=?,SUB_ACCOUNT_CODE=?,pod=?,pod_sequence=?,sub_account_code_dr=? where estimatecode=? and costtype=? and journal_no is null";
	
	public static final String deleteEstimateDtlQuery = "DELETE FROM estimates_dtl WHERE ESTIMATECODE=?";
	
	public static final String deleteEstimateDtlQuery_thirdparty = "DELETE FROM estimates_dtl WHERE ESTIMATECODE=? and sl_no=? and JOURNAL_NO is null";

	public static final String deleteJournalVoucherHeaderQuery = "DELETE FROM JOURNALVOUCHER_HDR WHERE journal_no=?";

	public static final String deleteJournalVoucherDtlQuery = "DELETE FROM Journalvoucher_Dtl WHERE journal_no=?";

	public static final String deleteGeneralLedgerQuery = "DELETE FROM GENERAL_LEDGER WHERE PARTICULARS=?";

	public static final String GET_ESTIMATE_JOURNAL_NO = "select DISTINCT JOURNAL_NO from estimates_dtl where EstimateCode=? ";

	public static final String DELETE_ESTIMATE_DTL = "DELETE FROM estimates_dtl WHERE EstimateCode=?";
	public static final String DELETE_ESTIMATE_HDR = "DELETE FROM estimates WHERE ESTIMATE_CODE=?";

	public static final String GET_JOURNAL_STATUS = "select COALESCE(IS_REVERSED,'N') as isReversed from JOURNALVOUCHER_HDR WHERE JOURNAL_NO =?";

	public static final String UPDATE_JOURNALVOUCHER_HDR_STATUS = "UPDATE JOURNALVOUCHER_HDR SET IS_REVERSED='Y', REVERSE_JV=? WHERE JOURNAL_NO=?";

	public static final String REVERSE_GENERAL_LEDGER_RECORDS = "INSERT INTO GENERAL_LEDGER(LEDGER_DT,ACCOUNT_HEAD,PARTICULARS,DEBIT,CREDIT,BALANCE,FINANCIAL_YEAR, "
			+ "SUB_GROUP_CODE,CURRENCY_CODE,CONVERSION_RATE,LOCAL_DEBIT,LOCAL_CREDIT,SL_NO,COMPANY_CODE,SUB_ACCOUNT_CODE) "
			+ "select LEDGER_DT,ACCOUNT_HEAD,PARTICULARS,CREDIT,DEBIT,BALANCE,FINANCIAL_YEAR,SUB_GROUP_CODE,  "
			+ "CURRENCY_CODE,CONVERSION_RATE,LOCAL_CREDIT,LOCAL_DEBIT,SL_NO,COMPANY_CODE,SUB_ACCOUNT_CODE from GENERAL_LEDGER "
			+ "WHERE PARTICULARS=?";

	public static final String UPDATE_ESTIMATES_HDR_STATUS = "update estimates set status=?,approved_by=?,approved_on=now() where ESTIMATE_CODE=?";

	public static final String UPDATE_ESTIMATES_DTL_JOURNALNO = "update estimates_dtl set JOURNAL_NO=?,is_approved='Y' where ESTIMATECODE=?";
	public static final String UPDATE_ESTIMATES_DTL_JOURNALNO_THIRDPARTY = "update estimates_dtl set JOURNAL_NO=?,is_approved='Y',approved_amount=? where ESTIMATECODE=? AND sl_no=?";
	public static final String UPDATE_ESTIMATES_DTL_JOURNALNO_COSTTYPE = "update estimates_dtl set JOURNAL_NO=?,is_approved='Y' where ESTIMATECODE=? AND costtype=?";
	
	public static final String UPDATE_ESTIMATES_DTL_JOURNALNO_ALL = "update estimates_dtl set JOURNAL_NO=?,is_approved='Y'where ESTIMATECODE=? AND JOURNAL_NO is null and DEBIT>0";
	

	public static final String ADD_JOURNAL_VOUCHER_DTL = " INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
			+ " JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
			+ " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER,DESIGNATION, "
			+ " COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,pod,pod_seq,vessel_operator,local_debit_amt,local_credit_amt)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static final String ADD_JOURNAL_VOUCHER_HEADER = "INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, JOURNAL_CREATED_BY, JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,REF_NO, journal_approved_by, journal_approved_dt) VALUES(?,to_date(?,'dd-mm-yy'), ?, ?, now(), ?,?, ?, now()) ";
	
	public static final String ADD_AGENCY_COST_BREAKUP = "INSERT INTO agency_tariff_charge_amount( "
			+ "             voyage, port, port_sequence, charge_type,bc_amount "
			+ ", created_date, "
			+ "            created_by) "
			+ " "
			+ "            select distinct  voyage,port, port_sequence::int,'HUSBANDRY FEE'::text as charge_type,husbandary_fee bc_amount,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'COMMUNICATION'::text as charge_type,communication bc_amount, now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ " "
			+ "	  union "
			+ " "
			+ "	   select  voyage,port, port_sequence::int,'CONVEYANCE'::text as charge_type,conyeyance bc_amount,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ " "
			+ "	  union "
			+ " "
			+ "	   select distinct  voyage,port, port_sequence::int,'COURIER',courier bc_amount,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'OTHER'::text as charge_type,other bc_amount,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'BOX COMISSION'::text as charge_type, "
			+ "	  box_comission as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'SUPERVISION FEE'::text as charge_type, "
			+ "	  supervision_fees as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'STAMP DUTY AND POST STAMPS'::text as charge_type, "
			+ "	  stamp_duty_post_stamps as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'ADMINISTRATIVE FEE'::text as charge_type, "
			+ "	  administrative_fee as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'TRANSPORTATION & SUNDRIES'::text as charge_type, "
			+ "	  transportation_sundries_fee as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'CORRESPONDENCE'::text as charge_type, "
			+ "	  correspondence as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'CUSTOMS CLEARANCE'::text as charge_type, "
			+ "	  customs_clearance as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'CAR HIRE'::text as charge_type, "
			+ "	  car_hire as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'GST'::text as charge_type, "
			+ "	  gst as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'DARDANELLES IN'::text as charge_type, "
			+ "	  dardanelles_in as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'DARDANELLES OUT'::text as charge_type, "
			+ "	  dardanelles_out as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'COMMUNICATIONS DARDANELLES IN'::text as charge_type, "
			+ "	  communications_dardanelles_in as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'COMMUNICATIONS DARDANELLES OUT'::text as charge_type, "
			+ "	  communications_dardanelles_out as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'INFORMATION SERVICE FEE'::text as charge_type, "
			+ "	  information_service_fees as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'BERTHING FACILITATE FEE'::text as charge_type, "
			+ "	  berthing_facilitate_fees as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'SLOT KILL IMPORT'::text as charge_type, "
			+ "	  slot_kill_imports as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
			+ "	  union "
			+ "	   select distinct  voyage,port, port_sequence::int,'SLOT KILL EXPORT'::text as charge_type, "
			+ "	  slot_kill_exports as bc_amount ,now(),? "
			+ "	  from view_agency_tariff_calc where voyage=? and port_sequence::int=? ";
	
	public static final String LASHING_GALEX_CIX_LOAD ="select round(bcAmountOpr,2) as bcAmountOpr from get_lashing_cost_load(?,?,?) order by  bcAmountOpr desc limit 1";
	
	public static final String LASHING_GALEX_CIX_DISCHARGE ="select round(bcAmountOpr,2) as bcAmountOpr from get_lashing_cost_discharge(?,?,?) order by  bcAmountOpr desc limit 1";
	
	
	public static final String GET_THC_AT_UQR_COST_PSA_SPLIT_LOAD = "with t as (select 'Load' ::text lType, coalesce((export_m20*lcm20 + export_m40*lcm40 + export_m45*lcm45 + export_d20*lcd20 + export_d40*lcd40 + export_d45*lcd45 + export_r20*lcr20 + export_r40*lcr40 + export_oog20*lcoog20 + export_oog40*lcoog40 + export_ri20*lcri20 + export_ri40*lcri40 + export_imco20 * lcimco20 + export_imco40*lcimco40 + export_oogi20*lcoogi20 + export_oogi40*lcoogi40 + export_mi20*lcmi20 + export_mi40*lcmi40 + export_di20*lcdi20 + export_di40*lcdi40 )/exchangerate, 0) as amount from cal_thc_cost_psa_PHC_new(?,?,?::text) "
			+" )  ,final as ( "
			+" select round(sum(amount),2) as bcAmountOpr from t union select 0) select  sum(bcAmountOpr) as bcAmountOpr from final  ";
	
	public static final String GET_THC_AT_UQR_COST_PSA_SPLIT_DIS = "with t as ( select 'Discharge' ::text lType, coalesce((import_m20*lcm20 + import_m40*lcm40 + import_m45*lcm45 + import_d20*lcd20 + import_d40*lcd40 + import_d45*lcd45 + import_r20*lcr20 + import_r40*lcr40 + import_oog20*lcoog20 + import_oog40*lcoog40 + import_ri20*lcri20 + import_ri40*lcri40 + import_imco20 * lcimco20 + import_imco40*lcimco40 + import_oogi20*lcoogi20 + import_oogi40*lcoogi40 + import_mi20*lcmi20 + import_mi40*lcmi40 + import_di20*lcdi20 + import_di40*lcdi40)/exchangerate,0) as amount from cal_thc_cost_psa_PHC_new(?,?,?::text)) "
			+" ,final as ( select round(sum(amount),2) as bcAmountOpr from t union select 0)  select  sum(bcAmountOpr) as bcAmountOpr from final  ";
			
	
	/*public static final String AUTO_GEN_JOURNAL_NO_SIN = "select ? || nvl(lpad(to_char(max(to_number(substr(JOURNAL_NO,7)))+1), "
			+ "decode(length(to_char(max(to_number(substr(JOURNAL_NO,7)))+1)),1,5,2,5,3,5,4,5,5,5,  "
			+ "length(to_char(max(to_number(substr(JOURNAL_NO,7)))+1)) ),'0'),'00001') as JOURNAL_NO  "
			+ "from JOURNALVOUCHER_HDR where JOURNAL_NO like ? ORDER BY JOURNAL_NO DESC";

	public static final String AUTO_GEN_JOURNAL_NO = "select ? || nvl(lpad(to_char(max(to_number(substr(JOURNAL_NO,5)))+1), "
			+ "decode(length(to_char(max(to_number(substr(JOURNAL_NO,5)))+1)),1,5,2,5,3,5,4,5,5,5,  "
			+ "length(to_char(max(to_number(substr(JOURNAL_NO,5)))+1)) ),'0'),'00001') as JOURNAL_NO  "
			+ "from JOURNALVOUCHER_HDR where JOURNAL_NO like ? ORDER BY JOURNAL_NO DESC";*/
	
	public static final String ADD_OTHER_COST_BREAKUP ="INSERT INTO other_expenses_charge_amount(voyage, port, port_sequence, charge_type, bc_amount,created_date,created_by) VALUES ( ?, ?, ?, ?, ?, now(),?);";
	
	
	public static final String ADD_THC_COST_BREAKUP ="INSERT INTO thc_expenses_charge_amount(voyage, port, port_sequence, charge_type, bc_amount,created_date,created_by) VALUES ( ?, ?, ?, ?, ?, now(),?);";

	
	
	public static final String AUTO_GEN_JOURNAL_NO_SIN ="SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ?||'00001' "
+" ELSE rpad(MAX(JOURNAL_NO),9,?)|| lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),10)) as int)+1 as text),(case when length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),10)) as int)+1 as text))>5 then length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),10)) as int)+1 as text)) else 5 end),'0') END AS JOURNAL_NO " 
			+" FROM journalvoucher_hdr where JOURNAL_NO like ?";
	
	public static final String AUTO_GEN_JOURNAL_NO = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ?||'00001' ELSE rpad(MAX(JOURNAL_NO),7,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text),(case when length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text))>5 then length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text)) else 5 end),'0') END AS JOURNAL_NO "
			+ "FROM journalvoucher_hdr where JOURNAL_NO like ?";
	
	public static final String GET_REF_NO_FEEDER = " select replace( 'MJV18' || to_char( COALESCE(max(substr(REF_NO,7,5))::int,0) +1,'00000'),' ','') from JOURNALVOUCHER_HDR where substr(REF_NO,0,6) like 'MJV18%'";

	public static final String GET_REF_NO_OWNERS = "select replace( 'OJV18' || to_char( COALESCE(max(substr(REF_NO,7,5))::int,0) +1,'00000'),' ','') from JOURNALVOUCHER_HDR where substr(REF_NO,0,6) like 'OJV18%'";
	public static final String GET_JV_NO = "select distinct journal_no as id,journal_no as text  from estimates_dtl where journal_no is not null order by journal_no desc";
	
	public static final String GET_SLOT_COST="select array_to_string(array_agg(distinct quotation_no), ',') as purchasequotno, pol as port,pod,coalesce(sum(total),0) as bcAmount from VW_PQ_Report(?) group by pol,pod";
	
	public static final String GET_THC_COST = "select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost))::text as thccost from cal_thc_cost(?,?,?) group by port_sequence, voyage_id,port";
	
	public static final String GET_SAVED_ESTIMATES="select costtype as costType,charges as bcAmount ,port_sequence||'-'||port as port,pod_sequence||'-'||pod as pod,port_sequence as polSeq,pod_sequence as podSeq from estimates_dtl where voyage_code=?";
	
	public static final String GET_EST_DTL_COUNT_JV_NULL="select count(*) from estimates_dtl where journal_no is null and estimatecode=?";
	
	public static final String GET_SL_NO_ESTIMATES="select coalesce(max(sl_no),0) as sl_no from estimates_dtl where estimatecode=?";
	
	public static final String CHK_ESTIMATES_DTL_DPL="select count(*) from estimates_dtl where estimatecode = ? and costtype = ? and port = ? and pod = ? and port_sequence::text = ?::text and pod_sequence::text = ?::text";
	
	public static final String CHK_ESTIMATES_DTL_PRT_DPL="select count(*) from estimates_dtl where estimatecode = ? and costtype = ? and port = ? and port_sequence::text = ?::text";
	
	public static final String GET_SLOT_COST_DTL="select  stack,voyage_id as voyage,sector_id as sector, pol,pod,sc.mlo_short_name as mloName,slot_code as slotId,c.mlo_short_name as slotName,"
		+"coalesce(m20,0) as m20,coalesce( m40,0) as m40,coalesce(m45,0) as m45,coalesce(d20,0) as d20,coalesce(d40,0) as d40,coalesce(d45,0) as d45,"
		+"coalesce(r20,0) as r20,coalesce(r40,0) as r40,coalesce(di20,0) as dI20,coalesce(di40,0) as dI40,coalesce(mi20,0) as mI20,coalesce(mi40,0) as mI40,"
		+"coalesce(oog20,0)  as OOG20,coalesce(oog40,0)  as OOG40,coalesce( ri20,0)  as rI20,coalesce(ri40,0)  as rI40,coalesce(oog_slot_loss,0)  as oogSlotLoss,coalesce(flexi_20,0)  as flexi20,"
		+"coalesce( flexi_40,0)  as flexi40,coalesce(imco_20,0) as  im20,coalesce(imco_40,0) as im40,coalesce( d20_rate,0) as d20Rate,"
		+"coalesce(d40_rate,0) as d40Rate,coalesce(d45_rate,0) as d45Rate,"
		+"coalesce(m20_rate,0) as m20Rate, coalesce(m40_rate,0) as m40Rate,coalesce(m45_rate,0) as m45Rate,"
		+"coalesce( r20_rate,0) as r20Rate,coalesce(r40_rate,0) as r40Rate,coalesce(oog20_rate,0) as OOG20Rate,coalesce(oog40_rate,0) as OOG40Rate,"
		+"coalesce(ri20_rate,0) as rI20Rate,coalesce(ri40_rate,0) as rI40Rate,coalesce(total,0) as totalCost,quotation_no as pqNo, coalesce(rev,0) as rev, coalesce(rebate,0) as rebate "   
		+" from VW_PQ_Report(?) sc join mlo_master c on sc.slot_code=c.mlo_code  where pol=? and pod=? order by  pol,pod";
	
	public static final String GET_SLOT_COST_DTL1="select  stack,voyage_id as voyage,sector_id as sector, pol,pod,sc.mlo_short_name as mloName,slot_code as slotId,c.mlo_short_name as slotName,"
			+"coalesce(m20,0) as m20,coalesce( m40,0) as m40,coalesce(m45,0) as m45,coalesce(d20,0) as d20,coalesce(d40,0) as d40,coalesce(d45,0) as d45,"
			+"coalesce(r20,0) as r20,coalesce(r40,0) as r40,coalesce(di20,0) as dI20,coalesce(di40,0) as dI40,coalesce(mi20,0) as mI20,coalesce(mi40,0) as mI40,"
			+"coalesce(oog20,0)  as OOG20,coalesce(oog40,0)  as OOG40,coalesce( ri20,0)  as rI20,coalesce(ri40,0)  as rI40,coalesce(oog_slot_loss,0)  as oogSlotLoss,coalesce(flexi_20,0)  as flexi20,"
			+"coalesce( flexi_40,0)  as flexi40,coalesce(imco_20,0) as  im20,coalesce(imco_40,0) as im40,coalesce( d20_rate,0) as d20Rate,"
			+"coalesce(d40_rate,0) as d40Rate,coalesce(d45_rate,0) as d45Rate,"
			+"coalesce(m20_rate,0) as m20Rate, coalesce(m40_rate,0) as m40Rate,coalesce(m45_rate,0) as m45Rate,"
			+"coalesce( r20_rate,0) as r20Rate,coalesce(r40_rate,0) as r40Rate,coalesce(oog20_rate,0) as OOG20Rate,coalesce(oog40_rate,0) as OOG40Rate,"
			+"coalesce(ri20_rate,0) as rI20Rate,coalesce(ri40_rate,0) as rI40Rate,coalesce(total,0) as totalCost,quotation_no as pqNo, coalesce(rev,0) as rev, coalesce(rebate,0) as rebate "   
			+" from VW_PQ_Report(?) sc join mlo_master c on sc.slot_code=c.mlo_code  where pol=? order by  pol,pod";
	
	public static final String GET_SLOT_COST_DTL_EDIT="select  stack,voyage_id as voyage,sector_id as sector, pol,pod,sc.mlo_short_name as mloName,slot_code as slotId,c.mlo_short_name as slotName,"
			+"coalesce(m20,0) as m20,coalesce( m40,0) as m40,coalesce(m45,0) as m45,coalesce(d20,0) as d20,coalesce(d40,0) as d40,coalesce(d45,0) as d45,"
			+"coalesce(r20,0) as r20,coalesce(r40,0) as r40,coalesce(di20,0) as dI20,coalesce(di40,0) as dI40,coalesce(mi20,0) as mI20,coalesce(mi40,0) as mI40,"
			+"coalesce(oog20,0)  as OOG20,coalesce(oog40,0)  as OOG40,coalesce( ri20,0)  as rI20,coalesce(ri40,0)  as rI40,coalesce(oog_slot_loss,0)  as oogSlotLoss,coalesce(flexi_20,0)  as flexi20,"
			+"coalesce( flexi_40,0)  as flexi40,coalesce(imco_20,0) as  im20,coalesce(imco_40,0) as im40,coalesce( d20_rate,0) as d20Rate,"
			+"coalesce(d40_rate,0) as d40Rate,coalesce(d45_rate,0) as d45Rate,"
			+"coalesce(m20_rate,0) as m20Rate, coalesce(m40_rate,0) as m40Rate,coalesce(m45_rate,0) as m45Rate,"
			+"coalesce( r20_rate,0) as r20Rate,coalesce(r40_rate,0) as r40Rate,coalesce(oog20_rate,0) as OOG20Rate,coalesce(oog40_rate,0) as OOG40Rate,"
			+"coalesce(ri20_rate,0) as rI20Rate,coalesce(ri40_rate,0) as rI40Rate,coalesce(total,0) as totalCost,quotation_no as pqNo, coalesce(rev,0) as rev, coalesce(rebate,0) as rebate "   
			+" from vw_pq_report_estimate_edit(?) sc join mlo_master c on sc.slot_code=c.mlo_code  where pol=? and pod=? and quotation_no in (select unnest(string_to_array(?, ','))) order by  pol,pod";
		
	public static final String GET_SLOT_COST_DTL_EDIT1="select  stack,voyage_id as voyage,sector_id as sector, pol,pod,sc.mlo_short_name as mloName,slot_code as slotId,c.mlo_short_name as slotName,"
			+"coalesce(m20,0) as m20,coalesce( m40,0) as m40,coalesce(m45,0) as m45,coalesce(d20,0) as d20,coalesce(d40,0) as d40,coalesce(d45,0) as d45,"
			+"coalesce(r20,0) as r20,coalesce(r40,0) as r40,coalesce(di20,0) as dI20,coalesce(di40,0) as dI40,coalesce(mi20,0) as mI20,coalesce(mi40,0) as mI40,"
			+"coalesce(oog20,0)  as OOG20,coalesce(oog40,0)  as OOG40,coalesce( ri20,0)  as rI20,coalesce(ri40,0)  as rI40,coalesce(oog_slot_loss,0)  as oogSlotLoss,coalesce(flexi_20,0)  as flexi20,"
			+"coalesce( flexi_40,0)  as flexi40,coalesce(imco_20,0) as  im20,coalesce(imco_40,0) as im40,coalesce( d20_rate,0) as d20Rate,"
			+"coalesce(d40_rate,0) as d40Rate,coalesce(d45_rate,0) as d45Rate,"
			+"coalesce(m20_rate,0) as m20Rate, coalesce(m40_rate,0) as m40Rate,coalesce(m45_rate,0) as m45Rate,"
			+"coalesce( r20_rate,0) as r20Rate,coalesce(r40_rate,0) as r40Rate,coalesce(oog20_rate,0) as OOG20Rate,coalesce(oog40_rate,0) as OOG40Rate,"
			+"coalesce(ri20_rate,0) as rI20Rate,coalesce(ri40_rate,0) as rI40Rate,coalesce(total,0) as totalCost,quotation_no as pqNo, coalesce(rev,0) as rev, coalesce(rebate,0) as rebate "   
			+" from vw_pq_report_edit(?) sc join mlo_master c on sc.slot_code=c.mlo_code  where pol=? and quotation_no in (select unnest(string_to_array(?, ','))) order by  pol,pod";
		
	
	public static final String GET_EST_STATUS_COUNT="select count(*) from estimates_dtl where estimatecode=? and costtype !='Other Cost' and journal_no is null and charges>0 " ;
	
	public static final String GET_FLS_PORT_PAIR="select distinct * from (select distinct port_sequence||'-'||pol as pol_with_seq,pod_seq||'-'||pod as pod_with_seq,pol,pod,port_sequence,pod_seq from loading_summary where voyage_id=?"
			+ " and loading_id not in (select loading_id from loading_summary where flag::int<=1 and pod  in (select port_code from port_master where country_id='C0017') and pol  in (select port_code from port_master where country_id='C0017') and fpod  in (select port_code from port_master where country_id='C0017') and voyage_id in (select voyage_id from voyage where sector_id ='IWCS') ))ls order by port_sequence,pod_seq";
	
	
	public static final String GET_SLOT_COST_EXCELEXPORT="select quotation_no,pol,pod,mlo_short_name,stack,get_company(slot_CODE) slot,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,DI20,DI40,OOG_SLOT_LOSS, "
	+ "FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,MI20,MI40, "
	+ "M20_RATE,M40_RATE,M45_RATE,D20_RATE,D40_RATE,D45_RATE,R20_RATE,R40_RATE,OOG20_RATE,OOG40_RATE,RI20_RATE,RI40_RATE,DI20_RATE,DI40_RATE, "
	+ "FLEXI20_RATE,FLEXI40_RATE,IM20_RATE,IM40_RATE,   oog_loss_rate,MI20_RATE,MI40_RATE, "
	+ "M20*M20_RATE M20_REV,M40*M40_RATE M40_REV,M45*M45_RATE as M45_REV,D20*D20_RATE D20_REV,D40*D40_RATE as D40_REV, "
	+ "D45*D45_RATE as D45_REV,R20*R20_RATE R20_REV,R40*R40_RATE as R40_REV,OOG20*OOG20_RATE OOG20_REV,OOG40*OOG40_RATE OOG40_REV,RI20*RI20_RATE RI20_REV, "
	+ "RI40*RI40_RATE RI40_REV,DI20*DI20_RATE DI20_REV,DI40*DI40_RATE DI40_REV,OOG_SLOT_LOSS*oog_loss_rate oog_loss_rev,MI20*MI20_RATE MI20_REV,MI40*MI40_RATE MI40_REV, "
	+ "FLEXI_20*FLEXI20_RATE FLEXI20_REV,FLEXI_40*FLEXI40_RATE FLEXI40_REV,IMCO_20*IM20_RATE IM20_REV,IMCO_40*IM40_RATE IM40_REV ,rev,total, "
	+ "(M20+D20+R20+OOG20+RI20+FLEXI_20+OOG_SLOT_LOSS+IMCO_20)+ 2*(M40+M45+D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40) noofteus,rev,total,rebate "
	+ " from vw_pq_report(?)    where pol=? and pod=? order by  pol,pod";
	
	public static final String GET_COMPANY = "select company_wise from voyage   where voyage_id =?";
	
	public static final String updateEstimates = " update estimates_dtl set journal_no1=?,is_approved='Y' where costtype='Agency Cost' and  voyage_code =? and  port=? and port_sequence::text=?  and nullif(journal_no,'') is not null ";
	
	public static final String updateEstimatesTHC = " update estimates_dtl set journal_no=?,is_approved='Y',charges=?,debit=?,credit=? where costtype='THC Cost' and  voyage_code =? and  port=? and port_sequence::text=?  and nullif(journal_no,'') is not null ";

	public static final String updateEstimatesSlot = " update estimates_dtl set journal_no=?,is_approved='Y',charges=?,debit=?,credit=? where costtype='Slot Cost' and  voyage_code =? and  port=? and port_sequence::text=? and pod=? and pod_sequence::text=? and nullif(journal_no,'') is not null ";

	public static final String getEstSlotCostCA = " select array_to_string(array_agg(distinct quotation_no), ',') as purchasequotno, pol as port,pod, "
			+ " coalesce(sum(total),0) as bcAmount from VW_PQ_Report(?)	 where pol=? and pod=? and total <> '0' 	group by pol,pod ";
	
	public static final String GET_VESEEL_ID = "select vessel_id from voyage   where voyage_id =?";
	
	public static final String updateEstimatescharterhire = " update estimates_dtl set journal_no=?,is_approved='Y',charges=?,debit=?,credit=? where costtype='Charter Hire Cost' and  voyage_code =?  and nullif(journal_no,'') is not null ";


	public static final String GET_SL_NO_ESTIMATES_AUTO = "select coalesce(max(sl_no),0) as sl_no from estimates_dtl where estimatecode=?";


	public static final String SELECT_ESTIMATES_PENDINGLIST = "select distinct v.voyage_id as voyageId,v.VESSEL_ID as vesselCode,vm.VESSEL_NAME as vesselName, "
			+ "SECTOR_ID,s.SECTOR_NAME as sectorName, case when v.vsl_operation_flag='T' then 'Third Party' "
			+ "when v.vsl_operation_flag = 'J' then 'Chartered - JV' when v.vsl_operation_flag = 'O' then "
			+ "'Owned - Chartered out' when v.vsl_operation_flag = 'C' then 'Chartered - MARSALINER' "
			+ "when v.vsl_operation_flag = 'S' then 'Owned - MARSALINER' when v.vsl_operation_flag = 'R' "
			+ "then 'Owners Trading' when v.vsl_operation_flag = 'U' then 'Owners - ThirdParty' "
			+ "when v.vsl_operation_flag = 'V' then 'Owned Tonnage' else '' END as vesselOwner, "
			+ "vc.voyage, (case when vc.voyage is not null then 'Y' else 'N' end) as voyageCostingStatus, "
			+ "e.voyage_code,(case when e.voyage_code is not null then 'Y' else 'N' end) as estimatesStatus, "
			+ "e.ESTIMATE_CODE as estimateCode,case when e.status is null then 'Pending' when e.status = 'PA' then 'Partially Approved'  else e.status end  status, case when v.third_party = 'T' then (select case when (select case when "
			+ "(select count(*) from voyage_port where is_next_voyage = 'Y' and voyage_id =voyage_id)>0 "
			+ "then (select eta from voyage_port where is_next_voyage = 'Y' and voyage_port.voyage_id =v.voyage_id order "
			+ "by port_sequence limit 1) else (select eta from voyage_port where voyage_port.voyage_id =v.voyage_id order "
			+ "by port_sequence desc limit 1) end as eta)::date <= (select date('now')) then 'Closed' else 'Open' end ) else "
			+ "(select case when (select count(*) from actual_voyage_time where voyage_no = v.voyage_id) > 0 then 'Closed' "
			+ "else 'Open' end) end as voyagestatus, "
			+ "(select MAX(maxdate) from unnest(ARRAY[coalesce(e.created_on,timestamp '0001-01-01 01:00:00'),                          "
			+ "coalesce(e.modified_on,timestamp '0001-01-01 01:00:00'),coalesce(e.approved_on,                          "
			+ "timestamp '0001-01-01 01:00:00')]) maxdate) as maximumdate,sch_start_date "
			+ "from voyage v left join "
			+ "VOYAGE_DETAILS vc on v.voyage_id=vc.voyage left join ESTIMATES e on "
			+ "v.voyage_id=e.voyage_code join vessel_master vm on vm.VESSEL_CODE=v.VESSEL_ID "
			+ "join sector_master s on s.sector_code=v.SECTOR_ID   where (e.status not in ('A') or e.status is null ) "
			+ "and sch_start_date::date>=to_date('01/09/2018','dd/mm/yyyy')  order by sch_start_date";



	public static String updateEstimatesbunkercost =" update estimates_dtl set journal_no=?,is_approved='Y',charges=?,debit=?,credit=? where costtype='Bunker FO Cost' and  voyage_code =?  and nullif(journal_no,'') is not null ";


	public static String updateEstimatesbunkerGOcost =" update estimates_dtl set journal_no=?,is_approved='Y',charges=?,debit=?,credit=? where costtype='Bunker GO Cost' and  voyage_code =?  and nullif(journal_no,'') is not null ";




	public static String updateEstimatesPortCost=" update estimates_dtl set journal_no=?,is_approved='Y',charges = ?,debit = ?,credit= ? where costtype='Port Cost' and  voyage_code =? and  port=? and port_sequence::text=?  and nullif(journal_no,'') is not null ";

	public static String getestimateapproveVoyage = "select e.estimate_code as estimateCode,e.vessel_code as vesselCode, e.voyage_code as voyageId,e.sector_code as sectorCode,journal_no as jvNo,concat(emp.emp_id,'-',emp_name) as userId from estimates e inner join estimates_dtl edt on e.estimate_code = edt.estimatecode inner join actual_voyage_time avt on e.voyage_code = avt.voyage_no inner join employee_master emp on emp.emp_id = avt.created_by where avt.created_by  = e.created_by and journal_no is not null and e.created_on::date = now()::date group by e.estimate_code,e.vessel_code,e.voyage_code,e.sector_code,journal_no,userId order by e.estimate_code desc";
	
	public static String getloginDetailsScheduler ="with tt as (select scheno,scheduler_id,count(scheduler_id), case when scheduler_id like '%SC%' and count(scheduler_id) =2 then 'Pass' when scheduler_id like '%SM%' and count(scheduler_id)=4 then 'Pass' when scheduler_id like '%SM%' and count(scheduler_id)<2 then 'Fail' when scheduler_id like '%SC%' and count(scheduler_id)=1 then 'Fail' end as status,case when scheduler_id like '%SM%' then 'Manual' else 'Auto' end as mode, ip_address from schedulerinfo_log where  log_date >=(now()-interval '1 day') and log_date <=now()  group by scheduler_id,ip_address,scheno having count(scheduler_id)>=1) select *,to_char((select log_date from schedulerinfo_log where log_date::date = current_date and scheduler_id=tt.scheduler_id group by scheduler_id,log_date having count(scheduler_id)>=1 order by log_date asc limit 1), 'DD/MM/yyyy HH24:MI:SS') as acheive,to_char((select log_date from schedulerinfo_log where log_date::date = current_date and scheduler_id=tt.scheduler_id and scheduler_id like '%SC%' group by scheduler_id,log_date having count(scheduler_id)>=1 order by log_date asc limit 1), 'DD/MM/yyyy HH24:MI:SS') as scheduletime, (select taskname from schedulerinfo where scheno=tt.scheno) as subject, ip_address from tt order by acheive asc";	
public static String estimatePurchasequoteQuery="select purchase_quot from estimates_dtl where voyage_code = ? and port = ? and pod=?";
	
	public static String estimatePurchasequoteQuery1="select distinct purchase_quot from estimates_dtl where voyage_code = ? and port = ? and port_sequence = ? limit 1";

	/*public static final String SELECT_ESTIMATES_PENDINGLIST =  "select distinct v.voyage_id as voyageId,v.VESSEL_ID as vesselCode,vm.VESSEL_NAME as vesselName, "
			+ "SECTOR_ID,s.SECTOR_NAME as sectorName, case when v.vsl_operation_flag='T' then 'Third Party' "
			+ "when v.vsl_operation_flag = 'J' then 'Chartered - JV' when v.vsl_operation_flag = 'O' then "
			+ "'Owned - Chartered out' when v.vsl_operation_flag = 'C' then 'Chartered - MARSALINER' "
			+ "when v.vsl_operation_flag = 'S' then 'Owned - MARSALINER' when v.vsl_operation_flag = 'R' "
			+ "then 'Owners Trading' when v.vsl_operation_flag = 'U' then 'Owners - ThirdParty' "
			+ "when v.vsl_operation_flag = 'V' then 'Owned Tonnage' else '' END as vesselOwner, "
			+ "vc.voyage, (case when vc.voyage is not null then 'Y' else 'N' end) as voyageCostingStatus, "
			+ "e.voyage_code,(case when e.voyage_code is not null then 'Y' else 'N' end) as estimatesStatus, "
			+ "e.ESTIMATE_CODE as estimateCode,case when e.status is null then 'Pending' else e.status end  status, "
			+ "  (select MAX(maxdate) from unnest(ARRAY[coalesce(e.created_on,timestamp '0001-01-01 01:00:00'),  "
			+ "coalesce(e.modified_on,timestamp '0001-01-01 01:00:00'),coalesce(e.approved_on,  "
			+ "timestamp '0001-01-01 01:00:00')]) maxdate) as maximumdate,sch_start_date "
			+ "from voyage v left join "
			+ "VOYAGE_DETAILS vc on v.voyage_id=vc.voyage left join ESTIMATES e on "
			+ "v.voyage_id=e.voyage_code join vessel_master vm on vm.VESSEL_CODE=v.VESSEL_ID "
			+ "join sector_master s on s.sector_code=v.SECTOR_ID   where (e.status not in ('A') or e.status is null )  "
			+ " and sch_start_date::date>=to_date('01/09/2018','dd/mm/yyyy')  order by sch_start_date ";*/
	
	public static final String get_agent_monitoring = "select *,concat(trim(portseq),'-',port) as FROM_PORT_ID from msa_agency_montoring_fee_voyage_wise(?) order by portseq::int";
	
	
	public static final String sgetPortPerformanceNCostOFH = "select * from ( "
			+ "( "
			+ "	select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id 	  end ) as TO_PORT_ID,to_port_id as pod, "
			+ "	coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "	coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
			+ "	coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+ "	coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "	coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ "	 (select round(bcAmountOpr,2) as ipaStevedoringcost from get_IPA_stevedoring_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text) order by  tcAmountOpr desc limit 1) as         ipaStevedoringcost,(select case when vp.PORT_SEQUENCE::text is not null "
			+ "	then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty),0) as thccost  from cal_thc_cost_optz(vp.voyage_id,FROM_PORT_ID ,        vp.PORT_SEQUENCE::text))else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost, "
			+ "	(select round(bcAmountOpr,2) as ipaStevedoringcost from get_IPA_stevedoring_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text) order by  tcAmountOpr desc limit 1) as        ipaStevedoringcost,(select case when vp.PORT_SEQUENCE::text is not null "
			+ "	then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty),0) as thccost  from cal_thc_cost_optz(vp.voyage_id,FROM_PORT_ID,        vp.PORT_SEQUENCE::text))  else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCostPsa "
			+ "	from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "	left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "	left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "	left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "	left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "	left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "	left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "	WHERE  vp.voyage_id= ? and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null) "
			+ ") "
			+ "			  "
			+ "union "
			+ " "
			+ "( "
			+ " "
			+ "	select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id        end ) as TO_PORT_ID,to_port_id as pod, "
			+ "	coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "	coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
			+ "	coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+ "	coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "	coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ "	(select round(bcAmountOpr,2) as ipaStevedoringcost from get_IPA_stevedoring_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text) order by  tcAmountOpr desc limit 1) as        ipaStevedoringcost,(select case when vp.PORT_SEQUENCE::text is not null "
			+ "	then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty),0) as thccost  from cal_thc_cost_optz(vp.voyage_id,FROM_PORT_ID,        vp.PORT_SEQUENCE::text))  else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost, "
			+ "	(select round(bcAmountOpr,2) as ipaStevedoringcost from get_IPA_stevedoring_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text) order by  tcAmountOpr desc limit 1) as        ipaStevedoringcost,(select case when vp.PORT_SEQUENCE::text is not null "
			+ "	then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty),0) as thccost  from cal_thc_cost_optz(vp.voyage_id,FROM_PORT_ID,        vp.PORT_SEQUENCE::text))  else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCostPsa "
			+ "	from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "	left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "	left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "	left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "	left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "	left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "	left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "	WHERE  vp.voyage_id= ? and vp.IS_NEXT_VOYAGE ='Y'   order by vp.voyage_id,vp.PORT_SEQUENCE asc limit 1 "
			+ " "
			+ ") "
			+ "       ) A   order by voyage_id,PORT_SEQUENCE asc";
	
	
	public static final String sgetPortPerformanceNCostOFH_PSA = "select * from ( "
			+ "(select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod, "
			+ "			 coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "			 coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
			+ "			 coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+ "			 coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "			 coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ "			  (select case when vp.PORT_SEQUENCE::text is not null "
			+ "			  then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
			+ "			  else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost "
			+ "			 from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "			 left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "			 left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "			 left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "			 WHERE  vp.voyage_id= ? and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null) ) "
			+ " "
			+ "union "
			+ "(select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod, "
			+ "			 coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "			 coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
			+ "			 coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+ "			 coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "			 coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ "			  (select case when vp.PORT_SEQUENCE::text is not null "
			+ "			  then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
			+ "			  else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost "
			+ "			 from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "			 left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "			 left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "			 left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "			 WHERE  vp.voyage_id= ? and vp.IS_NEXT_VOYAGE ='Y'   order by vp.voyage_id,vp.PORT_SEQUENCE asc limit 1) ) A   order by voyage_id,PORT_SEQUENCE asc";
	
	public static final String sgetPortPerformanceNCostOFH_PSA_NEW = "select * from ( "
			+ "(select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod, "
			+ "			 coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "			 coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
			+ "			 coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+ "			 coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "			 coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ "			  (select case when vp.PORT_SEQUENCE::text is not null "
			+ "			  then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
			+ "			  else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost "
			+ "			 from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "			 left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "			 left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "			 left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "			 WHERE  vp.voyage_id= ? and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null) ) "
			+ " "
			+ "union "
			+ "(select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod, "
			+ "			 coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "			 coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
			+ "			 coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+ "			 coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "			 coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ "			  (select case when vp.PORT_SEQUENCE::text is not null "
			+ "			  then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
			+ "			  else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost "
			+ "			 from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "			 left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "			 left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "			 left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "			 WHERE  vp.voyage_id= ? and vp.IS_NEXT_VOYAGE ='Y'   order by vp.voyage_id,vp.PORT_SEQUENCE asc limit 1) ) A   order by voyage_id,PORT_SEQUENCE asc";
	
	public static final String sgetPortPerformanceNCostOFH_PSA_PHC = "select * from ( "
			+ "(select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod, "
			+ "			 coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "			 coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
			+ "			 coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+ "			 coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "			 coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ "			  (select case when vp.PORT_SEQUENCE::text is not null "
			+ "			  then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
			+ "			  else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost "
			+ "			 from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "			 left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "			 left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "			 left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "			 WHERE  vp.voyage_id= ? and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null) ) "
			+ " "
			+ "union "
			+ "(select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod, "
			+ "			 coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "			 coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
			+ "			 coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+ "			 coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "			 coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ "			  (select case when vp.PORT_SEQUENCE::text is not null "
			+ "			  then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost),0) as thccost  from cal_thc_cost_psa_PHC_new(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
			+ "			  else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost "
			+ "			 from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "			 left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "			 left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "			 left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "			 WHERE  vp.voyage_id= ? and vp.IS_NEXT_VOYAGE ='Y'   order by vp.voyage_id,vp.PORT_SEQUENCE asc limit 1) ) A   order by voyage_id,PORT_SEQUENCE asc";

	public static final String AUDIT_COST = "select case when (select count(*) from voyage left join voyage_port using (voyage_id)"
			+ " where voyage_id=? "
            +" and vessel_optr not in ('MARSALINER') and from_port_id in ('NSICT','NSIGT','GTI','IJNPT','BMCT'))>0 then true else false end status";
	
	
	public static final String OVER_TIME = "select case when (select count(*) from voyage  where   vessel_optr = 'MARSALINER' and voyage_id=?)>0 then true else false end as status";
	
	
	public static final String portSeq = "select port_sequence as portSequence,from_port_id as port from voyage_port where voyage_id=? and from_port_id in ('NSICT','NSIGT','GTI','IJNPT','BMCT') limit 1";
	/*public static final String TERMINAL_STEVEDORE = "with a as (select pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,"
			+ "flexi_20,flexi_40 from "
			+ "  other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol in('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB')), "
            + " b as( select voyage_id,pol,pod,fpod,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40 "
            + " from loading_summary where voyage_id=?  and pol in('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB')), "
            + " c as (select distinct b.pol,b.voyage_id,b.m20,b.m40,b.m45,b.d20,b.d40,b.d45,b.r20,b.r40,b.oog20,b.oog40,b.imco_20,b.imco_40,"
            + " b.flexi_20,b.flexi_40 "
            + "  from b left join a on a.pol= b.pol) "
            + " select "
            + " voyage_id from c "
            + " group by voyage_id,pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40 ";*/

	/*public static final String TERMINAL_STEVEDORE ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol in('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB')), "
			+ "b as( select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40 "
			+ "from loading_summary where voyage_id=? and pol in('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB')) "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40 "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "select COALESCE(sum(d20+d40+d45+r20+r40+oog20+oog40+flexi_40),'0') as termCost from c ";
*/
	
	
	
	public static final String TERMINAL_STEVEDORE ="with a as (select from_dt , to_dt, pol,currency,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "			flexi_20,flexi_40 from "
			+ "			other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol in('CNSHA','CNTAO','CNNGB','CNSHK','CNXMN','CNDCB','KRPUS','KRKAN')), "
			+ "			b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
			+ "			d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' "
			+ "			and voyage_id=? and pol in('CNSHA','CNTAO','CNNGB','CNSHK','CNXMN','CNDCB','KRPUS','KRKAN')"
			+"          union "
			+ "         select sailing_dt,voyage_id,pod, pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40," 
			+ "			d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' " 
			+"			and voyage_id=? and pod in('CNSHA','CNTAO','CNNGB','CNSHK','CNXMN','CNDCB','KRPUS','KRKAN') and shipment='FI/CY'  "
			
			+ " union all "
			+ " select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40"
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
			+ "inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id in ('CNSHA','CNTAO','CNNGB','CNSHK','CNXMN','CNDCB','KRPUS','KRKAN') "
			+ "and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "

			+ "			,c as ( "
			+ "			select b.port_sequence,case when  null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD' then (select value::numeric from EXCHANGE_RATE_TABLE e  where e.currency=a.currency  order by ex_date desc  limit 1) else ex.value::numeric end as exg_rate,"

            + "  b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "			b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "			b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "			b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40* a.flexi_40 as flexi_40,b.di20 * a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "			from b inner join a on a.pol= b.pol "
			+ "         left join exchange_rate_table ex on ex_date=sailing_dt "
			+ "			where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "			select round(COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / exg_rate,'0'),2) as bcAmount, "
			+ "			COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as TcAmount, "
			+ "			 pol as port , port_sequence as polSeq from c group by pol,exg_rate, port_sequence";
	
	
	public static final String TERMINAL_STEVEDORE1 ="with a as (select from_dt , to_dt, pol,currency,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "						flexi_20,flexi_40 from "
			+ "						other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol in('CNSHA','CNTAO','CNNGB','CNSHK','CNXMN','CNDCB','KRPUS','KRKAN')), "
			+ "						b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
			+ "						d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' "
			+ "						and voyage_id=? and pol in('CNSHA','CNTAO','CNNGB','CNSHK','CNXMN','CNDCB','KRPUS','KRKAN' ) "
			+ "			          union "
			+ "			         select sailing_dt,voyage_id,pod, pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
			+ "						d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' "
			+ "						and voyage_id=? and pod in('CNSHA','CNTAO','CNNGB','CNSHK','CNXMN','CNDCB','KRPUS','KRKAN') and shipment='FI/CY' "
			+ "			 "
			+ "			       union all "
			+ "			 select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 "
			+ "			 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
			+ "			inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id in ('CNSHA','CNTAO','CNNGB','CNSHK','CNXMN','CNDCB','KRPUS','KRKAN') "
			+ "			and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "
			+ " "
			+ "						,c as ( "
			+ "						select b.port_sequence,case when  null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD' then (select value::numeric from EXCHANGE_RATE_TABLE e  where e.currency=a.currency  order by ex_date desc  limit 1) else ex.value::numeric end as exg_rate, "
			+ " "
			+ "                                                b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "						b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "						b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "						b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40* a.flexi_40 as flexi_40,b.di20 * a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "						from b inner join a on a.pol= b.pol "
			+ "			                        left join exchange_rate_table ex on ex_date=sailing_dt "
			+ "						where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "						select round(COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / exg_rate,'0'),2) as bcamount, "
			+ "						COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as TcAmount, "
			+ "						 pol as port , port_sequence as polSeq from c   where port_sequence::int=? group by pol,exg_rate, port_sequence limit 1";
	

	public static final String TALLY = "with t1 as(with a as (select from_dt , to_dt, pol,currency,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "			flexi_20,flexi_40 from "
			+ "			other_port_cost where rate_type = 'Tally' and pol in('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB')), "
			+ "			b as(  select sailing_dt,voyage_id,pol, port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
			+ "			d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' "
			+ "			and voyage_id=? and pol in('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB') "
			+"          union  all  "
			+ "          select sailing_dt,voyage_id,pod, pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40," 
			+ "			d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000'" 
			+ " 			and voyage_id=? and pod in('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB') and shipment='FI/CY' "
			
			+ " union all "
			+ " select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40"
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
			+ "inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id in ('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB') "
			+ "and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "

			+ "			,c as ( "
			+ "			select case when null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD'  then (select value::numeric from EXCHANGE_RATE_TABLE e where e.currency=a.currency order by ex_date desc limit 1)else ex.value::numeric end as exg_rate, b.pol, b.port_sequence,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "			b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "			b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "			b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40* a.flexi_40 as flexi_40,b.di20 * a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "			from b inner join a on a.pol= b.pol "
			+ "         left join exchange_rate_table ex on ex_date=sailing_dt "
			+ "			where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "			select round(COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / exg_rate,'0'),2) as bcAmount, "
			+ "			COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as TcAmount, "
			+ "			 pol as port, port_sequence as polSeq from c group by pol,exg_rate, port_sequence),"
			
			+ " t2 as(with a as (select from_dt , to_dt, pol,currency,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "			flexi_20,flexi_40 from "
			+ "			other_port_cost where rate_type = 'Tally' and pol in('KRPUS')), "
			+ "			b as(  select sailing_dt,voyage_id,pol, port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
			+ "			d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' "
			+ "			and voyage_id=? and pol in('KRPUS') "
			+"          union  all  "
			+ "          select sailing_dt,voyage_id,pod, pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40," 
			+ "			d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000'" 
			+ " 			and voyage_id=? and pod in('KRPUS') and shipment='FI/TK' "
			
			+ " union all "
			+ " select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40"
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
			+ "inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id in ('KRPUS') "
			+ "and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK') "

			+ "			,c as ( "
			+ "			select case when null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD'  then (select value::numeric from EXCHANGE_RATE_TABLE e where e.currency=a.currency order by ex_date desc limit 1)else ex.value::numeric end as exg_rate, b.pol, b.port_sequence,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "			b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "			b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "			b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40* a.flexi_40 as flexi_40,b.di20 * a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "			from b inner join a on a.pol= b.pol "
			+ "         left join exchange_rate_table ex on ex_date=sailing_dt "
			+ "			where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "			select round(COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / exg_rate,'0'),2) as bcAmount, "
			+ "			COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as TcAmount, "
			+ "			 pol as port, port_sequence as polSeq from c group by pol,exg_rate, port_sequence)"
			
			+ "select * from t1"
			+ " union all "
			+ "select * from t2";
	
	
	
	public static final String TALLY1 ="with t1 as(with a as (select from_dt , to_dt, pol,currency,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
	+ "						flexi_20,flexi_40 from "
	+ "						other_port_cost where rate_type = 'Tally' and pol in('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB')), "
	+ "						b as(  select sailing_dt,voyage_id,pol, port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
	+ "						d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' "
	+ "						and voyage_id=? and pol in('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB') "
	+ "			          union  all "
	+ "			          select sailing_dt,voyage_id,pod, pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
	+ "						d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' "
	+ "			 			and voyage_id=? and pod in('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB') and shipment='FI/CY' "
	+ "			 "
	+ "			 union all "
	+ "			 select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 "
	+ "			 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
	+ "			inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id in ('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB') "
	+ "			and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "
	+ " "
	+ "						,c as ( "
	+ "						select case when null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD'  then (select value::numeric from EXCHANGE_RATE_TABLE e where e.currency=a.currency order by ex_date desc limit 1)else ex.value::numeric end as exg_rate, b.pol, b.port_sequence,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
	+ "						b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
	+ "						b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
	+ "						b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40* a.flexi_40 as flexi_40,b.di20 * a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
	+ "						from b inner join a on a.pol= b.pol "
	+ "			         left join exchange_rate_table ex on ex_date=sailing_dt "
	+ "						where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
	+ "						select round(COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / exg_rate,'0'),2) as bcAmount, "
	+ "						COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as TcAmount, "
	+ "						 pol as port, port_sequence as polSeq from c group by pol,exg_rate, port_sequence), "
	+ "			 "
	+ "			 t2 as(with a as (select from_dt , to_dt, pol,currency,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
	+ "						flexi_20,flexi_40 from "
	+ "						other_port_cost where rate_type = 'Tally' and pol in('KRPUS')), "
	+ "						b as(  select sailing_dt,voyage_id,pol, port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
	+ "						d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' "
	+ "						and voyage_id=? and pol in('KRPUS') "
	+ "			          union  all "
	+ "			          select sailing_dt,voyage_id,pod, pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
	+ "						d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' "
	+ "			 			and voyage_id=? and pod in('KRPUS') and shipment='FI/TK' "
	+ "			 "
	+ "			 union all "
	+ "			 select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 "
	+ "			 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
	+ "			inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id in ('KRPUS') "
	+ "			and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK') "
	+ " "
	+ "						,c as ( "
	+ "						select case when null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD'  then (select value::numeric from EXCHANGE_RATE_TABLE e where e.currency=a.currency order by ex_date desc limit 1)else ex.value::numeric end as exg_rate, b.pol, b.port_sequence,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
	+ "						b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
	+ "						b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
	+ "						b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40* a.flexi_40 as flexi_40,b.di20 * a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
	+ "						from b inner join a on a.pol= b.pol "
	+ "			         left join exchange_rate_table ex on ex_date=sailing_dt "
	+ "						where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
	+ "						select round(COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / exg_rate,'0'),2) as bcAmount, "
	+ "						COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as TcAmount, "
	+ "						 pol as port, port_sequence as polSeq from c group by pol,exg_rate, port_sequence) "
	+ "			 "
	+ "			select * from (select * from t1 "
	+ "			 union all "
	+ "			select * from t2)test  where polSeq::int=? limit 1";
	
	/*
	public static final String TALLY = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'Tally' and pol in('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB')), "
			+ "b as( select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40 "
			+ "from loading_summary where voyage_id=? and pol in('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB')) "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40 "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "select COALESCE(sum(d20+d40+d45+r20+r40+oog20+oog40+flexi_40),'0') as termCost from c ";
*/
	/*public static final String AGENYC_CRC = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "flexi_20,flexi_40 from "
			+ "other_port_cost where rate_type = 'AGENCY CRC' and pol in('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB')), "
			+ "b as( select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40 "
			+ "from loading_summary where voyage_id=? and pol in('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB')) "
			+ ",c as ( "
			+ "select b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40 "
			+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "select COALESCE(sum(d20+d40+d45+r20+r40+oog20+oog40+flexi_40),'0') as termCost from c";
*/
	

	public static final String AGENYC_CRC ="with a as (select from_dt ,to_dt, pol,currency,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "			flexi_20,flexi_40 from "
			+ "			other_port_cost where rate_type = 'AGENCY CRC' and pol in('CNSHA','CNTAO','CNSHK','CNNGB','CNXMN','CNDCB')), "
			+ "			b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
			+ "			d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' "
			+ "			and voyage_id=? and pol in('CNSHA','CNTAO','CNNGB','CNSHK','CNXMN','CNDCB')"
			+"          union  "
			+ "         select sailing_dt,voyage_id,pod, pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
			+" 			d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' " 
			+" 		and voyage_id=? and pod in('CNSHA','CNTAO','CNNGB','CNSHK','CNXMN','CNDCB') and shipment='FI/CY'  "
			
			+ " union all "
			+ " select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40"
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
			+ "inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id in ('CNSHA','CNTAO','CNNGB','CNXMN','CNDCB','KRPUS','KRKAN') "
			+ "and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "

			+ "			,c as ( "
			+ "			select case when null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD' then (select value::numeric from EXCHANGE_RATE_TABLE e where e.currency=a.currency order by ex_date desc limit 1) else ex.value::numeric end as exg_rate, b.pol, b.port_sequence,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "			b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "			b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "			b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40* a.flexi_40 as flexi_40,b.di20 * a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "			from b inner join a on a.pol= b.pol "
			+ "         left join exchange_rate_table ex on ex_date=sailing_dt "
			+ "			where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "			select round(COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / exg_rate,'0'),2) as bcAmount, "
			+ "			COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as TcAmount, "
			+ "			 pol as port, port_sequence as polSeq from c group by pol,exg_rate, port_sequence";
	
	
	public static final String AGENYC_CRC1 ="with a as (select from_dt ,to_dt, pol,currency,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
	+ "						flexi_20,flexi_40 from "
	+ "						other_port_cost where rate_type = 'AGENCY CRC' and pol in('CNSHA','CNTAO','CNNGB','CNSHK','CNXMN','CNDCB')), "
	+ "						b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
	+ "						d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' "
	+ "						and voyage_id=? and pol in('CNSHA','CNTAO','CNNGB','CNSHK','CNXMN','CNDCB') "
	+ "			          union "
	+ "			         select sailing_dt,voyage_id,pod, pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
	+ "			 			d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' "
	+ "			 		and voyage_id=? and pod in('CNSHA','CNTAO','CNNGB','CNSHK','CNXMN','CNDCB') and shipment='FI/CY' "
	+ "			 "
	+ "			 union all "
	+ "			 select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 "
	+ "			 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v "
	+ "			inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id in ('CNSHA','CNTAO','CNNGB','CNSHK','CNXMN','CNDCB','KRPUS','KRKAN') "
	+ "			and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "
	+ " "
	+ "						,c as ( "
	+ "						select case when null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD' then (select value::numeric from EXCHANGE_RATE_TABLE e where e.currency=a.currency order by ex_date desc limit 1) else ex.value::numeric end as exg_rate, b.pol, b.port_sequence,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
	+ "						b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
	+ "						b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
	+ "						b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40* a.flexi_40 as flexi_40,b.di20 * a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
	+ "						from b inner join a on a.pol= b.pol "
	+ "			         left join exchange_rate_table ex on ex_date=sailing_dt "
	+ "						where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
	+ "						select round(COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / exg_rate,'0'),2) as bcAmount, "
	+ "						COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as TcAmount, "
	+ "						 pol as port, port_sequence as polSeq from c where port_sequence::int=?  group by pol,exg_rate, port_sequence limit 1";
	
	public static final String GET_FLS_PORT_PAIR_TERMINAL = "select port_sequence||'-'||from_port_id as pol_with_seq,trim(from_port_id) as pol,port_sequence as port_sequence,case when avt.status='Close' and avt.status IS NOT NULL THEN 'Y' ELSE 'N' end as voyageclose, pw.voyage is not null as pendingWPRClosed from voyage_port vp left join actual_voyage_time avt on avt.voyage_no = vp.voyage_id left join pending_wpr pw on pw.voyage = vp.voyage_id and null_or_empty(pw.locked_by) = false where is_next_voyage !='Y' and voyage_id =? order by port_sequence";
	
	public static final String LASHING ="with a as (select from_dt,to_dt, pol,currency,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "			flexi_20,flexi_40 from "
			+ "			other_port_cost where rate_type = 'Lashing' and pol =?), "
			+ "			b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
			+ "			d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' "
			+ "			and voyage_id=? and pol in('KRPUS') "
			+" union all "
			+ "  select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/TK' "
			+ " union all"
			+ " select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK') "
			+ "			,c as ( "
			+ "			select case when null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD' then (select value::numeric from EXCHANGE_RATE_TABLE e where e.currency=a.currency order by ex_date desc limit 1)else ex.value::numeric end as exg_rate, b.pol, b.port_sequence,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "			b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "			b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "			b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40* a.flexi_40 as flexi_40,b.di20 * a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "			from b inner join a on a.pol= b.pol "
			+ "         left join exchange_rate_table ex on ex_date=sailing_dt "
			+ "			where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ "			select round(COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / exg_rate,'0'),2) as bcAmount, "
			+ "			COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as TcAmount, "
			+ "			 pol as port, port_sequence as polSeq from c group by pol,exg_rate, port_sequence";
	
	public static final String GET_FLS_PORT_PAIR_TERMINALs = "select distinct * from (select distinct port_sequence||'-'||pol as pol_with_seq,"
			+ " trim(pol) as pol,port_sequence::int as  port_sequence"
			+ " from loading_summary where voyage_id=? "
			+ " and loading_id not in (select loading_id from loading_summary where flag::int<=1 "
			+ "  and pod  in (select port_code from port_master where country_id='C0017') and pol "
			+ "  in (select port_code from port_master where country_id='C0017') and fpod  "
			+ "  in (select port_code from port_master where country_id='C0017') and voyage_id in "
			+ " (select voyage_id from voyage ) ))ls order by port_sequence::int";

	public static final String updateEstimatesSlot1 = " update estimates_dtl set charges=?,debit=?,credit=? where costtype='Slot Cost' and  voyage_code =? and  port=? and port_sequence::text=? and pod=? and pod_sequence::text=? and nullif(journal_no,'') is not null ";

public static final String updateEstimatesTHC1 = " update estimates_dtl set charges=?,debit=?,credit=? where costtype='THC Cost' and  voyage_code =? and  port=? and port_sequence::text=?  and nullif(journal_no,'') is not null ";

 
public static String updateEstimatesPortCost1=" update estimates_dtl set charges = ?,debit = ?,credit= ? where costtype='Port Cost' and  voyage_code =? and  port=? and port_sequence::text=?  and nullif(journal_no,'') is not null ";

public static String updateEstimatesbunkerGOcost1 =" update estimates_dtl set charges=?,debit=?,credit=? where costtype='Bunker GO Cost' and  voyage_code =?  and nullif(journal_no,'') is not null ";

public static String updateEstimatesbunkercost1 =" update estimates_dtl set charges=?,debit=?,credit=? where costtype='Bunker FO Cost' and  voyage_code =?  and nullif(journal_no,'') is not null ";


public static final String updateEstimatescharterhire1 = " update estimates_dtl set charges=?,debit=?,credit=? where costtype='Charter Hire Cost' and  voyage_code =?  and nullif(journal_no,'') is not null ";

public static final String LASHING_Galex_Cix ="with a as (select '01/01/2018', now(), ?,'SGD'::character varying as currency, 3 as m20, 3 as m40, 3 as m45, 3 as d20, 3 as d40, 3 as d45, 3 as r20, 3 as r40, 3 as oog20, 3 as oog40, 3 as imco_20, 3 as imco_40, "
		+ "			 3 as flexi_20, 3 as flexi_40 ), "
		+ "			b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40, "
		+ "			d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' "
		+ "			and voyage_id=? and pol = ? and PORT_SEQUENCE = ?"
		+ " 		union all "
		+ "  		select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? "
		+ " 		union all"
		+ " 		select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000') "
		+ "			,c as ( "
		+ "			select case when null_or_empty(ex.value::numeric,1)=1 and 'SGD' <> 'USD' then (select value::numeric from EXCHANGE_RATE_TABLE e where e.currency=a.currency order by ex_date desc limit 1)else ex.value::numeric end as exg_rate, b.pol, b.port_sequence,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
		+ "			b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
		+ "			b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
		+ "			b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40* a.flexi_40 as flexi_40,b.di20 * a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
		+ "			from b inner join a on ?= b.pol "
		+ "         left join exchange_rate_table ex on ex_date=sailing_dt "
		+ "			where coalesce(sailing_dt , now()) between '01/01/2018' and now() ) "
		+ "			select round(COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / exg_rate,'0'),2) as bcAmount, "
		+ "			COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as TcAmount, "
		+ "			 pol as port, port_sequence as polSeq from c group by pol,exg_rate, port_sequence";

public static final String LASHING_Galex_Cix_voyage ="with a as (select '01/01/2018' :: timestamp with time zone as from_dt , now() as to_dt ,''::character varying(20) as pol,'SGD'::character varying(20) as currency, 3 as m20,3 as m40,3 as m45,3 as d20,3 as d40,3 as d45,3 as r20,3 as r40,3 as oog20,3 as oog40,3 as imco_20,3 as imco_40, "
		+ "			3 as flexi_20,3 as flexi_40), "
		+ "e as( "
		+ "select from_dt , to_dt, pol,currency,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, flexi_20,flexi_40 from other_port_cost where rate_type = 'Lashing' and pol = 'KRPUS' "
		+ "), "
		+ "			b as(  select sailing_dt,v.voyage_id,pol,v.port_sequence,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary v inner join voyage vp on v.voyage_id = vp.voyage_id where v.voyage_id = ? and (sector_id = 'GALEX' or sector_id = 'CIX') and slot_code = 'BA1000' "
		+ "			 union all "
		+ "			  select sailing_dt,v.voyage_id,pod,v.pod_seq,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary  v inner join voyage vp on v.voyage_id = vp.voyage_id where v.voyage_id = ? and (sector_id = 'GALEX' or sector_id = 'CIX') and slot_code = 'BA1000' "
		+ "			 union all "
		+ "			 select sailing_dt,v.voyage_id,pod,v.pod_seq,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary v inner join voyage vp on v.voyage_id = vp.voyage_id  where v.voyage_id = ? and (sector_id = 'GALEX' or sector_id = 'CIX') and approved_by is not null and  (v.voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y')   AND SLOT_CODE='BA1000') "
		+ "			,c as ( "
		+ "			select case when null_or_empty(ex.value::numeric,1)=1 then (select value::numeric from EXCHANGE_RATE_TABLE ee where ee.currency=a.currency order by ex_date desc limit 1)else ex.value::numeric end as exg_rate,b.pol, b.port_sequence,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
		+ "			b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
		+ "			b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
		+ "			b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
		+ "			from b inner join e as a on a.pol = b.pol left join exchange_rate_table ex on ex_date=sailing_dt and a.currency=ex.currency where coalesce(sailing_dt , now()) between from_dt and to_dt and b.pol = 'KRPUS' "
		+ " "
		+ "			union all "
		+ "			select case when null_or_empty(ex.value::numeric,1)=1 then (select value::numeric from EXCHANGE_RATE_TABLE e where e.currency=a.currency order by ex_date desc limit 1) else ex.value::numeric end as exg_rate,b.pol, b.port_sequence,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
		+ "			b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
		+ "			b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
		+ "			b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
		+ "			from b inner join a on coalesce(sailing_dt , now()) between from_dt and to_dt left join exchange_rate_table ex on ex_date=sailing_dt and a.currency=ex.currency) "
		+ "			select round(COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / max(exg_rate),'0'),2) as bcAmount, "
		+ "		COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as TcAmount, "
		+ "		pol as port, port_sequence as polSeq from c group by pol, port_sequence order by port_sequence ::numeric";


public static final String LASHING_Galex_Cix_voyage1 ="with a as (select '01/01/2018' :: timestamp with time zone as from_dt , now() as to_dt ,''::character varying(20) as pol,'SGD'::character varying(20) as currency, 3 as m20,3 as m40,3 as m45,3 as d20,3 as d40,3 as d45,3 as r20,3 as r40,3 as oog20,3 as oog40,3 as imco_20,3 as imco_40, "
+ "					3 as flexi_20,3 as flexi_40), "
+ "		e as( "
+ "		select from_dt , to_dt, pol,currency,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, flexi_20,flexi_40 from other_port_cost where rate_type = 'Lashing' and pol = 'KRPUS' "
+ "		), "
+ "					b as(  select sailing_dt,v.voyage_id,pol,v.port_sequence,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary v inner join voyage vp on v.voyage_id = vp.voyage_id where v.voyage_id = ? and (sector_id = 'GALEX' or sector_id = 'CIX') and slot_code = 'BA1000' "
+ "					 union all "
+ "					  select sailing_dt,v.voyage_id,pod,v.pod_seq,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary  v inner join voyage vp on v.voyage_id = vp.voyage_id where v.voyage_id = ? and (sector_id = 'GALEX' or sector_id = 'CIX') and slot_code = 'BA1000' "
+ "					 union all "
+ "					 select sailing_dt,v.voyage_id,pod,v.pod_seq,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary v inner join voyage vp on v.voyage_id = vp.voyage_id  where v.voyage_id = ? and (sector_id = 'GALEX' or sector_id = 'CIX') and approved_by is not null and  (v.voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y')   AND SLOT_CODE='BA1000') "
+ "					,c as ( "
+ "					select case when null_or_empty(ex.value::numeric,1)=1 then (select value::numeric from EXCHANGE_RATE_TABLE ee where ee.currency=a.currency order by ex_date desc limit 1)else ex.value::numeric end as exg_rate,b.pol, b.port_sequence,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
+ "					b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
+ "					b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
+ "					b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
+ "					from b inner join e as a on a.pol = b.pol left join exchange_rate_table ex on ex_date=sailing_dt and a.currency=ex.currency where coalesce(sailing_dt , now()) between from_dt and to_dt and b.pol = 'KRPUS' "
+ "		  "
+ "					union all "
+ "					select case when null_or_empty(ex.value::numeric,1)=1 then (select value::numeric from EXCHANGE_RATE_TABLE e where e.currency=a.currency order by ex_date desc limit 1) else ex.value::numeric end as exg_rate,b.pol, b.port_sequence,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
+ "					b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
+ "					b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
+ "					b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
+ "					from b inner join a on coalesce(sailing_dt , now()) between from_dt and to_dt left join exchange_rate_table ex on ex_date=sailing_dt and a.currency=ex.currency) "
+ "					select round(COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / max(exg_rate),'0'),2) as bcamount, "
+ "				COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as TcAmount, "
+ "				pol as port, port_sequence as polSeq from c where port_sequence::int=? group by pol, port_sequence order by port_sequence ::numeric limit 1";

public static final String LASHING_Xiamen_1001 ="with a as (select '01/01/2018' :: timestamp with time zone as from_dt , now() as to_dt ,''::character varying(20) as pol,'SGD'::character varying(20) as currency, 3 as m20,3 as m40,3 as m45,3 as d20,3 as d40,3 as d45,3 as r20,3 as r40,3 as oog20,3 as oog40,3 as imco_20,3 as imco_40, "
		+ "3 as flexi_20,3 as flexi_40), "
		+ "b as(  select sailing_dt,v.voyage_id,pol,v.port_sequence,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary v inner join voyage vp on v.voyage_id = vp.voyage_id where v.voyage_id = ? and slot_code = 'BA1000' and pol=? "
		+ "union all "
		+ "select sailing_dt,v.voyage_id,pod,v.pod_seq,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary  v inner join voyage vp on v.voyage_id = vp.voyage_id where v.voyage_id = ? and pod=?  and slot_code = 'BA1000' "
		+ "union all "
		+ "select sailing_dt,v.voyage_id,pod,v.pod_seq,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary v inner join voyage vp on v.voyage_id = vp.voyage_id  where v.voyage_id = ?  and approved_by is not null and  (v.voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y')   AND SLOT_CODE='BA1000') "
		+ ",c as ( "
		+ "select case when null_or_empty(ex.value::numeric,1)=1 then (select value::numeric from EXCHANGE_RATE_TABLE ee where ee.currency=a.currency order by ex_date desc limit 1)else ex.value::numeric end as exg_rate,b.pol, b.port_sequence,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
		+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
		+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
		+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
		+ "from b inner join a on a.pol = b.pol left join exchange_rate_table ex on ex_date=sailing_dt and a.currency=ex.currency where coalesce(sailing_dt , now()) between from_dt and to_dt "
		+ " "
		+ "union all "
		+ "select case when null_or_empty(ex.value::numeric,1)=1 then (select value::numeric from EXCHANGE_RATE_TABLE e where e.currency=a.currency order by ex_date desc limit 1) else ex.value::numeric end as exg_rate,b.pol, b.port_sequence,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
		+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
		+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
		+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
		+ "from b inner join a on coalesce(sailing_dt , now()) between from_dt and to_dt left join exchange_rate_table ex on ex_date=sailing_dt and a.currency=ex.currency) "
		+ "select round(COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / max(exg_rate),'0'),2) as bcAmount, "
		+ "COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as TcAmount, "
		+ "pol as port, port_sequence as polSeq from c group by pol, port_sequence order by port_sequence ::numeric";

public static final String UPDATE_LOADING_STATUS = " update loading_summary set estimated = ? where loading_id = ? ";

public static final String UPDATE_LOADING_TAX_STATUS = " update loading_summary set estimated_tax = ? where loading_id = ? ";

public static final String AGENCY_COST_CHK = "with t as ( "
		+ "select distinct  voyage,port, port_sequence::int,'HUSBANDRY FEE'::text as charge_type,husbandary_fee bc_amount,now() "
		+ "from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
		+ "union "
		+ "select distinct  voyage,port, port_sequence::int,'COMMUNICATION'::text as charge_type,communication bc_amount, now() "
		+ "from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
		+ " "
		+ "union "
		+ " "
		+ "select  voyage,port, port_sequence::int,'CONVEYANCE'::text as charge_type,conyeyance bc_amount,now() "
		+ "from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
		+ " "
		+ "union "
		+ " "
		+ "select distinct  voyage,port, port_sequence::int,'COURIER',courier bc_amount,now() "
		+ "from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
		+ "union "
		+ "select distinct  voyage,port, port_sequence::int,'OTHER'::text as charge_type,other bc_amount,now() "
		+ "from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
		+ "union "
		+ "select distinct  voyage,port, port_sequence::int,'BOX COMISSION'::text as charge_type, "
		+ "box_comission as bc_amount ,now() "
		+ "from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
		+ "union "
		+ "select distinct  voyage,port, port_sequence::int,'SUPERVISION FEE'::text as charge_type, "
		+ "supervision_fees as bc_amount ,now() "
		+ "from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
		+ "union "
		+ "select distinct  voyage,port, port_sequence::int,'STAMP DUTY AND POST STAMPS'::text as charge_type, "
		+ "stamp_duty_post_stamps as bc_amount ,now() "
		+ "from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
		+ "union "
		+ "select distinct  voyage,port, port_sequence::int,'ADMINISTRATIVE FEE'::text as charge_type, "
		+ "administrative_fee as bc_amount ,now() "
		+ "from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
		+ "union "
		+ "select distinct  voyage,port, port_sequence::int,'TRANSPORTATION & SUNDRIES'::text as charge_type, "
		+ "transportation_sundries_fee as bc_amount ,now() "
		+ "from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
		+ " union "
		+ "select distinct  voyage,port, port_sequence::int,'CORRESPONDENCE'::text as charge_type, "
		+ "correspondence as bc_amount ,now() "
		+ "from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
		+ "union "
		+ "select distinct  voyage,port, port_sequence::int,'CUSTOMS CLEARANCE'::text as charge_type, "
		+ "customs_clearance as bc_amount ,now() "
		+ "from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
		+ "union "
		+ "select distinct  voyage,port, port_sequence::int,'CAR HIRE'::text as charge_type, "
		+ "car_hire as bc_amount ,now() "
		+ "from view_agency_tariff_calc where voyage=? and port_sequence::int=? "
		+ " union "
		+ " select distinct  voyage,port, port_sequence::int,'GST'::text as charge_type, "
		+ " gst as bc_amount ,now()  "
		+ " from view_agency_tariff_calc where voyage=? and port_sequence::int=?  "
		+ " union "
		+ " select distinct  voyage,port, port_sequence::int,'DARDANELLES IN'::text as charge_type, "
		+ " dardanelles_in as bc_amount ,now()  "
		+ " from view_agency_tariff_calc where voyage=? and port_sequence::int=?  "
		+ " union "
		+ " select distinct  voyage,port, port_sequence::int,'DARDANELLES OUT'::text as charge_type, "
		+ " dardanelles_out as bc_amount ,now()  "
		+ " from view_agency_tariff_calc where voyage=? and port_sequence::int=?  "
		+ " union "
		+ " select distinct  voyage,port, port_sequence::int,'COMMUNICATIONS DARDANELLES IN'::text as charge_type, "
		+ " communications_dardanelles_in as bc_amount ,now()  "
		+ " from view_agency_tariff_calc where voyage=? and port_sequence::int=?  "
		+ " union "
		+ " select distinct  voyage,port, port_sequence::int,'COMMUNICATIONS DARDANELLES OUT'::text as charge_type, "
		+ " communications_dardanelles_out as bc_amount ,now()  "
		+ " from view_agency_tariff_calc where voyage=? and port_sequence::int=?  "
		+ " union "
		+ " select distinct  voyage,port, port_sequence::int,'INFORMATION SERVICE FEE'::text as charge_type, "
		+ " information_service_fees as bc_amount ,now()  "
		+ " from view_agency_tariff_calc where voyage=? and port_sequence::int=?  "
		+ " union "
		+ " select distinct  voyage,port, port_sequence::int,'BERTHING FACILITATE FEE'::text as charge_type, "
		+ " berthing_facilitate_fees as bc_amount ,now()  "
		+ " from view_agency_tariff_calc where voyage=? and port_sequence::int=?  "
		+ " union "
		+ " select distinct  voyage,port, port_sequence::int,'SLOT KILL IMPORT'::text as charge_type, "
		+ " slot_kill_imports as bc_amount ,now()  "
		+ " from view_agency_tariff_calc where voyage=? and port_sequence::int=?  "
		+ " union "
		+ " select distinct  voyage,port, port_sequence::int,'SLOT KILL EXPORT'::text as charge_type, "
		+ " slot_kill_exports as bc_amount ,now()  "
		+ " from view_agency_tariff_calc where voyage=? and port_sequence::int=?  "
		+ " ) "
		+ " "
		+ ",final as (select sum(bc_amount) bc_amount from t) "
		+ "select case when ((?+2>=bc_amount) and (?-2<=bc_amount)) then true else false end as check from final";

public static final String GET_NLRTM_CUS_COUNT = "select count(*) from loading_summary   where voyage_id= ? and pol=? and port_sequence=? and mlo = 'C02115'";

public static final String GET_DEHAM_CUS_COUNT = "select count(*) from loading_summary   where voyage_id= ? and pol=? and port_sequence=? and mlo = 'C02115'";

public static final String GET_NLRTM_CUS_COUNT_APPROVED = "select count(*) from loading_summary   where voyage_id= ? and pol=? and port_sequence=? and mlo = 'C02115' and approved_by is not null";

public static final String GET_BUNKER_FO_COST = " select round(COALESCE(FO_BUNKER_CONSUMPTION_COST,'0')::numeric,2) as fuelOilCost from voyage_details where voyage = ? ";

public static final String GET_BUNKER_GO_COST = " select round(COALESCE(GO_BUNKER_CONSUMPTION_COST,'0')::numeric,2) as gasOilCost from voyage_details where voyage = ? ";

public static final String GET_BUNKER_VLSFO_COST = " select round(COALESCE(fovls_bunker_consumption_cost,'0')::numeric,2) as vlsfoCost from voyage_details where voyage = ? ";

public static final String GET_BUNKER_LSMGO_COST = " select round(COALESCE(gols_bunker_consumption_cost,'0')::numeric,2) as lsmgoCost from voyage_details where voyage = ? ";

public static final String TALLY_NEW = "select round(bcAmountOpr,2) as tallyCost from get_tally_cost(?,?,?) order by tcAmountOpr desc limit 1";

public static final String AGENYC_CRC_NEW ="select round(bcAmountOpr,2) as agencyCrc from get_crc_cost(?,?,?) order by  tcAmountOpr desc limit 1";

public static final String LASHING_GALEX_CIX_NEW_ONE = "select round(bcAmountOpr,2) as lashingCost from get_lashing_cost(?,?,?) order by  tcAmountOpr desc limit 1";

public static final String TERMINAL_STEVEDORE_NEW = " select round(bcAmountOpr,2) as terminalCost from get_terminal_stevedore_cost(?,?,?) order by  tcAmountOpr desc limit 1 ";

public static final String TERMINAL_STEVEDORE_NEW_THLCH = " select round(bcAmountOpr,2) as terminalCost from get_terminal_stevedore_cost_thlch(?,?,?) order by  tcAmountOpr desc limit 1 ";

public static final String GET_AWRP_COST = " select round(COALESCE(awrp,0)::numeric,2) as awrp from voyage_details where voyage = ? ";

public static final String GET_EWRI_COST = " select round(COALESCE(ewri,0)::numeric,2) as ewri from voyage_details where voyage = ? ";

public static final String GET_MISC_COST = " select round(COALESCE(misc_cost,0)::numeric,2) as misc_cost from voyage_details where voyage = ? ";

public static final String VSL_FLAG_CHK = "select CASE WHEN (null_or_empty(mktg_flag,'') = 'PKG-MKTG') then true ELSE false end from voyage where voyage_id = ? ";

public static final String sgetPortPerformanceNCostIgnoreMLSYA = "select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id end ) as TO_PORT_ID,to_port_id as pod, "
			+ "coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
			+ "coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
			+ "coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
			+ " (select round(bcAmountOpr,2) as ipaStevedoringcost from get_IPA_stevedoring_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text) order by  tcAmountOpr desc limit 1) as ipaStevedoringcost, "
			+ "(select case when vp.PORT_SEQUENCE::text is not null "
			+ "then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty),0) as thccost  from cal_thc_cost_optz(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) "
			+ "else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost, "
			+ "(select case when vp.PORT_SEQUENCE::text is not null "
			+ "then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost),0) as thccost  from cal_thc_cost_psa(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text)) else 0 end "
			+ "from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCostPsa "
			+ "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "WHERE  vp.voyage_id= ? and FROM_PORT_ID not IN ('MYPKG','MYPKL')";

public static final String sgetPortPerformanceNCostOFHMLYSA ="select * from ( "
		+ "( "
		+ "	select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id 	  end ) as TO_PORT_ID,to_port_id as pod, "
		+ "	coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
		+ "	coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
		+ "	coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
		+ "	coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
		+ "	coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
		+ "	 (select round(bcAmountOpr,2) as ipaStevedoringcost from get_IPA_stevedoring_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text) order by  tcAmountOpr desc limit 1) as         ipaStevedoringcost,(select case when vp.PORT_SEQUENCE::text is not null "
		+ "	then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty),0) as thccost  from cal_thc_cost_optz(vp.voyage_id,FROM_PORT_ID ,        vp.PORT_SEQUENCE::text))else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost "
		+ "	from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
		+ "	left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
		+ "	left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
		+ "	left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
		+ "	left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
		+ "	left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
		+ "	left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
		+ "	WHERE  vp.voyage_id= ? and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null) and FROM_PORT_ID not in ('MYPKG','MYPKL') "
		+ ") "
		+ "			  "
		+ "union "
		+ " "
		+ "( "
		+ " "
		+ "	select  vp.voyage_id,vp.PORT_SEQUENCE||'-'||FROM_PORT_ID as FROM_PORT_ID,FROM_PORT_ID as pol,(vp.PORT_SEQUENCE+1)||'-'||(case when to_port_id='' then null else to_port_id        end ) as TO_PORT_ID,to_port_id as pod, "
		+ "	coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
		+ "	coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vpe.MIS_COST,'0') as MIS_COST, "
		+ "	coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vpe.MIS_COST,'0'),0) as total   , "
		+ "	coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
		+ "	coalesce(LOADING_MOVES,'0')  AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF, "
		+ "	(select round(bcAmountOpr,2) as ipaStevedoringcost from get_IPA_stevedoring_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text) order by  tcAmountOpr desc limit 1) as        ipaStevedoringcost,(select case when vp.PORT_SEQUENCE::text is not null "
		+ "	then (select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty),0) as thccost  from cal_thc_cost_optz(vp.voyage_id,FROM_PORT_ID,        vp.PORT_SEQUENCE::text))  else 0 end from voyage_port where voyage_id =vp.voyage_id and from_port_id=FROM_PORT_ID and port_sequence=vp.PORT_SEQUENCE) as thcCost "
		+ "	from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
		+ "	left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
		+ "	left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
		+ "	left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
		+ "	left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
		+ "	left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
		+ "	left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
		+ "	WHERE  vp.voyage_id= ? and vp.IS_NEXT_VOYAGE ='Y' and FROM_PORT_ID not in ('MYPKG','MYPKL')   order by vp.voyage_id,vp.PORT_SEQUENCE asc limit 1 "
		+ " "
		+ ") "
		+ "       ) A   order by voyage_id,PORT_SEQUENCE asc";

public static final String GET_off_HIRE_COST = "select sum(fullcharter_hire_amt) as Offhiredeductions from calc_off_hire(?)";

/*public static final String GET_BunkerLowSulphurGasOil = "select sum(off_hire_total_do_rate) as OffhireLowSulphurGasOil from VIEW_VOY_OFF_DAYS where voyage_id=?";

public static final String GET_LowSulphurFuelOil = "select sum(off_hire_total_fo_rate) as LowSulphurFuelOil from VIEW_VOY_OFF_DAYS where voyage_id=?";*/

public static final String GET_BunkerGasOil = " select sum(off_hire_total_do_rate) as OffhireGasOil from VIEW_VOY_OFF_DAYS where voyage_id = ? ";

public static final String GET_BunkerFuelOil = " select sum(off_hire_total_fo_rate) as OffhireFuelOil from VIEW_VOY_OFF_DAYS where voyage_id = ? ";

public static final String GET_BunkerLowSulphurGasOil = " select sum(off_hire_total_do_ls_rate) as OffhireLowSulphurGasOil from VIEW_VOY_OFF_DAYS where voyage_id = ? ";

public static final String GET_BunkerLowSulphurFuelOil = " select sum(off_hire_total_fo_vls_rate) as OffhireVeryLowSulphurFuelOil from VIEW_VOY_OFF_DAYS where voyage_id = ? ";

public static final String GET_OFF_HIRE_DATE = "select OFFHIRE_fromdate,OFFHIRE_todate from fn_statement_vsl_particulars(?)";

public static final String GET_FreightTax_Teus = "select rate * no_of_teus as sector_wise_rate  from freight_tax_tariff fxt left join loading_summary lo on fxt.pod = lo.pod where lo.voyage_id = ? and lo.pol = 'THLCH'  and lo.billing_terms = 'DF' and coalesce(sailing_dt , now()) between from_dt and to_dt";

public static final String GET_FreightTax_invoiceamt = "select null_or_empty(sum(debit),0) as debit from general_ledger  where voyage_code = ? and port_code  = 'THLCH' and particulars like '%MIN%'  and sl_no = 0";

public static final String GET_get_Aqaba_port_RebateAmt = "select provision from get_Aqaba_port_RebateAmt(?,?)";

public static final String GET_MISC_PORT_COST = " select total from get_misc_cost(?,?,?) ";

public static final String GET_MISC_PORT_COST_COUNT = ""
		+ "with a as( with t1 as ( select departure_id, round((cost / exchange)::numeric) as amount from departure_des_detail "
		+ "where cost_type = 'MARSALINER Expenses' group by departure_id,cost,exchange ) "
		+ "select distinct hdr.voyage_no, hdr.port_id, hdr.port_sequence, coalesce(sum(amount),0) as total from vessel_departure_hdr hdr "
		+ "left join t1 on t1.departure_id = hdr.departure_id where hdr.voyage_no = ? and hdr.port_id = ? and hdr.port_sequence = ? "
		+ "group by hdr.voyage_no,hdr.port_id,hdr.port_sequence order by port_sequence ) "
		+ "select coalesce(a.total,0) as total from voyage_port vp left join a on a.voyage_no= vp.voyage_id and a.port_sequence::int = vp.port_sequence::int "
		+ "where is_next_voyage != 'Y' and voyage_id = ? and vp.from_port_id = ? and vp.port_sequence::varchar = ? order by vp.port_sequence::int";

public static final String GET_CharterersLiabilityCover = "SELECT round(COALESCE(cl,0)::numeric,2) as cl FROM VOYAGE_DETAILS WHERE VOYAGE= ?";

public static final String GET_awrp = "SELECT round(COALESCE(awrp,0)::numeric,2) as awrp FROM VOYAGE_DETAILS WHERE VOYAGE= ?";

public static final String GET_EWRI = "SELECT round(COALESCE(ewri,0)::numeric,2) as ewri FROM VOYAGE_DETAILS WHERE VOYAGE= ?";

public static final String GET_KR = "SELECT round(COALESCE(kr,0)::numeric,2) as kr FROM VOYAGE_DETAILS WHERE VOYAGE= ?";

public static final String GET_LOH = "SELECT round(COALESCE(loh,0)::numeric,2) as loh FROM VOYAGE_DETAILS WHERE VOYAGE= ?";

public static final String GET_CREW_BONUS = "SELECT round(COALESCE(crew_bonus,0)::numeric,2) as crew_bonus FROM VOYAGE_DETAILS WHERE VOYAGE= ?";

public static final String GET_ARMED_GUARDS = "SELECT round(COALESCE(armed_guard_cost,0)::numeric,2) as armed_guard_cost FROM VOYAGE_DETAILS WHERE VOYAGE= ?";

public static final String GET_CHARTER_HIRE_COST_WITH_OFF_HIRE_DEDUCTION_COUNT = "with a as ( "
		+ " select U.voyage_id voyage_id,ACTUAL_CHARTER_AMT,charter_hire_amount as full_charter_hire_amount,PROFORMA_CHARTER_COST,coalesce(Y.NOOFDAYS,'0') AS OFFDAYS ,jv_charter_hire_amount,add_commision "
		+ "  from fn_CHARTER_HIRE_MASTER_NEW(?) u left outer join  VIEW_VOY_OFF_DAYS Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=?  limit 1 "
		+ " ),b as ( "
		+ " select  distinct U.voyage_id voyage_id,  round(coalesce((select sum(fullcharter_hire_amt) from calc_off_hire(U.VOYAGE_ID)),'0'),2) as off_hire_charter_amount, "
		+ "  off_hire_total_fo_rate, off_hire_total_do_rate,off_hire_total_bunkerclaim "
		+ "		    from fn_CHARTER_HIRE_MASTER_NEW(?) u left outer join  (select voyage_id, sum(coalesce(off_hire_total_fo_rate,'0')) as off_hire_total_fo_rate,sum(coalesce(off_hire_total_do_rate,'0')) as off_hire_total_do_rate,sum(coalesce(off_hire_total_bunkerclaim,'0')) as off_hire_total_bunkerclaim from VIEW_VOY_OFF_DAYS group by voyage_id) Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=? group by U.voyage_id, off_hire_total_fo_rate,off_hire_total_do_rate,off_hire_total_bunkerclaim "
		+ " ) "
		+ " select count(*) from a,b where a.voyage_id=b.voyage_id";

public static final String GET_CHARTER_HIRE_COST_WITH_OFF_HIRE_DEDUCTION = "with a as ( "
		+ " select U.voyage_id voyage_id,ACTUAL_CHARTER_AMT,charter_hire_amount as full_charter_hire_amount,PROFORMA_CHARTER_COST,coalesce(Y.NOOFDAYS,'0') AS OFFDAYS ,jv_charter_hire_amount,add_commision "
		+ "  from fn_CHARTER_HIRE_MASTER_NEW(?) u left outer join  VIEW_VOY_OFF_DAYS Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=?  limit 1 "
		+ " ),b as ( "
		+ " select  distinct U.voyage_id voyage_id,  round(coalesce((select sum(fullcharter_hire_amt) from calc_off_hire(U.VOYAGE_ID)),'0'),2) as off_hire_charter_amount, "
		+ "  off_hire_total_fo_rate, off_hire_total_do_rate,off_hire_total_bunkerclaim "
		+ "		    from fn_CHARTER_HIRE_MASTER_NEW(?) u left outer join  (select voyage_id, sum(coalesce(off_hire_total_fo_rate,'0')) as off_hire_total_fo_rate,sum(coalesce(off_hire_total_do_rate,'0')) as off_hire_total_do_rate,sum(coalesce(off_hire_total_bunkerclaim,'0')) as off_hire_total_bunkerclaim from VIEW_VOY_OFF_DAYS group by voyage_id) Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=? group by U.voyage_id, off_hire_total_fo_rate,off_hire_total_do_rate,off_hire_total_bunkerclaim "
		+ " ) "
		+ " select round(COALESCE(full_charter_hire_amount - off_hire_charter_amount,0),2) from a,b where a.voyage_id=b.voyage_id";

public static final String GET_IPA_STEVEDORE_COUNT = " select count(*) from get_IPA_stevedoring_cost(?,?,?) ";

public static final String GET_IPA_STEVEDORING_NEW = " select round(bcAmountOpr,2) as bcAmountOpr from get_IPA_stevedoring_cost(?,?,?) order by tcAmountOpr desc limit 1 ";

public static final String GET_AUDIT_COST_COUNT = " with a as(select case when (select count(*) from voyage left join voyage_port using (voyage_id) where voyage_id = ? "
		+ " and vessel_optr not in ('MARSALINER') and from_port_id in ('NSICT','NSIGT','GTI','IJNPT','BMCT'))>0 then true else false end countStatus) " 
		+ " select case when countStatus = true then 1 else 0 end as status from a ";

public static final String GET_AUDIT_COST_COUNT_NEW = " select count(*) from voyage_details where voyage = ? ";

public static final String GET_AUDIT_COST = " select round(COALESCE(audit_cost,0)::numeric,2) as audit_cost from voyage_details where voyage = ? ";

public static String GET_MISC_COST_DUPLICATE_OTHER_COUNT = " select count(*) as count from estimates_dtl where costtype = 'Other Cost' and VOYAGE_CODE = ? "
		+ " and port = ? and PORT_SEQUENCE = ? and journal_no is not null and journal_no != '' and acct_head_code = ? and acct_head_code_cr = ? ";

public static final String GET_OVERTIME_CHARGES_COUNT = " with a as (select case when ? in ('SAGT','CICT','JCT') then true else false end as countStatus) select case when countStatus = true then 1 else 0 end as status from a ";

public static final String GET_AUDIT_COST_APPLICABLE_PORT_LIST = " select port from audit_applicable_ports ";


public static String GET_ESTIMATES_COUNT = " select count(*) from estimates where voyage_code = ? ";

public static String GET_ESTIMATES_DTL_COUNT = " select count(*) from estimates_dtl where voyage_code = ? ";

public static String GET_AGENCY_AMOUNT_PKG_MKTG = " select CASE WHEN FROM_PORT_ID = 'MYPKG' THEN 0::double precision WHEN FROM_PORT_ID = 'MYPKL' THEN 0::double precision ELSE round(CAST(sum(coalesce(a.total, 0) + coalesce(b.total, 0)) AS numeric), 3) end as AGENCY_CHARGES "
		+ " from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
		+ " left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
		+ " left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
		+ " left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
		+ " left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
		+ " left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
		+ " left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
		+ " WHERE  vp.voyage_id= ? and FROM_PORT_ID = ? and vp.port_sequence = ? and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null) ";

public static String GET_AGENCY_AMOUNT_WITHOUT_PKG_MKTG = " select round(CAST(sum(coalesce(a.total, 0) + coalesce(b.total, 0)) AS numeric), 3) as AGENCY_CHARGES from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id "
		+ " and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
		+ " left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
		+ " left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
		+ " left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
		+ " left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
		+ " left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
		+ " WHERE  vp.voyage_id = ? and FROM_PORT_ID = ? and vp.port_sequence = ? and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null) ";

public static String GET_COST_OLD_COUNT = " select count(*) from estimates_dtl where voyage_code = ? and costtype = ? "
		+ " and null_or_empty(journal_no) = false and port = ? and port_sequence = ? ";

public static String GET_COST_OLD = " select coalesce(charges,0) as cost from estimates_dtl where voyage_code = ? and costtype = ? "
		+ " and null_or_empty(journal_no) = false and port = ? and port_sequence = ? ";

public static String GET_VOYAGE_TYPE = " select coalesce(third_party,'') as thirdParty from voyage where voyage_id = ? ";

public static String GET_ACTIVITY_TYPE = " select coalesce(activity_code,'') as activityCode from voyage where voyage_id = ? ";

public static String GET_RVC_APPROVE_COUNT = " select count(*) from estimates where voyage_code = ? ";

public static String GET_VOYAGE_CLOSE_COUNT = " select count(*) from estimates where voyage_code = ? ";

public static String GET_OWN_VOYAGE_APPROVE_COUNT = " select count(*) from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y' and voyage = ? ";

public static String GET_TP_VOYAGE_APPROVE_COUNT = " select count(*) from actual_voyage_time where null_or_empty(completion_date) = false and voyage_no = ? ";

public static String ESTIMATES_DTL_UPDATE = " update estimates_dtl set charges = ?, debit = ?, credit = ?, approved_amount = ?, "
		+ " additional_journal_no = (case when null_or_empty(additional_journal_no) = false then (additional_journal_no || ',' || ?) else ? end) "
		+ " where voyage_code = ? and costtype = ? and null_or_empty(journal_no) = false and port = ? and port_sequence = ? ";

public static String BREAKUP_UPDATE = " update agency_tariff_charge_amount set bc_amount = ? where voyage = ? and port = ? and port_sequence = ? and charge_type = ? ";

public static String GET_VOYAGE_RELATED_DETAILS = " select vessel_id as vesselCode, sector_id as sectorCode, vessel_optr as vesselOperator, "
		+ " activity_code as activityCode, third_party as thirdParty from voyage where voyage_id = ? ";

public static String GET_PORT_AMOUNT = " select coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF from voyage_port vp "
		+ " left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
		+ " left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
		+ " left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
		+ " left outer join VIEW_VOYAGE_MOVES r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
		+ " left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
		+ " left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
		+ " left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
		+ " WHERE  vp.voyage_id= ? and FROM_PORT_ID = ? and vp.port_sequence = ? and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null) ";

public static String BREAKUP_UPDATE_PORT = " update port_tariff_charge_amount set bc_amount = ?, tc_amount = ?, tax = ?, exchange_rate = ? "
		+ " where voyage = ? and port = ? and port_sequence = ? and charge_type = ? ";

public static String BREAKUP_DELETE_CHARGES = " delete from port_tariff_charge_amount where voyage = ? and port = ? and port_sequence = ? and charge_type = ? ";

public static String BREAKUP_DELETE_CHARGES_AGENCY = " delete from agency_tariff_charge_amount where voyage = ? and port = ? and port_sequence = ? and charge_type = ? ";

public static String AGENCY_TARIFF_CHARGE_SAVE = " insert into agency_tariff_charge_amount (voyage, port, port_sequence, charge_type, bc_amount, created_by, created_date) values (?,?,?,?,?,?,now()); ";

public static String GET_THC_COUNT = " select count(*) from cal_thc_cost_optz(?,?,?) ";

public static String GET_THC_AMOUNT = " select coalesce(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty),0) as thccost  from cal_thc_cost_optz(?,?,?) ";

public static String GET_TALLY_COUNT = " select count(*) from get_tally_cost(?,?,?) order by tcAmountOpr desc limit 1 ";

public static String GET_TALLY_AMOUNT = " select round(bcAmountOpr,2) as tallyCost from get_tally_cost(?,?,?) order by tcAmountOpr desc limit 1 ";

public static String BREAKUP_UPDATE_OTHER = " update other_expenses_charge_amount set bc_amount = ? where voyage = ? and port = ? and port_sequence = ? and charge_type = ? ";

public static String GET_AGENCY_CRC_COUNT = " select count(*) from get_crc_cost(?,?,?) order by tcAmountOpr desc limit 1 ";

public static String GET_AGENCY_CRC_AMOUNT = " select round(bcAmountOpr,2) as agencyCrc from get_crc_cost(?,?,?) order by tcAmountOpr desc limit 1 ";

public static String GET_LASHING_COUNT = " select count(*) from get_crc_cost(?,?,?) order by tcAmountOpr desc limit 1 ";

public static String GET_LASHING_AMOUNT = " select round(bcAmountOpr,2) as agencyCrc from get_crc_cost(?,?,?) order by tcAmountOpr desc limit 1 ";

public static String GET_TERMINAL_STEVEDORE_COUNT = " select count(*) from get_terminal_stevedore_cost(?,?,?) order by tcAmountOpr desc limit 1 ";

public static String GET_TERMINAL_STEVEDORE_AMOUNT = " select round(bcAmountOpr,2) as terminalCost from get_terminal_stevedore_cost(?,?,?) order by tcAmountOpr desc limit 1 ";

public static String GET_IPA_STEVEDORE_AMOUNT = " select round(bcAmountOpr,2) as bcAmountOpr from get_IPA_stevedoring_cost(?,?,?) order by tcAmountOpr desc limit 1 ";

public static String GET_AQABA_COUNT = " select count(*) from get_Aqaba_port_RebateAmt(?,?) ";

public static String GET_AQABA_AMOUNT = " select coalesce(provision,0) from get_Aqaba_port_RebateAmt(?,?) ";

public static String ADD_ADDITIONAL_JVPR_DETAILS = " insert into additional_jvpr_details (voyage_code, port, port_seq, costtype, journal_no, actual_amount, additional_actual_amount, differ_amount, created_by, created_dt) values (?,?,?,?,?,?,?,?,?,now()) ";

//public static final String sGetOtherCostList = " select estimatecode,costtype,ed.journal_no,to_char(jh.journal_date,'dd/mm/yyyy') as journal_date,ed.voyage_code ,CONCAT(ed.port, '-', ed.port_sequence) as portCode, CONCAT(ed.acct_head_code, '-', ( select distinct acct_head_name from ACCOUNT_HEAD_MASTER where acct_head_code  = ed.acct_head_code)) as debitAccountHead, CONCAT(ed.acct_head_code_cr , '-', ( select distinct acct_head_name from ACCOUNT_HEAD_MASTER where acct_head_code  = ed.acct_head_code_cr)) as creditAccountHead ,case when null_or_empty(ed.journal_no) = false then 'Approved' else 'Pending' end as approvedflag,estimates_dtl_seq_no  from estimates_dtl ed left join estimates e on e.voyage_code= ed.voyage_code left join vessel_master vm on vm.vessel_code = e.vessel_code left join journalvoucher_hdr jh on jh.journal_no=ed.journal_no  where costtype='Other Cost' and (ed.journal_no like '%JVPR%' or null_or_empty(ed.journal_no)=true)  order by estimatecode desc";

public static final String sGetOtherCostList = " select estimatecode,costtype,journal_no,journal_date,voyage_code,portcode,debitaccounthead,creditaccounthead,approvedflag,estimates_dtl_seq_no from other_cost_estimate_list_Pending_Split_Approved";
		
public static final String EDIT_DET = "select purchase_quot as purchasequotno,ed.Acct_Head_Code as accountHeadCode,ed.Acct_Head_Code_cr as crAccountHeadCode,ac.ACCT_HEAD_NAME as accountHeadName,ac1.ACCT_HEAD_NAME as crAccountHeadName, Costtype AS costType,charges as bcAmount,narration as otherRemarks,PORT_SEQUENCE||'-'||port as port,pod_SEQUENCE||'-'||pod as  pod," 
		  +" ed.JOURNAL_NO journalNo,sl_no as slNo,ed.sub_account_code as crSubAccountCode,ed.sub_account_code_dr as drSubAccountCode,to_char(jd.journal_created_dt,'dd/MM/yyyy') as approvedDt,ed.voyage_code as voyageCode,coalesce(approved_amount,0) approved_amount,PORT_SEQUENCE as polseqnew,port as portnew  from Estimates_Dtl ed " 
		  +" left join account_head_master ac on ed.ACCT_HEAD_CODE=ac.ACCT_HEAD_CODE " 
		  +" left join account_head_master ac1 on ed.ACCT_HEAD_CODE_cr=ac1.ACCT_HEAD_CODE " 
		  +" left join journalvoucher_hdr jd on ed.journal_no = jd.journal_no "
		  +" WHERE estimates_dtl_seq_no=?  ";

public static final String GET_EMIRATES_DETAIL =  "select count(*) from estimates_dtl  where  voyage_code=? and  port=? and port_sequence=?::int and costtype='Other Cost' and is_approved='Y'";

public static final String INSERT_EMIRATES_DETAIL = " INSERT INTO estimates_dtl (estimatecode, costtype, charges, debit, credit, narration, acct_head_code, sl_no, port, acct_head_code_cr, voyage_code, port_sequence, sub_account_code, sub_account_code_dr, approved_amount) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0.000) returning estimates_dtl_seq_no ;";

public static final String INSERT_EMIRATES_DETAIL_temp = " INSERT INTO estimates_dtl (estimatecode, costtype, charges, debit, credit, narration, acct_head_code, sl_no, port, acct_head_code_cr, voyage_code, port_sequence, sub_account_code, sub_account_code_dr, approved_amount) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0.000)";

public static final String UPDATE_EMIRATES_DETAIL = " UPDATE estimates_dtl SET  charges=?, debit=?, credit=?, narration=?, acct_head_code=? , port=?, acct_head_code_cr=?, voyage_code=?, port_sequence=?, sub_account_code= ?,sub_account_code_dr=?  WHERE estimates_dtl_seq_no=?";

public static final String GET_VESSEL_CODE = "select distinct vessel_code from  estimates where voyage_code=?";

public static final String GET_SECTOR_CODE = "select distinct sector_code from  estimates where voyage_code=?";

public static final String UPDATE_ESTIMATES_DTL_JOURNALNO_ID = "update estimates_dtl set JOURNAL_NO=?,is_approved='Y',approved_amount=? where ESTIMATECODE=? AND estimates_dtl_seq_no=?";

public static final String SAVE_FILE = "insert into other_cost_estimate_files (filepath, filename, estimate_code, other_cost_estimate_files_id) values (?, ?, ?, ?);";

public static final String GET_OTHER_COST_FILES = "select filename as fileName,filepath as filePath from other_cost_estimate_files where other_cost_estimate_files_id =?";

public static final String GET_VOYAGE_TP_CHECK = "select count(*) from voyage v where v.voyage_id =? and third_party = 'T'";

public static final String SAVE_ESTIMATES_AFTER_CORRECTION = "INSERT INTO estimates_after_correction (voyage, port, port_sequence, expense, est_amount, corrected_est_amount, difference, status) VALUES (?, ?, ?, ?, ?, ?, ?, 'PENDING')";

public static final String INSERT_EMIRATES_DETAIL_temp_msa = "INSERT INTO estimates_amf_msa (estimatecode, costtype, charges, narration, sl_no, port, voyage_code, port_sequence,created_by,created_dt) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, NOW());";

public static final String UPDATE_ESTIMATES_DTL_MSA_AMF = "update estimates_amf_msa set journal_no=?,is_approved='Y',approved_amount=? where ESTIMATECODE=? AND sl_no=?";

public static final String INSERT_OTHER_COST_ESTIMATES_DTL = "INSERT INTO other_cost_estimates_dtl "
		+ "(costtype, charges, narration, voyage_code, port, port_sequence, acct_head_code, acct_head_code_cr, sub_account_code_dr, sub_account_code, created_date) "
		+ "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now()) returning slno";

public static final String CHECK_OTHER_COST_DRAFT = "select count(*) > 0 from other_cost_estimates_dtl oced where oced.draft_no = ?";

public static final String GET_OTHER_COST_DRAFT_LIST_BY_DRAFT_NO = "select voyage_code as voyageCode, port_sequence || '-' || port as port, costtype as costType, charges as bcAmount, narration as otherRemarks, acct_head_code as accountHeadCode, acct_head_code_cr as crAccountHeadCode, sub_account_code_dr as drSubAccountCode, sub_account_code  as crSubAccountCode from other_cost_estimates_dtl oced where oced.draft_no = ?";

public static final String GET_JV_FILE_PATH = "select coalesce((select file_path from quotation_files qf where qf.quotation_no = ? limit 1), null)";

public static final String CHECK_OTHER_COST_ENTRY_EXISTS = "select count(*) from estimates_dtl ed where ed.voyage_code = ? and ed.port = ? and ed.port_sequence = ? and ed.acct_head_code = ? and ed.acct_head_code_cr = ? and null_or_empty(ed.sub_account_code_dr, '') = ? and null_or_empty(ed.sub_account_code, '') = ? and ed.charges = ? and ed.costtype = 'Other Cost' and ed.journal_no is null";

public static final String DELETE_OTHER_COST_ENTRY = "delete from estimates_dtl ed where voyage_code = ? and port = ? and port_sequence = ? and acct_head_code = ? and acct_head_code_cr = ? and null_or_empty(sub_account_code_dr, '') = ? and null_or_empty(sub_account_code, '') = ? and charges = ? and costtype = 'Other Cost' and journal_no is null";

public static final String UPDATE_OTHER_COST_JOURNAL_NO = "update other_cost_estimates_dtl set journal_no = ? where draft_no = ?";

public static final String GET_REEFER_ALLOWANCE_COST = "select reefer_cost from get_reefer_allowance_cost(?)";

public static final String CHECK_ENTRY_EXISTS = "select count(*) > 0 from other_expenses_charge_amount oeca where oeca.voyage = ? and oeca.port = ? and oeca.port_sequence = ? and oeca.charge_type = ?";

public static final String GET_ACCT_HEAD_NAME = "select acct_head_name from account_head_master ahm where ahm.acct_head_code = ?";

public static final String GET_WIGHTOVER_TUE_EXCELEXPORT = "select voyage_id as voyageCode,pol,pod,totaltues,totalweight,reef_surcharge_count as reefSurchargeCount,imco_surcharge_count as imcoSurchargeCount,tus,tus_rate as tusRate,reef_surcharge_usd as reefSurchargeRate,imco_surcharge_usd as imcoSurchargeRate,tonbasetues,max_teus as maxTeus,totalslotamount from get_weightOver_teu_slot_calc_voyage(?) where pol = ? and pod = ? and tus is not null";

public static final String UPDATE_ACCOUNT_HEAD_CODE = "update estimates_dtl set acct_head_code_cr = ?, acct_head_code = ? where estimatecode = ? and sl_no = ?";

public static final String CHECK_ALL_SLOT_LOADING_APPROVED = "select count(*) = 0 from loading_summary ls where ls.voyage_id = ? and ls.pol = ? and ls.pod = ? and coalesce(estimated, '') <> 'A'";

public static final String GET_OVERALL_SLOT_AMOUNT = "select coalesce(SUM(totalslotamount), 0) as tcAmountOpr from get_weightOver_teu_slot_calc_voyage(?) where pol = ? and pod = ?";

public static final String GET_OVERALL_SLOT_AMOUNT_BY_SEQ = "select coalesce(SUM(totalslotamount), 0) as tcAmountOpr from get_weightOver_teu_slot_calc_voyage(?) where pol = ? and port_sequence = ?";

public static final String GET_OVERALL_SLOT_POSTED_AMOUNT = "select coalesce(sum(journal_credit), 0) from journalvoucher_dtl jd where jd.journal_narration like 'SYSTEM GENERATED - ADDITIONAL PROVISION ON WEIGHTOVER TUE SLOT%' and jd.journal_voyage = ? and jd.port = ? and jd.port_sequence = ?";

public static final String GET_INDIVIDUAL_SLOT_AMOUNT = "select coalesce(sum(total), 0) from VW_PQ_Report(?) where pol = ? and pod = ?";

public static final String GET_VOYAGE_DETAILS = "select v.voyage_id, v.vessel_id, v.sector_id, v.company_wise, v.vessel_optr from voyage v where v.voyage_id = ? limit 1;";

public static final String GET_FIRST_PORT_SEQ = "select min(ls.port_sequence::int) from loading_summary ls where ls.voyage_id = ? and ls.pol = ? and ls.pod = ?";

public static final String GET_FIRST_POD_SEQ = "select min(ls.pod_seq::int) from loading_summary ls where ls.voyage_id = ? and ls.pol = ? and ls.pod = ?";

public static final String CHECK_EXISTING_ENTRY_AVAILABLE = "select count(*) from JOURNALVOUCHER_DTL  jvd left join JOURNALVOUCHER_HDR jvh on jvh.journal_no = jvd.journal_no "
		+ "where journal_voyage=? and port=? and port_sequence=?	and journal_date::date = now()::date and jvd.journal_no like 'MJVPR%'";
public static final String GET_EXISTING_JOURNAL_NO = "select jvh.journal_no from JOURNALVOUCHER_DTL  jvd left join JOURNALVOUCHER_HDR jvh on jvh.journal_no = jvd.journal_no "
		+ "where journal_voyage=? and port=? and port_sequence=?	and journal_date::date = now()::date and jvd.journal_no like 'MJVPR%' order by jvh.journal_created_dt desc limit 1";
public static final String GET_EXISTING_REF_NO = "select jvh.ref_no from JOURNALVOUCHER_DTL  jvd left join JOURNALVOUCHER_HDR jvh on jvh.journal_no = jvd.journal_no "
		+ "where journal_voyage=? and port=? and port_sequence=?	and journal_date::date = now()::date and jvd.journal_no like 'MJVPR%' order by jvh.journal_created_dt desc limit 1";

public static final String GET_ESTIMATE_CODE = "select coalesce((select estimate_code from estimates e where e.voyage_code = ? limit 1),null)";

// NULLIF(..., 'NaN') guards legacy rows that were written with a NaN rate/cost (see
// port_wise_voyage_costing_bunker_consumption): PostgreSQL numeric stores NaN happily, but the
// JDBC driver cannot convert it to BigDecimal and the whole screen dies with
// "Bad value for type BigDecimal : NaN". Mapping it to NULL lets the DAO's existing
// null -> 0.0 handling take over.
public static final String GET_PORT_WISE_VOYAGE_COSTING_BUNKER_CONSUMPTION_VLSFO = "SELECT " +
		"    t.voyage, " +
		"    t.consmption_type, " +
		"    t.port, " +
		"    NULLIF(t.consmption, 'NaN'::numeric) AS consmption, " +
		"    NULLIF(t.rate, 'NaN'::numeric) AS rate, " +
		"    NULLIF(t.bunker_cost, 'NaN'::numeric) AS bunker_cost, " +
		"    COALESCE(e.narration, t.otherRemarks) AS otherRemarks, " +
		"    CASE " +
		"        WHEN e.port IS NOT NULL THEN true " +
		"        ELSE false " +
		"    END AS bunkercost_approved, " +
		"    e.journal_no AS journalNo, " +
		"    to_char(jvh.journal_created_dt,'dd/mm/yyyy hh:mm') AS approvedDt,  " +
		"    NULLIF(e.approved_amount, 'NaN'::numeric) as bcAmountApproved  " +
		"FROM ( " + 
		"    SELECT DISTINCT ON (port) " + 
		"           voyage, " + 
		"           consmption_type, " + 
		"           port, " + 
		"           consmption, " + 
		"           rate, " + 
		"           bunker_cost, " + 
		"           CONCAT('VLSFO BUNKER COST FOR - ', port) AS otherRemarks " + 
		"    FROM public.port_wise_voyage_costing_bunker_consumption " + 
		"    WHERE voyage = ? " + 
		"      AND consmption_type = 'VSLFO' " + 
		"    ORDER BY port, created_dt DESC " + 
		") t " + 
		"LEFT JOIN estimates_dtl e " + 
		"    ON e.voyage_code = t.voyage " + 
		"   AND concat(e.port,'-',e.port_sequence) = t.port " + 
		"   AND e.costtype = 'Port Wise Bunker VLSFO' " + 
		"   AND e.is_approved = 'Y' " + 
		"LEFT JOIN estimates est ON est.estimate_code = e.estimatecode  " + 
		"left join JOURNALVOUCHER_HDR jvh on jvh.journal_no = e.journal_no  " +
		"ORDER BY split_part(t.port, '-', 2)::int;";

// NaN-guarded for the same reason as the VLSFO query above.
public static final String GET_PORT_WISE_VOYAGE_COSTING_BUNKER_CONSUMPTION_LSMGO = "SELECT " +
		"    t.voyage, " +
		"    t.consmption_type, " +
		"    t.port, " +
		"    NULLIF(t.consmption, 'NaN'::numeric) AS consmption, " +
		"    NULLIF(t.rate, 'NaN'::numeric) AS rate, " +
		"    NULLIF(t.bunker_cost, 'NaN'::numeric) AS bunker_cost, " +
		"    COALESCE(e.narration, t.otherRemarks) AS otherRemarks, " +
		"    CASE " +
		"        WHEN e.port IS NOT NULL THEN true " +
		"        ELSE false " +
		"    END AS bunkercost_approved, " +
		"    e.journal_no AS journalNo, " +
		"    to_char(jvh.journal_created_dt,'dd/mm/yyyy hh:mm') AS approvedDt,  " +
		"    NULLIF(e.approved_amount, 'NaN'::numeric) as bcAmountApproved  " +
		"FROM ( " + 
		"    SELECT DISTINCT ON (port) " + 
		"           voyage, " + 
		"           consmption_type, " + 
		"           port, " + 
		"           consmption, " + 
		"           rate, " + 
		"           bunker_cost, " + 
		"           CONCAT('LSMGO BUNKER COST FOR - ', port) AS otherRemarks " + 
		"    FROM public.port_wise_voyage_costing_bunker_consumption " + 
		"    WHERE voyage = ? " + 
		"      AND consmption_type = 'LSMGO' " + 
		"    ORDER BY port, created_dt DESC " + 
		") t " + 
		"LEFT JOIN estimates_dtl e " + 
		"    ON e.voyage_code = t.voyage " + 
		"   AND concat(e.port,'-',e.port_sequence) = t.port " + 
		"   AND e.costtype = 'Port Wise Bunker LSMGO' " + 
		"   AND e.is_approved = 'Y' " + 
		"LEFT JOIN estimates est ON est.estimate_code = e.estimatecode  " + 
		"left join JOURNALVOUCHER_HDR jvh on jvh.journal_no = e.journal_no  " + 
		"ORDER BY split_part(t.port, '-', 2)::int;";

public static final String CHECK_OTHER_COST_BREAKUP = "select count(*) from other_expenses_charge_amount where voyage = ? and port_sequence= ? and charge_type = ?"; 

public static final String GET_VOYAGE_COSTING_INSURANCE_LIST = "select case when ed.narration IS NULL OR ed.narration = '' THEN 'CHARTER COST FOR - ' || ? ELSE ed.narration END AS charterRemarks, " + 
		"    'REEFER ALLOCATION ALLOCATION COST FOR - ' || ? AS reeferAllowanceRemarks, " + 
		"    ROUND(COALESCE(FO_BUNKER_CONSUMPTION_COST,'0')::numeric,2) AS fuelOilCost, " + 
		"    ROUND(COALESCE(fovls_bunker_consumption_cost,'0')::numeric,2) + ROUND(COALESCE(gols_bunker_consumption_cost,'0')::numeric,2) AS fuelOilCostNew, " + 
		"    'FUEL OIL COST FOR - ' || ? AS fuelRemarks, " + 
		"    ROUND(COALESCE(GO_BUNKER_CONSUMPTION_COST,'0')::numeric,2) AS gasOilCost, " + 
		"    'GAS OIL COST FOR - ' || ? AS gastOilRemarks, " + 
		"    ROUND(COALESCE(fovls_bunker_consumption_cost,'0')::numeric,2) AS vlsfoCost, " + 
		"    'VLSFO COST FOR - ' || ? AS vlsfoRemarks, " + 
		"    ROUND(COALESCE(gols_bunker_consumption_cost,'0')::numeric,2) AS lsmgoCost, " + 
		"    'LSMGO COST FOR - ' || ? AS lsmgoRemarks, " + 
		"    NET_PORT_COST AS portCost, " + 
		"    'NET PORT COST FOR - ' || ? AS portRemarks, " + 
		"    ROUND(COALESCE(vd.cl::numeric,0),2) AS cl, " + 
		"    ROUND(COALESCE(vd.awrp::numeric,0),2) AS awrp, " + 
		"    ROUND(COALESCE(vd.ewri::numeric,0),2) AS ewri, " + 
		"    ROUND(COALESCE(vd.kr::numeric,0),2) AS kr, " + 
		"    ROUND(COALESCE(vd.loh::numeric,0),2) AS loh, " + 
		"    ROUND(COALESCE(vd.armed_guard_cost::numeric,0),2) AS armed_guard_cost, " + 
		"    ROUND(COALESCE(vd.crew_bonus::numeric,0),2) AS crew_bonus, " + 
		"    ROUND(COALESCE(vd.misc_cost::numeric,0),2) AS misc_cost, " + 
		"    ROUND(COALESCE(vd.audit_cost::numeric,0),2) AS audit_cost, " + 
		"    ROUND(COALESCE(vd.terminal_stevedore::numeric,0),2) AS terminal_stevedore, " + 
		"    ROUND(COALESCE(vd.tally_cost::numeric,0),2) AS tally_cost, " + 
		"    ROUND(COALESCE(vd.agency_crc::numeric,0),2) AS agency_crc, " + 
		"    ROUND(COALESCE(vd.charter_hire_cost,'0')::numeric,2) AS charter_hire_cost, " + 
		"    ROUND(COALESCE(vd.reefer_allowance_cost,'0')::numeric,2) AS reefer_allowance_cost, " + 
		"    ROUND(COALESCE(ed.approved_amount::numeric,0),2) AS charterHireCostApproved, " + 
		"    ed.journal_no AS jvNoCH, " + 
		"    TO_CHAR(jvh.journal_created_dt,'dd/mm/yyyy hh.mm') AS chApprovedDt, " + 
		"    ct.costtype AS matched_costtype " + 
		"FROM VOYAGE_DETAILS vd " + 
		"CROSS JOIN LATERAL ( " + 
		"    VALUES " + 
		"        ('Charterers Liability Cover', NULLIF(vd.cl::text, '')::numeric), " + 
		"        ('AWRP', NULLIF(vd.awrp::text, '')::numeric), " + 
		"        ('EWRI', NULLIF(vd.ewri::text, '')::numeric), " + 
		"        ('KR', NULLIF(vd.kr::text, '')::numeric), " + 
		"        ('LOH', NULLIF(vd.loh::text, '')::numeric), " + 
		"        ('ARMED GUARDS', NULLIF(vd.armed_guard_cost::text, '')::numeric), " + 
		"        ('CREW BONUS', NULLIF(vd.crew_bonus::text, '')::numeric) " + 
		") AS ct(costtype, amount) " + 
		"LEFT JOIN estimates_dtl ed ON ed.voyage_code = vd.voyage AND ed.costtype = ct.costtype " + 
		"LEFT JOIN estimates e ON e.estimate_code = ed.estimatecode " + 
		"LEFT JOIN JOURNALVOUCHER_HDR jvh ON jvh.journal_no = ed.journal_no " + 
		"WHERE vd.voyage = ? AND COALESCE(ct.amount, 0) > 0;"; 

public static final String GET_PORT_WISE_CHARTER_HIRE_COST_LIST = "SELECT " + 
		"    t.voyage, " + 
		"    t.portcode as port, " + 
		"    t.arrival_date, " + 
		"    t.departure_date, " + 
		"    t.days, " + 
		"    t.ch_rate, " + 
		"    t.ch_cost, " + 
		"    COALESCE(e.narration, t.otherRemarks) AS otherRemarks, " + 
		"    CASE " + 
		"        WHEN e.port IS NOT NULL THEN true " + 
		"        ELSE false " + 
		"    END AS bunkercost_approved, " + 
		"    e.journal_no AS journalNo, " + 
		"    to_char(jvh.journal_created_dt,'dd/mm/yyyy hh:mm') AS approvedDt, " + 
		"    e.approved_amount as bcAmountApproved " + 
		"FROM (SELECT DISTINCT ON (portcode) " + 
		"           voyage, " + 
		"           portcode, " + 
		"           arrival_date, " + 
		"           departure_date, " + 
		"           days, " + 
		"           ch_rate, " + 
		"           ch_cost, " + 
		"           CONCAT('CHARTER COST FOR - ', portcode) AS otherRemarks " + 
		"    FROM public.port_wise_charter_hire_cost " + 
		"    WHERE voyage = ? " + 
		"    ORDER BY portcode, created_dt desc " + 
		") t " + 
		"LEFT JOIN estimates_dtl e " + 
		"    ON e.voyage_code = t.voyage " + 
		"   AND concat(e.port,'-',e.port_sequence) = t.portcode " + 
		"   AND e.costtype = 'Port Wise Charter Hire Cost' " + 
		"   AND e.is_approved = 'Y' " + 
		"left join JOURNALVOUCHER_HDR jvh on jvh.journal_no = e.journal_no " + 
		"ORDER BY split_part(t.portcode, '-', 2)::int;";

	public static final String GET_CH_APPROVED_OR_PENDINGAPPROVED = "select * from get_ch_approved_or_pendingapproved(?)"; 

}