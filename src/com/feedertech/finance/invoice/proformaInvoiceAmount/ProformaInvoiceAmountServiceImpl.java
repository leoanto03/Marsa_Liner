package com.feedertech.finance.invoice.proformaInvoiceAmount;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerationList;

@Service
public class ProformaInvoiceAmountServiceImpl implements ProformaInvoiceAmountService {

	@Autowired
	ProformaInvoiceAmountDAO proformaInvoiceAmountDAO;

	@Override
	public ProformaInvoiceGenerationList showListOfInvoice(ProformaInvoiceGenerationList generateList, String userId,
			String submitVoyageId, String submitVessel, String comanycode, String mode) {

		return proformaInvoiceAmountDAO.showListOfInvoice(generateList, userId, submitVoyageId, submitVessel,comanycode, mode);
	}

}
