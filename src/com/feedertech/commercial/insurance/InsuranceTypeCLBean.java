package com.feedertech.commercial.insurance;

import org.apache.commons.lang3.math.NumberUtils;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "insurance_type_cl", formCode = "F0137")
public class InsuranceTypeCLBean {

	private Long insuranceTypeId = NumberUtils.LONG_ZERO;
	private Long insuranceMasterId;
	private Double grt;
	private String brokerCode;
	private String clubCode;
	private String fromDate;
	private String toDate;
	private String returnDate;
	private int noOfDays;
	private int minNoOfDays;
	private Double ratePNI;
	private Double premiumPNI;
	private Double rateDTHHNM;
	private Double premiumDTHHNM;
	private Double valueFDND;
	private Double premiumFDND;
	private Double valueBunker;
	private Double rateBunker;
	private Double premiumBunker;
	private Double totalPremium;
	private Double perDayPremium;
	private String vesselName;
	private String brokerName;
	private String clubName;

	private Double premiumCreditPNI;
	private Double premiumCreditDTHHNM;
	private Double premiumCreditFDND;
	private Double premiumCreditBunker;
	
	private String vesselCode;
	private String vesselType;
	private Double year;
	

	private int noOfCreditDays;
	private Double totalCreditPremium;
	private Double perDayCreditPremium;
	
	

	@AuditLoggable(fieldName = "premium_credit_pni", displayName = "Premium PNI Credit")
	public Double getPremiumCreditPNI() {
		return premiumCreditPNI;
	}

	public void setPremiumCreditPNI(Double premiumCreditPNI) {
		this.premiumCreditPNI = premiumCreditPNI;
	}

	@AuditLoggable(fieldName = "premium_credit_dthhnm", displayName = "Premium DTHHNM Credit")
	public Double getPremiumCreditDTHHNM() {
		return premiumCreditDTHHNM;
	}

	public void setPremiumCreditDTHHNM(Double premiumCreditDTHHNM) {
		this.premiumCreditDTHHNM = premiumCreditDTHHNM;
	}

	@AuditLoggable(fieldName = "premium_credit_fdnd", displayName = "Premium FDND Credit")
	public Double getPremiumCreditFDND() {
		return premiumCreditFDND;
	}

	public void setPremiumCreditFDND(Double premiumCreditFDND) {
		this.premiumCreditFDND = premiumCreditFDND;
	}

	@AuditLoggable(fieldName = "premium_credit_bunker", displayName = "Premium Bunker Credit")
	public Double getPremiumCreditBunker() {
		return premiumCreditBunker;
	}

	public void setPremiumCreditBunker(Double premiumCreditBunker) {
		this.premiumCreditBunker = premiumCreditBunker;
	}

	@AuditLoggable(fieldName = "no_of_credit_days", displayName = "No Of Credit Days")
	public int getNoOfCreditDays() {
		return noOfCreditDays;
	}

	public void setNoOfCreditDays(int noOfCreditDays) {
		this.noOfCreditDays = noOfCreditDays;
	}

	@AuditLoggable(fieldName = "total_credit_premium", displayName = "Total Credit Premium")
	public Double getTotalCreditPremium() {
		return totalCreditPremium;
	}

	public void setTotalCreditPremium(Double totalCreditPremium) {
		this.totalCreditPremium = totalCreditPremium;
	}

	@AuditLoggable(fieldName = "per_day_credit_premium", displayName = "Per Day credit premium")
	public Double getPerDayCreditPremium() {
		return perDayCreditPremium;
	}

