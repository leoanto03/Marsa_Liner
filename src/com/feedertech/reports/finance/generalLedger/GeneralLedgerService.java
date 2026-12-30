package com.feedertech.reports.finance.generalLedger;

import java.io.IOException;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserMasterBean;

import jxl.write.WriteException;

public interface GeneralLedgerService {
	

	List<GeneralLedgerBean> getGeneralLedgerReport(GeneralLedgerBean objGeneralLedgerBean);

	List<GeneralLedgerBean> getGeneralLedgerAHLevel(GeneralLedgerBean objGeneralLedgerBean);

	List<GeneralLedgerBean> getGLTransactionLevel(GeneralLedgerBean objGeneralLedgerBean);

	boolean exportGeneralLedgerExcelSecondary(String sFilePath, GeneralLedgerBean objGeneralLedgerBean);

	String exportGeneralLedgerExcel(String sFilePath, GeneralLedgerBean objGeneralLedgerBean);

	List<GeneralLedgerBean> getSubLedgerReport(GeneralLedgerBean objGeneralLedgerBean);

	GeneralLedgerResultBean exportSubLedgerExcel(String exportFilesPath, GeneralLedgerBean objGeneralLedgerBean) throws IOException, WriteException;

	List<SelectivityBean> getGroupHeadList();

	GeneralLedgerResultBean exportGeneralLedgerExcelOP(String exportFilesPath, GeneralLedgerBean objGeneralLedgerBean);
	
	boolean exportGeneralLedgerExcelRP(String exportFilesPath, GeneralLedgerBean objGeneralLedgerBean);

	
	boolean exportGeneralLedgerExcelOPSubLedger(String exportFilesPath, GeneralLedgerBean objGeneralLedgerBean);


	String exportTransactionLevelExcel(String exportFilesPath, GeneralLedgerBean objGeneralLedgerBean);

	GeneralLedgerBean getOpeningBalanceValue(GeneralLedgerBean objGeneralLedgerBean);
	
	GeneralLedgerBean getOpeningBalance(GeneralLedgerBean objGeneralLedgerBean);


	List<GeneralLedgerBean> getSubLedgerReport_only(GeneralLedgerBean objGeneralLedgerBean);
	
	GeneralLedgerResultBean getLedgerReportPrint(GeneralLedgerBean objStaffLedgerBean);
	
	boolean auditReportExcel(String sFilePath, GeneralLedgerBean objGeneralLedgerBean);
	
	public List<UserMasterBean> getCompanyList();
	
	// GL ledger seq based excel //
	String ledgerSeqExcel(String exportFilesPath, GeneralLedgerBean objGeneralLedgerBean);
	
	List<SelectivityBean> getActivitytype();

	public List<SelectivityBean> getVoyageList(String activityCode);
	
	public List<SelectivityBean> getVesselList(String activityCode);

	
	public List<SelectivityBean> getSectorList(String activityCode);

	List<GeneralLedgerBean> getGeneralLedgerReportCurrBased(GeneralLedgerBean objGeneralLedgerBean);

	List<GeneralLedgerBean> getGeneralLedgerAHLevelCurrBased(GeneralLedgerBean objGeneralLedgerBean);

	List<GeneralLedgerBean> getGLTransactionLevelCurrBased(GeneralLedgerBean objGeneralLedgerBean);

	String exportGeneralLedgerExcelCurrBased(String exportFilesPath, GeneralLedgerBean objGeneralLedgerBean);

	GeneralLedgerResultBean exportGeneralLedgerExcelOPCurrBased(String exportFilesPath,GeneralLedgerBean objGeneralLedgerBean);


}
