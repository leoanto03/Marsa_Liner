package com.feedertech.master.payer.payergroup;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PayergroupResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<PayergroupBean> lcustomergroupBean;

	private PayergroupBean customerBean;

	public List<PayergroupBean> getLcustomergroupBean() {
		return lcustomergroupBean;
	}

	public void setLcustomergroupBean(List<PayergroupBean> lcustomergroupBean) {
		this.lcustomergroupBean = lcustomergroupBean;
	}

	public PayergroupBean getCustomerBean() {
		return customerBean;
	}

	public void setCustomerBean(PayergroupBean customerBean) {
		this.customerBean = customerBean;
	}

	private String[] selected;

	public String[] getSelected() {
		return selected;
	}

	public void setSelected(String[] selected) {
		this.selected = selected;
	}

	private String[] unselected;

	public String[] getUnselected() {
		return unselected;
	}

	public void setUnselected(String[] unselected) {
		this.unselected = unselected;
	}

}
