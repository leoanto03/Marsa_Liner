package com.feedertech.commercial.insurance;

import org.apache.commons.lang3.math.NumberUtils;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "insurance_type_pi", formCode = "F0137")

public class InsuranceTypePIBean {

	private Long insuranceTypeId = NumberUtils.LONG_ZERO;
	private Long insuranceMasterId;
	private String brokerCode;
	private String clubCode;
	private String fromDate;
	private String toDate;
	private Double grt;
	private Double rate;
	private Double xsLoss;
	private Double adjustment;
	private Double pniPremium;
	private Double fdndPremium;
	private Double totalFdndPniPremium;
	private Double collisionClaims;
	private Double fixednfloatingObjects;
	private Double cargoClaims;
	private Double crewClaims;
	private Double allOtherClaims;
	private String vesselName;
	private String brokerName;
	private String clubName;
	private String vesselCode;
	private String vesselType;
	private Double year;
	private int noOfDays;
	private int minNoOfDays;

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

	@AuditLoggable(fieldName = "grt", displayName = "GRT")
	public Double getGrt() {
		return grt;
	}

	public void setGrt(Double grt) {
		this.grt = grt;
	}

	@AuditLoggable(fieldName = "rate", displayName = "Rate")
	public Double getRate() {
		return rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
	}

	@AuditLoggable(fieldName = "xs_loss", displayName = "XS Loss")
	public Double getXsLoss() {
		return xsLoss;
	}

	public void setXsLoss(Double xsLoss) {
		this.xsLoss = xsLoss;
	}

	@AuditLoggable(fieldName = "adjustment", displayName = "Adjustment")
	public Double getAdjustment() {
		return adjustment;
	}

	public void setAdjustment(Double adjustment) {
		this.adjustment = adjustment;
	}

	@AuditLoggable(fieldName = "pni_premium", displayName = "P&I Premium")
	public Double getPniPremium() {
		return pniPremium;
	}

	public void setPniPremium(Double pniPremium) {
		this.pniPremium = pniPremium;
	}

	@AuditLoggable(fieldName = "fdnd_premium", displayName = "FD&D Premium")
	public Double getFdndPremium() {
		return fdndPremium;
	}

	public void setFdndPremium(Double fdndPremium) {
		this.fdndPremium = fdndPremium;
	}

	@AuditLoggable(fieldName = "total_fdnd_pni_premium", displayName = "Total P&I + FD&D Premium")
	public Double getTotalFdndPniPremium() {
		return totalFdndPniPremium;
	}

	public void setTotalFdndPniPremium(Double totalFdndPniPremium) {
		this.totalFdndPniPremium = totalFdndPniPremium;
	}

	@AuditLoggable(fieldName = "collision_claims", displayName = "Collision Claims")
	public Double getCollisionClaims() {
		return collisionClaims;
	}

	public void setCollisionClaims(Double collisionClaims) {
		this.collisionClaims = collisionClaims;
	}

	@AuditLoggable(fieldName = "fixednfloating_objects", displayName = "Fixed & Floating Object")
	public Double getFixednfloatingObjects() {
		return fixednfloatingObjects;
	}

	public void setFixednfloatingObjects(Double fixednfloatingObjects) {
		this.fixednfloatingObjects = fixednfloatingObjects;
	}

	@AuditLoggable(fieldName = "cargo_calims", displayName = "Cargo Claims")
	public Double getCargoClaims() {
		return cargoClaims;
	}

	public void setCargoClaims(Double cargoClaims) {
		this.cargoClaims = cargoClaims;
	}

	@AuditLoggable(fieldName = "crew_calims", displayName = "Crew Calims")
	public Double getCrewClaims() {
		return crewClaims;
	}

	public void setCrewClaims(Double crewClaims) {
		this.crewClaims = crewClaims;
	}

	@AuditLoggable(fieldName = "all_other_claims", displayName = "All other Claims")
	public Double getAllOtherClaims() {
		return allOtherClaims;
	}

	public void setAllOtherClaims(Double allOtherClaims) {
		this.allOtherClaims = allOtherClaims;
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
	
	
	
}
