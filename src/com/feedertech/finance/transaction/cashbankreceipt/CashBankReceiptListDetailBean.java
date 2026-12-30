package com.feedertech.finance.transaction.cashbankreceipt;

public class CashBankReceiptListDetailBean {

	private int type;
	private String acctName;
	private String shortDetail;
	private String currency;
	private double exgRate;
	private double bcamount;
	private double tcamount;
	private String voyage;
	private String vessel;
	private String service;
	private String subGroupCode;

	public int getType() {
		return type;
	}

	public String getAcctName() {
		return acctName;
	}

	public String getShortDetail() {
		return shortDetail;
	}

	public String getCurrency() {
		return currency;
	}

	public double getExgRate() {
		return exgRate;
	}

	public double getBcamount() {
		return bcamount;
	}

	public double getTcamount() {
		return tcamount;
	}

	public String getVoyage() {
		return voyage;
	}

	public String getVessel() {
		return vessel;
	}

	public String getService() {
		return service;
	}

	public void setType(int type) {
		this.type = type;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public void setShortDetail(String shortDetail) {
		this.shortDetail = shortDetail;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public void setExgRate(double exgRate) {
		this.exgRate = exgRate;
	}

	public void setBcamount(double bcamount) {
		this.bcamount = bcamount;
	}

	public void setTcamount(double tcamount) {
		this.tcamount = tcamount;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getSubGroupCode() {
		return subGroupCode;
	}

	public void setSubGroupCode(String subGroupCode) {
		this.subGroupCode = subGroupCode;
	}

}