package com.feedertech.master.location;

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
@RequestMapping(value = "app/location")
public class LocationController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(LocationController.class);

	@Autowired
	private LocationService distanceService;

	// Save Method

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addDistance(@RequestBody LocationBean objDistanceBean) throws CustomException {
		boolean isSuccess = false;
		LocationResultBean objDistanceResultBean = new LocationResultBean();
		try {

			isSuccess = distanceService.addDistance(objDistanceBean);
			System.out.println("Result" + isSuccess);
			objDistanceResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/edit")
	public @ResponseBody LocationBean editdistanceValues(@RequestBody String locationCode) throws CustomException {
		LocationBean distanceList = new LocationBean();
		try {
			distanceList = distanceService.getdistanceValues(locationCode);
			distanceList.setEdit(true);
		} catch (Exception e) {
			distanceList.setEdit(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return distanceList;
	}
	
	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateDistance(@RequestBody LocationBean updateRowData) throws CustomException {
		boolean isSuccess = false;
		LocationResultBean objDistanceResultBean = new LocationResultBean();
		try {

			isSuccess = distanceService.updateDistance(updateRowData);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	// Getting List

	@RequestMapping("/list")
	public @ResponseBody LocationResultBean getDistanceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		LocationResultBean objDistanceResultBean = new LocationResultBean();

		if (offset < 5000) {
			try {
				objDistanceResultBean.setlDistanceBean(distanceService.getDistanceList(limit, offset));
				objDistanceResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objDistanceResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteDistance(@RequestBody String locationCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = distanceService.deleteDistance(locationCode);
		return isDeleted;
	}
}
