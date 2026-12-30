package com.feedertech.salesmktg.debitQuotation;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Quotation", formCode = "F0147")
public class DebitQuotationChargesBean {

	private String Type;
	private double d20;
	private double d40;
	private double d45;
	private double m20;
	private double m40;
	private double m45;
	private String nilValue;

	/**
	 * @return the type
	 */
	@AuditLoggable(fieldName = "Surcharge", displayName = "Surcharge")
	public String getType() {
		return Type;
	}

	/**
	 * @return the d20
	 */
	@AuditLoggable(fieldName = "D20", displayName = "D20")
	public double getD20() {
		return d20;
	}

	/**
	 * @return the d40
	 */
	@AuditLoggable(fieldName = "D40", displayName = "D40")
	public double getD40() {
		return d40;
	}

	/**
	 * @return the d45
	 */
	@AuditLoggable(fieldName = "D45", displayName = "D45")
	public double getD45() {
		return d45;
	}

	/**
	 * @return the m20
	 */
	@AuditLoggable(fieldName = "M20", displayName = "M20")
	public double getM20() {
		return m20;
	}

	/**
	 * @return the m40
	 */
	@AuditLoggable(fieldName = "D20", displayName = "D20")
	public double getM40() {
		return m40;
	}

	/**
	 * @return the m45
	 */
	@AuditLoggable(fieldName = "M45", displayName = "M45")
	public double getM45() {
		return m45;
	}

	/**
	 * @return the nilValue
	 */
	@AuditLoggable(fieldName = "NIL_VAL", displayName = "NIL_VAL")
	public String getNilValue() {
		return nilValue;
	}

	/**
	 * @param type
	 *            the type to set
	 */
	public void setType(String type) {
		Type = type;
	}

	/**
	 * @param d20
	 *            the d20 to set
	 */
	public void setD20(double d20) {
		this.d20 = d20;
	}

	/**
	 * @param d40
	 *            the d40 to set
	 */
	public void setD40(double d40) {
		this.d40 = d40;
	}

	/**
	 * @param d45
	 *            the d45 to set
	 */
	public void setD45(double d45) {
		this.d45 = d45;
	}

	/**
	 * @param m20
	 *            the m20 to set
	 */
	public void setM20(double m20) {
		this.m20 = m20;
	}

	/**
	 * @param m40
	 *            the m40 to set
	 */
	public void setM40(double m40) {
		this.m40 = m40;
	}

	/**
	 * @param m45
	 *            the m45 to set
	 */
	public void setM45(double m45) {
		this.m45 = m45;
	}

	/**
	 * @param nilValue
	 *            the nilValue to set
	 */
	public void setNilValue(String nilValue) {
		this.nilValue = nilValue;
	}

}
