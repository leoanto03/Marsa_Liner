package com.feedertech.danaos.danaostosimamigration;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "LPO", formCode = "F3426")
public class LpoBean {
	private String lpoNo;
	private String lpoDate;
	private String supplierCode;
	private String currency;
	private double exchangeRate;
	private double amountLocal;
	private double amountUsd;
	private String companyCode;
	private String description;
	private String acctHeadCode;
	private String subGroupAcctCode;
	private String vesselCode;
	private String voyageNo;
	private String service;
	private String shortDetails;
	private int indexVal;
	private String department;
	private String refNo;
	private String migratedLpoDate;

	@AuditLoggable(fieldName = "lpo_no", displayName = "lpoNo")
	public String getLpoNo() {
		return lpoNo;
	}

	public void setLpoNo(String lpoNo) {
		this.lpoNo = lpoNo;
	}

	@AuditLoggable(fieldName = "lpo_date", displayName = "lpoDate")
	public String getLpoDate() {
		return lpoDate;
	}

	public void setLpoDate(String lpoDate) {
		this.lpoDate = lpoDate;
	}

	@AuditLoggable(fieldName = "SUPPLIER", displayName = "Supplier")
	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	@AuditLoggable(fieldName = "CURRENCY", displayName = "currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@AuditLoggable(fieldName = "EXCHANGE_RATE", displayName = "exchangeRate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = " AMOUNT_LOCAL ", displayName = "tcAmount")
	public double getAmountLocal() {
		return amountLocal;
	}

	public void setAmountLocal(double amountLocal) {
		this.amountLocal = amountLocal;
	}

	@AuditLoggable(fieldName = "AMOUNT_USD", displayName = "bcAmount")
	public double getAmountUsd() {
		return amountUsd;
	}

	public void setAmountUsd(double amountUsd) {
		this.amountUsd = amountUsd;
	}

	@AuditLoggable(fieldName = "COMPANY", displayName = "companyCode")
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	@AuditLoggable(fieldName = "description", displayName = "description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@AuditLoggable(fieldName = " ACCT_NAME", displayName = "accountHeadCode")
	public String getAcctHeadCode() {
		return acctHeadCode;
	}

	public void setAcctHeadCode(String acctHeadCode) {
		this.acctHeadCode = acctHeadCode;
	}

	@AuditLoggable(fieldName = "SUB_ACCOUNT_CODE", displayName = "subAccountCode")
	public String getSubGroupAcctCode() {
		return subGroupAcctCode;
	}

	public void setSubGroupAcctCode(String subGroupAcctCode) {
		this.subGroupAcctCode = subGroupAcctCode;
	}

	@AuditLoggable(fieldName = "VESSEL", displayName = "vesselCode")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getShortDetails() {
		return shortDetails;
	}

	public void setShortDetails(String shortDetails) {
		this.shortDetails = shortDetails;
	}

	public int getIndexVal() {
		return indexVal;
	}

	public void setIndexVal(int indexVal) {
		this.indexVal = indexVal;
	}

	@AuditLoggable(fieldName = "DEPARTMENT", displayName = "departmentCode")
	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	@AuditLoggable(fieldName = "REF_NO", displayName = "refNo")
	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String getMigratedLpoDate() {
		return migratedLpoDate;
	}

	public void setMigratedLpoDate(String migratedLpoDate) {
		this.migratedLpoDate = migratedLpoDate;
	}

}
