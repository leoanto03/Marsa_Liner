package com.feedertech.danaos.danaospurchaseinvoice;

import java.util.List;

public class DanaosPurchaseInvoiceBean {

	public String invoiceNo;
	public String supplier;
	public String partyInvoiceNo;
	public String purchaseNo;
	public String currency;
	public String company;
	public String companyCode;
	public String description;
	public String datePin;
	public String partyInvoiceDt;
	public String dueDate;
	public Double exchangeRate;
	public Double amount;
	public Double amountUSD;

	private List<MigratedDanaosPinBean> lMigratedDanaosPinBean;
	private Double totalAmt;
	private Double totalAmtUSD;

	public Double getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(Double totalAmt) {
		this.totalAmt = totalAmt;
	}

	public Double getTotalAmtUSD() {
		return totalAmtUSD;
	}

	public void setTotalAmtUSD(Double totalAmtUSD) {
		this.totalAmtUSD = totalAmtUSD;
	}

	public List<MigratedDanaosPinBean> getlMigratedDanaosPinBean() {
		return lMigratedDanaosPinBean;
	}

	public void setlMigratedDanaosPinBean(List<MigratedDanaosPinBean> lMigratedDanaosPinBean) {
		this.lMigratedDanaosPinBean = lMigratedDanaosPinBean;
	}

	public Double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(Double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public Double getAmountUSD() {
		return amountUSD;
	}

	public void setAmountUSD(Double amountUSD) {
		this.amountUSD = amountUSD;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getDatePin() {
		return datePin;
	}

	public void setDatePin(String datePin) {
		this.datePin = datePin;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	public String getPartyInvoiceNo() {
		return partyInvoiceNo;
	}

	public void setPartyInvoiceNo(String partyInvoiceNo) {
		this.partyInvoiceNo = partyInvoiceNo;
	}

	public String getPurchaseNo() {
		return purchaseNo;
	}

	public void setPurchaseNo(String purchaseNo) {
		this.purchaseNo = purchaseNo;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getPartyInvoiceDt() {
		return partyInvoiceDt;
	}

	public void setPartyInvoiceDt(String partyInvoiceDt) {
		this.partyInvoiceDt = partyInvoiceDt;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

}
