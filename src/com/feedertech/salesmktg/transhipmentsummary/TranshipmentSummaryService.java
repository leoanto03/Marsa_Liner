package com.feedertech.salesmktg.transhipmentsummary;

import java.util.List;

import com.feedertech.salesmktg.bksummary.BookingSummary;

public interface TranshipmentSummaryService {

	public TranshipmentSummaryResultBean getvessel(String formCode);

	public TranshipmentSummaryResultBean getslot();

	public TranshipmentSummaryResultBean getport(String voyageNo);

	public TranshipmentSummaryResultBean getvoyage(String vesselId);

	public List getservice(String voyageNo);

	List<TranshipmentSummary> getTranshipmentSummaryReport(TranshipmentSummary transhipmentSummary) throws Exception;

	List<TranshipmentSummary> getTranshipmentCycleSummaryReport(TranshipmentSummary transhipmentSummary) throws Exception;
	
	public TranshipmentSummaryResultBean grandReportList(TranshipmentSummary transhipmentSummary);
	
	public TranshipmentSummaryResultBean grandCycleReportList(TranshipmentSummary transhipmentSummary);
	
	public TranshipmentSummaryResultBean getPot();

	public void excellexport(TranshipmentSummaryResultBean objWholeData, String filepath);

	public List<BookingSummary> getBookingSummaryReport(String transDtlId, String bookDtlId);
	
	public List<BookingSummary> getBookingSummaryCycleReport(String transDtlId, String bookDtlId);

	public void generateExcelCycle(TranshipmentSummaryResultBean objWholeData, String filepath);
	
	public List<BookingSummary> bookingsummaryFLS(String bookDtlId);
	
	boolean exportDfReport(String sFilePath, TranshipmentSummary objGeneralLedgerBean);
	
	List<TranshipmentSummary> getDFReport(TranshipmentSummary sailingsReportBean);
}
