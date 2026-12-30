package com.feedertech.finance.tax.einvoice;

import com.feedertech.common.util.CustomException;

public interface EInvoiceService {

	/** Documents of the period with what is missing on each. */
	EInvoiceResultBean getDocuments(EInvoiceBean objEInvoiceBean) throws CustomException;

	/** Fills the e-invoice template and returns the generated file name. */
	String exportExcel(String sFilePath, EInvoiceBean objEInvoiceBean) throws CustomException;
}
