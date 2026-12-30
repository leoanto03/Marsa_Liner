package com.feedertech.operations.vesselreport.weeklyperformance;

public class WeeklyPerformanceQueryUtil {


/*	public static String sGetWeeklyPerformanceValues = "SELECT distinct voyage_no, completion_date, year, week, vessel_name, sector_id, company_code, location, third_party, proforma, performed, port_rotation, teus, "
			+" (CASE WHEN revenue = 'NaN' THEN '0' ELSE revenue END) as revenue,(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, vessel_optr as vesselOptr FROM VW_WPR_Performance  where COMPANY_CODE like ?  ";*/
	
	
	
	public static String INSERT_PEDING_WPR_HDR = "INSERT INTO pending_wpr( year,week, vessel, voyage, vessel_operator, sector_name, "
	+ "            sector_code, activity, portrotation, created_by, created_dt, "
	+ "            approved_by, approved_dt, provision_amt,locked_by,locked_dt) "
	+ "    VALUES (  ?::int, ?::int,(select vessel_id from voyage where voyage_id =? limit 1), ?, ?, ?,?, ?, ?, ?, now(), ?, now(), ?::numeric,?,now()) returning pending_wpr_id ";
	
	
	
	public static String INSERT_PEDING_WPR_SLOT = "INSERT INTO pending_wpr_slot_tues(pending_wpr_id, slot, tues) VALUES (?, ?, ?) ";
	
	
	public static String UPDATE_WEEK_YEAR = "update pending_wpr  set year=?::int,week=?::int where  pending_wpr_id=?::int ";
	
	
	public static String INSERT_PEDING_WPR_REV_COST = "INSERT INTO pending_wpr_rev_cost(pending_wpr_id, account_head_code, usd_debit, usd_credit, type_of_account) VALUES (?, ?, ?, ?, ?) ";
	
	
	public static String GET_PENDING_WPR_HDR = "select  pending_wpr_id as pendingId, voyage as voyageId,vessel, vessel_operator as vesselOperator, sector_name as sectorName,sector_code as sectorCode ,activity, portrotation as portRotation, "
			+ " provision_amt as provisionAmt,case when year<10 then concat('0'::text,year::text) else year::text end as week,week as year from pending_wpr  where pending_wpr_id=?::int";
	
	public static String GET_PENDING_WPR_SLOT = "select  slot as slot,tues as slotTues  from pending_wpr_slot_tues   where pending_wpr_id=?::int";
	
	public static String GET_PENDING_WPR_REV = "select   ahm.acct_head_name as accountName, usd_debit as usdDebit, usd_credit as usdCredit,(usd_credit-usd_debit) as balance   from pending_wpr_rev_cost  pr "
			+ "left join  account_head_master ahm on ahm.acct_head_code=pr.account_head_code "
			+ " where pending_wpr_id=?::int and type_of_account='REVENUE' ";
	
	public static String GET_PENDING_WPR_REV_JV = "select   ahm.acct_head_name as accountName, usd_debit as usdDebit, usd_credit as usdCredit,(usd_credit-usd_debit) as balance   from pending_wpr_rev_cost  pr "
			+ "left join  account_head_master ahm on ahm.acct_head_code=pr.account_head_code "
			+ " where pending_wpr_id=?::int and type_of_account='REVENUE_JV' ";
	
	public static String GET_PENDING_WPR_COST = "select   ahm.acct_head_name as accountName, usd_debit as usdDebit, usd_credit as usdCredit,(usd_debit-usd_credit) as balance   from pending_wpr_rev_cost  pr "
			+ "left join  account_head_master ahm on ahm.acct_head_code=pr.account_head_code "
			+ " where pending_wpr_id=?::int and type_of_account='COST' ";
	
	public static String GET_PENDING_WPR_COST_JV = "select   ahm.acct_head_name as accountName, usd_debit as usdDebit, usd_credit as usdCredit,(usd_debit-usd_credit) as balance   from pending_wpr_rev_cost  pr "
			+ "left join  account_head_master ahm on ahm.acct_head_code=pr.account_head_code "
			+ " where pending_wpr_id=?::int and type_of_account='COST_JV' ";

public static String sGetWeeklyPerformanceValues = "with wpr as ("+
			" select * from VW_WPR_Performance"+
" )"+
 " select * from (SELECT distinct voyage_no, completion_date, year, week, vessel_name, sector_id, company_code, location, wpr.third_party, proforma, performed," 
+"(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wprt.port_rotation else wpr.port_rotation end) as port_rotation," 
+"(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wprt.teus else wpr.teus end) as teus, " 
+"(CASE WHEN revenue = 'NaN' THEN '0' ELSE revenue END) as revenue,(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, wpr.vessel_optr as vesselOptr " 
+" FROM wpr  wpr join (select voyage_id,string_agg(pol::text, '- '::text ORDER BY port_sequence) as port_rotation ,sum(teus) as teus,vessel_optr,third_party from vw_wpr_performance_third_party "
+" where sailing_dt between to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy') "
+" group by voyage_id,vessel_optr,third_party) wprt on wpr.voyage_no=wprt.voyage_id "
+" where COMPANY_CODE in (?)  and wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC' "
+" union " 
+" SELECT distinct voyage_no, completion_date, year, week, vessel_name, sector_id, company_code, location, third_party, proforma, performed, " 
+" port_rotation, teus, " 
+" (CASE WHEN revenue = 'NaN' THEN '0' ELSE revenue END) as revenue,(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, vessel_optr as vesselOptr " 
+" FROM wpr  VW_WPR_Performance"  
+" where ( third_party='S'  or vessel_optr in ('YML','EMC')) and COMPANY_CODE like ?  and COMPLETION_DATE::date between " 
+" to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy') ) aa ";

public static String GET_PENDING_WPR_OWN ="select * from vw_Pending_wpr_performance_sailing_report_new(?::int,?::int,'S', ?, ?, ?)  ";

public static String GET_PENDING_WPR_TP ="select * from vw_Pending_wpr_performance_sailing_report_new(?::int,?::int,'T', ?, ?, ?)  ";

public static String GET_PENDING_WPR_OWN1 ="select * from vw_Pending_wpr_performance_sailing_report_new_rvc(?::int,?::int,'S', ?, ?, ?) ";

public static String GET_PENDING_WPR_TP1 ="select * from vw_Pending_wpr_performance_sailing_report_new_rvc(?::int,?::int,'T', ?, ?, ?) ";

	//public static String getCompanys = " select company_code as id,location as text from company_master order by company_code";

// 26-Oct-2026: company list keyed on Performance WPR (F3799) rights; WPR Report (F0202) is deactivated
public static final String getCompanys = "select d.company_code as id, short_name as text ,company_name as company from company_master d left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code where form_code = 'F3799' and user_id = ? order by d.company_code";

//public static final String getCompanys_GFS = "select d.company_code as id, short_name as text ,company_name as company from company_master d left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code where form_code = 'F0202' and  d.company_code ='C0001' order by d.company_code";

public static final String GET_COMPANY_LIST_Filter = " select string_agg(d.company_code,''',''') as company_code from company_master d left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code where form_code = 'F3799' and user_id = ?     ";
	
	public static String getYears="select distinct FIN_YEAR_ID as id,FIN_YEAR_ID as text  from  WEEK_DATE order by FIN_YEAR_ID";
	
	/*public static String getWeekUsignDate = "Select to_char(TRUNC(TO_DATE(?, 'DD-MM-YYYY')+1, 'IW')-1,'DD-MM-YYYY') fromDate,"
			+ " to_char(NEXT_DAY(TRUNC(TO_DATE(?, 'DD-MM-YYYY')+1,'IW'),'SATURDAY'),'DD-MM-YYYY') toDate,to_char( to_date(?,'DD-MM-YYYY')+1, 'IW' ) as week from dual";
*/
	public static String getWeekUsignDate ="select * from WEEK_DATE where to_Date(?,'dd/mm/yyyy') between W_START_DATE and W_END_DATE "
			+" or to_Date(?,'dd/mm/yyyy') between  W_START_DATE and W_END_DATE";
	
	/*public static String getWeek = " select to_char(TRUNC ( to_date(?, 'dd-mon-yyyy')+(? * 7) , 'IW')-1,'dd/mm/yyyy') as fromDate,to_char((TRUNC ( to_date(?, 'dd-mon-yyyy')+(? * 7) , 'IW')-1)+6,'dd/mm/yyyy') as toDate from dual";
*/
	public static String getWeek  ="select FIN_YEAR_ID, WEEK_NO,to_char(W_START_DATE,'dd/mm/yyyy') as W_START_DATE, to_char(W_END_DATE,'dd/mm/yyyy') as W_END_DATE from WEEK_DATE where FIN_YEAR_ID=? and WEEK_NO=?";
	
	public static String GET_PROVISIONS_LIST = "SELECT LOADING_ID as loadingId,VOYAGE_ID as voyage,SECTOR_NAME as sectorId,POL,POD,POT,c.mlo_name as MLO,SLOT as slotName,to_char(SAILING_DT,'dd/mm/yyyy') as sailingDate,M20,M40,"
			+ "M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,TOT_20 as total20,TOT_40 as total40,NO_OF_TEUS as totalTues,TOTAL_WEIGHT as weight,"
			+ "MH40,DH40,RH40,DI20,DI40,OOG_SLOT_LOSS as columntotal,REMARKS,COALESCE(MTY20,0)MTY20,COALESCE(MTY40,0)MTY40,COALESCE(LD20,0)LD20,COALESCE(LD40,0)LD40,COALESCE(RF20,0) as rf20sc,COALESCE(RF40,0) as rf40sc,COALESCE(PROVISIONS,0) as provisionAmount,COMPANY_CODE as companyCode "
			+ " FROM VW_WPR_PROVISIONS(?,?) p left join mlo_master c on p.mlo=c.mlo_code where company_Code like ? ";

	public static String GET_REVENUE_LIST = "SELECT VOYAGE_ID as voyageNo,COALESCE(COSCO,0) as COSCO,COALESCE(EMC,0) as EMC,COALESCE(HANJ,0) as HANJ,COALESCE(HAP,0) as HAP,"
			+ " COALESCE(HMM,0) AS HMM,COALESCE(KLIN,0) AS KLIN,COALESCE(NYK,0) AS NYK,COALESCE(OEL,0) AS OEL,COALESCE(OSS,0) AS OSS,"
			+ "COALESCE(PIL,0) AS PIL,COALESCE(SCI,0)AS SCI,COALESCE(MARSALINER,0) AS SSF,COALESCE(TSLINE,0)AS TSLINE,COALESCE(WHL,0) AS WHL,"
			+ "COALESCE(XCL,0) AS XCL,COALESCE(YML,0) AS YML,COALESCE(TUES,0) AS TUES,YEAR,SECTOR_NAME AS sectorName,VESSEL_NAME as vesselName"
			+ ",COALESCE(REVENUE,0) as REVENUE,COALESCE(PROVISIONS,0) as PROVISIONS,COALESCE(INCOME,0) as INCOME ,COMPANY_CODE AS companyCode,COALESCE(charter_hire_cost,0) as charterHireCost,COALESCE(rvc_cost,0)as rvCost,COALESCE(total_exp,0) as totalExp,COALESCE(umq_thc_cost,0) as umqThcCost,COALESCE(jv_revenue,0) as jvRevenue,COALESCE(t_thc_cost,0) as transThcCost  "
			+ " FROM  VW_WPR_REVENUE(?,?) where company_Code like ?";
			
	public static String GET_SLOT_LIST1 = "select sum(COALESCE(COSCO,0)) as COSCO,sum(COALESCE(EMC,0)) as EMC,sum(COALESCE(HANJ,0)) as HANJ,sum(COALESCE(HAP,0)) as HAP "
			+ " ,sum(COALESCE(HMM,0)) as HMM,sum(COALESCE(KLIN,0)) as KLIN,sum(COALESCE(NYK,0)) as NYK,sum(COALESCE(OEL,0)) as OEL"
			+ ",sum(COALESCE(OSS,0)) as OSS,sum(COALESCE(PIL,0)) as PIL,sum(COALESCE(SCI,0)) as SCI,sum(COALESCE(MARSALINER,0)) as SSF "
			+ ",sum(COALESCE(TSLINE,0)) as TSLINE,sum(COALESCE(WHL,0)) as WHL,sum(COALESCE(XCL,0)) as XCL,sum(COALESCE(YML,0)) as YML,sum(COALESCE(REVENUE,0)) as REVENUE,sum(COALESCE(PROVISIONS,0)) as PROVISIONS,sum(COALESCE(INCOME,0)) as INCOME  "
			+ " from  VW_WPR_REVENUE(to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy')) where company_Code like ?";
	
