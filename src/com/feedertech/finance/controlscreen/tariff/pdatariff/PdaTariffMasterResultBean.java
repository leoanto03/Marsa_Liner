package com.feedertech.finance.controlscreen.tariff.pdatariff;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public class PdaTariffMasterResultBean {

	private boolean success;
	private String message;
	private Integer pdaTariffId;
	private List<PdaTariffMasterBean> lPdaTariffBean;
	private List<SelectivityBean> vesselList;
	private List<SelectivityBean> portList;
	private List<PdaTariffCostDetailBean> costTypeList;
	private List<SelectivityBean> currencyList;

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Integer getPdaTariffId() {
		return pdaTariffId;
	}

	public void setPdaTariffId(Integer pdaTariffId) {
		this.pdaTariffId = pdaTariffId;
	}

	public List<PdaTariffMasterBean> getlPdaTariffBean() {
		return lPdaTariffBean;
	}

	public void setlPdaTariffBean(List<PdaTariffMasterBean> lPdaTariffBean) {
		this.lPdaTariffBean = lPdaTariffBean;
	}

	public List<SelectivityBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<SelectivityBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<SelectivityBean> getPortList() {
		return portList;
	}

	public void setPortList(List<SelectivityBean> portList) {
		this.portList = portList;
	}

	public List<SelectivityBean> getCurrencyList() {
		return currencyList;
	}

	public void setCurrencyList(List<SelectivityBean> currencyList) {
		this.currencyList = currencyList;
	}

	public List<PdaTariffCostDetailBean> getCostTypeList() {
		return costTypeList;
	}

	public void setCostTypeList(List<PdaTariffCostDetailBean> costTypeList) {
		this.costTypeList = costTypeList;
	}
}
