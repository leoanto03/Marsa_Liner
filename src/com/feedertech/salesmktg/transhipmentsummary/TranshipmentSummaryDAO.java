package com.feedertech.salesmktg.transhipmentsummary;

import java.util.List;

import com.feedertech.salesmktg.bksummary.BookingSummary;

public interface TranshipmentSummaryDAO {

	public TranshipmentSummaryResultBean getvessel(String formCode, String userId);

	public TranshipmentSummaryResultBean getslot();

	public TranshipmentSummaryResultBean getport(String voyageNo);

	public List getservice(String voyageNo);

	public TranshipmentSummaryResultBean getvoyage(String vesselId);

	public List<TranshipmentSummary> getTranshipmentSummaryReport(TranshipmentSummary transhipmentSummary);
	
	public List<TranshipmentSummary> getTranshipmentCycleSummaryReport(TranshipmentSummary transhipmentSummary);

	public TranshipmentSummaryResultBean grandReportList(TranshipmentSummary transhipmentSummary);

	public TranshipmentSummaryResultBean grandCycleReportList(TranshipmentSummary transhipmentSummary);
	
	public List<BookingSummary> getBookingSummaryReport(String transDtlId, String bookDtlId);
	
	public List<BookingSummary> getBookingSummaryCycleReport(String transDtlId, String bookDtlId);

	public List<BookingSummary> bookingsummaryFLS( String bookDtlId);
	
	public TranshipmentSummaryResultBean getPot();
	
	List<TranshipmentSummary> exportDfReport(TranshipmentSummary objGeneralLedgerBean);

}
