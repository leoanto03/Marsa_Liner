package com.feedertech.finance.invoice.generalInvoice;

import java.util.List;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.finance.invoice.InvoiceIssuerProfile;
import com.feedertech.operations.documentation.BillOfLaddingBean;

public interface GeneralInvoiceService {

	public List<GeneralInvoiceBean> getGeneralInvoiceList(int limit, int offset, String formCode, String userId) throws Exception;
	
	public List<GeneralInvoiceBean> getEInvoiceList(int limit, int offset, String formCode, String userId);
	
	public List<GeneralInvoiceBean> getGeneralInvoiceListAll(int limit, int offset, String formCode, String userId) throws Exception;

	public List<GeneralInvoiceBean> getMloMaster(String sCustomerCode, String sPol);

	public List<GeneralInvoiceBean> getCustomerList();

	public List<GeneralInvoiceBean> getQuotationList(String customerName, String sPol, String sPod);

	public List<GeneralInvoiceBean> getVesselList();

	public List<GeneralInvoiceBean> getportList(String sVoyageCode);

	public List<GeneralInvoiceBean> getAccountHeadList();

	public List<GeneralInvoiceBean> getAccountHeadListRevenue();

	public List<GeneralInvoiceBean> getAccountHeadListGL();

	public GeneralInvoiceResultBean saveGeneralInvoice(GeneralInvoiceBean objGeneralInvoiceBean, String userId, String mode) throws Exception;

	public GeneralInvoiceResultBean saveGeneralInvoicePreview(GeneralInvoiceBean objGeneralInvoiceBean, String userId, String mode) throws Exception;

	public GeneralInvoiceResultBean checkDuplicateInvoice(GeneralInvoiceBean objGeneralInvoiceBean) throws Exception;

	public List<GeneralInvoiceBean> getBlList(String sVoyageCode, String sPol, String sCustomer);

	public GeneralInvoiceBean edit(String generalInvoiceNo);

	public List<GeneralInvoiceBean> getVoyageList(String vesselCode);

	public boolean updateGeneralInvoice(GeneralInvoiceBean objGeneralInvoiceBean, String userId) throws Exception;

	public boolean deleteGiData(String generalInvoiceNo);

	public List<GeneralInvoiceBean> getCompanyList();

	public List<GeneralInvoiceBean> getMLOMisc();

	public GeneralInvoiceResultBean saveMiscInvoice(GeneralInvoiceBean objGeneralInvoiceBean) throws Exception;

	public String getCompanyCurrency(String sCompanyCode);

	public PrintGeneralInvoiceBean getGeneralInvoiceForView(String invoiceNo);

	public PrintGeneralInvoiceBean getGeneralInvoiceForViewHAP(String invoiceNo);

	public PrintGeneralInvoiceBean getGeneralInvoiceForViewPreview(String invoiceNo);

	public String getGeneralInvoiceForViewMail(String invoiceNo);

	public PrintGeneralInvoiceBean getGeneralInvoiceForView2(String invoiceNo);

	public BunkerRateEmployeeBean getUserMail(String userId);

	public String getPayerMail(String payerId);

	public String generatePDF(PrintGeneralInvoiceBean objGeneralInvoiceBean, String path);

	public GeneralInvoiceBean fetchDetailList(String sBlno);

	public List<GeneralInvoiceBean> getCustomerListByVoyage(String voyageCode);

	public String getSailingDate(String sVoyageCode, String sPol, String sCustomer);

	public String getSailingDateByBl(String bl);

	public String checkPayerForIndiaBankDetails(String invoice);

	public String checkPayerForIndiaBankDetailsPreview(String invoice);

	public boolean toVerify(GeneralInvoiceBean objGeneralInvoiceBean);

	public GeneralInvoiceBean checkblalreadyexist(String sBlno);

	public GeneralInvoiceResultBean getVatAccountGeneralInvoice(GeneralInvoiceBean objGeneralInvoiceBean);

