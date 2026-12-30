package com.feedertech.controlscreen.closingaccounts;

import java.util.List;

public class ClosingAccountsResultBean {

	private static final long serialVersionUID = 1L;

	private List<ClosingAccountsBean> lClosingAccount;

	private List<ClosingAccountsBean> lGrounpCode;

	public List<ClosingAccountsBean> getlClosingAccount() {
		return lClosingAccount;
	}

	public void setlClosingAccount(List<ClosingAccountsBean> lClosingAccount) {
		this.lClosingAccount = lClosingAccount;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<ClosingAccountsBean> getlGrounpCode() {
		return lGrounpCode;
	}

	public void setlGrounpCode(List<ClosingAccountsBean> lGrounpCode) {
		this.lGrounpCode = lGrounpCode;
	}

}
