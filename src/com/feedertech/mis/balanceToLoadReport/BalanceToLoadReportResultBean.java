package com.feedertech.mis.balanceToLoadReport;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BalanceToLoadReportResultBean extends BasicResultBean {
	
	private List<BalanceToLoadReportBean> beanList;

	public List<BalanceToLoadReportBean> getBeanList() {
		return beanList;
	}

	public void setBeanList(List<BalanceToLoadReportBean> beanList) {
		this.beanList = beanList;
	}

	
}
