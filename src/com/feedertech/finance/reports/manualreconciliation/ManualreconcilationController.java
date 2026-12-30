package com.feedertech.finance.reports.manualreconciliation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.reports.bankreconciliation.BankReconciliationResultBean;
import com.feedertech.finance.reports.bankreconciliation.BankReconciliationService;

@Controller
@RequestMapping(value = "app/manualreconciliation")
public class ManualreconcilationController {
	
	
	@Autowired
	BankReconciliationService objBankReconciliationService;
	
	
	@RequestMapping("/getReconcileList")
	public @ResponseBody BankReconciliationResultBean getReconcileList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("fromDate") String sFromDate, @RequestParam("toDate") String sToDate, @RequestParam("bankCode") String sBankCode)
					throws CustomException {
		BankReconciliationResultBean objBankReconciliationResultBean = new BankReconciliationResultBean();
		try {
			objBankReconciliationResultBean
					.setlDifferenceResultList(objBankReconciliationService.getReconcileList(limit, offset, sFromDate, sToDate, sBankCode));
			objBankReconciliationResultBean.setSuccess(true);
		} catch (Exception e) {
			objBankReconciliationResultBean.setSuccess(false);
			e.printStackTrace();
		}

		return objBankReconciliationResultBean;

	}
	
	
	@RequestMapping("/uploadfile")
	public @ResponseBody BasicResultBean uploadFile(MultipartFile file, @RequestParam("bankCode") String sBankCode, @RequestParam("fromDate") String sFromDate, @RequestParam("toDate") String sToDate) throws CustomException {
		BasicResultBean objBasicResultBean = new BasicResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					String sMessage = objBankReconciliationService.uploadFile(file, sBankCode, sFromDate, sToDate); 
					if(sMessage=="" || sMessage.isEmpty()){
						objBasicResultBean.setSuccess(true);
						objBasicResultBean.setMessage("Uploaded Sucessfully");
					}else{
						objBasicResultBean.setMessage(sMessage);
					}
				} else {
					objBasicResultBean.setSuccess(false);
					System.out.println("Not a valid file format");
				}
 
			} else {
				objBasicResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBasicResultBean;
	}

}
