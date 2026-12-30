package com.feedertech.salesmktg.serviceallocation;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/serviceallocation")
public class ServiceallocationController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ServiceallocationController.class);

	@Autowired
	private ServiceallocationService serviceallocationService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	// Getting List

	@RequestMapping("/list")
	public @ResponseBody ServiceallocationResultBean getServiceallocationList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		ServiceallocationResultBean objServiceallocationResultBean = new ServiceallocationResultBean();

		if (offset < 5000) {
			try {
				objServiceallocationResultBean.setlServiceallocationBean(serviceallocationService.getServiceallocationList(limit, offset));
				objServiceallocationResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F0141", "", "List");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		}
		return objServiceallocationResultBean;
	}

	// Service Drop Down

	@RequestMapping("/getService")
	public @ResponseBody List getService(@RequestParam("formCode") String formCode) throws CustomException {
		List sService = new ArrayList();
		try {
			sService = serviceallocationService.getService(formCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sService;
	}

	// vessel Drop Down

	@RequestMapping("/getVessel")
	public @ResponseBody List getVessel() throws CustomException {
		List sVessel = new ArrayList();
		try {
			sVessel = serviceallocationService.getVessel();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sVessel;
	}

	// DAO Drop Down

	@RequestMapping("/getVao")
	public @ResponseBody List getVao() throws CustomException {
		List sVao = new ArrayList();
		try {
			sVao = serviceallocationService.getVao();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sVao;
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addServiceAllocation(@RequestBody ServiceallocationRowBean objServiceallocationRowBean) throws CustomException,
			JsonParseException, JsonMappingException, IOException {
		boolean isAdded = false;
		try {
			isAdded = serviceallocationService.addServiceAllocation(objServiceallocationRowBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isAdded;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean updateServiceAllocation(@RequestBody ServiceallocationRowBean objServiceallocationRowBean) throws CustomException,
			JsonParseException, JsonMappingException, IOException {
		boolean isUpdated = false;
		try {
			isUpdated = serviceallocationService.updateServiceAllocation(objServiceallocationRowBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isUpdated;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteServiceAllocation(@RequestParam("allocId") String allocId) throws Exception {
		boolean isDeleted = false;
		isDeleted = serviceallocationService.deleteServiceAllocation(allocId);
		return isDeleted;
	}

	@RequestMapping("/edit")
	public @ResponseBody ServiceallocationRowBean getValues(@RequestBody String objallocId) throws Exception {
		ServiceallocationRowBean objServiceallocationRowBean = new ServiceallocationRowBean();
		objServiceallocationRowBean = serviceallocationService.getValues(objallocId);
		objServiceallocationRowBean.setSuccess(true);

		return objServiceallocationRowBean;
	}

}