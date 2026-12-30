package com.feedertech.finance.reports.receivable;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.reports.finance.receivableAgewise.ReceivableAgewiseBean;

@SuppressWarnings("serial")
public class SoaCustomerResultBean extends BasicResultBean implements Serializable {

	private List<Object> soaCustomerList;
	private List<SOACustomerBean> lCustomerReportList;
	private List<SOACustomerBean> lCustomerDtlReportList;
	private List<ReceivableAgewiseBean> lCustomerDtlReportList1;
	
	
	public List<ReceivableAgewiseBean> getlCustomerDtlReportList1() {
		return lCustomerDtlReportList1;
	}

	public void setlCustomerDtlReportList1(List<ReceivableAgewiseBean> lCustomerDtlReportList1) {
		this.lCustomerDtlReportList1 = lCustomerDtlReportList1;
	}

	public List<Object> getSoaCustomerList() {
		return soaCustomerList;
	}

	public void setSoaCustomerList(List<Object> soaCustomerList) {
		this.soaCustomerList = soaCustomerList;
	}

	public List<SOACustomerBean> getlCustomerReportList() {
		return lCustomerReportList;
	}

	public void setlCustomerReportList(List<SOACustomerBean> lCustomerReportList) {
		this.lCustomerReportList = lCustomerReportList;
	}

	public List<SOACustomerBean> getlCustomerDtlReportList() {
		return lCustomerDtlReportList;
	}

	public void setlCustomerDtlReportList(List<SOACustomerBean> lCustomerDtlReportList) {
		this.lCustomerDtlReportList = lCustomerDtlReportList;
	}

}
