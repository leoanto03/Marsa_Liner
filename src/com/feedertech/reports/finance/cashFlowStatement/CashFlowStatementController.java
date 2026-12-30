package com.feedertech.reports.finance.cashFlowStatement;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.reports.finance.profitandloss.ProfitAndLossBean;
import com.feedertech.reports.finance.profitandloss.ProfitAndLossService;

@Controller
@RequestMapping(value = "app/cashflow")
public class CashFlowStatementController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CashFlowStatementController.class);

	@Autowired
	CashFlowStatementService objCashFlowStatementService;
	
	@Autowired
	ProfitAndLossService objProfitAndLossService;

	@RequestMapping("/generateCashFlowReport")
	public @ResponseBody CashFlowStatementResultBean generateCashFlowReport(@RequestBody CashFlowStatementBean objCashFlowStatementBean)
			throws CustomException {
		List<CashFlowStatementBean> lCashFlowList = new ArrayList<>();
		CashFlowStatementResultBean objCashFlowStatementResultBean = new CashFlowStatementResultBean();
		try {
			lCashFlowList = objCashFlowStatementService.generateCashFlowReport(objCashFlowStatementBean);
			objCashFlowStatementResultBean.setlCashFlowStatementList(lCashFlowList);
			objCashFlowStatementResultBean.setSuccess(true);
		} catch (Exception e) {
			objCashFlowStatementResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashFlowStatementResultBean;
	}

	@RequestMapping("/generateCashFlowDtl")
	public @ResponseBody CashFlowStatementResultBean generateCashFlowDtl(@RequestBody CashFlowStatementBean objCashFlowStatementBean)
			throws CustomException {
		List<CashFlowStatementBean> lCashFlowList = new ArrayList<>();
		CashFlowStatementResultBean objCashFlowStatementResultBean = new CashFlowStatementResultBean();
		try {
			lCashFlowList = objCashFlowStatementService.generateCashFlowDtl(objCashFlowStatementBean);
			objCashFlowStatementResultBean.setlCashFlowStatementList(lCashFlowList);
			objCashFlowStatementResultBean.setSuccess(true);
		} catch (Exception e) {
			objCashFlowStatementResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashFlowStatementResultBean;
	}
	
	@RequestMapping("/cashflowstatement")
	public @ResponseBody CashFlowStatementResultBean generateCashFlow(@RequestBody CashFlowStatementBean objCashFlowStatementBean)
			throws CustomException {	 
		CashFlowStatementResultBean objCashFlowStatementResultBean = new CashFlowStatementResultBean();
		try {
			objCashFlowStatementResultBean.setlCashFlowStatementList(objCashFlowStatementService.cashflowStatement(objCashFlowStatementBean));		 
			objCashFlowStatementResultBean.setSuccess(true);
		} catch (Exception e) {
			objCashFlowStatementResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objCashFlowStatementResultBean;
	}
	
	//Controller Change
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

}
