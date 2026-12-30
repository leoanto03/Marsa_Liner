package com.feedertech.master.ITSupport;

public class ITSupportQueryUtil {

	/**
	 * Header ticket button: the signed-in user's open / pending / needs-action tickets.
	 * Shared WITH clause; the counts and the items queries are built on it.
	 * "Mine" follows the IT Support list (GET_SUPPORT_LIST_BASED_ON_USER): created by me, or
	 * assigned to a support team whose user is me, or I am the ticket's regional head, or I am a
	 * head of the ticket's module. A blank status counts as Open.
	 * Named parameters: :uid, :allTickets (and :lim for the items query).
	 */
	private static final String MY_TICKETS_WITH = "WITH mine AS ( "
			+ "SELECT s.support_id, s.ticket_number, s.subject, COALESCE(NULLIF(s.status,''),'Open') AS status, "
			+ "s.request_date, s.created_datetime, s.raised_by, st.support_team_name, "
			+ "(s.created_by = :uid) AS is_creator, "
			+ "EXISTS (SELECT 1 FROM support_team t WHERE CAST(t.support_team_id AS varchar) = s.assigned_to AND t.user_id = :uid) AS is_assignee, "
			+ "EXISTS (SELECT 1 FROM user_master um WHERE um.user_ref_id_emp = s.regionalhead AND um.user_id = :uid) AS is_head, "
			+ "EXISTS (SELECT 1 FROM module_head mh WHERE mh.module_code = s.module AND :uid = ANY(string_to_array(mh.user_id, ','))) AS is_module_head "
			+ "FROM it_support s LEFT JOIN support_team st ON CAST(st.support_team_id AS varchar) = s.assigned_to), "
			+ "open_t AS ( "
			+ "SELECT m.*, (CASE "
			+ "WHEN m.is_assignee AND m.status IN ('Open','ReOpened','Work InProgress') THEN true "
			+ "WHEN m.is_creator AND m.status IN ('Waiting for User Confirmation','Waiting for Clarification') THEN true "
			+ "WHEN m.is_head AND m.status = 'Waiting for Approval' THEN true "
			+ "ELSE false END) AS needs_action "
			+ "FROM mine m "
			+ "WHERE (m.is_creator OR m.is_assignee OR m.is_head OR m.is_module_head OR :allTickets) "
			+ "AND m.status NOT IN ('Closed','Auto Closed','Rejected as Not Feasible')) ";

	public static final String GET_MY_TICKET_COUNTS = MY_TICKETS_WITH
			+ "SELECT COUNT(CASE WHEN status IN ('Open','ReOpened') THEN 1 END) AS openCount, "
			+ "COUNT(*) AS pendingCount, "
			+ "COUNT(CASE WHEN needs_action THEN 1 END) AS actionCount "
			+ "FROM open_t";

	public static final String GET_MY_TICKET_ITEMS = MY_TICKETS_WITH
			+ "SELECT support_id AS supportId, ticket_number AS ticketNumber, subject, status, "
			+ "TO_CHAR(request_date,'DD/MM/YYYY') AS requestDate, raised_by AS raisedBy, support_team_name AS assignedTo, "
			+ "ROUND(CAST(EXTRACT(EPOCH FROM (NOW() - created_datetime)) / 3600 AS numeric), 1) AS ageHours, "
			+ "needs_action AS needsAction, "
			+ "(CASE WHEN is_head AND status = 'Waiting for Approval' THEN 'APPROVAL' WHEN is_assignee THEN 'ASSIGNED' "
			+ "WHEN is_creator THEN 'RAISED' WHEN is_head THEN 'REGION' WHEN is_module_head THEN 'MODULE' ELSE 'ALL' END) AS role "
			+ "FROM open_t ORDER BY needs_action DESC, created_datetime DESC NULLS LAST, support_id DESC LIMIT :lim";

	public static final String GET_RAISED_EMPLOYEE_EMAIL_ID = " select em.email_id from employee_master em where em.emp_id=? ";

	public static final String GET_EMPLOYEE_MASTER_LIST_ALL = " select em.emp_id as id, concat(em.emp_id,' - ',em.emp_name,' - ',lower(em.email_id)) as text from employee_master em where em.status='Y' and em.emp_id not in ('E002','E006','E213','E285','E402','E671') order by id ";

