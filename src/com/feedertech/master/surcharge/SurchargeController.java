package com.feedertech.master.surcharge;

import java.io.IOException;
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

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/surcharge")
public class SurchargeController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(SurchargeController.class);

	@Autowired
	private SurchargeService objSurchargeService;

	@RequestMapping("/list")
	public @ResponseBody SurChargeResultBean getSurchargeMasterList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		SurChargeResultBean objSurChargeResultBean = new SurChargeResultBean();
		Thread.sleep(5000);
		if (offset < 5000) {
			try {
				objSurChargeResultBean.setlSurChargeBean(objSurchargeService.getSurchargeMasterList(limit, offset));
				objSurChargeResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		}
		return objSurChargeResultBean;
	}

	@RequestMapping(value = "/add")
	public @ResponseBody boolean addSuchargeMaster(@RequestBody SurchargeBean objSurchargeBean) throws CustomException, JsonParseException, JsonMappingException, IOException {
		// objVesselMasterResultBean.setSuccess(true);
		boolean isAdded = false;
		List<SurchargeBean> objSurchargeBean1 = new ArrayList<SurchargeBean>();
		SurChargeResultBean objSurChargeResultBean = new SurChargeResultBean();
		objSurchargeBean1.add(objSurchargeBean);

		try {
			isAdded = objSurchargeService.addSuchargeMaster(objSurchargeBean);

			if (isAdded) {
				try {
					int offset = 0;
					int limit = 0;
					objSurChargeResultBean.setlSurChargeBean(objSurchargeService.getSurchargeMasterList(limit, offset));
					objSurChargeResultBean.setSuccess(true);
				} catch (Exception e) {
					//LOGGER.error("Error", e);
					throw new CustomException();
				}
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return isAdded;
	}

	@RequestMapping("/getAccountHead")
	public @ResponseBody SurChargeResultBean getAccountHead() throws CustomException {
		SurChargeResultBean SurChargeResultBean = new SurChargeResultBean();
		List<SelectivityBean> AccountList = new ArrayList<SelectivityBean>();

		try {

			AccountList = objSurchargeService.getAccountHead();
			SurChargeResultBean.setAccountList(AccountList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return SurChargeResultBean;
	}

	@RequestMapping(value = "/edit")
	public @ResponseBody SurchargeBean editSurchargeMaster(@RequestBody String surchargeCode) throws Exception {

		try {
			return objSurchargeService.editSurchargeMaster(surchargeCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

	}

	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateSurchargeMaster(@RequestBody SurchargeBean objSurchargeBean) throws CustomException {
		boolean isSuccess = false;
		SurChargeResultBean objSurChargeResultBean = new SurChargeResultBean();
		try {
			System.out.println(objSurchargeBean);
			isSuccess = objSurchargeService.updateSurchargeMaster(objSurchargeBean);
			if (isSuccess) {
				int offset = 0;
				int limit = 0;
				objSurChargeResultBean.setlSurChargeBean(objSurchargeService.getSurchargeMasterList(limit, offset));
				objSurChargeResultBean.setSuccess(true);
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteSurchargeMaster(@RequestBody String surchargeCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = objSurchargeService.deleteSurchargeMaster(surchargeCode);
		return isDeleted;
	}

}
