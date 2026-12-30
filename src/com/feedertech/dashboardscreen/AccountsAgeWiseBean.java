package com.feedertech.dashboardscreen;

import java.math.BigDecimal;

public class AccountsAgeWiseBean {

	private String total;
	private BigDecimal below15days;
	private BigDecimal days30;
	private BigDecimal days45;
	private BigDecimal days90;
	private BigDecimal days180;
	private BigDecimal above180days;

	public String getTotal() {
		return total;
	}

	public void setTotal(String total) {
		this.total = total;
	}

	public BigDecimal getBelow15days() {
		return below15days;
	}

	public void setBelow15days(BigDecimal below15days) {
		this.below15days = below15days;
	}

	public BigDecimal getDays30() {
		return days30;
	}

	public void setDays30(BigDecimal days30) {
		this.days30 = days30;
	}

	public BigDecimal getDays45() {
		return days45;
	}

	public void setDays45(BigDecimal days45) {
		this.days45 = days45;
	}

	public BigDecimal getDays90() {
		return days90;
	}

	public void setDays90(BigDecimal days90) {
		this.days90 = days90;
	}

	public BigDecimal getDays180() {
		return days180;
	}

	public void setDays180(BigDecimal days180) {
		this.days180 = days180;
	}

	public BigDecimal getAbove180days() {
		return above180days;
	}

	public void setAbove180days(BigDecimal above180days) {
		this.above180days = above180days;
	}

}
