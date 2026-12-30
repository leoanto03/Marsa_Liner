package com.feedertech.operation.report.bunkerReportCosting;

public class BunkerReportCostingQueryUtil {

	//public final static String GET_VESSEL = "select distinct VESSEL_CODE id , VESSEL_CODE||'-'||vessel_name as text,vessel_name from  vessel_master where VESSEL_ACTIVE = 'Y' order by vessel_name";

	public final static String GET_VESSEL = "select distinct  v.vessel_code as id , v.vessel_code||'-'||V.vessel_name as text,vessel_name  from vessel_master v where v.flag!='T' order by v.vessel_code";

	public final static String GET_VOYAGE = "select voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  from voyage where vessel_id = ? order by voyage_id";

	public final static String GET_VOYAGENew = "select voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  from voyage where vessel_id = ? and activity_code<>'A0004' and company_wise = 'C0003' "
			   +" union  "
			   +" select voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  from voyage where vessel_id = ?  and company_wise != 'C0003'";
	
	public final static String sGetPortCostingValues = "select vm.vessel_name as vessel,v.TO_PORT as PORT,to_char(v.vessel_arrived_harbour,'dd/mm/yyyy hh24:mi') as vessel_arrived_harbour,"
			+ "" + "   to_char(v.berthed,'dd/mm/yyyy hh24:mi')as berthed, to_char(d.VESSEL_SAILED,'dd/mm/yyyy hh24:mi') as DEPARTURE_DT, "
			+ "  change(d.hatch_cover_moves) as hatch_cover_moves,change(coalesce(d.GEAR_BOX,'0')) as GEAR_BOX,v.no_of_tugs as no_of_tugs,d.Tugs_For_Sailing as Tugs_For_Sailing,"
			+ "(select sum(TOTAL_WEIGHT) from loading where voyage_id= v.VOYAGE_ID and pol = v.TO_PORT  and PORT_SEQUENCE = v.PORT_SEQUENCE and APPROVED_DT is not null) "
			+ "as LOAD_TONS,  "
			+ " (select sum(TOTAL_WEIGHT) from loading where voyage_id= v.VOYAGE_ID and pod = v.TO_PORT  and APPROVED_DT is not null) as DISCHARGE_TONS,   "
			+ "  coalesce(PORT_TARIFF_HDR.AMT_USD,'0') as AMT_USD,coalesce(PORT_TARIFF_HDR.EXG_RATE,'0') as EXG_RATE, "
			+ "  '0' as LIGHT_DUES,'0' as LIGHT_DUES_CARGO,'' as OHTER_INFO, "
			+ " CONCAT((case when (v.COMMENTS = ' ' or v.COMMENTS is null) then '-' else concat('Arrival Remarks: ', v.COMMENTS) end),"
			+ " (case when (d.REMARKS  = ' ' or d.REMARKS  is null) then '-' else concat(' Departure Remarks: ', d.REMARKS) end)) as REMARKS from "
			+ "  vessel_departure_hdr d, vessel_master vm, Vessel_Arrival_Hdr v left outer join "
			+ " PORT_TARIFF_HDR on PORT_TARIFF_HDR.VOYAGE_ID = v.VOYAGE_ID and "
			+ "  PORT_TARIFF_HDR.PORT_SEQUENCE = v.PORT_SEQUENCE where  v.VESSEL=vm.VESSEL_CODE "
			+ "  and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID= ? order by TO_NUMBER(v.PORT_SEQUENCE) ";

	public final static String sgetStatementOfFactsValues = " SELECT  VOYAGE_ID,SECTOR_NAME, VESSEL_NAME,  VESSEL_CODE, ONHIRE_from_date,OFFHIRE_fromdate , VESSEL_CAPACITY ,GRT ,NRT,LOA ,VOA,FUEL_OIL_TYPE , "
			+ " GAS_OIL_TYPE ,  FO_AT_SEA, GO_AT_SEA, FO_IN_PORT , GO_IN_PORT,   OFFHIRE_todate,VOYAGE_OWNER as VOYAGE_OWNER   , coalesce(to_char(commence_date::timestamp without time zone,'dd/mm/yyyy hh24:mi:ss'),'')  as commence_date , "  
			+"coalesce(to_char(completion_date::timestamp without time zone,'dd/mm/yyyy hh24:mi:ss'),'')  as  completion_date ,  "
			+ " COALESCE( total_no_voy_days,0) as total_no_voy_days ,actual_voy_days from view_statement_vsl_particulars where voyage_id= ? ";

	public final static String sgetRVDaysValues = 
			" WITH a "
			+ "AS ( "
			+ "	SELECT coalesce(nullif(proforma_days, ''), '0')::NUMERIC * 24 * 60 + coalesce(nullif(proforma_hours, ''), '0')::NUMERIC * 60 + coalesce(nullif(proforma_mins, ''), '0')::NUMERIC AS voy_profroma "
			+ "		,round(coalesce(SUM(STAY_HRS), '0') * 60 + coalesce(SUM(STEAMING_HOUR), '0') * 60 + coalesce(sum(STEAMING_MIN), '0') + coalesce(SUM(STAY_HRS_CON), '0') * 60 + coalesce(sum(stay_min), '0') + coalesce(SUM(STEAMING_CONT_HOUR), '0') * 60 + coalesce(sum(STEAMING_CONT_MIN), '0')) AS proforma_voy_days "
			+ "		,coalesce(NOOFDAYS, '0') AS OFFDAYS "
			+ "		,coalesce(WEEKS, '0') || ' Weeks ' || coalesce(DAYS, '0') || ' Days ' || coalesce(HOURS, '0') || ' Hours ' || coalesce(MINUTES, '0') || ' Minutes ' AS offhiretime "
			+ "		,v.voyage_id "
			+ "	FROM voyage v "
			+ "	LEFT JOIN VOYAGE_PORT VP ON v.voyage_id = vp.voyage_id "
			+ "	LEFT JOIN VIEW_VOY_OFF_DAYS U ON V.VOYAGE_ID = U.VOYAGE_ID "
			+ "	LEFT JOIN OFF_HIRE_TIME o ON V.VOYAGE_ID = o.voyage_id "
			+ "	WHERE v.VOYAGE_ID = ?  and is_next_voyage='N' "
			+ "	GROUP BY NOOFDAYS "
			+ "		,v.voyage_id "
			+ "		,WEEKS "
			+ "		,DAYS "
			+ "		,HOURS "
			+ "		,MINUTES "
			+ "		,proforma_days "
			+ "		,proforma_hours "
			+ "		,proforma_mins "
			+ "	ORDER BY v.voyage_id "
			+ "	) "
			+ "	,b "
			+ "AS ( "
			+ "	SELECT CASE "
			+ "			WHEN voy_profroma::NUMERIC <> 0 "
			+ "				THEN voy_profroma "
			+ "			ELSE proforma_voy_days "
			+ "			END AS proforma_voy_days "
			+ "		,OFFDAYS "
			+ "		,offhiretime "
			+ "		,voyage_id "
			+ "	FROM a "
			+ "	) "
			+ "SELECT fun_days_hrs_min(proforma_voy_days::INT) AS proforma_voy_days "
			+ "	,trunc(proforma_voy_days / 1440, 2) AS totalproformaVoyDays "
			+ "	,OFFDAYS "
			+ "	,offhiretime "
			+ "	,voyage_id "
			+ "FROM b";
	
	
	/*	" select fun_days_hrs_min(proforma_voy_days::int) as proforma_voy_days,trunc(proforma_voy_days/1440,2) as totalproformaVoyDays,OFFDAYS,offhiretime,voyage_id from( "+
	" SELECT  round(coalesce(SUM(STAY_HRS),'0')*60+coalesce(SUM(STEAMING_HOUR),'0')*60+ coalesce(sum(STEAMING_MIN),'0')+coalesce(SUM(STAY_HRS_CON),'0')*60+ coalesce(sum(stay_min),'0')+  "+
	" coalesce(SUM(STEAMING_CONT_HOUR),'0')*60+coalesce(sum(STEAMING_CONT_MIN),'0')) AS  proforma_voy_days,   "+
	" coalesce(NOOFDAYS,'0') AS OFFDAYS, coalesce(WEEKS,'0') ||' Weeks '||coalesce(DAYS,'0') ||' Days '|| coalesce(HOURS,'0') ||' Hours '|| coalesce(MINUTES,'0') ||' Minutes ' as offhiretime,  "+
	" v.voyage_id FROM voyage v left outer join  VOYAGE_PORT VP on v.voyage_id=vp.voyage_id  left outer join   "+
	"  VIEW_VOY_OFF_DAYS U on  V.VOYAGE_ID = U.VOYAGE_ID left join OFF_HIRE_TIME o  on V.VOYAGE_ID=o.voyage_id  WHERE v.VOYAGE_ID = ?  "+
	" group by NOOFDAYS,v.voyage_id,WEEKS,DAYS,HOURS,MINUTES order by v.voyage_id ) t ";*/
	
	public final static String getoffhireDaysForCellComments =" select row_number() over (ORDER BY voyage_id) as srno, voyage_id,to_char(off_hire_from,'dd/MM/yyyy HH:mi') off_hire_from, to_char(off_hire_to,'dd/MM/yyyy HH:mi') off_hire_to,total_off_hire,port_id  from off_hire where VOYAGE_ID = ? order by port_seq asc ";
			
			/*" SELECT round((coalesce(SUM(STAY_HRS),'0')*60+coalesce(SUM(STEAMING_HOUR),'0')*60+ coalesce(sum(STEAMING_MIN),'0')+coalesce(SUM(STAY_HRS_CON),'0')*60+ coalesce(SUM(STEAMING_CONT_HOUR),'0')*60+coalesce(sum(stay_min),'0')+coalesce(sum(STEAMING_CONT_MIN),'0'))/60,2) AS  proforma_voy_days, "
			+ " coalesce(NOOFDAYS,'0') AS OFFDAYS, coalesce(WEEKS,'0') ||' Weeks '||coalesce(DAYS,'0') ||' Days '|| coalesce(HOURS,'0') ||' Hours '|| coalesce(MINUTES,'0') ||' Minutes ' as offhiretime, "
			+ " v.voyage_id FROM voyage v left outer join  VOYAGE_PORT VP on v.voyage_id=vp.voyage_id  left outer join  "
			+ " VIEW_VOY_OFF_DAYS U on  V.VOYAGE_ID = U.VOYAGE_ID left join OFF_HIRE_TIME o  on V.VOYAGE_ID=o.voyage_id " + " WHERE v.VOYAGE_ID = ? "
			+ "group by NOOFDAYS,v.voyage_id,WEEKS,DAYS,HOURS,MINUTES order by v.voyage_id ";*/

	public final static String getCharterAmt = /*" select U.voyage_id voyage_id,ACTUAL_CHARTER_AMT,charter_hire_amount as full_charter_hire_amount,PROFORMA_CHARTER_COST,coalesce(Y.NOOFDAYS,'0') AS OFFDAYS ,jv_charter_hire_amount,"
			+ "  round(coalesce(coalesce(ACTUAL_CHARTER_AMT,'0')*no_of_off_days_diff::numeric,'0'),2) as off_hire_charter_amount,"
			+ " coalesce(off_hire_total_fo_rate,'0') as off_hire_total_fo_rate,coalesce(off_hire_total_do_rate,'0') as off_hire_total_do_rate"
			+ "	  from VIEW_CHARTER_HIRE_MASTER_NEW u left outer join  VIEW_VOY_OFF_DAYS Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=? ";
			*/
			
			" with a as ( "+
" select U.voyage_id voyage_id,ACTUAL_CHARTER_AMT,charter_hire_amount as full_charter_hire_amount,PROFORMA_CHARTER_COST,coalesce(Y.NOOFDAYS,'0') AS OFFDAYS ,jv_charter_hire_amount,add_commision "+
 " from VIEW_CHARTER_HIRE_MASTER_NEW u left outer join  VIEW_VOY_OFF_DAYS Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=?  limit 1  "+
" ),b as ( "+
" select U.voyage_id voyage_id,  round(coalesce((select sum(fullcharter_hire_amt) from calc_off_hire(U.VOYAGE_ID)),'0'),2) as off_hire_charter_amount, "+ 
" sum(coalesce(off_hire_total_fo_rate,'0')) as off_hire_total_fo_rate,sum(coalesce(off_hire_total_do_rate,'0')) as off_hire_total_do_rate  "+
		   " from VIEW_CHARTER_HIRE_MASTER_NEW u left outer join  VIEW_VOY_OFF_DAYS Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=? group by U.voyage_id "+
" ) "+
" select a.voyage_id as voyage_id,ACTUAL_CHARTER_AMT,full_charter_hire_amount,PROFORMA_CHARTER_COST,OFFDAYS,jv_charter_hire_amount,off_hire_charter_amount,  "+
" off_hire_total_fo_rate,off_hire_total_do_rate,add_commision from a,b where a.voyage_id=b.voyage_id ";

