package com.feedertech.finance.tax.einvoice;

/** How many documents lack a given mandatory field. */
public class EInvoiceMissingBean {

	private String fieldName;

	private int documentCount;

	public String getFieldName() {
		return fieldName;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	public int getDocumentCount() {
		return documentCount;
	}

	public void setDocumentCount(int documentCount) {
		this.documentCount = documentCount;
	}
}
