package com.feedertech.reports.finance.voyageprofitability;

public class VoyageProfitabilityBean {
	
	private String particulars;
	private String ledgerDate;

    private String payerCode;
    private String payerName;

	private String supplierCode;
	private String supplierName;
    
	private String accountHeadCode;
	private String accountHeadName;
	 
    private double incomeUsd;
    private double incomeAed;
    private double expenseUsd;
    private double expenseAed;
    
    
    private String companyCode;
    private String vesselcode;
    private String voyage;
    private String fromDate;
    private String toDate;
    private String invoiceNo;
    private String currency;   // USD (default) | AED | Both — drives which currency columns are shown/exported
    
    /*Voyage Details bean*/
    
    private String voyageRoute;
    private String sailingDate;
    private String voyageTotalDays;
    private String totalTeusLoaded;
    private String bunkerConsumption;
    private String remarks;
    private String commenceDate;
    private String proformaDays;
    private String teuUtilization;
    private String tonnageUtilization;
    
    
    
    
    public double getIncomeUsd() {
		return incomeUsd;
	}
	public void setIncomeUsd(double incomeUsd) {
		this.incomeUsd = incomeUsd;
	}
	public double getIncomeAed() {
		return incomeAed;
	}
	public void setIncomeAed(double incomeAed) {
		this.incomeAed = incomeAed;
	}
	public double getExpenseUsd() {
		return expenseUsd;
	}
	public void setExpenseUsd(double expenseUsd) {
		this.expenseUsd = expenseUsd;
	}
	public double getExpenseAed() {
		return expenseAed;
	}
	public void setExpenseAed(double expenseAed) {
		this.expenseAed = expenseAed;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getVesselcode() {
		return vesselcode;
	}
	public void setVesselcode(String vesselcode) {
		this.vesselcode = vesselcode;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getParticulars() {
		return particulars;
	}
	public void setParticulars(String particulars) {
		this.particulars = particulars;
	}
	public String getLedgerDate() {
		return ledgerDate;
	}
	public void setLedgerDate(String ledgerDate) {
		this.ledgerDate = ledgerDate;
	}
	public String getSupplierCode() {
		return supplierCode;
	}
	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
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
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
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
	public String getVoyageRoute() {
		return voyageRoute;
	}
	public void setVoyageRoute(String voyageRoute) {
		this.voyageRoute = voyageRoute;
	}
	public String getSailingDate() {
		return sailingDate;
	}
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}
	public String getVoyageTotalDays() {
		return voyageTotalDays;
	}
	public void setVoyageTotalDays(String voyageTotalDays) {
		this.voyageTotalDays = voyageTotalDays;
	}
	public String getTotalTeusLoaded() {
		return totalTeusLoaded;
	}
	public void setTotalTeusLoaded(String totalTeusLoaded) {
		this.totalTeusLoaded = totalTeusLoaded;
	}
	public String getBunkerConsumption() {
		return bunkerConsumption;
	}
	public void setBunkerConsumption(String bunkerConsumption) {
		this.bunkerConsumption = bunkerConsumption;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getTeuUtilization() {
		return teuUtilization;
	}
	public void setTeuUtilization(String teuUtilization) {
		this.teuUtilization = teuUtilization;
	}
	public String getTonnageUtilization() {
		return tonnageUtilization;
	}
	public void setTonnageUtilization(String tonnageUtilization) {
		this.tonnageUtilization = tonnageUtilization;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getCommenceDate() {
		return commenceDate;
	}
	public void setCommenceDate(String commenceDate) {
		this.commenceDate = commenceDate;
	}
	public String getProformaDays() {
		return proformaDays;
	}
	public void setProformaDays(String proformaDays) {
		this.proformaDays = proformaDays;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
}
