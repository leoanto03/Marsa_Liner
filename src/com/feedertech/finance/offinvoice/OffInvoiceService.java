package com.feedertech.finance.offinvoice;

import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.BillOfLadingBean;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.InvoiceBean;
import com.feedertech.finance.invoice.InvoiceResultBean;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;

public interface OffInvoiceService {

	public List<InvoiceBean> getInvoiceList(int limit, int offset) throws Exception;

	public Invoice printInvoice(String invoiceNo, String compLoc) throws Exception;

	public Invoice printInvoiceNew(String invoiceNo, String compLoc) throws Exception;

	public BillOfLadingBean viewBL(Invoice invoice, String billtype) throws Exception;

	public List<SlotMessageDtlBean> slotmessageList(Invoice invoice, List<Invoice> searchList) throws Exception;

	public List<Invoice> printInvoiceList(String invoiceNo) throws Exception;

	public List<Invoice> printInvoiceListNew(String invoiceNo) throws Exception;

	public InvoiceBean getVessel();

	public InvoiceBean getVoyage(String vesselid);

	public InvoiceBean getVoyageService(String voyageNo);

	public InvoiceBean getPort(String voyageNo);

	public InvoiceBean getMlo(String voyageNo, String port, String slot);

	public InvoiceBean getSlot(String voyageNo, String port);

	public InvoiceBean getBlno(String voyageNo, String port, String slot, String mlo);

	public List changeBlgetPort(String voyageNo);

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

	public String getattachedformat(String invoice) throws Exception;

	public String getUserMailId(String userId, String selection) throws Exception;

	public void mailSend(Email email, String path) throws Exception;

	public void GeneratedHTMLFormat(String invoice, String compLoc);

	public void GeneratedEDIformat(String invoice, String path);

	void sendMailPDF(String invoiceValue, String compLoc, String selectedDropDown) throws Exception;

	public Invoice delete(String invoiceNo) throws Exception;

	public String checkPayerForIndiaBankDetails(String invoice);

	List<Invoice> getMissingContainerList(String invoiceNo) throws CustomException;

}
