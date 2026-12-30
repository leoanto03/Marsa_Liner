package com.feedertech.reports.finance.voyageprofitability;

public class VoyageProfitabilityQueryUtil {

	
	public static final String GET_VOY_PROF_REPORT_DATA = "select * from fn_vye_profitability_report(?,?,?,to_date(?,'DD/MM/YYYY'),to_date(?,'DD/MM/YYYY'))";
//	public static final String VIEW_SUMMARY = "select * from fn_vye_profitability_summary(?,?,?,?,?)";
	public static final String VIEW_SUMMARY = "select * from fn_vye_profitability_summary_inv_wise(?,?,?,?,?)";
	public static final String GET_VOY_DET = "select * from fn_rvc_report_temp(?,?,?,?)";

	/*
	 * Voyage utilization (TEU% and tonnage%).
	 * Averages the onboard quantity (robteus / robtons from voyage_rob_details) over
	 * the laden legs of the voyage (robteus > 0, so the final return / discharge-only
	 * port is excluded) and expresses it against vessel capacity:
	 *   TEU%     = avg(onboard TEUs) / vessel_master.nominal_teus
	 *   Tonnage% = avg(onboard tons) / vessel_master.dwt
	 * Capacity columns are varchar, so they are sanitised (strip non-numeric) and
	 * divide-by-zero / non-numeric capacity yields NULL -> shown as '-' by the caller.
	 */
	public static final String GET_VOY_UTILIZATION =
			"select " +
			"  case when nullif(regexp_replace(coalesce(vm.nominal_teus,''),'[^0-9.]','','g'),'')::numeric > 0 " +
			"       then round((100.0 * avg(r.robteus)::numeric / nullif(regexp_replace(vm.nominal_teus,'[^0-9.]','','g'),'')::numeric), 1) " +
			"  end as teu_util_pct, " +
			"  case when nullif(regexp_replace(coalesce(vm.dwt,''),'[^0-9.]','','g'),'')::numeric > 0 " +
			"       then round((100.0 * avg(r.robtons)::numeric / nullif(regexp_replace(vm.dwt,'[^0-9.]','','g'),'')::numeric), 1) " +
			"  end as ton_util_pct, " +
			"  round(avg(r.robteus)::numeric) as avg_onboard_teus, " +
			"  round(avg(r.robtons)::numeric) as avg_onboard_tons " +
			"from voyage_rob_details(?) r " +
			"join voyage v on v.voyage_id = r.voyage_id " +
			"join vessel_master vm on vm.vessel_code = v.vessel_id " +
			"where r.robteus > 0 " +
			"group by vm.nominal_teus, vm.dwt";

}
