package com.feedertech.finance.invoice.pcsinvoicegenerate;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationList;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationValue;
@Transactional
@Service
public interface PcsInvoiceGenerateService {

	ArrayList showInvoiceList(InvoiceGenerationValue viewlist,String mode) throws CustomException;

	String getcompcodebyVoyage(String submitVoyageId) throws CustomException;

	ArrayList showListOfInvoices(InvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list,String mode) throws CustomException;

	
}
