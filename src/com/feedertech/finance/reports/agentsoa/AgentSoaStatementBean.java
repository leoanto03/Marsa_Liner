package com.feedertech.finance.reports.agentsoa;

import java.io.Serializable;

/**
 * Agent SOA : one line of a Statement Of Account popup.
 *
 * <p>Covers both popups. The left half (invoice side) is shared; the right
 * half differs - a payer line carries the receipt voucher that was allocated
 * against the invoice, a supplier line carries the payment voucher. The
 * unused fields stay empty, exactly as the existing Payer / Supplier SOA
 * popups do it.</p>
 */
@SuppressWarnings("serial")
public class AgentSoaStatementBean implements Serializable {

	// ---- invoice side (both) ----------------------------------------------
	private String invoiceNo;

	private String invoiceDate;

	private double invoiceAmt;

	private String description;

	private String chequeNo;

	private double balance;

	/** Filled client side: as-on date minus document date. */
	private int ageingDays;

	// ---- payer only --------------------------------------------------------
	private String jobNo;

	private String vessel;

	private String voyage;

	private String pol;

	private String pod;

	private String sailingDate;

	private String receiptVoucherNo;

	private String receiptDate;

	private double receiptAmt;

	// ---- supplier only -----------------------------------------------------
	private String partyInvoiceNo;

	private String partyInvoiceDate;

	private String currency;

	private double paidAmount;

	private String payVoucherNo;

	private String payDate;

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public double getInvoiceAmt() {
		return invoiceAmt;
	}

	public void setInvoiceAmt(double invoiceAmt) {
		this.invoiceAmt = invoiceAmt;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getChequeNo() {
		return chequeNo;
	}

	public void setChequeNo(String chequeNo) {
		this.chequeNo = chequeNo;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public int getAgeingDays() {
		return ageingDays;
	}

	public void setAgeingDays(int ageingDays) {
		this.ageingDays = ageingDays;
	}

	public String getJobNo() {
		return jobNo;
	}

	public void setJobNo(String jobNo) {
		this.jobNo = jobNo;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getReceiptVoucherNo() {
		return receiptVoucherNo;
	}

	public void setReceiptVoucherNo(String receiptVoucherNo) {
		this.receiptVoucherNo = receiptVoucherNo;
	}

	public String getReceiptDate() {
		return receiptDate;
	}

	public void setReceiptDate(String receiptDate) {
		this.receiptDate = receiptDate;
	}

	public double getReceiptAmt() {
		return receiptAmt;
	}

	public void setReceiptAmt(double receiptAmt) {
		this.receiptAmt = receiptAmt;
	}

	public String getPartyInvoiceNo() {
		return partyInvoiceNo;
	}

	public void setPartyInvoiceNo(String partyInvoiceNo) {
		this.partyInvoiceNo = partyInvoiceNo;
	}

	public String getPartyInvoiceDate() {
		return partyInvoiceDate;
	}

	public void setPartyInvoiceDate(String partyInvoiceDate) {
		this.partyInvoiceDate = partyInvoiceDate;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public double getPaidAmount() {
		return paidAmount;
	}

	public void setPaidAmount(double paidAmount) {
		this.paidAmount = paidAmount;
	}

	public String getPayVoucherNo() {
		return payVoucherNo;
	}

	public void setPayVoucherNo(String payVoucherNo) {
		this.payVoucherNo = payVoucherNo;
	}

	public String getPayDate() {
		return payDate;
	}

	public void setPayDate(String payDate) {
		this.payDate = payDate;
	}
}
