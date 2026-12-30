package com.feedertech.master.claimType;

public class ClaimTypeQueryUtil {

	// List
	public static final String list =
		"SELECT ct.ct_id AS claimTypeCode, ct.ct_name AS claimTypeName, " +
		"CASE WHEN COALESCE(ct.status, true) = true THEN 'Active' ELSE 'InActive' END AS liststatus, " +
		"COALESCE(ct.status, true) AS status, " +
		"emc.emp_name AS createdby, to_char(ct.created_date,'DD/MM/YYYY') AS createddate, " +
		"emm.emp_name AS modifiedby, to_char(ct.modified_date,'DD/MM/YYYY') AS modifieddate " +
		"FROM claim_type ct " +
		"LEFT JOIN employee_master emc ON emc.emp_id = ct.created_by " +
		"LEFT JOIN employee_master emm ON emm.emp_id = ct.modified_by " +
		"WHERE ct.ct_name IS NOT NULL " +
		"ORDER BY ct.ct_name";

	// Generate next code (CT0001, CT0002, ...)
	public static final String edit_code =
		"SELECT CASE WHEN MAX(ct_id) IS NULL OR MAX(ct_id) NOT LIKE 'CT%' THEN 'CT0001' " +
		"ELSE 'CT' || LPAD(CAST(CAST(SUBSTRING(MAX(ct_id),3) AS INT)+1 AS TEXT),4,'0') END " +
		"FROM claim_type WHERE ct_id LIKE 'CT%'";

	// Insert
	public static final String insert =
		"INSERT INTO claim_type (ct_id, ct_name, status, created_by, created_date) " +
		"VALUES (?, ?, ?, ?, now())";

	// Edit fetch
	public static final String edit =
		"SELECT ct.ct_id AS claimTypeCode, ct.ct_name AS claimTypeName, COALESCE(ct.status,true) AS status, " +
		"to_char(ct.created_date,'DD/MM/YYYY') AS createddate, to_char(ct.modified_date,'DD/MM/YYYY') AS modifieddate, " +
		"emc.emp_name AS createdby, emm.emp_name AS modifiedby " +
		"FROM claim_type ct " +
		"LEFT JOIN employee_master emc ON emc.emp_id = ct.created_by " +
		"LEFT JOIN employee_master emm ON emm.emp_id = ct.modified_by " +
		"WHERE ct.ct_id = ?";

	// Update
	public static final String update =
		"UPDATE claim_type SET ct_name = ?, status = ?, modified_by = ?, modified_date = now() " +
		"WHERE ct_id = ?";

	// Duplicate name check
	public static final String CHECK_DUPLICATE_NAME =
		"SELECT COUNT(*) FROM claim_type WHERE LOWER(REGEXP_REPLACE(ct_name, '\\s+', '', 'g')) = LOWER(REGEXP_REPLACE(?, '\\s+', '', 'g'))";

	public static final String CHECK_DUPLICATE_NAME_EXCLUDE_ID =
		"SELECT COUNT(*) FROM claim_type WHERE LOWER(REGEXP_REPLACE(ct_name, '\\s+', '', 'g')) = LOWER(REGEXP_REPLACE(?, '\\s+', '', 'g')) AND ct_id <> ?";

	public static final String delete = "DELETE FROM claim_type WHERE ct_id = ?";
}
