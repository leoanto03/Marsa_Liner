package com.feedertech.finance.transaction.approvals.ownerExpense;

public class OwnerExpenseDtlBean {

	private String companyCode;
	private String invoiceNo;
	private String currencyCode;
	private String description;
	private double exchangeRate;
	private double tcAmount;
	private double bcAmount;
	private String vessel;
	private String vesselOwnerCode;
	
	private String companyName;
	private String vesselOwnerName;
	
	
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getCurrencyCode() {
		return currencyCode;
	}
	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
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
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public String getVesselOwnerCode() {
		return vesselOwnerCode;
	}
	public void setVesselOwnerCode(String vesselOwnerCode) {
		this.vesselOwnerCode = vesselOwnerCode;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getVesselOwnerName() {
		return vesselOwnerName;
	}
	public void setVesselOwnerName(String vesselOwnerName) {
		this.vesselOwnerName = vesselOwnerName;
	}
	
	
	
}
