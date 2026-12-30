package com.feedertech.dashboardscreen;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

import com.feedertech.commercial.bunkerReport.BunkerReportBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.mis.salesreport.SalesReportBean;
import com.feedertech.operations.loading.transModify.TransModifyBean;
import com.feedertech.reports.finance.payableAgewise.PayableAgewiseBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequest;

public interface DashboardDao {

	public List<CsrDepartmentBean> getNewVoyageWithoutBookings(String userId);

	public ChartBean getVesselAllocationList(String vesselId, String year);

	public List<CsrDepartmentBean> getVesselNameForAllocation(String year);

	public List<CsrDepartmentBean> getNewSchedulesCreated();

	public ChartBean getBookingBasedLoading(String userId, String year) throws ParseException;

	public List<ScheduleMailLog> getScheduleMailLog(String userEmailId);

	public boolean saveUserToDo(List<UserToDo> userToDo, String userId);

	public boolean updateUserToDo(UserToDo userToDo);

	public boolean deleteUserToDo(int toDoId);

	public UserToDo editUserToDo(int toDoId);

	public List<UserToDo> getUserToDo();

	public List<CsrDepartmentBean> getVesselListByYear(String yearVal);

	public List<OperationDepartmentBean> getFlsPendingList(boolean isAgent, String portList);

	public List<OperationDepartmentBean> getFlsUnlockedList(boolean isAgent, String portList);
	
	public List<PurchaseInvoiceListBean> DashBoardListCh();

	public List<PurchaseInvoiceListBean> DashBoardListsurveyorPOList();

	public List<FinanceDepartmentBean> getPendingBlList(String userId);

	public List<FinanceDepartmentBean> getPendingInvoiceList(String userId);
	
	public List<CsrDepartmentBean> getPendingCyfoPorts(CsrDepartmentBean bean);
	
	public List<CsrDepartmentBean> getPendingCytkPorts(CsrDepartmentBean bean);
	
	public List<CsrDepartmentBean> getPendingCycyPorts(CsrDepartmentBean bean);

	public FinanceDepartmentBean getCreditDebitNoteCount();

	public ChartBean getNoOfReversals(String userId);

	public boolean updateTodoStatus(List<ScheduleMailLog> mailLog);

	public int getTodoCount(String userEmailId);

	public int getbunkerPOpendingAppCount(String userId);

	public List<FinanceDepartmentBean> getBankBalance();

	public List<FinanceDepartmentBean> getCashBalance();

	public List<FinanceDepartmentBean> getAccountPayables(String comapnyCode);

	public List<FinanceDepartmentBean> getAccountRecievables();

	public FinanceDepartmentBean getPendingCount(String userId);

	public List<AccountsAgeWiseBean> getAccountPayableAgeWise(PayableAgewiseBean payableAgewiseBean);

	public List<AccountsAgeWiseBean> getAccountRecievableAgeWise(PayableAgewiseBean agewiseBean);

	public VesselUtilizationReport getvesselUtilizedReport(String voyageId);

	public int getVesselCapacity(String voyageId);

	/** Deadweight in tonnes for the voyage's vessel, or null when it is not recorded usably. */
	public Double getVesselDwt(String voyageId);

	public List<SelectivityBean> getVoyageList(String vesselCode);

	public List<BunkerReportBean> getBunkerQuatitySum();

	public List<BunkerReportBean> getBunkerAmountSum();

	public List<SelectivityBean> getVesselList();

	public List<CsrDepartmentBean> getPendingPorts(CsrDepartmentBean bean);
	
	public List<BunkerReportBean> getPendingBunkerRequest();
	
	public List<FinanceDepartmentBean> getInvoicePendingList();
	
	public List<SalesReportBean> getCapacityAvail(SalesReportBean ibean);
	
	public List<BunkerReportBean> getArrivalDelay();
	
	public ChartBean getUnlockedCount();
	
	public ChartBean getCorrectionAdviseCount();
	
	public ChartBean getFlsApprovalDelays();
	
	public ChartBean getVesselDelay(String vesselId,String year);
	
	public ChartBean getTeusOfTS(String year,String pol);
	
