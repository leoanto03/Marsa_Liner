package com.feedertech.mis.salesreport;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SalesReportResultBean extends BasicResultBean {

	public List<SalesReportBean> lSalesReportBean;

	public List<SalesReportBean> getlSalesReportBean() {
		return lSalesReportBean;
	}

	public void setlSalesReportBean(List<SalesReportBean> lSalesReportBean) {
		this.lSalesReportBean = lSalesReportBean;
	}

}
