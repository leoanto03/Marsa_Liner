package com.feedertech.finance.tax.tds.vendornature;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/vendornature")
public class VendorNatureController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VendorNatureController.class);

	@Autowired
	VendorNatureService vendorNatureService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/list")
	public @ResponseBody List<VendorNatureBean> getTdsNatureList() throws CustomException {
		List<VendorNatureBean> tdsNatureBeanList = new ArrayList<VendorNatureBean>();
		try {
			tdsNatureBeanList = vendorNatureService.getTdsNatureList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0250", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return tdsNatureBeanList;

	}

	@RequestMapping("/getDropDown")
	public @ResponseBody VendorNatureResultBean getVendor() throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		VendorNatureResultBean tdsNatureResultBean = null;
		try {
			tdsNatureResultBean = vendorNatureService.getVendorList();
			tdsNatureResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody VendorNatureResultBean save(@RequestBody VendorNatureBean tdsNatureBeanObj) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		VendorNatureResultBean tdsNatureResultBean = new VendorNatureResultBean();
		try {
			tdsNatureBeanObj.setUserId(userId);
			tdsNatureResultBean.setSuccess(vendorNatureService.save(tdsNatureBeanObj));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody VendorNatureBean edit(@RequestParam("natureCode") String tdsNatureCode) throws CustomException {
		VendorNatureBean tdsNatureBean = new VendorNatureBean();
		try {
			tdsNatureBean = vendorNatureService.edit(tdsNatureCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureBean;

	}

	@RequestMapping("/update")
	public @ResponseBody VendorNatureResultBean edit(@RequestBody VendorNatureBean tdsNatureBeanObj) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		VendorNatureResultBean tdsNatureResultBean = new VendorNatureResultBean();
		try {
			tdsNatureBeanObj.setUserId(userId);
			tdsNatureResultBean.setSuccess(vendorNatureService.updateTds(tdsNatureBeanObj));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}

	@RequestMapping("/deleteTdsNature")
	public @ResponseBody VendorNatureResultBean deleteTdsNature(@RequestParam("natureCode") String tdsNatureCode) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		VendorNatureResultBean tdsNatureResultBean = new VendorNatureResultBean();
		try {
			tdsNatureResultBean.setSuccess(vendorNatureService.deleteTdsNature(tdsNatureCode));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}
}
