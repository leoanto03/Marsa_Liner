package com.feedertech.operation.agency.agencyJob;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class AgencyJobResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private List<AgencyJobBean> disbursementAccountingList;
	private List<AgencyJobDetailBean> portExpList;
	private List<AgencyJobDetailBean> agencyExpList;

	private List<AgencyJobDetailBean> otherPortExpList;
	private List<AgencyJobDetailBean> thcExpenseList;
	private List<AgencyJobDetailBean> containerRelatedExpList;
	private List<AgencyJobDetailBean> agencyChargesExpList;
	private List<AgencyJobDetailBean> transportChargesExpList;
	private List<DisbursementAccountingFileBean> fileList;
	private List<AgencyJobDetailBean> creditTableList;
	private List<AgencyJobDetailBean> oprTableList;


	List<SelectivityBean> OperationexpenseTypeList;
	private AgencyJobBean disbursementAcctBean;
	private AgencyJobBean disbursementAcctBean1;

	private Map<String,Double> agencyTariffList;
	private AgencyJobDetailBean disbursementAccountingDetailBean;

	private List<AgencyJobDetailBean> expCodeList;

	
	private String userAgent;
	
	private double exchangeRate;

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public List<AgencyJobBean> getDisbursementAccountingList() {
		return disbursementAccountingList;
	}

	public void setDisbursementAccountingList(List<AgencyJobBean> disbursementAccountingList) {
		this.disbursementAccountingList = disbursementAccountingList;
	}

	public List<AgencyJobDetailBean> getPortExpList() {
		return portExpList;
	}

	public void setPortExpList(List<AgencyJobDetailBean> portExpList) {
		this.portExpList = portExpList;
	}

	public List<AgencyJobDetailBean> getOtherPortExpList() {
		return otherPortExpList;
	}

	public void setOtherPortExpList(List<AgencyJobDetailBean> otherPortExpList) {
		this.otherPortExpList = otherPortExpList;
	}

	public List<AgencyJobDetailBean> getThcExpenseList() {
		return thcExpenseList;
	}

	public void setThcExpenseList(List<AgencyJobDetailBean> thcExpenseList) {
		this.thcExpenseList = thcExpenseList;
	}

	public List<AgencyJobDetailBean> getContainerRelatedExpList() {
		return containerRelatedExpList;
	}

	public void setContainerRelatedExpList(List<AgencyJobDetailBean> containerRelatedExpList) {
		this.containerRelatedExpList = containerRelatedExpList;
	}

	public List<AgencyJobDetailBean> getAgencyChargesExpList() {
		return agencyChargesExpList;
	}

	public void setAgencyChargesExpList(List<AgencyJobDetailBean> agencyChargesExpList) {
		this.agencyChargesExpList = agencyChargesExpList;
	}

	public List<AgencyJobDetailBean> getTransportChargesExpList() {
		return transportChargesExpList;
	}

	public void setTransportChargesExpList(List<AgencyJobDetailBean> transportChargesExpList) {
		this.transportChargesExpList = transportChargesExpList;
	}

	public Map<String, Double> getAgencyTariffList() {
		return agencyTariffList;
	}

	public void setAgencyTariffList(Map<String, Double> agencyTariffList) {
		this.agencyTariffList = agencyTariffList;
	}

	public AgencyJobBean getDisbursementAcctBean() {
		return disbursementAcctBean;
	}

	public void setDisbursementAcctBean(AgencyJobBean disbursementAcctBean) {
		this.disbursementAcctBean = disbursementAcctBean;
	}

	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
	}

	public AgencyJobDetailBean getDisbursementAccountingDetailBean() {
		return disbursementAccountingDetailBean;
	}

	public void setDisbursementAccountingDetailBean(AgencyJobDetailBean disbursementAccountingDetailBean) {
		this.disbursementAccountingDetailBean = disbursementAccountingDetailBean;
	}

	public List<AgencyJobDetailBean> getExpCodeList() {
		return expCodeList;
	}

	public void setExpCodeList(List<AgencyJobDetailBean> expCodeList) {
		this.expCodeList = expCodeList;
	}

	public AgencyJobBean getDisbursementAcctBean1() {
		return disbursementAcctBean1;
	}

	public void setDisbursementAcctBean1(AgencyJobBean disbursementAcctBean1) {
		this.disbursementAcctBean1 = disbursementAcctBean1;
	}

	public List<AgencyJobDetailBean> getAgencyExpList() {
		return agencyExpList;
	}

	public void setAgencyExpList(List<AgencyJobDetailBean> agencyExpList) {
		this.agencyExpList = agencyExpList;
	}

	public List<DisbursementAccountingFileBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<DisbursementAccountingFileBean> fileList) {
		this.fileList = fileList;
	}

	public List<AgencyJobDetailBean> getCreditTableList() {
		return creditTableList;
	}

	public void setCreditTableList(List<AgencyJobDetailBean> creditTableList) {
		this.creditTableList = creditTableList;
	}

	public List<AgencyJobDetailBean> getOprTableList() {
		return oprTableList;
	}

	public void setOprTableList(List<AgencyJobDetailBean> oprTableList) {
		this.oprTableList = oprTableList;
	}

	



}
