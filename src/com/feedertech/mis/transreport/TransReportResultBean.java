package com.feedertech.mis.transreport;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class TransReportResultBean extends BasicResultBean {

	public List<TransReportBean> lTransReportBean;
	private List<ReportHeaderBean> headerList;
	private TransReportBean bTransReportBean;

	/**
	 * @return the lTransReportBean
	 */
	public List<TransReportBean> getlTransReportBean() {
		return lTransReportBean;
	}

	/**
	 * @param lTransReportBean
	 *            the lTransReportBean to set
	 */
	public void setlTransReportBean(List<TransReportBean> lTransReportBean) {
		this.lTransReportBean = lTransReportBean;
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

	/**
	 * @return the bTransReportBean
	 */
	public TransReportBean getbTransReportBean() {
		return bTransReportBean;
	}

	/**
	 * @param bTransReportBean
	 *            the bTransReportBean to set
	 */
	public void setbTransReportBean(TransReportBean bTransReportBean) {
		this.bTransReportBean = bTransReportBean;
	}

}
