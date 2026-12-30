package com.feedertech.controlscreen.payersuppliermapping;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PayerSupplierMappingResultBean extends BasicResultBean {

	private PayerSupplierMappingBean payerSupplierMappingBean;
	private String userId;
	private List<PayerSupplierMappingBean> lPayerSupplierMappingBean;

	public List<PayerSupplierMappingBean> getlPayerSupplierMappingBean() {
		return lPayerSupplierMappingBean;
	}

	public void setlPayerSupplierMappingBean(List<PayerSupplierMappingBean> lPayerSupplierMappingBean) {
		this.lPayerSupplierMappingBean = lPayerSupplierMappingBean;
	}

	public PayerSupplierMappingBean getPayerSupplierMappingBean() {
		return payerSupplierMappingBean;
	}

	public void setPayerSupplierMappingBean(PayerSupplierMappingBean payerSupplierMappingBean) {
		this.payerSupplierMappingBean = payerSupplierMappingBean;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

}
