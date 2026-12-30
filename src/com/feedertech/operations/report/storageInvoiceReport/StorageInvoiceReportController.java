package com.feedertech.operations.report.storageInvoiceReport;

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

@Controller
@RequestMapping(value = "app/sireport")
public class StorageInvoiceReportController {
	
	@Autowired
	private StorageInvoiceReportService storageInvoiceReportService;
	
	@Autowired
	ServletContext context;
	
	
	@RequestMapping(value ="/viewSubmitReport" , method = RequestMethod.POST)
	public @ResponseBody StorageInvoiceReportResultBean generateLoadingSummaryDetails(@RequestBody StorageInvoiceReportBean bean)
	      throws CustomException {
		StorageInvoiceReportResultBean objFinalLoadingSummaryResultBean = new StorageInvoiceReportResultBean();
		try {
			objFinalLoadingSummaryResultBean = storageInvoiceReportService.getViewLoadingSummary(bean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objFinalLoadingSummaryResultBean;
	}

	@RequestMapping("/generateExcelReport")
	public @ResponseBody StorageInvoiceReportResultBean generateExcelReport(@RequestBody StorageInvoiceReportBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		StorageInvoiceReportResultBean objresultBean = new StorageInvoiceReportResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			objRequestBean.setNumber(number);
			storageInvoiceReportService.generateExcelReport(objRequestBean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("MARSALINER-Storage_Invoice_Report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objresultBean;
	}
}
