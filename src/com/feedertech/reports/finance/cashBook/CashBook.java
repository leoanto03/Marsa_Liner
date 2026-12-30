package com.feedertech.reports.finance.cashBook;

import java.util.ArrayList;

public class CashBook {
	private String accountCode;
	private String subGroutAcctCode;
	private String accountName;
	private double credit;
	private double debit;
	private String particulars;
	private String ledgerDate;
	private String transactionNo;
	private double currentBalance;
	private double trnsCredit;
	private double trnsDebit;
	private String id;
	private String text;
	private String companyCode;
	private ArrayList objCompanyCodes;
	
	// code added for addtional detail
	private String transactionDate;
	private double bcDebit;
	private double bcCredit;
	private double tcDebit;
	private double tcCredit;
	private String narration;
	private String mainAccountCode;
	private String mainAccountName;
	

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public int getOffsetCount() {
		return offsetCount;
	}

	public void setOffsetCount(int offsetCount) {
		this.offsetCount = offsetCount;
	}

	public int getLimitCount() {
		return limitCount;
	}

	public void setLimitCount(int limitCount) {
		this.limitCount = limitCount;
	}

	private int offsetCount;
	private int limitCount;

	private String fromDate;
	private String toDate;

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

	public String getAccountCode() {
		return accountCode;
	}

	public void setAccountCode(String accountCode) {
		this.accountCode = accountCode;
	}

	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public double getCredit() {
		return credit;
	}

	public void setCredit(double credit) {
		this.credit = credit;
	}

	public double getDebit() {
		return debit;
	}

	public void setDebit(double debit) {
		this.debit = debit;
	}

	public String getLedgerDate() {
		return ledgerDate;
	}

	public void setLedgerDate(String ledgerDate) {
		this.ledgerDate = ledgerDate;
	}

	public String getTransactionNo() {
		return transactionNo;
	}

	public void setTransactionNo(String transactionNo) {
		this.transactionNo = transactionNo;
	}

	public double getCurrentBalance() {
		return currentBalance;
	}

	public void setCurrentBalance(double currentBalance) {
		this.currentBalance = currentBalance;
	}

	public double getTrnsCredit() {
		return trnsCredit;
	}

	public void setTrnsCredit(double trnsCredit) {
		this.trnsCredit = trnsCredit;
	}

	public double getTrnsDebit() {
		return trnsDebit;
	}

	public void setTrnsDebit(double trnsDebit) {
		this.trnsDebit = trnsDebit;
	}

	public String getSubGroutAcctCode() {
		return subGroutAcctCode;
	}

	public void setSubGroutAcctCode(String subGroutAcctCode) {
		this.subGroutAcctCode = subGroutAcctCode;
	}

	public String getParticulars() {
		return particulars;
	}

	public void setParticulars(String particulars) {
		this.particulars = particulars;
	}

	public String getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public double getBcDebit() {
		return bcDebit;
	}

	public void setBcDebit(double bcDebit) {
		this.bcDebit = bcDebit;
	}

	public double getBcCredit() {
		return bcCredit;
	}

	public void setBcCredit(double bcCredit) {
		this.bcCredit = bcCredit;
	}

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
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

	public double getTcDebit() {
		return tcDebit;
	}

	public void setTcDebit(double tcDebit) {
		this.tcDebit = tcDebit;
	}

	public double getTcCredit() {
		return tcCredit;
	}

	public void setTcCredit(double tcCredit) {
		this.tcCredit = tcCredit;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public ArrayList getObjCompanyCodes() {
		return objCompanyCodes;
	}

	public void setObjCompanyCodes(ArrayList objCompanyCodes) {
		this.objCompanyCodes = objCompanyCodes;
	}

	
	
}