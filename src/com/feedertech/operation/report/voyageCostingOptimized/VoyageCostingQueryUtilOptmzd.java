package com.feedertech.operation.report.voyageCostingOptimized;

public class VoyageCostingQueryUtilOptmzd {

	//public final static String GET_VESSEL = "select distinct VESSEL_CODE id , VESSEL_CODE||'-'||vessel_name as text,vessel_name from  vessel_master where VESSEL_ACTIVE = 'Y' order by vessel_name";

	public final static String GET_VESSEL = "select distinct  v.vessel_code as id , v.vessel_code||'-'||V.vessel_name as text,vessel_name from   vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where   vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ? order by  v.vessel_code ";

	public final static String GET_VESSEL_E730 = "select distinct  v.vessel_code as id , v.vessel_code||'-'||V.vessel_name as text,vessel_name from   vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.sector_code in ('GALEX','CSC','SGS') and vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ? order by  v.vessel_code ";

	public final static String GET_VOYAGE = "select voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  from voyage where vessel_id = ? order by voyage_id";
	
	public final static String GET_VOYAGE_REMARKS = "select voyage,cost_type as costType,actual,proforma,difference,remarks as remark from voyage_costing_summary where voyage=? order by slno";

	public final static String GET_VOYAGENew = "select voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  from voyage where vessel_id = ? and activity_code<>'A0004' and company_wise = 'C0003' "
			   +" union  "
			   +" select voyage_id AS voyageNo,voyage_id AS id, voyage_id AS text  from voyage where vessel_id = ?  and company_wise != 'C0003'";
	
	public final static String sGetPortCostingValues ="select vm.vessel_name as vessel,v.TO_PORT as PORT,to_char(v.vessel_arrived_harbour,'dd/mm/yyyy hh24:mi') as vessel_arrived_harbour,"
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

	
	public final static String sgetStatementOfFactsValues = " SELECT   vsl.VOYAGE_ID,SECTOR_NAME, VESSEL_NAME,  VESSEL_CODE, ONHIRE_from_date,OFFHIRE_fromdate , VESSEL_CAPACITY ,GRT ,NRT,LOA ,VOA,FUEL_OIL_TYPE , "
			+ " GAS_OIL_TYPE ,  FO_AT_SEA, GO_AT_SEA, FO_IN_PORT , GO_IN_PORT,   OFFHIRE_todate,VOYAGE_OWNER as VOYAGE_OWNER   , coalesce(to_char(commence_date::timestamp without time zone,'dd/mm/yyyy hh24:mi:ss'),'')  as commence_date , "  
			+"coalesce(to_char(completion_date::timestamp without time zone,'dd/mm/yyyy hh24:mi:ss'),'')  as  completion_date ,  "
			+ " COALESCE( total_no_voy_days,0) as total_no_voy_days ,actual_voy_days,off_hire_days,activity_name,vessel_optr from view_statement_vsl_particulars vsl  left join voyage v  on v.voyage_id=vsl.voyage_id   left join activity_master act  on act.activity_code=v.activity_code where  vsl.voyage_id= ? order by completion_date";

	public final static String sgetStatementOfFactsValues_new = " SELECT   vsl.VOYAGE_ID,SECTOR_NAME, VESSEL_NAME,  VESSEL_CODE, ONHIRE_from_date,OFFHIRE_fromdate , VESSEL_CAPACITY ,GRT ,NRT,LOA ,VOA,FUEL_OIL_TYPE , "
			+ " GAS_OIL_TYPE ,  FO_AT_SEA, GO_AT_SEA, FO_IN_PORT , GO_IN_PORT,   OFFHIRE_todate,VOYAGE_OWNER as VOYAGE_OWNER   , coalesce(to_char(commence_date::timestamp without time zone,'dd/mm/yyyy hh24:mi:ss'),'')  as commence_date , "  
			+"coalesce(to_char(completion_date::timestamp without time zone,'dd/mm/yyyy hh24:mi:ss'),'')  as  completion_date ,  "
			+ " COALESCE( total_no_voy_days,0) as total_no_voy_days ,actual_voy_days,off_hire_days,activity_name,vessel_optr from fn_statement_vsl_particulars(?) vsl  left join voyage v  on v.voyage_id=vsl.voyage_id   left join activity_master act  on act.activity_code=v.activity_code where  vsl.voyage_id= ? order by completion_date";
	
	
	public final static String getVoyageWiseCost ="select v.sector_id,vd.vessel,vd.voyage,to_char(commence_date::timestamp without time zone,'dd/mm/yyyy hh24:mi') as commencedate,to_char(completion_date::timestamp without time zone,'dd/mm/yyyy hh24:mi')  completiondate,round(vd.misc_cost::numeric,2) as misc_cost, "
			+ "round(charter_hire_cost::numeric,2) charter_hire_cost,ro.port_rotation, "
			+ "round((COALESCE(est.sum,0.0)),2) as bunkerCost, round(agency.agencyCost::numeric,2) as agencyCost, round(port.portCost::numeric,2) as portCost "
			+ ",round(COALESCE(vsl.total_no_voy_days,0.0)::numeric ,2) as rvDays,COALESCE(v.proforma_days,'0.0') as proformaDays,v.chater_hire_cost as proformaCharter, "
			+ "v.total_agency_cost as proformaAgency,v.proforma_port_cost proformaPortcost,v.misc_cost as proformaMisc, "
			+ "(COALESCE(v.fo_rvbunker_cost,'0.0')::numeric+ "
			+ "COALESCE(v.go_rvbunker_cost,'0.0')::numeric+COALESCE(v.vlsfo_rvbunker_cost,'0.0')::numeric+ "
			+ "COALESCE(v.lsmgo_rvbunker_cost,'0.0')::numeric) as ProformabunkerCost "
			+ " from  voyage_details vd "
			+ " left join  voyage v on v.voyage_id=vd.voyage "
			+ " left join vw_estimated_bunker_cost est on est.journal_voyage=vd.voyage "
			+ " left join  vw_voayge_port_rotation ro  on ro.voyage_id=vd.voyage "
			+ " left join  (select sum(total) agencyCost,voyage from agency_tariff_calc ac left join voyage_port vp   on vp.port_sequence::text=ac.port_sequence  and vp.voyage_id=ac.voyage where is_next_voyage!='Y' group by voyage) agency on agency.voyage=vd.voyage "
			+ " left join  (select sum(COALESCE(amt_usd,0.0)) as portCost,voyage_id from port_tariff_hdr group by  voyage_id) port on port.voyage_id=vd.voyage "
			+ " left join view_statement_vsl_particulars  vsl  on vsl.voyage_id=vd.voyage "
			+ " where   completion_date::timestamp without time zone  between to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy')  and sector_id=? "
			+ " order by completion_date::timestamp without time zone";
	
	public final static String getPortRotation = "select vessel_name,voyage_no,port_rotation,round(CASE WHEN proforma <> 0::numeric THEN proforma ELSE proforma END / 24::numeric, 2) as proforma,performed, to_char(completion_date,'dd/mm/yyyy') as completiondate, to_char(cmnsdate,'dd/mm/yyyy') as commencedate from vw_pending_wpr_performance_sailing_report where (completion_date::timestamp without time zone)::date  between to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy')  and sector_id in (select trim(cc) cc from unnest(string_to_array(?, ','))cc)";
	
	/*public final static String getVoyageWiseCost_Proforma ="select v.sector_id,vd.vessel,vd.voyage,to_char(commence_date::timestamp without time zone,'dd/mm/yyyy hh24:mi') as commencedate,to_char(completion_date::timestamp without time zone,'dd/mm/yyyy hh24:mi')  completiondate,round(vd.misc_cost::numeric,2) as misc_cost, "
			+ "round(charter_hire_cost::numeric,2) charter_hire_cost,ro.port_rotation,round(pp.thccost::numeric,2)  as ThcCost,0 as proformaThc,round(vd.ewri::numeric,2) as ewriCost,(round(coalesce(vd.cl,0.0)::numeric,2)+round(coalesce(vd.awrp,0.0)::numeric,2)+round(coalesce(vd.kr,0.0)::numeric,2)+round(coalesce(vd.loh,0.0)::numeric,2)+round(coalesce(vd.cev_cost,0.0)::numeric,2)+round(coalesce(vd.armed_guard_cost,0.0)::numeric,2)+round(coalesce(vd.crew_bonus,0.0)::numeric,2)) "
			+ "as otherExpCost, round((COALESCE(fo_bunker_consumption_cost,'0.0')::numeric+COALESCE(go_bunker_consumption_cost,'0.0')::numeric "
			+ "+COALESCE(gols_bunker_consumption_cost,'0.0')::numeric "
			+ "+COALESCE(fovls_bunker_consumption_cost,'0.0')::numeric),2) as bunkerCost, round(pp.agencyCost::numeric,2) as agencyCost, round(pp.portCost::numeric,2) as portCost ,round(COALESCE(vsl.total_no_voy_days,0.0)::numeric ,2) as rvDays,COALESCE(v.proforma_days,'0.0') as proformaDays,v.chater_hire_cost as proformaCharter, v.total_agency_cost as proformaAgency,v.proforma_port_cost proformaPortcost,round(coalesce(v.misc_cost,0.0)::numeric,2)*2 as proformaMisc, "
			+ "(COALESCE(v.fo_rvbunker_cost,'0.0')::numeric +COALESCE(v.go_rvbunker_cost,'0.0')::numeric+COALESCE(v.vlsfo_rvbunker_cost,'0.0')::numeric "
			+ "+COALESCE(v.lsmgo_rvbunker_cost,'0.0')::numeric) as ProformabunkerCost from  voyage_details vd "
			+ "left join  voyage v on v.voyage_id=vd.voyage "
			+ "left join  vw_voayge_port_rotation ro  on ro.voyage_id=vd.voyage "
			+ "left join view_statement_vsl_particulars  vsl  on vsl.voyage_id=vd.voyage "
			+ "left join (select sum(COALESCE(thccost,0.0)) as thccost,sum(coalesce(agency_charges,0.0)) agencyCost,sum(coalesce(port_tariff,0.0)) portCost,voyage_id from voyage_details_port_performance group by voyage_id)  pp  on pp.voyage_id=vd.voyage "
			+ "where   vd.voyage =? order by completion_date::timestamp without time zone";*/
	
	/*public final static String getVoyageWiseCost_Proforma ="select v.sector_id,vd.vessel,vd.voyage,to_char(commence_date::timestamp without time zone,'dd/mm/yyyy hh24:mi') as commencedate, "
			+ "to_char(completion_date::timestamp without time zone,'dd/mm/yyyy hh24:mi')  completiondate,vd.misc_cost as misc_cost, charter_hire_cost charter_hire_cost,ro.port_rotation, "
			+ "pp.thccost  as ThcCost,round(coalesce(NULLIF(v.thccost,'')::numeric,'0.0')::numeric,2) as proformaThc,round(vd.ewri::numeric,2) as ewriCost, "
			+ "(round(coalesce(vd.cl,0.0)::numeric,2)+round(coalesce(vd.awrp,0.0)::numeric,2)+round(coalesce(vd.kr,0.0)::numeric,2)+round(coalesce(vd.loh,0.0)::numeric,2)+ "
			+ "round(coalesce(vd.cev_cost,0.0)::numeric,2)+round(coalesce(vd.armed_guard_cost,0.0)::numeric,2)+round(coalesce(vd.crew_bonus,0.0)::numeric,2)) as otherExpCost, "
			+ " round((COALESCE(NULLIF(fo_bunker_consumption_cost,'')::numeric,'0.0')::numeric+COALESCE(NULLIF(go_bunker_consumption_cost,'')::numeric,'0.0')::numeric +COALESCE(NULLIF( gols_bunker_consumption_cost,'')::numeric,'0.0')::numeric "
			+ " +COALESCE(NULLIF( fovls_bunker_consumption_cost,'')::numeric,'0.0')::numeric),2) as bunkerCost, round(pp.agencyCost::numeric,2) as agencyCost, round(pp.portCost::numeric,2) as portCost "
			+ " ,round(COALESCE(vsl.total_no_voy_days,0.0)::numeric ,2) as rvDays,COALESCE(NULLIF(v.proforma_days,'')::numeric,'0.0') as proformaDays,v.chater_hire_cost as proformaCharter, "
			+ " v.total_agency_cost as proformaAgency,v.proforma_port_cost proformaPortcost,round(coalesce(v.misc_cost,0.0)::numeric,2) as proformaMisc, (COALESCE(NULLIF(v.fo_rvbunker_cost,'')::numeric,'0.0')::numeric "
			+ "  +COALESCE(NULLIF(v.go_rvbunker_cost,'')::numeric,'0.0')::numeric+COALESCE(NULLIF(v.vlsfo_rvbunker_cost,'')::numeric,'0.0')::numeric +COALESCE(v.lsmgo_rvbunker_cost,'0.0')::numeric) as ProformabunkerCost, "
			+ "  split_part(COALESCE(charterhire_per_day,''::text),'/',1) as charterhire_per_day,round(vlsfo_rate+lsmgo_rate+fo_rate+go_rate,2) as bunker_rate, "
			+ "  COALESCE(rvremarks, ' '::character varying) as rvremarks,COALESCE(charterrateremarks, ' '::character varying) as charterrateremarks, "
			+ "  COALESCE(bunkerrateremarks, ' '::character varying) as bunkerrateremarks, COALESCE(charterremarks, ' '::character varying) as charterremarks, "
			+ "  COALESCE(bunkercostremarks, ' '::character varying) as bunkercostremarks,COALESCE(portcostremarks, ' '::character varying) as portcostremarks, "
			+ "  COALESCE(agencycostremarks, ' '::character varying) as agencycostremarks,COALESCE(thcremarks, ' '::character varying) as thcremarks, "
			+ "  COALESCE(otherexpremarks, ' '::character varying) as otherexpremarks,COALESCE(ewriremarks, ' '::character varying) as ewriremarks, "
			+ "  COALESCE(miscremarks, ' '::character varying) as miscremarks,COALESCE(totalremarks, ' '::character varying) as totalremarks "
			+ "  from  voyage_details vd left join  voyage v on v.voyage_id=vd.voyage "
			+ "  left join  vw_voayge_port_rotation ro  on ro.voyage_id=vd.voyage "
			+ "  left join view_statement_vsl_particulars  vsl  on vsl.voyage_id=vd.voyage "
			+ "  left join  rvc_remarks  remarks on remarks.voyage=vd.voyage "
			+ "  left join (select sum(COALESCE(thccost,0.0)) as thccost,sum(coalesce(agency_charges,0.0)) agencyCost,sum(coalesce(port_tariff,0.0)) portCost,voyage_id "
			+ "  from voyage_details_port_performance group by voyage_id)  pp  on pp.voyage_id=vd.voyage left join get_bunker_rate  on get_bunker_rate.voyage=vd.voyage "
			+ "  where   vd.voyage =? order by completion_date::timestamp without time zone";*/
	
	public final static String getVoyageWiseCost_Proforma = ""
			+ "select v.sector_id,vd.vessel,vd.voyage,to_char(commence_date::timestamp without time zone,'dd/mm/yyyy hh24:mi') as commencedate, "
			+ "			to_char(completion_date::timestamp without time zone,'dd/mm/yyyy hh24:mi')  completiondate,vd.misc_cost as misc_cost, charter_hire_cost charter_hire_cost,ro.port_rotation, "
			+ "			pp.thccost  as ThcCost,round(coalesce(NULLIF(v.thccost,'')::numeric,'0.0')::numeric,2) as proformaThc,pp.ipastevedoring as ipastevedoring,round(coalesce(NULLIF(v.ipastevedoring,'')::numeric,'0.0')::numeric,2) as proformaIPA,round(vd.ewri::numeric,2) as ewriCost, "
			+ "			(round(coalesce(vd.cl,0.0)::numeric,2)+round(coalesce(vd.awrp,0.0)::numeric,2)+round(coalesce(vd.kr,0.0)::numeric,2)+round(coalesce(vd.loh,0.0)::numeric,2) "
			+ "			+round(coalesce(vd.cev_cost,0.0)::numeric,2)+round(coalesce(vd.armed_guard_cost,0.0)::numeric,2)+round(coalesce(vd.crew_bonus,0.0)::numeric,2)) as otherExpCost, "
			+ "			 round((COALESCE(NULLIF(fo_bunker_consumption_cost,'')::numeric,'0.0')::numeric+COALESCE(NULLIF(go_bunker_consumption_cost,'')::numeric,'0.0')::numeric +COALESCE(NULLIF( gols_bunker_consumption_cost,'')::numeric,'0.0')::numeric "
			+ "			 +COALESCE(NULLIF( fovls_bunker_consumption_cost,'')::numeric,'0.0')::numeric),2) as bunkerCost, round(pp.agencyCost::numeric,2) as agencyCost, round(pp.portCost::numeric,2) as portCost "
			+ "			 ,round(COALESCE(vsl.total_no_voy_days,0.0)::numeric ,2) as rvDays,COALESCE(NULLIF(v.proforma_days,'')::numeric,'0.0') as proformaDays,v.chater_hire_cost as proformaCharter, "
			+ "			 v.total_agency_cost as proformaAgency,v.proforma_port_cost proformaPortcost,round(coalesce(v.misc_cost,0.0)::numeric,2) as proformaMisc, (COALESCE(NULLIF(v.fo_rvbunker_cost,'')::numeric,'0.0')::numeric "
			+ "			  +COALESCE(NULLIF(v.go_rvbunker_cost,'')::numeric,'0.0')::numeric+COALESCE(NULLIF(v.vlsfo_rvbunker_cost,'')::numeric,'0.0')::numeric +COALESCE(v.lsmgo_rvbunker_cost,'0.0')::numeric) as ProformabunkerCost, "
			+ "			  split_part(COALESCE(charterhire_per_day,''::text),'/',1) as charterhire_per_day,round(vlsfo_rate+lsmgo_rate+fo_rate+go_rate,2) as bunker_rate, "
			+ "			  COALESCE(rvremarks, ' '::character varying) as rvremarks,COALESCE(charterrateremarks, ' '::character varying) as charterrateremarks, "
			+ "			  COALESCE(bunkerrateremarks, ' '::character varying) as bunkerrateremarks, COALESCE(charterremarks, ' '::character varying) as charterremarks, "
			+ "			  COALESCE(bunkercostremarks, ' '::character varying) as bunkercostremarks,COALESCE(portcostremarks, ' '::character varying) as portcostremarks, "
			+ "			  COALESCE(agencycostremarks, ' '::character varying) as agencycostremarks,COALESCE(thcremarks, ' '::character varying) as thcremarks, COALESCE(tsthcremarks, ' '::character varying) as tsthcremarks, "
			+ "			  COALESCE(otherexpremarks, ' '::character varying) as otherexpremarks,COALESCE(ewriremarks, ' '::character varying) as ewriremarks, "
			+ "			  COALESCE(miscremarks, ' '::character varying) as miscremarks,COALESCE(totalremarks, ' '::character varying) as totalremarks "
			+ "			  from  voyage_details vd left join  voyage v on v.voyage_id=vd.voyage "
			+ "			  left join  vw_voayge_port_rotation ro  on ro.voyage_id=vd.voyage "
			+ "			  left join view_statement_vsl_particulars  vsl  on vsl.voyage_id=vd.voyage "
			+ "			  left join  rvc_remarks  remarks on remarks.voyage=vd.voyage "
			+ "			  left join (select sum(COALESCE(thccost,0.0)) as thccost,sum(COALESCE(ipastevedoringcos,0.0)) as ipastevedoring,sum(coalesce(agency_charges,0.0)) agencyCost,sum(coalesce(port_tariff,0.0)) portCost,voyage_id "
			+ "			  from voyage_details_port_performance group by voyage_id)  pp  on pp.voyage_id=vd.voyage left join get_bunker_rate  on get_bunker_rate.voyage=vd.voyage "
			+ "			  where   vd.voyage =? order by completion_date::timestamp without time zone";
	
//COALESCE(NULLIF(v.proforma_days,'')::numeric,'0.0') as proformaDays
	/*public final static String getVoyageWiseCost_Proforma_NEW = ""
			+ "select v.sector_id,vd.vessel,vd.voyage,to_char(commence_date::timestamp without time zone,'dd/mm/yyyy hh24:mi') as commencedate, "
			+ "			to_char(completion_date::timestamp without time zone,'dd/mm/yyyy hh24:mi')  completiondate,vd.misc_cost as misc_cost, charter_hire_cost charter_hire_cost,ro.port_rotation, "
			+ "			pp.thccost  as ThcCost,round(coalesce(NULLIF(v.thccost,'')::numeric,'0.0')::numeric,2) as proformaThc,pp.ipastevedoring as ipastevedoring,round(coalesce(NULLIF(v.ipastevedoring,'')::numeric,'0.0')::numeric,2) as proformaIPA,round(vd.ewri::numeric,2) as ewriCost, "
			+ "			(round(coalesce(vd.cl,0.0)::numeric,2)+round(coalesce(vd.awrp,0.0)::numeric,2)+round(coalesce(vd.kr,0.0)::numeric,2)+round(coalesce(vd.loh,0.0)::numeric,2) "
			+ "			+round(coalesce(vd.cev_cost,0.0)::numeric,2)+round(coalesce(vd.armed_guard_cost,0.0)::numeric,2)+round(coalesce(vd.crew_bonus,0.0)::numeric,2)) as otherExpCost, "
			+ "			 round((COALESCE(NULLIF(fo_bunker_consumption_cost,'')::numeric,'0.0')::numeric+COALESCE(NULLIF(go_bunker_consumption_cost,'')::numeric,'0.0')::numeric +COALESCE(NULLIF( gols_bunker_consumption_cost,'')::numeric,'0.0')::numeric "
			+ "			 +COALESCE(NULLIF( fovls_bunker_consumption_cost,'')::numeric,'0.0')::numeric),2) as bunkerCost, round(pp.agencyCost::numeric,2) as agencyCost, round(pp.portCost::numeric,2) as portCost "
			+ "			 ,round(COALESCE(vsl.total_no_voy_days,0.0)::numeric ,2) as rvDays, trunc((coalesce(nullif(proforma_days, ''), '0')::NUMERIC * 24 * 60 + coalesce(nullif(proforma_hours, ''), '0')::NUMERIC * 60 + coalesce(nullif(proforma_mins, ''), '0')::numeric) / 1440, 2) AS proformaDays,COALESCE(v.chater_hire_cost,0) as proformaCharter, "
			+ "			 v.total_agency_cost as proformaAgency,v.proforma_port_cost proformaPortcost,round(coalesce(v.misc_cost,0.0)::numeric,2) as proformaMisc, (COALESCE(NULLIF(null_or_empty(v.fo_rvbunker_cost,'0'),'')::numeric,'0.0')::numeric "
			+ "			  +COALESCE(NULLIF(null_or_empty(v.go_rvbunker_cost,'0'),'')::numeric,'0.0')::numeric+COALESCE(NULLIF(null_or_empty(v.vlsfo_rvbunker_cost,'0'),'')::numeric,'0.0')::numeric +COALESCE(NULLIF(null_or_empty(v.lsmgo_rvbunker_cost,'0'),'')::numeric,'0.0')::numeric) as ProformabunkerCost, "
			+ "			  split_part(COALESCE(charterhire_per_day,''::text),'/',1) as charterhire_per_day,round(vlsfo_rate+lsmgo_rate+fo_rate+go_rate,2) as bunker_rate, "
			+ "			  COALESCE(rvremarks, ' '::character varying) as rvremarks,COALESCE(charterrateremarks, ' '::character varying) as charterrateremarks, "
			+ "			  COALESCE(bunkerrateremarks, ' '::character varying) as bunkerrateremarks, COALESCE(charterremarks, ' '::character varying) as charterremarks, "
			+ "			  COALESCE(bunkercostremarks, ' '::character varying) as bunkercostremarks,COALESCE(portcostremarks, ' '::character varying) as portcostremarks, "
			+ "			  COALESCE(agencycostremarks, ' '::character varying) as agencycostremarks,COALESCE(thcremarks, ' '::character varying) as thcremarks, COALESCE(tsthcremarks, ' '::character varying) as tsthcremarks, "
			+ "			  COALESCE(otherexpremarks, ' '::character varying) as otherexpremarks,COALESCE(ewriremarks, ' '::character varying) as ewriremarks, "
			+ "			  COALESCE(miscremarks, ' '::character varying) as miscremarks, COALESCE(ittremarks, ' '::character varying) as ittremarks,"
			+ "           COALESCE(bargingremarks, ' '::character varying) as bargingremarks, COALESCE(lashunlashremarks, ' '::character varying) as lashunlashremarks,"
			+ "           COALESCE(dardanellesremarks, ' '::character varying) as dardanellesremarks, COALESCE(portchangechargeremarks, ' '::character varying) as portchangechargeremarks, "
			+ "           COALESCE(suezcanaltransitchargesremarks, ' '::character varying) as suezcanaltransitchargesremarks, COALESCE(restowcostbudgetedremarks, ' '::character varying) as restowcostbudgetedremarks, "
			+ "			  COALESCE(ittcostbudgetedremarks, ' '::character varying) as ittcostbudgetedremarks, COALESCE(stateagentemptymonitoringremarks, ' '::character varying) as stateagentemptymonitoringremarks, "
			+ "           COALESCE(restowcostremarks, ' '::character varying) as restowcostremarks, COALESCE(reefercostremarks, ' '::character varying) as reefercostremarks, "
			+ "   	  	  COALESCE(hazardoussurchargecostremarks, ' '::character varying) as hazardoussurchargecostremarks, COALESCE(lashingunlashingcostremarks, ' '::character varying) as lashingunlashingcostremarks, "
			+ "			  COALESCE(ittcostremarks, ' '::character varying) as ittcostremarks, COALESCE(othercostremarks, ' '::character varying) as othercostremarks, "
			+ "			  COALESCE(etsemissioneradingschemecostremarks, ' '::character varying) as etsemissioneradingschemecostremarks, COALESCE(agencymonitoringfeecostremarks, ' '::character varying) as agencymonitoringfeecostremarks, COALESCE(totalremarks, ' '::character varying) as totalremarks "
			+ "           from  voyage_details vd left join  voyage v on v.voyage_id=vd.voyage "
			+ "			  left join  fn_voayge_port_rotation(?) ro  on ro.voyage_id=vd.voyage "
			+ "			  left join fn_statement_vsl_particulars(?) vsl  on vsl.voyage_id=vd.voyage "
			+ "			  left join  rvc_remarks  remarks on remarks.voyage=vd.voyage "
			+ "			  left join (select sum(COALESCE(thccost,0.0)) as thccost,sum(COALESCE(ipastevedoringcos,0.0)) as ipastevedoring,sum(coalesce(agency_charges,0.0)) agencyCost,sum(coalesce(port_tariff,0.0)) portCost,voyage_id "
			+ "			  from voyage_details_port_performance group by voyage_id)  pp  on pp.voyage_id=vd.voyage left join get_bunker_rate  on get_bunker_rate.voyage=vd.voyage "
			+ "			  where   vd.voyage =? order by completion_date::timestamp without time zone";*/
	
	public final static String getVoyageWiseCost_Proforma_NEW = " select * from get_voyage_wise_cost_proforma_new(?) ";	
	
	public final static String getConsumptionCost ="select COALESCE(fo_bunker_consumption_cost,'0') fo_bunker_consumption_cost,  COALESCE(gols_bunker_consumption_cost,'0')  gols_bunker_consumption_cost, "
	+ "COALESCE(go_bunker_consumption_cost,'0') go_bunker_consumption_cost ,COALESCE(fovls_bunker_consumption_cost,'0') fovls_bunker_consumption_cost from voyage_details  where  voyage=?";

