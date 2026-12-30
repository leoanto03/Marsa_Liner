package com.feedertech.finance.invoice.purchaseinvoice;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.UserRightsProperties;

@AuditLoggableType(tableName = "Purchase_Invoice_Hdr", formCode = "F0186")
public class PurchaseInvoiceListBean extends UserRightsProperties {

	private String puchaseInvoiceNo;
	private String puchaseInvoiceDate;
	private String partyInvoiceNo;
	private String currency;
	private String reversedFor;
	private String description;
	private String supplier;
	private String charterHire;
	private String charterName;
	private String vesselName;
	private String voyageName;
	private String statemnetCode;
	private String message;
	private Boolean fileexist;
	private double localAmount;


	
	private boolean isVerified;
	private boolean isDelete;
	private String loginCompany;
	private String loginId;
//	private String approveStatus;


	private String purchaseDraftNo;
	private String draftMode;
	private String partyInvoiceDate;
	private double exchangeRate;
	private double exgRate;
	private double bcAmount;
	private String purchaseOrderNo;
	private String dueDate;
	private String company;
	private double tcAmount;
	private double bcTotal;
	private double tcTotal;
	private String isAgent;
	private String createdDt;
	private String createdName;
	
	private List<PurchaseInvDueDateBean> purInvDueDateDtls;
	private List<PurchaseInvoiceDetailBean> purchaseInvoiceDetail;

	private String accountHeadCode;
	private String accountHeadName;
	private String supplierName;

	private String subGrpCode;
	private String subGrpName;
	private String refNo;

	private String id;
	private String text;
	
	private String fromPurInvoiceNo;
	private String toPurInvoiceNo;

	private List<PurchaseInvoiceListBean> pOList;
	private List<PurchaseInvoiceListBean> subAccountCodeList;

	private String danaosInvoiceNo;
	private String jvNo;
	
	private String migratedPINDate;
	private double fromCurrency;	
	private double toCurrency;
	
	private String fromDate;
	private String toDate;
	private String createdBy;
	
	private String purchaseinvoiceNo;
	private String purchaseinvoiceCode;
	private String purchaseinvoiceDate;
	private String mloName;
	private String invoiceNo;
	private String creditAmount;
	private String creditAmountUSD;
	private String approveStatus;
	private String location;
	private boolean msaFlag;
	private boolean tradeflag;
	private boolean success;
	private String date;
	private String approvedby;
	private String payment_order_no;
	
	private List<PurchaseInvoiceListBean> dateList;
	
	
	
	
	

    public String getPayment_order_no() {
		return payment_order_no;
	}

	public void setPayment_order_no(String payment_order_no) {
		this.payment_order_no = payment_order_no;
	}

	public String getApprovedby() {
		return approvedby;
	}

