package com.feedertech.salesmktg.bksummary;

import java.util.List;

import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryResultBean;

public interface BookingSummaryService {

	public BookingSummaryResultBean getvessel(String formCode);

	public BookingSummaryResultBean getslot();

	public BookingSummaryResultBean getpol(String voyageNo, boolean isAgent, String portList);

	public BookingSummaryResultBean getpod(String voyageNo, boolean isAgent, String portList);

	public BookingSummaryResultBean getvoyage(String vesselId);

	public List getservice(String voyageNo);

	List<BookingSummary> getBookingSummaryReport(BookingSummary bookingSummary) throws Exception;
	
	public List<BookingSummary> getBookingSummaryReportNew(BookingSummary bookingSummary) throws Exception;

	public BookingSummaryResultBean grandReportList(BookingSummary bookingSummary);
	
	public boolean getvoyagecheck(BookingSummary bookingSummary) throws Exception;


	public void excellexport(BookingSummaryResultBean objWholeData, String filepath, String fileNme, String method);
	
	public void excellexportNew(BookingSummaryResultBean objbookingSummary, String filepath, String fileNme,String method, BookingSummary bookingSummary);

	public void excellexportWHL(BookingSummaryResultBean objWholeData, String filepath, String fileNme);

	public FinalLoadingSummaryResultBean excellexportEVG(BookingSummaryResultBean obJLoadingSummaryDTOBean, String filepath, String fileName);
	
	public List getAllocationTeus(String vesselId, String sectorId);

	public List getUtilizedTeus(BookingSummary bookingSummary);

	List getUtilizedList(BookingSummary bookingSummary);

	public String getVesselNameById(String vesselCode);

	public BookingSummaryResultBean getStack();
	
	List<BookingSummary> getProvBookingSummaryReport(BookingSummary bookingSummary, boolean isAgent, String userPort) throws Exception;

	public void excelDraftexport(BookingSummaryResultBean reportBuilderResultBean, String exportFilesPath);

	public Boolean uploadfile (BookingSummary bean,String bookDtlId);

	public List<BookingSummary> getBookingSummaryReportSchedule(BookingSummary bookingSummary);
	
	public BookingSummaryResultBean grandReportListSchedule(BookingSummary bookingSummary);

	public BookingSummaryResultBean grandReportListNew(BookingSummary bookingSummary);
}
