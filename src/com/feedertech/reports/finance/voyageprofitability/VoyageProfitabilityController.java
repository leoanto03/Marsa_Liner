package com.feedertech.reports.finance.voyageprofitability;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.reports.finance.trialbalance.TrialBalanceBean;

@Controller
@RequestMapping(value = "app/voyprofreport")

public class VoyageProfitabilityController {

	@Autowired
	VoyageProfitabilityService objVoyageProfitabilityService;

	@RequestMapping(value = "/getVoyageProfitabilityReport", method = RequestMethod.POST)
	public @ResponseBody VoyageProfitabilityResultBean getVoyageProfitabilityReport(
			@RequestBody VoyageProfitabilityBean voyageProfitabilityBean) {
		VoyageProfitabilityResultBean objVoyageProfitabilityResultBean = new VoyageProfitabilityResultBean();
		try {
			try {
				objVoyageProfitabilityResultBean = objVoyageProfitabilityService.getVoyageProfitabilityReport(voyageProfitabilityBean);
				objVoyageProfitabilityResultBean.setSuccess(true);
			} catch (Exception e) {
				objVoyageProfitabilityResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return objVoyageProfitabilityResultBean;
	}
	
	@RequestMapping(value = "/viewSummary", method = RequestMethod.POST)
	public @ResponseBody VoyageProfitabilityResultBean viewSummary(
			@RequestBody VoyageProfitabilityBean voyageProfitabilityBean) {
		VoyageProfitabilityResultBean objVoyageProfitabilityResultBean = new VoyageProfitabilityResultBean();
		try {
			try {
				objVoyageProfitabilityResultBean = objVoyageProfitabilityService.viewSummary(voyageProfitabilityBean);
				objVoyageProfitabilityResultBean.setSuccess(true);
			} catch (Exception e) {
				objVoyageProfitabilityResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return objVoyageProfitabilityResultBean;
	}
	
	
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody String exportTBExcel(@RequestBody VoyageProfitabilityBean voyageProfitabilityBean, HttpServletRequest request,
			HttpServletResponse response) {
		String exportedFilename = "";
		try {
			exportedFilename = objVoyageProfitabilityService.exportExcel(ConfigurationProps.exportFilesPath, voyageProfitabilityBean);
		} catch (Exception e) {
//			LOGGER.error("Error", e);
		}
//		wrap in quotes to make it valid JSON string
		return "\"" + exportedFilename + "\"";
	}

	
}
