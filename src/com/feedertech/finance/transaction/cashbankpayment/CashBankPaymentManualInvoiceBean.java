package com.feedertech.finance.transaction.cashbankpayment;

import java.util.List;

import com.feedertech.finance.transaction.paymentInformation.PaymentInformationBean;

public class CashBankPaymentManualInvoiceBean {

	private String payemntReceiptCode;
	private String companyCode;
	private String supplierCode;
	private double balanceAmt;
	private double allocationAmt;
	private String allotDate;
	private double exchangeLoss;

	public double getExchangeLoss() {
		return exchangeLoss;
	}
	public void setExchangeLoss(double exchangeLoss) {
		this.exchangeLoss = exchangeLoss;
	}
	private List<PaymentInformationBean> lPendingInvoice;
	
	
	public String getPayemntReceiptCode() {
		return payemntReceiptCode;
	}
	public void setPayemntReceiptCode(String payemntReceiptCode) {
		this.payemntReceiptCode = payemntReceiptCode;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getSupplierCode() {
		return supplierCode;
	}
	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}
	
	public double getBalanceAmt() {
		return balanceAmt;
	}
	public void setBalanceAmt(double balanceAmt) {
		this.balanceAmt = balanceAmt;
	}
	public double getAllocationAmt() {
		return allocationAmt;
	}
	public void setAllocationAmt(double allocationAmt) {
		this.allocationAmt = allocationAmt;
	}
	public List<PaymentInformationBean> getlPendingInvoice() {
		return lPendingInvoice;
	}
	public void setlPendingInvoice(List<PaymentInformationBean> lPendingInvoice) {
		this.lPendingInvoice = lPendingInvoice;
	}
	public String getAllotDate() {
		return allotDate;
	}
	public void setAllotDate(String allotDate) {
		this.allotDate = allotDate;
	}
	
	
}
