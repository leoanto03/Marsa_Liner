package com.feedertech.master.projectdeclaration;

public class ProjectDeclarationQueryUtil {
	
	public static String PROJECT_CODE = "SELECT CASE WHEN MAX(PROJECT_ID) IS NULL  THEN 'P0000' ELSE rpad(MAX(PROJECT_ID),1,'P')|| lpad(cast(cast((SUBSTRING(MAX(PROJECT_ID),4)) as int)+1  as text),4,'0') END FROM project_master";

	public static String sViewProject = "select project_id projectcode,project_name projectname,acct_head_name acctheadname,acct_head_code acctheadcode from project_master,account_head_master where acct_head_code= trans_allocation order by project_id desc";
	public static String sAcctHeadName = "select acct_head_code acctheadcode,acct_head_name acctheadname from account_head_master";
	public static String sAddProjectDeclaration = "INSERT INTO project_master (PROJECT_ID, PROJECT_NAME,OBJECTIVE,PROJECT_COORDINATION,TRANS_ALLOCATION)VALUES(:projectCode,:projectname,:objective,:projectcoordination,:acctheadcode)";
	public static String sDeleteProjectDeclaration = "DELETE  FROM project_master WHERE project_id = ?";
	public static String sEditProjectDeclaration = " SELECT project_id projectcode,project_name projectname,objective objective,project_coordination projectcoordination,trans_allocation acctheadcode FROM project_master where project_id =?";
	public static String sUpdateProjectDeclaration = "UPDATE project_master SET  project_id=:projectcode,project_name=:projectname,objective=:objective,project_coordination=:projectcoordination,trans_allocation=:acctheadcode WHERE project_id=:projectcode";

}
