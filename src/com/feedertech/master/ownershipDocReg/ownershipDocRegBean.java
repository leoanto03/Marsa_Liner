package com.feedertech.master.ownershipDocReg;

import java.util.List;

public class ownershipDocRegBean {
	
	private String documentId;         
    private String documentName;       
    private String documentNumber;
    private String issuingAuthority;
    private String issueDate;
    private String expiryDate;
    private String status;
    private String remarks;
    private String assetType;
    private boolean success;
    
    private List<ownershipDocRegBean> attachments;
    private String fileName;
    private String filePath;

    // signed-copy reupload + lock (added 2026-06-22)
    private Boolean registered;
    private String signedDocPath;
    private String signedFileName;

    //getter & setter
	public String getDocumentId() {
		return documentId;
	}
	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}
	public String getDocumentName() {
		return documentName;
	}
	public void setDocumentName(String documentName) {
		this.documentName = documentName;
	}
	public String getDocumentNumber() {
		return documentNumber;
	}
	public void setDocumentNumber(String documentNumber) {
		this.documentNumber = documentNumber;
	}
	public String getIssuingAuthority() {
		return issuingAuthority;
	}
	public void setIssuingAuthority(String issuingAuthority) {
		this.issuingAuthority = issuingAuthority;
	}
	public String getIssueDate() {
		return issueDate;
	}
	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}
	public String getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(String expiryDate) {
		this.expiryDate = expiryDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getAssetType() {
		return assetType;
	}
	public void setAssetType(String assetType) {
		this.assetType = assetType;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public List<ownershipDocRegBean> getAttachments() {
		return attachments;
	}
	public void setAttachments(List<ownershipDocRegBean> attachments) {
		this.attachments = attachments;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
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