	public final static String sgetRVDaysValues = 
			"WITH a "
					+ "AS ( "
					+ "SELECT coalesce(nullif(proforma_days, ''), '0')::NUMERIC * 24 * 60 + coalesce(nullif(proforma_hours, ''), '0')::NUMERIC * 60 + coalesce(nullif(proforma_mins, ''), '0')::NUMERIC AS voy_profroma "
					+ ",round(coalesce(SUM(STAY_HRS), '0') * 60 + coalesce(SUM(STEAMING_HOUR), '0') * 60 + coalesce(sum(STEAMING_MIN), '0') + coalesce(SUM(STAY_HRS_CON), '0') * 60 + coalesce(sum(stay_min), '0') + coalesce(SUM(STEAMING_CONT_HOUR), '0') * 60 + coalesce(sum(STEAMING_CONT_MIN), '0')) AS proforma_voy_days "
					+ ",coalesce(NOOFDAYS, '0') AS OFFDAYS "
					+ ",coalesce(WEEKS, '0') || ' Weeks ' || coalesce(DAYS, '0') || ' Days ' || coalesce(HOURS, '0') || ' Hours ' || coalesce(MINUTES, '0') || ' Minutes ' AS offhiretime "
					+ ",v.voyage_id "
					+ "FROM voyage v "
					+ "LEFT JOIN VOYAGE_PORT VP ON v.voyage_id = vp.voyage_id "
					+ "LEFT JOIN VIEW_VOY_OFF_DAYS U ON V.VOYAGE_ID = U.VOYAGE_ID "
					+ "LEFT JOIN OFF_HIRE_TIME o ON V.VOYAGE_ID = o.voyage_id "
					+ "WHERE v.VOYAGE_ID = ?  and is_next_voyage='N' "
					+ "GROUP BY NOOFDAYS "
					+ ",v.voyage_id "
					+ ",WEEKS "
					+ ",DAYS "
					+ ",HOURS "
					+ ",MINUTES "
					+ ",proforma_days "
					+ ",proforma_hours "
					+ ",proforma_mins "
					+ "ORDER BY v.voyage_id "
					+ ") "
					+ ",b AS ( "
					+ "SELECT CASE "
					+ "WHEN voy_profroma::NUMERIC <> 0 "
					+ "	THEN voy_profroma "
					+ "ELSE proforma_voy_days "
					+ "END AS proforma_voy_days "
					+ ",OFFDAYS "
					+ ",offhiretime "
					+ ",a.voyage_id "
					+ "FROM a"
					+ ") "
					+ "SELECT fun_days_hrs_min(proforma_voy_days::INT) AS proforma_voy_days "
					+ ",trunc(proforma_voy_days / 1440, 2) AS totalproformaVoyDays "
					+ ",OFFDAYS "
					+ ",offhiretime "
					+ ",voyage_id "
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
			
			"with a as ( "
			+ " select U.voyage_id voyage_id,ACTUAL_CHARTER_AMT,charter_hire_amount as full_charter_hire_amount,PROFORMA_CHARTER_COST,coalesce(Y.NOOFDAYS,'0') AS OFFDAYS ,jv_charter_hire_amount,add_commision "
			+ "  from VIEW_CHARTER_HIRE_MASTER_NEW u left outer join  VIEW_VOY_OFF_DAYS Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=?  limit 1 "
			+ " ),b as ( "
			+ " select  distinct U.voyage_id voyage_id,  round(coalesce((select sum(fullcharter_hire_amt) from calc_off_hire(U.VOYAGE_ID)),'0'),2) as off_hire_charter_amount, "
			+ "  off_hire_total_fo_rate, off_hire_total_do_rate,off_hire_total_bunkerclaim "
			+ "		    from view_charter_hire_master_new u left outer join  (select voyage_id, sum(coalesce(off_hire_total_fo_rate,'0')) as off_hire_total_fo_rate,sum(coalesce(off_hire_total_do_rate,'0')) as off_hire_total_do_rate,sum(coalesce(off_hire_total_bunkerclaim,'0')) as off_hire_total_bunkerclaim from VIEW_VOY_OFF_DAYS group by voyage_id) Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=? group by U.voyage_id, off_hire_total_fo_rate,off_hire_total_do_rate,off_hire_total_bunkerclaim "
			+ " ) "
			+ " select a.voyage_id as voyage_id,ACTUAL_CHARTER_AMT,full_charter_hire_amount,PROFORMA_CHARTER_COST,OFFDAYS,jv_charter_hire_amount,off_hire_charter_amount, "
			+ " coalesce(off_hire_total_fo_rate,0.0) as off_hire_total_fo_rate,coalesce(off_hire_total_do_rate,0.0) as off_hire_total_do_rate,coalesce(off_hire_total_bunkerclaim,0.0) as off_hire_total_bunkerclaim,add_commision,round((PROFORMA_CHARTER_COST-full_charter_hire_amount),2) diff from a,b where a.voyage_id=b.voyage_id";


//	public final static String getCharterAmt_NEW = "with a as ( "
//			+ " select U.voyage_id voyage_id,ACTUAL_CHARTER_AMT,charter_hire_amount as full_charter_hire_amount,PROFORMA_CHARTER_COST,coalesce(Y.NOOFDAYS,'0') AS OFFDAYS ,jv_charter_hire_amount,add_commision "
//			+ "  from fn_CHARTER_HIRE_MASTER_NEW(?) u left outer join  VIEW_VOY_OFF_DAYS Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=?  limit 1 "
//			+ " ),b as ( "
//			+ " select  distinct U.voyage_id voyage_id,  round(coalesce((select sum(fullcharter_hire_amt) from calc_off_hire(U.VOYAGE_ID)),'0'),2) as off_hire_charter_amount, "
//			+ "  off_hire_total_fo_rate, off_hire_total_do_rate,off_hire_total_bunkerclaim "
//			+ "		    from fn_CHARTER_HIRE_MASTER_NEW(?) u left outer join  (select voyage_id, sum(coalesce(off_hire_total_fo_rate,'0')) as off_hire_total_fo_rate,sum(coalesce(off_hire_total_do_rate,'0')) as off_hire_total_do_rate,sum(coalesce(off_hire_total_bunkerclaim,'0')) as off_hire_total_bunkerclaim from VIEW_VOY_OFF_DAYS group by voyage_id) Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=? group by U.voyage_id, off_hire_total_fo_rate,off_hire_total_do_rate,off_hire_total_bunkerclaim "
//			+ " ) "
//			+ " select a.voyage_id as voyage_id,ACTUAL_CHARTER_AMT,full_charter_hire_amount,PROFORMA_CHARTER_COST,OFFDAYS,jv_charter_hire_amount,off_hire_charter_amount, "
//			+ " coalesce(off_hire_total_fo_rate,0.0) as off_hire_total_fo_rate,coalesce(off_hire_total_do_rate,0.0) as off_hire_total_do_rate,coalesce(off_hire_total_bunkerclaim,0.0) as off_hire_total_bunkerclaim,add_commision,round((PROFORMA_CHARTER_COST-full_charter_hire_amount),2) diff from a,b where a.voyage_id=b.voyage_id";
	
	public final static String getCharterAmt_NEW = "with a as ( "
			+ " select U.voyage_id voyage_id,ACTUAL_CHARTER_AMT,charter_hire_amount as full_charter_hire_amount,PROFORMA_CHARTER_COST,coalesce(Y.NOOFDAYS,'0') AS OFFDAYS ,jv_charter_hire_amount,add_commision "
			+ "  from fn_CHARTER_HIRE_MASTER_NEW(?) u left outer join  VIEW_VOY_OFF_DAYS Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=?  limit 1 "
			+ " ),b as ( "
			+ " select  distinct U.voyage_id voyage_id,  round(coalesce((select sum(fullcharter_hire_amt) from calc_off_hire(U.VOYAGE_ID)),'0'),2) as off_hire_charter_amount, "
			+ "  off_hire_total_fo_rate, off_hire_total_do_rate,off_hire_total_bunkerclaim,off_hire_total_fo_vls_rate,off_hire_total_do_ls_rate "
			+ "		    from fn_CHARTER_HIRE_MASTER_NEW(?) u left outer join  (select voyage_id, sum(coalesce(off_hire_total_fo_rate,'0')) as off_hire_total_fo_rate,sum(coalesce(off_hire_total_do_rate,'0')) as off_hire_total_do_rate,sum(coalesce(off_hire_total_bunkerclaim,'0')) as off_hire_total_bunkerclaim,sum(coalesce(off_hire_total_fo_vls_rate,'0')) as off_hire_total_fo_vls_rate,sum(coalesce(off_hire_total_do_ls_rate,'0')) as off_hire_total_do_ls_rate from VIEW_VOY_OFF_DAYS group by voyage_id) Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=? group by U.voyage_id, off_hire_total_fo_rate,off_hire_total_do_rate,off_hire_total_bunkerclaim,off_hire_total_fo_vls_rate,off_hire_total_do_ls_rate "
			+ " ) "
			+ " select a.voyage_id as voyage_id,ACTUAL_CHARTER_AMT,full_charter_hire_amount,PROFORMA_CHARTER_COST,OFFDAYS,jv_charter_hire_amount,off_hire_charter_amount, "
			+ " coalesce(off_hire_total_fo_rate,0.0) as off_hire_total_fo_rate,coalesce(off_hire_total_do_rate,0.0) as off_hire_total_do_rate,coalesce(off_hire_total_fo_vls_rate,0.0) as off_hire_total_fo_vls_rate,coalesce(off_hire_total_do_ls_rate,0.0) as off_hire_total_do_ls_rate,coalesce(off_hire_total_bunkerclaim,0.0) as off_hire_total_bunkerclaim,add_commision,round((PROFORMA_CHARTER_COST-full_charter_hire_amount),2) diff from a,b where a.voyage_id=b.voyage_id";

	//public final static String getCharterAmtForCellComments ="  SELECT row_number() over (ORDER BY voyage_id) as srno, voyage_id, to_char(voy_from_dt,'dd/MM/yyyy HH24:mi') fromDate, to_char(voy_to_dt,'dd/MM/yyyy HH24:mi') to_date, charter_hire_amount , fullcharter_hire_amt, days FROM vw_chrtrhire_cost_split  where voyage_id= ? ";

	public final static String getCharterAmtForCellCommentsCHJV ="  SELECT row_number() over (ORDER BY voyage_id) as srno, voyage_id, to_char(voy_from_dt,'dd/MM/yyyy HH24:mi') fromDate, to_char(voy_to_dt,'dd/MM/yyyy HH24:mi') to_date, charter_hire_amount , fullcharter_hire_amt, days FROM vw_chrtrhire_cost_split_Ch_Jv  where voyage_id= ? ";

	public final static String getCharterAmtForCellCommentsCHJV_NEW ="  SELECT row_number() over (ORDER BY voyage_id) as srno, voyage_id, to_char(voy_from_dt,'dd/MM/yyyy HH24:mi') fromDate, to_char(voy_to_dt,'dd/MM/yyyy HH24:mi') to_date, charter_hire_amount , fullcharter_hire_amt, days FROM fn_chrtrhire_cost_split_Ch_Jv(?) ";

	public final static String getCharterdiffDate = //" select coalesce(COMMENCE_DATE- COMPLETION_DATE,'0')  as noOfDaysdiff from( select (select COMPLETION_DATE  from VIEW_VOY_COMMENCE_COMPLE_DT where voyage_id =(select PRE_VOYAGE  from voyage where voyage_id= ?)) as COMPLETION_DATE,(select COMMENCE_DATE   from VIEW_VOY_COMMENCE_COMPLE_DT where voyage_id = ? ) COMMENCE_DATE  ) t ";

			 " select coalesce(date_part('epoch'::text, COMMENCE_DATE - COMPLETION_DATE) / 86400::double precision,'0') AS noOfDaysdiff from( select (select COMPLETION_DATE  from VIEW_VOY_COMMENCE_COMPLE_DT where voyage_id =(select PRE_VOYAGE  from voyage where voyage_id= ?)) as COMPLETION_DATE,(select COMMENCE_DATE   from VIEW_VOY_COMMENCE_COMPLE_DT where voyage_id = ? ) COMMENCE_DATE  ) t ";
	
	/*public final static String CheckVslOPtrForOnhire	= 
			" select count(*) as cnt from ( "
					 + "select ( "
					 + "	select case when vessel_optr in ('XCL','XPF') then 'XCL' when vessel_optr in ('OEL','TWF') then 'OEL' else coalesce(vessel_optr,'-') end as vessel_optr from "
					 + "	voyage where voyage_id  in 	(select  pre_voyage from voyage  where voyage_id= ? )) as pre_voy_vsl_optr, "
					 + "(select case when vessel_optr in ('XCL','XPF') then 'XCL' when vessel_optr in ('OEL','TWF') then 'OEL' else coalesce(vessel_optr,'-') end as vessel_optr from voyage "
					 + "where voyage_id = ? ) as  voy_vsl_optr "
					 + "	 	) t where pre_voy_vsl_optr=voy_vsl_optr";*/
	
	
	
	public final static String CheckVslOPtrForOnhire=	""
			+ "select count(*) as cnt from ( "
			+ "					select ( "
			+ "						select case when vessel_optr in ('XCL','XPF') then 'XCL' when vessel_optr in ('OEL','TWF','UFZ') then 'OEL' else coalesce(vessel_optr,'-') end as vessel_optr from "
			+ "						voyage where voyage_id  in 	(select  pre_voyage from voyage  where voyage_id=?)) as pre_voy_vsl_optr, "
			+ "					(select case when vessel_optr in ('XCL','XPF') then 'XCL' when vessel_optr in ('OEL','TWF','UFZ') then 'OEL' else coalesce(vessel_optr,'-') end as vessel_optr from voyage "
			+ "					where voyage_id = ? ) as  voy_vsl_optr "
			+ "						 	) t where pre_voy_vsl_optr=voy_vsl_optr;";
	
	
			
			/*" select count(*) as cnt from ( "+
		"	select (select coalesce(vessel_optr,'-') as vessel_optr from voyage where voyage_id  in (select  pre_voyage from voyage  where voyage_id= ?)) as pre_voy_vsl_optr, "+ 
		"	(select coalesce(vessel_optr,'-') as vessel_optr from voyage where voyage_id = ? ) as  voy_vsl_optr  "+
		"	) t where pre_voy_vsl_optr=voy_vsl_optr ";*/
	
	public final static String CheckvoyageInOnhire	=  " select count(*) as cnt from on_hire where voyage_id =? ";
	
	public final static String CheckvoyageInoffhire	= "select count(*) as cnt from off_hire  where voyage_id =?";
	
	
	public final static String getCharterCompComm = "  select (select to_char(COMPLETION_DATE,'dd/mm/yyyy')  from VIEW_VOY_COMMENCE_COMPLE_DT where voyage_id = (select PRE_VOYAGE  from voyage where voyage_id=?)) COMPLETION_DATE , (select to_char(COMMENCE_DATE,'dd/mm/yyyy')    from VIEW_VOY_COMMENCE_COMPLE_DT where voyage_id = ? ) COMMENCE_DATE   ";

	public final static String getonHireFOvalue =  " select VOYAGE_ID,ONHIRE_FO_QTY,FROM_FO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where voyage_id= ? ";
	
	public final static String getonHireFOLSvalue =  " select VOYAGE_ID,coalesce(lsfo_qty,0) ONHIRE_FO_QTY,coalesce(lsfo_rate,0) FROM_FO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where voyage_id= ? ";

	public final static String getonHireFOHSvalue =  " select VOYAGE_ID,coalesce(hsfo_qty,0) ONHIRE_FO_QTY,coalesce(hsfo_rate,0) FROM_FO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where voyage_id= ? ";

	public final static String getonHireFOVLSvalue =  " select VOYAGE_ID,coalesce(vlsfo_qty,0) ONHIRE_FO_QTY,coalesce(vlsfo_rate,0) FROM_FO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where voyage_id= ? ";
 
	public final static String getonHireGOvalue = "  select VOYAGE_ID,ONHIRE_DO_QTY,FROM_DO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where voyage_id= ? ";
	
	public final static String getonHireGOLsvalue = "  select VOYAGE_ID,coalesce(lsmgo_qty,0) ONHIRE_DO_QTY,coalesce(lsmgo_rate,0) FROM_DO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where voyage_id= ? ";

			//" select * from (SELECT  split_part(VOYAGE_ID, '-', 1)  vessel,VOYAGE_ID,ONHIRE_DO_QTY,FROM_DO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where trunc(ON_HIRE_FROM) between to_date(?,'dd/mm/yyyy') and to_date(?,'dd/mm/yyyy')  and   split_part(VOYAGE_ID, '-', 1)  =? order by CREATED_DT desc) t  limit 1 ";

	public final static String getonHireFOvalueLatest = " select * from (SELECT  split_part(VOYAGE_ID, '-', 1) vessel,VOYAGE_ID,ONHIRE_FO_QTY,FROM_FO,ON_HIRE_FROM,ON_HIRE_TO,date_part('EPOCH'::text, now() - ON_HIRE_FROM)::numeric / 86400.00 AS days FROM  on_hire left join voyage using(voyage_id) where     split_part(VOYAGE_ID, '-', 1) =?  and  sector_id= (select sector_id from voyage where voyage_id=?)  order by CREATED_DT desc) t limit 1 ";

	public final static String getonHireGOvalueLatest = " select * from (SELECT  split_part(VOYAGE_ID, '-', 1)  vessel,VOYAGE_ID,ONHIRE_DO_QTY,FROM_DO,ON_HIRE_FROM,ON_HIRE_TO,date_part('EPOCH'::text, now() - ON_HIRE_FROM)::numeric / 86400.00 AS days FROM  on_hire  left join voyage using(voyage_id) where   split_part(VOYAGE_ID, '-', 1)  =?  and  sector_id= (select sector_id from voyage where voyage_id=?)  order by CREATED_DT desc) t limit 1 ";

	//public final static String sgetCharterOperationalValues = " SELECT HIRE_CHARGE,CHARGE_USD,LIABLTY_USD,AWRP_USD,EWRI_USD,KR_USD,LOH_USD,ARMED_GUARDS_USD,CEV_CHARGES_USD, NOOFDAYS, OFFDAYS , CHATER_HIRE_COST, MISC_COST,VOYAGE_ID FROM view_charter_operational  where VOYAGE_ID= ? ";

	//public final static String sgetCharterOperationalValues = " select coalesce(amt,'0') as amt,allocation_type_code from vw_get_insurance_amt(?,?) ";
			//" select coalesce(AMOUNT,'0') as amt,allocation_type_code from view_insurance where VOYAGE_ID=? and TYPE=? ";

//	public final static String sgetbunkerCostStockValues = " select distinct FOCONS,DOCON,FORATE,DORATE,CLOSING_STOCK_FO,CLOSING_STOCK_GO,OPEN_FO,OPEN_GO,FOSUPLY,GOSUPLY,FO_RVBUNKER_COST, GO_RVBUNKER_COST, off_hire_fo,off_hire_Do,vesselreturned,off_hire_fo_rate,off_hire_do_rate,VOYAGE_ID from   (select  case when vesselreturned='Y' then (coalesce(VIEW_ROB_DTL1_TEST1.QUANTITY,'0')+coalesce(VIEW_ROB_DTL1.ROB_RECIEVED_QTY,'0'))-coalesce(total_fo,'0') else (coalesce(VIEW_ROB_DTL1_TEST1.QUANTITY,'0')+coalesce(VIEW_ROB_DTL1.ROB_RECIEVED_QTY,'0'))-coalesce(VIEW_BUNKERCLOSING_FO_NEW.NEXT_QTY,'0') end as FOCONS,  case when vesselreturned='Y' then (coalesce(VIEW_ROB_DTL2.ROB_RECIEVED_QTY,'0')+coalesce(VIEW_ROB_DTL2_TEST2.QUANTITY,'0'))-coalesce(total_do,'0') else   (coalesce(VIEW_ROB_DTL2.ROB_RECIEVED_QTY,'0')+coalesce(VIEW_ROB_DTL2_TEST2.QUANTITY,'0'))-coalesce(VIEW_BUNKERCLOSING_GO_NEW.NEXT_QTY,'0') end as DOCON,   coalesce(VIEW_BUNKERFO_RATE_SCH.FORATE,'0') AS FORATE,coalesce(VIEW_BUNKERGO_RATE_SCH.DORATE,'0') AS DORATE ,   case when vesselreturned='Y' then coalesce(total_fo,'0') else coalesce(VIEW_BUNKERCLOSING_FO_NEW.NEXT_QTY,'0') end as CLOSING_STOCK_FO, case when vesselreturned='Y' then coalesce(total_do,'0') else coalesce(VIEW_BUNKERCLOSING_GO_NEW.NEXT_QTY,'0') end as CLOSING_STOCK_GO,   coalesce(VIEW_ROB_DTL1_TEST1.QUANTITY,'0') as OPEN_FO, coalesce(VIEW_ROB_DTL2_TEST2.QUANTITY,'0') as OPEN_GO, coalesce(VIEW_ROB_DTL1.ROB_RECIEVED_QTY,'0') as FOSUPLY,    coalesce(VIEW_ROB_DTL2.ROB_RECIEVED_QTY,'0') as GOSUPLY,coalesce(FO_RVBUNKER_COST,'0') as FO_RVBUNKER_COST,coalesce(GO_RVBUNKER_COST,'0') as GO_RVBUNKER_COST ,coalesce(TOTAL_FO,'0') as off_hire_fo,coalesce(TOTAL_DO,'0') as off_hire_Do,coalesce(vesselreturned,'-') as vesselreturned, coalesce(off_hire_fo_rate,'0') as off_hire_fo_rate,coalesce(off_hire_do_rate,'0') as off_hire_do_rate, V.VOYAGE_ID     from (((((((((VIEW_VOY_COST_NEW  v left outer join VIEW_ROB_DTL1_TEST1 on V.VOYAGE_ID=VIEW_ROB_DTL1_TEST1.VOYAGE_ID)    left outer join VIEW_ROB_DTL1 on V.VOYAGE_ID= VIEW_ROB_DTL1.VOYAGE_NO)    left outer join VIEW_BUNKERCLOSING_FO_NEW ON V.VOYAGE_ID=VIEW_BUNKERCLOSING_FO_NEW.PRE_VOYAGE)    left outer join VIEW_ROB_DTL2 ON V.VOYAGE_ID=VIEW_ROB_DTL2.VOYAGE_NO)     left outer join VIEW_ROB_DTL2_TEST2 ON V.VOYAGE_ID=VIEW_ROB_DTL2_TEST2.VOYAGE_ID)       left outer join VIEW_BUNKERCLOSING_GO_NEW  ON V.VOYAGE_ID=VIEW_BUNKERCLOSING_GO_NEW.PRE_VOYAGE )     left outer join  VIEW_BUNKERFO_RATE_SCH ON V.VOYAGE_ID= VIEW_BUNKERFO_RATE_SCH.VOYAGE_ID)     left outer join VIEW_BUNKERGO_RATE_SCH ON V.VOYAGE_ID=VIEW_BUNKERGO_RATE_SCH.VOYAGE_ID)    left outer join VIEW_VOY_OFF_DAYS ON V.VOYAGE_ID=VIEW_VOY_OFF_DAYS.VOYAGE_ID)   WHERE V.VOYAGE_ID = ? ) t ";

	public final static String sgetCharterOperationalValues = " select voyage_id,amt,allocation_type_code from vw_get_insurance_amt(?,?)    ";

	public final static String sgetCharterOperationalValuesProforma= " select voyage_id,amt,allocation_type_code from vw_get_insurance_amt_proforma(?,?)    ";

	// Row-level breakup of vw_get_insurance_amt (hover comment on the EWRI Actuals cell). Read-only, does not affect any amount.
	public final static String sgetInsuranceBreakup = " select allocation_type_code,charter_hire_amount,voy_commence_dt,voy_completion_dt,voy_from_dt,voy_to_dt,days,fullcharter_hire_amt from vw_get_insurance_amt_breakup(?,?) ";
	
	public final static String sgetbunkerCostStockValues = "  select * from vw_get_bunker_stock_values(?) ";
			
			/*
			" select distinct FOCONS,DOCON,FORATE,DORATE,CLOSING_STOCK_FO,CLOSING_STOCK_GO,OPEN_FO,OPEN_GO,FOSUPLY,GOSUPLY,FO_RVBUNKER_COST, GO_RVBUNKER_COST, " 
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
 */

	/*public final static String sgetPortPerformanceNCostOFH = "select * from "
			+ "(select distinct vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR , "
			+ "coalesce(to_char(vah.BERTHED,'dd/mm/yyyy hh24:mi:ss'),'')  as BERTHED , "
			+ "coalesce(to_char(VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss'),'')  as VESSEL_SAILED, "
			+ "coalesce(to_char(vdh.unberthed,'dd/mm/yyyy hh24:mi:ss'),'')  as unberthed , "
			+ "coalesce(to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi:ss'),'')  as pob , "
			+ "coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(coalesce(vdh.MIS_COST,'0') + coalesce(ofh.misc_cost,'0'),0) as MIS_COST, "
			+ "coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(coalesce(vdh.MIS_COST,'0')+ coalesce(ofh.misc_cost,'0'),'0') "
			+ "+case when FROM_PORT_ID is not null and FROM_PORT_ID <> 'PSA' then  coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty)) as thccost "
			+ "from cal_thc_cost_optz(vp.VOYAGE_ID,case when (select count(port) from thc_at_uqr_cost   where port =from_PORT_id)>0 then from_PORT_id else '' end,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) when FROM_PORT_ID is not null and FROM_PORT_ID= 'PSA' then  coalesce((select sum(coalesce(cost,0) ) as thccost "
			+ "from cal_thc_cost_psa_PHC_new(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) else 0 end  ,'0') as total1 , "
			+ "+case when FROM_PORT_ID is not null then coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty)) as thccost "
			+ "from cal_thc_cost_optz(vp.VOYAGE_ID,case when (select count(port) from thc_at_uqr_cost   where port =from_PORT_id)>0 then from_PORT_id else '' end,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) else 0 end,'0') as total1 , "
			+ "coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "export_moves+discharge_moves   AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF, "
			+ "coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF ,(select status from thc_status(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text)) as thc_status, "
			+ "  "
			+ "case when FROM_PORT_ID is not null and FROM_PORT_ID <> 'PSA' then  coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty)) as thccost "
			+ "from cal_thc_cost_optz(vp.VOYAGE_ID,case when (select count(port) from thc_at_uqr_cost   where port =from_PORT_id)>0 then from_PORT_id else '' end,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) when FROM_PORT_ID is not null and FROM_PORT_ID= 'PSA' then  coalesce((select sum(coalesce(cost,0) ) as thccost "
			+ "from cal_thc_cost_psa_PHC_new(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) else 0 end  as thccost  ,"
			+ "case when FROM_PORT_ID is not null then coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty)) as thccost "
			+ "from cal_thc_cost_optz(vp.VOYAGE_ID,case when (select count(port) from thc_at_uqr_cost   where port =from_PORT_id)>0 then from_PORT_id else '' end,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) else 0 end  as thccost, "
			+ "0 as tsthc, (select round(bcAmountOpr,2) as ipaStevedoringcost from get_ipa_stevedoring_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text) order by  tcAmountOpr desc limit 1) as  ipaStevedoringcos  "
			+ "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "left outer join  vw_loading_moves(?) r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer and vesselreturned='Y' "
			+ "left outer join (select voyage_code as voyage_id,port_seq as portseq, port_code as port, coalesce(sum(credit),0) tsthc from general_ledger where account_head ='20050017'  group by voyage_code,port_seq , port_code having coalesce(sum(credit),0) > 0) ts "
			+ "on  vp.voyage_id=ts.voyage_id and vp.PORT_SEQUENCE :: integer=nullif(ts.portseq, '') :: integer "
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
			+ "coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(coalesce(vdh.MIS_COST,'0')+ coalesce(ofh.misc_cost,'0'),'0') "
			+ "+case when FROM_PORT_ID is not null and FROM_PORT_ID <> 'PSA' then  coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty)) as thccost "
			+ "from cal_thc_cost_optz(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) when FROM_PORT_ID is not null and FROM_PORT_ID= 'PSA' then  coalesce((select sum(coalesce(cost,0) ) as thccost "
			+ "from cal_thc_cost_psa_PHC_new(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) else 0 end  ,'0') as total1 , "
			+ "+case when FROM_PORT_ID is not null then coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty)) as thccost "
			+ "from cal_thc_cost_optz(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) else 0 end  ,'0') as total1 , "
			+ "coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "export_moves+discharge_moves   AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF, "
			+ "coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF ,(select status from thc_status(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text)) as thc_status, "
			+ "case when FROM_PORT_ID is not null then  coalesce((select(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty)) as thccost "
			+ "from cal_thc_cost_optz(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  as thccost  ,0 as tsthc,(select round(bcAmountOpr,2) as ipaStevedoringcost from get_ipa_stevedoring_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text) order by  tcAmountOpr desc limit 1) as  ipaStevedoringcos  "
			+ "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "left outer join  vw_loading_moves(?) r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer and vesselreturned='Y' "
			+ "left outer join (select voyage_code as voyage_id,port_seq as portseq, port_code as port, coalesce(sum(credit),0) tsthc from general_ledger where account_head ='20050017'  group by voyage_code,port_seq , port_code having coalesce(sum(credit),0) > 0) ts "
			+ "on  vp.voyage_id=ts.voyage_id and vp.PORT_SEQUENCE :: integer=nullif(ts.portseq, '') :: integer "
			+ "WHERE  vp.voyage_id= ?  and vp.IS_NEXT_VOYAGE ='Y' order by  voyage_id, PORT_SEQUENCE asc limit 1 "
			+ ") t "
			+ ")t1	  order by  voyage_id, PORT_SEQUENCE asc;";*/
	
