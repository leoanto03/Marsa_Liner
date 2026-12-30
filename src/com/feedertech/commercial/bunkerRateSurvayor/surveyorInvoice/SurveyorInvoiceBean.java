package com.feedertech.commercial.bunkerRateSurvayor.surveyorInvoice;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Surveyor_Invoice_Dtl", formCode = "F0317")

public class SurveyorInvoiceBean {

	private String surveyorInvoiceNo;
	private String surveyorInvoiceDate;
	private String partyInvoiceNo;
	private String bunkerConfNo;
	private String currency;
	private String description;
	private String supplier;
	private String partyInvoiceDate;
	private double exchangeRate;

	private String purchaseOrderNo;
	private String dueDate;
	private String company;
	private double tcAmount;
	private double bcAmount;

	private String supplierCode;
	private String supplierName;
	private String vesselCode;
	private String vesselName;
	private String portCode;
	private Integer surveyor;
	private String surveyorCode;
	private String surveyorName;

	private String status;

	public String getSurveyorInvoiceNo() {
		return surveyorInvoiceNo;
	}

	@AuditLoggable(fieldName = "surveyor_invoice_dt", displayName = "Invoice Date")
	public String getSurveyorInvoiceDate() {
		return surveyorInvoiceDate;
	}

	@AuditLoggable(fieldName = "partyinvoice_no", displayName = "Party Invoice No")
	public String getPartyInvoiceNo() {
		return partyInvoiceNo;
	}

	@AuditLoggable(fieldName = "bun_conf_no", displayName = "Bunker Confirm No")
	public String getBunkerConfNo() {
		return bunkerConfNo;
	}

	@AuditLoggable(fieldName = "currency", displayName = "Currency")
	public String getCurrency() {
		return currency;
	}

	@AuditLoggable(fieldName = "description", displayName = "Description")
	public String getDescription() {
		return description;
	}

	public String getSupplier() {
		return supplier;
	}

	@AuditLoggable(fieldName = "partyinvoice_dt", displayName = "party Invoice Date")
	public String getPartyInvoiceDate() {
		return partyInvoiceDate;
	}

	@AuditLoggable(fieldName = "purchase_no", displayName = "Purchase Order No")
	public String getPurchaseOrderNo() {
		return purchaseOrderNo;
	}

	@AuditLoggable(fieldName = "due_dt", displayName = "Due Date")
	public String getDueDate() {
		return dueDate;
	}

	@AuditLoggable(fieldName = "company_code", displayName = "Company")
	public String getCompany() {
		return company;
	}

	public void setSurveyorInvoiceNo(String surveyorInvoiceNo) {
		this.surveyorInvoiceNo = surveyorInvoiceNo;
	}

	public void setSurveyorInvoiceDate(String surveyorInvoiceDate) {
		this.surveyorInvoiceDate = surveyorInvoiceDate;
	}

	public void setPartyInvoiceNo(String partyInvoiceNo) {
		this.partyInvoiceNo = partyInvoiceNo;
	}

	public void setBunkerConfNo(String bunkerConfNo) {
		this.bunkerConfNo = bunkerConfNo;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	public void setPartyInvoiceDate(String partyInvoiceDate) {
		this.partyInvoiceDate = partyInvoiceDate;
	}

	@AuditLoggable(fieldName = "exchange_rate", displayName = "Exchange Rate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public void setPurchaseOrderNo(String purchaseOrderNo) {
		this.purchaseOrderNo = purchaseOrderNo;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	@AuditLoggable(fieldName = "tc_amount", displayName = "TC Amount")
	public double getTcAmount() {
		return tcAmount;
	}

	@AuditLoggable(fieldName = "bc_amount", displayName = "BC Amount")
	public double getBcAmount() {
		return bcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	@AuditLoggable(fieldName = "supplier", displayName = "Supplier")
	public String getSupplierCode() {
		return supplierCode;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public String getPortCode() {
		return portCode;
	}

	public String getSurveyorName() {
		return surveyorName;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public void setSurveyorName(String surveyorName) {
		this.surveyorName = surveyorName;
	}

	public Integer getSurveyor() {
		return surveyor;
	}

	public String getSurveyorCode() {
		return surveyorCode;
	}

	public void setSurveyor(Integer surveyor) {
		this.surveyor = surveyor;
	}

	public void setSurveyorCode(String surveyorCode) {
		this.surveyorCode = surveyorCode;
	}

	@AuditLoggable(fieldName = "status", displayName = "Status")
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
