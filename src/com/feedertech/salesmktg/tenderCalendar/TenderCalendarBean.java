package com.feedertech.salesmktg.tenderCalendar;

import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "tender_calendar", formCode = "F3545")
public class TenderCalendarBean {

	private Integer tenderCalendarId; 
	private String tenderContract;
	private String customer;
	private String startDate;
	private String endDate;
	private String startDate1;
	private String endDate1;
	private  String revalidDate;
	private  String revalidDate1;
	private String contactPerson;
	private String emailAddress;
	private String remarks;
	private boolean success;
	private String isExpire;
	private String status;
	public Integer getTenderCalendarId() {
		return tenderCalendarId;
	}
	public void setTenderCalendarId(Integer tenderCalendarId) {
		this.tenderCalendarId = tenderCalendarId;
	}
	public String getTenderContract() {
		return tenderContract;
	}
	public void setTenderContract(String tenderContract) {
		this.tenderContract = tenderContract;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	public String getRevalidDate() {
		return revalidDate;
	}
	public void setRevalidDate(String revalidDate) {
		this.revalidDate = revalidDate;
	}
	public String getContactPerson() {
		return contactPerson;
	}
	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}
	public String getEmailAddress() {
		return emailAddress;
	}
	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getIsExpire() {
		return isExpire;
	}
	public void setIsExpire(String isExpire) {
		this.isExpire = isExpire;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getStartDate1() {
		return startDate1;
	}
	public void setStartDate1(String startDate1) {
		this.startDate1 = startDate1;
	}
	public String getEndDate1() {
		return endDate1;
	}
	public void setEndDate1(String endDate1) {
		this.endDate1 = endDate1;
	}
	public String getRevalidDate1() {
		return revalidDate1;
	}
	public void setRevalidDate1(String revalidDate1) {
		this.revalidDate1 = revalidDate1;
	}
	
	
}
