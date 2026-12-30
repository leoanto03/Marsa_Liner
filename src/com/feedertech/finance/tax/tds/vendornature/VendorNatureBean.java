package com.feedertech.finance.tax.tds.vendornature;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Vendor Nature", formCode = "F0250")
public class VendorNatureBean {
	private String vendorNatureCode;
	private String vendorCode;
	private String tdsNatureCode;
	private String vendorName;
	private String tdsNatureType;
	private String description;
	private String userId;
	private String id;
	private String text;

	@AuditLoggable(fieldName = "tds_rel_id", displayName = "Vendor Nature Code")
	public String getVendorNatureCode() {
		return vendorNatureCode;
	}

	public void setVendorNatureCode(String vendorNatureCode) {
		this.vendorNatureCode = vendorNatureCode;
	}

	@AuditLoggable(fieldName = "tds_vendor", displayName = "Vendor Code")
	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	@AuditLoggable(fieldName = "tds_nature", displayName = "Tds Nature Code")
	public String getTdsNatureCode() {
		return tdsNatureCode;
	}

	public void setTdsNatureCode(String tdsNatureCode) {
		this.tdsNatureCode = tdsNatureCode;
	}

	@AuditLoggable(fieldName = "tds_vendor_type", displayName = "Nature Type")
	public String getTdsNatureType() {
		return tdsNatureType;
	}

	public void setTdsNatureType(String tdsNatureType) {
		this.tdsNatureType = tdsNatureType;
	}
	@AuditLoggable(fieldName = "tds_desc", displayName = "Description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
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

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

}
