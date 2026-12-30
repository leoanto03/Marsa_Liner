package com.feedertech.salesmktg.transquot;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TransQuotResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List ldata;

	private List<TransQuotBean> lTransQuotBean;

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

	public List<TransQuotBean> getlTransQuotBean() {
		return lTransQuotBean;
	}

	public void setlTransQuotBean(List<TransQuotBean> lTransQuotBean) {
		this.lTransQuotBean = lTransQuotBean;
	}

}
