package com.feedertech.common.auditlog;

public class UserLogQueryUtil{

	public static String SELECT_UserIPLog(String wherCondition){
		return "select USER_ID employeeId,CREATED_DT logdate ,IP_ADDRS ipAddres,ACTION actionType from USER_IP_LOGS"+wherCondition;
	}


	public static final String SELECT_USER_LOG_FORM_CODE = "select distinct coalesce(ul.form_code,'') as id,concat(coalesce(ul.form_code,''),'-',fn.form_name) as text from form_master_new fn  inner join (select distinct form_code from user_log group by form_code) ul on ul.form_code=fn.form_code";

	public static final String INSERT_USER_LOG_MRG = "INSERT INTO user_log_master(employee_id, log_date, primary_data_id, form_code,table_name, action_type, log_description,userip,mrg_dtl_id,mrg_charge_type) VALUES(?,now(),?,?,?,?,?,?,?,?) ";

	
	public static final String SELECT_EMPLOYEE_LIST = "select emp_id as id, concat(emp_id,' - ',emp_name) as text  from employee_master ";
 
	
	public static final String INSERT_USER_LOG = "INSERT INTO user_log(employee_id, log_date, primary_data_id, form_code,table_name, action_type, log_description,userip,request_json) VALUES(:employeeId,now(),:primaryDataId,:formCode,:tableName,:actionType,:logDesc,:userip,CAST(:requestJson AS jsonb))";


