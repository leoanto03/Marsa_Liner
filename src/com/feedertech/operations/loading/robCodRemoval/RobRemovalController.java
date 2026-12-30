package com.feedertech.operations.loading.robCodRemoval;

import java.util.List;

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
@RequestMapping(value = "app/robcodremoval")
public class RobRemovalController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CountryController.class);

	@Autowired
	private RobRemovalService distanceService;

	// Save Method

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody RobRemovalResultBean addDistance(@RequestBody List<RobRemovalBean> objDistanceBean) throws CustomException {
		boolean isSuccess = false;
		RobRemovalResultBean objDistanceResultBean = new RobRemovalResultBean();
		try {

			objDistanceResultBean = distanceService.addDistance(objDistanceBean);
			isSuccess =true;
			System.out.println("Result" + isSuccess);
			objDistanceResultBean.setSuccess(isSuccess);
			

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return objDistanceResultBean;
	}


	// Getting List 

	@RequestMapping("/list")
	public @ResponseBody RobRemovalResultBean getRobList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		RobRemovalResultBean objDistanceResultBean = new RobRemovalResultBean();

		if (offset < 5000) {
			try {
				objDistanceResultBean.setlRobBean(distanceService.getRobList(limit, offset));
				objDistanceResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objDistanceResultBean;
	}

	


}
