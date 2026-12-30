package com.feedertech.salesmktg.dfrobquote;

/*public class DFRobQuoteController {

}*/
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.service.CommonUtilityService;

@RestController
@RequestMapping(value="app/dfrobquote")
public class DFRobQuoteController {
	
	@Autowired
	DFRobQuoteService loanMasterService; 
	
	@Autowired
	CommonUtilityService commonUtilityService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value="/getdfrobList")
	public DFRobQuoteResultBean getLoanMasterList(){
		DFRobQuoteResultBean  resultBean =new DFRobQuoteResultBean();
		try {
			resultBean.setLoanMasterList(loanMasterService.getLoanMasterList());
		}catch(Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3733", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return resultBean;
	}
	
	@RequestMapping(value="/getService")
	public DFRobQuoteResultBean getService(){
		DFRobQuoteResultBean loanMasterResultBean =new DFRobQuoteResultBean();
		loanMasterResultBean.setServiceList(loanMasterService.getServicelist());
		return loanMasterResultBean;
	}
	
	@RequestMapping(value="/getCustomer")
	public DFRobQuoteResultBean getCustomer(){
		DFRobQuoteResultBean loanMasterResultBean =new DFRobQuoteResultBean();
		loanMasterResultBean.setCustomerList(loanMasterService.getCustomerList());
		return loanMasterResultBean;
	}
	
	@RequestMapping(value="/savedfrobquote")
	public DFRobQuoteResultBean saveLoanMaster(@RequestBody DFRobQuoteResultBean loanMasterResultBean){
		DFRobQuoteResultBean resultBean =new DFRobQuoteResultBean();
		resultBean=loanMasterService.saveLoanMaster(loanMasterResultBean);
		return resultBean;
	}
	
	

}
