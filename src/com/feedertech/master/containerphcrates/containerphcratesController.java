package com.feedertech.master.containerphcrates;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/containerphcrates")
public class containerphcratesController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(containerphcratesController.class);

	@Autowired
	private containerphcratesService containerphcratesService;

	// Fetching location drop down
	@RequestMapping("/getlocation")
	public @ResponseBody List getLocation() throws CustomException {
		List sVessel = new ArrayList();
		try {
			sVessel = containerphcratesService.getlocation();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sVessel;
	}

	// Fetching container type drop down
	@RequestMapping("/getcontainertype")
	public @ResponseBody List getContainertype() throws CustomException {
		List sVessel = new ArrayList();
		try {
			sVessel = containerphcratesService.getcontainertype();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sVessel;
	}

	// Fetching portisocode drop down
	@RequestMapping("/getportisocode")
	public @ResponseBody List getPortISOCode() throws CustomException {
		List sVessel = new ArrayList();
		try {
			sVessel = containerphcratesService.getportisocode();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sVessel;
	}

	// Populate Grid
	@RequestMapping("/list")
	public @ResponseBody containerphcratesResultBean containerphcratesList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException {
		containerphcratesResultBean objcontainerphcratesResultBean = new containerphcratesResultBean();
		if (offset < 5000) {
			try {
				objcontainerphcratesResultBean.setlcontainerphcratesBean(containerphcratesService.getcontainerphcratesList(limit, offset));
				objcontainerphcratesResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objcontainerphcratesResultBean;
	}

	// Container PHC Rate Add
	@RequestMapping(value = "/add")
	public @ResponseBody boolean addContainerPHCRate(@RequestBody containerphcratesBean objcontainerphcratesBean1) throws CustomException, JsonParseException, JsonMappingException, IOException { // objVesselMasterResultBean.setSuccess(true);
		// boolean
		boolean isAdded = false; // false;
		List<containerphcratesBean> objAssetMasterBean = new ArrayList<containerphcratesBean>();
		containerphcratesResultBean objcontainerphcratesResultBean = new containerphcratesResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		objAssetMasterBean.add(objcontainerphcratesBean1);
		try {
			isAdded = containerphcratesService.addContainerPHCRate(objAssetMasterBean, userId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isAdded;
	}

	// Container PHC Rate Edit
	@RequestMapping(value = "/edit")
	public @ResponseBody containerphcratesBean editcontainerphcrates(@RequestBody String phc_rate_id) throws Exception {
		try {
			return containerphcratesService.editContainerPHCRate(phc_rate_id);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}

	// Container PHC Rate Update
	@RequestMapping(value = "/update")
	public @ResponseBody boolean updatecontainerphcrates(@RequestBody containerphcratesBean objcontainerphcratesBean) throws CustomException {
		boolean isSuccess = false;
		containerphcratesResultBean objcontainerphcratesResultBean = new containerphcratesResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			isSuccess = containerphcratesService.updateContainerPHCRate(objcontainerphcratesBean, userId);
			if (isSuccess) {
				int offset = 0;
				int limit = 0;
				objcontainerphcratesResultBean.setlcontainerphcratesBean(containerphcratesService.getcontainerphcratesList(limit, offset));
				objcontainerphcratesResultBean.setSuccess(true);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}
		return isSuccess;
	}

	// Container PHC Rate Delete
	@RequestMapping("/delete")
	public @ResponseBody boolean deletecontainerphcrates(@RequestBody String phcrateid) throws Exception {
		boolean isDeleted = false;
		isDeleted = containerphcratesService.deleteContainerPHCRate(phcrateid);
		return isDeleted;
	}
}
