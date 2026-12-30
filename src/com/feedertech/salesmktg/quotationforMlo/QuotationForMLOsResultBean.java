package com.feedertech.salesmktg.quotationforMlo;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class QuotationForMLOsResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<QuotationForMLOsBean> lMLOWiseQuotationBean;

	public List<QuotationForMLOsBean> getlMLOWiseQuotationBean() {
		return lMLOWiseQuotationBean;
	}

	public void setlMLOWiseQuotationBean(List<QuotationForMLOsBean> lMLOWiseQuotationBean) {
		this.lMLOWiseQuotationBean = lMLOWiseQuotationBean;
	}

}
