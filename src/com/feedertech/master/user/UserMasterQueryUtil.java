package com.feedertech.master.user;

public class UserMasterQueryUtil {

	// @formatter:off



	public static final String GETCOMPANYUSERLIST_ONLY_SIN_DX = "select distinct cu.company_code as id, COALESCE(cu.IS_PRIMARY,0) as baseCompany,"
			+ "CASE WHEN cu.company_code='C0001' THEN 'C0001-DXB-MKTG' WHEN cu.company_code='C0028' THEN 'C0028-SIN-MKTG' WHEN cu.company_code='C0029' THEN 'C0029-PKG-MKTG' ELSE cm.company_code || '-' || cm.SHORT_NAME END as text from company_user cu  join company_master cm "
			+ "on cm.company_code = cu.company_code "
			+ "join user_rights_new urn "
			+ "on urn.company_user_id = cu.company_user_id "
			+ "join form_property fp on fp.form_property_id  = urn.form_property_id where fp.form_code = ? and cu.user_id = ? and  cm.active='Y' "
			+ " and cu.company_code  in ('C0001','C0028','C0029')";

	public static final String GETCOMPANYUSERLIST = "select distinct cu.company_code as id, COALESCE(cu.IS_PRIMARY,0) as baseCompany,"
			+ "cm.company_code || '-' || cm.SHORT_NAME as text from company_user cu  join company_master cm "
			+ "on cm.company_code = cu.company_code "
			+ "join user_rights_new urn "
			+ "on urn.company_user_id = cu.company_user_id "
			+ "join form_property fp on fp.form_property_id  = urn.form_property_id where fp.form_code = ? and cu.user_id = ? and  cm.active='Y'  ";
//			+ " and cu.company_code  in ('C0001')";

	public static final String GETCOMPANYUSERLISTSTAFFMAST = "select distinct cu.company_code as id, COALESCE(cu.IS_PRIMARY,0) as baseCompany, "
			+ " cm.company_code || '-' || cm.SHORT_NAME as text from "
			+ " staff_master sm join company_user cu "
			+ " on cu.company_code = sm.company_code "
			+ " join company_master cm "
			+ " on cm.company_code = cu.company_code " 
			+ " join user_rights_new urn "
			+ " on urn.company_user_id = cu.company_user_id " 
			+ " join form_property fp on fp.form_property_id  = urn.form_property_id where fp.form_code = ? and cu.user_id = ?";

	public static final String sCheckEmployeeCompny = "select count(company_code) as ct from employee_master where company_code = ? and EMP_ID = ?";


	public static final String FORM_CODE_LIST_FROM_USER_RIGHTS = "SELECT FORM_CODE FROM FORM_PROPERTY WHERE FORM_PROPERTY_ID IN(SELECT FORM_PROPERTY_ID "
											+ "FROM "
											+ "USER_RIGHTS_NEW "
											+ "WHERE COMPANY_USER_ID = ?)";


	public static final String GET_FORM_MASTER_PARENT_LIST_BASE = "SELECT FORM_CODE,FORM_NAME,"
			+ " DISPLAY_ORDER,"
			+ "IMAGE_ICON_URL,"
			+ " MODULE_CODE,"
			+ "FORM_CODE_PARENT,"
			+ "FORM_URL,"
			+ " IS_PARENT FROM FORM_MASTER_NEW where MODULE_CODE IN (?) and FORM_CODE "
			+ "in(SELECT distinct FORM_CODE_PARENT"
			+ " FROM FORM_MASTER_NEW fm inner join FORM_PROPERTY fp on fm.FORM_CODE=fp.FORM_CODE"
			+ " inner join USER_RIGHTS_NEW ur on ur.FORM_PROPERTY_ID=fp.FORM_PROPERTY_ID"
			+ " inner join company_user cu on cu.company_user_id=ur.company_user_id where cu.is_primary=1) and IS_ACTIVE='Y' ";

	public static final String Check_User_Available = "SELECT count(*) from employee_master where status = 'Y' and UPPER(email_id) =UPPER(?)";

