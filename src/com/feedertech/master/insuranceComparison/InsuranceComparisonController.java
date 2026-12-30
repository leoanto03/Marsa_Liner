package com.feedertech.master.insuranceComparison;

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
@RequestMapping(value = "/api/insuranceComparison")
public class InsuranceComparisonController {

	@Autowired
	private InsuranceComparisonService service;

	@RequestMapping("/list")
	public List<InsuranceComparisonBean> getList() {
		return service.getList();
	}

	@RequestMapping("/vendorDropdown")
	public List<SelectivityBean> getVendorDropdown() {
		return service.getVendorDropdown();
	}

	@RequestMapping(value = "/insert", method = RequestMethod.POST)
	public @ResponseBody InsuranceComparisonBean insert(@RequestBody InsuranceComparisonBean bean) {
		InsuranceComparisonBean result = new InsuranceComparisonBean();
		try { result = service.insert(bean); } catch (Exception e) { e.printStackTrace(); }
		return result;
	}

	@RequestMapping(value = "/edit", method = RequestMethod.POST)
	public @ResponseBody InsuranceComparisonBean getEdit(@RequestParam("comparisonId") String id) {
		return service.getEdit(id);
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody InsuranceComparisonBean update(@RequestBody InsuranceComparisonBean bean) {
		InsuranceComparisonBean result = new InsuranceComparisonBean();
		try { result = service.update(bean); } catch (Exception e) { e.printStackTrace(); }
		return result;
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public @ResponseBody boolean delete(@RequestBody String id) {
		try { return service.delete(id); } catch (Exception e) { e.printStackTrace(); return false; }
	}
}
