package com.feedertech.finance.invoice.proformaInvoiceGenerate;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
@Transactional
@Service
public interface ProformaInvoiceGenerateService {

	List<ProformaSelectivityBean> getInvoiceSectorList() throws CustomException;

	List<ProformaSelectivityBean> getInvoiceVesselList() throws CustomException;

	List<ProformaSelectivityBean> getInvoiceVoyageList(String vesselcode) throws CustomException;

	List<ProformaSelectivityBean> getInvoicePolList(String voyageId) throws CustomException;

	List<ProformaSelectivityBean> getInvoicePodList(String voyageId) throws CustomException;

	List<ProformaSelectivityBean> getInvoiceSlotList(String voyageId) throws CustomException;

	List<ProformaSelectivityBean> getInvoiceCustomerList(String voyageId) throws CustomException;

	List<ProformaInvoiceGenerateBean> getcountryListForPaymentTermsService() throws CustomException;

	String getVesselName(String vesselCode) throws CustomException;

	String getcompcodebysector(String submitVoyageId) throws CustomException;

	String getcompcodebyVoyage(String submitVoyageId) throws CustomException;
	
	String getTaxStatuse(String voyageId) throws CustomException;

	ArrayList showInvoiceList(ProformaInvoiceGenerationValue viewlist,String mode) throws CustomException;
	
	ArrayList showBulkInvoice(ProformaInvoiceGenerationValue viewlist) throws CustomException;

	ArrayList showListOfInvoices(ProformaInvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list,String mode) throws CustomException;
	
	ArrayList showListOfInvoicesPreview(ProformaInvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list,String mode) throws CustomException;

	ProformaInvoiceGenerateResultBean gettingShowingDetails(ProformaInvoiceSummary summaryList, ProformaInvoiceGenerateResultBean invoiceGenerateResultBean) throws CustomException;

	String getValidTill(String summryQuotationNo, String summryBlno) throws CustomException;
	
	String getValidTillPortChange(String summryQuotationNo, String summryBlno,boolean isPolChange) throws CustomException;

	ArrayList container() throws CustomException;

	ArrayList getContainerValList(String summryQuotationNo, String summryBlno, String summryPol, String summryPod) throws CustomException;

	List<ProformaSelectivityBean> getInvoiceDefaultVoyageList() throws CustomException;

	ProformaInvoicePrint printInvoice(String invoiceNo, String compLoc);

	void Generatedinvoicedocument(String invoiceNo, String compLocs);

	void GeneratedinvoiceEDIformat(String invoiceNo);

	void GeneratedinvoicePDFformat(String invoiceNo, String compLocs);

	ArrayList getActivityList(String voyageId) throws CustomException;

	String getattachedformat(String invoiceNo) throws CustomException;

	String getmail(String userId, String userType) throws CustomException;

	String[] separtormail(String from) throws CustomException;

	void mailSend(Email email, String string) throws CustomException;

}
