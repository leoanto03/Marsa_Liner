package com.feedertech.salesmktg.reports.pricing;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PricingReportResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<PricingReportBean> lPricingReportBean;
	private List<PricingReportBean> dfpolpod;
	
	public List<PricingReportBean> getDfpolpod() {
		return dfpolpod;
	}

	public void setDfpolpod(List<PricingReportBean> dfpolpod) {
		this.dfpolpod = dfpolpod;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	private List ldata;

	public List<PricingReportBean> getlPricingReportBean() {
		return lPricingReportBean;
	}

	public void setlPricingReportBean(List<PricingReportBean> lPricingReportBean) {
		this.lPricingReportBean = lPricingReportBean;
	}

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

}
