package com.feedertech.master.salescallreport;

public class SalesCallReportsQueryUtil {
	
	public static String BOOKING_REPORT_LIST = "with A as (Select b.booking_no as bookingNo,booking_date as issueDate,cm.cust_name as customer,pol as pol,destination as fpod,cm.cust_code, case when bd.cont_type like '%20%' then sum(quantity :: numeric ) else 0 end as containertype20 ,case when bd.cont_type like '%40%' then sum(quantity :: numeric) else 0 end as containertype40 from booking b"
			+ "  inner join customer_master cm on b.customer = cm.cust_code inner join booking_dtl bd on bd.booking_no=b.booking_no where quantity :: numeric > 0 group by b.booking_no ,booking_date ,cm.cust_name ,pol ,destination,cont_type,cm.cust_code)"
			+ "select ROW_NUMBER () OVER (ORDER BY A.bookingNo) as slno,A.bookingNo,A.issueDate,A.customer,A.pol,A.fpod,sum(A.containertype20) as containertype20,sum(A.containertype40) as containertype40,A.cust_code from A where 1=1 ";

	public static String getListData(SalesCallReportsBean objBookingReportBean) {
		// TODO Auto-generated method stub
		return null;
	}
	
	//public static String get_emp_List = "select EXTRACT(WEEK FROM scd.salescall_obj_date)::int as weekNo,to_char(scd.salescall_obj_date,'dd/mm/yyyy') as dateOfCall,case when sch.customer_type is not null then sch.customer_type else sph.customer_type end as customerType,case when lead_customer is not null then lead_customer else sph.customer_id end as customerName,sch.person_met as personMet,emp_name as salesPerson,sch.executive,scd.objective as objective,c.commodity as commodity,conditions as conditions,support as support,not_support as notSupport,scd.remarks as remarks,concat((select pm.csl_portcode from port_master pm where pm.portcode=spd.pol limit 1),'-',(select pm.csl_portcode from port_master pm where pm.portcode=spd.pod limit 1)) as port,concat(spd.dfteu,'-',spd.rfteu) as teus from salescall_hdr sch left join salescall_dtl_obj scd on scd.salescall_hdr_auto_id=sch.salescall_hdr_auto_id left join commodity c on c.commodity_code=scd.commodity left join employee_master em on em.emp_id=sch.executive  FULL OUTER join sales_plan_hdr sph on sph.customer_id=sch.lead_customer FULL OUTER join sales_plan_dtl spd on spd.sales_plan_hdr_id=sph.sales_plan_hdr_id";
	public static String DOC_LIST = "select concat(first_name,' ',middle_name,' ',surname) as empName,emp_id as empId,'Passport' as docType,ed.passport_no as docNum,to_char(passport_issued_date,'dd/mm/yyyy') as docIssuedDate,to_char(passport_expiry_date,'dd/mm/yyyy') as docExpiryDate,passport_issued_place as docIssuedPlace from employee_documents ed inner join employee_master em on em.emp_id=ed.employee_id union all select concat(first_name,' ',middle_name,' ',surname) as empName,emp_id as empId,'Driving License' as docType,ed.driving_license_no as docNum,to_char(license_issued_date,'dd/mm/yyyy') as docIssuedDate,to_char(license_expiry_date,'dd/mm/yyyy') as docExpiryDate,'' as docIssuedPlace from employee_documents ed inner join employee_master em on em.emp_id=ed.employee_id union all select concat(first_name,' ',middle_name,' ',surname) as empName,emp_id as empId,'Visa' as docType,ed.visa_reference_number as docNum,to_char(visa_issued_date,'dd/mm/yyyy') as docIssuedDate,to_char(visa_expiration_date,'dd/mm/yyyy') as docExpiryDate,'' as docIssuedPlace from employee_documents ed inner join employee_master em on em.emp_id=ed.employee_id";

	//public static String companyList="select branch_code as id,branch_name as text from branch order by branch_name asc";
	
	public static String companyList="select company_code as id,company_name as text from company_master order by company_name asc limit 1";

	
	public static String departmentList="select dept_code as id,dept_name as text from department_master order by dept_name asc";
	
	public static String empList="select emp_id as id,concat(emp_name) as text from employee_master order by emp_name asc";
	
	public static String positionList="select desgn_code as id,desgn_name as text from  designation_master order by desgn_name asc";
	
