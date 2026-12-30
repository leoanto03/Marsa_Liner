package com.feedertech.finance.tax.vesselreturn.freighttax;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class FreightTaxResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	List<FreightTaxBean> freightTaxBeanLsit;
	List<FreightTaxBean> vesselList;
	List<FreightTaxBean> currencyList;
	List<FreightTaxBean> portList;

	public List<FreightTaxBean> getFreightTaxBeanLsit() {
		return freightTaxBeanLsit;
	}

	public void setFreightTaxBeanLsit(List<FreightTaxBean> freightTaxBeanLsit) {
		this.freightTaxBeanLsit = freightTaxBeanLsit;
	}

	public List<FreightTaxBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<FreightTaxBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<FreightTaxBean> getCurrencyList() {
		return currencyList;
	}

	public void setCurrencyList(List<FreightTaxBean> currencyList) {
		this.currencyList = currencyList;
	}

	public List<FreightTaxBean> getPortList() {
		return portList;
	}

	public void setPortList(List<FreightTaxBean> portList) {
		this.portList = portList;
	}

}