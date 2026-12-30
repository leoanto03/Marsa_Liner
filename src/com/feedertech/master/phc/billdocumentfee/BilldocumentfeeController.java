package com.feedertech.master.phc.billdocumentfee;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/billdocument")
public class BilldocumentfeeController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BilldocumentfeeController.class);
	@Autowired
	private BilldocumentfeeService billdocumentfeeService;

	// Getting List

	@RequestMapping("/list")
	public @ResponseBody
	BilldocumentfeeResultBean getBillList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		BilldocumentfeeResultBean objBilldocumentfeeResultBean = new BilldocumentfeeResultBean();

		if (offset < 5000) {
			try {
				objBilldocumentfeeResultBean.setlBilldocumentfeeResultBean(billdocumentfeeService.getBillList(limit, offset));
				objBilldocumentfeeResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objBilldocumentfeeResultBean;
	}

	// Save Method

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody
	boolean addBilldoc(@RequestBody BilldocumentfeeBean objBilldocumentfeeBean) throws CustomException {
		boolean isSuccess = false;
		BilldocumentfeeResultBean objBilldocumentfeeResultBean = new BilldocumentfeeResultBean();
		try {

			isSuccess = billdocumentfeeService.addBilldoc(objBilldocumentfeeBean);
			System.out.println("Result" + isSuccess);
			objBilldocumentfeeResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getLocationName")
	public @ResponseBody
	BilldocumentfeeResultBean getLocationName() throws CustomException {
		BilldocumentfeeResultBean objBean = null;
		try {
			objBean = billdocumentfeeService.getLocationName();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	// Type Drop Down

	@RequestMapping("/getMLO")
	public @ResponseBody
	BilldocumentfeeResultBean getMLO() throws CustomException {
		BilldocumentfeeResultBean objBean = null;
		try {
			objBean = billdocumentfeeService.getMLO();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody
	boolean deletebill(@RequestBody String feeId) throws Exception {
		boolean isDeleted = false;
		isDeleted = billdocumentfeeService.deletebill(feeId);
		return isDeleted;
	}

	// edit
	@RequestMapping("/edit")
	public @ResponseBody
	BilldocumentfeeBean editbillValues(@RequestBody String feeId) throws CustomException {
		BilldocumentfeeBean billList = new BilldocumentfeeBean();
		try {
			billList = billdocumentfeeService.getbillValues(feeId);
			billList.setisEdit(true);
		} catch (Exception e) {
			billList.setisEdit(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return billList;
	}

	// update

	@RequestMapping(value = "/update")
	public @ResponseBody
	boolean updatebill(@RequestBody BilldocumentfeeBean objBilldocumentfeeBean) throws CustomException {
		boolean isSuccess = false;
		BilldocumentfeeResultBean objBilldocumentfeeResultBean = new BilldocumentfeeResultBean();
		try {

			isSuccess = billdocumentfeeService.updatebill(objBilldocumentfeeBean);
			objBilldocumentfeeResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

}
