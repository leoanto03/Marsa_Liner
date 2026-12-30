package com.feedertech.reports.finance.emptyladenrevenue;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class EmptyLadenRevenueResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<EmptyLadenRevenue> EmptyLadenRevenueList;

	public List<EmptyLadenRevenue> getEmptyLadenRevenueList() {
		return EmptyLadenRevenueList;
	}

	public void setEmptyLadenRevenueList(List<EmptyLadenRevenue> emptyLadenRevenueList) {
		EmptyLadenRevenueList = emptyLadenRevenueList;
	}

	 





}