	public final static String sgetPortPerformanceNCostOFH = " select * from get_port_performance_cost_offhire(?) ";
	
	//public final static String GET_PORT_PERFORMANCE_STORED_VALUE = "select * from voyage_details_port_performance  where voyage_id =? order by port_sequence asc";
	
	public final static String GET_PORT_PERFORMANCE_STORED_VALUE = " select VDPP.*,case when AMB.totaltues is not null then AMB.totaltues else 0 end tues, "
			+ " ITT.total_tues AS totalTues, BGF.barging_fees as bargingFees, LUF.lash_unlash_moves as lashUnlashMoves, DDF.dardanelles_amount as dardanellesAmount, "
			+ " PCC.port_change_charge_count as portChangeChargeAmount, COALESCE(SAEM.state_agent_empty_monitoring_count,0) as stateAgentEmptyMonitoringAmount from voyage_details_port_performance VDPP "  
			+ " LEFT JOIN msa_agency_montoring_fee_voyage_wise(VDPP.voyage_id) AMB ON AMB.voyage = VDPP.voyage_id AND AMB.PORT = VDPP.FROM_PORT_ID "  
			+ " AND AMB.PORTSEQ::BIGINT = VDPP.PORT_SEQUENCE LEFT JOIN fn_itt_total_counts_rvc(VDPP.voyage_id) ITT ON ITT.voyage_id = VDPP.voyage_id "
			+ " AND ITT.PORT = VDPP.FROM_PORT_ID AND ITT.PORT_SEQUENCE = VDPP.PORT_SEQUENCE "
			+ " LEFT JOIN fn_barging_fee_count_rvc(VDPP.voyage_id) BGF ON BGF.voyage_id = VDPP.voyage_id AND BGF.PORT = VDPP.FROM_PORT_ID " 
			+ " AND BGF.PORT_SEQUENCE = VDPP.PORT_SEQUENCE "
			+ " LEFT JOIN lash_unlash_total_counts_rvc(VDPP.voyage_id) LUF ON LUF.voyage_id = VDPP.voyage_id AND LUF.PORT = VDPP.FROM_PORT_ID " 
			+ " AND LUF.PORT_SEQUENCE = VDPP.PORT_SEQUENCE "  
			+ " LEFT JOIN dardanelles_counts_rvc(VDPP.voyage_id) DDF ON DDF.voyage_id = VDPP.voyage_id AND DDF.PORT = VDPP.FROM_PORT_ID  " 
			+ " AND DDF.PORT_SEQUENCE = VDPP.PORT_SEQUENCE "  
			+ " LEFT JOIN port_change_charge_total_counts_rvc(VDPP.voyage_id) PCC ON PCC.voyage_id = VDPP.voyage_id AND PCC.PORT = VDPP.FROM_PORT_ID "  
			+ " AND PCC.PORT_SEQUENCE = VDPP.PORT_SEQUENCE " 
			+ " LEFT JOIN state_agent_empty_monitoring_counts_rvc(VDPP.voyage_id) SAEM ON SAEM.voyage_id = VDPP.voyage_id AND SAEM.PORT = VDPP.FROM_PORT_ID " 
			+ " AND SAEM.PORT_SEQUENCE = VDPP.PORT_SEQUENCE where VDPP.voyage_id = ? order by VDPP.port_sequence asc ";			
	
	/*public static final String sgetPortPerformanceNCost = "select * from "
			+ "(select distinct vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR , "
			+ "coalesce(to_char(vah.BERTHED,'dd/mm/yyyy hh24:mi:ss'),'')  as BERTHED , "
			+ "coalesce(to_char(VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss'),'')  as VESSEL_SAILED, "
			+ "coalesce(to_char(vdh.unberthed,'dd/mm/yyyy hh24:mi:ss'),'')  as unberthed , "
			+ "coalesce(to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi:ss'),'')  as pob , "
			+ "coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(coalesce(vdh.MIS_COST,'0') + coalesce(ofh.misc_cost,'0'),0) as MIS_COST, "
			+ "coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(coalesce(vdh.MIS_COST,'0')+ coalesce(ofh.misc_cost,'0'),'0') "
			+ "+case when FROM_PORT_ID is not null and FROM_PORT_ID <> 'PSA' then  coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty)) as thccost "
			+ "from cal_thc_cost_optz(vp.VOYAGE_ID,case when (select count(port) from thc_at_uqr_cost   where port =from_PORT_id)>0 then from_PORT_id else '' end,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) when FROM_PORT_ID is not null and FROM_PORT_ID = 'PSA' then  coalesce((select sum(coalesce(cost,0)) as thccost "
			+ "from cal_thc_cost_psa_PHC_new(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) else 0 end   ,'0') as total1 , "
			+ "+case when FROM_PORT_ID is not null then coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty)) as thccost "
			+ "from cal_thc_cost_optz(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) else 0 end  ,'0') as total1 , "
			+ "coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "export_moves+discharge_moves   AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF, "
			+ "coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF ,(select status from thc_status(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text)) as thc_status, "
			+ "case when FROM_PORT_ID is not null and FROM_PORT_ID <> 'PSA' then  coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty)) as thccost "
			+ "from cal_thc_cost_optz(vp.VOYAGE_ID,case when (select count(port) from thc_at_uqr_cost   where port =from_PORT_id)>0 then from_PORT_id else '' end,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) when FROM_PORT_ID is not null and FROM_PORT_ID = 'PSA' then  coalesce((select sum(coalesce(cost,0)) as thccost "
			+ "from cal_thc_cost_psa_PHC_new(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) else 0 end  as thccost  ,"
			+ "case when FROM_PORT_ID is not null then coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty)) as thccost "
			+ "from cal_thc_cost_optz(vp.VOYAGE_ID,case when (select count(port) from thc_at_uqr_cost   where port =from_PORT_id)>0 then from_PORT_id else '' end,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0) else 0 end  as thccost, "
			+ "0 as tsthc, (select round(bcAmountOpr,2) as ipaStevedoringcost from get_ipa_stevedoring_cost(vp.voyage_id,FROM_PORT_ID,vp.PORT_SEQUENCE::text) order by  tcAmountOpr desc limit 1) as  ipaStevedoringcos "
			+ "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "left outer join  vw_loading_moves(?) r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "left outer join VIEW_PORT_AGENCY_COST vv on vp.voyage_id=vv.voyage_id and vp.PORT_SEQUENCE :: integer=vv.PORT_SEQ :: integer "
			+ "left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
			+ "left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
			+ "left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer "
			+ "left outer join (select voyage_code as voyage_id,port_seq as portseq, port_code as port, coalesce(sum(credit),0) tsthc from general_ledger where account_head ='20050017'  group by voyage_code,port_seq , port_code having coalesce(sum(credit),0) > 0) ts on  vp.voyage_id=ts.voyage_id and vp.PORT_SEQUENCE :: integer=nullif(ts.portseq, '') :: integer "
			+ "WHERE  vp.voyage_id= ?  and vp.IS_NEXT_VOYAGE ='N' "
			+ "union all "
			+ "select * from ( "
			+ "select  vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR , "
			+ "coalesce(to_char(vah.BERTHED,'dd/mm/yyyy hh24:mi:ss'),'')  as BERTHED , "
			+ "coalesce(to_char(VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss'),'')  as VESSEL_SAILED, "
			+ "coalesce(to_char(vdh.unberthed,'dd/mm/yyyy hh24:mi:ss'),'')  as unberthed , "
			+ "coalesce(to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi:ss'),'')  as pob , "
			+ "coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "0 as AGENCY_CHARGES , coalesce(ofh.misc_cost,0) as MIS_COST,coalesce(ofh.misc_cost,0) as total1   ,0 as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
			+ "coalesce(export_moves+discharge_moves,'0')  AS   LOADING_MOVES ,0 as AGENCY_TARIFF,  0 as PORT_TARIFF ,'-'::character varying as thc_status,0 as thccost  ,0 as tsthc , 0 as  ipaStevedoringcos "
			+ "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
			+ "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
			+ "left outer join VIEW_PORT_EXP vpe  on vp.voyage_id=vpe.voyage_id and   vp.PORT_SEQUENCE :: integer=vpe.PORT_SEQUENCE :: integer "
			+ "left outer join loading_moves r on   vp.voyage_id=r.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=r.PORT_SEQUENCE :: integer "
			+ "left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer "
			+ "left outer join (select voyage_code as voyage_id,port_seq as portseq, port_code as port, coalesce(sum(credit),0) tsthc from general_ledger where account_head ='20050017'  group by voyage_code,port_seq , port_code having coalesce(sum(credit),0) > 0) ts "
			+ "on  vp.voyage_id=ts.voyage_id and vp.PORT_SEQUENCE :: integer=nullif(ts.portseq, '') :: integer "
			+ "WHERE  vp.voyage_id= ?  and vp.IS_NEXT_VOYAGE ='Y' order by  voyage_id, PORT_SEQUENCE asc limit 1 ) t1 ) t "
			+ "order by  voyage_id, PORT_SEQUENCE asc";*/
	
	public static final String sgetPortPerformanceNCost = " select * from get_port_performance_cost(?) ";
	
//	 public final static String OFH_TS_THC ="select * from "
//				+ "(select distinct vp.voyage_id,vp.IS_NEXT_VOYAGE,FROM_PORT_ID,vp.PORT_SEQUENCE,coalesce(tsthc,0) tsthc "
//				+ "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
//				+ "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
//				+ "left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
//				+ "left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
//				+ "left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer and vesselreturned='Y' "
//				+ "left outer join (select voyage_code as voyage_id,port_seq as portseq, port_code as port, coalesce(sum(credit),0) tsthc from general_ledger where account_head ='20050017'  group by voyage_code,port_seq , port_code having coalesce(sum(credit),0) > 0) ts "
//				+ "on  vp.voyage_id=ts.voyage_id and vp.PORT_SEQUENCE :: integer=nullif(ts.portseq, '') :: integer "
//				+ "WHERE  vp.voyage_id= ?  and vp.IS_NEXT_VOYAGE ='N' "
//				+ "union all "
//				+ "select * from ( "
//				+ "select  vp.voyage_id,FROM_PORT_ID,vp.IS_NEXT_VOYAGE ,coalesce(tsthc,0) tsthc,vp.PORT_SEQUENCE "
//				+ "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
//				+ "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
//				+ "left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
//				+ "left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
//				+ "left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer and vesselreturned='Y' "
//				+ "left outer join (select voyage_code as voyage_id,port_seq as portseq, port_code as port, coalesce(sum(credit),0) tsthc from general_ledger where account_head ='20050017'  group by voyage_code,port_seq , port_code having coalesce(sum(credit),0) > 0) ts "
//				+ "on  vp.voyage_id=ts.voyage_id and vp.PORT_SEQUENCE :: integer=nullif(ts.portseq, '') :: integer "
//				+ "WHERE  vp.voyage_id= ?  and vp.IS_NEXT_VOYAGE ='Y' order by  voyage_id, PORT_SEQUENCE asc "
//				+ ") t "
//				+ ")t1	  order by  voyage_id, PORT_SEQUENCE asc ";
	
	public final static String OFH_TS_THC = " select * from get_ts_thc_for_rvc_off_hire(?) ";

//public static final String TS_THC_COST =  "select * from "
//		+ "(select distinct vp.voyage_id,FROM_PORT_ID,vp.IS_NEXT_VOYAGE,coalesce(tsthc,0) tsthc,vp.PORT_SEQUENCE "
//		+ "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
//		+ "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
//		+ "left outer join agency_tariff_calc A on vp.voyage_id=A.VOYAGE and   vp.PORT_SEQUENCE :: integer=A.PORT_SEQUENCE :: integer "
//		+ "left outer join agency_tariff_calc b on a.voyage = b.next_voy and a.port=b.next_port and a.port_sequence=b.next_seq "
//		+ "left outer join off_hire ofh on  vp.voyage_id=ofh.VOYAGE_ID and vp.PORT_SEQUENCE :: integer=ofh.PORT_SEQ :: integer "
//		+ "left outer join (select voyage_code as voyage_id,port_seq as portseq, port_code as port, coalesce(sum(credit),0) tsthc from general_ledger where account_head ='20050017'  group by voyage_code,port_seq , port_code having coalesce(sum(credit),0) > 0) ts on  vp.voyage_id=ts.voyage_id and vp.PORT_SEQUENCE :: integer=nullif(ts.portseq, '') :: integer "
//		+ "WHERE  vp.voyage_id= ?  and vp.IS_NEXT_VOYAGE ='N' "
//		+ "union all "
//		+ "select * from ( "
//		+ "select  vp.voyage_id,FROM_PORT_ID,vp.IS_NEXT_VOYAGE, coalesce(tsthc,0) tsthc,vp.PORT_SEQUENCE "
//		+ "from voyage_port vp left outer join vessel_arrival_hdr vah on vp.voyage_id=vah.voyage_id and vp.PORT_SEQUENCE :: integer =VAH.PORT_SEQUENCE :: integer "
//		+ "left outer join view_departure vdh on vp.voyage_id=vdh.voyage_no  and vp.port_sequence :: integer=vdh.PORT_SEQUENCE :: integer "
//		+ "left outer join (select voyage_code as voyage_id,port_seq as portseq, port_code as port, coalesce(sum(credit),0) tsthc "
//		+ "from general_ledger where account_head ='20050017'  group by voyage_code,port_seq , port_code having coalesce(sum(credit),0) > 0) ts "
//		+ "on  vp.voyage_id=ts.voyage_id and vp.PORT_SEQUENCE :: integer=nullif(ts.portseq, '') :: integer "
//		+ "WHERE  vp.voyage_id=? and vp.IS_NEXT_VOYAGE ='Y' order by  voyage_id, PORT_SEQUENCE asc ) t1 ) t "
//		+ "order by  voyage_id, PORT_SEQUENCE asc ";
	 
    public static final String TS_THC_COST = " select * from get_ts_thc_for_rvc(?) ";
	
	public final static String sgetPreviousVoyage = " select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE  where VOYAGE_ID= ? ";
	public final static String sgetVesseSailedDt = " select coalesce(to_char(bosp_dt,'dd/mm/yyyy hh24:mi:ss'),'-') as VESSEL_SAILED from vessel_departure_hdr where voyage_no in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and port_id= ?   group by  bosp_dt order by min(PORT_SEQUENCE :: numeric )  limit 1 ";

	public final static String sgetVesseArrivedDt = " select to_char(VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss') as VESSEL_ARRIVED_HARBOUR from vessel_arrival_hdr v,voyage_port vp where vp.voyage_id=v.voyage_id and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE  :: numeric and  v.voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=?     group by  VESSEL_ARRIVED_HARBOUR order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

	public final static String sgetVesseBerthedDt = " select to_char(BERTHED,'dd/mm/yyyy hh24:mi:ss') as BERTHED from vessel_arrival_hdr v,voyage_port vp where vp.voyage_id=v.voyage_id and v.PORT_SEQUENCE :: integer =vp.PORT_SEQUENCE :: integer  and  v.voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id= ?    group by  BERTHED order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

	public final static String sgetPobDt = " select to_char(pilot_on_board,'dd/mm/yyyy hh24:mi:ss') as pob from vessel_arrival_hdr v,voyage_port vp where vp.voyage_id=v.voyage_id and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE  :: numeric and  v.voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=?     group by  pilot_on_board order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

	public final static String sgetVesseUnBerthedDt = " select to_char(vessel_sailed,'dd/mm/yyyy hh24:mi:ss') as unberthed from vessel_departure_hdr v,voyage_port vp where vp.voyage_id=v.voyage_no and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE  :: numeric and  v.voyage_no in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=?     group by  vessel_sailed order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

	/*public final static String sgetTeusMtyLadenVal = "SELECT coalesce(NULLIF(PROFORMA_PORT_COST,'')::numeric,'0') as PROFORMA_PORT_COST,coalesce(TOTAL_AGENCY_COST,'0') as TOTAL_AGENCY_COST,coalesce(MISC_COST,'0') as MISC_COST, "
			+ "coalesce(coalesce(NULLIF(PROFORMA_PORT_COST,'')::numeric,'0'):: numeric +coalesce(TOTAL_AGENCY_COST,'0'):: numeric + coalesce(NULLIF(thccost,'')::numeric,'0')::numeric + coalesce(NULLIF(ipastevedoring,'')::numeric ,'0'),'0')   as PROFORMA_TOATAL_COST,coalesce(sum(sum),'0') as  TEUS,coalesce(sum(mty:: numeric ),'0') as MTY,coalesce(sum(dry:: numeric ),'0') as LADEN  from voyage v left outer join VIEW_VESSEL_UTIL_RPT vv on v.voyage_id=vv.voyage_id where v.voyage_id = ? "
			+ "group by PROFORMA_PORT_COST,TOTAL_AGENCY_COST,MISC_COST,thccost,ipastevedoring";*/
	
	public final static String sgetTeusMtyLadenVal = " select * from get_tues_mty_laden_val(?) ";
	
	public final static String sgetVesselUtilizationValues = " select get_company as SLOT_CODE,POL,POD,sum(sum) as  TEUS,sum(loading_moves) as loading_moves,  SLOT_LOSS  from VIEW_VESSEL_UTIL_RPT where voyage_id= ? group by SLOT_CODE,POL,POD,PORT_SEQUENCE,SLOT_LOSS  order by PORT_SEQUENCE::int  ";

	public final static String sgetremarks = "  select PORT_SEQUENCE,PORT_ID,coalesce(REMARKS,'-') as REMARKS from VESSEL_DEPARTURE_HDR where VOYAGE_NO = ? order by PORT_SEQUENCE asc  ";

	public final static String sgetPortCostingVal =" select vm.vessel_name as vessel,v.TO_PORT as PORT,to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi:ss') as vessel_arrived_harbour, "+
			"	to_char(v.berthed,'dd/mm/yyyy hh24:mi:ss')as berthed, to_char(d.VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss') as DEPARTURE_DT,  "+
			"	change(d.hatch_cover_moves) as hatch_cover_moves,change(coalesce(d.GEAR_BOX,'0')) as GEAR_BOX,v.no_of_tugs as no_of_tugs,d.Tugs_For_Sailing as Tugs_For_Sailing,(select coalesce(sum(TOTAL_WEIGHT),'0') from loading_summary where voyage_id= v.VOYAGE_ID and pol = v.TO_PORT  and PORT_SEQUENCE = v.PORT_SEQUENCE and APPROVED_DT is not null) "+ 
			"	as LOAD_TONS, (select coalesce(sum(TOTAL_WEIGHT),'0') from loading_summary where voyage_id= v.VOYAGE_ID and pod = v.TO_PORT AND pod_seq = v.PORT_SEQUENCE and APPROVED_DT is not null) as DISCHARGE_TONS, coalesce(PORT_TARIFF_HDR.AMT_USD,'0') as AMT_USD,coalesce(PORT_TARIFF_HDR.EXG_RATE,'0') as EXG_RATE,  "+
			"	 '0' as LIGHT_DUES,'0' as LIGHT_DUES_CARGO,'-' as OHTER_INFO,CONCAT((case when (v.COMMENTS = ' ' or v.COMMENTS is null) then '-' else "+
			"	  concat('Arrival Remarks: ', v.COMMENTS) end), (case when (d.REMARKS  = ' ' or d.REMARKS  is null) then '-' else  "+
			"	  concat(' Departure Remarks: ', d.REMARKS) end)) as REMARKS,coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)+max(administrationandstampduty)) thccost from cal_thc_cost_optz(PORT_TARIFF_HDR.VOYAGE_ID,v.TO_PORT,v.PORT_SEQUENCE) group by port_sequence,port,voyage_id ),0) thccost,v.PORT_SEQUENCE:: integer from  vessel_departure_hdr d, vessel_master vm, Vessel_Arrival_Hdr v "
			+ " left outer join  pORT_TARIFF_HDR on PORT_TARIFF_HDR.VOYAGE_ID = v.VOYAGE_ID and  PORT_TARIFF_HDR.PORT_SEQUENCE = v.PORT_SEQUENCE "	
			+ "where "+ 
			"	   v.VESSEL=vm.VESSEL_CODE  and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID= ? order by "+
			"	     v.PORT_SEQUENCE :: integer ";
			

	public final static String sgetPortCostingVal_NEW =" with lastQuer as (select vm.vessel_name as vessel, v.VOYAGE_ID,v.TO_PORT as PORT,to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi:ss') as vessel_arrived_harbour, to_char(v.berthed,'dd/mm/yyyy hh24:mi:ss')as berthed, to_char(d.VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss') as DEPARTURE_DT,  change(d.hatch_cover_moves) as hatch_cover_moves,change(coalesce(d.GEAR_BOX,'0')) as GEAR_BOX,v.no_of_tugs as no_of_tugs,d.Tugs_For_Sailing as Tugs_For_Sailing, coalesce(PORT_TARIFF_HDR.AMT_USD,'0') as AMT_USD,coalesce(PORT_TARIFF_HDR.EXG_RATE,'0') as EXG_RATE,  '0' as LIGHT_DUES,'0' as LIGHT_DUES_CARGO,'-' as OHTER_INFO,CONCAT((case when (v.COMMENTS = ' ' or v.COMMENTS is null) then '-' else concat('Arrival Remarks: ', v.COMMENTS) end), (case when (d.REMARKS  = ' ' or d.REMARKS  is null) then '-' else  concat(' Departure Remarks: ', d.REMARKS) end)) as REMARKS,v.PORT_SEQUENCE:: integer "
			+ " from vessel_departure_hdr d inner join Vessel_Arrival_Hdr v on v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE left join vessel_master vm on vm.VESSEL_CODE=v.VESSEL left outer join  pORT_TARIFF_HDR on PORT_TARIFF_HDR.VOYAGE_ID = v.VOYAGE_ID and  PORT_TARIFF_HDR.PORT_SEQUENCE = v.PORT_SEQUENCE where v.VOYAGE_ID=?), "
			+ " load1 as (select coalesce(sum(TOTAL_WEIGHT),'0') as TOTAL_WEIGHT,pol,loading_summary.PORT_SEQUENCE,loading_summary.voyage_id from loading_summary,lastQuer where loading_summary.voyage_id=lastQuer.VOYAGE_ID and loading_summary.pol=lastQuer.PORT and loading_summary.PORT_SEQUENCE::int=lastQuer.PORT_SEQUENCE and APPROVED_DT is not null group by loading_summary.VOYAGE_ID,pol,loading_summary.PORT_SEQUENCE) "
			+ " ,load2 as (select coalesce(sum(TOTAL_WEIGHT),'0') as TOTAL_WEIGHT,pod,pod_seq,loading_summary.voyage_id from loading_summary,lastQuer where loading_summary.voyage_id=lastQuer.VOYAGE_ID and  loading_summary.pod=lastQuer.PORT and loading_summary.pod_seq::int=lastQuer.PORT_SEQUENCE and APPROVED_DT is not null group by loading_summary.VOYAGE_ID,pod,pod_seq) "
			+ " select vessel, PORT, vessel_arrived_harbour, berthed, DEPARTURE_DT, hatch_cover_moves, GEAR_BOX, no_of_tugs, Tugs_For_Sailing, "
			+ " coalesce((select sum(TOTAL_WEIGHT) from load1 where load1.voyage_id=lastQuer.VOYAGE_ID and load1.pol=lastQuer.PORT and load1.PORT_SEQUENCE::int=lastQuer.PORT_SEQUENCE),'0') as LOAD_TONS, "
			+ " coalesce((select sum(TOTAL_WEIGHT) from load2 where load2.voyage_id=lastQuer.VOYAGE_ID and load2.pod=lastQuer.PORT and load2.pod_seq::int=lastQuer.PORT_SEQUENCE),'0') as DISCHARGE_TONS, AMT_USD, EXG_RATE, LIGHT_DUES, LIGHT_DUES_CARGO, OHTER_INFO, REMARKS "
			+ " ,coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) thccost from cal_thc_cost(lastQuer.VOYAGE_ID, lastQuer.PORT, lastQuer.PORT_SEQUENCE::text) group by port_sequence,port,voyage_id ),0) thccost "
			+ " ,PORT_SEQUENCE "
			+ " from lastQuer "
			+ " order by PORT_SEQUENCE ";
	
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

	public final static String sgetPreviousPreFoValues = "  select  SL_NO,BUNKER_TYPE:: text ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total from ( select 'FO_PRE_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R  inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where  fO_QTY<>0 and fo_rate <> 0  and VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ? ))) t  order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc  ";

	public final static String sgetPreviousPreGoValues = " select  SL_NO,BUNKER_TYPE :: text||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,SUPPLIED_DT,DO_QTY,DO_RATE,total from ( select 'GO_PRE_PRE_VOY' as SL_NO,'GO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,DO_QTY,DO_RATE,DO_QTY*DO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R  inner  JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID    and r.bunker_type_id=q.bunker_type_id AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where DO_QTY<>0  and DO_rate <> 0 and VOYAGE_ID in   (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ? ))) t  order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc  ";

	public final static String sgetFoPreVoysum = " select  coalesce(sum(FO_QTY),'0') as FO_QTY  FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND  R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID =   ?  )   and r.bunker_type_id=?  and fo_qty<>0  and fo_rate<>0 ";

	public final static String sgetGoPreVoySum = " select  coalesce(sum(DO_QTY),'0') as DO_QTY FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ? )  and r.bunker_type_id=?  and DO_QTY<>0  and do_rate<>0 ";

	public final static String sgetPreviousVoyFoValues = " select  SL_NO,BUNKER_TYPE :: text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total from ( select ?||'_PRE_VOY' as SL_NO,? as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id and fO_QTY<>0  and fo_rate <> 0 AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID=? )  and r.bunker_type_id=?  order by order_no, SUPPLIED_DT::timestamp asc) t  ";
 
	public final static String sgetPreviousVoyGoValues = "  select  SL_NO,BUNKER_TYPE :: text ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE  ,voyage_id,SUPPLIED_DT,DO_QTY,DO_RATE,total from ( select ?||'_PRE_VOY' as SL_NO,? as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,DO_QTY,DO_RATE,DO_QTY*DO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id and DO_QTY<>0  and DO_rate <> 0   AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ? ) and r.bunker_type_id=?  order by order_no, TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc ) t ";

	public final static String sGetOnHireFoValues = " select * from (SELECT  split_part(VOYAGE_ID, '-', 1) vessel,VOYAGE_ID,ONHIRE_FO_QTY,FROM_FO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where split_part(VOYAGE_ID, '-', 1) =? order by CREATED_DT desc ) t  limit 1 ";

	public final static String sGetOnHireGoValues = " select * from (SELECT  split_part(VOYAGE_ID, '-', 1) vessel,VOYAGE_ID,ONHIRE_DO_QTY, FROM_DO,ON_HIRE_FROM,ON_HIRE_TO FROM  on_hire where split_part(VOYAGE_ID, '-', 1) =? order by CREATED_DT desc ) t  limit 1 ";

	public final static String sGetOnHireFoValuesWithRowNum= 
			" select  SL_NO,BUNKER_TYPE :: text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,FO_QTY,FO_RATE,total from  "+
		     " ( SELECT  split_part(VOYAGE_ID, '-', 1) vessel,'FO_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE,VOYAGE_ID,ONHIRE_FO_QTY as FO_QTY,FROM_FO as FO_RATE,ONHIRE_FO_QTY*FROM_FO  as total "+
		     " FROM  on_hire where split_part(VOYAGE_ID, '-', 1) = ? and on_hire_from :: date  < to_date(?,'dd/mm/yyyy') order by CREATED_DT desc limit 1) t   ";
	
	
	public final static String sGetOnHireGoValuesWithRowNum= 
			" select  SL_NO,BUNKER_TYPE :: text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,DO_QTY,DO_RATE,total from  "+
		     " ( SELECT  split_part(VOYAGE_ID, '-', 1) vessel,'GO_PRE_VOY' as SL_NO,'GO' as BUNKER_TYPE,VOYAGE_ID,ONHIRE_DO_QTY as DO_QTY,FROM_DO as DO_RATE,ONHIRE_DO_QTY*FROM_DO  as total "+
		     " FROM  on_hire where split_part(VOYAGE_ID, '-', 1) = ? and on_hire_from :: date  < to_date(?,'dd/mm/yyyy') order by CREATED_DT desc limit 1) t   ";
					
