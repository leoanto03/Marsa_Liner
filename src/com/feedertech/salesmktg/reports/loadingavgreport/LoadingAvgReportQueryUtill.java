package com.feedertech.salesmktg.reports.loadingavgreport;

public class LoadingAvgReportQueryUtill {

	// public static String sGetWeeklyPerformanceValues =
	// "select A.COMPLETION_DATE, V.SECTOR_ID, V.VOYAGE_ID,trunc(V.SCH_END_DATE) - trunc(V.SCH_START_DATE)+1 PROFORMA,round( to_date(A.COMPLETION_DATE, 'DD/MM/YYYY HH24:MI') - START_DATE,2) PERFORMED,PORT_ROTATION, TEUS ,0 Revenue, 0 cost from ACTUAL_VOYAGE_TIME A LEFT OUTER JOIN VOYAGE V on A.VOYAGE_NO = V.VOYAGE_ID LEFT OUTER JOIN(select VOYAGE_ID, LISTAGG(FROM_PORT_ID, ' - ') WITHIN GROUP (ORDER BY PORT_SEQUENCE) AS PORT_ROTATION from VOYAGE_PORT GROUP BY VOYAGE_ID) P on A.VOYAGE_NO = P.VOYAGE_ID LEFT OUTER JOIN (select VOYAGE_ID, sum(No_of_teus) teus from loading where approved_by is not null group by VOYAGE_ID) L on A.VOYAGE_NO = L.VOYAGE_ID LEFT OUTER JOIN(select Voyage_No, bosp_dt  START_DATE from VESSEL_DEPARTURE_HDR  where port_Sequence =1) D on A.VOYAGE_NO = D.VOYAGE_NO";
	// public static String sGetWeeklyPerformanceValues =
	// "SELECT * FROM VIEW_WEEKLY_PERFORMANCE  where week=to_char( to_date(?,'DD/MM/YYYY')+1, 'IW' )"
	// + "and COMPANY_CODE like ? order by COMPANY_CODE,week,THIRD_PARTY";
	public static String GET_LOADING_AVG_LIST = "select * from vw_monthly_Loading(now()::date,null,null,null) order by customer,to_date('1-'||mon_year,'dd-mon-yy') ";
	
	public static String GET_LOADING_AVG_MONTH_LIST = "with dt as ("
		+" select date_trunc('month', now()) - (interval '1' month * generate_series(0,5)) dt "
		+" ) "
		+" select to_char(dt, 'mon-yy') mon_year from dt order by dt";

	
	public static String GET_LOADING_AVG_WEEKLY_LIST=" select * from vw_weekly_loading(now()::date, '', '','') order by 1";
	
	public static String GET_LOADING_AVG_WEEKLS=" with dt as ("
		+" select date_trunc('week', (now() - interval '2 week')) - (interval '1 week' * generate_series(0,7)) dt "//(now()- interval '6 days')
		+" )"
		+" select  dt,  get_week_no(dt::date) wk  from dt order by dt";
	
	
	public static String GET_PORT_ISO_CODE="select port_code from port_master where port_iso_code in(?)";
	
	public static String getCompanys = " select company_code as id,location as text from company_master order by company_code";
	
	public static String getYears="select distinct FIN_YEAR_ID as id,FIN_YEAR_ID as text  from  WEEK_DATE order by FIN_YEAR_ID";
	
	
	
	/*public static String getWeekUsignDate = "Select to_char(TRUNC(TO_DATE(?, 'DD-MM-YYYY')+1, 'IW')-1,'DD-MM-YYYY') fromDate,"
			+ " to_char(NEXT_DAY(TRUNC(TO_DATE(?, 'DD-MM-YYYY')+1,'IW'),'SATURDAY'),'DD-MM-YYYY') toDate,to_char( to_date(?,'DD-MM-YYYY')+1, 'IW' ) as week from dual";
*/
	public static String getWeekUsignDate ="select * from WEEK_DATE where to_Date(?,'dd/mm/yyyy') between W_START_DATE and W_END_DATE "
			+" or to_Date(?,'dd/mm/yyyy') between  W_START_DATE and W_END_DATE";
	
