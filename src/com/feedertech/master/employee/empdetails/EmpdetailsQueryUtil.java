package com.feedertech.master.employee.empdetails;

public class EmpdetailsQueryUtil {

	public static String sGetEmpdetailsValues = "select emp.emp_id as empId, emp.emp_name as empName, ds.desgn_name as desgn, dp.dept_name as dept from EMPLOYEE_MASTER emp," + " DESIGNATION_MASTER ds, DEPARTMENT_MASTER dp where ds.desgn_code = emp.DESIGNATION and dp.DEPT_CODE = emp.DEPT order by empId";
}