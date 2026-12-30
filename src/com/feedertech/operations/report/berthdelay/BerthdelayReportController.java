package com.feedertech.operations.report.berthdelay;

import java.util.Random;

import javax.servlet.ServletContext;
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
import com.feedertech.operations.report.portschedules.PortschedulesReportBean;
import com.feedertech.operations.report.portschedules.PortschedulesReportResultBean;


@Controller
@RequestMapping(value = "app/berthdelayreport")
public class BerthdelayReportController {
	
	@Autowired
	private BerthdelayReportService berthdelayReportService;
	
	@Autowired
	ServletContext context;
	
	@RequestMapping(value ="/viewSubmitReport" , method = RequestMethod.POST)
	public @ResponseBody BerthdelayReportResultBean generateLoadingSummaryDetails(@RequestBody BerthdelayReportBean bean)
	      throws CustomException {
		BerthdelayReportResultBean objFinalLoadingSummaryResultBean = new BerthdelayReportResultBean();
		try {
			objFinalLoadingSummaryResultBean = berthdelayReportService.getViewLoadingSummary(bean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	@RequestMapping("/generateExcelReport")
	public @ResponseBody BerthdelayReportResultBean generateExcelReport(@RequestBody  BerthdelayReportBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		BerthdelayReportResultBean objresultBean = new BerthdelayReportResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			objRequestBean.setNumber(number);
			berthdelayReportService.generateExcelReport(objRequestBean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("Berth_Delay_Report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objresultBean;
	}

}
