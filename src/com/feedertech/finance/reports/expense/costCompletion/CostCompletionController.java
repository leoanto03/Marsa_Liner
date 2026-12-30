package com.feedertech.finance.reports.expense.costCompletion;

import java.text.ParseException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/costCompletion")
public class CostCompletionController {
	
	@Autowired
	CostCompletionService ccService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getList")
	public @ResponseBody CostCompletionResultBean getList(@RequestBody CostCompletionBean objBean) throws CustomException {
		CostCompletionResultBean rBean = new CostCompletionResultBean();
		try {

			rBean.setListBean(ccService.getList(objBean));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3823", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return rBean;
	}
	
	@RequestMapping("/getBalanceList")
	public @ResponseBody CostCompletionResultBean getBalanceList(@RequestBody CostCompletionBean objBean) throws CustomException {
		CostCompletionResultBean rBean = new CostCompletionResultBean();
		try {

			rBean.setListBean(ccService.getBalanceList(objBean));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/getBrkList")
	public @ResponseBody CostCompletionResultBean getBrkList(@RequestBody CostCompletionBean objBean) throws CustomException {
		CostCompletionResultBean rBean = new CostCompletionResultBean();
		try {
			
			rBean = ccService.getBrkList(objBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/closeProvision")
	public @ResponseBody CostCompletionResultBean closeProvision(@RequestBody CostCompletionBean objBean) throws ParseException {
		CostCompletionResultBean rBean = new CostCompletionResultBean();
		try {

			rBean = ccService.closeProvision(objBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/saveRemarks")
	public @ResponseBody CostCompletionResultBean saveRemarks(@RequestBody CostCompletionBean objBean) throws ParseException {
		CostCompletionResultBean rBean = new CostCompletionResultBean();
		try {

			rBean = ccService.saveRemarks(objBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/getBreakUp")
	public @ResponseBody CostCompletionResultBean getBreakUp(@RequestBody CostCompletionBean objBean) throws CustomException {
		CostCompletionResultBean rBean = new CostCompletionResultBean();
		try {

			rBean.setBreakUpList(ccService.getBreakUp(objBean));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/voyageHide")
	public @ResponseBody CostCompletionResultBean voyageHide(@RequestBody CostCompletionBean objBean) throws CustomException {
		CostCompletionResultBean rBean = new CostCompletionResultBean();
		try {

			rBean = ccService.voyageHide(objBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

}
