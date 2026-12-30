package com.feedertech.finance.reports.bankreconciliation;

import java.text.ParseException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.cashandbank.CashandBankBean;

public interface BankReconciliationDao {

	public List<CashandBankBean> getBankList();

	public String uploadFile(MultipartFile file, String sBankCode, String sFromDate, String sToDate);

	public List<BankReconciliationBean> getDifferenceList(int limit, int offset, String sFromDate, String sToDate, String sBankCode)
			throws CustomException;

	public void reconcileRecords(List<BankReconciliationBean> alReconciledRecords) throws ParseException;
	public String reconcileRecordsDraft(List<BankReconciliationBean> alReconciledRecords);

	public List<BankReconciliationBean> getReconcileList(int limit, int offset, String sFromDate, String sToDate, String sBankCode)
			throws CustomException;

	public boolean getStatementAvaiablity(String sFromDate, String sToDate, String sBankCode);

	public BankReconciliationResultBean getunReconcileBookAndBankStatement(String sFromDate, String sToDate, String sBankCode);

	public BankReconciliationBean getBankDetails(String sBankCode);

	List<BankReconciliationBean> getReconcileListsDraft(int limit, int offset, String sFromDate, String sToDate, String sBankCode) throws CustomException;

	public List<BankReconciliationBean> getUploadedStatements(int limit, int offset, String sFromDate, String sToDate, String sBankCode) throws CustomException;

}
