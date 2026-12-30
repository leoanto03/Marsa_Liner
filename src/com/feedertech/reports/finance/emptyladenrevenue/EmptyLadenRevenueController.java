package com.feedertech.reports.finance.emptyladenrevenue;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "app/emptyLadenrevenue")
public class EmptyLadenRevenueController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(EmptyLadenRevenueController.class);

	@Autowired
	private EmptyLadenRevenueService objJournalBookService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping(value = "/getemptyLadenrevenueData")
	public @ResponseBody EmptyLadenRevenueResultBean getemptyLadenrevenueData(@RequestBody EmptyLadenRevenue objEmptyLadenRevenue) {
		 EmptyLadenRevenueResultBean objJournalBookResultBean = new EmptyLadenRevenueResultBean();
		try {
			objJournalBookResultBean.setEmptyLadenRevenueList(objJournalBookService.getemptyLadenrevenueData(objEmptyLadenRevenue));
			objJournalBookResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3649", "", "Search");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return objJournalBookResultBean;
	}

	// excel
	@RequestMapping(value = "/exportemptyLadenrevenueData", method = RequestMethod.POST)
	public @ResponseBody EmptyLadenRevenueResultBean exportExcel(@RequestBody EmptyLadenRevenue objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		EmptyLadenRevenueResultBean reportBuilderResultBean = new EmptyLadenRevenueResultBean();
		System.out.println("export++++++++++++");
		try {

			objJournalBookService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3649", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return reportBuilderResultBean;
	}

}