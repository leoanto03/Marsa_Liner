package com.feedertech.finance.invoice;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceServiceTAX;
import com.feedertech.operations.documentation.BillOfLaddingBean;
import com.feedertech.reports.finance.trialbalance.TrialBalanceBean;

public interface InvoiceDAO {

	public int insertMailSentDetails(String invoiceValue, String userId, String attachment, String fromEmail, String toEmail) throws Exception;

	public void updateMailSentDetails(int seq) throws Exception;
	
	public void updateMailSentErrorDetails(int seq,String msg) throws Exception;

	public List<InvoiceBean> getInvoiceList(int limit, int offset, String userId) throws CustomException;

	public boolean ssiinvoice(String invoice) throws Exception;

	public Invoice printInvoice(String invoiceNo, String compLoc, String selectedDropDown) throws CustomException;

	public InvoiceIssuerProfile getInvoiceIssuerProfile(String invoiceNo) throws CustomException;

	public InvoiceIssuerProfile getDraftInvoiceIssuerProfile(String invoiceNo) throws CustomException;

	public String getInvoiceCreatorEmail(String invoiceNo) throws CustomException;

	public boolean isInvoiceCreatorSpecialBankUser(String invoiceNo) throws CustomException;
	
	public Invoice printInvoicePreview(String invoiceNo, String compLoc, String selectedDropDown) throws CustomException;
	
	public Invoice printInvoice2(String invoiceNo, String compLoc) throws CustomException;

	public Invoice printInvoiceNew(String invoiceNo, String compLoc) throws CustomException;

	public List<Invoice> printInvoiceList(String invoiceNo, String selectedDropDown) throws CustomException;
	
	public List<Invoice> printInvoiceListPreview(String invoiceNo, String selectedDropDown) throws CustomException;

	public List<Invoice> printInvoiceListNew(String invoiceNo) throws CustomException;;

	public List<SlotMessageDtlBean> slotmessagedtlList(Invoice invoice, List<Invoice> searchList) throws CustomException;
	
	public List<SlotMessageDtlBean> slotmessagedtlListPreview(Invoice invoice, List<Invoice> searchList) throws CustomException;


	public BillOfLadingBean viewBL(Invoice invoice, String billtype) throws CustomException;
	
	public List<BillOfLaddingBean> printBL(Invoice invoice, String billtype) throws CustomException;

    public BillOfLadingBean viewBLPreview(Invoice invoice, String billtype) throws CustomException;
	
	public BillOfLaddingBean printBLPreview(Invoice invoice, String billtype) throws CustomException;
	
	public InvoiceBean getVessel();

	public InvoiceBean getVoyage(String vesselid);

	public String getUserPayerId(String userId, String selection) throws CustomException;

	public ArrayList fetchInvoicedetails(String invoiceNo);

	public InvoiceBean getVoyageService(String voyageNo);

	public InvoiceBean getPort(String voyageNo);

	public InvoiceBean getMlo(String voyageNo, String port, String slot);

	public InvoiceBean getSlot(String voyageNo, String port);

	public InvoiceBean getBlno(String voyageNo, String port, String slot, String mlo);

	public Invoice getEdiData(String InvoiceNumber);

	public List changeBlgetPort(String blNo);

	public InvoiceBean changeBlNogetPort(String blNo);

	public List changeQuoNo(String quotationNo, String blNo, String slot);

	public InvoiceBean getCompany();

	public InvoiceResultBean getTableHeading();

	public List getTableValue(String quotationNo, String blno, String pol, String pod);

	public void saveInvoice(InvoiceBean objInvoiceBean, double grandTotal, String userId);

	public boolean checkBL(String blno);

	public void saveInvoice1(InvoiceBean invoiceList, InvoiceBean objInvoiceBean);

	public String invoiceNo(String companyName, String year);

	public void insertSlotMsg(InvoiceBean objInvoiceBean);

	public List<InvoiceBean> getVesselList() throws Exception;

	public List<InvoiceBean> searchInvoiceDtl(InvoiceBean invoiceBean) throws Exception;

	public List<InvoiceBean> getCustomerList() throws Exception;

	public String getattachedformat(String invoice) throws CustomException;

	public String getUserMailId(String userId, String selection) throws CustomException;

	public List<InvoiceServiceTAX> printInvoicetaxList(String invoiceNo);

	public ArrayList getslotmsghdr(String voyage, String agent, String mloid, ArrayList searchList);

	public boolean checkbLRelated_payer(String payerid);

	public List<SlotMessageDtlBean> getslotmsghdr(String voyage, String customer, List<Invoice> searchList);

	public InvoiceResultBean delete(String invoiceNo);
	
	public boolean reverse(String invoiceNo);

	public Invoice getBippleEDI(String InvoiceNumber);

	public String checkPayerForIndiaBankDetails(String invoice);
	
	public String getPaymentCountry(String invoice);
	
	public String checkPayerForIndiaBankDetailsPreview(String invoice);
	
	public List<InvoiceBean> getInvoiceSendList(InvoiceBean bean);

	public List<InvoiceBean> getpayerList()throws CustomException;
	
	public Invoice viewReverseInvoice(String invoiceNo, String compLoc) throws CustomException;

	public List<Invoice> printInvoiceReverse(String invoiceNo) throws CustomException;

	public boolean checkBLRelatedWithPayerCode(String payerId);
	
	public List<Invoice> getCustomerInvoiceList(String cusAccCode, String invoiceNo) throws CustomException ;
	
	public List<TrialBalanceBean> getInvoiceReportList(InvoiceBean trialBalanceBean);

	public List<InvoiceBean> searchInvoiceDtl685(InvoiceBean invoiceBean) throws Exception;

	List<BillOfLadingBean> viewBLMultipleBL(Invoice invoice, String billtype) throws CustomException;
	
	public CostalInvoicelBean costalwebservice();
	
	public List<CostalInvoicelBean> getCostalLinkCustomer();
}
