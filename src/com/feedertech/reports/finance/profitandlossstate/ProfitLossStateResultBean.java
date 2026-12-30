package com.feedertech.reports.finance.profitandlossstate;


import java.io.Serializable;
import java.util.List;
import java.util.Map;

import com.feedertech.common.util.BasicResultBean;

public class ProfitLossStateResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

/*	private List<ProfitAndLossBean> profitLossIncomeBean;
	private List<ProfitAndLossBean> profitLossExpensesBean;
	public ArrayList<ProfitAndLossBean> alResultTree;*/
	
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
	private String messgage;

	private List<Map<String, Object>> volumetues;
	private List<Map<String, Object>> income;
	private List<Map<String, Object>> expense;
	private List<Map<String, Object>> totalIncome;
	private List<Map<String, Object>> totalExpense;
	
	
	
	
	public String getMessgage() {
		return messgage;
	}

	public void setMessgage(String messgage) {
		this.messgage = messgage;
	}

	public List<Map<String, Object>> getMonthwiseTotal() {
		return monthwiseTotal;
	}

	public void setMonthwiseTotal(List<Map<String, Object>> monthwiseTotal) {
		this.monthwiseTotal = monthwiseTotal;
	}

	private List<Map<Object, Long>> incomeTotal;
	private List<Map<Object, Long>> expenseTotal;
	
	private List<Map<String, Object>> monthwiseTotal;
	private List<Map<String, Object>> priorDetails;
	private List<Map<String, Object>> viewFinalTotal;
	
	public List<Map<String, Object>> getViewFinalTotal() {
		return viewFinalTotal;
	}

	public void setViewFinalTotal(List<Map<String, Object>> viewFinalTotal) {
		this.viewFinalTotal = viewFinalTotal;
	}

	public List<Map<String, Object>> getPriorDetails() {
		return priorDetails;
	}

	public void setPriorDetails(List<Map<String, Object>> priorDetails) {
		this.priorDetails = priorDetails;
	}

	public List<Map<Object, Long>> getIncomeTotal() {
		return incomeTotal;
	}

	public void setIncomeTotal(List<Map<Object, Long>> incomeTotal) {
		this.incomeTotal = incomeTotal;
	}

	public List<Map<Object, Long>> getExpenseTotal() {
		return expenseTotal;
	}

	public void setExpenseTotal(List<Map<Object, Long>> expenseTotal) {
		this.expenseTotal = expenseTotal;
	}

	public String[] getHeaders() {
		return headers;
	}

	public List<Map<String, Object>> getIncome() {
		return income;
	}

	public void setIncome(List<Map<String, Object>> income) {
		this.income = income;
	}

	public List<Map<String, Object>> getExpense() {
		return expense;
	}

	public void setExpense(List<Map<String, Object>> expense) {
		this.expense = expense;
	}

	public List<Map<String, Object>> getTotalIncome() {
		return totalIncome;
	}

	public void setTotalIncome(List<Map<String, Object>> totalIncome) {
		this.totalIncome = totalIncome;
	}

	public List<Map<String, Object>> getTotalExpense() {
		return totalExpense;
	}

	public void setTotalExpense(List<Map<String, Object>> totalExpense) {
		this.totalExpense = totalExpense;
	}

	public void setHeaders(String[] headers) {
		this.headers = headers;
	}

	private List<Map<String, Object>> sectorwise;
	
	private String[] headers;
	
	




	public List<Map<String, Object>> getSectorwise() {
		return sectorwise;
	}

	public void setSectorwise(List<Map<String, Object>> sectorwise) {
		this.sectorwise = sectorwise;
	}

	public List<Map<String, Object>> getVolumetues() {
		return volumetues;
	}

	public void setVolumetues(List<Map<String, Object>> volumetues) {
		this.volumetues = volumetues;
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

	/*public List<ProfitAndLossBean> getlCostOfSales() {
		return lCostOfSales;
	}

	public void setlCostOfSales(List<ProfitAndLossBean> lCostOfSales) {
		this.lCostOfSales = lCostOfSales;
	}*/

	public double getdOtherIncome() {
		return dOtherIncome;
	}

	public void setdOtherIncome(double dOtherIncome) {
		this.dOtherIncome = dOtherIncome;
	}

	/*public List<ProfitAndLossBean> getlOtherIncome() {
		return lOtherIncome;
	}

	public void setlOtherIncome(List<ProfitAndLossBean> lOtherIncome) {
		this.lOtherIncome = lOtherIncome;
	}*/

	public double getdAdminExpense() {
		return dAdminExpense;
	}

	public void setdAdminExpense(double dAdminExpense) {
		this.dAdminExpense = dAdminExpense;
	}

	/*public List<ProfitAndLossBean> getlAdminExpense() {
		return lAdminExpense;
	}

	public void setlAdminExpense(List<ProfitAndLossBean> lAdminExpense) {
		this.lAdminExpense = lAdminExpense;
	}*/

	public double getdOtherExpense() {
		return dOtherExpense;
	}

	public void setdOtherExpense(double dOtherExpense) {
		this.dOtherExpense = dOtherExpense;
	}

	/*public List<ProfitAndLossBean> getlOtherExpense() {
		return lOtherExpense;
	}

	public void setlOtherExpense(List<ProfitAndLossBean> lOtherExpense) {
		this.lOtherExpense = lOtherExpense;
	}*/

	public double getdFinanceCost() {
		return dFinanceCost;
	}

	public void setdFinanceCost(double dFinanceCost) {
		this.dFinanceCost = dFinanceCost;
	}

	/*public List<ProfitAndLossBean> getlFinanceCost() {
		return lFinanceCost;
	}

	public void setlFinanceCost(List<ProfitAndLossBean> lFinanceCost) {
		this.lFinanceCost = lFinanceCost;
	}*/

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
