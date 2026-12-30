package com.feedertech.salesmktg.proformainvoicerequest;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerateBean;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerationValue;

public interface ProformaBookingSummaryService {

	public ProformaBookingSummaryResultBean getvessel(String formCode);

	public ProformaBookingSummaryResultBean getslot();

	public ProformaBookingSummaryResultBean getpol(String voyageNo, boolean isAgent, String portList);

	public ProformaBookingSummaryResultBean getpod(String voyageNo, boolean isAgent, String portList);

	public ProformaBookingSummaryResultBean getvoyage(String vesselId);

	public List getservice(String voyageNo);

	List<ProformaBookingSummary> getBookingSummaryReport(ProformaBookingSummary bookingSummary) throws Exception;

	public ProformaBookingSummaryResultBean grandReportList(ProformaBookingSummary bookingSummary);

	public void excellexport(ProformaBookingSummaryResultBean objWholeData, String filepath, String fileNme);

	public void excellexportPending(ProformaBookingSummary objWholeData, String filepath, String fileNme);

	public void excellexportProforma(ProformaBookingSummaryResultBean objWholeData, String filepath, String fileNme);

	public List getAllocationTeus(String vesselId, String sectorId);

	public List getUtilizedTeus(ProformaBookingSummary bookingSummary);

	List getUtilizedList(ProformaBookingSummary bookingSummary);

	public String getVesselNameById(String vesselCode);

	public ProformaBookingSummaryResultBean getStack();
	
	List<ProformaBookingSummary> getProvBookingSummaryReport(ProformaBookingSummary bookingSummary, boolean isAgent, String userPort) throws Exception;

	public void excelDraftexport(ProformaBookingSummaryResultBean reportBuilderResultBean, String exportFilesPath);

	public Boolean uploadfile (ProformaBookingSummary bean,String bookDtlId);
	
	public ProformaBookingSummaryResultBean updateProformaInvoiceRequest(String bookDtlId) throws Exception;
	
	public boolean cancelProformaInvoiceRequest(String bookDtlId) throws Exception;

	String getVesselName(String vesselCode) throws CustomException;

	String getcompcodebysector(String submitVoyageId) throws CustomException;

	List<ProformaInvoiceGenerateBean> getcountryListForPaymentTermsService() throws CustomException;
	
	String getTaxStatuse(String voyageId) throws CustomException;

	ArrayList showInvoiceList(ProformaInvoiceGenerationValue viewlist,String mode) throws CustomException;
	
	
}
