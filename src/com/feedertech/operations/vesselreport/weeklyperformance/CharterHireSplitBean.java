package com.feedertech.operations.vesselreport.weeklyperformance;

/**
 * One charter rate period behind a voyage's charter cost: the part of the voyage that falls in
 * the period, how many days that is, the daily rate, and the resulting amount - the
 * "33.53 days x 17,000 per day" line on the WPR view's Charter popup.
 */
public class CharterHireSplitBean {

	private String periodFrom;
	private String periodTo;
	private double days;
	private double rate;
	private double amount;

	public String getPeriodFrom() {
		return periodFrom;
	}

	public void setPeriodFrom(String periodFrom) {
		this.periodFrom = periodFrom;
	}

	public String getPeriodTo() {
		return periodTo;
	}

	public void setPeriodTo(String periodTo) {
		this.periodTo = periodTo;
	}

	public double getDays() {
		return days;
	}

	public void setDays(double days) {
		this.days = days;
	}

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}
}
