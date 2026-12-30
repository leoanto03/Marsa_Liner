package com.feedertech.finance.controlscreen.daRestrictionMapping;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "da_restriction_mapping", formCode = "F3760")
public class DARestrictionMappingBean {
	
	private String id;
	private String text;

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
	
	private String chargeId;
	private String chargeName;

	public String getChargeId() {
		return chargeId;
	}

	public void setChargeId(String chargeId) {
		this.chargeId = chargeId;
	}

	public String getChargeName() {
		return chargeName;
	}

	public void setChargeName(String chargeName) {
		this.chargeName = chargeName;
	}
	
	private List mulPort;

	public List getMulPort() {
		return mulPort;
	}

	public void setMulPort(List mulPort) {
		this.mulPort = mulPort;
	}
	
	private String vendorCode;

	@AuditLoggable(fieldName = "vendor_code", displayName = "vendorCode")
	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	private String vendorName;
	private String acctHeadCode;
	private String vendorShortName;
	private String charges;

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	@AuditLoggable(fieldName = "acct_head_code", displayName = "acctHeadCode")
	public String getAcctHeadCode() {
		return acctHeadCode;
	}

	public void setAcctHeadCode(String acctHeadCode) {
		this.acctHeadCode = acctHeadCode;
	}

	public String getVendorShortName() {
		return vendorShortName;
	}

	public void setVendorShortName(String vendorShortName) {
		this.vendorShortName = vendorShortName;
	}

	@AuditLoggable(fieldName = "charges", displayName = "charges")
	public String getCharges() {
		return charges;
	}

	public void setCharges(String charges) {
		this.charges = charges;
	}
	
	private boolean isEdit;

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}
}
