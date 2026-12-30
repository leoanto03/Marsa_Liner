package com.feedertech.salesmktg.pricing.customerRateRequest;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Customer rate Req", formCode = "F0224")
public class CustomerRateReqChargesBean {

	private String surchargeId;
	private String surchargeName;
	private double m20;
	private double m40;
	private double m45;
	private double d20;
	private double d40;
	private double d45;
	private int qppId;
	private String quotationNo;
	
	@AuditLoggable(fieldName = "Surcharge Name", displayName = "Surcharge Name")
	public String getSurchargeName() {
		return surchargeName;
	}
	public void setSurchargeName(String surchargeName) {
		this.surchargeName = surchargeName;
	}
	@AuditLoggable(fieldName = "Qpp Id", displayName = "Qpp Id")
	public int getQppId() {
		return qppId;
	}
	public void setQppId(int qppId) {
		this.qppId = qppId;
	}
	@AuditLoggable(fieldName = "Quotation", displayName = "Quotation")
	public String getQuotationNo() {
		return quotationNo;
	}
	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}
	@AuditLoggable(fieldName = "Surcharge Id", displayName = "Surcharge Id")
	public String getSurchargeId() {
		return surchargeId;
	}
	public void setSurchargeId(String surchargeId) {
		this.surchargeId = surchargeId;
	}
	@AuditLoggable(fieldName = "M20", displayName = "M20")
	public double getM20() {
		return m20;
	}
	public void setM20(double m20) {
		this.m20 = m20;
	}
	@AuditLoggable(fieldName = "M40", displayName = "M40")
	public double getM40() {
		return m40;
	}
	public void setM40(double m40) {
		this.m40 = m40;
	}
	@AuditLoggable(fieldName = "M45", displayName = "M45")
	public double getM45() {
		return m45;
	}
	public void setM45(double m45) {
		this.m45 = m45;
	}
	@AuditLoggable(fieldName = "D20", displayName = "D20")
	public double getD20() {
		return d20;
	}
	public void setD20(double d20) {
		this.d20 = d20;
	}
	@AuditLoggable(fieldName = "D40", displayName = "D45")
	public double getD40() {
		return d40;
	}
	public void setD40(double d40) {
		this.d40 = d40;
	}
	@AuditLoggable(fieldName = "D45", displayName = "D45")
	public double getD45() {
		return d45;
	}
	public void setD45(double d45) {
		this.d45 = d45;
	}
	
	
}
