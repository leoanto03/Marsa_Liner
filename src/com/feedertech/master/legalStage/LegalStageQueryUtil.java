package com.feedertech.master.legalStage;

public class LegalStageQueryUtil {
	//List
	public static final String list = 
		    "SELECT l.legal_code AS legalCode, l.legal_name AS legalName, l.flow_order_no AS flowOrderNo, " +
		    "CASE WHEN l.status = true THEN 'Active' ELSE 'InActive' END AS liststatus, " +
		    "emc.emp_name AS createdby, to_char(l.created_date,'DD/MM/YYYY') AS createddate, " +
		    "emm.emp_name AS modifiedby, to_char(l.modified_date,'DD/MM/YYYY') AS modifieddate " +
		    "FROM legal_stage l " +
		    "LEFT JOIN employee_master emc ON emc.emp_id = l.created_by " +  
		    "LEFT JOIN employee_master emm ON emm.emp_id = l.modified_by " +
		    "ORDER BY l.flow_order_no desc";

	 //Insert
	 public static final String insert = 
		        "INSERT INTO legal_stage (legal_code, legal_name, status, flow_order_no, created_by, created_date) " +
		        "VALUES (?, ?, ?, ?, ?, now())";

	//Generate legal code
	 public static final String edit_code = 
			    "SELECT CASE WHEN MAX(legal_code) IS NULL THEN 'L0001' " +
			    "ELSE 'L' || LPAD(CAST(CAST(SUBSTRING(MAX(legal_code),2) AS INT)+1 AS TEXT),4,'0') END " +
			    "FROM legal_stage";
	 //Update
	 public static final String update = 
		        "UPDATE legal_stage SET legal_name=?, status=?, flow_order_no=?, modified_by=?, modified_date=now() " +
		        "WHERE legal_code=?";
	 
	 //Fetch data
	 public static final String edit = 
			    "SELECT l.legal_code AS legalCode, l.legal_name AS legalName, l.flow_order_no AS flowOrderNo, l.status, " +
			    "to_char(l.created_date,'DD/MM/YYYY') AS createddate, to_char(l.modified_date,'DD/MM/YYYY') AS modifieddate, " +
			    "emc.emp_name AS createdby, emm.emp_name AS modifiedby " +
			    "FROM legal_stage l " +
			    "LEFT JOIN employee_master emc ON emc.emp_id = l.created_by " + 
			    "LEFT JOIN employee_master emm ON emm.emp_id = l.modified_by " +
			    "WHERE l.legal_code=?";

	
	 public static final String CHECK_DUPLICATE_NAME = 
		        "SELECT COUNT(*) FROM legal_stage WHERE LOWER(REGEXP_REPLACE(legal_name, '\\s+', '', 'g')) = LOWER(REGEXP_REPLACE(?, '\\s+', '', 'g'))";

	 public static final String CHECK_DUPLICATE_NAME_EXCLUDE_ID = 
		        "SELECT COUNT(*) FROM legal_stage WHERE LOWER(REGEXP_REPLACE(legal_name, '\\s+', '', 'g')) = LOWER(REGEXP_REPLACE(?, '\\s+', '', 'g')) AND legal_code <> ?";

	public static String delete = "DELETE FROM legal_stage WHERE legal_code = ?";
		




}
