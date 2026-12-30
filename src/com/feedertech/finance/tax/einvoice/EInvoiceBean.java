package com.feedertech.finance.tax.einvoice;

/** Filters of the E-Invoice Export screen. */
public class EInvoiceBean {

	/** AR = our sales documents, AP = supplier invoices. */
	private String invoiceType;

	/** dd/mm/yyyy */
	private String fromDate;

	/** dd/mm/yyyy, inclusive */
	private String toDate;

	public String getInvoiceType() {
		return invoiceType;
	}

	public void setInvoiceType(String invoiceType) {
		this.invoiceType = invoiceType;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
}
