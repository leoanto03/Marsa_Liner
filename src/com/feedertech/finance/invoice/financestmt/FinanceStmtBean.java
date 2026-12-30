package com.feedertech.finance.invoice.financestmt;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.UserRightsProperties;

public class FinanceStmtBean extends UserRightsProperties implements Serializable {
 
	private String filename;
	

	private String groupHeadCode;
	private String groupHeadName;
	private double creditAmount;
	private double debitAmount;
	private double amount;
	private String fromDate;
	private String toDate;
	private String company;

	private List<FinanceStmtBean> lGroupHeadLevelList;
	private List<FinanceStmtBean> lSubGroupLevelList;
	private List<FinanceStmtBean> lAccountHeadLevelList;

	// code added for new format
	
	private double groupAmount;
	private String accountHeadCode;
	private String accountHeadName;
	private String subGroupCode;
	private String financeyear;
	
	private double currentAmount;
	private double previousAmount;
	private double currentgroupAmount;
	private double previousgroupAmount;
	private String custname;
	private String companytype;
	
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
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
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
	public double getCreditAmount() {
		return creditAmount;
	}
	public void setCreditAmount(double creditAmount) {
		this.creditAmount = creditAmount;
	}
	public double getDebitAmount() {
		return debitAmount;
	}
	public void setDebitAmount(double debitAmount) {
		this.debitAmount = debitAmount;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public List<FinanceStmtBean> getlGroupHeadLevelList() {
		return lGroupHeadLevelList;
	}
	public void setlGroupHeadLevelList(List<FinanceStmtBean> lGroupHeadLevelList) {
		this.lGroupHeadLevelList = lGroupHeadLevelList;
	}
	public List<FinanceStmtBean> getlSubGroupLevelList() {
		return lSubGroupLevelList;
	}
	public void setlSubGroupLevelList(List<FinanceStmtBean> lSubGroupLevelList) {
		this.lSubGroupLevelList = lSubGroupLevelList;
	}
	public List<FinanceStmtBean> getlAccountHeadLevelList() {
		return lAccountHeadLevelList;
	}
	public void setlAccountHeadLevelList(List<FinanceStmtBean> lAccountHeadLevelList) {
		this.lAccountHeadLevelList = lAccountHeadLevelList;
	}
	public double getGroupAmount() {
		return groupAmount;
	}
	public void setGroupAmount(double groupAmount) {
		this.groupAmount = groupAmount;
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
	public String getFinanceyear() {
		return financeyear;
	}
	public void setFinanceyear(String financeyear) {
		this.financeyear = financeyear;
	}
	public double getCurrentAmount() {
		return currentAmount;
	}
	public void setCurrentAmount(double currentAmount) {
		this.currentAmount = currentAmount;
	}
	public double getPreviousAmount() {
		return previousAmount;
	}
	public void setPreviousAmount(double previousAmount) {
		this.previousAmount = previousAmount;
	}
	public double getCurrentgroupAmount() {
		return currentgroupAmount;
	}
	public void setCurrentgroupAmount(double currentgroupAmount) {
		this.currentgroupAmount = currentgroupAmount;
	}
	public double getPreviousgroupAmount() {
		return previousgroupAmount;
	}
	public void setPreviousgroupAmount(double previousgroupAmount) {
		this.previousgroupAmount = previousgroupAmount;
	}
	public String getCustname() {
		return custname;
	}
	public void setCustname(String custname) {
		this.custname = custname;
	}
	public String getCompanytype() {
		return companytype;
	}
	public void setCompanytype(String companytype) {
		this.companytype = companytype;
	}
 
	
	
}
