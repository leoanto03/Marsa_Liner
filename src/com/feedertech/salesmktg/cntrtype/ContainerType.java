package com.feedertech.salesmktg.cntrtype;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
@AuditLoggableType(tableName = "CONTAINER_TYPE", formCode = "F0145")
@JsonIgnoreProperties
public class ContainerType {

	private int container_type_id;
	private String container_type;
	private int group_id;
	private String description;

	public int getContainer_type_id() {
		return container_type_id;
	}

	public void setContainer_type_id(int container_type_id) {
		this.container_type_id = container_type_id;
	}

	@AuditLoggable(fieldName = "CONTAINER_TYPE", displayName = "CONTAINER TYPE")
	public String getContainer_type() {
		return container_type;
	}

	public void setContainer_type(String container_type) {
		this.container_type = container_type;
	}

	@AuditLoggable(fieldName = "group_id", displayName = "GROUP ID")
	public int getGroup_id() {
		return group_id;
	}

	public void setGroup_id(int group_id) {
		this.group_id = group_id;
	}
	@AuditLoggable(fieldName = "DESCRIPTION", displayName = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}