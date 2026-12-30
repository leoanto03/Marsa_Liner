package com.feedertech.templates.dashboardMaster;
public class DashBoardMasterQueryUtil {

	public static String list= "select dm.s_no as sNo,dmt.type_name as type,title as title,created_by as createdBy,to_char(created_date,'dd/mm/yyyy') as createdOn,modified_by modifiedBy,to_char(modified_date,'dd/mm/yyyy') as modifiedOn from dashboard_master dm inner join dashboard_master_type dmt on dmt.type_id=dm.form_type order by created_date desc";

	public static String GENERATE_BRANCH_CODE ="SELECT  case when (select max(branch_code )from branch where branch_code~*?)"
			+ " is null then '0001' ELSE   lpad(cast(cast((SUBSTRING((select max(branch_code) from branch where branch_code~*?),2))" 
			+ " as int)+1  as text),4,'0')  END";

	public static String INSERT ="insert into dashboard_master (form_type,title,description,youtube_link,img_upload,doc_upload,created_by,created_date,notification_cat,group_cat,individual_cat) values (?,?,?,?,?,?,?,now(),?,?,?) RETURNING s_no";
	
	public static String INSERT_FILE_PATH="insert into dashboard_master_upload (dash_no,dash_type,dash_path,upld_type,created_by,created_date) values(?,?,?,?,?,now())";
	
	public static String GET_BRANCH_EDIT ="select s_no as sNo,form_type as type,title as title,description as description,youtube_link as youtubeLink,img_upload as uploadImg,doc_upload as uploadDoc from dashboard_master where s_no=?";
	
	public static String UPDATE ="update dashboard_master set form_type=?,title=?,description=?,youtube_link=?,img_upload=?,doc_upload=?,modified_by=?,modified_date=now() where s_no=?";
	
	public static String delete ="delete from dashboard_master where s_no=?";

	public static String GET_DROPDOWN= "select type_id as id,type_name as text from dashboard_master_type order by type_name asc";

	public static String GET_DROPDOWN_STATE= "SELECT state_code as  id,"
			+ "(coalesce(state_shortname,'-')|| '-' || coalesce(state_name,'-')) as  text FROM state order by text";


	public static String GET_DROPDOWN_COMPANY= "SELECT company_code as  id,"
			+ "(coalesce(short_name,'-')|| '-' || coalesce(company_name,'-')) as  text FROM company_master order by text";
	
	
	public static String CorporateList="select s_no as sNo,form_type as type,title as title,CASE WHEN modified_date is not null THEN to_char(modified_date,'dd MON yyyy') ELSE to_char(created_date,'dd MON yyyy') end as createdOn from dashboard_master where form_type='1' order by created_date desc";
	public static String employeeHandBookList="select s_no as sNo,form_type as type,title as title,CASE WHEN modified_date is not null THEN to_char(modified_date,'dd MON yyyy') ELSE to_char(created_date,'dd MON yyyy') end as createdOn from dashboard_master where form_type='3' order by created_date desc";
	public static String eventsList="select s_no as sNo,form_type as type,title as title,CASE WHEN modified_date is not null THEN to_char(modified_date,'dd MON yyyy') ELSE to_char(created_date,'dd MON yyyy') end as createdOn from dashboard_master where form_type='2' order by created_date desc";
	public static String insuranceList="select s_no as sNo,form_type as type,title as title,CASE WHEN modified_date is not null THEN to_char(modified_date,'dd MON yyyy') ELSE to_char(created_date,'dd MON yyyy') end as createdOn from dashboard_master where form_type='5' order by created_date desc";
	public static String vacanciesList="select s_no as sNo,form_type as type,title as title,CASE WHEN modified_date is not null THEN to_char(modified_date,'dd MON yyyy') ELSE to_char(created_date,'dd MON yyyy') end as createdOn from dashboard_master where form_type='4' order by created_date desc";
	public static String complianceList="select s_no as sNo,form_type as type,title as title,CASE WHEN modified_date is not null THEN to_char(modified_date,'dd MON yyyy') ELSE to_char(created_date,'dd MON yyyy') end as createdOn from dashboard_master where form_type='6' order by created_date desc";

	public static String empBdayList="select concat(first_name,' ',middle_name,' ',surname) as empName,emp_id as empNo,to_char(dt_of_birth,'dd MONTH') as empDob from employee_master where EXTRACT(MONTH FROM dt_of_birth)=EXTRACT(MONTH FROM CURRENT_DATE) order by to_char(dt_of_birth,'dd') asc";
	
	public static String getDashboardMainEdit="select dmt.type_name as type,title as title,user_name as createdBy,CASE WHEN modified_date is not null THEN to_char(modified_date,'dd MON yyyy HH24:MI:SS') ELSE to_char(created_date,'dd MON yyyy HH24:MI:SS') end  as createdOn,description as description,youtube_link as youtubeLink,img_upload as uploadImg,doc_upload as uploadDoc from dashboard_master dm inner join dashboard_master_type dmt on dmt.type_id=dm.form_type inner join user_master em on em.user_id=CASE WHEN dm.modified_by is not null THEN dm.modified_by ELSE dm.created_by end where dm.s_no=?";

	public static String GCM_LIST ="select gcm_token as gcmToken from user_master where gcm_token is not null and gcm_token != ''";
	

	
	public static String GET_FILE_PATH="select s_no,dash_path from dashboard_master_upload where dash_no=?";
	
	public static String UPDATE_FILE_PATH="insert into dashboard_master_upload (dash_no,dash_type,dash_path,upld_type,modified_by,modified_date) values(?,?,?,?,?,now())";
	
	public static String DELETE_FILE_PATH="delete from dashboard_master_upload where dash_no=?";
	
	public static String requestList="SELECT TO_CHAR(requested_date,'dd MON yyyy') as requestDate, (select concat(first_name,' ',middle_name,' ',surname) from employee_master where emp_id=requested_for) as requestForName, case when request_type=1 then 'TRAIN'  when  request_type=2 then 'AIR'  else 'HOTEL' end as  requestType From travel_booking_request where status=3 ORDER BY requested_date DESC";

	public static String probationList="select concat(first_name,' ',middle_name,' ',surname) as empName,emp_id as empNo,to_char(relieving_date,'dd MON YYYY') as empDob from employee_master where employee_type_id =2 and relieving_date::date <= CURRENT_DATE + INTERVAL '60 day' order by relieving_date asc";
	
	
	public static String ALL_USERS_LIST= "select user_id as id,user_name as text from user_master";

	public static String ALL_REGION_LIST= "select reg_code as id,reg_name as text from region";
	
	public static String ALL_DEPARTMENT_LIST= "select dept_code as id,dept_name as text from department_master";

	public static String ALL_BRANCH_LIST= "select branch_code as id,branch_name as text from branch";

}


