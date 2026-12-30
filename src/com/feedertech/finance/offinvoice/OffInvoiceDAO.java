package com.feedertech.finance.offinvoice;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.BillOfLadingBean;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.InvoiceBean;
import com.feedertech.finance.invoice.InvoiceResultBean;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceServiceTAX;

public interface OffInvoiceDAO {

	public List<InvoiceBean> getInvoiceList(int limit, int offset) throws CustomException;

	public Invoice printInvoice(String invoiceNo, String compLoc) throws CustomException;

	public Invoice printInvoiceNew(String invoiceNo, String compLoc) throws CustomException;

	public List<Invoice> printInvoiceList(String invoiceNo) throws CustomException;

	public List<Invoice> printInvoiceListNew(String invoiceNo) throws CustomException;

	public List<SlotMessageDtlBean> slotmessagedtlList(Invoice invoice, List<Invoice> searchList) throws CustomException;

	public BillOfLadingBean viewBL(Invoice invoice, String billtype) throws CustomException;

	public InvoiceBean getVessel();

	public InvoiceBean getVoyage(String vesselid);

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

	public Invoice delete(String invoiceNo);

	public Invoice getBippleEDI(String InvoiceNumber);

	public String checkPayerForIndiaBankDetails(String invoice);

	public String check_payer_For_India_Bank_Details(String invoiceNo);

	List<Invoice> getMissingContainerList(String invoiceNo) throws CustomException;
}
