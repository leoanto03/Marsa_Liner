package com.feedertech.master.vesselInsuranceValues;

public class VesselInsuranceValuesQueryUtil {

	public static final String list =
		"SELECT v.viv_code AS vivCode, v.vessel_code AS vesselCode, " +
		"vm.vessel_name AS vesselName, " +
		"v.tiv AS tiv, v.hnm_value AS hnmValue, v.iv_value AS ivValue, " +
		"v.loh_value AS lohValue, v.loh_per_day AS lohPerDay, " +
		"v.loh_days_covered AS lohDaysCovered, v.loh_deductible_days AS lohDeductibleDays, " +
		"CASE WHEN COALESCE(v.status,true) = true THEN 'Active' ELSE 'InActive' END AS liststatus, " +
		"COALESCE(v.status,true) AS status, " +
		"emc.emp_name AS createdby, to_char(v.created_date,'DD/MM/YYYY') AS createddate, " +
		"emm.emp_name AS modifiedby, to_char(v.modified_date,'DD/MM/YYYY') AS modifieddate " +
		"FROM vessel_insurance_values v " +
		"LEFT JOIN vessel_master vm ON vm.vessel_code = v.vessel_code " +
		"LEFT JOIN employee_master emc ON emc.emp_id = v.created_by " +
		"LEFT JOIN employee_master emm ON emm.emp_id = v.modified_by " +
		"ORDER BY vm.vessel_name";

	// Used by Insurance Comparison to auto-fill the LEFT side
	public static final String GET_BY_VESSEL =
		"SELECT v.viv_code AS vivCode, v.vessel_code AS vesselCode, " +
		"vm.vessel_name AS vesselName, " +
		"v.tiv AS tiv, v.hnm_value AS hnmValue, v.iv_value AS ivValue, " +
		"v.loh_value AS lohValue, v.loh_per_day AS lohPerDay, " +
		"v.loh_days_covered AS lohDaysCovered, v.loh_deductible_days AS lohDeductibleDays " +
		"FROM vessel_insurance_values v " +
		"LEFT JOIN vessel_master vm ON vm.vessel_code = v.vessel_code " +
		"WHERE v.vessel_code = ? AND COALESCE(v.status,true) = true LIMIT 1";

	public static final String VESSEL_DROPDOWN =
		"SELECT vessel_code AS id, vessel_code || ' - ' || vessel_name AS text " +
		"FROM vessel_master ORDER BY vessel_name";

	public static final String edit_code =
		"SELECT CASE WHEN MAX(viv_code) IS NULL THEN 'VIV0001' " +
		"ELSE 'VIV' || LPAD(CAST(CAST(SUBSTRING(MAX(viv_code),4) AS INT)+1 AS TEXT),4,'0') END " +
		"FROM vessel_insurance_values";

	public static final String insert =
		"INSERT INTO vessel_insurance_values " +
		"(viv_code, vessel_code, tiv, hnm_value, iv_value, loh_value, loh_per_day, " +
		" loh_days_covered, loh_deductible_days, status, created_by, created_date) " +
		"VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now())";

	public static final String edit =
		"SELECT v.viv_code AS vivCode, v.vessel_code AS vesselCode, " +
		"vm.vessel_name AS vesselName, " +
		"v.tiv AS tiv, v.hnm_value AS hnmValue, v.iv_value AS ivValue, " +
		"v.loh_value AS lohValue, v.loh_per_day AS lohPerDay, " +
		"v.loh_days_covered AS lohDaysCovered, v.loh_deductible_days AS lohDeductibleDays, " +
		"COALESCE(v.status,true) AS status, " +
		"to_char(v.created_date,'DD/MM/YYYY') AS createddate, " +
		"to_char(v.modified_date,'DD/MM/YYYY') AS modifieddate, " +
		"emc.emp_name AS createdby, emm.emp_name AS modifiedby " +
		"FROM vessel_insurance_values v " +
		"LEFT JOIN vessel_master vm ON vm.vessel_code = v.vessel_code " +
		"LEFT JOIN employee_master emc ON emc.emp_id = v.created_by " +
		"LEFT JOIN employee_master emm ON emm.emp_id = v.modified_by " +
		"WHERE v.viv_code = ?";

	public static final String update =
		"UPDATE vessel_insurance_values " +
		"SET vessel_code=?, tiv=?, hnm_value=?, iv_value=?, loh_value=?, loh_per_day=?, " +
		"    loh_days_covered=?, loh_deductible_days=?, status=?, " +
		"    modified_by=?, modified_date=now() " +
		"WHERE viv_code=?";

	public static final String CHECK_DUPLICATE_VESSEL =
		"SELECT COUNT(*) FROM vessel_insurance_values WHERE vessel_code = ?";

	public static final String CHECK_DUPLICATE_VESSEL_EXCLUDE =
		"SELECT COUNT(*) FROM vessel_insurance_values WHERE vessel_code = ? AND viv_code <> ?";

	public static final String delete = "DELETE FROM vessel_insurance_values WHERE viv_code = ?";
}
