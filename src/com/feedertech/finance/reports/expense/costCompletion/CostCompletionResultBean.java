package com.feedertech.finance.reports.expense.costCompletion;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CostCompletionResultBean extends BasicResultBean{
	
	private List<CostCompletionBean> listBean;
	private String closedJV;
	private List<CostCompletionBean> breakUpList;
	private List<CostCompletionBean> oppAcctHeadList;

	
	
	public List<CostCompletionBean> getOppAcctHeadList() {
		return oppAcctHeadList;
	}

	public void setOppAcctHeadList(List<CostCompletionBean> oppAcctHeadList) {
		this.oppAcctHeadList = oppAcctHeadList;
	}

	public List<CostCompletionBean> getBreakUpList() {
		return breakUpList;
	}

	public void setBreakUpList(List<CostCompletionBean> breakUpList) {
		this.breakUpList = breakUpList;
	}

	public String getClosedJV() {
		return closedJV;
	}

	public void setClosedJV(String closedJV) {
		this.closedJV = closedJV;
	}

	public List<CostCompletionBean> getListBean() {
		return listBean;
	}

	public void setListBean(List<CostCompletionBean> listBean) {
		this.listBean = listBean;
	}

	
}
