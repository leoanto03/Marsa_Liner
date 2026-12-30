package com.feedertech.common.model;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class QuantityRateReportResultBean extends BasicResultBean implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<QuantityRateReportBean> lQuantityRateReportBean;
	private QuantityRateReportBean bean;
	private List<ReportHeaderBean> headerList;

	public List<QuantityRateReportBean> getlQuantityRateReportBean() {
		return lQuantityRateReportBean;
	}

	public void setlQuantityRateReportBean(List<QuantityRateReportBean> lQuantityRateReportBean) {
		this.lQuantityRateReportBean = lQuantityRateReportBean;
	}

	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	public QuantityRateReportBean getBean() {
		return bean;
	}

	public void setBean(QuantityRateReportBean bean) {
		this.bean = bean;
	}

}
