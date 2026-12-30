package com.feedertech.operations.loading.bannedPrefixes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "app/banPrefixes")
public class BannedPrefixesController {
	
	@Autowired
	BannedPrefixesService bannedPrefixesService;
	
	@RequestMapping(value = "/add" , method = RequestMethod.POST)
	public BannedPrefixesBean create(@RequestBody BannedPrefixesBean banPrefixes) {
		BannedPrefixesBean bean = new BannedPrefixesBean();
		try {
			
			bean = bannedPrefixesService.add(banPrefixes);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return bean;		
	}
	
	@RequestMapping(value = "/list" , method = RequestMethod.POST)
	public @ResponseBody BannedPrefixesBean getlist(@RequestParam("limit")int limit, @RequestParam("offset")int offset)throws Exception{
		BannedPrefixesBean objdgMasterBean = new BannedPrefixesBean();
		try {
			objdgMasterBean.setLbanPrefixesBean(bannedPrefixesService.getList(limit,offset));
			objdgMasterBean.setSuccess(true);
		}catch (Exception e) {
			e.printStackTrace();
			objdgMasterBean.setSuccess(false);
		}
		
		return objdgMasterBean;
	}
	
	@RequestMapping(value = "/edit" )
	public @ResponseBody BannedPrefixesBean getEdit(@RequestBody String bpId)throws Exception {
		
		try {
			return bannedPrefixesService.edit(bpId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}
	
	@RequestMapping(value = "/update" , method = RequestMethod.POST)
	public @ResponseBody BannedPrefixesBean Update(@RequestBody BannedPrefixesBean banPrefixes) {
		
		BannedPrefixesBean bean = new BannedPrefixesBean();
		try {
			bean = bannedPrefixesService.update(banPrefixes);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteline(@RequestBody String bpId) {
		
		boolean isdeleted = false;
		try { 
			isdeleted = bannedPrefixesService.delete(bpId);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return isdeleted;
	}
	
	
	

}
