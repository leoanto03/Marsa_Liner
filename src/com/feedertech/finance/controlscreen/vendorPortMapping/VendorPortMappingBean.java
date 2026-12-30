package com.feedertech.finance.controlscreen.vendorPortMapping;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "vendor_port_mapping", formCode = "F3722")
public class VendorPortMappingBean {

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

	private List mulPort;

	public List getMulPort() {
		return mulPort;
	}

	public void setMulPort(List mulPort) {
		this.mulPort = mulPort;
	}

	private boolean isEdit;

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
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
	private String port;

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

	@AuditLoggable(fieldName = "port", displayName = "port")
	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

}
