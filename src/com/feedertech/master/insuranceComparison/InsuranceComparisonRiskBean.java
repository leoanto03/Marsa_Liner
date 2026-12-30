package com.feedertech.master.insuranceComparison;

/**
 * A vessel within the optional risk-related premium block of an Insurance
 * Comparison.  Only the vessels affected by the regional risk (e.g. Gulf of
 * Oman) appear here.  The extra monthly USD is added on top of the base
 * monthly cost from {@link InsuranceComparisonVesselBean}.
 */
public class InsuranceComparisonRiskBean {

	private String  riskDtlId;
	private String  comparisonId;
	private String  vesselCode;
	private String  vesselName;

	private Double  tiv;
	private Double  hnmValue;
	private Double  ivValue;
	private Double  lohValue;

	private Double  leftMonthlyUsd;
	private Double  leftYearlyUsd;
	private Double  rightMonthlyUsd;
	private Double  rightYearlyUsd;

	public String getRiskDtlId() { return riskDtlId; }
	public void setRiskDtlId(String riskDtlId) { this.riskDtlId = riskDtlId; }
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
	public Double getLeftMonthlyUsd() { return leftMonthlyUsd; }
	public void setLeftMonthlyUsd(Double leftMonthlyUsd) { this.leftMonthlyUsd = leftMonthlyUsd; }
	public Double getLeftYearlyUsd() { return leftYearlyUsd; }
	public void setLeftYearlyUsd(Double leftYearlyUsd) { this.leftYearlyUsd = leftYearlyUsd; }
	public Double getRightMonthlyUsd() { return rightMonthlyUsd; }
	public void setRightMonthlyUsd(Double rightMonthlyUsd) { this.rightMonthlyUsd = rightMonthlyUsd; }
	public Double getRightYearlyUsd() { return rightYearlyUsd; }
	public void setRightYearlyUsd(Double rightYearlyUsd) { this.rightYearlyUsd = rightYearlyUsd; }
}
