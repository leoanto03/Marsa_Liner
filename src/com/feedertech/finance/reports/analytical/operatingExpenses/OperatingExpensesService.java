package com.feedertech.finance.reports.analytical.operatingExpenses;

import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;

public interface OperatingExpensesService {

	public List<SelectivityBean> getVesselList(OperatingExpensesBean expensesBean);

	public List<SelectivityBean> getVoyageList(OperatingExpensesBean expensesBean);

	public List<SelectivityBean> getServiceList(OperatingExpensesBean expensesBean);

	public List<SelectivityBean> getAccoundHeadList(OperatingExpensesBean expensesBean);

	public List<OperatingExpensesBean> getMainReport(OperatingExpensesBean expensesBean);

	public List<OperatingExpensesBean> getSubReport(OperatingExpensesBean expensesBean);

	public List<SelectivityBean> getCompanyList(OperatingExpensesBean expensesBean);

	public boolean exportExcel(String sFilePath, OperatingExpensesBean expensesBean);

	public List<SelectivityBean> getGroupHeadList();
	
	public boolean monthlyPerformanceExcel(String sFilePath, OperatingExpensesBean expensesBean);
	
	public List<SelectivityBean> getThirdVoyageList() ;

}
