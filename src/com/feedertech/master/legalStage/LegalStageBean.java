package com.feedertech.master.legalStage;

public class LegalStageBean {


	
	private String legalCode;
	private int flowOrderNo;
	private String createdby;
	private String createddate;
	private String modifiedby;
	private String modifieddate;
	private Boolean status;
	public String getLegalName() {
		return legalName;
	}
	public void setLegalName(String legalName) {
		this.legalName = legalName;
	}
	private String liststatus;
	private String legalName; 
	
	private Boolean isSuccess;
	private String message;	

	//getter setter Methods
	public String getLegalCode() {
		return legalCode;
	}
	public void setLegalCode(String legalCode) {
		this.legalCode = legalCode;
	}
	
	public int getFlowOrderNo() {
		return flowOrderNo;
	}
	public void setFlowOrderNo(int flowOrderNo) {
		this.flowOrderNo = flowOrderNo;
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
