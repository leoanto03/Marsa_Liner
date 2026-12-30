package com.feedertech.finance.transaction.accountpayable.monthlydisbursement;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class MonthlyDisbursementResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<MonthlyDisbursementBean> monthlyDisbursementBeanList;

	public List<MonthlyDisbursementBean> getMonthlyDisbursementBeanList() {
		return monthlyDisbursementBeanList;
	}

	public void setMonthlyDisbursementBeanList(List<MonthlyDisbursementBean> monthlyDisbursementBeanList) {
		this.monthlyDisbursementBeanList = monthlyDisbursementBeanList;
	}

}
