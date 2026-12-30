package com.feedertech.legal.handOverRequest;

public class HandOverRequestQueryUtil {
	
	
	public static String insert_CODE ="select case when max(HandOverRequest_code) is null then 'HOR0001' else 'HOR' || LPAD(CAST(SUBSTRING(max(HandOverRequest_code), 4)::integer + 1 \r\n"
			+ "as text), 4, '0') end from hand_over_request";
	
	public static final String insert = "INSERT INTO hand_over_request (HandOverRequest_code,pre_active_agent_id, pre_active_port, pre_active_country,active_agent_id,"
			+ "active_port, active_country,remarks, reason_change, created_by, created_date) VALUES (?,?, ?, ?, ?, ?, ?, ?, ?, ?, now())"; 
	
	public static final String SaveDraft = "INSERT INTO hand_over_request (HandOverRequest_code,pre_active_agent_id, pre_active_port, pre_active_country,active_agent_id,"
			+ "active_port, active_country,remarks, reason_change, created_by, created_date) VALUES (?,?, ?, ?, ?, ?, ?, ?, ?, ?, now())";
	
	public static final String GENERATE_CODE = "";
	 
	 public static final String list = "SELECT hor.hand_over_request_id AS sno,hor.HandOverRequest_code AS horCode,hor.pre_active_agent_id || '-' || am1.agent_name AS preActiveAgentId,"
	 		+ "hor.pre_active_port AS preActivePort,hor.pre_active_country AS preActiveCountry,hor.active_agent_id || '-' || am2.agent_name AS activeAgentId,"
	 		+ "hor.active_port AS activePort,hor.active_country AS activeCountry,hor.remarks AS remarks,um1.user_name AS createdBy,hor.created_date AS createdDate,"
	 		+ "hor.status AS status, um2.user_name AS approvedBy, hor.approved_date AS approvedDate FROM hand_over_request hor LEFT JOIN agent_master"
	 		+ " am1 ON hor.pre_active_agent_id = am1.agent_code LEFT JOIN agent_master am2 ON hor.active_agent_id = am2.agent_code LEFT JOIN user_master um1 ON hor.created_by = um1.user_id LEFT JOIN user_master um2 ON hor.approved_by = um2.user_id ORDER BY hor.hand_over_request_id DESC;";
	 
	 public static final String edit = "SELECT hand_over_request_id AS sno,HandOverRequest_code AS horCode, pre_active_agent_id as preActiveAgent, pre_active_agent_id AS preActiveAgentId, pre_active_port AS preActivePort,"
	 		+ "pre_active_country AS preActiveCountry, active_agent_id AS activeAgentId,active_port AS activePort, active_country AS activeCountry,remarks AS remarks , reason_change AS reasonChange FROM hand_over_request WHERE hand_over_request_id = ?";
	 
	 public static final String update = "UPDATE hand_over_request SET  HandOverRequest_code =?, pre_active_agent_id  =?, pre_active_port = ?,"
	 		+ "pre_active_country = ?, active_agent_id  =?, active_port = ?, active_country = ?,remarks = ?, reason_change=? ,modified_by = ?,"
	 		+ " modified_date = now() WHERE hand_over_request_id = ?";

	public static String delete="delete from hand_over_request where hand_over_request_id = ?";
	
	public static String view = "SELECT  hor.hand_over_request_id AS sno,hor.handoverrequest_code AS horCode,hor.pre_active_agent_id AS preActiveAgent,\r\n"
			+ "hor.active_agent_id AS activeAgent, CONCAT(hor.pre_active_agent_id, ' - ', am1.agent_name) AS preActiveAgentId,pm1.portname AS preActivePort,\r\n"
			+ "cm1.country_name AS preActiveCountry,CONCAT(hor.active_agent_id, ' - ', am2.agent_name) AS activeAgentId,\r\n"
			+ "pm2.portname AS activePort,cm2.country_name AS activeCountry,hor.remarks AS remarks,hor.reason_change AS reasonChange\r\n"
			+ "FROM hand_over_request hor LEFT JOIN agent_master am1 ON hor.pre_active_agent_id = am1.agent_code LEFT JOIN agent_master am2 ON hor.active_agent_id = am2.agent_code\r\n"
			+ "LEFT JOIN port_master pm1 ON hor.pre_active_port = pm1.portcode LEFT JOIN port_master pm2 ON hor.active_port = pm2.portcode LEFT JOIN country_master cm1 ON hor.pre_active_country = cm1.country_code\r\n"
			+ "LEFT JOIN country_master cm2 ON hor.active_country = cm2.country_code\r\n"
			+ "WHERE hor.hand_over_request_id = ?";
	
