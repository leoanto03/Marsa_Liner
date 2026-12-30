package com.feedertech.salesmktg.reports.quotvsgenTariffReport;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.reports.freightReport.FreightReportBean;
import com.feedertech.salesmktg.reports.freightReport.FreightReportResultBean;

@Controller
@RequestMapping(value="app/quotvsgentariff")
public class QuotVSGenTariffController {
	
	@Autowired
	QuotVSGenTariffService quotGenService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/viewExcelReport", method = RequestMethod.POST)
	public @ResponseBody FreightReportResultBean viewExcelReport(@RequestBody FreightReportBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		FreightReportResultBean rBean = new FreightReportResultBean();
		try {
			rBean = quotGenService.viewExcelReport(bean);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3814", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rBean;
	}

}