	public static String GET_SLOT_LIST ="select COALESCE(sum(COSCO),0) as COSCO,COALESCE(sum(EMC),0) as EMC,COALESCE(sum(HANJ),0) as HANJ,COALESCE(sum(HAP),0) as HAP" 
			+",COALESCE(sum(HMM),0) as HMM,COALESCE(sum(KLIN),0) as KLIN,COALESCE(sum(NYK),0) as NYK,COALESCE(sum(OEL),0) as OEL"
			+",COALESCE(sum(OSS),0) as OSS,COALESCE(sum(PIL),0) as PIL,COALESCE(sum(SCI),0) as SCI,COALESCE(sum(MARSALINER),0) as SSF " 
			+",COALESCE(sum(TSLINE),0) as TSLINE,COALESCE(sum(WHL),0) as WHL,COALESCE(sum(XCL),0) as XCL,COALESCE(sum(YML),0) as YML,COALESCE(sum(REVENUE),0)"
			+" as REVENUE,COALESCE(sum(PROVISIONS),0) as PROVISIONS,COALESCE(sum(INCOME),0) as INCOME,COALESCE(sum(TUES),0) AS TUES,"
			+" COALESCE(sum(charter_hire_cost),0) as charterHireCost,COALESCE(sum(rvc_cost),0)as rvCost,COALESCE(sum(total_exp),0) as totalExp,COALESCE(sum(umq_thc_cost),0) as umqThcCost,COALESCE(sum(jv_revenue),0) as jvRevenue,COALESCE(sum(t_thc_cost),0) as transThcCost "  
			+" from  VW_WPR_REVENUE(?,?) where company_Code like ?";
	//to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy')
	
	
	public static String GET_REVENUE_THIRD_PARTY_LIST = "SELECT distinct VOYAGE_ID as voyageNo,COALESCE(COSCO,0) as COSCO,COALESCE(EMC,0) as EMC,COALESCE(HANJ,0) as HANJ,COALESCE(HAP,0) as HAP,"
			+ " COALESCE(HMM,0) AS HMM,COALESCE(KLIN,0) AS KLIN,COALESCE(NYK,0) AS NYK,COALESCE(OEL,0) AS OEL,COALESCE(OSS,0) AS OSS,"
			+ "COALESCE(PIL,0) AS PIL,COALESCE(SCI,0)AS SCI,COALESCE(MARSALINER,0) AS SSF,COALESCE(TSLINE,0)AS TSLINE,COALESCE(WHL,0) AS WHL,"
			+ "COALESCE(XCL,0) AS XCL,COALESCE(YML,0) AS YML,COALESCE(TUES,0) AS TUES,YEAR,SECTOR_NAME AS sectorName,VESSEL_NAME as vesselName"
			+ ",COALESCE(REVENUE,0) as REVENUE,COALESCE(PROVISIONS,0) as PROVISIONS,COALESCE(INCOME,0) as INCOME ,COMPANY_CODE AS companyCode,COALESCE(charter_hire_cost,0) as charterHireCost,COALESCE(rvc_cost,0)as rvCost,COALESCE(total_exp,0) as totalExp,COALESCE(agency_cost,0) as agencyCost,COALESCE(jv_revenue,0) as jvRevenue,COALESCE(t_thc_cost,0) as transThcCost  "
			+ " FROM  vw_wpr_revenue_third_party(?,?) where company_Code like ?";
	
	public static String GET_SLOT_THIRD_PARTY_LIST ="select distinct COALESCE(sum(COSCO),0) as COSCO,COALESCE(sum(EMC),0) as EMC,COALESCE(sum(HANJ),0) as HANJ,COALESCE(sum(HAP),0) as HAP" 
			+",COALESCE(sum(HMM),0) as HMM,COALESCE(sum(KLIN),0) as KLIN,COALESCE(sum(NYK),0) as NYK,COALESCE(sum(OEL),0) as OEL"
			+",COALESCE(sum(OSS),0) as OSS,COALESCE(sum(PIL),0) as PIL,COALESCE(sum(SCI),0) as SCI,COALESCE(sum(MARSALINER),0) as SSF " 
			+",COALESCE(sum(TSLINE),0) as TSLINE,COALESCE(sum(WHL),0) as WHL,COALESCE(sum(XCL),0) as XCL,COALESCE(sum(YML),0) as YML,COALESCE(sum(REVENUE),0)"
			+" as REVENUE,COALESCE(sum(PROVISIONS),0) as PROVISIONS,COALESCE(sum(INCOME),0) as INCOME,COALESCE(sum(TUES),0) AS TUES,"
			+" COALESCE(sum(charter_hire_cost),0) as charterHireCost,COALESCE(sum(rvc_cost),0)as rvCost,COALESCE(sum(total_exp),0) as totalExp,COALESCE(sum(agency_cost),0) as agencyCost,COALESCE(sum(jv_revenue),0) as jvRevenue, COALESCE(sum(t_thc_cost),0) as transThcCost "  
			+" from  (select distinct VOYAGE_ID,COALESCE(COSCO,0) as COSCO,COALESCE(EMC,0) as EMC,COALESCE(HANJ,0) as HANJ,COALESCE(HAP,0) as HAP,"
			 +"COALESCE(HMM,0) AS HMM,COALESCE(KLIN,0) AS KLIN,COALESCE(NYK,0) AS NYK,COALESCE(OEL,0) AS OEL,COALESCE(OSS,0) AS OSS,"
			+"COALESCE(PIL,0) AS PIL,COALESCE(SCI,0)AS SCI,COALESCE(MARSALINER,0) AS SSF,COALESCE(TSLINE,0)AS TSLINE,COALESCE(WHL,0) AS WHL,"
			+"COALESCE(XCL,0) AS XCL,COALESCE(YML,0) AS YML,COALESCE(TUES,0) AS TUES,YEAR,SECTOR_NAME ,VESSEL_NAME "
			+",COALESCE(REVENUE,0) as REVENUE,COALESCE(PROVISIONS,0) as PROVISIONS,COALESCE(INCOME,0) as INCOME ,COMPANY_CODE ,charter_hire_cost,rvc_cost,total_exp,agency_cost,jv_revenue,t_thc_cost from vw_wpr_revenue_third_party(?,?))aa where company_Code like ?";
	
	public static String GET_REPORT_DATA_EXCEL_OLD = "SELECT invoice_no, quotation_no, total, amttotal, loading_id, flag, voyage_id, sailing_dt, to_char(sailing_date,'dd/mm/yyyy') as sailing_date, pol, pod, ex_voyage, transhipment_dtl_id, rotation, m20, m40, m45, d20, d40, d45, r20, r40, di20, di40, mi20, mi40, oog20, oog40, ri20, ri40, remarks, oog_slot_loss, flexi_20, flexi_40, imco_20, imco_40, tsd20qty, tsd40qty, tsd45qty, tsm20qty, tsm40qty, tsm45qty, thctsd20qty, thctsd40qty, thctsd45qty, thctsm20qty, thctsm40qty, thctsm45qty, d20qty, d40qty, d45qty, m20qty, m40qty, m45qty, vd20qty, vd40qty, vd45qty, r20qty, r40qty, ri20qty, ri40qty, oog20qty, oog40qty, imcod20qty, imcod40qty, imco51d20qty, imco51d40qty, total_empty_20, total_empty_40, total_laden_20, total_laden_40, total_teus, totalteus, rev, cust, phcd20qty, phcd40qty, phcd45qty, phcm20qty, phcm40qty, phcm45qty, thcrev FROM VW_TRANS_REVENUE_TRANS_EXL WHERE voyage_id is not null ";
	
	public static String GET_REPORT_DATA_EXCEL = "SELECT  total, amttotal,  voyage_id,  to_char(sailing_date,'dd/mm/yyyy') as sailing_date, "
			+" pol, pod, ex_voyage, rotation,  sum(m20) as m20, sum(m40) as m40, sum(m45) as m45, sum(d20) as d20, sum(d40) as d40, sum(d45) as d45, "
			+" sum(r20) as r20, sum(r40) as r40, sum(di20) as di20, sum(di40) as di40, sum(mi20) as mi20, sum(mi40) as mi40,sum(oog20) as oog20, " 
			+" sum(oog40) as oog40, sum(ri20) as ri20, sum(ri40) as ri40, sum(oog_slot_loss) as oog_slot_loss, sum(flexi_20) as flexi_20, "
			+" sum(flexi_40) as flexi_40, sum(imco_20) as imco_20, sum(imco_40) as imco_40, sum(tsd20qty) as tsd20qty, sum(tsd40qty) as tsd40qty,"
			+" sum( tsd45qty) as tsd45qty, sum(tsm20qty) as tsm20qty, sum(tsm40qty) as tsm40qty, sum(tsm45qty) as tsm45qty, sum(thctsd20qty) as thctsd20qty, "
			+" sum(thctsd40qty) as thctsd40qty, sum(thctsd45qty) as thctsd45qty, sum(thctsm20qty) as thctsm20qty, sum(thctsm40qty) as thctsm40qty, sum(thctsm45qty) as thctsm45qty, sum(d20qty) as d20qty, sum(d40qty) as d40qty, sum(d45qty) as d45qty, " 
			+" sum(m20qty) as m20qty, sum(m40qty) as m40qty, sum(m45qty) as m45qty, sum(vd20qty) as vd20qty, sum(vd40qty) as vd40qty, sum(vd45qty) as vd45qty, sum(r20qty) as r20qty, sum(r40qty) as r40qty, "
			+" sum(ri20qty) as ri20qty, sum(ri40qty) as ri40qty, sum(oog20qty) as oog20qty, "
			+" sum(oog40qty) as oog40qty, sum(imcod20qty) as imcod20qty, " 
			+" sum(imcod40qty) as imcod40qty, sum(imco51d20qty) as imco51d20qty, sum(imco51d40qty) as imco51d40qty, sum(total_empty_20) as total_empty_20, sum(total_empty_40) as total_empty_40, " 
			+" sum(total_laden_20) as total_laden_20, sum(total_laden_40) as total_laden_40, sum(total_teus) as total_teus, " 
			+" sum(totalteus) as totalteus, sum(rev) as rev,  sum(phcd20qty) as phcd20qty, sum(phcd40qty) as phcd40qty, "
			+" sum(phcd45qty) as phcd45qty, sum(phcm20qty) as phcm20qty, sum(phcm40qty) as phcm40qty, sum(phcm45qty) as phcm45qty, sum(thcrev) as thcrev "
			+" FROM VW_TRANS_REVENUE_TRANS_EXL WHERE  voyage_id is not null ";
			

/*	public static String GET_JV_REVENUE="select sum(journal_debit+journal_credit) as cost,journal_voyage as VOYAGE_ID,journal_vessel as vesselCode,v.vessel_name as vesselName,journal_sector as SECTOR_ID  from journalvoucher_dtl jvd "
	+" left join vessel_master v on v.vessel_code=jvd.journal_vessel "
	+" where   journal_narration like '%System Jv Revenue%'  and journal_account_head='40000017' ";		
	*/
	
	public static String GET_JV_REVENUE=" select coalesce(jv_share_rev,0) as cost,jvr.voyage_id,v.vessel_id as vesselCode,vs.vessel_name as vesselName,"
			 +" v.sector_id as SECTOR_ID from jv_revenue_allocation  jvr  left join voyage v on v.voyage_id=jvr.voyage_id " 
			 +" left join vessel_master vs on vs.vessel_code=v.vessel_id "  
			 +" where  slot='MARSALINER' and jv_type not like 'JT00%' ";
 //+" order by v.sector_id"
	
	public static String GET_JV_TYPE="select distinct jv_type_id from voyage_jv_type where voyage_id is not null ";
	
	public static final String GET_SAILING_REPORT_LIST = "SELECT distinct LOADING.COMPANY_CODE as companyCode,get_week_no(LOADING.SAILING_DT::date) as week, "
			+ "LOADING.VOYAGE_ID as voyage, LOADING.POL as pol, to_char(LOADING.SAILING_DT,'DD/MM/YYYY' )as sailingDate, "
			+ "LOADING.POD as pod, LOADING.SECTOR_NAME as sectorName, LOADING.THIRD_PARTY as thirdPartyOrSsf, "
			+ "LOADING.ACTIVITY_NAME as activityType,LOADING.VESSEL_OPERATOR as vesselOperator FROM   VIEW_SAILINGS LOADING where ";
	
	public static final String GET_VOYAGE_COMPLETION_LIST = " select v.voyage_id as voyage,vs.vessel_name as vesselName,v.sector_id as sectorName,v.company_wise as companyCode,to_char(vah1.commence_date,'DD/MM/YYYY' )  as voyageCommenceDt,"
			+" to_char(vah1.completion_date,'DD/MM/YYYY' ) AS voyageCompletionDt,"
			+" case when (select count(*) from ACTUAL_VOYAGE_TIME where voyage_no=v.VOYAGE_ID)=1 then 'Completed' " 
			+" when  (select count(next_voyage) from "   
			+" VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null)=1 " 
			+" then 'Completed' else 'Incomplete' end as voyageStatus1,'Completed' as voyageStatus " 
			+" from voyage v join vessel_master vs  on v.vessel_id=vs.vessel_code " 
			+" join view_voy_commence_comple_dt vah1 on v.VOYAGE_ID = vah1.VOYAGE_ID  and ";
	
	public static final String get_subslot_list = "select distinct  subslot as id,(SELECT MLO_Short_name  FROM mlo_master  WHERE mlo_code=subslot) as text from loading_summary  where  voyage_id in(select unnest(string_to_array(?, ',')))";
	
	public static final String get_slot_list = "select distinct  slot_code  as id,(SELECT MLO_Short_name  FROM mlo_master  WHERE mlo_code=slot_code ) as text from loading_summary  where  voyage_id in(select unnest(string_to_array(?, ',')))";

	public static final String get_revwd_slot_list = "select subslot as id,MLO_Short_name as text from wpr_review_subslot inner join mlo_master m on m.mlo_code=subslot where wpr_review_hdr_id in(select wpr_review_hdr_id from wpr_review_hdr where week_no=? and year=?) order by wpr_review_subslot_id";
	
	public static final String get_subslot_Teus = "with t as (select coalesce(sum(no_of_teus),0)teus from loading_summary  where voyage_id in(?) and slot_code in(?)) select case when count(*)=0 then 0 else teus end from t group by teus";
	
