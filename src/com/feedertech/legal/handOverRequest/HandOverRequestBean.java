package com.feedertech.legal.handOverRequest;

import java.util.List;

public class HandOverRequestBean {

	private Integer sno;
	private String preActiveAgent;
	private String preActivePort;
	private String preActiveCountry;
	private String activeAgent;
	private String activePort;
	private String activeCountry;
	private String remarks;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;
	private String status;
	private String approvedBy;
	private String approvedDate;
	private String approvalRemarks;
	private Boolean isSuccess;
	private String message;
	private String preActiveAgentId;
	private String activeAgentId;
	private List<HandOverRequestBean> preActiveAgentList;
	private List<HandOverRequestBean> activeAgentList;
	private String id;
	private String text;
	private String reasonChange;
	private List<HandOverRequestBean> reasonChangeList;
	private String horCode;
	private String filepath;
	private String filename;
	//private String files;	//private Boolean isDraft;
	
	private List<HandOverRequestBean> countryList; // 

	public List<HandOverRequestBean> getCountryList() { return countryList; }
	public void setCountryList(List<HandOverRequestBean> countryList) { this.countryList = countryList; }
	
	private List<HandOverRequestBean> files;

	public String getPreActivePort() {
		return preActivePort;
	}

	public void setPreActivePort(String preActivePort) {
		this.preActivePort = preActivePort;
	}

	public String getPreActiveCountry() {
		return preActiveCountry;
	}

	public void setPreActiveCountry(String preActiveCountry) {
		this.preActiveCountry = preActiveCountry;
	}

	public String getActivePort() {
		return activePort;
	}

	public void setActivePort(String activePort) {
		this.activePort = activePort;
	}

	public String getActiveCountry() {
		return activeCountry;
	}

	public void setActiveCountry(String activeCountry) {
		this.activeCountry = activeCountry;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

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

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getApprovedDate() {
		return approvedDate;
	}

	public void setApprovedDate(String approvedDate) {
		this.approvedDate = approvedDate;
	}

	public String getApprovalRemarks() {
		return approvalRemarks;
	}

	public void setApprovalRemarks(String approvalRemarks) {
		this.approvalRemarks = approvalRemarks;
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

	public Integer getSno() {
		return sno;
	}

	public void setSno(Integer sno) {
		this.sno = sno;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public List<HandOverRequestBean> getPreActiveAgentList() {
		return preActiveAgentList;
	}

	public void setPreActiveAgentList(List<HandOverRequestBean> preActiveAgentList) {
		this.preActiveAgentList = preActiveAgentList;
	}

	public List<HandOverRequestBean> getActiveAgentList() {
		return activeAgentList;
	}

	public void setActiveAgentList(List<HandOverRequestBean> activeAgentList) {
		this.activeAgentList = activeAgentList;
	}

	public String getPreActiveAgentId() {
		return preActiveAgentId;
	}

	public void setPreActiveAgentId(String preActiveAgentId) {
		this.preActiveAgentId = preActiveAgentId;
	}

	public String getActiveAgentId() {
		return activeAgentId;
	}

	public void setActiveAgentId(String activeAgentId) {
		this.activeAgentId = activeAgentId;
	}

	public String getPreActiveAgent() {
		return preActiveAgent;
	}

	public void setPreActiveAgent(String preActiveAgent) {
		this.preActiveAgent = preActiveAgent;
	}

	public String getActiveAgent() {
		return activeAgent;
	}

	public void setActiveAgent(String activeAgent) {
		this.activeAgent = activeAgent;
	}

	public String getReasonChange() {
		return reasonChange;
	}

	public void setReasonChange(String reasonChange) {
		this.reasonChange = reasonChange;
	}


	public List<HandOverRequestBean> getReasonChangeList() {
		return reasonChangeList;
	}

	public void setReasonChangeList(List<HandOverRequestBean> reasonChangeList) {
		this.reasonChangeList = reasonChangeList;
	}

	public String getHorCode() {
		return horCode;
	}

	public void setHorCode(String horCode) {
		this.horCode = horCode;
	}

	public String getFilepath() {
		return filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public List<HandOverRequestBean> getFiles() {
		return files;
	}

	public void setFiles(List<HandOverRequestBean> files) {
		this.files = files;
	}

	/*
	 * public String getFiles() { return files; }
	 * 
	 * public List<HandOverRequestBean> getFileList() { return fileList; }
	 */

	/*
	 * public void setFileList(List<HandOverRequestBean> fileList) { this.fileList =
	 * fileList; }
	 * 
	 * public void setFiles(String files) { this.files = files; }
	 */
	
	

	
	
	
	
	
	

	
	
	

	/*
	 * public Boolean getIsDraft() { return isDraft; }
	 * 
	 * public void setIsDraft(Boolean isDraft) { this.isDraft = isDraft; }
	 */
	
	
	
	
	



}
