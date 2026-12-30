package com.feedertech.commercial.insurance;

import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "insurance_master_others", formCode = "F0137")
public class InsuranceMasterOtBean {

	private Long insuranceMasterId;
	private String name;
	private String brokerCode;
	private String insurerCode;
	private String fromDate;
	private String toDate;
	private Double premium;
	private String remarksWithCalc;
	private String allocationTypeCode;
	private String allocationTypeName;
	private Double noOfAllocation;
	private String brokerName;
	private String insurerName;

	public Long getInsuranceMasterId() {
		return insuranceMasterId;
	}

	public void setInsuranceMasterId(Long insuranceMasterId) {
		this.insuranceMasterId = insuranceMasterId;
	}

	public String getBrokerCode() {
		return brokerCode;
	}

	public void setBrokerCode(String brokerCode) {
		this.brokerCode = brokerCode;
	}

	public String getInsurerCode() {
		return insurerCode;
	}

	public void setInsurerCode(String insurerCode) {
		this.insurerCode = insurerCode;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public Double getPremium() {
		return premium;
	}

	public void setPremium(Double premium) {
		this.premium = premium;
	}

	public String getRemarksWithCalc() {
		return remarksWithCalc;
	}

	public void setRemarksWithCalc(String remarksWithCalc) {
		this.remarksWithCalc = remarksWithCalc;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAllocationTypeCode() {
		return allocationTypeCode;
	}

	public void setAllocationTypeCode(String allocationTypeCode) {
		this.allocationTypeCode = allocationTypeCode;
	}

	

	public Double getNoOfAllocation() {
		return noOfAllocation;
	}

	public void setNoOfAllocation(Double noOfAllocation) {
		this.noOfAllocation = noOfAllocation;
	}

	public String getAllocationTypeName() {
		return allocationTypeName;
	}

	public void setAllocationTypeName(String allocationTypeName) {
		this.allocationTypeName = allocationTypeName;
	}

	public String getBrokerName() {
		return brokerName;
	}

	public void setBrokerName(String brokerName) {
		this.brokerName = brokerName;
	}

	public String getInsurerName() {
		return insurerName;
	}

	public void setInsurerName(String insurerName) {
		this.insurerName = insurerName;
	}

}
