package com.feedertech.finance.controlscreen.claimapprovermapping;

public class claimApproverMappingQueryUtil {
	
	
	public static String CLAIM_APPROVER_MAIL_LIST = "select claimapprmapp_id as claimAppMapId, department as departmentId, em.emp_Id as employeeId, em.emp_name as employee, d.dept_name as department, "  
				+	" approver_level as approverLevel, " 
				+	" approver_emailid as approverEmailId, isActive as isActive, CASE WHEN approver_emailid not in (select approved_by from agent_correction) THEN 'N' ELSE 'Y' END as isApproved from claim_approver_mapping c,department_master d, employee_master em where c.department = d.dept_code and em.emp_id = c.employeeId and c.status = 'Y' "
				+	" union " 
				+	" select claimapprmapp_id as claimAppMapId, department as departmentId, '' as employeeId, '' as employee, d.dept_name as department, " 
				+	" approver_level as approverLevel, " 
				+	" approver_emailid as approverEmailId, isActive as isActive, CASE WHEN approver_emailid not in (select approved_by from agent_correction) THEN 'N' ELSE 'Y' END as isApproved from claim_approver_mapping c,department_master d" 
				+	" where c.department = d.dept_code and c.status = 'Y' and employeeId is null";
	
	
	//CASE WHEN approver_level like 'L1' THEN 'Level 1' ELSE 'Level 2' END
	
	/*
	 * public static String CLAIM_APPROVER_MAIL_LIST =
	 * "select claimapprmapp_id as claimAppMapId, department as departmentId, d.dept_name as department, level1appr_emailid as levelOneApprover, level2appr_emailid as levelTwoApprover \n"
	 * +
	 * "from claim_approver_mapping c,department_master d where c.department = d.dept_code and c.status = 'Y'"
	 * ;
	 */
	/*
	 * "select department as department, level1appr_emailid as levelOneApprover, level2appr_emailid as levelTwoApprover from claim_approver_mapping"
	 * ;	 */
	

	public static String APPROVER_MAIL_LIST = " select emp_id as id, email_id as text from employee_master where status = 'Y' " 
								+ " union " 
								+ " select '1' || claimapprmapp_id || department as id, level1appr_emailid as text from claim_approver_mapping "
								+ " where level1appr_emailid not in (select email_id from employee_master where status = 'Y') " 
								+ " union " 
								+ " select '2' || claimapprmapp_id || department as id, level2appr_emailid as text from claim_approver_mapping "
								+ " where level2appr_emailid not in (select email_id from employee_master where status = 'Y') "  
								+ " order by id desc ";	
	//select emp_id as id, email_id as text from employee_master where status = 'Y';
	
	
	public static String DEPARTMENT_LIST = "select dept_code as id,dept_name as text from department_master where dept_code not in ('DP011') order by dept_name asc ;";//  where dept_code in ('DP001','DP002','DP008','DP015')
	
	public static String GET_USER_LIST = " SELECT emp_id as user_id, emp_id as id, (emp_id || '-' || emp_name) as text, emp_name as user_name "
							+ " FROM employee_master WHERE DT_OF_LEAVE is null and status='Y' and login_flag = 'E' order by emp_name ";
	
	public static String EMPLOYEE_LIST = "select emp_id as employeeId, email_id as approverEmailId from employee_master where status = 'Y' and emp_id = ?";
	/*
	 * public static String SAVE_APPROVER_MAIL_LIST =
	 * "insert into claim_approver_mapping (department, level1appr_emailid, level2appr_emailid, createdby, createddate) "
	 * + " values(?,?,?,?,now()) ";
	 */
	
	public static String SAVE_APPROVER_MAIL_LIST = "insert into claim_approver_mapping (department, employeeId, approver_level, approver_emailid, createdby, createddate) " 
								+ 	" values(?,?,?,?,?,now())";
	
	/*
	 * public static String UPDATE_APPROVER_MAIL_LIST =
	 * "Update claim_approver_mapping set department = ?, level1appr_emailid = ?, level2appr_emailid = ?, "
	 * +
	 * "modifiedby = ?, modifieddate = now() where claimapprmapp_id = ?::int ";
	 */
	
	
	public static String UPDATE_APPROVER_MAIL_LIST = " Update claim_approver_mapping set department = ?, employeeId = ?, approver_level = ?, approver_emailid = ?, isActive = ?, " 
								+ " modifiedby = ?, modifieddate = now() where claimapprmapp_id = ?::int ";
	
	
	
	public static String DELETE_CLAIM_APPROVER_MAIL = "Update claim_approver_mapping set status = 'N', modifiedby = ?, modifieddate = now() where claimapprmapp_id = ?::int";	
	
	
	public static String CHECK_DEPARTMENT = "select count(*) from claim_approver_mapping where department = ? and approver_emailid  like '%?%' and status = 'Y' and isActive = 'Y'";
	
		
}
