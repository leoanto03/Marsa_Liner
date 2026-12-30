package com.feedertech.reports.finance.trialbalance;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;

public interface TrialBalanceDAO {

	public List<SelectivityBean> getCompanyList();
	
	public List<SelectivityBean> getApplicationList();
	
	public List<SelectivityBean> getApplicationCompanyList(String application);

	public List<SelectivityBean> getApplicationCompanyListALL();

	public List<SelectivityBean> getAccountHeadList();

	public List<SelectivityBean> getSubGroupList();

	public List<TrialBalanceBean> getTrialBalanceSGList(TrialBalanceBean objTrialBalanceBean);

	public List<TrialBalanceBean> getTrialBalanceConciseList(TrialBalanceBean objTrialBalanceBean);

	public List<TrialBalanceBean> getTrialBalanceDetailedList(TrialBalanceBean objTrialBalanceBean);

	public List<TrialBalanceBean> getTrialBalanceSGListRPSplitup(TrialBalanceBean trialBalanceBean);

	public List<TrialBalanceBean> getTrialBalanceAHLevel(TrialBalanceBean trialBalanceBean);
	
	public List<TrialBalanceBean> getTrialBalanceAHLevelAccount(TrialBalanceBean trialBalanceBean);

	public List<TrialBalanceBean> getTrialBalanceReportPayerWise(TrialBalanceBean trialBalanceBean);
	
	public List<TrialBalanceBean> getTrialBalanceAHLevelView2(TrialBalanceBean trialBalanceBean);

	public List<TrialBalanceBean> getTrialBalanceSALevel(TrialBalanceBean trialBalanceBean);
	
	public List<TrialBalanceBean> getTrialBalanceSALevelView2(TrialBalanceBean trialBalanceBean);
	
	public List<TrialBalanceBean> getTrialBalanceSALevelRPonly(TrialBalanceBean trialBalanceBean);

	public List<TrialBalanceBean> getTrialBalanceSALevelExcludeRP(TrialBalanceBean trialBalanceBean);

	public List<TrialBalanceBean> getTrialBalanceAHLevelRPonly(TrialBalanceBean trialBalanceBean);

	public List<TrialBalanceBean> getTrialBalanceAHLevelExcludeRp(TrialBalanceBean trialBalanceBean);

	public List<TrialBalanceBean> getTrialBalanceListRPSplit(TrialBalanceBean trialBalanceBean);
	
	public List<TrialBalanceBean> getTrialBalanceList(TrialBalanceBean trialBalanceBean);
	
	public List<TrialBalanceBean> getTrialBalanceGLList(TrialBalanceBean objTrialBalanceBean);
	
	public List<TrialBalanceBean> getTrialBalanceListWithPlain(TrialBalanceBean trialBalanceBean);
	
	public List<TrialBalanceBean> getTrialBalanceListForAccount(TrialBalanceBean trialBalanceBean);
	
	public Map<String, List<TrialBalanceBean>> getDebtandCredtCodes(TrialBalanceBean trialBalanceBean);

	public List<TrialBalanceBean> getTrialBalanceSGListAed(TrialBalanceBean trialBalanceBean);

	public List<TrialBalanceBean> getTrialBalanceAHLevelAed(TrialBalanceBean trialBalanceBean);

	public List<TrialBalanceBean> getTrialBalanceSALevelAed(TrialBalanceBean trialBalanceBean);

}
