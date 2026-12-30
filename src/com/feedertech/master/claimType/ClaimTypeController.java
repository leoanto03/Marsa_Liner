package com.feedertech.master.claimType;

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
@RequestMapping(value = "/api/claimType")
public class ClaimTypeController {

	@Autowired
	private ClaimTypeService service;

	@RequestMapping("/list")
	public List<ClaimTypeBean> getList() {
		List<ClaimTypeBean> list = new ArrayList<>();
		list = service.getList();
		return list;
	}

	@RequestMapping(value = "/insert", method = RequestMethod.POST)
	public @ResponseBody ClaimTypeBean insert(@RequestBody ClaimTypeBean bean) {
		ClaimTypeBean result = new ClaimTypeBean();
		try {
			result = service.insert(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@RequestMapping(value = "/edit", method = RequestMethod.POST)
	public @ResponseBody ClaimTypeBean getEdit(@RequestParam("claimTypeCode") String id) {
		return service.getEdit(id);
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody ClaimTypeBean update(@RequestBody ClaimTypeBean bean) {
		ClaimTypeBean result = new ClaimTypeBean();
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
