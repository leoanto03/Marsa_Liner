package com.feedertech.reports.insuranceDocReg;

/**
 * Detail row for the policy deductible grid on the Insurance Documents Register screen.
 * Mirrors the structure of the old InsMasterDetailBean — that screen has been merged
 * into Documents Register (UAT review 2026-05-22), so this is the live home for
 * (claim_type → deductible_usd) tagging used by Legal Claim's auto-fill.
 */
public class insuranceDocRegDetailBean {

	private String dtlId;
	private String insDocId;

	// Per the UAT call: each deductible row is tagged by claim type so Legal Claim
	// can look up (policy, claim_type) → deductible.
	private String claimType;

	private String riskType;
	private String riskReference;
	private String riskTypeName;
	private String riskReferenceName;

	private Double deductibleUsd;
	private Double limitOfLiability;
	private Double limitPerYear;

	private Boolean nilDeductible;
	private Boolean nilLoL;
	private Boolean nilLpY;

	public String getDtlId() { return dtlId; }
	public void setDtlId(String dtlId) { this.dtlId = dtlId; }
	public String getInsDocId() { return insDocId; }
	public void setInsDocId(String insDocId) { this.insDocId = insDocId; }
	public String getClaimType() { return claimType; }
	public void setClaimType(String claimType) { this.claimType = claimType; }
	public String getRiskType() { return riskType; }
	public void setRiskType(String riskType) { this.riskType = riskType; }
	public String getRiskReference() { return riskReference; }
	public void setRiskReference(String riskReference) { this.riskReference = riskReference; }
	public String getRiskTypeName() { return riskTypeName; }
	public void setRiskTypeName(String riskTypeName) { this.riskTypeName = riskTypeName; }
	public String getRiskReferenceName() { return riskReferenceName; }
	public void setRiskReferenceName(String riskReferenceName) { this.riskReferenceName = riskReferenceName; }
	public Double getDeductibleUsd() { return deductibleUsd; }
	public void setDeductibleUsd(Double deductibleUsd) { this.deductibleUsd = deductibleUsd; }
	public Double getLimitOfLiability() { return limitOfLiability; }
	public void setLimitOfLiability(Double limitOfLiability) { this.limitOfLiability = limitOfLiability; }
	public Double getLimitPerYear() { return limitPerYear; }
	public void setLimitPerYear(Double limitPerYear) { this.limitPerYear = limitPerYear; }
	public Boolean getNilDeductible() { return nilDeductible; }
	public void setNilDeductible(Boolean nilDeductible) { this.nilDeductible = nilDeductible; }
	public Boolean getNilLoL() { return nilLoL; }
	public void setNilLoL(Boolean nilLoL) { this.nilLoL = nilLoL; }
	public Boolean getNilLpY() { return nilLpY; }
	public void setNilLpY(Boolean nilLpY) { this.nilLpY = nilLpY; }
}
