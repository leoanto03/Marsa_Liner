package com.feedertech.master.salescall;

import java.sql.Timestamp;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;



@AuditLoggableType(tableName = "salescall_hdr", formCode = "F0113")
public class SalesCallBean {

	public String id;
	public String text;
	public int callNumber;
	public String customer;
	public String executive;
	public String personMet;
	public String typeOfCall;
	public String modeOfContact;
	public String designation;
	public String objective;
	public String salescallObjDate;
	public String nextCallDate;
	public String status;
	public String objRemarks;
	public String pol;
	public String pod;
	public String containerType;
	public String boxes;
	public String expectedOn;
	public Boolean isSuccess;
	public String message;
	public String salescallAutoId;
	public int salescallHdrId;
	public String commodity;
	public String conditions;
	public String support;
	public String notSupport;
	
	public String emailId;
	public String executiveName;
	public String commodityName;
	public String polName;
	public String podName;
	public String customerType;
	
	public String createdBy;
	public String createdOn;
	public String updatedBy;
	public String updatedOn;
	public String visitDate;
	
	public String phoneNo;
	public String objdiscussionUpd;
	public String cargoType;
	
	public String locationval;
	
	public String territoryCode;
	
	public String userId;
	public String properCode;
	

	public String getModifiedBy() {
		return modifiedBy;
	}
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	public String getCalCode() {
		return calCode;
	}
	public void setCalCode(String calCode) {
		this.calCode = calCode;
	}
	public String modifiedBy;
	public String calCode;
	
	
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getProperCode() {
		return properCode;
	}
	public void setProperCode(String properCode) {
		this.properCode = properCode;
	}
	public String getTerritoryCode() {
		return territoryCode;
	}
	public void setTerritoryCode(String territoryCode) {
		this.territoryCode = territoryCode;
	}
	public String getLocationval() {
		return locationval;
	}
	public void setLocationval(String locationval) {
		this.locationval = locationval;
	}
	public String getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}
	public String getObjdiscussionUpd() {
		return objdiscussionUpd;
	}
	public void setObjdiscussionUpd(String objdiscussionUpd) {
		this.objdiscussionUpd = objdiscussionUpd;
	}
	public String getCargoType() {
		return cargoType;
	}
	public void setCargoType(String cargoType) {
		this.cargoType = cargoType;
	}
	public Boolean prePlanUpdate;
	
	public Boolean getPrePlanUpdate() {
		return prePlanUpdate;
	}
	public void setPrePlanUpdate(Boolean prePlanUpdate) {
		this.prePlanUpdate = prePlanUpdate;
	}
	public String getVisitDate() {
		return visitDate;
	}
	public void setVisitDate(String visitDate) {
		this.visitDate = visitDate;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getCreatedOn() {
		return createdOn;
	}
	public void setCreatedOn(String createdOn) {
		this.createdOn = createdOn;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public String getUpdatedOn() {
		return updatedOn;
	}
	public void setUpdatedOn(String updatedOn) {
		this.updatedOn = updatedOn;
	}
	@AuditLoggable(fieldName = "customerType", displayName = "Customer Type")
	public String getCustomerType() {
		return customerType;
	}
	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}
	public String getCommodityName() {
		return commodityName;
	}
	public void setCommodityName(String commodityName) {
		this.commodityName = commodityName;
	}
	public String getPolName() {
		return polName;
	}
	public void setPolName(String polName) {
		this.polName = polName;
	}
	public String getPodName() {
		return podName;
	}
	public void setPodName(String podName) {
		this.podName = podName;
	}
	public String getExecutiveName() {
		return executiveName;
	}
	public void setExecutiveName(String executiveName) {
		this.executiveName = executiveName;
	}
	@AuditLoggable(fieldName = "emailId", displayName = "Email Id")
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getCommodity() {
		return commodity;
	}
	public void setCommodity(String commodity) {
		this.commodity = commodity;
	}
	public String getConditions() {
		return conditions;
	}
	public void setConditions(String conditions) {
		this.conditions = conditions;
	}
	public String getSupport() {
		return support;
	}
	public void setSupport(String support) {
		this.support = support;
	}
	public String getNotSupport() {
		return notSupport;
	}
	public void setNotSupport(String notSupport) {
		this.notSupport = notSupport;
	}
	private List<SalesCallBean> objdetailList;
	private List<SalesCallBean> expctddetailList;


	public int getSalescallHdrId() {
		return salescallHdrId;
	}
	public List<SalesCallBean> getObjdetailList() {
		return objdetailList;
	}
	public void setObjdetailList(List<SalesCallBean> objdetailList) {
		this.objdetailList = objdetailList;
	}
	public List<SalesCallBean> getExpctddetailList() {
		return expctddetailList;
	}
	public void setExpctddetailList(List<SalesCallBean> expctddetailList) {
		this.expctddetailList = expctddetailList;
	}
	public void setSalescallHdrId(int salescallHdrId) {
		this.salescallHdrId = salescallHdrId;
	}
	@AuditLoggable(fieldName = "typeOfCall", displayName = "Type Of Call")
	public String getTypeOfCall() {
		return typeOfCall;
	}
	public void setTypeOfCall(String typeOfCall) {
		this.typeOfCall = typeOfCall;
	}
	@AuditLoggable(fieldName = "modeOfContact", displayName = "Mode Of Contact")
	public String getModeOfContact() {
		return modeOfContact;
	}
	public void setModeOfContact(String modeOfContact) {
		this.modeOfContact = modeOfContact;
	}
	@AuditLoggable(fieldName = "designation", displayName = "Designation")
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public String getSalescallAutoId() {
		return salescallAutoId;
	}
	public void setSalescallAutoId(String salescallAutoId) {
		this.salescallAutoId = salescallAutoId;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	@AuditLoggable(fieldName = "callNumber", displayName = "Call Number")
	public int getCallNumber() {
		return callNumber;
	}
	public void setCallNumber(int callNumber) {
		this.callNumber = callNumber;
	}
	@AuditLoggable(fieldName = "customer", displayName = "Customer")
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	@AuditLoggable(fieldName = "executive", displayName = "Assign To")
	public String getExecutive() {
		return executive;
	}
	public void setExecutive(String executive) {
		this.executive = executive;
	}
	@AuditLoggable(fieldName = "personMet", displayName = "Person Met")
	public String getPersonMet() {
		return personMet;
	}
	public void setPersonMet(String personMet) {
		this.personMet = personMet;
	}
	public String getObjective() {
		return objective;
	}
	public void setObjective(String objective) {
		this.objective = objective;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getObjRemarks() {
		return objRemarks;
	}
	public void setObjRemarks(String objRemarks) {
		this.objRemarks = objRemarks;
	}
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	public String getContainerType() {
		return containerType;
	}
	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}
	public String getBoxes() {
		return boxes;
	}
	public void setBoxes(String boxes) {
		this.boxes = boxes;
	}
	public String getSalescallObjDate() {
		return salescallObjDate;
	}
	public void setSalescallObjDate(String salescallObjDate) {
		this.salescallObjDate = salescallObjDate;
	}
	public String getNextCallDate() {
		return nextCallDate;
	}
	public void setNextCallDate(String nextCallDate) {
		this.nextCallDate = nextCallDate;
	}
	public String getExpectedOn() {
		return expectedOn;
	}
	public void setExpectedOn(String expectedOn) {
		this.expectedOn = expectedOn;
	}
	public Boolean getIsSuccess() {
		return isSuccess;
	}
	public void setIsSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	////pre plan navigation
	private String region;
	private String country;
	private String week;
	private String year;
	private String month;
	private String location;
	private String type;
	private String locationDtl;
	private String appointment;
	private String planTimeSlot;
	private String customerType1;
	public String assignto;


	public String getAssignto() {
		return assignto;
	}
	public void setAssignto(String assignto) {
		this.assignto = assignto;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getWeek() {
		return week;
	}
	public void setWeek(String week) {
		this.week = week;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getLocationDtl() {
		return locationDtl;
	}
	public void setLocationDtl(String locationDtl) {
		this.locationDtl = locationDtl;
	}
	public String getAppointment() {
		return appointment;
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
	public String getCustomerType1() {
		return customerType1;
	}
	public void setCustomerType1(String customerType1) {
		this.customerType1 = customerType1;
	}

}
