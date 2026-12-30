package com.feedertech.mis.balanceToLoadReport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.mis.utilization.UtilizationResultBean;

@Controller
@RequestMapping(value = "app/balancetoload")
public class BalanceToLoadReportController {
	
	@Autowired
	BalanceToLoadReportService btlService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/exportExcel")
	public @ResponseBody BalanceToLoadReportResultBean btlexport(@RequestParam ("vesselId") String vessel,@RequestParam ("voyageId") String voyage,
			@RequestParam ("port") String port,@RequestParam ("filename") String filename,@RequestParam ("slot") String slot) throws Exception {
		BalanceToLoadReportResultBean rBean = new BalanceToLoadReportResultBean();
		try {
			rBean = btlService.btlexport(vessel,voyage,port,filename,slot);
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3835", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rBean;
	}
	
	@RequestMapping("/viewReport")
	public @ResponseBody BalanceToLoadReportResultBean viewReport(@RequestParam ("vesselId") String vessel,@RequestParam ("voyageId") String voyage,
			@RequestParam ("port") String port,@RequestParam ("slot") String slot) throws Exception {
		BalanceToLoadReportResultBean rBean = new BalanceToLoadReportResultBean();
		try {
			rBean = btlService.viewReport(vessel,voyage,port,slot);
		} catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3835", "", "VIEW REPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rBean;
	}
	
	@RequestMapping("/getServiceVoyageList")
	public @ResponseBody UtilizationResultBean getServiceVoyageList(@RequestParam("serviceId") String serviceId){
		UtilizationResultBean utilizationResultBean = new UtilizationResultBean();
		
		try {
		
		utilizationResultBean.setVesselList(btlService.getServiceVoyageList(serviceId));
		utilizationResultBean.setSuccess(true);
		
		}catch(Exception e) {
			e.printStackTrace();	
		}
		
		return utilizationResultBean;
	}
	
	@RequestMapping("/getVoyageList")
	public @ResponseBody UtilizationResultBean getVoyageList(@RequestParam(value="vesselId") String vesselId, @RequestParam(value="sector") String serviceId){
		
		UtilizationResultBean utilizationResultBean =new UtilizationResultBean();
		try {
		
		utilizationResultBean.setChartBean(btlService.getVoyageList(vesselId,serviceId));
		utilizationResultBean.setSuccess(true);
		
		
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return utilizationResultBean;
	}

}
