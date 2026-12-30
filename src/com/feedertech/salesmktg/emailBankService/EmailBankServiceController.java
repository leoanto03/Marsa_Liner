package com.feedertech.salesmktg.emailBankService;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;

@RestController
@RequestMapping("/customerService/emailBankService")
public class EmailBankServiceController {

	@Autowired
	private EmailBankService emailService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping(value = "/getEmailBankServiceList", method = RequestMethod.POST)
	public EmailBankServiceResultBean getEmailBankServiceList(@RequestBody EmailBankServiceBean emailBankServiceBean) {
		List<EmailBankServiceBean> emailBankServiceList = new ArrayList<>();
		List<EmailBankServiceBean> emailBankServiceData = new ArrayList<>();
		EmailBankServiceResultBean emailBankServiceResultBean = new EmailBankServiceResultBean();
		try {
			emailBankServiceList = emailService.getEmailBankServiceList();
			emailBankServiceData = emailService.getEmailBankServiceData(emailBankServiceBean);
			emailBankServiceResultBean.setEmailBankServiceList(emailBankServiceList);
			emailBankServiceResultBean.setEmailBankServiceData(emailBankServiceData);
		} catch (Exception e) {

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0242", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return emailBankServiceResultBean;

	}
	
	@RequestMapping(value = "/getTDREmailBankServiceList", method = RequestMethod.POST)
	public EmailBankServiceResultBean getTDREmailBankServiceList(@RequestBody EmailBankServiceBean emailBankServiceBean) {
		List<EmailBankServiceBean> emailBankServiceList = new ArrayList<>();
		List<EmailBankServiceBean> emailBankServiceData = new ArrayList<>();
		EmailBankServiceResultBean emailBankServiceResultBean = new EmailBankServiceResultBean();
		try {
			emailBankServiceList = emailService.getTDREmailBankServiceList();
			emailBankServiceData = emailService.getTDREmailBankServiceData(emailBankServiceBean);
			emailBankServiceResultBean.setEmailBankServiceList(emailBankServiceList);
			emailBankServiceResultBean.setEmailBankServiceData(emailBankServiceData);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3744", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return emailBankServiceResultBean;

	}

	@RequestMapping(value = "/getServiceList", method = RequestMethod.POST)
	public EmailBankServiceResultBean getServiceList() {
		List<EmailBankServiceBean> serviceList = new ArrayList<>();
		EmailBankServiceResultBean emailBankServiceResultBean = new EmailBankServiceResultBean();
		try {
			serviceList = emailService.getServiceList();
			emailBankServiceResultBean.setServiceList(serviceList);
		} catch (Exception e) {

		}
		return emailBankServiceResultBean;

	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public boolean save(@RequestBody EmailBankServiceBean emailBankServiceBean) {
		boolean result = false;
		try {
			if (emailBankServiceBean.getFlag().equals("S")) {
				result = emailService.save(emailBankServiceBean);
			} else {
				result = emailService.update(emailBankServiceBean);
			}
		} catch (Exception e) {

		}
		return result;
	}
	
	@RequestMapping(value = "/savetdr", method = RequestMethod.POST)
	public boolean savetdr(@RequestBody EmailBankServiceBean emailBankServiceBean) {
		boolean result = false;
		try {
			if (emailBankServiceBean.getFlag().equals("S")) {
				result = emailService.savetdr(emailBankServiceBean);
			} else {
				result = emailService.updatetdr(emailBankServiceBean);
			}
		} catch (Exception e) {

		}
		return result;
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public boolean delete(@RequestBody EmailBankServiceBean emailBankServiceBean) {
		boolean result = false;
		try {
			result = emailService.delete(emailBankServiceBean);
		} catch (Exception e) {

		}
		return result;
	}
	@RequestMapping(value = "/checkduplication", method = RequestMethod.POST)
	public boolean checkduplication(@RequestBody EmailBankServiceBean emailBankServiceBean) {
		boolean result = false;
		try {
		 
				result = emailService.checkduplication(emailBankServiceBean);
			 
		} catch (Exception e) {

		}
		return result;
	}
	
	@RequestMapping(value = "/checkduplicationsavetdr", method = RequestMethod.POST)
	public boolean checkduplicationsavetdr(@RequestBody EmailBankServiceBean emailBankServiceBean) {
		boolean result = false;
		try {
		 
				result = emailService.checkduplicationsavetdr(emailBankServiceBean);
			 
		} catch (Exception e) {

		}
		return result;
	}
 }
