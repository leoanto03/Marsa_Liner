package com.feedertech.commercial.insurance;

import java.math.BigDecimal;

import org.apache.commons.lang3.math.NumberUtils;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "INSURANCE_TYPE_HM", formCode = "F0137")

public class InsuranceTypeHMBean {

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
	private String vesselCode;
	private String vesselType;
	private String brokerName;
	private String insurerName;
	private String vesselSolddate;
	private Double year;
	private String ewVoyage;
	private Double ncb;
	private Double lohValue;
	private String calcType;
	
	private BigDecimal rateIncreasedValue1;
	private BigDecimal rateValue1;
	private BigDecimal rateWarRisk1;
	private BigDecimal premiumValue1;
	private BigDecimal premiumIncreasedValue1;
	private BigDecimal premiumWarRisk1;
	private BigDecimal total1;
	
	@AuditLoggable(fieldName = "vessel_sold_date", displayName = "Vessel Sold Date")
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

	@AuditLoggable(fieldName = "to_date", displayName = "To Date")
	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	@AuditLoggable(fieldName = "value", displayName = "Value")
	public Double getValue() {
		return value;
	}

	public void setValue(Double value) {
		this.value = value;
	}

	@AuditLoggable(fieldName = "increased_value", displayName = "Increased Value")
	public Double getIncreasedValue() {
		return increasedValue;
	}

	public void setIncreasedValue(Double increasedValue) {
		this.increasedValue = increasedValue;
	}

	@AuditLoggable(fieldName = "rate_value", displayName = "Rate for Value")
	public Double getRateValue() {
		return rateValue;
	}

	public void setRateValue(Double rateValue) {
		this.rateValue = rateValue;
	}

	@AuditLoggable(fieldName = "rate_increased_value", displayName = "Rate for IV")
	public Double getRateIncreasedValue() {
		return rateIncreasedValue;
	}

	public void setRateIncreasedValue(Double rateIncreasedValue) {
		this.rateIncreasedValue = rateIncreasedValue;
	}

	@AuditLoggable(fieldName = "to_date", displayName = "Rate for WAR Risk")
	public Double getRateWarRisk() {
		return rateWarRisk;
	}

	public void setRateWarRisk(Double rateWarRisk) {
		this.rateWarRisk = rateWarRisk;
	}

	@AuditLoggable(fieldName = "premium_value", displayName = "Premium for Value")
	public Double getPremiumValue() {
		return premiumValue;
	}

	public void setPremiumValue(Double premiumValue) {
		this.premiumValue = premiumValue;
	}

	@AuditLoggable(fieldName = "premium_increased_value", displayName = "Premium for IV")
	public Double getPremiumIncreasedValue() {
		return premiumIncreasedValue;
	}

	public void setPremiumIncreasedValue(Double premiumIncreasedValue) {
		this.premiumIncreasedValue = premiumIncreasedValue;
	}

	@AuditLoggable(fieldName = "premium_war_risk", displayName = "Premium for WAR Risk")
	public Double getPremiumWarRisk() {
		return premiumWarRisk;
	}

	public void setPremiumWarRisk(Double premiumWarRisk) {
		this.premiumWarRisk = premiumWarRisk;
	}

	@AuditLoggable(fieldName = "deductibles", displayName = "Deductibles")
	public Double getDeductibles() {
		return deductibles;
	}

	public void setDeductibles(Double deductibles) {
		this.deductibles = deductibles;
	}

	@AuditLoggable(fieldName = "mdad", displayName = "MDAD")
	public Double getMDAD() {
		return MDAD;
	}

	public void setMDAD(Double mDAD) {
		MDAD = mDAD;
	}

	@AuditLoggable(fieldName = "total", displayName = "Total")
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

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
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

	public BigDecimal getRateIncreasedValue1() {
		return rateIncreasedValue1;
	}

	public void setRateIncreasedValue1(BigDecimal rateIncreasedValue1) {
		this.rateIncreasedValue1 = rateIncreasedValue1;
	}

	public BigDecimal getRateValue1() {
		return rateValue1;
	}

	public void setRateValue1(BigDecimal rateValue1) {
		this.rateValue1 = rateValue1;
	}

	public BigDecimal getRateWarRisk1() {
		return rateWarRisk1;
	}

	public void setRateWarRisk1(BigDecimal rateWarRisk1) {
		this.rateWarRisk1 = rateWarRisk1;
	}

	public BigDecimal getPremiumValue1() {
		return premiumValue1;
	}

	public void setPremiumValue1(BigDecimal premiumValue1) {
		this.premiumValue1 = premiumValue1;
	}

	public BigDecimal getPremiumIncreasedValue1() {
		return premiumIncreasedValue1;
	}

	public void setPremiumIncreasedValue1(BigDecimal premiumIncreasedValue1) {
		this.premiumIncreasedValue1 = premiumIncreasedValue1;
	}

	public BigDecimal getPremiumWarRisk1() {
		return premiumWarRisk1;
	}

	public void setPremiumWarRisk1(BigDecimal premiumWarRisk1) {
		this.premiumWarRisk1 = premiumWarRisk1;
	}

	public BigDecimal getTotal1() {
		return total1;
	}

	public void setTotal1(BigDecimal total1) {
		this.total1 = total1;
	}

	public String getEwVoyage() {
		return ewVoyage;
	}

	public void setEwVoyage(String ewVoyage) {
		this.ewVoyage = ewVoyage;
	}

	public Double getNcb() {
		return ncb;
	}

	public void setNcb(Double ncb) {
		this.ncb = ncb;
	}

	public Double getLohValue() {
		return lohValue;
	}

	public void setLohValue(Double lohValue) {
		this.lohValue = lohValue;
	}

	public String getCalcType() {
		return calcType;
	}

	public void setCalcType(String calcType) {
		this.calcType = calcType;
	}

 

 
	
	
}
