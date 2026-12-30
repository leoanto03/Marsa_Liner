package com.feedertech.mis.transreport;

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

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;

@Controller
@RequestMapping(value = "app/transreport")
public class TransReportController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TransReportController.class);

	@Autowired
	private TransReportService objTransReportService;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/reportDesign")
	public @ResponseBody TransReportResultBean reportDesign() throws CustomException {
		TransReportResultBean transReportResultBean = new TransReportResultBean();

		try {
			transReportResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "transReport.xml"));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return transReportResultBean;
	}

	@RequestMapping("/reportData")
	public @ResponseBody TransReportResultBean getReport(@RequestBody TransReportBean bean) throws CustomException {
		TransReportResultBean objBean = new TransReportResultBean();
		try {
			objBean.setlTransReportBean(objTransReportService.getReport(bean));
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping(value = "/excellexport", method = RequestMethod.POST)
	public @ResponseBody TransReportResultBean exportExcel(@RequestBody TransReportBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TransReportResultBean transReportResultBean = new TransReportResultBean();
		try {

			objTransReportService.generateTransSummaryexcel(bean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3466", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return transReportResultBean;
	}
	@RequestMapping(value = "/pendingAssignCOntainer", method = RequestMethod.POST)
	public @ResponseBody TransReportResultBean pendingAssignCOntainer(@RequestBody TransReportBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TransReportResultBean transReportResultBean = new TransReportResultBean();
		try {

			objTransReportService.pendingAssignCOntainer(bean,bean.getFilename(), ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3547", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return transReportResultBean;
	}
	
	@RequestMapping(value = "/pendingAssign", method = RequestMethod.POST)
	public @ResponseBody TransReportResultBean pendingAssign(@RequestBody TransReportBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TransReportResultBean transReportResultBean = new TransReportResultBean();
		try {

			objTransReportService.pendingAssign(bean,bean.getFilename(), ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return transReportResultBean;
	}
	
	@RequestMapping(value = "/pendingAssignAll", method = RequestMethod.POST)
	public @ResponseBody TransReportResultBean pendingAssignAll(@RequestBody TransReportBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		TransReportResultBean transReportResultBean = new TransReportResultBean();
		try {

			objTransReportService.pendingAssignAll(bean,bean.getFilename(), ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return transReportResultBean;
	}
}
