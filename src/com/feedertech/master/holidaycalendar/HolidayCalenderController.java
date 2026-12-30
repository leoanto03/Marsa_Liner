package com.feedertech.master.holidaycalendar;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "holidayCalender")
public class HolidayCalenderController {

	private static Logger LOGGER = LoggerFactory.getLogger(HolidayCalenderController.class);

	@Autowired
	HolidayCalenderService holidayCalenderService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/list")
	public @ResponseBody HolidayCalenderResultBean getHolidayList() throws CustomException {

		HolidayCalenderResultBean bunkerResultBean = new HolidayCalenderResultBean();
		try {
			bunkerResultBean.setlBunkerRequest(holidayCalenderService.getHolidayList());
			bunkerResultBean.setSuccess(true);
		} catch (Exception e) {
			bunkerResultBean.setSuccess(true);
			//LOGGER.error("Error", e);
			throw new CustomException();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3757", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return bunkerResultBean;

	}

	@RequestMapping(value = "/add")
	public @ResponseBody boolean addHoliday(@RequestBody HolidayCalenderBean objBunkerbean) throws CustomException {

		boolean isSuccess = false;
		HolidayCalenderResultBean objBunkerResult = new HolidayCalenderResultBean();
		try {
			isSuccess = holidayCalenderService.addHoliday(objBunkerbean);

			objBunkerResult.setSuccess(isSuccess);

		} catch (Exception e) {

			//LOGGER.error("Error", e);

			throw new CustomException();

		}

		return isSuccess;

	}

	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateHoliday(@RequestBody HolidayCalenderBean objBunkerbean) throws CustomException {
		boolean isSuccess = false;
		HolidayCalenderResultBean objBunkerResult = new HolidayCalenderResultBean();
		try {
			isSuccess = holidayCalenderService.updateHoliday(objBunkerbean);

			objBunkerResult.setSuccess(isSuccess);

		} catch (Exception e) {

			//LOGGER.error("Error", e);

			throw new CustomException();

		}

		return isSuccess;

	}

	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteHoliday(@RequestBody String holidayId) throws CustomException {
		boolean isDeleted = false;
		try {
			isDeleted = holidayCalenderService.deleteHoliday(holidayId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isDeleted;
	}
	
	
	@RequestMapping(value = "/holidayValues")
	public @ResponseBody HolidayCalenderResultBean getHolidayValues()
			throws CustomException {
		HolidayCalenderResultBean driverResultBean = new HolidayCalenderResultBean();
		try {
			driverResultBean = holidayCalenderService.getHolidayValues();
			if(driverResultBean.getHolidayList().size() != 0){
				driverResultBean.setSuccess(true);
			}
		} catch (Exception e) {
			driverResultBean.setSuccess(false);
			LOGGER.error("Error on Search" + e);
			throw new CustomException();
		}
		return driverResultBean;
	}
 
	
	@RequestMapping("/uploadHolidayDetails")
	public @ResponseBody HolidayCalenderResultBean uploadHolidayDetails(@RequestParam("file") MultipartFile file) throws CustomException {
 		HolidayCalenderResultBean objagencyTariffResultBean = new HolidayCalenderResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					String message  = holidayCalenderService.uploadHolidayDetails(file);
					objagencyTariffResultBean.setMessage(message);
					objagencyTariffResultBean.setSuccess(true);
				} else {
					objagencyTariffResultBean.setSuccess(false);
					System.out.println("Not a valid file format");
				}

			} else {
				objagencyTariffResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objagencyTariffResultBean;
	}
	 
}
