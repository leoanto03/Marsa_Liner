package com.feedertech.commercial.Surveyortariff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.master.user.UserDetail;
@Controller
@RequestMapping(value = "app/surveyortariff")
public class SurveyorTariffController {
	@Autowired
	private SurveyorTariffService SurveyorTariffService;

	@RequestMapping("/list")
	public @ResponseBody SurveyorTariffResultBean getTenderList() throws Exception {
		SurveyorTariffResultBean SurveyorTariffResultBean = new SurveyorTariffResultBean();
		SurveyorTariffResultBean.setDataList(SurveyorTariffService.getTenderList());
		SurveyorTariffResultBean.setSuccess(true);
		return SurveyorTariffResultBean;
	}
	@RequestMapping("/add")
	public @ResponseBody SurveyorTariffBean addTender(@RequestBody SurveyorTariffBean SurveyorTariffBean) throws Exception {
		boolean isAdded = false;
		SurveyorTariffBean  bean = new SurveyorTariffBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = SurveyorTariffService.addTender(SurveyorTariffBean, userId);
		return bean;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody SurveyorTariffResultBean getTenderCalendar(@RequestParam("code") String tenderCalendarId) throws Exception {
		SurveyorTariffResultBean SurveyorTariffResultBean = new SurveyorTariffResultBean();
		SurveyorTariffResultBean = SurveyorTariffService.getTenderCalendar(tenderCalendarId);
		SurveyorTariffResultBean.setSuccess(true);
		return SurveyorTariffResultBean;
	}
	@RequestMapping("/update")
	public @ResponseBody SurveyorTariffBean updateTenderCalendar(@RequestBody SurveyorTariffBean SurveyorTariffBean) throws Exception {
		boolean isAdded = false;
		SurveyorTariffBean bean = new SurveyorTariffBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = SurveyorTariffService.updateTenderCalendar(SurveyorTariffBean, userId);
		return bean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteTenderCalendar(@RequestBody String tenderCalendarId) throws Exception {
		boolean isDeleted = false;
		isDeleted = SurveyorTariffService.deleteTenderCalendar(tenderCalendarId);
		return isDeleted;
	}
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