	public static final String GET_SUPPORT_TEAM_USERS_LIST_ALL = "select support_team_user_id as id, support_team_user_name as text from support_team_users order by id";

	public static final String GET_SUPPORT_TEAM_NM_USER = "select support_team_id as id, support_team_name as text from support_team  order by text ";

	public static final String GET_SUPPORT_ID_MAX = "select COALESCE(max(support_id),0)  from it_support";

	public static final String INSERT_IT_SUPPORT = "insert into it_support (request_date,issue_type,mode_of_request,subject,description,raised_by,assigned_to,status,remarks,ticket_number,created_datetime,issueflag,timelinedatecomplete,module,modulehead,regionalhead,attachment,created_by,assigned_to_supportteam,firststatusdate,secondstatusdate,thirdstatusdate,additional_cc_email) values(now(),?,?,?,?,?,?,?,?,?,NOW(),?,?,?,?,?,?,?,?,?,?,?,?)returning support_id";

	public static final String GET_SUPPORT_TEAM = "select support_team_id as id, support_team_name as text from support_team order by text";
	
	public static final String GET_SUPPORT_LIST = "select s.support_id as supportId,to_char(s.request_date,'dd/mm/yyyy') as requestDate,s.issue_type as issueType,s.mode_of_request AS modeofReq,s.subject as subject,(select emp_name from employee_master  where emp_id = s.raised_by) as raisedBy,st.support_team_name as assignedTo,stu.support_team_user_name as wfucAssignPerson,st.support_team_id as supportTeamId,s.status as status,s.remarks as  remarks,ticket_number as ticketNumber, CASE    WHEN closed_time is not null  THEN age(TO_CHAR(closed_time, 'YYYY-MM-DD HH24:MI') :: timestamp, TO_CHAR(created_datetime, 'YYYY-MM-DD HH24:MI')::timestamp)   ELSE  age(TO_CHAR(NOW(), 'YYYY-MM-DD HH24:MI') :: timestamp, TO_CHAR(created_datetime, 'YYYY-MM-DD HH24:MI')::timestamp)	END as turnaroundTime,mdm.module_name as moduleName, s.time_taken_days as timeTakenDays, s.time_taken_hours as timeTakenHours  from it_support s left join support_team st on st.support_team_id = coalesce(nullif(assigned_to,''),'0')::int left join support_team_users stu on stu.support_team_user_id=coalesce(nullif(assigned_to_supportteam,''),'0')::int  left join module_master mdm on mdm.module_code = s.module   order by support_id desc,request_date desc";
	
	public static final String GET_DISCRIPTION = "select s.support_id as supportId,s.description as description from it_support s WHERE support_id = ? ";
	
	public static final String GET_SUPPORT_LIST_BASED_ON_USER = "select s.support_id as supportId,to_char(s.request_date,'dd/mm/yyyy') as requestDate,s.issue_type as issueType,s.mode_of_request AS modeofReq,s.subject as subject,(select emp_name from employee_master  where emp_id = s.raised_by) as raisedBy,st.support_team_name as assignedTo,stu.support_team_user_name as wfucAssignPerson,st.support_team_id as supportTeamId,s.status as status,s.remarks as  remarks,ticket_number as ticketNumber, CASE    WHEN closed_time is not null  THEN age(TO_CHAR(closed_time, 'YYYY-MM-DD HH24:MI') :: timestamp, TO_CHAR(created_datetime, 'YYYY-MM-DD HH24:MI')::timestamp)   ELSE  age(TO_CHAR(NOW(), 'YYYY-MM-DD HH24:MI') :: timestamp, TO_CHAR(created_datetime, 'YYYY-MM-DD HH24:MI')::timestamp)	END as turnaroundTime,mdm.module_name as moduleName, s.time_taken_days as timeTakenDays, s.time_taken_hours as timeTakenHours  from it_support s   left join module_master mdm on mdm.module_code = s.module   left join support_team st on st.support_team_id = coalesce(nullif(assigned_to,''),'0')::int left join support_team_users stu on stu.support_team_user_id=coalesce(nullif(assigned_to_supportteam,''),'0')::int where created_by =  ? or (select user_id from user_master where user_ref_id_emp =regionalhead) = ? or (select user_id from support_team  where support_team_id = assigned_to::int limit 1)= ? or module = ANY ( string_to_array((select string_agg(module_code,',') from module_head where  ? = ANY(string_to_array(user_id, ','))), ','))   order by support_id desc,request_date desc";
	