	/*public static String getWeek = " select to_char(TRUNC ( to_date(?, 'dd-mon-yyyy')+(? * 7) , 'IW')-1,'dd/mm/yyyy') as fromDate,to_char((TRUNC ( to_date(?, 'dd-mon-yyyy')+(? * 7) , 'IW')-1)+6,'dd/mm/yyyy') as toDate from dual";
*/
	public static String getWeek  ="select FIN_YEAR_ID, WEEK_NO,to_char(W_START_DATE,'dd/mm/yyyy') as W_START_DATE, to_char(W_END_DATE,'dd/mm/yyyy') as W_END_DATE from WEEK_DATE where FIN_YEAR_ID=? and WEEK_NO=?";
	
	public static String GET_PROVISIONS_LIST = "SELECT LOADING_ID as loadingId,VOYAGE_ID as voyage,SECTOR_NAME as sectorId,POL,POD,POT,MLO,SLOT as slotName,to_char(SAILING_DT,'dd/mm/yyyy') as sailingDate,M20,M40,"
			+ "M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,TOT_20 as total20,TOT_40 as total40,NO_OF_TEUS as totalTues,TOTAL_WEIGHT as weight,"
			+ "MH40,DH40,RH40,DI20,DI40,OOG_SLOT_LOSS as columntotal,REMARKS,COALESCE(MTY20,0)MTY20,COALESCE(MTY40,0)MTY40,COALESCE(LD20,0)LD20,COALESCE(LD40,0)LD40,COALESCE(RF20,0) as rf20sc,COALESCE(RF40,0) as rf40sc,COALESCE(PROVISIONS,0) as provisionAmount,COMPANY_CODE as companyCode "
			+ " FROM VW_WPR_PROVISIONS(?,?) p left join mlo_master c on p.mlo=c.mlo_code where company_Code like ? ";

	public static String GET_REVENUE_LIST = "SELECT VOYAGE_ID,COALESCE(COSCO,0) as COSCO,COALESCE(EMC,0) as EMC,COALESCE(HANJ,0) as HANJ,COALESCE(HAP,0) as HAP,"
			+ " COALESCE(HMM,0) AS HMM,COALESCE(KLIN,0) AS KLIN,COALESCE(NYK,0) AS NYK,COALESCE(OEL,0) AS OEL,COALESCE(OSS,0) AS OSS,"
			+ "COALESCE(PIL,0) AS PIL,COALESCE(SCI,0)AS SCI,COALESCE(MARSALINER,0) AS SSF,COALESCE(TSLINE,0)AS TSLINE,COALESCE(WHL,0) AS WHL,"
			+ "COALESCE(XCL,0) AS XCL,COALESCE(YML,0) AS YML,COALESCE(TUES,0) AS TUES,YEAR,SECTOR_NAME AS sectorName,VESSEL_NAME as vesselName"
			+ ",COALESCE(REVENUE,0) as REVENUE,COALESCE(PROVISIONS,0) as PROVISIONS,COALESCE(INCOME,0) as INCOME ,COMPANY_CODE AS companyCode,COALESCE(charter_hire_cost,0) as charterHireCost,COALESCE(rvc_cost,0)as rvCost,COALESCE(total_exp,0) as totalExp "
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
			+" COALESCE(sum(charter_hire_cost),0) as charterHireCost,COALESCE(sum(rvc_cost),0)as rvCost,COALESCE(sum(total_exp),0) as totalExp "  
			+" from  VW_WPR_REVENUE(?,?) where company_Code like ?";
	//to_date(?,'dd-mm-yyyy'),to_date(?,'dd-mm-yyyy')
	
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
	;

	public static String GET_JV_REVENUE="select sum(journal_debit+journal_credit) as cost,journal_voyage as VOYAGE_ID,journal_vessel as vesselCode,v.vessel_name as vesselName,journal_sector as SECTOR_ID  from journalvoucher_dtl jvd "
+" left join vessel_master v on v.vessel_code=jvd.journal_vessel "
+" where   journal_narration like '%System Jv Revenue%'  and journal_account_head='40000017' ";
//journal_voyage group by journal_voyage,journal_vessel,journal_sector "
	
	public static String GET_JV_TYPE="select distinct jv_type_id from voyage_jv_type where voyage_id is not null ";

	public static String slotText = "   select string_agg(mlo_short_name,',') as slotText from mlo_master where mlo_code in(select unnest(string_to_array(?,','))) ";

