package com.feedertech.commercial.bunkerRateSurvayor.manageSurveyor;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class manageSurveyorResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<manageSurveyorBean> lmanageSurveyorBean;
	private List polList;

	public List getPolList() {
		return polList;
	}

	public void setPolList(List polList) {
		this.polList = polList;
	}

	public List<manageSurveyorBean> getLmanageSurveyorBean() {
		return lmanageSurveyorBean;
	}

	public void setLmanageSurveyorBean(List<manageSurveyorBean> lmanageSurveyorBean) {
		this.lmanageSurveyorBean = lmanageSurveyorBean;
	}

}
