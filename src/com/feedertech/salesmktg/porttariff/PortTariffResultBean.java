package com.feedertech.salesmktg.porttariff;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PortTariffResultBean extends BasicResultBean {

	private List ldata;

	private List<PortTariffBean> lPortTariffBean;

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

	public List<PortTariffBean> getlPortTariffBean() {
		return lPortTariffBean;
	}

	public void setlPortTariffBean(List<PortTariffBean> lPortTariffBean) {
		this.lPortTariffBean = lPortTariffBean;
	}

}
