package com.feedertech.finance.invoice.invoicegenerate;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface InvoiceGenerateDAO {

	public List<SelectivityBean> getInvoiceSectorList() throws CustomException;

	public List<SelectivityBean> getInvoiceVesselList() throws CustomException;

	public List<SelectivityBean> getInvoiceVoyageList(String vesselcode) throws CustomException;

	public List<SelectivityBean> getInvoicePolList(String voyageId,InvoiceGenerateResultBean invoiceGenerateResultBean) throws CustomException;

	public List<SelectivityBean> getInvoicePodList(String voyageId) throws CustomException;

	public List<SelectivityBean> getInvoiceSlotList(String voyageId) throws CustomException;

	public List<SelectivityBean> getInvoiceCustomerList(String voyageId) throws CustomException;

	public List<InvoiceGenerateBean> getcountryListForPaymentTermsService() throws CustomException;

	public String getcompcodebysector(String submitVoyageId) throws CustomException;

	public String getcompcodebyVoyage(String submitVoyageId) throws CustomException;
	
	public String getVesselName(String vesselCode) throws CustomException;

	public String getTaxStatuse(String voyageId) throws CustomException;

	public ArrayList showInvoiceList(InvoiceGenerationValue viewlist,String mode) throws CustomException;
	
	public ArrayList showBulkInvoice(InvoiceGenerationValue viewlist) throws CustomException;
	
	public ArrayList showListOfInvoices(InvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list,String mode) throws CustomException;

	public ArrayList showListOfInvoicesPreview(InvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list,String mode) throws CustomException;

	
	public InvoiceGenerateResultBean gettingShowingDetails(InvoiceSummary summaryList, InvoiceGenerateResultBean invoiceGenerateResultBean) throws CustomException;

	public String getValidTill(String summryQuotationNo, String summryBlno) throws CustomException;
	
	public String getValidTillPortChange(String summryQuotationNo, String summryBlno,boolean isPolChange) throws CustomException;

	public ArrayList container() throws CustomException;

	public ArrayList getContainerValList(String summryQuotationNo, String summryBlno, String summryPol, String summryPod) throws CustomException;

	public List<SelectivityBean> getInvoiceDefaultVoyageList() throws CustomException;

	public InvoicePrint printInvoice(String invoiceNo, String compLoc);

	public void Generatedinvoicedocument(String invoiceNo, String compLocs);

	public void GeneratedinvoiceEDIformat(String invoiceNo);

	public void GeneratedinvoicePDFformat(String invoiceNo, String compLocs);

	public ArrayList getActivityList(String voyageId) throws CustomException;

	public String getattachedformat(String invoiceNo) throws CustomException;

	public String getmail(String userId, String userType) throws CustomException;
}
