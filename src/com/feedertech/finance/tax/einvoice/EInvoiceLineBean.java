package com.feedertech.finance.tax.einvoice;

import java.math.BigDecimal;

/** One charge line of a document with its VAT, header and party details. */
public class EInvoiceLineBean {

	private String docSource;

	private String erpNo;

	private String docNo;

	private String docDate;

	private String dueDate;

	private String currency;

	private BigDecimal exchangeRate;

	private String profileCode;

	private String partyCode;

	private String customerName;

	private String customerTrn;

	private String partyName;

	private String partyAddress;

	private String partyCountry;

	private String partyVatNo;

	private String partyTin;

	private String partyCity;

	private String partyState;

	private String partyBankAccount;

	private String partyArea;

	private String remarks;

	private String precedingNo;

	private String precedingDate;

	private boolean verified;

	private int lineNo;

	private String headName;

	private String lineText;

	private BigDecimal lineAmount;

	private String vatAccount;

	private BigDecimal vatAmount;

	/** Total on the document header; supplier invoices only. */
	private BigDecimal headerTotal;

	public String getDocSource() {
		return docSource;
	}

	public void setDocSource(String docSource) {
		this.docSource = docSource;
	}

	public String getErpNo() {
		return erpNo;
	}

	public void setErpNo(String erpNo) {
		this.erpNo = erpNo;
	}

	public String getDocNo() {
		return docNo;
	}

	public void setDocNo(String docNo) {
		this.docNo = docNo;
	}

	public String getDocDate() {
		return docDate;
	}

	public void setDocDate(String docDate) {
		this.docDate = docDate;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public BigDecimal getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(BigDecimal exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public String getProfileCode() {
		return profileCode;
	}

	public void setProfileCode(String profileCode) {
		this.profileCode = profileCode;
	}

	public String getPartyCode() {
		return partyCode;
	}

	public void setPartyCode(String partyCode) {
		this.partyCode = partyCode;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerTrn() {
		return customerTrn;
	}

	public void setCustomerTrn(String customerTrn) {
		this.customerTrn = customerTrn;
	}

	public String getPartyName() {
		return partyName;
	}

	public void setPartyName(String partyName) {
		this.partyName = partyName;
	}

	public String getPartyAddress() {
		return partyAddress;
	}

	public void setPartyAddress(String partyAddress) {
		this.partyAddress = partyAddress;
	}

	public String getPartyCountry() {
		return partyCountry;
	}

	public void setPartyCountry(String partyCountry) {
		this.partyCountry = partyCountry;
	}

	public String getPartyVatNo() {
		return partyVatNo;
	}

	public void setPartyVatNo(String partyVatNo) {
		this.partyVatNo = partyVatNo;
	}

	public String getPartyTin() {
		return partyTin;
	}

	public void setPartyTin(String partyTin) {
		this.partyTin = partyTin;
	}

	public String getPartyCity() {
		return partyCity;
	}

	public void setPartyCity(String partyCity) {
		this.partyCity = partyCity;
	}

	public String getPartyState() {
		return partyState;
	}

	public void setPartyState(String partyState) {
		this.partyState = partyState;
	}

	public String getPartyBankAccount() {
		return partyBankAccount;
	}

	public void setPartyBankAccount(String partyBankAccount) {
		this.partyBankAccount = partyBankAccount;
	}

	public String getPartyArea() {
		return partyArea;
	}

	public void setPartyArea(String partyArea) {
		this.partyArea = partyArea;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getPrecedingNo() {
		return precedingNo;
	}

	public void setPrecedingNo(String precedingNo) {
		this.precedingNo = precedingNo;
	}

	public String getPrecedingDate() {
		return precedingDate;
	}

	public void setPrecedingDate(String precedingDate) {
		this.precedingDate = precedingDate;
	}

	public boolean isVerified() {
		return verified;
	}

	public void setVerified(boolean verified) {
		this.verified = verified;
	}

	public int getLineNo() {
		return lineNo;
	}

	public void setLineNo(int lineNo) {
		this.lineNo = lineNo;
	}

	public String getHeadName() {
		return headName;
	}

	public void setHeadName(String headName) {
		this.headName = headName;
	}

	public String getLineText() {
		return lineText;
	}

	public void setLineText(String lineText) {
		this.lineText = lineText;
	}

	public BigDecimal getLineAmount() {
		return lineAmount;
	}

	public void setLineAmount(BigDecimal lineAmount) {
		this.lineAmount = lineAmount;
	}

	public String getVatAccount() {
		return vatAccount;
	}

	public void setVatAccount(String vatAccount) {
		this.vatAccount = vatAccount;
	}

	public BigDecimal getVatAmount() {
		return vatAmount;
	}

	public void setVatAmount(BigDecimal vatAmount) {
		this.vatAmount = vatAmount;
	}

	public BigDecimal getHeaderTotal() {
		return headerTotal;
	}

	public void setHeaderTotal(BigDecimal headerTotal) {
		this.headerTotal = headerTotal;
	}
}
