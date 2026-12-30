package com.feedertech.mis.billingProvision;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
@RequestMapping(value = "app/billingProvision")
public class BillingProvisionController {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(BillingProvisionController.class);

	@Autowired
	private BillingProvisionService billingProvisionService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getCompanyList")
	public @ResponseBody BillingProvisionResultBean getCompanyList() {
		BillingProvisionResultBean objBillingProvisionResultBean = new BillingProvisionResultBean();
		objBillingProvisionResultBean.setCompanyList(billingProvisionService.getCompanyList());
		return objBillingProvisionResultBean;
	}

	@RequestMapping(value = "/viewReport", method = RequestMethod.POST)
	public @ResponseBody BillingProvisionResultBean getViewDetails(@RequestBody BillingProvisionBean bean) throws CustomException {
		BillingProvisionResultBean objBillingProvisionResultBean = new BillingProvisionResultBean();
		try {
			objBillingProvisionResultBean = billingProvisionService.getViewDetails(bean);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3796","","View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objBillingProvisionResultBean;
	}

	@RequestMapping("/exportBillingProvisionExcel")
	public @ResponseBody BillingProvisionResultBean exportBillingProvisionExcel(@RequestParam("tillDate") String tillDate, @RequestParam("companyCode") String companyCode)
			throws CustomException {
		BillingProvisionResultBean objBillingProvisionResultBean = new BillingProvisionResultBean();
		try {
			String fileName = billingProvisionService.exportBillingProvisionExcel(tillDate, companyCode, ConfigurationProps.exportFilesPath);
			objBillingProvisionResultBean.setFileName(fileName);
			objBillingProvisionResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3796","","Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objBillingProvisionResultBean;
	}
	
	@RequestMapping("/approveProvision")
	public @ResponseBody BillingProvisionResultBean approveProvision(@RequestBody BillingProvisionBean objBillingProvisionBean) throws CustomException {
		BillingProvisionResultBean resultBean = new BillingProvisionResultBean();
		try {
			resultBean = billingProvisionService.approveProvision(objBillingProvisionBean);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3796","","Approve");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/viewReportApprove", method = RequestMethod.POST)
	public @ResponseBody BillingProvisionResultBean viewReportApprove(@RequestBody BillingProvisionBean bean) throws CustomException {
		BillingProvisionResultBean objBillingProvisionResultBean = new BillingProvisionResultBean();
		try {
			objBillingProvisionResultBean = billingProvisionService.viewReportApprove(bean);
		} catch (Exception e) {
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3796","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objBillingProvisionResultBean;
	}

}
