package com.feedertech.dashboardscreen;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.commercial.bunkerReport.BunkerReportBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.utilizationReport.UtilizationReportBean;
import com.feedertech.master.utilizationReport.UtilizationReportDao;
import com.feedertech.mis.salesreport.SalesReportBean;
import com.feedertech.operations.loading.flsSlotVariance.FlsSlotVarianceDAO;
import com.feedertech.operations.loading.transModify.TransModifyBean;
import com.feedertech.reports.finance.payableAgewise.PayableAgewiseBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequest;

@Service
public class DashBoardServiceImpl implements DashBoardService {

	@Autowired
	DashboardDao dashboardDao;
	
	@Autowired
	UtilizationReportDao utilizationReportDao;
	
	@Autowired
	FlsSlotVarianceDAO flsSlotVarianceDAO;

	@Override
	public List<CsrDepartmentBean> getVoyageWithoutBooking(String userId) {
		return dashboardDao.getNewVoyageWithoutBookings(userId);
	}

	@Override
	public ChartBean getVesselAllocationLIst(String vesselId, String year) {
		return dashboardDao.getVesselAllocationList(vesselId, year);
	}

	@Override
	public List<CsrDepartmentBean> getVesselNameForAllocation(String year) {
		return dashboardDao.getVesselNameForAllocation(year);
	}

	@Override
	public List<CsrDepartmentBean> getNewSchedulesCreated() {
		return dashboardDao.getNewSchedulesCreated();
	}

