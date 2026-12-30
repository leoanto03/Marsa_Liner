package com.feedertech.commercial.bunkerRateSurvayor.surveyorNotification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class SurveyorNotificationServiceImpl implements SurveyorNotificationService {

	@Autowired
	SurveyorNotificationDAO surveyorNotificationDAO;

	@Override
	public SurveyorNotificationResultBean getSurveyorNotificationList(String formCode, String userId) throws Exception {
		return surveyorNotificationDAO.getSurveyorNotificationList(formCode, userId);
	}
	
	@Override
	public SurveyorNotificationResultBean getSurveyorNotificationArgdList(String formCode, String userId) throws Exception {
		return surveyorNotificationDAO.getSurveyorNotificationArgdList(formCode, userId);
	}
	
	@Override
	public SurveyorNotificationResultBean getSurveyorReportList(String formDate, String toDate, String surveyorId) throws Exception {
		return surveyorNotificationDAO.getSurveyorReportList(formDate, toDate,surveyorId);
	}
	

	@Override
	public SurveyorNotificationResultBean arrangeSurveyor(SurveyorNotificationBean notificationBean) throws Exception {
		return surveyorNotificationDAO.arrangeSurveyor(notificationBean);
	}
	
	@Override
	public SurveyorNotificationResultBean arrangeWithoutSurveyor(SurveyorNotificationBean notificationBean) throws Exception {
		return surveyorNotificationDAO.arrangeWithoutSurveyor(notificationBean);
	}
	

	@Override
	public SurveyorNotificationResultBean resendMailArrangedSurveyor(SurveyorNotificationBean notificationBean) {
		return surveyorNotificationDAO.resendMailArrangedSurveyor(notificationBean);
	}

	@Override
	public boolean uploadfile(SurveyorNotificationBean objSurveyorNotificationBean) throws CustomException {
		return surveyorNotificationDAO.uploadFile(objSurveyorNotificationBean);
	}

	@Override
	public String downloadfile(String bcNo) {
		return surveyorNotificationDAO.downloadfile(bcNo);
	}

	@Override
	public SurveyorNotificationResultBean sendMailToMaster(SurveyorNotificationBean objBean) {
		return surveyorNotificationDAO.sendMailToMaster(objBean);
	}

}
