package com.feedertech.finance.tax.tds.tdstax;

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
@RequestMapping(value = "app/tdstax")
public class TdsTaxController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TdsTaxController.class);

	@Autowired
	TdsTaxService tdsTaxService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/list")
	public @ResponseBody List<TdsTaxBean> getTdsTaxList() throws CustomException {
		List<TdsTaxBean> tdsNatureBeanList = new ArrayList<TdsTaxBean>();
		try {
			tdsNatureBeanList = tdsTaxService.getTdsNatureList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0251", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return tdsNatureBeanList;

	}

	@RequestMapping("/getDropDown")
	public @ResponseBody TdsTaxResultBean getVendor() throws CustomException {
		TdsTaxResultBean tdsNatureResultBean = null;
		try {
			tdsNatureResultBean = tdsTaxService.getVendorList();
			tdsNatureResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}

	@RequestMapping("/getTdsNature")
	public @ResponseBody TdsTaxResultBean getTdsNatureList(@RequestParam("vendorCode") String vendorCode) throws CustomException {
		TdsTaxResultBean tdsNatureResultBean = null;
		try {
			tdsNatureResultBean = tdsTaxService.getTdsNatureList(vendorCode);
			tdsNatureResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}

	@RequestMapping("/getTdsNatureData")
	public @ResponseBody TdsTaxBean getTdsNatureList(@RequestParam("vendorCode") String vendorCode, @RequestParam("natureCode") String tdsNatureCode) throws CustomException {
		TdsTaxBean tdsTaxBean = null;
		try {
			tdsTaxBean = tdsTaxService.getTdsNatureData(vendorCode, tdsNatureCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsTaxBean;
	}

	@RequestMapping("/save")
	public @ResponseBody TdsTaxResultBean save(@RequestBody TdsTaxBean tdsNatureBeanObj) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		TdsTaxResultBean tdsNatureResultBean = new TdsTaxResultBean();
		try {
			tdsNatureBeanObj.setUserId(userId);
			tdsNatureResultBean.setSuccess(tdsTaxService.save(tdsNatureBeanObj));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody TdsTaxBean edit(@RequestParam("natureCode") String tdsNatureCode) throws CustomException {
		TdsTaxBean tdsNatureBean = new TdsTaxBean();
		try {
			tdsNatureBean = tdsTaxService.edit(tdsNatureCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureBean;

	}

	@RequestMapping("/update")
	public @ResponseBody TdsTaxResultBean edit(@RequestBody TdsTaxBean tdsNatureBeanObj) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		TdsTaxResultBean tdsNatureResultBean = new TdsTaxResultBean();
		try {
			tdsNatureBeanObj.setUserId(userId);
			tdsNatureResultBean.setSuccess(tdsTaxService.updateTds(tdsNatureBeanObj));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}

	@RequestMapping("/deleteTdsNature")
	public @ResponseBody TdsTaxResultBean deleteTdsNature(@RequestParam("natureCode") String tdsNatureCode) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		TdsTaxResultBean tdsNatureResultBean = new TdsTaxResultBean();
		try {
			tdsNatureResultBean.setSuccess(tdsTaxService.deleteTdsNature(tdsNatureCode));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}
}
