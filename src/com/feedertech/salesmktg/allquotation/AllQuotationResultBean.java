package com.feedertech.salesmktg.allquotation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class AllQuotationResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<AllQuotationBean> lQuotationBean;
	private List ldata;
	private String emailids;

	public List<AllQuotationBean> getlQuotationBean() {
		return lQuotationBean;
	}

	public void setlQuotationBean(List<AllQuotationBean> lQuotationBean) {
		this.lQuotationBean = lQuotationBean;
	}

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

	public String getEmailids() {
		return emailids;
	}

	public void setEmailids(String emailids) {
		this.emailids = emailids;
	}

}