	public final static String getCharterAmtForCellComments ="  SELECT row_number() over (ORDER BY voyage_id) as srno, voyage_id, to_char(voy_from_dt,'dd/MM/yyyy HH24:mi') fromDate, to_char(voy_to_dt,'dd/MM/yyyy HH24:mi') to_date, charter_hire_amount , fullcharter_hire_amt, days FROM vw_chrtrhire_cost_split  where voyage_id= ? ";

	public final static String getCharterdiffDate = //" select coalesce(COMMENCE_DATE- COMPLETION_DATE,'0')  as noOfDaysdiff from( select (select COMPLETION_DATE  from VIEW_VOY_COMMENCE_COMPLE_DT where voyage_id =(select PRE_VOYAGE  from voyage where voyage_id= ?)) as COMPLETION_DATE,(select COMMENCE_DATE   from VIEW_VOY_COMMENCE_COMPLE_DT where voyage_id = ? ) COMMENCE_DATE  ) t ";

			 " select coalesce(date_part('epoch'::text, COMMENCE_DATE - COMPLETION_DATE) / 86400::double precision,'0') AS noOfDaysdiff from( select (select COMPLETION_DATE  from VIEW_VOY_COMMENCE_COMPLE_DT where voyage_id =(select PRE_VOYAGE  from voyage where voyage_id= ?)) as COMPLETION_DATE,(select COMMENCE_DATE   from VIEW_VOY_COMMENCE_COMPLE_DT where voyage_id = ? ) COMMENCE_DATE  ) t ";
	
	public final static String CheckVslOPtrForOnhire	= 
			" select count(*) as cnt from ( "
					 + "select ( "
					 + "	select case when vessel_optr in ('XCL','XPF') then 'XCL' when vessel_optr in ('OEL','TWF') then 'OEL' else coalesce(vessel_optr,'-') end as vessel_optr from "
					 + "	voyage where voyage_id  in 	(select  pre_voyage from voyage  where voyage_id= ? )) as pre_voy_vsl_optr, "
					 + "(select case when vessel_optr in ('XCL','XPF') then 'XCL' when vessel_optr in ('OEL','TWF') then 'OEL' else coalesce(vessel_optr,'-') end as vessel_optr from voyage "
					 + "where voyage_id = ? ) as  voy_vsl_optr "
					 + "	 	) t where pre_voy_vsl_optr=voy_vsl_optr";
			
			/*" select count(*) as cnt from ( "+
		"	select (select coalesce(vessel_optr,'-') as vessel_optr from voyage where voyage_id  in (select  pre_voyage from voyage  where voyage_id= ?)) as pre_voy_vsl_optr, "+ 
		"	(select coalesce(vessel_optr,'-') as vessel_optr from voyage where voyage_id = ? ) as  voy_vsl_optr  "+
		"	) t where pre_voy_vsl_optr=voy_vsl_optr ";*/
	
	public final static String CheckvoyageInOnhire	=  " select count(*) as cnt from on_hire where voyage_id =? ";
	
	
	public final static String getCharterCompComm = "  select (select to_char(COMPLETION_DATE,'dd/mm/yyyy')  from VIEW_VOY_COMMENCE_COMPLE_DT where voyage_id = (select PRE_VOYAGE  from voyage where voyage_id=?)) COMPLETION_DATE , (select to_char(COMMENCE_DATE,'dd/mm/yyyy')    from VIEW_VOY_COMMENCE_COMPLE_DT where voyage_id = ? ) COMMENCE_DATE   ";

	public final static String getonHireFOvalue = 
			" select VOYAGE_ID,ONHIRE_FO_QTY,FROM_FO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where voyage_id= ? ";
			
			//" select * from (SELECT  split_part(VOYAGE_ID, '-', 1) vessel,VOYAGE_ID,ONHIRE_FO_QTY,FROM_FO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where trunc(ON_HIRE_FROM) between to_date(?,'dd/mm/yyyy') and to_date(?,'dd/mm/yyyy')  and   split_part(VOYAGE_ID, '-', 1) =? order by CREATED_DT desc) t limit 1 ";

	public final static String getonHireGOvalue = "  select VOYAGE_ID,ONHIRE_DO_QTY,FROM_DO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where voyage_id= ? ";
			
			//" select * from (SELECT  split_part(VOYAGE_ID, '-', 1)  vessel,VOYAGE_ID,ONHIRE_DO_QTY,FROM_DO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where trunc(ON_HIRE_FROM) between to_date(?,'dd/mm/yyyy') and to_date(?,'dd/mm/yyyy')  and   split_part(VOYAGE_ID, '-', 1)  =? order by CREATED_DT desc) t  limit 1 ";

	public final static String getonHireFOvalueLatest = " select * from (SELECT  split_part(VOYAGE_ID, '-', 1) vessel,VOYAGE_ID,ONHIRE_FO_QTY,FROM_FO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire left join voyage using(voyage_id) where     split_part(VOYAGE_ID, '-', 1) =?  and  sector_id= (select sector_id from voyage where voyage_id=?)  order by CREATED_DT desc) t limit 1 ";

	public final static String getonHireGOvalueLatest = " select * from (SELECT  split_part(VOYAGE_ID, '-', 1)  vessel,VOYAGE_ID,ONHIRE_DO_QTY,FROM_DO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire  left join voyage using(voyage_id) where   split_part(VOYAGE_ID, '-', 1)  =?  and  sector_id= (select sector_id from voyage where voyage_id=?)  order by CREATED_DT desc) t limit 1 ";

	//public final static String sgetCharterOperationalValues = " SELECT HIRE_CHARGE,CHARGE_USD,LIABLTY_USD,AWRP_USD,EWRI_USD,KR_USD,LOH_USD,ARMED_GUARDS_USD,CEV_CHARGES_USD, NOOFDAYS, OFFDAYS , CHATER_HIRE_COST, MISC_COST,VOYAGE_ID FROM view_charter_operational  where VOYAGE_ID= ? ";

	public final static String sgetCharterOperationalValues = " select coalesce(AMOUNT,'0') as amt,allocation_type_code from view_insurance where VOYAGE_ID=? and TYPE=? ";

//	public final static String sgetbunkerCostStockValues = " select distinct FOCONS,DOCON,FORATE,DORATE,CLOSING_STOCK_FO,CLOSING_STOCK_GO,OPEN_FO,OPEN_GO,FOSUPLY,GOSUPLY,FO_RVBUNKER_COST, GO_RVBUNKER_COST, off_hire_fo,off_hire_Do,vesselreturned,off_hire_fo_rate,off_hire_do_rate,VOYAGE_ID from   (select  case when vesselreturned='Y' then (coalesce(VIEW_ROB_DTL1_TEST1.QUANTITY,'0')+coalesce(VIEW_ROB_DTL1.ROB_RECIEVED_QTY,'0'))-coalesce(total_fo,'0') else (coalesce(VIEW_ROB_DTL1_TEST1.QUANTITY,'0')+coalesce(VIEW_ROB_DTL1.ROB_RECIEVED_QTY,'0'))-coalesce(VIEW_BUNKERCLOSING_FO_NEW.NEXT_QTY,'0') end as FOCONS,  case when vesselreturned='Y' then (coalesce(VIEW_ROB_DTL2.ROB_RECIEVED_QTY,'0')+coalesce(VIEW_ROB_DTL2_TEST2.QUANTITY,'0'))-coalesce(total_do,'0') else   (coalesce(VIEW_ROB_DTL2.ROB_RECIEVED_QTY,'0')+coalesce(VIEW_ROB_DTL2_TEST2.QUANTITY,'0'))-coalesce(VIEW_BUNKERCLOSING_GO_NEW.NEXT_QTY,'0') end as DOCON,   coalesce(VIEW_BUNKERFO_RATE_SCH.FORATE,'0') AS FORATE,coalesce(VIEW_BUNKERGO_RATE_SCH.DORATE,'0') AS DORATE ,   case when vesselreturned='Y' then coalesce(total_fo,'0') else coalesce(VIEW_BUNKERCLOSING_FO_NEW.NEXT_QTY,'0') end as CLOSING_STOCK_FO, case when vesselreturned='Y' then coalesce(total_do,'0') else coalesce(VIEW_BUNKERCLOSING_GO_NEW.NEXT_QTY,'0') end as CLOSING_STOCK_GO,   coalesce(VIEW_ROB_DTL1_TEST1.QUANTITY,'0') as OPEN_FO, coalesce(VIEW_ROB_DTL2_TEST2.QUANTITY,'0') as OPEN_GO, coalesce(VIEW_ROB_DTL1.ROB_RECIEVED_QTY,'0') as FOSUPLY,    coalesce(VIEW_ROB_DTL2.ROB_RECIEVED_QTY,'0') as GOSUPLY,coalesce(FO_RVBUNKER_COST,'0') as FO_RVBUNKER_COST,coalesce(GO_RVBUNKER_COST,'0') as GO_RVBUNKER_COST ,coalesce(TOTAL_FO,'0') as off_hire_fo,coalesce(TOTAL_DO,'0') as off_hire_Do,coalesce(vesselreturned,'-') as vesselreturned, coalesce(off_hire_fo_rate,'0') as off_hire_fo_rate,coalesce(off_hire_do_rate,'0') as off_hire_do_rate, V.VOYAGE_ID     from (((((((((VIEW_VOY_COST_NEW  v left outer join VIEW_ROB_DTL1_TEST1 on V.VOYAGE_ID=VIEW_ROB_DTL1_TEST1.VOYAGE_ID)    left outer join VIEW_ROB_DTL1 on V.VOYAGE_ID= VIEW_ROB_DTL1.VOYAGE_NO)    left outer join VIEW_BUNKERCLOSING_FO_NEW ON V.VOYAGE_ID=VIEW_BUNKERCLOSING_FO_NEW.PRE_VOYAGE)    left outer join VIEW_ROB_DTL2 ON V.VOYAGE_ID=VIEW_ROB_DTL2.VOYAGE_NO)     left outer join VIEW_ROB_DTL2_TEST2 ON V.VOYAGE_ID=VIEW_ROB_DTL2_TEST2.VOYAGE_ID)       left outer join VIEW_BUNKERCLOSING_GO_NEW  ON V.VOYAGE_ID=VIEW_BUNKERCLOSING_GO_NEW.PRE_VOYAGE )     left outer join  VIEW_BUNKERFO_RATE_SCH ON V.VOYAGE_ID= VIEW_BUNKERFO_RATE_SCH.VOYAGE_ID)     left outer join VIEW_BUNKERGO_RATE_SCH ON V.VOYAGE_ID=VIEW_BUNKERGO_RATE_SCH.VOYAGE_ID)    left outer join VIEW_VOY_OFF_DAYS ON V.VOYAGE_ID=VIEW_VOY_OFF_DAYS.VOYAGE_ID)   WHERE V.VOYAGE_ID = ? ) t ";

