package com.feedertech.master.lead;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "LEAD_COMMUNICATION_DTL", formCode = "F0241")
public class LeadMasterCommDetail {

	private int leadCommId;
	private int leadId;
	private Integer leadCommunicate;
	private Integer leadBound;
	private String subject;
	private String message;
	private String meetCallDate;
	private String referral;
	private String nextFollowUpDate;
	private String assignedTo;
	private String assignedName;

	@AuditLoggable(fieldName = "lead_subject", displayName = "Subject")
	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	@AuditLoggable(fieldName = "lead_message", displayName = "Message")
	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public int getLeadCommId() {
		return leadCommId;
	}

	public void setLeadCommId(int leadCommId) {
		this.leadCommId = leadCommId;
	}

	public int getLeadId() {
		return leadId;
	}

	public void setLeadId(int leadId) {
		this.leadId = leadId;
	}

	

	@AuditLoggable(fieldName = "lead_comm_id", displayName = "Communication")
	public Integer getLeadCommunicate() {
		return leadCommunicate;
	}

	public void setLeadCommunicate(Integer leadCommunicate) {
		this.leadCommunicate = leadCommunicate;
	}

	@AuditLoggable(fieldName = "lead_inbound_outbound", displayName = "Direction")
	public Integer getLeadBound() {
		return leadBound;
	}

	public void setLeadBound(Integer leadBound) {
		this.leadBound = leadBound;
	}

	@AuditLoggable(fieldName = "lead_meet_call_date", displayName = "Meeting/Call Date")
	public String getMeetCallDate() {
		return meetCallDate;
	}

	public void setMeetCallDate(String meetCallDate) {
		this.meetCallDate = meetCallDate;
	}

	@AuditLoggable(fieldName = "lead_name", displayName = "Referral Source")
	public String getReferral() {
		return referral;
	}

	public void setReferral(String referral) {
		this.referral = referral;
	}

	@AuditLoggable(fieldName = "lead_referral", displayName = "Next FollowUp Date")
	public String getNextFollowUpDate() {
		return nextFollowUpDate;
	}

	public void setNextFollowUpDate(String nextFollowUpDate) {
		this.nextFollowUpDate = nextFollowUpDate;
	}

	@AuditLoggable(fieldName = "lead_assigned_to", displayName = "Assigned To")
	public String getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}

	public String getAssignedName() {
		return assignedName;
	}

	public void setAssignedName(String assignedName) {
		this.assignedName = assignedName;
	}

}
