package com.feedertech.master.riskType;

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
@RequestMapping(value = "/api/riskType")
public class RiskTypeController {

	@Autowired
	private RiskTypeService service;

	@RequestMapping("/list")
	public List<RiskTypeBean> getList() {
		List<RiskTypeBean> list = new ArrayList<>();
		list = service.getList();
		return list;
	}

	@RequestMapping(value = "/insert", method = RequestMethod.POST)
	public @ResponseBody RiskTypeBean insert(@RequestBody RiskTypeBean bean) {
		RiskTypeBean result = new RiskTypeBean();
		try {
			result = service.insert(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@RequestMapping(value = "/edit", method = RequestMethod.POST)
	public @ResponseBody RiskTypeBean getEdit(@RequestParam("riskTypeCode") String id) {
		return service.getEdit(id);
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody RiskTypeBean update(@RequestBody RiskTypeBean bean) {
		RiskTypeBean result = new RiskTypeBean();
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
