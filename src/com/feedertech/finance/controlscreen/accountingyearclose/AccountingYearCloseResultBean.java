package com.feedertech.finance.controlscreen.accountingyearclose;

import java.util.List;

public class AccountingYearCloseResultBean {

	public boolean isSuccess;
	private List<AccountingYearCloseBean> list;
	private String Errors;


	public boolean isSuccess() {
		return isSuccess;
	}

	public void setSuccess(boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public List<AccountingYearCloseBean> getList() {
		return list;
	}

	public void setList(List<AccountingYearCloseBean> list) {
		this.list = list;
	}

	public String getErrors() {
		return Errors;
	}

	public void setErrors(String errors) {
		Errors = errors;
	}

	


}
