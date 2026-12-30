package com.feedertech.operations.vesselreport.weeklyperformance;

import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;

public class WprProvisionsBean extends LoadingSummaryBean {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String week;
	private String subDate;
	private int mty20;
	private int mty40;
	private int ld20;
	private int ld40;
	private int rf20sc;
	private int rf40sc;
	private int imco20sc;
	private int imco40sc;
	private double provisionAmount;
	private String billingRemarks;
	private String companyCode;

	public String getWeek() {
		return week;
	}

	public void setWeek(String week) {
		this.week = week;
	}

	public String getSubDate() {
		return subDate;
	}

	public void setSubDate(String subDate) {
		this.subDate = subDate;
	}

	public int getMty20() {
		return mty20;
	}

	public void setMty20(int mty20) {
		this.mty20 = mty20;
	}

	public int getMty40() {
		return mty40;
	}

	public void setMty40(int mty40) {
		this.mty40 = mty40;
	}

	public int getLd20() {
		return ld20;
	}

	public void setLd20(int ld20) {
		this.ld20 = ld20;
	}

	public int getLd40() {
		return ld40;
	}

	public void setLd40(int ld40) {
		this.ld40 = ld40;
	}

	public int getRf20sc() {
		return rf20sc;
	}

	public void setRf20sc(int rf20sc) {
		this.rf20sc = rf20sc;
	}

	public int getRf40sc() {
		return rf40sc;
	}

	public void setRf40sc(int rf40sc) {
		this.rf40sc = rf40sc;
	}

	public int getImco20sc() {
		return imco20sc;
	}

	public void setImco20sc(int imco20sc) {
		this.imco20sc = imco20sc;
	}

	public int getImco40sc() {
		return imco40sc;
	}

	public void setImco40sc(int imco40sc) {
		this.imco40sc = imco40sc;
	}

	public double getProvisionAmount() {
		return provisionAmount;
	}

	public void setProvisionAmount(double provisionAmount) {
		this.provisionAmount = provisionAmount;
	}

	public String getBillingRemarks() {
		return billingRemarks;
	}

	public void setBillingRemarks(String billingRemarks) {
		this.billingRemarks = billingRemarks;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

}
