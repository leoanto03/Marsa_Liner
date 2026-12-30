package com.feedertech.finance.transaction.approvals.companyReconciliation;

public class CompanyReconciliationBean {
     
	private Integer ledgerNo;
	
	private String accountHead;
	
	private String particulars;
	
	private String company;
	
	private String currency;
	
	private String exRate;
	
	private String tcDebit;
	
	private String tcCredit;
	
	private String bcDebit;
	
	private String bcCredit;
	
	private Integer allocatedAmount;

	public Integer getLedgerNo() {
		return ledgerNo;
	}

	public void setLedgerNo(Integer ledgerNo) {
		this.ledgerNo = ledgerNo;
	}

	public String getAccountHead() {
		return accountHead;
	}

	public void setAccountHead(String accountHead) {
		this.accountHead = accountHead;
	}

	public String getParticulars() {
		return particulars;
	}

	public void setParticulars(String particulars) {
		this.particulars = particulars;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getExRate() {
		return exRate;
	}

	public void setExRate(String exRate) {
		this.exRate = exRate;
	}

	public String getTcDebit() {
		return tcDebit;
	}

	public void setTcDebit(String tcDebit) {
		this.tcDebit = tcDebit;
	}

	public String getTcCredit() {
		return tcCredit;
	}

	public void setTcCredit(String tcCredit) {
		this.tcCredit = tcCredit;
	}

	public String getBcDebit() {
		return bcDebit;
	}

	public void setBcDebit(String bcDebit) {
		this.bcDebit = bcDebit;
	}

	public String getBcCredit() {
		return bcCredit;
	}

	public void setBcCredit(String bcCredit) {
		this.bcCredit = bcCredit;
	}

	public Integer getAllocatedAmount() {
		return allocatedAmount;
	}

	public void setAllocatedAmount(Integer allocatedAmount) {
		this.allocatedAmount = allocatedAmount;
	}
	
	

}
