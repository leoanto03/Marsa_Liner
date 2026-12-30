package com.feedertech.operations.vesselreport.mosbudget;

import java.util.ArrayList;
import java.util.List;

/**
 * Figures for the Budget vs Actual charts on the MOS Budget screen; the same numbers as the Excel export.
 * {@code months} and {@code quarters} are empty when the financial year has no active upload.
 */
public class MosBudgetChartData {

	private int financialYear;
	/** Quarters with an operation budget upload. */
	private List<String> uploadedQuarters = new ArrayList<String>();
	/** Quarters with an admin cost upload. */
	private List<String> adminQuarters = new ArrayList<String>();
	/** First and last month (1-12) of the year to date (see {@link #notStarted}). */
	private int periodFromMonth;
	private int periodToMonth;
	/** True when no uploaded month has started yet: the year to date then shows the whole uploaded budget period. */
	private boolean notStarted;

	public boolean isNotStarted() {
		return notStarted;
	}

	public void setNotStarted(boolean notStarted) {
		this.notStarted = notStarted;
	}
	private List<MosBudgetChartPoint> months = new ArrayList<MosBudgetChartPoint>();
	private List<MosBudgetChartPoint> quarters = new ArrayList<MosBudgetChartPoint>();
	private MosBudgetChartPoint yearToDate;

	public int getFinancialYear() {
		return financialYear;
	}

	public void setFinancialYear(int financialYear) {
		this.financialYear = financialYear;
	}

	public List<String> getUploadedQuarters() {
		return uploadedQuarters;
	}

	public void setUploadedQuarters(List<String> uploadedQuarters) {
		this.uploadedQuarters = uploadedQuarters;
	}

	public List<String> getAdminQuarters() {
		return adminQuarters;
	}

	public void setAdminQuarters(List<String> adminQuarters) {
		this.adminQuarters = adminQuarters;
	}

	public int getPeriodFromMonth() {
		return periodFromMonth;
	}

	public void setPeriodFromMonth(int periodFromMonth) {
		this.periodFromMonth = periodFromMonth;
	}

	public int getPeriodToMonth() {
		return periodToMonth;
	}

	public void setPeriodToMonth(int periodToMonth) {
		this.periodToMonth = periodToMonth;
	}

	public List<MosBudgetChartPoint> getMonths() {
		return months;
	}

	public void setMonths(List<MosBudgetChartPoint> months) {
		this.months = months;
	}

	public List<MosBudgetChartPoint> getQuarters() {
		return quarters;
	}

	public void setQuarters(List<MosBudgetChartPoint> quarters) {
		this.quarters = quarters;
	}

	public MosBudgetChartPoint getYearToDate() {
		return yearToDate;
	}

	public void setYearToDate(MosBudgetChartPoint yearToDate) {
		this.yearToDate = yearToDate;
	}
}