	public static final String Check_Customer_User_Available = "SELECT count(*) from customer_master_new where UPPER(email_id) =UPPER(?)";

	
	public static final String GET_CUST_USER = "SELECT em.customer_id as emp_id," 
			+"										  em.customer_name as emp_name," 
			+"										  em.password," 
			+"										  em.EMAIL_ID," 
			+"										  coalesce(em.PROFILE_IMG, 'a0.jpg') as PROFILE_IMG," 
			+"										  em.company_code" 
			+"										FROM customer_master_new em" 
			+"										INNER JOIN COMPANY_MASTER cm" 
			+"										ON cm.company_code  = em.company_code" 
			+"										WHERE   UPPER(email_id) =UPPER(?)" 
			+"										LIMIT           1;";

	public static final String GET_CUSTOMER_COMPANY_USER_ID = "SELECT COMPANY_USER_ID "
			+ "FROM "
			+ "CUSTOMER_COMPANY_USER "
			+ "WHERE  COMPANY_CODE = ? "
			+ "AND USER_ID = ? ";

	public static final String FORM_CUSTOMER_PROPERTY_LIST_FROM_USER_RIGHTS= "SELECT FORM_PROPERTY_ID "
											+ "FROM "
											+ "customer_user_rights_new "
											+ "WHERE COMPANY_USER_ID = ?";

	public static final String GET_CUSTOMER_FORM_CODE_URL = "SELECT "
			+ "form_code, "
			+ "form_list_page_url "
			+ "FROM customer_form_master_new "
			+ "where "
			+ "form_code is not null "
			+ "and "
			+ "form_list_page_url is not null and IS_ACTIVE='Y'";

	public static final String ALL_COMPANY_DELETE_FORM_PROPERTY_LIST_USER = "DELETE "
			+"FROM USER_RIGHTS_NEW "
			+"WHERE COMPANY_USER_ID IN "
			+"  (SELECT COMPANY_USER_ID FROM COMPANY_USER WHERE USER_ID = ? "
			+"  )";

	public static final String GET_All_COMPANY_USER_ID = "SELECT COMPANY_USER_ID "
			+ "FROM "
			+ "COMPANY_USER "
			+ "WHERE  COMPANY_CODE = ? "
			+ "AND USER_ID = ? ";

	public static final String INSERT_ALL_COMPANY_USER_ID = "INSERT INTO COMPANY_USER "
			+ "(USER_ID,COMPANY_CODE,IS_PRIMARY) "
			+ "VALUES (?,?,?) returning company_user_id";

	public static final String INSERT_All_COMPANY_TO_COMPANY = "INSERT INTO USER_RIGHTS_NEW "
			+"("
			+" COMPANY_USER_ID, "
			+" FORM_PROPERTY_ID "
			+") "
			+"SELECT ?, "
			+"FORM_PROPERTY_ID "
			+"FROM "
			+"USER_RIGHTS_NEW "
			+"WHERE "
			+"COMPANY_USER_ID = ?";

	public static final String GET_COMPCODE = "select company_code from company_user where user_id = ?";


	public static String GET_FORM_CODE_URL = "SELECT "
			+ "form_code, "
			+ "form_list_page_url "
			+ "FROM form_master_new "
			+ "where "
			+ "form_code is not null "
			+ "and "
			+ "form_list_page_url is not null and IS_ACTIVE='Y'";

	public static String GET_ADD_FORM_CODE_URL = "SELECT "
			+ "form_code, "
			+ "form_add_page_url "
			+ "FROM form_master_new "
			+ "where "
			+ "form_code is not null "
			+ "and "
			+ "form_add_page_url is not null and IS_ACTIVE='Y'";

	public static String GET_CUST_ADD_FORM_CODE_URL = "SELECT "
			+ "form_code, "
			+ "form_add_page_url "
			+ "FROM customer_form_master_new "
			+ "where "
			+ "form_code is not null "
			+ "and "
			+ "form_add_page_url is not null and IS_ACTIVE='Y'";


	public static String MENU_MASTER = "SELECT MENU_ID, "
									+"  MENU_NAME, "
									+"  MENU_URL, "
									+"  MENU_PARENT_ID "
									+"FROM MENU_MASTER "
									+"ORDER BY MENU_PARENT_ID, "
									+"  MENU_SEQUENCE";


	public static String GET_COMPANY_ID_LIST = "SELECT COMPANY_CODE "
											+ "FROM "
											+ "COMPANY_USER "
											+ "WHERE USER_ID = ?";

