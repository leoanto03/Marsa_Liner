package com.feedertech.finance.invoice.exRate;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ExRateResultBean extends BasicResultBean implements Serializable {

	private List<ExRateListBean> lQuotationBean;
	private String dfId;

	public String getDfId() {
		return dfId;
	}

	public void setDfId(String dfId) {
		this.dfId = dfId;
	}

	public List<ExRateListBean> getlQuotationBean() {
		return lQuotationBean;
	}

	public void setlQuotationBean(List<ExRateListBean> lQuotationBean) {
		this.lQuotationBean = lQuotationBean;
	}

}