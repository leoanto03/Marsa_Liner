package com.feedertech.operations.transhipment.freighttaxtariff;

import java.util.List;

public class FreightTaxTariffBean {
	
	private String pol;
	private String pod;
	private String fromdate;
	private String todate;
	private String currency;
	private double rate;
	private String userId;
	private boolean success;
	private String rateControlCode;
	private List<FreightTaxTariffBean> lratecontrol;
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	public String getFromdate() {
		return fromdate;
	}
	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}
	public String getTodate() {
		return todate;
	}
	public void setTodate(String todate) {
		this.todate = todate;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getRateControlCode() {
		return rateControlCode;
	}
	public void setRateControlCode(String rateControlCode) {
		this.rateControlCode = rateControlCode;
	}
	public List<FreightTaxTariffBean> getLratecontrol() {
		return lratecontrol;
	}
	public void setLratecontrol(List<FreightTaxTariffBean> lratecontrol) {
		this.lratecontrol = lratecontrol;
	}
	public double getRate() {
		return rate;
	}
	public void setRate(double rate) {
		this.rate = rate;
	}

}
