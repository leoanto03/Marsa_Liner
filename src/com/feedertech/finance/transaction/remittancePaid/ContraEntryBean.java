package com.feedertech.finance.transaction.remittancePaid;

public class ContraEntryBean {

	private String payerCode;
	private String payerName;
	private String contraNo;
	private String contraDate;
	
	// added for detail part
	
	private String invoiceNo;
	private double tcAmount;
	private double bcAmount;
	private double invoiceAmount;
	

	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	public String getContraNo() {
		return contraNo;
	}

	public void setContraNo(String contraNo) {
		this.contraNo = contraNo;
	}

	public String getContraDate() {
		return contraDate;
	}

	public void setContraDate(String contraDate) {
		this.contraDate = contraDate;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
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

	public double getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	
}