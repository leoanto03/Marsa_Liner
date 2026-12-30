package com.feedertech.finance.transaction.cashflowledger;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "cashflowlegder", formCode = "F3582")
public class CashflowBean {

	private String id;
	private String text;
	private String date; 
	private String vendorCode; 
	private String expenseCode; 
	private double amountKsh;
	private double amountUsd; 
	private double exchangeRate; 
	private String paymode;
	private String checkNo;	
	private String legderDate;
	private int CashflowBeanId;
	private int rowId;	
	private String vendorName;	
	private String expenseName;	
	private String filePath;
	private String cashflowlegderCode;
	private String companyCode;
	private String currencyCode;
	private String voucherNo;
	
	public String getVoucherNo() {
		return voucherNo;
	}
	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}
	public String getCurrencyCode() {
		return currencyCode;
	}
	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getCashflowlegderCode() {
		return cashflowlegderCode;
	}
	public void setCashflowlegderCode(String cashflowlegderCode) {
		this.cashflowlegderCode = cashflowlegderCode;
	}
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	public String getVendorName() {
		return vendorName;
	}
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}
	public String getExpenseName() {
		return expenseName;
	}
	public void setExpenseName(String expenseName) {
		this.expenseName = expenseName;
	}
	public String getLegderDate() {
		return legderDate;
	}
	public void setLegderDate(String legderDate) {
		this.legderDate = legderDate;
	}
	public int getRowId() {
		return rowId;
	}
	public void setRowId(int rowId) {
		this.rowId = rowId;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	
	@AuditLoggable(fieldName = "supplier", displayName = "vendorCode")
	public String getVendorCode() {
		return vendorCode;
	}
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	
	@AuditLoggable(fieldName = "expense_type", displayName = "expenseCode")
	public String getExpenseCode() {
		return expenseCode;
	}
	public void setExpenseCode(String expenseCode) {
		this.expenseCode = expenseCode;
	}
	public String getPaymode() {
		return paymode;
	}
	
	@AuditLoggable(fieldName = "amt_ksh", displayName = "amountKsh")
	public double getAmountKsh() {
		return amountKsh;
	}
	public void setAmountKsh(double amountKsh) {
		this.amountKsh = amountKsh;
	}
	
	@AuditLoggable(fieldName = "amt_usd", displayName = "amountUsd")
	public double getAmountUsd() {
		return amountUsd;
	}
	public void setAmountUsd(double amountUsd) {
		this.amountUsd = amountUsd;
	}
	
	@AuditLoggable(fieldName = "exchange_rate", displayName = "exchangeRate")
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public void setPaymode(String paymode) {
		this.paymode = paymode;
	}
	public String getCheckNo() {
		return checkNo;
	}
	public void setCheckNo(String checkNo) {
		this.checkNo = checkNo;
	}
	public int getCashflowBeanId() {
		return CashflowBeanId;
	}
	public void setCashflowBeanId(int cashflowBeanId) {
		CashflowBeanId = cashflowBeanId;
	}
	
	
}
