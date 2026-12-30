package com.feedertech.finance.controlscreen;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ExchangeRateResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List listExchangeRateBean;

	private List<ExchangeRateBean> lExchangeRateBean;

	private List currencyList;

	public List getListExchangeRateBean() {
		return listExchangeRateBean;
	}

	public void setListExchangeRateBean(List lgetCurrencyList) {
		this.listExchangeRateBean = lgetCurrencyList;
	}

	private List<ExchangeRateBean> exchangerateBean;

	public List<ExchangeRateBean> getExchangerateBean() {
		return exchangerateBean;
	}

	public void setExchangerateBean(List<ExchangeRateBean> exchangerateBean) {
		this.exchangerateBean = exchangerateBean;
	}

	public List<ExchangeRateBean> getlExchangeRateBean() {
		return lExchangeRateBean;
	}

	public void setlExchangeRateBean(List<ExchangeRateBean> lExchangeRateBean) {
		this.lExchangeRateBean = lExchangeRateBean;
	}

	public List getCurrencyList() {
		return currencyList;
	}

	public void setCurrencyList(List currencyList) {
		this.currencyList = currencyList;
	}

}
