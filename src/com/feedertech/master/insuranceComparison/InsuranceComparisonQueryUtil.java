package com.feedertech.master.insuranceComparison;

public class InsuranceComparisonQueryUtil {

	public static final String list =
		"SELECT c.comparison_id AS comparisonId, c.comparison_name AS comparisonName, " +
		"to_char(c.comparison_date,'DD/MM/YYYY') AS comparisonDate, " +
		"c.left_broker AS leftBroker, c.right_broker AS rightBroker, " +
		"emc.emp_name AS createdBy, to_char(c.created_date,'DD/MM/YYYY') AS createdDate " +
		"FROM insurance_comparison c " +
		"LEFT JOIN employee_master emc ON emc.emp_id = c.created_by " +
		"ORDER BY c.comparison_id DESC";

	public static final String edit_code =
		"SELECT CASE WHEN MAX(comparison_id) IS NULL THEN 'IC0001' " +
		"ELSE 'IC' || LPAD(CAST(CAST(SUBSTRING(MAX(comparison_id),3) AS INT)+1 AS TEXT),4,'0') END " +
		"FROM insurance_comparison";

	public static final String insert_hdr =
		"INSERT INTO insurance_comparison ( " +
		"  comparison_id, comparison_name, comparison_date, " +
		"  left_broker, left_insurance_company, left_underwriter, left_is_direct_underwriter, " +
		"  left_hnm_rate, left_iv_rate, left_loh_rate, left_ncb_pct, " +
		"  left_addl_disc1, left_addl_disc2, left_addl_disc3, " +
		"  left_loh_days, left_loh_deductible_days, left_warranties, " +
		"  right_broker, right_insurance_company, right_underwriter, right_is_direct_underwriter, " +
		"  right_hnm_rate, right_iv_rate, right_loh_rate, right_ncb_pct, " +
		"  right_addl_disc1, right_addl_disc2, right_addl_disc3, " +
		"  right_loh_days, right_loh_deductible_days, right_warranties, " +
		"  risk_enabled, risk_name, risk_left_hnm_rate, risk_right_hnm_rate, " +
		"  created_by, created_date " +
		") VALUES ( " +
		"  ?, ?, to_date(?, 'DD/MM/YYYY'), " +
		"  ?, ?, ?, ?, " +
		"  ?, ?, ?, ?, " +
		"  ?, ?, ?, " +
		"  ?, ?, ?, " +
		"  ?, ?, ?, ?, " +
		"  ?, ?, ?, ?, " +
		"  ?, ?, ?, " +
		"  ?, ?, ?, " +
		"  ?, ?, ?, ?, " +
		"  ?, now() )";

	public static final String update_hdr =
		"UPDATE insurance_comparison SET " +
		"  comparison_name=?, comparison_date=to_date(?,'DD/MM/YYYY'), " +
		"  left_broker=?, left_insurance_company=?, left_underwriter=?, left_is_direct_underwriter=?, " +
		"  left_hnm_rate=?, left_iv_rate=?, left_loh_rate=?, left_ncb_pct=?, " +
		"  left_addl_disc1=?, left_addl_disc2=?, left_addl_disc3=?, " +
		"  left_loh_days=?, left_loh_deductible_days=?, left_warranties=?, " +
		"  right_broker=?, right_insurance_company=?, right_underwriter=?, right_is_direct_underwriter=?, " +
		"  right_hnm_rate=?, right_iv_rate=?, right_loh_rate=?, right_ncb_pct=?, " +
		"  right_addl_disc1=?, right_addl_disc2=?, right_addl_disc3=?, " +
		"  right_loh_days=?, right_loh_deductible_days=?, right_warranties=?, " +
		"  risk_enabled=?, risk_name=?, risk_left_hnm_rate=?, risk_right_hnm_rate=?, " +
		"  modified_by=?, modified_date=now() " +
		"WHERE comparison_id=?";

