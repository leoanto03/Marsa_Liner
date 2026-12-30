package com.feedertech.master.employee.designation;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "designation_master", formCode = "F0060")
public class DesignationBean {
	private String desgnCode;
	private String desgnName;
	private String desgnDesc;
	private String isActive;
	private boolean isEdit;
	
	@AuditLoggable(fieldName = "desgn_code", displayName = "desgnCode")

	public String getDesgnCode() {
		return desgnCode;
	}

	public void setDesgnCode(String desgnCode) {
		this.desgnCode = desgnCode;
	}
	
	@AuditLoggable(fieldName = "desgn_name", displayName = "Designation Name")

	public String getDesgnName() {
		return desgnName;
	}

	public void setDesgnName(String desgnName) {
		this.desgnName = desgnName;
	}

	@AuditLoggable(fieldName = "desgn_status", displayName = "Active")

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	@AuditLoggable(fieldName = "desgn_desc", displayName = "Remarks")

	public String getDesgnDesc() {
		return desgnDesc;
	}

	public void setDesgnDesc(String desgnDesc) {
		this.desgnDesc = desgnDesc;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setIsEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}
}