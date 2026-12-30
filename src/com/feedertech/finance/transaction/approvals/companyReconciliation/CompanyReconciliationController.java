package com.feedertech.finance.transaction.approvals.companyReconciliation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.service.CommonUtilityService;

@RestController
@RequestMapping(value="app/companyReconciliation")
public class CompanyReconciliationController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CompanyReconciliationResultBean.class);
	
	@Autowired
	CompanyReconciliationService companyReconciliationService; 
	
	@Autowired
	CommonUtilityService commonUtilityService; 
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value="/getListOfGL")
	public CompanyReconciliationResultBean getListOfGL(@RequestParam(value="companyCode") String companyCode) {
		CompanyReconciliationResultBean resultBean =new CompanyReconciliationResultBean();
		try{
			resultBean=companyReconciliationService.getListOfGL(companyCode);
			resultBean.setCompanyList(commonUtilityService.getCompanyList());
		}catch(Exception e){
			//LOGGER.error("Error", e);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3500", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return resultBean;
		
	}
	
}
