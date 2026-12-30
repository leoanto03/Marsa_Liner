package com.feedertech.salesmktg.reports.loadingavgreport;


import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/loadingAvg")
public class LoadingAvgReportController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(LoadingAvgReportController.class);

	@Autowired
	private LoadingAvgReportService loadingAvgReport;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody LoadingAvgReportResultBean getLoadingsAvgReportList(@RequestBody LoadingAvgReportBean weeklyPerformanceBeanObj)
			throws CustomException {
		LoadingAvgReportResultBean loadingAvgresultBean = new LoadingAvgReportResultBean();
		System.out.println("view weekly performance report");
		try {
	//		LoadingAvgReportBean weeklyBean=loadingAvgReport.getWeek(weeklyPerformanceBeanObj);
	//		weeklyPerformanceBeanObj.setToDate(weeklyBean.getToDate());
			
			loadingAvgresultBean = loadingAvgReport.getLoadingsAvgReportList(weeklyPerformanceBeanObj);
		/*	objWeeklyPerformanceResultBean.setlWeeklyPerformanceBean(objWeeklyPerformanceBean);
			weeklyPerformanceBeanObj.setWeek(weeklyBean.getWeek());
			objWeeklyPerformanceResultBean.setWeeklyPerformanceBean(weeklyPerformanceBeanObj);*/
			loadingAvgresultBean.setSuccess(true);

		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return loadingAvgresultBean;
	}

	@RequestMapping("/weeklyList")
	public @ResponseBody LoadingAvgReportResultBean getLoadingsAvgWeeklyReportList(@RequestBody LoadingAvgReportBean weeklyPerformanceBeanObj)
			throws CustomException {
		LoadingAvgReportResultBean loadingAvgresultBean = new LoadingAvgReportResultBean();
		System.out.println("view weekly performance report");
		try {
			
			loadingAvgresultBean = loadingAvgReport.getLoadingsAvgWeeklyReportList(weeklyPerformanceBeanObj);
			loadingAvgresultBean.setSuccess(true);

		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return loadingAvgresultBean;
	}

	

	@RequestMapping("/getYear")
	public @ResponseBody LoadingAvgReportResultBean getYearList() throws CustomException {
		List objWeeklyPerformanceBean = new ArrayList();
		LoadingAvgReportResultBean objWeeklyPerformanceResultBean = new LoadingAvgReportResultBean();

		try {
			objWeeklyPerformanceResultBean.setYearList(loadingAvgReport.getYearList());
			objWeeklyPerformanceResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objWeeklyPerformanceResultBean;
	}
	
	

	@RequestMapping(value = "/monthlyExcelExport")
	public @ResponseBody LoadingAvgReportResultBean loadingAvgMonthlyExcelExport(@RequestBody LoadingAvgReportBean loadingAvgReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		LoadingAvgReportResultBean loadingAvgReportResultBean = new LoadingAvgReportResultBean();
		String exFlag = "";
		try {
			System.out.println("loadng avg excel exp monthly excel");
			exFlag = loadingAvgReport.loadingAvgMonthlyExcelExport(loadingAvgReportBean, ConfigurationProps.exportFilesPath,"month");
			if(exFlag.equalsIgnoreCase("Yes"))
				loadingAvgReportResultBean.setSuccess(true);
			else
				loadingAvgReportResultBean.setSuccess(false);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3493", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return loadingAvgReportResultBean;
	}
	
	@RequestMapping(value = "/weeklyExcelExport")
	public @ResponseBody LoadingAvgReportResultBean loadingAvgWeekExcelExport(@RequestBody LoadingAvgReportBean loadingAvgReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		LoadingAvgReportResultBean loadingAvgReportResultBean = new LoadingAvgReportResultBean();
		String exFlag = "";
		try {
			System.out.println("loadng avg excel exp week excel");
			exFlag = loadingAvgReport.loadingAvgMonthlyExcelExport(loadingAvgReportBean, ConfigurationProps.exportFilesPath,"week");
			if(exFlag.equalsIgnoreCase("Yes"))
				loadingAvgReportResultBean.setSuccess(true);
			else
				loadingAvgReportResultBean.setSuccess(false);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return loadingAvgReportResultBean;
	}
	
	
	@RequestMapping(value = "/weeklySplitUpExcelExport")
	public @ResponseBody LoadingAvgReportResultBean loadingAvgWeekSplitUpExcelExport(@RequestBody LoadingAvgReportBean loadingAvgReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		LoadingAvgReportResultBean loadingAvgReportResultBean = new LoadingAvgReportResultBean();
		String exFlag = "";
		try {
			System.out.println("loading Week Splited excel Export");
			exFlag = loadingAvgReport.loadingAvgMonthlyExcelExport(loadingAvgReportBean, ConfigurationProps.exportFilesPath,"weeklySplitUp");
			if(exFlag.equalsIgnoreCase("Yes"))
				loadingAvgReportResultBean.setSuccess(true);
			else
				loadingAvgReportResultBean.setSuccess(false);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return loadingAvgReportResultBean;
	}
	
	@RequestMapping(value = "/averageRevenue")
	public @ResponseBody LoadingAvgReportResultBean averageRevenue(@RequestBody LoadingAvgReportBean loadingAvgReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		LoadingAvgReportResultBean loadingAvgReportResultBean = new LoadingAvgReportResultBean();

		try { 
			loadingAvgReportResultBean.setlAverageRevBean(loadingAvgReport.averageRevenue(loadingAvgReportBean));
			loadingAvgReportResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return loadingAvgReportResultBean;
	}
	
	@RequestMapping(value = "/averageRevenueexcel")
	public @ResponseBody LoadingAvgReportResultBean averageRevenueexcel(@RequestBody LoadingAvgReportBean loadingAvgReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		LoadingAvgReportResultBean loadingAvgReportResultBean = new LoadingAvgReportResultBean();

		try { 
		loadingAvgReport.averageRevenueExcel(loadingAvgReportBean,ConfigurationProps.exportFilesPath);
			loadingAvgReportResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3526", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return loadingAvgReportResultBean;
	}
	 
	@RequestMapping(value = "/averageRate")
	public @ResponseBody LoadingAvgReportResultBean averageRate(@RequestBody LoadingAvgReportBean loadingAvgReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		LoadingAvgReportResultBean loadingAvgReportResultBean = new LoadingAvgReportResultBean();

		try { 
			loadingAvgReportResultBean.setlAverageRevBean(loadingAvgReport.averageRate(loadingAvgReportBean));
			loadingAvgReportResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return loadingAvgReportResultBean;
	}
	
	@RequestMapping(value = "/averageRateexcel")
	public @ResponseBody LoadingAvgReportResultBean averageRateexcel(@RequestBody LoadingAvgReportBean loadingAvgReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		LoadingAvgReportResultBean loadingAvgReportResultBean = new LoadingAvgReportResultBean();

		try { 
		loadingAvgReport.averageRateExcel(loadingAvgReportBean,ConfigurationProps.exportFilesPath);
			loadingAvgReportResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3525", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return loadingAvgReportResultBean;
	}
	@RequestMapping("/getVoyageService")
	public @ResponseBody List<LoadingAvgReportBean> getVoyageService(@RequestParam("service") String service) throws CustomException {
	    try {
	        // Call the service method to get the list of voyages
	        return loadingAvgReport.getVoyageList(service);
	    } catch (Exception e) {
	        System.out.println(e);
	        //LOGGER.error("Error", e);
	        throw new CustomException();
	    }
	}

	 
}