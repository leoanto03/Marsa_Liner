package com.feedertech.controlscreen.payersuppliermapping;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "PAYER_SUPPLIER_MAPPING", formCode = "F0397")

public class PayerSupplierMappingBean {
	private String payerAcctCode;
	private String supplierAcctCode;
	private String payerName;
	private String supplierName;
	private String id;
	private String text;
	private Integer sNo;
	   
	@AuditLoggable(fieldName = "payer_acct_code", displayName = "Payer Acct Code")

	public String getPayerAcctCode() {
		return payerAcctCode;
	}
	
	public void setPayerAcctCode(String payerAcctCode) {
		this.payerAcctCode = payerAcctCode;
	}
	
	@AuditLoggable(fieldName = "supplier_acct_code", displayName = "Supplier Acct Code")

	public String getSupplierAcctCode() {
		return supplierAcctCode;
	}
	
	public void setSupplierAcctCode(String supplierAcctCode) {
		this.supplierAcctCode = supplierAcctCode;
	}
	
	//@AuditLoggable(fieldName = "payer_name", displayName = "Payer Name")

	public String getPayerName() {
		return payerName;
	}
	
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	
	//@AuditLoggable(fieldName = "supplier_name", displayName = "Supplier Name")

	public String getSupplierName() {
		return supplierName;
	}
	
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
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

	public Integer getsNo() {
		return sNo;
	}

	public void setsNo(Integer sNo) {
		this.sNo = sNo;
	}
	
	
	
}
