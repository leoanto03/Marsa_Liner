package com.feedertech.mis.summaryReport;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value="app/misreport/summaryReport")
public class SummaryReportController {
	
	@Autowired
	SummaryReportService summaryReportService;

	//private final static Logger LOGGER = LoggerFactory.getLogger(SummaryReportController.class);

	@Autowired
	AuditLogDAO auditLogDao;
	
	
	@RequestMapping(value = "/getDropDownList")
	public @ResponseBody SummaryReportResultBean getDropDownList(@RequestBody SummaryReportBean summaryBean) {
		SummaryReportResultBean resultBean = new SummaryReportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		try {
			summaryBean.setUserId(userDetails.getUserId());
			summaryBean.setCompanyCode(userDetails.getCompanyCode());
			resultBean.setVesselList(summaryReportService.getVesselList(summaryBean));
			resultBean.setVoyageList(summaryReportService.getVoyageList(summaryBean));
			resultBean.setServiceList(summaryReportService.getServiceList(summaryBean));
			resultBean.setCompanyList(summaryReportService.getCompanyList(summaryBean));

		} catch (Exception e) {
			//LOGGER.error("Error in getDropDownList", e);
		}
	
		//LOGGER.error("Message" +resultBean.getVesselList().size());
		//LOGGER.error("voyage" +resultBean.getVesselList().size());
		//LOGGER.error("Service" +resultBean.getServiceList().size());
		//LOGGER.error("Company" +resultBean.getCompanyList().size());
		return resultBean;
	}

	@RequestMapping(value = "/getMainReport")
	public @ResponseBody SummaryReportResultBean getMainReport(@RequestBody SummaryReportBean summaryBean) {
		SummaryReportResultBean resultBean = new SummaryReportResultBean();
		try {
			resultBean=summaryReportService.getMainReport(summaryBean);

		} catch (Exception e) {
			//LOGGER.error("Error in getMainReport", e);
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3455","","View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return resultBean;
	}

	@RequestMapping(value = "/exportExcel")
	public @ResponseBody SummaryReportResultBean exportExcel(@RequestBody SummaryReportBean summaryBean, HttpServletRequest request) {
		SummaryReportResultBean result = new SummaryReportResultBean();
		try {
			String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
			result.setSuccess(summaryReportService.exportExcel(filePath, summaryBean));
		} catch (Exception e) {
			//LOGGER.error("Error in exportExcel", e);
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3455","","Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return result;
	}


}
