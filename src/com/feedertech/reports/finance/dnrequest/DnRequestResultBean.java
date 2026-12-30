package com.feedertech.reports.finance.dnrequest;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DnRequestResultBean extends BasicResultBean implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	List<DnRequestBean> lCorgList ;
	
	private DnRequestBean wiseBean;
	private String errorMessage;

	private List<DnRequestBean> mloList;
	private List<DnRequestBean> payerList;
	
	List<String> custIdList;
	
	List<DnRequestBean> CustomerList;

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public List<DnRequestBean> getlCorgList() {
		return lCorgList;
	}

	public void setlCorgList(List<DnRequestBean> lCorgList) {
		this.lCorgList = lCorgList;
	}

	public DnRequestBean getWiseBean() {
		return wiseBean;
	}

	public void setWiseBean(DnRequestBean wiseBean) {
		this.wiseBean = wiseBean;
	}

	public List<DnRequestBean> getMloList() {
		return mloList;
	}

	public void setMloList(List<DnRequestBean> mloList) {
		this.mloList = mloList;
	}

	public List<DnRequestBean> getPayerList() {
		return payerList;
	}

	public void setPayerList(List<DnRequestBean> payerList) {
		this.payerList = payerList;
	}

	public List<String> getCustIdList() {
		return custIdList;
	}

	public void setCustIdList(List<String> custIdList) {
		this.custIdList = custIdList;
	}

	public List<DnRequestBean> getCustomerList() {
		return CustomerList;
	}

	public void setCustomerList(List<DnRequestBean> customerList) {
		CustomerList = customerList;
	}

	
}