	public final static String sgetbunkerCostStockValues = " select distinct FOCONS,DOCON,FORATE,DORATE,CLOSING_STOCK_FO,CLOSING_STOCK_GO,OPEN_FO,OPEN_GO,FOSUPLY,GOSUPLY,FO_RVBUNKER_COST, GO_RVBUNKER_COST, " 
 + " off_hire_fo,off_hire_Do,vesselreturned,off_hire_fo_rate,off_hire_do_rate,VOYAGE_ID from   ( "
 + " select  case when vesselreturned='Y' then  "
 + " (case when on_hire.voyage_id=V.VOYAGE_ID then onhire_fo_qty else coalesce(VIEW_ROB_DTL1_TEST1.QUANTITY,'0') end) + "
 + " coalesce(VIEW_ROB_DTL1.ROB_RECIEVED_QTY,'0')-coalesce(total_fo,'0') "
 + " else  "
 + " ((case when on_hire.voyage_id=V.VOYAGE_ID then onhire_fo_qty else coalesce(VIEW_ROB_DTL1_TEST1.QUANTITY,'0') end) +coalesce(VIEW_ROB_DTL1.ROB_RECIEVED_QTY,'0'))-coalesce(VIEW_BUNKERCLOSING_FO_NEW.NEXT_QTY,'0') " 
 + " end as FOCONS,   "
 + " case when vesselreturned='Y' then " 
 + " (coalesce(VIEW_ROB_DTL2.ROB_RECIEVED_QTY,'0')+(case when on_hire.voyage_id=V.VOYAGE_ID then onhire_do_qty else coalesce(VIEW_ROB_DTL2_TEST2.QUANTITY,'0') end))-coalesce(total_do,'0') "
 + " else    "
 + " (coalesce(VIEW_ROB_DTL2.ROB_RECIEVED_QTY,'0')+(case when on_hire.voyage_id=V.VOYAGE_ID then onhire_do_qty else coalesce(VIEW_ROB_DTL2_TEST2.QUANTITY,'0') end))-coalesce(VIEW_BUNKERCLOSING_GO_NEW.NEXT_QTY,'0') end as DOCON, "   
 + " coalesce(VIEW_BUNKERFO_RATE_SCH.FORATE,'0') AS FORATE,coalesce(VIEW_BUNKERGO_RATE_SCH.DORATE,'0') AS DORATE ,   case when vesselreturned='Y' then  "
 + " coalesce(total_fo,'0') else coalesce(VIEW_BUNKERCLOSING_FO_NEW.NEXT_QTY,'0') end as CLOSING_STOCK_FO, case when vesselreturned='Y' then  "
 + " coalesce(total_do,'0') else coalesce(VIEW_BUNKERCLOSING_GO_NEW.NEXT_QTY,'0') end as CLOSING_STOCK_GO,  "
 + " case when on_hire.voyage_id=V.VOYAGE_ID then onhire_fo_qty else  coalesce(VIEW_ROB_DTL1_TEST1.QUANTITY,'0') end as  OPEN_FO, " 
 + " case when on_hire.voyage_id=V.VOYAGE_ID then onhire_do_qty else coalesce(VIEW_ROB_DTL2_TEST2.QUANTITY,'0') end as OPEN_GO,  "
 + " coalesce(VIEW_ROB_DTL1.ROB_RECIEVED_QTY,'0') as FOSUPLY,     "
 + " coalesce(VIEW_ROB_DTL2.ROB_RECIEVED_QTY,'0') as GOSUPLY,coalesce(FO_RVBUNKER_COST,'0') as FO_RVBUNKER_COST,coalesce(GO_RVBUNKER_COST,'0') as " 
 + " GO_RVBUNKER_COST ,coalesce(TOTAL_FO,'0') as off_hire_fo,coalesce(TOTAL_DO,'0') as off_hire_Do,coalesce(vesselreturned,'-') as vesselreturned,  "
 + " coalesce(off_hire_fo_rate,'0') as off_hire_fo_rate,coalesce(off_hire_do_rate,'0') as off_hire_do_rate, V.VOYAGE_ID     from ((((((((((VIEW_VOY_COST_NEW  v " 
 + " left outer join VIEW_ROB_DTL1_TEST1 on V.VOYAGE_ID=VIEW_ROB_DTL1_TEST1.VOYAGE_ID)     "
 + " left outer join VIEW_ROB_DTL1 on V.VOYAGE_ID= VIEW_ROB_DTL1.VOYAGE_NO)    left outer join VIEW_BUNKERCLOSING_FO_NEW ON " 
 + " V.VOYAGE_ID=VIEW_BUNKERCLOSING_FO_NEW.PRE_VOYAGE)    left outer join VIEW_ROB_DTL2 ON V.VOYAGE_ID=VIEW_ROB_DTL2.VOYAGE_NO) "     
 + " left outer join VIEW_ROB_DTL2_TEST2 ON V.VOYAGE_ID=VIEW_ROB_DTL2_TEST2.VOYAGE_ID)       left outer join VIEW_BUNKERCLOSING_GO_NEW "  
 + " ON V.VOYAGE_ID=VIEW_BUNKERCLOSING_GO_NEW.PRE_VOYAGE )     left outer join  VIEW_BUNKERFO_RATE_SCH ON V.VOYAGE_ID= VIEW_BUNKERFO_RATE_SCH.VOYAGE_ID) "     
 + " left outer join VIEW_BUNKERGO_RATE_SCH ON V.VOYAGE_ID=VIEW_BUNKERGO_RATE_SCH.VOYAGE_ID)    "
 + " left outer join VIEW_VOY_OFF_DAYS ON  "
 + " V.VOYAGE_ID=VIEW_VOY_OFF_DAYS.VOYAGE_ID and vesselreturned='Y') left outer join on_hire on V.VOYAGE_ID=on_hire.voyage_id)  WHERE V.VOYAGE_ID = ? ) t ";

	public final static String sgetPortPerformanceNCostOFH = 
			
			 " select * from "
					 + "(select  vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR , "
					 + "coalesce(to_char(vah.BERTHED,'dd/mm/yyyy hh24:mi:ss'),'')  as BERTHED , "
					 + "coalesce(to_char(VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss'),'')  as VESSEL_SAILED, "
					 + "coalesce(to_char(vdh.unberthed,'dd/mm/yyyy hh24:mi:ss'),'')  as unberthed , "
					 + "coalesce(to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi:ss'),'')  as pob , "
					 + "coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
					 + "coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(coalesce(vdh.MIS_COST,'0') + coalesce(ofh.misc_cost,'0'),0) as MIS_COST, "
					 + "coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(coalesce(vdh.MIS_COST,'0')+ coalesce(ofh.misc_cost,'0'),'0') + "
					 + "case when FROM_PORT_ID is not null then   coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) as thccost  from cal_thc_cost(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  ,'0') as total , "
					 + "coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
					 + "export_moves+discharge_moves   AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF, "
					 + "coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF ,(select status from thc_status(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text)) as thc_status, "
					 + "case when FROM_PORT_ID is not null then  coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) as thccost "
					 + "from cal_thc_cost(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  as thccost "
					 + "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
					 + "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
					 + "left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
					 + "left outer join  vw_loading_moves(?) r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
					 + "left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
					 + "left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
					 + "left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
					 + "left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer and vesselreturned='Y' "
					 + "WHERE  vp.voyage_id= ?  and vp.IS_NEXT_VOYAGE ='N' "
					 + "union all "
					 + "select * from ( "
					 + "select  vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR , "
							 + "coalesce(to_char(vah.BERTHED,'dd/mm/yyyy hh24:mi:ss'),'')  as BERTHED , "
							 + "coalesce(to_char(VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss'),'')  as VESSEL_SAILED, "
							 + "coalesce(to_char(vdh.unberthed,'dd/mm/yyyy hh24:mi:ss'),'')  as unberthed , "
							 + "coalesce(to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi:ss'),'')  as pob , "
							 + "coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
							 + "coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(coalesce(vdh.MIS_COST,'0') + coalesce(ofh.misc_cost,'0'),0) as MIS_COST, "
							 + "coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(coalesce(vdh.MIS_COST,'0')+ coalesce(ofh.misc_cost,'0'),'0') + "
							 + "case when FROM_PORT_ID is not null then   coalesce((select sum(coalesce(cost,0)) as thccost  from cal_thc_cost(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  ,'0') as total , "
							 + "coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
							 + "export_moves+discharge_moves   AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF, "
							 + "coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF ,(select status from thc_status(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text)) as thc_status, "
							 + "case when FROM_PORT_ID is not null then  coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) as thccost "
							 + "from cal_thc_cost(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  as thccost "
							 + "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
							 + "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
							 + "left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
							 + "left outer join  vw_loading_moves(?) r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
							 + "left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
							 + "left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
							 + "left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
							 + "left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer and vesselreturned='Y' "
							 + "WHERE  vp.voyage_id= ?  and vp.IS_NEXT_VOYAGE ='Y' order by  voyage_id, PORT_SEQUENCE asc   limit 1 "
					 + " ) t "
					 + " )t1	  order by  voyage_id, PORT_SEQUENCE asc";
			
	
	public static final String sgetPortPerformanceNCost = "select * from "
			+ "			 (select  vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR , "
			+ "			  coalesce(to_char(vah.BERTHED,'dd/mm/yyyy hh24:mi:ss'),'')  as BERTHED , "
			+ "			   coalesce(to_char(VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss'),'')  as VESSEL_SAILED, "
			+ "			  coalesce(to_char(vdh.unberthed,'dd/mm/yyyy hh24:mi:ss'),'')  as unberthed , "
			+ "			  coalesce(to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi:ss'),'')  as pob , "
			+ "			   coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "			   coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(coalesce(vdh.MIS_COST,'0') + coalesce(ofh.misc_cost,'0'),0) as MIS_COST, "
			+ "			 coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(coalesce(vdh.MIS_COST,'0')+ coalesce(ofh.misc_cost,'0'),'0') + "
			+ "			  case when FROM_PORT_ID is not null then   coalesce((select sum(coalesce(cost,0)) as thccost  from cal_thc_cost(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  ,'0') as total , "
			+ "			 coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "			   export_moves+discharge_moves   AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF, "
			+ "			   coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF ,(select status from thc_status(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text)) as thc_status, "
			+ "			   case when FROM_PORT_ID is not null then  coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) as thccost "
			+ "			   from cal_thc_cost(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  as thccost "
			+ "			   from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "			   left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "			   left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "			  left outer join  vw_loading_moves(?) r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "			 left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "			  left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "			left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer "
			+ "			  WHERE  vp.voyage_id= ?  and vp.IS_NEXT_VOYAGE ='N' "
			+ "			 union all "
			+ "			 select * from ( "
			+ "			 select  vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR , "
			+ "			  coalesce(to_char(vah.BERTHED,'dd/mm/yyyy hh24:mi:ss'),'')  as BERTHED , "
			+ "			   coalesce(to_char(VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss'),'')  as VESSEL_SAILED, "
			+ "			  coalesce(to_char(vdh.unberthed,'dd/mm/yyyy hh24:mi:ss'),'')  as unberthed , "
			+ "			  coalesce(to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi:ss'),'')  as pob , "
			+ "			   coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "			   0 as AGENCY_CHARGES , coalesce(ofh.misc_cost,0) as MIS_COST,coalesce(ofh.misc_cost,0) as total   ,0 as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "			   coalesce(export_moves+discharge_moves,'0')  AS   LOADING_MOVES ,0 as AGENCY_TARIFF,  0 as PORT_TARIFF ,'-'::character varying as thc_status,0 as thccost "
			+ "			   from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "		     left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "			   left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "			   left outer join loading_moves r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "			   left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer "
			+ "		   WHERE  vp.voyage_id=? and vp.IS_NEXT_VOYAGE ='Y' order by  voyage_id, PORT_SEQUENCE asc   limit 1) t1 ) t "
			+ "			  order by  voyage_id, PORT_SEQUENCE asc";
			
	/*
			" select * from  "
					+" (select  vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR , "
					+"  coalesce(to_char(vah.BERTHED,'dd/mm/yyyy hh24:mi:ss'),'')  as BERTHED , "
					+"   coalesce(to_char(VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss'),'')  as VESSEL_SAILED,   "
					+"  coalesce(to_char(vdh.unberthed,'dd/mm/yyyy hh24:mi:ss'),'')  as unberthed , "
					+"  coalesce(to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi:ss'),'')  as pob , "
					+"   coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
					+"   coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(vdh.MIS_COST,'0') as MIS_COST, "
					+" coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(vdh.MIS_COST,'0')+  "
					+"  case when FROM_PORT_ID in('IQSP', 'IQSS', 'ICT', 'IQSG', 'IQSK' ,'UQR') then   coalesce((select sum(coalesce(cost,0)) as thccost  from cal_thc_cost(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  ,'0') as total , "
					+" coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  ,  "
					+"   export_moves+discharge_moves   AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF,  "
					+"   coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF , "
					+"   case when FROM_PORT_ID in('IQSP', 'IQSS', 'ICT', 'IQSG', 'IQSK' ,'UQR') then  coalesce((select sum(coalesce(cost,0)) as thccost "
					+"   from cal_thc_cost(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  as thccost "
					+"   from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer  "
					+"   left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer  "
					+"   left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer  "
					+"  left outer join  vw_loading_moves(?) r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer   "
					+" left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer  "
					+" left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer  "
					+"  left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq   "
					+"  WHERE  vp.voyage_id= ?   and vp.IS_NEXT_VOYAGE ='N' "
					+" union all "
					+" select * from ( "
					+" select  vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR ,  "
					+"  coalesce(to_char(vah.BERTHED,'dd/mm/yyyy hh24:mi:ss'),'')  as BERTHED , "
					+"   coalesce(to_char(VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss'),'')  as VESSEL_SAILED,   "
					+"  coalesce(to_char(vdh.unberthed,'dd/mm/yyyy hh24:mi:ss'),'')  as unberthed , "
					+"  coalesce(to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi:ss'),'')  as pob , "
					+"   coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
					+"   0 as AGENCY_CHARGES , 0 as MIS_COST,0 as total   ,0 as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  ,  "
					+"   coalesce(export_moves+discharge_moves,'0')  AS   LOADING_MOVES ,0 as AGENCY_TARIFF,  0 as PORT_TARIFF ,0 as thccost "
					 +"  from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer  "
				  +"   left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer  "
					+"   left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer  "
					+"   left outer join loading_moves r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer   "
				  +" WHERE  vp.voyage_id=?   and vp.IS_NEXT_VOYAGE ='Y' order by  voyage_id, PORT_SEQUENCE asc   limit 1) t1 ) t "
					+"  order by  voyage_id, PORT_SEQUENCE asc   ";
			 */
	
