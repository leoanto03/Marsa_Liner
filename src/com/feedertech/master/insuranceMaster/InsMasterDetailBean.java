package com.feedertech.master.insuranceMaster;

public class InsMasterDetailBean {


	private String hdrId;
	private String dtlId;

	// Item 10 (Option A, 2026-05-08): each detail row is now tagged by claim_type so
	// the Legal Claim form can look up the deductible by (policy, claim_type).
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

	public String getClaimType() {
		return claimType;
	}
	public void setClaimType(String claimType) {
		this.claimType = claimType;
	}
	
	public String getHdrId() {
		return hdrId;
	}
	public void setHdrId(String hdrId) {
		this.hdrId = hdrId;
	}
	public String getDtlId() {
		return dtlId;
	}
	public void setDtlId(String dtlId) {
		this.dtlId = dtlId;
	}
	public String getRiskType() {
		return riskType;
	}
	public void setRiskType(String riskType) {
		this.riskType = riskType;
	}
	public String getRiskReference() {
		return riskReference;
	}
	public void setRiskReference(String riskReference) {
		this.riskReference = riskReference;
	}
	public String getRiskTypeName() {
		return riskTypeName;
	}
	public void setRiskTypeName(String riskTypeName) {
		this.riskTypeName = riskTypeName;
	}
	public String getRiskReferenceName() {
		return riskReferenceName;
	}
	public void setRiskReferenceName(String riskReferenceName) {
		this.riskReferenceName = riskReferenceName;
	}
	public Double getDeductibleUsd() {
		return deductibleUsd;
	}
	public void setDeductibleUsd(Double deductibleUsd) {
		this.deductibleUsd = deductibleUsd;
	}
	public Double getLimitOfLiability() {
		return limitOfLiability;
	}
	public void setLimitOfLiability(Double limitOfLiability) {
		this.limitOfLiability = limitOfLiability;
	}
	public Double getLimitPerYear() {
		return limitPerYear;
	}
	public void setLimitPerYear(Double limitPerYear) {
		this.limitPerYear = limitPerYear;
	}
	public Boolean getNilDeductible() {
		return nilDeductible;
	}
	public void setNilDeductible(Boolean nilDeductible) {
		this.nilDeductible = nilDeductible;
	}
	public Boolean getNilLoL() {
		return nilLoL;
	}
	public void setNilLoL(Boolean nilLoL) {
		this.nilLoL = nilLoL;
	}
	public Boolean getNilLpY() {
		return nilLpY;
	}
	public void setNilLpY(Boolean nilLpY) {
		this.nilLpY = nilLpY;
	}
	
	
	


}
