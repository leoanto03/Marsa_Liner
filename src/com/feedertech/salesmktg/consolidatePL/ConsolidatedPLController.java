package com.feedertech.salesmktg.consolidatePL;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "app/consolidatePL")
public class ConsolidatedPLController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ConsolidatedPLController.class);

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	private ConsolidatedPLReportService consolidatedPlReportService;

	@RequestMapping("/dropDown")
	public @ResponseBody ConsolidatedPLResultBean getDropDown() throws CustomException {

		ConsolidatedPLResultBean dailyLoadingReportResultBean = new ConsolidatedPLResultBean();
		try {

			dailyLoadingReportResultBean = consolidatedPlReportService.getDropDown();
		} catch (Exception e) {
			throw new CustomException();
		}
		return dailyLoadingReportResultBean;
	}

	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody ConsolidatedPLResultBean exportDailyLoadinReportExcel(@RequestBody ConsolidatedPLReportBean conPlReportBean, HttpServletRequest request,

	HttpServletResponse response) {

		ConsolidatedPLResultBean rb = null;

		try {
			rb = consolidatedPlReportService.exportConsolidatedPLReport(ConfigurationProps.exportFilesPath, conPlReportBean);
			// dailyLoadingBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3546","","Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rb;
	}

}
