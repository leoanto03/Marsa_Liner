package com.feedertech.finance.transaction.approvals.interestCalculation;

public class InterestCalculationBean {

	private String loanCode;
	private String companyCode;
	private String narration;
	private String fromDate;
	private String toDate;
	private double outStandingAmount;
	private double interestPercentage;
	private int dayCount;
	private double interestAmount;
	
	private int interestCalculationId;
	private String debitCode;
	private String creditCode;
	private String currencyCode;
	private double exchangeRate;
	private String isApproved;
	private String companyName;
	
	
	public String getLoanCode() {
		return loanCode;
	}
	public void setLoanCode(String loanCode) {
		this.loanCode = loanCode;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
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
	public double getOutStandingAmount() {
		return outStandingAmount;
	}
	public void setOutStandingAmount(double outStandingAmount) {
		this.outStandingAmount = outStandingAmount;
	}
	public double getInterestPercentage() {
		return interestPercentage;
	}
	public void setInterestPercentage(double interestPercentage) {
		this.interestPercentage = interestPercentage;
	}
	public int getDayCount() {
		return dayCount;
	}
	public void setDayCount(int dayCount) {
		this.dayCount = dayCount;
	}
	public double getInterestAmount() {
		return interestAmount;
	}
	public void setInterestAmount(double interestAmount) {
		this.interestAmount = interestAmount;
	}
	public int getInterestCalculationId() {
		return interestCalculationId;
	}
	public void setInterestCalculationId(int interestCalculationId) {
		this.interestCalculationId = interestCalculationId;
	}
	public String getDebitCode() {
		return debitCode;
	}
	public void setDebitCode(String debitCode) {
		this.debitCode = debitCode;
	}
	public String getCreditCode() {
		return creditCode;
	}
	public void setCreditCode(String creditCode) {
		this.creditCode = creditCode;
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
	public String getIsApproved() {
		return isApproved;
	}
	public void setIsApproved(String isApproved) {
		this.isApproved = isApproved;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	
	
	
}
