package com.feedertech.finance.invoice.invoiceReasonCheck;

/**
 * Form/DTO carrying the two user inputs of the "Invoice Reason Check" screen:
 * the Bill of Lading number and the Quotation number to test against it.
 */
public class InvoiceReasonCheckBean {

	private String blNo;
	private String quotationNo;

	public String getBlNo() {
		return blNo;
	}

	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}

	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}
}
