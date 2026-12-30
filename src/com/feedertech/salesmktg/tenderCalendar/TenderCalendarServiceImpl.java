package com.feedertech.salesmktg.tenderCalendar;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class TenderCalendarServiceImpl implements TenderCalendarService {

	@Autowired
	TenderCalendarDAO tenderCalendarDAO;

	@Override
	public List<TenderCalendarBean> getTenderList()  throws CustomException{
		// TODO Auto-generated method stub
		return tenderCalendarDAO.getTenderList();
	}

	@Override
	public boolean addTender(TenderCalendarBean tenderCalendarBean, String userId)  throws CustomException  {
		// TODO Auto-generated method stub
		return tenderCalendarDAO.addTender(tenderCalendarBean,userId);
	}

	@Override
	public TenderCalendarResultBean getTenderCalendar(Integer tenderCalendarId) {
		// TODO Auto-generated method stub
		return tenderCalendarDAO.getTenderCalendar(tenderCalendarId);
	}

	@Override
	public boolean updateTenderCalendar(TenderCalendarBean tenderCalendarBean, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return tenderCalendarDAO.updateTenderCalendar(tenderCalendarBean,userId);
	}

	@Override
	public boolean deleteTenderCalendar(Integer tenderCalendarId) {
		// TODO Auto-generated method stub
		return tenderCalendarDAO.deleteTenderCalendar(tenderCalendarId);
	}
}
