package com.feedertech.operations.transhipment.misccharges;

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
@RequestMapping(value = "app/misccharges")
public class MiscChargesController {
	@Autowired
	private MiscChargesService MiscChargesService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody MiscChargesResultBean getList() throws Exception {
		MiscChargesResultBean MiscChargesResultBean = new MiscChargesResultBean();
		MiscChargesResultBean.setDataList(MiscChargesService.getList());
		MiscChargesResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(beanLog,"F3614","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return MiscChargesResultBean;
	}
	@RequestMapping("/add")
	public @ResponseBody MiscChargesBean add(@RequestBody MiscChargesBean MiscChargesBean) throws Exception {
		boolean isAdded = false;
		MiscChargesBean  bean = new MiscChargesBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = MiscChargesService.add(MiscChargesBean, userId);
		return bean;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody MiscChargesResultBean getEdit(@RequestParam("id") String Id) throws Exception {
		MiscChargesResultBean MiscChargesResultBean = new MiscChargesResultBean();
		MiscChargesResultBean = MiscChargesService.getEdit(Id);
		MiscChargesResultBean.setSuccess(true);
		return MiscChargesResultBean;
	}
	
	@RequestMapping("/update")
	public @ResponseBody MiscChargesBean update(@RequestBody MiscChargesBean MiscChargesBean) throws Exception {
		boolean isAdded = false;
		MiscChargesBean bean = new MiscChargesBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = MiscChargesService.update(MiscChargesBean, userId);
		return bean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean delete(@RequestBody String Id) throws Exception {
		boolean isDeleted = false;
		isDeleted = MiscChargesService.delete(Id);
		return isDeleted;
	}
	

	
}