	public static String GET_COMPANY_USER_ID = "SELECT COMPANY_USER_ID "
											+ "FROM "
											+ "COMPANY_USER "
											+ "WHERE  COMPANY_CODE = ? "
											+ "AND USER_ID = ? ";

	public static String INSERT_COMPANY_USER_ID = "INSERT INTO COMPANY_USER "
											+ "(USER_ID,COMPANY_CODE,IS_PRIMARY) "
											+ "VALUES (?,?,?) returning company_user_id";


	public static String GET_DESIGNATION_LIST = "SELECT DESGN_CODE ,"
			+ "DESGN_NAME,"
			+ " DESGN_DESC AS DESGN_DESC,  DESGN_CODE as id, (DESGN_NAME || '-' || DESGN_DESC) as text"
			+ " FROM"
			+ " DESIGNATION_MASTER WHERE DESGN_STATUS = 'Y'"
			+ " ORDER BY DESGN_NAME";

	public static String GET_COMPANY_LIST = "SELECT COMPANY_CODE ,"
			+ "LOCATION, COMPANY_CODE as id,case when is_operation='Y' then location ||' : '||SHORT_NAME ||'(OP)' else location ||' : '||SHORT_NAME end as text, LOCATION,"
			+ "COMPANY_NAME "
			+ "FROM "
			+ "COMPANY_MASTER where  active='Y' "
//			+ " where COMPANY_CODE in ('C0001')  "
			+ "  ORDER BY LOCATION";

	public static String GET_COMPANY_BEAN = "SELECT COMPANY_CODE ,"
			+ "LOCATION, COMPANY_CODE as id, LOCATION as text,"
			+ "COMPANY_NAME "
			+ "FROM "
			+ "COMPANY_MASTER "
			+ "WHERE COMPANY_CODE = ?";

	public static String GET_USER_ITEM = "SELECT emp_id as user_id, "
											+ "emp_name as  user_name "
											+ "FROM "
											+ "employee_master "
											+ "WHERE emp_id = ?  ";

	public static String GET_USRLST_BY_COMPCODE = "SELECT emp_id as user_id, "
			+ "emp_id as id,"
			+ "(emp_id || '-' || emp_name) as  user_name,"
			+ "(emp_id || '-' || emp_name) as  text "
			+ "FROM "
			+ "employee_master "
			+ "WHERE "
			+ "DT_OF_LEAVE is null "
			+ "and "
			+ "status='Y' "
			+ "and "
			+ "company_code=? "
			+ "order by emp_name";

	public static String GET_USER_LIST = "SELECT emp_id as user_id, emp_id as id, (emp_id || '-' || emp_name) as text, "
			+ "emp_name as user_name "
			+ "FROM "
			+ "employee_master "
			+ "WHERE "
			+ "DT_OF_LEAVE is null "
			+ "and "
			+ "status='Y' order by emp_name";

	public static String GET_MODULE_MASTER_LIST ="SELECT MODULE_CODE, "
											+"  MODULE_NAME, MODULE_CODE AS id, MODULE_NAME as text, "
											+"  DISPLAY_ORDER, "
											+"  IMAGE_ICON_URL "
											+"FROM MODULE_MASTER WHERE MODULE_CODE != 'M0000'";

	public static String GET_MODULE_MASTER_FINANCE_LIST ="SELECT MODULE_CODE, "
											+"  MODULE_NAME, MODULE_CODE AS id, MODULE_NAME as text, "
											+"  DISPLAY_ORDER, "
											+"  IMAGE_ICON_URL "
											+"FROM MODULE_MASTER WHERE (MODULE_CODE != 'M0000' and MODULE_CODE = 'M0001')";

	public static String GET_MODULE_MASTER_OPERATION_LIST ="SELECT MODULE_CODE, "
											+"  MODULE_NAME, MODULE_CODE AS id, MODULE_NAME as text, "
											+"  DISPLAY_ORDER, "
											+"  IMAGE_ICON_URL "
											+"FROM MODULE_MASTER WHERE (MODULE_CODE != 'M0000' and MODULE_CODE != 'M0001')";

	public static String GET_FORM_MASTER_LIST_ALL = " SELECT "
			+"  FORM_CODE, "
			+"  FORM_NAME, "
			+"  DISPLAY_ORDER, "
			+"  IMAGE_ICON_URL, "
			+"  MODULE_CODE, "
			+"  FORM_CODE_PARENT, "
			+"  FORM_URL, "
			+"  IS_PARENT "
			+"FROM FORM_MASTER_NEW where IS_ACTIVE='Y' "
			+"ORDER BY DISPLAY_ORDER,FORM_CODE  asc";

