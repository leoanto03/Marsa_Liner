package com.feedertech.master.insuranceComparison;

/**
 * Per-vessel row in an Insurance Comparison.  Vessel values (TIV/HNM/IV/LOH)
 * come from the Vessel Insurance Values register; the calculated USD/month
 * fields are persisted alongside so we can reload the saved comparison without
 * re-running the math.
 */
public class InsuranceComparisonVesselBean {

	private String  vesselDtlId;
	private String  comparisonId;
	private String  vesselCode;
	private String  vesselName;

	// Values pulled from vessel_insurance_values
	private Double  tiv;
	private Double  hnmValue;
	private Double  ivValue;
	private Double  lohValue;

	// Per-vessel, per-side LOH/day override + free-text explanation (added 2026-06-22)
	private Double  lohDayLeft;
	private Double  lohDayRight;
	private String  remarks;

	// Calculated outputs (per side)
	private Double  leftMonthlyUsd;
	private Double  leftYearlyUsd;
	private Double  rightMonthlyBeforeDisc;
	private Double  rightMonthlyAfterDisc;
	private Double  rightYearlyUsd;

	public String getVesselDtlId() { return vesselDtlId; }
	public void setVesselDtlId(String vesselDtlId) { this.vesselDtlId = vesselDtlId; }
	public String getComparisonId() { return comparisonId; }
	public void setComparisonId(String comparisonId) { this.comparisonId = comparisonId; }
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
	public Double getLohDayLeft() { return lohDayLeft; }
	public void setLohDayLeft(Double lohDayLeft) { this.lohDayLeft = lohDayLeft; }
	public Double getLohDayRight() { return lohDayRight; }
	public void setLohDayRight(Double lohDayRight) { this.lohDayRight = lohDayRight; }
	public String getRemarks() { return remarks; }
	public void setRemarks(String remarks) { this.remarks = remarks; }
	public Double getLeftMonthlyUsd() { return leftMonthlyUsd; }
	public void setLeftMonthlyUsd(Double leftMonthlyUsd) { this.leftMonthlyUsd = leftMonthlyUsd; }
	public Double getLeftYearlyUsd() { return leftYearlyUsd; }
	public void setLeftYearlyUsd(Double leftYearlyUsd) { this.leftYearlyUsd = leftYearlyUsd; }
	public Double getRightMonthlyBeforeDisc() { return rightMonthlyBeforeDisc; }
	public void setRightMonthlyBeforeDisc(Double rightMonthlyBeforeDisc) { this.rightMonthlyBeforeDisc = rightMonthlyBeforeDisc; }
	public Double getRightMonthlyAfterDisc() { return rightMonthlyAfterDisc; }
	public void setRightMonthlyAfterDisc(Double rightMonthlyAfterDisc) { this.rightMonthlyAfterDisc = rightMonthlyAfterDisc; }
	public Double getRightYearlyUsd() { return rightYearlyUsd; }
	public void setRightYearlyUsd(Double rightYearlyUsd) { this.rightYearlyUsd = rightYearlyUsd; }
}
