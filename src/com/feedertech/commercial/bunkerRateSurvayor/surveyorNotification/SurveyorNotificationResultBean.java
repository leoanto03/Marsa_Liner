package com.feedertech.commercial.bunkerRateSurvayor.surveyorNotification;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SurveyorNotificationResultBean extends BasicResultBean implements Serializable {

	private String manageName;
	private String filePath;

	private List<SurveyorNotificationBean> surveyorNotificationList;

	public List<SurveyorNotificationBean> getSurveyorNotificationList() {
		return surveyorNotificationList;
	}

	public void setSurveyorNotificationList(List<SurveyorNotificationBean> surveyorNotificationList) {
		this.surveyorNotificationList = surveyorNotificationList;
	}

	public String getManageName() {
		return manageName;
	}

	public void setManageName(String manageName) {
		this.manageName = manageName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

}
