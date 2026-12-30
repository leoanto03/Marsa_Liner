package com.feedertech.reports.finance.receivableAgewise;

import java.util.List;

import com.feedertech.finance.reports.receivable.SOACustomerBean;

public class ReceivableAgewiseBean {
	
	private Integer sno ;
	private String userId;
	private boolean isAgent;
	private List<SOACustomerBean> lFIlterList;
	private List<SOACustomerBean> lFIlterPayerGroupList;
	private String fromDate;
	private String toDate;
	private String customerCode;
	private String customerName;
	private String customerCodeNew;
	private String customerNameNew;
	private String customerCategory;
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
	private String payergroupcode;
	private String payergroupname;
	private String filterpayer;
	// added -New

	private double days0to15;
	private double days16to30;
	private double days31to45;
	private double days46to60;
	private double above60;
	private double above90;
	private double above100;
	private double above120;
	private double above180;
	
	
	//Aed
	private double balanceAmountAed;
	private double days0to15Aed;
	private double days16to30Aed;
	private double days31to45Aed;
	private double days46to60Aed;
	private double above60Aed;
	private double above90Aed;
	private double above100Aed;
	private double above120Aed;
	private double above180Aed;

	public double getBalanceAmountAed() {
		return balanceAmountAed;
	}

	public void setBalanceAmountAed(double balanceAmountAed) {
		this.balanceAmountAed = balanceAmountAed;
	}

	public double getDays0to15Aed() {
		return days0to15Aed;
	}

	public void setDays0to15Aed(double days0to15Aed) {
		this.days0to15Aed = days0to15Aed;
	}

	public double getDays16to30Aed() {
		return days16to30Aed;
	}

	public void setDays16to30Aed(double days16to30Aed) {
		this.days16to30Aed = days16to30Aed;
	}

	public double getDays31to45Aed() {
		return days31to45Aed;
	}

	public void setDays31to45Aed(double days31to45Aed) {
		this.days31to45Aed = days31to45Aed;
	}

	public double getDays46to60Aed() {
		return days46to60Aed;
	}

	public void setDays46to60Aed(double days46to60Aed) {
		this.days46to60Aed = days46to60Aed;
	}

	public double getAbove60Aed() {
		return above60Aed;
	}

	public void setAbove60Aed(double above60Aed) {
		this.above60Aed = above60Aed;
	}

	public double getAbove90Aed() {
		return above90Aed;
	}

	public void setAbove90Aed(double above90Aed) {
		this.above90Aed = above90Aed;
	}

	public double getAbove100Aed() {
		return above100Aed;
	}

	public void setAbove100Aed(double above100Aed) {
		this.above100Aed = above100Aed;
	}

	public double getAbove120Aed() {
		return above120Aed;
	}

	public void setAbove120Aed(double above120Aed) {
		this.above120Aed = above120Aed;
	}

	public double getAbove180Aed() {
		return above180Aed;
	}

	public void setAbove180Aed(double above180Aed) {
		this.above180Aed = above180Aed;
	}

	// Aed - breakup (detail sub-grid) buckets
	private double below15DaysAed;
	private double days30Aed;
	private double days45Aed;
	private double days45to60Aed;
	private double days60andaboveAed;
	private double days90andaboveAed;
	private double days100andaboveAed;
	private double days120andaboveAed;
	private double above180daysAed;

	public double getBelow15DaysAed() { return below15DaysAed; }
	public void setBelow15DaysAed(double below15DaysAed) { this.below15DaysAed = below15DaysAed; }

	public double getDays30Aed() { return days30Aed; }
	public void setDays30Aed(double days30Aed) { this.days30Aed = days30Aed; }

	public double getDays45Aed() { return days45Aed; }
	public void setDays45Aed(double days45Aed) { this.days45Aed = days45Aed; }

	public double getDays45to60Aed() { return days45to60Aed; }
	public void setDays45to60Aed(double days45to60Aed) { this.days45to60Aed = days45to60Aed; }

	public double getDays60andaboveAed() { return days60andaboveAed; }
	public void setDays60andaboveAed(double days60andaboveAed) { this.days60andaboveAed = days60andaboveAed; }

	public double getDays90andaboveAed() { return days90andaboveAed; }
	public void setDays90andaboveAed(double days90andaboveAed) { this.days90andaboveAed = days90andaboveAed; }

	public double getDays100andaboveAed() { return days100andaboveAed; }
	public void setDays100andaboveAed(double days100andaboveAed) { this.days100andaboveAed = days100andaboveAed; }

	public double getDays120andaboveAed() { return days120andaboveAed; }
	public void setDays120andaboveAed(double days120andaboveAed) { this.days120andaboveAed = days120andaboveAed; }

