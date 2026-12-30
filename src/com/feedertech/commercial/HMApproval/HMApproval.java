package com.feedertech.commercial.HMApproval;

import java.util.List;

import org.apache.commons.lang3.math.NumberUtils;

public class HMApproval {
	private Long insuranceTypeId = NumberUtils.LONG_ZERO;
	private Long insuranceMasterId;
	private String brokerCode;
	private String insurerCode;
	private String fromDate;
	private String toDate;
	private Double values;
	private Double increasedValue;
	private Double rateValue;
	private Double rateIncreasedValue;
	private Double rateWarRisk;
	private Double premiumValue;
	private Double premiumIncreasedValue;
	private Double premiumWarRisk;
	private Double deductibles;
	private Double mdad;
	private Double issuanceFee;
	private Double totalIssuance;
	private Double warIssuance;
	private Double totalWar;
	private Double total;
	private String vesselName;
	private String brokerName;
	private String insurerName;
	private String vesselSolddate;
	private String totalValue;
	private String totalIncValue;
	private String totPremValue;
	private String totPremIValue;
	private String totIssuanceFee;
	private String totPreIssuanceFee;
	private String totPremWarRisk;
	private String totPremIssuWarRisk;
	private String totWar;
	private String grandTot;
	private String selectedYear;
	private List<HMApproval>hmApprovalList;
	private List<HMApprovalDtlBean> hmIVList;
	private List<HMApprovalDtlBean> hmWarRiskList;
	
	private String totalHMDtlAmt;
	private String totalWARDtlAmt;
	
