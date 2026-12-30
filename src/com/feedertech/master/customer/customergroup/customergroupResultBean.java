package com.feedertech.master.customer.customergroup;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class customergroupResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<customergroupBean> lcustomergroupBean;
	private List<customergroupBean> lcustomergroupBean1;

	private List<customergroupBean> lsectorgroupBean;

	private customergroupBean customerBean;
	
	
	

	public List<customergroupBean> getLcustomergroupBean1() {
		return lcustomergroupBean1;
	}

	public void setLcustomergroupBean1(List<customergroupBean> lcustomergroupBean1) {
		this.lcustomergroupBean1 = lcustomergroupBean1;
	}

	public List<customergroupBean> getLsectorgroupBean() {
		return lsectorgroupBean;
	}

	public void setLsectorgroupBean(List<customergroupBean> lsectorgroupBean) {
		this.lsectorgroupBean = lsectorgroupBean;
	}

	public List<customergroupBean> getLcustomergroupBean() {
		return lcustomergroupBean;
	}

	public void setLcustomergroupBean(List<customergroupBean> lcustomergroupBean) {
		this.lcustomergroupBean = lcustomergroupBean;
	}

	public customergroupBean getCustomerBean() {
		return customerBean;
	}

	public void setCustomerBean(customergroupBean customerBean) {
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
