package com.feedertech.mis.salesreport;

public class SalesReportQueryUtil {

	public static String BOCS_DATA = "select distinct BOCS_CODE  from BOCS_SECTOR_MAPPING order by BOCS_CODE";

	public static String GET_VESSEL_DATA = "select distinct V.VESSEL_CODE,V.VESSEL_NAME from vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ? and v.vessel_active='Y' order by v.vessel_code";

	public static String GET_VOYAGE_DATA = "select * from voyage where vessel_id=? order by voyage_id";

	public static String GET_SECTOR_VESSEL_DATA = "select distinct sector_id from voyage where vessel_id=? order by sector_id";

	public static String GET_CUSTOMER_DATA = "select * from mlo_master order by MLO_SHORT_NAME";

	public static String GET_SUPPLIER_DATA = "select vendor_name,vendor_short_name from vendor_master order by vendor_name";

	public static String GET_PORT_DATA = "select * from port_master order by port_code";

	public static String GET_USER_DATA = "select * from employee_master  order by EMP_ID";

	public static String GET_COMPANY_DATA = "select * from company_master order by Location";

	public static String GET_SECTOR_DATA = "select * from sector_master order by SECTOR_CODE";

	public static String GET_SECTOR_VOYAGE_DATA = "select * from voyage where sector_id=? order by voyage_id";

	public static String GET_BOCS_SECTOR_DATA = "select SECTOR_ID,TOTAL_TEUS,bocs_code,year from VW_MIS_TEAM_ACTIVITY_YW_RPT where bocs_code=?";

	public static String GET_VESSEL_UTILIZATION = "select voyage_id,TEUS_UTILIZED as projectteus,TOT_TEUS as actualtue,WEIGHT_UTILIZED as projectWeight,TOT_WEIGHT as actualweight from VW_MIS_VESSEL_UTILIZATION where VESSEL_ID=? and createdyear=? ";

	//public static String GET_VOYAGE_COST = "select VOYAGE_ID, SECTOR_NAME, VESSEL_CODE, VESSEL_NAME, NOOFDAYS, OFFDAYS, CHARTER_HIRE_COST, FO_COST, DO_COST, PORT_AGENCY_COST, LIABLTY_COST, AWRP_COST, EWRI_COST, KR_COST, LOH_COST, ARMED_GUARD_COST, CEV_COST from  VW_MIS_VOYAGE_COST_RPT where voyage_id=?";

	public static String GET_VOYAGE_COST = " select voyage as voyage_id,vessel_id as VESSEL_CODE ,SECTOR_NAME,VESSEL_NAME,days as NOOFDAYS, "+
            "  round(coalesce(no_of_off_days_diff,'0')::numeric,3) as OFFDAYS,round(coalesce(vd.CHARTER_HIRE_COST,'0')::numeric,2) as CHARTER_HIRE_COST, "+
            " round(coalesce(fo_bunker_consumption_cost,'0')::numeric,2) as FO_COST,round(coalesce(go_bunker_consumption_cost,'0')::numeric,2) as DO_COST, "+
            " round(coalesce((port_cost+agency_cost),'0')::numeric,2)as PORT_AGENCY_COST,round(coalesce(cl,'0')::numeric,2)  as LIABLTY_COST,round(coalesce(vd.awrp,'0')::numeric,2) as AWRP_COST, "+
            " round(coalesce(ARMED_GUARD_COST,'0')::numeric,2) as ARMED_GUARD_COST,round(coalesce(vd.ewri,'0')::numeric,2) as EWRI_COST, "+
            " round(coalesce(kr::numeric,'0'),2) as KR_COST,round(coalesce(loh,'0')::numeric,2) as loh_cost ,round(coalesce(CEV_COST,'0') ::numeric,2) as CEV_COST "+
            "  from voyage_details vd inner join voyage v on v.voyage_id=vd.voyage  "+
            " inner join vessel_master on vessel_id=vessel_code "+
            " inner join sector_master on sector_id=sector_code "+
            " inner join view_charter_hire_master_new vc on v.voyage_id=vc.voyage_id "+
            " left join VIEW_VOY_OFF_DAYS vv on v.voyage_id=vv.voyage_id WHERE V.VOYAGE_ID= ? ";
	
	public static String GET_PUNT_PERC = "select vessel,port,PERCENTAGE from vw_mis_vsl_punctual_perc where vessel=? and ETA_YEAR=? order by vessel";

	public static String GET_BUNKER_PUNT = "SELECT PERCENTAGE,SUPPLIED_PORT FROM vw_mis_bunker_punct_perc where Supplier_name=? and supplied_year=?";