	public Double getIssuanceFee() {
		return issuanceFee;
	}
	public void setIssuanceFee(Double issuanceFee) {
		this.issuanceFee = issuanceFee;
	}
	public Double getTotalIssuance() {
		return totalIssuance;
	}
	public void setTotalIssuance(Double totalIssuance) {
		this.totalIssuance = totalIssuance;
	}
	public Double getWarIssuance() {
		return warIssuance;
	}
	public void setWarIssuance(Double warIssuance) {
		this.warIssuance = warIssuance;
	}
	public Double getTotalWar() {
		return totalWar;
	}
	public void setTotalWar(Double totalWar) {
		this.totalWar = totalWar;
	}
	public String getTotalValue() {
		return totalValue;
	}
	public void setTotalValue(String totalValue) {
		this.totalValue = totalValue;
	}
	public String getTotalIncValue() {
		return totalIncValue;
	}
	public void setTotalIncValue(String totalIncValue) {
		this.totalIncValue = totalIncValue;
	}
	public String getTotPremValue() {
		return totPremValue;
	}
	public void setTotPremValue(String totPremValue) {
		this.totPremValue = totPremValue;
	}
	public String getTotPremIValue() {
		return totPremIValue;
	}
	public void setTotPremIValue(String totPremIValue) {
		this.totPremIValue = totPremIValue;
	}
	public String getTotIssuanceFee() {
		return totIssuanceFee;
	}
	public void setTotIssuanceFee(String totIssuanceFee) {
		this.totIssuanceFee = totIssuanceFee;
	}
	public String getTotPreIssuanceFee() {
		return totPreIssuanceFee;
	}
	public void setTotPreIssuanceFee(String totPreIssuanceFee) {
		this.totPreIssuanceFee = totPreIssuanceFee;
	}
	public String getTotPremWarRisk() {
		return totPremWarRisk;
	}
	public void setTotPremWarRisk(String totPremWarRisk) {
		this.totPremWarRisk = totPremWarRisk;
	}
	public String getTotPremIssuWarRisk() {
		return totPremIssuWarRisk;
	}
	public void setTotPremIssuWarRisk(String totPremIssuWarRisk) {
		this.totPremIssuWarRisk = totPremIssuWarRisk;
	}
	public String getTotWar() {
		return totWar;
	}
	public void setTotWar(String totWar) {
		this.totWar = totWar;
	}
	public String getGrandTot() {
		return grandTot;
	}
	public void setGrandTot(String grandTot) {
		this.grandTot = grandTot;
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
	public String getBrokerCode() {
		return brokerCode;
	}
	public void setBrokerCode(String brokerCode) {
		this.brokerCode = brokerCode;
	}
	public String getInsurerCode() {
		return insurerCode;
	}
	public void setInsurerCode(String insurerCode) {
		this.insurerCode = insurerCode;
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
	
	public Double getValues() {
		return values;
	}
	public void setValues(Double values) {
		this.values = values;
	}
	public Double getIncreasedValue() {
		return increasedValue;
	}
	public void setIncreasedValue(Double increasedValue) {
		this.increasedValue = increasedValue;
	}
	public Double getRateValue() {
		return rateValue;
	}
	public void setRateValue(Double rateValue) {
		this.rateValue = rateValue;
	}
	public Double getRateIncreasedValue() {
		return rateIncreasedValue;
	}
	public void setRateIncreasedValue(Double rateIncreasedValue) {
		this.rateIncreasedValue = rateIncreasedValue;
	}
	public Double getRateWarRisk() {
		return rateWarRisk;
	}
	public void setRateWarRisk(Double rateWarRisk) {
		this.rateWarRisk = rateWarRisk;
	}
	public Double getPremiumValue() {
		return premiumValue;
	}
	public void setPremiumValue(Double premiumValue) {
		this.premiumValue = premiumValue;
	}
	public Double getPremiumIncreasedValue() {
		return premiumIncreasedValue;
	}
	public void setPremiumIncreasedValue(Double premiumIncreasedValue) {
		this.premiumIncreasedValue = premiumIncreasedValue;
	}
	public Double getPremiumWarRisk() {
		return premiumWarRisk;
	}
	public void setPremiumWarRisk(Double premiumWarRisk) {
		this.premiumWarRisk = premiumWarRisk;
	}
	public Double getDeductibles() {
		return deductibles;
	}
	public void setDeductibles(Double deductibles) {
		this.deductibles = deductibles;
	}

	public Double getMdad() {
		return mdad;
	}
	public void setMdad(Double mdad) {
		this.mdad = mdad;
	}
	public Double getTotal() {
		return total;
	}
	public void setTotal(Double total) {
		this.total = total;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getBrokerName() {
		return brokerName;
	}
	public void setBrokerName(String brokerName) {
		this.brokerName = brokerName;
	}
	public String getInsurerName() {
		return insurerName;
	}
	public void setInsurerName(String insurerName) {
		this.insurerName = insurerName;
	}
	public String getVesselSolddate() {
		return vesselSolddate;
	}
	public void setVesselSolddate(String vesselSolddate) {
		this.vesselSolddate = vesselSolddate;
	}
	public List<HMApprovalDtlBean> getHmIVList() {
		return hmIVList;
	}
	public void setHmIVList(List<HMApprovalDtlBean> hmIVList) {
		this.hmIVList = hmIVList;
	}
	public List<HMApprovalDtlBean> getHmWarRiskList() {
		return hmWarRiskList;
	}
	public void setHmWarRiskList(List<HMApprovalDtlBean> hmWarRiskList) {
		this.hmWarRiskList = hmWarRiskList;
	}
	public String getSelectedYear() {
		return selectedYear;
	}
	public void setSelectedYear(String selectedYear) {
		this.selectedYear = selectedYear;
	}
	public List<HMApproval> getHmApprovalList() {
		return hmApprovalList;
	}
	public void setHmApprovalList(List<HMApproval> hmApprovalList) {
		this.hmApprovalList = hmApprovalList;
	}
	public String getTotalHMDtlAmt() {
		return totalHMDtlAmt;
	}
	public void setTotalHMDtlAmt(String totalHMDtlAmt) {
		this.totalHMDtlAmt = totalHMDtlAmt;
	}
	public String getTotalWARDtlAmt() {
		return totalWARDtlAmt;
	}
	public void setTotalWARDtlAmt(String totalWARDtlAmt) {
		this.totalWARDtlAmt = totalWARDtlAmt;
	}
	
	
}
