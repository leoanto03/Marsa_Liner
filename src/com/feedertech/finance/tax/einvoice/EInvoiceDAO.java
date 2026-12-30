package com.feedertech.finance.tax.einvoice;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface EInvoiceDAO {

	/** Freight invoices, general invoices and approved credit notes of the period. */
	List<EInvoiceLineBean> getReceivableLines(EInvoiceBean objEInvoiceBean) throws CustomException;

	/** Supplier invoices booked in the period. */
	List<EInvoiceLineBean> getPayableLines(EInvoiceBean objEInvoiceBean) throws CustomException;

	List<EInvoiceIssuerBean> getIssuers() throws CustomException;

	void logActivity(String sAction);
}
