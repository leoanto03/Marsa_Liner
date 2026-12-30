package com.feedertech.commercial.bunkerRateSurvayor.surveyorNotification;

import java.io.Serializable;

import com.feedertech.common.util.BasicResultBean;

public class SurveyorReportBean extends BasicResultBean implements Serializable {

	private String fromDate;
	private String toDate;
	private String surveyor;
	
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public String getSurveyor() {
		return surveyor;
	}
	public void setSurveyor(String surveyor) {
		this.surveyor = surveyor;
	}

	

}
