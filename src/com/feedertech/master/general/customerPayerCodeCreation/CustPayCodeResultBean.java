package com.feedertech.master.general.customerPayerCodeCreation;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CustPayCodeResultBean extends BasicResultBean{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private CustPayCodeBean custPayBean;
	private List<CustPayCodeBean> lCustomerDet;
	private Integer oldcount;
	

	public Integer getOldcount() {
		return oldcount;
	}

	public void setOldcount(Integer oldcount) {
		this.oldcount = oldcount;
	}

	public List<CustPayCodeBean> getlCustomerDet() {
		return lCustomerDet;
	}

	public void setlCustomerDet(List<CustPayCodeBean> lCustomerDet) {
		this.lCustomerDet = lCustomerDet;
	}

	public CustPayCodeBean getCustPayBean() {
		return custPayBean;
	}

	public void setCustPayBean(CustPayCodeBean custPayBean) {
		this.custPayBean = custPayBean;
	}
	
	
}
