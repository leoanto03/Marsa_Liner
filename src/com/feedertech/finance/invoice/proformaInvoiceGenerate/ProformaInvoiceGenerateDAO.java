package com.feedertech.finance.invoice.proformaInvoiceGenerate;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.CustomException;

public interface ProformaInvoiceGenerateDAO {

	public List<ProformaSelectivityBean> getInvoiceSectorList() throws CustomException;

	public List<ProformaSelectivityBean> getInvoiceVesselList() throws CustomException;

	public List<ProformaSelectivityBean> getInvoiceVoyageList(String vesselcode) throws CustomException;

	public List<ProformaSelectivityBean> getInvoicePolList(String voyageId) throws CustomException;

	public List<ProformaSelectivityBean> getInvoicePodList(String voyageId) throws CustomException;

	public List<ProformaSelectivityBean> getInvoiceSlotList(String voyageId) throws CustomException;

	public List<ProformaSelectivityBean> getInvoiceCustomerList(String voyageId) throws CustomException;

	public List<ProformaInvoiceGenerateBean> getcountryListForPaymentTermsService() throws CustomException;

	public String getcompcodebysector(String submitVoyageId) throws CustomException;

	public String getcompcodebyVoyage(String submitVoyageId) throws CustomException;
	
	public String getVesselName(String vesselCode) throws CustomException;

	public String getTaxStatuse(String voyageId) throws CustomException;

	public ArrayList showInvoiceList(ProformaInvoiceGenerationValue viewlist,String mode) throws CustomException;
	
	public ArrayList showBulkInvoice(ProformaInvoiceGenerationValue viewlist) throws CustomException;
	
	public ArrayList showListOfInvoices(ProformaInvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list,String mode) throws CustomException;

	public ArrayList showListOfInvoicesPreview(ProformaInvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list,String mode) throws CustomException;

	
	public ProformaInvoiceGenerateResultBean gettingShowingDetails(ProformaInvoiceSummary summaryList, ProformaInvoiceGenerateResultBean invoiceGenerateResultBean) throws CustomException;

	public String getValidTill(String summryQuotationNo, String summryBlno) throws CustomException;
	
	public String getValidTillPortChange(String summryQuotationNo, String summryBlno,boolean isPolChange) throws CustomException;

	public ArrayList container() throws CustomException;

	public ArrayList getContainerValList(String summryQuotationNo, String summryBlno, String summryPol, String summryPod) throws CustomException;

	public List<ProformaSelectivityBean> getInvoiceDefaultVoyageList() throws CustomException;

	public ProformaInvoicePrint printInvoice(String invoiceNo, String compLoc);

	public void Generatedinvoicedocument(String invoiceNo, String compLocs);

	public void GeneratedinvoiceEDIformat(String invoiceNo);

	public void GeneratedinvoicePDFformat(String invoiceNo, String compLocs);

	public ArrayList getActivityList(String voyageId) throws CustomException;

	public String getattachedformat(String invoiceNo) throws CustomException;

	public String getmail(String userId, String userType) throws CustomException;
}
