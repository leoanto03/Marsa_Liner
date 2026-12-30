package com.feedertech.master.projectdeclaration;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "project_master", formCode = "F0220")

public class ProjectDeclarationBean {

	private String projectcode;
	private String projectname;
	private String acctheadcode;
	private String acctheadname;
	private String objective;
	private String projectcoordination;
	private boolean isEdit;

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	@AuditLoggable(fieldName = "trans_allocation", displayName = "Transaction Allocation")
	public String getAcctheadcode() {
		return acctheadcode;
	}

	@AuditLoggable(fieldName = "project_coordination", displayName = "Project Co_ordination")
	public String getProjectcoordination() {
		return projectcoordination;
	}

	public void setProjectcoordination(String projectcoordination) {
		this.projectcoordination = projectcoordination;
	}

	@AuditLoggable(fieldName = "objective", displayName = "Objective/Target")
	public String getObjective() {
		return objective;
	}

	public void setObjective(String objective) {
		this.objective = objective;
	}

	public void setAcctheadcode(String acctheadcode) {
		this.acctheadcode = acctheadcode;
	}

	public String getAcctheadname() {
		return acctheadname;
	}

	public void setAcctheadname(String acctheadname) {
		this.acctheadname = acctheadname;
	}

	@AuditLoggable(fieldName = "project_name", displayName = "Project Name")
	public String getProjectname() {
		return projectname;
	}

	public void setProjectname(String projectname) {
		this.projectname = projectname;
	}

	public String getProjectcode() {
		return projectcode;
	}

	public void setProjectcode(String projectcode) {
		this.projectcode = projectcode;
	}

}
