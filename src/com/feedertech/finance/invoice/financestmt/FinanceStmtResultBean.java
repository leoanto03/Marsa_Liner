package com.feedertech.finance.invoice.financestmt;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class FinanceStmtResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<FinanceStmtBean> lFinanceStmtBean;

	public List<FinanceStmtBean> getlFinanceStmtBean() {
		return lFinanceStmtBean;
	}

	public void setlFinanceStmtBean(List<FinanceStmtBean> lFinanceStmtBean) {
		this.lFinanceStmtBean = lFinanceStmtBean;
	}
	 

}
