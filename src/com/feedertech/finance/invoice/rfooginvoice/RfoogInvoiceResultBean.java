package com.feedertech.finance.invoice.rfooginvoice;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class RfoogInvoiceResultBean extends BasicResultBean {
	private List<RfoogInvoiceBean> lrfoogInvoiceBean;

	public List<RfoogInvoiceBean> getLrfoogInvoiceBean() {
		return lrfoogInvoiceBean;
	}

	public void setLrfoogInvoiceBean(List<RfoogInvoiceBean> lrfoogInvoiceBean) {
		this.lrfoogInvoiceBean = lrfoogInvoiceBean;
	}
	private boolean success;
	private String message;
	private String rotationno;
	@Override
	public boolean isSuccess() {
		return success;
	}

	@Override
	public void setSuccess(boolean success) {
		this.success = success;
	}

	@Override
	public String getMessage() {
		return message;
	}

	@Override
	public void setMessage(String message) {
		this.message = message;
	}

	public String getRotationno() {
		return rotationno;
	}

	public void setRotationno(String rotationno) {
		this.rotationno = rotationno;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getPayer() {
		return payer;
	}

	public void setPayer(String payer) {
		this.payer = payer;
	}

	public String getChargetype() {
		return chargetype;
	}

	public void setChargetype(String chargetype) {
		this.chargetype = chargetype;
	}
	private String customer;
	private String payer;
	private String 	chargetype;
}
