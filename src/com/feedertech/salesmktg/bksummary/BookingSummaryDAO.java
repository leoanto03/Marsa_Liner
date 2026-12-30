package com.feedertech.salesmktg.bksummary;

import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryResultBean;

public interface BookingSummaryDAO {

	public BookingSummaryResultBean getvessel(String formCode, String userId);

	public BookingSummaryResultBean getslot();

	public BookingSummaryResultBean getpol(String voyageNo, boolean isAgent, String portList);

	public BookingSummaryResultBean getpod(String voyageNo, boolean isAgent, String portList);

	public List getservice(String voyageNo);

	public BookingSummaryResultBean getvoyage(String vesselId);
	
	public boolean getvoyagecheck(BookingSummary bookingSummary) throws Exception;


	public List<BookingSummary> getBookingSummaryReport(BookingSummary bookingSummary, boolean isAgent, String portList);
	
	public List<BookingSummary> getBookingSummaryReportNew(BookingSummary bookingSummary, boolean isAgent,String userPoportListrtStr);

	public BookingSummaryResultBean grandReportList(BookingSummary bookingSummary,boolean isAgent,String portList);

	public List getAllocationTeus(String vesselId, String sectorId);

	List<BookingSummary> getUtilizedTeus(BookingSummary bookingSummary);

	public String getVesselNameById(String vesselCode);

	public BookingSummaryResultBean getStack();
	
	List<BookingSummary> getProvBookingSummaryReport(BookingSummary bookingSummary, boolean isAgent, String userPort) throws Exception;

	public Boolean uploadfile(BookingSummary bean,String bookDtlId);

	public Double getCntrWght(String type, String cntr, String voyage, String pol, String pod);

	List<SelectivityBean> getPolByVoyage(String voyageId);
	
	List<SelectivityBean> getPodByVoyage(String voyageId);
	
	public FinalLoadingSummaryResultBean excellexportEVG(BookingSummaryResultBean obJLoadingSummaryDTOBean, String filepath, String fileName);

	public BookingSummaryResultBean grandReportListSchedule(BookingSummary bookingSummary, boolean b, String string);

	public String getsectorCode(String voyageNo);

	public BookingSummaryResultBean grandReportListNew(BookingSummary bookingSummary, boolean agent,String userPortStr);
}
