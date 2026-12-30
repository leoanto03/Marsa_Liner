package com.feedertech.controlscreen.loanMaster;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.service.CommonUtilityService;

@RestController
@RequestMapping(value="app/loanMaster")
public class LoanMasterController {
	
	@Autowired
	LoanMasterService loanMasterService; 
	
	@Autowired
	CommonUtilityService commonUtilityService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value="/getLoanMasterList")
	public LoanMasterResultBean getLoanMasterList(){
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(beanLog,"F3503","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		LoanMasterResultBean  resultBean =new LoanMasterResultBean();
		resultBean.setLoanMasterList(loanMasterService.getLoanMasterList());
		return resultBean;
	}
	
	@RequestMapping(value="/getHeaderDtl")
	public LoanMasterResultBean getHeaderDtl(){
		LoanMasterResultBean loanMasterResultBean =new LoanMasterResultBean();
		loanMasterResultBean.setCompanyList(commonUtilityService.getCompanyList());
		return loanMasterResultBean;
	}
	
	@RequestMapping(value="/saveLoanMaster")
	public LoanMasterResultBean saveLoanMaster(@RequestBody LoanMasterResultBean loanMasterResultBean){
		LoanMasterResultBean resultBean =new LoanMasterResultBean();
		resultBean=loanMasterService.saveLoanMaster(loanMasterResultBean);
		return resultBean;
	}
	
	@RequestMapping(value="/getEditLoanDtl")
	public LoanMasterResultBean getEditLoanDtl(@RequestBody String loanCode){
		LoanMasterResultBean resultBean =new LoanMasterResultBean();
		resultBean=loanMasterService.getEditLoanDtl(loanCode);
		resultBean.setSuccess(true);
		return resultBean;
	}

}
