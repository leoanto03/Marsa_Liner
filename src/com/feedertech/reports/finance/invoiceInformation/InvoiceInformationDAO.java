package com.feedertech.reports.finance.invoiceInformation;

import com.feedertech.common.util.CustomException;


public interface InvoiceInformationDAO {
	
	public InvoiceInformationResultBean getValues(String value,String type) throws CustomException;
	
	public InvoiceInformationResultBean getList(InvoiceInformation invoiceInformation) throws CustomException;
	
}