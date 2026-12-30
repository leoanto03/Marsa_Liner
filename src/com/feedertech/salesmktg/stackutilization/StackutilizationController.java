package com.feedertech.salesmktg.stackutilization;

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
import com.feedertech.salesmktg.stackusage.StackUsageBean;
import com.feedertech.salesmktg.stackusage.StackUsageService;

@Controller
@RequestMapping(value = "app/stackutilization")
public class StackutilizationController {
	
	@Autowired
	StackUsageService objStackUsageService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/excelexport", method = RequestMethod.POST)
	public @ResponseBody boolean excellexport(@RequestBody StackUsageBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		boolean result=false;
		try {
			objStackUsageService.excellexport(objWholeData, ConfigurationProps.exportFilesPath);
			result=true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3484", "", "Export Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return result;
	}

}
