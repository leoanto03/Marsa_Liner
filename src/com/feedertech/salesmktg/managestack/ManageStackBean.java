package com.feedertech.salesmktg.managestack;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "stack_tbl", formCode = "F3551")
public class ManageStackBean {

	private String rowid;
	private String stackName;
	private String stackDescription;
	private Integer managestackId;
	private String active;
	
	

	@AuditLoggable(fieldName = "stack_active", displayName = "ACTIVE")
	public String getActive() {
		return active;
	}
	public void setActive(String active) {
		this.active = active;
	}
	@AuditLoggable(fieldName = "code", displayName = "STACK ID")
	public String getRowid() {
		return rowid;
	}
	public void setRowid(String rowid) {
		this.rowid = rowid;
	}
	@AuditLoggable(fieldName = "description", displayName = "STACK DESCRIPTION")
	public String getStackDescription() {
		return stackDescription;
	}
	public void setStackDescription(String stackDescription) {
		this.stackDescription = stackDescription;
	}
	@AuditLoggable(fieldName = "stackName", displayName = "STACK NAME")
	public String getStackName() {
		return stackName;
	}
	public void setStackName(String stackName) {
		this.stackName = stackName;
	}
	@AuditLoggable(fieldName = "managestackId", displayName = "MANAGE STACK ID")
	public Integer getManagestackId() {
		return managestackId;
	}
	public void setManagestackId(Integer managestackId) {
		this.managestackId = managestackId;
	}
	
	
}
