package com.feedertech.master.insuranceComparison;

import java.util.List;

/**
 * Insurance Comparison header — captures both sides of a single comparison
 * (LEFT = current policy, RIGHT = new offer being evaluated).  Per-vessel
 * detail rows live in {@link InsuranceComparisonVesselBean} and the optional
 * risk-related premium block in {@link InsuranceComparisonRiskBean}.
 */
public class InsuranceComparisonBean {

	private String comparisonId;
	private String comparisonName;
	private String comparisonDate;

	// --- LEFT side (current) ---
	private String leftBroker;
	private String leftInsuranceCompany;
	private String leftUnderwriter;
	private Boolean leftIsDirectUnderwriter;
	private Double  leftHnmRate;        // War H&M %
	private Double  leftIvRate;         // War IV %
	private Double  leftLohRate;        // War LOH %
	private Double  leftNcbPct;         // No-claims bonus discount %
	private Double  leftAddlDisc1;      // additional discount layer 1
	private Double  leftAddlDisc2;      // additional discount layer 2
	private Double  leftAddlDisc3;      // additional discount layer 3
	private Integer leftLohDays;
	private Integer leftLohDeductibleDays;
	private String  leftWarranties;

	// --- RIGHT side (new offer) ---
	private String rightBroker;
	private String rightInsuranceCompany;
	private String rightUnderwriter;
	private Boolean rightIsDirectUnderwriter;
	private Double  rightHnmRate;
	private Double  rightIvRate;
	private Double  rightLohRate;
	private Double  rightNcbPct;
	private Double  rightAddlDisc1;
	private Double  rightAddlDisc2;
	private Double  rightAddlDisc3;
	private Integer rightLohDays;
	private Integer rightLohDeductibleDays;
	private String  rightWarranties;

	// --- Risk-related premium block ---
	private Boolean riskEnabled;
	private String  riskName;            // e.g. "Gulf of Oman Additional Premium"
	private Double  riskLeftHnmRate;
	private Double  riskRightHnmRate;

	// --- Detail collections ---
	private List<InsuranceComparisonVesselBean> vessels;
	private List<InsuranceComparisonRiskBean> riskVessels;

	// Audit
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;

	private Boolean isSuccess;
	private String message;

	// ----- getters/setters -----
	public String getComparisonId() { return comparisonId; }
	public void setComparisonId(String comparisonId) { this.comparisonId = comparisonId; }
	public String getComparisonName() { return comparisonName; }
	public void setComparisonName(String comparisonName) { this.comparisonName = comparisonName; }
	public String getComparisonDate() { return comparisonDate; }
	public void setComparisonDate(String comparisonDate) { this.comparisonDate = comparisonDate; }

	public String getLeftBroker() { return leftBroker; }
	public void setLeftBroker(String leftBroker) { this.leftBroker = leftBroker; }
	public String getLeftInsuranceCompany() { return leftInsuranceCompany; }
	public void setLeftInsuranceCompany(String leftInsuranceCompany) { this.leftInsuranceCompany = leftInsuranceCompany; }
	public String getLeftUnderwriter() { return leftUnderwriter; }
	public void setLeftUnderwriter(String leftUnderwriter) { this.leftUnderwriter = leftUnderwriter; }
	public Boolean getLeftIsDirectUnderwriter() { return leftIsDirectUnderwriter; }
	public void setLeftIsDirectUnderwriter(Boolean leftIsDirectUnderwriter) { this.leftIsDirectUnderwriter = leftIsDirectUnderwriter; }
	public Double getLeftHnmRate() { return leftHnmRate; }
	public void setLeftHnmRate(Double leftHnmRate) { this.leftHnmRate = leftHnmRate; }
	public Double getLeftIvRate() { return leftIvRate; }
	public void setLeftIvRate(Double leftIvRate) { this.leftIvRate = leftIvRate; }
	public Double getLeftLohRate() { return leftLohRate; }
	public void setLeftLohRate(Double leftLohRate) { this.leftLohRate = leftLohRate; }
	public Double getLeftNcbPct() { return leftNcbPct; }
	public void setLeftNcbPct(Double leftNcbPct) { this.leftNcbPct = leftNcbPct; }
	public Double getLeftAddlDisc1() { return leftAddlDisc1; }
	public void setLeftAddlDisc1(Double leftAddlDisc1) { this.leftAddlDisc1 = leftAddlDisc1; }
	public Double getLeftAddlDisc2() { return leftAddlDisc2; }
	public void setLeftAddlDisc2(Double leftAddlDisc2) { this.leftAddlDisc2 = leftAddlDisc2; }
	public Double getLeftAddlDisc3() { return leftAddlDisc3; }
	public void setLeftAddlDisc3(Double leftAddlDisc3) { this.leftAddlDisc3 = leftAddlDisc3; }
	public Integer getLeftLohDays() { return leftLohDays; }
	public void setLeftLohDays(Integer leftLohDays) { this.leftLohDays = leftLohDays; }
	public Integer getLeftLohDeductibleDays() { return leftLohDeductibleDays; }
	public void setLeftLohDeductibleDays(Integer leftLohDeductibleDays) { this.leftLohDeductibleDays = leftLohDeductibleDays; }
	public String getLeftWarranties() { return leftWarranties; }
	public void setLeftWarranties(String leftWarranties) { this.leftWarranties = leftWarranties; }

