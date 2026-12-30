package com.feedertech.finance.invoice.proformaInvoice;

import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.InvoiceIssuerProfile;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.operations.documentation.BillOfLaddingBean;

public interface ProformaInvoiceService {
	
	public List<ProformaInvoiceBean> defaultlist() throws Exception;
	public List<ProformaInvoiceBean> deactivatedlist() throws Exception;
	public List<ProformaInvoiceBean> deletedlist() throws Exception;


	public List<ProformaInvoiceBean> getInvoiceList(int limit, int offset, String userId) throws Exception;
	
	public List<ProformaInvoiceBean> getInvoiceGenerateList(int limit, int offset, String userId) throws Exception;


	public ProformaInvoice printInvoice(String invoiceNo, String compLoc, String selectedDropDown) throws Exception;
	
	public ProformaInvoice printInvoicePreview(String invoiceNo, String compLoc, String selectedDropDown) throws Exception;

	
	public ProformaInvoice printInvoice2(String invoiceNo, String compLoc) throws Exception;

	public ProformaInvoice printInvoiceNew(String invoiceNo, String compLoc) throws Exception;

	public ProformaBillOfLadingBean viewBL(ProformaInvoice invoice, String billtype) throws Exception;
	
	public BillOfLaddingBean printBL(ProformaInvoice invoice, String billtype) throws Exception;
	
    public ProformaBillOfLadingBean viewBLPreview(ProformaInvoice invoice, String billtype) throws Exception;
	
	public BillOfLaddingBean printBLPreview(ProformaInvoice invoice, String billtype) throws Exception;

	public List<SlotMessageDtlBean> slotmessageList(ProformaInvoice invoice, List<ProformaInvoice> searchList) throws Exception;
	
	public List<SlotMessageDtlBean> slotmessageListPreview(ProformaInvoice invoice, List<ProformaInvoice> searchList) throws Exception;


	public List<ProformaInvoice> printInvoiceList(String invoiceNo, String selectedDropDown) throws Exception;
	
	public List<ProformaInvoice> printInvoiceListPreview(String invoiceNo, String selectedDropDown) throws Exception;

	public List<ProformaInvoice> printInvoiceListNew(String invoiceNo) throws Exception;

	public void sendmail(Email email, int seq, String path);

	public ProformaInvoiceBean getVessel();

	public ProformaInvoiceBean getVoyage(String vesselid);

	public ProformaInvoiceBean getVoyageService(String voyageNo);

	public ProformaInvoiceBean getPort(String voyageNo);

	public ProformaInvoiceBean getMlo(String voyageNo, String port, String slot);

	public ProformaInvoiceBean getSlot(String voyageNo, String port);

	public ProformaInvoiceBean getBlno(String voyageNo, String port, String slot, String mlo);

	public List changeBlgetPort(String voyageNo);

	public String getUserPayerId(String userId, String selection) throws CustomException;

	public ProformaInvoiceBean changeBlNogetPort(String blNo);

	public List changeQuoNo(String quotationNo, String blno, String slot);

	public ProformaInvoiceBean getCompany();

	public ProformaInvoiceResultBean getTableHeading();

	public List getTableValue(String quotationNo, String blno, String pol, String pod);

	public void saveInvoice(ProformaInvoiceBean objInvoiceBean, double grandTotal, String userId);

	public boolean checkBL(String blNo);

	public void saveInvoice1(ProformaInvoiceBean invoiceList, ProformaInvoiceBean objInvoiceBean);

	public String invoiceNo(String companyName, String year);


	public List<ProformaInvoiceBean> getVesselList() throws Exception;

	public List<ProformaInvoiceBean> searchInvoiceDtl(ProformaInvoiceBean invoiceBean) throws Exception;

	public List<ProformaInvoiceBean> getCustomerList() throws Exception;
	
	public List<ProformaInvoiceBean> getpayerList()throws Exception;

	public String getattachedformat(String invoice) throws Exception;

	public String getUserMailId(String userId, String selection) throws Exception;

	public void mailSend(Email email, String path) throws Exception;

//	public void GeneratedHTMLFormat(String invoice, String compLoc, String selectedDropDown, Email email, int seq);

	public void GeneratedHTMLFormat(String invoice, String compLoc, String selectedDropDown, Email email, int seq) throws Exception;

	public void GeneratedEDIformat(String invoice, String path);

	void sendMailPDF(String invoiceValue, String compLoc, String selectedDropDown, Email email, int seq) throws Exception;

	public int insertMailSentDetails(String invoiceValue, String userId, String attachment, String fromEmail, String toEmail) throws Exception;

	public void updateMailSentDetails(int seq) throws Exception;
	
	public void updateMailSentErrorDetails(int seq,String msg) throws Exception;

	public ProformaInvoice delete(ProformaInvoiceBean objBean) throws Exception;
	
	public boolean reverse(String invoiceNo) throws Exception;

	public String checkPayerForIndiaBankDetails(String invoice);

	public InvoiceIssuerProfile getProformaIssuerProfile(String invoiceNo) throws Exception;

	public String getInvoiceCreatorEmail(String invoiceNo) throws Exception;
	
	public String checkPayerForIndiaBankDetailsPreview(String invoice);

	public String GeneratedinvoiceEDIformat(String invnumber) throws Exception;

	public List<ProformaInvoiceBean> getInvoiceSendList(ProformaInvoiceBean bean);
	
	public ProformaInvoice viewReverseInvoice(String invoiceNo, String compLoc) throws Exception;
	
	public List<ProformaInvoice> printInvoiceReverse(String invoiceNo) throws Exception;

	public String generateInvoicEdiTextDocument(ProformaInvoiceResultBean resultBean, String path);
	
	public  String generateInvoicDINEdiTextDocument(ProformaInvoiceResultBean resultBean, String path);
	
	public List<ProformaInvoice> getCustomerInvoiceList(String cusAccCode, String invoiceNo) throws CustomException ;

	public boolean exportExcel(String sFilePath, ProformaInvoiceBean trialBalanceBean) throws Exception;
	
	public String getBookingId(String invoice);



	
}
