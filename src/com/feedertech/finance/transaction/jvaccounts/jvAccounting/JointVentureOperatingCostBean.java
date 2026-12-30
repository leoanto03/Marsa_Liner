package com.feedertech.finance.transaction.jvaccounts.jvAccounting;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "jv_accounting_operating", formCode = "F0214")

public class JointVentureOperatingCostBean {

	private double portCost;
	private double agencyCost;
	private double charterLiability;
	private double sundryExpenses;
	private double otherCost;
	private int bunkerFuelOilQty;
	private double bunkerFuelOilRate;
	private double bunkerFuelOilAmt;
	private int bunkerGasOilQty;
	private double bunkerGasOilRate;
	private double bunkerGasOilAmount;
	private String charterHireCostTime;
	private double charterHireCostRate;
	private double charterHireCostAmount;
	private String offHireCostTime;
	private double offHireCostRate;
	private double offHireCostAmount;
	private int bunkerFOConsumptionQty;
	private double bunkerFOConsumptionRate;
	private double bunkerFOConsumptionAmount;
	private int bunkerGOConsumptionQty;
	private double bunkerGOConsumptionRate;
	private double bunkerGOConsumptionAmount;

	@AuditLoggable(fieldName = "port_cost", displayName = "Port Cost")
	public double getPortCost() {
		return portCost;
	}

	public void setPortCost(double portCost) {
		this.portCost = portCost;
	}

	@AuditLoggable(fieldName = "agency_cost", displayName = "Agency Cost")
	public double getAgencyCost() {
		return agencyCost;
	}

	public void setAgencyCost(double agencyCost) {
		this.agencyCost = agencyCost;
	}

	@AuditLoggable(fieldName = "charters_cost", displayName = "Charters Liability")
	public double getCharterLiability() {
		return charterLiability;
	}

	public void setCharterLiability(double charterLiability) {
		this.charterLiability = charterLiability;
	}

	@AuditLoggable(fieldName = "sun_exp_cost", displayName = "Sundry Expenses")
	public double getSundryExpenses() {
		return sundryExpenses;
	}

	public void setSundryExpenses(double sundryExpenses) {
		this.sundryExpenses = sundryExpenses;
	}

	@AuditLoggable(fieldName = "other_cost", displayName = "Others Cost")
	public double getOtherCost() {
		return otherCost;
	}

	public void setOtherCost(double otherCost) {
		this.otherCost = otherCost;
	}

	@AuditLoggable(fieldName = "bun_fo_qty", displayName = "Bunker Fuel Oil Qty")
	public int getBunkerFuelOilQty() {
		return bunkerFuelOilQty;
	}

	public void setBunkerFuelOilQty(int bunkerFuelOilQty) {
		this.bunkerFuelOilQty = bunkerFuelOilQty;
	}

	@AuditLoggable(fieldName = "bun_fo_rate", displayName = "Bunker Fuel Oil Rate")
	public double getBunkerFuelOilRate() {
		return bunkerFuelOilRate;
	}

	public void setBunkerFuelOilRate(double bunkerFuelOilRate) {
		this.bunkerFuelOilRate = bunkerFuelOilRate;
	}

	@AuditLoggable(fieldName = "bun_fo_amt", displayName = "Bunker Fuel Oil Amount")
	public double getBunkerFuelOilAmt() {
		return bunkerFuelOilAmt;
	}

	public void setBunkerFuelOilAmt(double bunkerFuelOilAmt) {
		this.bunkerFuelOilAmt = bunkerFuelOilAmt;
	}

	@AuditLoggable(fieldName = "bun_go_qty", displayName = "Bunker Gas Oil Qty")
	public int getBunkerGasOilQty() {
		return bunkerGasOilQty;
	}

	public void setBunkerGasOilQty(int bunkerGasOilQty) {
		this.bunkerGasOilQty = bunkerGasOilQty;
	}

	@AuditLoggable(fieldName = "bun_go_rate", displayName = "Bunker Gas Oil Rate")
	public double getBunkerGasOilRate() {
		return bunkerGasOilRate;
	}

	public void setBunkerGasOilRate(double bunkerGasOilRate) {
		this.bunkerGasOilRate = bunkerGasOilRate;
	}

