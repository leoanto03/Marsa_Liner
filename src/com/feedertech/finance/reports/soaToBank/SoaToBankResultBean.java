package com.feedertech.finance.reports.soaToBank;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class SoaToBankResultBean extends BasicResultBean implements Serializable {

	private List<Object> soaCustomerList;
	private List<SoaToBankBean> lCustomerReportList;
	private List<SoaToBankBean> lCustomerDtlReportList;

	public List<Object> getSoaCustomerList() {
		return soaCustomerList;
	}

	public void setSoaCustomerList(List<Object> soaCustomerList) {
		this.soaCustomerList = soaCustomerList;
	}

	public List<SoaToBankBean> getlCustomerReportList() {
		return lCustomerReportList;
	}

	public void setlCustomerReportList(List<SoaToBankBean> lCustomerReportList) {
		this.lCustomerReportList = lCustomerReportList;
	}

	public List<SoaToBankBean> getlCustomerDtlReportList() {
		return lCustomerDtlReportList;
	}

	public void setlCustomerDtlReportList(List<SoaToBankBean> lCustomerDtlReportList) {
		this.lCustomerDtlReportList = lCustomerDtlReportList;
	}

}
