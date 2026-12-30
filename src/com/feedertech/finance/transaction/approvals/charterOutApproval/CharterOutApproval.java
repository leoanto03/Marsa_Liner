package com.feedertech.finance.transaction.approvals.charterOutApproval;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.UserRightsProperties;


public class CharterOutApproval extends UserRightsProperties implements Serializable{
	
	public String InvoiceNo;
	public String InvoiceDate;
	public String Company;
	public String CompanyCode;
	public String BlRelated;
	public String CustomerName;
	public String CustomerCode;
	public String MloCode;
	public String MloName;
	public String Subject;
	public String CurrencyName;
	public String CurrencyCode;
	public String ExchangeRate;
	public String Voyage;
	public String VesselCode;

	public String VesselName;
	public String ServiceCode;
	public String ServiceName;
	public int Unit20;
	public int Unit40;
	public String Pol;
	public String Pod;
	public String sailingDate;
	public String bl;
	private String baseCompany;
	private String payerAddress;

	public boolean isEdit;
	public String Port;
	public int PortSequence;
	public String AccountHeadName;
	public String AccountHeadCode;
	public List<CharterOutApprovalDetail> detailList;
	public double TotalBCamount;
	public double TotalTCamount;

	private String CustomerAddress;
	private String customerPhoneNo;
	private String customerFaxNo;
	private String customerEmail;
	private String CompanyAddress;
	private String CompanyPhoneNo;
	private String CompanyFaxNo;
	private String CompanyEmail;
	private String CompanyCurrency;

	private String totalBCAmountInWords;
	private String totalTCAmountInWords;

	public List vesselList;
	public List bLlist;
	public List customerList;
	public List mloList;
	public List voyageList;
	public List portList;

	public String id;
	public String text;
	private String printOption;
	
	private double fromCurrency;
	private double toCurrency;
	

	public String accountHeadHdr;
	public String accountHeadDtl;
	private String subGrouphdr;
	private String subGroupdtl;
	public String getInvoiceNo() {
		return InvoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		InvoiceNo = invoiceNo;
	}
	public String getInvoiceDate() {
		return InvoiceDate;
	}
	public void setInvoiceDate(String invoiceDate) {
		InvoiceDate = invoiceDate;
	}
	public String getCompany() {
		return Company;
	}
	public void setCompany(String company) {
		Company = company;
	}
	public String getCompanyCode() {
		return CompanyCode;
	}
	public void setCompanyCode(String companyCode) {
		CompanyCode = companyCode;
	}
	public String getBlRelated() {
		return BlRelated;
	}
	public void setBlRelated(String blRelated) {
		BlRelated = blRelated;
	}
	public String getCustomerName() {
		return CustomerName;
	}
	public void setCustomerName(String customerName) {
		CustomerName = customerName;
	}
	public String getCustomerCode() {
		return CustomerCode;
	}
	public void setCustomerCode(String customerCode) {
		CustomerCode = customerCode;
	}
	public String getMloCode() {
		return MloCode;
	}
	public void setMloCode(String mloCode) {
		MloCode = mloCode;
	}
	public String getMloName() {
		return MloName;
	}
	public void setMloName(String mloName) {
		MloName = mloName;
	}
	public String getSubject() {
		return Subject;
	}
	public void setSubject(String subject) {
		Subject = subject;
	}
	public String getCurrencyName() {
		return CurrencyName;
	}
	public void setCurrencyName(String currencyName) {
		CurrencyName = currencyName;
	}
	public String getCurrencyCode() {
		return CurrencyCode;
	}
	public void setCurrencyCode(String currencyCode) {
		CurrencyCode = currencyCode;
	}
	public String getExchangeRate() {
		return ExchangeRate;
	}
	public void setExchangeRate(String exchangeRate) {
		ExchangeRate = exchangeRate;
	}
	public String getVoyage() {
		return Voyage;
	}
	public void setVoyage(String voyage) {
		Voyage = voyage;
	}
	public String getVesselCode() {
		return VesselCode;
	}
	public void setVesselCode(String vesselCode) {
		VesselCode = vesselCode;
	}
	public String getVesselName() {
		return VesselName;
	}
	public void setVesselName(String vesselName) {
		VesselName = vesselName;
	}
	public String getServiceCode() {
		return ServiceCode;
	}
	public void setServiceCode(String serviceCode) {
		ServiceCode = serviceCode;
	}
	public String getServiceName() {
		return ServiceName;
	}
	public void setServiceName(String serviceName) {
		ServiceName = serviceName;
	}
	public int getUnit20() {
		return Unit20;
	}
	public void setUnit20(int unit20) {
		Unit20 = unit20;
	}
	public int getUnit40() {
		return Unit40;
	}
	public void setUnit40(int unit40) {
		Unit40 = unit40;
	}
	public String getPol() {
		return Pol;
	}
	public void setPol(String pol) {
		Pol = pol;
	}
	public String getPod() {
		return Pod;
	}
	public void setPod(String pod) {
		Pod = pod;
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
	public String getBaseCompany() {
		return baseCompany;
	}
	public void setBaseCompany(String baseCompany) {
		this.baseCompany = baseCompany;
	}
	public String getPayerAddress() {
		return payerAddress;
	}
	public void setPayerAddress(String payerAddress) {
		this.payerAddress = payerAddress;
	}
	public boolean isEdit() {
		return isEdit;
	}
	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}
	public String getPort() {
		return Port;
	}
	public void setPort(String port) {
		Port = port;
	}
	public int getPortSequence() {
		return PortSequence;
	}
	public void setPortSequence(int portSequence) {
		PortSequence = portSequence;
	}
	public String getAccountHeadName() {
		return AccountHeadName;
	}
	public void setAccountHeadName(String accountHeadName) {
		AccountHeadName = accountHeadName;
	}
	public String getAccountHeadCode() {
		return AccountHeadCode;
	}
	public void setAccountHeadCode(String accountHeadCode) {
		AccountHeadCode = accountHeadCode;
	}
	
