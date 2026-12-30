package com.feedertech.commercial.Surveyortariff;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
@Service
public class SurveyorTariffServiceImpl implements SurveyorTariffService{
	@Autowired
	SurveyorTariffDAO SurveyorTariffDAO;

	@Override
	public List<SurveyorTariffBean> getTenderList()  throws CustomException{
		// TODO Auto-generated method stub
		return SurveyorTariffDAO.getTenderList();
	}

	@Override
	public SurveyorTariffBean addTender(SurveyorTariffBean SurveyorTariffBean, String userId)  throws CustomException  {
		// TODO Auto-generated method stub
		return SurveyorTariffDAO.addTender(SurveyorTariffBean,userId);
	}

	@Override
	public SurveyorTariffResultBean getTenderCalendar(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return SurveyorTariffDAO.getTenderCalendar(tenderCalendarId);
	}

	@Override
	public SurveyorTariffBean updateTenderCalendar(SurveyorTariffBean SurveyorTariffBean, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return SurveyorTariffDAO.updateTenderCalendar(SurveyorTariffBean,userId);
	}

	@Override
	public boolean deleteTenderCalendar(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return SurveyorTariffDAO.deleteTenderCalendar(tenderCalendarId);
	}

	
}
