package com.feedertech.reports.finance.staffLedger;

import java.util.List;

public class StaffLedgerBean {

	private String mainAccountCode;
	private String mainAccountName;
	private String subAccountCode;
	private String subAccountName;
	private String employeeCode;
	private String employeeName;
	private String transactionNo;
	private String transactionDate;
	private double bcDebit;
	private double bcCredit;
	private double tcDebit;
	private double tcCredit;
	private String currency;
	private double exchangeRate;
	private String narration;
	private String chequeNo;

	private String fromCode;
	private String toCode;
	private String fromDate;
	private String toDate;
	private String filterEmployeeCode;
	private String companyName;
	private String companyCode; 
	private String department;
	private String position;
	private double currentBalance;
	private double openingBalance;
	private double closingBalance;
	private double totalBCCredit;
	private double totalBCDebit;

	private double totalBCAmount;
	private double totalTCAmount;

	private double openingBalanceBC;
	private double openingBalanceTC;
	private double closingBalanceBC;
	private double closingBalanceTC;
	private double bcAmount;
	private double tcAmount;

	List<StaffLedgerBean> lStaffHdrList;
	List<StaffLedgerBean> lStaffDtlList;
	
	private String isActive;
	private String status;
	private String company;

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getEmployeeCode() {
		return employeeCode;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public String getTransactionNo() {
		return transactionNo;
	}

	public String getTransactionDate() {
		return transactionDate;
	}

	public double getBcDebit() {
		return bcDebit;
	}

	public double getBcCredit() {
		return bcCredit;
	}

	public double getTcDebit() {
		return tcDebit;
	}

	public double getTcCredit() {
		return tcCredit;
	}

	public String getCurrency() {
		return currency;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public String getNarration() {
		return narration;
	}

	public String getChequeNo() {
		return chequeNo;
	}

	public String getFromCode() {
		return fromCode;
	}

	public String getToCode() {
		return toCode;
	}

	public String getFromDate() {
		return fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public String getFilterEmployeeCode() {
		return filterEmployeeCode;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public double getCurrentBalance() {
		return currentBalance;
	}

	public double getOpeningBalance() {
		return openingBalance;
	}

	public double getClosingBalance() {
		return closingBalance;
	}

	public double getTotalBCCredit() {
		return totalBCCredit;
	}

	public double getTotalBCDebit() {
		return totalBCDebit;
	}

	public double getTotalBCAmount() {
		return totalBCAmount;
	}

	public double getTotalTCAmount() {
		return totalTCAmount;
	}

	public List<StaffLedgerBean> getlStaffDtlList() {
		return lStaffDtlList;
	}

	public void setEmployeeCode(String employeeCode) {
		this.employeeCode = employeeCode;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public void setTransactionNo(String transactionNo) {
		this.transactionNo = transactionNo;
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public void setBcDebit(double bcDebit) {
		this.bcDebit = bcDebit;
	}

	public void setBcCredit(double bcCredit) {
		this.bcCredit = bcCredit;
	}

	public void setTcDebit(double tcDebit) {
		this.tcDebit = tcDebit;
	}

	public void setTcCredit(double tcCredit) {
		this.tcCredit = tcCredit;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	public void setChequeNo(String chequeNo) {
		this.chequeNo = chequeNo;
	}

	public void setFromCode(String fromCode) {
		this.fromCode = fromCode;
	}

	public void setToCode(String toCode) {
		this.toCode = toCode;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public void setFilterEmployeeCode(String filterEmployeeCode) {
		this.filterEmployeeCode = filterEmployeeCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public void setCurrentBalance(double currentBalance) {
		this.currentBalance = currentBalance;
	}

	public void setOpeningBalance(double openingBalance) {
		this.openingBalance = openingBalance;
	}

	public void setClosingBalance(double closingBalance) {
		this.closingBalance = closingBalance;
	}

	public void setTotalBCCredit(double totalBCCredit) {
		this.totalBCCredit = totalBCCredit;
	}

	public void setTotalBCDebit(double totalBCDebit) {
		this.totalBCDebit = totalBCDebit;
	}

	public void setTotalBCAmount(double totalBCAmount) {
		this.totalBCAmount = totalBCAmount;
	}

	public void setTotalTCAmount(double totalTCAmount) {
		this.totalTCAmount = totalTCAmount;
	}

	public void setlStaffDtlList(List<StaffLedgerBean> lStaffDtlList) {
		this.lStaffDtlList = lStaffDtlList;
	}

	public double getOpeningBalanceBC() {
		return openingBalanceBC;
	}

	public void setOpeningBalanceBC(double openingBalanceBC) {
		this.openingBalanceBC = openingBalanceBC;
	}

	public double getOpeningBalanceTC() {
		return openingBalanceTC;
	}

	public void setOpeningBalanceTC(double openingBalanceTC) {
		this.openingBalanceTC = openingBalanceTC;
	}

	public double getClosingBalanceBC() {
		return closingBalanceBC;
	}

	public void setClosingBalanceBC(double closingBalanceBC) {
		this.closingBalanceBC = closingBalanceBC;
	}

	public double getClosingBalanceTC() {
		return closingBalanceTC;
	}

	public void setClosingBalanceTC(double closingBalanceTC) {
		this.closingBalanceTC = closingBalanceTC;
	}

	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	public List<StaffLedgerBean> getlStaffHdrList() {
		return lStaffHdrList;
	}

	public void setlStaffHdrList(List<StaffLedgerBean> lStaffHdrList) {
		this.lStaffHdrList = lStaffHdrList;
	}

	public String getMainAccountCode() {
		return mainAccountCode;
	}

	public void setMainAccountCode(String mainAccountCode) {
		this.mainAccountCode = mainAccountCode;
	}

	public String getMainAccountName() {
		return mainAccountName;
	}

	public void setMainAccountName(String mainAccountName) {
		this.mainAccountName = mainAccountName;
	}

	public String getSubAccountCode() {
		return subAccountCode;
	}

	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
	}

	public String getSubAccountName() {
		return subAccountName;
	}

	public void setSubAccountName(String subAccountName) {
		this.subAccountName = subAccountName;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}
	
	

}
