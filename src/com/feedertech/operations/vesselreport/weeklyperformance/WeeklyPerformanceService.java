package com.feedertech.operations.vesselreport.weeklyperformance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.jvreport.JvReportBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationList;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationValue;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportResultBean;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfPTable;

public interface WeeklyPerformanceService {

	public WeeklyPerformanceResultBean getWeeklyPerformanceList(WeeklyPerformanceBean weeklyPerformanceBeanObj,int exportType) throws CustomException;
	public WeeklyPerformanceResultBean getWeeklyPerformanceList1(WeeklyPerformanceBean weeklyPerformanceBeanObj,int exportType) throws CustomException;

	public WeeklyPerformanceResultBean getWeeklyPerformancePendingWprList(WeeklyPerformanceBean weeklyPerformanceBeanObj,int exportType) throws CustomException;

	public WeeklyPerformanceResultBean getWeeklyPerformancePendingWprList1(WeeklyPerformanceBean weeklyPerformanceBeanObj, int exportType) throws CustomException;

	
	public List<WeeklyPerformanceBean> getWeekPerfomanceExcel(WeeklyPerformanceBean objWeeklyPerformances) throws CustomException;

	List<WeeklyPerformanceBean> getCompanyList() throws CustomException;

	WeeklyPerformanceBean getPendingWeeklyPerformanceHdr(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException;
	
	WeeklyPerformanceBean editPendingWeeklyPerformance(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException;

	
	WeeklyPerformanceBean savePendingWpr(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException;
	
	WeeklyPerformanceBean getWeek(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException;

	public XSSFWorkbook createSailingsExcelSheet(WeeklyPerformanceBean weeklyPerformanceBeanReqObj, String companyCode, XSSFWorkbook workbook, String voyageStr)
			throws CustomException;

	XSSFWorkbook jvRevenueExcellExport(JvReportBean objWholeData, XSSFWorkbook workbook,String voyageStr);

	XSSFWorkbook provisionsExcellExport(WeeklyPerformanceBean weeklyPerformanceBeanReqObj, XSSFWorkbook workbook, String voyageStr);

	XSSFWorkbook revenueExcellExport(WeeklyPerformanceBean weeklyPerformanceBean, XSSFWorkbook workbook,String voyageStr);
	XSSFWorkbook revenueThirdPartyExcellExport(WeeklyPerformanceBean weeklyPerformanceBean, XSSFWorkbook workbook,String voyageStr);
	
	XSSFWorkbook exportTsExcel(TransRevenueReportResultBean transRevenueReportResultBean, XSSFWorkbook workbook, String voyageStr);

	List<SelectivityBean> getYearList() throws CustomException;
	
	WeeklyPerformanceResultBean getStatus() throws CustomException;

	String revenueCostExportExcel(String sFilePath, WeeklyPerformanceBean weeklyPerformanceBean);
	String teusExcelExport(	String filepath,WeeklyPerformanceBean weeklyPerformanceBean);
	
	public List<SelectivityBean> getSubslotList(String voyage) throws CustomException;
	
	public List<SelectivityBean> getReviewedSubslotList(String week,String year) throws CustomException;
	
	public Integer getSubslotTeus(String voyage,String subslot) throws CustomException;
	public Integer getSubslotTeusByPol(String voyage,String subslot,String pol,String portseq) throws CustomException;
	public WeeklyPerformanceBean revenueCost(WeeklyPerformanceBean weeklyPerformanceBean) ;
	
	public WeeklyPerformanceBean viewRevCostPendingWpr(WeeklyPerformanceBean weeklyPerformanceBean) ;

	Boolean checkGroupInvoice(InvoiceGenerationList invBean);

	HashMap  showListOfInvoices(InvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list, String mode)
			throws CustomException;

	HashMap showListOfInvoice(InvoiceGenerationList invoiceval, String userId, String voyageid, String vesselname, String company, String mode) throws Exception;

	ArrayList showInvoiceList(InvoiceGenerationValue viewlist, String mode) throws CustomException;

	ArrayList GETBLLIST(InvoiceGenerationValue viewlist, String mode) throws CustomException;
	
	ArrayList getQuotationListPending(ArrayList billnoList, InvoiceGenerationValue invoiceGenerateVal);

	PdfPTable createTable(List<WeeklyPerformanceBean> ob, List<WeeklyPerformanceBean> tp, WeeklyPerformanceBean objWeeklyPerformances, List<SelectivityBean> subList,Map voyAmount,WeeklyPerformanceBean bean,WeeklyPerformanceResultBean resBeanReviewed)
			throws DocumentException;

	PdfPTable createTableUtilDtls(List<WeeklyPerformanceBean> ob, List<WeeklyPerformanceBean> tp, WeeklyPerformanceBean objWeeklyPerformances, List<SelectivityBean> subList,Map voyAmount,WeeklyPerformanceBean bean,WeeklyPerformanceResultBean resBeanReviewed)
			throws DocumentException;
	public Map getProvFrtInvAmt() throws CustomException;
	
//	public Map getDirectionUtilization() throws CustomException;
	
	public Map getProvFrtInvAmtPOLWise() throws CustomException;
	
	public Map getProvFrtInvAmtLoadingNoWise() throws CustomException;
	
	HashMap getFinalAmount(String bl_no);
	
	List<Map<String, Object>>  getProvDetailsBreakUp(String voyage);
	
//	List<Map<String, Object>>  getUtilizeDetailsBreakUp(String voyage);
	
//	List<Map<String, Object>>  getWgtUtilizeDetailsBreakUp(String voyage);
	
	List<Map<String, Object>>  getutilizationBreakup(String voyage);
	
	public WeeklyPerformanceResultBean saveReview(List<WeeklyPerformanceBean> lWeeklyPerformanceBean, List<WeeklyPerformanceBean> tpWeeklyPerformanceBean,
			WeeklyPerformanceBean weeklyPerformanceBeanObj, List<SelectivityBean> obSubSlotList,String obVoyList,UserDetail userDetails,WeeklyPerformanceResultBean resBean,Boolean isReviewed);

	public WeeklyPerformanceResultBean getCheckReviewed(String year, String week);

	public WeeklyPerformanceResultBean getWeeklyPerformanceReviewedList(WeeklyPerformanceBean weeklyPerformanceBeanObj);

	public Integer getReviewedSubslotTeus(String voyage_ID, String id, String week, String year);
	
	public Integer getReviewedSubslotTeusPendingWpr(String voyage_ID, String id, String week, String year);

	public void exportExcel(String exportFilesPath, String voyage,String company);

	Map getDirectionUtilization_leg_wise() throws CustomException;
	
	Map getWgtDirectionUtilization_leg_wise() throws CustomException;

	public List<WeeklyPerformanceBean> getIWSWPRData(String week, String year);
	public boolean checkWPRClosed(String voyageId);
	public boolean checkWPRUnlocked(String voyageId);
	
	public List<WprCostDtlBean> getVoyageCostDetail(String voyage);


	public List<WprCostSplitBean> getWprCostSplit(List<String> voyages) throws CustomException;


	public List<CharterHireSplitBean> getCharterHireSplit(String voyage) throws CustomException;


	public List<BunkerCostSplitBean> getBunkerCostSplit(String voyage) throws CustomException;

	public List<BunkerCostSplitBean> getBunkerVoyageCosting(String voyage) throws CustomException;


	public List<VoyageUtilizationBean> getVoyageUtilization(String voyages) throws CustomException;


	public List<WprPortCostBean> getPortCostSplit(String voyage) throws CustomException;


	public List<VoyageCycleBean> getVoyageCycle(List<String> voyages) throws CustomException;

}
