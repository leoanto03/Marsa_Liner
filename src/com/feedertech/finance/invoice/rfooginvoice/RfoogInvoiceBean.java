package com.feedertech.finance.invoice.rfooginvoice;

import java.util.List;

public class RfoogInvoiceBean {
	
	private boolean success;
	private String invoiceno;
	private String id;
	private String text;
	private String message;
	private String rotationno;
	private String customer;
	private String disloadid;
	private String containerno;
	private String loaddttm;
	private String dischargedttm;
	private int noofdays;
	private String size;
	private String full_empty;	
	private String invoiceDate;
	private String payer;
	private String 	chargetype;
	private String tariffid;
	private String	currency;
	private Double  exchangerate;
	private Double  bcamount;
	private Double  tcamount;
	private String ctype;
	private String narration;
	private List<RfoogInvoiceBean> list;
	
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}
	
	public String getDisloadid() {
		return disloadid;
	}
	public void setDisloadid(String disloadid) {
		this.disloadid = disloadid;
	}
	public String getContainerno() {
		return containerno;
	}
	public void setContainerno(String containerno) {
		this.containerno = containerno;
	}
	public String getLoaddttm() {
		return loaddttm;
	}
	public void setLoaddttm(String loaddttm) {
		this.loaddttm = loaddttm;
	}
	public String getDischargedttm() {
		return dischargedttm;
	}
	public void setDischargedttm(String dischargedttm) {
		this.dischargedttm = dischargedttm;
	}
	public int getNoofdays() {
		return noofdays;
	}
	public void setNoofdays(int noofdays) {
		this.noofdays = noofdays;
	}
	public String getSize() {
		return size;
	}
	public void setSize(String size) {
		this.size = size;
	}
	public String getFull_empty() {
		return full_empty;
	}
	public void setFull_empty(String full_empty) {
		this.full_empty = full_empty;
	}

	public String getInvoiceno() {
		return invoiceno;
	}
	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}
	public String getInvoiceDate() {
		return invoiceDate;
	}
	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
	public String getRotationno() {
		return rotationno;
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
	public String getTariffid() {
		return tariffid;
	}
	public void setTariffid(String tariffid) {
		this.tariffid = tariffid;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Double getExchangerate() {
		return exchangerate;
	}
	public void setExchangerate(Double exchangerate) {
		this.exchangerate = exchangerate;
	}
	public Double getBcamount() {
		return bcamount;
	}
	public void setBcamount(Double bcamount) {
		this.bcamount = bcamount;
	}
	public Double getTcamount() {
		return tcamount;
	}
	public void setTcamount(Double tcamount) {
		this.tcamount = tcamount;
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

	public List<RfoogInvoiceBean> getList() {
		return list;
	}
	public void setList(List<RfoogInvoiceBean> list) {
		this.list = list;
	}
	public String getCtype() {
		return ctype;
	}
	public void setCtype(String ctype) {
		this.ctype = ctype;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
}
