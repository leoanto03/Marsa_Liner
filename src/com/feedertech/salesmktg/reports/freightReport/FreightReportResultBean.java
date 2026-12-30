package com.feedertech.salesmktg.reports.freightReport;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.dashboardscreen.ChartBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;
import com.feedertech.salesmktg.reports.quotvsgenTariffReport.QuotVSGenTariffBean;

public class FreightReportResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<FreightReportBean> lFreightReportBean;
	private List<CustomerTariffReportBean> lCustomerTariffReportBean;
	private List ldata;
	private List<QuotVSGenTariffBean> lQuotVSGenTariffBean;

	private List<ReportHeaderBean> headerList;
	private ChartBean chartBean;
	
	
	public List<QuotVSGenTariffBean> getlQuotVSGenTariffBean() {
		return lQuotVSGenTariffBean;
	}

	public void setlQuotVSGenTariffBean(List<QuotVSGenTariffBean> lQuotVSGenTariffBean) {
		this.lQuotVSGenTariffBean = lQuotVSGenTariffBean;
	}

	/**
	 * @return the lFreightReportBean
	 */
	public List<FreightReportBean> getlFreightReportBean() {
		return lFreightReportBean;
	}

	/**
	 * @return the ldata
	 */
	public List getLdata() {
		return ldata;
	}

	/**
	 * @param lFreightReportBean
	 *            the lFreightReportBean to set
	 */
	public void setlFreightReportBean(List<FreightReportBean> lFreightReportBean) {
		this.lFreightReportBean = lFreightReportBean;
	}

	/**
	 * @param ldata
	 *            the ldata to set
	 */
	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

	/**
	 * @return the headerList
	 */
	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	/**
	 * @param headerList
	 *            the headerList to set
	 */
	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	public List<CustomerTariffReportBean> getlCustomerTariffReportBean() {
		return lCustomerTariffReportBean;
	}

	public void setlCustomerTariffReportBean(List<CustomerTariffReportBean> lCustomerTariffReportBean) {
		this.lCustomerTariffReportBean = lCustomerTariffReportBean;
	}

	public ChartBean getChartBean() {
		return chartBean;
	}

	public void setChartBean(ChartBean chartBean) {
		this.chartBean = chartBean;
	}

}
