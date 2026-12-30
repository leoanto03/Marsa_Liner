package com.feedertech.finance.invoice.expresssync;

/** One invoice or credit note on the Express Sync screen. */
public class ExpressSyncDocumentBean {

	private String docType; // INV or CN
	private String docNo;
	private String docDate;
	private String createdBy;
	private String createdByName;
	private boolean approved;
	private String approvalStatus;
	private String syncStatus; // Pending, Success, Failed, Not approved, Reversed in Express, Missing in Express
	private String expressNo;
	private String reason;
	private int attempts;
	private String lastAttemptAt;
	private String lastInitiatedBy;
	private String currency;
	private String totalBc;
	private String totalTc;

	public String getDocType() {
		return docType;
	}

	public void setDocType(String docType) {
		this.docType = docType;
	}

	public String getDocNo() {
		return docNo;
	}

	public void setDocNo(String docNo) {
		this.docNo = docNo;
	}

	public String getDocDate() {
		return docDate;
	}

	public void setDocDate(String docDate) {
		this.docDate = docDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedByName() {
		return createdByName;
	}

	public void setCreatedByName(String createdByName) {
		this.createdByName = createdByName;
	}

	public boolean isApproved() {
		return approved;
	}

	public void setApproved(boolean approved) {
		this.approved = approved;
	}

	public String getApprovalStatus() {
		return approvalStatus;
	}

	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}

	public String getSyncStatus() {
		return syncStatus;
	}

	public void setSyncStatus(String syncStatus) {
		this.syncStatus = syncStatus;
	}

	public String getExpressNo() {
		return expressNo;
	}

	public void setExpressNo(String expressNo) {
		this.expressNo = expressNo;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public int getAttempts() {
		return attempts;
	}

	public void setAttempts(int attempts) {
		this.attempts = attempts;
	}

	public String getLastAttemptAt() {
		return lastAttemptAt;
	}

	public void setLastAttemptAt(String lastAttemptAt) {
		this.lastAttemptAt = lastAttemptAt;
	}

	public String getLastInitiatedBy() {
		return lastInitiatedBy;
	}

	public void setLastInitiatedBy(String lastInitiatedBy) {
		this.lastInitiatedBy = lastInitiatedBy;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getTotalBc() {
		return totalBc;
	}

	public void setTotalBc(String totalBc) {
		this.totalBc = totalBc;
	}

	public String getTotalTc() {
		return totalTc;
	}

	public void setTotalTc(String totalTc) {
		this.totalTc = totalTc;
	}
}
