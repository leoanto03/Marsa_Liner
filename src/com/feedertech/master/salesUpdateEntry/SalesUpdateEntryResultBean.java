package com.feedertech.master.salesUpdateEntry;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;



public class SalesUpdateEntryResultBean extends BasicResultBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	private String message;
	private boolean success;
	private SalesUpdateEntryBean salesUpdateEntryBean;
	private List<SalesUpdateEntryBean> customerList;

	
	public List<SalesUpdateEntryBean> getCustomerList() {
		return customerList;
	}
	public void setCustomerList(List<SalesUpdateEntryBean> list) {
		this.customerList = list;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public SalesUpdateEntryBean getSalesUpdateEntryBean() {
		return salesUpdateEntryBean;
	}
	public void setSalesUpdateEntryBean(SalesUpdateEntryBean salesUpdateEntryBean) {
		this.salesUpdateEntryBean = salesUpdateEntryBean;
	}
	
	

}
