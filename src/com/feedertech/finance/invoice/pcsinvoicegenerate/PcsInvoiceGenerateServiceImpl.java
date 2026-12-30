package com.feedertech.finance.invoice.pcsinvoicegenerate;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationList;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationValue;
@Transactional
@Service
public class PcsInvoiceGenerateServiceImpl implements PcsInvoiceGenerateService {

	@Autowired
	PcsInvoiceGenerateDAO invoiceGenerateDAO;

	@Override
	public ArrayList showInvoiceList(InvoiceGenerationValue viewlist,String mode) throws CustomException {

		return invoiceGenerateDAO.showInvoiceList(viewlist,mode);
	}

	@Override
	public String getcompcodebyVoyage(String submitVoyageId) throws CustomException {
		return invoiceGenerateDAO.getcompcodebyVoyage(submitVoyageId);
	}
	
	@Override
	public ArrayList showListOfInvoices(InvoiceGenerationList generateList, String userId, String submitVoyageId, String submitVesselName, String company, List list,String mode) throws CustomException {
		return invoiceGenerateDAO.showListOfInvoices(generateList, userId, submitVoyageId, submitVesselName, company, list,mode);
	}
	
	
	
}
