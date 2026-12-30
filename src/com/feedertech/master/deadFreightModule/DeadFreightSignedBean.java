package com.feedertech.master.deadFreightModule;

public class DeadFreightSignedBean {

	private String signedId;
	private String dfreightId;
	private String fileName;
	private String filePath;
	private String uploadedBy;
	private String uploadedDate;
	private String notes;

	public String getSignedId() { return signedId; }
	public void setSignedId(String signedId) { this.signedId = signedId; }
	public String getDfreightId() { return dfreightId; }
	public void setDfreightId(String dfreightId) { this.dfreightId = dfreightId; }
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
