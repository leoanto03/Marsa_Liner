package com.feedertech.commercial.insurance;

import org.apache.commons.lang3.math.NumberUtils;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "insurance_type_class_two", formCode = "F0137")
public class InsuranceTypeClassTWOBean {

	private Long insuranceTypeId = NumberUtils.LONG_ZERO;

	private Long insuranceMasterId;

	private Double dailyAmount;

	private Double premium;

	private Double rate;

	private String vesselName;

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
	public Double getDailyAmount() {
		return dailyAmount;
	}

	public void setDailyAmount(Double dailyAmount) {
		this.dailyAmount = dailyAmount;
	}

	@AuditLoggable(fieldName = "premium", displayName = "Premium")
	public Double getPremium() {
		return premium;
	}

	public void setPremium(Double premium) {
		this.premium = premium;
	}

	@AuditLoggable(fieldName = "rate", displayName = "Rate")
	public Double getRate() {
		return rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

}
