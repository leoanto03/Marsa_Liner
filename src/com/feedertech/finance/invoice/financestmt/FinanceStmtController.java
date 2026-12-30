package com.feedertech.finance.invoice.financestmt;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.reports.finance.profitandloss.ProfitAndLossBean;
import com.feedertech.reports.finance.profitandloss.ProfitAndLossService;

@Controller
@RequestMapping(value = "app/financeStmt")
public class FinanceStmtController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(FinanceStmtController.class);

	@Autowired
	FinanceStmtService objFinanceStmtService;
	
	@Autowired
	ProfitAndLossService objProfitAndLossService;
	
	@RequestMapping("/excelexport")
	public @ResponseBody FinanceStmtResultBean getQuotationList(@RequestBody FinanceStmtBean bean) {
		FinanceStmtResultBean financeStmtResultBean = new FinanceStmtResultBean();		
		try {
			objFinanceStmtService.generateExcelFile(bean);
			financeStmtResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			financeStmtResultBean.setSuccess(false);
		}
		
		return financeStmtResultBean;
	}
	
	//Controller change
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
 

}
