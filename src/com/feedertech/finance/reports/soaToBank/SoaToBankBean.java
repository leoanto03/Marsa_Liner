package com.feedertech.finance.reports.soaToBank;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public class SoaToBankBean {

	private String companyCode;
	private String payerCode;
	private String filterPayerCode;
	private String filterCustomerCode;
	private String payerName;
	private double credit;
	private double debit;
	private String PayerType ;
	private String Companytype ;
	private String paymentCode;
	private String isInvoiceAmount;
    private List<SelectivityBean>bulkInvoice;
    private String sellersId;
    private String InvoiceNo;
    private String InvoiceDt;
    private String duedate;
    private String currency;
    private String debtorsId;
    private String debtorsName;
    private String address;
    private String countryname;
    private String zipcode;
    private String place;
    private String paymentcentername;
  private String paymentcentercountry;

	// added for dtl list

	private String transactionNo;
	private String transactionDate;

	private double transactionAmount;
	private double receivedAmount;
	private double balanceAmount;
	private int ageInDays;
	private String vessel;
	private String voyage;
	private String pol;
	private String pod;
	private String company;
	private String location;
	private String sailingDate;
	private String service;
	private double tcAmount;
	private String payerGroup;
	private String fromDate;
	private String toDate;
	
	private String customerCode;
	private String customerName;
	
	private String paymentCenterName;
	
	private String isCustomer;
	private String status;
	
	private String supplierCode;
	private String payableBalance;
	
	private List<SoaToBankBean> tables;

	private List<SoaToBankBean> lDetailList;

	
	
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPayerGroup() {
		return payerGroup;
	}

	public void setPayerGroup(String payerGroup) {
		this.payerGroup = payerGroup;
	}

	public List<SoaToBankBean> getTables() {
		return tables;
	}

	public void setTables(List<SoaToBankBean> tables) {
		this.tables = tables;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	public String getFilterPayerCode() {
		return filterPayerCode;
	}

	public void setFilterPayerCode(String filterPayerCode) {
		this.filterPayerCode = filterPayerCode;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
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

	public String getTransactionNo() {
		return transactionNo;
	}

	public void setTransactionNo(String transactionNo) {
		this.transactionNo = transactionNo;
	}

	public String getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public double getTransactionAmount() {
		return transactionAmount;
	}

	public void setTransactionAmount(double transactionAmount) {
		this.transactionAmount = transactionAmount;
	}

	public double getReceivedAmount() {
		return receivedAmount;
	}

	public void setReceivedAmount(double receivedAmount) {
		this.receivedAmount = receivedAmount;
	}

	public int getAgeInDays() {
		return ageInDays;
	}

	public void setAgeInDays(int ageInDays) {
		this.ageInDays = ageInDays;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public List<SoaToBankBean> getlDetailList() {
		return lDetailList;
	}

	public void setlDetailList(List<SoaToBankBean> lDetailList) {
		this.lDetailList = lDetailList;
	}

	public double getBalanceAmount() {
		return balanceAmount;
	}

	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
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

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getPaymentCode() {
		return paymentCode;
	}

	public void setPaymentCode(String paymentCode) {
		this.paymentCode = paymentCode;
	}

	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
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


	public List<SelectivityBean> getBulkInvoice() {
		return bulkInvoice;
	}

	public void setBulkInvoice(List<SelectivityBean> bulkInvoice) {
		this.bulkInvoice = bulkInvoice;
	}

	public String getIsInvoiceAmount() {
		return isInvoiceAmount;
	}

	public void setIsInvoiceAmount(String isInvoiceAmount) {
		this.isInvoiceAmount = isInvoiceAmount;
	}

	public String getPaymentCenterName() {
		return paymentCenterName;
	}

	public void setPaymentCenterName(String paymentCenterName) {
		this.paymentCenterName = paymentCenterName;
	}

	public String getPayerType() {
		return PayerType;
	}

	public void setPayerType(String payerType) {
		PayerType = payerType;
	}

	

	public String getCompanytype() {
		return Companytype;
	}

	public void setCompanytype(String companytype) {
		Companytype = companytype;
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

	public String getIsCustomer() {
		return isCustomer;
	}

	public void setIsCustomer(String isCustomer) {
		this.isCustomer = isCustomer;
	}

	public String getFilterCustomerCode() {
		return filterCustomerCode;
	}

	public void setFilterCustomerCode(String filterCustomerCode) {
		this.filterCustomerCode = filterCustomerCode;
	}

	public String getSellersId() {
		return sellersId;
	}

	public void setSellersId(String sellersId) {
		this.sellersId = sellersId;
	}

	public String getInvoiceNo() {
		return InvoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		InvoiceNo = invoiceNo;
	}

	public String getInvoiceDt() {
		return InvoiceDt;
	}

	public void setInvoiceDt(String invoiceDt) {
		InvoiceDt = invoiceDt;
	}

	public String getDuedate() {
		return duedate;
	}

	public void setDuedate(String duedate) {
		this.duedate = duedate;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getDebtorsId() {
		return debtorsId;
	}

	public void setDebtorsId(String debtorsId) {
		this.debtorsId = debtorsId;
	}

	public String getDebtorsName() {
		return debtorsName;
	}

	public void setDebtorsName(String debtorsName) {
		this.debtorsName = debtorsName;
	}

	public String getCountryname() {
		return countryname;
	}

	public void setCountryname(String countryname) {
		this.countryname = countryname;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPlace() {
		return place;
	}

	public void setPlace(String place) {
		this.place = place;
	}

	public String getZipcode() {
		return zipcode;
	}

	public void setZipcode(String zipcode) {
		this.zipcode = zipcode;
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

	

	
}
