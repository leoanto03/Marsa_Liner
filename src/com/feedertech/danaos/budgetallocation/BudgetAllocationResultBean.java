package com.feedertech.danaos.budgetallocation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BudgetAllocationResultBean extends BasicResultBean implements Serializable {

	List<BudgetAllocationBean> budgetAllocationBeanList;

	public List<BudgetAllocationBean> getBudgetAllocationBeanList() {
		return budgetAllocationBeanList;
	}

	public void setBudgetAllocationBeanList(List<BudgetAllocationBean> budgetAllocationBeanList) {
		this.budgetAllocationBeanList = budgetAllocationBeanList;
	}

}
