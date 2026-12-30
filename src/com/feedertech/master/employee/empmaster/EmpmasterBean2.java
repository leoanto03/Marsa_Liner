package com.feedertech.master.employee.empmaster;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "employee_master", formCode = "F0056")
public class EmpmasterBean2 {
	
	private String empId;
	private String pswd;
	
	@AuditLoggable(fieldName = "EMP_ID", displayName = "Employee")
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	
	@AuditLoggable(fieldName = "password", displayName = "password")
	public String getPswd() {
		return pswd;
	}
	public void setPswd(String pswd) {
		this.pswd = pswd;
	}
	

}
