package com.feedertech.master.general.directBillingMiscActivityType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(value = "app/directBillingMiscActivityType")
public class directBillingMiscActivityTypeController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(directBillingMiscActivityTypeController.class);

	@Autowired
	private directBillingMiscActivityTypeService objActivityMasterService;

	@RequestMapping("/list")
	public @ResponseBody directBillingMiscActivityTypeResultBean getActivityMasterList(@RequestParam("from") int offset, @RequestParam("to") int limit)
			throws Exception {
		directBillingMiscActivityTypeResultBean objPortMasterResultBean = new directBillingMiscActivityTypeResultBean();
		objPortMasterResultBean.setObjActivityMaster(objActivityMasterService.getActivityMasterList());
		objPortMasterResultBean.setSuccess(true);
		return objPortMasterResultBean;
	}

	@RequestMapping("/add")
	public @ResponseBody boolean addActivitMasterInfo(@RequestBody directBillingMiscActivityTypeBean objActivityMasterInfo) throws Exception {
		boolean isAdded = false;
		isAdded = objActivityMasterService.addActivitMasterInfo(objActivityMasterInfo);
		return isAdded;
	}

	@RequestMapping("/update")
	public @ResponseBody boolean updateActivitMasterInfo(@RequestBody directBillingMiscActivityTypeBean objActivityMasterInfo) throws Exception {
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
// edit
	@RequestMapping("/getactivityMasterInfo")
	public @ResponseBody directBillingMiscActivityTypeBean getactivityMasterInfo(@RequestParam("activityNumber") String activityNumber) throws Exception {
		directBillingMiscActivityTypeBean objResult = new directBillingMiscActivityTypeBean();
		objResult = objActivityMasterService.getactivityMasterInfo(activityNumber);
		objResult.setSuccess(true);
		return objResult;
	}

}
