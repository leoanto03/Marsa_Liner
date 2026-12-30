package com.feedertech.operations.vesselrequest;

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
@RequestMapping(value = "app/vesselrequest")
public class VesselRequestController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselRequestController.class);

	@Autowired
	private VesselRequestService vesselRequestService;

	// Getting List
	@RequestMapping("/list")
	public @ResponseBody VesselRequestResultBean getVesselRequestList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws Exception {
		VesselRequestResultBean objVesselRequestResultBean = new VesselRequestResultBean();

		if (offset < 5000) {
			try {
				objVesselRequestResultBean.setLvesselRequestBean(vesselRequestService.getVesselRequestList(limit, offset));
				objVesselRequestResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}

		return objVesselRequestResultBean;
	}

	@RequestMapping(value = "/addVesselRequest", method = RequestMethod.POST)
	public @ResponseBody boolean insertVesselRequest(@RequestBody VesselRequestBean objVesselRequestBean) throws CustomException {
		boolean isSuccess = false;
		VesselRequestResultBean objVesselRequestResultBean = new VesselRequestResultBean();
		try {
			isSuccess = vesselRequestService.insertVesselRequest(objVesselRequestBean);
			objVesselRequestResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}
		return isSuccess;
	}

	@RequestMapping(value = "/updateDraft", method = RequestMethod.POST)
	public @ResponseBody boolean updateVesselRequestDraft(@RequestBody VesselRequestBean objVesselRequestBean) throws CustomException {
		boolean isSuccess = false;
		VesselRequestResultBean objVesselRequestResultBean = new VesselRequestResultBean();
		try {
			isSuccess = vesselRequestService.updateVesselRequestDraft(objVesselRequestBean);
			objVesselRequestResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getVesselRequest")
	public @ResponseBody VesselRequestResultBean getVesselRequest(@RequestParam("requestId") int requestId) throws Exception {
		VesselRequestResultBean objVesselRequestResultBean = new VesselRequestResultBean();
		if (requestId > 0) {
			objVesselRequestResultBean.setVesselRequestBean(vesselRequestService.getVesselRequest(requestId));
		}
		objVesselRequestResultBean.setlVesselSectorBean(vesselRequestService.getSector());
		return objVesselRequestResultBean;
	}

	@RequestMapping(value = "/updateRequestApproval", method = RequestMethod.POST)
	public @ResponseBody boolean updateRequestApproval(@RequestBody VesselRequestBean objVesselRequestBean) throws CustomException {
		boolean isSuccess = false;
		VesselRequestResultBean objVesselRequestResultBean = new VesselRequestResultBean();
		try {
			isSuccess = vesselRequestService.updateRequestApproval(objVesselRequestBean);
			objVesselRequestResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping(value = "/approved", method = RequestMethod.POST)
	public @ResponseBody boolean approved(@RequestBody VesselRequestBean objVesselRequestBean) throws CustomException {
		boolean isSuccess = false;
		VesselRequestResultBean objVesselRequestResultBean = new VesselRequestResultBean();
		try {

			isSuccess = vesselRequestService.approved(objVesselRequestBean);
			objVesselRequestResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/deleteVesselRequest")
	public @ResponseBody boolean deleteVesselRequest(@RequestParam("requestId") int requestId) throws Exception {
		boolean isDeleted = false;
		isDeleted = vesselRequestService.deleteVesselRequest(requestId);
		return isDeleted;
	}
}
