package com.feedertech.finance.reports.receivable;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public class SOACustomerBean {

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
  private Integer limit;
	// added for dtl list

	private String transactionNo;
	private String referenceNo;
	public String getReferenceNo() {
		return referenceNo;
	}

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	private String transactionDate;

	private double transactionAmount;
	private double receivedAmount;
	private double balanceAmount;
	// AED equivalents (base amount * 3.6725) for the currency toggle
	private double transactionAmountAed;
	private double receivedAmountAed;
	private double balanceAmountAed;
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
	
	private String fromDate;
	private String toDate;
	
	private String customerCode;
	private String customerCategory;
	private String customerName;
	
	private String paymentCenterName;
	
	private String isCustomer;
	
	private String expFlag;
	
	private List<SOACustomerBean> lDetailList;
    private double expectedDays;
    private String exceptedDate;
	private String payergroupcode;
	// Agent Group id chosen on the screen; honoured only for non-agent users (see SoaAgentScope)
	private String agentGroup;
	// AGENT / PRINCIPAL / BOTH - honoured only for non-agent users (see SoaAgentScope)
	private String userType;
	private String countryCode;
	private String vesselId;
	private String voyageNo;
	 
	private String wo_no;

	public String getCustomerCategory() {
		return customerCategory;
	}

	public void setCustomerCategory(String customerCategory) {
		this.customerCategory = customerCategory;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	// Who raised the document (employee name); filled for the Agent column of the detail rows
	private String agentName;

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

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

	public String getPayergroupcode() {
		return payergroupcode;
	}

	public void setPayergroupcode(String payergroupcode) {
		this.payergroupcode = payergroupcode;
	}

	public double getExpectedDays() {
		return expectedDays;
	}

	public void setExpectedDays(double expectedDays) {
		this.expectedDays = expectedDays;
	}

	public String getExceptedDate() {
		return exceptedDate;
	}

	public void setExceptedDate(String exceptedDate) {
		this.exceptedDate = exceptedDate;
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

	public List<SOACustomerBean> getlDetailList() {
		return lDetailList;
	}

	public void setlDetailList(List<SOACustomerBean> lDetailList) {
		this.lDetailList = lDetailList;
	}

	public double getBalanceAmount() {
		return balanceAmount;
	}

	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}

	public double getTransactionAmountAed() {
		return transactionAmountAed;
	}

	public void setTransactionAmountAed(double transactionAmountAed) {
		this.transactionAmountAed = transactionAmountAed;
	}

	public double getReceivedAmountAed() {
		return receivedAmountAed;
	}

	public void setReceivedAmountAed(double receivedAmountAed) {
		this.receivedAmountAed = receivedAmountAed;
	}

	public double getBalanceAmountAed() {
		return balanceAmountAed;
	}

	public void setBalanceAmountAed(double balanceAmountAed) {
		this.balanceAmountAed = balanceAmountAed;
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

	public String getExpFlag() {
		return expFlag;
	}

	public void setExpFlag(String expFlag) {
		this.expFlag = expFlag;
	}

	public Integer getLimit() {
		return limit;
	}

	public void setLimit(Integer limit) {
		this.limit = limit;
	}

	public String getWo_no() {
		return wo_no;
	}

	public void setWo_no(String wo_no) {
		this.wo_no = wo_no;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}



	

	
}
