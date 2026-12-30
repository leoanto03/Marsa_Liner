package com.feedertech.finance.reports.bankreconciliation;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.cashandbank.CashandBankBean;

@Controller
@RequestMapping(value = "app/bankReconcillation")
public class BankReconciliationController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BankReconciliationController.class);

	@Autowired
	BankReconciliationService objBankReconciliationService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/getBankList")
	public @ResponseBody List<CashandBankBean> getBankList() throws CustomException {
		List<CashandBankBean> lBankList = new ArrayList<CashandBankBean>();

		try {
			lBankList = objBankReconciliationService.getBankList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lBankList;
	}

	@RequestMapping("/uploadfile")
	public @ResponseBody BasicResultBean uploadFile(MultipartFile file,
			@RequestParam("bankCode") String sBankCode,
			@RequestParam("fromDate") String sFromDate,
			@RequestParam("toDate") String sToDate) throws CustomException {
		BasicResultBean objBasicResultBean = new BasicResultBean();
		String fileName = (file != null) ? file.getOriginalFilename() : "null";
		System.out.println("[BankRecon] uploadfile START -> file=" + fileName
				+ ", bankCode=" + sBankCode + ", fromDate=" + sFromDate + ", toDate=" + sToDate
				+ ", size=" + ((file != null) ? file.getSize() : -1));
		try {
			if (file != null && !file.isEmpty()) {
				if (fileName != null && (fileName.endsWith("xls") || fileName.endsWith("xlsx"))) {
					String sMessage = objBankReconciliationService.uploadFile(file, sBankCode, sFromDate, sToDate);
					System.out.println("[BankRecon] service returned message=[" + sMessage + "]");
					if(sMessage=="" || sMessage.isEmpty()){
						objBasicResultBean.setSuccess(true);
						objBasicResultBean.setMessage("Uploaded Sucessfully");
					}else{
						objBasicResultBean.setSuccess(false);
						objBasicResultBean.setMessage(sMessage);
					}
				} else {
					objBasicResultBean.setSuccess(false);
					objBasicResultBean.setMessage("Not a valid file format (only .xls / .xlsx allowed): " + fileName);
					System.out.println("[BankRecon] rejected - not a valid file format: " + fileName);
				}

			} else {
				objBasicResultBean.setSuccess(false);
				objBasicResultBean.setMessage("The uploaded file is empty. Please choose a valid statement file.");
				System.out.println("[BankRecon] rejected - empty file: " + fileName);
			}
		} catch (Exception e) {
			objBasicResultBean.setSuccess(false);
			objBasicResultBean.setMessage("Upload failed — " + e.getClass().getSimpleName()
					+ ": " + e.getMessage());
			System.out.println("[BankRecon] EXCEPTION during upload of " + fileName + ": " + e);
			e.printStackTrace();
		}
		System.out.println("[BankRecon] uploadfile END -> success=" + objBasicResultBean.isSuccess()
				+ ", message=[" + objBasicResultBean.getMessage() + "]");
		return objBasicResultBean;
	}

	@RequestMapping("/checkStatementAvailablity")
	public @ResponseBody BasicResultBean checkStatementAvailablity(@RequestParam("fromDate") String sFromDate, @RequestParam("toDate") String sToDate,
			@RequestParam("bankCode") String sBankCode) throws CustomException {
		BasicResultBean objBasicResultBean = new BasicResultBean();
		try {
			boolean isAvailble = objBankReconciliationService.getStatementAvaiablity(sFromDate, sToDate, sBankCode);
			objBasicResultBean.setSuccess(isAvailble);

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0340", "", "Upload Statement");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return objBasicResultBean;
	}

	@RequestMapping("/getDifferenceList")
	public @ResponseBody BankReconciliationResultBean getDiffernceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("fromDate") String sFromDate, @RequestParam("toDate") String sToDate, @RequestParam("bankCode") String sBankCode)
					throws CustomException {
		BankReconciliationResultBean objBankReconciliationResultBean = new BankReconciliationResultBean();
		try {
			objBankReconciliationResultBean
					.setlDifferenceResultList(objBankReconciliationService.getDifferenecList(limit, offset, sFromDate, sToDate, sBankCode));
			objBankReconciliationResultBean.setSuccess(true);
		} catch (Exception e) {
			objBankReconciliationResultBean.setSuccess(false);
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0167", "", "Show Differences");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBankReconciliationResultBean;

	}

	@RequestMapping("/reconcileRecords")

	public @ResponseBody BasicResultBean reconcileRecords(@RequestBody List<BankReconciliationBean> reconcileRecords) throws CustomException, ParseException {
		BasicResultBean objBasicResultBean = new BasicResultBean();
		System.out.println("inside reconcile");
		objBankReconciliationService.reconcileRecords(reconcileRecords);
		objBasicResultBean.setSuccess(true);
		return objBasicResultBean;
	}
	
	@RequestMapping("/savereconcileRecordsDraft")
	public @ResponseBody BasicResultBean reconcileRecordsDraft(@RequestBody List<BankReconciliationBean> reconcileRecords) throws CustomException, ParseException {
		BasicResultBean objBasicResultBean = new BasicResultBean();
		String message = objBankReconciliationService.reconcileRecordsDraft(reconcileRecords);
		objBasicResultBean.setMessage(message);
		//objBasicResultBean.setSuccess(true);
		return objBasicResultBean;
	}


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

		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0167", "", "Show Reconciled Records");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return objBankReconciliationResultBean;

	}
	
	@RequestMapping("/getReconcileListDraft")
	public @ResponseBody BankReconciliationResultBean getReconcileListDraft(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("fromDate") String sFromDate, @RequestParam("toDate") String sToDate, @RequestParam("bankCode") String sBankCode)
					throws CustomException {
		BankReconciliationResultBean objBankReconciliationResultBean = new BankReconciliationResultBean();
		try {
			objBankReconciliationResultBean
					.setlDifferenceResultList(objBankReconciliationService.getReconcileListDraft(limit, offset, sFromDate, sToDate, sBankCode));
			objBankReconciliationResultBean.setSuccess(true);
		} catch (Exception e) {
			objBankReconciliationResultBean.setSuccess(false);
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0167", "", "Show Draft Records");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBankReconciliationResultBean;

	}

	@RequestMapping("/getUploadedStatements")
	public @ResponseBody BankReconciliationResultBean getUploadedStatements(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("fromDate") String sFromDate, @RequestParam("toDate") String sToDate, @RequestParam("bankCode") String sBankCode)
					throws CustomException {
		BankReconciliationResultBean objBankReconciliationResultBean = new BankReconciliationResultBean();
		try {
			objBankReconciliationResultBean
					.setlDifferenceResultList(objBankReconciliationService.getUploadedStatements(limit, offset, sFromDate, sToDate, sBankCode));
			objBankReconciliationResultBean.setSuccess(true);
		} catch (Exception e) {
			objBankReconciliationResultBean.setSuccess(false);
			e.printStackTrace();
		}
		finally {
			try {
				auditLogDao.auditLogForInsertList(new Object(), "F0167", "", "View Uploaded Statements");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return objBankReconciliationResultBean;
	}

	// code added for manual reconcilation
	@RequestMapping("/getDifferenceListForManual")
	public @ResponseBody BankReconciliationResultBean getunReconcileBookAndBankStatement(@RequestParam("fromDate") String sFromDate,
			@RequestParam("toDate") String sToDate, @RequestParam("bankCode") String sBankCode) throws CustomException {
		BankReconciliationResultBean objBankReconciliationResultBean = new BankReconciliationResultBean();
		try {
			objBankReconciliationResultBean = objBankReconciliationService.getunReconcileBookAndBankStatement(sFromDate, sToDate, sBankCode);
			objBankReconciliationResultBean.setSuccess(true);
		} catch (Exception e) {
			objBankReconciliationResultBean.setSuccess(false);
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0340", "", "Show Differences");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBankReconciliationResultBean;

	}

	@RequestMapping(value = "/exportunReconciledBankRecord", method = RequestMethod.POST)
	public @ResponseBody boolean exportunReconciledBankRecord(@RequestParam("fromDate") String sFromDate, @RequestParam("toDate") String sToDate,
			@RequestParam("bankCode") String sBankCode, HttpServletRequest request, HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objBankReconciliationService.exportunReconciledBankRecord(ConfigurationProps.exportFilesPath, sFromDate, sToDate, sBankCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0340", "", "Export Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return isSuccess;
	}
}
