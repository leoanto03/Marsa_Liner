package com.feedertech.finance.asset.assetsale;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "ASSET_SALE", formCode = "F3425")

public class AssetSaleBean {
	
	private String companyCode;
	private String assetCode;
	private String customerCode;
	private String contactPerson;
	private String saleDate;
	private double currentValue;
	private double saleValue;
	private String assetName;
	private String journalNo;
	private String scrapDate;
	
	@AuditLoggable(fieldName = "company_code", displayName = "Company")
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	@AuditLoggable(fieldName = "asset_code", displayName = "Asset")
	public String getAssetCode() {
		return assetCode;
	}
	public void setAssetCode(String assetCode) {
		this.assetCode = assetCode;
	}
	@AuditLoggable(fieldName = "customer_code", displayName = "Customer")
	public String getCustomerCode() {
		return customerCode;
	}
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}
	@AuditLoggable(fieldName = "contact_person", displayName = "Contact Person")
	public String getContactPerson() {
		return contactPerson;
	}
	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}
	
	@AuditLoggable(fieldName = "date_of_sale", displayName = "Date of Sale")
	public String getSaleDate() {
		return saleDate;
	}
	public void setSaleDate(String saleDate) {
		this.saleDate = saleDate;
	}
	@AuditLoggable(fieldName = "current_value", displayName = "Currenct Value")
	public double getCurrentValue() {
		return currentValue;
	}
	public void setCurrentValue(double currentValue) {
		this.currentValue = currentValue;
	}
	@AuditLoggable(fieldName = "sale_value", displayName = "Sale Value")
	public double getSaleValue() {
		return saleValue;
	}
	public void setSaleValue(double saleValue) {
		this.saleValue = saleValue;
	}
	public String getAssetName() {
		return assetName;
	}
	public void setAssetName(String assetName) {
		this.assetName = assetName;
	}
	public String getJournalNo() {
		return journalNo;
	}
	public void setJournalNo(String journalNo) {
		this.journalNo = journalNo;
	}
	public String getScrapDate() {
		return scrapDate;
	}
	public void setScrapDate(String scrapDate) {
		this.scrapDate = scrapDate;
	}
	
	
	
}
