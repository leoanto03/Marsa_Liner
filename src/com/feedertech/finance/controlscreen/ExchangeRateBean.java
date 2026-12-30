package com.feedertech.finance.controlscreen;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "EXCHANGE_RATE_TABLE", formCode = "F0008")

public class ExchangeRateBean {

	private String exchangeRateCode;
	private String currencyCode;
	private String currencyName;
	private String exchangeRateValue;
	private String exchangeRateDate;
	private String exchangeDate;
	private String sourceDate;
	private String copyDate;
	
	private String bookcurrency;
	private String erid;
	private String createddt;

	private String id;
	private String text;

	private boolean isEdit;

	@AuditLoggable(fieldName = "ER_ID", displayName = "exchangeRateCode")

	public String getExchangeRateCode() {
		return exchangeRateCode;
	}

	public void setExchangeRateCode(String exchangeRateCode) {
		this.exchangeRateCode = exchangeRateCode;
	}

	@AuditLoggable(fieldName = "currency", displayName = "Currency")

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	//@AuditLoggable(fieldName = "currency", displayName = "Currency")

	public String getCurrencyName() {
		return currencyName;
	}

	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}

	@AuditLoggable(fieldName = "value", displayName = "Value")

	public String getExchangeRateValue() {
		return exchangeRateValue;
	}

	public void setExchangeRateValue(String exchangeRateValue) {
		this.exchangeRateValue = exchangeRateValue;
	}

	@AuditLoggable(fieldName = "ex_date", displayName = " Ex. Rate Date ")

	public String getExchangeRateDate() {
		return exchangeRateDate;
	}

	public void setExchangeRateDate(String exchangeRateDate) {
		this.exchangeRateDate = exchangeRateDate;
	}

	public String getCopyDate() {
		return copyDate;
	}

	public void setCopyDate(String copyDate) {
		this.copyDate = copyDate;
	}

	public String getSourceDate() {
		return sourceDate;
	}

	public void setSourceDate(String sourceDate) {
		this.sourceDate = sourceDate;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getExchangeDate() {
		return exchangeDate;
	}

	public void setExchangDate(String exchangeDate) {
		this.exchangeDate = exchangeDate;
	}

	public String getBookcurrency() {
		return bookcurrency;
	}

	public void setBookcurrency(String bookcurrency) {
		this.bookcurrency = bookcurrency;
	}

	public String getCreateddt() {
		return createddt;
	}

	public void setCreateddt(String createddt) {
		this.createddt = createddt;
	}

	public String getErid() {
		return erid;
	}

	public void setErid(String erid) {
		this.erid = erid;
	}

}