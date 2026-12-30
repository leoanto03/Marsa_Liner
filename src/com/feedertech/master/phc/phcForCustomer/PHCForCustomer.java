package com.feedertech.master.phc.phcForCustomer;

import java.util.ArrayList;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Customer-Payer Mapping", formCode = "F3510")

public class PHCForCustomer {
	
	private String customerCode;
	private String customerName;
	private ArrayList payerList;
	private String payerCode;
	private String payerName;
	private String id;
	private String text;
	private String shortName;
	
	@AuditLoggable(fieldName = "mlo_code", displayName = "Customer")
	public String getCustomerCode() {
		return customerCode;
	}
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}
	
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public ArrayList getPayerList() {
		return payerList;
	}
	public void setPayerList(ArrayList payerList) {
		this.payerList = payerList;
	}
	
	@AuditLoggable(fieldName = "payer_code", displayName = "Payer")
	public String getPayerCode() {
		return payerCode;
	}
	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}
	
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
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
	public String getShortName() {
		return shortName;
	}
	public void setShortName(String shortName) {
		this.shortName = shortName;
	}
	
	

}