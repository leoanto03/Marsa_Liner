package com.feedertech.finance.transaction.accountpayable.consolidatedDaSummary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/consolidatedDaSummary")
public class ConsolidatedDaSummaryController {

	@Autowired
	private ConsolidatedDaSummaryService consolidatedDaSummaryService;

	@RequestMapping("/getAgentList")
	public @ResponseBody ConsolidatedDaSummaryResultBean getAgentList() {
		ConsolidatedDaSummaryResultBean objConsolidatedDaSummaryResultBean = new ConsolidatedDaSummaryResultBean();
		objConsolidatedDaSummaryResultBean.setAgentList(consolidatedDaSummaryService.getAgentList());
		return objConsolidatedDaSummaryResultBean;
	}

	@RequestMapping("/getCompanyList")
	public @ResponseBody ConsolidatedDaSummaryResultBean getCompanyListHole() {
		ConsolidatedDaSummaryResultBean objConsolidatedDaSummaryResultBean = new ConsolidatedDaSummaryResultBean();
		objConsolidatedDaSummaryResultBean.setCompanyList(consolidatedDaSummaryService.getCompanyListHole());
		return objConsolidatedDaSummaryResultBean;
	}

	@RequestMapping("/exportConsolidatedExcel")
	public @ResponseBody ConsolidatedDaSummaryResultBean exportConsolidatedExcel(@RequestParam("agent") String agentCode, @RequestParam("monthYear") String monthYear,
			@RequestParam("monthYearNew") String monthYearNew, @RequestParam("companyCode") String companyCode, @RequestParam("expenseType") String expenseType)
			throws CustomException {
		ConsolidatedDaSummaryResultBean objAccountingResultBean = new ConsolidatedDaSummaryResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = consolidatedDaSummaryService.exportConsolidatedExcel(agentCode, monthYear, monthYearNew, ConfigurationProps.exportFilesPath, companyCode, expenseType);
			objAccountingResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return objAccountingResultBean;
	}

}
