package com.feedertech.master.userwise;

public class UserwiseQueryUtil {

	public static String sSectorDropDown = "select sector_code as id,sector_name as text from sector_master where" + " upper(sector_active)='Y'";

	public static String sPortDropDown = "select port_code,port_Name from port_master";

	public static String sEmployeeDropDown = "select emp_id as id,emp_name as text from employee_master";

	public static String Add_Userwise_Detail = "INSERT INTO userwise_sector_port(EMP_ID, SECTOR_ID, PORT_ID, CREATED_BY, CREATED_DT) VALUES (?, ?, ?, ?, now())";

	public static String UPDATE_Userwise_Detail = "INSERT INTO userwise_sector_port(EMP_ID, SECTOR_ID, PORT_ID, MODIFIED_BY, MODIFIED_DT) VALUES (?, ?, ?, ?, now())";

	public static String sGetEmployeeViewDetail = "SELECT sector_id as sectorCode,port_id as portCode FROM userwise_sector_port where emp_id=?";

	public static String sGetListValues = "SELECT e.emp_name as empName,u.emp_id as empId,u.sector_id as sectorCode,u.port_id as portCode FROM userwise_sector_port u, employee_master e where u.emp_id= e.emp_id order by e.created_dt desc";

	public static String sGetEmployeeDeleteDetail = "SELECT emp_id as empId, sector_id as sectorCode,port_id as portCode FROM userwise_sector_port where emp_id=?";

	public static String Edit_Userwise_Detail = "Update userwise_sector_port set port_id=?, modified_by=?, modified_dt = now() where emp_id=? and sector_id=?";

	public final static String GET_Employee_Info = "SELECT sector_id, port_id from userwise_sector_port where emp_id=";

	public static String sGetEmployeeCheck = "SELECT count(*) FROM userwise_sector_port WHERE emp_id =?";

	public final static String DELETE_EMPLOYEE_INFO = "DELETE FROM userwise_sector_port WHERE emp_id=? and sector_id=?";

	public final static String DELETE_EMPLOYEE_INFO_UPDATE = "DELETE FROM userwise_sector_port WHERE emp_id=?";

	public static String sCheckCodeAndName = "SELECT count(*) FROM userwise_sector_port WHERE sector_id =? and emp_id=?";

	public static String sDeleteEmployee = "delete from userwise_sector_port where emp_id = ?";

}