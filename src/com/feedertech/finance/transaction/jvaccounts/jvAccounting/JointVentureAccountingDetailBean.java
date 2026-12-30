package com.feedertech.finance.transaction.jvaccounts.jvAccounting;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "jv_accounting_dtl", formCode = "F0214")

public class JointVentureAccountingDetailBean {

	private String pol;
	private String pod;
	private String slotCode;
	private String poolQuoteCode;
	private int d20;
	private int d40;
	private int m20;
	private int m40;
	private int unit20;
	private int unit40;
	private int total;
	private double amount;
	List<JointVentureAccountingBean> poolQuoteList;

	@AuditLoggable(fieldName = "pol", displayName = "POL")
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	@AuditLoggable(fieldName = "pod", displayName = "POD")
	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	@AuditLoggable(fieldName = "slot_code", displayName = "Slot Acc")
	public String getSlotCode() {
		return slotCode;
	}

	public void setSlotCode(String slotCode) {
		this.slotCode = slotCode;
	}

	@AuditLoggable(fieldName = "pooling_quote_id", displayName = "Pool Quoto")
	public String getPoolQuoteCode() {
		return poolQuoteCode;
	}

	public void setPoolQuoteCode(String poolQuoteCode) {
		this.poolQuoteCode = poolQuoteCode;
	}

	@AuditLoggable(fieldName = "d20", displayName = "D20")
	public int getD20() {
		return d20;
	}

	public void setD20(int d20) {
		this.d20 = d20;
	}

	@AuditLoggable(fieldName = "d40", displayName = "D40")
	public int getD40() {
		return d40;
	}

	public void setD40(int d40) {
		this.d40 = d40;
	}

	@AuditLoggable(fieldName = "m20", displayName = "M20")
	public int getM20() {
		return m20;
	}

	public void setM20(int m20) {
		this.m20 = m20;
	}

	@AuditLoggable(fieldName = "m40", displayName = "M40")
	public int getM40() {
		return m40;
	}

	public void setM40(int m40) {
		this.m40 = m40;
	}

	@AuditLoggable(fieldName = "total_20", displayName = "20's")
	public int getUnit20() {
		return unit20;
	}

	public void setUnit20(int unit20) {
		this.unit20 = unit20;
	}

	@AuditLoggable(fieldName = "total_40", displayName = "40's")
	public int getUnit40() {
		return unit40;
	}

	public void setUnit40(int unit40) {
		this.unit40 = unit40;
	}

	@AuditLoggable(fieldName = "total_tues", displayName = "total")
	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	@AuditLoggable(fieldName = "revenue_amt", displayName = "Amount")
	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public List<JointVentureAccountingBean> getPoolQuoteList() {
		return poolQuoteList;
	}

	public void setPoolQuoteList(List<JointVentureAccountingBean> poolQuoteList) {
		this.poolQuoteList = poolQuoteList;
	}

}
