package com.feedertech.salesmktg.ratematrixreport;

import javax.servlet.http.HttpServletRequest;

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
@RequestMapping(value = "app/ratematrixreport")
public class RateMatrixReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(RateMatrixReportController.class);

	@Autowired
	RateMatrixReportService objRateMatrixReportService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/search", method = RequestMethod.POST)
	public @ResponseBody RateMatrixReportResultBean searchQuoation(@RequestBody RateMatrixReportBean bean) throws CustomException {
		RateMatrixReportResultBean rateMatrixReportResultBean = new RateMatrixReportResultBean();

		try {
			rateMatrixReportResultBean.setlRateMatrixReportBean(objRateMatrixReportService.search(bean));
			rateMatrixReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3436", "", "Search");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return rateMatrixReportResultBean;

	}

	@RequestMapping(value = "/compare", method = RequestMethod.POST)
	public @ResponseBody RateMatrixReportResultBean rateCompareList(@RequestBody RateMatrixReportBean bean) throws CustomException {
		RateMatrixReportResultBean rateMatrixReportResultBean = new RateMatrixReportResultBean();

		try {
			rateMatrixReportResultBean.setlRateMatrixReportBean(objRateMatrixReportService.rateCompareList(bean));
			rateMatrixReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return rateMatrixReportResultBean;

	}

	@RequestMapping(value = "/excelexport", method = RequestMethod.POST)
	public @ResponseBody RateMatrixReportResultBean excelexport(@RequestBody RateMatrixReportResultBean bean, HttpServletRequest request)
			throws CustomException {
		RateMatrixReportResultBean rateMatrixReportResultBean = new RateMatrixReportResultBean();

		try {

			objRateMatrixReportService.createExceltomail(bean.getlRateMatrixReportBean(), ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return rateMatrixReportResultBean;

	}

	@RequestMapping(value = "/sendmail", method = RequestMethod.POST)
	public @ResponseBody RateMatrixReportResultBean sendmail(@RequestBody RateMatrixReportResultBean bean, HttpServletRequest request)
			throws CustomException {
		RateMatrixReportResultBean rateMatrixReportResultBean = new RateMatrixReportResultBean();

		try {

			objRateMatrixReportService.sendMail(bean.getlRateMatrixReportBean(), ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return rateMatrixReportResultBean;

	}
}