	public static final String GET_STATUS_BY_ID = "select coalesce(status,'') from it_support where support_id=?";

	public static final String DELETE_SUPPORT = "delete from it_support where support_id=?";

	public static final String GET_SUPPORT_EDIT ="select s.support_id as supportId,to_char(s.request_date,'dd/mm/yyyy') as requestDate,s.issue_type as issueType,s.mode_of_request AS modeofReq,s.subject as subject,s.description as description,s.raised_by as raisedBy,st.support_team_name as assignedTo,st.support_team_id as supportTeamId,s.status as status,s.remarks as  remarks,ticket_number as ticketNumber, st.support_team_name  as empName,issueflag as issueFlag,timelinedatecomplete as timelineDateComplete,module as module,modulehead as moduleHead,regionalhead as regionalHead,attachment as csaLogo,s.fix_reason as fixReason,s.assigned_to_supportteam as assignedToSupportTeam,s.firststatusdate as firstStatusDate,s.secondstatusdate as secondStatusDate,s.thirdstatusdate as thirdStatusDate, s.time_taken_days as timeTakenDays, s.time_taken_hours as timeTakenHours  from it_support s left join support_team st on st.support_team_id::text = s.assigned_to where s.support_id=?";
	
	public static final String GET_MAIL_DETAILS_OLD = "select s.support_id as supportId,to_char(s.request_date,'dd/mm/yyyy') as requestDate,s.issue_type as issueType,s.mode_of_request as modeofReq,s.subject as subject,s.description as description,s.raised_by as raisedBy, (select email_id from user_master where user_id = s.created_by ) as raisedBymailId,  st.support_team_name as assignedTo,s.assigned_to as assignedToID,st.support_team_id as supportTeamId,s.status as status,s.remarks as  remarks,ticket_number as ticketNumber, st.support_team_name  as empName,issueflag as issueFlag,timelinedatecomplete as timelineDateComplete,module as module,modulehead as moduleHead,regionalhead as regionalHead,emp.emp_name as  regionHeadName,st.user_mail_id as userMailID  from it_support s left join support_team st on st.support_team_id::text = s.assigned_to  left join employee_master emp on emp_id = s.regionalhead where s.support_id=?";

	public static final String GET_MAIL_DETAILS = "select s.support_id as supportId,to_char(s.request_date,'dd/mm/yyyy') as requestDate,s.issue_type as issueType,s.mode_of_request as modeofReq,s.subject as subject,s.description as description,s.raised_by as raisedBy, st.support_team_name as assignedTo,s.assigned_to as assignedToID,st.support_team_id as supportTeamId,s.status as status,s.remarks as  remarks,ticket_number as ticketNumber, st.support_team_name  as empName,issueflag as issueFlag,timelinedatecomplete as timelineDateComplete,module as module,modulehead as moduleHead,regionalhead as regionalHead,em.email_id as userMailID  from it_support s left join support_team st on st.support_team_id::text = s.assigned_to left join employee_master em on s.raised_by= em.emp_id where s.support_id=?";

	public static final String UPDATE = "update it_support set issue_type=?, mode_of_request=?, subject= ?, description=?,raised_by=?,assigned_to=?,assigned_to_supportteam=?,status=?,remarks=?, issueflag=?, timelinedatecomplete=?,module=?,modulehead=?,regionalhead=?,attachment=?,modified_by=?,modified_datetime=now(),additional_cc_email=? ";

	public static final String GET_RAISED_BY = " select it.raised_by as id, emp.emp_name as text from it_support it  left join employee_master emp on emp.emp_id::text = it.raised_by  group by raised_by,emp.emp_name ";

	public static final String GET_WAITUSERCONFIRMATON_COUNT = "select * from vw_get_wait_user_confirmation_count (?)";

	public static final String GET_MODULE_LIST = "select module_code as id, module_name as text from module_master ";

