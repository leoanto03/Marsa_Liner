package com.feedertech.commercial.bunkerType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "bunkerType")
public class BunkerTypeController {

	private static Logger LOGGER = LoggerFactory.getLogger(BunkerTypeController.class);

	@Autowired
	BunkerTypeService bunkerService;

	@RequestMapping(value = "/list")
	public @ResponseBody BunkerTypeResultBean getBunkerTypeList() throws CustomException {

		BunkerTypeResultBean bunkerResultBean = new BunkerTypeResultBean();
		try {
			bunkerResultBean.setlBunkerRequest(bunkerService.getBunkerList());
			bunkerResultBean.setSuccess(true);
		} catch (Exception e) {
			bunkerResultBean.setSuccess(true);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return bunkerResultBean;

	}

	@RequestMapping(value = "/add")
	public @ResponseBody boolean addBunkerType(@RequestBody BunkerTypeBean objBunkerbean) throws CustomException {

		boolean isSuccess = false;
		BunkerTypeResultBean objBunkerResult = new BunkerTypeResultBean();
		try {
			isSuccess = bunkerService.addBunkerType(objBunkerbean);

			objBunkerResult.setSuccess(isSuccess);

		} catch (Exception e) {

			//LOGGER.error("Error", e);

			throw new CustomException();

		}

		return isSuccess;

	}

	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateBunkerType(@RequestBody BunkerTypeBean objBunkerbean) throws CustomException {
		boolean isSuccess = false;
		BunkerTypeResultBean objBunkerResult = new BunkerTypeResultBean();
		try {
			isSuccess = bunkerService.updateBunkerType(objBunkerbean);

			objBunkerResult.setSuccess(isSuccess);

		} catch (Exception e) {

			//LOGGER.error("Error", e);

			throw new CustomException();

		}

		return isSuccess;

	}

	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteBunkerType(@RequestBody String bunkerId) throws CustomException {
		boolean isDeleted = false;
		try {
			isDeleted = bunkerService.deleteBunker(bunkerId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isDeleted;
	}

	@RequestMapping(value = "/check")
	public @ResponseBody boolean checkBunkerType(@RequestBody BunkerTypeBean bunker_type) throws CustomException {
		boolean isChecked = false;

		try {
			isChecked = bunkerService.checkBunker(bunker_type);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isChecked;
	}

	@RequestMapping(value = "/checkup")
	public @ResponseBody boolean checkBunkerTypeup(@RequestBody BunkerTypeBean bunker_type) throws CustomException {
		boolean isChecked = false;

		try {
			isChecked = bunkerService.checkBunkerup(bunker_type);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isChecked;
	}

	@RequestMapping(value = "/deleteall")
	public @ResponseBody boolean deleteallBunkerType(@RequestBody String[] bunkerId) throws CustomException {
		boolean isDeleted = false;
		try {
			isDeleted = bunkerService.deleteBunkerall(bunkerId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isDeleted;
	}

}
