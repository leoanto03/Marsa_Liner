package com.feedertech.master.consignee;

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
@RequestMapping(value = "app/consignee")
public class ConsigneeController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ConsigneeController.class);
	@Autowired
	private ConsigneeService consigneeService;

	// Save Method

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody
	boolean addCostCentre(@RequestBody ConsigneeBean objConsigneeBean) throws CustomException {
		boolean isSuccess = false;
		ConsigneeResultBean objConsigneeResultBean = new ConsigneeResultBean();
		try {

			isSuccess = consigneeService.addconsignee(objConsigneeBean);
			System.out.println("Result" + isSuccess);
			objConsigneeResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	// Getting List

	@RequestMapping("/list")
	public @ResponseBody
	ConsigneeResultBean getConsigneeList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		ConsigneeResultBean objConsigneeResultBean = new ConsigneeResultBean();

		if (offset < 5000) {
			try {
				objConsigneeResultBean.setlConsigneeBean(consigneeService.getConsigneeList(limit, offset));
				objConsigneeResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objConsigneeResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody
	boolean deleteConfigee(@RequestBody String conId) throws Exception {
		boolean isDeleted = false;
		isDeleted = consigneeService.deleteConfigee(conId);
		return isDeleted;
	}

	/*
	 * // delete
	 * 
	 * @RequestMapping(value = "/delete") public @ResponseBody boolean
	 * deleteConfignee(@RequestParam("conId") String conId) throws
	 * CustomException { boolean isDeleted = false; try { isDeleted =
	 * consigneeService.deleteConfigee(conId); } catch (Exception e) {
	 * //LOGGER.error("Error", e); throw new CustomException(); }
	 * 
	 * return isDeleted; }
	 */
	// update

	@RequestMapping(value = "/update")
	public @ResponseBody
	boolean updateConsignee(@RequestBody ConsigneeBean objConsigneeBean) throws CustomException {
		boolean isSuccess = false;
		ConsigneeResultBean objConsigneeResultBean = new ConsigneeResultBean();
		try {

			isSuccess = consigneeService.updateConsignee(objConsigneeBean);
			objConsigneeResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

}