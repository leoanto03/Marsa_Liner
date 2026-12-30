package com.feedertech.salesmktg.managestack;

public class ManageStackQueryUtil {
	
	public static final String list ="select code as stackName,code as rowid,description as stackdescription,stack_active as active from stack_tbl order by code asc";

	public static final String save ="INSERT INTO stack_tbl(code,description,agent_code,cons_code,created_by,created_dt,stack_active)VALUES (?,?,?,?,?,now(),?)";

	public static final String deactive_stack = "update stack_tbl set stack_active = 'N',deactive_by=?,deactive_dt = now() where code = ?";

	public static final String active_stack = "update stack_tbl set stack_active = 'Y',active_by=?,active_dt = now() where code = ?";
	
	public static String delete = "delete from stack_tbl where code = ?";
	
	public static String EDIT = "select code as stackName,code as rowid,description as stackdescription,stack_active as active from stack_tbl where UPPER(code) =?";
	
	public static String checkStackname = "SELECT count(*) FROM stack_tbl WHERE UPPER(code)=UPPER(?)";
	
	public static String checkbooking = "select count(*) from booking_request_detail WHERE UPPER(stack)=UPPER(?)";
}
