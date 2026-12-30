package com.feedertech.reports.finance.corgCustomerWise;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CorgCustomerWiseResultBean extends BasicResultBean implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	List<CorgCustomerWiseBean> lCorgList ;
	
	private CorgCustomerWiseBean wiseBean;
	private String errorMessage;

	private List<CorgCustomerWiseBean> mloList;
	private List<CorgCustomerWiseBean> payerList;
	
	List<String> custIdList;
	
	List<CorgCustomerWiseBean> CustomerList;

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public List<CorgCustomerWiseBean> getlCorgList() {
		return lCorgList;
	}

	public void setlCorgList(List<CorgCustomerWiseBean> lCorgList) {
		this.lCorgList = lCorgList;
	}

	public CorgCustomerWiseBean getWiseBean() {
		return wiseBean;
	}

	public void setWiseBean(CorgCustomerWiseBean wiseBean) {
		this.wiseBean = wiseBean;
	}

	public List<CorgCustomerWiseBean> getMloList() {
		return mloList;
	}

	public void setMloList(List<CorgCustomerWiseBean> mloList) {
		this.mloList = mloList;
	}

	public List<CorgCustomerWiseBean> getPayerList() {
		return payerList;
	}

	public void setPayerList(List<CorgCustomerWiseBean> payerList) {
		this.payerList = payerList;
	}

	public List<String> getCustIdList() {
		return custIdList;
	}

	public void setCustIdList(List<String> custIdList) {
		this.custIdList = custIdList;
	}

	public List<CorgCustomerWiseBean> getCustomerList() {
		return CustomerList;
	}

	public void setCustomerList(List<CorgCustomerWiseBean> customerList) {
		CustomerList = customerList;
	}

	
}
