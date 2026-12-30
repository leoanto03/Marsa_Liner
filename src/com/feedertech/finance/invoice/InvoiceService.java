package com.feedertech.finance.invoice;

import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.operations.documentation.BillOfLaddingBean;

public interface InvoiceService {

	public List<InvoiceBean> getInvoiceList(int limit, int offset, String userId) throws Exception;

	public Invoice printInvoice(String invoiceNo, String compLoc, String selectedDropDown) throws Exception;

	public InvoiceIssuerProfile getInvoiceIssuerProfile(String invoiceNo) throws Exception;

	public InvoiceIssuerProfile getDraftInvoiceIssuerProfile(String invoiceNo) throws Exception;

	public String getInvoiceCreatorEmail(String invoiceNo) throws Exception;

	public boolean isInvoiceCreatorSpecialBankUser(String invoiceNo) throws Exception;
	
	public Invoice printInvoicePreview(String invoiceNo, String compLoc, String selectedDropDown) throws Exception;

	public boolean ssiinvoice(String invoice) throws Exception;

	
	public Invoice printInvoice2(String invoiceNo, String compLoc) throws Exception;

	public Invoice printInvoiceNew(String invoiceNo, String compLoc) throws Exception;

	public BillOfLadingBean viewBL(Invoice invoice, String billtype) throws Exception;
	
	public List<BillOfLaddingBean> printBL(Invoice invoice, String billtype) throws Exception;
	
    public BillOfLadingBean viewBLPreview(Invoice invoice, String billtype) throws Exception;
	
	public BillOfLaddingBean printBLPreview(Invoice invoice, String billtype) throws Exception;

	public List<SlotMessageDtlBean> slotmessageList(Invoice invoice, List<Invoice> searchList) throws Exception;
	
	public List<SlotMessageDtlBean> slotmessageListPreview(Invoice invoice, List<Invoice> searchList) throws Exception;


	public List<Invoice> printInvoiceList(String invoiceNo, String selectedDropDown) throws Exception;
	
	public List<Invoice> printInvoiceListPreview(String invoiceNo, String selectedDropDown) throws Exception;

	public List<Invoice> printInvoiceListNew(String invoiceNo) throws Exception;

	public void sendmail(Email email, int seq, String path);

	public InvoiceBean getVessel();

	public InvoiceBean getVoyage(String vesselid);

	public InvoiceBean getVoyageService(String voyageNo);

	public InvoiceBean getPort(String voyageNo);

	public InvoiceBean getMlo(String voyageNo, String port, String slot);

	public InvoiceBean getSlot(String voyageNo, String port);

	public InvoiceBean getBlno(String voyageNo, String port, String slot, String mlo);

	public List changeBlgetPort(String voyageNo);

	public String getUserPayerId(String userId, String selection) throws CustomException;

	public InvoiceBean changeBlNogetPort(String blNo);

	public List changeQuoNo(String quotationNo, String blno, String slot);

	public InvoiceBean getCompany();

	public InvoiceResultBean getTableHeading();

	public List getTableValue(String quotationNo, String blno, String pol, String pod);

	public void saveInvoice(InvoiceBean objInvoiceBean, double grandTotal, String userId);

	public boolean checkBL(String blNo);

	public void saveInvoice1(InvoiceBean invoiceList, InvoiceBean objInvoiceBean);

	public String invoiceNo(String companyName, String year);

	public void insertSlotMsg(InvoiceBean objInvoiceBean);

	public List<InvoiceBean> getVesselList() throws Exception;

	public List<InvoiceBean> searchInvoiceDtl(InvoiceBean invoiceBean) throws Exception;

	public List<InvoiceBean> getCustomerList() throws Exception;
	
	public List<InvoiceBean> getpayerList()throws Exception;

	public String getattachedformat(String invoice) throws Exception;

	public String getUserMailId(String userId, String selection) throws Exception;

	public void mailSend(Email email, String path) throws Exception;

//	public void GeneratedHTMLFormat(String invoice, String compLoc, String selectedDropDown, Email email, int seq);

	public void GeneratedHTMLFormat(String invoice, String compLoc, String selectedDropDown, Email email, int seq) throws Exception;

	public void GeneratedEDIformat(String invoice, String path);

	void sendMailPDF(String invoiceValue, String compLoc, String selectedDropDown, Email email, int seq) throws Exception;

	String writePrintInvoicePdf(String invoiceValue, String compLoc, String selectedDropDown, String html);

	public int insertMailSentDetails(String invoiceValue, String userId, String attachment, String fromEmail, String toEmail) throws Exception;

	public void updateMailSentDetails(int seq) throws Exception;
	
	public void updateMailSentErrorDetails(int seq,String msg) throws Exception;

	public InvoiceResultBean delete(String invoiceNo) throws Exception;
	
	public boolean reverse(String invoiceNo) throws Exception;

	public String checkPayerForIndiaBankDetails(String invoice);
	
	public String getPaymentCountry(String invoice);
	
	public String checkPayerForIndiaBankDetailsPreview(String invoice);

	public String GeneratedinvoiceEDIformat(String invnumber) throws Exception;

	public List<InvoiceBean> getInvoiceSendList(InvoiceBean bean);
	
	public Invoice viewReverseInvoice(String invoiceNo, String compLoc) throws Exception;
	
	public List<Invoice> printInvoiceReverse(String invoiceNo) throws Exception;

	public String generateInvoicEdiTextDocument(InvoiceResultBean resultBean, String path);
	
	public  String generateInvoicDINEdiTextDocument(InvoiceResultBean resultBean, String path);
	
	public String generateInvoicEdiTextDocumentDyn(InvoiceResultBean resultBean, String path, String pType);
	
	public List<Invoice> getCustomerInvoiceList(String cusAccCode, String invoiceNo) throws CustomException ;

	public boolean exportExcel(String sFilePath, InvoiceBean trialBalanceBean) throws Exception;

	public boolean exportExcel685(String sFilePath, InvoiceBean trialBalanceBean) throws Exception;

	public CostalInvoicelBean costalwebservice();
	
	public List<CostalInvoicelBean> getCostalLinkCustomer();
	
}
