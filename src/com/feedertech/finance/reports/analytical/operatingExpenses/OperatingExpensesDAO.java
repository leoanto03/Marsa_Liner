package com.feedertech.finance.reports.analytical.operatingExpenses;

import java.util.HashMap;
import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerfomanceExcelBean;
import com.feedertech.operations.voyage.planVoyage.VoyageBean;

public interface OperatingExpensesDAO {

	public List<SelectivityBean> getVesselList(OperatingExpensesBean expensesBean);

	public List<SelectivityBean> getVoyageList(OperatingExpensesBean expensesBean);
	
	public List<SelectivityBean> getThirdVoyageList();

	public List<SelectivityBean> getServiceList(OperatingExpensesBean expensesBean);

	public List<SelectivityBean> getAccoundHeadList(OperatingExpensesBean expensesBean);

	public List<OperatingExpensesBean> getMainReport(OperatingExpensesBean expensesBean);
	
	public List<OperatingExpensesBean> getMainReportPendingWpr(OperatingExpensesBean expensesBean);

	public List<OperatingExpensesBean> getSubReport(OperatingExpensesBean expensesBean);

	public List<SelectivityBean> getCompanyList(OperatingExpensesBean expensesBean);
	
	public List<SelectivityBean> getGroupHeadList();
	public HashMap getMonthlyPerFormance(OperatingExpensesBean expensesBean);
	public   HashMap getNonVesselMonthlyPerFormance(OperatingExpensesBean expensesBean);

	public List<VoyageBean> getVoyageList(String voyage);

	public String getRVDays(String voyage);

	public List<WeeklyPerfomanceExcelBean> getCustomerAndTesus(String allVoyageId);

	public List<WeeklyPerfomanceExcelBean> getTotalNoOfTesus(String allVoyageId);

	public List<WeeklyPerfomanceExcelBean> getCustomer(String allVoyageId,String voyageId);

	public List<OperatingExpensesBean> getMainReportNew(OperatingExpensesBean expensesBean,String allVoyageId);
}
