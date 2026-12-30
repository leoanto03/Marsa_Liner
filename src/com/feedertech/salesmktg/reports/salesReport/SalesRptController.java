package com.feedertech.salesmktg.reports.salesReport;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.reportBuilder.ReportBuilderController;

@Controller
@RequestMapping(value = "app/salesRpt")
public class SalesRptController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ReportBuilderController.class);

	@Autowired
	private SalesRptService objSalesRptService;
	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/exportToExcel", method = RequestMethod.POST)
	public @ResponseBody SalesRptResultBean exportTBExcel(@RequestBody SalesRptBean salesRptBean, HttpServletRequest request,
			HttpServletResponse response) {
		SalesRptResultBean objSalesRptResultBean = new SalesRptResultBean();
		boolean isSuccess = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			salesRptBean.setUserId(userId);
			objSalesRptResultBean.setFileName(objSalesRptService.exportToExcel(ConfigurationProps.exportFilesPath, salesRptBean));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0337", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objSalesRptResultBean;
	}
	
	@RequestMapping("/defaultSectorList")
	public @ResponseBody SalesRptResultBean getDefaultSectorList() throws CustomException {
		SalesRptResultBean objBean = new SalesRptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			objBean = objSalesRptService.getDefaultSectorList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/defaultPortList")
	public @ResponseBody SalesRptResultBean getDefaultPortList() throws CustomException {
		SalesRptResultBean objBean = new SalesRptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			objBean = objSalesRptService.getDefaultPortList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	@RequestMapping("/voyagePort")
	public @ResponseBody SalesRptResultBean getVoyagePort(@RequestParam("voyageCode") String voyageCode) throws CustomException {
		SalesRptResultBean objBean = new SalesRptResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			objBean = objSalesRptService.getVoyagePortList(voyageCode, userDetails.isAgent(), userDetails.getUserPortStr());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

}
