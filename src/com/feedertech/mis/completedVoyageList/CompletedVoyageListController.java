package com.feedertech.mis.completedVoyageList;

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

@Controller
@RequestMapping(value = "app/completedVoyageList")
public class CompletedVoyageListController {
	
	@Autowired
	private CompletedVoyageListService completedVoyageListService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getCompanyList")
	public @ResponseBody CompletedVoyageListResultBean getCompanyList() {
		CompletedVoyageListResultBean objCompletedVoyageListResultBean = new CompletedVoyageListResultBean();
		objCompletedVoyageListResultBean.setCompanyList(completedVoyageListService.getCompanyList());
		return objCompletedVoyageListResultBean;
	}
	
	@RequestMapping(value = "/viewReport", method = RequestMethod.POST)
	public @ResponseBody CompletedVoyageListResultBean getViewDetails(@RequestBody CompletedVoyageListBean bean) throws CustomException {
		CompletedVoyageListResultBean objCompletedVoyageListResultBean = new CompletedVoyageListResultBean();
		try {
			objCompletedVoyageListResultBean = completedVoyageListService.getViewDetails(bean);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3795","","View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objCompletedVoyageListResultBean;
	}
	
	@RequestMapping("/exportCompletedVoyageListExcel")
	public @ResponseBody CompletedVoyageListResultBean exportCompletedVoyageListExcel(@RequestParam("fromDt") String fromDt, @RequestParam("toDt") String toDt,
			@RequestParam("companyCode") String companyCode) throws CustomException {
		CompletedVoyageListResultBean objCompletedVoyageListResultBean = new CompletedVoyageListResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = completedVoyageListService.exportCompletedVoyageListExcel(fromDt, toDt, companyCode, ConfigurationProps.exportFilesPath);
			objCompletedVoyageListResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3795","","Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objCompletedVoyageListResultBean;
	}

}
