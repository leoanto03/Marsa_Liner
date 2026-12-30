package com.feedertech.finance.transaction.accountpayable.disbursementaccounting;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ExpensesResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	List<ExpensesBean> lExpensesList;
	private List expensesList;

	public List<ExpensesBean> getlExpensesList() {
		return lExpensesList;
	}

	public void setlExpensesList(List<ExpensesBean> lExpensesList) {
		this.lExpensesList = lExpensesList;
	}

	public List getExpensesList() {
		return expensesList;
	}

	public void setExpensesList(List expensesList) {
		this.expensesList = expensesList;
	}

}
