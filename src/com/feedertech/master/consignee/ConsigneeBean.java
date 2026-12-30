package com.feedertech.master.consignee;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Consignee", formCode = "F0031")
public class ConsigneeBean {
	private String consigneeId;
	private String consigneeName;
	private String consigneeDetail;

	public String getConsigneeId() {
		return consigneeId;
	}

	public void setConsigneeId(String consigneeId) {
		this.consigneeId = consigneeId;
	}

	public String getConsigneeName() {
		return consigneeName;
	}

	public void setConsigneeName(String consigneeName) {
		this.consigneeName = consigneeName;
	}


	public String getConsigneeDetail() {
		return consigneeDetail;
	}

	public void setConsigneeDetail(String consigneeDetail) {
		this.consigneeDetail = consigneeDetail;
	}

	// For ADD

	private String conId;
	private String conName;
	private String consigneedetail;
	private String isActive;

	public String getConId() {
		return conId;
	}

	public void setConId(String conId) {
		this.conId = conId;
	}

	@AuditLoggable(fieldName = "consignee_name", displayName = "Consignee Name")
	public String getConName() {
		return conName;
	}

	public void setConName(String conName) {
		this.conName = conName;
	}
	@AuditLoggable(fieldName = "consignee_detail", displayName = "Consignee Detail")
	public String getConsigneedetail() {
		return consigneedetail;
	}

	public void setConsigneedetail(String consigneedetail) {
		this.consigneedetail = consigneedetail;
	}

	@AuditLoggable(fieldName = "ACTIVE_FLAG", displayName = "Active")
	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

}
