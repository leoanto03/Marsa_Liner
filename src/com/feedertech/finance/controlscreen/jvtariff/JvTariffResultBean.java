package com.feedertech.finance.controlscreen.jvtariff;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class JvTariffResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<JvTariffBean> lJvTariffBean;
	private List ldata;

	public List<JvTariffBean> getlJvTariffBean() {
		return lJvTariffBean;
	}

	public void setlJvTariffBean(List<JvTariffBean> lJvTariffBean) {
		this.lJvTariffBean = lJvTariffBean;
	}

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}
	
	public String getJvTariffNo() {
		return jvTariffNo;
	}

	public void setJvTariffNo(String jvTariffNo) {
		this.jvTariffNo = jvTariffNo;
	}

	private String jvTariffNo;


}
