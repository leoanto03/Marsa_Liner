package com.feedertech.operations.vesselreport.mosbudget;

import java.math.BigDecimal;
import java.sql.Date;

public class MosBudgetDetail {

	private int financialYear;
	private String quarter;
	private Date budgetMonth;
	private String service;
	private String cycle;
	private String sourceVoyage;
	private String reportVoyage;
	private BigDecimal budgetTeu;
	private BigDecimal budgetRevenue;
	private BigDecimal budgetCost;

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

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getCycle() {
		return cycle;
	}

	public void setCycle(String cycle) {
		this.cycle = cycle;
	}

	public String getSourceVoyage() {
		return sourceVoyage;
	}

	public void setSourceVoyage(String sourceVoyage) {
		this.sourceVoyage = sourceVoyage;
	}

	public String getReportVoyage() {
		return reportVoyage;
	}

	public void setReportVoyage(String reportVoyage) {
		this.reportVoyage = reportVoyage;
	}

	public BigDecimal getBudgetTeu() {
		return budgetTeu;
	}

	public void setBudgetTeu(BigDecimal budgetTeu) {
		this.budgetTeu = budgetTeu;
	}

	public BigDecimal getBudgetRevenue() {
		return budgetRevenue;
	}

	public void setBudgetRevenue(BigDecimal budgetRevenue) {
		this.budgetRevenue = budgetRevenue;
	}

	public BigDecimal getBudgetCost() {
		return budgetCost;
	}

	public void setBudgetCost(BigDecimal budgetCost) {
		this.budgetCost = budgetCost;
	}
}
