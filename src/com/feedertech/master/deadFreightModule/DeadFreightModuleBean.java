package com.feedertech.master.deadFreightModule;

import java.util.List;

public class DeadFreightModuleBean {
	private String service;
	private String vessel;
	private String feederOperator;
	private String remarks;
	private String validFrom;
	private String validTill;
	private List<DeadFreightModuleBean> files;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;
	private String message;
	private String filePath;
	private String fileName;
	private String code;
	
	
	
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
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
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	
	public String getService() {
		return service;
	}
	public void setService(String service) {
		this.service = service;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public String getFeederOperator() {
		return feederOperator;
	}
	public void setFeederOperator(String feederOperator) {
		this.feederOperator = feederOperator;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getValidFrom() {
		return validFrom;
	}
	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}
	
	public List<DeadFreightModuleBean> getFiles() {
		return files;
	}
	public void setFiles(List<DeadFreightModuleBean> files) {
		this.files = files;
	}
	
	 private List<DeadFreightModuleBean> freightdtlList;
	 private List<String> deletedList;
	 private String id;
	 private String text;
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public List<String> getDeletedList() {
		return deletedList;
	}
	public void setDeletedList(List<String> deletedList) {
		this.deletedList = deletedList;
	}
 
	private Boolean success;
	public Boolean getSuccess() {
		return success;
	}
	public void setSuccess(Boolean success) {
		this.success = success;
	}
	private List<String> followIds;

	public List<String> getFollowIds() {
		return followIds;
	}
	public void setFollowIds(List<String> followIds) {
		this.followIds = followIds;
	}
	
	private String polterminal;
	public String getPolterminal() {
		return polterminal;
	}
	public void setPolterminal(String polterminal) {
		this.polterminal = polterminal;
	}
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}

	private String pol;
	private String freightDtlId;
	private Double amountUsd;
	private Boolean registered;
	private String signedDocPath;
	private String signedFileName;

	
	public List<DeadFreightModuleBean> getFreightdtlList() {
		return freightdtlList;
	}
	public void setFreightdtlList(List<DeadFreightModuleBean> freightdtlList) {
		this.freightdtlList = freightdtlList;
	}
	public String getFreightDtlId() {
		return freightDtlId;
	}
	public void setFreightDtlId(String freightDtlId) {
		this.freightDtlId = freightDtlId;
	}
	public String getValidTill() {
		return validTill;
	}
	public void setValidTill(String validTill) {
		this.validTill = validTill;
	}
	public Double getAmountUsd() {
		return amountUsd;
	}
	public void setAmountUsd(Double amountUsd) {
		this.amountUsd = amountUsd;
	}
	public Boolean getRegistered() {
		return registered;
	}
	public void setRegistered(Boolean registered) {
		this.registered = registered;
	}
	public String getSignedDocPath() {
		return signedDocPath;
	}
	public void setSignedDocPath(String signedDocPath) {
		this.signedDocPath = signedDocPath;
	}
	public String getSignedFileName() {
		return signedFileName;
	}
	public void setSignedFileName(String signedFileName) {
		this.signedFileName = signedFileName;
	}



}
