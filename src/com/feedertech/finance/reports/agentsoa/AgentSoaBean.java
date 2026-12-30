package com.feedertech.finance.reports.agentsoa;

import java.io.Serializable;
import java.util.List;

/**
 * Agent SOA : screen filters and a single report row.
 *
 * <p>One bean serves both halves of the consolidated table. The payer-only
 * columns (vessel / voyage / pol / pod / sailing date / service / location)
 * carry the SOA Customer column set, the supplier-only columns (the ageing
 * buckets) carry the Payable - AgeWise column set, and {@link #partyType} says
 * which party the row belongs to.</p>
 */
@SuppressWarnings("serial")
public class AgentSoaBean implements Serializable {

	// ---------------------------------------------------------------- filters
	/** Comma separated company codes, as built by the multi-select. */
	private String companyCode;

	/** Backing list for the company multi-select. */
	private List<String> objCompanyCodes;

	/** agent_soa_mapping.supplier */
	private String agentCode;

	private String fromDate;

	private String toDate;

	/** USD (default) or AED - drives which amount columns the grid shows. */
	private String currency;

	/** Statement popup only : PAYER or SUPPLIER. The party itself is partyCode below. */
	private String partyType;

	// ----------------------------------------------------------- report row
	private String partyCode;

	private String partyName;

	private String transactionNo;

	private String transactionDate;

	private String referenceNo;

	private double transactionAmount;

	private double settledAmount;

	private double balanceAmount;

	private double transactionAmountAed;

	private double settledAmountAed;

	private double balanceAmountAed;

	private int ageInDays;

	// receivable only
	private String vessel;

	private String voyage;

	private String pol;

	private String pod;

	private String sailingDate;

	private String service;

	private String company;

	private String location;

	// payable only
	private double below15Days;

	private double days30;

	private double days45;

	private double days90;

	private double days180;

	private double above180Days;

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public List<String> getObjCompanyCodes() {
		return objCompanyCodes;
	}

	public void setObjCompanyCodes(List<String> objCompanyCodes) {
		this.objCompanyCodes = objCompanyCodes;
	}

	public String getAgentCode() {
		return agentCode;
	}

	public void setAgentCode(String agentCode) {
		this.agentCode = agentCode;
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

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getPartyType() {
		return partyType;
	}

	public void setPartyType(String partyType) {
		this.partyType = partyType;
	}

	public String getPartyCode() {
		return partyCode;
	}

	public void setPartyCode(String partyCode) {
		this.partyCode = partyCode;
	}

	public String getPartyName() {
		return partyName;
	}

	public void setPartyName(String partyName) {
		this.partyName = partyName;
	}

	public String getTransactionNo() {
		return transactionNo;
	}

	public void setTransactionNo(String transactionNo) {
		this.transactionNo = transactionNo;
	}

	public String getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public String getReferenceNo() {
		return referenceNo;
	}

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	public double getTransactionAmount() {
		return transactionAmount;
	}

	public void setTransactionAmount(double transactionAmount) {
		this.transactionAmount = transactionAmount;
	}

	public double getSettledAmount() {
		return settledAmount;
	}

	public void setSettledAmount(double settledAmount) {
		this.settledAmount = settledAmount;
	}

	public double getBalanceAmount() {
		return balanceAmount;
	}

	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}

	public double getTransactionAmountAed() {
		return transactionAmountAed;
	}

	public void setTransactionAmountAed(double transactionAmountAed) {
		this.transactionAmountAed = transactionAmountAed;
	}

	public double getSettledAmountAed() {
		return settledAmountAed;
	}

	public void setSettledAmountAed(double settledAmountAed) {
		this.settledAmountAed = settledAmountAed;
	}

	public double getBalanceAmountAed() {
		return balanceAmountAed;
	}

	public void setBalanceAmountAed(double balanceAmountAed) {
		this.balanceAmountAed = balanceAmountAed;
	}

	public int getAgeInDays() {
		return ageInDays;
	}

	public void setAgeInDays(int ageInDays) {
		this.ageInDays = ageInDays;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public double getBelow15Days() {
		return below15Days;
	}

	public void setBelow15Days(double below15Days) {
		this.below15Days = below15Days;
	}

	public double getDays30() {
		return days30;
	}

	public void setDays30(double days30) {
		this.days30 = days30;
	}

	public double getDays45() {
		return days45;
	}

	public void setDays45(double days45) {
		this.days45 = days45;
	}

	public double getDays90() {
		return days90;
	}

	public void setDays90(double days90) {
		this.days90 = days90;
	}

	public double getDays180() {
		return days180;
	}

	public void setDays180(double days180) {
		this.days180 = days180;
	}

	public double getAbove180Days() {
		return above180Days;
	}

	public void setAbove180Days(double above180Days) {
		this.above180Days = above180Days;
	}
}
