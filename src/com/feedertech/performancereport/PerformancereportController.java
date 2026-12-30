package com.feedertech.performancereport;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;


@Controller
@RequestMapping(value = "app/performance")
public class PerformancereportController {
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(PerformancereportDaoImpl.class);
	
	@Autowired
	PerformancereportService performancereportService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/voyagesclosed")
	public @ResponseBody PerformancereportResultBean getVoyagesClosed(@RequestParam("voyagesClosedFlag") String voyagesClosedFlag,@RequestParam("fromDate") String fromDate,@RequestParam("toDate") String toDate) throws CustomException, InterruptedException {
		PerformancereportResultBean performancereportResultBean = new PerformancereportResultBean();
		try{
			performancereportResultBean.setListBean(performancereportService.getVoyagesClosed(voyagesClosedFlag,fromDate,toDate));
			performancereportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0100","","VoyageClosed");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return performancereportResultBean;
	
	}
	
	@RequestMapping("/voyagestobeclosed")
	public @ResponseBody PerformancereportResultBean getVoyagesToBeClosed() throws CustomException, InterruptedException {
		PerformancereportResultBean performancereportResultBean = new PerformancereportResultBean();
		try{
			performancereportResultBean.setListBean(performancereportService.getVoyagesToBeClosed());
			performancereportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0100","","Voyages to be Closed");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return performancereportResultBean;
	
	}
	
	@RequestMapping("/currentvoyages")
	public @ResponseBody PerformancereportResultBean getCurrentVoyages(@RequestParam("currentvoyagesFlag") String currentvoyagesFlag) throws CustomException, InterruptedException {
		PerformancereportResultBean performancereportResultBean = new PerformancereportResultBean();
		try{
			performancereportResultBean.setListBean(performancereportService.getCurrentVoyages(currentvoyagesFlag));
			performancereportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0100","","Current Voyages");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return performancereportResultBean;
	
	}
	
	@RequestMapping("/expectedvoyages")
	public @ResponseBody PerformancereportResultBean getExpectedVoyages() throws CustomException, InterruptedException {
		PerformancereportResultBean performancereportResultBean = new PerformancereportResultBean();
		try{
			performancereportResultBean.setListBean(performancereportService.getExpectedVoyages());
			performancereportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0100","","Expected Voyages");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return performancereportResultBean;
	
	}
	
	@RequestMapping(value = "/generateExcel")
	public @ResponseBody PerformancereportResultBean getExcelExportList(@RequestParam("voyagesClosedFlag") String voyagesClosedFlag,@RequestParam("fromDate") String fromDate,@RequestParam("toDate") String toDate,@RequestParam("currentvoyagesFlag") String currentvoyagesFlag) throws CustomException {
		PerformancereportResultBean resultBean = new PerformancereportResultBean();
		try {
			resultBean.setSuccess(false);
			System.out.println("performance excel");
			performancereportService.excelExport(voyagesClosedFlag,fromDate,toDate,currentvoyagesFlag);
				resultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0100","","Export Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/generateRVExcel")
	public @ResponseBody PerformancereportResultBean generateRVExcel(@RequestBody PerformancereportBean pfBean ) throws CustomException {
		PerformancereportResultBean resultBean = new PerformancereportResultBean();
		try {
			resultBean.setSuccess(false);
			performancereportService.generateRVExcel(pfBean);
				resultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
}
