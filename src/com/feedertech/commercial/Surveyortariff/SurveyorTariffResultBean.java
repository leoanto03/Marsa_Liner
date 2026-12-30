package com.feedertech.commercial.Surveyortariff;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;


public class SurveyorTariffResultBean extends BasicResultBean {
	private SurveyorTariffBean SurveyorTariffBean;

	public SurveyorTariffBean getSurveyorTariffBean() {
		return SurveyorTariffBean;
	}

	public void setSurveyorTariffBean(SurveyorTariffBean surveyorTariffBean) {
		SurveyorTariffBean = surveyorTariffBean;
	}
	public List<SurveyorTariffBean> getDataList() {
		return dataList;
	}

	public void setDataList(List<SurveyorTariffBean> dataList) {
		this.dataList = dataList;
	}
	private List<SurveyorTariffBean> dataList;

}