	public List<GeneralInvoiceBean> MiscInvoicelist(int limit, int offset, String formCode, String userId) throws Exception;

	public PrintGeneralInvoiceBean MiscInvoiceForView(String invoiceNo);

	public GeneralInvoiceBean editMiscInvoice(String generalInvoiceNo);

	public boolean updateMiscInvoice(GeneralInvoiceBean objGeneralInvoiceBean) throws Exception;

	public String checkMISCPayerForIndiaBankDetails(String invoice);

	public BillOfLaddingBean printBLGI(String invoice, String billtype) throws Exception;

	public BillOfLaddingBean printBLGIPreview(String invoice, String billtype) throws Exception;

	public List<GeneralInvoiceBean> searchInvoiceDtl(GeneralInvoiceBean invoiceBean, String userId);

	List<GeneralInvoiceBean> getInvoiceReport(GeneralInvoiceBean invoiceBean);

	public List<GeneralInvoiceBean> getpayerList() throws Exception;

	public String generategeneralinvoicePDF(PrintGeneralInvoiceBean objGeneralInvoiceBean, String path, boolean chkvoyage);

	public String generategeneralinvoiceHAPPDF(PrintGeneralInvoiceBean objGeneralInvoiceBean, String path, boolean chkvoyage);

	public GeneralInvoiceResultBean saveAutoGeneralInvoice(GeneralInvoiceBean objGeneralInvoiceBean, String userId, String mode);

	public GeneralInvoiceResultBean saveAutoGIFinal(GeneralInvoiceBean objGeneralInvoiceBean, String userId, String mode);

	public String generatedcontainerdoc1(String path, String path2, PrintGeneralInvoiceBean objGeneralInvoiceBean, List contr_slotmsg_list);

	public GeneralInvoiceBean getDFBlList(String voyageCode, String customer, String subslot);

	public GeneralInvoiceBean getDFBlListByInvoiceNo(String invoiceNo);

	public GeneralInvoiceBean getSelectedDFBlListByInvoiceNo(String invoiceNo);

	public GeneralInvoiceResultBean allocateDfBL(GeneralInvoiceBean objGeneralInvoiceBean);

	public List<GeneralInvoiceBean> getVesselListFilter(String companyCode);

	public List<GeneralInvoiceBean> getAccountHeadListFilter();

	public boolean checkMalaysianService(String serviceCode, String userId) throws Exception;

	public boolean checkCCGService(String invoiceCode) throws Exception;
	
	public boolean sigiService(String invoiceCode) throws Exception;


	public boolean checkCCGServiceDraft(String invoiceCode) throws Exception;

	/** Issuer profile of the invoice, or null if it cannot be resolved; draft reads generalinvoice_hdr_draft. */
	public InvoiceIssuerProfile getGeneralInvoiceIssuerProfile(String invoiceNo, boolean draft);

	//public String generategeneralinvoicePDFNew(PrintGeneralInvoiceBean objGeneralInvoiceBean, String path, boolean chkvoyage);

	public boolean checkHAPGroupInvoice(String invoiceCode) throws Exception;

	String getWorkOrderNo(String blNo);

	public List<GeneralInvoiceBean> getGeneralInvoiceDraftList();

	public List<GeneralInvoiceBean> getdraftfilterlist(String type);

	public GeneralInvoiceBean getdraftView(String draftno);

	public GeneralInvoiceResultBean saveDraft(GeneralInvoiceBean objBean);

	public List<GeneralInvoiceBean> getMloListNew(String sCustomerCode, String sPol);

	public String getMaerskGroupInvoiceNo(String debitNoteNo);

	public GeneralInvoiceResultBean submitEInvoice(String invoiceNo);

	public GeneralInvoiceResultBean cancelInvoice(String uuid);

	public GeneralInvoiceResultBean submitinvoiceProd(String invoiceNo);

	public GeneralInvoiceResultBean cancelInvoiceProd(String uuid);


}
