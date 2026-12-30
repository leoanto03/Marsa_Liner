package com.feedertech.salesmktg.mloWiseQuotation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class MLOWiseQuotationResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<MLOWiseQuotationBean> lMLOWiseQuotationBean;

	public List<MLOWiseQuotationBean> getlMLOWiseQuotationBean() {
		return lMLOWiseQuotationBean;
	}

	public void setlMLOWiseQuotationBean(List<MLOWiseQuotationBean> lMLOWiseQuotationBean) {
		this.lMLOWiseQuotationBean = lMLOWiseQuotationBean;
	}

}
