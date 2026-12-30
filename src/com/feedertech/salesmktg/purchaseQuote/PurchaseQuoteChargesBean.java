package com.feedertech.salesmktg.purchaseQuote;

import java.io.Serializable;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
@AuditLoggableType(tableName = "Purchase Quote Charges", formCode = "F0221")
public class PurchaseQuoteChargesBean implements Serializable {


	
	//extra columns
	private double m20;
	private double m40;
	private double m45;
	private double d20;
	private double d40;
	private double d45;
	private double oog20;
	private double oog40;
	private double r20;
	private double r40;
	private double ri20;
	private double ri40;
	private String surName;


	@AuditLoggable(fieldName = "m20", displayName = "M20")
	public double getM20() {
		return m20;
	}

	public void setM20(double m20) {
		this.m20 = m20;
	}
	@AuditLoggable(fieldName = "m40", displayName = "M40")
	public double getM40() {
		return m40;
	}

	public void setM40(double m40) {
		this.m40 = m40;
	}
	@AuditLoggable(fieldName = "m45", displayName = "M45")
	public double getM45() {
		return m45;
	}

	public void setM45(double m45) {
		this.m45 = m45;
	}
	@AuditLoggable(fieldName = "d20", displayName = "D20")
	public double getD20() {
		return d20;
	}

	public void setD20(double d20) {
		this.d20 = d20;
	}
	@AuditLoggable(fieldName = "d40", displayName = "D40")
	public double getD40() {
		return d40;
	}

	public void setD40(double d40) {
		this.d40 = d40;
	}
	@AuditLoggable(fieldName = "d45", displayName = "D45")
	public double getD45() {
		return d45;
	}

	public void setD45(double d45) {
		this.d45 = d45;
	}
	@AuditLoggable(fieldName = "oog20", displayName = "OOG20")
	public double getOog20() {
		return oog20;
	}

	public void setOog20(double oog20) {
		this.oog20 = oog20;
	}
	@AuditLoggable(fieldName = "oog40", displayName = "00G40")
	public double getOog40() {
		return oog40;
	}

	public void setOog40(double oog40) {
		this.oog40 = oog40;
	}
	@AuditLoggable(fieldName = "r20", displayName = "R20")
	public double getR20() {
		return r20;
	}

	public void setR20(double r20) {
		this.r20 = r20;
	}
	@AuditLoggable(fieldName = "r40", displayName = "R40")
	public double getR40() {
		return r40;
	}

	public void setR40(double r40) {
		this.r40 = r40;
	}
	@AuditLoggable(fieldName = "ri20", displayName = "Ri20")
	public double getRi20() {
		return ri20;
	}

	public void setRi20(double ri20) {
		this.ri20 = ri20;
	}
	@AuditLoggable(fieldName = "ri40", displayName = "RI40")
	public double getRi40() {
		return ri40;
	}

	public void setRi40(double ri40) {
		this.ri40 = ri40;
	}
	@AuditLoggable(fieldName = "surcharge_id", displayName = "Surcharge Name")
	public String getSurName() {
		return surName;
	}

	public void setSurName(String surName) {
		this.surName = surName;
	}





}