	public final static String sGetOnHireFoValuesWithRowNumVLSFO= 
			" select  SL_NO,BUNKER_TYPE :: text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,FO_QTY,FO_RATE,total from  "+
				     " ( SELECT  split_part(VOYAGE_ID, '-', 1) vessel,?||'_PRE_VOY' as SL_NO,? as BUNKER_TYPE,VOYAGE_ID,vlsfo_qty as FO_QTY,vlsfo_rate as FO_RATE,vlsfo_qty*vlsfo_rate  as total "+
				     " FROM  on_hire where split_part(VOYAGE_ID, '-', 1) = ? and on_hire_from :: date  < to_date(?,'dd/mm/yyyy') order by CREATED_DT desc limit 1) t   ";
	
	public final static String sGetOnHireGoValuesWithRowNumLSMGO= 
			" select  SL_NO,BUNKER_TYPE :: text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,GO_QTY,GO_RATE,total,DO_QTY,DO_RATE from  "+
				     " ( SELECT  split_part(VOYAGE_ID, '-', 1) vessel,?||'_PRE_VOY' as SL_NO,? as BUNKER_TYPE,VOYAGE_ID,lsmgo_qty as GO_QTY,lsmgo_rate as GO_RATE,lsmgo_qty*lsmgo_rate  as total, lsmgo_qty as DO_QTY, lsmgo_rate as DO_RATE "+
				     " FROM  on_hire where split_part(VOYAGE_ID, '-', 1) = ? and on_hire_from :: date  < to_date(?,'dd/mm/yyyy') order by CREATED_DT desc limit 1) t   ";
	
	public final static String sGetOnHireFoValuesWithRowNumLS= 
			" select  SL_NO,BUNKER_TYPE :: text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,FO_QTY,FO_RATE,total from  "+
				     " ( SELECT  split_part(VOYAGE_ID, '-', 1) vessel,?||'_PRE_VOY' as SL_NO,? as BUNKER_TYPE,VOYAGE_ID,lsfo_qty as FO_QTY,lsfo_rate as FO_RATE,lsfo_qty*lsfo_rate  as total "+
				     " FROM  on_hire where split_part(VOYAGE_ID, '-', 1) = ? and on_hire_from :: date  < to_date(?,'dd/mm/yyyy') order by CREATED_DT desc limit 1) t   ";
	
	
	public final static String sGetOnHireFoValuesWithRowNumHS= 
			" select  SL_NO,BUNKER_TYPE :: text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,FO_QTY,FO_RATE,total from  "+
				     " ( SELECT  split_part(VOYAGE_ID, '-', 1) vessel,?||'_PRE_VOY' as SL_NO,? as BUNKER_TYPE,VOYAGE_ID,hsfo_qty as FO_QTY,hsfo_rate as FO_RATE,hsfo_qty*hsfo_rate  as total "+
				     " FROM  on_hire where split_part(VOYAGE_ID, '-', 1) = ? and on_hire_from :: date  < to_date(?,'dd/mm/yyyy') order by CREATED_DT desc limit 1) t   ";
	
	
	public final static String scalculateFoOPeningStock = "  select  SL_NO,BUNKER_TYPE:: text||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total from ( select * from(   "+
" select 'FO_PRE_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R   inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id "+
" and FO_QTY <>'0'  AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID in  "+
" (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ? ))  "+
"    union all "+
" select 'FO_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R  "+
"inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID    and r.bunker_type_id=q.bunker_type_id "+
" and FO_QTY <>'0' AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ? ) ) t1 order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc ) t "+
"union all  "+
  " select 'FO_VOY' as SL_NO,'FO'||'-'|| 1   as BUNKER_TYPE,'' as VOYAGE_ID,'' as SUPPLIED_DT,0 as FO_QTY,0 as FO_RATE,0  as total   ";

	public final static String scalculateGoOPeningStock = " select  SL_NO,BUNKER_TYPE  ::text  ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text  as BUNKER_TYPE,voyage_id,SUPPLIED_DT,DO_QTY,DO_RATE,total from ( select * from( "+  
  "select 'GO_PRE_PRE_VOY' as SL_NO,'GO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,DO_QTY,DO_RATE,DO_QTY*DO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R    inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id "+  
  " AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID in   "+
  " (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID=  ?))   "+
   " union all "+
   "select 'GO_PRE_VOY' as SL_NO,'GO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,DO_QTY,DO_RATE,DO_QTY*DO_RATE as total FROM     VIEW_BUNKER_FO_DO_RATE R  inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id "+ 
  "AND do_qty <> '0' AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID=  ? ) ) t "+
  "order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc ) t1 "+
  " union all    "+
  " select 'GO_VOY' as SL_NO,'GO'||'-'|| 1 as BUNKER_TYPE,'' as VOYAGE_ID,'' as SUPPLIED_DT,0 as DO_QTY,0 as DO_RATE,0  as total ";  
   
	public final static String sgetPreviousVoy = " select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE  where VOYAGE_ID= ?";
	public final static String sgetPrePreviousVoy = " select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE  where VOYAGE_ID in "
			+ " (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE  where VOYAGE_ID in "
			+ " (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE  where VOYAGE_ID=? )) ";
	
	
	public final static String bunkerCalcfoSupplied ="select ?||'-S-'||row_number() OVER (ORDER BY VOYAGE_ID) ::text as focheckrow,voyage_id,SUPPLIED_DT,QUANTITY,RATE_LOCAL_CUR,total,bunker_type_id,bunker_description "
			+ "from ( select r.VOYAGE_ID,SUPPLIED_DT,FO_QTY as QUANTITY,FO_RATE as RATE_LOCAL_CUR,FO_QTY*FO_RATE as total,q.bunker_type_id,bt.bunker_description FROM VIEW_BUNKER_FO_DO_RATE R "
			+ " inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id "
			+ "  aND Q.VOYAGE_ID =? and  r.bunker_type_id = ? and   FO_QTY <>0  and FO_RATE<>0 left join bunker_type bt on q.bunker_type_id=bt.bunker_id  order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc) t";

	public final static String bunkerCalcgoSupplied = "select ?||'-S-'||row_number() OVER (ORDER BY VOYAGE_ID) ::text as gocheckrow,voyage_id,SUPPLIED_DT,QUANTITY,RATE_LOCAL_CUR,total,bunker_type_id,bunker_description "
			+ "from (select r.VOYAGE_ID,SUPPLIED_DT,q.DO_QTY as QUANTITY,DO_RATE as RATE_LOCAL_CUR,DO_QTY*DO_RATE as total,q.bunker_type_id,bt.bunker_description FROM VIEW_BUNKER_FO_DO_RATE R "
			+ " inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id aND Q.VOYAGE_ID =?  and  r.bunker_type_id = ? and "
			+ "DO_QTY <>0  and DO_RATE<>0 left join bunker_type bt on q.bunker_type_id=bt.bunker_id  order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc) t where QUANTITY <>0";

	public final static String bunkerfoSuppliedConsum = " select ?||'-S-'||row_number() OVER (ORDER BY VOYAGE_ID) ::text as focheckrow,voyage_id,SUPPLIED_DT,QUANTITY,RATE_LOCAL_CUR,total from ( select r.VOYAGE_ID,SUPPLIED_DT,FO_QTY as QUANTITY,FO_RATE as RATE_LOCAL_CUR,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id aND Q.VOYAGE_ID =?  and r.bunker_type_id= ? and   FO_QTY <>0  and FO_RATE<>0  and supplytype <> 'O' order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc,quantity asc) t where QUANTITY <>0";
	
	public final static String bunkerfoSuppliedConsumDesc = " select ?||'-S-'||row_number() OVER (ORDER BY VOYAGE_ID) ::text as focheckrow,voyage_id,SUPPLIED_DT,QUANTITY,RATE_LOCAL_CUR,total from ( select r.VOYAGE_ID,SUPPLIED_DT,FO_QTY as QUANTITY,FO_RATE as RATE_LOCAL_CUR,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id aND Q.VOYAGE_ID =?  and r.bunker_type_id= ? and   FO_QTY <>0  and FO_RATE<>0  and supplytype <> 'O' order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc) t where QUANTITY <>0";

	public final static String bunkerfoSuppliedConsumDescNdec = " select ?||'-S-'||row_number() OVER (ORDER BY VOYAGE_ID) ::text as focheckrow,voyage_id,SUPPLIED_DT,QUANTITY,RATE_LOCAL_CUR,total from ( select r.VOYAGE_ID,SUPPLIED_DT,FO_QTY as QUANTITY,FO_RATE as RATE_LOCAL_CUR,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id aND Q.VOYAGE_ID =?  and r.bunker_type_id= ? and   FO_QTY <>0  and FO_RATE<>0  and supplytype <> 'O' order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc, quantity asc) t where QUANTITY <>0";
	
	public final static String bunkerfoSuppliedConsumPurRefAsc = " select ?||'-S-'||row_number() OVER (ORDER BY VOYAGE_ID) ::text as focheckrow,voyage_id,SUPPLIED_DT,QUANTITY,RATE_LOCAL_CUR,total from ( select r.VOYAGE_ID,SUPPLIED_DT,FO_QTY as QUANTITY,FO_RATE as RATE_LOCAL_CUR,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id aND Q.VOYAGE_ID =?  and r.bunker_type_id= ? and   FO_QTY <>0  and FO_RATE<>0  and supplytype <> 'O' order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc, q.purchase_ref_no asc) t where QUANTITY <>0 ";
	
	public final static String bunkergoSuppliedConsum = "  select ?||'-S-'||row_number() OVER (ORDER BY VOYAGE_ID) ::text as gocheckrow,voyage_id,SUPPLIED_DT,QUANTITY,RATE_LOCAL_CUR,total from (select r.VOYAGE_ID,SUPPLIED_DT,DO_QTY as QUANTITY,DO_RATE as RATE_LOCAL_CUR,DO_QTY*DO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id aND Q.VOYAGE_ID =?  and r.bunker_type_id= ? and   DO_QTY <>0  and DO_RATE<>0  order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') desc) t where QUANTITY <>0";
	
	public final static String bunkergoSuppliedConsumAsc = "  select ?||'-S-'||row_number() OVER (ORDER BY VOYAGE_ID) ::text as gocheckrow,voyage_id,SUPPLIED_DT,QUANTITY,RATE_LOCAL_CUR,total from (select r.VOYAGE_ID,SUPPLIED_DT,DO_QTY as QUANTITY,DO_RATE as RATE_LOCAL_CUR,DO_QTY*DO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id aND Q.VOYAGE_ID =?  and r.bunker_type_id= ? and   DO_QTY <>0  and DO_RATE<>0  order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc, quantity asc) t where QUANTITY <>0";

	public final static String foSupplied = "select sum(CASE WHEN QUANTITY_DELIVERED = 0 THEN QUANTITY ELSE QUANTITY_DELIVERED END) as QUANTITY,coalesce(sum(AMOUNT_USD)/sum(CASE WHEN QUANTITY_DELIVERED = 0 THEN QUANTITY ELSE QUANTITY_DELIVERED END),'0') as FO_RATE from po_bunker_supplied_dtl where  BUNKER_TYPE_ID='BT001' and PURCHASE_ORDER_NO in (select PURCHASE_ORDER_NO from po_bunker_supplied where voyage_id= ? and PO_CANCEL is null )";

	public final static String goSupplied = " select sum(CASE WHEN QUANTITY_DELIVERED = 0 THEN QUANTITY ELSE QUANTITY_DELIVERED END) as QUANTITY,coalesce(sum(AMOUNT_USD)/sum(CASE WHEN QUANTITY_DELIVERED = 0 THEN QUANTITY ELSE QUANTITY_DELIVERED END),'0') as DO_RATE from po_bunker_supplied_dtl where  BUNKER_TYPE_ID='BT002' and PURCHASE_ORDER_NO in (select PURCHASE_ORDER_NO from po_bunker_supplied where voyage_id= ? and PO_CANCEL is null )";

	public final static String getSuppliedPresentVoyFo = " select QUANTITY,RATE_LOCAL_CUR,TOTAL,to_char(PURCHASE_ORDER_DT,'DD/MM/YYYY') as SUPPLIED_DT from BUNKERCONFIRMCALC a,bunker_quotation b,po_bunker_supplied c where  BUNKER_TYPE_ID='BT001' and "
			+ " a.BUNKER_QUOT_ID=b.BUNKER_QUOT_ID and b.REQUEST_NO=c.REQUEST_NO and voyage_id= ? and PO_CANCEL is null order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') desc ";

	public final static String getSuppliedPresentVoyGo = "select QUANTITY,RATE_LOCAL_CUR,TOTAL,to_char(PURCHASE_ORDER_DT,'DD/MM/YYYY') as SUPPLIED_DT from BUNKERCONFIRMCALC a,bunker_quotation b,po_bunker_supplied c where  BUNKER_TYPE_ID='BT002' and "
			+ " a.BUNKER_QUOT_ID=b.BUNKER_QUOT_ID and b.REQUEST_NO=c.REQUEST_NO and voyage_id= ? and PO_CANCEL is null order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') desc ";

	public final static String bunkerCalacOPFoStock = 
			 "select test.*,bt.bunker_description from (select  SL_NO ::text,BUNKER_TYPE ::text ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text  as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total,bunker_type_id from  (select 'FO_PRE_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total,q.bunker_type_id  FROM VIEW_BUNKER_FO_DO_RATE R  inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id and fo_qty<>0 and fo_rate<>0 aND Q.VOYAGE_ID =? and r.bunker_type_id = 'BT001' order by TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc) t "
					 + "					 union all "
					 + "					select  SL_NO ::text,BUNKER_TYPE ::text ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text  as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total,bunker_type_id from  (select 'FO_PRE_PRE_VOY' as SL_NO,'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total,q.bunker_type_id FROM VIEW_BUNKER_FO_DO_RATE R  inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id and fo_qty<>0 and fo_rate<>0 aND Q.VOYAGE_ID =? and r.bunker_type_id = 'BT001' order by TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc) t "
					 + "					 union all "
					 + "					 select  SL_NO::text,BUNKER_TYPE ::text ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text  as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total,bunker_type_id from( select 'FO_PRE_VOY'  as SL_NO,'FO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total,q.bunker_type_id FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id and fo_qty<>0 and fo_rate<>0 aND Q.VOYAGE_ID =? and r.bunker_type_id = 'BT001' order by  SUPPLIED_DT asc) t1)test "
					 + " "
					 + "					 left join bunker_type bt on test.bunker_type_id=bt.bunker_id";
	
	public final static String bunkerCalacOPFoVlsStock = 
			 "select test.*,bt.bunker_description from (select  SL_NO ::text,BUNKER_TYPE ::text ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text  as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total,bunker_type_id from  (select 'FO_PRE_PRE_VOY' as SL_NO,'FO(VLS)' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total,q.bunker_type_id  FROM VIEW_BUNKER_FO_DO_RATE R  inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id and fo_qty<>0 and fo_rate<>0 aND Q.VOYAGE_ID =? and r.bunker_type_id = 'BT012' order by TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc) t "
					 + "					 union all "
					 + "					select  SL_NO ::text,BUNKER_TYPE ::text ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text  as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total,bunker_type_id from  (select 'FO_PRE_PRE_VOY' as SL_NO,'FO(VLS)' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total,q.bunker_type_id FROM VIEW_BUNKER_FO_DO_RATE R  inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id and fo_qty<>0 and fo_rate<>0 aND Q.VOYAGE_ID =? and r.bunker_type_id = 'BT012' order by TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc) t "
					 + "					 union all "
					 + "					 select  SL_NO::text,BUNKER_TYPE ::text ||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text  as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total,bunker_type_id from( select 'FO_PRE_VOY'  as SL_NO,'FO(VLS)' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total,q.bunker_type_id FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id and fo_qty<>0 and fo_rate<>0 aND Q.VOYAGE_ID =? and r.bunker_type_id = 'BT012' order by  SUPPLIED_DT asc) t1)test "
					 + " "
					 + "					 left join bunker_type bt on test.bunker_type_id=bt.bunker_id";
	
	public final static String bunkerCalacOPGoStock ="select test.*,bt.bunker_description from (select  SL_NO::text,BUNKER_TYPE::text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,SUPPLIED_DT,DO_QTY,DO_RATE,total,bunker_type_id from  (select 'GO_PRE_PRE_VOY' as SL_NO,'GO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,DO_QTY,DO_RATE,DO_QTY*DO_RATE as total,q.bunker_type_id FROM VIEW_BUNKER_FO_DO_RATE R  inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID    and r.bunker_type_id=q.bunker_type_id and do_qty<>0  and do_rate<>0 aND Q.VOYAGE_ID =? order by TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc)t "
			+ "			 union all "
			+ "			select  SL_NO::text,BUNKER_TYPE::text||'-'|| row_number() OVER (ORDER BY VOYAGE_ID) ::text  as BUNKER_TYPE,voyage_id,SUPPLIED_DT,DO_QTY,DO_RATE,total,bunker_type_id from( select 'GO_PRE_VOY'  as SL_NO,'GO' as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,DO_QTY,DO_RATE,DO_QTY*DO_RATE as total,q.bunker_type_id FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id and do_qty<>0 and do_rate<>0 aND Q.VOYAGE_ID =? order by  SUPPLIED_DT asc) t1 )test "
			+ "                        left join bunker_type bt on test.bunker_type_id=bt.bunker_id";


	
	public final static String sgetPreVoyRateFo = " select FO_RATE from ( select FO_RATE  FROM VIEW_BUNKER_FO_DO_RATE R  "
			+ " inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID "
			+ "  AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ?) order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc) "
			+ "  where rownum= (select max(rownum-1) FROM VIEW_BUNKER_FO_DO_RATE R  "
			+ " inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id "
			+ " AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ?))";

	public final static String sgetforate = "select FO_RATE from (select QUANTITY,RATE_LOCAL_CUR as FO_RATE ,TOTAL,to_char(PURCHASE_ORDER_DT,'DD/MM/YYYY') as SUPPLIED_DT from BUNKERCONFIRMCALC a,bunker_quotation b,po_bunker_supplied c "
			+ "  where  BUNKER_TYPE_ID='BT001' and  a.BUNKER_QUOT_ID=b.BUNKER_QUOT_ID and b.REQUEST_NO=c.REQUEST_NO and voyage_id= ? "
			+ "  and PO_CANCEL is null and rownum=1 order by  TO_date(SUPPLIED_DT,'DD/mm/YYYY') asc) ";

	
	public final static String sgetPreVoyRateGo = "select DO_RATE from ( " + "select DO_RATE  FROM VIEW_BUNKER_FO_DO_RATE R  "
			+ "    inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID "
			+ "   AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID= ?) order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc) "
			+ "   where rownum= (select max(rownum-1) FROM VIEW_BUNKER_FO_DO_RATE R  "
			+ "   inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id "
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
	
	
	public final static String GET_THC_AT_UQR_COST="select port, voyage_id,coalesce((sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)),0) cost from cal_thc_cost where voyage_id=? group by port, voyage_id";
	
	public final static String revenueAmount = " select sum(coalesce(bc_amount,'0')) from fn_revenue_rvc(?) ";

//	public final static String insertVoyageCosting = " insert into voyage_details (VESSEL ,VOYAGE,FO_OPENING_STOCK,GO_OPENING_STOCK,FO_SUPPLIED_STOCK,GO_SUPPLIED_STOCK,FO_CONSUMPTION, "
//			+ " GO_CONSUMPTION,FO_CLOSING_STOCK ,GO_CLOSING_STOCK,CHARTER_HIRE_COST,OPEARTIONAL_COST,FO_BUNKER_CONSUMPTION_COST,GO_BUNKER_CONSUMPTION_COST,FOVLS_BUNKER_CONSUMPTION_COST,GOLS_BUNKER_CONSUMPTION_COST, "
//			+ " NET_PORT_COST,TOTAL_VOYAGE_COST,COMMENCEDATE,COMPLETIONDATE, revenue_amt,jvcharterhire_per_day,charterhire_per_day,cl,awrp,ewri,kr,loh ,armed_guard_cost,crew_bonus,misc_cost,fovls_consumption,lsmgo_consumption) values "
//			+ "(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy hh24:mi'),to_date(?,'dd/mm/yyyy hh24:mi'),?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public final static String insertVoyageCosting = " insert into voyage_details (VESSEL ,VOYAGE,FO_OPENING_STOCK,GO_OPENING_STOCK,FO_SUPPLIED_STOCK,GO_SUPPLIED_STOCK,FO_CONSUMPTION, "
			+ " GO_CONSUMPTION,FO_CLOSING_STOCK ,GO_CLOSING_STOCK,CHARTER_HIRE_COST,OPEARTIONAL_COST,FO_BUNKER_CONSUMPTION_COST,GO_BUNKER_CONSUMPTION_COST,FOVLS_BUNKER_CONSUMPTION_COST,GOLS_BUNKER_CONSUMPTION_COST, "
			+ " NET_PORT_COST,TOTAL_VOYAGE_COST,COMMENCEDATE,COMPLETIONDATE, revenue_amt,jvcharterhire_per_day,charterhire_per_day,cl,awrp,ewri,kr,loh ,armed_guard_cost,crew_bonus,misc_cost,fovls_consumption,lsmgo_consumption,fovls_actual_rate,fohs_actual_rate,go_actual_rate,gols_actual_rate,"
			+ " ITT_CHARGES,BARGING_FEE,LASHING_UNLASHING_CHARGES,DARDANELLES_CHARGES,PORT_CHANGE_CHARGES,SUEZ_CANAL_TRANSIT_CHARGES,RESTOW_COST,REEFER_COST,HAZARDOUS_SURCHARGE_COST,LASHING_UNLASHING_COST,ITT_COST,OTHER_COST,RESTOW_COST_BUDGETED,ITT_COST_BUDGETED,ETS_EMISSION_TRADING_SCHEME,STATE_AGENT_EMPTY_MONITORING, reefer_allowance_cost, ts_Cost_Private_Vendor) values "
			+ "(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_timestamp(?,'dd/mm/yyyy hh24:mi'),to_timestamp(?,'dd/mm/yyyy hh24:mi'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public final static String insertVoyageCosting_RVC_REVIEW = " insert into voyage_RVC_review (VESSEL, VOYAGE, completiondate, closingdate, created_by, created_dt) values (?,?,to_date(?,'dd/mm/yyyy hh24:mi'),to_date(?,'dd/mm/yyyy hh24:mi'),?,now())";
	
	public final static String insertVoyageCostingsummary ="INSERT INTO voyage_costing_summary(voyage, cost_type, actual, proforma, difference,remarks)  VALUES (?, ?, ?, ?, ?,?)";
	
	public final static String checkCount= " select count(*) as cnt from voyage_details where voyage= ? ";
	
	public final static String checkCountSummary= " select count(*) as cnt from voyage_costing_summary where voyage= ? ";
	
	public final static String checkCountPortPerf= " select count(*) as cnt from voyage_details_port_performance where voyage_id= ? ";
	
	public final static String checkNextVoyageArrivalReport=" select count(*) as cnt from vessel_arrival_hdr where voyage_id=(select voyage_id from voyage where pre_voyage= ?  limit 1 ) and port_sequence::integer=1  limit 1 ";

	public final static String checkRVCReviewVoyageApproval=" select count(*) as cnt from voyage_rvc_review_command where voyage=? and approve_status='Y' limit 1 ";

	public final static String checkTdrPendingPort=" select distinct string_agg(pol,',' ) pol from ( "
			+ " select   pol,sum(no_of_teus) from loading_summary where approved_by is null  and voyage_id=?  group by pol having sum(no_of_teus)> 0 ) t";
	
	public final static String CHECK_CLOSE_STATUS = " select count(*) as cnt  from ACTUAL_VOYAGE_TIME where voyage_no=? AND status='Close' ";
			//"select status from ACTUAL_VOYAGE_TIME where voyage_no=?";
	
	public final static String GET_INSURANCE_DETAILS = "select charter_liability as charterLiability,awrp awrp,add_comm as addComm,ewri  from voyage  where voyage_id=?";
	
	public final static String CHK_OFF_HIRE = " select count(*) from off_hire where vesselreturned = 'Y' and voyage_id = ? and port_seq = (select min(port_sequence) :: numeric from voyage_port where voyage_id = ? and is_next_voyage ='Y') ";
	
	public final static String get_port_rotation = " select port_rotation from vw_voayge_port_rotation where voyage_id=? ";

	public final static String sgetPortPerformanceNCostOFH_PSA = 
			
			 " select * from "
					 + "(select distinct vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR , "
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
							 + "case when FROM_PORT_ID is not null then   coalesce((select sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100))) as thccost  from cal_thc_cost_psa(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  ,'0') as total , "
							 + "coalesce(vdh.TOTAL_MOVES,'0') as TOTAL_MOVES,vp.PORT_SEQUENCE  ,  coalesce(hours,'0') as hours, coalesce(no_of_cranes,'0') as no_of_cranes  , "
							 + "export_moves+discharge_moves   AS   LOADING_MOVES ,coalesce(AGENCY_TARIFF_USD,'0') as AGENCY_TARIFF, "
							 + "coalesce(PORT_TARIFF_USD,'0') as PORT_TARIFF ,(select status from thc_status(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text)) as thc_status, "
							 + "case when FROM_PORT_ID is not null then  coalesce((select(sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) as thccost "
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
			+ "			 (select distinct vp.voyage_id,FROM_PORT_ID,coalesce(to_char(vah.VESSEL_ARRIVED_HARBOUR,'dd/mm/yyyy hh24:mi:ss'),'') as VESSEL_ARRIVED_HARBOUR , "
			+ "			  coalesce(to_char(vah.BERTHED,'dd/mm/yyyy hh24:mi:ss'),'')  as BERTHED , "
			+ "			   coalesce(to_char(VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss'),'')  as VESSEL_SAILED, "
			+ "			  coalesce(to_char(vdh.unberthed,'dd/mm/yyyy hh24:mi:ss'),'')  as unberthed , "
			+ "			  coalesce(to_char(vah.pilot_on_board,'dd/mm/yyyy hh24:mi:ss'),'')  as pob , "
			+ "			   coalesce(vah.BERTH_NO,'0') as BERTH_NO,coalesce(STAY_HRS+STAY_HRS_CON,'0') as Port_Stay,coalesce(vpe.PORT_DUES,'0') as PORT_DUES, "
			+ "			   coalesce(a.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(coalesce(vdh.MIS_COST,'0') + coalesce(ofh.misc_cost,'0'),0) as MIS_COST, "
			+ "			 coalesce(PORT_TARIFF_USD+coalesce(a.total,0)+coalesce(b.total,0)+coalesce(coalesce(vdh.MIS_COST,'0')+ coalesce(ofh.misc_cost,'0'),'0') + "
			+ "			  case when FROM_PORT_ID is not null then   coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) as thccost  from cal_thc_cost_psa(vp.VOYAGE_ID,from_PORT_id,vp.PORT_SEQUENCE::text) group by port_sequence,from_PORT_id,voyage_id ),0)  else 0 end  ,'0') as total , "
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



public final static String sgetPortCostingValPSA =" select vm.vessel_name as vessel,v.TO_PORT as PORT,to_char(v.ANCHORED,'dd/mm/yyyy hh24:mi:ss') as vessel_arrived_harbour, "+
			"	to_char(v.berthed,'dd/mm/yyyy hh24:mi:ss')as berthed, to_char(d.VESSEL_SAILED,'dd/mm/yyyy hh24:mi:ss') as DEPARTURE_DT,  "+
			"	change(d.hatch_cover_moves) as hatch_cover_moves,change(coalesce(d.GEAR_BOX,'0')) as GEAR_BOX,v.no_of_tugs as no_of_tugs,d.Tugs_For_Sailing as Tugs_For_Sailing,(select coalesce(sum(TOTAL_WEIGHT),'0') from loading_summary where voyage_id= v.VOYAGE_ID and pol = v.TO_PORT  and PORT_SEQUENCE = v.PORT_SEQUENCE and APPROVED_DT is not null) "+ 
			"	as LOAD_TONS, (select coalesce(sum(TOTAL_WEIGHT),'0') from loading_summary where voyage_id= v.VOYAGE_ID and pod = v.TO_PORT AND pod_seq = v.PORT_SEQUENCE and APPROVED_DT is not null) as DISCHARGE_TONS, coalesce(PORT_TARIFF_HDR.AMT_USD,'0') as AMT_USD,coalesce(PORT_TARIFF_HDR.EXG_RATE,'0') as EXG_RATE,  "+
			"	 '0' as LIGHT_DUES,'0' as LIGHT_DUES_CARGO,'-' as OHTER_INFO,CONCAT((case when (v.COMMENTS = ' ' or v.COMMENTS is null) then '-' else "+
			"	  concat('Arrival Remarks: ', v.COMMENTS) end), (case when (d.REMARKS  = ' ' or d.REMARKS  is null) then '-' else  "+
			"	  concat(' Departure Remarks: ', d.REMARKS) end)) as REMARKS,coalesce((select (sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)) thccost from cal_thc_cost_psa(PORT_TARIFF_HDR.VOYAGE_ID,v.TO_PORT,v.PORT_SEQUENCE) group by port_sequence,port,voyage_id ),0) thccost,v.PORT_SEQUENCE:: integer from  vessel_departure_hdr d, vessel_master vm, Vessel_Arrival_Hdr v "
			+ " left outer join  pORT_TARIFF_HDR on PORT_TARIFF_HDR.VOYAGE_ID = v.VOYAGE_ID and  PORT_TARIFF_HDR.PORT_SEQUENCE = v.PORT_SEQUENCE "	
			+ "where "+ 
			"	   v.VESSEL=vm.VESSEL_CODE  and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE and v.VOYAGE_ID= ? order by "+
			"	     v.PORT_SEQUENCE :: integer ";


public final static String GET_THC_AT_UQR_COST_PSA="select port, voyage_id,coalesce((sum(coalesce(cost,0)+(coalesce(cost,0)*(coalesce(service_tax,0)/100)))+max(qahmd_cost)),0) cost from cal_thc_cost_psa where voyage_id=? group by port, voyage_id";


public static final String TERMINAL_STEVEDORE ="with a as (select currency,from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "flexi_20,flexi_40 from "
		+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = ?), "
		+ "b as(  select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40"
		+ " from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ?"
		+"union all "
		+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40" 
		+" from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/CY'  "
		+ " union all "
		+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "
		+ ",c as ( "
		+ "select case when  null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD' then (select value::numeric from EXCHANGE_RATE_TABLE e  where e.currency=a.currency  order by ex_date desc  limit 1) else ex.value::numeric end as exg_rate,b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
		+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
		+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
		+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
		+ "from b inner join a on a.pol= b.pol left join exchange_rate_table ex on ex_date=sailing_dt and ex.currency=a.currency where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
		+ "select round(sum(bcAmountOpr),2) from ("
		+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / exg_rate,'0') as bcAmountOpr from c group by exg_rate " 
		+ "union select 0 ) A";

