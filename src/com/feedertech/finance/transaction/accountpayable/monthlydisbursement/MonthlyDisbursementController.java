package com.feedertech.finance.transaction.accountpayable.monthlydisbursement;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/monthlydisbursement")
public class MonthlyDisbursementController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(MonthlyDisbursementController.class);

	@Autowired
	private MonthlyDisbursementService monthlyDisbursementService;

	@RequestMapping(value = "/getVendorList")
	public @ResponseBody List<SelectivityBean> getVendorList() throws CustomException {
		List<SelectivityBean> vendorList = new ArrayList<SelectivityBean>();

		try {
			vendorList = monthlyDisbursementService.getVendorList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vendorList;
	}

	@RequestMapping(value = "/getGroupList", method = RequestMethod.POST)
	public @ResponseBody MonthlyDisbursementResultBean getMonthlyDisbursementGroupList(@RequestBody MonthlyDisbursementBean monthlyDisbursementBean) {
		List<MonthlyDisbursementBean> monthlyDisbursementBeanList = new ArrayList<MonthlyDisbursementBean>();
		MonthlyDisbursementResultBean monthlyDisbursementResultBean = new MonthlyDisbursementResultBean();
		try {
			try {
				monthlyDisbursementBeanList = monthlyDisbursementService.getMonthlyDisbursementGroupList(monthlyDisbursementBean);
				monthlyDisbursementResultBean.setMonthlyDisbursementBeanList(monthlyDisbursementBeanList);
				monthlyDisbursementResultBean.setSuccess(true);
			} catch (Exception e) {
				monthlyDisbursementResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return monthlyDisbursementResultBean;
	}

	@RequestMapping(value = "/getDibursementList", method = RequestMethod.POST)
	public @ResponseBody MonthlyDisbursementResultBean getMonthlyDisbursementList(@RequestBody MonthlyDisbursementBean monthlyDisbursementBean) {
		List<MonthlyDisbursementBean> monthlyDisbursementBeanList = new ArrayList<MonthlyDisbursementBean>();
		MonthlyDisbursementResultBean monthlyDisbursementResultBean = new MonthlyDisbursementResultBean();
		try {
			try {
				monthlyDisbursementBeanList = monthlyDisbursementService.getMonthlyDisbursementList(monthlyDisbursementBean);
				monthlyDisbursementResultBean.setMonthlyDisbursementBeanList(monthlyDisbursementBeanList);
				monthlyDisbursementResultBean.setSuccess(true);
			} catch (Exception e) {
				monthlyDisbursementResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return monthlyDisbursementResultBean;
	}

	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody boolean exportExcel(@RequestBody MonthlyDisbursementBean monthlyDisbursementBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = monthlyDisbursementService.exportTBExcel(ConfigurationProps.exportFilesPath, monthlyDisbursementBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
}