	public static final String GET_MODULE_LIST_EDIT = "select module_code as id, module_name as text from module_master where module_code not in  ('M0008','M0009','M0011')";

	public static final String GET_MODULE_HEADS_LIST = "select module_head_id as moduleHeadId,module_code as moduleCode,module_head_name as moduleHeadName,module_head_email as moduleHeadEmail,user_id as moduleHeadUserId from module_head where ? = ANY ( string_to_array(module_code, ','))";

	public static final String GET_SEARCH_LIST = "select s.support_id as supportId,to_char(s.request_date,'dd/mm/yyyy') as requestDate,s.issue_type as issueType,s.mode_of_request AS modeofReq,s.subject as subject,s.description as description,(select (emp_id ||'-'|| emp_name) from employee_master  where emp_id = s.raised_by) as raisedBy,st.support_team_name as assignedTo,stu.support_team_user_name as wfucAssignPerson,st.support_team_id as supportTeamId,s.status as status,s.remarks as  remarks,ticket_number as ticketNumber,CASE    WHEN closed_time is not null  THEN age(TO_CHAR(closed_time, 'YYYY-MM-DD HH:MI') :: timestamp, TO_CHAR(created_datetime, 'YYYY-MM-DD HH:MI')::timestamp)   ELSE  age(TO_CHAR(NOW(), 'YYYY-MM-DD HH:MI') :: timestamp, TO_CHAR(created_datetime, 'YYYY-MM-DD HH:MI')::timestamp)	END as turnaroundTime, s.time_taken_days as timeTakenDays, s.time_taken_hours as timeTakenHours, mdm.module_name as moduleName from it_support s left join support_team st on st.support_team_id = coalesce(nullif(assigned_to,''),'0')::int left join support_team_users stu on stu.support_team_user_id=coalesce(nullif(assigned_to_supportteam,''),'0')::int left join module_master mdm on mdm.module_code = s.module where s.support_id >0   ";
	
	public static final String GET_SEARCH_LIST_BASED_ON_USER = "select s.support_id as supportId,to_char(s.request_date,'dd/mm/yyyy') as requestDate,s.issue_type as issueType,s.mode_of_request as modeofReq,s.subject as subject,s.description as description,(select (emp_id ||'-'|| emp_name) from employee_master  where emp_id = s.raised_by) as raisedBy,st.support_team_name as assignedTo,stu.support_team_user_name as wfucAssignPerson,st.support_team_id as supportTeamId,s.status as status,s.remarks as  remarks,ticket_number as ticketNumber,CASE    WHEN closed_time is not null  THEN age(TO_CHAR(closed_time, 'YYYY-MM-DD HH:MI') :: timestamp, TO_CHAR(created_datetime, 'YYYY-MM-DD HH:MI')::timestamp)   ELSE  age(TO_CHAR(NOW(), 'YYYY-MM-DD HH:MI') :: timestamp, TO_CHAR(created_datetime, 'YYYY-MM-DD HH:MI')::timestamp)	END as turnaroundTime, s.time_taken_days as timeTakenDays, s.time_taken_hours as timeTakenHours, mdm.module_name as moduleName from it_support s left join support_team st on st.support_team_id = coalesce(nullif(assigned_to,''),'0')::int left join support_team_users stu on stu.support_team_user_id=coalesce(nullif(assigned_to_supportteam,''),'0')::int left join module_master mdm on mdm.module_code = s.module where s.support_id >0  and s.raised_by =  ? or (select user_id from user_master where user_ref_id_emp =regionalhead) = ? or (select user_id from support_team  where support_team_id = assigned_to::int limit 1)= ? or module = ANY ( string_to_array((select string_agg(module_code,',') from module_head where  ? = ANY(string_to_array(user_id, ','))), ',')) ";
	
	public static final String GET_COMPLETED_LIST = "select count(*) from it_support s where raised_by = ?";

	public static final String GET_PENDING_SUPPORT_LIST = " select count(*) from it_support s where status !='Closed' and status in ('Open','Approved','Preliminary Analysis','Work InProgress','Deployed','ReOpened','OnHold') and assigned_to_supportteam::int in (select stu.support_team_user_id from support_team_users stu) and (status!=null or  status!='') and raised_by = ? ";

