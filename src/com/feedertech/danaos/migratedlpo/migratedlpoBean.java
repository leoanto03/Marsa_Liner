package com.feedertech.danaos.migratedlpo;

import java.util.List;

public class migratedlpoBean {
	// FOr List
	private String lpoNo;
	private String lpoDate;
	private String supplierName;
	private String description;

	// for bean
	private String currency;
	private String exchangeRate;
	private String amount;
	private String amountUsd;
	private String companyDescription;
	private String supplier;
	private String company;
	private String currencyFrm;
	private String currencyTo;
	private Double totAmt;
	private Double totAmtUsd;

	private List<MigratesLpoDetailBean> migratesLpoDetailBean;

	// private String supplier;

	public String getCurrencyFrm() {
		return currencyFrm;
	}

	public void setCurrencyFrm(String currencyFrm) {
		this.currencyFrm = currencyFrm;
	}

	public String getCurrencyTo() {
		return currencyTo;
	}

	public void setCurrencyTo(String currencyTo) {
		this.currencyTo = currencyTo;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getAmountUsd() {
		return amountUsd;
	}

	public void setAmountUsd(String amountUsd) {
		this.amountUsd = amountUsd;
	}

	public String getCompanyDescription() {
		return companyDescription;
	}

	public void setCompanyDescription(String companyDescription) {
		this.companyDescription = companyDescription;
	}

	public String getLpoNo() {
		return lpoNo;
	}

	public void setLpoNo(String lpoNo) {
		this.lpoNo = lpoNo;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getLpoDate() {
		return lpoDate;
	}

	public void setLpoDate(String lpoDate) {
		this.lpoDate = lpoDate;
	}

	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public List<MigratesLpoDetailBean> getMigratesLpoDetailBean() {
		return migratesLpoDetailBean;
	}

	public void setMigratesLpoDetailBean(List<MigratesLpoDetailBean> migratesLpoDetailBean) {
		this.migratesLpoDetailBean = migratesLpoDetailBean;
	}

	public Double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(Double totAmt) {
		this.totAmt = totAmt;
	}

	public Double getTotAmtUsd() {
		return totAmtUsd;
	}

	public void setTotAmtUsd(Double totAmtUsd) {
		this.totAmtUsd = totAmtUsd;
	}

}
