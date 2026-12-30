package com.feedertech.commercial.insurance;

import java.math.BigDecimal;

import org.apache.commons.lang3.math.NumberUtils;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "insurance_type_class_ot", formCode = "F0137")
public class InsuranceTypeClassOTBean {

	private Long insuranceTypeId = NumberUtils.LONG_ZERO;

	private Long insuranceMasterId;

	private BigDecimal dailyAmount;

	private BigDecimal premium;

	private BigDecimal rate;

	private String vesselName;
	private String vesselCode;

	private String vesselType;
	private Double year;
	private String classType;

	public Long getInsuranceTypeId() {
		return insuranceTypeId;
	}

	public void setInsuranceTypeId(Long insuranceTypeId) {
		this.insuranceTypeId = insuranceTypeId;
	}

	public Long getInsuranceMasterId() {
		return insuranceMasterId;
	}

	public void setInsuranceMasterId(Long insuranceMasterId) {
		this.insuranceMasterId = insuranceMasterId;
	}

	@AuditLoggable(fieldName = "amount", displayName = "Daily Running Cost")
	public BigDecimal getDailyAmount() {
		return dailyAmount;
	}

	public void setDailyAmount(BigDecimal dailyAmount) {
		this.dailyAmount = dailyAmount;
	}

	@AuditLoggable(fieldName = "premium", displayName = "Premium")
	public BigDecimal getPremium() {
		return premium;
	}

	public void setPremium(BigDecimal premium) {
		this.premium = premium;
	}

	@AuditLoggable(fieldName = "rate", displayName = "Rate")
	public BigDecimal getRate() {
		return rate;
	}

	public void setRate(BigDecimal rate) {
		this.rate = rate;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVesselType() {
		return vesselType;
	}

	public void setVesselType(String vesselType) {
		this.vesselType = vesselType;
	}

	public Double getYear() {
		return year;
	}

	public void setYear(Double year) {
		this.year = year;
	}

	public String getClassType() {
		return classType;
	}

	public void setClassType(String classType) {
		this.classType = classType;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	
	

}
