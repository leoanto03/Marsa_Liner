package com.feedertech.finance.transaction.drydock;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.master.user.UserDetail;
@Controller
@RequestMapping(value = "app/drydock")
public class DryDockController {
	@Autowired
	private DryDockService DryDockService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody DryDockResultBean getTenderList() throws Exception {
		DryDockResultBean DryDockResultBean = new DryDockResultBean();
		DryDockResultBean.setDataList(DryDockService.getTenderList());
		DryDockResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3628", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return DryDockResultBean;
	}
	@RequestMapping("/add")
	public @ResponseBody DryDockBean addTender(@RequestBody DryDockBean DryDockBean) throws Exception {
		boolean isAdded = false;
		DryDockBean  bean = new DryDockBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = DryDockService.addTender(DryDockBean, userId);
		return bean;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody DryDockResultBean getTenderCalendar(@RequestParam("code") String tenderCalendarId) throws Exception {
		DryDockResultBean DryDockResultBean = new DryDockResultBean();
		DryDockResultBean = DryDockService.getTenderCalendar(tenderCalendarId);
		DryDockResultBean.setSuccess(true);
		return DryDockResultBean;
	}
	@RequestMapping("/update")
	public @ResponseBody DryDockBean updateTenderCalendar(@RequestBody DryDockBean DryDockBean) throws Exception {
		boolean isAdded = false;
		DryDockBean bean = new DryDockBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = DryDockService.updateTenderCalendar(DryDockBean, userId);
		return bean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteTenderCalendar(@RequestBody String tenderCalendarId) throws Exception {
		boolean isDeleted = false;
		isDeleted = DryDockService.deleteTenderCalendar(tenderCalendarId);
		return isDeleted;
	}
}
