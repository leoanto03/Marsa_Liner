package com.feedertech.master.ITSupport;

/** One ticket in the header ticket button summary (only filled when the caller asks for items). */
public class ITSupportTicketItemBean {

	private Integer supportId;
	private String ticketNumber;
	private String subject;
	private String status;
	private String requestDate;
	private String raisedBy;
	private String assignedTo;
	private Double ageHours;
	private boolean needsAction;
	/** APPROVAL, ASSIGNED, RAISED, REGION, MODULE or ALL - how the ticket relates to the user. */
	private String role;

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

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}

	public String getRaisedBy() {
		return raisedBy;
	}

	public void setRaisedBy(String raisedBy) {
		this.raisedBy = raisedBy;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}

	public Double getAgeHours() {
		return ageHours;
	}

	public void setAgeHours(Double ageHours) {
		this.ageHours = ageHours;
	}

	public boolean isNeedsAction() {
		return needsAction;
	}

	public void setNeedsAction(boolean needsAction) {
		this.needsAction = needsAction;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
}
