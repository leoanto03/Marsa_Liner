package com.feedertech.commercial.eosp;


import java.util.ArrayList;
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

@Controller
@RequestMapping(value = "app/eosp")
public class EospCaptMsgController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(EospCaptMsgController.class);

	@Autowired
	private EospCaptMsgService eospCaptMsgService;

	// Getting List
	@RequestMapping("/list")
	public @ResponseBody EospCaptMsgResultBean getEospCaptMsgList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws Exception {
		EospCaptMsgResultBean objEospCaptMsgResultBean = new EospCaptMsgResultBean();
		if (offset < 5000) {
			try {
				objEospCaptMsgResultBean.setLvesselRequestBean(eospCaptMsgService.getEospCaptMsgList(limit, offset));
				objEospCaptMsgResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}

		return objEospCaptMsgResultBean;
	}
	
	@RequestMapping("/getPortList")
	public @ResponseBody EospCaptMsgResultBean getPortList() throws CustomException {
		EospCaptMsgResultBean objEospCaptMsgResultBean = new EospCaptMsgResultBean();
		List portList = new ArrayList();
		portList = eospCaptMsgService.getPortList();
		objEospCaptMsgResultBean.setPortList(portList);

		return objEospCaptMsgResultBean;
	}
	

	@RequestMapping(value = "/addVesselRequest", method = RequestMethod.POST)
	public @ResponseBody boolean insertVesselRequest(@RequestBody EospCaptMsgBean objEospCaptMsgBean) throws CustomException {
		boolean isSuccess = false;
		EospCaptMsgResultBean objEospCaptMsgResultBean = new EospCaptMsgResultBean();
		try {
			isSuccess = eospCaptMsgService.insertVesselRequest(objEospCaptMsgBean);
			objEospCaptMsgResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}
		return isSuccess;
	}

	@RequestMapping(value = "/updateDraft", method = RequestMethod.POST)
	public @ResponseBody boolean updateVesselRequestDraft(@RequestBody EospCaptMsgBean objEospCaptMsgBean) throws CustomException {
		boolean isSuccess = false;
		EospCaptMsgResultBean objEospCaptMsgResultBean = new EospCaptMsgResultBean();
		try {
			isSuccess = eospCaptMsgService.updateVesselRequestDraft(objEospCaptMsgBean);
			objEospCaptMsgResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getVesselRequest")
	public @ResponseBody EospCaptMsgResultBean getVesselRequest(@RequestParam("requestId") int requestId) throws Exception {
		EospCaptMsgResultBean objEospCaptMsgResultBean = new EospCaptMsgResultBean();
		if (requestId > 0) {
			objEospCaptMsgResultBean.setEospCaptMsgBean(eospCaptMsgService.getVesselRequest(requestId));
		}
		objEospCaptMsgResultBean.setlVesselSectorBean(eospCaptMsgService.getSector());
		return objEospCaptMsgResultBean;
	}

	@RequestMapping(value = "/updateRequestApproval", method = RequestMethod.POST)
	public @ResponseBody boolean updateRequestApproval(@RequestBody EospCaptMsgBean objEospCaptMsgBean) throws CustomException {
		boolean isSuccess = false;
		EospCaptMsgResultBean objEospCaptMsgResultBean = new EospCaptMsgResultBean();
		try {
			isSuccess = eospCaptMsgService.updateRequestApproval(objEospCaptMsgBean);
			objEospCaptMsgResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping(value = "/approved", method = RequestMethod.POST)
	public @ResponseBody boolean approved(@RequestBody EospCaptMsgBean objEospCaptMsgBean) throws CustomException {
		boolean isSuccess = false;
		EospCaptMsgResultBean objEospCaptMsgResultBean = new EospCaptMsgResultBean();
		try {

			isSuccess = eospCaptMsgService.approved(objEospCaptMsgBean);
			objEospCaptMsgResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/deleteVesselRequest")
	public @ResponseBody boolean deleteVesselRequest(@RequestParam("requestId") int requestId) throws Exception {
		boolean isDeleted = false;
		isDeleted = eospCaptMsgService.deleteVesselRequest(requestId);
		return isDeleted;
	}
}
