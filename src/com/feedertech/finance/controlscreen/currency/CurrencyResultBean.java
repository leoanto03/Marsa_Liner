package com.feedertech.finance.controlscreen.currency;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CurrencyResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;
	private List<CurrencyBean> lCurrencyBean;

	public List<CurrencyBean> getlCurrencyBean() {
		return lCurrencyBean;
	}

	public void setlCurrencyBean(List<CurrencyBean> lCurrencyBean) {
		this.lCurrencyBean = lCurrencyBean;
	}

}