	public static final String get_subslot_Teus_By_POL = "with t as (select coalesce(sum(no_of_teus),0)teus from loading_summary  where voyage_id in(?) and slot_code in(?) and pol=? and port_sequence=?  ) select case when count(*)=0 then 0 else teus end from t group by teus";

//	public static final String complete_voyage_list = "select distinct  TBL_PBL.VOYAGE_ID from vw_pbl_iso() TBL_PBL inner join loading_summary on TBL_PBL.loading_id =loading_summary.loading_id   order by TBL_PBL.VOYAGE_ID ";

	public static final String complete_voyage_list = "select distinct  TBL_PBL.VOYAGE_ID from vw_pbl_iso() TBL_PBL where  voyage_id in(select distinct voyage_no  from vw_wpr_performance_sailing_report_test where nvl_tmpstmp(completion_date::timestamp,vw_get_voyage_completion_dt(voyage_no)) ::date>= (select w_start_date::date from week_date  where (now()-interval '60 day')::date  between w_start_date::date and w_end_date::date)   ) order by TBL_PBL.VOYAGE_ID ";
	
//	public static final String complete_voyage_list = "select distinct l.voyage_id   from loading_summary l join bill_of_lading_hdr bl on bl.loading_no=l.loading_id join voyage v on v.voyage_id=l.voyage_id left join singleinvoice_bl_dtl sbd on sbd.bl_no=bl.bl_no where l.special not in ('DF','D/F','Not to be Invoiced','SLOT SWAP','SWAP') and l.billing_terms not in ('DF','D/F','Not to be Invoiced', 'SLOT SWAP','SWAP') and l.no_of_teus>0 and l.flag  ::int<=1 and v.sch_end_date  ::date<=(now()+interval'2 month')::date and v.sch_start_date::date >= (now()-interval'3 month')::date  and null_or_empty(sbd.invoice_no)=true order by l.voyage_id "; 
	
//	public static final String complete_voyage_list = "select distinct voyage_id from voyage where voyage_id in( 'RBHUM-0177' ) order by voyage_id";
	
	public static final String INSERT_PROV_AMT_FRT_INV = "insert into prov_frt_amt_voyage(voyage,loading_id_prv,inv_amount,billing_description,is_inv_ca,pr_quot_no,bl_no_pr,missing_charges) values(?,(select distinct loading_no from bill_of_lading_hdr where bl_no=?),?,SUBSTRING ( ? ,0,case when position('MISSING=' in ? )=0 then length (?)+1 else position('MISSING=' in ? ) end ),(select case when (select count(*) from ( select invoice_no   from correction_advise  where invoice_no is not null and invoice_no!='' and fc_advise_no in(select fc_advise_no from correction_advise_detail where  ref_loading_id in (select distinct loading_no from bill_of_lading_hdr where bl_no=?)))a)=0 then 'N' else 'Y'end),?,?, SUBSTRING ( ? ,case when position('MISSING=' in ? )=0 then length (?) else position('MISSING=' in ? ) end ,position('MISSING=' in ? ) ) ) ";

	public static final String GET_PROV_AMT_FRT_INV = "select voyage,sum(inv_amount::numeric)::text as inv_amount from (select distinct voyage,replace(inv_amount,'null','0') ::numeric  inv_amount,loading_id_prv,billing_description from vw_prov_frt_amt_voyage where is_inv_ca is null or is_inv_ca='N') a group by voyage  order by voyage";
	
	public static final String GET_PROV_AMT_FRT_INV_POL = "select voyage||'-'||pol voyage,sum(inv_amount::numeric)::text as inv_amount from (select *,(select pol||'-'||port_sequence from loading_summary where loading_id  =pfa.loading_id_prv )pol from (select distinct voyage,inv_amount,loading_id_prv,billing_description from vw_prov_frt_amt_voyage where is_inv_ca is null or is_inv_ca='N') pfa) pfa group by voyage,pol  ";

	public static final String GET_PROV_AMT_FRT_INV_LOADING_NO =  "select loading_id_prv loading_no,sum(inv_amount::numeric)::text as inv_amount from (select distinct voyage,replace(inv_amount,'null','0') ::numeric inv_amount,loading_id_prv,billing_description from vw_prov_frt_amt_voyage) a group by loading_id_prv  order by loading_id_prv";
	
	public static final String getDirectionUtilization = "select * from vw_voyage_direction_utilization('')  where sector_id not in('IG-1') union  "
			+ "	 select sector , voyage , vessel,  ebdischargeteus,  wbdischargeteus, nbdischargeteus , sbdischargeteus , eballocationteus , wballocationteus , nballocationteus , sballocationteus,ebutilizationteus , wbutilizationteus , nbutilizationteus , sbutilizationteus from vw_voyage_direction_utilization_rob('IG-1','') ";
	
	public static final String getWgtDirectionUtilization = "select * from vw_voyage_direction_ton_utilization('')  where sector_id not in('IG-1') union  "
			+ "	 select sector , voyage , vessel,ebdischargetons , wbdischargetons , nbdischargetons , sbdischargetons , eballocationtons , wballocationtons , nballocationtons , sballocationtons , ebutilizationtons , wbutilizationtons , nbutilizationtons , sbutilizationtons "
			+ "	 from vw_voyage_direction_utilization_rob('IG-1','')  ";
	
//	public static final String getDirectionUtilization_leg_wise = "select * from vw_voyage_direction_utilization('')";
	
	public static final String GET_PROVISIONAL_COST="select  null_or_empty(provisionJvcost,0)+null_or_empty(provisioncost,0) from (select voyage_id,null_or_empty(sum(case when vessel_optr not like 'MARSALINER' and costtype in ('Agency Cost','THC Cost','Other Cost','Slot Cost') then charges "+
  " when vessel_optr  like 'MARSALINER' then charges  else 0 end),0) as provisioncost from estimates_dtl,voyage where voyage_code =? and voyage_code=voyage_id and (journal_no is null or journal_no='') group by voyage_id) A,"+

" (select voyage_id,sum(case when vessel_optr not like 'MARSALINER'    then  "+
" null_or_empty(slotcost,0)+null_or_empty(portcost,0)+null_or_empty(WRP,0)+null_or_empty(bunkergocost,0)+null_or_empty(bunkerfocost,0)+  "+
" null_or_empty(charterhirecost,0)+null_or_empty(othercost,0)+null_or_empty(cast(expected_days as double precision),0)*200  "+
"  when vessel_optr  like 'MARSALINER' then null_or_empty(slotcost,0)+null_or_empty(portcost,0)+null_or_empty(WRP,0)+null_or_empty(bunkergocost,0)+"+
"  null_or_empty(bunkerfocost,0)+null_or_empty(charterhirecost,0)+null_or_empty(othercost,0) else 0 end) as provisionJvcost  "+
"  from vw_jv_cost where voyage_id not in (select distinct journal_voyage from journalvoucher_dtl where journal_narration like 'System JV Cost Allocation -%') "+
 " and voyage_id=? group by voyage_id)b where a.voyage_id=b.voyage_id ";

	public final static String samplequery = "select distinct(a.quotation_no),a.bl_no,b.wo_no,"
			+ "to_char(b.SAILING_DT,'dd/mm/yyyy') SAILING_DT,a.SHIPPER_ID ,"
			+ "c.pol,c.pod,d.POT,"
			+ "coalesce(substr(coalesce(qp.remarks,f.remarks),0,"
			+ "(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN "
			+ "length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks,"
			+ "b.remarks,b.IMCO_FLAG,b.FLEXI_FLAG,b.SPECIAL,b.SHIPMENT,b.stack_type as stackType,f.QUOTATION_TYPE, get_company(b.subslot) as SUB_SLOT,"
			+ "b.FLAG,qp.TERMS_OF_SHIPMENT,get_port_iso(qp.pot) as quot_pot, get_port_iso(b.pod) as fls_pot,b.pod as fls_pod,f.voyage as quot_voyage " +
			" ,a.mlo_id,a.sector,b.fpod as lfpod,b.pod as lpod "+
			" from VW_BL_QT_DTLS_iso a, LOADING_SUMMARY b,VW_BL_FOR_INVOICE_GEN c,bill_of_lading_hdr d,"
			+ "QUOTATION f,QUOTATION_PORT_PAIR qp where a.quotation_no=? and a.quotation_no=qp.quotation_no "
			+ "and get_port_iso(qp.pol)=get_port_iso(b.pol) "
//			+ "and qp.active='Y' "
//			+ "and qp.pod= (case when b.fpod is not null then b.fpod else b.pod end) "
			+ "and a.BL_NO=d.BL_NO and C.VOYAGE=? and a.bl_no=? "; 
	
	public final static String surName = "select sur_name from surcharge_master where sur_code = ?";

//	public final static String containerQtyNew = " select M20,M40, M45, D20,D40,D45,R20,R40,OOG20,OOG40,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,OOG_SLOT_LOSS,DI20,DI40,MI20,MI40 from LOADING_SUMMARY L, BILL_OF_LADING_HDR B where  B.LOADING_NO = L.LOADING_ID and B.BL_NO = ?";
	public final static String containerQtyNew = "select M20,M40, M45, D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,DI20,DI40,MI20,MI40,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,OOG_SLOT_LOSS,LOADING_ID,special,(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_20+flexi_40+imco_20+imco_40+oog_slot_loss) tot_cont from LOADING_SUMMARY L, BILL_OF_LADING_HDR B where  B.LOADING_NO = L.LOADING_ID and B.BL_NO = ?";

	public final static String bal_AMT_active_oneoff = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qflexig20,qflexig40,qimcod40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45  from get_prov_quot_bybl(?,true,'','',true,'F') where  upper(quotation_type::text)='ONEOFF'::text and active='Y' ";
	
