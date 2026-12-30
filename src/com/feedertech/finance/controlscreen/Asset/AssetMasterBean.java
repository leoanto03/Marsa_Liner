package com.feedertech.finance.controlscreen.Asset;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "asset_master_new", formCode = "F0006")
public class AssetMasterBean {

	private String assetNo;
	private String assetName;
	private String categoryNo;
	private int noOfSimilarAsset;
	private String companyId;
	private String accountHeadCode;
	private String description;
	private int quantity;
	private String capitalisationDate;
	private String supplierCode;
	private String supplierName;
	private String purchaseType;
	private String partyInvoiceNo;
	private String partyInvoiceDate;
	private String currencyCode;
	private double exchangeRate;
	private double totalBCAmount;
	private double totalTCAmount;
	private Double assetUsefulPeriod;
	private String depStartDate;
	private String depEndDate;

	private String id;
	private String text;
	private boolean assetTrackConfirm = false;
	private String asstDetailId;
	private String companyCode;
	private String purchaseFrom;
	private String purchaseTo;
	private String userId;
	private String slNo;
	
	private String categoryCode;
	private String categoryName;
	private String purchaseDate;
	private int quantite;
	private String partyInvoiveNo;
	private int amount;
	
	private int depern;
	
	
	
	
	

	public int getDepern() {
		return depern;
	}

	public void setDepern(int depern) {
		this.depern = depern;
	}

	public String getPurchaseDate() {
		return purchaseDate;
	}

	public void setPurchaseDate(String purchaseDate) {
		this.purchaseDate = purchaseDate;
	}

	public int getQuantite() {
		return quantite;
	}

	public void setQuantite(int quantite) {
		this.quantite = quantite;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	

	public String getPartyInvoiveNo() {
		return partyInvoiveNo;
	}

	public void setPartyInvoiveNo(String partyInvoiveNo) {
		this.partyInvoiveNo = partyInvoiveNo;
	}

	public String getCategoryCode() {
		return categoryCode;
	}

	public void setCategoryCode(String categoryCode) {
		this.categoryCode = categoryCode;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public String getSlNo() {
		return slNo;
	}

	public void setSlNo(String slNo) {
		this.slNo = slNo;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getPurchaseFrom() {
		return purchaseFrom;
	}

	public void setPurchaseFrom(String purchaseFrom) {
		this.purchaseFrom = purchaseFrom;
	}

	public String getPurchaseTo() {
		return purchaseTo;
	}

	public void setPurchaseTo(String purchaseTo) {
		this.purchaseTo = purchaseTo;
	}

	public String getAsstDetailId() {
		return asstDetailId;
	}

	public void setAsstDetailId(String asstDetailId) {
		this.asstDetailId = asstDetailId;
	}

	public boolean isAssetTrackConfirm() {
		return assetTrackConfirm;
	}

	public void setAssetTrackConfirm(boolean assetTrackConfirm) {
		this.assetTrackConfirm = assetTrackConfirm;
	}

	@AuditLoggable(fieldName = "asset_no", displayName = "Asset Code")
	public String getAssetNo() {
		return assetNo;
	}

	public void setAssetNo(String assetNo) {
		this.assetNo = assetNo;
	}

	@AuditLoggable(fieldName = "asset_name", displayName = "Asset Name")
	public String getAssetName() {
		return assetName;
	}

	public void setAssetName(String assetName) {
		this.assetName = assetName;
	}

	public String getCategoryNo() {
		return categoryNo;
	}

	public void setCategoryNo(String categoryNo) {
		this.categoryNo = categoryNo;
	}

	public int getNoOfSimilarAsset() {
		return noOfSimilarAsset;
	}

	public void setNoOfSimilarAsset(int noOfSimilarAsset) {
		this.noOfSimilarAsset = noOfSimilarAsset;
	}

	public String getCompanyId() {
		return companyId;
	}

	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	@AuditLoggable(fieldName = "description", displayName = "Description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public String getCapitalisationDate() {
		return capitalisationDate;
	}

	public void setCapitalisationDate(String capitalisationDate) {
		this.capitalisationDate = capitalisationDate;
	}

	@AuditLoggable(fieldName = "supplier_code", displayName = "Supplier Name")
	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public String getPurchaseType() {
		return purchaseType;
	}

	public void setPurchaseType(String purchaseType) {
		this.purchaseType = purchaseType;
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

	public double getTotalBCAmount() {
		return totalBCAmount;
	}

	public void setTotalBCAmount(double totalBCAmount) {
		this.totalBCAmount = totalBCAmount;
	}

	public double getTotalTCAmount() {
		return totalTCAmount;
	}

	public void setTotalTCAmount(double totalTCAmount) {
		this.totalTCAmount = totalTCAmount;
	}

	

	

	public String getDepStartDate() {
		return depStartDate;
	}

	public void setDepStartDate(String depStartDate) {
		this.depStartDate = depStartDate;
	}

	public String getDepEndDate() {
		return depEndDate;
	}

	public void setDepEndDate(String depEndDate) {
		this.depEndDate = depEndDate;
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

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public Double getAssetUsefulPeriod() {
		return assetUsefulPeriod;
	}

	public void setAssetUsefulPeriod(Double assetUsefulPeriod) {
		this.assetUsefulPeriod = assetUsefulPeriod;
	}

	

}
