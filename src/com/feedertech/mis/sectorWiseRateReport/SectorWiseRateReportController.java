package com.feedertech.mis.sectorWiseRateReport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;

@Controller
@RequestMapping(value = "app/sectorWiseRateReport")
public class SectorWiseRateReportController {
	
	@Autowired
	SectorWiseRateReportService swrService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/generateExcel")
	public @ResponseBody SectorWiseRateReportResultBean generateExcel(@RequestBody SectorWiseRateReportBean objBean) {
		SectorWiseRateReportResultBean rBean = new SectorWiseRateReportResultBean();
		try {
			rBean = swrService.generateExcel(ConfigurationProps.exportFilesPath,objBean);
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			try {
//				auditLogDao.auditLogForInsertList(new Object(), "F3853", "", "REPORT");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return rBean;
	}

}
