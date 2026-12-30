package com.feedertech.finance.transaction.paymentorder;

import java.util.List;

public class PaymentOrderBean {
	private String supplierName;
	private String supplierCode;
	private String paymentOrderNo;
	private String paymentOrderDate;
	private String paymentOrderDate1;
	
	private String hdrbankcompanyCode;
	public Double getPaymentOrderBCAmount() {
		return paymentOrderBCAmount;
	}

	public void setPaymentOrderBCAmount(Double paymentOrderBCAmount) {
		this.paymentOrderBCAmount = paymentOrderBCAmount;
	}

	public Double getPaymentOrderTCAmount() {
		return paymentOrderTCAmount;
	}

	public void setPaymentOrderTCAmount(Double paymentOrderTCAmount) {
		this.paymentOrderTCAmount = paymentOrderTCAmount;
	}

	private Double paymentOrderBCAmount;
	private Double paymentOrderTCAmount;
	private String accountHeadCode;
	private String accountHeadName;
	private String currency;
	private double exchangeRate;
	private double paidAmountBC;
	private double paidAmountTC;
	private double localAmountAed;

	private String chequeNo;
	private String chequeDate;

	private String pocurrency;
	private double poexchangeRate;
	private String poCompanyCode;
	private String companyCode;
	private String id;
	private String text;

	private List<PaymentOrderBean> acctHeadList;
	private List<PaymentOrderBean> currRateList;

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public String getPaymentOrderNo() {
		return paymentOrderNo;
	}

	public void setPaymentOrderNo(String paymentOrderNo) {
		this.paymentOrderNo = paymentOrderNo;
	}

	public String getPaymentOrderDate() {
		return paymentOrderDate;
	}

	public void setPaymentOrderDate(String paymentOrderDate) {
		this.paymentOrderDate = paymentOrderDate;
	}



	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public double getPaidAmountBC() {
		return paidAmountBC;
	}

	public void setPaidAmountBC(double paidAmountBC) {
		this.paidAmountBC = paidAmountBC;
	}

	public double getPaidAmountTC() {
		return paidAmountTC;
	}

	public void setPaidAmountTC(double paidAmountTC) {
		this.paidAmountTC = paidAmountTC;
	}

	public String getChequeNo() {
		return chequeNo;
	}

	public void setChequeNo(String chequeNo) {
		this.chequeNo = chequeNo;
	}

	public String getChequeDate() {
		return chequeDate;
	}

	public void setChequeDate(String chequeDate) {
		this.chequeDate = chequeDate;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public List<PaymentOrderBean> getAcctHeadList() {
		return acctHeadList;
	}

	public void setAcctHeadList(List<PaymentOrderBean> acctHeadList) {
		this.acctHeadList = acctHeadList;
	}

	public List<PaymentOrderBean> getCurrRateList() {
		return currRateList;
	}

	public void setCurrRateList(List<PaymentOrderBean> currRateList) {
		this.currRateList = currRateList;
	}

	public String getPocurrency() {
		return pocurrency;
	}

	public void setPocurrency(String pocurrency) {
		this.pocurrency = pocurrency;
	}

	public double getPoexchangeRate() {
		return poexchangeRate;
	}

	public void setPoexchangeRate(double poexchangeRate) {
		this.poexchangeRate = poexchangeRate;
	}

	public String getPoCompanyCode() {
		return poCompanyCode;
	}

	public void setPoCompanyCode(String poCompanyCode) {
		this.poCompanyCode = poCompanyCode;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getHdrbankcompanyCode() {
		return hdrbankcompanyCode;
	}

	public void setHdrbankcompanyCode(String hdrbankcompanyCode) {
		this.hdrbankcompanyCode = hdrbankcompanyCode;
	}

	public String getPaymentOrderDate1() {
		return paymentOrderDate1;
	}

	public void setPaymentOrderDate1(String paymentOrderDate1) {
		this.paymentOrderDate1 = paymentOrderDate1;
	}

	public double getLocalAmountAed() {
		return localAmountAed;
	}

	public void setLocalAmountAed(double localAmountAed) {
		this.localAmountAed = localAmountAed;
	}

}
