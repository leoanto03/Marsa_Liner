package com.feedertech.operations.loading.sailingvsloadingAppr;

import java.util.Random;

import javax.servlet.ServletContext;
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

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/sailingvstdrapproval")
public class SailingVsTDRApprReportController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(SailingVsTDRApprReportController.class);

	@Autowired
	private SailingVsTDRApprReportService sailingService;

	@Autowired
	ServletContext context;

	@RequestMapping(value = "/viewSubmitReport", method = RequestMethod.POST)
	public @ResponseBody SailingVsTDRApprReportResultBean generateLoadingSummaryDetails(@RequestBody SailingVsTDRApprReportBean bean)
			throws CustomException {
		SailingVsTDRApprReportResultBean objFinalLoadingSummaryResultBean = new SailingVsTDRApprReportResultBean();
		try {
			
			objFinalLoadingSummaryResultBean = sailingService.getViewLoadingSummary(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objFinalLoadingSummaryResultBean;

	}

	@RequestMapping("/generateExcelReport")
	public @ResponseBody SailingVsTDRApprReportResultBean generateExcelReport(@RequestBody SailingVsTDRApprReportBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		SailingVsTDRApprReportResultBean objresultBean = new SailingVsTDRApprReportResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			objRequestBean.setNumber(number);
			sailingService.generateExcelReport(objRequestBean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("Sailing_Vs_TDR_Appr_Report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objresultBean;

	}


}
