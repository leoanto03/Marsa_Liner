package com.feedertech.master.costcentre;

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
@RequestMapping(value = "app/costcentre")
public class CostcentreController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CostcentreController.class);

	@Autowired
	private CostcentreService costcentreService;

	// Save Method

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addCostCentre(@RequestBody CostcentreBean objCostcentreBean) throws CustomException {
		boolean isSuccess = false;
		CostcentreResultBean objCostcentreResultBean = new CostcentreResultBean();
		try {

			isSuccess = costcentreService.addCostcentre(objCostcentreBean);
			System.out.println("Result" + isSuccess);
			objCostcentreResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	// Company Drop Down

	@RequestMapping("/getCompany")
	public @ResponseBody CostcentreResultBean getCompany() throws CustomException {
		CostcentreResultBean objBean = null;
		try {
			objBean = costcentreService.getCompany();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	// Type Drop Down

	@RequestMapping("/getType")
	public @ResponseBody CostcentreResultBean getType() throws CustomException {
		CostcentreResultBean objBean = null;
		try {
			objBean = costcentreService.getType();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	// Project Drop Down

	@RequestMapping("/getProject")
	public @ResponseBody CostcentreResultBean getProject() throws CustomException {
		CostcentreResultBean objBean = null;
		try {
			objBean = costcentreService.getProject();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	// Getting List

	@RequestMapping("/list")
	public @ResponseBody CostcentreResultBean getCostCentreList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		CostcentreResultBean objCostcentreResultBean = new CostcentreResultBean();

		if (offset < 5000) {
			try {
				objCostcentreResultBean.setlCostcentreBean(costcentreService.getCostCentreList(limit, offset));
				objCostcentreResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objCostcentreResultBean;
	}
}