package com.feedertech.operations.proformacostandactualvoyagecostcomparison;

public class ProformaQueryUtil {

	// public static String list = " select vd.voyage , v.sector_id
	// ,vd.completiondate ,date_part('epoch'::text,
	// vd.completiondate-vd.commencedate ) / 86400::double precision ,
	// (null_or_empty(v.proforma_days,'0')::numeric+((null_or_empty(v.proforma_hours,0)::numeric+
	// (null_or_empty(v.proforma_mins,0)::int/60))/24))::numeric(18,2)
	// proforma_days ,"
	// + "null_or_empty(v.chater_hire_cost,'0')::numeric proformachartercost,
	// null_or_empty(vd.charter_hire_cost,'0')::numeric actualchartercost, "
	// + "null_or_empty(v.fo_rvbunker_cost,'0')::numeric proforma_fobunkercost,
	// null_or_empty(vd.fo_bunker_consumption_cost,'0')::numeric
	// actual_fo_bunkercost, "
	// + "null_or_empty(v.vlsfo_rvbunker_cost,'0')::numeric
	// proformavlsfobunkercost,
	// null_or_empty(vd.fovls_bunker_consumption_cost,'0')::numeric
	// actual_vlsfobunkercost, "
	// + "null_or_empty(v.go_rvbunker_cost,'0')::numeric proformagobunkercost,
	// null_or_empty(vd.go_bunker_consumption_cost,'0')::numeric
	// actual_go_bunkercost, "
	// + "null_or_empty(v.lsmgo_rvbunker_cost,'0')::numeric
	// proformalsmgobunkercost,
	// null_or_empty(vd.gols_bunker_consumption_cost,'0')::numeric
	// actual_gols_bunkercost , "
	// + "null_or_empty(v.proforma_port_cost,'0')::numeric
	// proforma_port_cost,null_or_empty(vd.net_port_cost,'0')::numeric
	// actual_portcost,"
	// + "null_or_empty(v.misc_cost,'0')::numeric proformamisccost,
	// null_or_empty(vd.misc_cost,'0')::numeric actual_misccsot "
	// + "from voyage_details vd left outer join voyage v on v.voyage_id
	// =vd.voyage "
	// + " where vd.completiondate ::date>=to_date('01/01/2023','dd/mm/yyyy')
	// and vd.completiondate ::date<=to_date('01/01/2023','dd/mm/yyyy') order by
	// vd.completiondate ";
	//
	public static String list = "select vd.voyage , v.sector_id ,TO_CHAR(vd.completiondate, 'DD/MM/YYYY hh24:mi') AS completiondate ,Round(date_part('epoch'::text, vd.completiondate-vd.commencedate ) / 86400::double precision) as difference , (null_or_empty(v.proforma_days,'0')::numeric+((null_or_empty(v.proforma_hours,0)::numeric+ (null_or_empty(v.proforma_mins,0)::int/60))/24))::numeric(18,2) proforma_days , "
			+ "			null_or_empty(v.chater_hire_cost,'0')::numeric(18,2)  proformachartercost, null_or_empty(vd.charter_hire_cost,'0')::numeric(18,2)  actualchartercost,  "
			+ "			null_or_empty(v.fo_rvbunker_cost,'0')::numeric(18,2) proforma_fobunkercost, null_or_empty(vd.fo_bunker_consumption_cost,'0')::numeric(18,2) actual_fo_bunkercost,  "
			+ "			null_or_empty(v.vlsfo_rvbunker_cost,'0')::numeric(18,2) proformavlsfobunkercost, null_or_empty(vd.fovls_bunker_consumption_cost,'0')::numeric(18,2) actual_vlsfobunkercost,   "
			+ "			null_or_empty(v.go_rvbunker_cost,'0')::numeric(18,2) proformagobunkercost, null_or_empty(vd.go_bunker_consumption_cost,'0')::numeric(18,2) actual_go_bunkercost,  "
			+ "			null_or_empty(v.lsmgo_rvbunker_cost,'0')::numeric(18,2) proformalsmgobunkercost, null_or_empty(vd.gols_bunker_consumption_cost,'0')::numeric(18,2) actual_gols_bunkercost ,  "
			+ "			null_or_empty(v.proforma_port_cost,'0')::numeric(18,2) proforma_port_cost,null_or_empty(vd.net_port_cost,'0')::numeric(18,2) actual_portcost, "
			+ "			null_or_empty(v.misc_cost,'0')::numeric(18,2) proformamisccost,  null_or_empty(vd.misc_cost,'0')::numeric(18,2) actual_misccsot , "
			+ "			(null_or_empty(v.chater_hire_cost,'0')::numeric(18,2)+null_or_empty(v.fo_rvbunker_cost,'0')::numeric(18,2)+null_or_empty(v.vlsfo_rvbunker_cost,'0')::numeric(18,2)+null_or_empty(v.go_rvbunker_cost,'0')::numeric(18,2)+null_or_empty(v.lsmgo_rvbunker_cost,'0')::numeric(18,2)+null_or_empty(v.proforma_port_cost,'0')::numeric(18,2)+null_or_empty(v.misc_cost,'0')::numeric(18,2)) totalProforma, "
			+ "			(null_or_empty(vd.charter_hire_cost,'0')::numeric(18,2)+null_or_empty(vd.fo_bunker_consumption_cost,'0')::numeric(18,2)+null_or_empty(vd.fovls_bunker_consumption_cost,'0')::numeric(18,2)+null_or_empty(vd.go_bunker_consumption_cost,'0')::numeric(18,2)+null_or_empty(vd.gols_bunker_consumption_cost,'0')::numeric(18,2)+null_or_empty(vd.net_port_cost,'0')::numeric(18,2)+null_or_empty(vd.misc_cost,'0')::numeric(18,2)) totalActual from voyage_details vd left outer join voyage v on v.voyage_id =vd.voyage " + " where  ";

}
