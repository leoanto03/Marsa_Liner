package com.feedertech.salesmktg.fLSQuotesReport;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class FLSQuotesReportResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private FLSQuotesReportBean objMLOWiseQuotationBean;
	private List<FLSQuotesReportBean> lMLOWiseQuotationBean;

	public List<FLSQuotesReportBean> getlMLOWiseQuotationBean() {
		return lMLOWiseQuotationBean;
	}

	public void setlMLOWiseQuotationBean(List<FLSQuotesReportBean> lMLOWiseQuotationBean) {
		this.lMLOWiseQuotationBean = lMLOWiseQuotationBean;
	}

	public FLSQuotesReportBean getObjMLOWiseQuotationBean() {
		return objMLOWiseQuotationBean;
	}

	public void setObjMLOWiseQuotationBean(FLSQuotesReportBean objMLOWiseQuotationBean) {
		this.objMLOWiseQuotationBean = objMLOWiseQuotationBean;
	}

}
