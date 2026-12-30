package com.feedertech.salesmktg.transquotnew;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TransQuotSelResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List ldata;

	private List<TransQuotSelBean> lTransQuotBean;
	
	private String quotationNo;

	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

	public List<TransQuotSelBean> getlTransQuotBean() {
		return lTransQuotBean;
	}

	public void setlTransQuotBean(List<TransQuotSelBean> lTransQuotBean) {
		this.lTransQuotBean = lTransQuotBean;
	}

}
