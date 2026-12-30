package com.feedertech.master.prePlanCalen;

public class PrePlanDetailBean {

	private String meetDate;
	private String customer;
	private String customerName;
	private String customerType;
	private String activity;
	private String locationDtl;
	private String objective;
	private String mode;
	private String appointment;
	private String planTimeSlot;
	private String territoryCodeDtl;
	private String postPlanId;
	public String calCode;
	private Integer prePlanId;
	
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	private String week;
	private String createdDate;
	
	public String getWeek() {
		return week;
	}
	public void setWeek(String week) {
		this.week = week;
	}
	public Integer getPrePlanId() {
		return prePlanId;
	}
	public void setPrePlanId(Integer prePlanId) {
		this.prePlanId = prePlanId;
	}
	private Boolean postplanstatus;
	
	
	
	public Boolean getPostplanstatus() {
		return postplanstatus;
	}
	public void setPostplanstatus(Boolean postplanstatus) {
		this.postplanstatus = postplanstatus;
	}
	public String getCalCode() {
		return calCode;
	}
	public void setCalCode(String calCode) {
		this.calCode = calCode;
	}
	public String getPostPlanId() {
		return postPlanId;
	}
	public void setPostPlanId(String postPlanId) {
		this.postPlanId = postPlanId;
	}
	public String getTerritoryCodeDtl() {
		return territoryCodeDtl;
	}
	public void setTerritoryCodeDtl(String territoryCodeDtl) {
		this.territoryCodeDtl = territoryCodeDtl;
	}
	public String getCustomer() {
		return customer;
	}
	public String getCustomerName() {
		return customerName;
	}
	
	public String getCustomerType() {
		return customerType;
	}
	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}
	public String getActivity() {
		return activity;
	}
	public String getLocationDtl() {
		return locationDtl;
	}
	public String getObjective() {
		return objective;
	}
	public String getMode() {
		return mode;
	}
	public String getAppointment() {
		return appointment;
	}
	
	
	public String getMeetDate() {
		return meetDate;
	}
	public void setMeetDate(String meetDate) {
		this.meetDate = meetDate;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	
	public void setActivity(String activity) {
		this.activity = activity;
	}
	public void setLocationDtl(String locationDtl) {
		this.locationDtl = locationDtl;
	}
	public void setObjective(String objective) {
		this.objective = objective;
	}
	public void setMode(String mode) {
		this.mode = mode;
	}
	public void setAppointment(String appointment) {
		this.appointment = appointment;
	}
	public String getPlanTimeSlot() {
		return planTimeSlot;
	}
	public void setPlanTimeSlot(String planTimeSlot) {
		this.planTimeSlot = planTimeSlot;
	}
	
}
