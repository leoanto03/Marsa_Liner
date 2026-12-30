package com.feedertech.finance.transaction.cashbankreceipt;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;

@AuditLoggableType(tableName = "cb_receipt_invoice_dtl", formCode = "F0197")

public class CBInvoiceAllocationBean {

	private String payOrderNo;

	private String receiptCode;
	private String customerCode;
	private double balanceAmount;
	private double balanceAmountTC;
	private double receivedAmount;
	private double receivedAmountUSD;
	private String invoiceNo;
	private String blNo;
	private double invoiceAmount;
	private double paidTCAmount;
	private double paidBCAmount;
	private String currencyCode;
	private double exchangeRate;
	private String invoiceDate;
	private boolean select;
	private String accountCode;	
	private String voucherDate;	
	private String allocateDate;	
	private double localAmount;

	
	public String getBlNo() {
		return blNo;
	}

	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}
	
	public double getBalanceAmountTC() {
		return balanceAmountTC;
	}

	public void setBalanceAmountTC(double balanceAmountTC) {
		this.balanceAmountTC = balanceAmountTC;
	}

	@AuditLoggable(fieldName = "receipt_voucher_no", displayName = "Receipt Code")
	public String getReceiptCode() {
		return receiptCode;
	}

	public void setReceiptCode(String receiptCode) {
		this.receiptCode = receiptCode;
	}

	@AuditLoggable(fieldName = "acct_head", displayName = "Acct Head")
	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public double getBalanceAmount() {
		return balanceAmount;
	}

	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}

	public double getReceivedAmount() {
		return receivedAmount;
	}

	public void setReceivedAmount(double receivedAmount) {
		this.receivedAmount = receivedAmount;
	}

	@AuditLoggable(fieldName = "invoice", displayName = "Invoice")
	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	@AuditLoggable(fieldName = "INVOICE_AMT", displayName = "Invoice Amount")
	public double getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = "RCD_AMT_LOCAL", displayName = "Paid TC Amount")
	public double getPaidTCAmount() {
		return paidTCAmount;
	}

	public void setPaidTCAmount(double paidTCAmount) {
		this.paidTCAmount = paidTCAmount;
	}

	@AuditLoggable(fieldName = "RCD_AMT_USD", displayName = "Paid BC Amount")
	public double getPaidBCAmount() {
		return paidBCAmount;
	}

	public void setPaidBCAmount(double paidBCAmount) {
		this.paidBCAmount = paidBCAmount;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public boolean isSelect() {
		return select;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}

	public double getReceivedAmountUSD() {
		return receivedAmountUSD;
	}

	public void setReceivedAmountUSD(double receivedAmountUSD) {
		this.receivedAmountUSD = receivedAmountUSD;
	}

	public String getAccountCode() {
		return accountCode;
	}

	public void setAccountCode(String accountCode) {
		this.accountCode = accountCode;
	}

	public String getPayOrderNo() {
		return payOrderNo;
	}

	public void setPayOrderNo(String payOrderNo) {
		this.payOrderNo = payOrderNo;
	}

	public String getVoucherDate() {
		return voucherDate;
	}

	public void setVoucherDate(String voucherDate) {
		this.voucherDate = voucherDate;
	}

	public String getAllocateDate() {
		return allocateDate;
	}

	public void setAllocateDate(String allocateDate) {
		this.allocateDate = allocateDate;
	}
	
	public List<PurchaseInvoiceListBean> getInvoiceFilesList() {
		return invoiceFilesList;
	}

	public void setInvoiceFilesList(List<PurchaseInvoiceListBean> invoiceFilesList) {
		this.invoiceFilesList = invoiceFilesList;
	}

	private List<PurchaseInvoiceListBean> invoiceFilesList;
	
	
	private String invoicedate;
	private String currency;
//	private Integer exchangerate;
	

	public String getInvoicedate() {
		return invoicedate;
	}

	public void setInvoicedate(String invoicedate) {
		this.invoicedate = invoicedate;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

//	public Integer getExchangerate() {
//		return exchangerate;
//	}
//
//	public void setExchangerate(Integer exchangerate) {
//		this.exchangerate = exchangerate;
//	}

	public double getLocalAmount() {
		return localAmount;
	}

	public void setLocalAmount(double localAmount) {
		this.localAmount = localAmount;
	}


	
	
}