package com.feedertech.operations.report.voyagefinancialreport;

public class VoyageFinancialReportQueryUtil {

	public static final String GET_VOYAGE_SUMMARY =
		    "select v.sector_id, vd.vessel, vd.voyage, " +
		    "to_char(commence_date::timestamp,'dd/mm/yyyy hh24:mi') as commencedate, " +
		    "to_char(completion_date::timestamp,'dd/mm/yyyy hh24:mi') as completiondate, " +

		    "round((COALESCE(fo_bunker_consumption_cost::numeric,0) + " +
		    "COALESCE(go_bunker_consumption_cost::numeric,0)),2) as bunkercost, " +

		    "round(COALESCE(pp.agencyCost::numeric,0),2) as agencycost, " +
		    "round(COALESCE(pp.portCost::numeric,0),2) as portcost, " +

		    "round(COALESCE(vsl.total_no_voy_days::numeric,0),2) as rvdays, " +

		    "COALESCE(charter_hire_cost::numeric,0) as charter_hire_cost " +

		    "from voyage_details vd " +
		    "left join voyage v on v.voyage_id=vd.voyage " +
		    "left join view_statement_vsl_particulars vsl on vsl.voyage_id=vd.voyage " +

		    "left join ( " +
		    "   select sum(coalesce(agency_charges::numeric,0)) as agencyCost, " +
		    "          sum(coalesce(port_tariff::numeric,0)) as portCost, " +
		    "          voyage_id " +
		    "   from voyage_details_port_performance " +
		    "   group by voyage_id " +
		    ") pp on pp.voyage_id=vd.voyage " +

		    "where vd.voyage = ?";
	
	
	public static final String GET_STATEMENT_FACTS =
		    "SELECT " +
		    "to_char(commence_date,'dd/mm/yyyy hh24:mi:ss') as commencedate, " +
		    "to_char(completion_date,'dd/mm/yyyy hh24:mi:ss') as completiondate, " +
		    "COALESCE(total_no_voy_days,0) as rvdays, " +
		    "COALESCE(ONHIRE_from_date,'') as onhire " +
		    "FROM view_statement_vsl_particulars " +
		    "WHERE voyage_id = ?";
	
	
	public static final String GET_RV_DAYS =
		    "select COALESCE(total_no_voy_days,0) as rvdays " +
		    "from view_statement_vsl_particulars " +
		    "where voyage_id = ?";
	
	public static final String GET_CHARTER =
		    "select COALESCE(charter_hire_cost,0) as charter_hire_cost " +
		    "from voyage_details " +
		    "where voyage = ?";
	
	public static final String GET_BUNKER =
		    "select " +
		    "COALESCE(fo_bunker_consumption_cost,0) as fo, " +
		    "COALESCE(go_bunker_consumption_cost,0) as go " +
		    "from voyage_details " +
		    "where voyage = ?";
	
	public static final String GET_PORT_DETAILS =
		    "select port_code, " +
		    "COALESCE(port_tariff,0) as portcost, " +
		    "COALESCE(agency_charges,0) as agencycost " +
		    "from voyage_details_port_performance " +
		    "where voyage_id = ?";
	
	
	
}