	public AdministratorBean getSummaryData();
	
	public List<AdministratorBean> getWrpList();
	
	public List<AdministratorBean> getCustomerDtl();
	
	public List<AdministratorBean> getVoyageCostingList();

	public ChartBean getSectorPerformance();
	
	public List<SelectivityBean> getCompanyList();
	
	public ChartBean getVoyagePerformance(String serviceId);
	
	public List<SelectivityBean> getServiceList();

	public ChartBean getVoyageCostingChart();

	public List<SelectivityBean> getLoadingVesselList();

	public ChartBean getVesselPerformance(String vesselId) ;

	public ChartBean getVoyagePerformanceList(String vesselId) ;

	public List<SelectivityBean> getCapacityVesselList();

	
	public void sectorPerformanceScheduler() ;
	
	public List<SelectivityBean> getApprovedVoyageList(String userId);

	public List<CsrDepartmentBean> getDescriptionCount(String query);
	
	public List<FinanceDepartmentBean> getQuotationDelay();
	
	public DashBoardResultBean updateTransPendin(CsrDepartmentBean bean);
	
	public Integer getLoginCount(String user);

	public Integer getLoginDateDiff(String user);

	public List<TransModifyBean> getTBLPendingTDR();
	
	public ChartBean getcountforpieDate(String date);
	
	public ChartBean getcountforpieYearweek(String year,String week);
	
	public ChartBean getcountforpieYearmonth(String year,String month);
	
	public ChartBean getcountforpieYear(String year);
	
	public ChartBean getcountforpieDateam(String date);
	
	public ChartBean getcountforpieYearweekam(String year,String week);
	
	public ChartBean getcountforpieYearmontham(String year,String month);
	
	public ChartBean getcountforpieYearam(String year);

	public ChartBean getWeeklyBillingData(String yearId, String fromweek, String toweek);

	DashBoardResultBean getBookingCreatedTdrNotAppr();

	DashBoardResultBean saveBkingCreatedtdr(BookingRequest objj);

	public DashBoardResultBean getScheduleversion();

	DashBoardResultBean dashBoardCustomerList(Set<String> visibleWidgets);

	DashBoardResultBean allList(String date, String toDate, String id, String value, int topLimit, Set<String> visibleWidgets);
	
	double getbankBalance(String acctHead, String asOn);
  
	public DashBoardResultBean getSpeedoData(String option, String port, String sector, String fromDate, String toDate, String vesselType);
	
	public List getSectorPort(String service); 
 
	public List<DashBoardResultBean> getExceldetail(String option, String port, String sector, String fromDate, String toDate, String vesselType);

	public DashBoardResultBean getRVCSpeedoData(String range, String sector, String fromDate, String toDate,String vslType);

	public List<DashBoardResultBean> generateRVCSpeedoExcel(String sector, String fromDate, String toDate, String range, String vslType);

	public List<DashBoardResultBean> getRVCWorstPerformers(String sector, String fromDate, String toDate, String range,String vslType);

	public List<DashBoardResultBean> getTdrWorstPerData(String option, String port, String sector, String fromDate, String toDate, String vslType);

	public List<DashBoardResultBean> getTdrWorstChartPortwise(String option, String port, String sector, String fromDate, String toDate, String vslType);

	public DashBoardResultBean getDgPieForTdrCompletion(String fromDate, String toDate, String sector, String port, String option, String vslType);

	public List<DashBoardResultBean> getTdrWorstChartUserwise(String option, String port, String sector, String fromDate, String toDate, String vslType);

	public List<DashBoardResultBean> getRVCWorstPerformersUserWise(String sector, String fromDate, String toDate, String range, String vslType);

	public List<DashBoardResultBean> getTdrMonthlyWise(String option, String port, String sector, String fromDate, String toDate, String vslType);

	public List<DashBoardResultBean> getRVCMonthWiseStat(String sector, String fromDate, String toDate, String range, String vslType);
	

	/** Loadings that sailed in the last few days, with how many still have no TDR. */
	List<TdrPendingSailingBean> getTdrPendingSailings(int days);

}
