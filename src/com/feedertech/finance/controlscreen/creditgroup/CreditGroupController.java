package com.feedertech.finance.controlscreen.creditgroup;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.sector.VesselSectorBean;
import com.feedertech.master.sector.VesselSectorResultBean;

@Controller
@RequestMapping(value = "finance/creditgrp")
public class CreditGroupController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CreditGroupController.class);
	@Autowired
	private CreditGroupService creditGroupService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getCustomer")
	public @ResponseBody VesselSectorResultBean getCustomer() throws CustomException {
		VesselSectorResultBean objBean = new VesselSectorResultBean();
		List<VesselSectorBean> customerList = new ArrayList<VesselSectorBean>();
		try {
			objBean = creditGroupService.getCustomer();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/save")
	public @ResponseBody CreditGroupResultBean saveCredit(@RequestBody CreditGroupBean saveBean) throws CustomException {
		CreditGroupResultBean resultBean = new CreditGroupResultBean();
		// System.out.println("controller");
		boolean sucess = false;
		sucess = creditGroupService.saveCredit(saveBean);
		resultBean.setSuccess(sucess);
		return resultBean;

	}

	@RequestMapping("/list")
	public @ResponseBody CreditGroupResultBean getList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0213","","List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		CreditGroupResultBean listBean = new CreditGroupResultBean();
		listBean = creditGroupService.getList();
		listBean.setSuccess(true);

		return listBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody CreditGroupBean getEditList(@RequestBody String id) throws Exception {
		System.out.println(id);
		CreditGroupBean resultBean = new CreditGroupBean();
		resultBean = creditGroupService.getEditList(id);

		return resultBean;

	}

	@RequestMapping("/update")
	public @ResponseBody boolean updateData(@RequestBody CreditGroupBean updateBean) throws Exception {

		boolean sucess = false;
		sucess = creditGroupService.updateData(updateBean);

		return sucess;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteData(@RequestParam("groupId") String groupId) throws Exception {
		boolean sucess = false;
		sucess = creditGroupService.deleteData(groupId);

		return sucess;

	}

	@RequestMapping("/namecheck")
	public @ResponseBody boolean nameCheck(@RequestBody String name) throws Exception {
		boolean result = false;

		result = creditGroupService.nameCheck(name);
		return result;
	}

}