	public static String GET_CUSTOMER_FORM_MASTER_LIST_ALL = " SELECT "
			+"  FORM_CODE, "
			+"  FORM_NAME, "
			+"  DISPLAY_ORDER, "
			+"  IMAGE_ICON_URL, "
			+"  MODULE_CODE, "
			+"  FORM_CODE_PARENT, "
			+"  FORM_URL, "
			+"  IS_PARENT "
			+"FROM customer_form_master_new where IS_ACTIVE='Y' "
			+"ORDER BY DISPLAY_ORDER,FORM_CODE  asc";
	
	public static String GET_FORM_MASTER_LIST_ALL_AGENT = " SELECT "
			+"  FORM_CODE, "
			+"  FORM_NAME, "
			+"  DISPLAY_ORDER, "
			+"  IMAGE_ICON_URL, "
			+"  MODULE_CODE, "
			+"  FORM_CODE_PARENT, "
			+"  FORM_URL, "
			+"  IS_PARENT "
			+"FROM FORM_MASTER_NEW WHERE MODULE_CODE NOT IN('M0007') and IS_ACTIVE='Y' "
			+"ORDER BY DISPLAY_ORDER,FORM_CODE  asc";
	
	public static String GET_CUSTOMER_FORM_MASTER_LIST_ALL_AGENT = " SELECT "
			+"  FORM_CODE, "
			+"  FORM_NAME, "
			+"  DISPLAY_ORDER, "
			+"  IMAGE_ICON_URL, "
			+"  MODULE_CODE, "
			+"  FORM_CODE_PARENT, "
			+"  FORM_URL, "
			+"  IS_PARENT "
			+"FROM customer_form_master_new WHERE MODULE_CODE NOT IN('M0007') and IS_ACTIVE='Y' "
			+"ORDER BY DISPLAY_ORDER,FORM_CODE  asc";
	

	public static String GET_FORM_MASTER_LIST = " SELECT "
			+"  FORM_CODE, "
			+"  FORM_NAME, "
			+"  DISPLAY_ORDER, "
			+"  IMAGE_ICON_URL, "
			+"  MODULE_CODE, "
			+"  FORM_CODE_PARENT, "
			+"  FORM_URL, "
			+"  IS_PARENT "
			+" FROM FORM_MASTER_NEW "
			+" WHERE MODULE_CODE IN ('M0000',?) and IS_ACTIVE='Y' "
			+" ORDER BY FORM_CODE ASC";


	public static String GET_FORM_MASTER_PARENT_LIST = " SELECT "
			+"  FORM_CODE, "
			+"  FORM_NAME, "
			+"  DISPLAY_ORDER, "
			+"  IMAGE_ICON_URL, "
			+"  MODULE_CODE, "
			+"  FORM_CODE_PARENT, "
			+"  FORM_URL, "
			+"  IS_PARENT "
			+" FROM FORM_MASTER_NEW "
			+" WHERE MODULE_CODE IN (?) "
			+" AND IS_PARENT = ? and IS_ACTIVE='Y' "
			+" ORDER BY FORM_CODE ASC";

	public static String GET_FORM_MASTER_CHILD_LIST = " SELECT "
			+"  FORM_CODE, "
			+"  FORM_NAME, "
			+"  DISPLAY_ORDER, "
			+"  IMAGE_ICON_URL, "
			+"  MODULE_CODE, "
			+"  FORM_CODE_PARENT, "
			+"  FORM_URL, "
			+"  IS_PARENT "
			+" FROM FORM_MASTER_NEW "
			+" WHERE MODULE_CODE = ? "
			+" AND FORM_CODE_PARENT = ? "
			+" AND IS_PARENT = ? and IS_ACTIVE='Y' "
			+" ORDER BY DISPLAY_ORDER ASC";