public static final String TERMINAL_STEVEDORE_NEW ="select round(bcAmountOpr,2) as bcAmountOpr from get_terminal_stevedore_cost(?,?,?) order by  tcAmountOpr desc limit 1";

public static final String TERMINAL_STEVEDORE_NEW_COUNT = " select count(*) from get_terminal_stevedore_cost(?,?,?) ";

public static final String IPA_STEVEDORING_NEW ="select round(bcAmountOpr,2) as bcAmountOpr from get_IPA_stevedoring_cost(?,?,?) order by  tcAmountOpr desc limit 1";


public static final String TALLY = "with a as (select currency,from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "flexi_20,flexi_40 from "
		+ "other_port_cost where rate_type = 'Tally' and pol = ? ), "
		+ "b as(  select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 "
		+ "from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ?  and PORT_SEQUENCE = ?"
		+"union all"
		+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 " 
		+"from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ?  and pod_seq = ? and shipment='FI/CY' "
		+ "union all"
		+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "
		+ ",c as ( "
		+ "select case when  null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD' then (select value::numeric from EXCHANGE_RATE_TABLE e  where e.currency=a.currency  order by ex_date desc  limit 1) else ex.value::numeric end as exg_rate, b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
		+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
		+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
		+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40 ,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
		+ "from b inner join a on a.pol= b.pol left join exchange_rate_table ex on ex_date=sailing_dt and ex.currency=a.currency where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
		+ "select round(sum(bcAmountOpr),2) from ("
		+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / exg_rate,'0') as bcAmountOpr from c  group by exg_rate "
		+ "union select 0 ) A";

public static final String TALLY_NEW = "select round(bcAmountOpr,2) as bcAmountOpr from get_tally_cost(?,?,?) order by  tcAmountOpr desc limit 1";

public static final String AGENYC_CRC = "with a as (select currency,from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "flexi_20,flexi_40 from "
		+ "other_port_cost where rate_type = 'AGENCY CRC' and pol = ? ), "
		+ "b as(  select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 "
		+ "from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ?  and PORT_SEQUENCE = ?"
		+"union all "
		+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 " 
		+"from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ?  and pod_seq = ? and shipment='FI/CY'  "
		+ " union all "
		+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "
		+ ",c as ( "
		+ "select case when  null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD' then (select value::numeric from EXCHANGE_RATE_TABLE e  where e.currency=a.currency  order by ex_date desc  limit 1) else ex.value::numeric end as exg_rate,b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
		+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
		+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
		+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
		+ "from b inner join a on a.pol= b.pol left join exchange_rate_table ex on ex_date=sailing_dt and ex.currency=a.currency where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
		+ "select round(sum(bcAmountOpr),2) from ("
		+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40) / exg_rate,'0') as bcAmountOpr from c group by exg_rate "
		+ "union select 0 ) A";

public static final String AGENYC_CRC_NEW ="select round(bcAmountOpr,2) as bcAmountOpr from get_crc_cost(?,?,?) order by  tcAmountOpr desc limit 1";

public static final String LASHING = "with a as (select currency,from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "flexi_20,flexi_40 from "
		+ "other_port_cost where rate_type = 'Lashing' and pol = ? ), "
		+ "b as(  select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 "
		+ "from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ?  "
		+" union all "
		+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ? and shipment='FI/TK' "
		+ " union all"
		+ " select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK') "
		+ ",c as ( "
		+ "select case when  null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD' then (select value::numeric from EXCHANGE_RATE_TABLE e  where e.currency=a.currency  order by ex_date desc  limit 1) else ex.value::numeric end as exg_rate,b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
		+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
		+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
		+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
		+ "from b inner join a on a.pol= b.pol left join exchange_rate_table ex on ex_date=sailing_dt and  ex.currency=a.currency where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
		+ "select round(sum(bcAmountOpr),2) from ("
		+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+ di20+di40) / exg_rate,'0') as bcAmountOpr from c group by exg_rate "
		+ "union select 0 ) A";

public static final String AUDIT_COST = "select case when (select count(*) from voyage left join voyage_port using (voyage_id)"
		+ " where voyage_id=? "
        +" and vessel_optr not in ('MARSALINER') and from_port_id in ('NSICT','GTI','IJNPT','BMCT','NSIGT'))>0 then 12 else 0 end as bcAmountOpr";

public static final String TALLYLIST="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "flexi_20,flexi_40 from "
		+ "other_port_cost where rate_type ='Tally'), "
		+ "b as( select 'Load' load_type,sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? "
		+ "union all "
		+ "select 'Discharge',sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 "
		+ "from loading_summary where slot_code = 'BA1000' and voyage_id=? and shipment='FI/CY' "
		+ "union all "
		+ "select 'PreDischarge',sailing_dt,?,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "
		+ ",c as ( select b.load_type,b.port_sequence,b.pol,b.voyage_id,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
		+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
		+ "b.imco_20 imco_20cnt,a.imco_20 as imco_20,b.imco_40 imco_40cnt, a.imco_40 as imco_40, "
		+ "b.flexi_20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi_40 flexi_40cnt,a.flexi_40 as flexi_40, "
		+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
		+ "from b inner join a on a.pol = b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt), "
		+ "d as (select case when load_type = 'Load' then 'Load' else 'Discharge' end as voyageNo, "
		+ "case when load_type <> 'PreDischarge' then concat(TRIM(c.port_sequence),'-',c.pol) "
		+ "else concat((select min(vp.port_sequence) from voyage_port vp where vp.from_port_id = c.pol and vp.voyage_id=c.voyage_id ),'-',c.pol) end as pol, "
		+ "sum(m20Cnt)as m20cnt,max(m20)as m20rate,sum(m20Cnt)*max(m20) as m20amt, "
		+ "sum(m40Cnt)as m40cnt,max(m40)as m40rate,sum(m40Cnt)*max(m40) as m40amt, "
		+ "sum(m45Cnt)as m45cnt,max(m45)as m45rate,sum(m45Cnt)*max(m45) as m45amt, "
		+ "sum(d20Cnt)as d20cnt,max(d20)as d20rate,sum(d20Cnt)*max(d20) as d20amt, "
		+ "sum(d40Cnt)as d40cnt,max(d40)as d40rate,sum(d40Cnt)*max(d40)as d40amt, "
		+ "sum(d45Cnt)as d45cnt,max(d45)as d45rate,sum(d45Cnt)*max(d45)as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt)*max(r20)as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40Cnt)*max(r40)as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt)*max(oog20) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt)*max(oog40)as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt)*max(imco_20)as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt)*max(imco_40)as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt)*max(flexi_20)as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt)*max(flexi_40)as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt)*max(di20)as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt)*max(di40)as di40amt "
		+ "from c group by load_type,voyage_id,pol,port_sequence order by pol asc), "
		+ "e as (select voyageno, d.pol, "
		+ "sum(m20cnt)as m20cnt,max(m20rate)as m20rate,sum(m20cnt) * max(m20rate) as m20amt, "
		+ "sum(m40cnt)as m40cnt,max(m40rate)as m40rate,sum(m40cnt) * max(m40rate) as m40amt, "
		+ "sum(m45cnt)as m45cnt,max(m45rate)as m45rate,sum(m45cnt) * max(m45rate) as m45amt, "
		+ "sum(d20cnt)as d20cnt,max(d20rate)as d20rate,sum(d20cnt) * max(d20rate) as d20amt, "
		+ "sum(d40cnt)as d40cnt,max(d40rate)as d40rate,sum(d40cnt) * max(d40rate) as d40amt, "
		+ "sum(d45cnt)as d45cnt,max(d45rate)as d45rate,sum(d45cnt) * max(d45rate) as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20rate)as r20rate,sum(r20cnt) * max(r20rate) as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40rate)as r40rate,sum(r40cnt) * max(r40rate) as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20rate)as oog20rate,sum(oog20cnt) * max(oog20rate) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40rate)as oog40rate,sum(oog40cnt) * max(oog40rate) as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20rate)as imco_20rate,sum(imco_20cnt) * max(imco_20rate) as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40rate)as imco_40rate,sum(imco_40cnt) * max(imco_40rate) as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20rate)as flexi_20rate,sum(flexi_20cnt) * max(flexi_20rate) as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40rate)as flexi_40rate,sum(flexi_40cnt) * max(flexi_40rate) as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20rate)as di20rate,sum(di20cnt) * max(di20rate) as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40rate)as di40rate,sum(di40cnt) * max(di40rate) as di40amt "
		+ "from d group by voyageno, d.pol order by d.pol desc) "
		+ "select *,m20amt+m40amt+m45amt+d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from e";

public static final String TALLYLIST_KRPUS ="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, \n" + 
		"flexi_20,flexi_40 from \n" + 
		"other_port_cost where rate_type ='Tally'), \n" + 
		"b as( select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol='KRPUS'"
		+ " union all "
		+ " select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 " 
		+"from loading_summary where slot_code = 'BA1000' and voyage_id=? and shipment='FI/TK'  "
		+ " union all "
		+ " select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK') " 
		+",c as ( select b.port_sequence,b.pol,b.voyage_id,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt,\n" + 
		"      a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20,\n" + 
		"      b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40,\n" + 
		"      b.imco_20 imco_20cnt,a.imco_20 as imco_20,b.imco_40 imco_40cnt, a.imco_40 as imco_40,\n" + 
		"      b.flexi_20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi_40 flexi_40cnt,a.flexi_40 as flexi_40,\n" + 
		"      b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 \n" + 
		"   from b inner join a on a.pol = b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt),\n" + 
		" d as (select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo,"
		+ "case when voyage_id =? then concat(TRIM(c.port_sequence),'-',c.pol)  else concat(TRIM((select max(c.port_sequence) from c)),'-',c.pol) end as pol, \n" +
		"sum(m20Cnt)as m20cnt,max(m20)as m20rate,sum(m20Cnt)*max(m20) as m20amt,\n" + 
		"sum(m40Cnt)as m40cnt,max(m40)as m40rate,sum(m40Cnt)*max(m40) as m40amt,\n" + 
		"sum(m45Cnt)as m45cnt,max(m45)as m45rate,sum(m45Cnt)*max(m45) as m45amt,\n" + 
		"sum(d20Cnt)as d20cnt,max(d20)as d20rate,sum(d20Cnt)*max(d20) as d20amt,\n" + 
		"sum(d40Cnt)as d40cnt,max(d40)as d40rate,sum(d40Cnt)*max(d40)as d40amt,\n" + 
		"sum(d45Cnt)as d45cnt,max(d45)as d45rate,sum(d45Cnt)*max(d45)as d45amt,\n" + 
		"sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt)*max(r20)as r20amt,\n" + 
		"sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40Cnt)*max(r40)as r40amt,\n" + 
		"sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt)*max(oog20) as oog20amt,\n" + 
		"sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt)*max(oog40)as oog40amt,\n" + 
		"sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt)*max(imco_20)as imco20amt,\n" + 
		"sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt)*max(imco_40)as imco40amt,\n" + 
		"sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt)*max(flexi_20)as flexi20amt,\n" + 
		"sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt)*max(flexi_40)as flexi40amt,\n" + 
		"sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt)*max(di20)as di20amt,\n" + 
		"sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt)*max(di40)as di40amt \n" + 
		" from c group by voyage_id,pol,port_sequence order by pol asc)\n" + 
		" select *,d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from d \n" + 
		"\n" + 
		"\n" + 
		"  ";




public static final String AGENCYLIST="with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "flexi_20,flexi_40 from "
		+ "other_port_cost where rate_type ='AGENCY CRC'), "
		+ "b as( select 'Load' load_type,sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? "
		+ "union all "
		+ "select 'Discharge',sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 "
		+ "from loading_summary where slot_code = 'BA1000' and voyage_id=? and shipment='FI/CY' "
		+ "union all "
		+ "select 'PreDischarge',sailing_dt,?,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where approved_by is not null and (voyage_id,pod,pod_seq::int) in ( select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y') AND SLOT_CODE='BA1000' and shipment='FI/CY') "
		+ ",c as ( select load_type,b.port_sequence,b.pol,b.voyage_id,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt,a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
		+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
		+ "b.imco_20 imco_20cnt,a.imco_20 as imco_20,b.imco_40 imco_40cnt, a.imco_40 as imco_40, "
		+ "b.flexi_20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi_40 flexi_40cnt,a.flexi_40 as flexi_40, "
		+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
		+ "from b inner join a on a.pol = b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt), "
		+ "d as (select case when load_type = 'Load' then 'Load' else 'Discharge' end as voyageNo, "
		+ "case when load_type <> 'PreDischarge' then concat(TRIM(c.port_sequence),'-',c.pol) "
		+ "else concat((select min(vp.port_sequence) from voyage_port vp where vp.from_port_id = c.pol and vp.voyage_id=c.voyage_id ),'-',c.pol) end as pol, "
		+ "sum(m20Cnt)as m20cnt,max(m20)as m20rate,sum(m20Cnt)*max(m20) as m20amt, "
		+ "sum(m40Cnt)as m40cnt,max(m40)as m40rate,sum(m40Cnt)*max(m40) as m40amt, "
		+ "sum(m45Cnt)as m45cnt,max(m45)as m45rate,sum(m45Cnt)*max(m45) as m45amt, "
		+ "sum(d20Cnt)as d20cnt,max(d20)as d20rate,sum(d20Cnt)*max(d20) as d20amt, "
		+ "sum(d40Cnt)as d40cnt,max(d40)as d40rate,sum(d40Cnt)*max(d40)as d40amt, "
		+ "sum(d45Cnt)as d45cnt,max(d45)as d45rate,sum(d45Cnt)*max(d45)as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt)*max(r20)as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40Cnt)*max(r40)as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt)*max(oog20) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt)*max(oog40)as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt)*max(imco_20)as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt)*max(imco_40)as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt)*max(flexi_20)as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt)*max(flexi_40)as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt)*max(di20)as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt)*max(di40)as di40amt "
		+ "from c group by load_type,voyage_id,pol,port_sequence order by pol asc), "
		+ "e as (select voyageno, d.pol, "
		+ "sum(m20cnt)as m20cnt,max(m20rate)as m20rate,sum(m20cnt) * max(m20rate) as m20amt, "
		+ "sum(m40cnt)as m40cnt,max(m40rate)as m40rate,sum(m40cnt) * max(m40rate) as m40amt, "
		+ "sum(m45cnt)as m45cnt,max(m45rate)as m45rate,sum(m45cnt) * max(m45rate) as m45amt, "
		+ "sum(d20cnt)as d20cnt,max(d20rate)as d20rate,sum(d20cnt) * max(d20rate) as d20amt, "
		+ "sum(d40cnt)as d40cnt,max(d40rate)as d40rate,sum(d40cnt) * max(d40rate) as d40amt, "
		+ "sum(d45cnt)as d45cnt,max(d45rate)as d45rate,sum(d45cnt) * max(d45rate) as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20rate)as r20rate,sum(r20cnt) * max(r20rate) as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40rate)as r40rate,sum(r40cnt) * max(r40rate) as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20rate)as oog20rate,sum(oog20cnt) * max(oog20rate) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40rate)as oog40rate,sum(oog40cnt) * max(oog40rate) as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20rate)as imco_20rate,sum(imco_20cnt) * max(imco_20rate) as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40rate)as imco_40rate,sum(imco_40cnt) * max(imco_40rate) as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20rate)as flexi_20rate,sum(flexi_20cnt) * max(flexi_20rate) as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40rate)as flexi_40rate,sum(flexi_40cnt) * max(flexi_40rate) as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20rate)as di20rate,sum(di20cnt) * max(di20rate) as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40rate)as di40rate,sum(di40cnt) * max(di40rate) as di40amt "
		+ "from d group by voyageno, d.pol order by d.pol desc) "
		+ "select *,m20amt+m40amt+m45amt+d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from e";



/*public static final String TERMINAL_STEVEDORE1= "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, \n" + 
		"flexi_20,flexi_40 from \n" + 
		"other_port_cost where rate_type ='TERMINAL STEVEDORE'), \n" + 
		"b as( select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? "
		+"union all "
		+ " select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 " 
		+"from loading_summary where slot_code = 'BA1000' and voyage_id=? and shipment='FI/CY'  "
		+ " union all "
		+ " select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "
		+",c as ( select concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt,\n" + 
		"      a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20,\n" + 
		"      b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40,\n" + 
		"      b.imco_20 imco_20cnt,a.imco_20 as imco_20,b.imco_40 imco_40cnt, a.imco_40 as imco_40,\n" + 
		"      b.flexi_20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi_40 flexi_40cnt,a.flexi_40 as flexi_40,\n" + 
		"      b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 \n" + 
		"   from b inner join a on a.pol = b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt),\n" + 
		" d as (select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo, pol, \n" + 
		"sum(m20Cnt)as m20cnt,max(m20)as m20rate,sum(m20Cnt)*max(m20) as m20amt,\n" + 
		"sum(m40Cnt)as m40cnt,max(m40)as m40rate,sum(m40Cnt)*max(m40) as m40amt,\n" + 
		"sum(m45Cnt)as m45cnt,max(m45)as m45rate,sum(m45Cnt)*max(m45) as m45amt,\n" + 
	    "sum(d20Cnt)as d20cnt,max(d20)as d20rate,sum(d20Cnt)*max(d20) as d20amt,\n" + 
		"sum(d40Cnt)as d40cnt,max(d40)as d40rate,sum(d40Cnt)*max(d40)as d40amt,\n" + 
		"sum(d45Cnt)as d45cnt,max(d45)as d45rate,sum(d45Cnt)*max(d45)as d45amt,\n" + 
		"sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt)*max(r20)as r20amt,\n" + 
		"sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40Cnt)*max(r40)as r40amt,\n" + 
		"sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt)*max(oog20) as oog20amt,\n" + 
		"sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt)*max(oog40)as oog40amt,\n" + 
		"sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt)*max(imco_20)as imco20amt,\n" + 
		"sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt)*max(imco_40)as imco40amt,\n" + 
		"sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt)*max(flexi_20)as flexi20amt,\n" + 
		"sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt)*max(flexi_40)as flexi40amt,\n" + 
		"sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt)*max(di20)as di20amt,\n" + 
		"sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt)*max(di40)as di40amt \n" + 
		" from c group by voyage_id,pol order by voyage_id, pol asc)\n" + 
		" select *,m20amt+m40amt+m45amt+d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from d ";*/

public static final String TERMINAL_STEVEDORE1="with t1 as ( "
		+ "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "flexi_20,flexi_40,'REGULAR' from "
		+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = 'CNNGB' and load_type ='REGULAR'), "
		+ "b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = 'CNNGB'  and flag ='0' "
		+ "union all "
		+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = 'CNNGB' and shipment='FI/CY' and flag ='0' "
		+ "union all "
		+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id='CNNGB' and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' and flag ='0') "
		+ ",c as ( "
		+ "select b.port_sequence,b.pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
		+ "b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
		+ "b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
		+ "a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
		+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40,'REGULAR' "
		+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
		+ "d as (select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo, "
		+ "case when voyage_id = ? then concat(TRIM(c.port_sequence),'-',c.pol)  else concat(TRIM((select max(c.port_sequence) from c)),'-',c.pol) end as pol, "
		+ "sum(m20cnt)as m20cnt,max(m20)as m20rate,sum(m20cnt) * max(m20) as m20amt, "
		+ "sum(m40cnt)as m40cnt,max(m40)as m40rate,sum(m40cnt) * max(m40) as m40amt, "
		+ "sum(m45cnt)as m45cnt,max(m45)as m45rate,sum(m45cnt) * max(m45) as m45amt, "
		+ "sum(d20cnt)as d20cnt,max(d20)as d20rate,sum(d20cnt) * max(d20) as d20amt, "
		+ "sum(d40cnt)as d40cnt,max(d40)as d40rate,sum(d40cnt) * max(d40) as d40amt, "
		+ "sum(d45cnt)as d45cnt,max(d45)as d45rate,sum(d45cnt) * max(d45) as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt) * max(r20) as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40cnt) * max(r40) as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt) * max(oog20) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt) * max(oog40) as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt) * max(imco_20) as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt) * max(imco_40) as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt) * max(flexi_20) as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt) * max(flexi_40) as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt) * max(di20) as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt) * max(di40) as di40amt "
		+ "from c group by voyage_id,pol,port_sequence order by voyage_id, pol asc) "
		+ "select *,m20amt+m40amt+m45amt+d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total,'REGULAR' as loadType from d), "
		+ " "
		+ "t2 as (with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "flexi_20,flexi_40,'TRANSHIPMENT' from "
		+ "other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = 'CNNGB' and load_type <>'REGULAR'), "
		+ "b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = 'CNNGB' and flag :: numeric > 0 "
		+ "union all "
		+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = 'CNNGB' and shipment='FI/CY' and flag :: numeric > 0 "
		+ "union all "
		+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id='CNNGB' and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' and flag :: numeric > 0) "
		+ ",c as ( "
		+ "select b.port_sequence,b.pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
		+ "b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
		+ "b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
		+ "a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
		+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40,'TRANSHIPMENT' "
		+ "from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
		+ "d as (select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo, case when voyage_id = ? then concat(TRIM(c.port_sequence),'-',c.pol)  else concat(TRIM((select max(c.port_sequence) from c)),'-',c.pol) end as pol, "
		+ "sum(m20cnt)as m20cnt,max(m20)as m20rate,sum(m20cnt) * max(m20) as m20amt, "
		+ "sum(m40cnt)as m40cnt,max(m40)as m40rate,sum(m40cnt) * max(m40) as m40amt, "
		+ "sum(m45cnt)as m45cnt,max(m45)as m45rate,sum(m45cnt) * max(m45) as m45amt, "
		+ "sum(d20cnt)as d20cnt,max(d20)as d20rate,sum(d20cnt) * max(d20) as d20amt, "
		+ "sum(d40cnt)as d40cnt,max(d40)as d40rate,sum(d40cnt) * max(d40) as d40amt, "
		+ "sum(d45cnt)as d45cnt,max(d45)as d45rate,sum(d45cnt) * max(d45) as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt) * max(r20) as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40cnt) * max(r40) as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt) * max(oog20) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt) * max(oog40) as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt) * max(imco_20) as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt) * max(imco_40) as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt) * max(flexi_20) as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt) * max(flexi_40) as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt) * max(di20) as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt) * max(di40) as di40amt "
		+ "from c group by voyage_id,pol,port_sequence order by voyage_id, pol asc) "
		+ "select *,m20amt+m40amt+m45amt+d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total,'TRANSHIPMENT' as loadType from d) "
		+ " "
		+ ",CNNGB as ( "
		+ "select t1.voyageNo, t1.pol, "
		+ "sum(m20cnt)as m20cnt,max(m20rate)as m20rate,sum(m20cnt) * max(m20rate) as m20amt, "
		+ "sum(m40cnt)as m40cnt,max(m40rate)as m40rate,sum(m40cnt) * max(m40rate) as m40amt, "
		+ "sum(m45cnt)as m45cnt,max(m45rate)as m45rate,sum(m45cnt) * max(m45rate) as m45amt, "
		+ "sum(d20cnt)as d20cnt,max(d20rate)as d20rate,sum(d20cnt) * max(d20rate) as d20amt, "
		+ "sum(d40cnt)as d40cnt,max(d40rate)as d40rate,sum(d40cnt) * max(d40rate) as d40amt, "
		+ "sum(d45cnt)as d45cnt,max(d45rate)as d45rate,sum(d45cnt) * max(d45rate) as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20rate)as r20rate,sum(r20cnt) * max(r20rate) as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40rate)as r40rate,sum(r40cnt) * max(r40rate) as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20rate)as oog20rate,sum(oog20cnt) * max(oog20rate) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40rate)as oog40rate,sum(oog40cnt) * max(oog40rate) as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20rate)as imco_20rate,sum(imco_20cnt) * max(imco_20rate) as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40rate)as imco_40rate,sum(imco_40cnt) * max(imco_40rate) as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20rate)as flexi_20rate,sum(flexi_20cnt) * max(flexi_20rate) as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40rate)as flexi_40rate,sum(flexi_40cnt) * max(flexi_40rate) as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20rate)as di20rate,sum(di20cnt) * max(di20rate) as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40rate)as di40rate,sum(di40cnt) * max(di40rate) as di40amt, "
		+ "(m20amt+m40amt+m45amt+d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt) total, "
		+ "'REGULAR' as loadType from t1 "
		+ "group by voyageNo,pol "
		+ ",t1.m20amt,t1.m40amt,t1.m45amt,t1.d20amt,t1.d40amt,t1.d45amt,t1.r20amt,t1.r40amt,t1.oog20amt,t1.oog40amt,t1.imco20amt,t1.imco40amt,t1.flexi20amt,t1.flexi40amt,t1.di20amt,t1.di40amt "
		+ "union all "
		+ " "
		+ "select t2.voyageNo, t2.pol, "
		+ "sum(m20cnt)as m20cnt,max(m20rate)as m20rate,sum(m20cnt) * max(m20rate) as m20amt, "
		+ "sum(m40cnt)as m40cnt,max(m40rate)as m40rate,sum(m40cnt) * max(m40rate) as m40amt, "
		+ "sum(m45cnt)as m45cnt,max(m45rate)as m45rate,sum(m45cnt) * max(m45rate) as m45amt, "
		+ "sum(d20cnt)as d20cnt,max(d20rate)as d20rate,sum(d20cnt) * max(d20rate) as d20amt, "
		+ "sum(d40cnt)as d40cnt,max(d40rate)as d40rate,sum(d40cnt) * max(d40rate) as d40amt, "
		+ "sum(d45cnt)as d45cnt,max(d45rate)as d45rate,sum(d45cnt) * max(d45rate) as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20rate)as r20rate,sum(r20cnt) * max(r20rate) as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40rate)as r40rate,sum(r40cnt) * max(r40rate) as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20rate)as oog20rate,sum(oog20cnt) * max(oog20rate) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40rate)as oog40rate,sum(oog40cnt) * max(oog40rate) as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20rate)as imco_20rate,sum(imco_20cnt) * max(imco_20rate) as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40rate)as imco_40rate,sum(imco_40cnt) * max(imco_40rate) as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20rate)as flexi_20rate,sum(flexi_20cnt) * max(flexi_20rate) as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40rate)as flexi_40rate,sum(flexi_40cnt) * max(flexi_40rate) as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20rate)as di20rate,sum(di20cnt) * max(di20rate) as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40rate)as di40rate,sum(di40cnt) * max(di40rate) as di40amt, "
		+ "(m20amt+m40amt+m45amt+d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt) total, "
		+ "'TRANSHIPMENT' as loadType from t2 "
		+ "group by voyageNo,pol "
		+ ",t2.m20amt,t2.m40amt,t2.m45amt,t2.d20amt,t2.d40amt,t2.d45amt,t2.r20amt,t2.r40amt,t2.oog20amt,t2.oog40amt,t2.imco20amt,t2.imco40amt,t2.flexi20amt,t2.flexi40amt,t2.di20amt,t2.di40amt order by voyageNo, pol asc "
		+ "), "
		+ "Oth as(with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "flexi_20,flexi_40,'' :: character varying from "
		+ "other_port_cost where rate_type ='TERMINAL STEVEDORE'), "
		+ "b as( select 'Load' load_type,sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol<>'CNNGB' "
		+ "union all "
		+ "select 'Discharge',sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 "
		+ "from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod<>'CNNGB' and shipment='FI/CY' "
		+ "union all "
		+ "select 'PreDischarge',sailing_dt,?,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id<>'CNNGB' and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY') "
		+ ",c as ( select b.load_type,b.port_sequence,b.pol,b.voyage_id,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
		+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
		+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
		+ "b.imco_20 imco_20cnt,a.imco_20 as imco_20,b.imco_40 imco_40cnt, a.imco_40 as imco_40, "
		+ "b.flexi_20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi_40 flexi_40cnt,a.flexi_40 as flexi_40, "
		+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 ,'' ::character varying "
		+ "from b inner join a on a.pol = b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt), "
		+ "d as (select case when load_type = 'Load' then 'Load' else 'Discharge' end as voyageNo, "
		+ "case when load_type <> 'PreDischarge' then concat(TRIM(c.port_sequence),'-',c.pol) "
		+ "else concat((select min(vp.port_sequence) from voyage_port vp where vp.from_port_id = c.pol and vp.voyage_id=c.voyage_id ),'-',c.pol) end as pol, "
		+ "sum(m20Cnt)as m20cnt,max(m20)as m20rate,sum(m20Cnt)*max(m20) as m20amt, "
		+ "sum(m40Cnt)as m40cnt,max(m40)as m40rate,sum(m40Cnt)*max(m40) as m40amt, "
		+ "sum(m45Cnt)as m45cnt,max(m45)as m45rate,sum(m45Cnt)*max(m45) as m45amt, "
		+ "sum(d20Cnt)as d20cnt,max(d20)as d20rate,sum(d20Cnt)*max(d20) as d20amt, "
		+ "sum(d40Cnt)as d40cnt,max(d40)as d40rate,sum(d40Cnt)*max(d40)as d40amt, "
		+ "sum(d45Cnt)as d45cnt,max(d45)as d45rate,sum(d45Cnt)*max(d45)as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt)*max(r20)as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40Cnt)*max(r40)as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt)*max(oog20) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt)*max(oog40)as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt)*max(imco_20)as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt)*max(imco_40)as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt)*max(flexi_20)as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt)*max(flexi_40)as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt)*max(di20)as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt)*max(di40)as di40amt "
		+ "from c group by load_type,voyage_id,pol,port_sequence order by voyage_id, pol asc), "
		+ "e as (select voyageno, d.pol, "
		+ "sum(m20cnt)as m20cnt,max(m20rate)as m20rate,sum(m20cnt) * max(m20rate) as m20amt, "
		+ "sum(m40cnt)as m40cnt,max(m40rate)as m40rate,sum(m40cnt) * max(m40rate) as m40amt, "
		+ "sum(m45cnt)as m45cnt,max(m45rate)as m45rate,sum(m45cnt) * max(m45rate) as m45amt, "
		+ "sum(d20cnt)as d20cnt,max(d20rate)as d20rate,sum(d20cnt) * max(d20rate) as d20amt, "
		+ "sum(d40cnt)as d40cnt,max(d40rate)as d40rate,sum(d40cnt) * max(d40rate) as d40amt, "
		+ "sum(d45cnt)as d45cnt,max(d45rate)as d45rate,sum(d45cnt) * max(d45rate) as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20rate)as r20rate,sum(r20cnt) * max(r20rate) as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40rate)as r40rate,sum(r40cnt) * max(r40rate) as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20rate)as oog20rate,sum(oog20cnt) * max(oog20rate) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40rate)as oog40rate,sum(oog40cnt) * max(oog40rate) as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20rate)as imco_20rate,sum(imco_20cnt) * max(imco_20rate) as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40rate)as imco_40rate,sum(imco_40cnt) * max(imco_40rate) as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20rate)as flexi_20rate,sum(flexi_20cnt) * max(flexi_20rate) as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40rate)as flexi_40rate,sum(flexi_40cnt) * max(flexi_40rate) as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20rate)as di20rate,sum(di20cnt) * max(di20rate) as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40rate)as di40rate,sum(di40cnt) * max(di40rate) as di40amt "
		+ "from d group by voyageno, d.pol order by d.pol desc) "
		+ "select *,m20amt+m40amt+m45amt+d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total,'':: character varying as loadType from e ) "
		+ "select * from CNNGB "
		+ "union all "
		+ "select * from Oth";


