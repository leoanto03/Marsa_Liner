package com.feedertech.salesmktg.proformainvoicerequest;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerateBean;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerationValue;

public interface ProformaBookingSummaryDAO {

	public ProformaBookingSummaryResultBean getvessel(String formCode, String userId);

	public ProformaBookingSummaryResultBean getslot();

	public ProformaBookingSummaryResultBean getpol(String voyageNo, boolean isAgent, String portList);

	public ProformaBookingSummaryResultBean getpod(String voyageNo, boolean isAgent, String portList);

	public List getservice(String voyageNo);

	public ProformaBookingSummaryResultBean getvoyage(String vesselId);

	public List<ProformaBookingSummary> getBookingSummaryReport(ProformaBookingSummary bookingSummary, boolean isAgent, String portList);

	public List<ProformaBookingSummary> getBookingSummaryReportNew(ProformaBookingSummary bookingSummary, boolean isAgent, String portList);

	public ProformaBookingSummaryResultBean grandReportList(ProformaBookingSummary bookingSummary,boolean isAgent,String portList);

	public List getAllocationTeus(String vesselId, String sectorId);

	List<ProformaBookingSummary> getUtilizedTeus(ProformaBookingSummary bookingSummary);

	public String getVesselNameById(String vesselCode);

	public ProformaBookingSummaryResultBean getStack();
	
	List<ProformaBookingSummary> getProvBookingSummaryReport(ProformaBookingSummary bookingSummary, boolean isAgent, String userPort) throws Exception;

	public Boolean uploadfile(ProformaBookingSummary bean,String bookDtlId);
	
	public ProformaBookingSummaryResultBean updateProformaInvoiceRequest(String bookDtlId) throws Exception;
	
	public boolean cancelProformaInvoiceRequest(String bookDtlId) throws Exception;

	public String getcompcodebysector(String submitVoyageId) throws CustomException;

	public String getcompcodebyVoyage(String submitVoyageId) throws CustomException;
	
	public String getVesselName(String vesselCode) throws CustomException;

	public String getTaxStatuse(String voyageId) throws CustomException;

	public ArrayList showInvoiceList(ProformaInvoiceGenerationValue viewlist,String mode) throws CustomException;

	public List<ProformaInvoiceGenerateBean> getcountryListForPaymentTermsService() throws CustomException;

	public List<ProformaBookingSummary> getPendingProformaReq(ProformaBookingSummary bean) throws CustomException;
	
}
