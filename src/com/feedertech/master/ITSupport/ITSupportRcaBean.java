package com.feedertech.master.ITSupport;

/**
 * RCA (Root Cause Analysis) form bean for the IT Support screen.
 *
 * Backed by the it_support_rca table (one row per support ticket, FK to
 * it_support.support_id). This is a separate, self-contained RCA used inside the
 * IT Support module for Technical Issue tickets in the
 * "Waiting for User Confirmation" status. It is unrelated to the standalone
 * RCASupport module (com.feedertech.master.rca).
 */
public class ITSupportRcaBean {

	private Integer rcaId;
	private Integer supportId;

	// Header
	private String ticketNumber;
	private String rcaDate;
	private String issueReportedDate;
	private String mode;
	private String issueDescription;

	// Root cause analysis
	private String lastCommittedDeveloper;
	private String lastCommittedDate;
	private String rootCause;
	private String issueFixedBy;
	private String issueFixedDate;
	private Double effortHours;
	private String repeatedIssue;

	// Impact
	private Integer recordsAffected;
	private Double financialImpactUsd;

	// Fix / CAPA
	private String fixApplied;
	private String capa;

	// Testing
	private Integer testCasesExecuted;
	private String testCasesAttached;
	private String testerName;

	// Release
	private String movedTo;
	private String reasonDirectProduction;

	// Attachments (comma separated stored file names)
	private String attachment;

	public Integer getRcaId() {
		return rcaId;
	}

	public void setRcaId(Integer rcaId) {
		this.rcaId = rcaId;
	}

	public Integer getSupportId() {
		return supportId;
	}

	public void setSupportId(Integer supportId) {
		this.supportId = supportId;
	}

	public String getTicketNumber() {
		return ticketNumber;
	}

	public void setTicketNumber(String ticketNumber) {
		this.ticketNumber = ticketNumber;
	}

	public String getRcaDate() {
		return rcaDate;
	}

	public void setRcaDate(String rcaDate) {
		this.rcaDate = rcaDate;
	}

	public String getIssueReportedDate() {
		return issueReportedDate;
	}

	public void setIssueReportedDate(String issueReportedDate) {
		this.issueReportedDate = issueReportedDate;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getIssueDescription() {
		return issueDescription;
	}

	public void setIssueDescription(String issueDescription) {
		this.issueDescription = issueDescription;
	}

	public String getLastCommittedDeveloper() {
		return lastCommittedDeveloper;
	}

	public void setLastCommittedDeveloper(String lastCommittedDeveloper) {
		this.lastCommittedDeveloper = lastCommittedDeveloper;
	}

	public String getLastCommittedDate() {
		return lastCommittedDate;
	}

	public void setLastCommittedDate(String lastCommittedDate) {
		this.lastCommittedDate = lastCommittedDate;
	}

	public String getRootCause() {
		return rootCause;
	}

	public void setRootCause(String rootCause) {
		this.rootCause = rootCause;
	}

	public String getIssueFixedBy() {
		return issueFixedBy;
	}

	public void setIssueFixedBy(String issueFixedBy) {
		this.issueFixedBy = issueFixedBy;
	}

	public String getIssueFixedDate() {
		return issueFixedDate;
	}

	public void setIssueFixedDate(String issueFixedDate) {
		this.issueFixedDate = issueFixedDate;
	}

	public Double getEffortHours() {
		return effortHours;
	}

	public void setEffortHours(Double effortHours) {
		this.effortHours = effortHours;
	}

	public String getRepeatedIssue() {
		return repeatedIssue;
	}

	public void setRepeatedIssue(String repeatedIssue) {
		this.repeatedIssue = repeatedIssue;
	}

	public Integer getRecordsAffected() {
		return recordsAffected;
	}

	public void setRecordsAffected(Integer recordsAffected) {
		this.recordsAffected = recordsAffected;
	}

	public Double getFinancialImpactUsd() {
		return financialImpactUsd;
	}

	public void setFinancialImpactUsd(Double financialImpactUsd) {
		this.financialImpactUsd = financialImpactUsd;
	}

	public String getFixApplied() {
		return fixApplied;
	}

	public void setFixApplied(String fixApplied) {
		this.fixApplied = fixApplied;
	}

	public String getCapa() {
		return capa;
	}

	public void setCapa(String capa) {
		this.capa = capa;
	}

	public Integer getTestCasesExecuted() {
		return testCasesExecuted;
	}

	public void setTestCasesExecuted(Integer testCasesExecuted) {
		this.testCasesExecuted = testCasesExecuted;
	}

	public String getTestCasesAttached() {
		return testCasesAttached;
	}

	public void setTestCasesAttached(String testCasesAttached) {
		this.testCasesAttached = testCasesAttached;
	}

	public String getTesterName() {
		return testerName;
	}

	public void setTesterName(String testerName) {
		this.testerName = testerName;
	}

	public String getMovedTo() {
		return movedTo;
	}

	public void setMovedTo(String movedTo) {
		this.movedTo = movedTo;
	}

	public String getReasonDirectProduction() {
		return reasonDirectProduction;
	}

	public void setReasonDirectProduction(String reasonDirectProduction) {
		this.reasonDirectProduction = reasonDirectProduction;
	}

	public String getAttachment() {
		return attachment;
	}

	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}
}
