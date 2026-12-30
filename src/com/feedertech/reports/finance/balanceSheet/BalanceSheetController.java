package com.feedertech.reports.finance.balanceSheet;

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
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/balanceSheet")
public class BalanceSheetController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BalanceSheetController.class);

	@Autowired
	BalanceSheetService objBalanceSheetService;

	@RequestMapping("/getCompanyList")
	public @ResponseBody List<SelectivityBean> getCompanyList() throws CustomException {
		List<SelectivityBean> lCompanyList = new ArrayList<SelectivityBean>();
		try {
			lCompanyList = objBalanceSheetService.getCompanyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCompanyList;
	}

	@RequestMapping("/generateBalanceSheetReport")
	public @ResponseBody List<BalanceSheetBean> generateBalanceSheetReport(@RequestBody BalanceSheetBean objBalanceSheetBean) throws CustomException {
		List<BalanceSheetBean> lBalanceSheetList = new ArrayList<BalanceSheetBean>();
		try {
			lBalanceSheetList = objBalanceSheetService.getBalanceSheetList(objBalanceSheetBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBalanceSheetList;
	}

	@RequestMapping("/generateBalanceSheetReportDtl")
	public @ResponseBody List<BalanceSheetBean> generateBalanceSheetReportDtl(@RequestBody BalanceSheetBean objBalanceSheetBean)
			throws CustomException {
		List<BalanceSheetBean> lBalanceSheetList = new ArrayList<BalanceSheetBean>();
		try {
			lBalanceSheetList = objBalanceSheetService.generateBalanceSheetReportDtl(objBalanceSheetBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBalanceSheetList;
	}

	@RequestMapping("/generateBalanceSheetReportAHDtl")
	public @ResponseBody List<BalanceSheetBean> generateBalanceSheetReportAHDtl(@RequestBody BalanceSheetBean objBalanceSheetBean)
			throws CustomException {
		List<BalanceSheetBean> lBalanceSheetList = new ArrayList<BalanceSheetBean>();
		try {
			lBalanceSheetList = objBalanceSheetService.generateBalanceSheetReportAHDtl(objBalanceSheetBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBalanceSheetList;
	}

	@RequestMapping("/exportBSExcel")
	public @ResponseBody boolean exportBSExcel(@RequestBody BalanceSheetBean objBalanceSheetBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objBalanceSheetService.exportBSExcel(ConfigurationProps.exportFilesPath, objBalanceSheetBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}

	
	@RequestMapping("/generateBalanceSheetReportNew")
	public @ResponseBody BalanceSheetResultBean generateBalanceSheetReportNew(@RequestBody BalanceSheetBean objBalanceSheetBean) throws CustomException {
		BalanceSheetResultBean objBalanceSheetResultBean = new BalanceSheetResultBean();
		try {
			objBalanceSheetResultBean = objBalanceSheetService.generateBalanceSheetReportNew(objBalanceSheetBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBalanceSheetResultBean;
	}

	@RequestMapping("/generateBalanceSheetReportNewAed")
	public @ResponseBody BalanceSheetResultBean generateBalanceSheetReportNewAed(@RequestBody BalanceSheetBean objBalanceSheetBean) throws CustomException {
		BalanceSheetResultBean objBalanceSheetResultBean = new BalanceSheetResultBean();
		try {
			objBalanceSheetResultBean = objBalanceSheetService.generateBalanceSheetReportNewAed(objBalanceSheetBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBalanceSheetResultBean;
	}

	@RequestMapping("/generateconsolBS")
	public @ResponseBody List<BalanceSheetBean> generateconsolBS(@RequestBody BalanceSheetBean objBalanceSheetBean) throws CustomException {
		List<BalanceSheetBean> lBalanceSheetList = new ArrayList<BalanceSheetBean>();
		try {
			lBalanceSheetList = objBalanceSheetService.getReportBS(objBalanceSheetBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBalanceSheetList;
	}
	
	
}
