package com.feedertech.operations.agencyJobMaster;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/agencyJobMaster")
public class AgencyJobMasterController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(AgencyJobMasterController.class);

	@Autowired
	AgencyJobMasterService agencyJobService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody AgencyJobMasterResultBean getAgencyJobMasterList() throws CustomException {
		AgencyJobMasterResultBean bean = new AgencyJobMasterResultBean();
		try {
			bean.setAgencyJobMasterList(agencyJobService.getAgencyJobMasterList());
			bean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3666", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return bean;
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody AgencyJobMasterResultBean addAgencyJobMaster(@RequestBody AgencyJobMasterBean bean) {
		AgencyJobMasterResultBean beanOp = new AgencyJobMasterResultBean();
		try {
			beanOp = agencyJobService.insertAgencyJobMaster(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return beanOp;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody AgencyJobMasterBean editAgencyJobMaster(@RequestBody int agencyID) throws CustomException {
		AgencyJobMasterBean bean = new AgencyJobMasterBean();
		try {
			bean = agencyJobService.editAgencyJobMaster(agencyID);
		} catch (Exception e) {
			bean.setEdit(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody AgencyJobMasterResultBean updateAgencyJobMaster(@RequestBody AgencyJobMasterBean bean) throws CustomException {
		AgencyJobMasterResultBean beanOp = new AgencyJobMasterResultBean();
		try {
			beanOp = agencyJobService.updateAgencyJobMaster(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}
		return beanOp;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteAgencyJobMaster(@RequestBody int agencyId) throws Exception {
		boolean isDeleted = false;
		isDeleted = agencyJobService.deleteAgencyJobMaster(agencyId);
		return isDeleted;
	}
	
}
