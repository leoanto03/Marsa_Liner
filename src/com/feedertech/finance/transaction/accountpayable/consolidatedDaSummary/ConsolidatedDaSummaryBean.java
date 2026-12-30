package com.feedertech.finance.transaction.accountpayable.consolidatedDaSummary;

import java.io.Serializable;

public class ConsolidatedDaSummaryBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private String agentName;
	private String companyName;

	private String currencyCode;
	private double exchangeRate;
	private double actualTcAmount;
	private double actualBcAmount;
	private String expenseType;
	private String description;
	private String disbursementCode;
	private String voyage;
	private String port;
	private String portsequence;
	private String sectorname;
	private String pin;
	
	

	public String getSectorname() {
		return sectorname;
	}

	public void setSectorname(String sectorname) {
		this.sectorname = sectorname;
	}

	public String getPortsequence() {
		return portsequence;
	}

	public void setPortsequence(String portsequence) {
		this.portsequence = portsequence;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	

	public String getDisbursementCode() {
		return disbursementCode;
	}

	public void setDisbursementCode(String disbursementCode) {
		this.disbursementCode = disbursementCode;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	private String month;
	private String year;

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public double getActualTcAmount() {
		return actualTcAmount;
	}

	public void setActualTcAmount(double actualTcAmount) {
		this.actualTcAmount = actualTcAmount;
	}

	public double getActualBcAmount() {
		return actualBcAmount;
	}

	public void setActualBcAmount(double actualBcAmount) {
		this.actualBcAmount = actualBcAmount;
	}

	public String getExpenseType() {
		return expenseType;
	}

	public void setExpenseType(String expenseType) {
		this.expenseType = expenseType;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	private String submittedDate;
	private String agentClaim;
	private String claimId;
	private String claimReason;
	private String natureOfExpenses;
	private double tcAmount;
	private double bcAmount;
	private String vesselName;
	private String voyageCode;
	private String mdaNo;
	private String createdDate;
	private String msa;
	private String companyCode;
	private String invoiceNumber;
	private String invoiceNo;

	public String getSubmittedDate() {
		return submittedDate;
	}

	public void setSubmittedDate(String submittedDate) {
		this.submittedDate = submittedDate;
	}

	public String getAgentClaim() {
		return agentClaim;
	}

	public void setAgentClaim(String agentClaim) {
		this.agentClaim = agentClaim;
	}

	public String getClaimId() {
		return claimId;
	}

	public void setClaimId(String claimId) {
		this.claimId = claimId;
	}

	public String getClaimReason() {
		return claimReason;
	}

	public void setClaimReason(String claimReason) {
		this.claimReason = claimReason;
	}

	public String getNatureOfExpenses() {
		return natureOfExpenses;
	}

	public void setNatureOfExpenses(String natureOfExpenses) {
		this.natureOfExpenses = natureOfExpenses;
	}

	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public String getMdaNo() {
		return mdaNo;
	}

	public void setMdaNo(String mdaNo) {
		this.mdaNo = mdaNo;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getMsa() {
		return msa;
	}

	public void setMsa(String msa) {
		this.msa = msa;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getPin() {
		return pin;
	}

	public void setPin(String pin) {
		this.pin = pin;
	}

}
