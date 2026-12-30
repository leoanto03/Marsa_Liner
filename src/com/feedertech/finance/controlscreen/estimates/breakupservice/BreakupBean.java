package com.feedertech.finance.controlscreen.estimates.breakupservice;

public class BreakupBean {
	
	private String voyageId;
	private String portCode;
	private Integer portSeq;
	private String chargeType;
	private double bcAmount;
	private double tcAmount;
	private double exchangeRate;
	private double tax;
	private String userId;
	private String accountHeadCode;
	
	public BreakupBean(String voyageId, String portCode, Integer portSeq, String chargeType, double bcAmount, double tcAmount, double exchangeRate, String accountHeadCode, String userId) {
		this.voyageId = voyageId;
		this.portCode = portCode;
		this.portSeq = portSeq;
		this.chargeType = chargeType;
		this.bcAmount = bcAmount;
		this.tcAmount = tcAmount;
		this.exchangeRate = exchangeRate;
		this.accountHeadCode = accountHeadCode;
		this.userId = userId;
	}
	
	public String getVoyageId() {
		return voyageId;
	}
	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}
	public String getPortCode() {
		return portCode;
	}
	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	public Integer getPortSeq() {
		return portSeq;
	}
	public void setPortSeq(Integer portSeq) {
		this.portSeq = portSeq;
	}
	public String getChargeType() {
		return chargeType;
	}
	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}
	public double getBcAmount() {
		return bcAmount;
	}
	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}
	public double getTcAmount() {
		return tcAmount;
	}
	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public double getTax() {
		return tax;
	}
	public void setTax(double tax) {
		this.tax = tax;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getAccountHeadCode() {
		return accountHeadCode;
	}
	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

}