	public double getAbove180daysAed() { return above180daysAed; }
	public void setAbove180daysAed(double above180daysAed) { this.above180daysAed = above180daysAed; }

	// Aed - Format 2 / Acct Manager buckets
	private double days0to30Aed;
	private double days30to45Aed;

	public double getDays0to30Aed() { return days0to30Aed; }
	public void setDays0to30Aed(double days0to30Aed) { this.days0to30Aed = days0to30Aed; }

	public double getDays30to45Aed() { return days30to45Aed; }
	public void setDays30to45Aed(double days30to45Aed) { this.days30to45Aed = days30to45Aed; }

	// Aed - Acct Manager export extras
	private double collectionAmountAed;
	private double foreCastingAmtAed;

	public double getCollectionAmountAed() { return collectionAmountAed; }
	public void setCollectionAmountAed(double collectionAmountAed) { this.collectionAmountAed = collectionAmountAed; }

	public double getForeCastingAmtAed() { return foreCastingAmtAed; }
	public void setForeCastingAmtAed(double foreCastingAmtAed) { this.foreCastingAmtAed = foreCastingAmtAed; }

	// Report currency filter (USD default / AED) sent from the screen
	private String currency;
	public String getCurrency() { return currency; }
	public void setCurrency(String currency) { this.currency = currency; }

	private double netamount;
	private double friamount;
	private double grossamount;
	private double days0to30;
	private double days30to45;
	private double days45to60;
	private double days60andabove;
	private double days90andabove;
	private double days100andabove;
	private double days120andabove;
	//// added SOA -Bank ////

	// added -New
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

	// added after changes - Adrian Report ///
	private double days1to30;
	private double days31to60;
	private double days61to90;
	private double days91to120;
	private double days121to150;
	private double days151to180;
	private double days180above;
	private double days0to90;
	private double days91to180;
	private double days181to270;
	private double days271to365;
	private double days365above;
	
	private String customershortname;
	private String subaccountcode;

	private List<ReceivableAgewiseBean> alReceivableAgewiseDtl;
	private String supplierCode;
	private String payableBalance;
	private String countryCode;
	private String  countryname;
	private double collectedamount;
	private List<ReceivableAgewiseBean> customerOutstandingRpt;
	  private Integer limit;
	  private boolean formatCheck;
	  
	  

	private String team;
	private String serviceName;
	private Integer creditdays;
	private double not_past_due;
	private double adays0to30;
	
	
	
	
	
	  
	// added for secondary report

	
	

	public double getAdays0to30() {
		return adays0to30;
	}

	public void setAdays0to30(double adays0to30) {
		this.adays0to30 = adays0to30;
	}

	public double getNot_past_due() {
		return not_past_due;
	}

	public void setNot_past_due(double not_past_due) {
		this.not_past_due = not_past_due;
	}

	public double getDays0to90() {
		return days0to90;
	}

	public Integer getCreditdays() {
		return creditdays;
	}

	public void setCreditdays(Integer creditdays) {
		this.creditdays = creditdays;
	}

	public void setDays0to90(double days0to90) {
		this.days0to90 = days0to90;
	}

	public double getDays91to180() {
		return days91to180;
	}

	public void setDays91to180(double days91to180) {
		this.days91to180 = days91to180;
	}

	public double getDays181to270() {
		return days181to270;
	}

	public void setDays181to270(double days181to270) {
		this.days181to270 = days181to270;
	}

	public double getDays271to365() {
		return days271to365;
	}

	public void setDays271to365(double days271to365) {
		this.days271to365 = days271to365;
	}

	public double getDays365above() {
		return days365above;
	}

	public void setDays365above(double days365above) {
		this.days365above = days365above;
	}

	public String getTeam() {
		return team;
	}

