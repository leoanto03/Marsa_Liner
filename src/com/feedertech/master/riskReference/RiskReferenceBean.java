package com.feedertech.master.riskReference;

public class RiskReferenceBean {

	private String riskReferenceCode;   // risk_ref_id (as text) e.g. 1
	private String riskReferenceName;   // risk_ref_name e.g. Cargo Damage
	private Boolean status;
	private String liststatus;
	private String createdby;
	private String createddate;
	private String modifiedby;
	private String modifieddate;

	private Boolean isSuccess;
	private String message;

	public String getRiskReferenceCode() {
		return riskReferenceCode;
	}
	public void setRiskReferenceCode(String riskReferenceCode) {
		this.riskReferenceCode = riskReferenceCode;
	}
	public String getRiskReferenceName() {
		return riskReferenceName;
	}
	public void setRiskReferenceName(String riskReferenceName) {
		this.riskReferenceName = riskReferenceName;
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
