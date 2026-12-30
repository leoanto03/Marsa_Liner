package com.feedertech.common.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.model.CustomerResultBean;
import com.feedertech.common.service.CustomerService;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/customer")
public class CustomerController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CustomerController.class);

	@Autowired
	private CustomerService customerService;

	@RequestMapping("/list")
	public @ResponseBody CustomerResultBean getcustomer(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException {
		CustomerResultBean objCustomerResultBean = new CustomerResultBean();
		if (offset < 5000) {
			try {
				objCustomerResultBean.setCustomerBean(customerService.getcustomer(limit, offset));
				objCustomerResultBean.setLportperformance(customerService.getPortPerformance(limit, offset));
				objCustomerResultBean.setLloading(customerService.getLoadingDetails(limit, offset));
				objCustomerResultBean.setLpayment(customerService.getPaymentDetails(limit, offset));
				objCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objCustomerResultBean;
	}

}
