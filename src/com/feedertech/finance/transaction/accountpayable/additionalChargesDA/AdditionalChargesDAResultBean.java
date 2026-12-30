package com.feedertech.finance.transaction.accountpayable.additionalChargesDA;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class AdditionalChargesDAResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private List<AdditionalChargesDABean> disbursementAccountingList;
	private List<AdditionalChargesDADetailBean> portExpList;
	private List<AdditionalChargesDADetailBean> agencyExpList;

	private List<AdditionalChargesDADetailBean> otherPortExpList;
	private List<AdditionalChargesDADetailBean> thcExpenseList;
	private List<AdditionalChargesDADetailBean> containerRelatedExpList;
	private List<AdditionalChargesDADetailBean> agencyChargesExpList;
	private List<AdditionalChargesDADetailBean> transportChargesExpList;
	List<SelectivityBean> OperationexpenseTypeList;
	private AdditionalChargesDABean disbursementAcctBean;
	private AdditionalChargesDABean disbursementAcctBean1;

	private Map<String,Double> agencyTariffList;
	private AdditionalChargesDADetailBean disbursementAccountingDetailBean;

	private List<AdditionalChargesDADetailBean> expCodeList;

	
	private String userAgent;
	
	private double exchangeRate;

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public List<AdditionalChargesDABean> getDisbursementAccountingList() {
		return disbursementAccountingList;
	}

	public void setDisbursementAccountingList(List<AdditionalChargesDABean> disbursementAccountingList) {
		this.disbursementAccountingList = disbursementAccountingList;
	}

	public List<AdditionalChargesDADetailBean> getPortExpList() {
		return portExpList;
	}

	public void setPortExpList(List<AdditionalChargesDADetailBean> portExpList) {
		this.portExpList = portExpList;
	}

	public List<AdditionalChargesDADetailBean> getOtherPortExpList() {
		return otherPortExpList;
	}

	public void setOtherPortExpList(List<AdditionalChargesDADetailBean> otherPortExpList) {
		this.otherPortExpList = otherPortExpList;
	}

	public List<AdditionalChargesDADetailBean> getThcExpenseList() {
		return thcExpenseList;
	}

	public void setThcExpenseList(List<AdditionalChargesDADetailBean> thcExpenseList) {
		this.thcExpenseList = thcExpenseList;
	}

	public List<AdditionalChargesDADetailBean> getContainerRelatedExpList() {
		return containerRelatedExpList;
	}

	public void setContainerRelatedExpList(List<AdditionalChargesDADetailBean> containerRelatedExpList) {
		this.containerRelatedExpList = containerRelatedExpList;
	}

	public List<AdditionalChargesDADetailBean> getAgencyChargesExpList() {
		return agencyChargesExpList;
	}

	public void setAgencyChargesExpList(List<AdditionalChargesDADetailBean> agencyChargesExpList) {
		this.agencyChargesExpList = agencyChargesExpList;
	}

	public List<AdditionalChargesDADetailBean> getTransportChargesExpList() {
		return transportChargesExpList;
	}

	public void setTransportChargesExpList(List<AdditionalChargesDADetailBean> transportChargesExpList) {
		this.transportChargesExpList = transportChargesExpList;
	}

	public Map<String, Double> getAgencyTariffList() {
		return agencyTariffList;
	}

	public void setAgencyTariffList(Map<String, Double> agencyTariffList) {
		this.agencyTariffList = agencyTariffList;
	}

	public AdditionalChargesDABean getDisbursementAcctBean() {
		return disbursementAcctBean;
	}

	public void setDisbursementAcctBean(AdditionalChargesDABean disbursementAcctBean) {
		this.disbursementAcctBean = disbursementAcctBean;
	}

	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
	}

	public AdditionalChargesDADetailBean getDisbursementAccountingDetailBean() {
		return disbursementAccountingDetailBean;
	}

	public void setDisbursementAccountingDetailBean(AdditionalChargesDADetailBean disbursementAccountingDetailBean) {
		this.disbursementAccountingDetailBean = disbursementAccountingDetailBean;
	}

	public List<AdditionalChargesDADetailBean> getExpCodeList() {
		return expCodeList;
	}

	public void setExpCodeList(List<AdditionalChargesDADetailBean> expCodeList) {
		this.expCodeList = expCodeList;
	}

	public AdditionalChargesDABean getDisbursementAcctBean1() {
		return disbursementAcctBean1;
	}

	public void setDisbursementAcctBean1(AdditionalChargesDABean disbursementAcctBean1) {
		this.disbursementAcctBean1 = disbursementAcctBean1;
	}

	public List<AdditionalChargesDADetailBean> getAgencyExpList() {
		return agencyExpList;
	}

	public void setAgencyExpList(List<AdditionalChargesDADetailBean> agencyExpList) {
		this.agencyExpList = agencyExpList;
	}

	

	



}
