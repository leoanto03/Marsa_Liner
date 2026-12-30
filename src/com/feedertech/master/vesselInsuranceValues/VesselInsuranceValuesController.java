package com.feedertech.master.vesselInsuranceValues;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.model.SelectivityBean;

@RestController
@RequestMapping(value = "/api/vesselInsuranceValues")
public class VesselInsuranceValuesController {

	@Autowired
	private VesselInsuranceValuesService service;

	@RequestMapping("/list")
	public List<VesselInsuranceValuesBean> getList() {
		return service.getList();
	}

	@RequestMapping("/vesselDropdown")
	public List<SelectivityBean> getVesselDropdown() {
		return service.getVesselDropdown();
	}

	@RequestMapping("/getByVessel")
	public VesselInsuranceValuesBean getByVesselCode(@RequestParam("vesselCode") String vesselCode) {
		return service.getByVesselCode(vesselCode);
	}

	@RequestMapping(value = "/insert", method = RequestMethod.POST)
	public @ResponseBody VesselInsuranceValuesBean insert(@RequestBody VesselInsuranceValuesBean bean) {
		VesselInsuranceValuesBean result = new VesselInsuranceValuesBean();
		try { result = service.insert(bean); } catch (Exception e) { e.printStackTrace(); }
		return result;
	}

	@RequestMapping(value = "/edit", method = RequestMethod.POST)
	public @ResponseBody VesselInsuranceValuesBean getEdit(@RequestParam("vivCode") String id) {
		return service.getEdit(id);
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody VesselInsuranceValuesBean update(@RequestBody VesselInsuranceValuesBean bean) {
		VesselInsuranceValuesBean result = new VesselInsuranceValuesBean();
		try { result = service.update(bean); } catch (Exception e) { e.printStackTrace(); }
		return result;
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public @ResponseBody boolean delete(@RequestBody String id) {
		try { return service.delete(id); } catch (Exception e) { e.printStackTrace(); return false; }
	}
}
