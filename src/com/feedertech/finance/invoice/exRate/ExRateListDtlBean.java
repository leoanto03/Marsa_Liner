package com.feedertech.finance.invoice.exRate;

import java.util.List;

public class ExRateListDtlBean {

	private String acchead;
	private String shortDetail;
	private double tcAmount;
	private double bcAmount;
	private List<ExRateListBean> lExRateListBean;

	public List<ExRateListBean> getlExRateListBean() {
		return lExRateListBean;
	}

	public void setlExRateListBean(List<ExRateListBean> lExRateListBean) {
		this.lExRateListBean = lExRateListBean;
	}

	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	public String getAcchead() {
		return acchead;
	}

	public void setAcchead(String acchead) {
		this.acchead = acchead;
	}

	public String getShortDetail() {
		return shortDetail;
	}

	public void setShortDetail(String shortDetail) {
		this.shortDetail = shortDetail;
	}

	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

}
