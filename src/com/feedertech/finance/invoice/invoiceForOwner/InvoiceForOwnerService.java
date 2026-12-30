package com.feedertech.finance.invoice.invoiceForOwner;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;



public interface InvoiceForOwnerService {
	
	public List<InvoiceForOwner> getInvoiceList(int limit, int offset, String formCode, String userId) throws Exception;
	
	public boolean saveInvoiceForOwner(InvoiceForOwner objInvoiceForOwnerBean) throws Exception;
	
	public PrintInvoiceForOwnerBean getInvoiceForView(String invoiceNo);

	public BunkerRateEmployeeBean getUserMail(String userId);

	public String getPayerMail(String payerId);

	public String generatePDF(Email email, PrintInvoiceForOwnerBean objGeneralInvoiceBean, HttpServletRequest request, HttpServletResponse response, String path);

}