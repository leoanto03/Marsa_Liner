package com.feedertech.common.model;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CustomerResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<CustomerBean> lCustomerBean;

	public List<CustomerBean> getCustomerBean() {
		return lCustomerBean;
	}

	public void setCustomerBean(List<CustomerBean> lCustomerBean) {
		this.lCustomerBean = lCustomerBean;
	}

	private List<CustomerBean> lportperformance;

	private List<CustomerBean> lloading;

	private List<CustomerBean> lpayment;

	public List<CustomerBean> getLportperformance() {
		return lportperformance;
	}

	public void setLportperformance(List<CustomerBean> lportperformance) {
		this.lportperformance = lportperformance;
	}

	public List<CustomerBean> getLloading() {
		return lloading;
	}

	public void setLloading(List<CustomerBean> lloading) {
		this.lloading = lloading;
	}

	public List<CustomerBean> getLpayment() {
		return lpayment;
	}

	public void setLpayment(List<CustomerBean> lpayment) {
		this.lpayment = lpayment;
	}

}
