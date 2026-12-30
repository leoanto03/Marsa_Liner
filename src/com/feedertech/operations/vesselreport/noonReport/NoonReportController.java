package com.feedertech.operations.vesselreport.noonReport;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/operations/noonreport")
public class NoonReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(NoonReportController.class);

	@Autowired
	NoonReportService noonReportService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/noonReportList")
	public @ResponseBody NoonReportResultBean getNoonReportList(@RequestBody NoonReportBean noonReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		NoonReportResultBean bean = null;
		try {
			bean = noonReportService.getNoonReportList(noonReport, userDetails.isAgent(), userDetails.getUserPortStr());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3668", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return bean;
	}

	@RequestMapping("/edit")
	public @ResponseBody NoonReportResultBean editVesselArrivalReport(@RequestBody String noonid) throws CustomException {
		NoonReportResultBean resultBean = new NoonReportResultBean();
		try {
			NoonReportBean bean = noonReportService.geteditNoonReport(noonid);
			resultBean.setNoonReportBean(bean);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			resultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/exportToExcel", method = RequestMethod.POST)
	public @ResponseBody NoonReportResultBean exportExcel(HttpServletRequest request, HttpServletResponse response) {
		NoonReportResultBean beanResult = new NoonReportResultBean();
		boolean isSuccess = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			beanResult.setFileName(noonReportService.exportToExcel(ConfigurationProps.exportFilesPath));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return beanResult;
	}

}
