package com.feedertech.reports.finance.balanceSheet;

import java.util.List;

public class BalanceSheetBean {

	private String company;

	private String description;

	private String toDate;
	private String groupHeadCode;
	private String groupHeadName;
	private String groupHeadType;
	private Double amountnew;
	private String grouptype;
	
	private double amount;
	
	private double roundedamount;


public double getRoundedamount() {
		return roundedamount;
	}

	public void setRoundedamount(double roundedamount) {
		this.roundedamount = roundedamount;
	}

private double total;



	private double balance;

	private List<BalanceSheetBean> lGroupHeadLevelList;
	private List<BalanceSheetBean> lSubGroupLevelList;
	private List<BalanceSheetBean> lAccountHeadLevelList;

	// code added for new format
	
	private double groupAmount;
	private String accountHeadCode;
	private String accountHeadName;
	private String subGroupCode;
	
	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}
 

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getGroupHeadCode() {
		return groupHeadCode;
	}

	public void setGroupHeadCode(String groupHeadCode) {
		this.groupHeadCode = groupHeadCode;
	}

	public String getGroupHeadName() {
		return groupHeadName;
	}

	public void setGroupHeadName(String groupHeadName) {
		this.groupHeadName = groupHeadName;
	}

	public String getGroupHeadType() {
		return groupHeadType;
	}

	public void setGroupHeadType(String groupHeadType) {
		this.groupHeadType = groupHeadType;
	}

	

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public List<BalanceSheetBean> getlGroupHeadLevelList() {
		return lGroupHeadLevelList;
	}

	public void setlGroupHeadLevelList(List<BalanceSheetBean> lGroupHeadLevelList) {
		this.lGroupHeadLevelList = lGroupHeadLevelList;
	}

	public List<BalanceSheetBean> getlSubGroupLevelList() {
		return lSubGroupLevelList;
	}

	public void setlSubGroupLevelList(List<BalanceSheetBean> lSubGroupLevelList) {
		this.lSubGroupLevelList = lSubGroupLevelList;
	}

	public List<BalanceSheetBean> getlAccountHeadLevelList() {
		return lAccountHeadLevelList;
	}

	public void setlAccountHeadLevelList(List<BalanceSheetBean> lAccountHeadLevelList) {
		this.lAccountHeadLevelList = lAccountHeadLevelList;
	}

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public String getSubGroupCode() {
		return subGroupCode;
	}

	public void setSubGroupCode(String subGroupCode) {
		this.subGroupCode = subGroupCode;
	}

	public double getGroupAmount() {
		return groupAmount;
	}

	public void setGroupAmount(double groupAmount) {
		this.groupAmount = groupAmount;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getAmountnew() {
		return amountnew;
	}

	public void setAmountnew(Double amountnew) {
		this.amountnew = amountnew;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public String getGrouptype() {
		return grouptype;
	}

	public void setGrouptype(String grouptype) {
		this.grouptype = grouptype;
	}

	





	


	

	
}
