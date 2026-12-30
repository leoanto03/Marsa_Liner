package com.feedertech.operations.loading.transModify;

import javax.servlet.ServletContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;

@RestController
@RequestMapping(value = "app/transModify")
public class TransModifyController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TransModifyController.class);
	@Autowired
	private TransModifyService objTransModifyService;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody TransModifyResultBean getTransLegData(@RequestBody TransModifyBean bean) {
		TransModifyResultBean transDischargeLoadResultBean = new TransModifyResultBean();

		try {

			transDischargeLoadResultBean.setTransModifyBean(objTransModifyService.getTransLegData(bean));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3458", "", "Search");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return transDischargeLoadResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody TransModifyResultBean deleteData(@RequestBody TransModifyBean bean) {
		TransModifyResultBean transDischargeLoadResultBean = new TransModifyResultBean();

		try {

			transDischargeLoadResultBean.setMessage(objTransModifyService.deleteData(bean));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			transDischargeLoadResultBean.setSuccess(true);
		}

		return transDischargeLoadResultBean;
	}
	@RequestMapping("/dpwTrans")
	public @ResponseBody TransModifyResultBean dpwTrans(@RequestBody TransModifyBean bean) {
		TransModifyResultBean transDischargeLoadResultBean = new TransModifyResultBean();

		try {

			transDischargeLoadResultBean.setList(objTransModifyService.getDPWTrans(bean));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3515", "", "Show");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return transDischargeLoadResultBean;
	}
	
	
	@RequestMapping("/dpwTransNew")
	public @ResponseBody TransModifyResultBean dpwTransNew(@RequestBody TransModifyBean bean) {
		TransModifyResultBean transDischargeLoadResultBean = new TransModifyResultBean();

		try {

			transDischargeLoadResultBean.setList(objTransModifyService.dpwTransNew(bean));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return transDischargeLoadResultBean;
	}
	
	@RequestMapping("/insertDpw")
	public @ResponseBody TransModifyResultBean insertDpw(@RequestBody TransModifyResultBean bean) {
		TransModifyResultBean transModifyResultBean = new TransModifyResultBean();

		try {

			transModifyResultBean= objTransModifyService.insertDpw(bean);
		 
		} catch (Exception e) {
			e.printStackTrace();
		}

		return transModifyResultBean;
	}
	
	
	@RequestMapping("/insertDpwNew")
	public @ResponseBody TransModifyResultBean insertDpwNew(@RequestBody TransModifyResultBean bean) {
		TransModifyResultBean transModifyResultBean = new TransModifyResultBean();

		try {

			transModifyResultBean= objTransModifyService.insertDpwNew(bean);
		 
		} catch (Exception e) {
			e.printStackTrace();
		}

		return transModifyResultBean;
	}
}
