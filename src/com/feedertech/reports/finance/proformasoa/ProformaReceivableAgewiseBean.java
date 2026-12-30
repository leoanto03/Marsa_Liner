package com.feedertech.reports.finance.proformasoa;

import java.util.List;

public class ProformaReceivableAgewiseBean {

	private String userId;
	private boolean isAgent;
	
	
	private String fromDate;
	private String toDate;
	private String customerCode;
	private String customerName;
	private String paymentCenter;
	private double below15Days;
	private double days30;
	private double days45;
	private double days90;
	private double days180;
	private double above180days;
	private String address;
	private String paymentcentername;
  private String paymentcentercountry;
	//added -New
	
	private double days0to15;
	private double days16to30;
	private double days31to45;
	private double days46to60;
	private double above60;
	private double above90;
	private double above100;
	private double above120;
	private double above180;

private double netamount;
private double friamount;
private double grossamount;
	// added for secondary report

	public double getNetamount() {
	return netamount;
}

public void setNetamount(double netamount) {
	this.netamount = netamount;
}

public double getFriamount() {
	return friamount;
}







public void setFriamount(double friamount) {
	this.friamount = friamount;
}

public double getGrossamount() {
	return grossamount;
}

public void setGrossamount(double grossamount) {
	this.grossamount = grossamount;
}

	private double days0to30;
	private double days30to45;
	private double days45to60;
	private double days60andabove;
	private double days90andabove;
	private double days100andabove;
	private double days120andabove;
	//// added SOA -Bank ////
	
	//added -New
	   private double notdue;
	private double days99andabove;
	private double days61to99;
	
	
	private int creditDays;
	private String accountManager;
	private double creditLimit;
	private String remarks;

	private String invoiceNo;
	private String invoiceDate;
	private double invoiceAmount;
	private double balanceAmount;
	private String company;
	private String location;
	private String companyCode;
	private double foreCastingAmt;
	private double collectionAmount;
	private String payerCode;
	private String payerName;
	private double days60to99new;
	

	//added after changes - Adrian Report ///
	private double days1to30;
	private double days31to60;
	private double days61to90;
	private double days91to120;
	private double days121to150;
	private double days151to180;
	private double days180above;
	private String customershortname;
	private String subaccountcode;

	private List<ProformaReceivableAgewiseBean> alReceivableAgewiseDtl;
	private String supplierCode;
	private String payableBalance;
	
	
	
	
	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public String getPayableBalance() {
		return payableBalance;
	}

	public void setPayableBalance(String payableBalance) {
		this.payableBalance = payableBalance;
	}

	public double getDays60to99new() {
		return days60to99new;
	}

