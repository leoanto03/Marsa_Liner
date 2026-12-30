/**
 *
 */
package com.feedertech.commercial.insurance.clapproval;

import java.io.Serializable;
import java.util.List;

/**
 * @author paragon
 *
 */
public class ClApproval implements Serializable {
	
	/**
	 * 
	 */
	private Integer insuranceMasterId;
	private double	brokerCode;
	private String	clubCode;
	private String	fromDate;
	private String	toDate;
	private Integer noOfDays;
	private Integer	minNoOfDays;
	private double	ratePni;
	private double	premiumPni;
	private double	rateDthhnm;
	private double	premiumDthhnm;
	private double	valueFdnd;
	private double	premiumFdnd;
	private double	valueBunker;
	private Double	rateBunker;
	private double	premiumBunker;
	private double	totalPremium;
	private double	perDayPremium;
	private double	grt;
	private double	insuranceTypeId;
	 
	private String vesselName;
	private String quarter1;
	private String quarter2;
	private String quarter3;
	private String quarter4;
	private String instalment;
	private String year;
	private String sum;
	private String premium;
	
	private List<ClApprovalDtl> clDetailList;
	
	public double getBrokerCode() {
		return brokerCode;
	}
	public void setBrokerCode(double brokerCode) {
		this.brokerCode = brokerCode;
	}
	public String getClubCode() {
		return clubCode;
	}
	public void setClubCode(String clubCode) {
		this.clubCode = clubCode;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public Integer getMinNoOfDays() {
		return minNoOfDays;
	}
	public void setMinNoOfDays(Integer minNoOfDays) {
		this.minNoOfDays = minNoOfDays;
	}
	public double getRatePni() {
		return ratePni;
	}
	public void setRatePni(double ratePni) {
		this.ratePni = ratePni;
	}
	public double getPremiumPni() {
		return premiumPni;
	}
	public void setPremiumPni(double premiumPni) {
		this.premiumPni = premiumPni;
	}
	public double getRateDthhnm() {
		return rateDthhnm;
	}
	public void setRateDthhnm(double rateDthhnm) {
		this.rateDthhnm = rateDthhnm;
	}
	public double getPremiumDthhnm() {
		return premiumDthhnm;
	}
	public void setPremiumDthhnm(double premiumDthhnm) {
		this.premiumDthhnm = premiumDthhnm;
	}
	public double getValueFdnd() {
		return valueFdnd;
	}
	public void setValueFdnd(double valueFdnd) {
		this.valueFdnd = valueFdnd;
	}
	public double getPremiumFdnd() {
		return premiumFdnd;
	}
	public void setPremiumFdnd(double premiumFdnd) {
		this.premiumFdnd = premiumFdnd;
	}
	public double getValueBunker() {
		return valueBunker;
	}
	public void setValueBunker(double valueBunker) {
		this.valueBunker = valueBunker;
	}
	public Double getRateBunker() {
		return rateBunker;
	}
	public void setRateBunker(Double rateBunker) {
		this.rateBunker = rateBunker;
	}
	public double getPremiumBunker() {
		return premiumBunker;
	}
	public void setPremiumBunker(double premiumBunker) {
		this.premiumBunker = premiumBunker;
	}
	public double getTotalPremium() {
		return totalPremium;
	}
	public void setTotalPremium(double totalPremium) {
		this.totalPremium = totalPremium;
	}
	public double getPerDayPremium() {
		return perDayPremium;
	}
	public void setPerDayPremium(double perDayPremium) {
		this.perDayPremium = perDayPremium;
	}
	public double getGrt() {
		return grt;
	}
	public void setGrt(double grt) {
		this.grt = grt;
	}
	public double getInsuranceTypeId() {
		return insuranceTypeId;
	}
	public void setInsuranceTypeId(double insuranceTypeId) {
		this.insuranceTypeId = insuranceTypeId;
	}
		
	public List<ClApprovalDtl> getClDetailList() {
		return clDetailList;
	}
	public void setClDetailList(List<ClApprovalDtl> clDetailList) {
		this.clDetailList = clDetailList;
	}
















	private static final long serialVersionUID = 1L;
	private Integer lohApprovalId;
	private Double amount;
	
	private String gt;
	private String built;
	private String dwt;
	private String lohClass;
	
	private String rate;
	private String quarter;
	private String quarter5;
	private String quarter6;
	private Integer period;
	
	private String createdBy;
	
	
	private List<ClApprovalDtl> lohDetailList;
	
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
	
	public List<ClApprovalDtl> getLohDetailList() {
		return lohDetailList;
	}
	public void setLohDetailList(List<ClApprovalDtl> lohDetailList) {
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
	public String getQuarter() {
		return quarter;
	}
	public void setQuarter(String quarter) {
		this.quarter = quarter;
	}
	
	
}
