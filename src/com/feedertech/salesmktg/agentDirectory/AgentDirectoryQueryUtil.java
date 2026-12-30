package com.feedertech.salesmktg.agentDirectory;

public class AgentDirectoryQueryUtil {

	public static final String GET_AGENT_LIST = "SELECT agent_code as agentCode,pol as pol, company_name as companyName, name as name, designation as designation, contact_number as contactNumber, email_id as emailId, remarks as remarks FROM agent_directory ORDER BY agent_code desc;";
	
	public static final String Excel = "SELECT agent_code as agentCode,pol as pol, company_name as companyName, name as name, designation as designation, contact_number as contactNumber, email_id as emailId, remarks as remarks FROM agent_directory ORDER BY agent_code desc;";

	public static String INSERT_FILES = "INSERT INTO Agent_Directory_Files (file_name, file_path, user_id) VALUES (?, ?, ?)";
	
	public static String UPDATE_AGENT_DIRECTORY="UPDATE agent_directory SET pol = ?, company_name = ?, name = ?, designation = ?, contact_number = ?, email_id = ?, remarks = ?, modified_by = ?, modified_dt=now()  WHERE agent_code = ?";
	
	public static String AGENT_FOR_EDIT="SELECT agent_code as agentCode,pol as pol, company_name as companyName, name as name, designation as designation, contact_number as contactNumber, email_id as emailId, remarks as remarks FROM agent_directory WHERE agent_code=? ";
	
	public static String INSERT_AGENT_DIRECTORY = "INSERT INTO agent_directory (agent_code, pol, company_name, name, designation, contact_number, email_id, remarks, created_by) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
	
	public static final String CHECK_AGENT_DETAILS = null;

	public static final String AgentExists = "select agent_code from  agent_directory where pol =? and company_name =? and name=?"; 
	
	public static final String AgentExistsCount = "select count(*) from  agent_directory where pol =? and company_name =? and name=?";
}