	public static String GET_FORM_MASTER_CHILD_FINANCE_LIST = " SELECT "
			+"  FORM_CODE, "
			+"  FORM_NAME, "
			+"  DISPLAY_ORDER, "
			+"  IMAGE_ICON_URL, "
			+"  MODULE_CODE, "
			+"  FORM_CODE_PARENT, "
			+"  FORM_URL, "
			+"  IS_PARENT "
			+" FROM FORM_MASTER_NEW "
			+" WHERE MODULE_CODE = ? "
			+" AND FORM_CODE_PARENT = ? AND FORM_CODE not in ('F0286','F3648')"
			+" AND IS_PARENT = ? and IS_ACTIVE='Y' "
			+" ORDER BY DISPLAY_ORDER ASC";

	public static String GET_FORM_MASTER_CHILD_OPERATION_LIST = " SELECT "
			+"  FORM_CODE, "
			+"  FORM_NAME, "
			+"  DISPLAY_ORDER, "
			+"  IMAGE_ICON_URL, "
			+"  MODULE_CODE, "
			+"  FORM_CODE_PARENT, "
			+"  FORM_URL, "
			+"  IS_PARENT "
			+" FROM FORM_MASTER_NEW "
			+" WHERE MODULE_CODE = ? "
			+" AND FORM_CODE_PARENT = ? AND FORM_CODE not in ('F0286','F3647')"
			+" AND IS_PARENT = ? and IS_ACTIVE='Y' "
			+" ORDER BY DISPLAY_ORDER ASC";


	public static String INSERT_COMPANY_TO_COMPANY = "INSERT INTO USER_RIGHTS_NEW "
													+"("
													+" COMPANY_USER_ID, "
													+" FORM_PROPERTY_ID "
													+") "
													+"SELECT ?, "
													+"FORM_PROPERTY_ID "
													+"FROM "
													+"USER_RIGHTS_NEW "
													+"WHERE "
													+"COMPANY_USER_ID = ?";

	public static String GET_PROPERTY_MASTER_LIST ="SELECT PROPERTY_CODE, "
												+ "PROPERTY_NAME "
												+ "FROM "
												+ "PROPERTY_MASTER "
												+ "ORDER BY DISPLAY_ORDER ASC";


	public static String GET_FORM_PROPERTY_LIST ="SELECT FORM_PROPERTY_ID,"
			+ "FORM_CODE, "
			+ "PROPERTY_CODE "
			+ "FROM "
			+ "FORM_PROPERTY "
			+ "WHERE FORM_CODE = ? "
			+ "ORDER BY PROPERTY_CODE ASC";
	
	public static String GET_CUTSOMER_FORM_PROPERTY_LIST ="SELECT FORM_PROPERTY_ID,"
			+ "FORM_CODE, "
			+ "PROPERTY_CODE "
			+ "FROM "
			+ "customer_form_property "
			+ "WHERE FORM_CODE = ? "
			+ "ORDER BY PROPERTY_CODE ASC";

	public static String GET_FORM_PROPERTY_LIST_DESG ="SELECT fp.form_property_id, "
			+"  fp.form_code, "
			+"  fp.property_code, "
			+"  ( "
			+"  CASE NVL(dr.form_property_id,0) "
			+"    WHEN 0 "
			+"    THEN 'false' "
			+"    ELSE 'true' "
			+"  END) AS enabled "
			+"FROM form_property fp "
			+"LEFT JOIN "
			+"  (SELECT form_property_id FROM designation_rights WHERE desgn_code=:desgnCode "
			+"  ) dr "
			+"ON fp.form_property_id=dr.form_property_id "
			+"WHERE fp.FORM_CODE   IN (:formCodeSet) "
			+"ORDER BY fp.FORM_CODE";

	public static String GET_FORM_PROPERTY_LIST_COMPUSER ="SELECT fp.form_property_id, "
			+"  fp.form_code, "
			+"  fp.property_code, "
			+"  ( "
			+"  CASE NVL(ur.form_property_id,0) "
			+"    WHEN 0 "
			+"    THEN 'false' "
			+"    ELSE 'true' "
			+"  END) AS enabled "
			+"FROM form_property fp "
			+"LEFT JOIN "
			+"  (SELECT form_property_id FROM user_rights_new WHERE company_user_id=:companyUserId "
			+"  ) ur "
			+"ON fp.form_property_id=ur.form_property_id "
			+"WHERE fp.FORM_CODE   IN (:formCodeSet) "
			+"ORDER BY fp.FORM_CODE";

