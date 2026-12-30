package com.feedertech.finance.tax.einvoice;

import java.util.ArrayList;
import java.util.List;

/** Response of the E-Invoice Export screen. */
public class EInvoiceResultBean {

	private boolean success;

	private String message;

	private String fileName;

	private List<EInvoiceDocBean> documents = new ArrayList<>();

	private List<EInvoiceMissingBean> missingSummary = new ArrayList<>();

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public List<EInvoiceDocBean> getDocuments() {
		return documents;
	}

	public void setDocuments(List<EInvoiceDocBean> documents) {
		this.documents = documents;
	}

	public List<EInvoiceMissingBean> getMissingSummary() {
		return missingSummary;
	}

	public void setMissingSummary(List<EInvoiceMissingBean> missingSummary) {
		this.missingSummary = missingSummary;
	}
}
