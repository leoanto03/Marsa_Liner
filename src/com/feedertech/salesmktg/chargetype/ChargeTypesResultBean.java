package com.feedertech.salesmktg.chargetype;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ChargeTypesResultBean extends BasicResultBean {

	private List ldata;

	private List<ChargeTypesBean> lChargeTypesBean;

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

	public List<ChargeTypesBean> getLChargeTypesBean() {
		return lChargeTypesBean;
	}

	public void setLChargeTypesBean(List<ChargeTypesBean> lChargeTypesBean) {
		this.lChargeTypesBean = lChargeTypesBean;
	}

}
