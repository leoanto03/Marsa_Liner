package com.feedertech.finance.transaction.jvaccounts.jvAgreement;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "JV_ACCT_DTL_NEW", formCode = "F0211")
public class JointVentureAgreementDetailBean {

	private String fromPort;
	private String toPort;
	private double tuesAllocation;
	private double weightAllocation;
	private String legSelection;

	private double grandTotal;
	private double costPerTue;

	private int m20;
	private int m40;
	private int m45;
	private int d20;
	private int d40;
	private int d45;
	private int r20;
	private int r40;
	private int oog20;
	private int oog40;
	private int ri20;
	private int ri40;

	private int mh40;
	private int dh40;
	private int rh40;

	private int di20;
	private int di40;

	private int oogSlot;
	private int totalCon20s;
	private int totalCon40s;

	@AuditLoggable(fieldName = "from_port", displayName = "From Port")
	public String getFromPort() {
		return fromPort;
	}

	public void setFromPort(String fromPort) {
		this.fromPort = fromPort;
	}

	@AuditLoggable(fieldName = "to_port", displayName = "To Port")
	public String getToPort() {
		return toPort;
	}

	public void setToPort(String toPort) {
		this.toPort = toPort;
	}

	@AuditLoggable(fieldName = "tues_allocation", displayName = "Tues Allocation")
	public double getTuesAllocation() {
		return tuesAllocation;
	}

	public void setTuesAllocation(double tuesAllocation) {
		this.tuesAllocation = tuesAllocation;
	}

	@AuditLoggable(fieldName = "weight_allocation", displayName = "Weight Allocation")
	public double getWeightAllocation() {
		return weightAllocation;
	}

	public void setWeightAllocation(double weightAllocation) {
		this.weightAllocation = weightAllocation;
	}

	@AuditLoggable(fieldName = "LEG_DEC", displayName = "Leg Selection")
	public String getLegSelection() {
		return legSelection;
	}

	public void setLegSelection(String legSelection) {
		this.legSelection = legSelection;
	}

	@AuditLoggable(fieldName = "TOTAL_TUES", displayName = "Grand Total")
	public double getGrandTotal() {
		return grandTotal;
	}

	public void setGrandTotal(double grandTotal) {
		this.grandTotal = grandTotal;
	}

	@AuditLoggable(fieldName = "COST_TUES", displayName = "Cost Per Tues")
	public double getCostPerTue() {
		return costPerTue;
	}

	public void setCostPerTue(double costPerTue) {
		this.costPerTue = costPerTue;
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

	@AuditLoggable(fieldName = "m45", displayName = "M45")
	public int getM45() {
		return m45;
	}

	public void setM45(int m45) {
		this.m45 = m45;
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

	@AuditLoggable(fieldName = "d45", displayName = "D45")
	public int getD45() {
		return d45;
	}

	public void setD45(int d45) {
		this.d45 = d45;
	}

	@AuditLoggable(fieldName = "r20", displayName = "R20")
	public int getR20() {
		return r20;
	}

	public void setR20(int r20) {
		this.r20 = r20;
	}

	@AuditLoggable(fieldName = "r40", displayName = "R40")
	public int getR40() {
		return r40;
	}

	public void setR40(int r40) {
		this.r40 = r40;
	}

	@AuditLoggable(fieldName = "oog20", displayName = "OOG20")
	public int getOog20() {
		return oog20;
	}

	public void setOog20(int oog20) {
		this.oog20 = oog20;
	}

	@AuditLoggable(fieldName = "oog40", displayName = "OOG40")
	public int getOog40() {
		return oog40;
	}

	public void setOog40(int oog40) {
		this.oog40 = oog40;
	}

	@AuditLoggable(fieldName = "ri20", displayName = "RI20")
	public int getRi20() {
		return ri20;
	}

	public void setRi20(int ri20) {
		this.ri20 = ri20;
	}

	@AuditLoggable(fieldName = "ri40", displayName = "RI40")
	public int getRi40() {
		return ri40;
	}

	public void setRi40(int ri40) {
		this.ri40 = ri40;
	}

	@AuditLoggable(fieldName = "mh40", displayName = "MH40")
	public int getMh40() {
		return mh40;
	}

	public void setMh40(int mh40) {
		this.mh40 = mh40;
	}

	@AuditLoggable(fieldName = "dh40", displayName = "DH40")
	public int getDh40() {
		return dh40;
	}

	public void setDh40(int dh40) {
		this.dh40 = dh40;
	}

	@AuditLoggable(fieldName = "rh40", displayName = "RH40")
	public int getRh40() {
		return rh40;
	}

	public void setRh40(int rh40) {
		this.rh40 = rh40;
	}

	@AuditLoggable(fieldName = "di20", displayName = "DI20")
	public int getDi20() {
		return di20;
	}

	public void setDi20(int di20) {
		this.di20 = di20;
	}

	@AuditLoggable(fieldName = "di40", displayName = "DI40")
	public int getDi40() {
		return di40;
	}

	public void setDi40(int di40) {
		this.di40 = di40;
	}

	@AuditLoggable(fieldName = "oog_slot_loss", displayName = "OOG SLOT")
	public int getOogSlot() {
		return oogSlot;
	}

	public void setOogSlot(int oogSlot) {
		this.oogSlot = oogSlot;
	}

	@AuditLoggable(fieldName = "total_20", displayName = "20s")
	public int getTotalCon20s() {
		return totalCon20s;
	}

	public void setTotalCon20s(int totalCon20s) {
		this.totalCon20s = totalCon20s;
	}

	@AuditLoggable(fieldName = "total_40", displayName = "40s")
	public int getTotalCon40s() {
		return totalCon40s;
	}

	public void setTotalCon40s(int totalCon40s) {
		this.totalCon40s = totalCon40s;
	}

}
