package com.feedertech.danaos.budgetactuals;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BudgetActualsResultBean extends BasicResultBean implements Serializable {

	List<BudgetActualsBean> budgetActualsBeanList;

	public List<BudgetActualsBean> getBudgetActualsBeanList() {
		return budgetActualsBeanList;
	}

	public void setBudgetActualsBeanList(List<BudgetActualsBean> budgetActualsBeanList) {
		this.budgetActualsBeanList = budgetActualsBeanList;
	}

}
