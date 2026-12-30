package com.feedertech.operations.vesselrequest;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "vessel_request", formCode = "F0235")
public class VesselRequestBean {

	private Long requestId;
	private Double nominalTues;
	private Double nominalTuesApproved;
	private Double effectiveTuesApproved;
	private Double effectiveTues;
	private String sectorCode;
	private String remarks;
	private String vesselName;
	private String status;
	private String portRotation;
	private String period;
	private String periodApproved;
	private String layCan;
	private String layCanApproved;
	private String hireRateExpectation;
	private String hireRateApproved;
	private String deliveryPort;
	private String deliveryPortApproved;
	private String reDeliveryPort;
	private String reDeliveryPortApproved;
	private String remarksApproved;

	public String getPeriodApproved() {
		return periodApproved;
	}

	public void setPeriodApproved(String periodApproved) {
		this.periodApproved = periodApproved;
	}

	public Double getNominalTuesApproved() {
		return nominalTuesApproved;
	}

	public void setNominalTuesApproved(Double nominalTuesApproved) {
		this.nominalTuesApproved = nominalTuesApproved;
	}

	public Double getEffectiveTuesApproved() {
		return effectiveTuesApproved;
	}

	public void setEffectiveTuesApproved(Double effectiveTuesApproved) {
		this.effectiveTuesApproved = effectiveTuesApproved;
	}

	public String getHireRateApproved() {
		return hireRateApproved;
	}

	public void setHireRateApproved(String hireRateApproved) {
		this.hireRateApproved = hireRateApproved;
	}

	public String getDeliveryPortApproved() {
		return deliveryPortApproved;
	}

	public void setDeliveryPortApproved(String deliveryPortApproved) {
		this.deliveryPortApproved = deliveryPortApproved;
	}

	public String getReDeliveryPortApproved() {
		return reDeliveryPortApproved;
	}

	public void setReDeliveryPortApproved(String reDeliveryPortApproved) {
		this.reDeliveryPortApproved = reDeliveryPortApproved;
	}

	public String getRemarksApproved() {
		return remarksApproved;
	}

	public void setRemarksApproved(String remarksApproved) {
		this.remarksApproved = remarksApproved;
	}

	@AuditLoggable(fieldName = "remarks", displayName = "Remarks")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@AuditLoggable(fieldName = "period", displayName = "Period")
	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	@AuditLoggable(fieldName = "nominal_tues", displayName = "Nominal Tues")
	public Double getNominalTues() {
		return nominalTues;
	}

	public void setNominalTues(Double nominalTues) {
		this.nominalTues = nominalTues;
	}

	@AuditLoggable(fieldName = "laycan", displayName = "LAYCAN")
	public String getLayCan() {
		return layCan;
	}

	public void setLayCan(String layCan) {
		this.layCan = layCan;
	}

	@AuditLoggable(fieldName = "hire_rate_expectation", displayName = "Hire Rate Expectation")
	public String getHireRateExpectation() {
		return hireRateExpectation;
	}

	public void setHireRateExpectation(String hireRateExpectation) {
		this.hireRateExpectation = hireRateExpectation;
	}

	@AuditLoggable(fieldName = "port_rotation", displayName = "Port Rotation")
	public String getPortRotation() {
		return portRotation;
	}

	public void setPortRotation(String portRotation) {
		this.portRotation = portRotation;
	}

	@AuditLoggable(fieldName = "delivery_port", displayName = "Delivery Port")
	public String getDeliveryPort() {
		return deliveryPort;
	}

	public void setDeliveryPort(String deliveryPort) {
		this.deliveryPort = deliveryPort;
	}

	@AuditLoggable(fieldName = "re_delivery_port", displayName = "Re Delivery Port")
	public String getReDeliveryPort() {
		return reDeliveryPort;
	}

	public void setReDeliveryPort(String reDeliveryPort) {
		this.reDeliveryPort = reDeliveryPort;
	}

	@AuditLoggable(fieldName = "effective_tues", displayName = "Effective Tues")
	public Double getEffectiveTues() {
		return effectiveTues;
	}

	public void setEffectiveTues(Double effectiveTues) {
		this.effectiveTues = effectiveTues;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public Long getRequestId() {
		return requestId;
	}

	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}

	public String getLayCanApproved() {
		return layCanApproved;
	}

	public void setLayCanApproved(String layCanApproved) {
		this.layCanApproved = layCanApproved;
	}

}
