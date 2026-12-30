package com.feedertech.finance.transaction.accountpayable.consolidatedMsaSummary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/consolidatedMsaSummary")
public class ConsolidatedMsaSummaryController {

	@Autowired
	private ConsolidatedMsaSummaryService consolidatedMsaSummaryService;

	@RequestMapping("/getAgentList")
	public @ResponseBody ConsolidatedMsaSummaryResultBean getAgentList() {
		ConsolidatedMsaSummaryResultBean objConsolidatedMsaSummaryResultBean = new ConsolidatedMsaSummaryResultBean();
		objConsolidatedMsaSummaryResultBean.setAgentList(consolidatedMsaSummaryService.getAgentList());
		return objConsolidatedMsaSummaryResultBean;
	}

	@RequestMapping("/getCompanyList")
	public @ResponseBody ConsolidatedMsaSummaryResultBean getCompanyListHole() {
		ConsolidatedMsaSummaryResultBean objConsolidatedMsaSummaryResultBean = new ConsolidatedMsaSummaryResultBean();
		objConsolidatedMsaSummaryResultBean.setCompanyList(consolidatedMsaSummaryService.getCompanyListHole());
		return objConsolidatedMsaSummaryResultBean;
	}

	@RequestMapping("/exportConsolidatedExcel")
	public @ResponseBody ConsolidatedMsaSummaryResultBean exportConsolidatedExcel(@RequestParam("agent") String agentCode, @RequestParam("monthYear") String monthYear,
			@RequestParam("monthYearNew") String monthYearNew, @RequestParam("companyCode") String companyCode) throws CustomException {
		ConsolidatedMsaSummaryResultBean objAccountingResultBean = new ConsolidatedMsaSummaryResultBean();
		boolean isSuccess = false;
		try {

			isSuccess = consolidatedMsaSummaryService.exportConsolidatedExcel(agentCode, monthYear, monthYearNew, ConfigurationProps.exportFilesPath, companyCode);
			objAccountingResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}

		return objAccountingResultBean;
	}

}
