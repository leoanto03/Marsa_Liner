package com.feedertech.master.partyLiable;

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
@RequestMapping(value = "/api/partyLiable")
public class PartyLiableController {

	@Autowired
	private PartyLiableService service;

	@RequestMapping("/list")
	public List<PartyLiableBean> getList() {
		List<PartyLiableBean> list = new ArrayList<>();
		list = service.getList();
		return list;
	}

	@RequestMapping("/dropdown")
	public List<SelectivityBean> getDropdown() {
		return service.getDropdown();
	}

	@RequestMapping(value = "/insert", method = RequestMethod.POST)
	public @ResponseBody PartyLiableBean insert(@RequestBody PartyLiableBean bean) {
		PartyLiableBean result = new PartyLiableBean();
		try {
			result = service.insert(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@RequestMapping(value = "/edit", method = RequestMethod.POST)
	public @ResponseBody PartyLiableBean getEdit(@RequestParam("partyLiableCode") String id) {
		return service.getEdit(id);
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody PartyLiableBean update(@RequestBody PartyLiableBean bean) {
		PartyLiableBean result = new PartyLiableBean();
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
