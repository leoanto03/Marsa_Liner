package com.feedertech.finance.invoice.purchaseinvoice;

import java.util.List;

import com.feedertech.salesmktg.quotation.QuotationFileBean;

public class PrintPurchaseInvoiceBean {
	private String puchaseInvoiceNo;
	private String puchaseInvoiceDate;
	private String approveDate;
	private String partyInvoiceNo;

	private String description;
	private String supplierCode;
	private String supplierName;
	private String partyInvoiceDate;
	private String subaccountHeadCode;
	private List<PurchaseInvoiceListBean> fileList;
	private String claimid;
	private String agentCorrectionId;
	private String userId;
	private boolean msaFlag;
	private String createdt;
	private String posteddate;
	private String createdCode;
	private double localAmount;
	

    public String getCreatedt() {
		return createdt;
	}

	public void setCreatedt(String createdt) {
		this.createdt = createdt;
	}

	public String getPosteddate() {
		return posteddate;
	}

	public void setPosteddate(String posteddate) {
		this.posteddate = posteddate;
	}

	public boolean isMsaFlag() {
		return msaFlag;
	}

	public void setMsaFlag(boolean msaFlag) {
		this.msaFlag = msaFlag;
	}
	
	

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getClaimid() {
		return claimid;
	}

	public void setClaimid(String claimid) {
		this.claimid = claimid;
	}

	public String getAgentCorrectionId() {
		return agentCorrectionId;
	}

	public void setAgentCorrectionId(String agentCorrectionId) {
		this.agentCorrectionId = agentCorrectionId;
	}

	public List<PurchaseInvoiceListBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<PurchaseInvoiceListBean> fileList) {
		this.fileList = fileList;
	}

	public String getApproveDate() {
		return approveDate;
	}

	public void setApproveDate(String approveDate) {
		this.approveDate = approveDate;
	}

	private String dueDate;

	private String currency;
	private double exchangeRate;
	
	private String reversedFor;

	private String purchaseOrderNo;

	private String companyCode;
	private String companyName;

	private double bcAmount;
	private double tcAmount;

	private String accountHeadCode;
	private String accountHeadName;

	private String subGrpAcctCode;
	private String subGrpAcctName;

	private List<PurchaseInvoiceDetailBean> purchaseInvoiceDetail;

	
	private double TotalBCamount;
	private double TotalTCamount;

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

	private String totalBCAmountInWords;
	private String totalTCAmountInWords;
	private String jvNo;
	private String refNo;
	private String createdBy;
	private String approvedBy;
	private List<QuotationFileBean> files;
	private String accountType;
	
	

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public List<QuotationFileBean> getFiles() {
		return files;
	}

	public void setFiles(List<QuotationFileBean> files) {
		this.files = files;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getPuchaseInvoiceNo() {
		return puchaseInvoiceNo;
	}

	public String getPuchaseInvoiceDate() {
		return puchaseInvoiceDate;
	}

	public String getPartyInvoiceNo() {
		return partyInvoiceNo;
	}

	public String getDescription() {
		return description;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public String getPartyInvoiceDate() {
		return partyInvoiceDate;
	}

	public String getDueDate() {
		return dueDate;
	}

	public String getCurrency() {
		return currency;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public String getPurchaseOrderNo() {
		return purchaseOrderNo;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public String getCompanyName() {
		return companyName;
	}

	public double getBcAmount() {
		return bcAmount;
	}

	public double getTcAmount() {
		return tcAmount;
	}

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public String getSubGrpAcctCode() {
		return subGrpAcctCode;
	}

	public String getSubGrpAcctName() {
		return subGrpAcctName;
	}

	public List<PurchaseInvoiceDetailBean> getPurchaseInvoiceDetail() {
		return purchaseInvoiceDetail;
	}

	public void setPuchaseInvoiceNo(String puchaseInvoiceNo) {
		this.puchaseInvoiceNo = puchaseInvoiceNo;
	}

	public void setPuchaseInvoiceDate(String puchaseInvoiceDate) {
		this.puchaseInvoiceDate = puchaseInvoiceDate;
	}

	public void setPartyInvoiceNo(String partyInvoiceNo) {
		this.partyInvoiceNo = partyInvoiceNo;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public void setPartyInvoiceDate(String partyInvoiceDate) {
		this.partyInvoiceDate = partyInvoiceDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public void setPurchaseOrderNo(String purchaseOrderNo) {
		this.purchaseOrderNo = purchaseOrderNo;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public void setSubGrpAcctCode(String subGrpAcctCode) {
		this.subGrpAcctCode = subGrpAcctCode;
	}

	public void setSubGrpAcctName(String subGrpAcctName) {
		this.subGrpAcctName = subGrpAcctName;
	}

	public void setPurchaseInvoiceDetail(List<PurchaseInvoiceDetailBean> purchaseInvoiceDetail) {
		this.purchaseInvoiceDetail = purchaseInvoiceDetail;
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

	public String getCompanyLocation() {
		return companyLocation;
	}

	public void setCompanyLocation(String companyLocation) {
		this.companyLocation = companyLocation;
	}

	public String getJvNo() {
		return jvNo;
	}

	public void setJvNo(String jvNo) {
		this.jvNo = jvNo;
	}

	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String getReversedFor() {
		return reversedFor;
	}

	public void setReversedFor(String reversedFor) {
		this.reversedFor = reversedFor;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getSubaccountHeadCode() {
		return subaccountHeadCode;
	}

	public void setSubaccountHeadCode(String subaccountHeadCode) {
		this.subaccountHeadCode = subaccountHeadCode;
	}
	
	private String countcheck;

    public String getCountcheck() {
		return countcheck;
	}

	public void setCountcheck(String countcheck) {
		this.countcheck = countcheck;
	}
	
	private boolean tradeflag;

	public boolean isTradeflag() {
		return tradeflag;
	}

	public void setTradeflag(boolean tradeflag) {
		this.tradeflag = tradeflag;
	}

	public String getCreatedCode() {
		return createdCode;
	}

	public void setCreatedCode(String createdCode) {
		this.createdCode = createdCode;
	}

	public double getLocalAmount() {
		return localAmount;
	}

	public void setLocalAmount(double localAmount) {
		this.localAmount = localAmount;
	}
	
}
