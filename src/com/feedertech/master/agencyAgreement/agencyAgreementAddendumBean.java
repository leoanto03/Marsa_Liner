package com.feedertech.master.agencyAgreement;

/**
 * 2026-05-22 (UAT review): a single addendum attached to an agency agreement.
 * Multiple addendums per agreement.  The list-page action column lets the user
 * Upload Signed Copy / Add Addendum / Generate Full Agreement (the last merges
 * the agreement + signed copy + all addendums into one PDF).
 */
public class agencyAgreementAddendumBean {

	private String addendumId;
	private String agentAgreementId;
	private String fileName;
	private String filePath;
	private String uploadedBy;
	private String uploadedDate;
	private String notes;

	public String getAddendumId() { return addendumId; }
	public void setAddendumId(String addendumId) { this.addendumId = addendumId; }
	public String getAgentAgreementId() { return agentAgreementId; }
	public void setAgentAgreementId(String agentAgreementId) { this.agentAgreementId = agentAgreementId; }
	public String getFileName() { return fileName; }
	public void setFileName(String fileName) { this.fileName = fileName; }
	public String getFilePath() { return filePath; }
	public void setFilePath(String filePath) { this.filePath = filePath; }
	public String getUploadedBy() { return uploadedBy; }
	public void setUploadedBy(String uploadedBy) { this.uploadedBy = uploadedBy; }
	public String getUploadedDate() { return uploadedDate; }
	public void setUploadedDate(String uploadedDate) { this.uploadedDate = uploadedDate; }
	public String getNotes() { return notes; }
	public void setNotes(String notes) { this.notes = notes; }
}
