package com.feedertech.master.vesselConsumption;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "app/vesselConsumption")
public class VesselConsumptionController {
	
	@Autowired
	VesselConsumptionService vesselConsumptionService;
	
	@RequestMapping(value = "/add")
	public @ResponseBody VesselConsumptionBean create(@RequestBody VesselConsumptionBean databank) {
		VesselConsumptionBean Bean = new VesselConsumptionBean();
		try {
			Bean = vesselConsumptionService.add(databank);
			// Bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return Bean;
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody VesselConsumptionResultBean getlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {

		VesselConsumptionResultBean objagencybean = new VesselConsumptionResultBean();
		try {
			objagencybean.setVesselBean(vesselConsumptionService.getList(limit, offset));
			objagencybean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objagencybean;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody VesselConsumptionBean getEdit(@RequestParam ("vesselCode") String vesselcode) throws Exception {

		VesselConsumptionBean bean = new VesselConsumptionBean();
		bean = vesselConsumptionService.getEdit(vesselcode);

		return bean;

	}
	
	@RequestMapping(value = "/update")
	public @ResponseBody VesselConsumptionBean Update(@RequestBody VesselConsumptionBean databank) {
		VesselConsumptionBean bean = new VesselConsumptionBean();
		try {
			bean = vesselConsumptionService.update(databank);
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;

	}
	
	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteline(@RequestBody String vesselCode) {
		boolean isdeleted = false;
		try {
			isdeleted = vesselConsumptionService.delete(vesselCode);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;

	}

}
