package com.feedertech.danaos.danaospurchaseinvoice;

public class MigratedDanaosPinBean {
	private String subGrpCode;
	private String subGrpName;
	private String accCode;
	private String accName;
	private String shtDet;
	private String currency;
	private Double amt;
	private Double amtUSD;
	private Double rate;
	private String vessel;
	private String voyage;
	private String service;
	private Double totalAmt;
	private Double totalAmtUSD;

	public Double getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(Double totalAmt) {
		this.totalAmt = totalAmt;
	}

	public Double getTotalAmtUSD() {
		return totalAmtUSD;
	}

	public void setTotalAmtUSD(Double totalAmtUSD) {
		this.totalAmtUSD = totalAmtUSD;
	}

	public String getSubGrpCode() {
		return subGrpCode;
	}

	public void setSubGrpCode(String subGrpCode) {
		this.subGrpCode = subGrpCode;
	}

	public String getSubGrpName() {
		return subGrpName;
	}

	public void setSubGrpName(String subGrpName) {
		this.subGrpName = subGrpName;
	}

	public String getAccCode() {
		return accCode;
	}

	public void setAccCode(String accCode) {
		this.accCode = accCode;
	}

	public String getAccName() {
		return accName;
	}

	public void setAccName(String accName) {
		this.accName = accName;
	}

	public String getShtDet() {
		return shtDet;
	}

	public void setShtDet(String shtDet) {
		this.shtDet = shtDet;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Double getAmt() {
		return amt;
	}

	public void setAmt(Double amt) {
		this.amt = amt;
	}

	public Double getAmtUSD() {
		return amtUSD;
	}

	public void setAmtUSD(Double amtUSD) {
		this.amtUSD = amtUSD;
	}

	public Double getRate() {
		return rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

}
