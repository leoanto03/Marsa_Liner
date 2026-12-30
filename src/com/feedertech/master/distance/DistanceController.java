package com.feedertech.master.distance;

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
import com.feedertech.master.country.CountryController;

@Controller
@RequestMapping(value = "app/distance")
public class DistanceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CountryController.class);

	@Autowired
	private DistanceService distanceService;

	// Save Method

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addDistance(@RequestBody DistanceBean objDistanceBean) throws CustomException {
		boolean isSuccess = false;
		DistanceResultBean objDistanceResultBean = new DistanceResultBean();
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
	public @ResponseBody DistanceBean editdistanceValues(@RequestBody String dNo) throws CustomException {
		DistanceBean distanceList = new DistanceBean();
		try {
			distanceList = distanceService.getdistanceValues(dNo);
			distanceList.setisEdit(true);
		} catch (Exception e) {
			distanceList.setisEdit(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return distanceList;
	}

	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateDistance(@RequestBody DistanceBean updateRowData) throws CustomException {
		boolean isSuccess = false;
		DistanceResultBean objDistanceResultBean = new DistanceResultBean();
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
	public @ResponseBody DistanceResultBean getDistanceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		DistanceResultBean objDistanceResultBean = new DistanceResultBean();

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

	// Type Drop Down

	@RequestMapping("/getPort")
	public @ResponseBody DistanceResultBean getPort() throws CustomException {
		DistanceResultBean objBean = null;
		try {
			objBean = distanceService.getPort();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}
	
	@RequestMapping("/getPortsDistance")
	public @ResponseBody int getPortsDistance(@RequestParam String fromPort, @RequestParam String toPort) throws CustomException {
		int distance = 0;
		
		try {
			
			distance = distanceService.getPortsDistance(fromPort, toPort);
			
		} catch (Exception e) {
			throw new CustomException();
		}
		
		return distance;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteDistance(@RequestBody String dNo) throws Exception {
		boolean isDeleted = false;
		isDeleted = distanceService.deleteDistance(dNo);
		return isDeleted;
	}
}
