package com.feedertech.operations.report.portschedules;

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
import com.feedertech.operations.report.storageInvoiceReport.StorageInvoiceReportBean;
import com.feedertech.operations.report.storageInvoiceReport.StorageInvoiceReportResultBean;



@Controller
@RequestMapping(value = "app/portschedulesreport")
public class PortschedulesReportController {
	
	@Autowired
	private PortschedulesReportService portschedulesReportService;
	
	@Autowired
	ServletContext context;
	
	@RequestMapping(value ="/viewSubmitReport" , method = RequestMethod.POST)
	public @ResponseBody PortschedulesReportResultBean generateLoadingSummaryDetails(@RequestBody PortschedulesReportBean bean)
	      throws CustomException {
		PortschedulesReportResultBean objFinalLoadingSummaryResultBean = new PortschedulesReportResultBean();
		try {
			objFinalLoadingSummaryResultBean = portschedulesReportService.getViewLoadingSummary(bean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objFinalLoadingSummaryResultBean;
	}
	
	@RequestMapping("/generateExcelReport")
	public @ResponseBody PortschedulesReportResultBean generateExcelReport(@RequestBody  PortschedulesReportBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		PortschedulesReportResultBean objresultBean = new PortschedulesReportResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			objRequestBean.setNumber(number);
			portschedulesReportService.generateExcelReport(objRequestBean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("Port-Wise_Schedules_Report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objresultBean;
	}

}
