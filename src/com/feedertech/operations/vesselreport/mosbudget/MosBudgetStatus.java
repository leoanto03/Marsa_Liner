package com.feedertech.operations.vesselreport.mosbudget;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class MosBudgetStatus {

	private int budgetUploadId;
	/** OPERATION or ADMIN. */
	private String uploadType;
	/** Currency of the uploaded amounts (admin uploads); null for operation uploads. */
	private String currencyCode;
	/** Quarters this upload currently supplies, e.g. "Q1,Q2,Q4" when a later Q3 upload replaced its Q3. */
	private String coveredQuarters;
	private String uploadedFileName;
	private boolean fileStored;
	private int financialYear;
	private String quarter;
	private Timestamp uploadedAt;
	private String uploadedBy;
	private int rowCount;
	private BigDecimal budgetTeu;
	private BigDecimal budgetRevenue;
	private BigDecimal budgetCost;

	public int getBudgetUploadId() {
		return budgetUploadId;
	}

	public void setBudgetUploadId(int budgetUploadId) {
		this.budgetUploadId = budgetUploadId;
	}

	public String getUploadType() {
		return uploadType;
	}

	public void setUploadType(String uploadType) {
		this.uploadType = uploadType;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public String getCoveredQuarters() {
		return coveredQuarters;
	}

	public void setCoveredQuarters(String coveredQuarters) {
		this.coveredQuarters = coveredQuarters;
	}

	public String getUploadedFileName() {
		return uploadedFileName;
	}

	public void setUploadedFileName(String uploadedFileName) {
		this.uploadedFileName = uploadedFileName;
	}

	public boolean isFileStored() {
		return fileStored;
	}

	public void setFileStored(boolean fileStored) {
		this.fileStored = fileStored;
	}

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

	public Timestamp getUploadedAt() {
		return uploadedAt;
	}

	public void setUploadedAt(Timestamp uploadedAt) {
		this.uploadedAt = uploadedAt;
	}

	public String getUploadedBy() {
		return uploadedBy;
	}

	public void setUploadedBy(String uploadedBy) {
		this.uploadedBy = uploadedBy;
	}

	public int getRowCount() {
		return rowCount;
	}

	public void setRowCount(int rowCount) {
		this.rowCount = rowCount;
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