	public final static String sgetPreviousVoyage = " select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE  where VOYAGE_ID= ? ";
	public final static String sgetVesseSailedDt = " select coalesce(to_char(bosp_dt,'dd/mm/yyyy hh24:mi:ss'),'-') as VESSEL_SAILED from vessel_departure_hdr where voyage_no in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and port_id= ?   group by  cosp order by min(PORT_SEQUENCE :: numeric )  limit 1 ";

	public final static String sgetVesseArrivedDt = " select to_char(VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss') as VESSEL_ARRIVED_HARBOUR from vessel_arrival_hdr v,voyage_port vp where vp.voyage_id=v.voyage_id and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE  :: numeric and  v.voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=?     group by  VESSEL_ARRIVED_HARBOUR order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

	public final static String sgetVesseBerthedDt = " select to_char(BERTHED,'dd/mm/yyyy hh24:mi:ss') as BERTHED from vessel_arrival_hdr v,voyage_port vp where vp.voyage_id=v.voyage_id and v.PORT_SEQUENCE :: integer =vp.PORT_SEQUENCE :: integer  and  v.voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id= ?    group by  BERTHED order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

	public final static String sgetPobDt = " select to_char(pilot_on_board,'dd/mm/yyyy hh24:mi:ss') as pob from vessel_arrival_hdr v,voyage_port vp where vp.voyage_id=v.voyage_id and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE  :: numeric and  v.voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=?     group by  pilot_on_board order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

	public final static String sgetVesseUnBerthedDt = " select to_char(vessel_sailed,'dd/mm/yyyy hh24:mi:ss') as unberthed from vessel_departure_hdr v,voyage_port vp where vp.voyage_id=v.voyage_no and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE  :: numeric and  v.voyage_no in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=?     group by  vessel_sailed order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

	public final static String sgetTeusMtyLadenVal = " SELECT coalesce(NULLIF(PROFORMA_PORT_COST,'')::numeric,'0') as PROFORMA_PORT_COST,coalesce(TOTAL_AGENCY_COST,'0') as TOTAL_AGENCY_COST,coalesce(MISC_COST,'0') as MISC_COST,coalesce(coalesce(NULLIF(PROFORMA_PORT_COST,'')::numeric,'0'):: numeric +coalesce(TOTAL_AGENCY_COST,'0'):: numeric +coalesce(MISC_COST,'0'):: numeric ,'0')  as PROFORMA_TOATAL_COST,coalesce(sum(sum),'0') as  TEUS,coalesce(sum(mty:: numeric ),'0') as MTY,coalesce(sum(dry:: numeric ),'0') as LADEN  from voyage v left outer join VIEW_VESSEL_UTIL_RPT vv on v.voyage_id=vv.voyage_id  where v.voyage_id = ? group by PROFORMA_PORT_COST,TOTAL_AGENCY_COST,MISC_COST ";

	public final static String sgetVesselUtilizationValues = " select get_company as SLOT_CODE,POL,POD,sum(sum) as  TEUS,sum(loading_moves) as loading_moves,  SLOT_LOSS  from VIEW_VESSEL_UTIL_RPT where voyage_id= ? group by SLOT_CODE,POL,POD,PORT_SEQUENCE,SLOT_LOSS  order by PORT_SEQUENCE  ";

	public final static String sgetremarks = "  select PORT_SEQUENCE,PORT_ID,coalesce(REMARKS,'-') as REMARKS from VESSEL_DEPARTURE_HDR where VOYAGE_NO = ? order by PORT_SEQUENCE asc  ";

	public final static String sgetPortCostingVal =" select vm.vessel_name as vessel,v.TO_PORT as PORT,to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi:ss') as vessel_arrived_harbour, "+
			"	to_char(v.berthed,'dd/mm/yyyy hh24:mi:ss')as berthed, to_char(d.VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss') as DEPARTURE_DT,  "+
			"	change(d.hatch_cover_moves) as hatch_cover_moves,change(coalesce(d.GEAR_BOX,'0')) as GEAR_BOX,v.no_of_tugs as no_of_tugs,d.Tugs_For_Sailing as Tugs_For_Sailing,(select coalesce(sum(TOTAL_WEIGHT),'0') from loading_summary where voyage_id= v.VOYAGE_ID and pol = v.TO_PORT  and PORT_SEQUENCE = v.PORT_SEQUENCE and APPROVED_DT is not null) "+ 
			"	as LOAD_TONS, (select coalesce(sum(TOTAL_WEIGHT),'0') from loading_summary where voyage_id= v.VOYAGE_ID and pod = v.TO_PORT  and APPROVED_DT is not null) as DISCHARGE_TONS, coalesce(PORT_TARIFF_HDR.AMT_USD,'0') as AMT_USD,coalesce(PORT_TARIFF_HDR.EXG_RATE,'0') as EXG_RATE,  "+
			"	 '0' as LIGHT_DUES,'0' as LIGHT_DUES_CARGO,'-' as OHTER_INFO,CONCAT((case when (v.COMMENTS = ' ' or v.COMMENTS is null) then '-' else "+
			"	  concat('Arrival Remarks: ', v.COMMENTS) end), (case when (d.REMARKS  = ' ' or d.REMARKS  is null) then '-' else  "+
			"	  concat(' Departure Remarks: ', d.REMARKS) end)) as REMARKS,coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) thccost from cal_thc_cost(PORT_TARIFF_HDR.VOYAGE_ID,v.TO_PORT,v.PORT_SEQUENCE) group by port_sequence,port,voyage_id ),0) thccost from  vessel_departure_hdr d, vessel_master vm, Vessel_Arrival_Hdr v "
			+ " left outer join  pORT_TARIFF_HDR on PORT_TARIFF_HDR.VOYAGE_ID = v.VOYAGE_ID and  PORT_TARIFF_HDR.PORT_SEQUENCE = v.PORT_SEQUENCE "	
			+ "where "+ 
			"	   v.VESSEL=vm.VESSEL_CODE  and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID= ? order by "+
			"	     v.PORT_SEQUENCE :: integer ";
	
	public final static String sgetPortCostingValPSA =" select vm.vessel_name as vessel,v.TO_PORT as PORT,to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi:ss') as vessel_arrived_harbour, "+
			"	to_char(v.berthed,'dd/mm/yyyy hh24:mi:ss')as berthed, to_char(d.VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss') as DEPARTURE_DT,  "+
			"	change(d.hatch_cover_moves) as hatch_cover_moves,change(coalesce(d.GEAR_BOX,'0')) as GEAR_BOX,v.no_of_tugs as no_of_tugs,d.Tugs_For_Sailing as Tugs_For_Sailing,(select coalesce(sum(TOTAL_WEIGHT),'0') from loading_summary where voyage_id= v.VOYAGE_ID and pol = v.TO_PORT  and PORT_SEQUENCE = v.PORT_SEQUENCE and APPROVED_DT is not null) "+ 
			"	as LOAD_TONS, (select coalesce(sum(TOTAL_WEIGHT),'0') from loading_summary where voyage_id= v.VOYAGE_ID and pod = v.TO_PORT  and APPROVED_DT is not null) as DISCHARGE_TONS, coalesce(PORT_TARIFF_HDR.AMT_USD,'0') as AMT_USD,coalesce(PORT_TARIFF_HDR.EXG_RATE,'0') as EXG_RATE,  "+
			"	 '0' as LIGHT_DUES,'0' as LIGHT_DUES_CARGO,'-' as OHTER_INFO,CONCAT((case when (v.COMMENTS = ' ' or v.COMMENTS is null) then '-' else "+
			"	  concat('Arrival Remarks: ', v.COMMENTS) end), (case when (d.REMARKS  = ' ' or d.REMARKS  is null) then '-' else  "+
			"	  concat(' Departure Remarks: ', d.REMARKS) end)) as REMARKS,coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) thccost from cal_thc_cost_psa(PORT_TARIFF_HDR.VOYAGE_ID,v.TO_PORT,v.PORT_SEQUENCE) group by port_sequence,port,voyage_id ),0) thccost from  vessel_departure_hdr d, vessel_master vm, Vessel_Arrival_Hdr v "
			+ " left outer join  pORT_TARIFF_HDR on PORT_TARIFF_HDR.VOYAGE_ID = v.VOYAGE_ID and  PORT_TARIFF_HDR.PORT_SEQUENCE = v.PORT_SEQUENCE "	
			+ "where "+ 
			"	   v.VESSEL=vm.VESSEL_CODE  and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID= ? order by "+
			"	     v.PORT_SEQUENCE :: integer ";
			
			/*" select vm.vessel_name as vessel,v.TO_PORT as PORT,to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi') as vessel_arrived_harbour, "+
		"	to_char(v.berthed,'dd/mm/yyyy hh24:mi')as berthed, to_char(d.VESSEL_SAILED,'dd/mm/yyyy hh24:mi') as DEPARTURE_DT,  "+
		"	change(d.hatch_cover_moves) as hatch_cover_moves,change(coalesce(d.GEAR_BOX,'0')) as GEAR_BOX,v.no_of_tugs as no_of_tugs,d.Tugs_For_Sailing as Tugs_For_Sailing,(select coalesce(sum(TOTAL_WEIGHT),'0') from loading_summary where voyage_id= v.VOYAGE_ID and pol = v.TO_PORT  and PORT_SEQUENCE = v.PORT_SEQUENCE and APPROVED_DT is not null) "+ 
		"	as LOAD_TONS, (select coalesce(sum(TOTAL_WEIGHT),'0') from loading_summary where voyage_id= v.VOYAGE_ID and pod = v.TO_PORT  and APPROVED_DT is not null) as DISCHARGE_TONS, coalesce(PORT_TARIFF_HDR.AMT_USD,'0') as AMT_USD,coalesce(PORT_TARIFF_HDR.EXG_RATE,'0') as EXG_RATE,  "+
		"	 '0' as LIGHT_DUES,'0' as LIGHT_DUES_CARGO,'-' as OHTER_INFO,CONCAT((case when (v.COMMENTS = ' ' or v.COMMENTS is null) then '-' else "+
		"	  concat('Arrival Remarks: ', v.COMMENTS) end), (case when (d.REMARKS  = ' ' or d.REMARKS  is null) then '-' else  "+
		"	  concat(' Departure Remarks: ', d.REMARKS) end)) as REMARKS,coalesce(thccost,0) thccost from  vessel_departure_hdr d, vessel_master vm, Vessel_Arrival_Hdr v "
		+ " left outer join  pORT_TARIFF_HDR on PORT_TARIFF_HDR.VOYAGE_ID = v.VOYAGE_ID and  PORT_TARIFF_HDR.PORT_SEQUENCE = v.PORT_SEQUENCE "
		+ "left outer join (select port, voyage_id,sum(coalesce(cost,0)) thccost,port_sequence from cal_thc_cost group by port_sequence,port,voyage_id ) as costth on costth.VOYAGE_ID= PORT_TARIFF_HDR.VOYAGE_ID   and  PORT_TARIFF_HDR.PORT_SEQUENCE = costth.PORT_SEQUENCE "
		+ "where "+ 
		"	   v.VESSEL=vm.VESSEL_CODE  and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID= ? order by "+
		"	     v.PORT_SEQUENCE :: integer ";*/

	public final static String sgetPreviousPreFoValues = "  select  SL_NO,BUNKER_TYPE:: text ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total from ( select 'FO_PRE_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R  inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID  AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where  fO_QTY<>0 and fo_rate <> 0  and VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ? ))) t  order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc  ";

