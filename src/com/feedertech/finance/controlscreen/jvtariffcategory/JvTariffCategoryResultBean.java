package com.feedertech.finance.controlscreen.jvtariffcategory;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class JvTariffCategoryResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<JvTariffCategoryBean> lJvTariffBean;
	private List ldata;

	public List<JvTariffCategoryBean> getlJvTariffBean() {
		return lJvTariffBean;
	}

	public void setlJvTariffBean(List<JvTariffCategoryBean> lJvTariffBean) {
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
