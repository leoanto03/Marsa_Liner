package com.feedertech.finance.controlscreen.jvreport;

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

@Controller
@RequestMapping(value = "app/jvreport")
public class JvReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(JvReportController.class);

	@Autowired
	JvReportService objJvReportService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/jvReport")
	public @ResponseBody JvReportResultBean getJvReport(@RequestBody JvReportBean bean) throws Exception {
		JvReportResultBean rbean = new JvReportResultBean();
		try {

			rbean.setlJvTariffBean(objJvReportService.getJvReport(bean));
			rbean.setSuccess(true);
		} catch (Exception e) {
			rbean.setSuccess(false);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0360", "", "SEARCH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return rbean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody JvReportResultBean getVoyage() throws Exception {
		JvReportResultBean rbean = new JvReportResultBean();
		try {

			rbean.setlJvTariffBean(objJvReportService.getVoyage());
			rbean.setSuccess(true);
		} catch (Exception e) {
			rbean.setSuccess(false);
		}

		return rbean;
	}

	// excel
	@RequestMapping(value = "/excel", method = RequestMethod.POST)
	public @ResponseBody JvReportResultBean exportExcel(@RequestBody JvReportBean bean, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		JvReportResultBean reportBuilderResultBean = new JvReportResultBean();
		try {
			objJvReportService.excellexport(bean, ConfigurationProps.exportFilesPath, bean.getFilename());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0360", "", "EXCEL");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/excelRev", method = RequestMethod.POST)
	public @ResponseBody JvReportResultBean exportExcelRev(@RequestBody JvReportBean bean, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		JvReportResultBean reportBuilderResultBean = new JvReportResultBean();
		try {
			objJvReportService.exportExcelRev(bean, ConfigurationProps.exportFilesPath, bean.getFilename());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0360", "", "EXCELREV");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping("/insert")
	public @ResponseBody JvReportResultBean InsertJournerVouchar(@RequestBody JvReportBean bean) throws Exception {
		JvReportResultBean rbean = new JvReportResultBean();
		try {

			rbean = objJvReportService.InsertJournerVouchar(bean);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}
	
	@RequestMapping("/showdata")
	public @ResponseBody JvReportResultBean ShowJournerVouchar(@RequestBody JvReportBean bean) throws Exception {
		JvReportResultBean rbean = new JvReportResultBean();
		try {

			rbean = objJvReportService.showJournerVouchar(bean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0360", "", "ALLOCATEREVENUE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return rbean;
	}
	
	@RequestMapping("/insertjv")
	public @ResponseBody JvReportResultBean inserJV(@RequestBody JvReportResultBean bean) throws Exception {
		JvReportResultBean rbean = new JvReportResultBean();
		try {

			rbean = objJvReportService.insertjv(bean);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}
	
	@RequestMapping(value = "/excelPqRev", method = RequestMethod.POST)
	public @ResponseBody JvReportResultBean excelPqRev(@RequestBody JvReportBean bean, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		JvReportResultBean reportBuilderResultBean = new JvReportResultBean();
		try {
			reportBuilderResultBean = objJvReportService.exportExcelRev(bean, ConfigurationProps.exportFilesPath, bean.getFilename());
			reportBuilderResultBean.setFilepath(ConfigurationProps.exportFilesPath);
//			reportBuilderResultBean.setSuccess(true);
//			reportBuilderResultBean.setMessage("PQ Report.xlsx");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3618", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return reportBuilderResultBean;
	}
}
