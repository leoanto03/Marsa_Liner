package com.feedertech.commercial.Surveyortariff;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface SurveyorTariffService {
	List<SurveyorTariffBean> getTenderList()  throws CustomException;

	SurveyorTariffBean addTender(SurveyorTariffBean SurveyorTariffBean, String userId)  throws CustomException ;

	SurveyorTariffResultBean getTenderCalendar(String tenderCalendarId);

	SurveyorTariffBean updateTenderCalendar(SurveyorTariffBean SurveyorTariffBean, String userId) throws CustomException;

	boolean deleteTenderCalendar(String tenderCalendarId);

	
	
}
