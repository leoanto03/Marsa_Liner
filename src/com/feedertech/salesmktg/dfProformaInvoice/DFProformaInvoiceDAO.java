package com.feedertech.salesmktg.dfProformaInvoice;

import java.util.List;

import com.feedertech.common.util.CustomException;
public interface DFProformaInvoiceDAO {
	
	public List<DFProformaInvoiceBean> getBookingID();
	
	public List<DFProformaInvoiceBean> getDfProformaInvoiceList(int limit, int offset, String userId) throws CustomException;

	
	public List<DFProformaInvoiceBean> getBookingIDValue(String bookReqId);
	
	public Double getBookingIDValueQuotation(String quotationNumber);
	
	public List<DFProformaInvoiceBean> getCurrency();
	
	public List<DFProformaInvoiceBean> getQuotation(String sector, String payer, String customer);
	
	public List<DFProformaInvoiceBean> getExchangeRates(String currencyCode);
	
	public List<DFProformaInvoiceBean> getMloMaster(String customer, String sPol);
	
	public DFProformaInvoiceResultBean saveProformaInvoice(DFProformaInvoiceBean objProformaInvoiceBean, String userId, String mode) throws Exception;

	public List<DFProformaInvoiceBean> searchInvoiceDtl(DFProformaInvoiceBean invoiceBean, String userId);
	
	public List<DFProformaInvoiceBean> getInvoiceReport(DFProformaInvoiceBean invoiceBean);
	
	public String claimIdCheck(String quotation);
	
	public void insertFiles(String invoiceNo, String  filename,String  path) ;
	
	public String checkPayerForIndiaBankDetails(String invoice);
	
	public DFProformaInvoiceBean getDFInvoiceForView(String invoiceNo);
	
	public boolean checkCCGService(String invoiceCode) throws Exception;
	
	public DFProformaInvoiceBean getDfProformaInvoiceView(String invoiceNo);
	
	public DFProformaInvoiceResultBean getVatAccountGeneralInvoice(DFProformaInvoiceBean objGeneralInvoiceBean);
}
