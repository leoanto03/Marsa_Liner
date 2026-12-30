package com.feedertech.salesmktg.quotationforMlo;

import java.util.List;

import com.feedertech.salesmktg.quotation.QuotationBean;

public class QuotationForMLOsBean {
	private String mlo;
	private String validTo;
	private String pol;
	private String pod;
	private List<QuotationBean> quoObj;
	private String mloName;
	private String payer;
	private String validFrom;
	private String service;
	private String filename;
	private String formcode;
	private String quotationType;
	private String customerType;
	private String polIso;
	private String podIso;
	private String servicehub;
	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public List<QuotationBean> getQuoObj() {
		return quoObj;
	}

	public void setQuoObj(List<QuotationBean> quoObj) {
		this.quoObj = quoObj;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getPayer() {
		return payer;
	}

	public void setPayer(String payer) {
		this.payer = payer;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getFormcode() {
		return formcode;
	}

	public void setFormcode(String formcode) {
		this.formcode = formcode;
	}

	public String getQuotationType() {
		return quotationType;
	}

	public void setQuotationType(String quotationType) {
		this.quotationType = quotationType;
	}

	public String getCustomerType() {
		return customerType;
	}

	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}

	public String getPolIso() {
		return polIso;
	}

	public void setPolIso(String polIso) {
		this.polIso = polIso;
	}

	public String getPodIso() {
		return podIso;
	}

	public void setPodIso(String podIso) {
		this.podIso = podIso;
	}

	public String getServicehub() {
		return servicehub;
	}

	public void setServicehub(String servicehub) {
		this.servicehub = servicehub;
	}

}
