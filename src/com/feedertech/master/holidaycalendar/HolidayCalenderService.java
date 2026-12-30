package com.feedertech.master.holidaycalendar;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface HolidayCalenderService {

	public List<HolidayCalenderBean> getHolidayList() throws CustomException;

	public boolean addHoliday(HolidayCalenderBean objBunkerbean) throws CustomException;

	public boolean updateHoliday(HolidayCalenderBean objBunkerbean) throws CustomException;

	public boolean deleteHoliday(String holidayId) throws CustomException;
 
	public HolidayCalenderResultBean getHolidayValues();

	public String uploadHolidayDetails(MultipartFile file);

}
