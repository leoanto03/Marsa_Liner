package com.feedertech.operation.report.transcontainerReport;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class TransContainerDetailsResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;
	private List<CommonUtilityBean> lCommonUtilityBean;

	private List<ReportHeaderBean> headerList;

	private List<TransContainerDetailsBean> lTransContainerDetailsBean;
	private String filename;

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

	public List<TransContainerDetailsBean> getlTransContainerDetailsBean() {
		return lTransContainerDetailsBean;
	}

	public void setlTransContainerDetailsBean(List<TransContainerDetailsBean> lTransContainerDetailsBean) {
		this.lTransContainerDetailsBean = lTransContainerDetailsBean;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

}