	public static String DELETE_FORM_PROPERTY_LIST_COMPUSER ="DELETE FROM "
											+ "USER_RIGHTS_NEW "
											+ "WHERE "
											+ "FORM_PROPERTY_ID IN  (:formPropertyId)"
											+ "AND "
											+ "COMPANY_USER_ID = :companyUserId";

	public static String DELETE_FORM_PROPERTY_LIST_USER = "DELETE "
											+"FROM USER_RIGHTS_NEW "
											+"WHERE COMPANY_USER_ID IN "
											+"  (SELECT COMPANY_USER_ID FROM COMPANY_USER WHERE USER_ID = ? "
											+"  )";

	public static String DELETE_FORM_PROPERTY_LIST_DESGN ="DELETE FROM "
											+ "DESIGNATION_RIGHTS "
											+ "WHERE "
											+ "FORM_PROPERTY_ID IN (:formPropertyId) "
											+ "AND "
											+ "DESGN_CODE = :desgnCode";


	public static String INSERT_FORM_PROPERTY_LIST ="INSERT INTO "
											+ "USER_RIGHTS_NEW "
											+ "(FORM_PROPERTY_ID,COMPANY_USER_ID) "
											+ "VALUES "
											+ "(?,?)";

	public static String INSERT_FORM_PROPERTY_LIST_DESGN_N_COMPUSER ="INSERT INTO "
											+ "USER_RIGHTS_NEW "
											+ "(FORM_PROPERTY_ID,COMPANY_USER_ID) "
											+ "SELECT FORM_PROPERTY_ID, ? FROM DESIGNATION_RIGHTS "
											+ "WHERE DESGN_CODE = ?";

	public static String INSERT_FORM_PROPERTY_LIST_DESGN ="INSERT INTO "
											+ "DESIGNATION_RIGHTS "
											+ "(FORM_PROPERTY_ID,DESGN_CODE) "
											+ "VALUES "
											+ "(?,?)";

	public static String FORM_CODE_SET_FROM_USER_RIGHTS ="SELECT DISTINCT FORM_CODE "
											+"FROM FORM_PROPERTY "
											+"WHERE FORM_PROPERTY_ID IN "
											+"(SELECT FORM_PROPERTY_ID FROM USER_RIGHTS_NEW WHERE COMPANY_USER_ID = ?)";

	public static String FORM_PROPERTY_LIST_FROM_USER_RIGHTS = "SELECT FORM_PROPERTY_ID "
											+ "FROM "
											+ "USER_RIGHTS_NEW "
											+ "WHERE COMPANY_USER_ID = ?";


	public static String FORM_PROPERTY_LIST_FROM_DESGN_RIGHTS = "SELECT FORM_PROPERTY_ID "
											+ "FROM "
											+ "DESIGNATION_RIGHTS "
											+ "WHERE DESGN_CODE = ?";

	public static String GET_USER = "SELECT em.emp_id, "
										+"  em.emp_name, "
										+"  cm.LOCATION, "
										+"  em.password, "
										+"  em.login_flag, "
										+"  em.EMAIL_ID, "
										+"  coalesce(em.PROFILE_IMG, 'a0.jpg') as PROFILE_IMG, "
										+"  em.company_code, "
										+"  dpm.DEPT_NAME, "
										+"  dm.DESGN_NAME, "
										+"  em.port "
										+"FROM employee_master em "
										+"INNER JOIN DEPARTMENT_MASTER dpm "
										+"ON dpm.DEPT_CODE = em.DEPT "
										+"INNER JOIN DESIGNATION_MASTER dm "
										+"ON dm.DESGN_CODE = em.DESIGNATION "
										+"INNER JOIN COMPANY_MASTER cm "
										+"ON cm.company_code  = em.company_code "
										+"WHERE  status          ='Y' AND UPPER(email_id) =UPPER(?)"
										+"AND DT_OF_LEAVE    IS NULL "
										+"LIMIT           1 ";


	public static String GET_USER_PERMISSION = "SELECT "
											+ "FORM_CODE, "
											+ "PROPERTY_CODE "
											+ "FROM "
											+ "FORM_PROPERTY "
											+ "WHERE FORM_PROPERTY_ID IN ("
											+ "SELECT FORM_PROPERTY_ID "
											+ "FROM "
											+ "USER_RIGHTS_NEW "
											+ "WHERE COMPANY_USER_ID = ?)";
 

