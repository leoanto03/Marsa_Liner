package com.feedertech.common.VoyageSyncLog;

import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "master_details_sync_log_detail", formCode = "")

public class MasterSyncLogBean {

	public String getVoyage_id() {
		return voyage_id;
	}
	public void setVoyage_id(String voyage_id) {
		this.voyage_id = voyage_id;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getResponse_discription() {
		return response_discription;
	}
	public void setResponse_discription(String response_discription) {
		this.response_discription = response_discription;
	}
	public String getCreated_date() {
		return created_date;
	}
	public void setCreated_date(String created_date) {
		this.created_date = created_date;
	}
	public String getLogid() {
		return logid;
	}
	public void setLogid(String logid) {
		this.logid = logid;
	}
	public String getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}
	public String getMaster_id() {
		return master_id;
	}
	public void setMaster_id(String master_id) {
		this.master_id = master_id;
	}
	public String getService() {
		return service;
	}
	public void setService(String service) {
		this.service = service;
	}
	private String voyage_id;
	private String status;
	private String description;
	private String response_discription;
	private String created_date;
	private String logid;
	private String statusCode;
	private String master_id;
	private String service;
}