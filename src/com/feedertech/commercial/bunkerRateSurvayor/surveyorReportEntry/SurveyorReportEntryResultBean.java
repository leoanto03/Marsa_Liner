package com.feedertech.commercial.bunkerRateSurvayor.surveyorReportEntry;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class SurveyorReportEntryResultBean extends BasicResultBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2346677572825201802L;

	private List<SurveyorReportEntryBean> lSurveyorReportEntryBean;

	private List<SelectivityBean> lSelectivityBean;

	public List<SurveyorReportEntryBean> getlSurveyorReportEntryBean() {
		return lSurveyorReportEntryBean;
	}

	public void setlSurveyorReportEntryBean(List<SurveyorReportEntryBean> lSurveyorReportEntryBean) {
		this.lSurveyorReportEntryBean = lSurveyorReportEntryBean;
	}

	public List<SelectivityBean> getlSelectivityBean() {
		return lSelectivityBean;
	}

	public void setlSelectivityBean(List<SelectivityBean> lSelectivityBean) {
		this.lSelectivityBean = lSelectivityBean;
	}

}
