package com.feedertech.finance.invoice.proformaInvoiceAmount;

import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerationList;

public interface ProformaInvoiceAmountDAO {

	public ProformaInvoiceGenerationList showListOfInvoice(ProformaInvoiceGenerationList generateList, String userId,
			String submitVoyageId, String submitVessel, String comanycode, String string);

}
