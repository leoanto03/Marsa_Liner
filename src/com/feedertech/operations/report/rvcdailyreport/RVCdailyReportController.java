package com.feedertech.operations.report.rvcdailyreport;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.operations.dangerousGoods.DGstatisticsBean;

@Controller
@RequestMapping(value = "app/RVCdailyReport")
public class RVCdailyReportController {
	
	@Autowired
	private RVCdailyReportService RVCdailyReportService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getCompany")
	public @ResponseBody RVCdailyReportResultBean getCompanyList() throws CustomException {
		RVCdailyReportResultBean objRVCdailyReportResultBean = new RVCdailyReportResultBean();

		try {
			objRVCdailyReportResultBean.setlRVCdailyReportBean(RVCdailyReportService.getCompanyList());
			objRVCdailyReportResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objRVCdailyReportResultBean;
	}
	
	@RequestMapping("/getYear")
	public @ResponseBody RVCdailyReportResultBean getYearList() throws CustomException {
		List objRVCdailyReportBean = new ArrayList();
		RVCdailyReportResultBean objRVCdailyReportResultBean = new RVCdailyReportResultBean();

		try {
			objRVCdailyReportResultBean.setYearList(RVCdailyReportService.getYearList());
			objRVCdailyReportResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objRVCdailyReportResultBean;
	}
	
	@RequestMapping("/ExcelRVCReport")
	public @ResponseBody RVCdailyReportResultBean ExcelRVCReport(@RequestBody RVCdailyReportBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		RVCdailyReportResultBean objresultBean = new RVCdailyReportResultBean();
		RVCdailyReportBean objRVCdailyReport = new RVCdailyReportBean();
		try {
			objRVCdailyReport = RVCdailyReportService.getWeek(objRequestBean);
			objRequestBean.setFromDate(objRVCdailyReport.getFromDate());
			objRequestBean.setToDate(objRVCdailyReport.getToDate());
			
			objresultBean = RVCdailyReportService.getRVCVoyageList(objRequestBean);
		
			RVCdailyReportService.ExcelRVCReport(objRequestBean,objresultBean.getlRVCReportBean(), ConfigurationProps.exportFilesPath);
			objresultBean.setFileName("RVC_Daily_Report.xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3752","","View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objresultBean;
	}
	
	// Controller for RVC Piechart

	@RequestMapping(value = "/getDgPieforAprRejStats", method = RequestMethod.POST)
	public @ResponseBody RVCdailyReportResultBean getDgPieforAprRejStats(@RequestParam("sector")String sector
			,@RequestParam("fromDate")String fromDate,@RequestParam("toDate")String toDate,@RequestParam("range")String range,@RequestParam("vslType")String vslType,@RequestBody DGstatisticsBean objRequestBean) throws Exception {
		RVCdailyReportResultBean objBillOfLaddingResultBean = new RVCdailyReportResultBean();
		try {
			objBillOfLaddingResultBean = RVCdailyReportService.getDgPieforAprRejStats(sector,fromDate,toDate,range,vslType,objRequestBean);
 			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBillOfLaddingResultBean;
	}

}
