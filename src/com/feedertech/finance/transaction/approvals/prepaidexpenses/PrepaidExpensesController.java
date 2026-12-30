package com.feedertech.finance.transaction.approvals.prepaidexpenses;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value="app/prepaidExpenses")

public class PrepaidExpensesController {
	@Autowired
	private PrepaidExpensesService prepaidExpensesService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value="/list")
	public @ResponseBody PrepaidExpensesResultBean getListValue(){
		PrepaidExpensesResultBean objPreExpResultBean =new PrepaidExpensesResultBean();
		try{
			objPreExpResultBean= prepaidExpensesService.getListValue();
		}catch(Exception e){
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0402", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objPreExpResultBean;
		
	}
	

	@RequestMapping(value="/createJvForPrepaidExpenses")
	public @ ResponseBody PrepaidExpensesResultBean createJvForPrepaidExpenses(@RequestBody PrepaidExpensesResultBean expensesResultBean){
		PrepaidExpensesResultBean objPrepaidExpensesResultBean =new PrepaidExpensesResultBean();
		try{
			objPrepaidExpensesResultBean= prepaidExpensesService.createJvForPrepaidExpenses(expensesResultBean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return objPrepaidExpensesResultBean;
	}
	@Scheduled(cron="${CORN_EXP_PREPAID_EXPENSES}")
	public void prepaidExpenseAutoJV() throws Exception {
		System.out.println("Prepaid Schedular Running...");
		 prepaidExpensesService.prepaidExpenseAutoJV();
	}
	
	@RequestMapping(value = "/generateExcel")
	public @ResponseBody PrepaidExpensesResultBean exportExcel(@RequestBody PrepaidExpensesResultBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		PrepaidExpensesResultBean objPrepaidExpensesResultBean =new PrepaidExpensesResultBean();
		try {
			prepaidExpensesService.excellexport(bean.getlPrepaidExpensesBean(),ConfigurationProps.exportFilesPath, bean.getFilename());
			objPrepaidExpensesResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPrepaidExpensesResultBean;
	}
	
	
	
}
