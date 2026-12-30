package com.feedertech.finance.reports.proformasoa;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class ProformaSoaCustomerResultBean extends BasicResultBean implements Serializable {

	private List<Object> soaCustomerList;
	private List<ProformaSOACustomerBean> lCustomerReportList;
	private List<ProformaSOACustomerBean> lCustomerDtlReportList;

	public List<Object> getSoaCustomerList() {
		return soaCustomerList;
	}

	public void setSoaCustomerList(List<Object> soaCustomerList) {
		this.soaCustomerList = soaCustomerList;
	}

	public List<ProformaSOACustomerBean> getlCustomerReportList() {
		return lCustomerReportList;
	}

	public void setlCustomerReportList(List<ProformaSOACustomerBean> lCustomerReportList) {
		this.lCustomerReportList = lCustomerReportList;
	}

	public List<ProformaSOACustomerBean> getlCustomerDtlReportList() {
		return lCustomerDtlReportList;
	}

	public void setlCustomerDtlReportList(List<ProformaSOACustomerBean> lCustomerDtlReportList) {
		this.lCustomerDtlReportList = lCustomerDtlReportList;
	}

}