	public String getRightBroker() { return rightBroker; }
	public void setRightBroker(String rightBroker) { this.rightBroker = rightBroker; }
	public String getRightInsuranceCompany() { return rightInsuranceCompany; }
	public void setRightInsuranceCompany(String rightInsuranceCompany) { this.rightInsuranceCompany = rightInsuranceCompany; }
	public String getRightUnderwriter() { return rightUnderwriter; }
	public void setRightUnderwriter(String rightUnderwriter) { this.rightUnderwriter = rightUnderwriter; }
	public Boolean getRightIsDirectUnderwriter() { return rightIsDirectUnderwriter; }
	public void setRightIsDirectUnderwriter(Boolean rightIsDirectUnderwriter) { this.rightIsDirectUnderwriter = rightIsDirectUnderwriter; }
	public Double getRightHnmRate() { return rightHnmRate; }
	public void setRightHnmRate(Double rightHnmRate) { this.rightHnmRate = rightHnmRate; }
	public Double getRightIvRate() { return rightIvRate; }
	public void setRightIvRate(Double rightIvRate) { this.rightIvRate = rightIvRate; }
	public Double getRightLohRate() { return rightLohRate; }
	public void setRightLohRate(Double rightLohRate) { this.rightLohRate = rightLohRate; }
	public Double getRightNcbPct() { return rightNcbPct; }
	public void setRightNcbPct(Double rightNcbPct) { this.rightNcbPct = rightNcbPct; }
	public Double getRightAddlDisc1() { return rightAddlDisc1; }
	public void setRightAddlDisc1(Double rightAddlDisc1) { this.rightAddlDisc1 = rightAddlDisc1; }
	public Double getRightAddlDisc2() { return rightAddlDisc2; }
	public void setRightAddlDisc2(Double rightAddlDisc2) { this.rightAddlDisc2 = rightAddlDisc2; }
	public Double getRightAddlDisc3() { return rightAddlDisc3; }
	public void setRightAddlDisc3(Double rightAddlDisc3) { this.rightAddlDisc3 = rightAddlDisc3; }
	public Integer getRightLohDays() { return rightLohDays; }
	public void setRightLohDays(Integer rightLohDays) { this.rightLohDays = rightLohDays; }
	public Integer getRightLohDeductibleDays() { return rightLohDeductibleDays; }
	public void setRightLohDeductibleDays(Integer rightLohDeductibleDays) { this.rightLohDeductibleDays = rightLohDeductibleDays; }
	public String getRightWarranties() { return rightWarranties; }
	public void setRightWarranties(String rightWarranties) { this.rightWarranties = rightWarranties; }

	public Boolean getRiskEnabled() { return riskEnabled; }
	public void setRiskEnabled(Boolean riskEnabled) { this.riskEnabled = riskEnabled; }
	public String getRiskName() { return riskName; }
	public void setRiskName(String riskName) { this.riskName = riskName; }
	public Double getRiskLeftHnmRate() { return riskLeftHnmRate; }
	public void setRiskLeftHnmRate(Double riskLeftHnmRate) { this.riskLeftHnmRate = riskLeftHnmRate; }
	public Double getRiskRightHnmRate() { return riskRightHnmRate; }
	public void setRiskRightHnmRate(Double riskRightHnmRate) { this.riskRightHnmRate = riskRightHnmRate; }

	public List<InsuranceComparisonVesselBean> getVessels() { return vessels; }
	public void setVessels(List<InsuranceComparisonVesselBean> vessels) { this.vessels = vessels; }
	public List<InsuranceComparisonRiskBean> getRiskVessels() { return riskVessels; }
	public void setRiskVessels(List<InsuranceComparisonRiskBean> riskVessels) { this.riskVessels = riskVessels; }

	public String getCreatedBy() { return createdBy; }
	public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
	public String getCreatedDate() { return createdDate; }
	public void setCreatedDate(String createdDate) { this.createdDate = createdDate; }
	public String getModifiedBy() { return modifiedBy; }
	public void setModifiedBy(String modifiedBy) { this.modifiedBy = modifiedBy; }
	public String getModifiedDate() { return modifiedDate; }
	public void setModifiedDate(String modifiedDate) { this.modifiedDate = modifiedDate; }

	public Boolean getIsSuccess() { return isSuccess; }
	public void setIsSuccess(Boolean isSuccess) { this.isSuccess = isSuccess; }
	public String getMessage() { return message; }
	public void setMessage(String message) { this.message = message; }
}
