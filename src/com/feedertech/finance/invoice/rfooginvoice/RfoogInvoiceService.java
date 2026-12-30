package com.feedertech.finance.invoice.rfooginvoice;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface RfoogInvoiceService {
	public List<RfoogInvoiceBean> getPendingInvoiceList(RfoogInvoiceBean bean);
	public RfoogInvoiceBean getStackData(RfoogInvoiceBean stackusageId) throws Exception;
	public List<RfoogInvoiceBean> getGeneralInvoiceList(int limit, int offset, String formCode, String userId) throws Exception;
	RfoogInvoiceResultBean add(RfoogInvoiceBean MiscChargesBean, String userId)  throws CustomException ;
	public PrintRfOOGInvoiceBean getRFOOGInvoiceDtl(String invoiceNo) ;
	public String checkPayerForIndiaBankDetails(String invoice) ;
}
