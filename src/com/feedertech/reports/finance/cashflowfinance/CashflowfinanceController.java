package com.feedertech.reports.finance.cashflowfinance;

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
@RequestMapping(value = "app/cashflowfinance")
public class CashflowfinanceController {
	
	@Autowired
	ProfitAndLossService objProfitAndLossService;

	
	@RequestMapping("/generatePLReport")
	public @ResponseBody List<ProfitAndLossBean> generatePLReport(@RequestBody ProfitAndLossBean objProfitAndLossBean) throws CustomException {
		List<ProfitAndLossBean> lBalanceSheetList = new ArrayList<>();
		try {
			lBalanceSheetList = objProfitAndLossService.generatePLReport(objProfitAndLossBean);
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

}
