package com.feedertech.danaos.budgetallocation;

import java.util.List;

public class BudgetAllocationBean {
	private String vesselCode;
	private String vesselName;
	private String fromDate;
	private String toDate;
	private String id;
	private String text;
	private double allocatedTotalAmount;
	private double firstQuarterAmount;
	private double secondQuarterAmount;
	private double thirdQuarterAmount;
	private double fourthQuarterAmount;
	private double actualTotalAmt;
	private double budgetTotalAmt;
	List<BudgetAllocationDtlBean> budgetAllocationDtlBeanList;
	private String vesselCodeList[];
	private String year;
	
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public double getAllocatedTotalAmount() {
		return allocatedTotalAmount;
	}

	public void setAllocatedTotalAmount(double allocatedTotalAmount) {
		this.allocatedTotalAmount = allocatedTotalAmount;
	}

	public double getFirstQuarterAmount() {
		return firstQuarterAmount;
	}

	public void setFirstQuarterAmount(double firstQuarterAmount) {
		this.firstQuarterAmount = firstQuarterAmount;
	}

	public double getSecondQuarterAmount() {
		return secondQuarterAmount;
	}

	public void setSecondQuarterAmount(double secondQuarterAmount) {
		this.secondQuarterAmount = secondQuarterAmount;
	}

	public double getThirdQuarterAmount() {
		return thirdQuarterAmount;
	}

	public void setThirdQuarterAmount(double thirdQuarterAmount) {
		this.thirdQuarterAmount = thirdQuarterAmount;
	}

	public double getFourthQuarterAmount() {
		return fourthQuarterAmount;
	}

	public void setFourthQuarterAmount(double fourthQuarterAmount) {
		this.fourthQuarterAmount = fourthQuarterAmount;
	}

	public List<BudgetAllocationDtlBean> getBudgetAllocationDtlBeanList() {
		return budgetAllocationDtlBeanList;
	}

	public void setBudgetAllocationDtlBeanList(List<BudgetAllocationDtlBean> budgetAllocationDtlBeanList) {
		this.budgetAllocationDtlBeanList = budgetAllocationDtlBeanList;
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

	public double getActualTotalAmt() {
		return actualTotalAmt;
	}

	public void setActualTotalAmt(double actualTotalAmt) {
		this.actualTotalAmt = actualTotalAmt;
	}

	public double getBudgetTotalAmt() {
		return budgetTotalAmt;
	}

	public void setBudgetTotalAmt(double budgetTotalAmt) {
		this.budgetTotalAmt = budgetTotalAmt;
	}

	public String[] getVesselCodeList() {
		return vesselCodeList;
	}

	public void setVesselCodeList(String[] vesselCodeList) {
		this.vesselCodeList = vesselCodeList;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

}
