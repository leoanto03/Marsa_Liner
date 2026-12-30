package com.feedertech.finance.controlscreen.daRestrictionMapping;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;


@Controller
@RequestMapping(value = "app/daRestrictionMapping")
public class DARestrictionMappingController {

	@Autowired
	private DARestrictionMappingService daRestrictionMappingService;
	
	@RequestMapping("/getVendorList")
	public @ResponseBody DARestrictionMappingResultBean getVendorList() throws CustomException {
		DARestrictionMappingResultBean objBean = null;
		try {
			objBean = daRestrictionMappingService.getVendorList();
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}
	
	@RequestMapping("/getChargesList")
	public @ResponseBody List getChargesList() throws CustomException {
		List ChargesList = new ArrayList();
		try {
			ChargesList = daRestrictionMappingService.getChargesList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return ChargesList;
	}
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody DARestrictionMappingResultBean add(@RequestBody DARestrictionMappingBean objDARestrictionMappingBean) throws CustomException {
		DARestrictionMappingResultBean objDARestrictionMappingResultBean = new DARestrictionMappingResultBean();
		try {
			objDARestrictionMappingResultBean = daRestrictionMappingService.add(objDARestrictionMappingBean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDARestrictionMappingResultBean;
	}
	
	@RequestMapping("/list")
	public @ResponseBody DARestrictionMappingResultBean getList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		DARestrictionMappingResultBean objDARestrictionMappingResultBean = new DARestrictionMappingResultBean();

		if (offset < 5000) {
			try {
				objDARestrictionMappingResultBean.setlDARestrictionMappingBean(daRestrictionMappingService.getList(limit, offset));
				objDARestrictionMappingResultBean.setSuccess(true);
			} catch (Exception e) {
				// LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objDARestrictionMappingResultBean;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody DARestrictionMappingBean getEdit(@RequestBody String vendorCode) throws CustomException {
		DARestrictionMappingBean objDARestrictionMappingBean= new DARestrictionMappingBean();
		try {
			objDARestrictionMappingBean = daRestrictionMappingService.getEdit(vendorCode);
			objDARestrictionMappingBean.setEdit(true);
		} catch (Exception e) {
			objDARestrictionMappingBean.setEdit(false);
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objDARestrictionMappingBean;
	}
	
	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateVendorPortMapping(@RequestBody DARestrictionMappingBean objDARestrictionMappingBean) throws CustomException {
		boolean isSuccess = false;
		DARestrictionMappingResultBean objDARestrictionMappingResultBean = new DARestrictionMappingResultBean();
		try {
			isSuccess = daRestrictionMappingService.update(objDARestrictionMappingBean);
			objDARestrictionMappingResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
		}
		return isSuccess;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean delete(@RequestBody String vendorCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = daRestrictionMappingService.delete(vendorCode);
		return isDeleted;
	}
}
