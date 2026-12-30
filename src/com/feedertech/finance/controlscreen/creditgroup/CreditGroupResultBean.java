package com.feedertech.finance.controlscreen.creditgroup;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CreditGroupResultBean extends BasicResultBean implements Serializable {

	public List<CreditGroupBean> getListBean() {
		return listBean;
	}

	public void setListBean(List<CreditGroupBean> listBean) {
		this.listBean = listBean;
	}

	private List<CreditGroupBean> listBean;

}
