package com.feedertech.reports.finance.cashFlowStatement;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class CashFlowStatementResultBean extends BasicResultBean {

	private List<CashFlowStatementBean> lCashFlowStatementList;

	public List<CashFlowStatementBean> getlCashFlowStatementList() {
		return lCashFlowStatementList;
	}

	public void setlCashFlowStatementList(List<CashFlowStatementBean> lCashFlowStatementList) {
		this.lCashFlowStatementList = lCashFlowStatementList;
	}

}
