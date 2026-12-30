package com.feedertech.finance.invoice.invoicegenerate;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.expresssync.ExpressAutoSync;
@Transactional
@Service
public class InvoiceGenerateServiceImpl implements InvoiceGenerateService {

	@Autowired
	InvoiceGenerateDAO invoiceGenerateDAO;

	@Autowired
	ExpressAutoSync expressAutoSync;

	@Override
	public List<SelectivityBean> getInvoiceSectorList() throws CustomException {

		return invoiceGenerateDAO.getInvoiceSectorList();
	}

	@Override
	public List<SelectivityBean> getInvoiceVesselList() throws CustomException {

		return invoiceGenerateDAO.getInvoiceVesselList();
	}

	@Override
	public List<SelectivityBean> getInvoiceVoyageList(String vesselcode) throws CustomException {
		return invoiceGenerateDAO.getInvoiceVoyageList(vesselcode);
	}

	@Override
	public List<SelectivityBean> getInvoicePolList(String voyageId,InvoiceGenerateResultBean invoiceGenerateResultBean) throws CustomException {

		return invoiceGenerateDAO.getInvoicePolList(voyageId,invoiceGenerateResultBean);
	}

	@Override
	public List<SelectivityBean> getInvoicePodList(String voyageId) throws CustomException {

		return invoiceGenerateDAO.getInvoicePodList(voyageId);
	}

	@Override
	public List<SelectivityBean> getInvoiceSlotList(String voyageId) throws CustomException {

		return invoiceGenerateDAO.getInvoiceSlotList(voyageId);
	}

	@Override
	public List<SelectivityBean> getInvoiceCustomerList(String voyageId) throws CustomException {
		return invoiceGenerateDAO.getInvoiceCustomerList(voyageId);
	}

	@Override
	public List<InvoiceGenerateBean> getcountryListForPaymentTermsService() throws CustomException {

		return invoiceGenerateDAO.getcountryListForPaymentTermsService();
	}

	@Override
	public String getcompcodebysector(String submitVoyageId) throws CustomException {

		return invoiceGenerateDAO.getcompcodebysector(submitVoyageId);
	}

	@Override
	public String getcompcodebyVoyage(String submitVoyageId) throws CustomException {

		return invoiceGenerateDAO.getcompcodebyVoyage(submitVoyageId);
	}	
	
	@Override
	public String getVesselName(String vesselCode) throws CustomException {

		return invoiceGenerateDAO.getVesselName(vesselCode);
	}

	@Override
	public String getTaxStatuse(String voyageId) throws CustomException {

		return invoiceGenerateDAO.getTaxStatuse(voyageId);
	}

	@Override
	public ArrayList showInvoiceList(InvoiceGenerationValue viewlist,String mode) throws CustomException {

		return invoiceGenerateDAO.showInvoiceList(viewlist,mode);
	}
	
	@Override
	public ArrayList showBulkInvoice(InvoiceGenerationValue viewlist) throws CustomException {

		return invoiceGenerateDAO.showBulkInvoice(viewlist);
	}
	
	
	@Override
	public ArrayList showListOfInvoices(InvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list,String mode) throws CustomException {
		ArrayList generated = invoiceGenerateDAO.showListOfInvoices(generateList, userId, submitVoyageId, submitVesselName, company, list,mode);
		// Marsa Express: each new invoice is sent by itself once this generation is committed (ExpressAutoSync)
		for (Object invoice : generated) {
			if (invoice instanceof InvoiceGenerationList) {
				expressAutoSync.invoiceSaved(((InvoiceGenerationList) invoice).getInvoiceNumber(), userId);
			}
		}
		return generated;
	}
	
	@Override
	public ArrayList showListOfInvoicesPreview(InvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list,String mode) throws CustomException {
		return invoiceGenerateDAO.showListOfInvoicesPreview(generateList, userId, submitVoyageId, submitVesselName, company, list,mode);
	}

	@Override
	public InvoiceGenerateResultBean gettingShowingDetails(InvoiceSummary summaryList, InvoiceGenerateResultBean invoiceGenerateResultBean) throws CustomException {
		return invoiceGenerateDAO.gettingShowingDetails(summaryList, invoiceGenerateResultBean);
	}

	@Override
	public String getValidTill(String summryQuotationNo, String summryBlno) throws CustomException {
		return invoiceGenerateDAO.getValidTill(summryQuotationNo, summryBlno);
	}
	
	@Override
	public String getValidTillPortChange(String summryQuotationNo, String summryBlno,boolean isPolChange) throws CustomException {
		return invoiceGenerateDAO.getValidTillPortChange(summryQuotationNo, summryBlno,isPolChange);
	}

	@Override
	public ArrayList container() throws CustomException {
		return invoiceGenerateDAO.container();
	}

	@Override
	public ArrayList getContainerValList(String summryQuotationNo, String summryBlno, String summryPol, String summryPod) throws CustomException {
		return invoiceGenerateDAO.getContainerValList(summryQuotationNo, summryBlno, summryPol, summryPod);
	}

	@Override
	public List<SelectivityBean> getInvoiceDefaultVoyageList() throws CustomException {

		return invoiceGenerateDAO.getInvoiceDefaultVoyageList();
	}

	@Override
	public InvoicePrint printInvoice(String invoiceNo, String compLoc) {

		return invoiceGenerateDAO.printInvoice(invoiceNo, compLoc);
	}

	@Override
	public void Generatedinvoicedocument(String invoiceNo, String compLocs) {
		invoiceGenerateDAO.Generatedinvoicedocument(invoiceNo, compLocs);

	}

	@Override
	public void GeneratedinvoiceEDIformat(String invoiceNo) {
		invoiceGenerateDAO.GeneratedinvoiceEDIformat(invoiceNo);
	}

	@Override
	public void GeneratedinvoicePDFformat(String invoiceNo, String compLocs) {
		invoiceGenerateDAO.GeneratedinvoicePDFformat(invoiceNo, compLocs);
	}

	@Override
	public ArrayList getActivityList(String voyageId) throws CustomException {

		return invoiceGenerateDAO.getActivityList(voyageId);
	}

	@Override
	public String getattachedformat(String invoiceNo) throws CustomException {

		return invoiceGenerateDAO.getattachedformat(invoiceNo);
	}

	@Override
	public String getmail(String userId, String userType) throws CustomException {

		return invoiceGenerateDAO.getmail(userId, userType);
	}

	@Override
	public String[] separtormail(String toAdd) throws CustomException {
		String[] str = toAdd.split(",");
		return str;
	}

	@Override
	public void mailSend(Email email, String string) throws CustomException {
		try {
			// sendMail(email, fullpath);
		} catch (Exception e) {

			throw e;
		}
		// finally added
		finally {
			System.out.println("invoice generation s smtp error");
		}

	}

}
