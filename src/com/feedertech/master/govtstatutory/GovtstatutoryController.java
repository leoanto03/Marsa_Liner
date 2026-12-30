package com.feedertech.master.govtstatutory;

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
@RequestMapping(value = "app/govtstatutory")
public class GovtstatutoryController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(GovtstatutoryController.class);

	@Autowired
	private GovtstatutoryService govtstatutoryService;

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addGovtstatutory(@RequestBody GovtstatutoryBean objGovtstatutoryBean) throws CustomException {
		boolean isSuccess = false;
		GovtstatutoryResultBean objGovtstatutoryResultBean = new GovtstatutoryResultBean();
		try {

			isSuccess = govtstatutoryService.addGovtstatutory(objGovtstatutoryBean);
			objGovtstatutoryResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateGovtstatutory(@RequestBody GovtstatutoryBean objGovtstatutoryBean) throws CustomException {
		boolean isSuccess = false;
		GovtstatutoryResultBean objGovtstatutoryResultBean = new GovtstatutoryResultBean();
		try {

			isSuccess = govtstatutoryService.updateGovtstatutory(objGovtstatutoryBean);
			objGovtstatutoryResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteGovtStatutory(@RequestBody String statutoryCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = govtstatutoryService.deleteGovtStatutory(statutoryCode);
		return isDeleted;
	}

	// Getting List

	@RequestMapping("/list")
	public @ResponseBody GovtstatutoryResultBean getGovtStatutoryList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		GovtstatutoryResultBean objGovtstatutoryResultBean = new GovtstatutoryResultBean();

		if (offset < 5000) {
			try {
				objGovtstatutoryResultBean.setlGovtstatutoryBean(govtstatutoryService.getGovtStatutoryList(limit, offset));
				objGovtstatutoryResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objGovtstatutoryResultBean;
	}

	// Type Department Drop Down

	@RequestMapping("/getDepartment")
	public @ResponseBody GovtstatutoryResultBean getDepartment() throws CustomException {
		GovtstatutoryResultBean sDepartment = null;
		try {
			sDepartment = govtstatutoryService.getDepartment();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sDepartment;
	}

	// Type Country Drop Down

	@RequestMapping("/getCountry")
	public @ResponseBody GovtstatutoryResultBean getCountry() throws CustomException {
		GovtstatutoryResultBean sCountry = null;
		try {
			sCountry = govtstatutoryService.getCountry();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sCountry;
	}

	// Type Nature Drop Down

	@RequestMapping("/getNature")
	public @ResponseBody GovtstatutoryResultBean getNature() throws CustomException {
		GovtstatutoryResultBean sNature = null;
		try {
			sNature = govtstatutoryService.getNature();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sNature;
	}

}