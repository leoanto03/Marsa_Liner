package com.feedertech.master.resetPassword;

public class ResetPasswordQueryUtil {
	public static String sResetPassword = " update employee_master set password=?,ch_password_dt=now() where emp_id=? ";

	public static String sGetUserId = " select count(emp_id) from employee_master where emp_id=? ";

}
