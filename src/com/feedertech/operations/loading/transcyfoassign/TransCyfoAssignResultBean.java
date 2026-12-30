package com.feedertech.operations.loading.transcyfoassign;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class TransCyfoAssignResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	// private List<TransloadingBean> lpopupList;
	private List<TransCyfoAssignBean> transSummaryBean;
	private List<TransCyfoAssignDtlBean> transSummaryDtlBean;
	private TransCyfoAssignBean transbean;
	private List<ReportHeaderBean> headerList;

	public List<TransCyfoAssignBean> getTransSummaryBean() {
		return transSummaryBean;
	}

	public void setTransSummaryBean(List<TransCyfoAssignBean> transSummaryBean) {
		this.transSummaryBean = transSummaryBean;
	}

	public List<TransCyfoAssignDtlBean> getTransSummaryDtlBean() {
		return transSummaryDtlBean;
	}

	public void setTransSummaryDtlBean(List<TransCyfoAssignDtlBean> transSummaryDtlBean) {
		this.transSummaryDtlBean = transSummaryDtlBean;
	}

	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	public TransCyfoAssignBean getTransbean() {
		return transbean;
	}

	public void setTransbean(TransCyfoAssignBean transbean) {
		this.transbean = transbean;
	}

}