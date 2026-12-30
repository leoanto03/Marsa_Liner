package com.feedertech.salesmktg.fLSQuotesReport;

import java.util.List;

public class FLSQuotesReportBean {
	private String mlo;
	private String validTo;
	private String validFrom;
	private String pol;
	private String pod;
	private String mloName;
	private String teus;
	private String avgRate;
	private String d20Rate;
	private String d20Qty;
	private List<FLSQuotesReportBean> details;
	private String totalAvg;

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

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

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getTeus() {
		return teus;
	}

	public void setTeus(String teus) {
		this.teus = teus;
	}

	public String getAvgRate() {
		return avgRate;
	}

	public void setAvgRate(String avgRate) {
		this.avgRate = avgRate;
	}

	public String getD20Rate() {
		return d20Rate;
	}

	public void setD20Rate(String d20Rate) {
		this.d20Rate = d20Rate;
	}

	public String getD20Qty() {
		return d20Qty;
	}

	public void setD20Qty(String d20Qty) {
		this.d20Qty = d20Qty;
	}

	public List<FLSQuotesReportBean> getDetails() {
		return details;
	}

	public void setDetails(List<FLSQuotesReportBean> details) {
		this.details = details;
	}

	public String getTotalAvg() {
		return totalAvg;
	}

	public void setTotalAvg(String totalAvg) {
		this.totalAvg = totalAvg;
	}

}
