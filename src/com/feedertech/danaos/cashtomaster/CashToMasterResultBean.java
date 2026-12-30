package com.feedertech.danaos.cashtomaster;



import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CashToMasterResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	
	List<CashToMasterBean> cashToMasterList;
	
	
	public List<CashToMasterBean> getCashToMasterList() {
		return cashToMasterList;
	}
	public void setCashToMasterList(List<CashToMasterBean> cashToMasterList) {
		this.cashToMasterList = cashToMasterList;
	}

	
}