public static String TERMINAL_STEVEDORE2(String voyageCode,String port) {
	String searchList = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
			+ "			 flexi_20,flexi_40 from "
			+ "			 other_port_cost where rate_type = 'TERMINAL STEVEDORE' ), "
			+ "			 b as(  select  sailing_dt,voyage_id,pol,sum(m20) m20,sum(m40) m40,sum(m45) m45,sum((d20 - di20)) as d20,sum((d40 - di40)) as d40,sum(d45) d45,sum(r20) r20,sum(r40) r40,sum(oog20) oog20,sum(oog40) oog40,sum(imco_20) imco_20,sum(imco_40) imco_40,sum(flexi_20) flexi_20,sum(flexi_40) flexi_40,sum(di20) di20,sum(di40) di40 from loading_summary where voyage_id=? and pol=? and slot_code = 'BA1000' group by sailing_dt,voyage_id,pol ) "
			+ "			 ,c as ( "
			+ "			 select b.pol,b.voyage_id,b.m20 as m20c,b.m40 as m40c,b.m45 as m45c,b.d20 as d20c,b.d40 as d40c,b.d45 as d45c,b.r20 as r20c,b.r40 as r40c,b.oog20 as oog20c,b.oog40 as oog40c,b.imco_20 as imco_20c,b.imco_40 as imco_40c,b.flexi_20 as flexi_20c,b.flexi_40 as flexi_40c,b.di20 as di20c,b.di40 as di40c, "
			+ " "
			+ "a.m20 as m20r,a.m40 as m40r,a.m45 as m45r,a.d20 as d20r,a.d40 as d40r,a.d45 as d45r,a.r20 as r20r,a.r40 as r40r,a.oog20 as oog20r ,a.oog40 as oog40r,a.imco_20 as imco_20r,a.imco_40 as imco_40r, a.flexi_20 as flexi_20r,a.flexi_40 as flexi_40r,di20 as di20r,di40 as di40r, "
			+ " "
			+ "b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
			+ "			 b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
			+ "			 b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
			+ "			 b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
			+ "			 from b inner join a on a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
			+ " "
			+ "			 select  c.pol,c.voyage_id,COALESCE(m20c,'0') m20c,COALESCE(m40c,'0') m40c,COALESCE(m45c,'0') m45c,COALESCE(d20c,'0') d20c,COALESCE(d40c,'0') d40c,COALESCE(d45c,'0') d45c,COALESCE(r20c,'0') r20c,COALESCE(r40c,'0') r40c,COALESCE(oog20c,'0') oog20c,COALESCE(oog40c,'0') oog40c,COALESCE(imco_20c,'0') imco_20c,COALESCE(imco_40c,'0') imco_40c,COALESCE(flexi_20c,'0') flexi_20c,COALESCE(flexi_40c,'0') flexi_40c,COALESCE(di20c,'0') di20c,COALESCE(di40c,'0') di40c, "
			+ " "
			+ "COALESCE(m20r,'0') m20r,COALESCE(m40r,'0') m40r,COALESCE(m45r,'0') m45r,COALESCE(d20r,'0') d20r,COALESCE(d40r,'0') d40r,COALESCE(d45r,'0') d45r,COALESCE(r20r,'0') r20r,COALESCE(r40r,'0') r40r,COALESCE(oog20r,'0') oog20r,COALESCE(oog40r,'0') oog40r,COALESCE(imco_20r,'0') imco_20r,COALESCE(imco_40r,'0') imco_40r,COALESCE(flexi_20r,'0') flexi_20r,COALESCE(flexi_40r,'0') flexi_40r,COALESCE(di20r,'0') di20r,COALESCE(di40r,'0') di40r, "
			+ " "
			+ "COALESCE(m20,'0') m20,COALESCE(m40,'0') m40,COALESCE(m45,'0') m45,COALESCE(d20,'0') d20,COALESCE(d40,'0') d40,COALESCE(d45,'0') d45,COALESCE(r20,'0') r20,COALESCE(r40,'0') r40,COALESCE(oog20,'0') oog20,COALESCE(oog40,'0') oog40,COALESCE(imco_20,'0') imco_20, "
			+ "COALESCE(imco_40,'0') imco_40,COALESCE(flexi_20,'0') flexi_20,COALESCE(flexi_40,'0') flexi_40, COALESCE(di20,'0') di20,COALESCE(di40,'0') di40 from c";
			
	return searchList;
}

public static final String LASHING_Galex_Cix = "with a as (select 'SGD'::text as currency,'01/01/2018' , now(), ?, 3 as m20, 3 as m40, 3 as m45, 3 as d20, 3 as d40, 3 as d45, 3 as r20, 3 as r40, 3 as oog20, 3 as oog40, 3 as imco_20, 3 as imco_40, "
		+ " 3 as flexi_20, 3 as flexi_40 ), "
		+ "b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 "
		+ "from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ?  "
		+ "union all "
		+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq = ?  "
		+ "union all "
		+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' ) "
		+ ",c as ( "
		+ "select case when  null_or_empty(ex.value::numeric,1)=1 and 'SGD' <> 'USD' then (select value::numeric from EXCHANGE_RATE_TABLE e  where e.currency=a.currency  order by ex_date desc  limit 1) else ex.value::numeric end as exg_rate,b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
		+ "b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
		+ "b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
		+ "b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
		+ "from b inner join a on ? = b.pol left join exchange_rate_table ex on ex_date=sailing_dt and ex.currency=a.currency  where coalesce(sailing_dt , now()) between '01/01/2018' and now() ) "
		+ "select round(sum(bcAmountOpr),2) from ("
		+ "select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+imco_20+imco_40+flexi_40+ di20+di40) / exg_rate,'0') as bcAmountOpr from c group by exg_rate "
		+ "union select 0 ) A";

public static final String LASHING_GALEX_CIX_NEW = "select round(bcAmountOpr,2) as bcAmountOpr from get_lashing_cost(?,?,?) order by  tcAmountOpr desc limit 1";



public static final String LASHING_Export_Excel = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, flexi_20,flexi_40 from other_port_cost where rate_type = 'Lashing' ), "
		+ "b as(  select 'Load' load_type,sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol='KRPUS' "
		+ "union all "
		+ "select 'Discharge',sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and shipment='FI/TK' "
		+ "union all "
		+ "select 'PreDischarge',sailing_dt,?,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK' ) "
		+ ",c as ( "
		+ " select b.load_type,b.pol,b.port_sequence,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
		+ " b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
		+ " b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
		+ " a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
		+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40 from b inner join a on "
		+ "a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
		+ "d as (select case when load_type = 'Load' then 'Load' else 'Discharge' end as voyageNo, "
		+ "case when load_type <> 'PreDischarge' then concat(TRIM(c.port_sequence),'-',c.pol) "
		+ "else concat((select min(vp.port_sequence) from voyage_port vp where vp.from_port_id = c.pol and vp.voyage_id=c.voyage_id ),'-',c.pol) end as pol, "
		+ "sum(m20cnt)as m20cnt,max(m20)as m20rate,sum(m20cnt) * max(m20) as m20amt, "
		+ "sum(m40cnt)as m40cnt,max(m40)as m40rate,sum(m40cnt) * max(m40) as m40amt, "
		+ "sum(m45cnt)as m45cnt,max(m45)as m45rate,sum(m45cnt) * max(m45) as m45amt, "
		+ "sum(d20cnt)as d20cnt,max(d20)as d20rate,sum(d20cnt) * max(d20) as d20amt, "
		+ "sum(d40cnt)as d40cnt,max(d40)as d40rate,sum(d40cnt) * max(d40) as d40amt, "
		+ "sum(d45cnt)as d45cnt,max(d45)as d45rate,sum(d45cnt) * max(d45) as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt) * max(r20) as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40cnt) * max(r40) as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt) * max(oog20) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt) * max(oog40) as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt) * max(imco_20) as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt) * max(imco_40) as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt) * max(flexi_20) as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt) * max(flexi_40) as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt) * max(di20) as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt) * max(di40) as di40amt "
		+ "from c group by load_type,voyage_id,pol,port_sequence order by pol,voyage_id desc), "
		+ "e as (select voyageno, d.pol, "
		+ "sum(m20cnt)as m20cnt,max(m20rate)as m20rate,sum(m20cnt) * max(m20rate) as m20amt, "
		+ "sum(m40cnt)as m40cnt,max(m40rate)as m40rate,sum(m40cnt) * max(m40rate) as m40amt, "
		+ "sum(m45cnt)as m45cnt,max(m45rate)as m45rate,sum(m45cnt) * max(m45rate) as m45amt, "
		+ "sum(d20cnt)as d20cnt,max(d20rate)as d20rate,sum(d20cnt) * max(d20rate) as d20amt, "
		+ "sum(d40cnt)as d40cnt,max(d40rate)as d40rate,sum(d40cnt) * max(d40rate) as d40amt, "
		+ "sum(d45cnt)as d45cnt,max(d45rate)as d45rate,sum(d45cnt) * max(d45rate) as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20rate)as r20rate,sum(r20cnt) * max(r20rate) as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40rate)as r40rate,sum(r40cnt) * max(r40rate) as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20rate)as oog20rate,sum(oog20cnt) * max(oog20rate) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40rate)as oog40rate,sum(oog40cnt) * max(oog40rate) as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20rate)as imco_20rate,sum(imco_20cnt) * max(imco_20rate) as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40rate)as imco_40rate,sum(imco_40cnt) * max(imco_40rate) as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20rate)as flexi_20rate,sum(flexi_20cnt) * max(flexi_20rate) as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40rate)as flexi_40rate,sum(flexi_40cnt) * max(flexi_40rate) as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20rate)as di20rate,sum(di20cnt) * max(di20rate) as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40rate)as di40rate,sum(di40cnt) * max(di40rate) as di40amt "
		+ "from d group by voyageno, d.pol order by d.pol desc) "
		+ "select *,m20amt+m40amt+m45amt+d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from e";

/*public static final String LASHING_Export_Excel = "with a as (select from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, flexi_20,flexi_40 from other_port_cost where rate_type = 'Lashing' ), "
		+ "b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol='KRPUS' "
		+ "union all "
		+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and shipment='FI/TK' "
		+ "union all "
		+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/TK' ) "
		+ ",c as ( "
		+ " select b.pol,b.port_sequence,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
		+ " b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
		+ " b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
		+ " a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
		+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40 from b inner join a on "
		+ "a.pol= b.pol where coalesce(sailing_dt , now()) between from_dt and to_dt ), "
		+ "d as (select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo,"
		+ "case when voyage_id = ? then concat(TRIM(c.port_sequence),'-',c.pol)  else concat(TRIM((select max(c.port_sequence) from c)),'-',c.pol) end as pol, "
		+ "sum(m20cnt)as m20cnt,max(m20)as m20rate,sum(m20cnt) * max(m20) as m20amt, "
		+ "sum(m40cnt)as m40cnt,max(m40)as m40rate,sum(m40cnt) * max(m40) as m40amt, "
		+ "sum(m45cnt)as m45cnt,max(m45)as m45rate,sum(m45cnt) * max(m45) as m45amt, "
		+ "sum(d20cnt)as d20cnt,max(d20)as d20rate,sum(d20cnt) * max(d20) as d20amt, "
		+ "sum(d40cnt)as d40cnt,max(d40)as d40rate,sum(d40cnt) * max(d40) as d40amt, "
		+ "sum(d45cnt)as d45cnt,max(d45)as d45rate,sum(d45cnt) * max(d45) as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt) * max(r20) as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40cnt) * max(r40) as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt) * max(oog20) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt) * max(oog40) as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt) * max(imco_20) as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt) * max(imco_40) as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt) * max(flexi_20) as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt) * max(flexi_40) as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt) * max(di20) as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt) * max(di40) as di40amt "
		+ "from c group by voyage_id,pol,port_sequence order by pol,voyage_id asc) "
		+ "select *,m20amt+m40amt+m45amt+d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from d ";*/
		/*+ "where voyageNo = ?";*/

public static final String KRPUS_count = "select count(from_port_id) from voyage_port where voyage_id = ? and from_port_id = 'KRPUS'";

public static final String LASHING_Galex_Cix_Export_Excel = "with a as (select '01/01/2018' , now(),'' as pol,3 as m20,3 as m40,3 as m45,3 as d20,3 as d40,3 as d45,3 as r20,3 as r40,3 as oog20,3 as oog40,3 as imco_20,3 as imco_40,3 as flexi_20,3 as flexi_40 ), "
+ "b as( select 'Load' load_type,sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol<>'KRPUS' "
+ "union all "
+ "select 'Discharge',sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod<>'KRPUS' "
+ "union all "
+ "select 'PreDischarge',sailing_dt,?,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where approved_by is not null and (voyage_id,pod,pod_seq::int) in ( select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y') AND SLOT_CODE='BA1000' and pod<>'KRPUS' ) "
+ ",c as ( "
+ "select b.load_type, b.pol,port_sequence,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
+ "b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
+ "b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
+ "a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40 from b inner join a on "
+ "coalesce(sailing_dt , now()) between '01/01/2018' and now() where coalesce(sailing_dt , now()) between '01/01/2018' and now() ), "
+ "d as (select case when load_type = 'Load' then 'Load' else 'Discharge' end as voyageNo, "
+ "case when load_type <> 'PreDischarge' then concat(TRIM(c.port_sequence),'-',c.pol) "
+ "else concat((select min(vp.port_sequence) from voyage_port vp where vp.from_port_id = c.pol and vp.voyage_id=c.voyage_id ),'-',c.pol) end as pol, "
+ "sum(m20cnt)as m20cnt,max(m20)as m20rate,sum(m20cnt) * max(m20) as m20amt, "
+ "sum(m40cnt)as m40cnt,max(m40)as m40rate,sum(m40cnt) * max(m40) as m40amt, "
+ "sum(m45cnt)as m45cnt,max(m45)as m45rate,sum(m45cnt) * max(m45) as m45amt, "
+ "sum(d20cnt)as d20cnt,max(d20)as d20rate,sum(d20cnt) * max(d20) as d20amt, "
+ "sum(d40cnt)as d40cnt,max(d40)as d40rate,sum(d40cnt) * max(d40) as d40amt, "
+ "sum(d45cnt)as d45cnt,max(d45)as d45rate,sum(d45cnt) * max(d45) as d45amt, "
+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt) * max(r20) as r20amt, "
+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40cnt) * max(r40) as r40amt, "
+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt) * max(oog20) as oog20amt, "
+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt) * max(oog40) as oog40amt, "
+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt) * max(imco_20) as imco20amt, "
+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt) * max(imco_40) as imco40amt, "
+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt) * max(flexi_20) as flexi20amt, "
+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt) * max(flexi_40) as flexi40amt, "
+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt) * max(di20) as di20amt, "
+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt) * max(di40) as di40amt "
+ "from c group by load_type,voyage_id,c.pol,port_sequence order by voyage_id,c.pol desc), "
+ "e as (select voyageno, d.pol, "
+ "sum(m20cnt)as m20cnt,max(m20rate)as m20rate,sum(m20cnt) * max(m20rate) as m20amt, "
+ "sum(m40cnt)as m40cnt,max(m40rate)as m40rate,sum(m40cnt) * max(m40rate) as m40amt, "
+ "sum(m45cnt)as m45cnt,max(m45rate)as m45rate,sum(m45cnt) * max(m45rate) as m45amt, "
+ "sum(d20cnt)as d20cnt,max(d20rate)as d20rate,sum(d20cnt) * max(d20rate) as d20amt, "
+ "sum(d40cnt)as d40cnt,max(d40rate)as d40rate,sum(d40cnt) * max(d40rate) as d40amt, "
+ "sum(d45cnt)as d45cnt,max(d45rate)as d45rate,sum(d45cnt) * max(d45rate) as d45amt, "
+ "sum(r20cnt)as r20cnt,max(r20rate)as r20rate,sum(r20cnt) * max(r20rate) as r20amt, "
+ "sum(r40cnt)as r40cnt,max(r40rate)as r40rate,sum(r40cnt) * max(r40rate) as r40amt, "
+ "sum(oog20cnt)as oog20cnt,max(oog20rate)as oog20rate,sum(oog20cnt) * max(oog20rate) as oog20amt, "
+ "sum(oog40cnt)as oog40cnt,max(oog40rate)as oog40rate,sum(oog40cnt) * max(oog40rate) as oog40amt, "
+ "sum(imco_20cnt)as imco_20cnt,max(imco_20rate)as imco_20rate,sum(imco_20cnt) * max(imco_20rate) as imco20amt, "
+ "sum(imco_40cnt)as imco_40cnt,max(imco_40rate)as imco_40rate,sum(imco_40cnt) * max(imco_40rate) as imco40amt, "
+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20rate)as flexi_20rate,sum(flexi_20cnt) * max(flexi_20rate) as flexi20amt, "
+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40rate)as flexi_40rate,sum(flexi_40cnt) * max(flexi_40rate) as flexi40amt, "
+ "sum(di20cnt)as di20cnt,max(di20rate)as di20rate,sum(di20cnt) * max(di20rate) as di20amt, "
+ "sum(di40cnt)as di40cnt,max(di40rate)as di40rate,sum(di40cnt) * max(di40rate) as di40amt "
+ "from d group by voyageno, d.pol order by d.pol desc) "
+ "select *,m20amt+m40amt+m45amt+d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from e";

public static final String TERMINAL_STEVEDORE_CNNGB ="with t1 as ( (with a as (select  currency,from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "		flexi_20,flexi_40 from "
		+ "		other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol = ? and load_type ='REGULAR') "
		+ "		, b as( "
		+ "		select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ?  and flag ='0' "
		+ "		union all "
		+ "		select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod = ? and pod_seq =? and shipment='FI/CY' and flag ='0' "
		+ "		union all "
		+ "		select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id= ? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' "
		+ "		and flag ='0') "
		+ "		,c as ( "
		+ "		select case when  null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD' then (select value::numeric from EXCHANGE_RATE_TABLE e  where e.currency=a.currency  order by ex_date desc  limit 1) else ex.value::numeric end as exg_rate,b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
		+ "		b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
		+ "		b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
		+ "		b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
		+ "		from b inner join a on a.pol= b.pol left join exchange_rate_table ex on ex_date=coalesce(sailing_dt , now()) and ex.currency=a.currency where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
		+ "		select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40),'0') as tcAmountOpr from c)  ), "
		+ "		t2 as ((with a as (select currency,from_dt , to_dt, pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "		flexi_20,flexi_40 from "
		+ "		other_port_cost where rate_type = 'TERMINAL STEVEDORE' and pol =? and load_type <>'REGULAR'), "
		+ "		b as(  select sailing_dt,voyage_id,pol,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol = ? and PORT_SEQUENCE = ? and flag :: numeric > 0 "
		+ "		union all "
		+ "		select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod =  ? and pod_seq = ?  and shipment='FI/CY' and flag :: numeric > 0 "
		+ "		union all "
		+ "		select sailing_dt,voyage_id,pod,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and shipment='FI/CY' "
		+ "		 and flag :: numeric > 0) "
		+ "		,c as ( "
		+ "		select case when  null_or_empty(ex.value::numeric,1)=1 and a.currency <> 'USD' then (select value::numeric from EXCHANGE_RATE_TABLE e  where e.currency=a.currency  order by ex_date desc  limit 1) else ex.value::numeric end as exg_rate,b.pol,b.voyage_id,b.m20*a.m20 as m20,b.m40*a.m40 as m40,b.m45*a.m45 as m45,b.d20* a.d20 as d20, "
		+ "		b.d40* a.d40 as d40,b.d45*a.d45 as d45,b.r20*a.r20 as r20,b.r40*a.r40 as r40, "
		+ "		b.oog20*a.oog20 as oog20,b.oog40*a.oog40 as oog40,b.imco_20 * a.imco_20 as imco_20,b.imco_40*a.imco_40 as imco_40, "
		+ "		b.flexi_20*a.flexi_40 as flexi_20,b.flexi_40 * a.flexi_40 as flexi_40,b.di20 *  a.imco_20 as di20 ,b.di40 *  a.imco_40 as di40 "
		+ "		from b inner join a on a.pol= b.pol left join exchange_rate_table ex on ex_date=coalesce(sailing_dt , now()) and ex.currency=a.currency where coalesce(sailing_dt , now()) between from_dt and to_dt ) "
		+ "		 "
		+ "		select COALESCE(sum(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_40+ di20+di40)/exg_rate,'0') as tcAmountOpr from c  group by exg_rate)  ) "
		+ "		  "
		+ "		select round(sum(COALESCE(t1.tcamountopr,0)+COALESCE(t2.tcamountopr,0)),2) as tcAmountOpr from t1, t2";


