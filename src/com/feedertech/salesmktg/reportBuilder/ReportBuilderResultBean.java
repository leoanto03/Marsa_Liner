package com.feedertech.salesmktg.reportBuilder;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class ReportBuilderResultBean extends BasicResultBean {

	public List<ReportBuilderBean> lReportBuilderBean;

	private List<ReportHeaderBean> headerList;
	private List<ReportHeaderBean> groupHeaderList;

	public List<ReportBuilderBean> getlReportBuilderBean() {
		return lReportBuilderBean;
	}

	public void setlReportBuilderBean(List<ReportBuilderBean> lReportBuilderBean) {
		this.lReportBuilderBean = lReportBuilderBean;
	}

	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	public List<ReportHeaderBean> getGroupHeaderList() {
		return groupHeaderList;
	}

	public void setGroupHeaderList(List<ReportHeaderBean> groupHeaderList) {
		this.groupHeaderList = groupHeaderList;
	}

}