	public static String getPortISO_portList = "select port_code from port_master where port_iso_code = ? order by port_code";
	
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
	

	public static final String GET_AVG_REVENUE="select voyage_id as voyage,pol,pod,fpod,teus, revenue,tonnage,round((revenue/teus),2) avgfrt ,bound,sector from ( select loading_summary.voyage_id,loading_summary.pol,loading_summary.pod,loading_summary.fpod,sum((COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)+oog_slot_loss ) + 2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) )) teus, "
			+ "sum(null_or_empty(vsi_si_amount.invoice_amt,0)+ null_or_empty(phc.invoice_amt,0)+null_or_empty(DEBITNOTE_amountusd,0)+null_or_empty(creditNOTE_amountusd,0)+null_or_empty(ginv.invoice_amt,0) +((-1)*null_or_empty(thft.freightinvoi,0))+null_or_empty(legthsec.amount,0))  revenue, sum (total_weight) tonnage"
			+ " ,null_or_empty((select get_sector_port_bound(get_sector(loading_summary.voyage_id),loading_summary.pol,loading_summary.pod)  limit 1),''::text) bound,v.sector_id sector  from loading_summary "
			+ "left join vsi_si_amount on vsi_si_amount.loading_no=loading_summary.loading_id "
			+ "left join phc_AMOUNT_frightmaifest phc on phc.loading_no=loading_summary.loading_id "
			+ "left join DEBITNOTE_AMTUSD_FRIGHTMAIFEST dn on dn.invoice_no=vsi_si_amount.invoice_no "
			+ "left join creditnote_amtusd_frightmaifest cn on cn.invoice_no=vsi_si_amount.invoice_no "
			+ "left join vsi_gi_amount_dul ginv   on ginv.loading_no=loading_summary.loading_id "
			+ "left join trans_freight_account thft on thft.loading_no=loading_summary.loading_id and vsi_si_amount.invoice_no=thft.invoice_no "
			+ "left join trans_freight_account_leg legthsec on legthsec.loading_no=loading_summary.loading_id "
			+ "left join voyage v on v.voyage_id = loading_summary.voyage_id where 1=1 ";
	
	public static final String GET_AVG_REVENUE_DF= "select voyage,pol,pod,fpod,teus, revenue,tonnage,round((revenue/teus),2) avgfrt ,bound,sector from ( select voyage,case when dqpp.pol like '%-%' then split_part(dqpp.pol, '-', 2) else dqpp.pol end as pol,  case when dqpp.pod like '%-%' then split_part(dqpp.pod, '-', 2) else dqpp.pod end as pod,'' as fpod,sum(dfteus::numeric) as teus,sum(gh.bc_amount) revenue,sum(dfweight::numeric) tonnage,null_or_empty(( select get_sector_port_bound(get_sector(a.voyage),case when dqpp.pol like '%-%' then split_part(dqpp.pol, '-', 2) else dqpp.pol end,  case when dqpp.pod like '%-%' then split_part(dqpp.pod, '-', 2) else dqpp.pod end)  limit 1),''::text) bound, a.sectorname sector  from df_quotation_list_all() a  inner join df_quotation_port_pair dqpp on dqpp.quotation_no = a.quotationNo  join generalinvoice_hdr gh on gh.invoice_no = a.dfinvoiceno where 1=1 ";
	
