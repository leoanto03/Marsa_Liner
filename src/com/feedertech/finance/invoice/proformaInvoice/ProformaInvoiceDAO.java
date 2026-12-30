package com.feedertech.finance.invoice.proformaInvoice;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.InvoiceIssuerProfile;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceServiceTAX;
import com.feedertech.operations.documentation.BillOfLaddingBean;
import com.feedertech.reports.finance.trialbalance.TrialBalanceBean;

public interface ProformaInvoiceDAO {

	public int insertMailSentDetails(String invoiceValue, String userId, String attachment, String fromEmail, String toEmail) throws Exception;

	public void updateMailSentDetails(int seq) throws Exception;
	
	public void updateMailSentErrorDetails(int seq,String msg) throws Exception;

	public List<ProformaInvoiceBean> getInvoiceList(int limit, int offset, String userId) throws CustomException;
	
	public List<ProformaInvoiceBean> defaultlist() throws CustomException;
	
	public List<ProformaInvoiceBean> deactivatedlist() throws CustomException;

	public List<ProformaInvoiceBean> deletedlist() throws CustomException;


	public List<ProformaInvoiceBean> getInvoiceGenerateList(int limit, int offset, String userId) throws CustomException;


	public ProformaInvoice printInvoice(String invoiceNo, String compLoc, String selectedDropDown) throws CustomException;
	
	public ProformaInvoice printInvoicePreview(String invoiceNo, String compLoc, String selectedDropDown) throws CustomException;
	
	public ProformaInvoice printInvoice2(String invoiceNo, String compLoc) throws CustomException;

	public ProformaInvoice printInvoiceNew(String invoiceNo, String compLoc) throws CustomException;

	public List<ProformaInvoice> printInvoiceList(String invoiceNo, String selectedDropDown) throws CustomException;
	
	public List<ProformaInvoice> printInvoiceListPreview(String invoiceNo, String selectedDropDown) throws CustomException;

	public List<ProformaInvoice> printInvoiceListNew(String invoiceNo) throws CustomException;;

	public List<SlotMessageDtlBean> slotmessagedtlList(ProformaInvoice invoice, List<ProformaInvoice> searchList) throws CustomException;
	
	public List<SlotMessageDtlBean> slotmessagedtlListPreview(ProformaInvoice invoice, List<ProformaInvoice> searchList) throws CustomException;


	public ProformaBillOfLadingBean viewBL(ProformaInvoice invoice, String billtype) throws CustomException;
	
	public BillOfLaddingBean printBL(ProformaInvoice invoice, String billtype) throws CustomException;

    public ProformaBillOfLadingBean viewBLPreview(ProformaInvoice invoice, String billtype) throws CustomException;
	
	public BillOfLaddingBean printBLPreview(ProformaInvoice invoice, String billtype) throws CustomException;
	
	public ProformaInvoiceBean getVessel();

	public ProformaInvoiceBean getVoyage(String vesselid);

	public String getUserPayerId(String userId, String selection) throws CustomException;

	public ArrayList fetchInvoicedetails(String invoiceNo);

	public ProformaInvoiceBean getVoyageService(String voyageNo);

	public ProformaInvoiceBean getPort(String voyageNo);

	public ProformaInvoiceBean getMlo(String voyageNo, String port, String slot);

	public ProformaInvoiceBean getSlot(String voyageNo, String port);

	public ProformaInvoiceBean getBlno(String voyageNo, String port, String slot, String mlo);

	public ProformaInvoice getEdiData(String InvoiceNumber);

	public List changeBlgetPort(String blNo);

	public ProformaInvoiceBean changeBlNogetPort(String blNo);

	public List changeQuoNo(String quotationNo, String blNo, String slot);

	public ProformaInvoiceBean getCompany();

	public ProformaInvoiceResultBean getTableHeading();

	public List getTableValue(String quotationNo, String blno, String pol, String pod);

	public void saveInvoice(ProformaInvoiceBean objInvoiceBean, double grandTotal, String userId);

	public boolean checkBL(String blno);

	public void saveInvoice1(ProformaInvoiceBean invoiceList, ProformaInvoiceBean objInvoiceBean);

	public String invoiceNo(String companyName, String year);


	public List<ProformaInvoiceBean> getVesselList() throws Exception;

	public List<ProformaInvoiceBean> searchInvoiceDtl(ProformaInvoiceBean invoiceBean) throws Exception;

	public List<ProformaInvoiceBean> getCustomerList() throws Exception;

	public String getattachedformat(String invoice) throws CustomException;

	public String getUserMailId(String invoiceNo, String selection) throws CustomException;

	public List<InvoiceServiceTAX> printInvoicetaxList(String invoiceNo);

	public ArrayList getslotmsghdr(String voyage, String agent, String mloid, ArrayList searchList);

	public boolean checkbLRelated_payer(String payerid);

	public List<SlotMessageDtlBean> getslotmsghdr(String voyage, String customer, List<ProformaInvoice> searchList);

	public ProformaInvoice delete(ProformaInvoiceBean objBean);
	
	public boolean reverse(String invoiceNo);

	public ProformaInvoice getBippleEDI(String InvoiceNumber);

	public String checkPayerForIndiaBankDetails(String invoice);

	public InvoiceIssuerProfile getProformaIssuerProfile(String invoiceNo) throws CustomException;

	public String getInvoiceCreatorEmail(String invoiceNo) throws CustomException;
	
	public String checkPayerForIndiaBankDetailsPreview(String invoice);
	
	public List<ProformaInvoiceBean> getInvoiceSendList(ProformaInvoiceBean bean);

	public List<ProformaInvoiceBean> getpayerList()throws CustomException;
	
	public ProformaInvoice viewReverseInvoice(String invoiceNo, String compLoc) throws CustomException;

	public List<ProformaInvoice> printInvoiceReverse(String invoiceNo) throws CustomException;

	public boolean checkBLRelatedWithPayerCode(String payerId);
	
	public List<ProformaInvoice> getCustomerInvoiceList(String cusAccCode, String invoiceNo) throws CustomException ;
	
	public List<TrialBalanceBean> getInvoiceReportList(ProformaInvoiceBean trialBalanceBean);
	
	public String getBookingId(String invoice);
	


}
