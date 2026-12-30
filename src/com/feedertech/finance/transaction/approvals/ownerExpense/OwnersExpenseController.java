package com.feedertech.finance.transaction.approvals.ownerExpense;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value="app/ownerExpense")
public class OwnersExpenseController {

	@Autowired
	private OwnersExpenseService objOwnersExpenseService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value="/getDAlist")
	public @ ResponseBody OwnersExpenseResultBean getDAlist(){
		OwnersExpenseResultBean objOwnersExpenseResultBean =new OwnersExpenseResultBean();
		List<OwnersExpenseBean> lDAAccountList = new ArrayList<OwnersExpenseBean>();
				
		try{
			lDAAccountList= objOwnersExpenseService.getDAlist();
			objOwnersExpenseResultBean.setlDAAccountList(lDAAccountList);
		}catch(Exception e){
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0400", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objOwnersExpenseResultBean;
		
	}
	
	@RequestMapping(value="/list")
	public @ ResponseBody OwnersExpenseResultBean getOwnersExpenseList(){
		OwnersExpenseResultBean objOwnersExpenseResultBean =new OwnersExpenseResultBean();
		try{
			objOwnersExpenseResultBean= objOwnersExpenseService.getOwnersExpenseList();
		}catch(Exception e){
			e.printStackTrace();
		}
		return objOwnersExpenseResultBean;
		
	}
	
	@RequestMapping(value="/saveOwnersExpenselist")
	public @ ResponseBody OwnersExpenseResultBean saveOwnersExpenselist(@RequestBody OwnersExpenseResultBean objOwnersExpenseResultBean){
		OwnersExpenseResultBean objOwnersExpenseResultretBean =new OwnersExpenseResultBean();
		try{
			objOwnersExpenseResultretBean= objOwnersExpenseService.saveOwnersExpenselist(objOwnersExpenseResultBean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return objOwnersExpenseResultretBean;
		
	}
	
	
	@RequestMapping(value="/getFilterList")
	public @ ResponseBody OwnersExpenseResultBean getFilterList(@RequestBody String SType){
		OwnersExpenseResultBean objOwnersExpenseResultBean =new OwnersExpenseResultBean();
		try{
			objOwnersExpenseResultBean= objOwnersExpenseService.getFilterList(SType);
		}catch(Exception e){
			e.printStackTrace();
		}
		return objOwnersExpenseResultBean;
		
	}
	
	
	@RequestMapping(value="/getUnAllocatedList")
	public @ ResponseBody OwnersExpenseResultBean getUnAllocatedList( @RequestBody OwnersExpenseBean objOwnersExpenseBean){
		OwnersExpenseResultBean objOwnersExpenseResultBean =new OwnersExpenseResultBean();
		try{
			objOwnersExpenseResultBean= objOwnersExpenseService.getUnAllocatedList(objOwnersExpenseBean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return objOwnersExpenseResultBean;
		
	}
	
	//excel
	
	
	@RequestMapping(value = "/generateExcel")
	public @ResponseBody OwnersExpenseResultBean exportExcel(@RequestBody OwnersExpenseResultBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		OwnersExpenseResultBean objOwnersExpenseResultBean = new OwnersExpenseResultBean();
		try {
			objOwnersExpenseService.excellexport(bean.getlOwnerExpenseList(),ConfigurationProps.exportFilesPath, bean.getFilename());
			objOwnersExpenseResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objOwnersExpenseResultBean;
	}
	
}
