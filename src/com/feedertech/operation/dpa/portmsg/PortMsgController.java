package com.feedertech.operation.dpa.portmsg;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/portmsg")
public class PortMsgController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PortMsgController.class);

	@Autowired
	PortMsgService objPortMsgService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/vessel")
	public @ResponseBody CommonUtilityResultBean getVessel() throws CustomException {

		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		try {
			commonUtilityResultBean.setCommonUtilityBean(objPortMsgService.getVessel());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody CommonUtilityResultBean getVoyage(@RequestBody String vessel) throws CustomException {

		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		try {
			commonUtilityResultBean.setCommonUtilityBean(objPortMsgService.getVoyage(vessel));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}

	@RequestMapping("/portnetMloData")
	public @ResponseBody PortMsgResultBean getPortNetMloData() throws CustomException {

		PortMsgResultBean bean = new PortMsgResultBean();
		try {
			bean.setlPortMsgBean(objPortMsgService.getPortNetMloData());
			bean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0113", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return bean;
	}

	@RequestMapping("/slot")
	public @ResponseBody CommonUtilityResultBean getSlot() throws CustomException {

		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		try {
			commonUtilityResultBean.setCommonUtilityBean(objPortMsgService.getSlot());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}

	@RequestMapping("/voyageport")
	public @ResponseBody CommonUtilityResultBean getVoyagePort(@RequestBody String voyage) throws CustomException {

		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		try {
			commonUtilityResultBean.setCommonUtilityBean(objPortMsgService.getVoyagePort(voyage));
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return commonUtilityResultBean;
	}

	@RequestMapping("/searchData")
	public @ResponseBody PortMsgResultBean searchData(@RequestBody PortMsgBean bean) throws CustomException {

		PortMsgResultBean portMsgResultBean = new PortMsgResultBean();
		try {
			portMsgResultBean.setlPortMsgBean(objPortMsgService.searchData(bean));
			portMsgResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portMsgResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody PortMsgResultBean saveData(@RequestBody PortMsgResultBean bean) throws CustomException {

		PortMsgResultBean portMsgResultBean = new PortMsgResultBean();
		try {
			portMsgResultBean.setSuccess(objPortMsgService.insertPortMsg(bean.getlPortMsgBean(), bean.getObjPortMsgBean()));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portMsgResultBean;
	}

}