	public static String DOC_LIST_FILTER="with a as(select concat(first_name,' ',middle_name,' ',surname) as empName,emp_id as empId,dept as dept,branch_department_id as comp,'Passport' as docType,ed.passport_no as docNum,to_char(passport_issued_date,'dd/mm/yyyy') as docIssuedDate,to_char(passport_expiry_date,'dd/mm/yyyy') as docExpiryDate,passport_issued_place as docIssuedPlace from employee_documents ed inner join employee_master em on em.emp_id=ed.employee_id union all select concat(first_name,' ',middle_name,' ',surname) as empName,emp_id as empId,dept as dept,branch_department_id as comp,'Driving License' as docType,ed.driving_license_no as docNum,to_char(license_issued_date,'dd/mm/yyyy') as docIssuedDate,to_char(license_expiry_date,'dd/mm/yyyy') as docExpiryDate,'' as docIssuedPlace from employee_documents ed inner join employee_master em on em.emp_id=ed.employee_id union all select concat(first_name,' ',middle_name,' ',surname) as empName,emp_id as empId,dept as dept,branch_department_id as comp,'Visa' as docType,ed.visa_reference_number as docNum,to_char(visa_issued_date,'dd/mm/yyyy') as docIssuedDate,to_char(visa_expiration_date,'dd/mm/yyyy') as docExpiryDate,'' as docIssuedPlace from employee_documents ed inner join employee_master em on em.emp_id=ed.employee_id) select * from a";

	public static String BranchdonutList="select branch_name as id,concat(branch_name,'-',count(*)) as text ,branch_name as type ,count(*) as count from employee_master em inner join branch b on b.branch_code=em.branch_department_id group by branch_name order by branch_name asc";

	public static String DepartmentdonutList="select dept_name as id,concat(dept_name,'-',count(*)) as text ,dept_name as type ,count(*) as count from employee_master em inner join department_master d on d.dept_code=em.department_id group by dept_name order by dept_name asc";
	
	public static String PositiondonutList="select desgn_name as id,concat(desgn_name,'-',count(*)) as text ,desgn_name as type ,count(*) as count from employee_master em inner join designation_master dm on em.designation=dm.desgn_code group by desgn_name order by desgn_name asc";
	
	public static String GenderdonutList="select gender as id,concat(gender,'-',count(*)) as text ,gender as type ,count(*) as count from employee_master group by gender";
	
	public static String AgedonutList="";
	
	public static String EmploymentdonutList="select type as id,concat(type,'-',count(*)) as text ,type as type ,count(*) as count from employee_master em inner join employment_type et on et.employment_type_id=em.employee_type_id group by type order by type asc";

	public static String StatusdonutList="select case when status='Y' then 'Active' else 'In Active' end as id,concat(case when status='Y' then 'Active' else 'In Active' end,'-',count(*)) as text ,case when status='Y' then 'Active' else 'In Active' end as type ,count(*) as count from employee_master group by status";

	public static String regionList="select reg_code as id, concat(reg_code,'-',reg_name) as text from region where is_active='t' order by case when reg_code='FA' then 1 when reg_code='SEA' then 2 when reg_code='SA' then 3 when reg_code='ME' then 4 when reg_code='RS' then 5 end ";
	
	public static String get_sales_person_count = "with  a as (\r\n"
			+ "	select emp_id as id from employee_master  em\r\n"
			+ "			join user_master um on um.user_ref_id_emp = emp_id\r\n"
			+ "			where um.user_id in (select territory_person from territory where territory_code=?) )\r\n"
			+ "			select count(*)  from a";
	
	public static String get_sales_person = "with  a as (\r\n"
			+ "	select emp_id as id from employee_master  em\r\n"
			+ "			join user_master um on um.user_ref_id_emp = emp_id\r\n"
			+ "			where em.status = 'Y'  and um.user_id in (select territory_person from territory where territory_code=?) )\r\n"
			+ "			select *  from a";
	
   public static String get_emp_List="select * from get_sales_call_report_list(?,?,?,?,?,?,?)";
	
	public static String get_Sales_List_for_agent="select * from get_sales_call_report_list_agentlevel(?,?,?,?,?,?,?,?)";
	
	public static String get_Sales_List_for_Country="select * from get_sales_call_report_list_countrylevel(?,?,?,?,?,?,?,?)";
	
	public static String get_Sales_List_for_Region="select * from get_sales_call_report_list_regionlevel(?,?,?,?,?,?,?,?)";
}
