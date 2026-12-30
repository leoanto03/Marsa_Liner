package com.feedertech.finance.controlscreen.chartOfAccounts;

import java.util.List;

import com.feedertech.finance.controlscreen.accounthead.AccountHeadMasterBean;

public class ChartOfAccountsDetailBean {

	private String subGroupAcctCode;
	private String subGroupAcctName;
	private List<AccountHeadMasterBean> lAccountHeadlist;

	public String getSubGroupAcctCode() {
		return subGroupAcctCode;
	}

	public void setSubGroupAcctCode(String subGroupAcctCode) {
		this.subGroupAcctCode = subGroupAcctCode;
	}

	public String getSubGroupAcctName() {
		return subGroupAcctName;
	}

	public void setSubGroupAcctName(String subGroupAcctName) {
		this.subGroupAcctName = subGroupAcctName;
	}

	public List<AccountHeadMasterBean> getlAccountHeadlist() {
		return lAccountHeadlist;
	}

	public void setlAccountHeadlist(List<AccountHeadMasterBean> lAccountHeadlist) {
		this.lAccountHeadlist = lAccountHeadlist;
	}

}
