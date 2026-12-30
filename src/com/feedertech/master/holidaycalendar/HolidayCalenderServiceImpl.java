package com.feedertech.master.holidaycalendar;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

@Service
public class HolidayCalenderServiceImpl implements HolidayCalenderService {

	@Autowired
	HolidayCalenderDAO holidayCalenderDAO;

	@Override
	public List<HolidayCalenderBean> getHolidayList() throws CustomException {

		return holidayCalenderDAO.getHolidayList();
	}

	@Override
	public boolean addHoliday(HolidayCalenderBean objBunkerbean) throws CustomException {

		return holidayCalenderDAO.addHoliday(objBunkerbean);
	}

	@Override
	public boolean updateHoliday(HolidayCalenderBean objBunkerbean) throws CustomException {

		return holidayCalenderDAO.updateHoliday(objBunkerbean);
	}

	@Override
	public boolean deleteHoliday(String holidayId) throws CustomException {

		return holidayCalenderDAO.deleteHoliday(holidayId);
	}
 
	@Override
	public HolidayCalenderResultBean getHolidayValues() {
 		return  holidayCalenderDAO.getHolidayValues();
	}

	@Override
	public String uploadHolidayDetails(MultipartFile file) {
		// TODO Auto-generated method stub
		return holidayCalenderDAO.uploadHolidayDetails(file);
	}
}
