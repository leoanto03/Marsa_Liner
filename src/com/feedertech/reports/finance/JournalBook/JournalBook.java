package com.feedertech.reports.finance.JournalBook;


public class JournalBook {
	
	private String jvNumber;
	private String companyName;
	private String companyCode;
	private String dataOfIssue;
	private String id;
	private String text;
	private String accountName;
	private String subGroupAcctName;
	private String narration;
	private String currency;
	private double exchangeRate;
	private double tcDebitAmount;
	private double bcDebitAmount;
	private double tcCreditAmount;
	private double bcCreditAmount;
	private double tcAmount;
	private double bcAmount;

//search condition
	private String fromDate;
	private String toDate;
	//new addition 
	
	private String sourcecode;
	private String postedcode;
	private String postedate;
	private String customername;
	private String payername;
	private String suppliername;
	private String staffname;
	private String postedby;
	private String postedtime;
	private String custcode;
	private String payercode;
	private String vendorcode;
	private String vendorname;
	private String staffcode;
	
	
	
	public String getStaffcode() {
		return staffcode;
	}
	public void setStaffcode(String staffcode) {
		this.staffcode = staffcode;
	}
	public String getCustcode() {
		return custcode;
	}
	public void setCustcode(String custcode) {
		this.custcode = custcode;
	}
	public String getPayercode() {
		return payercode;
	}
	public void setPayercode(String payercode) {
		this.payercode = payercode;
	}
	public String getVendorcode() {
		return vendorcode;
	}
	public void setVendorcode(String vendorcode) {
		this.vendorcode = vendorcode;
	}
	public String getVendorname() {
		return vendorname;
	}
	public void setVendorname(String vendorname) {
		this.vendorname = vendorname;
	}
	public String getPostedtime() {
		return postedtime;
	}
	public void setPostedtime(String postedtime) {
		this.postedtime = postedtime;
	}
	private String accountCode;
	private String subaccountcode;
	
	public String getSubaccountcode() {
		return subaccountcode;
	}
	public void setSubaccountcode(String subaccountcode) {
		this.subaccountcode = subaccountcode;
	}
	
	public String getAccountCode() {
		return accountCode;
	}
	public void setAccountCode(String accountCode) {
		this.accountCode = accountCode;
	}
	public String getSourcecode() {
		return sourcecode;
	}
	public void setSourcecode(String sourcecode) {
		this.sourcecode = sourcecode;
	}
	public String getPostedcode() {
		return postedcode;
	}
	public void setPostedcode(String postedcode) {
		this.postedcode = postedcode;
	}
	public String getPostedate() {
		return postedate;
	}
	public void setPostedate(String postedate) {
		this.postedate = postedate;
	}
	public String getCustomername() {
		return customername;
	}
	public void setCustomername(String customername) {
		this.customername = customername;
	}
	public String getPayername() {
		return payername;
	}
	public void setPayername(String payername) {
		this.payername = payername;
	}
	public String getSuppliername() {
		return suppliername;
	}
	public void setSuppliername(String suppliername) {
		this.suppliername = suppliername;
	}
	public String getStaffname() {
		return staffname;
	}
	public void setStaffname(String staffname) {
		this.staffname = staffname;
	}
	public String getPostedby() {
		return postedby;
	}
	public void setPostedby(String postedby) {
		this.postedby = postedby;
	}
	public String getJvNumber() {
		return jvNumber;
	}
	public void setJvNumber(String jvNumber) {
		this.jvNumber = jvNumber;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getDataOfIssue() {
		return dataOfIssue;
	}
	public void setDataOfIssue(String dataOfIssue) {
		this.dataOfIssue = dataOfIssue;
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

	public String getAccountName() {
		return accountName;
	}
	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}
	public String getSubGroupAcctName() {
		return subGroupAcctName;
	}
	public void setSubGroupAcctName(String subGroupAcctName) {
		this.subGroupAcctName = subGroupAcctName;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public double getTcDebitAmount() {
		return tcDebitAmount;
	}
	public void setTcDebitAmount(double tcDebitAmount) {
		this.tcDebitAmount = tcDebitAmount;
	}
	public double getBcDebitAmount() {
		return bcDebitAmount;
	}
	public void setBcDebitAmount(double bcDebitAmount) {
		this.bcDebitAmount = bcDebitAmount;
	}
	public double getTcCreditAmount() {
		return tcCreditAmount;
	}
	public void setTcCreditAmount(double tcCreditAmount) {
		this.tcCreditAmount = tcCreditAmount;
	}
	public double getBcCreditAmount() {
		return bcCreditAmount;
	}
	public void setBcCreditAmount(double bcCreditAmount) {
		this.bcCreditAmount = bcCreditAmount;
	}
	public double getTcAmount() {
		return tcAmount;
	}
	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}
	public double getBcAmount() {
		return bcAmount;
	}
	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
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
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

}