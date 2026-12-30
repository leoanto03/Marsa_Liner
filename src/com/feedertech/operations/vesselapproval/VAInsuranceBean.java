package com.feedertech.operations.vesselapproval;

public class VAInsuranceBean {
	private Long insuranceId;
	private String status;
	private Long vesselApprovalId;
	private String insuranceType;
	private String periodFrom;
	private String periodTo;
	private Double amount;
	private String invoiceNo;
	private String allocationTypeCode;
	private String Remarks;
	private String tabNo;
	private String charterHireCode ;
	private String vesselCode ;
	private String vesselName ;
	
	
	
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public Long getInsuranceId() {
		return insuranceId;
	}

	public void setInsuranceId(Long insuranceId) {
		this.insuranceId = insuranceId;
	}

	public Long getVesselApprovalId() {
		return vesselApprovalId;
	}

	public void setVesselApprovalId(Long vesselApprovalId) {
		this.vesselApprovalId = vesselApprovalId;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getAllocationTypeCode() {
		return allocationTypeCode;
	}

	public void setAllocationTypeCode(String allocationTypeCode) {
		this.allocationTypeCode = allocationTypeCode;
	}

	public String getRemarks() {
		return Remarks;
	}

	public void setRemarks(String remarks) {
		Remarks = remarks;
	}

	public String getInsuranceType() {
		return insuranceType;
	}

	public void setInsuranceType(String insuranceType) {
		this.insuranceType = insuranceType;
	}

	public String getPeriodFrom() {
		return periodFrom;
	}

	public void setPeriodFrom(String periodFrom) {
		this.periodFrom = periodFrom;
	}

	public String getPeriodTo() {
		return periodTo;
	}

	public void setPeriodTo(String periodTo) {
		this.periodTo = periodTo;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getTabNo() {
		return tabNo;
	}

	public void setTabNo(String tabNo) {
		this.tabNo = tabNo;
	}

	public String getCharterHireCode() {
		return charterHireCode;
	}

	public void setCharterHireCode(String charterHireCode) {
		this.charterHireCode = charterHireCode;
	}

	
}