	public static String GET_CHART_HIRE_COST(String vesselCode,String year){
		String sql="";
		 sql= "select sum((toDate::date-fromDate::date)*charter_hire_amount) HIRE_COST from( "
				+ " select case when extract (year from from_date) < '"+year+"' then to_date('01/01/"+year+"','DD/MM/YYYY') "
				+ " else from_date end as fromDate, "
				+ " case when extract (year from to_date) > "+year+" then to_date('31/12/"+year+"','DD/MM/YYYY') "
				+ " else to_date end as toDate,charter_hire_amount "
				+ " from vessel_approval_chrtrhire_dtl where "
				+ " charter_hire_code=( select charter_hire_code from vessel_approval_chrtrhire_hdr where vessel_code ='"+vesselCode+"') and "
				+ " (extract (year from from_date)='"+year+"' or extract (year from to_date)='"+year+"')) t1";
		 System.out.println(sql);
		 return sql;
	}

	public static String GET_BUNKER_COST = "select Amount,UPPER(TO_CHAR(TO_DATE(Month, 'MM'), 'mon'))||'-'|| VESSEL_ID as data from VW_MIS_bunker_cost ";

	public static String GET_PORT_AGENCY = "with voyages as( "
			+ "select distinct voyage_id from loading_summary where split_part(VOYAGE_ID, '-', 1) =? and "
			+ "to_char(sailing_dt, 'YYYY'::text)=? and to_char(sailing_dt, 'MM'::text)=?) "
			+ "select sum(amt_usd)::numeric(18,2) portCost,sum(total)::numeric(18,2) agencyCost  from voyages "
			+ "left join PORT_TARIFF_HDR p on p.voyage_id=voyages.voyage_id "
			+ "left join agency_tariff_calc a on a.voyage=voyages.voyage_id "; 

	public static String GET_MISCELLANEOUS_COST = "select Amount,port from VW_MIS_MISCELLANEOUS_COST";

	public static String GET_BUNKER_CONSUMPTION = "select distinct QUATITY,vessel_id,MONTH, TO_CHAR(TO_DATE(MONTH, 'MM') , 'MON') MONTHNAME,YEAR from VW_MIS_Bunker_Consumption ";

	public static String GET_PORT_STAY = "select * from (select Distinct year,sum(Hours)as Hours,Vessel_ID,Month, TO_CHAR(TO_DATE(MONTH, 'MM') , 'MON') MONTHNAME from VW_MIS_PORT_STAY group by year,Vessel_ID,Month order by Hours Desc) as temp";

	public static String GET_BERTH_STAY = "select Distinct VName,BERTHSTAY,smonth,TO_CHAR(TO_DATE(SMONTH, 'MM') , 'MON') MONTHNAME from VW_MIS_Berth_Stay";

	public static String GET_ROUND_VOYAGE = "select Distinct VESSEL_ID,eta_month,TO_CHAR(TO_DATE(ETA_MONTH, 'MM') , 'MON') MONTHNAME,eta_year,sum(coalesce(TOTALHR,0)) TOTALHR from vw_mis_round_voyage_time";

	public static String GET_NO_OF_MOVES_VOYAGE = "select distinct voyage_id from VW_MIS_NO_OF_MOVES order by voyage_id";

	public static String GET_NO_OF_MOVES = "select * from VW_MIS_NO_OF_MOVES";

	public static String GET_SPEED = "select port_id,avg_speed,min_speed,max_speed from vw_mis_speed";

	public static String GET_BERTH_PRODUCTIVITY = "select Distinct * from VW_MIS_Berth_Productivity ";

	public static String GET_COST_PER_TUES = "select * from (SELECT VOYAGE_ID,  POL, sum(NO_OF_TEUS) as NO_OF_TEUS,  YEAR FROM VW_MIS_TEUS_COST_NO_OF_TEUS    group by VOYAGE_ID,POL,YEAR order by VOYAGE_ID)a";

	public static String GET_PORT_TO_PORT_RATE = "select  sum(rate) rate,MLO_SHORT_NAME,POL,POD,YEAR from vw_mis_sales_port_to_port";

	public static String GET_RATE_VS_TEUS = "select * from(select MLO,MLO_SHORT_NAME,POL,POD,sum(RATE) RATE,sum(TOTAL_TEUS) TOTAL_TEUS from (select * from VW_MIS_RATE_VS_TEUS where VALID_FROM is not null and VALID_TILL is not null) as temp";

	public static String GET_TUES_UTILIZATION = "select Distinct VESSEL_ID,TEUS_UTILIZED,TOT_TEUS,WEIGHT_UTILIZED,TOT_WEIGHT,VOYAGE_ID,createdyear from VW_MIS_VESSEL_UTILIZATION ";

	public static String GET_CUSTOMER_PERFORMANCE = "select Distinct SUM(TOTAL) TOTAL,YEAR,MLO,COMPANY_ID from VW_MIS_TOTAL_TEUS_GRAPH  ";

