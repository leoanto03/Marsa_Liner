package com.feedertech.finance.controlscreen.currency;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "CURRENCY_MASTER", formCode = "F0009")
public class CurrencyBean {

	private String currencyCode;
	private String currencyName;
	private double currencyDefault;
	private double currencyFraction;

	private String isActive;
	private String bookCurrency;
	private double fromc;
	private double toc;

	@AuditLoggable(fieldName = "CURRENCY_CODE", displayName = "Currency Code")
	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	@AuditLoggable(fieldName = "CURRENCY_NAME", displayName = "Currency Name")
	public String getCurrencyName() {
		return currencyName;
	}

	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}

	public double getCurrencyDefault() {
		return currencyDefault;
	}

	public void setCurrencyDefault(double currencyDefault) {
		this.currencyDefault = currencyDefault;
	}

	@AuditLoggable(fieldName = "CURRENCY_FRACTION", displayName = "Currency Fraction")
	public double getCurrencyFraction() {
		return currencyFraction;
	}

	public void setCurrencyFraction(double currencyFraction) {
		this.currencyFraction = currencyFraction;
	}
	
	@AuditLoggable(fieldName = "CURRENCY_STATUS", displayName = " isActive")

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}
	
	@AuditLoggable(fieldName = "BOOK_CURRENCY", displayName = "bookCurrency")

	public String getBookCurrency() {
		return bookCurrency;
	}

	public void setBookCurrency(String bookCurrency) {
		this.bookCurrency = bookCurrency;
	}

	@AuditLoggable(fieldName = "CURRENCY_CONVER_FROM", displayName = "Currency Rate To Base Currency (From)")
	public double getFromc() {
		return fromc;
	}

	public void setFromc(double fromc) {
		this.fromc = fromc;
	}

	@AuditLoggable(fieldName = "CURRENCY_CONVER_TO", displayName = "Currency Rate To Base Currency (To)")
	public double getToc() {
		return toc;
	}

	public void setToc(double toc) {
		this.toc = toc;
	}

}