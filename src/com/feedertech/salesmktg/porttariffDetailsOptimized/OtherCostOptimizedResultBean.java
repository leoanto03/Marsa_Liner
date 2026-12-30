package com.feedertech.salesmktg.porttariffDetailsOptimized;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.salesmktg.porttariffDetails.CalcTariffBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;

public class OtherCostOptimizedResultBean extends BasicResultBean {
	
	private double amount;
	public double getAmount() {
	return amount;
}

public void setAmount(double amount) {
	this.amount = amount;
}

	private List<PortTariffDetailsBean> lPortTariffDetailsBean;

	private List<OtherCostOptimizedBean> lCalcTariffBean;

	private List listData;

	public List<PortTariffDetailsBean> getlPortTariffBean() {
		return lPortTariffDetailsBean;
	}

	public void setlPortTariffBean(List<PortTariffDetailsBean> lPortTariffDetailsBean) {
		this.lPortTariffDetailsBean = lPortTariffDetailsBean;
	}

//	public List<CalcTariffBean> getlCalcTariffBean() {
//		return lCalcTariffBean;
//	}
//
//	public void setlCalcTariffBean(List<CalcTariffBean> lCalcTariffBean) {
//		this.lCalcTariffBean = lCalcTariffBean;
//	}

	public List getListData() {
		return listData;
	}

	public void setListData(List listData) {
		this.listData = listData;
	}

	public List<OtherCostOptimizedBean> getlCalcTariffBean() {
		return lCalcTariffBean;
	}

	public void setlCalcTariffBean(List<OtherCostOptimizedBean> lCalcTariffBean) {
		this.lCalcTariffBean = lCalcTariffBean;
	}

}
