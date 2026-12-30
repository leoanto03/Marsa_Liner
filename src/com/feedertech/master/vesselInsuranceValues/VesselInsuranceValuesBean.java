package com.feedertech.master.vesselInsuranceValues;

/**
 * Vessel insurance values register (2026-06-05 UAT call).
 * One row per vessel — holds the dollar values that feed the LEFT side of the
 * Insurance Comparison screen.  Per the call:
 *   "I want it to be in a way where I can, so the vessel values should be
 *    uploaded by myself into a register. This TIV, HNM, IV, LOH, all of this
 *    should be uploaded into a register."
 */
public class VesselInsuranceValuesBean {

	private String vivCode;          // VIV0001 etc.
	private String vesselCode;       // FK to vessel master
	private String vesselName;       // joined for display
	private Double tiv;              // Total Insured Value
	private Double hnmValue;         // Hull & Machinery value
	private Double ivValue;          // Increased Value
	private Double lohValue;         // LOH value (when entered directly)
	private Double lohPerDay;        // LOH per day (used to compute LOH value: per_day * 180)
	private Integer lohDaysCovered;  // default 180
	private Integer lohDeductibleDays; // default 3
	private Boolean status;
	private String liststatus;
	private String createdby;
	private String createddate;
	private String modifiedby;
	private String modifieddate;

	private Boolean isSuccess;
	private String message;

	public String getVivCode() { return vivCode; }
	public void setVivCode(String vivCode) { this.vivCode = vivCode; }
	public String getVesselCode() { return vesselCode; }
	public void setVesselCode(String vesselCode) { this.vesselCode = vesselCode; }
	public String getVesselName() { return vesselName; }
	public void setVesselName(String vesselName) { this.vesselName = vesselName; }
	public Double getTiv() { return tiv; }
	public void setTiv(Double tiv) { this.tiv = tiv; }
	public Double getHnmValue() { return hnmValue; }
	public void setHnmValue(Double hnmValue) { this.hnmValue = hnmValue; }
	public Double getIvValue() { return ivValue; }
	public void setIvValue(Double ivValue) { this.ivValue = ivValue; }
	public Double getLohValue() { return lohValue; }
	public void setLohValue(Double lohValue) { this.lohValue = lohValue; }
	public Double getLohPerDay() { return lohPerDay; }
	public void setLohPerDay(Double lohPerDay) { this.lohPerDay = lohPerDay; }
	public Integer getLohDaysCovered() { return lohDaysCovered; }
	public void setLohDaysCovered(Integer lohDaysCovered) { this.lohDaysCovered = lohDaysCovered; }
	public Integer getLohDeductibleDays() { return lohDeductibleDays; }
	public void setLohDeductibleDays(Integer lohDeductibleDays) { this.lohDeductibleDays = lohDeductibleDays; }
	public Boolean getStatus() { return status; }
	public void setStatus(Boolean status) { this.status = status; }
	public String getListstatus() { return liststatus; }
	public void setListstatus(String liststatus) { this.liststatus = liststatus; }
	public String getCreatedby() { return createdby; }
	public void setCreatedby(String createdby) { this.createdby = createdby; }
	public String getCreateddate() { return createddate; }
	public void setCreateddate(String createddate) { this.createddate = createddate; }
	public String getModifiedby() { return modifiedby; }
	public void setModifiedby(String modifiedby) { this.modifiedby = modifiedby; }
	public String getModifieddate() { return modifieddate; }
	public void setModifieddate(String modifieddate) { this.modifieddate = modifieddate; }
	public Boolean getIsSuccess() { return isSuccess; }
	public void setIsSuccess(Boolean isSuccess) { this.isSuccess = isSuccess; }
	public String getMessage() { return message; }
	public void setMessage(String message) { this.message = message; }
}
