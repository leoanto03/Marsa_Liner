package com.feedertech.commercial.bunkerRateSurvayor.surveyorNotification;

import com.feedertech.common.util.CustomException;

public interface SurveyorNotificationService {

	public SurveyorNotificationResultBean getSurveyorNotificationList(String formCode, String userId) throws Exception;
	
	public SurveyorNotificationResultBean getSurveyorNotificationArgdList(String formCode, String userId) throws Exception;
	
	
	public SurveyorNotificationResultBean getSurveyorReportList(String formDate, String toDate, String surveyorId) throws Exception;

	public SurveyorNotificationResultBean arrangeSurveyor(SurveyorNotificationBean notificationBean) throws Exception;
	
	public SurveyorNotificationResultBean arrangeWithoutSurveyor(SurveyorNotificationBean notificationBean) throws Exception;

	public SurveyorNotificationResultBean resendMailArrangedSurveyor(SurveyorNotificationBean notificationBean);

	public boolean uploadfile(SurveyorNotificationBean objSurveyorNotificationBean) throws CustomException;

	public String downloadfile(String bcNo);

	public SurveyorNotificationResultBean sendMailToMaster(SurveyorNotificationBean objBean);

}