	public final static String sgetPreviousPreGoValues = " select  SL_NO,BUNKER_TYPE :: text||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,SUPPLIED_DT,DO_QTY,DO_RATE,total from ( select 'GO_PRE_PRE_VOY' as SL_NO,'GO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,DO_QTY,DO_RATE,DO_QTY*DO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R  inner  JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID  AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where DO_QTY<>0  and DO_rate <> 0 and VOYAGE_ID in   (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ? ))) t  order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc  ";

	public final static String sgetFoPreVoysum = " select  coalesce(sum(FO_QTY),'0') as FO_QTY  FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND  R.VOYAGE_ID=Q.VOYAGE_ID AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID =   ?  )  and fo_qty<>0  and fo_rate<>0 ";

	public final static String sgetGoPreVoySum = " select  coalesce(sum(DO_QTY),'0') as DO_QTY FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ? ) and DO_QTY<>0  and do_rate<>0 ";

	public final static String sgetPreviousVoyFoValues = " select  SL_NO,BUNKER_TYPE :: text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total from ( select 'FO_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID  and fO_QTY<>0  and fo_rate <> 0 AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID=? )  order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc) t ";

/*	public final static String sgetPreviousVoyFoValues = " select  SL_NO,BUNKER_TYPE :: text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total from ( "
   + "  select * from ( "
   + "  select 'FO_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID  and fO_QTY<>0  and fo_rate <> 0 AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID=?  )  "
   + "  union all "
   + "   select 'FO_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE, VOYAGE_ID,to_char(on_hire_from,'dd/mm/yyyy') SUPPLIED_DT,onhire_fo_qty FO_QTY,from_fo FO_RATE,onhire_fo_qty*from_fo as total from on_hire where voyage_id    in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID=?  )   "
   + "    ) t  order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc   " + "    ) t1";*/

	public final static String sgetPreviousVoyGoValues = "  select  SL_NO,BUNKER_TYPE :: text ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE  ,voyage_id,SUPPLIED_DT,DO_QTY,DO_RATE,total from ( select 'GO_PRE_VOY' as SL_NO,'GO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,DO_QTY,DO_RATE,DO_QTY*DO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID and DO_QTY<>0  and DO_rate <> 0   AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ? ) order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc ) t ";

	public final static String sGetOnHireFoValues = " select * from (SELECT  split_part(VOYAGE_ID, '-', 1) vessel,VOYAGE_ID,ONHIRE_FO_QTY,FROM_FO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where split_part(VOYAGE_ID, '-', 1) =? order by CREATED_DT desc ) t  limit 1 ";

	public final static String sGetOnHireGoValues = " select * from (SELECT  split_part(VOYAGE_ID, '-', 1) vessel,VOYAGE_ID,ONHIRE_DO_QTY, FROM_DO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where split_part(VOYAGE_ID, '-', 1) =? order by CREATED_DT desc ) t  limit 1 ";

	public final static String sGetOnHireFoValuesWithRowNum= " select  SL_NO,BUNKER_TYPE :: text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,FO_QTY,FO_RATE,total from  "+
		     " ( SELECT  split_part(VOYAGE_ID, '-', 1) vessel,'FO_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE,VOYAGE_ID,ONHIRE_FO_QTY as FO_QTY,FROM_FO as FO_RATE,ONHIRE_FO_QTY*FROM_FO  as total "+
		     " FROM  on_hire where split_part(VOYAGE_ID, '-', 1) = ? order by CREATED_DT desc limit 1) t   ";
					
	public final static String scalculateFoOPeningStock = "  select  SL_NO,BUNKER_TYPE:: text||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total from ( select * from(   "+
" select 'FO_PRE_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R   inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID "+
" and FO_QTY <>'0'  AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID in  "+
" (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ? ))  "+
"    union all "+
" select 'FO_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R  "+
"inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID  "+
" and FO_QTY <>'0' AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ? ) ) t1 order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc ) t "+
"union all  "+
  " select 'FO_VOY' as SL_NO,'FO'||'-'|| 1   as BUNKER_TYPE,'' as VOYAGE_ID,'' as SUPPLIED_DT,0 as FO_QTY,0 as FO_RATE,0  as total   ";

	public final static String scalculateGoOPeningStock = " select  SL_NO,BUNKER_TYPE  ::text  ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text  as BUNKER_TYPE,voyage_id,SUPPLIED_DT,DO_QTY,DO_RATE,total from ( select * from( "+  
  "select 'GO_PRE_PRE_VOY' as SL_NO,'GO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,DO_QTY,DO_RATE,DO_QTY*DO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R    inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID "+  
  " AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID in   "+
  " (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID=  ?))   "+
   " union all "+
   "select 'GO_PRE_VOY' as SL_NO,'GO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,DO_QTY,DO_RATE,DO_QTY*DO_RATE as total FROM     VIEW_BUNKER_FO_DO_RATE R  inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID "+ 
  "AND do_qty <> '0' AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID=  ? ) ) t "+
  "order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc ) t1 "+
  " union all    "+
  " select 'GO_VOY' as SL_NO,'GO'||'-'|| 1 as BUNKER_TYPE,'' as VOYAGE_ID,'' as SUPPLIED_DT,0 as DO_QTY,0 as DO_RATE,0  as total ";  
   
	public final static String sgetPreviousVoy = " select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE  where VOYAGE_ID= ?";
	public final static String sgetPrePreviousVoy = " select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE  where VOYAGE_ID in "
			+ " (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE  where VOYAGE_ID in "
			+ " (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE  where VOYAGE_ID=? )) ";
	
	
	public final static String bunkerCalcfoSupplied = " select 'FO-S'||'-'||row_number() OVER (ORDER BY VOYAGE_ID) ::text as focheckrow,voyage_id,SUPPLIED_DT,QUANTITY,RATE_LOCAL_CUR,total from ( select r.VOYAGE_ID,SUPPLIED_DT,FO_QTY as QUANTITY,FO_RATE as RATE_LOCAL_CUR,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID aND Q.VOYAGE_ID = ? and   FO_QTY <>0  and FO_RATE<>0  order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc) t  ";

	public final static String bunkerCalcgoSupplied = "  select 'GO-S'||'-'||row_number() OVER (ORDER BY VOYAGE_ID) ::text as gocheckrow,voyage_id,SUPPLIED_DT,QUANTITY,RATE_LOCAL_CUR,total from (select r.VOYAGE_ID,SUPPLIED_DT,DO_QTY as QUANTITY,DO_RATE as RATE_LOCAL_CUR,DO_QTY*DO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID aND Q.VOYAGE_ID =? and   DO_QTY <>0  and DO_RATE<>0  order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc) t where QUANTITY <>0";

	public final static String bunkerfoSuppliedConsum = " select 'FO-S'||'-'||row_number() OVER (ORDER BY VOYAGE_ID) ::text as focheckrow,voyage_id,SUPPLIED_DT,QUANTITY,RATE_LOCAL_CUR,total from ( select r.VOYAGE_ID,SUPPLIED_DT,FO_QTY as QUANTITY,FO_RATE as RATE_LOCAL_CUR,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID aND Q.VOYAGE_ID =? and   FO_QTY <>0  and FO_RATE<>0  order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') desc,quantity asc) t where QUANTITY <>0";

	public final static String bunkergoSuppliedConsum = "  select 'GO-S'||'-'||row_number() OVER (ORDER BY VOYAGE_ID) ::text as gocheckrow,voyage_id,SUPPLIED_DT,QUANTITY,RATE_LOCAL_CUR,total from (select r.VOYAGE_ID,SUPPLIED_DT,DO_QTY as QUANTITY,DO_RATE as RATE_LOCAL_CUR,DO_QTY*DO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID aND Q.VOYAGE_ID =? and   DO_QTY <>0  and DO_RATE<>0  order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') desc) t where QUANTITY <>0";

	public final static String foSupplied = "select sum(QUANTITY) as QUANTITY,coalesce(sum(AMOUNT_USD)/sum(QUANTITY),'0') as FO_RATE from po_bunker_supplied_dtl where  BUNKER_TYPE_ID='BT001' and PURCHASE_ORDER_NO in (select PURCHASE_ORDER_NO from po_bunker_supplied where voyage_id= ? and PO_CANCEL is null )";

	public final static String goSupplied = " select sum(QUANTITY) as QUANTITY,coalesce(sum(AMOUNT_USD)/sum(QUANTITY),'0') as DO_RATE from po_bunker_supplied_dtl where  BUNKER_TYPE_ID='BT002' and PURCHASE_ORDER_NO in (select PURCHASE_ORDER_NO from po_bunker_supplied where voyage_id= ? and PO_CANCEL is null )";

	public final static String getSuppliedPresentVoyFo = " select QUANTITY,RATE_LOCAL_CUR,TOTAL,to_char(PURCHASE_ORDER_DT,'DD/MM/YYYY') as SUPPLIED_DT from BUNKERCONFIRMCALC a,bunker_quotation b,po_bunker_supplied c where  BUNKER_TYPE_ID='BT001' and "
			+ " a.BUNKER_QUOT_ID=b.BUNKER_QUOT_ID and b.REQUEST_NO=c.REQUEST_NO and voyage_id= ? and PO_CANCEL is null order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') desc ";

	public final static String getSuppliedPresentVoyGo = "select QUANTITY,RATE_LOCAL_CUR,TOTAL,to_char(PURCHASE_ORDER_DT,'DD/MM/YYYY') as SUPPLIED_DT from BUNKERCONFIRMCALC a,bunker_quotation b,po_bunker_supplied c where  BUNKER_TYPE_ID='BT002' and "
			+ " a.BUNKER_QUOT_ID=b.BUNKER_QUOT_ID and b.REQUEST_NO=c.REQUEST_NO and voyage_id= ? and PO_CANCEL is null order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') desc ";

	public final static String bunkerCalacOPFoStock = 
					"select  SL_NO ::text,BUNKER_TYPE ::text ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text  as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total from  (select 'FO_PRE_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R  inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID and fo_qty<>0 and fo_rate<>0 aND Q.VOYAGE_ID =? order by TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc) t  "+
					" union all "+  
					"select  SL_NO ::text,BUNKER_TYPE ::text ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text  as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total from  (select 'FO_PRE_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R  inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID and fo_qty<>0 and fo_rate<>0 aND Q.VOYAGE_ID =? order by TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc) t  "+
					" union all "+  
					" select  SL_NO::text,BUNKER_TYPE ::text ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text  as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total from( select 'FO_PRE_VOY'  as SL_NO,'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID and fo_qty<>0 and fo_rate<>0 aND Q.VOYAGE_ID =? order by  SUPPLIED_DT asc) t1 ";
	
	public final static String bunkerCalacOPGoStock = "select  SL_NO::text,BUNKER_TYPE::text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,SUPPLIED_DT,DO_QTY,DO_RATE,total from  (select 'GO_PRE_PRE_VOY' as SL_NO,'GO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,DO_QTY,DO_RATE,DO_QTY*DO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R  inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID  and do_qty<>0  and do_rate<>0 aND Q.VOYAGE_ID =? order by TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc)t "
			+ " union all   "
			+ "select  SL_NO::text,BUNKER_TYPE::text||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text  as BUNKER_TYPE,voyage_id,SUPPLIED_DT,DO_QTY,DO_RATE,total from( select 'GO_PRE_VOY'  as SL_NO,'GO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,DO_QTY,DO_RATE,DO_QTY*DO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID and do_qty<>0 and do_rate<>0 aND Q.VOYAGE_ID =? order by  SUPPLIED_DT asc) t1 ";


	
	public final static String sgetPreVoyRateFo = " select FO_RATE from ( select FO_RATE  FROM VIEW_BUNKER_FO_DO_RATE R  "
			+ " inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID "
			+ "  AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ?) order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc) "
			+ "  where rownum= (select max(rownum-1) FROM VIEW_BUNKER_FO_DO_RATE R  "
			+ " inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID "
			+ " AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ?))";

	public final static String sgetforate = "select FO_RATE from (select QUANTITY,RATE_LOCAL_CUR as FO_RATE ,TOTAL,to_char(PURCHASE_ORDER_DT,'DD/MM/YYYY') as SUPPLIED_DT from BUNKERCONFIRMCALC a,bunker_quotation b,po_bunker_supplied c "
			+ "  where  BUNKER_TYPE_ID='BT001' and  a.BUNKER_QUOT_ID=b.BUNKER_QUOT_ID and b.REQUEST_NO=c.REQUEST_NO and voyage_id= ? "
			+ "  and PO_CANCEL is null and rownum=1 order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc) ";

	
	public final static String sgetPreVoyRateGo = "select DO_RATE from ( " + "select DO_RATE  FROM VIEW_BUNKER_FO_DO_RATE R  "
			+ "    inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID "
			+ "   AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ?) order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc) "
			+ "   where rownum= (select max(rownum-1) FROM VIEW_BUNKER_FO_DO_RATE R  "
			+ "   inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID "
			+ "  AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ?))";

