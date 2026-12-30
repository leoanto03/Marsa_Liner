package com.feedertech.finance.transaction.approvals.charterOutApproval;

import java.util.List;

import com.feedertech.finance.invoice.SlotMessageDtlBean;

public class PrintCharterOutApprovalBean {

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
	public List<CharterOutApprovalDetail> detailList;
	public List<SlotMessageDtlBean> slotMsgContainerList;
	public List<SlotMessageDtlBean> stackUsageContList;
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

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public String getCompany() {
		return company;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public String getBlRelated() {
		return blRelated;
	}

	public String getCustomerName() {
		return customerName;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public String getMloCode() {
		return mloCode;
	}

	public String getMloName() {
		return mloName;
	}

	public String getSubject() {
		return subject;
	}

	public String getCurrencyName() {
		return currencyName;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public String getExchangeRate() {
		return exchangeRate;
	}

	public String getVoyage() {
		return voyage;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public String getServiceName() {
		return serviceName;
	}

	public int getUnit20() {
		return unit20;
	}

	public int getUnit40() {
		return unit40;
	}

	public String getPol() {
		return pol;
	}

	public String getPod() {
		return pod;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public String getBl() {
		return bl;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public String getPort() {
		return port;
	}

	public int getPortSequence() {
		return portSequence;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	

	public double getTotalBCamount() {
		return TotalBCamount;
	}

	public double getTotalTCamount() {
		return TotalTCamount;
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

	public String getTotalBCAmountInWords() {
		return totalBCAmountInWords;
	}

	public String getTotalTCAmountInWords() {
		return totalTCAmountInWords;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public void setBlRelated(String blRelated) {
		this.blRelated = blRelated;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public void setUnit20(int unit20) {
		this.unit20 = unit20;
	}

	public void setUnit40(int unit40) {
		this.unit40 = unit40;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public void setBl(String bl) {
		this.bl = bl;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public void setPortSequence(int portSequence) {
		this.portSequence = portSequence;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	

	public List<CharterOutApprovalDetail> getDetailList() {
		return detailList;
	}

	public void setDetailList(List<CharterOutApprovalDetail> detailList) {
		this.detailList = detailList;
	}

	public void setTotalBCamount(double totalBCamount) {
		TotalBCamount = totalBCamount;
	}

	public void setTotalTCamount(double totalTCamount) {
		TotalTCamount = totalTCamount;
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

	public void setTotalBCAmountInWords(String totalBCAmountInWords) {
		this.totalBCAmountInWords = totalBCAmountInWords;
	}

	public void setTotalTCAmountInWords(String totalTCAmountInWords) {
		this.totalTCAmountInWords = totalTCAmountInWords;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getInvoiceCreatedUser() {
		return invoiceCreatedUser;
	}

	public void setInvoiceCreatedUser(String invoiceCreatedUser) {
		this.invoiceCreatedUser = invoiceCreatedUser;
	}

	public List<SlotMessageDtlBean> getSlotMsgContainerList() {
		return slotMsgContainerList;
	}

	public void setSlotMsgContainerList(List<SlotMessageDtlBean> slotMsgContainerList) {
		this.slotMsgContainerList = slotMsgContainerList;
	}

	public List<SlotMessageDtlBean> getStackUsageContList() {
		return stackUsageContList;
	}

	public void setStackUsageContList(List<SlotMessageDtlBean> stackUsageContList) {
		this.stackUsageContList = stackUsageContList;
	}
	
}
