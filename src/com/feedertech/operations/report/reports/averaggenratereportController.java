package com.feedertech.operations.report.reports;





import java.util.Random;

import javax.servlet.ServletContext;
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
@RequestMapping(value = "app/reports1")
public class averaggenratereportController {
	
	@Autowired
	private averaggenratereportService reports1Service;
	
	@Autowired
	ServletContext context;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	
	@RequestMapping(value ="/viewSubmitReport" , method = RequestMethod.POST)
	public @ResponseBody averaggenratereportResultBean generateLoadingSummaryDetails(@RequestBody averaggenratereportBean bean)
	      throws CustomException {
		averaggenratereportResultBean objFinalLoadingSummaryResultBean = new averaggenratereportResultBean();
		try {
			objFinalLoadingSummaryResultBean = reports1Service.getViewLoadingSummary(bean);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3709","","View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objFinalLoadingSummaryResultBean;
	}

	@RequestMapping("/generateExcelReport")
	public @ResponseBody averaggenratereportResultBean generateExcelReport(@RequestBody averaggenratereportBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		averaggenratereportResultBean objresultBean = new averaggenratereportResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			reports1Service.generateExcelReport(objRequestBean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("GFS_Average_Rate_Report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3709","","Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objresultBean;
	}
}


