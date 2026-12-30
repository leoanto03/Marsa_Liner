package com.feedertech.finance.controlscreen.closingaccounts;

import java.io.Serializable;
import java.util.List;

public class ClosingAccountsInExBean implements Serializable {
	private String id;
	private String text;
	private String wkfromdate;
	private String wktodate;
	private String finfromdate;
	private String fintodate;
	private String type;
	private String accCode;
	private String accName;
	private String debit;
	private String credit;
	private String balance;
	private String subgroupcode;
	private String localdebit;
	private String localcredit;
	private String localbalance;
	private String voyage;
	private String jvNumber;

	public String closingAccountName;
	public String closingAccountCode;
	public String fromDate;
	public String toDate;
	public String accountType;

	public String accountHeadCode;
	public String accountHeadName;

	public String subGroupCode;
	public String localCredit;
	public String localDebit;
	public String localBalance;
	private String groupHeadCode;
	private String companyCode;
	private List<ClosingAccountsInExBean> detaillist;
	private List<ClosingAccountsInExBean> rowcollectionList;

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

	public String getWkfromdate() {
		return wkfromdate;
	}

	public void setWkfromdate(String wkfromdate) {
		this.wkfromdate = wkfromdate;
	}

	public String getWktodate() {
		return wktodate;
	}

	public void setWktodate(String wktodate) {
		this.wktodate = wktodate;
	}

	public String getFinfromdate() {
		return finfromdate;
	}

	public void setFinfromdate(String finfromdate) {
		this.finfromdate = finfromdate;
	}

	public String getFintodate() {
		return fintodate;
	}

	public void setFintodate(String fintodate) {
		this.fintodate = fintodate;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getAccCode() {
		return accCode;
	}

	public void setAccCode(String accCode) {
		this.accCode = accCode;
	}

	public String getAccName() {
		return accName;
	}

	public void setAccName(String accName) {
		this.accName = accName;
	}

	public String getDebit() {
		return debit;
	}

	public void setDebit(String debit) {
		this.debit = debit;
	}

	public String getCredit() {
		return credit;
	}

	public void setCredit(String credit) {
		this.credit = credit;
	}

	public String getBalance() {
		return balance;
	}

	public void setBalance(String balance) {
		this.balance = balance;
	}

	public String getSubgroupcode() {
		return subgroupcode;
	}

	public void setSubgroupcode(String subgroupcode) {
		this.subgroupcode = subgroupcode;
	}

	public String getLocaldebit() {
		return localdebit;
	}

	public void setLocaldebit(String localdebit) {
		this.localdebit = localdebit;
	}

	public String getLocalcredit() {
		return localcredit;
	}

	public void setLocalcredit(String localcredit) {
		this.localcredit = localcredit;
	}

	public String getLocalbalance() {
		return localbalance;
	}

	public void setLocalbalance(String localbalance) {
		this.localbalance = localbalance;
	}

	public List<ClosingAccountsInExBean> getDetaillist() {
		return detaillist;
	}

	public void setDetaillist(List<ClosingAccountsInExBean> detaillist) {
		this.detaillist = detaillist;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getJvNumber() {
		return jvNumber;
	}

	public void setJvNumber(String jvNumber) {
		this.jvNumber = jvNumber;
	}

	public String getClosingAccountName() {
		return closingAccountName;
	}

	public void setClosingAccountName(String closingAccountName) {
		this.closingAccountName = closingAccountName;
	}

	public String getClosingAccountCode() {
		return closingAccountCode;
	}

	public void setClosingAccountCode(String closingAccountCode) {
		this.closingAccountCode = closingAccountCode;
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

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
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

	public String getLocalCredit() {
		return localCredit;
	}

	public void setLocalCredit(String localCredit) {
		this.localCredit = localCredit;
	}

	public String getLocalDebit() {
		return localDebit;
	}

	public void setLocalDebit(String localDebit) {
		this.localDebit = localDebit;
	}

	public String getLocalBalance() {
		return localBalance;
	}

	public void setLocalBalance(String localBalance) {
		this.localBalance = localBalance;
	}

	public String getGroupHeadCode() {
		return groupHeadCode;
	}

	public void setGroupHeadCode(String groupHeadCode) {
		this.groupHeadCode = groupHeadCode;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public List<ClosingAccountsInExBean> getRowcollectionList() {
		return rowcollectionList;
	}

	public void setRowcollectionList(List<ClosingAccountsInExBean> rowcollectionList) {
		this.rowcollectionList = rowcollectionList;
	}


}