	@Override
	public ChartBean getBookingBasedLoading(String userId, String year) {
		ChartBean chartBean = new ChartBean();
		try {
			chartBean = dashboardDao.getBookingBasedLoading(userId, year);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return chartBean;
	}

	@Override
	public List<OperationDepartmentBean> getFlsPendingList() {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		// TODO Auto-generated method stub
		return dashboardDao.getFlsPendingList(userDetails.isAgent(), userDetails.getUserPortStr());
	}

	@Override
	public List<OperationDepartmentBean> getFlsUnlockedList() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// TODO Auto-generated method stub
		return dashboardDao.getFlsUnlockedList(userDetails.isAgent(), userDetails.getUserPortStr());
	}
	
	
	@Override
	public List<PurchaseInvoiceListBean> DashBoardListCh() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// TODO Auto-generated method stub
		return dashboardDao.DashBoardListCh();
	}
	
	@Override
	public List<PurchaseInvoiceListBean> DashBoardListsurveyorPOList() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// TODO Auto-generated method stub
		return dashboardDao.DashBoardListsurveyorPOList();
	}

	@Override
	public List<FinanceDepartmentBean> getPendingBlList(String userId) {
		return dashboardDao.getPendingBlList(userId);
	}

	@Override
	public List<FinanceDepartmentBean> getPendingInvoiceList(String userId) {
		return dashboardDao.getPendingInvoiceList(userId);
	}

	@Override
	public FinanceDepartmentBean getCreditDebitNoteCount() {
		return dashboardDao.getCreditDebitNoteCount();
	}

	@Override
	public ChartBean getNoOfReversals(String userId) {
		return dashboardDao.getNoOfReversals(userId);
	}

	@Override
	public List<ScheduleMailLog> getScheduleMailLog(String userEmailId) {
		return dashboardDao.getScheduleMailLog(userEmailId);
	}

	@Override
	public boolean saveUserToDo(List<UserToDo> userToDo, String userId) {
		return dashboardDao.saveUserToDo(userToDo, userId);
	}

	@Override
	public boolean updateUserToDo(UserToDo userToDo) {
		return dashboardDao.updateUserToDo(userToDo);
	}

	@Override
	public boolean deleteUserToDo(int toDoId) {
		return dashboardDao.deleteUserToDo(toDoId);
	}

	@Override
	public UserToDo editUserToDo(int toDoId) {
		return dashboardDao.editUserToDo(toDoId);
	}

	@Override
	public List<UserToDo> getUserToDo() {
		return dashboardDao.getUserToDo();
	}

	@Override
	public List<CsrDepartmentBean> getVesselListByYear(String yearVal) {
		return dashboardDao.getVesselListByYear(yearVal);
	}

	@Override
	public boolean updateTodoStatus(List<ScheduleMailLog> mailLog) {
		return dashboardDao.updateTodoStatus(mailLog);
	}

	@Override
	public int getTodoCount(String userEmailId) {
		return dashboardDao.getTodoCount(userEmailId);
	}

	@Override
	public int getbunkerPOpendingAppCount(String userId) {
		return dashboardDao.getbunkerPOpendingAppCount(userId);
	}

	@Override
	public List<FinanceDepartmentBean> getBankBalance() {
		return dashboardDao.getBankBalance();
	}

	@Override
	public List<FinanceDepartmentBean> getCashBalance() {
		return dashboardDao.getCashBalance();
	}

	@Override
	public List<FinanceDepartmentBean> getAccountPayables(String comapnyCode) {
		return dashboardDao.getAccountPayables(comapnyCode);
	}

	@Override
	public List<FinanceDepartmentBean> getAccountRecievables() {
		return dashboardDao.getAccountRecievables();
	}

	@Override
	public FinanceDepartmentBean getPendingCount(String userId) {
		return dashboardDao.getPendingCount(userId);
	}

	@Override
	public List<AccountsAgeWiseBean> getAccountPayableAgeWise(PayableAgewiseBean payableAgewiseBean) {
		return dashboardDao.getAccountPayableAgeWise(payableAgewiseBean);
	}

	@Override
	public List<AccountsAgeWiseBean> getAccountRecievableAgeWise(PayableAgewiseBean agewiseBean) {
		return dashboardDao.getAccountRecievableAgeWise(agewiseBean);
	}

	@Override
	public DashBoardResultBean getVesselCapacityChart(String voyageId) {
		DashBoardResultBean boardResultBean = new DashBoardResultBean();
		VesselUtilizationReport vuUtilizedSum = dashboardDao.getvesselUtilizedReport(voyageId);
		DecimalFormat df = new DecimalFormat("#.##");
		int onBoardCapacity = 0;
		double onBoardWeight = 0;
		ChartBean chartBean = new ChartBean();
		int vesselCapacity = dashboardDao.getVesselCapacity(voyageId);
		Double vesselDwt = dashboardDao.getVesselDwt(voyageId);
		for (VesselUtilizedSum utilizationSum : vuUtilizedSum.getVesselUtilizedList()) {
			int currentCapacity = utilizationSum.getPolSum() + onBoardCapacity - utilizationSum.getPodSum();
			onBoardCapacity = currentCapacity;
			double currentWeight = utilizationSum.getPolWeight() + onBoardWeight - utilizationSum.getPodWeight();
			onBoardWeight = currentWeight;
			chartBean.addChartLabel(utilizationSum.getPort());
			// a vessel whose master record carries no capacity used to divide by zero here
			chartBean.addchartMesures(vesselCapacity > 0
					? new Double(df.format(((double) currentCapacity / vesselCapacity) * 100))
					: new Double(0));
			chartBean.addTonChartMeasure(vesselDwt != null && vesselDwt > 0
					? new Double(df.format((currentWeight / vesselDwt) * 100))
					: new Double(0));
		}
		boardResultBean.setUtilizationReport(vuUtilizedSum);
		boardResultBean.setChartBean(chartBean);
		return boardResultBean;
	}

	@Override
	public List<SelectivityBean> getVoyageList(String vesselCode) {
		return dashboardDao.getVoyageList(vesselCode);
	}

	@Override
	public List<BunkerReportBean> getBunkerQuatitySum() {
		return dashboardDao.getBunkerQuatitySum();
	}

	@Override
	public List<BunkerReportBean> getBunkerAmountSum() {
		return dashboardDao.getBunkerAmountSum();
	}

	@Override
	public List<SelectivityBean> getVesselList() {
		return dashboardDao.getVesselList();
	}

	@Override
	public List<CsrDepartmentBean> getPendingPorts(CsrDepartmentBean bean) {
		return dashboardDao.getPendingPorts(bean);
	}

	@Override
	public List<BunkerReportBean> getPendingBunkerRequest() {
		return dashboardDao.getPendingBunkerRequest();
	}

	@Override
	public List<FinanceDepartmentBean> getInvoicePendingList() {
		return dashboardDao.getInvoicePendingList();
	}

	@Override
	public List<SalesReportBean> getCapacityAvail(SalesReportBean ibean) {
		return dashboardDao.getCapacityAvail(ibean);
	}

	@Override
	public List<BunkerReportBean> getArrivalDelay() {
		return dashboardDao.getArrivalDelay();
	}

	@Override
	public ChartBean getUnlockedCount() {
		return dashboardDao.getUnlockedCount();
	}

	@Override
	public ChartBean getCorrectionAdviseCount() {
		return dashboardDao.getCorrectionAdviseCount();
	}

	@Override
	public ChartBean getFlsApprovalDelays() {
		return dashboardDao.getFlsApprovalDelays();
	}

	@Override
	public ChartBean getVesselDelay(String vesselId, String year) {
		return dashboardDao.getVesselDelay(vesselId, year);
	}

	@Override
	public List<CsrDepartmentBean> getPendingCyfoPorts(CsrDepartmentBean bean) {
		return dashboardDao.getPendingCyfoPorts(bean);
	}
	
	@Override
	public List<CsrDepartmentBean> getPendingCytkPorts(CsrDepartmentBean bean) {
		return dashboardDao.getPendingCytkPorts(bean);
	}
	
	@Override
	public List<CsrDepartmentBean> getPendingCycyPorts(CsrDepartmentBean bean) {
		return dashboardDao.getPendingCycyPorts(bean);
	}
	
	@Override
	public ChartBean getTeusOfTS(String year, String pol) {
		// TODO Auto-generated method stub
		return dashboardDao.getTeusOfTS(year, pol);
	}

	@Override
	public AdministratorBean getSummaryData() {
		// TODO Auto-generated method stub
		return dashboardDao.getSummaryData();
	}

	@Override
	public List<AdministratorBean> getWrpList() {
		// TODO Auto-generated method stub
		return dashboardDao.getWrpList();
	}

	@Override
	public List<AdministratorBean> getCustomerDtl() {
		// TODO Auto-generated method stub
		return dashboardDao.getCustomerDtl();
	}

	@Override
	public List<AdministratorBean> getVoyageCostingList() {
		// TODO Auto-generated method stub
		return dashboardDao.getVoyageCostingList();
	}

	@Override
	public ChartBean getSectorPerformance() {
		// TODO Auto-generated method stub
		return dashboardDao.getSectorPerformance();
	}

	@Override
	public List<SelectivityBean> getCompanyList() {
		// TODO Auto-generated method stub
		return dashboardDao.getCompanyList();
	}

	@Override
	public ChartBean getVoyagePerformance(String serviceId) {
		// TODO Auto-generated method stub
		return dashboardDao.getVoyagePerformance(serviceId);
	}

	@Override
	public List<SelectivityBean> getServiceList() {
		// TODO Auto-generated method stub
		return dashboardDao.getServiceList();
	}

	@Override
	public ChartBean getVoyageCostingChart() {
		// TODO Auto-generated method stub
		return dashboardDao.getVoyageCostingChart();
	}
	
	@Override
	public List<SelectivityBean> getLoadingVesselList() {
		// TODO Auto-generated method stub
		return dashboardDao.getLoadingVesselList();
	}
	
	@Override
	public ChartBean getVesselPerformance(String vesselId) {
		return dashboardDao.getVesselPerformance(vesselId);
	}
	
	@Override
	public ChartBean getVoyagePerformanceList(String vesselId) {
		return dashboardDao.getVoyagePerformanceList(vesselId);
	}
	
	@Override
	public void sectorPerformanceScheduler() {
		dashboardDao.sectorPerformanceScheduler();
	}

	@Override
	public List<SelectivityBean> getCapacityVesselList() {
		// TODO Auto-generated method stub
		return dashboardDao.getCapacityVesselList();
	}

	@Override
	public List<SelectivityBean> getApprovedVoyageList(String userId) {
		// TODO Auto-generated method stub
		return dashboardDao.getApprovedVoyageList(userId);
	}

	@Override
	public List<OperationDepartmentBean> getApprovedLoadingWithVarianceList(String voyageId) {
		// TODO Auto-generated method stub
		 List<OperationDepartmentBean> approvedLoadingWithVarianceList=new ArrayList<>();
		List<String> approvedLoadingList=flsSlotVarianceDAO.getVarianceDetails(voyageId, "",1);
		for(String approvedObj: approvedLoadingList){
			if(approvedObj.indexOf("~") != -1){
				String[] approvedObjArray=approvedObj.split("~");
				OperationDepartmentBean departmentBean=new OperationDepartmentBean();
				departmentBean.setLoadingId(approvedObjArray[0]);
				departmentBean.setVoyageId(approvedObjArray[1]);
				departmentBean.setPol(approvedObjArray[2]);
				departmentBean.setPod(approvedObjArray[3]);
				departmentBean.setCustomerName(approvedObjArray[4]);
				approvedLoadingWithVarianceList.add(departmentBean);
			}
		}
		return approvedLoadingWithVarianceList;
	}

	@Override
	public List<CsrDepartmentBean> getDescriptionCount(String period) {
		String query = "";
		if(Integer.parseInt(period)==0){
			query = " where created_date::date>=now()::date-interval'0 day' group by description,orderby order by orderby ";
		}else if(Integer.parseInt(period)==7){
			query = " where created_date::date>=now()::date-interval'7 day' group by description,orderby order by orderby ";
		}else if(Integer.parseInt(period)==90){
			query = " where  created_date::date >= (now()-interval'3 month')::date group by description,orderby order by orderby ";
		}else if(Integer.parseInt(period)==180){
			query = " where  created_date::date >= (now()-interval'6 month')::date group by description,orderby  order by orderby";
		}else if(Integer.parseInt(period)==365){
			query = " where extract('year' from created_date)=extract('year' from now()) group by description,orderby order by orderby";
		}
		return dashboardDao.getDescriptionCount(query);
	}
	@Override
	public List<FinanceDepartmentBean> getQuotationDelay() {
		return dashboardDao.getQuotationDelay();
	}

	@Override
	public DashBoardResultBean updateTransPendin(CsrDepartmentBean bean) {
		return dashboardDao.updateTransPendin(bean);
	}
	
	@Override
	public Integer getLoginCount(String userId) {
		return dashboardDao.getLoginCount(userId);
	}
	@Override
	public Integer getLoginDateDiff(String userId) {
		return dashboardDao.getLoginDateDiff(userId);
	}
	
	@Override
	public List<TransModifyBean> getTBLPendingTDR() {
		return dashboardDao.getTBLPendingTDR();
	}

	@Override
	public ChartBean getcountforpieDate(String date) {
		
		return dashboardDao.getcountforpieDate(date);
	}

	@Override
	public ChartBean getcountforpieYearweek(String year, String week) {
		
		return dashboardDao.getcountforpieYearweek(year, week);
	}

	@Override
	public ChartBean getcountforpieYearmonth(String year, String month) {
		
		return dashboardDao.getcountforpieYearmonth(year, month);
	}

	@Override
	public ChartBean getcountforpieYear(String year) {
		
		return dashboardDao.getcountforpieYear(year);
	}

	@Override
	public ChartBean getcountforpieDateam(String date) {
		
		return dashboardDao.getcountforpieDateam(date);
	}

	@Override
	public ChartBean getcountforpieYearweekam(String year, String week) {
		
		return dashboardDao.getcountforpieYearweekam(year, week);
	}

	@Override
	public ChartBean getcountforpieYearmontham(String year, String month) {
		
		return dashboardDao.getcountforpieYearmontham(year, month);
	}

	@Override
	public ChartBean getcountforpieYearam(String year) {
		
		return dashboardDao.getcountforpieYearam(year);
	}
	
	@Override
	public ChartBean getWeeklyBillingData(String yearId, String fromweek, String toweek) {
		return dashboardDao.getWeeklyBillingData(yearId,fromweek,toweek);
	}
	
	@Override
	public DashBoardResultBean getBookingCreatedTdrNotAppr(){
		return dashboardDao.getBookingCreatedTdrNotAppr();
	}

	@Override
	public DashBoardResultBean saveBkingCreatedtdr(BookingRequest objj){
		return dashboardDao.saveBkingCreatedtdr(objj);
	}

	@Override
	public DashBoardResultBean getScheduleversion() {
		return dashboardDao.getScheduleversion();
	}

	
	@Override
	public DashBoardResultBean dashBoardCustomerList(Set<String> visibleWidgets) {
		return dashboardDao.dashBoardCustomerList(visibleWidgets);
	}
	@Override
	public DashBoardResultBean allList(String date, String toDate, String id, String value, int topLimit, Set<String> visibleWidgets) {
		return dashboardDao.allList(date, toDate, id, value, topLimit, visibleWidgets);
	}
	@Override
	public double getbankBalance(String acctHead, String asOn) {
		return dashboardDao.getbankBalance(acctHead, asOn);
	}

	@Override
	public DashBoardResultBean getSpeedoData(String option, String port, String sector, String fromDate, String toDate, String vesselType) {
		// TODO Auto-generated method stub
		return  dashboardDao.getSpeedoData(option,port,sector,fromDate,toDate,vesselType);
	}
	
	@Override
	public List<SelectivityBean> getSectorPort(String service) {
		// TODO Auto-generated method stub
		return dashboardDao.getSectorPort(service);
	} 

	@Override
	public List<DashBoardResultBean> getExceldetail(String option, String port, String sector, String fromDate, String toDate, String vesselType) {
		// TODO Auto-generated method stub
		return dashboardDao.getExceldetail(option,port,sector,fromDate,toDate, vesselType);
	}

	@Override
	public DashBoardResultBean getRVCSpeedoData(String range, String sector, String fromDate, String toDate,String vslType) {
		// TODO Auto-generated method stub
		return dashboardDao.getRVCSpeedoData(range,sector,fromDate,toDate,vslType);
	}

	@Override
	public List<DashBoardResultBean> generateRVCSpeedoExcel(String sector, String fromDate, String toDate, String range, String vslType) {
		// TODO Auto-generated method stub
		return dashboardDao.generateRVCSpeedoExcel(sector,fromDate,toDate,range,vslType);
	}

	@Override
	public List<DashBoardResultBean> getRVCWorstPerformers(String sector, String fromDate, String toDate, String range, String vslType) {
		// TODO Auto-generated method stub
		return dashboardDao.getRVCWorstPerformers(sector,fromDate,toDate,range,vslType);
	}

	@Override
	public List<UtilizationReportBean> generateSpeedExcel(String sector, String vessel, String voyage, String fromDate, String toDate, String portPair) {
		// TODO Auto-generated method stub
		return utilizationReportDao.generateSpeedExcel( sector,  vessel,  voyage,  fromDate,  toDate,  portPair);
	}

	@Override
	public List<DashBoardResultBean> getTdrWorstPerData(String option, String port, String sector, String fromDate, String toDate, String vslType) {
		// TODO Auto-generated method stub
		return dashboardDao.getTdrWorstPerData(option,port,sector,fromDate,toDate,vslType);
	}

	@Override
	public List<DashBoardResultBean> getTdrWorstChartPortwise(String option, String port, String sector, String fromDate, String toDate, String vslType) {
		// TODO Auto-generated method stub
		return dashboardDao.getTdrWorstChartPortwise(option,port,sector,fromDate,toDate,vslType);
	}

	@Override
	public DashBoardResultBean getDgPieForTdrCompletion(String fromDate, String toDate, String sector, String port, String option, String vslType) {
		return dashboardDao.getDgPieForTdrCompletion(fromDate, toDate, sector, port, option, vslType);
	}

	@Override
	public List<DashBoardResultBean> getTdrWorstChartUserwise(String option, String port, String sector, String fromDate, String toDate, String vslType) {
		return dashboardDao.getTdrWorstChartUserwise(option,port,sector,fromDate,toDate,vslType);
	}

	@Override
	public List<DashBoardResultBean> getRVCWorstPerformersUserWise(String sector, String fromDate, String toDate, String range, String vslType) {
		// TODO Auto-generated method stub
		return dashboardDao.getRVCWorstPerformersUserWise(sector,fromDate,toDate,range,vslType);
	}
	
	@Override
	public List<DashBoardResultBean> getTdrMonthlyWise(String option, String port, String sector, String fromDate, String toDate, String vslType) {
		return dashboardDao.getTdrMonthlyWise(option,port,sector,fromDate,toDate,vslType);
	}

	@Override
	public List<DashBoardResultBean> getRVCMonthWiseStat(String sector, String fromDate, String toDate, String range, String vslType) {
		return dashboardDao.getRVCMonthWiseStat(sector,fromDate,toDate,range,vslType);
	}

	

	@Override
	public List<TdrPendingSailingBean> getTdrPendingSailings(int days) {
		return dashboardDao.getTdrPendingSailings(days);
	}

}
