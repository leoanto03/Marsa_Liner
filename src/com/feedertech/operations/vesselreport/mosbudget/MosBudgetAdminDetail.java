package com.feedertech.operations.vesselreport.mosbudget;

import java.math.BigDecimal;
import java.sql.Date;

/** One admin cost budget line: a GL account's amount for one month, in the file's currency and in USD. */
public class MosBudgetAdminDetail {

	private int financialYear;
	private String quarter;
	private Date budgetMonth;
	private String accountCode;
	private String accountName;
	private BigDecimal amountOriginal;
	private BigDecimal amountUsd;

	public int getFinancialYear() {
		return financialYear;
	}

	public void setFinancialYear(int financialYear) {
		this.financialYear = financialYear;
	}

	public String getQuarter() {
		return quarter;
	}

	public void setQuarter(String quarter) {
		this.quarter = quarter;
	}

	public Date getBudgetMonth() {
		return budgetMonth;
	}

	public void setBudgetMonth(Date budgetMonth) {
		this.budgetMonth = budgetMonth;
	}

	public String getAccountCode() {
		return accountCode;
	}

	public void setAccountCode(String accountCode) {
		this.accountCode = accountCode;
	}

	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public BigDecimal getAmountOriginal() {
		return amountOriginal;
	}

	public void setAmountOriginal(BigDecimal amountOriginal) {
		this.amountOriginal = amountOriginal;
	}

	public BigDecimal getAmountUsd() {
		return amountUsd;
	}

	public void setAmountUsd(BigDecimal amountUsd) {
		this.amountUsd = amountUsd;
	}
}
