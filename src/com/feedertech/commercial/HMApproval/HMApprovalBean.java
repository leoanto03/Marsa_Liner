package com.feedertech.commercial.HMApproval;

import org.apache.commons.lang3.math.NumberUtils;

public class HMApprovalBean {

	private Long insuranceTypeId = NumberUtils.LONG_ZERO;
	private Long insuranceMasterId;
	private String brokerCode;
	private String insurerCode;
	private String fromDate;
	private String toDate;
	private Double value;
	private Double increasedValue;
	private Double rateValue;
	private Double rateIncreasedValue;
	private Double rateWarRisk;
	private Double premiumValue;
	private Double premiumIncreasedValue;
	private Double premiumWarRisk;
	private Double deductibles;
	private Double MDAD;
	private Double total;
	private String vesselName;
	private String brokerName;
	private String insurerName;
	private String vesselSolddate;

	
	public String getVesselSolddate() {
		return vesselSolddate;
	}

	public void setVesselSolddate(String vesselSolddate) {
		this.vesselSolddate = vesselSolddate;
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

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public Double getValue() {
		return value;
	}

	public void setValue(Double value) {
		this.value = value;
	}

	public Double getIncreasedValue() {
		return increasedValue;
	}

	public void setIncreasedValue(Double increasedValue) {
		this.increasedValue = increasedValue;
	}

	public Double getRateValue() {
		return rateValue;
	}

	public void setRateValue(Double rateValue) {
		this.rateValue = rateValue;
	}

	public Double getRateIncreasedValue() {
		return rateIncreasedValue;
	}

	public void setRateIncreasedValue(Double rateIncreasedValue) {
		this.rateIncreasedValue = rateIncreasedValue;
	}

	public Double getRateWarRisk() {
		return rateWarRisk;
	}

	public void setRateWarRisk(Double rateWarRisk) {
		this.rateWarRisk = rateWarRisk;
	}

	public Double getPremiumValue() {
		return premiumValue;
	}

	public void setPremiumValue(Double premiumValue) {
		this.premiumValue = premiumValue;
	}

	public Double getPremiumIncreasedValue() {
		return premiumIncreasedValue;
	}

	public void setPremiumIncreasedValue(Double premiumIncreasedValue) {
		this.premiumIncreasedValue = premiumIncreasedValue;
	}

	public Double getPremiumWarRisk() {
		return premiumWarRisk;
	}

	public void setPremiumWarRisk(Double premiumWarRisk) {
		this.premiumWarRisk = premiumWarRisk;
	}

	public Double getDeductibles() {
		return deductibles;
	}

	public void setDeductibles(Double deductibles) {
		this.deductibles = deductibles;
	}

	public Double getMDAD() {
		return MDAD;
	}

	public void setMDAD(Double mDAD) {
		MDAD = mDAD;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
}
