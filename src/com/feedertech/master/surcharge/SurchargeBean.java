package com.feedertech.master.surcharge;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
@AuditLoggableType(tableName = "SURCHARGE_MASTER", formCode = "F0037")
public class SurchargeBean {

	private String surchargeCode;
	private String surchargeName;
	private String accountHeadCode;
	private String shortName;
	private String accountHeadName;
	private String description;
	private String isActive;
	private String empName;
	private String isDefault;
	private String surDeclrn;
	private String locChargeIdfn;
	private long rowId;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;

	private boolean isEdit; // Button Change While Adding and Updating

	public boolean getisEdit() {
		return isEdit;
	}

	public void setisEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	@AuditLoggable(fieldName = "sur_code", displayName = "Surcharge Code")

	public String getSurchargeCode() {
		return surchargeCode;
	}

	public void setSurchargeCode(String surchargeCode) {
		this.surchargeCode = surchargeCode;
	}

	@AuditLoggable(fieldName = "SUR_NAME", displayName = "Surcharge Name")
	public String getSurchargeName() {
		return surchargeName;
	}

	public void setSurchargeName(String surchargeName) {
		this.surchargeName = surchargeName;
	}

	@AuditLoggable(fieldName = "sur_no", displayName = "Account Head Name")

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
	
	@AuditLoggable(fieldName = "sur_desc", displayName = "Description")
	
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@AuditLoggable(fieldName = "active", displayName = "Active")

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	@AuditLoggable(fieldName = "default_value", displayName = "Default")

	public String getIsDefault() {
		return isDefault;
	}

	public void setIsDefault(String isDefault) {
		this.isDefault = isDefault;
	}

	@AuditLoggable(fieldName = "sur_dec", displayName = "Surcharge Declaration")

	public String getSurDeclrn() {
		return surDeclrn;
	}

	public void setSurDeclrn(String surDeclrn) {
		this.surDeclrn = surDeclrn;
	}

	@AuditLoggable(fieldName = "loc_chr_id", displayName = "Local charges Identification")

	public String getLocChargeIdfn() {
		return locChargeIdfn;
	}

	public void setLocChargeIdfn(String locChargeIdfn) {
		this.locChargeIdfn = locChargeIdfn;
	}

	

	public long getRowId() {
		return rowId;
	}

	public void setRowId(long rowId) {
		this.rowId = rowId;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	@AuditLoggable(fieldName = "sur_short_name", displayName = "Short Name")

	public String getShortName() {
		return shortName;
	}

	public void setShortName(String shortName) {
		this.shortName = shortName;
	}

}
