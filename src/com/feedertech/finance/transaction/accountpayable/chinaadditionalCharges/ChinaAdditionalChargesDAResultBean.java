package com.feedertech.finance.transaction.accountpayable.chinaadditionalCharges;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class ChinaAdditionalChargesDAResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private List<ChinaAdditionalChargesDABean> disbursementAccountingList;
	private List<ChinaAdditionalChargesDADetailBean> portExpList;
	private List<ChinaAdditionalChargesDADetailBean> agencyExpList;

	private List<ChinaAdditionalChargesDADetailBean> otherPortExpList;
	private List<ChinaAdditionalChargesDADetailBean> thcExpenseList;
	private List<ChinaAdditionalChargesDADetailBean> containerRelatedExpList;
	private List<ChinaAdditionalChargesDADetailBean> agencyChargesExpList;
	private List<ChinaAdditionalChargesDADetailBean> transportChargesExpList;
	List<SelectivityBean> OperationexpenseTypeList;
	private ChinaAdditionalChargesDABean disbursementAcctBean;
	private ChinaAdditionalChargesDABean disbursementAcctBean1;

	private Map<String,Double> agencyTariffList;
	private ChinaAdditionalChargesDADetailBean disbursementAccountingDetailBean;

	private List<ChinaAdditionalChargesDADetailBean> expCodeList;

	
	private String userAgent;
	
	private double exchangeRate;
	
	private List<ChinaAdditionalChargesDADetailBean> lAgencyTariffDetailBean;

	
	
	
	public List<ChinaAdditionalChargesDADetailBean> getlAgencyTariffDetailBean() {
		return lAgencyTariffDetailBean;
	}

	public void setlAgencyTariffDetailBean(List<ChinaAdditionalChargesDADetailBean> lAgencyTariffDetailBean) {
		this.lAgencyTariffDetailBean = lAgencyTariffDetailBean;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public List<ChinaAdditionalChargesDABean> getDisbursementAccountingList() {
		return disbursementAccountingList;
	}

	public void setDisbursementAccountingList(List<ChinaAdditionalChargesDABean> disbursementAccountingList) {
		this.disbursementAccountingList = disbursementAccountingList;
	}

	public List<ChinaAdditionalChargesDADetailBean> getPortExpList() {
		return portExpList;
	}

	public void setPortExpList(List<ChinaAdditionalChargesDADetailBean> portExpList) {
		this.portExpList = portExpList;
	}

	public List<ChinaAdditionalChargesDADetailBean> getOtherPortExpList() {
		return otherPortExpList;
	}

	public void setOtherPortExpList(List<ChinaAdditionalChargesDADetailBean> otherPortExpList) {
		this.otherPortExpList = otherPortExpList;
	}

	public List<ChinaAdditionalChargesDADetailBean> getThcExpenseList() {
		return thcExpenseList;
	}

	public void setThcExpenseList(List<ChinaAdditionalChargesDADetailBean> thcExpenseList) {
		this.thcExpenseList = thcExpenseList;
	}

	public List<ChinaAdditionalChargesDADetailBean> getContainerRelatedExpList() {
		return containerRelatedExpList;
	}

	public void setContainerRelatedExpList(List<ChinaAdditionalChargesDADetailBean> containerRelatedExpList) {
		this.containerRelatedExpList = containerRelatedExpList;
	}

	public List<ChinaAdditionalChargesDADetailBean> getAgencyChargesExpList() {
		return agencyChargesExpList;
	}

	public void setAgencyChargesExpList(List<ChinaAdditionalChargesDADetailBean> agencyChargesExpList) {
		this.agencyChargesExpList = agencyChargesExpList;
	}

	public List<ChinaAdditionalChargesDADetailBean> getTransportChargesExpList() {
		return transportChargesExpList;
	}

	public void setTransportChargesExpList(List<ChinaAdditionalChargesDADetailBean> transportChargesExpList) {
		this.transportChargesExpList = transportChargesExpList;
	}

	public Map<String, Double> getAgencyTariffList() {
		return agencyTariffList;
	}

	public void setAgencyTariffList(Map<String, Double> agencyTariffList) {
		this.agencyTariffList = agencyTariffList;
	}

	public ChinaAdditionalChargesDABean getDisbursementAcctBean() {
		return disbursementAcctBean;
	}

	public void setDisbursementAcctBean(ChinaAdditionalChargesDABean disbursementAcctBean) {
		this.disbursementAcctBean = disbursementAcctBean;
	}

	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
	}

	public ChinaAdditionalChargesDADetailBean getDisbursementAccountingDetailBean() {
		return disbursementAccountingDetailBean;
	}

	public void setDisbursementAccountingDetailBean(ChinaAdditionalChargesDADetailBean disbursementAccountingDetailBean) {
		this.disbursementAccountingDetailBean = disbursementAccountingDetailBean;
	}

	public List<ChinaAdditionalChargesDADetailBean> getExpCodeList() {
		return expCodeList;
	}

	public void setExpCodeList(List<ChinaAdditionalChargesDADetailBean> expCodeList) {
		this.expCodeList = expCodeList;
	}

	public ChinaAdditionalChargesDABean getDisbursementAcctBean1() {
		return disbursementAcctBean1;
	}

	public void setDisbursementAcctBean1(ChinaAdditionalChargesDABean disbursementAcctBean1) {
		this.disbursementAcctBean1 = disbursementAcctBean1;
	}

	public List<ChinaAdditionalChargesDADetailBean> getAgencyExpList() {
		return agencyExpList;
	}

	public void setAgencyExpList(List<ChinaAdditionalChargesDADetailBean> agencyExpList) {
		this.agencyExpList = agencyExpList;
	}

	

	



}
