package com.feedertech.finance.invoice.invoiceForOwner;

import java.util.List;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.util.CustomException;



public interface InvoiceForOwnerDAO {
	
	public List<InvoiceForOwner> getInvoiceList(int limit, int offset, String formCode, String userId) throws CustomException;
	
	public boolean saveInvoiceForOwner(InvoiceForOwner objInvoiceForOwnerBean) throws Exception;
	
	public PrintInvoiceForOwnerBean getInvoiceForView(String invoiceNo);

	public BunkerRateEmployeeBean getUserMail(String userId);

	public String getPayerMail(String userId);
}