	public void setDays60to99new(double days60to99new) {
		this.days60to99new = days60to99new;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public double getBelow15Days() {
		return below15Days;
	}

	public void setBelow15Days(double below15Days) {
		this.below15Days = below15Days;
	}

	public double getDays30() {
		return days30;
	}

	public void setDays30(double days30) {
		this.days30 = days30;
	}

	public double getDays45() {
		return days45;
	}

	public void setDays45(double days45) {
		this.days45 = days45;
	}

	public double getDays90() {
		return days90;
	}

	public void setDays90(double days90) {
		this.days90 = days90;
	}

	public double getDays180() {
		return days180;
	}

	public void setDays180(double days180) {
		this.days180 = days180;
	}

	public double getAbove180days() {
		return above180days;
	}

	public void setAbove180days(double above180days) {
		this.above180days = above180days;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public double getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public double getBalanceAmount() {
		return balanceAmount;
	}

	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}

	public List<ProformaReceivableAgewiseBean> getAlReceivableAgewiseDtl() {
		return alReceivableAgewiseDtl;
	}

	public void setAlReceivableAgewiseDtl(List<ProformaReceivableAgewiseBean> alReceivableAgewiseDtl) {
		this.alReceivableAgewiseDtl = alReceivableAgewiseDtl;
	}

	public double getDays0to30() {
		return days0to30;
	}

	public void setDays0to30(double days0to30) {
		this.days0to30 = days0to30;
	}

	public double getDays30to45() {
		return days30to45;
	}

	public void setDays30to45(double days30to45) {
		this.days30to45 = days30to45;
	}

	public double getDays45to60() {
		return days45to60;
	}

	public void setDays45to60(double days45to60) {
		this.days45to60 = days45to60;
	}

	public double getDays60andabove() {
		return days60andabove;
	}

	public void setDays60andabove(double days60andabove) {
		this.days60andabove = days60andabove;
	}

	public double getDays90andabove() {
		return days90andabove;
	}

	public void setDays90andabove(double days90andabove) {
		this.days90andabove = days90andabove;
	}

	public double getDays100andabove() {
		return days100andabove;
	}

	public void setDays100andabove(double days100andabove) {
		this.days100andabove = days100andabove;
	}

	public double getDays120andabove() {
		return days120andabove;
	}

	public void setDays120andabove(double days120andabove) {
		this.days120andabove = days120andabove;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public int getCreditDays() {
		return creditDays;
	}

	public void setCreditDays(int creditDays) {
		this.creditDays = creditDays;
	}

	public String getAccountManager() {
		return accountManager;
	}

	public void setAccountManager(String accountManager) {
		this.accountManager = accountManager;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public double getCreditLimit() {
		return creditLimit;
	}

	public void setCreditLimit(double creditLimit) {
		this.creditLimit = creditLimit;
	}

	public double getForeCastingAmt() {
		return foreCastingAmt;
	}

	public void setForeCastingAmt(double foreCastingAmt) {
		this.foreCastingAmt = foreCastingAmt;
	}

	public double getCollectionAmount() {
		return collectionAmount;
	}

	public void setCollectionAmount(double collectionAmount) {
		this.collectionAmount = collectionAmount;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public boolean isAgent() {
		return isAgent;
	}

	public void setAgent(boolean isAgent) {
		this.isAgent = isAgent;
	}

	public String getPaymentCenter() {
		return paymentCenter;
	}

	public void setPaymentCenter(String paymentCenter) {
		this.paymentCenter = paymentCenter;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	public double getDays16to30() {
		return days16to30;
	}

	public void setDays16to30(double days16to30) {
		this.days16to30 = days16to30;
	}

	public double getDays0to15() {
		return days0to15;
	}

	public void setDays0to15(double days0to15) {
		this.days0to15 = days0to15;
	}

	public double getDays31to45() {
		return days31to45;
	}

	public void setDays31to45(double days31to45) {
		this.days31to45 = days31to45;
	}

	public double getDays46to60() {
		return days46to60;
	}

	public void setDays46to60(double days46to60) {
		this.days46to60 = days46to60;
	}

	public double getAbove60() {
		return above60;
	}

	public void setAbove60(double above60) {
		this.above60 = above60;
	}

	public double getAbove90() {
		return above90;
	}

	public void setAbove90(double above90) {
		this.above90 = above90;
	}

	public double getAbove100() {
		return above100;
	}

	public void setAbove100(double above100) {
		this.above100 = above100;
	}

	public double getAbove120() {
		return above120;
	}

	public void setAbove120(double above120) {
		this.above120 = above120;
	}

	public double getAbove180() {
		return above180;
	}

	public void setAbove180(double above180) {
		this.above180 = above180;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public double getNotdue() {
		return notdue;
	}

	public void setNotdue(double notdue) {
		this.notdue = notdue;
	}

	public double getDays99andabove() {
		return days99andabove;
	}

	public void setDays99andabove(double days99andabove) {
		this.days99andabove = days99andabove;
	}

	public double getDays61to99() {
		return days61to99;
	}

	public void setDays61to99(double days61to99) {
		this.days61to99 = days61to99;
	}

	public String getPaymentcentername() {
		return paymentcentername;
	}

	public void setPaymentcentername(String paymentcentername) {
		this.paymentcentername = paymentcentername;
	}

	public String getPaymentcentercountry() {
		return paymentcentercountry;
	}

	public void setPaymentcentercountry(String paymentcentercountry) {
		this.paymentcentercountry = paymentcentercountry;
	}

	public double getDays1to30() {
		return days1to30;
	}

	public void setDays1to30(double days1to30) {
		this.days1to30 = days1to30;
	}

	public double getDays31to60() {
		return days31to60;
	}

	public void setDays31to60(double days31to60) {
		this.days31to60 = days31to60;
	}

	public double getDays61to90() {
		return days61to90;
	}

	public void setDays61to90(double days61to90) {
		this.days61to90 = days61to90;
	}

	public double getDays91to120() {
		return days91to120;
	}

	public void setDays91to120(double days91to120) {
		this.days91to120 = days91to120;
	}

	public double getDays121to150() {
		return days121to150;
	}

	public void setDays121to150(double days121to150) {
		this.days121to150 = days121to150;
	}

	public double getDays180above() {
		return days180above;
	}

	public void setDays180above(double days180above) {
		this.days180above = days180above;
	}

	public double getDays151to180() {
		return days151to180;
	}

	public void setDays151to180(double days151to180) {
		this.days151to180 = days151to180;
	}

	public String getCustomershortname() {
		return customershortname;
	}

	public void setCustomershortname(String customershortname) {
		this.customershortname = customershortname;
	}

	public String getSubaccountcode() {
		return subaccountcode;
	}

	public void setSubaccountcode(String subaccountcode) {
		this.subaccountcode = subaccountcode;
	}
	
	private String expFlag;

	public String getExpFlag() {
		return expFlag;
	}

	public void setExpFlag(String expFlag) {
		this.expFlag = expFlag;
	}
	
	

	
	
}
