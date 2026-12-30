package com.feedertech.salesmktg.swapDeclarationReport;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/swapDeclarationReport")

public class SwapDeclarationReportController {

	@Autowired
	private SwapDeclarationReportService objSwapDeclarationReportService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	// excel
	@RequestMapping(value = "/generateExcelReport", method = RequestMethod.POST)
	public @ResponseBody SwapDeclarationReportResultBean exportExcel(@RequestBody SwapDeclarationReportBean bean, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		SwapDeclarationReportResultBean TransDischargeLoadResultBean = new SwapDeclarationReportResultBean();
		try {
			objSwapDeclarationReportService.excellexport(bean, ConfigurationProps.exportFilesPath, null);
			TransDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3723", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return TransDischargeLoadResultBean;
	}

}
