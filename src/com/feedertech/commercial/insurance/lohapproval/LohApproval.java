/**
 *
 */
package com.feedertech.commercial.insurance.lohapproval;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * @author paragon
 *
 */
public class LohApproval implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Integer lohApprovalId;
	private Integer insuranceMasterId;
	private Double amount;
	private Integer noOfDays;
	private String sum;
	private String gt;
	private String built;
	private String dwt;
	private String lohClass;
	private String premium;
	private String rate;
	private String vesselName;
	private String quarter1;
	private String quarter2;
	private String quarter3;
	private String quarter4;
	private String quarter5;
	private String quarter6;
	private Integer period;
	private String year;
	private String createdBy;
	private String instalment;
	
	private BigDecimal dailyHire ;
	private BigDecimal days ;
	private BigDecimal ratee ;
	private BigDecimal summ ;
	private BigDecimal PremiumAmt ;
	private String vesselCode;
	private String vesselType;
	
	private List<LohApprovalDtl> lohDetailList;
	
	public String getQuarter1() {
		return quarter1;
	}
	public void setQuarter1(String quarter1) {
		this.quarter1 = quarter1;
	}
	public String getQuarter2() {
		return quarter2;
	}
	public void setQuarter2(String quarter2) {
		this.quarter2 = quarter2;
	}
	public String getQuarter3() {
		return quarter3;
	}
	public void setQuarter3(String quarter3) {
		this.quarter3 = quarter3;
	}
	public String getQuarter4() {
		return quarter4;
	}
	public void setQuarter4(String quarter4) {
		this.quarter4 = quarter4;
	}
	public String getQuarter5() {
		return quarter5;
	}
	public void setQuarter5(String quarter5) {
		this.quarter5 = quarter5;
	}
	public String getQuarter6() {
		return quarter6;
	}
	public void setQuarter6(String quarter6) {
		this.quarter6 = quarter6;
	}
	public Integer getLohApprovalId() {
		return lohApprovalId;
	}
	public void setLohApprovalId(Integer lohApprovalId) {
		this.lohApprovalId = lohApprovalId;
	}
	public Integer getInsuranceMasterId() {
		return insuranceMasterId;
	}
	public void setInsuranceMasterId(Integer insuranceMasterId) {
		this.insuranceMasterId = insuranceMasterId;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public Integer getNoOfDays() {
		return noOfDays;
	}
	public void setNoOfDays(Integer noOfDays) {
		this.noOfDays = noOfDays;
	}
	public String getSum() {
		return sum;
	}
	public void setSum(String sum) {
		this.sum = sum;
	}
	public String getGt() {
		return gt;
	}
	public void setGt(String gt) {
		this.gt = gt;
	}
	public String getBuilt() {
		return built;
	}
	public void setBuilt(String built) {
		this.built = built;
	}
	public String getDwt() {
		return dwt;
	}
	public void setDwt(String dwt) {
		this.dwt = dwt;
	}
	public String getLohClass() {
		return lohClass;
	}
	public void setLohClass(String lohClass) {
		this.lohClass = lohClass;
	}
	public String getPremium() {
		return premium;
	}
	public void setPremium(String premium) {
		this.premium = premium;
	}
	public String getRate() {
		return rate;
	}
	public void setRate(String rate) {
		this.rate = rate;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public Integer getPeriod() {
		return period;
	}
	public void setPeriod(Integer period) {
		this.period = period;
	}
	
	public List<LohApprovalDtl> getLohDetailList() {
		return lohDetailList;
	}
	public void setLohDetailList(List<LohApprovalDtl> lohDetailList) {
		this.lohDetailList = lohDetailList;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getInstalment() {
		return instalment;
	}
	public void setInstalment(String instalment) {
		this.instalment = instalment;
	}
	public BigDecimal getDailyHire() {
		return dailyHire;
	}
	public void setDailyHire(BigDecimal dailyHire) {
		this.dailyHire = dailyHire;
	}
	public BigDecimal getDays() {
		return days;
	}
	public void setDays(BigDecimal days) {
		this.days = days;
	}
	public BigDecimal getRatee() {
		return ratee;
	}
	public void setRatee(BigDecimal ratee) {
		this.ratee = ratee;
	}
	public BigDecimal getPremiumAmt() {
		return PremiumAmt;
	}
	public void setPremiumAmt(BigDecimal premiumAmt) {
		PremiumAmt = premiumAmt;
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
	public BigDecimal getSumm() {
		return summ;
	}
	public void setSumm(BigDecimal summ) {
		this.summ = summ;
	}
	
}
