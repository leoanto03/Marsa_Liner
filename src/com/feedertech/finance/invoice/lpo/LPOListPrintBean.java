package com.feedertech.finance.invoice.lpo;

import java.util.List;

public class LPOListPrintBean {
	private String lpoNo;
	private String lpoDate;

	private String description;
	private String supplier;
	private String currency;
	private double exchangeRate;

	private String supplierName;

	private String companyCode;
	private String companyName;
	private String customerAddress;
	private String customerPhoneNo;
	private String customerFaxNo;
	private String customerEmail;
	private String companyAddress;
	private String companyLocation;
	private String companyPhoneNo;
	private String companyFaxNo;
	private String companyEmail;
	private String companyCurrency;
	private double totalBCamount;
	private double totalTCamount;

	private List<LpoDetailBean> lpoDetail;

	public String getLpoNo() {
		return lpoNo;
	}

	public String getLpoDate() {
		return lpoDate;
	}

	public String getCurrency() {
		return currency;
	}

	public String getDescription() {
		return description;
	}

	public String getSupplier() {
		return supplier;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public List<LpoDetailBean> getLpoDetail() {
		return lpoDetail;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public double getTotalBCamount() {
		return totalBCamount;
	}

	public double getTotalTCamount() {
		return totalTCamount;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public String getCompanyName() {
		return companyName;
	}

	public String getCustomerAddress() {
		return customerAddress;
	}

	public String getCustomerPhoneNo() {
		return customerPhoneNo;
	}

	public String getCustomerFaxNo() {
		return customerFaxNo;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public String getCompanyAddress() {
		return companyAddress;
	}

	public String getCompanyLocation() {
		return companyLocation;
	}

	public String getCompanyPhoneNo() {
		return companyPhoneNo;
	}

	public String getCompanyFaxNo() {
		return companyFaxNo;
	}

	public String getCompanyEmail() {
		return companyEmail;
	}

	public String getCompanyCurrency() {
		return companyCurrency;
	}

	public void setLpoNo(String lpoNo) {
		this.lpoNo = lpoNo;
	}

	public void setLpoDate(String lpoDate) {
		this.lpoDate = lpoDate;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public void setLpoDetail(List<LpoDetailBean> lpoDetail) {
		this.lpoDetail = lpoDetail;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public void setTotalBCamount(double totalBCamount) {
		this.totalBCamount = totalBCamount;
	}

	public void setTotalTCamount(double totalTCamount) {
		this.totalTCamount = totalTCamount;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}

	public void setCustomerPhoneNo(String customerPhoneNo) {
		this.customerPhoneNo = customerPhoneNo;
	}

	public void setCustomerFaxNo(String customerFaxNo) {
		this.customerFaxNo = customerFaxNo;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public void setCompanyAddress(String companyAddress) {
		this.companyAddress = companyAddress;
	}

	public void setCompanyLocation(String companyLocation) {
		this.companyLocation = companyLocation;
	}

	public void setCompanyPhoneNo(String companyPhoneNo) {
		this.companyPhoneNo = companyPhoneNo;
	}

	public void setCompanyFaxNo(String companyFaxNo) {
		this.companyFaxNo = companyFaxNo;
	}

	public void setCompanyEmail(String companyEmail) {
		this.companyEmail = companyEmail;
	}

	public void setCompanyCurrency(String companyCurrency) {
		this.companyCurrency = companyCurrency;
	}

}
