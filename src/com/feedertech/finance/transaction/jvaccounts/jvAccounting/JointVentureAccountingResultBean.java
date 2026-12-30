package com.feedertech.finance.transaction.jvaccounts.jvAccounting;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class JointVentureAccountingResultBean extends BasicResultBean implements Serializable {

	private List<JointVentureAccountingBean> lJVAccountingList;

	public List<JointVentureAccountingBean> getlJVAccountingList() {
		return lJVAccountingList;
	}

	public void setlJVAccountingList(List<JointVentureAccountingBean> lJVAccountingList) {
		this.lJVAccountingList = lJVAccountingList;
	}

}
