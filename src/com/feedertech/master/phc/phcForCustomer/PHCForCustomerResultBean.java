package com.feedertech.master.phc.phcForCustomer;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PHCForCustomerResultBean extends BasicResultBean{
	
	private List<PHCForCustomer> customerList;
	private List<PHCForCustomer> payerList;
	private List<PHCForCustomer> customerPayerList;
	
	public List<PHCForCustomer> getCustomerList() {
		return customerList;
	}
	public void setCustomerList(List<PHCForCustomer> customerList) {
		this.customerList = customerList;
	}
	public List<PHCForCustomer> getPayerList() {
		return payerList;
	}
	public void setPayerList(List<PHCForCustomer> payerList) {
		this.payerList = payerList;
	}
	public List<PHCForCustomer> getCustomerPayerList() {
		return customerPayerList;
	}
	public void setCustomerPayerList(List<PHCForCustomer> customerPayerList) {
		this.customerPayerList = customerPayerList;
	}
	
	
	
}