package com.feedertech.mis.salesreportWithAvg;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.salesmktg.swapExcessReport.SwapExcessReportBean;
import com.feedertech.salesmktg.swapExcessReport.SwapExcessReportResultBean;

@Controller
@RequestMapping(value = "app/salesrptavg")
public class salesRptWithAvgCtrl {
	
	@Autowired
	salesRptWithAvgService srpwithAvg;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getService")
	public @ResponseBody List<SelectivityBean> getService() throws Exception {
		List<SelectivityBean> objCommonUtilityBean = new ArrayList<>();
		try {
			objCommonUtilityBean = srpwithAvg.getService();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCommonUtilityBean;
	}
	
	@RequestMapping("/getVoyage")
	public @ResponseBody List<SelectivityBean> getVoyage() throws Exception {
		List<SelectivityBean> objCommonUtilityBean = new ArrayList<>();
		try {
			objCommonUtilityBean = srpwithAvg.getVoyage();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCommonUtilityBean;
	}
	
	@RequestMapping("/getVoyageService")
	public @ResponseBody List<SelectivityBean> getVoyageService(@RequestParam("service") String service) throws Exception {
		List<SelectivityBean> objCommonUtilityBean = new ArrayList<>();
		try {
			objCommonUtilityBean = srpwithAvg.getVoyageService(service);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objCommonUtilityBean;
	}
	
	@RequestMapping("/excessExport")
	public @ResponseBody salesRptWithAvgResultBean excessExport(@RequestParam("service") String service,@RequestParam("voyage") String voyage, 
			@RequestParam("slot") String slot,@RequestParam("subslot") String subslot, @RequestParam("fromDate") String fromDate,@RequestParam("toDate") String toDate) throws Exception{
		salesRptWithAvgResultBean rBean = new salesRptWithAvgResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			rBean.setMessage(srpwithAvg.excessExport(service,voyage, ConfigurationProps.exportFilesPath, number,slot,subslot,fromDate,toDate));
			
			if(rBean.getMessage().equalsIgnoreCase("")) {
			rBean.setFilePath(ConfigurationProps.exportFilesPath);
			rBean.setFileName("Avg_sales_report_" + number + ".xlsx");
			rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3818", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rBean;
	}

}