	public static final String GET_PENDING_USER_LIST = "select count(*) from it_support s where status !='Closed' and assigned_to::int in (select st.support_team_id from support_team st) and status in ('Waiting for Approval','Waiting for Clarification','Waiting for User Confirmation','Rejected as Not Feasible') and raised_by = ?";

	public static final String GET_ASSIGNED_COUNT = "select count(*) from it_support s where status not in ('Closed','Auto Closed','Open') and assigned_to IS NOT NULL and assigned_to !='' and raised_by = ? ";

	public static final String GET_AGENDA_COUNT = "select count(*) from it_support s where status ='Open' and raised_by = ? ";

	public static final String GET_CLOSED_COUNT = "select count(*) from it_support s where status in ('Closed','Auto Closed') and raised_by = ? ";

	public static final String GET_SUPPORT_NAME = "select support_team_name from support_team where support_team_id =?::int ";

	public static final String GET_SUPPORT_USER_TEAM = "select support_team_user_name from support_team_users where support_team_user_id =?::int ";

	public static final String GET_REGINAL_NAME = "select emp_name from employee_master where emp_id = ?";

	public static final String GET_MODULE_HEAD_NAME = "select module_name from module_master where module_code =?";

	public static final String GET_ASSIGNED_MAILID = "select user_mail_id as userMailID  from support_team where support_team_id =?::int";

	public static final String GET_ASSIGNED_SUPPORT_MAILID = "select support_user_mail_id as userMailID  from support_team_users where support_team_user_id=?::int";

	public static final String GET_SUPERUSER_MAILID = "select user_mail_id as userMailID  from super_user where super_user_id =?::int";

	public static final String GET_REGION_HEAD_LIST = "select DISTINCT ON (emp.emp_id)emp.emp_id as id, emp.emp_name as text from employee_master emp	inner join region r on r.regional_head = emp.emp_id";

	public static final String GET_SUPERUSER_LIST = "select distinct (super_user_id) as id, super_user_name as text from super_user order by text";

	public static final String GET_ASSIGNEDTO_LIST = "select s.assigned_to as id, st.support_team_name as text from it_support s  left join support_team st on st.support_team_id::text = s.assigned_to  where s.assigned_to is not null and st.support_team_name is not null  group by s.assigned_to,st.support_team_name order by  s.assigned_to asc";

	public static final String GET_COMPLETED_LIST_ADMIN = "select count(*) from it_support s where 1=1 ";

	public static final String GET_PENDING_SUPPORT_LIST_ADMIN = "select count(*) from it_support s where status !='Closed' and status in ('Open','Approved','Preliminary Analysis','Work InProgress','Deployed','ReOpened','OnHold') and assigned_to_supportteam::int in (select stu.support_team_user_id from support_team_users stu) and (status!=null or  status!='')";

	public static final String GET_ASSIGNED_COUNT_ADMIN = " select count(*) from it_support s where status not in ('Closed','Auto Closed','Open') and assigned_to IS NOT NULL and assigned_to !='' ";

	public static final String GET_AGENDA_COUNT_ADMIN = " select count(*) from it_support s where status ='Open' ";

	public static final String GET_CLOSED_COUNT_ADMIN = "select count(*) from it_support s where status in ('Closed','Auto Closed')";

	public static final String GET_PENDING_USER_LIST_ADMIN = "select count(*) from it_support s where status !='Closed' and assigned_to::int in (select st.support_team_id from support_team st) and status in ('Waiting for Approval','Waiting for Clarification','Waiting for User Confirmation','Rejected as Not Feasible') ";

	public final static String mail_sent_it_support = "insert into mail_sent_it_support (MAIL_SENT_ID,ticket_number,SEND_DT,SEND_BY,FROM_EMAIL_ID,TO_EMAIL_ID,ATTACHED_TYPE, ERROR_LOG) "
			+ " values (?,?,now(),?,?,?,?,?)";
	
	public final static String GET_MAIL_SENT_SEQ = " select nextVal('mail_sent_seq') as SEQ_NO";

	public static final String GET_ADDITIONAL_CC_MAIL = "select email_id as id, email_id as text from employee_master";
	
	public static final String GET_ISSUE_TYPE_DETAILS = "select issue_type as issueType,issue_details as text,popup_enable as popupEnabled from it_support_issuetype_details where popup_enable = true";

