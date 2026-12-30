package com.feedertech.finance.compdatewiselist;

import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/compdatereport")
public class CompdatewieslistController {
	
	@Autowired
	private CompdatewieslistService CompdatewieslistReportService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/generateExcelReport")
	public @ResponseBody CompdatewieslistResultBean generateExcelReport(@RequestBody CompdatewieslistBean objRequestBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		CompdatewieslistResultBean objresultBean = new CompdatewieslistResultBean();
		try {
			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			//objRequestBean.setNumber(number);
			CompdatewieslistReportService.generateExcelReport(objRequestBean, ConfigurationProps.exportFilesPath, number);
			objresultBean.setFileName("Company_Datewise_Report" + number + ".xlsx");
			objresultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3713", "", "Export Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return objresultBean;
	}

}
