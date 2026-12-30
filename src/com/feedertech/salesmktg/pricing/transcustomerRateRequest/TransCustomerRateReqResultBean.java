package com.feedertech.salesmktg.pricing.transcustomerRateRequest;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class TransCustomerRateReqResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<TransCustomerRateReqBean> lTransCustomerRateReqBean;
	private List<SelectivityBean> ownerList;
	private TransCustomerRateReqBean bTransCustomerRateReqBean;
	public List<TransCustomerRateReqBean> getlTransCustomerRateReqBean() {
		return lTransCustomerRateReqBean;
	}
	public void setlTransCustomerRateReqBean(List<TransCustomerRateReqBean> lTransCustomerRateReqBean) {
		this.lTransCustomerRateReqBean = lTransCustomerRateReqBean;
	}
	public List<SelectivityBean> getOwnerList() {
		return ownerList;
	}
	public void setOwnerList(List<SelectivityBean> ownerList) {
		this.ownerList = ownerList;
	}
	public TransCustomerRateReqBean getbTransCustomerRateReqBean() {
		return bTransCustomerRateReqBean;
	}
	public void setbTransCustomerRateReqBean(TransCustomerRateReqBean bTransCustomerRateReqBean) {
		this.bTransCustomerRateReqBean = bTransCustomerRateReqBean;
	}


}