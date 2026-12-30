package com.feedertech.reports.finance.profitandloss;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ProfitLossResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<ProfitAndLossBean> profitLossIncomeBean;
	private List<ProfitAndLossBean> profitLossExpensesBean;
	public ArrayList<ProfitAndLossBean> alResultTree;
	
	private double dSalesRevenueTotal;
	private double dCostOfSalesTotal;
	private double dOtherIncome;
	private double dAdminExpense;
	private double dOtherExpense;
	private double dFinanceCost;
	private double dEbitda;
	private double depreciation;
	private double interest;
	private double netResult;
	
	private List<ProfitAndLossBean> lSalesRevenue;
	private List<ProfitAndLossBean> lCostOfSales;
	private List<ProfitAndLossBean> lOtherIncome;
	private List<ProfitAndLossBean> lAdminExpense;
	private List<ProfitAndLossBean> lOtherExpense;
	private List<ProfitAndLossBean> lFinanceCost;
	
	

	public List<ProfitAndLossBean> getProfitLossIncomeBean() {
		return profitLossIncomeBean;
	}

	public void setProfitLossIncomeBean(List<ProfitAndLossBean> profitLossIncomeBean) {
		this.profitLossIncomeBean = profitLossIncomeBean;
	}

	public List<ProfitAndLossBean> getProfitLossExpensesBean() {
		return profitLossExpensesBean;
	}

	public void setProfitLossExpensesBean(List<ProfitAndLossBean> profitLossExpensesBean) {
		this.profitLossExpensesBean = profitLossExpensesBean;
	}

	public ArrayList<ProfitAndLossBean> getAlResultTree() {
		return alResultTree;
	}

	public void setAlResultTree(ArrayList<ProfitAndLossBean> alResultTree) {
		this.alResultTree = alResultTree;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	public List<ProfitAndLossBean> getlSalesRevenue() {
		return lSalesRevenue;
	}

	public void setlSalesRevenue(List<ProfitAndLossBean> lSalesRevenue) {
		this.lSalesRevenue = lSalesRevenue;
	}

	
	public double getdSalesRevenueTotal() {
		return dSalesRevenueTotal;
	}

	public void setdSalesRevenueTotal(double dSalesRevenueTotal) {
		this.dSalesRevenueTotal = dSalesRevenueTotal;
	}

	public double getdCostOfSalesTotal() {
		return dCostOfSalesTotal;
	}

	public void setdCostOfSalesTotal(double dCostOfSalesTotal) {
		this.dCostOfSalesTotal = dCostOfSalesTotal;
	}

	public List<ProfitAndLossBean> getlCostOfSales() {
		return lCostOfSales;
	}

	public void setlCostOfSales(List<ProfitAndLossBean> lCostOfSales) {
		this.lCostOfSales = lCostOfSales;
	}

	public double getdOtherIncome() {
		return dOtherIncome;
	}

	public void setdOtherIncome(double dOtherIncome) {
		this.dOtherIncome = dOtherIncome;
	}

	public List<ProfitAndLossBean> getlOtherIncome() {
		return lOtherIncome;
	}

	public void setlOtherIncome(List<ProfitAndLossBean> lOtherIncome) {
		this.lOtherIncome = lOtherIncome;
	}

	public double getdAdminExpense() {
		return dAdminExpense;
	}

	public void setdAdminExpense(double dAdminExpense) {
		this.dAdminExpense = dAdminExpense;
	}

	public List<ProfitAndLossBean> getlAdminExpense() {
		return lAdminExpense;
	}

	public void setlAdminExpense(List<ProfitAndLossBean> lAdminExpense) {
		this.lAdminExpense = lAdminExpense;
	}

	public double getdOtherExpense() {
		return dOtherExpense;
	}

	public void setdOtherExpense(double dOtherExpense) {
		this.dOtherExpense = dOtherExpense;
	}

	public List<ProfitAndLossBean> getlOtherExpense() {
		return lOtherExpense;
	}

	public void setlOtherExpense(List<ProfitAndLossBean> lOtherExpense) {
		this.lOtherExpense = lOtherExpense;
	}

	public double getdFinanceCost() {
		return dFinanceCost;
	}

	public void setdFinanceCost(double dFinanceCost) {
		this.dFinanceCost = dFinanceCost;
	}

	public List<ProfitAndLossBean> getlFinanceCost() {
		return lFinanceCost;
	}

	public void setlFinanceCost(List<ProfitAndLossBean> lFinanceCost) {
		this.lFinanceCost = lFinanceCost;
	}

	public double getdEbitda() {
		return dEbitda;
	}

	public void setdEbitda(double dEbitda) {
		this.dEbitda = dEbitda;
	}

	public double getDepreciation() {
		return depreciation;
	}

	public void setDepreciation(double depreciation) {
		this.depreciation = depreciation;
	}

	public double getInterest() {
		return interest;
	}

	public void setInterest(double interest) {
		this.interest = interest;
	}

	public double getNetResult() {
		return netResult;
	}

	public void setNetResult(double netResult) {
		this.netResult = netResult;
	}

	
	
}
