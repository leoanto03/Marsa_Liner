package com.feedertech.operations.vesselreport.weeklyperformance;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.jvreport.JvReportBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.reports.sailings.SailingsReportBean;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportBean;

public interface WeeklyPerformanceDAO {

	public WeeklyPerformanceResultBean getWeeklyPerformanceList(WeeklyPerformanceBean weeklyPerformanceBeanObj,int exportType) throws CustomException;
	
	
	
	public WeeklyPerformanceResultBean getWeeklyPerformanceList1(WeeklyPerformanceBean weeklyPerformanceBeanObj,int exportType) throws CustomException;

	public WeeklyPerformanceResultBean getWeeklyPerformancePendingWprList(WeeklyPerformanceBean weeklyPerformanceBeanObj,int exportType) throws CustomException;

	public WeeklyPerformanceResultBean getWeeklyPerformancePendingWprList1(WeeklyPerformanceBean weeklyPerformanceBeanObj, int exportType) throws CustomException;

	public List<WeeklyPerformanceBean> getWeekPerfomanceExcel(WeeklyPerformanceBean objWeeklyPerformances) throws CustomException;

	List<WeeklyPerformanceBean> getCompanyList() throws CustomException;

	List<WprProvisionsBean> getProvisions(WeeklyPerformanceBean weeklyPerformanceBeanObj, String voyageStr) throws CustomException;

	List<WprRevenueBean> getRevenue(WeeklyPerformanceBean weeklyPerformanceBeanObj, String voyageStr) throws CustomException;

	WprRevenueBean getRevenueSlot(WeeklyPerformanceBean weeklyPerformanceBeanOb,String voyageStrj) throws CustomException;

	WeeklyPerformanceBean getWeek(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException;
	
	WeeklyPerformanceBean getPendingWeeklyPerformanceHdr(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException;
	
	WeeklyPerformanceBean editPendingWeeklyPerformance(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException;

	
	WeeklyPerformanceBean savePendingWpr(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException;



	List<SelectivityBean> getYearList() throws CustomException;
	
	WeeklyPerformanceResultBean getStatus() throws CustomException;

	List<Map<String, Object>> getTsRevenueList(TransRevenueReportBean bean, String voyageStr);

	List<Map<String, Object>> jvRevenueList(JvReportBean ibean, String voyageStr);

	List<SailingsReportBean> getVoyageCompletionList(SailingsReportBean sailingsReportBean, String voyageStr);

	List<SailingsReportBean> getSailingsReport(SailingsReportBean sailingsReportBean, String voyageStr);

	List<WeeklyPerformanceBean> jvRevenueListNew(JvReportBean ibean, String voyageStr);

	public WprRevenueBean getRevenueThirdPartySlot(WeeklyPerformanceBean weeklyPerformanceBean, String voyageStr) throws CustomException;

	List<WprRevenueBean> getRevenueThirdParty(WeeklyPerformanceBean weeklyPerformanceBeanObj, String voyageStr) throws CustomException;

	public List<SelectivityBean> getSubslotList(String voyage) throws CustomException;
	
	public List<SelectivityBean> getReviewedSubslotList(String week,String year) throws CustomException;
	
	public Integer getSubslotTeus(String voyage,String subslot) throws CustomException;

	public Integer getSubslotTeusByPol(String voyage,String subslot,String pol,String port_seq) throws CustomException;
	
	public Map getProvFrtInvAmt() throws CustomException;
	
//	public Map getDirectionUtilization() throws CustomException;
	
	public Map getProvFrtInvAmtPOLWise() throws CustomException;
	
	public Map getProvFrtInvAmtLoadingNoWise() throws CustomException;
	
	public HashMap<String, String> getFinalAmount(String blNo,List<Map<String, Object>> qty,String wrcondition);
	
	List<Map<String, Object>>  getProvDetailsBreakUp(String voyage);

//	List<Map<String, Object>>  getUtilizeDetailsBreakUp(String voyage);
	
	public Integer saveHeader(WeeklyPerformanceBean weeklyPerformanceBeanObj,UserDetail userDetails);

	public Integer updateHeader(WeeklyPerformanceBean weeklyPerformanceBeanObj,UserDetail userDetails);
	
	public Boolean saveDetail(List<WeeklyPerformanceBean> lWeeklyPerformanceBean, List<WeeklyPerformanceBean> tpWeeklyPerformanceBean, Integer hdrId,UserDetail userDetails);
	
	public Boolean updateDetail(List<WeeklyPerformanceBean> lWeeklyPerformanceBean, List<WeeklyPerformanceBean> tpWeeklyPerformanceBean, Integer hdrId,UserDetail userDetails);
	
	public Boolean saveTeusSubslot(List<SelectivityBean> obSubSlotList, List<WeeklyPerformanceBean> lWeeklyPerformanceBean,List<WeeklyPerformanceBean> tpWeeklyPerformanceBean, Integer hdrId, String obVoyList, Integer hdrId2,UserDetail userDetails,String tpFlag);

	public WeeklyPerformanceResultBean getCheckReviewed(String year, String week);

	public WeeklyPerformanceResultBean getWeeklyPerformanceReviewedList(WeeklyPerformanceBean weeklyPerformanceBeanObj);

	public Integer getReviewedSubslotTeus(String voyage_ID, String id, String week, String year);
	
	public Integer getReviewedSubslotTeusPendingWpr(String voyage_ID, String id, String week, String year);

	public Map getDirectionUtilization_leg_wise() throws CustomException;

	public Map getWgtDirectionUtilization_leg_wise() throws CustomException;
	
//	List<Map<String, Object>> getWgtUtilizeDetailsBreakUp(String voyage);

	List<Map<String, Object>> getutilizationBreakup(String voyage);
	
	List<WeeklyPerformanceBean> getIWSWPRData(String week,String year);
	
	public boolean closeWprIfUnlocked(String voyageId);
	
	public boolean checkWPRClosed(String voyageId);
	
	public boolean checkWPRUnlocked(String voyageId);



	public List<Map<String, Object>> getVoyageCostingSummary(String voyage);

	/** Actual cost split (Charter / Bunker / EWRI) for the given voyages, in one query. */
	public List<WprCostSplitBean> getWprCostSplit(List<String> voyages) throws CustomException;


	/** The days-times-daily-rate lines behind a voyage's charter cost. */
	public List<CharterHireSplitBean> getCharterHireSplit(String voyage) throws CustomException;


	/** The MT-times-price-per-MT lines behind a voyage's posted bunker cost. */
	public List<BunkerCostSplitBean> getBunkerCostSplit(String voyage) throws CustomException;

	/** The voyage's bunker per fuel grade as Voyage Costing works it out. */
	public List<BunkerCostSplitBean> getBunkerVoyageCosting(String voyage) throws CustomException;


	/** TEU and tonnage utilization for a comma-separated list of voyages, in one call. */
	public List<VoyageUtilizationBean> getVoyageUtilization(String voyages) throws CustomException;


	/** The PIN / voucher lines behind a voyage's Port Cost, with the port each belongs to. */
	public List<WprPortCostBean> getPortCostSplit(String voyage) throws CustomException;


	/** The IMR cycle (and, for a main voyage, its partner voyages) of the given voyages, in one query. */
	public List<VoyageCycleBean> getVoyageCycle(List<String> voyages) throws CustomException;

}
