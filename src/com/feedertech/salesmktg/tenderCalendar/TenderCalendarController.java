package com.feedertech.salesmktg.tenderCalendar;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/tenderCalendar")
public class TenderCalendarController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TenderCalendarController.class);

	@Autowired
	private TenderCalendarService tenderCalendarService;

	@RequestMapping("/list")
	public @ResponseBody TenderCalendarResultBean getTenderList(@RequestParam("from") int offset, @RequestParam("to") int limit) throws Exception {
		TenderCalendarResultBean tenderCalendarResultBean = new TenderCalendarResultBean();
		tenderCalendarResultBean.setTenderCalendarList(tenderCalendarService.getTenderList());
		tenderCalendarResultBean.setSuccess(true);
		return tenderCalendarResultBean;
	}
	@RequestMapping("/add")
	public @ResponseBody boolean addTender(@RequestBody TenderCalendarBean tenderCalendarBean) throws Exception {
		boolean isAdded = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		isAdded = tenderCalendarService.addTender(tenderCalendarBean, userId);
		return isAdded;
	}
	
	@RequestMapping("/getTenderCalendar")
	public @ResponseBody TenderCalendarResultBean getTenderCalendar(@RequestParam("tenderCalendarId") Integer tenderCalendarId) throws Exception {
		TenderCalendarResultBean tenderCalendarResultBean = new TenderCalendarResultBean();
		tenderCalendarResultBean = tenderCalendarService.getTenderCalendar(tenderCalendarId);
		tenderCalendarResultBean.setSuccess(true);
		return tenderCalendarResultBean;
	}
	@RequestMapping("/update")
	public @ResponseBody boolean updateTenderCalendar(@RequestBody TenderCalendarBean tenderCalendarBean) throws Exception {
		boolean isAdded = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		isAdded = tenderCalendarService.updateTenderCalendar(tenderCalendarBean, userId);
		return isAdded;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteTenderCalendar(@RequestBody Integer tenderCalendarId) throws Exception {
		boolean isDeleted = false;
		isDeleted = tenderCalendarService.deleteTenderCalendar(tenderCalendarId);
		return isDeleted;
	}

}
