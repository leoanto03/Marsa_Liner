package com.feedertech.master.employee.staffmaster;

public class StaffmasterQueryUtil {

	public static String GetList = "select acct_code as staffCode,code as employeeCode,name as staffName,department as dept,position as dsgn,to_char(hire_date,'dd/mm/yyyy') as doj,company_code as companyCode,status as isActive  from staff_master order by acct_code desc";
	
	public static String save = "insert into staff_master(company,code,name,department,unit,position,hire_date,acct_code,company_code,status)values (?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?)";

	public static String delete = " delete from staff_master where acct_code = ? ";

	public static String update = "update staff_master set company=?,code=?,name =?, department =?, unit =?,position=? ,hire_date=to_date(?,'dd/mm/yyyy'),company_code=?,status=? where acct_code = ?";
	
	public static String Edit = "select acct_code as staffCode,code as employeeCode,name as staffName,department as dept,position as dsgn,to_char(hire_date,'dd/mm/yyyy') as doj,company_code as companyCode,status as isActive  from staff_master where acct_code =?";

	public static String companyList ="select company_code as id,company_name as text,company_code as companyCode,company_name as companyName from company_master order by company_code asc";
	
	public static String companyName ="select company_name as companyName from company_master where company_code=?";
	
	public static String departmentName ="select dept_name as departmentName from department_master  where dept_code =?";
	
	public static String designationName ="select desgn_name as designationName from designation_master  where desgn_code =?";
	
	public static String staffCode ="SELECT CASE WHEN MAX(acct_code) IS NULL  THEN 'ST0001' ELSE rpad(MAX(acct_code),2,'ST')|| lpad(cast(cast((SUBSTRING(MAX(acct_code),4)) as int)+1  as text),4,'0') END as staffCode FROM staff_master";
	
	public static String sDesignationDropDown = "select desgn_name as id,desgn_name as text from designation_master";
	
	public static String sDepartmentDropDown = "select dept_name as id,dept_name as text from department_master";

}
