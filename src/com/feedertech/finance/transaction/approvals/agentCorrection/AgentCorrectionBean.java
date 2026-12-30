package com.feedertech.finance.transaction.approvals.agentCorrection;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public class AgentCorrectionBean {

	private String id;
	private String attachmentL1="N";
	private String attachmentL2="N";
	private String invoiceDate;
	private String level;
	
	public String getAttachmentL2() {
		return attachmentL2;
	}

	public void setAttachmentL2(String attachmentL2) {
		this.attachmentL2 = attachmentL2;
	}

	public String getAttachmentL1() {
		return attachmentL1;
	}

	public void setAttachmentL1(String attachmentL1) {
		this.attachmentL1 = attachmentL1;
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
	private String createdDate;
	private String submittedDate;
	public String getSubmittedDate() {
		return submittedDate;
	}

	public void setSubmittedDate(String submittedDate) {
		this.submittedDate = submittedDate;
	}
	private String level2;
	private String	level1;
	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getLevel2() {
		return level2;
	}

	public void setLevel2(String level2) {
		this.level2 = level2;
	}

	public String getLevel1() {
		return level1;
	}

	public void setLevel1(String level1) {
		this.level1 = level1;
	}
	private String text;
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
	private List<SelectivityBean> bulkInvoice;
	private List files;
	private List<AgentCorrectionBean> lBean;
	private String fileName;
	private String empid;
	private String portCode;
	// added for dtl list

	private String transactionNo;
	private String mail;
	private String accountHeadCode;
	private String subAccountCode;
	private String approveDate;
	
	
	public String getSubAccountCode() {
		return subAccountCode;
	}

	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
	}

	public String getApproveDate() {
		return approveDate;
	}

	public void setApproveDate(String approveDate) {
		this.approveDate = approveDate;
	}

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	private String transactionDate;
	private double transactionAmount;
	private double receivedAmount;
	private double balanceAmount;
	private int ageInDays;
	private String vessel;
	private String pol;
	private String pod;
	private String company;
	private String location;
	private String sailingDate;
	private String service;
	private String fromDate;
	private String toDate;
	private String query;
	private String disputeId;
	private String createdBy;
	private String createdByMail;
	private String assignedTo;
	private boolean isEdit;
	private String departmentId;
	private String status;
	private String remarks;
	private String customer;
	private String payer;
	private String invoiceType;
	private String creditNoteNo;

	private String approveStatus;
	private String mailStatus;

	// Agent

	private String claimId;
	private Integer agentCorrectionId;
	private String agent;
	private String agentName;
	private String department;
	private String currencyCode;
	private Double exchangeRate;
	private String approvedBy;
	private String claimReason;
	private String natureOfExpenses;
	private Double tcAmount;
	private Double bcAmount;
	private String filePath;
	private String level1Approval;
	private String level2Approval;
	private String vesselCode;
	private String voyageCode;
	private String vesselCode1;
	private String voyageCode1;
	public String getVesselCode1() {
		return vesselCode1;
	}

	public void setVesselCode1(String vesselCode1) {
		this.vesselCode1 = vesselCode1;
	}

	public String getVoyageCode1() {
		return voyageCode1;
	}

	public void setVoyageCode1(String voyageCode1) {
		this.voyageCode1 = voyageCode1;
	}
	private String vesselName;
	private String voyageName;
	private String statusN;
	private String mdaNo;
	private String approveStatuss;

	private String month;
    private String year;
    private String msaMonth;
    private String msaYear;
	
	private String agentclaim;

	private String  level1app;
	private String level2app;

	private String  appr1remarks;
	private String appr2remarks;
	
	
	private String employee;
	private String costto;
	private String level1remarks;
	private String approvedBy2;
	private String agentCrtapprovedBy2;
	private String level1Uphist;
	private String level2Uphist;
	private List<String> llevel1Uphist;
	private List<String> llevel2Uphist;
	private String loginid;
	private String loginEmail;
	private String claimEmplist;
	private String empLevel1;
	private String empLevel2;
	private String msa;
	private String isAgent; 
	
	private String filePathl1;
	private List filesl1;
	private String fileNamel1;
	private List<AgentCorrectionBean> l1file;
	private List<AgentCorrectionBean> l2file;
	
	public List<AgentCorrectionBean> getL2file() {
		return l2file;
	}

	public void setL2file(List<AgentCorrectionBean> l2file) {
		this.l2file = l2file;
	}

	public String getAppr1remarks() {
		return appr1remarks;
	}

	public void setAppr1remarks(String appr1remarks) {
		this.appr1remarks = appr1remarks;
	}

	public String getAppr2remarks() {
		return appr2remarks;
	}

	public void setAppr2remarks(String appr2remarks) {
		this.appr2remarks = appr2remarks;
	}

	public String getLevel1app() {
		return level1app;
	}

	public void setLevel1app(String level1app) {
		this.level1app = level1app;
	}

	public String getLevel2app() {
		return level2app;
	}

	public void setLevel2app(String level2app) {
		this.level2app = level2app;
	}

	public String getAgentclaim() {
		return agentclaim;
	}

	public void setAgentclaim(String agentclaim) {
		this.agentclaim = agentclaim;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getApproveStatuss() {
		return approveStatuss;
	}

	public void setApproveStatuss(String approveStatuss) {
		this.approveStatuss = approveStatuss;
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

	public String getVoyageName() {
		return voyageName;
	}

	public void setVoyageName(String voyageName) {
		this.voyageName = voyageName;
	}

	public String getLevel1Approval() {
		return level1Approval;
	}

	public void setLevel1Approval(String level1Approval) {
		this.level1Approval = level1Approval;
	}

	public String getLevel2Approval() {
		return level2Approval;
	}

	public void setLevel2Approval(String level2Approval) {
		this.level2Approval = level2Approval;
	}

	public String getClaimId() {
		return claimId;
	}

	public void setClaimId(String claimId) {
		this.claimId = claimId;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public Integer getAgentCorrectionId() {
		return agentCorrectionId;
	}

	public void setAgentCorrectionId(Integer agentCorrectionId) {
		this.agentCorrectionId = agentCorrectionId;
	}

	public String getAgent() {
		return agent;
	}

	public void setAgent(String agent) {
		this.agent = agent;
	}

	public Double getTcAmount() {
		return tcAmount;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public Double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(Double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getClaimReason() {
		return claimReason;
	}

	public void setClaimReason(String claimReason) {
		this.claimReason = claimReason;
	}

	public String getNatureOfExpenses() {
		return natureOfExpenses;
	}

	public void setNatureOfExpenses(String natureOfExpenses) {
		this.natureOfExpenses = natureOfExpenses;
	}

	public Double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(Double bcAmount) {
		this.bcAmount = bcAmount;
	}

	public void setTcAmount(Double tcAmount) {
		this.tcAmount = tcAmount;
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

	private List<AgentCorrectionBean> lDetailList;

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

	public List<AgentCorrectionBean> getlDetailList() {
		return lDetailList;
	}

	public void setlDetailList(List<AgentCorrectionBean> lDetailList) {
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

	public String getStatusN() {
		return statusN;
	}

	public void setStatusN(String statusN) {
		this.statusN = statusN;
	}

	public String getMdaNo() {
		return mdaNo;
	}

	public void setMdaNo(String mdaNo) {
		this.mdaNo = mdaNo;
	}

	public String getApproveStatus() {
		return approveStatus;
	}

	public void setApproveStatus(String approveStatus) {
		this.approveStatus = approveStatus;
	}

	public String getMailStatus() {
		return mailStatus;
	}

	public void setMailStatus(String mailStatus) {
		this.mailStatus = mailStatus;
	}

	public List getFiles() {
		return files;
	}

	public void setFiles(List files) {
		this.files = files;
	}

	public String getEmpid() {
		return empid;
	}

	public void setEmpid(String empid) {
		this.empid = empid;
	}
	
	private String approvedRemarks;
	private String approvedCreatedby;
	private String approvedCreateddate;
	private String approvedRemarksec;
	private String empnamesh;
	
	public String getApprovedRemarksec() {
		return approvedRemarksec;
	}

	public void setApprovedRemarksec(String approvedRemarksec) {
		this.approvedRemarksec = approvedRemarksec;
	}

	public String getApprovedRemarks() {
		return approvedRemarks;
	}

	public void setApprovedRemarks(String approvedRemarks) {
		this.approvedRemarks = approvedRemarks;
	}

	public String getApprovedCreatedby() {
		return approvedCreatedby;
	}

	public void setApprovedCreatedby(String approvedCreatedby) {
		this.approvedCreatedby = approvedCreatedby;
	}

	public String getApprovedCreateddate() {
		return approvedCreateddate;
	}

	public void setApprovedCreateddate(String approvedCreateddate) {
		this.approvedCreateddate = approvedCreateddate;
	}

	public List<AgentCorrectionBean> getlBean() {
		return lBean;
	}

	public void setlBean(List<AgentCorrectionBean> lBean) {
		this.lBean = lBean;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getEmployee() {
		return employee;
	}

	public void setEmployee(String employee) {
		this.employee = employee;
	}

	public String getCostto() {
		return costto;
	}

	public void setCostto(String costto) {
		this.costto = costto;
	}

	public String getLevel1remarks() {
		return level1remarks;
	}

	public void setLevel1remarks(String level1remarks) {
		this.level1remarks = level1remarks;
	}

	public String getApprovedBy2() {
		return approvedBy2;
	}

	public void setApprovedBy2(String approvedBy2) {
		this.approvedBy2 = approvedBy2;
	}

	public String getAgentCrtapprovedBy2() {
		return agentCrtapprovedBy2;
	}

	public void setAgentCrtapprovedBy2(String agentCrtapprovedBy2) {
		this.agentCrtapprovedBy2 = agentCrtapprovedBy2;
	}

	public String getLevel1Uphist() {
		return level1Uphist;
	}

	public void setLevel1Uphist(String level1Uphist) {
		this.level1Uphist = level1Uphist;
	}

	public String getLevel2Uphist() {
		return level2Uphist;
	}

	public void setLevel2Uphist(String level2Uphist) {
		this.level2Uphist = level2Uphist;
	}

	public List<String> getLlevel1Uphist() {
		return llevel1Uphist;
	}

	public void setLlevel1Uphist(List<String> llevel1Uphist) {
		this.llevel1Uphist = llevel1Uphist;
	}

	public List<String> getLlevel2Uphist() {
		return llevel2Uphist;
	}

	public void setLlevel2Uphist(List<String> llevel2Uphist) {
		this.llevel2Uphist = llevel2Uphist;
	}

	public String getLoginid() {
		return loginid;
	}

	public void setLoginid(String loginid) {
		this.loginid = loginid;
	}

	public String getLoginEmail() {
		return loginEmail;
	}

	public void setLoginEmail(String loginEmail) {
		this.loginEmail = loginEmail;
	}

	public String getClaimEmplist() {
		return claimEmplist;
	}

	public void setClaimEmplist(String claimEmplist) {
		this.claimEmplist = claimEmplist;
	}

	public String getEmpLevel1() {
		return empLevel1;
	}

	public void setEmpLevel1(String empLevel1) {
		this.empLevel1 = empLevel1;
	}

	public String getEmpLevel2() {
		return empLevel2;
	}

	public void setEmpLevel2(String empLevel2) {
		this.empLevel2 = empLevel2;
	}

	public String getFilePathl1() {
		return filePathl1;
	}

	public void setFilePathl1(String filePathl1) {
		this.filePathl1 = filePathl1;
	}

	public List getFilesl1() {
		return filesl1;
	}

	public void setFilesl1(List filesl1) {
		this.filesl1 = filesl1;
	}
	
	public List getFilesl2() {
		return filesl1;
	}

	public void setFilesl2(List filesl1) {
		this.filesl1 = filesl1;
	}

	public String getFileNamel1() {
		return fileNamel1;
	}

	public void setFileNamel1(String fileNamel1) {
		this.fileNamel1 = fileNamel1;
	}

	public String getEmpnamesh() {
		return empnamesh;
	}

	public void setEmpnamesh(String empnamesh) {
		this.empnamesh = empnamesh;
	}

	public List<AgentCorrectionBean> getL1file() {
		return l1file;
	}

	public void setL1file(List<AgentCorrectionBean> l1file) {
		this.l1file = l1file;
	}

	public String getMsa() {
		return msa;
	}

	public void setMsa(String msa) {
		this.msa = msa;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getIsAgent() {
		return isAgent;
	}

	public void setIsAgent(String isAgent) {
		this.isAgent = isAgent;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getMsaMonth() {
		return msaMonth;
	}

	public void setMsaMonth(String msaMonth) {
		this.msaMonth = msaMonth;
	}

	public String getMsaYear() {
		return msaYear;
	}

	public void setMsaYear(String msaYear) {
		this.msaYear = msaYear;
	}
	
	
	private String vendorCode;

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	private String autoFlag;

	public String getAutoFlag() {
		return autoFlag;
	}

	public void setAutoFlag(String autoFlag) {
		this.autoFlag = autoFlag;
	}
	
	private String invoiceNumber;

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}
	
	private String supplierCode;

	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}
	
	private String redirectedDate;


	public String getRedirectedDate() {
		return redirectedDate;
	}

	public void setRedirectedDate(String redirectedDate) {
		this.redirectedDate = redirectedDate;
	}

	public String getCreatedByMail() {
		return createdByMail;
	}

	public void setCreatedByMail(String createdByMail) {
		this.createdByMail = createdByMail;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	
}
