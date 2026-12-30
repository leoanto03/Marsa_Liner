package com.feedertech.common.model;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ContainerInvoiceReportResultBean extends BasicResultBean {
	private List<ContainerInvoiceReportBean> lContainerInvoiceReportBean;

	public List<ContainerInvoiceReportBean> getlContainerInvoiceReportBean() {
		return lContainerInvoiceReportBean;
	}

	public void setlContainerInvoiceReportBean(List<ContainerInvoiceReportBean> lContainerInvoiceReportBean) {
		this.lContainerInvoiceReportBean = lContainerInvoiceReportBean;
	}

}
