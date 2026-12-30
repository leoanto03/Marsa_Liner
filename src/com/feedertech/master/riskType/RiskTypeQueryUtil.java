package com.feedertech.master.riskType;

public class RiskTypeQueryUtil {

	// List
	public static final String list =
		"SELECT rt.risk_code AS riskTypeCode, rt.risk_name AS riskTypeName, " +
		"CASE WHEN COALESCE(rt.status, true) = true THEN 'Active' ELSE 'InActive' END AS liststatus, " +
		"COALESCE(rt.status, true) AS status, " +
		"emc.emp_name AS createdby, to_char(rt.created_date,'DD/MM/YYYY') AS createddate, " +
		"emm.emp_name AS modifiedby, to_char(rt.modified_date,'DD/MM/YYYY') AS modifieddate " +
		"FROM risk_type rt " +
		"LEFT JOIN employee_master emc ON emc.emp_id = rt.created_by " +
		"LEFT JOIN employee_master emm ON emm.emp_id = rt.modified_by " +
		"WHERE rt.risk_name IS NOT NULL " +
		"ORDER BY rt.risk_name";

	// Generate next code (R001, R002, ...)
	public static final String edit_code =
		"SELECT CASE WHEN MAX(risk_code) IS NULL OR MAX(risk_code) NOT LIKE 'R%' THEN 'R001' " +
		"ELSE 'R' || LPAD(CAST(CAST(SUBSTRING(MAX(risk_code),2) AS INT)+1 AS TEXT),3,'0') END " +
		"FROM risk_type WHERE risk_code LIKE 'R%'";

	// Insert (risk_id is serial)
	public static final String insert =
		"INSERT INTO risk_type (risk_code, risk_name, status, created_by, created_date) " +
		"VALUES (?, ?, ?, ?, now())";

	// Edit fetch
	public static final String edit =
		"SELECT rt.risk_code AS riskTypeCode, rt.risk_name AS riskTypeName, COALESCE(rt.status,true) AS status, " +
		"to_char(rt.created_date,'DD/MM/YYYY') AS createddate, to_char(rt.modified_date,'DD/MM/YYYY') AS modifieddate, " +
		"emc.emp_name AS createdby, emm.emp_name AS modifiedby " +
		"FROM risk_type rt " +
		"LEFT JOIN employee_master emc ON emc.emp_id = rt.created_by " +
		"LEFT JOIN employee_master emm ON emm.emp_id = rt.modified_by " +
		"WHERE rt.risk_code = ?";

	// Update
	public static final String update =
		"UPDATE risk_type SET risk_name = ?, status = ?, modified_by = ?, modified_date = now() " +
		"WHERE risk_code = ?";

	// Duplicate name check
	public static final String CHECK_DUPLICATE_NAME =
		"SELECT COUNT(*) FROM risk_type WHERE LOWER(REGEXP_REPLACE(risk_name, '\\s+', '', 'g')) = LOWER(REGEXP_REPLACE(?, '\\s+', '', 'g'))";

	public static final String CHECK_DUPLICATE_NAME_EXCLUDE_ID =
		"SELECT COUNT(*) FROM risk_type WHERE LOWER(REGEXP_REPLACE(risk_name, '\\s+', '', 'g')) = LOWER(REGEXP_REPLACE(?, '\\s+', '', 'g')) AND risk_code <> ?";

	public static final String delete = "DELETE FROM risk_type WHERE risk_code = ?";
}
