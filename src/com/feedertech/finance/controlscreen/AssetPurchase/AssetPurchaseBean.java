package com.feedertech.finance.controlscreen.AssetPurchase;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "ASSET_PURCHASE", formCode = "F0362")

public class AssetPurchaseBean {

	private String id;
	private String text;

	private String assetNo;
	private String company;
	private String companyName;
	private String accountHeadCode;
	private String supplier;
	private String supplierName;
	private String description;
	private String partyInvoiceNo;
	private String partyInvoiceDate;
	private String currency;
	private double exchangeRate;
	private String puchaseInvoiceDate;
	private double bcAmount;
	private double tcAmount;
	private String dueDate;
	private String assetPurchaseNo;
	private String assetName;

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

	@AuditLoggable(fieldName = "asset_no", displayName = "Asset Name")

	public String getAssetNo() {
		return assetNo;
	}

	public void setAssetNo(String assetNo) {
		this.assetNo = assetNo;
	}

	@AuditLoggable(fieldName = "company_code", displayName = "Company")

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	@AuditLoggable(fieldName = "supplier", displayName = "Supplier")

	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}


	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	@AuditLoggable(fieldName = "description", displayName = "Description")

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@AuditLoggable(fieldName = "partyinvoice_no", displayName = "Party Invoice No")

	public String getPartyInvoiceNo() {
		return partyInvoiceNo;
	}

	public void setPartyInvoiceNo(String partyInvoiceNo) {
		this.partyInvoiceNo = partyInvoiceNo;
	}

	@AuditLoggable(fieldName = "partyinvoice_dt", displayName = "Party Invoice Date")

	public String getPartyInvoiceDate() {
		return partyInvoiceDate;
	}

	public void setPartyInvoiceDate(String partyInvoiceDate) {
		this.partyInvoiceDate = partyInvoiceDate;
	}

	@AuditLoggable(fieldName = "currency", displayName = "Currency")

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@AuditLoggable(fieldName = "exchange_rate", displayName = "Exchange Rate")

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = "invoice_dt", displayName = "Invoice Date")

	public String getPuchaseInvoiceDate() {
		return puchaseInvoiceDate;
	}

	public void setPuchaseInvoiceDate(String puchaseInvoiceDate) {
		this.puchaseInvoiceDate = puchaseInvoiceDate;
	}

	@AuditLoggable(fieldName = "bc_amount", displayName = "BCAmount(USD)")

	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	@AuditLoggable(fieldName = "tc_amount", displayName = "TCAmount")

	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	@AuditLoggable(fieldName = "due_dt", displayName = "Due Date")

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	@AuditLoggable(fieldName = "asset_pur_no", displayName = "Asset pur NO.")

	public String getAssetPurchaseNo() {
		return assetPurchaseNo;
	}

	public void setAssetPurchaseNo(String assetPurchaseNo) {
		this.assetPurchaseNo = assetPurchaseNo;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getAssetName() {
		return assetName;
	}

	public void setAssetName(String assetName) {
		this.assetName = assetName;
	}

}
