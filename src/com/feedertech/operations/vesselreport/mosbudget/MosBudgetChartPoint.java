package com.feedertech.operations.vesselreport.mosbudget;

import java.math.BigDecimal;

/** Budget and actual totals of one chart bar group: a month, a quarter or the year to date. Cost is the operation cost. */
public class MosBudgetChartPoint {

	private String label;
	private BigDecimal budgetTeu;
	private BigDecimal actualTeu;
	private BigDecimal budgetRevenue;
	private BigDecimal actualRevenue;
	private BigDecimal budgetCost;
	private BigDecimal actualCost;
	private BigDecimal budgetAdmin;
	private BigDecimal actualAdmin;
	private BigDecimal budgetTotalCost;
	private BigDecimal actualTotalCost;
	/** Revenue less total cost (operation + admin). */
	private BigDecimal budgetProfit;
	private BigDecimal actualProfit;

	public BigDecimal getBudgetAdmin() {
		return budgetAdmin;
	}

	public void setBudgetAdmin(BigDecimal budgetAdmin) {
		this.budgetAdmin = budgetAdmin;
	}

	public BigDecimal getActualAdmin() {
		return actualAdmin;
	}

	public void setActualAdmin(BigDecimal actualAdmin) {
		this.actualAdmin = actualAdmin;
	}

	public BigDecimal getBudgetTotalCost() {
		return budgetTotalCost;
	}

	public void setBudgetTotalCost(BigDecimal budgetTotalCost) {
		this.budgetTotalCost = budgetTotalCost;
	}

	public BigDecimal getActualTotalCost() {
		return actualTotalCost;
	}

	public void setActualTotalCost(BigDecimal actualTotalCost) {
		this.actualTotalCost = actualTotalCost;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public BigDecimal getBudgetTeu() {
		return budgetTeu;
	}

	public void setBudgetTeu(BigDecimal budgetTeu) {
		this.budgetTeu = budgetTeu;
	}

	public BigDecimal getActualTeu() {
		return actualTeu;
	}

	public void setActualTeu(BigDecimal actualTeu) {
		this.actualTeu = actualTeu;
	}

	public BigDecimal getBudgetRevenue() {
		return budgetRevenue;
	}

	public void setBudgetRevenue(BigDecimal budgetRevenue) {
		this.budgetRevenue = budgetRevenue;
	}

	public BigDecimal getActualRevenue() {
		return actualRevenue;
	}

	public void setActualRevenue(BigDecimal actualRevenue) {
		this.actualRevenue = actualRevenue;
	}

	public BigDecimal getBudgetCost() {
		return budgetCost;
	}

	public void setBudgetCost(BigDecimal budgetCost) {
		this.budgetCost = budgetCost;
	}

	public BigDecimal getActualCost() {
		return actualCost;
	}

	public void setActualCost(BigDecimal actualCost) {
		this.actualCost = actualCost;
	}

	public BigDecimal getBudgetProfit() {
		return budgetProfit;
	}

	public void setBudgetProfit(BigDecimal budgetProfit) {
		this.budgetProfit = budgetProfit;
	}

	public BigDecimal getActualProfit() {
		return actualProfit;
	}

	public void setActualProfit(BigDecimal actualProfit) {
		this.actualProfit = actualProfit;
	}
}
