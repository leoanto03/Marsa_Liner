package com.feedertech.master.user.recentlyChanged;

public class RecentlyChangedQueryUtil {
	
	public static String GET_RECENTLY_CHANGED_CODE = "SELECT DISTINCT MAX(ID) FROM RECENTLY_CHANGED";

	public static String SAVE_RECENTLY_CHANGED = "INSERT INTO RECENTLY_CHANGED(form_code,changes,impl_Date,created_date,user_name) VALUES(?,?,to_date(?,'dd/mm/yyyy'),NOW(),?)";

	public static String UPDATE_RECENTLY_CHANGED_DATA = "UPDATE RECENTLY_CHANGED SET form_code= ?,changes=?,impl_Date=to_date(?,'dd/mm/yyyy'),user_name= ? WHERE id = ?";

	public static String GET_RECENTLY_CHANGED_LIST = "SELECT t1.id AS recentlyChangedCode,t2.form_name,t1.changes,to_char(t1.impl_date,'DD/MM/YYYY') AS impl_date,t3.emp_name as user_name FROM RECENTLY_CHANGED t1 INNER JOIN FORM_MASTER_NEW t2 ON t1.form_code = t2.form_code INNER JOIN EMPLOYEE_MASTER t3 ON t1.user_name = t3.emp_id ORDER BY recentlyChangedCode DESC";

	public static String DELETE_RECENTLY_CHANGED = "DELETE FROM RECENTLY_CHANGED WHERE id = ?";

	public static String GET_RECENTLY_CHANGED_LIST_ON_EDIT = "SELECT form_code AS formName, changes, to_char(impl_date,'DD/MM/YYYY') AS impl_date,user_name,id AS recentlyChangedCode FROM RECENTLY_CHANGED WHERE id = ?";

	//public static final String CHECK_RECENTLY_CHANGED = "SELECT count(id) as recentlyChangedCode from RECENTLY_CHANGED";
	
	final static String GET_FORM_NAME_LIST = "SELECT form_code AS id,form_name AS text FROM FORM_MASTER_NEW ORDER BY form_name";
	
	public static String GET_MARQUEE_LIST = "SELECT STRING_AGG (concat(form_name,' has recent changes with ',changes,' on ', to_char(impl_date,'DD/MM/YYYY')),' , ') as marqueeName FROM RECENTLY_CHANGED t1 INNER JOIN FORM_MASTER_NEW t2 ON t1.form_code = t2.form_code WHERE t1.form_code in(select ur.form_code from view_user_rights ur left join module_master mm on mm.module_code=ur.module_code left join form_master_new fm on fm.form_code=ur.form_code where user_id=? and is_active='Y' order by ur.module_code) AND impl_date BETWEEN now() - interval '2 day' AND now()";
	
}
