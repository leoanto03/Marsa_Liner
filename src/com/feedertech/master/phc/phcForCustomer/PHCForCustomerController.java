package com.feedertech.master.phc.phcForCustomer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "app/phcForCustomer")
public class PHCForCustomerController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PHCForCustomerController.class);
	
	@Autowired
	PHCForCustomerService PHCForCustomerService;
	
	@RequestMapping("/getCustomerList")
	public @ResponseBody PHCForCustomerResultBean getCustomerList() throws CustomException {
		PHCForCustomerResultBean resultBean = null;
		try {
			resultBean = PHCForCustomerService.getCustomerList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	@RequestMapping("/getPayerForCustomer")
	public @ResponseBody PHCForCustomerResultBean getPayerForCustomer(@RequestBody String customerCode) throws CustomException {
		PHCForCustomerResultBean resultBean = null;
		try {
			resultBean = PHCForCustomerService.getPayerForCustomer(customerCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	@RequestMapping("/getPayerList")
	public @ResponseBody PHCForCustomerResultBean getPayerList() throws CustomException {
		PHCForCustomerResultBean resultBean = null;
		try {
			resultBean = PHCForCustomerService.getPayerList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	@RequestMapping("/list")
	public @ResponseBody PHCForCustomerResultBean getPHCForCustomerList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		PHCForCustomerResultBean objPHCForCustomerResultBean = new PHCForCustomerResultBean();
		objPHCForCustomerResultBean.setCustomerPayerList(PHCForCustomerService.getPHCForCustomerList());
		objPHCForCustomerResultBean.setSuccess(true);
		return objPHCForCustomerResultBean;
	}
	
	@RequestMapping("/save")
	public @ResponseBody boolean savePHCForCustomer(@RequestBody PHCForCustomer objPHCForCustomer) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = PHCForCustomerService.savePHCForCustomer(objPHCForCustomer);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deletePHCForCustomer(@RequestBody PHCForCustomer objPHCForCustomer) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = PHCForCustomerService.deletePHCForCustomer(objPHCForCustomer);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}
	
}