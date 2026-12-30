package com.feedertech.master.riskReference;

public class RiskReferenceQueryUtil {

	// List
	public static final String list =
		"SELECT rr.risk_ref_id::text AS riskReferenceCode, rr.risk_ref_name AS riskReferenceName, " +
		"CASE WHEN COALESCE(rr.status, true) = true THEN 'Active' ELSE 'InActive' END AS liststatus, " +
		"COALESCE(rr.status, true) AS status, " +
		"emc.emp_name AS createdby, to_char(rr.created_date,'DD/MM/YYYY') AS createddate, " +
		"emm.emp_name AS modifiedby, to_char(rr.modified_date,'DD/MM/YYYY') AS modifieddate " +
		"FROM risk_reference rr " +
		"LEFT JOIN employee_master emc ON emc.emp_id = rr.created_by " +
		"LEFT JOIN employee_master emm ON emm.emp_id = rr.modified_by " +
		"WHERE rr.risk_ref_name IS NOT NULL " +
		"ORDER BY rr.risk_ref_name";

	// Generate next id (numeric, returned as text)
	public static final String edit_code =
		"SELECT CAST(COALESCE(MAX(risk_ref_id),0)+1 AS TEXT) FROM risk_reference";

	// Insert
	public static final String insert =
		"INSERT INTO risk_reference (risk_ref_id, risk_ref_name, status, created_by, created_date) " +
		"VALUES (CAST(? AS INT), ?, ?, ?, now())";

	// Edit fetch
	public static final String edit =
		"SELECT rr.risk_ref_id::text AS riskReferenceCode, rr.risk_ref_name AS riskReferenceName, COALESCE(rr.status,true) AS status, " +
		"to_char(rr.created_date,'DD/MM/YYYY') AS createddate, to_char(rr.modified_date,'DD/MM/YYYY') AS modifieddate, " +
		"emc.emp_name AS createdby, emm.emp_name AS modifiedby " +
		"FROM risk_reference rr " +
		"LEFT JOIN employee_master emc ON emc.emp_id = rr.created_by " +
		"LEFT JOIN employee_master emm ON emm.emp_id = rr.modified_by " +
		"WHERE rr.risk_ref_id = CAST(? AS INT)";

	// Update
	public static final String update =
		"UPDATE risk_reference SET risk_ref_name = ?, status = ?, modified_by = ?, modified_date = now() " +
		"WHERE risk_ref_id = CAST(? AS INT)";

	// Duplicate name check
	public static final String CHECK_DUPLICATE_NAME =
		"SELECT COUNT(*) FROM risk_reference WHERE LOWER(REGEXP_REPLACE(risk_ref_name, '\\s+', '', 'g')) = LOWER(REGEXP_REPLACE(?, '\\s+', '', 'g'))";

	public static final String CHECK_DUPLICATE_NAME_EXCLUDE_ID =
		"SELECT COUNT(*) FROM risk_reference WHERE LOWER(REGEXP_REPLACE(risk_ref_name, '\\s+', '', 'g')) = LOWER(REGEXP_REPLACE(?, '\\s+', '', 'g')) AND risk_ref_id <> CAST(? AS INT)";

	public static final String delete = "DELETE FROM risk_reference WHERE risk_ref_id = CAST(? AS INT)";
}
