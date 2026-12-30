package com.feedertech.master.riskReference;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/riskReference")
public class RiskReferenceController {

	@Autowired
	private RiskReferenceService service;

	@RequestMapping("/list")
	public List<RiskReferenceBean> getList() {
		List<RiskReferenceBean> list = new ArrayList<>();
		list = service.getList();
		return list;
	}

	@RequestMapping(value = "/insert", method = RequestMethod.POST)
	public @ResponseBody RiskReferenceBean insert(@RequestBody RiskReferenceBean bean) {
		RiskReferenceBean result = new RiskReferenceBean();
		try {
			result = service.insert(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@RequestMapping(value = "/edit", method = RequestMethod.POST)
	public @ResponseBody RiskReferenceBean getEdit(@RequestParam("riskReferenceCode") String id) {
		return service.getEdit(id);
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody RiskReferenceBean update(@RequestBody RiskReferenceBean bean) {
		RiskReferenceBean result = new RiskReferenceBean();
		try {
			result = service.update(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public @ResponseBody boolean delete(@RequestBody String id) {
		boolean isDeleted = false;
		try {
			isDeleted = service.delete(id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isDeleted;
	}
}
