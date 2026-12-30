package com.feedertech.finance.controlscreen.tsjvtariff;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TSJvTariffResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<TSJvTariffBean> lJvTariffBean;
	private List ldata;

	public List<TSJvTariffBean> getlJvTariffBean() {
		return lJvTariffBean;
	}

	public void setlJvTariffBean(List<TSJvTariffBean> lJvTariffBean) {
		this.lJvTariffBean = lJvTariffBean;
	}

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

}
