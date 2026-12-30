package com.feedertech.finance.invoice.pcsinvoicegenerate;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationList;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationValue;

public interface PcsInvoiceGenerateDAO {

	public ArrayList showInvoiceList(InvoiceGenerationValue viewlist,String mode) throws CustomException;
	
	public String getcompcodebyVoyage(String submitVoyageId) throws CustomException;

	public ArrayList showListOfInvoices(InvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list,String mode) throws CustomException;

}
