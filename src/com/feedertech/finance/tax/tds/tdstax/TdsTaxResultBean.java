package com.feedertech.finance.tax.tds.tdstax;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TdsTaxResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	List<TdsTaxBean> tdsTaxBeanLsit;
	List<TdsTaxBean> vendorList;
	List<TdsTaxBean> currencyList;
	List<TdsTaxBean> accountHeadList;
	List<TdsTaxBean> tdsNatureList;

	public List<TdsTaxBean> getTdsTaxBeanLsit() {
		return tdsTaxBeanLsit;
	}

	public void setTdsTaxBeanLsit(List<TdsTaxBean> tdsTaxBeanLsit) {
		this.tdsTaxBeanLsit = tdsTaxBeanLsit;
	}

	public List<TdsTaxBean> getVendorList() {
		return vendorList;
	}

	public void setVendorList(List<TdsTaxBean> vendorList) {
		this.vendorList = vendorList;
	}

	public List<TdsTaxBean> getCurrencyList() {
		return currencyList;
	}

	public void setCurrencyList(List<TdsTaxBean> currencyList) {
		this.currencyList = currencyList;
	}

	public List<TdsTaxBean> getAccountHeadList() {
		return accountHeadList;
	}

	public void setAccountHeadList(List<TdsTaxBean> accountHeadList) {
		this.accountHeadList = accountHeadList;
	}

	public List<TdsTaxBean> getTdsNatureList() {
		return tdsNatureList;
	}

	public void setTdsNatureList(List<TdsTaxBean> tdsNatureList) {
		this.tdsNatureList = tdsNatureList;
	}

}
