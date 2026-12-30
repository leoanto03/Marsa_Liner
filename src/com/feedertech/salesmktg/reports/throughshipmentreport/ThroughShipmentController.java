package com.feedertech.salesmktg.reports.throughshipmentreport;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.reports.loadingavgreport.LoadingAvgReportBean;
import com.feedertech.salesmktg.reports.loadingavgreport.LoadingAvgReportResultBean;
import com.feedertech.salesmktg.reports.loadingavgreport.LoadingAvgReportService;

@Controller
@RequestMapping(value = "app/thruShipment")
public class ThroughShipmentController {

	@Autowired
	private ThroughShipmentService throughShipmentService;

	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping(value = "/excelExport")
	public @ResponseBody ThroughShipmentResultBean throughShipmentExcelReport(
			@RequestBody ThroughShipmentBean throughShipmentBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ThroughShipmentResultBean throughShipmentResultBean = new ThroughShipmentResultBean();

		try {
			throughShipmentResultBean=throughShipmentService.throughShipmentExcelReport(throughShipmentBean, ConfigurationProps.exportFilesPath);
			throughShipmentResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3526", "", "Export");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return throughShipmentResultBean;
	}

}