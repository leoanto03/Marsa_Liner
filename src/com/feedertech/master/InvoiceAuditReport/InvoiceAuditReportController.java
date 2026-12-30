package com.feedertech.master.InvoiceAuditReport;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/invoiceaudit")
public class InvoiceAuditReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(InvoiceAuditReportController.class);

	@Autowired
	InvoiceAuditReportService objInvoiceAuditReportService;

	@Autowired
	ServletContext context;

	// excel
		@RequestMapping(value = "/generateReport", method = RequestMethod.POST)
		public @ResponseBody InvoiceAuditReportResultBean generateReport(@RequestParam("pathName") String pathName ,@RequestParam("vessel") String vessel,@RequestParam("voyage") String voyage,@RequestParam("fromDate") String fromDate,@RequestParam("toDate") String toDate,@RequestParam("auditName") String auditName) throws CustomException {
			InvoiceAuditReportResultBean reportBuilderResultBean = new InvoiceAuditReportResultBean();
			try {
				reportBuilderResultBean=objInvoiceAuditReportService.getInvoiceAuditReport(pathName, vessel,voyage, fromDate, toDate, auditName);
				reportBuilderResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return reportBuilderResultBean;
		}

	// excel
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)	
/*		public @ResponseBody InvoiceAuditReportResultBean exportExcel(@RequestParam("pathName") String pathName, HttpServletRequest request,
				HttpServletResponse response) throws CustomException {*/
	public @ResponseBody InvoiceAuditReportResultBean exportExcel(@RequestBody InvoiceAuditReportResultBean data, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		InvoiceAuditReportResultBean reportBuilderResultBean = new InvoiceAuditReportResultBean();
		try {
		//	String fileName = UUID.randomUUID() + "_InvoiceAuditReport";
			objInvoiceAuditReportService.excellexport( data, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
}
