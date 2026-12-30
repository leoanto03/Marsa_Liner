package com.feedertech.finance.transaction.jvaccounts.swapAccounting;

import java.util.ArrayList;
import java.util.List;

public class JVSwapAccountingResultBean {
	private List<JVSwapAccountingBean> swapMasterList = new ArrayList<JVSwapAccountingBean>();
	private boolean success;

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public List<JVSwapAccountingBean> getSwapMasterList() {
		return swapMasterList;
	}

	public void setSwapMasterList(List<JVSwapAccountingBean> swapMasterList) {
		this.swapMasterList = swapMasterList;
	}

}