	public void setApprovedby(String approvedby) {
		this.approvedby = approvedby;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public boolean isTradeflag() {
		return tradeflag;
	}

	public void setTradeflag(boolean tradeflag) {
		this.tradeflag = tradeflag;
	}

	public boolean isMsaFlag() {
		return msaFlag;
	}

	public void setMsaFlag(boolean msaFlag) {
		this.msaFlag = msaFlag;
	}
	
	
	
	

	public String getVoyageName() {
		return voyageName;
	}

	public void setVoyageName(String voyageName) {
		this.voyageName = voyageName;
	}

	public Boolean getFileexist() {
		return fileexist;
	}

	public void setFileexist(Boolean fileexist) {
		this.fileexist = fileexist;
	}

	public String getPurchaseDraftNo() {
		return purchaseDraftNo;
	}

	public void setPurchaseDraftNo(String purchaseDraftNo) {
		this.purchaseDraftNo = purchaseDraftNo;
	}

	public String getDraftMode() {
		return draftMode;
	}

	public void setDraftMode(String draftMode) {
		this.draftMode = draftMode;
	}
	public String getPurchaseinvoiceDate() {
		return purchaseinvoiceDate;
	}

	public void setPurchaseinvoiceDate(String purchaseinvoiceDate) {
		this.purchaseinvoiceDate = purchaseinvoiceDate;
	}

	public String getApproveStatus() {
		return approveStatus;
	}

	public void setApproveStatus(String approveStatus) {
		this.approveStatus = approveStatus;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getPurchaseinvoiceNo() {
		return purchaseinvoiceNo;
	}

	public void setPurchaseinvoiceNo(String purchaseinvoiceNo) {
		this.purchaseinvoiceNo = purchaseinvoiceNo;
	}

	public String getPurchaseinvoiceCode() {
		return purchaseinvoiceCode;
	}

	public void setPurchaseinvoiceCode(String purchaseinvoiceCode) {
		this.purchaseinvoiceCode = purchaseinvoiceCode;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getCreditAmount() {
		return creditAmount;
	}

	public void setCreditAmount(String creditAmount) {
		this.creditAmount = creditAmount;
	}

	public String getCreditAmountUSD() {
		return creditAmountUSD;
	}

	public void setCreditAmountUSD(String creditAmountUSD) {
		this.creditAmountUSD = creditAmountUSD;
	}

	public String getSubGrpCode() {
		return subGrpCode;
	}

	public void setSubGrpCode(String subGrpCode) {
		this.subGrpCode = subGrpCode;
	}

	public String getSubGrpName() {
		return subGrpName;
	}

	public void setSubGrpName(String subGrpName) {
		this.subGrpName = subGrpName;
	}

	@AuditLoggable(fieldName = "puchaseInvoiceNo", displayName = "Pur Invoice No")
	public String getPuchaseInvoiceNo() {
		return puchaseInvoiceNo;
	}

	public void setPuchaseInvoiceNo(String puchaseInvoiceNo) {
		this.puchaseInvoiceNo = puchaseInvoiceNo;
	}

	@AuditLoggable(fieldName = "puchaseInvoiceDate", displayName = "Pur Invoice Date")
	public String getPuchaseInvoiceDate() {
		return puchaseInvoiceDate;
	}

	public void setPuchaseInvoiceDate(String puchaseInvoiceDate) {
		this.puchaseInvoiceDate = puchaseInvoiceDate;
	}

	@AuditLoggable(fieldName = "partyInvoiceNo", displayName = "Party Invoice Date")
	public String getPartyInvoiceNo() {
		return partyInvoiceNo;
	}

	public void setPartyInvoiceNo(String partyInvoiceNo) {
		this.partyInvoiceNo = partyInvoiceNo;
	}

	@AuditLoggable(fieldName = "currency", displayName = "Currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@AuditLoggable(fieldName = "description", displayName = "Description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@AuditLoggable(fieldName = "supplier", displayName = "Supplier")
	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	@AuditLoggable(fieldName = "partyInvoiceDate", displayName = "Party Invoice Date")
	public String getPartyInvoiceDate() {
		return partyInvoiceDate;
	}

	public void setPartyInvoiceDate(String partyInvoiceDate) {
		this.partyInvoiceDate = partyInvoiceDate;
	}

	@AuditLoggable(fieldName = "exchangeRate", displayName = "Exchange Rate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	
	
	public double getExgRate() {
		return exgRate;
	}

	public void setExgRate(double exgRate) {
		this.exgRate = exgRate;
	}

	@AuditLoggable(fieldName = "bcAmount", displayName = "BC Amount")
	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	@AuditLoggable(fieldName = "purchaseOrderNo", displayName = "Purchase Order No")
	public String getPurchaseOrderNo() {
		return purchaseOrderNo;
	}

	public void setPurchaseOrderNo(String purchaseOrderNo) {
		this.purchaseOrderNo = purchaseOrderNo;
	}

	@AuditLoggable(fieldName = "dueDate", displayName = "Due Date")
	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	@AuditLoggable(fieldName = "company", displayName = "Company")
	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	@AuditLoggable(fieldName = "tcAmount", displayName = "TC Amount")
	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public double getBcTotal() {
		return bcTotal;
	}

	public void setBcTotal(double bcTotal) {
		this.bcTotal = bcTotal;
	}

	public double getTcTotal() {
		return tcTotal;
	}

	public void setTcTotal(double tcTotal) {
		this.tcTotal = tcTotal;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public List<PurchaseInvoiceDetailBean> getPurchaseInvoiceDetail() {
		return purchaseInvoiceDetail;
	}

	public void setPurchaseInvoiceDetail(List<PurchaseInvoiceDetailBean> purchaseInvoiceDetail) {
		this.purchaseInvoiceDetail = purchaseInvoiceDetail;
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

	public List<PurchaseInvoiceListBean> getpOList() {
		return pOList;
	}

	public void setpOList(List<PurchaseInvoiceListBean> pOList) {
		this.pOList = pOList;
	}

	public List<PurchaseInvoiceListBean> getSubAccountCodeList() {
		return subAccountCodeList;
	}

	public void setSubAccountCodeList(List<PurchaseInvoiceListBean> subAccountCodeList) {
		this.subAccountCodeList = subAccountCodeList;
	}

	public String getDanaosInvoiceNo() {
		return danaosInvoiceNo;
	}

	public void setDanaosInvoiceNo(String danaosInvoiceNo) {
		this.danaosInvoiceNo = danaosInvoiceNo;
	}

	public List<PurchaseInvDueDateBean> getPurInvDueDateDtls() {
		return purInvDueDateDtls;
	}

	public void setPurInvDueDateDtls(List<PurchaseInvDueDateBean> purInvDueDateDtls) {
		this.purInvDueDateDtls = purInvDueDateDtls;
	}

	@AuditLoggable(fieldName = "refNo", displayName = "Ref No")
	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String getFromPurInvoiceNo() {
		return fromPurInvoiceNo;
	}

	public String getToPurInvoiceNo() {
		return toPurInvoiceNo;
	}

	public void setFromPurInvoiceNo(String fromPurInvoiceNo) {
		this.fromPurInvoiceNo = fromPurInvoiceNo;
	}

	public void setToPurInvoiceNo(String toPurInvoiceNo) {
		this.toPurInvoiceNo = toPurInvoiceNo;
	}

	public String getJvNo() {
		return jvNo;
	}

	public void setJvNo(String jvNo) {
		this.jvNo = jvNo;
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
	public String getMigratedPINDate() {
		return migratedPINDate;
	}

	public void setMigratedPINDate(String migratedPINDate) {
		this.migratedPINDate = migratedPINDate;
	}

	public String getIsAgent() {
		return isAgent;
	}

	public void setIsAgent(String isAgent) {
		this.isAgent = isAgent;
	}

	public String getReversedFor() {
		return reversedFor;
	}

	public void setReversedFor(String reversedFor) {
		this.reversedFor = reversedFor;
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

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public boolean isVerified() {
		return isVerified;
	}

	public void setVerified(boolean isVerified) {
		this.isVerified = isVerified;
	}

	public boolean isDelete() {
		return isDelete;
	}

	public void setDelete(boolean isDelete) {
		this.isDelete = isDelete;
	}

	public String getLoginCompany() {
		return loginCompany;
	}

	public void setLoginCompany(String loginCompany) {
		this.loginCompany = loginCompany;
	}

	public String getLoginId() {
		return loginId;
	}

	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}

	public String getCharterHire() {
		return charterHire;
	}

	public void setCharterHire(String charterHire) {
		this.charterHire = charterHire;
	}

	public String getCharterName() {
		return charterName;
	}

	public void setCharterName(String charterName) {
		this.charterName = charterName;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getStatemnetCode() {
		return statemnetCode;
	}

	public void setStatemnetCode(String statemnetCode) {
		this.statemnetCode = statemnetCode;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	private String acctType;

	public String getAcctType() {
		return acctType;
	}

	public void setAcctType(String acctType) {
		this.acctType = acctType;
	}

	public String getCreatedName() {
		return createdName;
	}

	public void setCreatedName(String createdName) {
		this.createdName = createdName;
	}

	public String getCreatedDt() {
		return createdDt;
	}

	public void setCreatedDt(String createdDt) {
		this.createdDt = createdDt;
	}
	
	private List<PurchaseInvoiceListBean> fileList;

    public List<PurchaseInvoiceListBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<PurchaseInvoiceListBean> fileList) {
		this.fileList = fileList;
	}
	
	private String filename;
	private String invoiceno;

    public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getInvoiceno() {
		return invoiceno;
	}

	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}
	
	private String claimid;
	
	private String agentCorrectionId;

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
	
	private Integer filecount;

    public Integer getFilecount() {
		return filecount;
	}

	public void setFilecount(Integer filecount) {
		this.filecount = filecount;
	}

	public List<PurchaseInvoiceListBean> getDateList() {
		return dateList;
	}

	public void setDateList(List<PurchaseInvoiceListBean> dateList) {
		this.dateList = dateList;
	}

	public double getLocalAmount() {
		return localAmount;
	}

	public void setLocalAmount(double localAmount) {
		this.localAmount = localAmount;
	}

//	public List<PurchaseInvoiceListBean> getDateList() {
//		return dateList;
//	}
//
//	public void setDateList(List<PurchaseInvoiceListBean> dateList) {
//		this.dateList = dateList;
//	}
	
}
