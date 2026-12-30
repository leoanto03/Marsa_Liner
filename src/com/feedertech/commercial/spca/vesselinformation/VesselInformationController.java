package com.feedertech.commercial.spca.vesselinformation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/vesselinformation")
public class VesselInformationController {
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselInformationController.class);

	@Autowired
	private VesselInformationService vesselInformationService;

	@RequestMapping("/list")
	public @ResponseBody VesselInformationResultBean getDisbursementAccList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException {
		final Logger LOGGER = LoggerFactory.getLogger(VesselInformationResultBean.class);
		VesselInformationResultBean vesselInformationResultBean = new VesselInformationResultBean();

		try {
			vesselInformationResultBean.setVesselInformationDtlBean(vesselInformationService.getVesselInformationList());
			vesselInformationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return vesselInformationResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody VesselInformationResultBean saveVesselInformaiton(@RequestBody VesselInformationBean vesselInformationBean) throws CustomException {
		VesselInformationResultBean vesselInformationResultBean = new VesselInformationResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			vesselInformationResultBean.setVesselInformationDtlBean(vesselInformationService.saveVesselInformaiton(vesselInformationBean, userId));
			vesselInformationResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return vesselInformationResultBean;
	}

	@RequestMapping("/update")
	public @ResponseBody VesselInformationResultBean updateVesselInformaiton(@RequestBody VesselInformationBean vesselInformationBean) throws CustomException {
		VesselInformationResultBean vesselInformationResultBean = new VesselInformationResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			vesselInformationResultBean.setVesselInformationDtlBean(vesselInformationService.updateVesselInformaiton(vesselInformationBean, userId));
			vesselInformationResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return vesselInformationResultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody VesselInformationBean editVesselInformaiton(@RequestBody int vesselInfoId) throws CustomException {
		VesselInformationBean vesselInformationBean = new VesselInformationBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			vesselInformationBean = vesselInformationService.editVesselInformaiton(vesselInfoId, userId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return vesselInformationBean;
	}
}
