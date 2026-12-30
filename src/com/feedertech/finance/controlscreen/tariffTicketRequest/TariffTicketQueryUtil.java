package com.feedertech.finance.controlscreen.tariffTicketRequest;

public class TariffTicketQueryUtil {
	
	public static final String GET_MAX_TICKET = "select max(tariff_ticket_id) from last_created_tariff_ticket";
	
	public static final String INSERT_TARIFF_REQUEST = "INSERT INTO tariff_user_request (tariff_ticket_id, created_by, created_date, request_subject, request_description, effective_date, request_type, tariff_type, ports, approved_by, status,currency) VALUES "
			+ " (?, ?, now(), ?, ?, to_date(?, 'dd/MM/yyyy'), ?, ?, ?, ?, ?, ?)";
	
	public static final String UPDATE_LAST_CREATED_TICKET = "UPDATE last_created_tariff_ticket set tariff_ticket_id = ?";
	
	public static final String UPDATE_TARIFF_REQUEST = "UPDATE tariff_user_request SET request_subject = ?, request_description = ?, effective_date = to_date(?, 'dd/MM/yyyy'), request_type = ?, tariff_type = ?, ports = ?, approved_by = ?, status = ?, currency = ? WHERE tariff_ticket_id = ?";
	
	public static final String INSERT_TARIFF_RESPONSE = "INSERT INTO tariff_dev_response (tariff_ticket_id, response_by, created_date, deployment_need, changes_level, table_changes, function_changes, view_changes, code_changes, interim_count, skype_call_discussion_available, other_module_changes_avail, module_changes, more_than_one_currency_calculation, currencies, comment, status) VALUES "
			+ " (?, ?, now(), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
	
	public static final String UPDATE_TARIFF_RESPONSE = "UPDATE tariff_dev_response SET response_by = ?, deployment_need = ?, changes_level = ?, table_changes = ?, function_changes = ?, view_changes = ?, code_changes = ?, interim_count = ?, skype_call_discussion_available = ?,"
			+ " other_module_changes_avail = ?, module_changes = ?, more_than_one_currency_calculation = ?, currencies = ?, comment = ?, status = ? where tariff_ticket_id = ?";
	
	//public static final String GET_TARIFF_TICKET_LIST = "SELECT * FROM (SELECT tur.*, ROW_NUMBER() OVER (PARTITION BY tariff_ticket_id ORDER BY request_no DESC) AS rn FROM tariff_user_request tur) AS ranked_requests WHERE rn = 1 and (status = ? or ? = 'ALL') ORDER BY request_date DESC limit ? offset ?";
	
	public static final String GET_TARIFF_TICKET_LIST = "SELECT * FROM get_tariff_requests_list(?, ?, ?, ?, ?, ?)";

	public static final String GET_REQUEST_LIST = "select * from tariff_user_request tur where tur.tariff_ticket_id = ?";

	public static final String GET_RESPONSE_LIST = "select * from tariff_dev_response tdr where tdr.tariff_ticket_id = ?";
	
	public static final String GET_REQUEST = "select * from tariff_user_request tur where tur.tariff_ticket_id = ? limit 1";
	
	public static final String GET_RESPONSE = "select * from tariff_dev_response tdr where tdr.tariff_ticket_id = ? limit 1";
	
	public static final String SUBMIT_TARIFF_REQUEST = "UPDATE tariff_user_request set status = 'SUBMITTED', submitted_date = now() where tariff_ticket_id = ?";
	
	public static final String APPROVE_TARIFF_REQUEST = "UPDATE tariff_user_request set status = 'APPROVED', approved_date = now(), approver_remarks = ? where tariff_ticket_id = ?";
	
	public static final String IS_RESPONSE_SAVED = "select count(*) > 0 from tariff_dev_response tdr where tdr.tariff_ticket_id = ?";
	
	public static final String IS_REQUEST_APPROVED = "select count(*) > 0 from tariff_user_request tur where tur.tariff_ticket_id = ? and tur.status in ('APPROVED', 'AMENDED')";
	
	public static final String AMEND_RESPONSE = "update tariff_dev_response set amendment_date = now(), status = 'AMENDED' where tariff_ticket_id = ?";
	
	public static final String AMEND_REQUEST = "update tariff_user_request set status = 'AMENDED', amendment_date = now() where tariff_ticket_id = ?";
	
	public static final String SAVE_FILE = "insert into tariff_ticket_files (filepath, filename, tariff_ticket_id, upload_by) values (?, ?, ?, ?)";
	
	public static final String GET_TARIFF_FILES = "select filename as fileName, filepath as filePath, tariff_ticket_id as tariffTicketNo, upload_by as uploadBy from tariff_ticket_files ttf where ttf.tariff_ticket_id = ? and ttf.upload_by = ?";

	public static final String GET_APPROVE_USERS_LIST = "select distinct user_id as id, user_id || '-' || emp_name as text from view_user_rights vur where vur.form_code = 'F3816' and approve = 'Y'";
	
	public static final String GET_TARIFF_TICKET_DISCUSSION = "SELECT ttd.tariff_ticket_id AS tariffTicketNo, "
													+ "	CASE WHEN em.emp_id IS NOT NULL THEN em.emp_name ELSE stu_from.support_team_user_name END AS from,"
													+ " CASE WHEN em1.emp_id IS NOT NULL THEN em1.emp_name ELSE stu_to.support_team_user_name END AS to, "
													+ " TO_CHAR(ttd.discussion_date, 'dd/MM/yyyy') AS discussionDate,"
													+ " ttd.content, ttd.discussed_in AS discussedIn"
													+ " FROM tariff_ticket_discussion ttd LEFT JOIN employee_master em ON ttd.from_id = em.emp_id"
													+ " LEFT JOIN support_team_users stu_from ON ttd.from_id = stu_from.support_team_user_id::VARCHAR"
													+ " LEFT JOIN employee_master em1 ON ttd.to_id = em1.emp_id"
													+ " LEFT JOIN support_team_users stu_to ON ttd.to_id = stu_to.support_team_user_id::VARCHAR"
													+ " WHERE ttd.tariff_ticket_id = ?"
													+ " ORDER BY ttd.slno ASC;";
	
	public static final String SAVE_DISCUSSION = "INSERT INTO tariff_ticket_discussion (tariff_ticket_id, from_id, to_id, discussion_date, content, discussed_in) VALUES(?, ?, ?, to_date(?, 'dd/MM/yyyy'), ?, ?)";
	
	public static final String GET_SUPPORT_USER_LIST = "select support_team_user_id as id, support_team_user_name as text from support_team_users where support_team_user_id in (8, 14, 15) order by id";

	public static final String DELETE_FILE = "delete from tariff_ticket_files where tariff_ticket_id = ? and filename = ? and upload_by = ?";
	
	public static final String DELETE_TARIFF_TICKET = "select delete_tariff_ticket_request(?)";

}