	public static final String edit_hdr =
		"SELECT c.comparison_id AS comparisonId, c.comparison_name AS comparisonName, " +
		"to_char(c.comparison_date,'DD/MM/YYYY') AS comparisonDate, " +
		"c.left_broker AS leftBroker, c.left_insurance_company AS leftInsuranceCompany, " +
		"c.left_underwriter AS leftUnderwriter, c.left_is_direct_underwriter AS leftIsDirectUnderwriter, " +
		"c.left_hnm_rate AS leftHnmRate, c.left_iv_rate AS leftIvRate, c.left_loh_rate AS leftLohRate, " +
		"c.left_ncb_pct AS leftNcbPct, c.left_addl_disc1 AS leftAddlDisc1, " +
		"c.left_addl_disc2 AS leftAddlDisc2, c.left_addl_disc3 AS leftAddlDisc3, " +
		"c.left_loh_days AS leftLohDays, c.left_loh_deductible_days AS leftLohDeductibleDays, " +
		"c.left_warranties AS leftWarranties, " +
		"c.right_broker AS rightBroker, c.right_insurance_company AS rightInsuranceCompany, " +
		"c.right_underwriter AS rightUnderwriter, c.right_is_direct_underwriter AS rightIsDirectUnderwriter, " +
		"c.right_hnm_rate AS rightHnmRate, c.right_iv_rate AS rightIvRate, c.right_loh_rate AS rightLohRate, " +
		"c.right_ncb_pct AS rightNcbPct, c.right_addl_disc1 AS rightAddlDisc1, " +
		"c.right_addl_disc2 AS rightAddlDisc2, c.right_addl_disc3 AS rightAddlDisc3, " +
		"c.right_loh_days AS rightLohDays, c.right_loh_deductible_days AS rightLohDeductibleDays, " +
		"c.right_warranties AS rightWarranties, " +
		"c.risk_enabled AS riskEnabled, c.risk_name AS riskName, " +
		"c.risk_left_hnm_rate AS riskLeftHnmRate, c.risk_right_hnm_rate AS riskRightHnmRate, " +
		"emc.emp_name AS createdBy, to_char(c.created_date,'DD/MM/YYYY') AS createdDate " +
		"FROM insurance_comparison c " +
		"LEFT JOIN employee_master emc ON emc.emp_id = c.created_by " +
		"WHERE c.comparison_id = ?";

	public static final String delete_hdr =
		"DELETE FROM insurance_comparison WHERE comparison_id = ?";

	// ---- vessel detail ----

	public static final String insert_vessel =
		"INSERT INTO insurance_comparison_vessel ( " +
		"  comparison_id, vessel_code, tiv, hnm_value, iv_value, loh_value, " +
		"  loh_day_left, loh_day_right, remarks, " +
		"  left_monthly_usd, left_yearly_usd, " +
		"  right_monthly_before_disc, right_monthly_after_disc, right_yearly_usd " +
		") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	public static final String list_vessels =
		"SELECT v.id AS vesselDtlId, v.comparison_id AS comparisonId, v.vessel_code AS vesselCode, " +
		"vm.vessel_name AS vesselName, v.tiv AS tiv, v.hnm_value AS hnmValue, " +
		"v.iv_value AS ivValue, v.loh_value AS lohValue, " +
		"v.loh_day_left AS lohDayLeft, v.loh_day_right AS lohDayRight, v.remarks AS remarks, " +
		"v.left_monthly_usd AS leftMonthlyUsd, v.left_yearly_usd AS leftYearlyUsd, " +
		"v.right_monthly_before_disc AS rightMonthlyBeforeDisc, " +
		"v.right_monthly_after_disc AS rightMonthlyAfterDisc, " +
		"v.right_yearly_usd AS rightYearlyUsd " +
		"FROM insurance_comparison_vessel v " +
		"LEFT JOIN vessel_master vm ON vm.vessel_code = v.vessel_code " +
		"WHERE v.comparison_id = ? ORDER BY vm.vessel_name";

	public static final String delete_vessels_all =
		"DELETE FROM insurance_comparison_vessel WHERE comparison_id = ?";

	// ---- risk-premium detail ----

	public static final String insert_risk =
		"INSERT INTO insurance_comparison_risk ( " +
		"  comparison_id, vessel_code, tiv, hnm_value, iv_value, loh_value, " +
		"  left_monthly_usd, left_yearly_usd, right_monthly_usd, right_yearly_usd " +
		") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	public static final String list_risks =
		"SELECT r.id AS riskDtlId, r.comparison_id AS comparisonId, r.vessel_code AS vesselCode, " +
		"vm.vessel_name AS vesselName, r.tiv AS tiv, r.hnm_value AS hnmValue, " +
		"r.iv_value AS ivValue, r.loh_value AS lohValue, " +
		"r.left_monthly_usd AS leftMonthlyUsd, r.left_yearly_usd AS leftYearlyUsd, " +
		"r.right_monthly_usd AS rightMonthlyUsd, r.right_yearly_usd AS rightYearlyUsd " +
		"FROM insurance_comparison_risk r " +
		"LEFT JOIN vessel_master vm ON vm.vessel_code = r.vessel_code " +
		"WHERE r.comparison_id = ? ORDER BY vm.vessel_name";

	public static final String delete_risks_all =
		"DELETE FROM insurance_comparison_risk WHERE comparison_id = ?";

	// Reuses vendor_master for broker / insurance company / underwriter dropdowns
	public static final String GET_VENDOR_DROPDOWN =
		"SELECT vendor_code AS id, vendor_code || ' - ' || vendor_name AS text " +
		"FROM vendor_master ORDER BY vendor_name";
}
