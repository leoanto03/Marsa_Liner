package com.feedertech.salesmktg.pricing.invoiceDelayReport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;

@Controller
@RequestMapping(value = "app/invoiceDelayReport")
public class InvoiceDelayReportController {
	
	@Autowired
	InvoiceDelayReportService invoiceDelayReportServ;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/generateExcel")
	public @ResponseBody InvoiceDelayReportResultBean excelExport(@RequestBody InvoiceDelayReportBean oneOffBean) {
		InvoiceDelayReportResultBean bean =new InvoiceDelayReportResultBean();
		
		try {
			invoiceDelayReportServ.excelExport(ConfigurationProps.exportFilesPath,oneOffBean);
			bean.setSuccess(true);
		}catch(Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3807", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return bean;
	}

}
