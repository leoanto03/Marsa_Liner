package com.feedertech.commercial.insurance;

import org.apache.commons.lang3.math.NumberUtils;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "insurance_type_knrloh", formCode = "F0137")

public class InsuranceTypeKNRLOHBean {

	private Long insuranceTypeId = NumberUtils.LONG_ZERO;
	private Long insuranceMasterId;
	private String brokerCode;
	private String insurerCode;
	private String fromDate;
	private String toDate;
	private String allocationTypeCode;
	private int count;
	private String portRotation;
	private String port;
	private Double knrPremium;
	private Double lohPremium;
	private Double totalPremium;
	private String remarksWithCalc;
	private String vesselName;
	private String brokerName;
	private String insurerName;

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

	@AuditLoggable(fieldName = "knr_premium", displayName = "K&R Premium")
	public Double getKnrPremium() {
		return knrPremium;
	}

	public void setKnrPremium(Double knrPremium) {
		this.knrPremium = knrPremium;
	}

	@AuditLoggable(fieldName = "loh_premium", displayName = "LOH Premium")
	public Double getLohPremium() {
		return lohPremium;
	}

	public void setLohPremium(Double lohPremium) {
		this.lohPremium = lohPremium;
	}

	@AuditLoggable(fieldName = "total_premium", displayName = "Total Premium")
	public Double getTotalPremium() {
		return totalPremium;
	}

	public void setTotalPremium(Double totalPremium) {
		this.totalPremium = totalPremium;
	}

	public Long getInsuranceMasterId() {
		return insuranceMasterId;
	}

	public void setInsuranceMasterId(Long insuranceMasterId) {
		this.insuranceMasterId = insuranceMasterId;
	}

	public Long getInsuranceTypeId() {
		return insuranceTypeId;
	}

	public void setInsuranceTypeId(Long insuranceTypeId) {
		this.insuranceTypeId = insuranceTypeId;
	}

	@AuditLoggable(fieldName = "broker_code", displayName = "Broker")
	public String getBrokerCode() {
		return brokerCode;
	}

	public void setBrokerCode(String brokerCode) {
		this.brokerCode = brokerCode;
	}

	@AuditLoggable(fieldName = "insurer_code", displayName = "Insurer")
	public String getInsurerCode() {
		return insurerCode;
	}

	public void setInsurerCode(String insurerCode) {
		this.insurerCode = insurerCode;
	}

	@AuditLoggable(fieldName = "from_date", displayName = "From Date")
	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	@AuditLoggable(fieldName = "allocation_type_code", displayName = "Allocation Type")
	public String getAllocationTypeCode() {
		return allocationTypeCode;
	}

	public void setAllocationTypeCode(String allocationTypeCode) {
		this.allocationTypeCode = allocationTypeCode;
	}

	@AuditLoggable(fieldName = "count", displayName = "Count")
	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	@AuditLoggable(fieldName = "port_rotation", displayName = "Port Rotation")
	public String getPortRotation() {
		return portRotation;
	}

	public void setPortRotation(String portRotation) {
		this.portRotation = portRotation;
	}

	@AuditLoggable(fieldName = "remarks_with_calc", displayName = "Remarks/Calculation")
	public String getRemarksWithCalc() {
		return remarksWithCalc;
	}

	public void setRemarksWithCalc(String remarksWithCalc) {
		this.remarksWithCalc = remarksWithCalc;
	}

	@AuditLoggable(fieldName = "to_date", displayName = "To Date")
	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}
	
}
