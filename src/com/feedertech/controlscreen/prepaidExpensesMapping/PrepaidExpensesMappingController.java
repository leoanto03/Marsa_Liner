package com.feedertech.controlscreen.prepaidExpensesMapping;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;


@RestController
@RequestMapping(value = "app/preExpMap")
public class PrepaidExpensesMappingController {
	@Autowired
	private PrepaidExpensesMappingService prepaidExpMappingService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value="/getDropValue")
	public PrepaidExpensesMappingResultBean getDropValue(){
		PrepaidExpensesMappingResultBean objPrepaidExpensesMapping = new PrepaidExpensesMappingResultBean();
		try{
			objPrepaidExpensesMapping=prepaidExpMappingService.getDropValue();
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0344","","View");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objPrepaidExpensesMapping;
		
	}
	@RequestMapping(value="/save")
	public PrepaidExpensesMappingResultBean savePreExp(@RequestBody PrepaidExpensesMappingBean objPreExpMappingBean){
		PrepaidExpensesMappingResultBean objPrepaidExpensesMapping = new PrepaidExpensesMappingResultBean();
		try{
			objPrepaidExpensesMapping=prepaidExpMappingService.savePreExp(objPreExpMappingBean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return objPrepaidExpensesMapping;
		
	}
	
	@RequestMapping(value="/list")
	public PrepaidExpensesMappingResultBean getList(){
		PrepaidExpensesMappingResultBean objPrepaidExpensesMapping = new PrepaidExpensesMappingResultBean();
		try{
			objPrepaidExpensesMapping=prepaidExpMappingService.getList();
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0344","","List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objPrepaidExpensesMapping;
		
	}
}