	public static final String UPDATE_TIME_TAKEN = "update it_support set time_taken_days=?, time_taken_hours=? where support_id=?";
	
	public static final String DELETE_WORKLOG = "delete from it_support_worklog where support_id=?";
	
	public static final String INSERT_WORKLOG = "insert into it_support_worklog (support_id, sr_no, work_date, developer, task_description, work_days, work_hours, created_by) values (?, ?, to_date(?,'dd/mm/yyyy'), ?, ?, ?, ?, ?)";
	
	public static final String GET_WORKLOG = "select w.sr_no as srNo, to_char(w.work_date,'dd/mm/yyyy') as workDate, w.developer as developer, (select support_team_user_name from support_team_users where support_team_user_id = w.developer) as developerName, w.task_description as taskDescription, w.work_days as workDays, w.work_hours as workHours from it_support_worklog w where w.support_id=? order by w.sr_no";

	// ===== RCA (Root Cause Analysis) form - it_support_rca =====
		// Separate, self-contained RCA used inside the IT Support screen for
		// Technical Issue tickets in "Waiting for User Confirmation" (M001 only).

		public static final String RCA_EXISTS = "select count(*) from it_support_rca where support_id = ?";

		public static final String GET_RCA = "select rca_id as rcaId, support_id as supportId, ticket_number as ticketNumber, "
				+ "to_char(rca_date,'dd/mm/yyyy') as rcaDate, to_char(issue_reported_date,'dd/mm/yyyy') as issueReportedDate, "
				+ "mode as mode, issue_description as issueDescription, last_committed_developer as lastCommittedDeveloper, "
				+ "to_char(last_committed_date,'dd/mm/yyyy') as lastCommittedDate, root_cause as rootCause, "
				+ "issue_fixed_by as issueFixedBy, to_char(issue_fixed_date,'dd/mm/yyyy') as issueFixedDate, "
				+ "effort_hours as effortHours, repeated_issue as repeatedIssue, records_affected as recordsAffected, "
				+ "financial_impact_usd as financialImpactUsd, fix_applied as fixApplied, capa as capa, "
				+ "test_cases_executed as testCasesExecuted, test_cases_attached as testCasesAttached, tester_name as testerName, "
				+ "moved_to as movedTo, reason_direct_production as reasonDirectProduction, attachment as attachment "
				+ "from it_support_rca where support_id = ?";

		public static final String INSERT_RCA = "insert into it_support_rca (support_id, ticket_number, rca_date, issue_reported_date, "
				+ "mode, issue_description, last_committed_developer, last_committed_date, root_cause, issue_fixed_by, issue_fixed_date, "
				+ "effort_hours, repeated_issue, records_affected, financial_impact_usd, fix_applied, capa, test_cases_executed, "
				+ "test_cases_attached, tester_name, moved_to, reason_direct_production, attachment, created_by, created_datetime) "
				+ "values (?,?,to_date(nullif(?,''),'dd/mm/yyyy'),to_date(nullif(?,''),'dd/mm/yyyy'),?,?,?,to_date(nullif(?,''),'dd/mm/yyyy'),?,?,"
				+ "to_date(nullif(?,''),'dd/mm/yyyy'),?,?,?,?,?,?,?,?,?,?,?,?,?,now())";

		public static final String UPDATE_RCA = "update it_support_rca set ticket_number=?, rca_date=to_date(nullif(?,''),'dd/mm/yyyy'), "
				+ "issue_reported_date=to_date(nullif(?,''),'dd/mm/yyyy'), mode=?, issue_description=?, last_committed_developer=?, "
				+ "last_committed_date=to_date(nullif(?,''),'dd/mm/yyyy'), root_cause=?, issue_fixed_by=?, "
				+ "issue_fixed_date=to_date(nullif(?,''),'dd/mm/yyyy'), effort_hours=?, repeated_issue=?, records_affected=?, "
				+ "financial_impact_usd=?, fix_applied=?, capa=?, test_cases_executed=?, test_cases_attached=?, tester_name=?, "
				+ "moved_to=?, reason_direct_production=?, attachment=?, modified_by=?, modified_datetime=now() where support_id=?";
	
}