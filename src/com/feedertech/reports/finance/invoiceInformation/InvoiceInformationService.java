package com.feedertech.reports.finance.invoiceInformation;


public interface InvoiceInformationService {
	
	InvoiceInformationResultBean getValues(String value,String type) throws Exception;

	InvoiceInformationResultBean getList(InvoiceInformation invoiceInformation) throws Exception;
	
}