	public final static String sgetGoRate = "select DO_RATE from(select QUANTITY,RATE_LOCAL_CUR as DO_RATE ,TOTAL,to_char(PURCHASE_ORDER_DT,'DD/MM/YYYY') as SUPPLIED_DT from BUNKERCONFIRMCALC a,bunker_quotation b,po_bunker_supplied c "
			+ "  where  BUNKER_TYPE_ID='BT002' and  a.BUNKER_QUOT_ID=b.BUNKER_QUOT_ID and b.REQUEST_NO=c.REQUEST_NO and voyage_id= ? "
			+ "  and PO_CANCEL is null and rownum=1 order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc) ";

	public final static String foOPeningStock = "select BUNKER_TYPE,VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_PRE_VOY_RATE,FO_QTY*FO_PRE_VOY_RATE as FO_SUB_TOTAL from( "
			+ "  select 'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,(select FO_RATE from "
			+ " (select rownum rn,FO_RATE from VIEW_BUNKER_FO_DO_RATE   where voyage_id in "
			+ "(select pre_voyage from   VIEW_PREV_NEXT_VOYAGE where voyage_id= ? )) "
			+ " where rn = (select max(rownum) from VIEW_BUNKER_FO_DO_RATE where voyage_id in "
			+ "(select pre_voyage from   VIEW_PREV_NEXT_VOYAGE where voyage_id= ?))) as FO_PRE_VOY_RATE "
			+ "  FROM VIEW_BUNKER_FO_DO_RATE R   inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID "
			+ " AND Q.VOYAGE_ID =  ? )";

	public final static String goOPeningStock = "select BUNKER_TYPE,VOYAGE_ID,SUPPLIED_DT,DO_QTY,DO_RATE,coalesce(DO_PRE_VOY_RATE,'0') as DO_PRE_VOY_RATE,DO_QTY*DO_PRE_VOY_RATE as DO_SUB_TOTAL from( "
			+ "  select 'GO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,DO_QTY,DO_RATE,(select DO_RATE from "
			+ " (select rownum rn,coalesce(DO_RATE,'0') as DO_RATE  from VIEW_BUNKER_FO_DO_RATE   where voyage_id in "
			+ "(select pre_voyage from   VIEW_PREV_NEXT_VOYAGE where voyage_id= ? )) "
			+ " where rn = (select max(rownum) from VIEW_BUNKER_FO_DO_RATE where voyage_id in "
			+ "(select pre_voyage from   VIEW_PREV_NEXT_VOYAGE where voyage_id=?))) as DO_PRE_VOY_RATE "
			+ " FROM VIEW_BUNKER_FO_DO_RATE R   inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID "
			+ "   AND Q.VOYAGE_ID = ? )";

	

	public final static String singleInvoiceRevenueDetails = " SELECT  H.INVOICE_NO as invoice, total FROM SINGLEINVOICE_HDR H, SINGLEINVOICE_BL_DTL D where H.INVOICE_NO = D.INVOICE_NO  and VOYAGE = ? ";

	public final static String generalInvoiceRevenueDetails = "  select invoice_no, bc_amount as total  from GENERALINVOICE_HDR  where voyage_code = ? ";

	public final static String phcInvoiceRevenueDetails = "  SELECT  H.INVOICE_NO as invoice_no,  total FROM PHC_INVOICE_HDR H, phc_invoice_BL_dtl D where H.INVOICE_NO = D.INVOICE_NO and VOYAGE = ?";

	public final static String cnRevenueDetails = " select  h.CREDITNOTE_NO as CREDITNOTE_NO, V.INVOICE_NO as INVOICE_NO, D.CREDITNOTE_AMOUNTUSD as total from VIEW_ALL_INVOICES_VOYAGE V, creditnote_hdr H, CREDITNOTE_DTL D  where V.INVOICE_NO = H.CREDITNOTE_INVOICE_NO and H.CREDITNOTE_NO = D.CREDITNOTE_NO and v.VOYAGE = ? ";

	public final static String dnRevenueDetails = "     select H.DEBITNOTE_NO as DEBITNOTE_NO , V.INVOICE_NO as INVOICE_NO, D.DEBITNOTE_AMOUNT  as total from VIEW_ALL_INVOICES_VOYAGE V, DEBITNOTE_HDR H, DEBITNOTE_DTL D  where V.INVOICE_NO = H.DEBITNOTE_INVOICE_NO  and H.DEBITNOTE_NO = D.DEBITNOTE_NO and v.VOYAGE = ? ";

	public final static String jvRevenueDetails = " select JOURNAL_No,  JOURNAL_DEBITUSD as total from JOURNALVOUCHER_DTL  where JOURNAL_VOYAGE = ? ";
	
	
	public final static String GET_THC_AT_UQR_COST="select port, voyage_id,(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) cost from cal_thc_cost where voyage_id=? group by port, voyage_id";
	
	public final static String GET_THC_AT_UQR_COST_PSA="select port, voyage_id,(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) cost from cal_thc_cost_psa where voyage_id=? group by port, voyage_id";
	
	public final static String revenueAmount = " select sum(coalesce(bc_amount,'0')) from VW_REVENUE where voyage= ? ";

	public final static String insertVoyageCosting = " insert into voyage_details (VESSEL ,VOYAGE,FO_OPENING_STOCK,GO_OPENING_STOCK,FO_SUPPLIED_STOCK,GO_SUPPLIED_STOCK,FO_CONSUMPTION, "
			+ " GO_CONSUMPTION,FO_CLOSING_STOCK ,GO_CLOSING_STOCK,CHARTER_HIRE_COST,OPEARTIONAL_COST,FO_BUNKER_CONSUMPTION_COST,GO_BUNKER_CONSUMPTION_COST, "
			+ " NET_PORT_COST,TOTAL_VOYAGE_COST,COMMENCEDATE,COMPLETIONDATE, revenue_amt,jvcharterhire_per_day,charterhire_per_day,cl,awrp,ewri,kr,loh ,armed_guard_cost) values "
			+ "(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy hh24:mi'),to_timestamp(?,'dd/mm/yyyy hh24:mi'),?,?,?,?,?,?,?,?,?)";
	
	public final static String checkCount= " select count(*) as cnt from voyage_details where voyage= ? ";
	
	public final static String checkNextVoyageArrivalReport=" select count(*) as cnt from vessel_arrival_hdr where voyage_id=(select voyage_id from voyage where pre_voyage= ?  limit 1 ) and port_sequence::integer=1  limit 1 ";
	
	public final static String checkTdrPendingPort=" select distinct string_agg(pol,',' ) pol from ( "
			+ " select   pol,sum(no_of_teus) from loading_summary where approved_by is null  and voyage_id=?  group by pol having sum(no_of_teus)> 0 ) t";
	
	public final static String CHECK_CLOSE_STATUS = "select status from ACTUAL_VOYAGE_TIME where voyage_no=?";
	
	public final static String GET_INSURANCE_DETAILS = "select charter_liability as charterLiability,awrp awrp,add_comm as addComm,ewri  from voyage  where voyage_id=?";
	
	public final static String CHK_OFF_HIRE = " select count(*) from off_hire where vesselreturned = 'Y' and voyage_id = ? and port_seq = (select min(port_sequence) :: numeric from voyage_port where voyage_id = ? and is_next_voyage ='Y') ";
	
	public final static String sgetVoyageWiseList ="select voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  from voyage where vessel_id = ? and activity_code<>'A0004' and company_wise = 'C0003' order by voyage_id";
	
	
	
	/*----------------------------Bunker Consumption Report Changes-------------------------*/
	
	public final static String ServiceList ="select distinct sector_code as id,sector_name as text from sector_master sm inner join voyage vy on vy.sector_id = sector_code order by sector_code";

	public static final String GET_BUNKER_CONSUMPTION = "with sup as ( "
			+ "select voyage_id, to_char(min(supplied_dt),'DD/MM/YYYY') as supplied_dt, max(case when bunker_type_id = 'BT001' then quantity else 0 end ) as fo_qty,max(case when bunker_type_id = 'BT001' then amount_usd else 0 end ) as fo_amnt, max(case when bunker_type_id = 'BT002' then quantity else 0 end ) as go_qty, max(case when bunker_type_id = 'BT002' then amount_usd else 0 end ) as go_amnt from ( "
			+ "select voyage_id,min(supplied_dt) as supplied_dt,bunker_type_id ,sum(quantity) as quantity,sum(amount_usd) as amount_usd from po_bunker_supplied po inner join po_bunker_supplied_dtl pod on po.purchase_order_no = pod.purchase_order_no where bunker_type_id in ( 'BT001' , 'BT002' )  group by voyage_id,bunker_type_id ) BPO group by voyage_id order by voyage_id)select A.*,supplied_dt,round(fo_qty,3) sup_fo_qty,round(fo_amnt,3) sup_fo_amt,round(go_qty,3) sup_go_qty,round(go_amnt,3) sup_go_amt from ( "
			+ "select distinct sector_id,vessel, voyage,(select to_char(commencedate::date, 'MON-YY')) commencement_month,to_char(commencedate::date,'DD/MM/YYYY') as commencedate,to_char(completiondate::date,'DD/MM/YYYY') as completiondate, round(case when fo_consumption ::numeric < 0 then 0 else fo_consumption ::numeric end ,3) as fo_consumption, round(case when fo_bunker_consumption_cost ::numeric < 0 then 0 else fo_bunker_consumption_cost ::numeric end ,3) as fo_cost ,round(case when go_consumption ::numeric < 0 then 0 else go_consumption ::numeric end ,3) go_consumption, "
			+ "round(case when go_bunker_consumption_cost ::numeric < 0 then 0 else go_bunker_consumption_cost ::numeric end ,3) as go_cost from voyage_details voy  inner join voyage vy on voy.voyage = vy.voyage_id ) A left join sup on A.voyage = sup.voyage_id where fo_consumption > 0  and fo_cost > 0 ";
			//+ "and commencedate :: date > ? and completiondate :: date  < ? and vessel = ? and sector_id = ? order by commencedate,completiondate,sector_id,vessel,voyage";

