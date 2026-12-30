package com.feedertech.operations.loading.transSummary;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class TransSummaryResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	// private List<TransloadingBean> lpopupList;
	private List<TransSummaryBean> transSummaryBean;
	private List<TransSummaryDtlBean> transSummaryDtlBean;
	private TransSummaryBean transbean;
	private List<ReportHeaderBean> headerList;
	private TransSummaryDtlBean transDtlBean;  
	private String activityType;
	private String stackusage;
	private List<TransSummaryBean> stackusageid;


	public List<TransSummaryBean> getStackusageid() {
		return stackusageid;
	}

	public void setStackusageid(List<TransSummaryBean> stackusageid) {
		this.stackusageid = stackusageid;
	}

	public List<TransSummaryBean> getTransSummaryBean() {
		return transSummaryBean;
	}

	public void setTransSummaryBean(List<TransSummaryBean> transSummaryBean) {
		this.transSummaryBean = transSummaryBean;
	}

	public List<TransSummaryDtlBean> getTransSummaryDtlBean() {
		return transSummaryDtlBean;
	}

	public void setTransSummaryDtlBean(List<TransSummaryDtlBean> transSummaryDtlBean) {
		this.transSummaryDtlBean = transSummaryDtlBean;
	}

	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	public TransSummaryBean getTransbean() {
		return transbean;
	}

	public void setTransbean(TransSummaryBean transbean) {
		this.transbean = transbean;
	}

	public TransSummaryDtlBean getTransDtlBean() {
		return transDtlBean;
	}

	public void setTransDtlBean(TransSummaryDtlBean transDtlBean) {
		this.transDtlBean = transDtlBean;
	}

	public String getActivityType() {
		return activityType;
	}

	public void setActivityType(String activityType) {
		this.activityType = activityType;
	}

	public String getStackusage() {
		return stackusage;
	}

	public void setStackusage(String stackusage) {
		this.stackusage = stackusage;
	}

}