	public static final String GET_AVG_REVENUE_WITH_DF_SWAP = "select voyage_id as voyage,pol,pod,fpod,teus, revenue,tonnage,round((revenue/teus),2) avgfrt ,bound,sector,billingterms from ( select loading_summary.voyage_id,loading_summary.pol,loading_summary.pod,loading_summary.fpod,sum((COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)+oog_slot_loss ) + 2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) )) teus, "
			+ "sum(null_or_empty(vsi_si_amount.invoice_amt,0)+ null_or_empty(phc.invoice_amt,0)+null_or_empty(DEBITNOTE_amountusd,0)+null_or_empty(creditNOTE_amountusd,0)+null_or_empty(ginv.invoice_amt,0) +((-1)*null_or_empty(thft.freightinvoi,0))+null_or_empty(legthsec.amount,0))  revenue, sum (total_weight) tonnage"
			+ " ,null_or_empty((select get_sector_port_bound(get_sector(loading_summary.voyage_id),loading_summary.pol,loading_summary.pod)  limit 1),''::text) bound,v.sector_id sector,billing_terms  billingterms  from loading_summary "
			+ "left join vsi_si_amount on vsi_si_amount.loading_no=loading_summary.loading_id "
			+ "left join phc_AMOUNT_frightmaifest phc on phc.loading_no=loading_summary.loading_id "
			+ "left join DEBITNOTE_AMTUSD_FRIGHTMAIFEST dn on dn.invoice_no=vsi_si_amount.invoice_no "
			+ "left join creditnote_amtusd_frightmaifest cn on cn.invoice_no=vsi_si_amount.invoice_no "
			+ "left join vsi_gi_amount_dul ginv   on ginv.loading_no=loading_summary.loading_id "
			+ "left join trans_freight_account thft on thft.loading_no=loading_summary.loading_id and vsi_si_amount.invoice_no=thft.invoice_no "
			+ "left join trans_freight_account_leg legthsec on legthsec.loading_no=loading_summary.loading_id "
			+ "left join voyage v on v.voyage_id = loading_summary.voyage_id where 1=1 and billing_terms in ('DF','SWAP') ";
	
	
	public static final String GET_AVG_RATE="SELECT POL,POD, ROUND(AVG(M20),2) M20,ROUND(AVG(M40),2) M40,ROUND(AVG(M45),2) M45,ROUND(AVG(D20),2) D20,ROUND(AVG(D40),2) D40,ROUND(AVG(D45),2) D45, bound, sector FROM( "
	+ "select DISTINCT quotation_port_pair.pol,quotation_port_pair.pod,mlo_short_name,M20,M40,M45,D20,D40,D45, null_or_empty((select get_sector_port_bound(get_sector(QuotwithInvoiceMatch.voyage),QuotwithInvoiceMatch.pol,QuotwithInvoiceMatch.pod)  limit 1),''::text) bound, sector from QuotwithInvoiceMatch "
	+ "inner join quotation_port_pair on QuotwithInvoiceMatch.quotation_no= quotation_port_pair.quotation_no and "
	+ "QuotwithInvoiceMatch.pol= quotation_port_pair.pol and QuotwithInvoiceMatch.pod= quotation_port_pair.pod "
	+ "inner join quotation_container_charges on quotation_container_charges.quotation_no=quotation_port_pair.quotation_no "
	+ "and quotation_container_charges.qpp_id=quotation_port_pair.qpp_id   and surcharge_id='SC0001' "
	+ "WHERE 1=1 ";
	
	public static final String GET_VOYAGE_SERVICE="SELECT voyage_id as id,voyage_id as text FROM VOYAGE WHERE SECTOR_ID IN (?) order by voyage_id";

	public static final String GET_AVG_RATE_DF = "SELECT POL,POD, ROUND(AVG(M20),2) M20,ROUND(AVG(M40),2) M40,ROUND(AVG(M45),2) M45,ROUND(AVG(D20),2) D20,ROUND(AVG(D40),2) D40, "
			+ " ROUND(AVG(D45),2) D45, bound, sector from ( select distinct case when dqpp.pol like '%-%' then split_part(dqpp.pol, '-', 2) else dqpp.pol end as pol, "
			+ " case when dqpp.pod like '%-%' then split_part(dqpp.pod, '-', 2) else dqpp.pod end as pod,get_customer_short_name(a.customer) mlo_short_name,dqcc.m20,dqcc.m40,dqcc.m45, "
			+ " dqcc.d20,dqcc.d40,dqcc.d45, null_or_empty(( select get_sector_port_bound(get_sector(a.voyage),case when dqpp.pol like '%-%' then split_part(dqpp.pol, '-', 2) else dqpp.pol end, "
			+ " case when dqpp.pod like '%-%' then split_part(dqpp.pod, '-', 2) else dqpp.pod end)  limit 1),''::text) bound, a.sectorname sector "
			+ " from df_quotation_list_all() a "
			+ " inner join df_quotation_port_pair dqpp on dqpp.quotation_no = a.quotationNo "
			+ " inner join df_quot_container_charges dqcc on dqcc.quotation_no = a.quotationNo and dqpp.qpp_id = dqcc.qpp_id and dqcc.surcharge_id = 'SC0001' "
			+ " where 1=1 ";
}
