package com.feedertech.finance.invoice.provisionalinvoice;

import java.util.List;

public class PrintProvisionalInvoiceBean {
	public String invoiceNo;
	public String invoiceDate;
	public String company;
	public String companyCode;
	public String companyName;
	public String blRelated;
	public String customerName;
	public String customerCode;
	public String mloCode;
	public String mloName;
	public String subject;
	public String currencyName;
	public String currencyCode;
	public String exchangeRate;
	public String voyage;
	public String vesselCode;

	public String vesselName;
	public String serviceCode;
	public String serviceName;
	public int unit20;
	public int unit40;
	public String pol;
	public String pod;
	public String sailingDate;
	public String bl;
	private String location;
	public boolean isEdit;
	public String port;
	public int portSequence;
	public String accountHeadName;
	public String accountHeadCode;
	public List<ProvisionalInvoiceDetailBean> priDtl;
	public double TotalBCamount;
	public double TotalTCamount;

	private String customerAddress;
	private String customerPhoneNo;
	private String customerFaxNo;
	private String customerEmail;
	private String companyAddress;
	private String companyPhoneNo;
	private String companyFaxNo;
	private String companyEmail;
	private String companyCurrency;
	private String invoiceCreatedUser;
	private String totalBCAmountInWords;
	private String totalTCAmountInWords;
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
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getBlRelated() {
		return blRelated;
	}
	public void setBlRelated(String blRelated) {
		this.blRelated = blRelated;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCustomerCode() {
		return customerCode;
	}
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}
	public String getMloCode() {
		return mloCode;
	}
	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}
	public String getMloName() {
		return mloName;
	}
	public void setMloName(String mloName) {
		this.mloName = mloName;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getCurrencyName() {
		return currencyName;
	}
	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}
	public String getCurrencyCode() {
		return currencyCode;
	}
	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}
	public String getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getServiceCode() {
		return serviceCode;
	}
	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public int getUnit20() {
		return unit20;
	}
	public void setUnit20(int unit20) {
		this.unit20 = unit20;
	}
	public int getUnit40() {
		return unit40;
	}
	public void setUnit40(int unit40) {
		this.unit40 = unit40;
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
	public String getSailingDate() {
		return sailingDate;
	}
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}
	public String getBl() {
		return bl;
	}
	public void setBl(String bl) {
		this.bl = bl;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public boolean isEdit() {
		return isEdit;
	}
	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public int getPortSequence() {
		return portSequence;
	}
	public void setPortSequence(int portSequence) {
		this.portSequence = portSequence;
	}
	public String getAccountHeadName() {
		return accountHeadName;
	}
	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}
	public String getAccountHeadCode() {
		return accountHeadCode;
	}
	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}
	public List<ProvisionalInvoiceDetailBean> getPriDtl() {
		return priDtl;
	}
	public void setPriDtl(List<ProvisionalInvoiceDetailBean> priDtl) {
		this.priDtl = priDtl;
	}
	public double getTotalBCamount() {
		return TotalBCamount;
	}
	public void setTotalBCamount(double totalBCamount) {
		TotalBCamount = totalBCamount;
	}
	public double getTotalTCamount() {
		return TotalTCamount;
	}
	public void setTotalTCamount(double totalTCamount) {
		TotalTCamount = totalTCamount;
	}
	public String getCustomerAddress() {
		return customerAddress;
	}
	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}
	public String getCustomerPhoneNo() {
		return customerPhoneNo;
	}
	public void setCustomerPhoneNo(String customerPhoneNo) {
		this.customerPhoneNo = customerPhoneNo;
	}
	public String getCustomerFaxNo() {
		return customerFaxNo;
	}
	public void setCustomerFaxNo(String customerFaxNo) {
		this.customerFaxNo = customerFaxNo;
	}
	public String getCustomerEmail() {
		return customerEmail;
	}
	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}
	public String getCompanyAddress() {
		return companyAddress;
	}
	public void setCompanyAddress(String companyAddress) {
		this.companyAddress = companyAddress;
	}
	public String getCompanyPhoneNo() {
		return companyPhoneNo;
	}
	public void setCompanyPhoneNo(String companyPhoneNo) {
		this.companyPhoneNo = companyPhoneNo;
	}
	public String getCompanyFaxNo() {
		return companyFaxNo;
	}
	public void setCompanyFaxNo(String companyFaxNo) {
		this.companyFaxNo = companyFaxNo;
	}
	public String getCompanyEmail() {
		return companyEmail;
	}
	public void setCompanyEmail(String companyEmail) {
		this.companyEmail = companyEmail;
	}
	public String getCompanyCurrency() {
		return companyCurrency;
	}
	public void setCompanyCurrency(String companyCurrency) {
		this.companyCurrency = companyCurrency;
	}
	public String getInvoiceCreatedUser() {
		return invoiceCreatedUser;
	}
	public void setInvoiceCreatedUser(String invoiceCreatedUser) {
		this.invoiceCreatedUser = invoiceCreatedUser;
	}
	public String getTotalBCAmountInWords() {
		return totalBCAmountInWords;
	}
	public void setTotalBCAmountInWords(String totalBCAmountInWords) {
		this.totalBCAmountInWords = totalBCAmountInWords;
	}
	public String getTotalTCAmountInWords() {
		return totalTCAmountInWords;
	}
	public void setTotalTCAmountInWords(String totalTCAmountInWords) {
		this.totalTCAmountInWords = totalTCAmountInWords;
	}
	
	
}
