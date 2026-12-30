package com.feedertech.finance.reports.outStanding;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class OutStandingCustomerResultBean extends BasicResultBean implements Serializable {

	private List<Object> soaCustomerList;
	private List<OutStandingCustomerBean> lCustomerReportList;
	private List<OutStandingCustomerBean> lCustomerDtlReportList;

	public List<Object> getSoaCustomerList() {
		return soaCustomerList;
	}

	public void setSoaCustomerList(List<Object> soaCustomerList) {
		this.soaCustomerList = soaCustomerList;
	}

	public List<OutStandingCustomerBean> getlCustomerReportList() {
		return lCustomerReportList;
	}

	public void setlCustomerReportList(List<OutStandingCustomerBean> lCustomerReportList) {
		this.lCustomerReportList = lCustomerReportList;
	}

	public List<OutStandingCustomerBean> getlCustomerDtlReportList() {
		return lCustomerDtlReportList;
	}

	public void setlCustomerDtlReportList(List<OutStandingCustomerBean> lCustomerDtlReportList) {
		this.lCustomerDtlReportList = lCustomerDtlReportList;
	}

}