/*public static final String LASHING_Xiamen_1001_Export_Excel = "with a as (select '01/01/2018' , now(),'' as pol,3 as m20,3 as m40,3 as m45,3 as d20,3 as d40,3 as d45,3 as r20,3 as r40,3 as oog20,3 as oog40,3 as imco_20,3 as imco_40,3 as flexi_20,3 as flexi_40 ), "
		+ "b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol<>'KRPUS' and pol='PSA' "
		+ "union all "
		+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod<>'KRPUS' and pod='PSA'"
		+ "union all "
		+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and pod<>'KRPUS' and pod='PSA') "
		+ ",c as ( "
		+ " select concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
		+ " b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
		+ " b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
		+ " a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
		+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40 from b inner join a on "
		+ "coalesce(sailing_dt , now()) between '01/01/2018' and now() where coalesce(sailing_dt , now()) between '01/01/2018' and now() ), "
		+ "d as (select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo, pol, "
		+ "sum(m20cnt)as m20cnt,max(m20)as m20rate,sum(m20cnt) * max(m20) as m20amt, "
		+ "sum(m40cnt)as m40cnt,max(m40)as m40rate,sum(m40cnt) * max(m40) as m40amt, "
		+ "sum(m45cnt)as m45cnt,max(m45)as m45rate,sum(m45cnt) * max(m45) as m45amt, "
		+ "sum(d20cnt)as d20cnt,max(d20)as d20rate,sum(d20cnt) * max(d20) as d20amt, "
		+ "sum(d40cnt)as d40cnt,max(d40)as d40rate,sum(d40cnt) * max(d40) as d40amt, "
		+ "sum(d45cnt)as d45cnt,max(d45)as d45rate,sum(d45cnt) * max(d45) as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt) * max(r20) as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40cnt) * max(r40) as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt) * max(oog20) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt) * max(oog40) as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt) * max(imco_20) as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt) * max(imco_40) as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt) * max(flexi_20) as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt) * max(flexi_40) as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt) * max(di20) as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt) * max(di40) as di40amt "
		+ "from c group by voyage_id,pol order by voyage_id, pol asc) "
		+ "select *,m20amt+m40amt+m45amt+d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from d ";
*/
public static final String LASHING_Xiamen_1001_Export_Excel = "with a as (select '01/01/2018' , now(),'' as pol,3 as m20,3 as m40,3 as m45,3 as d20,3 as d40,3 as d45,3 as r20,3 as r40,3 as oog20,3 as oog40,3 as imco_20,3 as imco_40,3 as flexi_20,3 as flexi_40 ), "
+ "b as(  select sailing_dt,voyage_id,pol,port_sequence,pod,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pol<>'KRPUS' and pol='PSA' "
+ "union all "
+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary where slot_code = 'BA1000' and voyage_id=? and pod<>'KRPUS' and pod='PSA'"
+ "union all "
+ "select sailing_dt,voyage_id,pod,pod_seq,pol,fpod,m20,m40,m45,(d20 - di20) as d20,(d40 - di40) as d40,d45,r20,r40,oog20,oog40,imco_20,imco_40,flexi_20,flexi_40,di20,di40 from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and pod<>'KRPUS' and pod='PSA') "
+ ",c as ( "
+ " select concat(TRIM(b.port_sequence),'-',b.pol)pol,b.voyage_id,b.m20 as m20cnt, a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45, "
+ " b.d20 as d20cnt, a.d20 as d20, b.d40 as d40cnt, a.d40 as d40,b.d45 as d45cnt,a.d45 as d45,b.r20 as r20cnt,a.r20 as r20,b.r40 as r40cnt,a.r40 as r40, "
+ " b.oog20 as oog20cnt,a.oog20 as oog20,b.oog40 as oog40cnt,a.oog40 as oog40,b.imco_20 as imco_20cnt, a.imco_20 as imco_20,b.imco_40 as imco_40cnt, "
+ " a.imco_40 as imco_40, b.flexi_20 as flexi_20cnt,a.flexi_40 as flexi_20, "
+ "b.flexi_40 as flexi_40cnt, a.flexi_40 as flexi_40,b.di20 as di20cnt,a.imco_20 as di20 ,b.di40 as di40cnt,a.imco_40 as di40 from b inner join a on "
+ "coalesce(sailing_dt , now()) between '01/01/2018' and now() where coalesce(sailing_dt , now()) between '01/01/2018' and now() ), "
+ "d as (select case when voyage_id = ? then 'Load' else 'Discharge' end as voyageNo, pol, "
+ "sum(m20cnt)as m20cnt,max(m20)as m20rate,sum(m20cnt) * max(m20) as m20amt, "
+ "sum(m40cnt)as m40cnt,max(m40)as m40rate,sum(m40cnt) * max(m40) as m40amt, "
+ "sum(m45cnt)as m45cnt,max(m45)as m45rate,sum(m45cnt) * max(m45) as m45amt, "
+ "sum(d20cnt)as d20cnt,max(d20)as d20rate,sum(d20cnt) * max(d20) as d20amt, "
+ "sum(d40cnt)as d40cnt,max(d40)as d40rate,sum(d40cnt) * max(d40) as d40amt, "
+ "sum(d45cnt)as d45cnt,max(d45)as d45rate,sum(d45cnt) * max(d45) as d45amt, "
+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt) * max(r20) as r20amt, "
+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40cnt) * max(r40) as r40amt, "
+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt) * max(oog20) as oog20amt, "
+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt) * max(oog40) as oog40amt, "
+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt) * max(imco_20) as imco20amt, "
+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt) * max(imco_40) as imco40amt, "
+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt) * max(flexi_20) as flexi20amt, "
+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt) * max(flexi_40) as flexi40amt, "
+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt) * max(di20) as di20amt, "
+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt) * max(di40) as di40amt "
+ "from c group by voyage_id,pol order by voyage_id, pol asc) "
+ "select *,m20amt+m40amt+m45amt+d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from d ";

public final static String sgetNxtVoy = " select next_voyage from VIEW_PREV_NEXT_VOYAGE  where VOYAGE_ID= ?";

public final static String Additional_Charge_Tally_KRPUS ="with a as (select description,additional_charges ,pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "flexi_20,flexi_40 from "
		+ "vw_krpus_tally_additional_rate ), "
		+ "b as(select voyage,port,port_seq,description,load_type,cost_type,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20 - di20)) as d20, sum((d40 - di40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from additional_charge_da_hdr hdr , additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and cost_type='Tally' group by voyage,port,description,port_seq,load_type,cost_type) "
		+ ",c as ( select b.port,b.voyage,b.port_seq,b.description,a.additional_charges,b.load_type,b.cost_type,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
		+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
		+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
		+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
		+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
		+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
		+ "from b inner join a on a.pol= b.port where a.description=b.description), "
		+ "d as (select concat(TRIM(c.port_seq),'-',c.port) pol,voyage,description description,additional_charges additionalCharge,load_type voyageNo,cost_type costType, "
		+ "sum(m20Cnt)as m20cnt,max(m20)as m20rate,sum(m20Cnt)*max(m20) as m20amt, "
		+ "sum(m40Cnt)as m40cnt,max(m40)as m40rate,sum(m40Cnt)*max(m40) as m40amt, "
		+ "sum(m45Cnt)as m45cnt,max(m45)as m45rate,sum(m45Cnt)*max(m45) as m45amt, "
		+ "sum(d20Cnt)as d20cnt,max(d20)as d20rate,sum(d20Cnt)*max(d20) as d20amt, "
		+ "sum(d40Cnt)as d40cnt,max(d40)as d40rate,sum(d40Cnt)*max(d40)as d40amt, "
		+ "sum(d45Cnt)as d45cnt,max(d45)as d45rate,sum(d45Cnt)*max(d45)as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt)*max(r20)as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40Cnt)*max(r40)as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt)*max(oog20) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt)*max(oog40)as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt)*max(imco_20)as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt)*max(imco_40)as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt)*max(flexi_20)as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt)*max(flexi_40)as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt)*max(di20)as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt)*max(di40)as di40amt "
		+ "from c group by port,voyage,port_seq,description,load_type,cost_type,additional_charges ) "
		+ "select *,d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from d";


public final static String Additional_Charge_Lashing_KRPUS ="with a as (select description,additional_charges,pol,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,imco_20,imco_40, "
		+ "flexi_20,flexi_40 from "
		+ "vw_krpus_lashing_additional_rate ), "
		+ "b as(select voyage,port,port_seq,description,load_type,cost_type,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20 - di20)) as d20, sum((d40 - di40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from additional_charge_da_hdr hdr , additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and cost_type='Lashing' group by voyage,port,description,port_seq,load_type,cost_type) "
		+ ",c as ( select b.port,b.voyage,b.port_seq,b.description,a.additional_charges,b.load_type,b.cost_type,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
		+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
		+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
		+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
		+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
		+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
		+ "from b inner join a on a.pol= b.port where a.description=b.description), "
		+ "d as (select concat(TRIM(c.port_seq),'-',c.port) pol,voyage,description description,additional_charges additionalCharge,load_type voyageNo,cost_type costType, "
		+ "sum(m20Cnt)as m20cnt,max(m20)as m20rate,sum(m20Cnt)*max(m20) as m20amt, "
		+ "sum(m40Cnt)as m40cnt,max(m40)as m40rate,sum(m40Cnt)*max(m40) as m40amt, "
		+ "sum(m45Cnt)as m45cnt,max(m45)as m45rate,sum(m45Cnt)*max(m45) as m45amt, "
		+ "sum(d20Cnt)as d20cnt,max(d20)as d20rate,sum(d20Cnt)*max(d20) as d20amt, "
		+ "sum(d40Cnt)as d40cnt,max(d40)as d40rate,sum(d40Cnt)*max(d40)as d40amt, "
		+ "sum(d45Cnt)as d45cnt,max(d45)as d45rate,sum(d45Cnt)*max(d45)as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt)*max(r20)as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40Cnt)*max(r40)as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt)*max(oog20) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt)*max(oog40)as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt)*max(imco_20)as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt)*max(imco_40)as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt)*max(flexi_20)as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt)*max(flexi_40)as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt)*max(di20)as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt)*max(di40)as di40amt "
		+ "from c group by port,voyage,port_seq,description,load_type,cost_type,additional_charges ) "
		+ "select *,d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from d";


public final static String Additional_Charge_Stevedore_CNSHA ="with a as (select from_dt , to_dt, pol,description,additional_charges, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges tc where "
+ "description = rate_type and pol = 'CNSHA'), "
+ "b as(  select voyage,port,description,port_sequence,load_type,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20 - di20)) as d20, sum((d40 - di40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port='CNSHA' group by voyage,port,description,port_sequence,load_type) "
+ ",c as ( select b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.load_type,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
+ "from b inner join a on a.pol= b.port where a.description=b.description), "
+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges additionalCharge,load_type voyageNo, "
+ "sum(m20Cnt)as m20cnt,max(m20)as m20rate,sum(m20Cnt)*max(m20) as m20amt, "
+ "sum(m40Cnt)as m40cnt,max(m40)as m40rate,sum(m40Cnt)*max(m40) as m40amt, "
+ "sum(m45Cnt)as m45cnt,max(m45)as m45rate,sum(m45Cnt)*max(m45) as m45amt, "
+ "sum(d20Cnt)as d20cnt,max(d20)as d20rate,sum(d20Cnt)*max(d20) as d20amt, "
+ "sum(d40Cnt)as d40cnt,max(d40)as d40rate,sum(d40Cnt)*max(d40)as d40amt, "
+ "sum(d45Cnt)as d45cnt,max(d45)as d45rate,sum(d45Cnt)*max(d45)as d45amt, "
+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt)*max(r20)as r20amt, "
+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40Cnt)*max(r40)as r40amt, "
+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt)*max(oog20) as oog20amt, "
+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt)*max(oog40)as oog40amt, "
+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt)*max(imco_20)as imco20amt, "
+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt)*max(imco_40)as imco40amt, "
+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt)*max(flexi_20)as flexi20amt, "
+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt)*max(flexi_40)as flexi40amt, "
+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt)*max(di20)as di20amt, "
+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt)*max(di40)as di40amt "
+ "from c group by port,voyage,port_sequence,description,load_type,additional_charges ) "
+ "select *,d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from d";


public final static String Additional_Charge_Stevedore_CNXMN = "with a as (select from_dt , to_dt, pol,description,additional_charges, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_XMN tc where "
		+ "description = rate_type and pol = 'CNXMN'), "
		+ "b as(  select voyage,port,description,port_sequence,load_type,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20 - di20)) as d20, sum((d40 - di40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port='CNXMN' group by voyage,port,description,port_sequence,load_type) "
		+ ",c as ( select b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.load_type,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
		+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
		+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
		+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
		+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
		+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
		+ "from b inner join a on a.pol= b.port where a.description=b.description), "
		+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges additionalCharge,load_type voyageNo, "
		+ "sum(m20Cnt)as m20cnt,max(m20)as m20rate,sum(m20Cnt)*max(m20) as m20amt, "
		+ "sum(m40Cnt)as m40cnt,max(m40)as m40rate,sum(m40Cnt)*max(m40) as m40amt, "
		+ "sum(m45Cnt)as m45cnt,max(m45)as m45rate,sum(m45Cnt)*max(m45) as m45amt, "
		+ "sum(d20Cnt)as d20cnt,max(d20)as d20rate,sum(d20Cnt)*max(d20) as d20amt, "
		+ "sum(d40Cnt)as d40cnt,max(d40)as d40rate,sum(d40Cnt)*max(d40)as d40amt, "
		+ "sum(d45Cnt)as d45cnt,max(d45)as d45rate,sum(d45Cnt)*max(d45)as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt)*max(r20)as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40Cnt)*max(r40)as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt)*max(oog20) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt)*max(oog40)as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt)*max(imco_20)as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt)*max(imco_40)as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt)*max(flexi_20)as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt)*max(flexi_40)as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt)*max(di20)as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt)*max(di40)as di40amt "
		+ "from c group by port,voyage,port_sequence,description,load_type,additional_charges ) "
		+ "select *,d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from d";

public final static String Additional_Charge_Stevedore_CNDCB = "with a as (select from_dt , to_dt, pol,description,additional_charges, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_DCB tc where "
		+ "description = rate_type and pol = 'CNDCB'), "
		+ "b as(  select voyage,port,description,port_sequence,load_type,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20 - di20)) as d20, sum((d40 - di40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port='CNDCB' group by voyage,port,description,port_sequence,load_type) "
		+ ",c as ( select b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.load_type,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
		+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
		+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
		+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
		+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
		+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
		+ "from b inner join a on a.pol= b.port where a.description=b.description), "
		+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges additionalCharge,load_type voyageNo, "
		+ "sum(m20Cnt)as m20cnt,max(m20)as m20rate,sum(m20Cnt)*max(m20) as m20amt, "
		+ "sum(m40Cnt)as m40cnt,max(m40)as m40rate,sum(m40Cnt)*max(m40) as m40amt, "
		+ "sum(m45Cnt)as m45cnt,max(m45)as m45rate,sum(m45Cnt)*max(m45) as m45amt, "
		+ "sum(d20Cnt)as d20cnt,max(d20)as d20rate,sum(d20Cnt)*max(d20) as d20amt, "
		+ "sum(d40Cnt)as d40cnt,max(d40)as d40rate,sum(d40Cnt)*max(d40)as d40amt, "
		+ "sum(d45Cnt)as d45cnt,max(d45)as d45rate,sum(d45Cnt)*max(d45)as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt)*max(r20)as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40Cnt)*max(r40)as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt)*max(oog20) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt)*max(oog40)as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt)*max(imco_20)as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt)*max(imco_40)as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt)*max(flexi_20)as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt)*max(flexi_40)as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt)*max(di20)as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt)*max(di40)as di40amt "
		+ "from c group by port,voyage,port_sequence,description,load_type,additional_charges ) "
		+ "select *,d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from d";

public final static String Additional_Charge_Stevedore_CNTAO = "with a as (select from_dt , to_dt, pol,description,additional_charges, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_TAO tc where "
		+ "description = rate_type and pol = 'CNTAO'), "
		+ "b as(  select voyage,port,description,port_sequence,load_type,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20 - di20)) as d20, sum((d40 - di40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port='CNTAO' group by voyage,port,description,port_sequence,load_type) "
		+ ",c as ( select b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.load_type,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
		+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
		+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
		+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
		+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
		+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
		+ "from b inner join a on a.pol= b.port where a.description=b.description), "
		+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges additionalCharge,load_type voyageNo, "
		+ "sum(m20Cnt)as m20cnt,max(m20)as m20rate,sum(m20Cnt)*max(m20) as m20amt, "
		+ "sum(m40Cnt)as m40cnt,max(m40)as m40rate,sum(m40Cnt)*max(m40) as m40amt, "
		+ "sum(m45Cnt)as m45cnt,max(m45)as m45rate,sum(m45Cnt)*max(m45) as m45amt, "
		+ "sum(d20Cnt)as d20cnt,max(d20)as d20rate,sum(d20Cnt)*max(d20) as d20amt, "
		+ "sum(d40Cnt)as d40cnt,max(d40)as d40rate,sum(d40Cnt)*max(d40)as d40amt, "
		+ "sum(d45Cnt)as d45cnt,max(d45)as d45rate,sum(d45Cnt)*max(d45)as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt)*max(r20)as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40Cnt)*max(r40)as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt)*max(oog20) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt)*max(oog40)as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt)*max(imco_20)as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt)*max(imco_40)as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt)*max(flexi_20)as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt)*max(flexi_40)as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt)*max(di20)as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt)*max(di40)as di40amt "
		+ "from c group by port,voyage,port_sequence,description,load_type,additional_charges ) "
		+ "select *,d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from d";

public final static String Additional_Charge_Stevedore_CNNGB = "with a as (select from_dt , to_dt, pol,description,additional_charges, round(op.m20*(additional_charges /100),2) m20, round(op.m40*(additional_charges /100),2) m40, round(op.m45*(additional_charges /100),2) m45, round(op.d20*(additional_charges /100),2) d20, round(op.d40*(additional_charges /100),2) d40, round(op.d45*(additional_charges /100),2) d45, round(op.r20*(additional_charges /100),2) r20, round(op.r40*(additional_charges /100),2) r40, round(op.oog20*(additional_charges /100),2) oog20, round(op.oog40*(additional_charges /100),2) oog40, round(op.imco_20*(additional_charges /100),2) imco_20, round(op.imco_40*(additional_charges /100),2) imco_40, round( op.flexi_20*(additional_charges /100),2) flexi_20, round(op.flexi_40*(additional_charges /100),2) flexi_40 from china_other_port_cost op, china_additional_charges_NGB tc where "
		+ "description = rate_type and pol = 'CNNGB'), "
		+ "b as(  select voyage,port,description,port_sequence,load_type,'','',sum(m20) m20, sum(m40) m40, sum(m45) m45, sum((d20 - di20)) as d20, sum((d40 - di40)) as d40, sum(d45) d45, sum(r20) r20, sum(r40) r40, sum(oog20) oog20, sum(oog40) oog40, sum(imco20) imco20, sum(imco40) imco40, sum(flexi20) flexi20, sum(flexi40) flexi40, sum(di20) di20, sum(di40) di40 from china_additional_charge_da_hdr hdr , china_additional_charge_da_dtl dtl where hdr.ach_id = dtl.ach_id and voyage=? and port='CNNGB' group by voyage,port,description,port_sequence,load_type) "
		+ ",c as ( select b.port,b.voyage,b.port_sequence,b.description,a.additional_charges,b.load_type,b.m20 as m20cnt,a.m20 as m20,b.m40 as m40cnt,a.m40 as m40,b.m45 as m45cnt,a.m45 as m45,b.d20 d20Cnt, "
		+ "a.d20 as d20, b.d40 d40Cnt, a.d40 as d40,b.d45 d45Cnt,a.d45 as d45,b.r20 r20cnt,a.r20 as r20, "
		+ "b.r40 r40cnt,a.r40 as r40,b.oog20 oog20cnt,a.oog20 as oog20,b.oog40 oog40cnt,a.oog40 as oog40, "
		+ "b.imco20 imco_20cnt,a.imco_20 as imco_20,b.imco40 imco_40cnt, a.imco_40 as imco_40, "
		+ "b.flexi20 flexi_20cnt,a.flexi_40 as flexi_20,b.flexi40 flexi_40cnt,a.flexi_40 as flexi_40, "
		+ "b.di20 di20cnt,a.imco_20 as di20,b.di40 di40cnt,a.imco_40 as di40 "
		+ "from b inner join a on a.pol= b.port where a.description=b.description), "
		+ "d as (select concat((c.port_sequence),'-',c.port) pol,voyage,description description,additional_charges additionalCharge,load_type voyageNo, "
		+ "sum(m20Cnt)as m20cnt,max(m20)as m20rate,sum(m20Cnt)*max(m20) as m20amt, "
		+ "sum(m40Cnt)as m40cnt,max(m40)as m40rate,sum(m40Cnt)*max(m40) as m40amt, "
		+ "sum(m45Cnt)as m45cnt,max(m45)as m45rate,sum(m45Cnt)*max(m45) as m45amt, "
		+ "sum(d20Cnt)as d20cnt,max(d20)as d20rate,sum(d20Cnt)*max(d20) as d20amt, "
		+ "sum(d40Cnt)as d40cnt,max(d40)as d40rate,sum(d40Cnt)*max(d40)as d40amt, "
		+ "sum(d45Cnt)as d45cnt,max(d45)as d45rate,sum(d45Cnt)*max(d45)as d45amt, "
		+ "sum(r20cnt)as r20cnt,max(r20)as r20rate,sum(r20cnt)*max(r20)as r20amt, "
		+ "sum(r40cnt)as r40cnt,max(r40)as r40rate,sum(r40Cnt)*max(r40)as r40amt, "
		+ "sum(oog20cnt)as oog20cnt,max(oog20)as oog20rate,sum(oog20cnt)*max(oog20) as oog20amt, "
		+ "sum(oog40cnt)as oog40cnt,max(oog40)as oog40rate,sum(oog40cnt)*max(oog40)as oog40amt, "
		+ "sum(imco_20cnt)as imco_20cnt,max(imco_20)as imco_20rate,sum(imco_20cnt)*max(imco_20)as imco20amt, "
		+ "sum(imco_40cnt)as imco_40cnt,max(imco_40)as imco_40rate,sum(imco_40cnt)*max(imco_40)as imco40amt, "
		+ "sum(flexi_20cnt)as flexi_20cnt,max(flexi_20)as flexi_20rate,sum(flexi_20cnt)*max(flexi_20)as flexi20amt, "
		+ "sum(flexi_40cnt)as flexi_40cnt,max(flexi_40)as flexi_40rate,sum(flexi_40cnt)*max(flexi_40)as flexi40amt, "
		+ "sum(di20cnt)as di20cnt,max(di20)as di20rate,sum(di20cnt)*max(di20)as di20amt, "
		+ "sum(di40cnt)as di40cnt,max(di40)as di40rate,sum(di40cnt)*max(di40)as di40amt "
		+ "from c group by port,voyage,port_sequence,description,load_type,additional_charges ) "
		+ "select *,d20amt+d40amt+d45amt+r20amt+r40amt+oog20amt+oog40amt+imco20amt+imco40amt+flexi20amt+flexi40amt+di20amt+di40amt total from d";

public final static String getRVCDetails= " select to_char(rvc.created_dt,'DD/MM/YYYY HH24:MI:SS') as cnt from voyage_rvc_review rvc where voyage= ? and created_by=? order by created_dt desc limit 1 ";

public final static String getActualCompletionDate= " select completion_date as cnt from actual_voyage_time  where status='Close' and voyage_no=? ";

public final static String checkCountRVC= " select count(*) as cnt from voyage_rvc_review_command where voyage= ? ";

public final static String checkCountRVC_Approve = " select count(*) as cnt from voyage_rvc_review_command where voyage= ? and approve_status='Y' ";

public final static String checkCountRVC_review_command_HOD= " select count(*) as cnt from voyage_rvc_review_command where voyage= ?  and hod_status='Y' ";

public final static String checkCountRVC_review_command_Capt = " select count(*) as cnt from voyage_rvc_review_command where voyage= ? and capt_status='Y' ";

public final static String insertVoyageCosting_RVC_Approve = "INSERT INTO voyage_rvc_review_command (voyage, port_rotation, approve_status, rvc_voyage_approve_by, created_by,created_dt,approved_date) VALUES (?, ?, ?, ?, ?, now(), now())";

public final static String updateVoyageCosting_RVC_Approve = "update voyage_rvc_review_command set approve_status=?,approved_date=now(), rvc_voyage_approve_by=?  where voyage=? ";

public final static String insertVoyageCosting_RVC_review_command_HOD = "INSERT INTO voyage_rvc_review_command (voyage, port_rotation, review_hod, command_hod,hod_status,hod_review_by, created_by,created_dt) VALUES (?, ?, ?, ?, ?, ?, ?, now())";

public final static String updateVoyageCosting_RVC_review_command_HOD = "update voyage_rvc_review_command set review_hod=?, command_hod=?,hod_status=?,hod_review_by=? where voyage=? ";

public final static String insertVoyageCosting_RVC_review_command_capt = "INSERT INTO voyage_rvc_review_command (voyage, port_rotation, review_capt, command_capt,capt_status,capt_review_by, created_by,created_dt) VALUES (?, ?, ?, ?, ?, ?, ?, now())";

public final static String updateVoyageCosting_RVC_review_command_capt = "update voyage_rvc_review_command set review_capt=?, command_capt=?,capt_status=?,capt_review_by=? where voyage=? ";

public final static String getRVCReviewStatus_HOD= " select count(*) as cnt from voyage_rvc_review_command rvc where voyage= ? and hod_status='Y' ";

public final static String getRVCReviewStatus_Capt= " select count(*) as cnt1 from voyage_rvc_review_command rvc where voyage= ? and capt_status='Y' ";

public final static String getRVCDetailsReviewed= " select review_hod,command_hod,hod_status,review_capt,command_capt,capt_status from voyage_rvc_review_command rvc where voyage= ?  ";

//public final static String SAVE_PORT_PERFORMANCE="INSERT INTO voyage_details_port_performance( "
//						+ "            voyage_id, from_port_id, vessel_arrived_harbour, berthed, vessel_sailed, "
//						+ "            unberthed, pob, berth_no, port_stay, port_dues, agency_charges, "
//						+ "            mis_cost, total, total_moves, port_sequence, hours, no_of_cranes, "
//						+ "            loading_moves, agency_tariff, port_tariff, thc_status, thccost, "
//						+ "            tsthc, ipastevedoringcos,lo_total_moves,lo_total_teus) "
//						+ "    VALUES (?, ?, ?, ?, ?, "
//						+ "            ?, ?, ?, ?, ?, ?, "
//						+ "            ?, ?, ?, ?, ?, ?, "
//						+ "            ?, ?, ?, ?, ?, "
//						+ "            ?, ?,?,?)";

public final static String SAVE_PORT_PERFORMANCE="INSERT INTO voyage_details_port_performance( "
        + " voyage_id, from_port_id, vessel_arrived_harbour, berthed, vessel_sailed, "
        + " unberthed, pob, berth_no, port_stay, port_dues, agency_charges, "
        + " mis_cost, total, total_moves, port_sequence, hours, no_of_cranes, "
        + " loading_moves, agency_tariff, port_tariff, thc_status, thccost, "
        + " tsthc, ipastevedoringcos, lo_total_moves, lo_total_teus, vessel_pilot_station, anchored, anchored_away, pilot_away, etd, "
        + " commenced_discharge, completed_discharge, commenced_loading, completed_loading, eta_next_port, contacted_pilot_for_sail, pob_for_sailing) "
        + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

public static final String getPOLList = "select pol from other_port_cost where rate_type = 'IPA STEVEDORING' order by pol";

public static final String getGOLSAVTrate = "select coalesce(from_lsmgo_rate,'0') from vw_actual_voyage_time where voyage_id = ? limit 1";

public static final String getFOLSAVTrate = "select coalesce(from_vlsfo_rate,'0') from vw_actual_voyage_time where voyage_id = ? limit 1";

public static final String getFOAVTrate = "select coalesce(from_fo_rate,'0') from vw_actual_voyage_time where voyage_id = ? limit 1";

public static final String getGOAVTrate = "select coalesce(from_to_rate,'0') from vw_actual_voyage_time where voyage_id = ? limit 1";

public static final String CHK_ADHOC_SERVICE = "select * from check_adhoc_service(?) ";

public static final String sgetbunkerCostStockValuesAdhoc = "select * from vw_get_bunker_stock_values_adhoc(?)";

public static final String getCharterAmtForCellCommentsCHJV_NEW_Operations = "  SELECT row_number() over (ORDER BY voyage_id) as srno, voyage_id, to_char(voy_from_dt,'dd/MM/yyyy HH24:mi') fromDate, to_char(voy_to_dt,'dd/MM/yyyy HH24:mi') to_date, charter_hire_amount , fullcharter_hire_amt, days FROM fn_chrtrhire_cost_split_Ch_Jv_rvc(?) ";

public static final String getCharterAmt_NEW_Operations = "with a as ( "
		+ " select U.voyage_id voyage_id,ACTUAL_CHARTER_AMT,charter_hire_amount as full_charter_hire_amount,PROFORMA_CHARTER_COST,coalesce(Y.NOOFDAYS,'0') AS OFFDAYS ,jv_charter_hire_amount,add_commision "
		+ "  from fn_CHARTER_HIRE_MASTER_NEW_rvc(?) u left outer join  VIEW_VOY_OFF_DAYS Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=?  limit 1 "
		+ " ),b as ( "
		+ " select  distinct U.voyage_id voyage_id,  round(coalesce((select sum(fullcharter_hire_amt) from calc_off_hire(U.VOYAGE_ID)),'0'),2) as off_hire_charter_amount, "
		+ "  off_hire_total_fo_rate, off_hire_total_do_rate,off_hire_total_bunkerclaim,off_hire_total_fo_vls_rate,off_hire_total_do_ls_rate "
		+ "		    from fn_CHARTER_HIRE_MASTER_NEW_rvc(?) u left outer join  (select voyage_id, sum(coalesce(off_hire_total_fo_rate,'0')) as off_hire_total_fo_rate,sum(coalesce(off_hire_total_do_rate,'0')) as off_hire_total_do_rate,sum(coalesce(off_hire_total_bunkerclaim,'0')) as off_hire_total_bunkerclaim,sum(coalesce(off_hire_total_fo_vls_rate,'0')) as off_hire_total_fo_vls_rate,sum(coalesce(off_hire_total_do_ls_rate,'0')) as off_hire_total_do_ls_rate from VIEW_VOY_OFF_DAYS group by voyage_id) Y on  U.VOYAGE_ID=Y.VOYAGE_ID where U.voyage_id=? group by U.voyage_id, off_hire_total_fo_rate,off_hire_total_do_rate,off_hire_total_bunkerclaim,off_hire_total_fo_vls_rate,off_hire_total_do_ls_rate "
		+ " ) "
		+ " select a.voyage_id as voyage_id,ACTUAL_CHARTER_AMT,full_charter_hire_amount,PROFORMA_CHARTER_COST,OFFDAYS,jv_charter_hire_amount,off_hire_charter_amount, "
		+ " coalesce(off_hire_total_fo_rate,0.0) as off_hire_total_fo_rate,coalesce(off_hire_total_do_rate,0.0) as off_hire_total_do_rate,coalesce(off_hire_total_bunkerclaim,0.0) as off_hire_total_bunkerclaim,coalesce(off_hire_total_fo_vls_rate,0.0) as off_hire_total_fo_vls_rate,coalesce(off_hire_total_do_ls_rate,0.0) as off_hire_total_do_ls_rate,add_commision,round((PROFORMA_CHARTER_COST-full_charter_hire_amount),2) diff from a,b where a.voyage_id=b.voyage_id";

