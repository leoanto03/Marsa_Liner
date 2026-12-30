package com.feedertech.operation.report.transcontainerCost;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class TransContainerCostResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;
	private List<CommonUtilityBean> lCommonUtilityBean;

	private List<ReportHeaderBean> headerList;

	private List<TransContainerCostBean> lTransContainerDetailsBean;

	public List<CommonUtilityBean> getlCommonUtilityBean() {
		return lCommonUtilityBean;
	}

	public void setlCommonUtilityBean(List<CommonUtilityBean> lCommonUtilityBean) {
		this.lCommonUtilityBean = lCommonUtilityBean;
	}

	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	public List<TransContainerCostBean> getlTransContainerDetailsBean() {
		return lTransContainerDetailsBean;
	}

	public void setlTransContainerDetailsBean(List<TransContainerCostBean> lTransContainerDetailsBean) {
		this.lTransContainerDetailsBean = lTransContainerDetailsBean;
	}

}
