package com.feedertech.finance.reports.receivable.ChequeDepositCollection;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public class ChequeDepositCollectionBean {

	private String companyCode;
	private String company;
	private String mlo;
	private String fromDate;
	private String toDate;
	private String payerCode;	
	private String som;	
	private String payerName;
	private double debit;
	private double credit;
	private double balance;
	private double payerCreditLimit;
	private double creditLimitPayer;
	private String customerType;
	private String paymentCenter;
	private String  pdcinHand ;
	private double pdcamount;
	private double excessAmount;
	private double excessAmountBalance;
	private String remarks;

	private String service;
	private int creditDays;
	private double below15days;
	private double days30;
	private double days0to30;
	private double days30to45;
	private double days45to60;
	private double days60andabove;
	private String country;
	private String companyCodes;
	private String  customerTypes;
	private String  paymentCenters;
	private String  payerCodes;
	private String      services;
	
	private String countryCode;
	private String countryName;
	
	private String chequeNo;
	private String voucherNo;
	private String pr_id;
	private Integer row_number;
	
	public double getExcessAmountBalance() {
		return excessAmountBalance;
	}
	public void setExcessAmountBalance(double excessAmountBalance) {
		this.excessAmountBalance = excessAmountBalance;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public double getExcessAmount() {
		return excessAmount;
	}
	public void setExcessAmount(double excessAmount) {
		this.excessAmount = excessAmount;
	}
	public String getChequeNo() {
		return chequeNo;
	}
	public void setChequeNo(String chequeNo) {
		this.chequeNo = chequeNo;
	}
	public String getVoucherNo() {
		return voucherNo;
	}
	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}
	public double getBelow15days() {
		return below15days;
	}
	public void setBelow15days(double below15days) {
		this.below15days = below15days;
	}
	public double getDays30() {
		return days30;
	}
	public void setDays30(double days30) {
		this.days30 = days30;
	}
	public String getCustomerTypes() {
		return customerTypes;
	}
	public void setCustomerTypes(String customerTypes) {
		this.customerTypes = customerTypes;
	}
	public String getPaymentCenters() {
		return paymentCenters;
	}
	public void setPaymentCenters(String paymentCenters) {
		this.paymentCenters = paymentCenters;
	}
	public String getPayerCodes() {
		return payerCodes;
	}
	public void setPayerCodes(String payerCodes) {
		this.payerCodes = payerCodes;
	}
	public String getServices() {
		return services;
	}
	public void setServices(String services) {
		this.services = services;
	}

    private List<SelectivityBean>bulkInvoice;
	public String getPaymentCenter() {
		return paymentCenter;
	}
	public void setPaymentCenter(String paymentCenter) {
		this.paymentCenter = paymentCenter;
	}
	public String getService() {
		return service;
	}
	public void setService(String service) {
		this.service = service;
	}

	  
	public String getCompanyCodes() {
		return companyCodes;
	}
	public void setCompanyCodes(String companyCodes) {
		this.companyCodes = companyCodes;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getMlo() {
		return mlo;
	}
	public void setMlo(String mlo) {
		this.mlo = mlo;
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
	public double getDebit() {
		return debit;
	}
	public void setDebit(double debit) {
		this.debit = debit;
	}
	public double getCredit() {
		return credit;
	}
	public void setCredit(double credit) {
		this.credit = credit;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public double getPayerCreditLimit() {
		return payerCreditLimit;
	}
	public void setPayerCreditLimit(double payerCreditLimit) {
		this.payerCreditLimit = payerCreditLimit;
	}
	public int getCreditDays() {
		return creditDays;
	}
	public void setCreditDays(int creditDays) {
		this.creditDays = creditDays;
	}
	public String getCustomerType() {
		return customerType;
	}
	public void setCustomerType(String customerType) {
		this.customerType = customerType;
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
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public List<SelectivityBean> getBulkInvoice() {
		return bulkInvoice;
	}
	public void setBulkInvoice(List<SelectivityBean> bulkInvoice) {
		this.bulkInvoice = bulkInvoice;
	}
	public String getPdcinHand() {
		return pdcinHand;
	}
	public void setPdcinHand(String pdcinHand) {
		this.pdcinHand = pdcinHand;
	}
	public double getPdcamount() {
		return pdcamount;
	}
	public void setPdcamount(double pdcamount) {
		this.pdcamount = pdcamount;
	}
	public String getSom() {
		return som;
	}
	public void setSom(String som) {
		this.som = som;
	}
	public String getCountryCode() {
		return countryCode;
	}
	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}
	public String getCountryName() {
		return countryName;
	}
	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public String getPr_id() {
		return pr_id;
	}
	public void setPr_id(String pr_id) {
		this.pr_id = pr_id;
	}
	
	public Integer getRow_number() {
		return row_number;
	}
	public void setRow_number(Integer row_number) {
		this.row_number = row_number;
	}
	public double getCreditLimitPayer() {
		return creditLimitPayer;
	}
	public void setCreditLimitPayer(double creditLimitPayer) {
		this.creditLimitPayer = creditLimitPayer;
	}
	  
	
	  
}
