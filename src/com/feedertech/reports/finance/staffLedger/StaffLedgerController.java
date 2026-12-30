package com.feedertech.reports.finance.staffLedger;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/staffLedger")
public class StaffLedgerController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(StaffLedgerController.class);

	@Autowired
	StaffLedgerService objStaffLedgerService;

	@RequestMapping(value = "/getstaffLedgerReport", method = RequestMethod.POST)
	public @ResponseBody StaffLedgerResultBean getstaffLedgerReport(@RequestBody StaffLedgerBean objStaffLedgerBean) {
		List<StaffLedgerBean> lStaffLedgerList = new ArrayList<StaffLedgerBean>();
		StaffLedgerResultBean objStaffLedgerResultBean = new StaffLedgerResultBean();
		try {
			try {
				lStaffLedgerList = objStaffLedgerService.getStaffLedgerReport(objStaffLedgerBean);
				objStaffLedgerResultBean.setlStaffLedger(lStaffLedgerList);
				objStaffLedgerResultBean.setSuccess(true);
			} catch (Exception e) {
				objStaffLedgerResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objStaffLedgerResultBean;
	}

	@RequestMapping(value = "/exportStaffLedgerExcel", method = RequestMethod.POST)
	public @ResponseBody boolean exportStaffLedgerExcel(@RequestBody StaffLedgerBean objStaffLedgerBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objStaffLedgerService.exportStaffLedgerExcel(ConfigurationProps.exportFilesPath, objStaffLedgerBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}

	@RequestMapping(value = "/getstaffLedgerDtlReport", method = RequestMethod.POST)
	public @ResponseBody StaffLedgerResultBean getstaffLedgerDtlReport(@RequestBody StaffLedgerBean objStaffLedgerBean) {
		List<StaffLedgerBean> lStaffLedgerList = new ArrayList<StaffLedgerBean>();
		StaffLedgerResultBean objStaffLedgerResultBean = new StaffLedgerResultBean();
		try {
			try {
				lStaffLedgerList = objStaffLedgerService.getstaffLedgerDtlReport(objStaffLedgerBean);
				objStaffLedgerResultBean.setlStaffLedger(lStaffLedgerList);
				objStaffLedgerResultBean.setSuccess(true);
			} catch (Exception e) {
				objStaffLedgerResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objStaffLedgerResultBean;
	}
	
	@RequestMapping(value = "/getActiveEmployeeList")
	public @ResponseBody List<SelectivityBean> getActiveEmployeeList(@RequestBody String company ) {
		List<SelectivityBean> lActiveEmployeelist = new ArrayList<SelectivityBean>();
		try {
			try {
				lActiveEmployeelist = objStaffLedgerService.getActiveEmployeeList(company);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return lActiveEmployeelist;
	}
	
	@RequestMapping("/getCompanyList")
	public @ResponseBody List<SelectivityBean> getCompanyList(@RequestParam("formCode") String formCode) throws CustomException {
		List<SelectivityBean> lCompanyList = new ArrayList<SelectivityBean>();
		System.out.println("CALLED" + formCode);
		try {
			lCompanyList = objStaffLedgerService.getCompanyList(formCode);
		} catch (Exception e) {
			throw new CustomException();
		}

		return lCompanyList;
	}

	@RequestMapping(value = "/printstaffLedgerReport")
	public @ResponseBody ModelAndView printstaffLedgerReport(@RequestBody StaffLedgerBean objStaffLedgerBean) {
		ModelAndView obj = null;
		obj = new ModelAndView("reports/finance/print/printStaffLedger");
		List<StaffLedgerBean> lStaffLedgerList = new ArrayList<StaffLedgerBean>();
		StaffLedgerResultBean objStaffLedgerResultBean = new StaffLedgerResultBean();
		try {

			objStaffLedgerResultBean = objStaffLedgerService.getStaffLedgerReportPrint(objStaffLedgerBean);

			obj.addObject("staffLedgerList", objStaffLedgerResultBean.getObjStaffLedger());

		} catch (Exception e) {
			objStaffLedgerResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
		}

		return obj;
	}
	
	@RequestMapping(value = "/getstaffLedgerEmpList", method = RequestMethod.POST)
	public @ResponseBody StaffLedgerResultBean getstaffLedgerEmpList(@RequestBody StaffLedgerBean objStaffLedgerBean) {
		List<StaffLedgerBean> lStaffLedgerList = new ArrayList<StaffLedgerBean>();
		StaffLedgerResultBean objStaffLedgerResultBean = new StaffLedgerResultBean();
		try {
			try {
				lStaffLedgerList = objStaffLedgerService.getstaffLedgerEmpList(objStaffLedgerBean.getCompanyName(), objStaffLedgerBean.getEmployeeName(), objStaffLedgerBean.getStatus());
				objStaffLedgerResultBean.setlStaffLedger(lStaffLedgerList);
				objStaffLedgerResultBean.setSuccess(true);
			} catch (Exception e) {
				objStaffLedgerResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objStaffLedgerResultBean;
	}
	
	@RequestMapping(value = "/editstaffLedgerEmpList/{status}/{empCode}")
	public @ResponseBody StaffLedgerResultBean editstaffLedgerEmpList(@PathVariable("status") String status, @PathVariable("empCode") String empCode) {
		List<StaffLedgerBean> lStaffLedgerList = new ArrayList<StaffLedgerBean>();
		StaffLedgerResultBean objStaffLedgerResultBean = new StaffLedgerResultBean();
		try {
			try {
				lStaffLedgerList = objStaffLedgerService.editstaffLedgerEmpList(status,empCode);
				objStaffLedgerResultBean.setlStaffLedger(lStaffLedgerList);
				objStaffLedgerResultBean.setSuccess(true);
			} catch (Exception e) {
				objStaffLedgerResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objStaffLedgerResultBean;
	}
}
