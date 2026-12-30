package com.feedertech.master.payer.payergroup;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/payergroup")
public class PayergroupController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PayergroupController.class);

	@Autowired
	private PayergroupService customergroupservice;

	// Asset Add
	@RequestMapping(value = "/add")
	public @ResponseBody boolean addAssetMaster(@RequestBody PayergroupResultBean objcustomergroupResultBean1) throws CustomException, JsonParseException, JsonMappingException, IOException { // =
		boolean isAdded = false; // false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		try {
			isAdded = customergroupservice.addCustomerGroup(objcustomergroupResultBean1, userId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isAdded;
	}

	// Populate company checkbox list
	@RequestMapping("/customerCheckboxList")
	public @ResponseBody PayergroupResultBean CustomerGroupList() throws CustomException {
		PayergroupResultBean objcustomergroupResultBean = new PayergroupResultBean();

		try {
			objcustomergroupResultBean.setLcustomergroupBean(customergroupservice.getCustomerDetailsList());
			objcustomergroupResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objcustomergroupResultBean;
	}

	// Populate main table list
	@RequestMapping("/customerList")
	public @ResponseBody PayergroupResultBean CustomerList() throws CustomException {
		PayergroupResultBean objcustomergroupResultBean = new PayergroupResultBean();

		try {
			objcustomergroupResultBean.setLcustomergroupBean(customergroupservice.getCustomerList());

			objcustomergroupResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objcustomergroupResultBean;
	}

	// Asset Delete
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteCustomerGroup(@RequestBody String customergroupcode) throws Exception {
		boolean isDeleted = false;
		isDeleted = customergroupservice.deleteCustomerGroup(customergroupcode);
		return isDeleted;
	}

	// Asset Edit
	@RequestMapping(value = "/edit")
	public @ResponseBody PayergroupResultBean editCustomerGroup(@RequestBody String customergroupcode) throws Exception {
		try {
			return customergroupservice.editCustomerGroup(customergroupcode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}

	// Asset Update
	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateCustomerGroup(@RequestBody PayergroupResultBean objcustomergroupBean) throws CustomException {
		boolean isSuccess = false;
		PayergroupResultBean objcustomergroupResultBean = new PayergroupResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			isSuccess = customergroupservice.updateCustomerGroup(objcustomergroupBean, userId);
			if (isSuccess) {
				int offset = 0;
				int limit = 0;
				objcustomergroupResultBean.setLcustomergroupBean(customergroupservice.getCustomerList());
				objcustomergroupResultBean.setSuccess(true);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}
		return isSuccess;
	}

}
