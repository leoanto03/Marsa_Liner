package com.feedertech.finance.reports.bankreconciliation;

import java.text.ParseException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.master.cashandbank.CashandBankBean;

public interface BankReconciliationService {

	public List<CashandBankBean> getBankList();

	public String uploadFile(MultipartFile file, String sBankCode, String sFromDate, String sToDate);

	public List<BankReconciliationBean> getDifferenecList(int limit, int offset, String sFromDate, String sToDate, String sBankCode) throws Exception;

	public void reconcileRecords(List<BankReconciliationBean> alReconcileRecord) throws ParseException;

	public List<BankReconciliationBean> getReconcileList(int limit, int offset, String sFromDate, String sToDate, String sBankCode) throws Exception;

	public boolean getStatementAvaiablity(String sFromDate, String sToDate, String sBankCode);

	public BankReconciliationResultBean getunReconcileBookAndBankStatement(String sFromDate, String sToDate, String sBankCode);

	public boolean exportunReconciledBankRecord(String sFilePath, String sFromDate, String sToDate, String sBankCode);

	public String reconcileRecordsDraft(List<BankReconciliationBean> reconcileRecords) throws ParseException;

	public List<BankReconciliationBean> getReconcileListDraft(int limit, int offset, String sFromDate, String sToDate, String sBankCode) throws Exception;

	public List<BankReconciliationBean> getUploadedStatements(int limit, int offset, String sFromDate, String sToDate, String sBankCode) throws Exception;

}
