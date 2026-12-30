package com.feedertech.master.agency;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "portagency/request")
public class PortAndAgencyController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PortAndAgencyController.class);

	@Autowired
	private PortAndAgencyService portAgencyService;

	@RequestMapping("/list")
	public @ResponseBody
	PortAndAgencyResultBean getPortAndAgencyList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException {
		PortAndAgencyResultBean portAgencyResultBean = new PortAndAgencyResultBean();
		if (offset < 5000) {
			try {
				portAgencyResultBean.setlPortAndAgency(portAgencyService.getPortAndAgencyList(limit, offset));
				portAgencyResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return portAgencyResultBean;
	}

	@RequestMapping("/getDropDownValues")
	public @ResponseBody
	PortAndAgencyResultBean getdpvalues() throws CustomException {
		PortAndAgencyResultBean objResultBean = new PortAndAgencyResultBean();

		try {
			objResultBean = portAgencyService.getdpvalues();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objResultBean;
	}

	@RequestMapping(value = "/editPortAndAgency")
	public @ResponseBody
	PortAndAgency editPortAndAgency(@RequestBody int slNo) throws Exception {
		try {
			return portAgencyService.editPortAndAgency(slNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

	}

	@RequestMapping(value = "/add")
	public @ResponseBody
	boolean addPortAndAgency(@RequestBody PortAndAgency portAgency) throws Exception {
		boolean isAdded = false;
	
		try {
			isAdded = portAgencyService.addPortAndAgency(portAgency);
			return isAdded;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}

	}

	@RequestMapping(value = "/updatePortAgency")
	public @ResponseBody
	boolean updatePortAndAgency(@RequestBody PortAndAgency portAgency) throws Exception {
		boolean isUpdated = false;
		try {
			isUpdated = portAgencyService.updatePortAndAgency(portAgency);
			return isUpdated;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}

	}

	// delete
	@RequestMapping("/deletePortAndAgency")
	public @ResponseBody
	boolean deletePortAndAgency(@RequestBody int slNo) throws Exception {
		boolean isDeleted = false;
		isDeleted = portAgencyService.deletePortAndAgency(slNo);
		return isDeleted;
	}

}
