package com.feedertech.finance.invoice.invoicegenerate;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
@Transactional
@Service
public interface InvoiceGenerateService {

	List<SelectivityBean> getInvoiceSectorList() throws CustomException;

	List<SelectivityBean> getInvoiceVesselList() throws CustomException;

	List<SelectivityBean> getInvoiceVoyageList(String vesselcode) throws CustomException;

	List<SelectivityBean> getInvoicePolList(String voyageId,InvoiceGenerateResultBean invoiceGenerateResultBean) throws CustomException;

	List<SelectivityBean> getInvoicePodList(String voyageId) throws CustomException;

	List<SelectivityBean> getInvoiceSlotList(String voyageId) throws CustomException;

	List<SelectivityBean> getInvoiceCustomerList(String voyageId) throws CustomException;

	List<InvoiceGenerateBean> getcountryListForPaymentTermsService() throws CustomException;

	String getVesselName(String vesselCode) throws CustomException;

	String getcompcodebysector(String submitVoyageId) throws CustomException;

	String getcompcodebyVoyage(String submitVoyageId) throws CustomException;
	
	String getTaxStatuse(String voyageId) throws CustomException;

	ArrayList showInvoiceList(InvoiceGenerationValue viewlist,String mode) throws CustomException;
	
	ArrayList showBulkInvoice(InvoiceGenerationValue viewlist) throws CustomException;

	ArrayList showListOfInvoices(InvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list,String mode) throws CustomException;
	
	ArrayList showListOfInvoicesPreview(InvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list,String mode) throws CustomException;

	InvoiceGenerateResultBean gettingShowingDetails(InvoiceSummary summaryList, InvoiceGenerateResultBean invoiceGenerateResultBean) throws CustomException;

	String getValidTill(String summryQuotationNo, String summryBlno) throws CustomException;
	
	String getValidTillPortChange(String summryQuotationNo, String summryBlno,boolean isPolChange) throws CustomException;

	ArrayList container() throws CustomException;

	ArrayList getContainerValList(String summryQuotationNo, String summryBlno, String summryPol, String summryPod) throws CustomException;

	List<SelectivityBean> getInvoiceDefaultVoyageList() throws CustomException;

	InvoicePrint printInvoice(String invoiceNo, String compLoc);

	void Generatedinvoicedocument(String invoiceNo, String compLocs);

	void GeneratedinvoiceEDIformat(String invoiceNo);

	void GeneratedinvoicePDFformat(String invoiceNo, String compLocs);

	ArrayList getActivityList(String voyageId) throws CustomException;

	String getattachedformat(String invoiceNo) throws CustomException;

	String getmail(String userId, String userType) throws CustomException;

	String[] separtormail(String from) throws CustomException;

	void mailSend(Email email, String string) throws CustomException;

}