	@AuditLoggable(fieldName = "bun_go_amt", displayName = "Bunker Gas Oil Amount")
	public double getBunkerGasOilAmount() {
		return bunkerGasOilAmount;
	}

	public void setBunkerGasOilAmount(double bunkerGasOilAmount) {
		this.bunkerGasOilAmount = bunkerGasOilAmount;
	}

	@AuditLoggable(fieldName = "charter_hire_dur", displayName = "Charter Hire Cost Time")
	public String getCharterHireCostTime() {
		return charterHireCostTime;
	}

	public void setCharterHireCostTime(String charterHireCostTime) {
		this.charterHireCostTime = charterHireCostTime;
	}

	@AuditLoggable(fieldName = "charter_hire_rate", displayName = "Charter Hire Cost Rate")
	public double getCharterHireCostRate() {
		return charterHireCostRate;
	}

	public void setCharterHireCostRate(double charterHireCostRate) {
		this.charterHireCostRate = charterHireCostRate;
	}

	@AuditLoggable(fieldName = "charter_hire_rate", displayName = "Charter Hire Cost Rate")
	public double getCharterHireCostAmount() {
		return charterHireCostAmount;
	}

	public void setCharterHireCostAmount(double charterHireCostAmount) {
		this.charterHireCostAmount = charterHireCostAmount;
	}

	public String getOffHireCostTime() {
		return offHireCostTime;
	}

	public void setOffHireCostTime(String offHireCostTime) {
		this.offHireCostTime = offHireCostTime;
	}

	public double getOffHireCostRate() {
		return offHireCostRate;
	}

	public void setOffHireCostRate(double offHireCostRate) {
		this.offHireCostRate = offHireCostRate;
	}

	public double getOffHireCostAmount() {
		return offHireCostAmount;
	}

	public void setOffHireCostAmount(double offHireCostAmount) {
		this.offHireCostAmount = offHireCostAmount;
	}

	@AuditLoggable(fieldName = "bun_fo_con_qty", displayName = "Bunker FO Consumption Qty")
	public int getBunkerFOConsumptionQty() {
		return bunkerFOConsumptionQty;
	}

	public void setBunkerFOConsumptionQty(int bunkerFOConsumptionQty) {
		this.bunkerFOConsumptionQty = bunkerFOConsumptionQty;
	}

	@AuditLoggable(fieldName = "bun_fo_con_rate", displayName = "Bunker FO Consumption Rate")
	public double getBunkerFOConsumptionRate() {
		return bunkerFOConsumptionRate;
	}

	public void setBunkerFOConsumptionRate(double bunkerFOConsumptionRate) {
		this.bunkerFOConsumptionRate = bunkerFOConsumptionRate;
	}

	@AuditLoggable(fieldName = "bun_fo_con_amount", displayName = "Bunker FO Consumption Amount")
	public double getBunkerFOConsumptionAmount() {
		return bunkerFOConsumptionAmount;
	}

	public void setBunkerFOConsumptionAmount(double bunkerFOConsumptionAmount) {
		this.bunkerFOConsumptionAmount = bunkerFOConsumptionAmount;
	}

	@AuditLoggable(fieldName = "bun_go_con_qty", displayName = "Bunker GO Consumption Qty")
	public int getBunkerGOConsumptionQty() {
		return bunkerGOConsumptionQty;
	}

	public void setBunkerGOConsumptionQty(int bunkerGOConsumptionQty) {
		this.bunkerGOConsumptionQty = bunkerGOConsumptionQty;
	}

	@AuditLoggable(fieldName = "bun_go_con_rate", displayName = "Bunker GO Consumption Rate")
	public double getBunkerGOConsumptionRate() {
		return bunkerGOConsumptionRate;
	}

	public void setBunkerGOConsumptionRate(double bunkerGOConsumptionRate) {
		this.bunkerGOConsumptionRate = bunkerGOConsumptionRate;
	}

	@AuditLoggable(fieldName = "bun_go_con_amount", displayName = "Bunker GO Consumption Amount")
	public double getBunkerGOConsumptionAmount() {
		return bunkerGOConsumptionAmount;
	}

	public void setBunkerGOConsumptionAmount(double bunkerGOConsumptionAmount) {
		this.bunkerGOConsumptionAmount = bunkerGOConsumptionAmount;
	}

}
