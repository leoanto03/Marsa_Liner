package com.feedertech.finance.transaction.approvals.interestCalculation;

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
@RequestMapping(value="app/interestCalculation")
public class interestCalculationController {

	@Autowired
	private InterestCalculationService objInterestCalculationService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	//@Scheduled(cron="${CORN_EXP_INTEREST_CALCULATION}")
	public void interestCalculation() throws Exception {
		System.out.println("Interest calculation Running...");
		objInterestCalculationService.interestCalculation();
	}
	
	@RequestMapping(value="/list")
	public @ResponseBody InterestCalculationResultBean getListValue(){
		InterestCalculationResultBean objInterestCalculationResultBean =new InterestCalculationResultBean();
		try{
			objInterestCalculationResultBean= objInterestCalculationService.getListValue();
		}catch(Exception e){
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0401", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objInterestCalculationResultBean;
		
	}
	
	
	@RequestMapping(value="/createJvForLoanInterest")
	public @ResponseBody InterestCalculationResultBean createJvForLoanInterest(@RequestBody InterestCalculationResultBean objInterestCalculationResultBean){
		InterestCalculationResultBean objInterestCalculationReturnBean =new InterestCalculationResultBean();
		try{
			objInterestCalculationReturnBean= objInterestCalculationService.createJvForLoanInterest(objInterestCalculationResultBean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return objInterestCalculationReturnBean;
		
	}
	
	
	@RequestMapping(value = "/generateExcel")
	public @ResponseBody InterestCalculationResultBean exportExcel(@RequestBody InterestCalculationResultBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		InterestCalculationResultBean objInterestCalculationReturnBean =new InterestCalculationResultBean();
		try {
			objInterestCalculationService.excellexport(bean.getlLoanList(),ConfigurationProps.exportFilesPath, bean.getFilename());
			objInterestCalculationReturnBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0401", "", "EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objInterestCalculationReturnBean;
	}
	
}