	public final static String bal_AMT_active_ongoing = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'','',true,'F') where   upper(quotation_type::text)!='ONEOFF'::text and active='Y' ";
	
	public final static String bal_AMT_active_oneoff_wo_voyage = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qflexig20,qflexig40,qimcod40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45  from get_prov_quot_bybl(?,false,'','',true,'F') where  upper(quotation_type::text)='ONEOFF'::text and active='Y' ";

	public final static String bal_AMT_inactive_oneoff = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,true,'','',true,'F') where   upper(quotation_type::text)='ONEOFF'::text and active!='Y' ";
	
	public final static String bal_AMT_inactive_ongoing = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'','',true,'F') where  upper(quotation_type::text)!='ONEOFF'::text and active!='Y' ";
	
	public final static String bal_AMT_active_ongoing_ISO = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','ISO',true,'F') where   upper(quotation_type::text)!='ONEOFF'::text and active='Y' ";
	
	public final static String bal_AMT_inactive_ongoing_ISO = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','ISO',true,'F') where  upper(quotation_type::text)!='ONEOFF'::text and active!='Y' ";
	
	public final static String bal_AMT_BY_JV_1 ="select quot_valid_till, quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexid20 qflexig20,qflexid40 qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 From scheduler_tmp_vw_current_quot_vs_jv where (quot_pol,quot_pod,qcustomer) in(select pol,pod,(select mlo_short_name    from mlo_master  where  mlo_code=mlo) from loading_summary  where loading_id  in(select loading_no from bill_of_lading_hdr  where bl_no  =?)) ";

	public final static String bal_AMT_BY_JV_2 ="select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexid20 qflexig20,qflexid40 qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 From scheduler_tmp_vw_current_quot_vs_jv where (quot_pol,get_port_iso(quot_pod),qcustomer) in(select pol,get_port_iso(pod),(select mlo_short_name    from mlo_master  where  mlo_code=mlo) from loading_summary  where loading_id  in(select loading_no from bill_of_lading_hdr  where bl_no  =?)) ";

	public final static String bal_AMT_BY_JV_3 =" select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexid20 qflexig20,qflexid40 qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 From scheduler_tmp_vw_current_quot_vs_jv where (quot_pol,quot_pod,jvcustomer) in(select pol,pod,(select mlo_category  from mlo_master  where mlo_code=mlo) from loading_summary  where loading_id  in(select loading_no from bill_of_lading_hdr  where bl_no  =?)) ";

	public final static String bal_AMT_BY_JV_4 =" select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexid20 qflexig20,qflexid40 qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 From scheduler_tmp_vw_current_quot_vs_jv where (quot_pol,get_port_iso(quot_pod),jvcustomer) in(select pol,get_port_iso(pod),(select mlo_category  from mlo_master  where mlo_code=mlo) from loading_summary  where loading_id  in(select loading_no from bill_of_lading_hdr  where bl_no  = ?)) ";

	public final static String bal_AMT_BY_approx_active_1 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'','ISO',true,'F') where active='Y' ";
	
	public final static String bal_AMT_BY_approx_active_2 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'','ISO',true,'T') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_active_3 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','',true,'F') where  active='Y' ";
	
	public final static String bal_AMT_BY_approx_active_4 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','',true,'T') where  active='Y' ";
	
	public final static String bal_AMT_BY_approx_active_5 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','ISO',true,'T') where   active='Y' ";
	
	public final static String bal_AMT_BY_approx_active_6 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','ISO',false,'T') where   active='Y' ";
	
	public final static String bal_AMT_BY_approx_inactive_1 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'','ISO',true,'F') where   active!='Y'";
	
	public final static String bal_AMT_BY_approx_inactive_2 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'','ISO',true,'T') where  active!='Y'  ";
	
	public final static String bal_AMT_BY_approx_inactive_3 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','',true,'F') where  active!='Y' ";
	
	public final static String bal_AMT_BY_approx_inactive_4 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','',true,'T') where  active!='Y' ";
	
	public final static String bal_AMT_BY_approx_inactive_5 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','ISO',true,'T') where active!='Y' ";
	
	public final static String bal_AMT_BY_approx_inactive_6 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','ISO',false,'T') where active!='Y' ";
	
	public final static String bal_AMT_BY_approx_POL_Country_active_6 = "select  quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','',true,'F') where active='Y' ";
	
	public final static String bal_AMT_BY_approx_POL_Country_inactive_7 = "select  quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','',true,'F') where  active!='Y'";
	
	public final static String bal_AMT_BY_approx_WITOUT_Country_active_8 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'','',true,'F') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_WITOUT_Country_active_9 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','ISO',true,'F') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_WITOUT_Country_active_10 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','CTRY',true,'F') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_WITOUT_Country_active_11 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'','',false,'F') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_WITOUT_Country_active_12 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','ISO',false,'F') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_WITOUT_Country_active_13 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','CTRY',false,'F') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_WITOUT_Country_active_14 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','ISO',false,'F') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_WITOUT_Country_active_15 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','CTRY',false,'F') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_WITOUT_POL_active_16 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'NOPORT','ISO',false,'T') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_WITOUT_POL_inactive_17 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'NOPORT','ISO',false,'T') where  active!='Y'  ";
	
	public final static String bal_AMT_BY_approx_WITOUT_POD_active_18 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','NOPORT',false,'T') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_WITOUT_POD_inactive_19 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'ISO','NOPORT',false,'T') where  active!='Y'  ";
	
	public final static String bal_AMT_BY_approx_pol_pod_Country_active_20 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','CTRY',true,'F') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_pol_pod_Country_inactive_21 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','CTRY',true,'F') where  active!='Y'  ";
	
	public final static String bal_AMT_BY_approx_pol_pod_Country_cust_category_active_22 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','CTRY',true,'T') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_pol_pod_Country_cust_category_inactive_23 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','CTRY',true,'T') where  active!='Y'  ";
	
	public final static String bal_AMT_BY_approx_pol_pod_Country_cust_category_active_24 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','NOPORT',true,'F') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_pol_pod_Country_cust_category_inactive_24 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','NOPORT',true,'F') where  active!='Y'  ";
	
	public final static String bal_AMT_BY_approx_pol_pod_Country_cust_category_active_25 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','NOPORT',false,'T') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_pol_pod_Country_cust_category_inactive_25 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','NOPORT',false,'T') where  active!='Y'  ";
	
	public final static String bal_AMT_BY_approx_pol_pod_Country_cust_category_active_26 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','NOPORT',false,'F') where  active='Y'  ";
	
	public final static String bal_AMT_BY_approx_pol_pod_Country_cust_category_inactive_26 = "select quot_valid_till,quotation_no quotationNo ,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qflexig20,qflexig40,qewrim20, qewrim40, qewrim45, qewrid20, qewrid40, qewrid45,qbafm20, qbafm40, qbafm45, qbafd20, qbafd40, qbafd45 from get_prov_quot_bybl(?,false,'CTRY','NOPORT',false,'F') where  active!='Y'  ";
	
	public static final String Update_FROM_JV_VIEW = "insert into scheduler_tmp_vw_current_quot_vs_jv (select * from vw_current_quot_vs_jv) ";

	public static final String GET_PROV_DETAIL_DESCP = "select distinct voyage,inv_amount,(select bl_no from bill_of_lading_hdr  where loading_no =loading_id_prv) bl_no,billing_description,loading_id_prv,null_or_empty(missing_charges,'') missing_charges from prov_frt_amt_voyage  where   voyage in(select unnest(string_to_array(?, ','))) order by voyage";

	public static final String WPR_REVIEW_INSERT = "insert into wpr_review_hdr(week_no,year,from_date,to_date,finance_approved_on,finance_approved_by,tpflag) values(?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),now(),?,?) returning wpr_review_hdr_id ";
	
	public static final String WPR_REVIEW_INSERT_OPS = "insert into wpr_review_hdr(week_no,year,from_date,to_date,ops_approved_on,ops_approved_by,tpflag) values(?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),now(),?,?) returning wpr_review_hdr_id ";

	public static final String WPR_REVIEW_INSERT_Final = "insert into wpr_review_hdr(week_no,year,from_date,to_date,final_approved_on,final_approved_by,tpflag) values(?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),now(),?,?) returning wpr_review_hdr_id ";

	public static final String WPR_REVIEW_INSERT_DETAIL = "insert into wpr_review_dtl (wpr_review_hdr_id ,sector ,vessel ,voyage ,port_rotation ,proforma ,performed ,teus ,revenue ,cost ,provisional_rev ,provisional_cost ,total_rev ,total_cost ,p_l ,own_third,remarks,port_sequence,vesseloptr ,completion_flag,completion_date) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'yyyy-mm-dd'))";
	
	public static final String WPR_REVIEW_INSERT_DETAIL_FINAL = "insert into wpr_review_dtl (wpr_review_hdr_id ,sector ,vessel ,voyage ,port_rotation ,proforma ,performed ,teus ,revenue ,cost ,provisional_rev ,provisional_cost ,total_rev ,total_cost ,p_l ,own_third,remarks_final,port_sequence,vesseloptr ,completion_flag,completion_date) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'yyyy-mm-dd'))";
	
	public static final String WPR_REVIEW_INSERT_DETAIL_OPS = "insert into wpr_review_dtl (wpr_review_hdr_id ,sector ,vessel ,voyage ,port_rotation ,proforma ,performed ,teus ,revenue ,cost ,provisional_rev ,provisional_cost ,total_rev ,total_cost ,p_l ,own_third,remarks_ops,port_sequence,vesseloptr ,completion_flag,completion_date) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'yyyy-mm-dd'))";
	
	public static final String WPR_REVIEW_INSERT_SUBSLOT = "insert into wpr_review_subslot (wpr_review_hdr_id,subslot) values(?,?)";
	
	public static final String WPR_REVIEW_INSERT_TEUS = "insert into wpr_review_teus (wpr_review_hdr_id,wpr_review_subslot_id,voyage,teus) values(?,(select wpr_review_subslot_id from wpr_review_subslot where wpr_review_hdr_id=? and subslot=?),?,?)";
	
	public static final String checkReviewed = "select count(*) from wpr_review_hdr where year= ? and week_no=?";
	
	public static final String getReviewedFlag = "select tpflag from wpr_review_hdr where year= ? and week_no=?";
	
	public static final String GET_OWN_VOYAGE_RVW_LIST = "select wpr_review_dtl_id wprDtlId,sector SECTOR_ID,vessel vesselName,voyage VOYAGE_ID,port_rotation PORT_ROTATION,proforma PROFORMA,performed PERFORMED,teus TEUS,revenue Revenue,cost ,provisional_rev provisionalRevenue,provisional_cost provisionalCost,total_rev totalRevenue,total_cost totalCost,p_l profitLoss,own_third ownThirdFlag,remarks reviewRemarks,port_sequence portSequence,vesseloptr vesselOptr,own_third THIRD_PARTY,completion_flag completionFlag,to_char(completion_date,'yyyy-mm-dd') completion_date,remarks_ops reviewRemarksOps,remarks_final reviewRemarksFinal from wpr_review_dtl where own_third='S' and wpr_review_hdr_id in(select wpr_review_hdr_id from wpr_review_hdr where week_no=? and year=?) ";
			
	public static final String GET_THIRD_VOYAGE_RVW_LIST = "select wpr_review_dtl_id wprDtlId,sector SECTOR_ID,vessel vesselName,voyage VOYAGE_ID,port_rotation PORT_ROTATION,proforma PROFORMA,performed PERFORMED,teus TEUS,revenue Revenue,cost ,provisional_rev provisionalRevenue,provisional_cost provisionalCost,total_rev totalRevenue,total_cost totalCost,p_l profitLoss,own_third ownThirdFlag,remarks reviewRemarks,port_sequence portSequence,vesseloptr vesselOptr,own_third THIRD_PARTY,completion_flag completionFlag,to_char(completion_date,'yyyy-mm-dd') completion_date,remarks_ops reviewRemarksOps,remarks_final reviewRemarksFinal from wpr_review_dtl where own_third='T' and wpr_review_hdr_id in(select wpr_review_hdr_id from wpr_review_hdr where week_no=? and year=?) ";
	
	public static final String get_reviewed_subslot_Teus = "select teus from wpr_review_teus where voyage = ? and wpr_review_subslot_id=  (select wpr_review_subslot_id from wpr_review_subslot where subslot =? and wpr_review_hdr_id=(select wpr_review_hdr_id from wpr_review_hdr where week_no=? and year=?))";
	
	public static final String GET_PENDING_WPR_SUBSLOT_TEUS = " with test as (select tues::int from pending_wpr_slot_tues where  pending_wpr_id= (select pending_wpr_id from pending_wpr where (week=?::int or null_or_empty(?)) and (year=?::int or null_or_empty(?)) and voyage =? ) and slot =? union select 0 as tues) select sum(tues)  from test";

	public static final String GET_FINANCE_CHECK = " select count(*) from wpr_review_hdr where finance_approved_by  is not null and finance_approved_by!='' and year= ? and week_no=?";
	
	public static final String GET_FINANCE_MSG = " select 'Reviewed By '||(select emp_name from employee_master where emp_id=finance_approved_by)||' On '||to_char(finance_approved_on,'dd/mm/yyyy hh24:mi') from wpr_review_hdr where year= ? and week_no=? ";
	
	public static final String GET_OPS_CHECK = " select count(*) from wpr_review_hdr where ops_approved_by  is not null and ops_approved_by!='' and year= ? and week_no=?";
			
	public static final String GET_OPS_MSG = " select 'Reviewed By '||(select emp_name from employee_master where emp_id=ops_approved_by)||' On '||to_char(ops_approved_on,'dd/mm/yyyy hh24:mi') from wpr_review_hdr where year= ? and week_no=? ";

	public static final String GET_FINAL_CHECK = " select count(*) from wpr_review_hdr where final_approved_by  is not null and final_approved_by!='' and year= ? and week_no=?";
					
	public static final String GET_FINAL_MSG = " select 'Reviewed By '||(select emp_name from employee_master where emp_id=final_approved_by)||' On '||to_char(final_approved_on,'dd/mm/yyyy hh24:mi') from wpr_review_hdr where year= ? and week_no=? ";

	public static final String WPR_REVIEW_UPDATE_DETAIL = "update wpr_review_dtl set provisional_rev =?,  provisional_cost =?,  total_rev =?,  total_cost=?,   p_l=?,  remarks=? where wpr_review_dtl_id=?";

	public static final String WPR_REVIEW_UPDATE_DETAIL_OPS = "update wpr_review_dtl set provisional_rev =?,  provisional_cost =?,  total_rev =?,  total_cost=?,   p_l=?,  remarks_ops=? where wpr_review_dtl_id=?";
	
	public static final String WPR_REVIEW_UPDATE_DETAIL_FINAL = "update wpr_review_dtl set provisional_rev =?,  provisional_cost =?,  total_rev =?,  total_cost=?,   p_l=?,  remarks_final=? where wpr_review_dtl_id=?";
	
	public static final String get_cost_for_nil_port_loading = "select coalesce(nullif(sum(proforma),null),0.0) proforma,coalesce(nullif(sum(performed),null),0.0) performed,coalesce(nullif(sum(cost),null),0) as cost from vw_wpr_performance_sailing_report_test_pol_wise where  voyage_no  =? and  (voyage_no ,port_rotation,port_sequence) not in (select distinct  voyage_id ,pol ,port_sequence  from loading_summary  where voyage_id =? order by port_sequence) and port_sequence::integer> ?::integer and (case when (select count(*)  from loading_summary  where voyage_id = ? and port_sequence::integer> ?::integer )>0 then port_sequence::integer < (select min(port_sequence::integer)  from loading_summary  where voyage_id =? and port_sequence::integer>?::integer) else 1=1 end) ";
	
	
	
	public final static String getBlSector = "select v.sector_id from voyage v, bill_of_lading_hdr h where v.voyage_id = h.voyage and h.bl_no = ? ";

	public final static String getBlSectorCompany = "select s.sec_company_code from voyage v, bill_of_lading_hdr h,sector_master s where v.voyage_id = h.voyage and v.sector_id = s.sector_code and h.bl_no = ? ";

	public final static String getQuotSector = "select distinct sector from QUOTATION_PORT_PAIR where quotation_no = ? " +
			" and POL = ? and pod = ? and sector = ? ";
	
	public static final String containerTEUS = "select  no_of_teus from LOADING_SUMMARY L, BILL_OF_LADING_HDR B where  B.LOADING_NO = L.LOADING_ID and B.BL_NO = ?";

	public static final String GET_thc_payer = "select coalesce(nullif(thc_uqr_payer,''),'') thc_uqr_payer,coalesce(nullif(thc_qahmd_payer,''),'') thc_qahmd_payer,coalesce(nullif(mt_monitor_payer,''),'')  mt_monitor_payer,coalesce(nullif(phc_payer,''),'') phc_payer from quotation_port_pair where quotation_no= ? and pol=? and pod=?";

	public static final String ALTR_BL_NUMBER_WO(String voyageId,String blNo, String cust, String woNo) {
		return "select bl_no,l.pol,l.pod from loading_summary l inner join bill_of_lading_hdr bl on "
			+ "l.loading_id=bl.loading_no and bl.bl_no != '"+blNo+"' and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') "
					+ "and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) "
					+ "where l.voyage_id ='"+voyageId+"' and "
			+ "l.pol in ('AEJE1','AEJE2','AEJE3') AND "
			+ "L.WO_NO ='"+woNo+"' "
			+ "and l.mlo='"+cust+"'";
		}
	
	public final static String quotlistquery1 = "select distinct a.VALID_TILL,a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.quotation_no = c.QUOTATION_NO and c.quotation_type!='ONEOFF'";
	
	public final static String getWoNo = "select l.wo_no from loading_summary l, bill_of_lading_hdr h where l.loading_id = h.loading_no and h.bl_no = ? ";

	public final static String getTHCRate = "select sum(coalesce(M20,0)) as M20, sum(coalesce(M40,0)) as M40,sum(coalesce(M45,0)) as M45, " +
			" sum(coalesce(D20,0)) as D20, sum(coalesce(D40,0)) as D40, sum(coalesce(D45,0)) as D45, sur_name as surchargename  from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp,surcharge_master " +
			" where qpp.QUOTATION_NO like 'Q%' and qpp.QUOTATION_NO = ? " +
			" and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ?  and sur_code=qc.SURCHARGE_ID  and qc.SURCHARGE_ID= ?   group by sur_name ";
	
	public final static String GET_VOYAGE_DATA="select count(*) as countdata from voyage where voyage_id in (select voyage from bill_of_lading_hdr where bl_no=?) and sch_start_date>=to_date('12/03/2017','dd/mm/YYYY') and sector_id='CCG SERVICE'";

	public static final String CLIENT_TYPE = "select coalesce(client_type,'') from country_master where country_id in (select distinct payer_country_id from payer_master where payer_code = ?)";

	public static final String GET_TAX = "select tsm.tax_type, tax_perc,tax_account_id from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where service_type = ? and service_provided = ? and client_type = ?  and (now()::date  between from_date and  to_date) ";

	public static final String SERVICE_TYPE = "select distinct coalesce(service_type,'') from account_head_master where acct_head_code = ?";
	
	public final static String blnolistquery = "select distinct(a.bl_no) as billno,c.PORT_SEQUENCE as port,a.pod as pod,a.mlo as mlo from VW_BL_FOR_INVOICE_GEN a, bill_of_lading_hdr b, LOADING_SUMMARY c";
