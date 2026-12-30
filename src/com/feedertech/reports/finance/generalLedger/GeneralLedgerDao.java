package com.feedertech.reports.finance.generalLedger;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserMasterBean;

public interface GeneralLedgerDao {
	

	List<GeneralLedgerBean> getGeneralLedgerReport(GeneralLedgerBean objGeneralLedgerBean);

	List<GeneralLedgerBean> getGeneralLedgerAHLevel(GeneralLedgerBean objGeneralLedgerBean);

	List<GeneralLedgerBean> getGLTransactionLevel(GeneralLedgerBean objGeneralLedgerBean);

	List<GeneralLedgerBean> getGeneralLedgerList(GeneralLedgerBean objGeneralLedgerBean);

	List<GeneralLedgerBean> getSubLedgerReport(GeneralLedgerBean objGeneralLedgerBean);
	
	List<GeneralLedgerBean> getSubLedgerReportRP(GeneralLedgerBean objGeneralLedgerBean);

	
	List<GeneralLedgerBean> getSubLedgerReport1(GeneralLedgerBean objGeneralLedgerBean);

	List<GeneralLedgerBean> getConsolidatedGeneralLedgerList(GeneralLedgerBean objGeneralLedgerBean);

	List<SelectivityBean> getGroupHeadList();

	List<GeneralLedgerBean> getGeneralLedgerListOP(GeneralLedgerBean objGeneralLedgerBean);
	
	List<GeneralLedgerBean> getGeneralLedgerListOPRP(GeneralLedgerBean objGeneralLedgerBean);


	GeneralLedgerBean getOpeningBalance(GeneralLedgerBean objGeneralLedgerBean);
	
	GeneralLedgerBean getOpeningBalanceRP(GeneralLedgerBean objGeneralLedgerBean);

	
	List<GeneralLedgerBean> getOpeningBalanceSub(GeneralLedgerBean objGeneralLedgerBean);

	GeneralLedgerBean getOpeningBalanceValue(GeneralLedgerBean objGeneralLedgerBean);

	List<GeneralLedgerBean> getSubLedgerReport_only(GeneralLedgerBean objGeneralLedgerBean);
	
	GeneralLedgerResultBean getLedgerReportPrint(GeneralLedgerBean objStaffLedgerBean);
	
	List<GeneralLedgerBean> auditReportList(GeneralLedgerBean objGeneralLedgerBean);
	
	List<UserMasterBean> getCompanyList();
	
	// GL ledger seq based excel //
	List<GeneralLedgerBean> getGLSequenceList(GeneralLedgerBean objGeneralLedgerBean);
	
	List<SelectivityBean> getActivitytype();

	public List<SelectivityBean> getVoyageList(String activityCode);
	
	public List<SelectivityBean> getVesselList(String activityCode);

	
	public List<SelectivityBean> getSectorList(String activityCode);

	String getactivityname(String activitycode);

	List<GeneralLedgerBean> getGeneralLedgerReportCurrBased(GeneralLedgerBean objGeneralLedgerBean);

	List<GeneralLedgerBean> getGeneralLedgerAHLevelCurrBased(GeneralLedgerBean objGeneralLedgerBean);

	List<GeneralLedgerBean> getGLTransactionLevelCurrBased(GeneralLedgerBean objGeneralLedgerBean);

	List<GeneralLedgerBean> getGeneralLedgerListOPCurrBased(GeneralLedgerBean objGeneralLedgerBean);

}
