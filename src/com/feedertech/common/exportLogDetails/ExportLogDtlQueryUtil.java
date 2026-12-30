package com.feedertech.common.exportLogDetails;

public class ExportLogDtlQueryUtil {

	public static final String List = "select  e.exp_log_id as logid,f.form_name as formname,a.emp_name as empname,e.export_name as exportname,e.export_type as exporttype ,to_char(e.export_date,'dd/mm/yyyy') as exportdate from  export_log_dtl e  join   form_master_new f on  e.form_code = f.form_code join employee_master a on a.emp_id=e.emp_id ORDER BY export_date DESC";
	public static final String GL_LIST = "select * from vw_gl_list(?)";

}