	public void setTeam(String team) {
		this.team = team;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getCustomerCategory() {
		return customerCategory;
	}

	public void setCustomerCategory(String customerCategory) {
		this.customerCategory = customerCategory;
	}

	public String getCustomerCodeNew() {
		return customerCodeNew;
	}

	public void setCustomerCodeNew(String customerCodeNew) {
		this.customerCodeNew = customerCodeNew;
	}

	public String getCustomerNameNew() {
		return customerNameNew;
	}

	public void setCustomerNameNew(String customerNameNew) {
		this.customerNameNew = customerNameNew;
	}

	public boolean isFormatCheck() {
		return formatCheck;
	}

	public void setFormatCheck(boolean formatCheck) {
		this.formatCheck = formatCheck;
	}

	public Integer getLimit() {
		return limit;
	}

	public Integer getSno() {
		return sno;
	}

	public void setSno(Integer sno) {
		this.sno = sno;
	}

	public void setLimit(Integer limit) {
		this.limit = limit;
	}

	public String getCountryname() {
		return countryname;
	}

	public List<ReceivableAgewiseBean> getCustomerOutstandingRpt() {
		return customerOutstandingRpt;
	}

	public void setCustomerOutstandingRpt(List<ReceivableAgewiseBean> customerOutstandingRpt) {
		this.customerOutstandingRpt = customerOutstandingRpt;
	}

	public void setCountryname(String countryname) {
		this.countryname = countryname;
	}

	public double getCollectedamount() {
		return collectedamount;
	}

	public void setCollectedamount(double collectedamount) {
		this.collectedamount = collectedamount;
	}

	public double getNetamount() {
		return netamount;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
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

	public List<ReceivableAgewiseBean> getAlReceivableAgewiseDtl() {
		return alReceivableAgewiseDtl;
	}

	public void setAlReceivableAgewiseDtl(List<ReceivableAgewiseBean> alReceivableAgewiseDtl) {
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

	private double unAdjusted;

	public double getUnAdjusted() { return unAdjusted; }
	public void setUnAdjusted(double unAdjusted) { this.unAdjusted = unAdjusted; }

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

	// payer SOA breakup popup fields
	private String sourceType;
	private double invoiceAmt;
	private double totalAmount;

	// payer SOA popup - invoice side (vessel/voyage/routing)
	private String vessel;
	private String voyage;
	private String pol;
	private String pod;
	private String sailingDate;

	// payer SOA popup - receipt side
	private String receiptVoucherNo;
	private String receiptDate;
	private double receiptAmt;
	private String description;
	private String chequeNo;
	private double balance;

	public String getSourceType() { return sourceType; }
	public void setSourceType(String sourceType) { this.sourceType = sourceType; }

	public String getReceiptVoucherNo() { return receiptVoucherNo; }
	public void setReceiptVoucherNo(String receiptVoucherNo) { this.receiptVoucherNo = receiptVoucherNo; }

	public String getReceiptDate() { return receiptDate; }
	public void setReceiptDate(String receiptDate) { this.receiptDate = receiptDate; }

	public double getReceiptAmt() { return receiptAmt; }
	public void setReceiptAmt(double receiptAmt) { this.receiptAmt = receiptAmt; }

	public double getInvoiceAmt() { return invoiceAmt; }
	public void setInvoiceAmt(double invoiceAmt) { this.invoiceAmt = invoiceAmt; }

	public double getTotalAmount() { return totalAmount; }
	public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

	public String getVessel() { return vessel; }
	public void setVessel(String vessel) { this.vessel = vessel; }

	public String getVoyage() { return voyage; }
	public void setVoyage(String voyage) { this.voyage = voyage; }

	public String getPol() { return pol; }
	public void setPol(String pol) { this.pol = pol; }

	public String getPod() { return pod; }
	public void setPod(String pod) { this.pod = pod; }

	public String getSailingDate() { return sailingDate; }
	public void setSailingDate(String sailingDate) { this.sailingDate = sailingDate; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public String getChequeNo() { return chequeNo; }
	public void setChequeNo(String chequeNo) { this.chequeNo = chequeNo; }

	public double getBalance() { return balance; }
	public void setBalance(double balance) { this.balance = balance; }

	public List<SOACustomerBean> getlFIlterList() {
		return lFIlterList;
	}

	public void setlFIlterList(List<SOACustomerBean> lFIlterList) {
		this.lFIlterList = lFIlterList;
	}

 

	public String getPayergroupcode() {
		return payergroupcode;
	}

	public void setPayergroupcode(String payergroupcode) {
		this.payergroupcode = payergroupcode;
	}

	public String getPayergroupname() {
		return payergroupname;
	}

	public void setPayergroupname(String payergroupname) {
		this.payergroupname = payergroupname;
	}

	public String getFilterpayer() {
		return filterpayer;
	}

	public void setFilterpayer(String filterpayer) {
		this.filterpayer = filterpayer;
	}

	public List<SOACustomerBean> getlFIlterPayerGroupList() {
		return lFIlterPayerGroupList;
	}

	public void setlFIlterPayerGroupList(List<SOACustomerBean> lFIlterPayerGroupList) {
		this.lFIlterPayerGroupList = lFIlterPayerGroupList;
	}

 


	// SOA Customer-style User Type scope (see SoaAgentScope): AGENT / PRINCIPAL / BOTH and an Agent Group id.
	// Only honoured for non-agent users; agent logins are always scoped to their own documents.
	private String userType;
	private String agentGroup;
	// Who raised the document (employee name); filled for the Agent column of the invoice breakup
	private String agentName;

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getAgentGroup() {
		return agentGroup;
	}

	public void setAgentGroup(String agentGroup) {
		this.agentGroup = agentGroup;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
}
