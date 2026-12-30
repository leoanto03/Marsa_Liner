package com.feedertech.finance.controlscreen.closingaccounts;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.BasicResultBean;

public class ClosingAccountsInExResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;
	private List<CommonUtilityBean> lCommonUtilityBean;

	private List<ClosingAccountsInExBean> lClosingAccountsInExBean;

	public List<CommonUtilityBean> getlCommonUtilityBean() {
		return lCommonUtilityBean;
	}

	public void setlCommonUtilityBean(List<CommonUtilityBean> lCommonUtilityBean) {
		this.lCommonUtilityBean = lCommonUtilityBean;
	}

	public List<ClosingAccountsInExBean> getlClosingAccountsInExBean() {
		return lClosingAccountsInExBean;
	}

	public void setlClosingAccountsInExBean(List<ClosingAccountsInExBean> lClosingAccountsInExBean) {
		this.lClosingAccountsInExBean = lClosingAccountsInExBean;
	}

}
