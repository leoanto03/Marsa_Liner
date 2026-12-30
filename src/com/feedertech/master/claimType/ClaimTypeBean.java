package com.feedertech.master.claimType;

public class ClaimTypeBean {

	private String claimTypeCode;   // ct_id e.g. CT0005
	private String claimTypeName;   // ct_name e.g. Container Claim
	private Boolean status;
	private String liststatus;
	private String createdby;
	private String createddate;
	private String modifiedby;
	private String modifieddate;

	private Boolean isSuccess;
	private String message;

	public String getClaimTypeCode() {
		return claimTypeCode;
	}
	public void setClaimTypeCode(String claimTypeCode) {
		this.claimTypeCode = claimTypeCode;
	}
	public String getClaimTypeName() {
		return claimTypeName;
	}
	public void setClaimTypeName(String claimTypeName) {
		this.claimTypeName = claimTypeName;
	}
	public Boolean getStatus() {
		return status;
	}
	public void setStatus(Boolean status) {
		this.status = status;
	}
	public String getListstatus() {
		return liststatus;
	}
	public void setListstatus(String liststatus) {
		this.liststatus = liststatus;
	}
	public String getCreatedby() {
		return createdby;
	}
	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}
	public String getCreateddate() {
		return createddate;
	}
	public void setCreateddate(String createddate) {
		this.createddate = createddate;
	}
	public String getModifiedby() {
		return modifiedby;
	}
	public void setModifiedby(String modifiedby) {
		this.modifiedby = modifiedby;
	}
	public String getModifieddate() {
		return modifieddate;
	}
	public void setModifieddate(String modifieddate) {
		this.modifieddate = modifieddate;
	}
	public Boolean getIsSuccess() {
		return isSuccess;
	}
	public void setIsSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
}
