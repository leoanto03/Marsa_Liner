package com.feedertech.salesmktg.tenderCalendar;

import java.util.List;

import com.feedertech.common.util.CustomException;


public interface TenderCalendarService {

	List<TenderCalendarBean> getTenderList() throws Exception;

	boolean addTender(TenderCalendarBean tenderCalendarBean, String userId)  throws CustomException ;

	TenderCalendarResultBean getTenderCalendar(Integer tenderCalendarId);

	boolean updateTenderCalendar(TenderCalendarBean tenderCalendarBean, String userId) throws CustomException;

	boolean deleteTenderCalendar(Integer tenderCalendarId);

	
}