	public static String GET_EW_UTILIZATION = "select * from (select VESSEL_ID,VOYAGE_ID,SECTOR_ID,coalesce(TEUS_UTILIZED,0) TEUS_UTILIZED,coalesce(TOT_TEUS,0) TOT_TEUS,coalesce(WEIGHT_UTILIZED,0) WEIGHT_UTILIZED,coalesce(TOT_WEIGHT,0) TOT_WEIGHT,YEAR,COMPANY,substr(VOYAGE_ID,-1,1) as BOUND from VW_MIS_VESSEL_UTILIZED_EW) as temp";
	
	public static String GET_CUSTOMER_SUPPORT = "select Distinct SUM(TOTAL) TOTAL,YEAR,MLO,COMPANY_ID from VW_MIS_TOTAL_TEUS_GRAPH ";

	public static String GET_BILL_PERFORMANCE = "select Distinct TO_CHAR(TO_DATE(MONTH, 'MM') , 'MON') as month,DELAY from VW_MIS_BILLING_RPT where CREATED_BY !='AUTOMATIC'";

	public static String GET_TDR_PERFORMANCE = "Select Distinct VESSEL_ID,POL,COMPANY,TDR_YEAR,sum(DAYS_DELAY_AVG) DAYS_DELAY_AVG,sum(HRS_DELAY_AVG),count(*)  from VW_MIS_TDR_PERFORM_DRILL_DOWN ";

	public static String GET_FLS_PERFORMANCE = "Select Distinct VESSEL_ID,POL,COMPANY,FLS_YEAR,sum(DAYS_DELAY_AVG) DAYS_DELAY_AVG,sum(HRS_DELAY_AVG) HRS_DELAY_AVG from FLS_performance_Details";

	public static String GET_FLS_APPROVE_UNLOCK = "select Distinct APPROVED_BY,Sum(APPROVED) APPROVED,YEAR,Sum(UNLOCK) UNLOCK, TO_CHAR(TO_DATE(MONTH, 'MM') , 'MON') as MONTH,UNLOCK_BY from VW_MIS_FLS_UL_PERFORM_RPT";

	public static String GET_INCOME_SUMMARY = "select 	 ACCT_HEAD_CODE,ACCT_HEAD_NAME from ACCOUNT_HEAD_MASTER where 	 ACCT_HEAD_CODE like '4%'";
	public static String GET_EXPENSE_SUMMARY = "select ACCT_HEAD_CODE,ACCT_HEAD_NAME from ACCOUNT_HEAD_MASTER  where ACCT_HEAD_CODE like '6%'";

	public static String GET_INCOMING_SUMM_PER = "select distinct CODE,TOTAL_AMOUNT,ACCOUNT_NO from VW_MIS_INCOME_SUMMARY_PER ";

	public static String GET_EXPENSE_SUMM_PER = "select distinct CODE,TOTAL_AMOUNT,ACCOUNT_NO from VW_MIS_EXPENSE_SUMMARY_PER ";

	public static String GET_SCORING = "select Distinct INCOME_RANK,INCOME_TOTAL,TEUS_RANK,TEUS_TOTAL,OUTSTNG_AMT_RANK,OUTSTNG_AMT_TOTAL from VW_MIS_Scoring_MLO";

	public static String GET_TOP_TUES = "select * from (select NO_OF_TEUS,Voyage_id from VW_MIS_TOP_TENTEUS ";

	public static String GET_FEET_AVAIL = "select Distinct SECTOR_ID,sum(VESSEL_CAPACITY) VESSEL_CAPACITY,sum(LOADED)  LOADED,YEAR,TO_CHAR(TO_DATE(MONTH, 'MM'), 'MON') AS monthname,  MONTH,count(*) "
			+ " from VW_MIS_FLEET_AVAILABILITY  ";

	public static String GET_CAPACITY_AVAIL = "select VESSEL_ID,SECTOR_ID,VESSEL_CAPACITY,Sum(LOADED) LOADED,SAILING_YEAR,TO_CHAR(TO_DATE(SAILING_MONTH, 'MM'), 'MON') monthname,SAILING_YEAR as  year from VW_MIS_CAPACITY_UTIL_TOTAL ";

	public static String GET_LADEN_AVAIL = "select distinct sum(THROUGHPUT_TEUS) as THROUGHPUT_TEUS,CREATEDYEAR,TO_CHAR(TO_DATE(CREATEDMONTH, 'MM'), 'MON') AS monthname,CREATEDYEAR from VW_MIS_Laden ";

	public static String GET_COST_PER_TEUS = "Select Distinct Sum(INCOME) as INCOME,Sum(NO_OF_TEUS) as NO_OF_TEUS,YEAR,TO_CHAR(TO_DATE(MONTH, 'MM'), 'MON') AS monthname,MONTH from VW_MIS_TEUS_COST_FINANCE  ";
}
