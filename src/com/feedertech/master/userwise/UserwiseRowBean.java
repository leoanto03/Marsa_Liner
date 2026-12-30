package com.feedertech.master.userwise;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "userwise_sector_port", formCode = "F0042")

public class UserwiseRowBean {
	private String employee;
	private boolean success;
	private String empId;
	private String sectorId;
	private String portId;

	private List<UserwiseBean> userwisesector;

	public String getEmployee() {
		return employee;
	}

	public void setEmployee(String employee) {
		this.employee = employee;
	}

	public List<UserwiseBean> getUserwisesector() {
		return userwisesector;
	}

	public void setUserwisesector(List<UserwiseBean> userwisesector) {
		this.userwisesector = userwisesector;
	}

	public boolean getSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	@AuditLoggable(fieldName = "emp_id", displayName = "Employee")
	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	@AuditLoggable(fieldName = "sector_id", displayName = "Sector")
	public String getSectorId() {
		return sectorId;
	}

	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}

	@AuditLoggable(fieldName = "port_id", displayName = "Port")
	public String getPortId() {
		return portId;
	}

	public void setPortId(String portId) {
		this.portId = portId;
	}

	
	
}