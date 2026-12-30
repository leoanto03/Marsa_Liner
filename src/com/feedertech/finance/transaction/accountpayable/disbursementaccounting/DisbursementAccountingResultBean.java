package com.feedertech.finance.transaction.accountpayable.disbursementaccounting;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class DisbursementAccountingResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private List<DisbursementAccountingBean> disbursementAccountingList;
	private List<DisbursementAccountingDetailBean> portExpList;
	private List<DisbursementAccountingDetailBean> agencyExpList;

	private List<DisbursementAccountingDetailBean> otherPortExpList;
	private List<DisbursementAccountingDetailBean> thcExpenseList;
	private List<DisbursementAccountingDetailBean> containerRelatedExpList;
	private List<DisbursementAccountingDetailBean> agencyChargesExpList;
	private List<DisbursementAccountingDetailBean> transportChargesExpList;
	private List<DisbursementAccountingFileBean> fileList;
	private List<DisbursementAccountingDetailBean> creditTableList;
	private List<DisbursementAccountingDetailBean> oprTableList;


	List<SelectivityBean> OperationexpenseTypeList;
	private DisbursementAccountingBean disbursementAcctBean;
	private DisbursementAccountingBean disbursementAcctBean1;

	private Map<String,Double> agencyTariffList;
	private DisbursementAccountingDetailBean disbursementAccountingDetailBean;

	private List<DisbursementAccountingDetailBean> expCodeList;

	
	private String userAgent;
	private String agencyTariffCurrency;
	
	private double exchangeRate;
	
	

	public String getAgencyTariffCurrency() {
		return agencyTariffCurrency;
	}

	public void setAgencyTariffCurrency(String agencyTariffCurrency) {
		this.agencyTariffCurrency = agencyTariffCurrency;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public List<DisbursementAccountingBean> getDisbursementAccountingList() {
		return disbursementAccountingList;
	}

	public void setDisbursementAccountingList(List<DisbursementAccountingBean> disbursementAccountingList) {
		this.disbursementAccountingList = disbursementAccountingList;
	}

	public List<DisbursementAccountingDetailBean> getPortExpList() {
		return portExpList;
	}

	public void setPortExpList(List<DisbursementAccountingDetailBean> portExpList) {
		this.portExpList = portExpList;
	}

	public List<DisbursementAccountingDetailBean> getOtherPortExpList() {
		return otherPortExpList;
	}

	public void setOtherPortExpList(List<DisbursementAccountingDetailBean> otherPortExpList) {
		this.otherPortExpList = otherPortExpList;
	}

	public List<DisbursementAccountingDetailBean> getThcExpenseList() {
		return thcExpenseList;
	}

	public void setThcExpenseList(List<DisbursementAccountingDetailBean> thcExpenseList) {
		this.thcExpenseList = thcExpenseList;
	}

	public List<DisbursementAccountingDetailBean> getContainerRelatedExpList() {
		return containerRelatedExpList;
	}

	public void setContainerRelatedExpList(List<DisbursementAccountingDetailBean> containerRelatedExpList) {
		this.containerRelatedExpList = containerRelatedExpList;
	}

	public List<DisbursementAccountingDetailBean> getAgencyChargesExpList() {
		return agencyChargesExpList;
	}

	public void setAgencyChargesExpList(List<DisbursementAccountingDetailBean> agencyChargesExpList) {
		this.agencyChargesExpList = agencyChargesExpList;
	}

	public List<DisbursementAccountingDetailBean> getTransportChargesExpList() {
		return transportChargesExpList;
	}

	public void setTransportChargesExpList(List<DisbursementAccountingDetailBean> transportChargesExpList) {
		this.transportChargesExpList = transportChargesExpList;
	}

	public Map<String, Double> getAgencyTariffList() {
		return agencyTariffList;
	}

	public void setAgencyTariffList(Map<String, Double> agencyTariffList) {
		this.agencyTariffList = agencyTariffList;
	}

	public DisbursementAccountingBean getDisbursementAcctBean() {
		return disbursementAcctBean;
	}

	public void setDisbursementAcctBean(DisbursementAccountingBean disbursementAcctBean) {
		this.disbursementAcctBean = disbursementAcctBean;
	}

	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
	}

	public DisbursementAccountingDetailBean getDisbursementAccountingDetailBean() {
		return disbursementAccountingDetailBean;
	}

	public void setDisbursementAccountingDetailBean(DisbursementAccountingDetailBean disbursementAccountingDetailBean) {
		this.disbursementAccountingDetailBean = disbursementAccountingDetailBean;
	}

	public List<DisbursementAccountingDetailBean> getExpCodeList() {
		return expCodeList;
	}

	public void setExpCodeList(List<DisbursementAccountingDetailBean> expCodeList) {
		this.expCodeList = expCodeList;
	}

	public DisbursementAccountingBean getDisbursementAcctBean1() {
		return disbursementAcctBean1;
	}

	public void setDisbursementAcctBean1(DisbursementAccountingBean disbursementAcctBean1) {
		this.disbursementAcctBean1 = disbursementAcctBean1;
	}

	public List<DisbursementAccountingDetailBean> getAgencyExpList() {
		return agencyExpList;
	}

	public void setAgencyExpList(List<DisbursementAccountingDetailBean> agencyExpList) {
		this.agencyExpList = agencyExpList;
	}

	public List<DisbursementAccountingFileBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<DisbursementAccountingFileBean> fileList) {
		this.fileList = fileList;
	}

	public List<DisbursementAccountingDetailBean> getCreditTableList() {
		return creditTableList;
	}

	public void setCreditTableList(List<DisbursementAccountingDetailBean> creditTableList) {
		this.creditTableList = creditTableList;
	}

	public List<DisbursementAccountingDetailBean> getOprTableList() {
		return oprTableList;
	}

	public void setOprTableList(List<DisbursementAccountingDetailBean> oprTableList) {
		this.oprTableList = oprTableList;
	}

	private boolean isVendor;
	private List<String> daChargesList;


	public boolean isVendor() {
		return isVendor;
	}

	public void setVendor(boolean isVendor) {
		this.isVendor = isVendor;
	}

	public List<String> getDaChargesList() {
		return daChargesList;
	}

	public void setDaChargesList(List<String> daChargesList) {
		this.daChargesList = daChargesList;
	}



}
