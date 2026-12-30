package com.feedertech.finance.reports.income.revenueCompletion;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class RevenueCompletionClosureResultBean extends BasicResultBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public List<RevenueCompletionClosureBean> lRevenueCompletionClosureBean;

	private List<ReportHeaderBean> headerList;

	public List<RevenueCompletionClosureBean> getlRevenueCompletionClosureBean() {
		return lRevenueCompletionClosureBean;
	}

	public void setlRevenueCompletionClosureBean(List<RevenueCompletionClosureBean> lRevenueCompletionClosureBean) {
		this.lRevenueCompletionClosureBean = lRevenueCompletionClosureBean;
	}

	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

}