	public static final String SELECT_EMPLOYEE_LIST1 = "SELECT  emp_id as id, (emp_id || '-' || emp_name) as text  FROM  employee_master  WHERE  DT_OF_LEAVE is null  and   status='Y' order by emp_name";

	
	public static final String getUserLogList(String fromDate, String toDate, String employeeNo, String formCode,String actionType) {
		String SELECT_AUDITLOG_LIST = "SELECT al.employee_id ||'-'||e.emp_name as employeeName, al.action_type actionType,al.primary_data_id as primaryDataId,f.form_code||'-'|| f.form_name formName, to_char(al.log_date,'DD/MM/YYYY hh24:MI:ss') logDate, al.log_description logDescription,al.user_log_id userLogId, userip as ipAddres FROM user_log  al " + "inner join employee_master e on e.emp_id = al.employee_id inner join form_master_new f on f.form_code = al.form_code";
		boolean conditionFlag = false;
		
		if ((fromDate != null && !fromDate.isEmpty()) || (toDate != null && !toDate.isEmpty()) 
			|| (employeeNo != null && !employeeNo.isEmpty()) || (formCode != null && !formCode.isEmpty()) || (actionType != null && !actionType.isEmpty())) {
			SELECT_AUDITLOG_LIST += " WHERE ";
			conditionFlag =  true;
		}
		boolean isWhere = true;
		if (fromDate != null && !fromDate.isEmpty()) {
			isWhere = false;
			if (toDate != null && !toDate.isEmpty()) {
				SELECT_AUDITLOG_LIST += " log_date::date between to_date('" + fromDate + "','dd/MM/yyyy')";
				SELECT_AUDITLOG_LIST += " and to_date('" + toDate + "','dd/MM/yyyy')";
			}else{
				toDate = fromDate;
				SELECT_AUDITLOG_LIST += " log_date::date between to_date('" + fromDate + "','dd/MM/yyyy')";
				SELECT_AUDITLOG_LIST += " and to_date('" + toDate + "','dd/MM/yyyy')";
			}
		}
		if (employeeNo != null && !employeeNo.isEmpty()) {
			if (!isWhere) {
				SELECT_AUDITLOG_LIST += " and al.employee_id = '" + employeeNo + "'";
			}else{
				SELECT_AUDITLOG_LIST += " al.employee_id = '" + employeeNo + "'";	
				isWhere = false;
			}
		}
		if (formCode != null && !formCode.isEmpty()) {
			if (!isWhere) {
				SELECT_AUDITLOG_LIST += " and al.form_code='" + formCode + "'";
			}else{
				SELECT_AUDITLOG_LIST += "  al.form_code='" + formCode + "'";
				isWhere = false;
			}
		}
		if(actionType != null && !actionType.isEmpty()){
			if (!isWhere) {
				SELECT_AUDITLOG_LIST += " and al.action_type='"+actionType+"'";
			}else{
				SELECT_AUDITLOG_LIST += "  al.action_type='"+actionType+"'";
				isWhere = false;
			}
		}
		
		if(conditionFlag){
		SELECT_AUDITLOG_LIST += " order by log_date desc";
		}else{
			
		SELECT_AUDITLOG_LIST += " order by log_date desc limit 100";	
		}
		
		
		return SELECT_AUDITLOG_LIST;
	}
	
	
	public static final String EXCEL_LIST(String employeeId, String formCode,String actionType, String dateFrom, String dateTo) {
		String SELECT_AUDITLOG_LIST = "SELECT al.employee_id ||'-'||e.emp_name as employeeName, al.action_type actionType,al.primary_data_id as primaryDataId,f.form_code||'-'|| f.form_name formName,al.table_name tableName, to_char(al.log_date,'DD/MM/YYYY hh24:MI:ss') logDate, al.log_description logDescription,al.user_log_id userLogId, userip as ipAddres FROM user_log  al " + "inner join employee_master e on e.emp_id = al.employee_id inner join form_master_new f on f.form_code = al.form_code";
		boolean conditionFlag = false;
		
		if ((dateFrom != null && !dateFrom.isEmpty()) || (dateTo != null && !dateTo.isEmpty()) 
			|| (employeeId != null && !employeeId.isEmpty()) || (formCode != null && !formCode.isEmpty()) || (actionType != null && !actionType.isEmpty())) {
			SELECT_AUDITLOG_LIST += " WHERE ";
			conditionFlag =  true;
		}
		boolean isWhere = true;
		if (dateFrom != null && !dateFrom.isEmpty()) {
			isWhere = false;
			if (dateTo != null && !dateTo.isEmpty()) {
				SELECT_AUDITLOG_LIST += " log_date::date between to_date('" + dateFrom + "','dd/MM/yyyy')";
				SELECT_AUDITLOG_LIST += " and to_date('" + dateTo + "','dd/MM/yyyy')";
			}else{
				dateTo = dateFrom;
				SELECT_AUDITLOG_LIST += " log_date::date between to_date('" + dateFrom + "','dd/MM/yyyy')";
				SELECT_AUDITLOG_LIST += " and to_date('" + dateTo + "','dd/MM/yyyy')";
			}
		}
		if (employeeId != null && !employeeId.isEmpty()) {
			if (!isWhere) {
				SELECT_AUDITLOG_LIST += " and al.employee_id = '" + employeeId + "'";
			}else{
				SELECT_AUDITLOG_LIST += " al.employee_id = '" + employeeId + "'";	
				isWhere = false;
			}
		}
		if (formCode != null && !formCode.isEmpty()) {
			if (!isWhere) {
				SELECT_AUDITLOG_LIST += " and al.form_code='" + formCode + "'";
			}else{
				SELECT_AUDITLOG_LIST += "  al.form_code='" + formCode + "'";
				isWhere = false;
			}
		}
		if(actionType != null && !actionType.isEmpty()){
			if (!isWhere) {
				SELECT_AUDITLOG_LIST += " and al.action_type='"+actionType+"'";
			}else{
				SELECT_AUDITLOG_LIST += "  al.action_type='"+actionType+"'";
				isWhere = false;
			}
		}
		
		if(conditionFlag){
		SELECT_AUDITLOG_LIST += " order by log_date desc";
		}else{
			
		SELECT_AUDITLOG_LIST += " order by log_date desc limit 100";	
		}
		System.out.println(SELECT_AUDITLOG_LIST);
		
		return SELECT_AUDITLOG_LIST;
		
		}

}