	public static String GET_CUSTOMER_USER_PERMISSION = "SELECT "
											+ "FORM_CODE, "
											+ "PROPERTY_CODE "
											+ "FROM "
											+ "customer_form_property "
											+ "WHERE FORM_PROPERTY_ID IN ("
											+ "SELECT FORM_PROPERTY_ID "
											+ "FROM "
											+ "customer_user_rights_new "
											+ "WHERE COMPANY_USER_ID = ?)";
	
	
	public static String GET_USER_PERMISSION_AGENT = "SELECT "
											+ "FORM_CODE, "
											+ "PROPERTY_CODE "
											+ "FROM "
											+ "FORM_PROPERTY "
											+ "WHERE FORM_PROPERTY_ID IN ("
											+ "SELECT FORM_PROPERTY_ID "
											+ "FROM "
											+ "USER_RIGHTS_NEW "
											+ "WHERE COMPANY_USER_ID = ?) "
											+ "AND "
											+ "FORM_CODE IN (SELECT FORM_CODE FROM FORM_MASTER_NEW WHERE MODULE_CODE NOT IN('M0007') and IS_ACTIVE='Y' )";

	
	public static String GET_CUSTOMER_USER_PERMISSION_AGENT = "SELECT "
			+ "FORM_CODE, "
			+ "PROPERTY_CODE "
			+ "FROM "
			+ "customer_form_master_new "
			+ "WHERE FORM_PROPERTY_ID IN ("
			+ "SELECT FORM_PROPERTY_ID "
			+ "FROM "
			+ "customer_user_rights_new "
			+ "WHERE COMPANY_USER_ID = ?) "
			+ "AND "
			+ "FORM_CODE IN (SELECT FORM_CODE FROM customer_form_master_new WHERE MODULE_CODE NOT IN('M0007') and IS_ACTIVE='Y' )";

	
	public static void main(String[] args) {
			System.out.println(GET_USER);
	}
	
	public static String INSERT_USER_LOGIN_IP ="INSERT INTO USER_IP_LOGS (USER_ID,IP_ADDRS,CREATED_DT,ACTION) VALUES ( ?,?,?,?)";
	
	public static String  GET_EMP_NAME="select distinct company_master.short_name,user_id emp_id,emp_name,company_master.location companyrights,s.location,view_user_rights.company_code "+
 " from view_user_rights,company_master, company_master s where company_master.company_code=view_user_rights.company_code and "
 + "s.company_code=view_user_rights.empcompanycode  "+
 " ";
	
	public static String  GET_EMP_MODULE="select distinct module_master.module_code,module_master.module_name from form_master_new,module_master where form_code in ("+
			" select form_code from view_user_rights  where user_id=? and company_code=?) and module_master.module_code=form_master_new.module_code"+
			" order  by module_master.module_code ";
	
	public static String GET_EMP_RIGHTS=" select vur.* from view_user_rights vur inner join  form_master_new fmn on fmn.form_code=vur.form_code where fmn.is_active='Y' and user_id=? and vur.module_code=? and company_code=? ";

	public static String getCount="select count(*) from employee_master where UPPER(email_id)=UPPER(?)";
	
	public static String GET_EMP_COMPANY="select company_code from employee_master where emp_id=?";
	
	public static String insertUserCout = " INSERT INTO login_policy(user_id,login_count, created_date) VALUES (?,?, now())";

	public static String checkUserLoginCout = "select count(*) from login_policy where user_id=? and created_date between now() - interval '30 minutes' and now() and  login_count='Y' ";

	public static String checkUserCount ="SELECT 30 - FLOOR(EXTRACT(EPOCH FROM (NOW() - created_date)) / 60) AS minutes_remaining "
			+ "FROM login_policy WHERE user_id = ? AND created_date >= NOW() - INTERVAL '30 minutes' ORDER BY  created_date DESC LIMIT 1";
	
	public static final String GET_USER_NAME  = "select concat(emp_id,'(',emp_name,')') from employee_master where emp_id = ?";

	public static final String SuccessCountCheck = " select count(*) from login_policy where user_id=? and created_date between now() - interval '30 minutes' and now()  and  login_count='Y' ";

	public static final String UpdateSuccessCount = " update login_policy set login_count=? where user_id=? and created_date between now() - interval '30 minutes' and now()  and  login_count='Y' ";


}
