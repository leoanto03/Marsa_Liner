package com.feedertech.finance.transaction.approvals.disputeCorrection;


import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public class DisputeCorrectionBean {

	private String companyCode;
	private String payerCode;
	private String filterPayerCode;
	private String filterCustomerCode;
	private String payerName;
	private double credit;
	private double debit;
	private String PayerType;
	private String Companytype;
	private String paymentCode;
	private String isInvoiceAmount;
	private String bcAmount;
	private List<SelectivityBean> bulkInvoice;
	private boolean success;
	private String filePath;
	private String createdby;

	// added for dtl list

	 

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	private String transactionNo;
	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	private String transactionDate;
	private String transactionDate1;
	private String sailingDate1;
	
	private double transactionAmount;
	private double receivedAmount;
	private double balanceAmount;
	private int ageInDays;
	private String vessel;
	private String voyageCode;
	private String pol;
	private String pod;
	private String company;
	private String location;
	private String sailingDate;
	private String service;
	private double tcAmount1;
	private String fromDate;
	private String toDate;
	private String query;
	private String disputeId;
	private String createdBy;
	private String assignedTo;
	private String department;
	private boolean isEdit;
	private String departmentId;
	private String status;
	private String remarks;
	private String customer;
	private String payer;
	private String  invoiceType;
	private String creditNoteNo;
	private String pendingDays;
	
	private String  oldDept;
	private String modifiedBy;
	private boolean deptFlag;
	
	private String  cnType;
	private String cnApplicable;
	private List files;
	private String filename;
	private String filepath;
	private String disputepath;
    private String canumber;
	private List<DisputeCorrectionBean> deptChangeLog;
    
    
	public List<DisputeCorrectionBean> getDeptChangeLog() {
		return deptChangeLog;
	}

	public void setDeptChangeLog(List<DisputeCorrectionBean> deptChangeLog) {
		this.deptChangeLog = deptChangeLog;
	}

	public String getCanumber() {
		return canumber;
	}

	public void setCanumber(String canumber) {
		this.canumber = canumber;
	}

	public String getCnType() {
		return cnType;
	}

	public void setCnType(String cnType) {
		this.cnType = cnType;
	}

	public String getCnApplicable() {
		return cnApplicable;
	}

	public void setCnApplicable(String cnApplicable) {
		this.cnApplicable = cnApplicable;
	}

	public boolean isDeptFlag() {
		return deptFlag;
	}

	public void setDeptFlag(boolean deptFlag) {
		this.deptFlag = deptFlag;
	}

	public String getOldDept() {
		return oldDept;
	}

	public void setOldDept(String oldDept) {
		this.oldDept = oldDept;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getPendingDays() {
		return pendingDays;
	}

	public void setPendingDays(String pendingDays) {
		this.pendingDays = pendingDays;
	}

	public String getCreditNoteNo() {
		return creditNoteNo;
	}

	public void setCreditNoteNo(String creditNoteNo) {
		this.creditNoteNo = creditNoteNo;
	}

	public String getInvoiceType() {
		return invoiceType;
	}

	public void setInvoiceType(String invoiceType) {
		this.invoiceType = invoiceType;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getPayer() {
		return payer;
	}

	public void setPayer(String payer) {
		this.payer = payer;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(String departmentId) {
		this.departmentId = departmentId;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getDisputeId() {
		return disputeId;
	}

	public void setDisputeId(String disputeId) {
		this.disputeId = disputeId;
	}

	private String customerCode;
	private String customerName;

	private String paymentCenterName;

	private String isCustomer;

	private List<DisputeCorrectionBean> lDetailList;

	public String getQuery() {
		return query;
	}

	public void setQuery(String query) {
		this.query = query;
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

	public List<DisputeCorrectionBean> getlDetailList() {
		return lDetailList;
	}

	public void setlDetailList(List<DisputeCorrectionBean> lDetailList) {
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
		return tcAmount1;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount1 = tcAmount;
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

	public String getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(String bcAmount) {
		this.bcAmount = bcAmount;
	}

	public List getFiles() {
		return files;
	}

	public void setFiles(List files) {
		this.files = files;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getFilepath() {
		return filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}

	public String getDisputepath() {
		return disputepath;
	}

	public void setDisputepath(String disputepath) {
		this.disputepath = disputepath;
	}

	public String getTransactionDate1() {
		return transactionDate1;
	}

	public void setTransactionDate1(String transactionDate1) {
		this.transactionDate1 = transactionDate1;
	}

	public String getSailingDate1() {
		return sailingDate1;
	}

	public void setSailingDate1(String sailingDate1) {
		this.sailingDate1 = sailingDate1;
	}

	public String getCreatedby() {
		return createdby;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	
	
}
