package com.feedertech.reports.finance.profitandloss;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
@RequestMapping(value = "app/profitloss")
public class ProfitandLossController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ProfitandLossController.class);

	@Autowired
	ProfitAndLossService objProfitAndLossService;

	@RequestMapping("/getCompanyList")
	public @ResponseBody List<SelectivityBean> getCompanyList() throws CustomException {
		List<SelectivityBean> lCompanyList = new ArrayList<SelectivityBean>();
		try {
			lCompanyList = objProfitAndLossService.getCompanyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCompanyList;
	}

	@RequestMapping("/generatePLReport")
	public @ResponseBody List<ProfitAndLossBean> generatePLReport(@RequestBody ProfitAndLossBean objProfitAndLossBean) throws CustomException {
		List<ProfitAndLossBean> lBalanceSheetList = new ArrayList<ProfitAndLossBean>();
		try {
			lBalanceSheetList = objProfitAndLossService.generatePLReport(objProfitAndLossBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBalanceSheetList;
	}

	@RequestMapping("/generatePLReportNew")
	public @ResponseBody ProfitLossResultBean generatePLReportNew(@RequestBody ProfitAndLossBean objProfitAndLossBean) throws CustomException {
		ProfitLossResultBean objProfitLossResultBean = new ProfitLossResultBean();
		try {
			objProfitLossResultBean = objProfitAndLossService.generatePLReportNew(objProfitAndLossBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objProfitLossResultBean;
	}

	@RequestMapping("/generatePLReportNewAed")
	public @ResponseBody ProfitLossResultBean generatePLReportNewAed(@RequestBody ProfitAndLossBean objProfitAndLossBean) throws CustomException {
		ProfitLossResultBean objProfitLossResultBean = new ProfitLossResultBean();
		try {
			objProfitLossResultBean = objProfitAndLossService.generatePLReportNewAed(objProfitAndLossBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objProfitLossResultBean;
	}


	@RequestMapping("/generatePLReportDtl")
	public @ResponseBody List<ProfitAndLossBean> generatePLReportDtl(@RequestBody ProfitAndLossBean objProfitAndLossBean) throws CustomException {
		List<ProfitAndLossBean> lBalanceSheetList = new ArrayList<ProfitAndLossBean>();
		try {
			lBalanceSheetList = objProfitAndLossService.generatePLReportDtl(objProfitAndLossBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBalanceSheetList;
	}

	@RequestMapping("/generatePLReportAHDtl")
	public @ResponseBody List<ProfitAndLossBean> generatePLReportAHDtl(@RequestBody ProfitAndLossBean objProfitAndLossBean) throws CustomException {
		List<ProfitAndLossBean> lBalanceSheetList = new ArrayList<ProfitAndLossBean>();
		try {
			lBalanceSheetList = objProfitAndLossService.generatePLReportAHDtl(objProfitAndLossBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBalanceSheetList;
	}

	@RequestMapping("/exportPLExcel")
	public @ResponseBody boolean exportPLExcel(@RequestBody ProfitAndLossBean objProfitAndLossBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objProfitAndLossService.exportPLExcel(ConfigurationProps.exportFilesPath, objProfitAndLossBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
	
	@RequestMapping("/exportExcelVoyage")
	public @ResponseBody Map<String, Object> exportExcelVoyage(@RequestBody ProfitAndLossBean objProfitAndLossBean, HttpServletRequest request, HttpServletResponse response) throws CustomException {
//		String returnPath = null;		
//				try {
//			 returnPath = objProfitAndLossService.exportExcelVoyage(ConfigurationProps.exportFilesPath, objProfitAndLossBean);
//
//		} catch (Exception e) {
//			//LOGGER.error("Error", e);
//		}
//		return returnPath;
		 Map<String, Object> result = new HashMap<>();
		    try {
		        String path = objProfitAndLossService.exportExcelVoyage(ConfigurationProps.exportFilesPath, objProfitAndLossBean);
		        result.put("data", path);
		    } catch(Exception e){
		        result.put("data", null);
		    }
		    return result;
	}
	

}
