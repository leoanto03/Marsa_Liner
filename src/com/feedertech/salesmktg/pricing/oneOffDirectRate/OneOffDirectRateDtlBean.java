package com.feedertech.salesmktg.pricing.oneOffDirectRate;

import java.util.List;

public class OneOffDirectRateDtlBean {
	
	private double slotRate;
	private double ewri;
	private String rateType;
	private double baf;
	private double total;
	private List<OneOffDirectRateBean> lOneOffDirectRateBean;
	public double getSlotRate() {
		return slotRate;
	}
	public void setSlotRate(double slotRate) {
		this.slotRate = slotRate;
	}
	public double getEwri() {
		return ewri;
	}
	public void setEwri(double ewri) {
		this.ewri = ewri;
	}
	public String getRateType() {
		return rateType;
	}
	public void setRateType(String rateType) {
		this.rateType = rateType;
	}
	public double getBaf() {
		return baf;
	}
	public void setBaf(double baf) {
		this.baf = baf;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) {
		this.total = total;
	}
	
	private double conttypevalue;
	
	
	public double getConttypevalue() {
		return conttypevalue;
	}
	public void setConttypevalue(double conttypevalue) {
		this.conttypevalue = conttypevalue;
	}
	
	
	public List<OneOffDirectRateBean> getlOneOffDirectRateBean() {
		return lOneOffDirectRateBean;
	}
	public void setlOneOffDirectRateBean(List<OneOffDirectRateBean> lOneOffDirectRateBean) {
		this.lOneOffDirectRateBean = lOneOffDirectRateBean;
	}
	
	

}
