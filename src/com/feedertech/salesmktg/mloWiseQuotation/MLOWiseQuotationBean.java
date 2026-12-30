package com.feedertech.salesmktg.mloWiseQuotation;

import java.util.List;

import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.transquotnew.TransQuotSelBean;

public class MLOWiseQuotationBean {
	private String mlo;
	private String validTo;
	private String pol;
	private String pod;
	private List<QuotationBean> quoObj;
	private List<TransQuotSelBean> tsquoObj;
	private String mloName;
	private String payerCode;
	private boolean isactive;
	private String validFrom;
	private String quotationNo;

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

	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	public boolean isIsactive() {
		return isactive;
	}

	public void setIsactive(boolean isactive) {
		this.isactive = isactive;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

	public List<TransQuotSelBean> getTsquoObj() {
		return tsquoObj;
	}

	public void setTsquoObj(List<TransQuotSelBean> tsquoObj) {
		this.tsquoObj = tsquoObj;
	}

	 

}
