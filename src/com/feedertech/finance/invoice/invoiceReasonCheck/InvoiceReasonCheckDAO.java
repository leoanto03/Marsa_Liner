package com.feedertech.finance.invoice.invoiceReasonCheck;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface InvoiceReasonCheckDAO {

	/** Bills of Lading the user can diagnose (recent, not yet single-invoiced). */
	List<SelectivityBean> getBlList() throws CustomException;

	/** Candidate quotations for the chosen BL (same MLO). */
	List<SelectivityBean> getQuotationList(String blNo) throws CustomException;

	/**
	 * Loads the BL-side and quotation-side detail and computes the reason the BL
	 * is (or is not) invoiceable against the supplied quotation.
	 */
	InvoiceReasonCheckResultBean findReason(InvoiceReasonCheckBean bean) throws CustomException;
}
