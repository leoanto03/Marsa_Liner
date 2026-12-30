package com.feedertech.master.lead;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class LeadMasterResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private int leadID;
	private List<LeadMaster> leadMastList;
	private List<SelectivityBean> leadNames;
	private List<SelectivityBean> countryList;
	private List<SelectivityBean> currencyList;
	private List<SelectivityBean> cityList;
	private List<SelectivityBean> portList;
	private List<SelectivityBean> payerList;
	private List<LeadMasterCommDetail> leadMasterCommDetails;
	private List<SelectivityBean> employeeList;
	private List<SelectivityBean> referralList;

	public List<LeadMaster> getLeadMastList() {
		return leadMastList;
	}

	public void setLeadMastList(List<LeadMaster> leadMastList) {
		this.leadMastList = leadMastList;
	}

	public List<SelectivityBean> getLeadNames() {
		return leadNames;
	}

	public void setLeadNames(List<SelectivityBean> leadNames) {
		this.leadNames = leadNames;
	}

	public List<SelectivityBean> getCountryList() {
		return countryList;
	}

	public void setCountryList(List<SelectivityBean> countryList) {
		this.countryList = countryList;
	}

	public List<SelectivityBean> getCurrencyList() {
		return currencyList;
	}

	public void setCurrencyList(List<SelectivityBean> currencyList) {
		this.currencyList = currencyList;
	}

	public List<SelectivityBean> getCityList() {
		return cityList;
	}

	public void setCityList(List<SelectivityBean> cityList) {
		this.cityList = cityList;
	}

	public List<SelectivityBean> getPortList() {
		return portList;
	}

	public void setPortList(List<SelectivityBean> portList) {
		this.portList = portList;
	}

	public List<SelectivityBean> getPayerList() {
		return payerList;
	}

	public void setPayerList(List<SelectivityBean> payerList) {
		this.payerList = payerList;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<LeadMasterCommDetail> getLeadMasterCommDetails() {
		return leadMasterCommDetails;
	}

	public void setLeadMasterCommDetails(List<LeadMasterCommDetail> leadMasterCommDetails) {
		this.leadMasterCommDetails = leadMasterCommDetails;
	}

	public List<SelectivityBean> getEmployeeList() {
		return employeeList;
	}

	public void setEmployeeList(List<SelectivityBean> employeeList) {
		this.employeeList = employeeList;
	}

	public int getLeadID() {
		return leadID;
	}

	public void setLeadID(int leadID) {
		this.leadID = leadID;
	}

	public List<SelectivityBean> getReferralList() {
		return referralList;
	}

	public void setReferralList(List<SelectivityBean> referralList) {
		this.referralList = referralList;
	}

}