//	public final static String blnolistquery = "select 'BL0483376' as billno,'4' as port,'AEJE1' as pod,'C00355' as mlo from VW_BL_FOR_INVOICE_GEN a, bill_of_lading_hdr b, LOADING_SUMMARY c";
	
	public final static String Oneoffquotlistquery2 = "select distinct a.VALID_TILL,a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.SECTOR = b.SECTOR and a.QUOTATION_NO like '%QT%' and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' ";
	
	public final static String Oneoffquotlistquery3 = "select distinct a.VALID_TILL,a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.SECTOR = b.SECTOR and a.QUOTATION_NO like '%QO%' and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' ";
	
	public static final String BTL_quotlistquery = "with a as( " + " SELECT  hdr.bl_no, vq.valid_from,   vq.valid_till, vq.quotation_no, vq.mlo_id, "
			+ "         to_date(to_char(l.sailing_dt, 'MM/DD/YYYY'::text), 'MM/DD/YYYY'::text) AS bl_date,   vq.remarks, vq.shipper_id, vq.sector "
			+ "    FROM vw_quotation_details vq, bill_of_lading_hdr hdr, voyage v,subslot_payer_mapping spm,   loading_summary l,quotation q  "
			+ " WHERE vq.pol::text = hdr.pol::text AND   hdr.voyage::text = v.voyage_id::text AND hdr.loading_no::text = l.loading_id::text AND vq.pod::text =   CASE "
			+ "   WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod   ELSE hdr.fpod "
			+ "             END::text and spm.subslot=l.subslot and spm.payer=vq.shipper_id "
			+ " and  (hdr.approved_by::text <> 'y'::text OR hdr.approved_by IS NULL OR hdr.approved_by::text = ''::text) and q.sub_slot=l.subslot and vq.quotation_no=q.quotation_no and hdr.bl_no =?) "
			+ " select distinct a.VALID_TILL,a.shipper_id,c.QUOTATION_NO from a,quotation c where   a.quotation_no = c.QUOTATION_NO and (a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL) ";

	public final static String quotlistquerynonsimatech = "select distinct a.VALID_TILL,a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_NON_SSF a,VW_BL_INVOICE_GEN_NON_SSF b where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id";
	
	public final static String OneoffquotlistquerySin = "select distinct a.VALID_TILL,a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.SECTOR = b.SECTOR and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' ";

	public final static String Oneoffquotlistquery1 = "select distinct a.VALID_TILL,a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' ";
	
	public final static String Oneoffquotlistquery4 = "select distinct a.VALID_TILL,a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL " 
			+" AND a.bl_no=? and a.bl_no=b.bl_no and b.actual_payer=a.MLO_id and a.SECTOR = b.SECTOR and a.quotation_no = c.QUOTATION_NO  and c.quotation_type='ONEOFF' ";
				
	public final static String quotlistquery2 = "select distinct a.VALID_TILL,a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.SECTOR = b.SECTOR and a.QUOTATION_NO like '%QT%' and a.quotation_no = c.QUOTATION_NO and c.quotation_type!='ONEOFF'";
	
	public final static String quotlistquery3 = "select distinct a.VALID_TILL,a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.SECTOR = b.SECTOR and a.QUOTATION_NO like '%QO%' and a.quotation_no = c.QUOTATION_NO and c.quotation_type!='ONEOFF'";

	public final static String getQuotlistPolChange = "select distinct a.VALID_TILL,a.QUOTATION_NO from VBL_QT_DTLS_PORT_CHANGE a,"
			+ " vlist_bl_for_invoice_gen b where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL "
			+ " AND a.bl_no= ? and a.bl_no=b.bl_no and b.actual_payer=a.MLO_id and a.pol = 'JAL' ";

	public final static String getQuotlistPodChange = "select distinct a.VALID_TILL,a.QUOTATION_NO from VBL_QT_DTLS_POD_CHANGE a,"
			+ " vlist_bl_for_invoice_gen b where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL "
			+ " AND a.bl_no= ? and a.bl_no=b.bl_no and b.actual_payer=a.MLO_id ";

	public final static String quotlistquerynonsimatechPol = "select distinct a.VALID_TILL,a.QUOTATION_NO from VBL_QT_DTL_NON_SSF_POLCHANGE a,vlist_bl_for_invoice_gen b "
			+ "where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no " + "and b.actual_payer=a.MLO_id";

	public final static String quotlistquerynonsimatechPod = "select distinct a.VALID_TILL,a.QUOTATION_NO from VBL_QT_DTL_NON_SSF_PODCHANGE a,vlist_bl_for_invoice_gen b "
			+ "where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no " + "and b.actual_payer=a.MLO_id";

	public final static String getBillDetail = "SELECT POL,POD,MLO FROM BILL_OF_LADING_HDR WHERE BL_NO = ? ";

	public final static String quotlistquerySinTs = "select distinct a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.QUOTATION_NO like '%QT%' and a.quotation_no = c.QUOTATION_NO and c.quotation_type!='ONEOFF'";

	public final static String quotlistquerySin = "select distinct a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.SECTOR = b.SECTOR and a.quotation_no = c.QUOTATION_NO and c.quotation_type!='ONEOFF'";

	public final static String GET_OOG_QTY = "select lo.OOG20,lo.OOG40 from LOADING_SUMMARY lo,bill_of_lading_hdr bl where bl.BL_NO=? and bl.LOADING_NO=lo.LOADING_ID";

	public final static String surchargeNewSector = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.sector = ? and  qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEKLF') "
			+ ")) as temp order by surcharge_id";
	
	public final static String surchargeNew = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEKLF') "
			+ ")) as temp order by surcharge_id";
	
	public final static String surchargeWithoutThcSector = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEKLF') "
			+ ")) as temp where temp.surcharge_id not in (select sur_code from surcharge_master where sur_desc like '%TRANSHIPMENT THC AT JAL%') order by surcharge_id";

	public final static String surchargeWithoutThc = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEKLF') "
			+ ")) as temp where temp.surcharge_id not in (select sur_code from surcharge_master where sur_desc like '%TRANSHIPMENT THC AT JAL%') order by surcharge_id";
	
	public final static String GET_PHC_PAYER_MISMATCH = "select phc_payer  from quotation_port_pair where phc_payer is not null and phc_payer !='' " +
			" and shipper_id != phc_payer and quotation_no = ? and pol = ? and pod = ? " ;
	
	public final static String fetchingBlAvalStatusFlag = "select bl_no from singleinvoice_bl_dtl where bl_no=?";

	public final static String getmloCompareBLwithQuots = "SELECT QUOTATION_NO,BL_NO,MLO_ID,MLO FROM QUOTATION Q,BILL_OF_LADING_HDR B WHERE Q.MLO_ID=B.MLO AND QUOTATION_NO= ? AND BL_NO=?";

	public final static String getContainerDetailsNew = "select container_type_id, "
			+ "container_type from container_type_master order by container_type_id";
	
	public final static String GET_CONTAINER_WEIGHT="select  count(*) weight from slot_msg_dtl   where bill_no =? and trim(upper(contr_type))='FULL' and slot_size::int=20 and weight>=26";

	public final static String GET_CONTAINER_WEIGHT1="select count(*) weight from slot_msg_dtl sd "
			+ "inner join slot_msg_hdr on slot_msg_hdr.slot_msg_id =sd.slot_msg_id "
			+ "inner join loading_summary ls on ls.pol=sd.pol and ls.pod=sd.pod and ls.fpod=sd.fpod and ls.mlo=sd.mlo_code and ls.slot_code=sd.slot "
			+ "and ls.subslot=sd.subslot and pol_seq=port_sequence and null_or_empty(ls.stack_type,'')=null_or_empty(sd.stack_type,'') "
			+ "and ls.voyage_id=slot_msg_hdr.voyage_no "
			+ "and loading_id in(select loading_no from BILL_OF_LADING_HDR where BL_NO=? "
			+ ")where  trim(upper(contr_type))='FULL' and slot_size::int=20  and weight>=26";
	
	public final static String oogslotclassquery = "select lo.OOG_SLOT_LOSS from LOADING_SUMMARY lo,bill_of_lading_hdr bl where bl.BL_NO=? and bl.LOADING_NO=lo.LOADING_ID";

	public final static String getLumpSumRate = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from quotation_port_pair where quotation_no = ? and pol = ? and pod = ? ";
	
	public final static String getLumpSumRateSector = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from quotation_port_pair where quotation_no = ? and pol = ? and pod = ? and sector = ? ";
	
	public final static String GET_CONTAINER_WEIGHT_INMAA="select  count(*) weight from slot_msg_dtl   where bill_no =? and trim(upper(contr_type))='FULL' and slot_size::int=20 and weight>21";

	public final static String GET_CONTAINER_WEIGHT1_INMAA="select count(*) weight from slot_msg_dtl sd "
			+ "inner join slot_msg_hdr on slot_msg_hdr.slot_msg_id =sd.slot_msg_id "
			+ "inner join loading_summary ls on ls.pol=sd.pol and ls.pod=sd.pod and ls.fpod=sd.fpod and ls.mlo=sd.mlo_code and ls.slot_code=sd.slot "
			+ "and ls.subslot=sd.subslot and pol_seq=port_sequence and null_or_empty(ls.stack_type,'')=null_or_empty(sd.stack_type,'') "
			+ "and ls.voyage_id=slot_msg_hdr.voyage_no "
			+ "and loading_id in(select loading_no from BILL_OF_LADING_HDR where BL_NO=? "
			+ ")where  trim(upper(contr_type))='FULL' and slot_size::int=20  and weight>21";
	
	public final static String getSpecialTerm = "SELECT L.SPECIAL FROM BILL_OF_LADING_HDR BLH, LOADING_SUMMARY L WHERE BLH.LOADING_NO=L.LOADING_ID AND BLH.BL_NO=?";
	
	public final static String getShipment = "SELECT L.SHIPMENT FROM BILL_OF_LADING_HDR BLH, LOADING_SUMMARY L WHERE BLH.LOADING_NO=L.LOADING_ID AND BLH.BL_NO=?";
	
	public final static String getTs = "SELECT L.FLAG FROM BILL_OF_LADING_HDR BLH, LOADING_SUMMARY L WHERE BLH.LOADING_NO=L.LOADING_ID AND BLH.BL_NO=?";

	public final static String DI20DI40ValueQuery = "select lo.DI20,lo.DI40,lo.mi20,lo.mi40,lo.FLEXI_20,lo.FLEXI_40,lo.IMCO_20,lo.IMCO_40,lo.RI20,lo.RI40,lo.OOG20,lo.OOG40,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40,lo.DI45,lo.REMARKS,lo.SPECIAL from LOADING_SUMMARY lo,bill_of_lading_hdr bl where bl.BL_NO=? and bl.LOADING_NO=lo.LOADING_ID";

	public final static String quoteChargesNewSector = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND (QPP.POD = ? or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? and QPP.sector = ? "
			+ " UNION ALL "
			+ "(select sum(coalesce(M20,0)) as M20, sum(coalesce(M40,0)) as M40,sum(coalesce(M45,0)) as M45, sum(coalesce(D20,0)) as D20, sum(coalesce(D40,0)) as D40,sum(coalesce(D45,0)) as D45, sum(coalesce(R20,0)) as R20, sum(coalesce(R40,0)) as R40, sum(coalesce(OOG20,0)) as OOG20,sum(coalesce(OOG40,0)) as OOG40, sum(coalesce(RI20,0)) as RI20,sum(coalesce(RI40,0)) as RI40  "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? and trans_port_id::int=1  "
			+ " and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ? and "
			+ " (case when 'SC0001'=? then (qc.surcharge_id=? or qc.surcharge_id like '40%') else qc.surcharge_id=? end) and QPP.sector = ?  group by qc.quotation_no  "
			+ " UNION "
			+ "select sum(coalesce(M20,0)) as M20, sum(coalesce(M40,0)) as M40,sum(coalesce(M45,0)) as M45, sum(coalesce(D20,0)) as D20, sum(coalesce(D40,0)) as D40,sum(coalesce(D45,0)) as D45, sum(coalesce(R20,0)) as R20, sum(coalesce(R40,0)) as R40, sum(coalesce(OOG20,0)) as OOG20,sum(coalesce(OOG40,0)) as OOG40, sum(coalesce(RI20,0)) as RI20,sum(coalesce(RI40,0)) as RI40  "
			+ "from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? and trans_port_id::int=1 "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or  QPP.POL = 'AEKLF') "
			+ "and (case when 'SC0001'=? then (qc.surcharge_id=? or qc.surcharge_id like '40%') else qc.surcharge_id=? end)  group by qc.quotation_no  )";
	
	public final static String quoteChargesNew = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND (QPP.POD = ? or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? "
			+ " UNION ALL "
			+ "(select sum(coalesce(M20,0)) as M20, sum(coalesce(M40,0)) as M40,sum(coalesce(M45,0)) as M45, sum(coalesce(D20,0)) as D20, sum(coalesce(D40,0)) as D40,sum(coalesce(D45,0)) as D45, sum(coalesce(R20,0)) as R20, sum(coalesce(R40,0)) as R40, sum(coalesce(OOG20,0)) as OOG20,sum(coalesce(OOG40,0)) as OOG40, sum(coalesce(RI20,0)) as RI20,sum(coalesce(RI40,0)) as RI40  "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? and trans_port_id::int=1  "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ? and "
			+ " (case when 'SC0001'=? then (qc.surcharge_id=? or qc.surcharge_id like '40%') else qc.surcharge_id=? end)  group by qc.quotation_no "
			+ " UNION "
			+ "select sum(null_or_empty(M20,0)) as M20, sum(null_or_empty(M40,0)) as M40,sum(null_or_empty(M45,0)) as M45, sum(null_or_empty(D20,0)) as D20, sum(null_or_empty(D40,0)) as D40,sum(null_or_empty(D45,0)) as D45, sum(null_or_empty(R20,0)) as R20, sum(null_or_empty(R40,0)) as R40, sum(null_or_empty(OOG20,0)) as OOG20,sum(null_or_empty(OOG40,0)) as OOG40, sum(null_or_empty(RI20,0)) as RI20,sum(null_or_empty(RI40,0)) as RI40  "
			+ "from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? and trans_port_id::int=1 "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or  QPP.POL = 'AEKLF') "
			+ "and (case when 'SC0001'=? then (qc.surcharge_id=? or qc.surcharge_id like '40%') else qc.surcharge_id=? end) group by qc.QUOTATION_NO  )";
	
	public final static String selectslotAC = "select SLOT_AC from VW_BL_FOR_INVOICE_GEN where bl_no=?";

	public final static String selectSubSlotAC = "select SUBSLOT from VW_BL_FOR_INVOICE_GEN where bl_no=?";
	
	public final static String surNo = "select sur_no from surcharge_master where " + "sur_code = ?";

	public final static String surchargeName = "select sur_name from surcharge_master where sur_code = ?";

	public final static String getIdforD20 = "select CONTAINER_TYPE_ID from container_type where CONTAINER_TYPE='D20'";
	
	public final static String getIdforD40 = "select CONTAINER_TYPE_ID from container_type where CONTAINER_TYPE='D40'";
	
	public final static String getcompanycode = "select distinct sec_company_code from sector_master s,voyage v WHERE v.sector_id=s.SECTOR_CODE AND voyage_id=?";

	public static final String select_SubSlotAC_loading ="select subslot from loading_summary  where loading_id  in(select loading_no from bill_of_lading_hdr  where bl_no  =?)";

	public final static String GET_REFER_QTY = "select lo.R20,lo.R40,lo.RI20,lo.RI40 from LOADING_SUMMARY lo,bill_of_lading_hdr bl where bl.BL_NO=? and bl.LOADING_NO=lo.LOADING_ID";

	public static final String GET_QUOT_SUBSLOT_TYPE = "select case when (sub_slot is null or sub_slot='' or sub_slot='BA1000') and ('BA1000'=?) then 1 when (sub_slot=?) and (sub_slot!='BA1000') then 1 else 0 end from quotation where quotation_no=?";

	public static final String GET_QUOT_SUBSLOT_TYPE_SING = "select case when (sub_slot='C00925') and ('C00925'=?) then 1 when (sub_slot is null or sub_slot='' or sub_slot!='C00925') and ('C00925'!=?) then 1 else 0 end from quotation where quotation_no=? ";
	
	public final static String samplequeryForBBO = "select distinct(a.quotation_no),a.bl_no,b.wo_no,"
			+ "to_char(b.SAILING_DT,'dd/mm/yyyy') SAILING_DT,a.SHIPPER_ID ,"
			+ "c.pol,c.pod,d.POT,"
			+ "coalesce(substr(coalesce(qp.remarks,f.remarks),0,"
			+ "(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN "
			+ "length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks,"
			+ "b.remarks,b.IMCO_FLAG,b.FLEXI_FLAG,b.SPECIAL,b.SHIPMENT,b.stack_type as stackType,f.QUOTATION_TYPE, get_company(b.subslot) as SUB_SLOT,"
			+ "b.FLAG,qp.TERMS_OF_SHIPMENT,get_port_iso(qp.pot) as quot_pot, get_port_iso(b.pod) as fls_pot,b.pod as fls_pod,f.voyage as quot_voyage " +
			" ,a.mlo_id,a.sector,b.fpod as lfpod,b.pod as lpod "+
			" from VW_BL_QT_DTLS_iso a, LOADING_SUMMARY b,VW_BL_FOR_INVOICE_GEN c,bill_of_lading_hdr d,"
			+ "QUOTATION f,QUOTATION_PORT_PAIR qp where a.quotation_no=? and a.quotation_no=qp.quotation_no "
			+ "and get_port_iso(qp.pol)=get_port_iso(b.pol) "
			+ "and qp.pot= (case when b.fpod is not null then b.fpod else b.pod end) and qp.active='Y' "
			+ "and a.BL_NO=d.BL_NO and C.VOYAGE=? and a.bl_no=? "; 
	
	public final static String getExrateLanka = "select e.CURRENCY as currency, round(value::NUMERIC,3) as round from exchange_rate_table e where   e.CURRENCY='SLR' AND EX_DATE=TO_DATE(?,'DD/MM/YYYY')";

	public final static String getExrate = "select v.CURRENCY as currency, round(e.value::NUMERIC,3) as round,v.EXCHANGE_RATE as rate from vbusiness_associate v "
			+ " left outer join exchange_rate_table e on  v.CURRENCY=e.CURRENCY and e.EX_DATE::date=TO_DATE(?,'DD/MM/YYYY') where v.company_code=?";

	public final static String GET_QUOT_CONT_TYPE = "select coalesce(container_type,'') from quotation where quotation_no=? ";

	public final static String getShortName = "select COMPANY_SHORT_NAME from vbusiness_associate where COMPANY_CODE=?";

	public static final String SELECT_REMARKS_LOADING = "select remarks from loading_summary where loading_id=?";

	public final static String getImcoD20Sector = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D20 <> 0 ";
	
	public final static String getImcoD20SectorTrans = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D20 <> 0 ";
	
	public final static String getImcoD20New = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D20 <> 0 ";
	
	public final static String getImcoD20NewTrans = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ?  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D20 <> 0 ";
	
	public final static String getImcoM40RateSector = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ? and M40 <> 0 ";
	
	public final static String getImcoM40RateSectorTrans = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ?  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ? and M40 <> 0 ";
	
	public final static String getImcoM40Rate = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M40 <> 0 ";
	
	public final static String getImcoM40RateTrans = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ?  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M40 <> 0 ";	
	
	public final static String getImcoD40Sector = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D40 <> 0 ";
	
	public final static String getImcoD40SectorTrans = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ?  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D40 <> 0 ";	
	
	public final static String getImcoD40New = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D40 <> 0 ";
	
	public final static String getImcoD40NewTrans = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ?  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D40 <> 0 ";	
	
	public final static String GET_Payer_COUNT ="  select count(*) as count from subslot_payer_mapping where subslot = ? ";
	
	public final static String GET_subslot_payer="  SELECT distinct  payer FROM subslot_payer_mapping where subslot = ?    ";

	public final static String getImcoM20RateSectorTrans = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and QPP.SECTOR = ? and M20 <> 0 ";	
	
	public final static String getImcoM20New = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M20 > 0 ";
	public final static String getImcoM40New = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M40 > 0 ";
	public final static String getflexiImcoNew = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?";

	public final static String getflexiImco20New = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and D20 <> 0";
	
	public final static String getflexiImco20Sector = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and QPP.SECTOR = ? and D20 <> 0";

	public final static String getflexiImco40New = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D40 <> 0";
	
	public final static String getflexiImco40Sector = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ? and D40 <> 0";
	
	public final static String getImcoM20Rate = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M20 <> 0 ";
	
	public final static String getImcoM20RateTrans = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ?  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M20 <> 0 ";
	
	public final static String getImcoM20RateSector = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and QPP.SECTOR = ? and M20 <> 0 ";
	
	public static final String getPayerPaymentCenter = " select PAYMENT_CENTER_COUNTRY as PAYMENT_COUNTRY from payer_master where payer_code = ? ";

	public final static String slotlossqry = "select coalesce(slotloss,0) as slotloss from quotation_port_pair where pol=? and pod=? and quotation_no=?";

	public final static String getex_ratenew = "select v.CURRENCY as currency, round(value::NUMERIC,3) as round,v.EXCHANGE_RATE as rate from vbusiness_associate v, exchange_rate_table e"
			+ "	where   v.CURRENCY=e.CURRENCY and company_code=? AND EX_DATE=TO_DATE(?,'DD/MM/YYYY')";

	public final static String getmloname = "select distinct c.COMPANY_CODE,c.COMPANY_SHORT_NAME from VW_BL_FOR_INVOICE_GEN a,"
			+ "vbusiness_associate c where a.BL_NO=? and c.COMPANY_CODE=a.mlo";

	public final static String getslotname = "select distinct c.COMPANY_CODE,c.COMPANY_SHORT_NAME from VW_BL_FOR_INVOICE_GEN a,"
			+ "vbusiness_associate c where a.BL_NO=? and c.COMPANY_CODE=a.slot_ac";

	public static final String GETPAYERMAILID = "select PAYER_FINANCE_EMAIL from payer_master where PAYER_FINANCE_EMAIL is not null and  payer_code = ?";
	
	public static final String GETSLOTCOUNT = "SELECT (CASE WHEN SUM(s_d20 + s_d40 + s_m20 + s_m40 + s_r20 + s_r40 + s_oog20 + s_oog40 + s_ri20 + s_ri40 + s_di20 + s_di40) > 0 THEN 'Y'  ELSE 'N' END ) AS FLAG FROM vw_get_slot_mes_count(?)";

	public final static String GET_INVOICE_TO_PAYER = "select trim(l.invoice_to) as invoice_to from loading_summary l, bill_of_lading_hdr h where l.loading_id = h.loading_no and h.bl_no = ? ";

	public final static String quoteChargesSector = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND (QPP.POD = ? or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? and QPP.SECTOR = ? "
			+ " UNION ALL "
			+ "(select sum(coalesce(M20,0)) as M20, sum(coalesce(M40,0)) as M40,sum(coalesce(M45,0)) as M45, sum(coalesce(D20,0)) as D20, sum(coalesce(D40,0)) as D40,sum(coalesce(D45,0)) as D45, sum(coalesce(R20,0)) as R20, sum(coalesce(R40,0)) as R40, sum(coalesce(OOG20,0)) as OOG20,sum(coalesce(OOG40,0)) as OOG40, sum(coalesce(RI20,0)) as RI20,sum(coalesce(RI40,0)) as RI40 "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? and trans_port_id::int=1 "
			+ " and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ? and "
			+ " (case when 'SC0001'=? then (qc.surcharge_id=? or qc.surcharge_id like '40%') else qc.surcharge_id=? end) and QPP.SECTOR = ?  group by qc.quotation_no "
			+ " UNION "
			+ "select sum(coalesce(M20,0)) as M20, sum(coalesce(M40,0)) as M40,sum(coalesce(M45,0)) as M45, sum(coalesce(D20,0)) as D20, sum(coalesce(D40,0)) as D40,sum(coalesce(D45,0)) as D45, sum(coalesce(R20,0)) as R20, sum(coalesce(R40,0)) as R40, sum(coalesce(OOG20,0)) as OOG20,sum(coalesce(OOG40,0)) as OOG40, sum(coalesce(RI20,0)) as RI20,sum(coalesce(RI40,0)) as RI40 "
			+ "from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? and trans_port_id::int=1 "
			+ " and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or  QPP.POL = 'AEKLF') "
			+ "and (case when 'SC0001'=? then (qc.surcharge_id=? or qc.surcharge_id like '40%') else qc.surcharge_id=? end)  group by qc.quotation_no  )";

	public final static String GET_OOG_SRCH_LIST = "select * from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no  and qpp.pol=? and qpp.pod=? and d20>0 and surcharge_id='SC0006'";

	public static final String GET_SPECIAL = "select special from loading_summary where loading_id=?";
	 
	public static final String VW_LOADING_SLOT_WITH_SLOT="select * from vw_loading_vs_slot(?,?)"; 
	 
	public static final String VW_LOADING_SLOT_WITH_OUT_SLOT="select * from vw_loading_vs_slot(?)"; 
	 
	public static final String check_BL_Exist_in_slot ="select count(*) from slot_msg_dtl  where bill_no IN (select bl_no from bill_of_lading_hdr where loading_no = ?)";	

	public static final String VW_LOADING_SLOT_WITH_SLOT_BL = "select * from vw_loading_vs_slot_bl(?)";

	public final static String checkSlotssfAvail = "SELECT L.SLOT_CODE FROM BILL_OF_LADING_HDR BLH, LOADING_SUMMARY L WHERE BLH.LOADING_NO=L.LOADING_ID AND BLH.BL_NO=?";

	public final static String getQuotDetailsPortChange = "select distinct(a.quotation_no),a.bl_no,to_char(b.SAILING_DT,'dd/mm/yyyy'),"
			+ " f.SHIPPER_ID, a.pol,c.pod,d.POT,substr(f.remarks,0,(case WHEN INSTR(f.remarks,'<>',1,1)=0 "
			+ " THEN length(f.remarks) ELSE INSTR(f.remarks,'<>',1,1)-1 END)),b.remarks, "
			+ " b.IMCO_FLAG,b.FLEXI_FLAG,f.TERMS_OF_SHIPMENT from VBL_QT_DTLS_PORT_CHANGE a,loading b, "
			+ " VLIST_BL_FOR_INVOICE_GEN c,bill_of_lading_hdr  d,QUOTATION f ";
	
	public final static String getQuotDetailsPodChange = "select distinct(a.quotation_no),a.bl_no,to_char(b.SAILING_DT,'dd/mm/yyyy'),"
			+ " f.SHIPPER_ID, c.pol,a.pod,d.POT,substr(f.remarks,0,(case WHEN INSTR(f.remarks,'<>',1,1)=0 "
			+ " THEN length(f.remarks) ELSE INSTR(f.remarks,'<>',1,1)-1 END)),b.remarks, "
			+ " b.IMCO_FLAG,b.FLEXI_FLAG,f.TERMS_OF_SHIPMENT from VBL_QT_DTLS_POD_CHANGE a,loading b, "
			+ " VLIST_BL_FOR_INVOICE_GEN c,bill_of_lading_hdr  d,QUOTATION f ";
	
	public final static String selectPayerCode = "select p.payer_code from payer_master p, mlo_master m where p.payer_short_name = m.mlo_short_name and m.mlo_code = ? ";

//	public static final String GET_UTILIZE_DETAIL_DESCP = "select * from (select * from vw_voyage_direction_utilization('') where sector_id not in('IG-1') union select sector , voyage , vessel,  ebdischargeteus,  wbdischargeteus, nbdischargeteus , sbdischargeteus , eballocationteus , wballocationteus , nballocationteus , sballocationteus,ebutilizationteus , wbutilizationteus , nbutilizationteus , sbutilizationteus from vw_voyage_direction_utilization_rob('IG-1' ) )aa where voyage_id in(select unnest(string_to_array(?, ',')) ) ";
	
//	public static final String GET_WGT_UTILIZE_DETAIL_DESCP = "select * from (select * from vw_voyage_direction_ton_utilization('')  where sector_id not in('IG-1') union select sector , voyage , vessel,ebdischargetons , wbdischargetons , nbdischargetons , sbdischargetons , eballocationtons , wballocationtons , nballocationtons , sballocationtons , ebutilizationtons , wbutilizationtons , nbutilizationtons , sbutilizationtons from vw_voyage_direction_utilization_rob('IG-1' ) )aa where voyage_id in(select unnest(string_to_array(?, ',')) )";
	
//	public static final String get_all_utilizationBreakup_rob_based = "select voyage voyage_id, sector sector_id, ebdischargeteus t_eb, ebdischargetons w_eb, wbdischargeteus t_wb, wbdischargetons w_wb, nbdischargeteus t_nb, nbdischargetons w_nb, sbdischargeteus t_sb, sbdischargetons w_sb, eballocationteus eb_allocation, eballocationtons eb_wgt_allocation, wballocationteus wb_allocation, wballocationtons wb_wgt_allocation, nballocationteus nb_allocation, nballocationtons nb_wgt_allocation , sballocationteus sb_allocation, sballocationtons sb_wgt_allocation, ebutilizationteus eb_utilization_per, ebutilizationtons eb_wgt_utilization_per, wbutilizationteus wb_utilization_per, wbutilizationtons wb_wgt_utilization_per , nbutilizationteus nb_utilization_per, nbutilizationtons nb_wgt_utilization_per, sbutilizationteus sb_utilization_per, sbutilizationtons sb_wgt_utilization_per from get_utilization_details_with_rob_mpg_voyagewise('MPG')";
	
	public static final String get_all_utilizationBreakup = "select ton.voyage_id,teus.sector_id, "
			+ " null_or_empty(robcalc.ebdischargeteus,teus.eb) t_eb, null_or_empty(robcalc.ebdischargetons,ton.eb)  w_eb, null_or_empty(robcalc.wbdischargeteus,teus.wb)  t_wb, null_or_empty(robcalc.wbdischargetons,ton.wb)  w_wb, null_or_empty(robcalc.nbdischargeteus,teus.nb)  t_nb, null_or_empty(robcalc.nbdischargetons,ton.nb)  w_nb, null_or_empty(robcalc.sbdischargeteus,teus.sb)  t_sb, null_or_empty(robcalc.sbdischargetons,ton.sb)  w_sb,"
			+ " eb_allocation,eb_wgt_allocation,wb_allocation,wb_wgt_allocation,nb_allocation,nb_wgt_allocation,sb_allocation,sb_wgt_allocation,"
			+ " null_or_empty(robcalc.ebutilizationteus,eb_utilization_per) eb_utilization_per,null_or_empty(robcalc.ebutilizationtons,eb_wgt_utilization_per) eb_wgt_utilization_per, "
			+ " null_or_empty(robcalc.wbutilizationteus,wb_utilization_per) wb_utilization_per, null_or_empty(robcalc.wbutilizationtons,wb_wgt_utilization_per) wb_wgt_utilization_per, "
			+ " null_or_empty(robcalc.nbutilizationteus,nb_utilization_per) nb_utilization_per, null_or_empty(robcalc.nbutilizationtons,nb_wgt_utilization_per) nb_wgt_utilization_per, "
			+ " null_or_empty(robcalc.sbutilizationteus,sb_utilization_per) sb_utilization_per, null_or_empty(robcalc.sbutilizationtons,sb_wgt_utilization_per) sb_wgt_utilization_per "
			+ " from vw_voyage_direction_utilization(?)  teus join vw_voyage_direction_ton_utilization(?)  ton on teus.voyage_id=ton.voyage_id and teus.sector_id=ton.sector_id "
			+ " left join (select * from vw_voyage_direction_utilization_rob('IG-1',?)) robcalc on robcalc.voyage =ton.voyage_id and robcalc.sector=ton.sector_id ";

	public static final String GET_PAP_WPR_DATA = "select sector_id,voyage_id voyageId,port_rotation portRotation,proforma,performed,total_teus SlotTues,total_revenue revenue,total_cost as cost,profit_loss profitLoss,eb,wb,nb,sb,eb_w,wb_w,nb_w,sb_w  from weekperform where year=? and week=? ";
	
	public static final String check_ISO_BASED_INV = "SELECT case when count(*)>0 then true else false end from  inv_quote_pick_iso where service_code =? and  pol_iso=get_port_iso(?) and  pod_iso =get_port_iso(?) ";

	public static final String check_ISO_BASED_INV_EITHER_POL_OR_POD = "SELECT case when count(*)>0 then true else false end from  inv_quote_pick_pol_pod_iso where service_code =? and (port_iso=get_port_iso(?) or port_iso=get_port_iso(?) )";

	public final static String getQuotSector_Iso = "select distinct sector from QUOTATION_PORT_PAIR where quotation_no = ? " +
			" and get_port_iso(POL) = get_port_iso(?) and get_port_iso(pod) = get_port_iso(?) and sector = ? ";
	
	public final static String getImcoD20SectorTrans_Iso = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D20 <> 0 ";
	
	public final static String getImcoD20NewTrans_Iso = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?)  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D20 <> 0 ";
	
	public final static String getImcoM20RateSectorTrans_iso = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and QPP.SECTOR = ? and M20 <> 0 ";
	
	public final static String getImcoM20RateTrans_Iso = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?)  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M20 <> 0 ";
	
	public final static String getImcoD20New_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D20 <> 0 ";
	
	public final static String getImcoD40SectorTrans_Iso = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?)  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D40 <> 0 ";	
	
	public final static String getImcoD20Sector_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D20 <> 0 ";
	
	public final static String getImcoM20RateSector_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and QPP.SECTOR = ? and M20 <> 0 ";
	
	public final static String getImcoM20Rate_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M20 <> 0 ";
	
	public final static String getImcoD40Sector_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D40 <> 0 ";
	
	public final static String getImcoD40New_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D40 <> 0 ";
	
	public final static String getImcoD40NewTrans_Iso = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?)  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D40 <> 0 ";
	
	public final static String getImcoM40RateSector_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ? and M40 <> 0 ";
	
	public final static String getImcoM40RateSectorTrans_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?)  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ? and M40 <> 0 ";
	
	public final static String getImcoM40Rate_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M40 <> 0 ";
	
	public final static String getImcoM40RateTrans_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?)  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M40 <> 0 ";	
	
	public final static String surchargeWithoutThcSector_Iso = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POD = 'AEKLF') "
			+ ")) as temp where temp.surcharge_id not in (select sur_code from surcharge_master where sur_desc like '%TRANSHIPMENT THC AT JAL%') order by surcharge_id";

	public final static String surchargeWithoutThc_Iso = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POD = 'AEKLF') "
			+ ")) as temp where temp.surcharge_id not in (select sur_code from surcharge_master where sur_desc like '%TRANSHIPMENT THC AT JAL%') order by surcharge_id";
	
	public final static String surchargeNewSector_Iso = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.sector = ? and  qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POD = 'AEKLF') "
			+ ")) as temp order by surcharge_id";
	
	public final static String surchargeNew_Iso = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POD = 'AEKLF') "
			+ ")) as temp order by surcharge_id";
	
	public final static String getLumpSumRateSector_Iso = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from quotation_port_pair where quotation_no = ? and get_port_iso(pol) = get_port_iso(?) and get_port_iso(pod) = get_port_iso(?) and sector = ? ";
	
	public final static String getLumpSumRate_ISO = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from quotation_port_pair where quotation_no = ? and get_port_iso(pol) = get_port_iso(?) and get_port_iso(pod) = get_port_iso(?) ";

	public final static String quoteChargesNewSector_Iso = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(?) AND (get_port_iso(QPP.POD) = get_port_iso(?) or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? and QPP.sector = ? "
			+ " UNION ALL "
			+ "(select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(?) AND get_port_iso(QPP.POD) = get_port_iso(?) and qc.SURCHARGE_ID=? and QPP.sector = ? "
			+ " UNION "
			+ "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, "
			+ "coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, "
			+ "coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ "from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or  QPP.POL = 'AEKLF') "
			+ "and qc.SURCHARGE_ID=?  )";
	
	public static final String quoteChargesNew_ISO = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(?) AND (get_port_iso(QPP.POD) = get_port_iso(?) or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? "
			+ " UNION ALL "
			+ "(select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(?) AND get_port_iso(QPP.POD) = get_port_iso(?) and qc.SURCHARGE_ID=? "
			+ " UNION "
			+ "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, "
			+ "coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, "
			+ "coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ "from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or  QPP.POL = 'AEKLF') "
			+ "and qc.SURCHARGE_ID=?   )";
	
	public static final String CHECK_WPR_VOYAGE_CLOSED = "select count(*) > 0 from pending_wpr pw where pw.voyage = ? and null_or_empty(pw.locked_by) = false";

	public static final String CHECK_WPR_VOYAGE_UNLOCKED = "select count(*) > 0 from pending_wpr pw where pw.voyage = ? and null_or_empty(pw.unlocked_by) = false";
	
	public static final String GET_VOYAGE_COSTING_SUMMARY = " select * from voyage_costing_summary vcs where vcs.voyage = ? order by vcs.slno ";
	

	/**
	 * Actual cost split for the WPR view, built from the same GL postings as the COST column
	 * (vw_operation_expenses, cost groups 5/6/8) so Charter + Bunker + EWRI + the remainder add
	 * back to COST, and each figure has the same posting detail the cost drill-down shows.
	 * Heads are matched by name: CHARTER HIRE%, %OIL CONSUM% (fuel oil / gas oil / JV fuel oil
	 * consumed) and %WAR RISK%.
	 */
	public static final String GET_WPR_COST_SPLIT = "select vw.voyage_no as voyageId, "
			+ "round(sum(case when a.acct_head_name ilike 'CHARTER HIRE%' then vw.dr - vw.cr else 0 end), 2) as charterCost, "
			+ "round(sum(case when a.acct_head_name ilike '%OIL CONSUM%' then vw.dr - vw.cr else 0 end), 2) as bunkerCost, "
			+ "round(sum(case when a.acct_head_name ilike '%WAR RISK%' then vw.dr - vw.cr else 0 end), 2) as ewriCost, "
			+ "round(sum(vw.dr - vw.cr), 2) as totalCost "
			+ "from vw_operation_expenses() vw "
			+ "left join account_head_master a on a.acct_head_code = vw.ah "
			+ "where vw.sg like any (array['5%','6%','8%']) "
			+ "and vw.voyage_no in (:voyageIds) "
			+ "group by vw.voyage_no";


	/**
	 * How a voyage's charter hire is worked out, one row per charter rate period: the part of the
	 * voyage inside the period, its days, the daily rate and the amount. It is the function the
	 * charter JV is split from, so the rows add up to what was posted. DISTINCT folds the
	 * identical rows produced when a vessel's charter approval carries two overlapping periods.
	 */
	public static final String GET_CHARTER_HIRE_SPLIT = "select distinct voy_from_dt as sortFrom, "
			+ "to_char(voy_from_dt, 'dd/mm/yyyy hh24:mi') as periodFrom, "
			+ "to_char(voy_to_dt, 'dd/mm/yyyy hh24:mi') as periodTo, "
			+ "round(days, 2) as days, charter_hire_amount as rate, fullcharter_hire_amt as amount "
			+ "from fn_chrtrhire_cost_split_ch_jv(:voyage) "
			+ "order by sortFrom";


	/**
	 * The voyage's bunker as Voyage Costing works it out, one row per fuel grade: MT burnt, the
	 * weighted-average price per MT and the cost. Shared by the two bunker queries below. The
	 * FO / GO quantities and all the cost columns are text in voyage_details, so they are only
	 * cast when they hold a number.
	 */
	private static final String VOYAGE_BUNKER_BY_FUEL = "vd as ( "
			+ "select 'VLSFO' as fuel, v.fovls_consumption as qty, v.fovls_actual_rate as rate, "
			+ "case when trim(v.fovls_bunker_consumption_cost) ~ '^-?[0-9]+(\\.[0-9]+)?([eE][-+]?[0-9]+)?$' "
			+ "then cast(trim(v.fovls_bunker_consumption_cost) as numeric) end as amount "
			+ "from voyage_details v where v.voyage = :voyage "
			+ "union all "
			+ "select 'LSMGO', v.lsmgo_consumption, v.gols_actual_rate, "
			+ "case when trim(v.gols_bunker_consumption_cost) ~ '^-?[0-9]+(\\.[0-9]+)?([eE][-+]?[0-9]+)?$' "
			+ "then cast(trim(v.gols_bunker_consumption_cost) as numeric) end "
			+ "from voyage_details v where v.voyage = :voyage "
			+ "union all "
			+ "select 'FO', case when trim(v.fo_consumption) ~ '^-?[0-9]+(\\.[0-9]+)?([eE][-+]?[0-9]+)?$' "
			+ "then cast(trim(v.fo_consumption) as numeric) end, v.fohs_actual_rate, "
			+ "case when trim(v.fo_bunker_consumption_cost) ~ '^-?[0-9]+(\\.[0-9]+)?([eE][-+]?[0-9]+)?$' "
			+ "then cast(trim(v.fo_bunker_consumption_cost) as numeric) end "
			+ "from voyage_details v where v.voyage = :voyage "
			+ "union all "
			+ "select 'GO', case when trim(v.go_consumption) ~ '^-?[0-9]+(\\.[0-9]+)?([eE][-+]?[0-9]+)?$' "
			+ "then cast(trim(v.go_consumption) as numeric) end, v.go_actual_rate, "
			+ "case when trim(v.go_bunker_consumption_cost) ~ '^-?[0-9]+(\\.[0-9]+)?([eE][-+]?[0-9]+)?$' "
			+ "then cast(trim(v.go_bunker_consumption_cost) as numeric) end "
			+ "from voyage_details v where v.voyage = :voyage "
			+ ") ";

	/**
	 * How a voyage's bunker cost is worked out: every bunker JV line posted against the voyage
	 * (same heads and groups as the Bunker figure in GET_WPR_COST_SPLIT), with the MT and price
	 * per MT it was priced from. A port line takes them from the Voyage Costing run that was
	 * current when the JV was posted - Cost Validation posts straight from that run, and a later
	 * re-run must not rewrite what was posted. A whole-voyage line (Mar-Apr 2026 postings, no
	 * port) takes them from voyage_details. Heads 50020001 / 50020002 are VLSFO / LSMGO, as in
	 * Cost Validation; the old voyage-level FO / GO lines are told apart by their narration.
	 */
	public static final String GET_BUNKER_COST_SPLIT = "with " + VOYAGE_BUNKER_BY_FUEL + ", "
			+ "posted as ( "
			+ "select h.journal_created_dt as posted_at, d.journal_account_head as ah, a.acct_head_name as head_name, "
			+ "d.journal_narration as narration, nullif(trim(d.port), '') as port, "
			+ "case when trim(d.port_sequence) ~ '^[0-9]+$' then cast(trim(d.port_sequence) as integer) else 0 end as seq, "
			+ "round(coalesce(d.journal_debitusd, 0) - coalesce(d.journal_creditusd, 0), 2) as amount "
			+ "from journalvoucher_dtl d "
			+ "join journalvoucher_hdr h on h.journal_no = d.journal_no "
			+ "join account_head_master a on a.acct_head_code = d.journal_account_head "
			+ "where d.journal_voyage = :voyage "
			+ "and a.acct_head_name ilike '%OIL CONSUM%' "
			+ "and d.sub_group_code like any (array['5%','6%','8%']) "
			+ "), "
			+ "lines as ( "
			+ "select p.*, (p.port is not null and p.seq > 0) as port_wise, "
			+ "case when (p.port is null or p.seq = 0) and p.narration ilike 'FUEL OIL COST%' then 'FO' "
			+ "when (p.port is null or p.seq = 0) and p.narration ilike 'GAS OIL COST%' then 'GO' "
			+ "when p.ah = '50020001' then 'VLSFO' "
			+ "when p.ah = '50020002' then 'LSMGO' "
			+ "else p.head_name end as fuel "
			+ "from posted p "
			+ "where p.amount <> 0 "
			+ ") "
			+ "select l.fuel, case when l.port_wise then l.port || '-' || l.seq end as port, "
			+ "sign(l.amount) * abs(coalesce(pw.qty, vd.qty)) as qty, "
			+ "coalesce(pw.rate, vd.rate) as rate, l.amount "
			+ "from lines l "
			+ "left join lateral ( "
			+ "select nullif(w.consmption, cast('NaN' as numeric)) as qty, nullif(w.rate, cast('NaN' as numeric)) as rate "
			+ "from port_wise_voyage_costing_bunker_consumption w "
			+ "where w.voyage = :voyage "
			+ "and w.port = l.port || '-' || l.seq "
			+ "and w.consmption_type = case l.fuel when 'VLSFO' then 'VSLFO' else l.fuel end "
			+ "order by (w.created_dt <= l.posted_at) desc, w.created_dt desc "
			+ "limit 1 "
			+ ") pw on l.port_wise "
			+ "left join vd on vd.fuel = l.fuel and not l.port_wise "
			+ "order by case l.fuel when 'VLSFO' then 1 when 'LSMGO' then 2 when 'FO' then 3 when 'GO' then 4 else 5 end, "
			+ "l.fuel, l.seq, l.posted_at";

	/**
	 * TEU and tonnage utilization for every voyage on the report, in ONE call - the two columns
	 * at the right-hand end of the Weekly Performance export. fn_voyage_utilization averages the
	 * quantity on board over the laden legs and divides by the vessel's nominal TEUs / deadweight,
	 * the same rule the Voyage Profitability report's Utilization tile uses. The voyages arrive as
	 * the comma-separated list the export already builds, so a week costs one query, not one per
	 * voyage. Needs db/setup-2026-09-23-wpr-voyage-utilization.sql.
	 */
	public static final String GET_VOYAGE_UTILIZATION = "select voyage_id as voyageId, "
			+ "teu_util_pct as teuUtilPct, ton_util_pct as tonUtilPct "
			+ "from fn_voyage_utilization(string_to_array(:voyages, ','))";


	/**
	 * The voyage's bunker per fuel grade as the latest Voyage Costing run has it - the check line
	 * under the Bunker popup, so a posting that no longer matches the fuel actually burnt shows up.
	 */
	public static final String GET_BUNKER_VOYAGE_COSTING = "with " + VOYAGE_BUNKER_BY_FUEL
			+ "select vd.fuel, vd.qty, vd.rate, round(vd.amount, 2) as amount "
			+ "from vd "
			+ "where coalesce(vd.amount, 0) <> 0 "
			+ "order by case vd.fuel when 'VLSFO' then 1 when 'LSMGO' then 2 when 'FO' then 3 else 4 end";


	/**
	 * The lines behind a voyage's Port Cost - everything in cost groups 5/6/8 of
	 * vw_operation_expenses that is not charter hire, bunker or war risk, which is exactly the
	 * remainder GET_WPR_COST_SPLIT leaves, so the popup adds up to the column. In practice these are
	 * the agents' port expense, agency fee and container commission purchase invoices. A purchase
	 * invoice line carries its port and port sequence on purchase_invoice_dtl; the view does not
	 * pass them through, so they are looked up from the matching invoice line. Other documents
	 * keep whatever port the view gives them.
	 */
	public static final String GET_WPR_PORT_COST_SPLIT = "with lines as ( "
			+ "select vw.vtype, vw.voucher_no, vw.ah, vw.voyage_no, "
			+ "coalesce(vw.dr, 0) - coalesce(vw.cr, 0) as amount, nullif(trim(vw.pol), '') as pol "
			+ "from vw_operation_expenses() vw "
			+ "left join account_head_master a on a.acct_head_code = vw.ah "
			+ "where vw.sg like any (array['5%','6%','8%']) "
			+ "and vw.voyage_no = :voyage "
			+ "and not (coalesce(a.acct_head_name, '') ilike 'CHARTER HIRE%' "
			+ "or coalesce(a.acct_head_name, '') ilike '%OIL CONSUM%' "
			+ "or coalesce(a.acct_head_name, '') ilike '%WAR RISK%') "
			+ "), placed as ( "
			+ "select l.*, coalesce(pd.port, l.pol) as port, pd.seq "
			+ "from lines l "
			+ "left join lateral ( "
			+ "select nullif(trim(d.port), '') as port, nullif(trim(d.port_sequence), '') as seq "
			+ "from purchase_invoice_dtl d "
			+ "where l.vtype = 'PI' and d.purchase_inv_no = l.voucher_no and d.voyage = l.voyage_no "
			+ "and d.act_name = l.ah and nullif(trim(d.port), '') is not null "
			+ "order by (d.bc_amount = l.amount) desc "
			+ "limit 1 "
			+ ") pd on true "
			+ ") "
			+ "select p.voucher_no as docNo, p.vtype as docType, p.port, "
			+ "nullif(trim(pm.port_desc), '') as portName, p.seq as portSeq, "
			+ "coalesce(a.acct_head_name, p.ah) as head, round(sum(p.amount), 2) as amount "
			+ "from placed p "
			+ "left join port_master pm on pm.port_code = p.port "
			+ "left join account_head_master a on a.acct_head_code = p.ah "
			+ "group by p.voucher_no, p.vtype, p.port, pm.port_desc, p.seq, a.acct_head_name, p.ah "
			+ "having round(sum(p.amount), 2) <> 0 "
			+ "order by case when p.seq ~ '^[0-9]+$' then cast(p.seq as integer) else 999 end, "
			+ "p.port nulls last, p.voucher_no, head";


	/**
	 * The IMR cycle of every voyage on the WPR, worked out exactly as the MIS report's
	 * fn_mis_vessel_voyage_status does (its cycle_own / cycle_member CTEs): the cycle is the swap
	 * declaration's GFS cycle, its own (main) voyage comes from swap_master_gfs_voyage_det, and the
	 * partner voyages declared under the same cycle are its members. Every member voyage takes the
	 * cycle; the main voyage also lists the partner voyages folded into it, as MIS shows
	 * "CYCLE - 21  + FOJA-2617, STBL-2616".
	 */
	public static final String GET_WPR_VOYAGE_CYCLE = "with cycle_own as ( "
			+ "select distinct sd.gfs_cycle as cycle, sgv.gfs_voyage as own_voyage "
			+ "from swap_master_gfs_voyage_det sgv "
			+ "join swap_declar_gfs sd on sd.swap_id = sgv.swap_id "
			+ "and sd.dec_gfs_ves_id = sgv.dec_gfs_ves_id and sd.gfs_cycle = sgv.dec_gfs_voy_id "
			+ "where coalesce(sgv.gfs_voyage, '') <> '' "
			+ "), cycle_member as ( "
			+ "select co.cycle, co.own_voyage, co.own_voyage as voyage_id from cycle_own co "
			+ "union "
			+ "select co.cycle, co.own_voyage, sgv.non_gfs_voyage "
			+ "from cycle_own co "
			+ "join swap_declar_partner sd on sd.non_gfs_cycle = co.cycle "
			+ "join swap_master_partner_voyage_det sgv on sgv.swap_id = sd.swap_id "
			+ "and sgv.dec_non_gfs_ves_id = sd.dec_non_gfs_ves_id and sgv.dec_non_gfs_voy_id = sd.non_gfs_cycle "
			+ "where coalesce(sgv.non_gfs_voyage, '') <> '' "
			+ ") "
			+ "select v.voyage_id as voyageId, "
			+ "(select string_agg(distinct cm.cycle, ', ') from cycle_member cm where cm.voyage_id = v.voyage_id) as cycle, "
			+ "(select string_agg(distinct cm.voyage_id, ', ') from cycle_member cm "
			+ "where cm.own_voyage = v.voyage_id and cm.voyage_id <> cm.own_voyage) as combinedVoyages "
			+ "from (select distinct voyage_id from voyage where voyage_id in (:voyageIds)) v";

}
