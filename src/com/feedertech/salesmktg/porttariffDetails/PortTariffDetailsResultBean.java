package com.feedertech.salesmktg.porttariffDetails;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PortTariffDetailsResultBean extends BasicResultBean {
private double amount;
	public double getAmount() {
	return amount;
}

public void setAmount(double amount) {
	this.amount = amount;
}

	private List<PortTariffDetailsBean> lPortTariffDetailsBean;

	private List<CalcTariffBean> lCalcTariffBean;

	private List listData;

	public List<PortTariffDetailsBean> getlPortTariffBean() {
		return lPortTariffDetailsBean;
	}

	public void setlPortTariffBean(List<PortTariffDetailsBean> lPortTariffDetailsBean) {
		this.lPortTariffDetailsBean = lPortTariffDetailsBean;
	}

	public List<CalcTariffBean> getlCalcTariffBean() {
		return lCalcTariffBean;
	}

	public void setlCalcTariffBean(List<CalcTariffBean> lCalcTariffBean) {
		this.lCalcTariffBean = lCalcTariffBean;
	}

	public List getListData() {
		return listData;
	}

	public void setListData(List listData) {
		this.listData = listData;
	}

}