	public void setPerDayCreditPremium(Double perDayCreditPremium) {
		this.perDayCreditPremium = perDayCreditPremium;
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

	public String getBrokerName() {
		return brokerName;
	}

	public void setBrokerName(String brokerName) {
		this.brokerName = brokerName;
	}

	public String getClubName() {
		return clubName;
	}

	public void setClubName(String clubName) {
		this.clubName = clubName;
	}

	@AuditLoggable(fieldName = "no_of_days", displayName = "No Of Days")
	public int getNoOfDays() {
		return noOfDays;
	}

	public void setNoOfDays(int noOfDays) {
		this.noOfDays = noOfDays;
	}

	@AuditLoggable(fieldName = "min_no_of_days", displayName = "Min No Of Days")
	public int getMinNoOfDays() {
		return minNoOfDays;
	}

	public void setMinNoOfDays(int minNoOfDays) {
		this.minNoOfDays = minNoOfDays;
	}

	@AuditLoggable(fieldName = "rate_pni", displayName = "Rate for P&I")
	public Double getRatePNI() {
		return ratePNI;
	}

	public void setRatePNI(Double ratePNI) {
		this.ratePNI = ratePNI;
	}

	@AuditLoggable(fieldName = "premium_pni", displayName = "Premium for P&I")
	public Double getPremiumPNI() {
		return premiumPNI;
	}

	public void setPremiumPNI(Double premiumPNI) {
		this.premiumPNI = premiumPNI;
	}

	public Double getRateDTHHNM() {
		return rateDTHHNM;
	}

	public void setRateDTHHNM(Double rateDTHHNM) {
		this.rateDTHHNM = rateDTHHNM;
	}

	@AuditLoggable(fieldName = "premium_dthhnm", displayName = "Premium for DTH/H&M")
	public Double getPremiumDTHHNM() {
		return premiumDTHHNM;
	}

	public void setPremiumDTHHNM(Double premiumDTHHNM) {
		this.premiumDTHHNM = premiumDTHHNM;
	}

	@AuditLoggable(fieldName = "value_fdnd", displayName = "Value for FD&D")
	public Double getValueFDND() {
		return valueFDND;
	}

	public void setValueFDND(Double valueFDND) {
		this.valueFDND = valueFDND;
	}

	@AuditLoggable(fieldName = "premium_fdnd", displayName = "Premium for FD&D")
	public Double getPremiumFDND() {
		return premiumFDND;
	}

	public void setPremiumFDND(Double premiumFDND) {
		this.premiumFDND = premiumFDND;
	}

	@AuditLoggable(fieldName = "value_bunker", displayName = "Value for Bunker")
	public Double getValueBunker() {
		return valueBunker;
	}

	public void setValueBunker(Double valueBunker) {
		this.valueBunker = valueBunker;
	}

	@AuditLoggable(fieldName = "rate_bunker", displayName = "Rate for Bunker")
	public Double getRateBunker() {
		return rateBunker;
	}

	public void setRateBunker(Double rateBunker) {
		this.rateBunker = rateBunker;
	}

	@AuditLoggable(fieldName = "premium_bunker", displayName = "Premium Bunker")
	public Double getPremiumBunker() {
		return premiumBunker;
	}

	public void setPremiumBunker(Double premiumBunker) {
		this.premiumBunker = premiumBunker;
	}

	@AuditLoggable(fieldName = "total_premium", displayName = "Total Premium")
	public Double getTotalPremium() {
		return totalPremium;
	}

	public void setTotalPremium(Double totalPremium) {
		this.totalPremium = totalPremium;
	}

	@AuditLoggable(fieldName = "pre_day_premium", displayName = "Per Day premium")
	public Double getPerDayPremium() {
		return perDayPremium;
	}

	public void setPerDayPremium(Double perDayPremium) {
		this.perDayPremium = perDayPremium;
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
	
	@AuditLoggable(fieldName = "club_code", displayName = "Club")
	public String getClubCode() {
		return clubCode;
	}

	public void setClubCode(String clubCode) {
		this.clubCode = clubCode;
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

	@AuditLoggable(fieldName = "return_date", displayName = "Return Date")
	public String getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(String returnDate) {
		this.returnDate = returnDate;
	}

	@AuditLoggable(fieldName = "grt", displayName = "GRT")
	public Double getGrt() {
		return grt;
	}

	public void setGrt(Double grt) {
		this.grt = grt;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
}
