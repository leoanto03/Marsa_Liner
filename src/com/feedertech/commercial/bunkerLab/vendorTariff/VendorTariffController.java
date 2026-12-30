package com.feedertech.commercial.bunkerLab.vendorTariff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/vendortariff")
public class VendorTariffController {
	
	@Autowired
	VendorTariffService vendorTariffService;
	
	
	/*@RequestMapping(value="/add", method = RequestMethod.POST)
	public VendorTariffBean create(@RequestBody VendorTariffBean tariff) {
		VendorTariffBean bean = new VendorTariffBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			bean = vendorTariffService.add(tariff , userId);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping(value = "/list" , method = RequestMethod.POST)
	public @ResponseBody VendorTariffBean getlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception{
		VendorTariffBean bean = new VendorTariffBean();
		try {
			bean.setlVendorTariffBean(vendorTariffService.getList(limit,offset));
			bean.setSuccess(true);
		}catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		return bean;
		}
	
	@RequestMapping(value = "/edit" , method = RequestMethod.POST)
	public @ResponseBody VendorTariffBean getEdit(@RequestBody String tariff) {
		
		VendorTariffBean bean = new VendorTariffBean();
		
		bean = vendorTariffService.getEdit(tariff);
		
		return bean;
	}
	
	@RequestMapping(value = "/update" , method = RequestMethod.POST)
	public @ResponseBody VendorTariffBean Update(@RequestBody VendorTariffBean tariff) {
		VendorTariffBean bean = new VendorTariffBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			bean = vendorTariffService.update(tariff,userId);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
		}
	
	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteline(@RequestBody String tariff) {
		boolean isdeleted = false;
		try { 
			isdeleted = vendorTariffService.delete(tariff);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
		}*/
	
	
	@RequestMapping("/list")
	public @ResponseBody VendorTariffResultBean getTenderList() throws Exception {
		VendorTariffResultBean Bean = new VendorTariffResultBean();
		Bean.setDataList(vendorTariffService.getTenderList());
		Bean.setSuccess(true);
		return Bean;
	}
	
	@RequestMapping("/add")
	public @ResponseBody VendorTariffBean addTender(@RequestBody VendorTariffBean VendorTariffBean) throws Exception {
		boolean isAdded = false;
		VendorTariffBean  bean = new VendorTariffBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = vendorTariffService.addTender(VendorTariffBean, userId);
		return bean;
	}
	
	@RequestMapping(value = "/edit")
	public @ResponseBody VendorTariffResultBean getTenderCalendar(@RequestBody String code) throws Exception {
		
		VendorTariffResultBean VendorTariffResultBean = new VendorTariffResultBean();
		VendorTariffResultBean = vendorTariffService.getTenderCalendar(code);
		VendorTariffResultBean.setSuccess(true);
		return VendorTariffResultBean;
	}
	
	@RequestMapping("/update")
	public @ResponseBody VendorTariffBean updateTenderCalendar(@RequestBody VendorTariffBean VendorTariffBean) throws Exception {
		boolean isAdded = false;
		VendorTariffBean bean = new VendorTariffBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = vendorTariffService.updateTenderCalendar(VendorTariffBean, userId);
		return bean;
	}
	
	/*@RequestMapping("/edit")
	public @ResponseBody VendorTariffResultBean getTenderCalendar(@RequestParam("code") String tenderCalendarId) throws Exception {
		VendorTariffResultBean VendorTariffResultBean = new VendorTariffResultBean();
		VendorTariffResultBean = vendorTariffService.getTenderCalendar(tenderCalendarId);
		VendorTariffResultBean.setSuccess(true);
		return VendorTariffResultBean;
	}
	*/
	
	/*@RequestMapping("/edit")
	public @ResponseBody VendorTariffBean edit(@RequestBody int code) throws Exception {
		try {
			return vendorTariffService.edit(code);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}
	
	@RequestMapping("/update")
	public @ResponseBody VendorTariffBean update(@RequestBody VendorTariffBean VendorTariffBean) throws Exception {
		boolean isAdded = false;
		VendorTariffBean bean = new VendorTariffBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = vendorTariffService.update(VendorTariffBean, userId);
		return bean;
	
	}*/
	
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteTenderCalendar(@RequestBody String tenderCalendarId) throws Exception {
		boolean isDeleted = false;
		isDeleted = vendorTariffService.deleteTenderCalendar(tenderCalendarId);
		return isDeleted;
	}

}
