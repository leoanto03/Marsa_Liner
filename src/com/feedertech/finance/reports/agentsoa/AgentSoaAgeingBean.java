package com.feedertech.finance.reports.agentsoa;

import java.io.Serializable;

/**
 * Agent SOA : the ageing bucket footer of a Statement Of Account popup.
 *
 * <p>Same buckets and same boundaries on both sides - the payer chain
 * (recagw_soa_consolidated_popup) and the supplier chain
 * (get_payable_consolidated_popup_temp) split on identical day ranges.</p>
 *
 * <p>The existing functions expose these through legacy column names whose
 * labels no longer match what they hold - days0to15 actually carries the 0-7
 * bucket, days16to30 carries 8-15, and so on down the list. The Agent SOA
 * wrapper functions return honestly named columns instead, so these fields
 * say what they mean.</p>
 */
@SuppressWarnings("serial")
public class AgentSoaAgeingBean implements Serializable {

	private double days0to7;

	private double days8to15;

	private double days16to30;

	private double days31to60;

	private double days61to90;

	private double days91to120;

	private double days121to150;

	private double above150;

	private double unAdjusted;

	private double totalAmount;

	public double getDays0to7() {
		return days0to7;
	}

	public void setDays0to7(double days0to7) {
		this.days0to7 = days0to7;
	}

	public double getDays8to15() {
		return days8to15;
	}

	public void setDays8to15(double days8to15) {
		this.days8to15 = days8to15;
	}

	public double getDays16to30() {
		return days16to30;
	}

	public void setDays16to30(double days16to30) {
		this.days16to30 = days16to30;
	}

	public double getDays31to60() {
		return days31to60;
	}

	public void setDays31to60(double days31to60) {
		this.days31to60 = days31to60;
	}

	public double getDays61to90() {
		return days61to90;
	}

	public void setDays61to90(double days61to90) {
		this.days61to90 = days61to90;
	}

	public double getDays91to120() {
		return days91to120;
	}

	public void setDays91to120(double days91to120) {
		this.days91to120 = days91to120;
	}

	public double getDays121to150() {
		return days121to150;
	}

	public void setDays121to150(double days121to150) {
		this.days121to150 = days121to150;
	}

	public double getAbove150() {
		return above150;
	}

	public void setAbove150(double above150) {
		this.above150 = above150;
	}

	public double getUnAdjusted() {
		return unAdjusted;
	}

	public void setUnAdjusted(double unAdjusted) {
		this.unAdjusted = unAdjusted;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
}
