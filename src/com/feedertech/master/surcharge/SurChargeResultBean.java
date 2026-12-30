package com.feedertech.master.surcharge;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class SurChargeResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<SurchargeBean> lSurChargeBean;
	private List<SelectivityBean> accountList;

	public List<SurchargeBean> getlSurChargeBean() {
		return lSurChargeBean;
	}

	public void setlSurChargeBean(List<SurchargeBean> lSurChargeBean) {
		this.lSurChargeBean = lSurChargeBean;
	}

	public List<SelectivityBean> getAccountList() {
		return accountList;
	}

	public void setAccountList(List<SelectivityBean> accountList) {
		this.accountList = accountList;
	}

}
