package com.feedertech.common.VoyageSyncLog;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
@Controller
@RequestMapping(value = "app/VoyageSyncLog")

public class VoyageSyncLogController {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(VoyageSyncLogController.class);

	@Autowired
	private VoyageSyncLogService VoyageSyncLogService;
	 
	
	@RequestMapping("/list")
	public @ResponseBody VoyageSyncLogResultBean getVoyageSyncLogList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException {
		VoyageSyncLogResultBean objVoyageSyncLogResultBean = new VoyageSyncLogResultBean();
		try {
			objVoyageSyncLogResultBean.setVoyageSyncLogListBean(VoyageSyncLogService.getVoyageSyncLogList(limit, offset));
			objVoyageSyncLogResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objVoyageSyncLogResultBean;
	}
	
	
	@RequestMapping("/getSafeenLogList")
	public @ResponseBody VoyageSyncLogResultBean getSafeenLogList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException {
		VoyageSyncLogResultBean objVoyageSyncLogResultBean = new VoyageSyncLogResultBean();
		try {
			objVoyageSyncLogResultBean.setVoyageSyncLogListBean(VoyageSyncLogService.getSafeenLogList(limit, offset));
			objVoyageSyncLogResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objVoyageSyncLogResultBean;
	}
	
	@RequestMapping(value = "/discription", method = RequestMethod.GET)
	public @ResponseBody VoyageSyncLogBean discription(@RequestParam("logid") Integer logid) {
		VoyageSyncLogBean objResultBean = new VoyageSyncLogBean();
		try {
			objResultBean = VoyageSyncLogService.getdiscription(logid);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}
	
	@RequestMapping("/masterlist")
	public @ResponseBody VoyageSyncLogResultBean getMasterSyncLogList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException {
		VoyageSyncLogResultBean objVoyageSyncLogResultBean = new VoyageSyncLogResultBean();
		try {
			objVoyageSyncLogResultBean.setMastersynclogListBean(VoyageSyncLogService.getMasterSyncLogList(limit, offset));
			objVoyageSyncLogResultBean.setSuccess(true);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objVoyageSyncLogResultBean;
	}
	
	@RequestMapping(value = "/masterdiscription", method = RequestMethod.GET)
	public @ResponseBody MasterSyncLogBean Masterdiscription(@RequestParam("logid") Integer logid) {
		MasterSyncLogBean objResultBean = new MasterSyncLogBean();
		try {
			objResultBean = VoyageSyncLogService.getmasterdiscription(logid);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return objResultBean;

	}
}