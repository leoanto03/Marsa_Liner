package com.feedertech.operations.vesselapproval;

import java.util.List;

public class VesselApprovalDTO {

	// List
	private String approvalId;
	private String status;
	private String requestId;
	private String vesselId;
	private String insuranceId;

	// Insurance Master
	private String type;
	private String validFrom;
	private String validTo;
	private String allocationType;

	public List<VesselMasterBean> linsurancemaster;

	public String getApprovalId() {
		return approvalId;
	}

	public void setApprovalId(String approvalId) {
		this.approvalId = approvalId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRequestId() {
		return requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getInsuranceId() {
		return insuranceId;
	}

	public void setInsuranceId(String insuranceId) {
		this.insuranceId = insuranceId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}

	public String getAllocationType() {
		return allocationType;
	}

	public void setAllocationType(String allocationType) {
		this.allocationType = allocationType;
	}

	public List<VesselMasterBean> getLinsurancemaster() {
		return linsurancemaster;
	}

	public void setLinsurancemaster(List<VesselMasterBean> linsurancemaster) {
		this.linsurancemaster = linsurancemaster;
	}

}