	public static String preActiveAgent="select agent_code as id, agent_name as text from agent_master where preactive='Y'";

//	public static String activeAgent ="select agent_code as id, agent_name as text from agent_master where agent_active='Y'";
	
	public static final String activeAgent = "select emp_id as id, emp_id || '-' || emp_name as text from employee_master where login_flag = 'A'";
	public static final String GET_AGENT_DETAILS = "select country_name as preActiveCountry,port as preActivePort  from  agent_master  where agent_code=?";

//	public static final String GET_AGENT_DETAIL = "select country_name as activeCountry,port as activePort from agent_master where agent_code=?";
	
	// 
	public static final String GET_AGENT_DETAIL = "select port as activePort from employee_master where emp_id = ?";

	//public static final String APPROVE_REQUEST =  "UPDATE hand_over_request SET status = 'Approved', approved_by = ?, approval_date = now() WHERE hand_over_request_id = ?";

	//public static final String REJECT_REQUEST = "UPDATE hand_over_request SET status = 'Rejected', approved_by = ?, approval_remarks = ?, approval_date = now() WHERE hand_over_request_id = ?";

	public static final String APPROVE = "update hand_over_request set status=?,approved_by =?,approved_date=now() where hand_over_request_id=?";

	public static final String UPDATE_AGENT_STATUS_ACTIVE = "UPDATE agent_master SET agent_active = 'Y',preactive = 'N' WHERE agent_code = ?";

	public static final String UPDATE_AGENT_MASTER_REJECT = "UPDATE agent_master SET agent_active = 'N' WHERE agent_code = ?";

	
	public static String reject="update hand_over_request set status=?,approved_by =?,approved_date=now() where hand_over_request_id=?";

	public static String changeReason="select * from reason_change";


	public static String submit = "UPDATE hand_over_request SET pre_active_agent_id = ?,pre_active_port = ?, pre_active_country = ?, active_agent_id = ?,"
			+ "active_port = ?,active_country = ?,remarks = ?,reason_change = ?,modified_by = ?, modified_date = now() WHERE hand_over_request_id = ?"; 
	
	public static final String Insert_Files = "insert into hand_over_request_file(hand_over_code,file_name,file_path) values(?,?,?)";

	//public static final String GET_Attach_List = "select file_name as filename,file_path as filepath  from hand_over_request_file where hand_over_code=?:: varchar";
	
	public static final String GET_Attach_List ="select file_name as filename,file_path as filepath from hand_over_request_file where hand_over_code=?:: varchar";

	public static final String GET_Attach_edit = "select file_name as filename,file_path as filepath from hand_over_request_file where hand_over_code=?:: varchar";

	public static final String Delete_Attach_File = "DELETE FROM hand_over_request_file WHERE hand_over_code = ?";

	public static final String FILE_ATTACHMENT = "select file_name as filename,file_path as filepath from hand_over_request_file where hand_over_code=?::varchar";

	public static final String FILE_ATTACHMENT_REJECT = "select file_name as filename,file_path as filepath from hand_over_request_file where hand_over_code=?::varchar";

	public static final String Draft_Attach = "SELECT file_name as filename, file_path as filepath FROM hand_over_request_file WHERE hand_over_code = ?::varchar";

	
	public static final String countryList = "SELECT country_id AS id, country_name AS text FROM country_master ORDER BY country_name";

	
	

	
	

	 
	



}
