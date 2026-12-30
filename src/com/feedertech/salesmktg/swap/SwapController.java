package com.feedertech.salesmktg.swap;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.service.CommonUtilityService;

@RestController
@RequestMapping(value="app/swaprobquote")
public class SwapController {
	
	@Autowired
	SwapService loanMasterService; 
	
	@Autowired
	CommonUtilityService commonUtilityService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value="/getswaprobList")
	public SwapResultBean getLoanMasterList(){
		SwapResultBean  resultBean =new SwapResultBean();
		try {
			resultBean.setLoanMasterList(loanMasterService.getLoanMasterList());
		}catch(Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3734", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return resultBean;
	}
	
	/*@RequestMapping(value="/getService")
	public SwapResultBean getService(){
		SwapResultBean loanMasterResultBean =new SwapResultBean();
	//	loanMasterResultBean.setServiceList(loanMasterService.getServicelist());
		return loanMasterResultBean;
	}
	
	@RequestMapping(value="/getCustomer")
	public SwapResultBean getCustomer(){
		SwapResultBean loanMasterResultBean =new SwapResultBean();
	//	loanMasterResultBean.setCustomerList(loanMasterService.getCustomerList());
		return loanMasterResultBean;
	}*/
	
	@RequestMapping(value="/saveswaprobquote")
	public SwapResultBean saveLoanMaster(@RequestBody SwapResultBean loanMasterResultBean){
		SwapResultBean resultBean =new SwapResultBean();
		resultBean=loanMasterService.saveLoanMaster(loanMasterResultBean);
		return resultBean;
	}
	
	

}