	public static final String GET_BUNKER_CONSUMPTION_WITH_VLSFO_LSMGO = " with sup as ( "
			+ " select voyage_id, to_char(min(supplied_dt),'DD/MM/YYYY') as supplied_dt, max(case when bunker_type_id = 'BT001' then quantity else 0 end ) as fo_qty,max(case when bunker_type_id = 'BT001' then amount_usd else 0 end ) as fo_amnt, max(case when bunker_type_id = 'BT002' then quantity else 0 end ) as go_qty, max(case when bunker_type_id = 'BT002' then amount_usd else 0 end ) as go_amnt, max(case when bunker_type_id = 'BT012' then quantity else 0 end ) as vlsfo_qty, max(case when bunker_type_id = 'BT012' then amount_usd else 0 end ) as vlsfo_amnt, max(case when bunker_type_id = 'BT010' then quantity else 0 end ) as lsmgo_qty, max(case when bunker_type_id = 'BT010' then amount_usd else 0 end ) as lsmgo_amnt from (select voyage_id,min(supplied_dt) as supplied_dt,bunker_type_id ,sum(quantity) as quantity,sum(amount_usd) as amount_usd "
			+ " from po_bunker_supplied po "
			+ " inner join po_bunker_supplied_dtl pod on po.purchase_order_no = pod.purchase_order_no "
			+ " where bunker_type_id in ( 'BT001' , 'BT002', 'BT012', 'BT010' )  group by voyage_id,bunker_type_id ) BPO group by voyage_id order by voyage_id "
			+ " ) "
			+ " select A.*,supplied_dt,round(coalesce(fo_qty,0),3) sup_fo_qty,round(coalesce(fo_amnt,0),3) sup_fo_amt, case when coalesce(fo_qty,0) > 0 then coalesce(fo_amnt,0)/coalesce(fo_qty,0) else 0 end as sup_fo_rate, round(coalesce(go_qty,0),3) sup_go_qty,round(coalesce(go_amnt,0),3) sup_go_amt, case when coalesce(go_qty,0) > 0 then coalesce(go_amnt,0)/coalesce(go_qty,0) else 0 end as sup_go_rate, round(coalesce(vlsfo_qty,0),3) sup_vlsfo_qty,round(coalesce(vlsfo_amnt,0),3) sup_vlsfo_amnt, case when coalesce(vlsfo_qty,0) > 0 then coalesce(vlsfo_amnt,0)/coalesce(vlsfo_qty,0) else 0 end as sup_vlsfo_rate, round(coalesce(lsmgo_qty,0),3) sup_lsmgo_qty,round(coalesce(lsmgo_amnt,0),3) sup_lsmgo_amnt, case when coalesce(lsmgo_qty,0) > 0 then coalesce(lsmgo_amnt,0)/coalesce(lsmgo_qty,0) else 0 end as sup_lsmgo_rate from ( "
			+ " select distinct sector_id,vessel, voyage,(select to_char(commencedate::date, 'MON-YY')) commencement_month,to_char(commencedate :: date,'DD/MM/YYYY') as commencedate,to_char(completiondate :: date,'DD/MM/YYYY') as completiondate, round(case when fo_consumption ::numeric < 0 then 0 else fo_consumption ::numeric end ,3) as fo_consumption, round(case when fo_bunker_consumption_cost ::numeric < 0 then 0 else fo_bunker_consumption_cost ::numeric end ,3) as fo_cost ,round(case when go_consumption ::numeric < 0 then 0 else go_consumption ::numeric end ,3) go_consumption, round(case when go_bunker_consumption_cost ::numeric < 0 then 0 else go_bunker_consumption_cost ::numeric end ,3) as go_cost,round(case when fovls_consumption ::numeric < 0 then 0 else fovls_consumption ::numeric end ,3) vlsfo_consumption, round(case when fovls_bunker_consumption_cost ::numeric < 0 then 0 else fovls_bunker_consumption_cost ::numeric end ,3) as vlsfo_cost,round(case when lsmgo_consumption ::numeric < 0 then 0 else lsmgo_consumption ::numeric end ,3) lsmgo_consumption, round(case when gols_bunker_consumption_cost ::numeric < 0 then 0 else gols_bunker_consumption_cost ::numeric end ,3) as lsmgo_cost "
			+ " from voyage_details voy "
			+ " inner join voyage vy on voy.voyage = vy.voyage_id "
			+ " ) A left join sup on A.voyage = sup.voyage_id "
			+ " where ((fo_consumption > 0  and fo_cost > 0) or (go_consumption > 0  and go_cost > 0) or (vlsfo_consumption > 0  and vlsfo_cost > 0) or (lsmgo_consumption > 0  and lsmgo_cost > 0)) ";


	public static final String GET_COUNT_BUNKER_CONSUMPTION_WITH_VLSFO_LSMGO_NEW = " with sup as (  select voyage_id, to_char(min(supplied_dt),'DD/MM/YYYY') as supplied_dt, supplied_port,vendor_name, max(case when bunker_type_id = 'BT001' then quantity_delivered else 0 end ) as fo_qty,max(case when bunker_type_id = 'BT001' then amount_usd else 0 end ) as fo_amnt, max(case when bunker_type_id = 'BT002' then quantity_delivered else 0 end ) as go_qty, max(case when bunker_type_id = 'BT002' then amount_usd else 0 end ) as go_amnt, max(case when bunker_type_id = 'BT012' then quantity_delivered else 0 end ) as vlsfo_qty, max(case when bunker_type_id = 'BT012' then amount_usd else 0 end ) as vlsfo_amnt, max(case when bunker_type_id = 'BT010' then quantity_delivered else 0 end ) as lsmgo_qty, max(case when bunker_type_id = 'BT010' then amount_usd else 0 end ) as lsmgo_amnt from (select voyage_id,min(supplied_dt) as supplied_dt,po.supplied_port,vm.vendor_name,bunker_type_id ,sum(case when quantity_delivered > 0 then quantity_delivered else quantity end) as quantity_delivered,sum(amount_usd) as amount_usd  from po_bunker_supplied po  inner join po_bunker_supplied_dtl pod on po.purchase_order_no = pod.purchase_order_no inner join vendor_master vm on vm.vendor_code=po.supplier_id where bunker_type_id in ( 'BT001' , 'BT002', 'BT012', 'BT010' )  group by voyage_id,bunker_type_id,po.supplied_port,vendor_name ) BPO group by voyage_id,supplied_port,vendor_name order by voyage_id ), "
			+ "surv as ( "
			+ "select voyage_id, max(case when fuel_type = 'FO' then as_per_bdn else 0 end ) as fo_bdn_qty, max(case when fuel_type = 'GO' then as_per_bdn else 0 end) as go_bdn_qty, max(case when fuel_type = 'VLSFO' then as_per_bdn else 0 end ) as vlsfo_bdn_qty, max(case when fuel_type = 'LSMGO' then as_per_bdn else 0 end ) as lsmgo_bdn_qty, "
			+ "max(case when fuel_type = 'FO' then as_per_surveyor else 0 end ) as fo_survey_qty, max(case when fuel_type = 'GO' then as_per_surveyor else 0 end) as go_survey_qty, max(case when fuel_type = 'VLSFO' then as_per_surveyor else 0 end ) as vlsfo_survey_qty, max(case when fuel_type = 'LSMGO' then as_per_surveyor else 0 end ) as lsmgo_survey_qty from ("
			+ "select voyage_id,fuel_type,sum(case when as_per_bdn::int > 0 then as_per_bdn::int else 0 end) as as_per_bdn,sum(case when as_per_surveyor::int > 0 then as_per_surveyor::int else 0 end) as as_per_surveyor "
			+ "from po_bunker_supplied po "
			+ "inner join surveyor_report_entry sre on sre.bun_conf_no = po.purchase_ref_no "
			+ "inner join surveyor_report_entry_detail sred on sred.surveyor_entry_code= sre.surveyor_entry_code "
			+ "inner join vendor_master vm on vm.vendor_code=po.supplier_id "
			+ "where fuel_type in ('FO', 'GO', 'VLSFO', 'LSMGO') "
			+ "group by voyage_id,fuel_type "
			+ ") BPO group by voyage_id order by voyage_id "
			+ "),"
			+ "onHire as (select oh.voyage_id,oh.onhire_fo_qty,oh.from_fo,oh.onhire_do_qty,oh.from_do,oh.vlsfo_qty ,oh.vlsfo_rate ,oh.lsmgo_qty ,oh.lsmgo_rate from on_hire oh where oh.voyage_id in (select v.voyage_id from voyage v ) "
			+ ") select count(*) from (  select distinct sector_id,vessel, voyage,(select to_char(commencedate::date, 'MON-YY')) commencement_month,to_char(commencedate :: date,'DD/MM/YYYY') as commencedate,to_char(completiondate :: date,'DD/MM/YYYY') as completiondate, round(case when fo_consumption ::numeric < 0 then 0 else fo_consumption ::numeric end ,3) as fo_consumption, round(case when fo_bunker_consumption_cost ::numeric < 0 then 0 else fo_bunker_consumption_cost ::numeric end ,3) as fo_cost ,round(case when go_consumption ::numeric < 0 then 0 else go_consumption ::numeric end ,3) go_consumption, round(case when go_bunker_consumption_cost ::numeric < 0 then 0 else go_bunker_consumption_cost ::numeric end ,3) as go_cost,round(case when fovls_consumption ::numeric < 0 then 0 else fovls_consumption ::numeric end ,3) vlsfo_consumption, round(case when fovls_bunker_consumption_cost ::numeric < 0 then 0 else fovls_bunker_consumption_cost ::numeric end ,3) as vlsfo_cost,round(case when lsmgo_consumption ::numeric < 0 then 0 else lsmgo_consumption ::numeric end ,3) lsmgo_consumption, round(case when gols_bunker_consumption_cost ::numeric < 0 then 0 else gols_bunker_consumption_cost ::numeric end ,3) as lsmgo_cost,vm.nominal_teus, ROUND((sum(speed)/count(*)),2) as average_speed from voyage_details voy  inner join voyage vy on voy.voyage = vy.voyage_id inner join voyage_port vp on vp.voyage_id= vy.voyage_id and vp.is_next_voyage='N' inner join vessel_master vm on vm.vessel_code = vy.vessel_id group by sector_id,vessel, voyage, vm.nominal_teus ) A left join sup on A.voyage = sup.voyage_id left join surv on A.voyage = surv.voyage_id left join onHire on A.voyage = onHire.voyage_id "
			+ " left join vessel_master vm on A.vessel=vm.vessel_name "
			+ " where ((fo_consumption > 0  and fo_cost > 0) or (go_consumption > 0  and go_cost > 0) or (vlsfo_consumption > 0  and vlsfo_cost > 0) or (lsmgo_consumption > 0  and lsmgo_cost > 0)) ";

	
	public static final String GET_BUNKER_CONSUMPTION_WITH_VLSFO_LSMGO_NEW = " with sup as (  select voyage_id, to_char(min(supplied_dt),'DD/MM/YYYY') as supplied_dt, supplied_port,vendor_name, max(case when bunker_type_id = 'BT001' then quantity_delivered else 0 end ) as fo_qty,max(case when bunker_type_id = 'BT001' then amount_usd else 0 end ) as fo_amnt, max(case when bunker_type_id = 'BT002' then quantity_delivered else 0 end ) as go_qty, max(case when bunker_type_id = 'BT002' then amount_usd else 0 end ) as go_amnt, max(case when bunker_type_id = 'BT012' then quantity_delivered else 0 end ) as vlsfo_qty, max(case when bunker_type_id = 'BT012' then amount_usd else 0 end ) as vlsfo_amnt, max(case when bunker_type_id = 'BT010' then quantity_delivered else 0 end ) as lsmgo_qty, max(case when bunker_type_id = 'BT010' then amount_usd else 0 end ) as lsmgo_amnt from (select voyage_id,min(supplied_dt) as supplied_dt,po.supplied_port,vm.vendor_name,bunker_type_id ,sum(case when quantity_delivered > 0 then quantity_delivered else quantity end) as quantity_delivered,sum(amount_usd) as amount_usd  from po_bunker_supplied po  inner join po_bunker_supplied_dtl pod on po.purchase_order_no = pod.purchase_order_no inner join vendor_master vm on vm.vendor_code=po.supplier_id where bunker_type_id in ( 'BT001' , 'BT002', 'BT012', 'BT010' )  group by voyage_id,bunker_type_id,po.supplied_port,vendor_name ) BPO group by voyage_id,supplied_port,vendor_name order by voyage_id ), "
			+ "surv as ( "
			+ "select voyage_id, max(case when fuel_type = 'FO' then as_per_bdn else 0 end ) as fo_bdn_qty, max(case when fuel_type = 'GO' then as_per_bdn else 0 end) as go_bdn_qty, max(case when fuel_type = 'VLSFO' then as_per_bdn else 0 end ) as vlsfo_bdn_qty, max(case when fuel_type = 'LSMGO' then as_per_bdn else 0 end ) as lsmgo_bdn_qty, "
			+ "max(case when fuel_type = 'FO' then as_per_surveyor else 0 end ) as fo_survey_qty, max(case when fuel_type = 'GO' then as_per_surveyor else 0 end) as go_survey_qty, max(case when fuel_type = 'VLSFO' then as_per_surveyor else 0 end ) as vlsfo_survey_qty, max(case when fuel_type = 'LSMGO' then as_per_surveyor else 0 end ) as lsmgo_survey_qty from ("
			+ "select voyage_id,fuel_type,sum(case when as_per_bdn::int > 0 then as_per_bdn::int else 0 end) as as_per_bdn,sum(case when as_per_surveyor::int > 0 then as_per_surveyor::int else 0 end) as as_per_surveyor "
			+ "from po_bunker_supplied po "
			+ "inner join surveyor_report_entry sre on sre.bun_conf_no = po.purchase_ref_no "
			+ "inner join surveyor_report_entry_detail sred on sred.surveyor_entry_code= sre.surveyor_entry_code "
			+ "inner join vendor_master vm on vm.vendor_code=po.supplier_id "
			+ "where fuel_type in ('FO', 'GO', 'VLSFO', 'LSMGO') "
			+ "group by voyage_id,fuel_type "
			+ ") BPO group by voyage_id order by voyage_id "
			+ "),"
			+ "onHire as (select oh.voyage_id,oh.onhire_fo_qty,oh.from_fo,oh.onhire_do_qty,oh.from_do,oh.vlsfo_qty ,oh.vlsfo_rate ,oh.lsmgo_qty ,oh.lsmgo_rate from on_hire oh where oh.voyage_id in (select v.voyage_id from voyage v ) "
			+ ") select A.*,supplied_dt,supplied_port,vendor_name, "
			+ "case when coalesce(onHire.onhire_fo_qty,0) > 0 then round((coalesce(fo_qty,0) + coalesce(onHire.onhire_fo_qty,0)),3) else coalesce(fo_qty,0) end as sup_fo_qty, "
			+ "case when coalesce(onHire.from_fo,0) > 0 then round((coalesce(fo_amnt,0) + coalesce(onHire.from_fo,0)),3) else coalesce(fo_amnt,0) end as sup_fo_amt, "
			+ "case when coalesce(fo_qty,0) > 0 then coalesce(fo_amnt,0)/coalesce(fo_qty,0) else 0 end as sup_fo_rate, "
			+ "case when coalesce(onHire.onhire_do_qty,0) > 0 then round((coalesce(go_qty,0) + coalesce(onHire.onhire_do_qty,0)),3) else coalesce(go_qty,0) end as sup_go_qty, "
			+ "case when coalesce(onHire.from_do,0) > 0 then round((coalesce(go_amnt,0) + coalesce(onHire.from_do,0)),3) else coalesce(go_amnt,0) end as sup_go_amt, "
			+ "case when coalesce(go_qty,0) > 0 then coalesce(go_amnt,0)/coalesce(go_qty,0) else 0 end as sup_go_rate, "
			+ "case when coalesce(onHire.vlsfo_qty,0) > 0 then round((coalesce(sup.vlsfo_qty,0) + coalesce(onHire.vlsfo_qty,0)),3) else coalesce(sup.vlsfo_qty,0) end as sup_vlsfo_qty, "
			+ "case when coalesce(onHire.vlsfo_rate,0) > 0 then round((coalesce(vlsfo_amnt,0) + coalesce(onHire.vlsfo_rate,0)),3) else coalesce(vlsfo_amnt,0) end as sup_vlsfo_amnt, "
			+ "case when coalesce(sup.vlsfo_qty,0) > 0 then coalesce(vlsfo_amnt,0)/coalesce(sup.vlsfo_qty,0) else 0 end as sup_vlsfo_rate, "
			+ "case when coalesce(onHire.lsmgo_qty,0) > 0 then round((coalesce(sup.lsmgo_qty,0) + coalesce(onHire.lsmgo_qty,0)),3) else coalesce(onHire.lsmgo_qty,0) end as sup_lsmgo_qty, "
			+ "case when coalesce(onHire.lsmgo_rate,0) > 0 then round((coalesce(sup.lsmgo_amnt,0) + coalesce(onHire.lsmgo_rate,0)),3) else coalesce(onHire.lsmgo_rate,0) end as sup_lsmgo_amnt, "
			+ "case when coalesce(sup.lsmgo_qty,0) > 0 then coalesce(sup.lsmgo_amnt,0)/coalesce(sup.lsmgo_qty,0) else 0 end as sup_lsmgo_rate,"
			+ "case when coalesce(surv.fo_bdn_qty,0)>0 then coalesce(surv.fo_bdn_qty,0) else 0 end as fo_bdn_qty, "
			+ "case when coalesce(surv.go_bdn_qty,0)>0 then coalesce(surv.go_bdn_qty,0) else 0 end as go_bdn_qty, "
			+ "case when coalesce(surv.vlsfo_bdn_qty,0)>0 then coalesce(surv.vlsfo_bdn_qty,0) else 0 end as vlsfo_bdn_qty, "
			+ "case when coalesce(surv.lsmgo_bdn_qty,0)>0 then coalesce(surv.lsmgo_bdn_qty,0) else 0 end as lsmgo_bdn_qty, "
			+ "case when coalesce(surv.fo_survey_qty,0)>0 then coalesce(surv.fo_survey_qty,0) else 0 end as fo_survey_qty, "
			+ "case when coalesce(surv.go_survey_qty,0)>0 then coalesce(surv.go_survey_qty,0) else 0 end as fo_survey_qty, "
			+ "case when coalesce(surv.vlsfo_survey_qty,0)>0 then coalesce(surv.vlsfo_survey_qty,0) else 0 end as vlsfo_survey_qty, "
			+ "case when coalesce(surv.lsmgo_survey_qty,0)>0 then coalesce(surv.lsmgo_survey_qty,0) else 0 end as lsmgo_survey_qty "
			+ " from (  select distinct sector_id,vessel, voyage,(select to_char(commencedate::date, 'MON-YY')) commencement_month,to_char(commencedate :: date,'DD/MM/YYYY') as commencedate,to_char(completiondate :: date,'DD/MM/YYYY') as completiondate, round(case when fo_consumption ::numeric < 0 then 0 else fo_consumption ::numeric end ,3) as fo_consumption, round(case when fo_bunker_consumption_cost ::numeric < 0 then 0 else fo_bunker_consumption_cost ::numeric end ,3) as fo_cost ,round(case when go_consumption ::numeric < 0 then 0 else go_consumption ::numeric end ,3) go_consumption, round(case when go_bunker_consumption_cost ::numeric < 0 then 0 else go_bunker_consumption_cost ::numeric end ,3) as go_cost,round(case when fovls_consumption ::numeric < 0 then 0 else fovls_consumption ::numeric end ,3) vlsfo_consumption, round(case when fovls_bunker_consumption_cost ::numeric < 0 then 0 else fovls_bunker_consumption_cost ::numeric end ,3) as vlsfo_cost,round(case when lsmgo_consumption ::numeric < 0 then 0 else lsmgo_consumption ::numeric end ,3) lsmgo_consumption, round(case when gols_bunker_consumption_cost ::numeric < 0 then 0 else gols_bunker_consumption_cost ::numeric end ,3) as lsmgo_cost,vm.nominal_teus, ROUND((sum(speed)/count(*)),2) as average_speed from voyage_details voy  inner join voyage vy on voy.voyage = vy.voyage_id inner join voyage_port vp on vp.voyage_id= vy.voyage_id and vp.is_next_voyage='N' inner join vessel_master vm on vm.vessel_code = vy.vessel_id group by sector_id,vessel, voyage, vm.nominal_teus ) A left join sup on A.voyage = sup.voyage_id left join surv on A.voyage = surv.voyage_id left join onHire on A.voyage = onHire.voyage_id "
			+ " left join vessel_master vm on A.vessel=vm.vessel_name "
			+ " where ((fo_consumption > 0  and fo_cost > 0) or (go_consumption > 0  and go_cost > 0) or (vlsfo_consumption > 0  and vlsfo_cost > 0) or (lsmgo_consumption > 0  and lsmgo_cost > 0)) ";

