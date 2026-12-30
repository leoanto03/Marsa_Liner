package com.feedertech.master.partyLiable;

public class PartyLiableQueryUtil {

	// Note: party_liable_master table needs to be created — DDL provided in deploy script
	public static final String list =
		"SELECT pl.party_liable_code AS partyLiableCode, pl.party_liable_name AS partyLiableName, " +
		"CASE WHEN pl.status = true THEN 'Active' ELSE 'InActive' END AS liststatus, pl.status AS status, " +
		"emc.emp_name AS createdby, to_char(pl.created_date,'DD/MM/YYYY') AS createddate, " +
		"emm.emp_name AS modifiedby, to_char(pl.modified_date,'DD/MM/YYYY') AS modifieddate " +
		"FROM party_liable_master pl " +
		"LEFT JOIN employee_master emc ON emc.emp_id = pl.created_by " +
		"LEFT JOIN employee_master emm ON emm.emp_id = pl.modified_by " +
		"ORDER BY pl.party_liable_name";

	// Used by Legal Claim dropdown
	public static final String DROPDOWN =
		"SELECT party_liable_name AS id, party_liable_name AS text " +
		"FROM party_liable_master WHERE COALESCE(status, true) = true ORDER BY party_liable_name";

	public static final String edit_code =
		"SELECT CASE WHEN MAX(party_liable_code) IS NULL THEN 'PL0001' " +
		"ELSE 'PL' || LPAD(CAST(CAST(SUBSTRING(MAX(party_liable_code),3) AS INT)+1 AS TEXT),4,'0') END " +
		"FROM party_liable_master";

	public static final String insert =
		"INSERT INTO party_liable_master (party_liable_code, party_liable_name, status, created_by, created_date) " +
		"VALUES (?, ?, ?, ?, now())";

	public static final String edit =
		"SELECT pl.party_liable_code AS partyLiableCode, pl.party_liable_name AS partyLiableName, pl.status AS status, " +
		"to_char(pl.created_date,'DD/MM/YYYY') AS createddate, to_char(pl.modified_date,'DD/MM/YYYY') AS modifieddate, " +
		"emc.emp_name AS createdby, emm.emp_name AS modifiedby " +
		"FROM party_liable_master pl " +
		"LEFT JOIN employee_master emc ON emc.emp_id = pl.created_by " +
		"LEFT JOIN employee_master emm ON emm.emp_id = pl.modified_by " +
		"WHERE pl.party_liable_code = ?";

	public static final String update =
		"UPDATE party_liable_master SET party_liable_name = ?, status = ?, modified_by = ?, modified_date = now() " +
		"WHERE party_liable_code = ?";

	public static final String CHECK_DUPLICATE_NAME =
		"SELECT COUNT(*) FROM party_liable_master WHERE LOWER(REGEXP_REPLACE(party_liable_name, '\\s+', '', 'g')) = LOWER(REGEXP_REPLACE(?, '\\s+', '', 'g'))";

	public static final String CHECK_DUPLICATE_NAME_EXCLUDE_ID =
		"SELECT COUNT(*) FROM party_liable_master WHERE LOWER(REGEXP_REPLACE(party_liable_name, '\\s+', '', 'g')) = LOWER(REGEXP_REPLACE(?, '\\s+', '', 'g')) AND party_liable_code <> ?";

	public static final String delete = "DELETE FROM party_liable_master WHERE party_liable_code = ?";
}
