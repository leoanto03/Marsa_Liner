package com.feedertech.master.phc;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "PHC_CONTAINER_TYPE", formCode = "F0050")

public class ContainerBean {
	int containerTypeId;
	String containerType;
	int containerGroupId;
	String containerDescription;

	@AuditLoggable(fieldName = "group_id", displayName = "Container Group Id")

	public int getContainerGroupId() {
		return containerGroupId;
	}

	public void setContainerGroupId(int containerGroupId) {
		this.containerGroupId = containerGroupId;
	}
	
	public int getContainerTypeId() {
		return containerTypeId;
	}

	public void setContainerTypeId(int containerTypeId) {
		this.containerTypeId = containerTypeId;
	}

	@AuditLoggable(fieldName = "container_type", displayName = "Container Type")

	public String getContainerType() {
		return containerType;
	}

	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	@AuditLoggable(fieldName = "description", displayName = "Container Description")

	public String getContainerDescription() {
		return containerDescription;
	}

	public void setContainerDescription(String containerDescription) {
		this.containerDescription = containerDescription;
	}

}
