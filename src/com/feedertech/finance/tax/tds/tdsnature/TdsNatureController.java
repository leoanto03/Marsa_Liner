package com.feedertech.finance.tax.tds.tdsnature;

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
@RequestMapping(value = "app/tdsnature")
public class TdsNatureController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TdsNatureController.class);

	@Autowired
	TdsNatureService tdsNatureService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/list")
	public @ResponseBody List<TdsNatureBean> getTdsNatureList() throws CustomException {
		List<TdsNatureBean> tdsNatureBeanList = new ArrayList<TdsNatureBean>();
		try {
			tdsNatureBeanList = tdsNatureService.getTdsNatureList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0248", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return tdsNatureBeanList;

	}

	@RequestMapping("/save")
	public @ResponseBody TdsNatureResultBean save(@RequestBody TdsNatureBean tdsNatureBeanObj) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		TdsNatureResultBean tdsNatureResultBean = new TdsNatureResultBean();
		try {
			tdsNatureBeanObj.setUserId(userId);
			tdsNatureResultBean.setSuccess(tdsNatureService.save(tdsNatureBeanObj));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody TdsNatureBean edit(@RequestParam("natureCode") String tdsNatureCode) throws CustomException {
		TdsNatureBean tdsNatureBean = new TdsNatureBean();
		try {
			tdsNatureBean = tdsNatureService.edit(tdsNatureCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureBean;

	}

	@RequestMapping("/update")
	public @ResponseBody TdsNatureResultBean edit(@RequestBody TdsNatureBean tdsNatureBeanObj) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		TdsNatureResultBean tdsNatureResultBean = new TdsNatureResultBean();
		try {
			tdsNatureBeanObj.setUserId(userId);
			tdsNatureResultBean.setSuccess(tdsNatureService.updateTds(tdsNatureBeanObj));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}

	@RequestMapping("/deleteTdsNature")
	public @ResponseBody TdsNatureResultBean deleteTdsNature(@RequestParam("natureCode") String tdsNatureCode) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		TdsNatureResultBean tdsNatureResultBean = new TdsNatureResultBean();
		try {
			tdsNatureResultBean.setSuccess(tdsNatureService.deleteTdsNature(tdsNatureCode));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}
}
