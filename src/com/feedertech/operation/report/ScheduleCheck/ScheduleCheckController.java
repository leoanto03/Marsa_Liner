package com.feedertech.operation.report.ScheduleCheck;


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

@RequestMapping(value = "app/scheduleCheck")
public class ScheduleCheckController {
	
	@Autowired
	private ScheduleCheckService ObjVesselReportService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
	public @ResponseBody ScheduleCheckResultBean getExcelReportExportList(@RequestBody ScheduleCheckBean objVesselReportBean, HttpServletRequest request,
		HttpServletResponse response) throws CustomException {
		ScheduleCheckResultBean objVesselReportResultBean = new ScheduleCheckResultBean();
		try {
			System.out.println("List Of  fee excel");
			objVesselReportResultBean.setSearchList(ObjVesselReportService.searchportDtl(objVesselReportBean));			
			ObjVesselReportService.excellExport(objVesselReportResultBean, objVesselReportBean, ConfigurationProps.exportFilesPath);

			objVesselReportResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);

	} finally {
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3726", "", "Export");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	return objVesselReportResultBean;
}

}
