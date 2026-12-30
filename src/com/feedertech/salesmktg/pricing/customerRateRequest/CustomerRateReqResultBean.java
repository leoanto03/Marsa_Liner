package com.feedertech.salesmktg.pricing.customerRateRequest;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class CustomerRateReqResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<CustomerRateReqBean> lCustomerRateReqBean;
	private List<SelectivityBean> ownerList;
	private CustomerRateReqBean bCustomerRateReqBean;
	private List<String> list;

	public List<CustomerRateReqBean> getlCustomerRateReqBean() {
		return lCustomerRateReqBean;
	}

	public void setlCustomerRateReqBean(List<CustomerRateReqBean> lCustomerRateReqBean) {
		this.lCustomerRateReqBean = lCustomerRateReqBean;
	}

	public List<SelectivityBean> getOwnerList() {
		return ownerList;
	}

	public void setOwnerList(List<SelectivityBean> ownerList) {
		this.ownerList = ownerList;
	}

	public CustomerRateReqBean getbCustomerRateReqBean() {
		return bCustomerRateReqBean;
	}

	public void setbCustomerRateReqBean(CustomerRateReqBean bCustomerRateReqBean) {
		this.bCustomerRateReqBean = bCustomerRateReqBean;
	}

	public List<String> getList() {
		return list;
	}

	public void setList(List<String> list) {
		this.list = list;
	}

}