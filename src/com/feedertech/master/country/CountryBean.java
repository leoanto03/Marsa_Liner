package com.feedertech.master.country;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "COUNTRY_MASTER", formCode = "F0032")
public class CountryBean {

	private String conId;
	private String conName;
	private String conAbb;
	private String portAbb;
	private String clientType;
	private List<String> getTextList;
	private String createdBy;
	private String createdDate;
	private String querycheck;
	private String region;
	

	
	
	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getQuerycheck() {
		return querycheck;
	}

	public void setQuerycheck(String querycheck) {
		this.querycheck = querycheck;
	}

	public List<String> getGetTextList() {
		return getTextList;
	}

	public void setGetTextList(List<String> getTextList) {
		this.getTextList = getTextList;
	}

	private boolean isEdit;

	@AuditLoggable(fieldName = "con_id", displayName = "Country Id")

	public String getConId() {
		return conId;
	}

	public void setConId(String conId) {
		this.conId = conId;
	}

	@AuditLoggable(fieldName = "COUNTRY_NAME", displayName = "Country Name")
	public String getConName() {
		return conName;
	}

	public void setConName(String conName) {
		this.conName = conName;
	}
	@AuditLoggable(fieldName = "COUNTRY_DESC", displayName = "Country Abb")
	public String getConAbb() {
		return conAbb;
	}

	public void setConAbb(String conAbb) {
		this.conAbb = conAbb;
	}

	@AuditLoggable(fieldName = "PORT_ABBREVATION", displayName = "Port Abb")
	public String getPortAbb() {
		return portAbb;
	}

	public void setPortAbb(String portAbb) {
		this.portAbb = portAbb;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setIsEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getClientType() {
		return clientType;
	}

	public void setClientType(String clientType) {
		this.clientType = clientType;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

}
