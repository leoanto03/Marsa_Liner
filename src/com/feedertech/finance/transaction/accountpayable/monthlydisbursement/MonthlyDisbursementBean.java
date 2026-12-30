package com.feedertech.finance.transaction.accountpayable.monthlydisbursement;

import java.io.Serializable;
import java.util.List;

public class MonthlyDisbursementBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private String disbursementNo;
	private String vendorCode;
	private String vendorName;
	private String fromDate;
	private String toDate;
	private double debitLocal;
	private double debitUsd;
	private double creditLocal;
	private double creditUsd;
	private double openingBalance;
	private List<MonthlyDisbursementBean> monthlyDisbursementBeanList;

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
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

	public double getDebitLocal() {
		return debitLocal;
	}

	public void setDebitLocal(double debitLocal) {
		this.debitLocal = debitLocal;
	}

	public double getDebitUsd() {
		return debitUsd;
	}

	public void setDebitUsd(double debitUsd) {
		this.debitUsd = debitUsd;
	}

	public double getCreditLocal() {
		return creditLocal;
	}

	public void setCreditLocal(double creditLocal) {
		this.creditLocal = creditLocal;
	}

	public double getCreditUsd() {
		return creditUsd;
	}

	public void setCreditUsd(double creditUsd) {
		this.creditUsd = creditUsd;
	}

	public double getOpeningBalance() {
		return openingBalance;
	}

	public void setOpeningBalance(double openingBalance) {
		this.openingBalance = openingBalance;
	}

	public String getDisbursementNo() {
		return disbursementNo;
	}

	public void setDisbursementNo(String disbursementNo) {
		this.disbursementNo = disbursementNo;
	}

	public List<MonthlyDisbursementBean> getMonthlyDisbursementBeanList() {
		return monthlyDisbursementBeanList;
	}

	public void setMonthlyDisbursementBeanList(List<MonthlyDisbursementBean> monthlyDisbursementBeanList) {
		this.monthlyDisbursementBeanList = monthlyDisbursementBeanList;
	}

}