public static final String getfirstVoyage = "select voyage_id from voyage where vessel_id = ? order by voyage_id limit 1";

public static final String GET_VOYAGE_LIST_FOR_SUPPLIED_QUANTITY_DATE_DESC = " select voyage from supplied_date_desc_voyage_applicable_list ";

public static final String GET_MISC_COST_TOTAL = " select * from get_misc_cost(?,?,?) ";

public static String GET_DEPARTURE_REPORT_COUNT = " select count(*) from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ? ";

public static String GET_DEPARTURE_REPORT_RESTOW_COUNT = " select count(*) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'reStowCost' and cost_type = 'MARSALINER Expenses' ";

public static String GET_DEPARTURE_REPORT_REEFER_COUNT = " select count(*) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'reeferPlug' and cost_type = 'MARSALINER Expenses' ";

public static String GET_DEPARTURE_REPORT_HAZARDOUSCOUNT_COUNT = " select count(*) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'hazardousSurcharge' and cost_type = 'MARSALINER Expenses' ";

public static String GET_DEPARTURE_REPORT_LASHING_UNLASHING_COUNT = " select count(*) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'lashingunlashingCharge' and cost_type = 'MARSALINER Expenses' ";

public static String GET_DEPARTURE_REPORT_ITT_COUNT = " select count(*) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'ittCost' and cost_type = 'MARSALINER Expenses' ";

public static String GET_DEPARTURE_REPORT_OTHERS_COUNT = " select count(*) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'others' and cost_type = 'MARSALINER Expenses' ";

public static String GET_DEPARTURE_REPORT_ETS_EMISSION_TRADING_SCHEME_COUNT = " select count(*) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'etsEmissionTradingScheme' and cost_type = 'MARSALINER Expenses' ";

public static String GET_DEPARTURE_REPORT_RESTOW = " select round(sum((cost / exchange))::numeric) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'reStowCost' and cost_type = 'MARSALINER Expenses' ";

public static String GET_DEPARTURE_REPORT_REEFER = " select round(sum((cost / exchange))::numeric) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'reeferPlug' and cost_type = 'MARSALINER Expenses' ";

public static String GET_DEPARTURE_REPORT_HAZARDOUSCOUNT = " select round(sum((cost / exchange))::numeric) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'hazardousSurcharge' and cost_type = 'MARSALINER Expenses' ";

public static String GET_DEPARTURE_REPORT_LASHING_UNLASHING = " select round(sum((cost / exchange))::numeric) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'lashingunlashingCharge' and cost_type = 'MARSALINER Expenses' ";

public static String GET_DEPARTURE_REPORT_ITT = " select round(sum((cost / exchange))::numeric) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'ittCost' and cost_type = 'MARSALINER Expenses' ";

public static String GET_DEPARTURE_REPORT_OTHERS = " select round(sum((cost / exchange))::numeric) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'others' and cost_type = 'MARSALINER Expenses' ";

public static String GET_DEPARTURE_REPORT_ETS_EMISSION_TRADING_SCHEME = " select round(sum((cost / exchange))::numeric) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'etsEmissionTradingScheme' and cost_type = 'MARSALINER Expenses' ";

public static final String GET_MISC_COST_REMARKS = " select * from get_misc_cost_remarks(?,?,?); ";

public static String GET_DEPARTURE_DES_DETAILS_COUNT = " select count(*) from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and cost_type = 'MARSALINER Expenses' ";

public static String GET_DEPARTURE_REPORT_OTHERS_REMARKS = " select string_agg(remarks,'-') as description from departure_des_detail where departure_id in (select departure_id from vessel_departure_hdr where voyage_no = ? and port_id = ? and port_sequence = ?) and description = 'others' and cost_type = 'MARSALINER Expenses' ";

public static String FO_HS_CONSUMPTION_COUNT = " select count(*) from bunker_consumption where voyage_id = ? and fuel_type = ? ";

public static String GO_HS_CONSUMPTION_COUNT = " select count(*) from bunker_consumption where voyage_id = ? and fuel_type = ? ";

public static String GO_LS_CONSUMPTION_COUNT = " select count(*) from bunker_consumption where voyage_id = ? and fuel_type = ? ";

public static String FO_VLS_CONSUMPTION_COUNT = " select count(*) from bunker_consumption where voyage_id = ? and fuel_type = ? ";

public static final String DELETE_FO_HS_CONSUMPTION = " delete from bunker_consumption where voyage_id = ? and fuel_type = ? ";

public static final String DELETE_GO_HS_CONSUMPTION = " delete from bunker_consumption where voyage_id = ? and fuel_type = ? ";

public static final String DELETE_GO_LS_CONSUMPTION = " delete from bunker_consumption where voyage_id = ? and fuel_type = ? ";

public static final String DELETE_FO_VLS_CONSUMPTION = " delete from bunker_consumption where voyage_id = ? and fuel_type = ? ";

public static final String INSERT_INTO_BUNKER_CONSUM_FO_HS = " insert into bunker_consumption values (?,?,?,?,?) ";

public static final String INSERT_INTO_BUNKER_CONSUM_GO_HS = " insert into bunker_consumption values (?,?,?,?,?) ";
 
public static final String INSERT_INTO_BUNKER_CONSUM_GO_LS = " insert into bunker_consumption values (?,?,?,?,?) ";

public static final String INSERT_INTO_BUNKER_CONSUM_FO_VLS = " insert into bunker_consumption values (?,?,?,?,?) ";

public static final String GET_SUPPLY_COUNT_FO_VLS = " select count(*) from ( select r.VOYAGE_ID,SUPPLIED_DT,FO_QTY as QUANTITY,FO_RATE as RATE_LOCAL_CUR,FO_QTY*FO_RATE as total "
		+ " FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID "
		+ " and r.bunker_type_id=q.bunker_type_id aND Q.VOYAGE_ID = ?  and r.bunker_type_id= ? and   FO_QTY <>0  and FO_RATE<>0  and supplytype <> 'O' "
		+ " order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') desc, quantity asc ) t where QUANTITY <> 0 ";

public static final String GET_SUPPLY_COUNT_GO_LS =   " select count(*) from ( select r.VOYAGE_ID,SUPPLIED_DT,DO_QTY as QUANTITY,DO_RATE as RATE_LOCAL_CUR,DO_QTY*DO_RATE as total "
		+ " FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID "
		+ " and r.bunker_type_id=q.bunker_type_id aND Q.VOYAGE_ID = ?  and r.bunker_type_id= ? and   DO_QTY <>0  and DO_RATE<>0   and supplytype <> 'O' "
		+ " order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') desc, quantity asc ) t where QUANTITY <> 0 ";

public static String FO_HS_CLOSING_STOCK_COUNT = " select count(*) from bunker_closing_stock where voyage_id = ? and fuel_type = ? ";

public static String GO_HS_CLOSING_STOCK_COUNT = " select count(*) from bunker_closing_stock where voyage_id = ? and fuel_type = ? ";

public static String GO_LS_CLOSING_STOCK_COUNT = " select count(*) from bunker_closing_stock where voyage_id = ? and fuel_type = ? ";

public static String FO_VLS_CLOSING_STOCK_COUNT = " select count(*) from bunker_closing_stock where voyage_id = ? and fuel_type = ? ";

public static final String DELETE_FO_HS_CLOSING_STOCK = " delete from bunker_closing_stock where voyage_id = ? and fuel_type = ? ";

public static final String DELETE_GO_HS_CLOSING_STOCK = " delete from bunker_closing_stock where voyage_id = ? and fuel_type = ? ";

public static final String DELETE_GO_LS_CLOSING_STOCK = " delete from bunker_closing_stock where voyage_id = ? and fuel_type = ? ";

public static final String DELETE_FO_VLS_CLOSING_STOCK = " delete from bunker_closing_stock where voyage_id = ? and fuel_type = ? ";

public static final String INSERT_INTO_BUNKER_CLOSING_STOCK_FO_HS = " insert into bunker_closing_stock values (?,?,?,?,?) ";

public static final String INSERT_INTO_BUNKER_CLOSING_STOCK_GO_HS = " insert into bunker_closing_stock values (?,?,?,?,?) ";
 
public static final String INSERT_INTO_BUNKER_CLOSING_STOCK_GO_LS = " insert into bunker_closing_stock values (?,?,?,?,?) ";

public static final String INSERT_INTO_BUNKER_CLOSING_STOCK_FO_VLS = " insert into bunker_closing_stock values (?,?,?,?,?) ";

public static String FO_HS_SUPPLIED_COUNT = " select count(*) from bunker_supply where voyage_id = ? and fuel_type = ? ";

public static String GO_HS_SUPPLIED_COUNT = " select count(*) from bunker_supply where voyage_id = ? and fuel_type = ? ";

public static String GO_LS_SUPPLIED_COUNT = " select count(*) from bunker_supply where voyage_id = ? and fuel_type = ? ";

public static String FO_VLS_SUPPLIED_COUNT = " select count(*) from bunker_supply where voyage_id = ? and fuel_type = ? ";

public static final String DELETE_FO_HS_SUPPLIED = " delete from bunker_supply where voyage_id = ? and fuel_type like ? ";

public static final String DELETE_GO_HS_SUPPLIED = " delete from bunker_supply where voyage_id = ? and fuel_type like ? ";

public static final String DELETE_GO_LS_SUPPLIED = " delete from bunker_supply where voyage_id = ? and fuel_type like ? ";

public static final String DELETE_FO_VLS_SUPPLIED = " delete from bunker_supply where voyage_id = ? and fuel_type like ? ";

public static final String INSERT_INTO_BUNKER_SUPPLIED_FO_HS = " insert into bunker_supply values (?,?,?,?,?) ";

public static final String INSERT_INTO_BUNKER_SUPPLIED_GO_HS = " insert into bunker_supply values (?,?,?,?,?) ";
 
public static final String INSERT_INTO_BUNKER_SUPPLIED_GO_LS = " insert into bunker_supply values (?,?,?,?,?) ";

public static final String INSERT_INTO_BUNKER_SUPPLIED_FO_VLS = " insert into bunker_supply values (?,?,?,?,?) ";

public static final String DELETE_OPENING_STOCK = " delete from bunker_opening_stock where voyage_id = ? ";

public static final String INSERT_INTO_BUNKER_OPENING_STOCK = " insert into bunker_opening_stock values (?,?,?,?,?) ";

public static final String sgetPreviousVoyFoValuesdesc = " select  SL_NO,BUNKER_TYPE :: text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total from ( select ?||'_PRE_VOY' as SL_NO,? as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id and fO_QTY<>0  and fo_rate <> 0 AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID=? )  and r.bunker_type_id=?  order by order_no, SUPPLIED_DT::timestamp desc, q.purchase_ref_no desc) t  ";

public static final String sgetPreviousVoyFoValuesasc = " select  SL_NO,BUNKER_TYPE :: text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total from ( select ?||'_PRE_VOY' as SL_NO,? as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id and fO_QTY<>0  and fo_rate <> 0 AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID=? )  and r.bunker_type_id=?  order by order_no, SUPPLIED_DT::timestamp asc) t  ";

public static final String GET_DF_DATA = "select lo.voyage_id as voyage,lo.pol,lo.pod,no_of_teus,rate,no_of_teus*rate as usd,billing_terms as billofterms from freight_tax_tariff fxt left join loading_summary lo on fxt.pod = lo.pod where lo.voyage_id = ? and lo.pol = 'THLCH' and lo.billing_terms = 'DF' and coalesce(sailing_dt , now()) between from_dt and to_dt";

//public static final String GET_INVOICE_DATA = "select  ROW_NUMBER() OVER (ORDER BY pod) AS sno, voyage_code as voyage,port_code  as pol,pod,debit as usd from general_ledger  where voyage_code = ? and port_code  = 'THLCH' and particulars like '%MIN%'  and sl_no = 0";

//public static final String GET_NOTUESIN_DATA = ""
//		+ "with glusd as ( "
//		+ "select  ROW_NUMBER() OVER (ORDER BY pod) AS sno, voyage_code as voyage,port_code  as pol,pod,debit as usd from general_ledger  where voyage_code = ? and port_code  = 'THLCH' and particulars like '%MIN%'  and sl_no = 0 "
//		+ ") "
//		+ ",bb as( "
//		+ "select  ROW_NUMBER() OVER (ORDER BY lo.pod) AS sno,lo.voyage_id as voyage,lo.pol,lo.pod,lo.fpod,no_of_teus,rate from freight_tax_tariff fxt left join loading_summary lo on fxt.pod = lo.pod where lo.voyage_id = ? and lo.pol = 'THLCH' and lo.billing_terms <> 'DF'  and coalesce(sailing_dt , now()) between from_dt and to_dt "
//		+ ") "
//		+ "select distinct b.sno, voyage_code as voyage,port_code  as pol,gl.pod,no_of_teus,null as rate,usd,null as billofterms from bb b "
//		+ "left join general_ledger gl on  b.pol = gl.port_code and (b.pod = gl.pod or b.fpod = gl.pod) "
//		+ "left outer join glusd on glusd.sno = b.sno "
//		+ "where voyage_code = ? and port_code  = 'THLCH' and particulars like '%MIN%'  and sl_no = 0";

public static final String GET_NOTUESIN_DATA = "select * from FN_FREIGHT_TAX_GET_NOTUESIN_DATA(?)";

public static final String GET_IMPORT_B = "select Type_Im_B,Count_Im_B,Rate_JOD_Im_B,JOD_Im_B from get_im_rebate_b(?)";

public static final String GET_EXPORT_B = "select Type_Ex_B,Count_Ex_B,Rate_JOD_Ex_B,JOD_Ex_B from get_ex_rebate_b(?)";

public static final String GET_IMPORT_C = "select Type_Im_C,Count_Im_C,Rate_JOD_Im_C,JOD_Im_C from get_im_rebate_c(?)";

public static final String GET_EXPORT_C = "select Type_Ex_C,Count_Ex_C,Rate_JOD_Ex_C,JOD_Ex_C from get_ex_rebate_c(?)";

public static final String sgetPreviousVoyFoValuesaseCount = " select count(*) from ( select ?||'_PRE_VOY' as SL_NO,? as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id and fO_QTY<>0  and fo_rate <> 0 AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID=? )  and r.bunker_type_id=?  order by order_no, SUPPLIED_DT::timestamp asc, q.purchase_ref_no asc) t  ";

public static final String sgetPreviousVoyFoValuesPurRefAsc = " select  SL_NO,BUNKER_TYPE :: text||'-'||  row_number() OVER (ORDER BY VOYAGE_ID) ::text as BUNKER_TYPE,voyage_id,SUPPLIED_DT,FO_QTY,FO_RATE,total from ( select ?||'_PRE_VOY' as SL_NO,? as BUNKER_TYPE,r.VOYAGE_ID,SUPPLIED_DT,FO_QTY,FO_RATE,FO_QTY*FO_RATE as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id and fO_QTY<>0  and fo_rate <> 0 AND Q.VOYAGE_ID in (select PRE_VOYAGE from VIEW_PREV_NEXT_VOYAGE where VOYAGE_ID=? )  and r.bunker_type_id=?  order by order_no, SUPPLIED_DT::timestamp asc, q.purchase_ref_no asc) t  ";

public static final String GET_VOYAGE_CLOSING_DELAY_REASON = "SELECT COALESCE((SELECT delay_reason FROM actual_voyage_time WHERE voyage_no = ?), ' - ') AS delay_reason";

public static final String bunkergoSuppliedConsumPurRefAsc = "select ?||'-S-'||row_number() OVER (ORDER BY VOYAGE_ID) ::text as gocheckrow,voyage_id,SUPPLIED_DT,QUANTITY,RATE_LOCAL_CUR,total from ( select r.VOYAGE_ID,SUPPLIED_DT,DO_QTY as QUANTITY,DO_RATE as RATE_LOCAL_CUR,DO_QTY*DO_RATE  as total FROM VIEW_BUNKER_FO_DO_RATE R inner JOIN VIEW_PO_SUPPLIED_FO_DO_QTY Q ON R.BUN_REF_NO=Q.PURCHASE_REF_NO AND R.VOYAGE_ID=Q.VOYAGE_ID   and r.bunker_type_id=q.bunker_type_id aND Q.VOYAGE_ID =?  and r.bunker_type_id= ? and   DO_QTY <>0  and DO_RATE<>0  and supplytype <> 'O' order by  TO_timestamp(SUPPLIED_DT,'dd/mm/yyyy hh24:mi') asc, q.purchase_ref_no asc) t where QUANTITY <>0";

//public static final String GET_BUNKER_CONSUMPTION_DLT = "select port,arrival_departure_dt,vessel_arrived_harbour_eosp, vessel_pilot_station, anchored, anchored_away, pilot_on_board, berthed, pilot_away, \r\n" + 
//		"contacted_pilot_for_sail, pilot_on_board_sail, unberthed, bosp, port_sequence,vslfo_bunker_re_ar_dep,lsmgo_bunker_re_ar_dep,vslfo_bunker_ar_dep,lsmgo_bunker_ar_dep, sno,flag_bunker_consumption,next_voyage_flag from bunker_consumption_calc_oldcalc(?);";

public static final String GET_BUNKER_CONSUMPTION_DLT =
"select port, stage, arrival_departure_dt, port_sequence, " +
"vslfo_bunker_re_ar_dep, lsmgo_bunker_re_ar_dep, vslfo_bunker_ar_dep, lsmgo_bunker_ar_dep, " +
"sno, flag_bunker_consumption, next_voyage_flag from bunker_consumption_calc(?);"; 

public static final String GET_BUNKER_CONSUMPTION_DISTANCE_DLT = "select from_port_id,to_port_id,distance from bunker_Consumption_distance_Calc(?)";

public static final String GET_BUNKER_CONSUMPTION_CURRENT_REEFER_LOADING = " select sum(r20+r40+ri20+ri40) as  rfrsloaded,pol as port ,ls.port_sequence::int as port_sequence from voyage_port vp left join  loading_summary ls on  ls.voyage_id=vp.voyage_id and ls.pol =  vp.from_port_id and LS.port_sequence = VP.port_sequence::varchar where ls.voyage_id =? and is_next_voyage = 'N' group by ls.pol,ls.port_sequence order by ls.port_sequence ";

public static final String GET_BUNKER_CONSUMPTION_ROB = "  select coalesce(sum(r20+r40+ri20+ri40),0) as pre_rob  from loading_summary ls left join  voyage_port vp on  vp.voyage_id=ls.voyage_id and  vp.from_port_id = ls.pod  and vp.port_sequence::varchar = ls.pod_seq   where ls.voyage_id =(select pre_voyage from voyage v where voyage_id =?) and is_next_voyage = 'Y'";

public static final String GET_BUNKER_CONSUMPTION_CURRENT_REEFER_DISCHARGE = " select sum(r20+r40+ri20+ri40) as rfrsdischarge,pod as port,ls.pod_seq::int as port_sequence from voyage_port vp left join  loading_summary ls on  ls.voyage_id=vp.voyage_id and ls.pod =  vp.from_port_id and LS.pod_seq = VP.port_sequence::varchar where ls.voyage_id =? and is_next_voyage = 'N' group by ls.pod,ls.pod_seq,vp.port_sequence order by vp.port_sequence ";

public static final String GET_BUNKER_CONSUMPTION_PREVIOUS_REEFER_DISCHARGE = "  select sum(r20+r40+ri20+ri40) as rfrsdischarge,pod as port,ls.pod_seq::int as port_sequence from voyage_port vp left join  loading_summary ls on  ls.voyage_id=vp.voyage_id and ls.pod =  vp.from_port_id and LS.pod_seq = VP.port_sequence::varchar where ls.voyage_id =(select pre_voyage from voyage v where voyage_id =?) and is_next_voyage = 'Y' group by ls.pod,ls.pod_seq,vp.port_sequence order by vp.port_sequence ";

public static final String GET_portSeq_COUNT = "select count(*) from voyage_port where voyage_id=? and from_port_id in ('NSICT','NSIGT','GTI','IJNPT','BMCT') limit 1";

public static final String CHK_REPO_SERVICE = "select * from check_repo_service(?) ";

public static final String GET_PORT_WISE_BUNKER_CONSUMPTION_VSLFO = "select portcode,consumption,fovlsRate,bunkerCost from getPortWiseBunkerConsumption_VSLFO(?,?)";

public static final String GET_PORT_WISE_BUNKER_CONSUMPTION_LSMGO = "select portcode,consumption,golsRate,bunkerCost from getPortWiseBunkerConsumption_LSMGO(?,?)";

public final static String INSERT_VOYAGE_COSTING_BUNKER_CONSMPTION = "insert into port_wise_voyage_costing_bunker_consumption (voyage,consmption_type, port, consmption, rate, bunker_cost,created_dt) values (?,?,?,?,?,?,now())";

public final static String INSERT_CH_RATE = " insert into port_wise_voyage_costing_bunker_consumption (voyage ,ch_rate) values (?,?)";

public static final String GET_PORT_WISE_CHARTER_HIRE_COST = "select portcode,arrival_date,departure_date,days,ch_rate,ch_cost from getportwise_Charter_Hire_Cost(?)";

public final static String INSERT_VOYAGE_COSTING_CHARTER_HIRE_COST ="insert into port_wise_charter_hire_cost (voyage,portcode, arrival_date, departure_date, days, ch_rate, ch_cost,created_dt) values (?,?,?,?,?,?,?,now())";


// Read-only: off-hire bunker records of a voyage for the Port Wise Bunker Consumption (VSLFO / LSMGO) tables.
// Quantity = from + received - to, amount = quantity x off-hire (from) rate, 0 when vessel returned = 'Y' - same formulas as view VIEW_VOY_OFF_DAYS.
public static final String GET_OFF_HIRE_BUNKER_FOR_PORT_WISE = "select oh.off_hire_sl, oh.voyage_id, v.vessel_id, vm.vessel_name, oh.port_id, oh.port_seq, "
		+ "to_char(oh.off_hire_from,'DD-MM-YYYY HH24:MI') as off_hire_from, to_char(oh.off_hire_to,'DD-MM-YYYY HH24:MI') as off_hire_to, oh.reasons_for_off_hire, "
		+ "oh.vesselreturned, "
		+ "coalesce(oh.from_vlsfo + oh.recd_vlsfo - oh.to_vlsfo, 0) as vlsfo_qty, coalesce(oh.from_vlsfo_rate, 0) as vlsfo_rate, "
		+ "coalesce(oh.from_lsmgo + oh.recd_lsmgo - oh.to_lsmgo, 0) as lsmgo_qty, coalesce(oh.from_lsmgo_rate, 0) as lsmgo_rate "
		+ "from off_hire oh left join voyage v on v.voyage_id = oh.voyage_id left join vessel_master vm on vm.vessel_code = v.vessel_id "
		+ "where oh.voyage_id = ? order by oh.port_seq, oh.off_hire_from, oh.off_hire_sl";

//Read-only: off-hire records of a voyage for the Port Wise Charter Hire Cost sheet (same duration formula as view off_hire_time_tot)
public static final String GET_OFF_HIRE_FOR_PORT_WISE_CHARTER_HIRE = "select oh.off_hire_sl, oh.voyage_id, v.vessel_id, vm.vessel_name, oh.port_id, oh.port_seq, "
		+ "to_char(oh.off_hire_from,'DD-MM-YYYY HH24:MI') as off_hire_from, to_char(oh.off_hire_to,'DD-MM-YYYY HH24:MI') as off_hire_to, oh.reasons_for_off_hire, "
		+ "coalesce(date_part('epoch', oh.off_hire_to - oh.off_hire_from),0)/86400.0 as off_hire_days "
		+ "from off_hire oh left join voyage v on v.voyage_id = oh.voyage_id left join vessel_master vm on vm.vessel_code = v.vessel_id "
		+ "where oh.voyage_id = ? order by oh.port_seq, oh.off_hire_from";



//Queries mapping Arrival Header Fields
public final static String sgetVesselPilotStationDt = " select to_char(vessel_pilot_station,'dd/mm/yyyy hh24:mi:ss') as vessel_pilot_station from vessel_arrival_hdr v,voyage_port vp where vp.voyage_id=v.voyage_id and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE :: numeric and v.voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=? group by vessel_pilot_station order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

public final static String sgetAnchoredDt = " select to_char(anchored,'dd/mm/yyyy hh24:mi:ss') as anchored from vessel_arrival_hdr v,voyage_port vp where vp.voyage_id=v.voyage_id and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE :: numeric and v.voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=? group by anchored order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

public final static String sgetAnchoredAwayDt = " select to_char(anchored_away,'dd/mm/yyyy hh24:mi:ss') as anchored_away from vessel_arrival_hdr v,voyage_port vp where vp.voyage_id=v.voyage_id and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE :: numeric and v.voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=? group by anchored_away order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

public final static String sgetPilotAwayDt = " select to_char(pilot_away,'dd/mm/yyyy hh24:mi:ss') as pilot_away from vessel_arrival_hdr v,voyage_port vp where vp.voyage_id=v.voyage_id and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE :: numeric and v.voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=? group by pilot_away order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

public final static String sgetEtdDt = " select to_char(v.etd,'dd/mm/yyyy hh24:mi:ss') as etd from vessel_arrival_hdr v,voyage_port vp where vp.voyage_id=v.voyage_id and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE :: numeric and v.voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=? group by v.etd order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

//Queries mapping Departure Fields (Using vessel_departure_hdr or view_departure equivalent structural tables)
public final static String sgetCommencedDischargeDt = " select to_char(v.commenced_discharge,'dd/mm/yyyy hh24:mi:ss') as commenced_discharge from vessel_departure_hdr v,voyage_port vp where vp.voyage_id=v.voyage_no and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE :: numeric and v.voyage_no in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=? group by v.commenced_discharge order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

public final static String sgetCompletedDischargeDt = " select to_char(v.completed_discharge,'dd/mm/yyyy hh24:mi:ss') as completed_discharge from vessel_departure_hdr v,voyage_port vp where vp.voyage_id=v.voyage_no and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE :: numeric and v.voyage_no in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=? group by v.completed_discharge order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

public final static String sgetCommencedLoadingDt = " select to_char(v.commenced_loading,'dd/mm/yyyy hh24:mi:ss') as commenced_loading from vessel_departure_hdr v,voyage_port vp where vp.voyage_id=v.voyage_no and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE :: numeric and v.voyage_no in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=? group by v.commenced_loading order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

public final static String sgetCompletedLoadingDt = " select to_char(v.completed_loading,'dd/mm/yyyy hh24:mi:ss') as completed_loading from vessel_departure_hdr v,voyage_port vp where vp.voyage_id=v.voyage_no and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE :: numeric and v.voyage_no in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=? group by v.completed_loading order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

public final static String sgetEtaNextPortDt = " select to_char(v.eta_next_port,'dd/mm/yyyy hh24:mi:ss') as eta_next_port from vessel_departure_hdr v,voyage_port vp where vp.voyage_id=v.voyage_no and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE :: numeric and v.voyage_no in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=? group by v.eta_next_port order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

public final static String sgetContactedPilotForSailDt = " select to_char(v.contacted_pilot_for_sail,'dd/mm/yyyy hh24:mi:ss') as contacted_pilot_for_sail from vessel_departure_hdr v,voyage_port vp where vp.voyage_id=v.voyage_no and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE :: numeric and v.voyage_no in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=? group by contacted_pilot_for_sail order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";

public final static String sgetPobForSailingDt = " select to_char(v.pob_for_sailing,'dd/mm/yyyy hh24:mi:ss') as pob_for_sailing from vessel_departure_hdr v,voyage_port vp where vp.voyage_id=v.voyage_no and v.PORT_SEQUENCE :: numeric=vp.PORT_SEQUENCE :: numeric and v.voyage_no in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id= ? ) and from_port_id=? group by v.pob_for_sailing order by min(v.PORT_SEQUENCE :: numeric) limit 1 ";


}