	public final static String sgetPortPerformanceNCostOFH_PSA = 
			
			 " select * from "
					 + "(select  vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR , "
					 + "coalesce(to_char(vah.BERTHED,'dd/mm/yyyy hh24:mi:ss'),'')  as BERTHED , "
					 + "coalesce(to_char(VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss'),'')  as VESSEL_SAILED, "
					 + "coalesce(to_char(vdh.unberthed,'dd/mm/yyyy hh24:mi:ss'),'')  as unberthed , "
					 + "coalesce(to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi:ss'),'')  as pob , "
					 + "coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
					 + "coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(coalesce(vdh.MIS_COST,'0') + coalesce(ofh.misc_cost,'0'),0) as MIS_COST, "
					 + "coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(coalesce(vdh.MIS_COST,'0')+ coalesce(ofh.misc_cost,'0'),'0') + "
					 + "case when FROM_PORT_ID is not null then   coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) as thccost  from cal_thc_cost_psa(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  ,'0') as total , "
					 + "coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
					 + "export_moves+discharge_moves   AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF, "
					 + "coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF ,(select status from thc_status(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text)) as thc_status, "
					 + "case when FROM_PORT_ID is not null then  coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) as thccost "
					 + "from cal_thc_cost_psa(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  as thccost "
					 + "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
					 + "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
					 + "left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
					 + "left outer join  vw_loading_moves(?) r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
					 + "left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
					 + "left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
					 + "left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
					 + "left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer and vesselreturned='Y' "
					 + "WHERE  vp.voyage_id= ?  and vp.IS_NEXT_VOYAGE ='N' "
					 + "union all "
					 + "select * from ( "
					 + "select  vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR , "
							 + "coalesce(to_char(vah.BERTHED,'dd/mm/yyyy hh24:mi:ss'),'')  as BERTHED , "
							 + "coalesce(to_char(VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss'),'')  as VESSEL_SAILED, "
							 + "coalesce(to_char(vdh.unberthed,'dd/mm/yyyy hh24:mi:ss'),'')  as unberthed , "
							 + "coalesce(to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi:ss'),'')  as pob , "
							 + "coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
							 + "coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(coalesce(vdh.MIS_COST,'0') + coalesce(ofh.misc_cost,'0'),0) as MIS_COST, "
							 + "coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(coalesce(vdh.MIS_COST,'0')+ coalesce(ofh.misc_cost,'0'),'0') + "
							 + "case when FROM_PORT_ID is not null then   coalesce((select sum(coalesce(cost,0)) as thccost  from cal_thc_cost_psa(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  ,'0') as total , "
							 + "coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
							 + "export_moves+discharge_moves   AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF, "
							 + "coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF ,(select status from thc_status(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text)) as thc_status, "
							 + "case when FROM_PORT_ID is not null then  coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) as thccost "
							 + "from cal_thc_cost_psa(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  as thccost "
							 + "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
							 + "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
							 + "left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
							 + "left outer join  vw_loading_moves(?) r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
							 + "left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
							 + "left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
							 + "left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
							 + "left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer and vesselreturned='Y' "
							 + "WHERE  vp.voyage_id= ?  and vp.IS_NEXT_VOYAGE ='Y' order by  voyage_id, PORT_SEQUENCE asc   limit 1 "
					 + " ) t "
					 + " )t1	  order by  voyage_id, PORT_SEQUENCE asc";




public static final String sgetPortPerformanceNCostPSA = "select * from "
			+ "			 (select  vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR , "
			+ "			  coalesce(to_char(vah.BERTHED,'dd/mm/yyyy hh24:mi:ss'),'')  as BERTHED , "
			+ "			   coalesce(to_char(VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss'),'')  as VESSEL_SAILED, "
			+ "			  coalesce(to_char(vdh.unberthed,'dd/mm/yyyy hh24:mi:ss'),'')  as unberthed , "
			+ "			  coalesce(to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi:ss'),'')  as pob , "
			+ "			   coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "			   coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(coalesce(vdh.MIS_COST,'0') + coalesce(ofh.misc_cost,'0'),0) as MIS_COST, "
			+ "			 coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(coalesce(vdh.MIS_COST,'0')+ coalesce(ofh.misc_cost,'0'),'0') + "
			+ "			  case when FROM_PORT_ID is not null then   coalesce((select sum(coalesce(cost,0)) as thccost  from cal_thc_cost_psa(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  ,'0') as total , "
			+ "			 coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "			   export_moves+discharge_moves   AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF, "
			+ "			   coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF ,(select status from thc_status(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text)) as thc_status, "
			+ "			   case when FROM_PORT_ID is not null then  coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) as thccost "
			+ "			   from cal_thc_cost_psa(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  as thccost "
			+ "			   from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "			   left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "			   left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "			  left outer join  vw_loading_moves(?) r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "			 left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "			 left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "			  left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "			left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer "
			+ "			  WHERE  vp.voyage_id= ?  and vp.IS_NEXT_VOYAGE ='N' "
			+ "			 union all "
			+ "			 select * from ( "
			+ "			 select  vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR , "
			+ "			  coalesce(to_char(vah.BERTHED,'dd/mm/yyyy hh24:mi:ss'),'')  as BERTHED , "
			+ "			   coalesce(to_char(VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss'),'')  as VESSEL_SAILED, "
			+ "			  coalesce(to_char(vdh.unberthed,'dd/mm/yyyy hh24:mi:ss'),'')  as unberthed , "
			+ "			  coalesce(to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi:ss'),'')  as pob , "
			+ "			   coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "			   0 as AGENCY_CHARGES , coalesce(ofh.misc_cost,0) as MIS_COST,coalesce(ofh.misc_cost,0) as total   ,0 as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "			   coalesce(export_moves+discharge_moves,'0')  AS   LOADING_MOVES ,0 as AGENCY_TARIFF,  0 as PORT_TARIFF ,'-'::character varying as thc_status,0 as thccost "
			+ "			   from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "		     left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "			   left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "			   left outer join loading_moves r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "			   left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer "
			+ "		   WHERE  vp.voyage_id=? and vp.IS_NEXT_VOYAGE ='Y' order by  voyage_id, PORT_SEQUENCE asc   limit 1) t1 ) t "
			+ "			  order by  voyage_id, PORT_SEQUENCE asc";


}