	public List<CharterOutApprovalDetail> getDetailList() {
		return detailList;
	}
	public void setDetailList(List<CharterOutApprovalDetail> detailList) {
		this.detailList = detailList;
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
		return CustomerAddress;
	}
	public void setCustomerAddress(String customerAddress) {
		CustomerAddress = customerAddress;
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
		return CompanyAddress;
	}
	public void setCompanyAddress(String companyAddress) {
		CompanyAddress = companyAddress;
	}
	public String getCompanyPhoneNo() {
		return CompanyPhoneNo;
	}
	public void setCompanyPhoneNo(String companyPhoneNo) {
		CompanyPhoneNo = companyPhoneNo;
	}
	public String getCompanyFaxNo() {
		return CompanyFaxNo;
	}
	public void setCompanyFaxNo(String companyFaxNo) {
		CompanyFaxNo = companyFaxNo;
	}
	public String getCompanyEmail() {
		return CompanyEmail;
	}
	public void setCompanyEmail(String companyEmail) {
		CompanyEmail = companyEmail;
	}
	public String getCompanyCurrency() {
		return CompanyCurrency;
	}
	public void setCompanyCurrency(String companyCurrency) {
		CompanyCurrency = companyCurrency;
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
	public List getVesselList() {
		return vesselList;
	}
	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}
	public List getbLlist() {
		return bLlist;
	}
	public void setbLlist(List bLlist) {
		this.bLlist = bLlist;
	}
	public List getCustomerList() {
		return customerList;
	}
	public void setCustomerList(List customerList) {
		this.customerList = customerList;
	}
	public List getMloList() {
		return mloList;
	}
	public void setMloList(List mloList) {
		this.mloList = mloList;
	}
	public List getVoyageList() {
		return voyageList;
	}
	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}
	public List getPortList() {
		return portList;
	}
	public void setPortList(List portList) {
		this.portList = portList;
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
	public String getPrintOption() {
		return printOption;
	}
	public void setPrintOption(String printOption) {
		this.printOption = printOption;
	}
	public double getFromCurrency() {
		return fromCurrency;
	}
	public void setFromCurrency(double fromCurrency) {
		this.fromCurrency = fromCurrency;
	}
	public double getToCurrency() {
		return toCurrency;
	}
	public void setToCurrency(double toCurrency) {
		this.toCurrency = toCurrency;
	}
	public String getAccountHeadHdr() {
		return accountHeadHdr;
	}
	public void setAccountHeadHdr(String accountHeadHdr) {
		this.accountHeadHdr = accountHeadHdr;
	}
	public String getAccountHeadDtl() {
		return accountHeadDtl;
	}
	public void setAccountHeadDtl(String accountHeadDtl) {
		this.accountHeadDtl = accountHeadDtl;
	}
	public String getSubGrouphdr() {
		return subGrouphdr;
	}
	public void setSubGrouphdr(String subGrouphdr) {
		this.subGrouphdr = subGrouphdr;
	}
	public String getSubGroupdtl() {
		return subGroupdtl;
	}
	public void setSubGroupdtl(String subGroupdtl) {
		this.subGroupdtl = subGroupdtl;
	}
	
	
}