package com.feedertech.master.user.userRightsUpload;

public class UserRightsUploadQueryUtil {

	public static final String INSERT_USER_RIGHTS = "INSERT INTO USER_RIGHTS_NEW (COMPANY_USER_ID,FORM_PROPERTY_ID) values(?,?)";

	public static final String getCompanyId = "SELECT COMPANY_USER_ID FROM COMPANY_USER WHERE  COMPANY_CODE = ? AND USER_ID = ?";

	public static String getUser = "SELECT emp_id as user_id, emp_id as id, (emp_id || '-' || emp_name) as text,emp_name as user_name FROM employee_master WHERE DT_OF_LEAVE is null and status='Y' order by emp_name";

	public static String getCompany = "SELECT COMPANY_CODE ,LOCATION, COMPANY_CODE as id,case when is_operation='Y' then location ||' : '||SHORT_NAME ||'(OP)' else location ||' : '||SHORT_NAME end as text, LOCATION,COMPANY_NAME FROM COMPANY_MASTER where  active='Y' ORDER BY LOCATION";

	public static String getPropertyCode = "select property_code from form_property fp left join form_master_new fm on fm.form_code = fp.form_code where fm.form_name = ?";

	public static String getFormPropertyID = "select form_property_id::varchar from form_property fp left join form_master_new fm on fm.form_code = fp.form_code where fm.form_name = ?";

	public static String getCount = "select count(*) from user_rights_new where form_property_id = ?::int and company_user_id = ?::int";

	public static String delete_User = "delete from user_rights_new where company_user_id = ? and form_property_id = ?";

}
