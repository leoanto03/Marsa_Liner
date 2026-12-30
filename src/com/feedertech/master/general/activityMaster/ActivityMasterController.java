package com.feedertech.master.general.activityMaster;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(value = "app/activityMaster")
public class ActivityMasterController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ActivityMasterController.class);

	@Autowired
	private ActivityMasterService objActivityMasterService;

	@RequestMapping("/list")
	public @ResponseBody ActivityMasterResultBean getActivityMasterList(@RequestParam("from") int offset, @RequestParam("to") int limit)
			throws Exception {
		ActivityMasterResultBean objPortMasterResultBean = new ActivityMasterResultBean();
		objPortMasterResultBean.setObjActivityMaster(objActivityMasterService.getActivityMasterList());
		objPortMasterResultBean.setSuccess(true);
		return objPortMasterResultBean;
	}

	@RequestMapping("/add")
	public @ResponseBody boolean addActivitMasterInfo(@RequestBody ActivityMasterBean objActivityMasterInfo) throws Exception {
		boolean isAdded = false;
		isAdded = objActivityMasterService.addActivitMasterInfo(objActivityMasterInfo);
		return isAdded;
	}

	@RequestMapping("/update")
	public @ResponseBody boolean updateActivitMasterInfo(@RequestBody ActivityMasterBean objActivityMasterInfo) throws Exception {
		boolean isAdded = false;
		isAdded = objActivityMasterService.updateActivitMasterInfo(objActivityMasterInfo);
		return isAdded;
	}

	@RequestMapping("/deleteActivityMaster")
	public @ResponseBody boolean deleteActivitMasterInfo(@RequestBody String objActivityMasterId) throws Exception {
		boolean isDeleted = false;
		isDeleted = objActivityMasterService.deleteActivitMasterInfo(objActivityMasterId);
		return isDeleted;
	}

	@RequestMapping("/getactivityMasterInfo")
	public @ResponseBody ActivityMasterBean getactivityMasterInfo(@RequestParam("activityNumber") String activityNumber) throws Exception {
		ActivityMasterBean objResult = new ActivityMasterBean();
		objResult = objActivityMasterService.getactivityMasterInfo(activityNumber);
		objResult.setSuccess(true);
		return objResult;
	}

}
