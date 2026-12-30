package com.feedertech.danaos.budgetallocation;

public class BudgetAllocationDtlBean {
	private String vesselId;
	private int year;
	private String budgetCode;
	private String budgetDesc;
	private double allocatedAmount;
	private double firstQuarterAmount;
	private double secondQuarterAmount;
	private double thirdQuarterAmount;
	private double fourthQuarterAmount;
	private double creditAmt;
	private double debitAmt;
	private double actualAmt;
	private String acctHeadCode;
	private String companyCode;
	private String narration;

	public String getBudgetCode() {
		return budgetCode;
	}

	public void setBudgetCode(String budgetCode) {
		this.budgetCode = budgetCode;
	}

	public String getBudgetDesc() {
		return budgetDesc;
	}

	public void setBudgetDesc(String budgetDesc) {
		this.budgetDesc = budgetDesc;
	}

	public double getAllocatedAmount() {
		return allocatedAmount;
	}

	public void setAllocatedAmount(double allocatedAmount) {
		this.allocatedAmount = allocatedAmount;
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

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public double getCreditAmt() {
		return creditAmt;
	}

	public void setCreditAmt(double creditAmt) {
		this.creditAmt = creditAmt;
	}

	public double getDebitAmt() {
		return debitAmt;
	}

	public void setDebitAmt(double debitAmt) {
		this.debitAmt = debitAmt;
	}

	public String getAcctHeadCode() {
		return acctHeadCode;
	}

	public void setAcctHeadCode(String acctHeadCode) {
		this.acctHeadCode = acctHeadCode;
	}

	public double getActualAmt() {
		return actualAmt;
	}

	public void setActualAmt(double actualAmt) {
		this.actualAmt = actualAmt;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	

}
