package com.feedertech.commercial.bunkerRateSurvayor.surveyorInvoice;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class SurveyorInvoiceResultBean extends BasicResultBean {
	private List<SelectivityBean> lSelectivityBean;
	private List<SurveyorInvoiceBean> lSurveyorInvoiceBean;

	public List<SelectivityBean> getlSelectivityBean() {
		return lSelectivityBean;
	}

	public void setlSelectivityBean(List<SelectivityBean> lSelectivityBean) {
		this.lSelectivityBean = lSelectivityBean;
	}

	public List<SurveyorInvoiceBean> getlSurveyorInvoiceBean() {
		return lSurveyorInvoiceBean;
	}

	public void setlSurveyorInvoiceBean(List<SurveyorInvoiceBean> lSurveyorInvoiceBean) {
		this.lSurveyorInvoiceBean = lSurveyorInvoiceBean;
	}

}
