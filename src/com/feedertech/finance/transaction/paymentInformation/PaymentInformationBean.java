package com.feedertech.finance.transaction.paymentInformation;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;

@AuditLoggableType(tableName = "Payment Order", formCode = "F0257")
public class PaymentInformationBean {

	private String paymentInformationNo;
	private String paymentInformationDate;
	private String supplierName;
	private String supplierCode;
	private String createdDate;
	private String approvedBy;

	// for pending Payment Information List
	private String piFromDate;
	private String piToDate;
	private String totalBC;
	private String totalTC;

	private String dueDate;
	private String partyInvoiceNo;
	//private  partyInvoiceNo;
	private String partyInvoiceDate;
	private String invoiceNo;
	private String invoiceDate;
	private String currency;
	private Double bcAmount;
	private Double tcAmount;
	private double exchangeRate;
	private Double pendingAmount;
	private Double paidAmount;
	private double payAmount;
	private double payTCAmount;
	private double totalPayAmount;
	private double totalPayTCAmount;
	private double totalLocalAmount;
	private double invoiceAmount;
    private double originalBcAmount;
	private double localAmountAed;
	
	private String sPayAmount;
	private String sPayTCAmount;

	private String companyCode;
	private int currencyFraction;
	private String approvedByName;
	private String createdByName;

	// for view and edit
	private String address;
	private String phoneNo;
	private String faxNo;
	private String email;
	private int slNo;
	private String id;
	private String text;
	private List<PaymentInformationBean> lDetaillist;
	private String status;
	private String companyName;
	private String statusName;
	private String shortname;
	private String vendorname;
	private String rejectedBy;
	private String rejected_BYName;
	private String vendorCode;
	private boolean isNo; 
	private String paymentOrderNo;
	
	public String getRejected_BYName() {
		return rejected_BYName;
	}

	public void setRejected_BYName(String rejected_BYName) {
		this.rejected_BYName = rejected_BYName;
	}

	public String getRejectedBy() {
		return rejectedBy;
	}

	public void setRejectedBy(String rejectedBy) {
		this.rejectedBy = rejectedBy;
	}

	public String getShortname() {
		return shortname;
	}

	public void setShortname(String shortname) {
		this.shortname = shortname;
	}

	public String getVendorname() {
		return vendorname;
	}

	public void setVendorname(String vendorname) {
		this.vendorname = vendorname;
	}

	private String outAcct;
	private double outAmount;

	private List<PaymentInformationBean> outStanding;
	private List<PaymentInformationBean> outStandingTC;
	
	private List<PaymentInformationBean> outStandingAgent;



	@AuditLoggable(fieldName = "payment_order_no", displayName = "Payment Information No")
	public String getPaymentInformationNo() {
		return paymentInformationNo;
	}

	public void setPaymentInformationNo(String paymentInformationNo) {
		this.paymentInformationNo = paymentInformationNo;
	}


	public String getPaymentInformationDate() {
		return paymentInformationDate;
	}

	public void setPaymentInformationDate(String paymentInformationDate) {
		this.paymentInformationDate = paymentInformationDate;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	@AuditLoggable(fieldName = "CREATED_DT", displayName = "Payment Information Date")
	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	/**
	 * JV draft number whose own Trade Creditors allocation must NOT reduce the pending list - set only by
	 * the JV Add screen when it edits a draft. Empty for every other caller.
	 */
	private String excludeJvNo;

	public String getExcludeJvNo() {
		return excludeJvNo;
	}

	public void setExcludeJvNo(String excludeJvNo) {
		this.excludeJvNo = excludeJvNo;
	}

	/**
	 * Set only by the JV Trade Creditors popup. The list then shows invoices held by ANOTHER live JV draft
	 * (labelled via heldByDraft, not selectable) instead of hiding them.
	 */
	private boolean jvPopup;

	/** Number(s) of the other JV draft(s) that already allocate this invoice; null when none. */
	private String heldByDraft;

	public boolean isJvPopup() {
		return jvPopup;
	}

	public void setJvPopup(boolean jvPopup) {
		this.jvPopup = jvPopup;
	}

	public String getHeldByDraft() {
		return heldByDraft;
	}

	public void setHeldByDraft(String heldByDraft) {
		this.heldByDraft = heldByDraft;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public String getPiFromDate() {
		return piFromDate;
	}

	public void setPiFromDate(String piFromDate) {
		this.piFromDate = piFromDate;
	}


	public String getPiToDate() {
		return piToDate;
	}

	public void setPiToDate(String piToDate) {
		this.piToDate = piToDate;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}
	public String getPartyInvoiceNo() {
		return partyInvoiceNo;
	}

	public void setPartyInvoiceNo(String partyInvoiceNo) {
		this.partyInvoiceNo = partyInvoiceNo;
	}
	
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
	@AuditLoggable(fieldName = "currency", displayName = "Currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	

	public Double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(Double bcAmount) {
		this.bcAmount = bcAmount;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}



	public int getCurrencyFraction() {
		return currencyFraction;
	}

	public void setCurrencyFraction(int currencyFraction) {
		this.currencyFraction = currencyFraction;
	}

	public String getPartyInvoiceDate() {
		return partyInvoiceDate;
	}

	public void setPartyInvoiceDate(String partyInvoiceDate) {
		this.partyInvoiceDate = partyInvoiceDate;
	}

	public double getPayAmount() {
		return payAmount;
	}

	public void setPayAmount(double payAmount) {
		this.payAmount = payAmount;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getFaxNo() {
		return faxNo;
	}

	public void setFaxNo(String faxNo) {
		this.faxNo = faxNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<PaymentInformationBean> getlDetaillist() {
		return lDetaillist;
	}

	public void setlDetaillist(List<PaymentInformationBean> lDetaillist) {
		this.lDetaillist = lDetaillist;
	}

	private List<PurchaseInvoiceListBean> fileList;

	public Double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(Double tcAmount) {
		this.tcAmount = tcAmount;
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
	@AuditLoggable(fieldName = "company_code", displayName = "Company Code")
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	

	public Double getPaidAmount() {
		return paidAmount;
	}

	public void setPaidAmount(Double paidAmount) {
		this.paidAmount = paidAmount;
	}

	public double getTotalPayAmount() {
		return totalPayAmount;
	}

	public int getSlNo() {
		return slNo;
	}

	public void setTotalPayAmount(double totalPayAmount) {
		this.totalPayAmount = totalPayAmount;
	}

	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}
	@AuditLoggable(fieldName = "pay_amount", displayName = "Pay Amount")
	public double getPayTCAmount() {
		return payTCAmount;
	}

	public void setPayTCAmount(double payTCAmount) {
		this.payTCAmount = payTCAmount;
	}
	@AuditLoggable(fieldName = "pay_amountusd", displayName = "PayTC Amount")
	public double getTotalPayTCAmount() {
		return totalPayTCAmount;
	}

	public void setTotalPayTCAmount(double totalPayTCAmount) {
		this.totalPayTCAmount = totalPayTCAmount;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getsPayAmount() {
		return sPayAmount;
	}

	public void setsPayAmount(String sPayAmount) {
		this.sPayAmount = sPayAmount;
	}

	public String getsPayTCAmount() {
		return sPayTCAmount;
	}

	public void setsPayTCAmount(String sPayTCAmount) {
		this.sPayTCAmount = sPayTCAmount;
	}

	public Double getPendingAmount() {
		return pendingAmount;
	}

	public void setPendingAmount(Double pendingAmount) {
		this.pendingAmount = pendingAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getStatusName() {
		return statusName;
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	public String getApprovedByName() {
		return approvedByName;
	}

	public void setApprovedByName(String approvedByName) {
		this.approvedByName = approvedByName;
	}

	public String getCreatedByName() {
		return createdByName;
	}

	public void setCreatedByName(String createdByName) {
		this.createdByName = createdByName;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getOutAcct() {
		return outAcct;
	}

	public void setOutAcct(String outAcct) {
		this.outAcct = outAcct;
	}

	public double getOutAmount() {
		return outAmount;
	}

	public void setOutAmount(double outAmount) {
		this.outAmount = outAmount;
	}

	public List<PaymentInformationBean> getOutStanding() {
		return outStanding;
	}

	public void setOutStanding(List<PaymentInformationBean> outStanding) {
		this.outStanding = outStanding;
	}

	public String getTotalBC() {
		return totalBC;
	}

	public void setTotalBC(String totalBC) {
		this.totalBC = totalBC;
	}

	public String getTotalTC() {
		return totalTC;
	}

	public void setTotalTC(String totalTC) {
		this.totalTC = totalTC;
	}

	public List<PaymentInformationBean> getOutStandingTC() {
		return outStandingTC;
	}

	public void setOutStandingTC(List<PaymentInformationBean> outStandingTC) {
		this.outStandingTC = outStandingTC;
	}

	public List<PaymentInformationBean> getOutStandingAgent() {
		return outStandingAgent;
	}

	public void setOutStandingAgent(List<PaymentInformationBean> outStandingAgent) {
		this.outStandingAgent = outStandingAgent;
	}

	private double tradeCreditors;
	private double advanceSupplier;
	private double agentCollection;


	public double getTradeCreditors() {
		return tradeCreditors;
	}

	public void setTradeCreditors(double tradeCreditors) {
		this.tradeCreditors = tradeCreditors;
	}

	public double getAdvanceSupplier() {
		return advanceSupplier;
	}

	public void setAdvanceSupplier(double advanceSupplier) {
		this.advanceSupplier = advanceSupplier;
	}

	public double getAgentCollection() {
		return agentCollection;
	}

	public void setAgentCollection(double agentCollection) {
		this.agentCollection = agentCollection;
	}

	public List<PurchaseInvoiceListBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<PurchaseInvoiceListBean> fileList) {
		this.fileList = fileList;
	}

	public double getLocalAmountAed() {
		return localAmountAed;
	}

	public void setLocalAmountAed(double localAmountAed) {
		this.localAmountAed = localAmountAed;
	}

	public double getTotalLocalAmount() {
		return totalLocalAmount;
	}

	public void setTotalLocalAmount(double totalLocalAmount) {
		this.totalLocalAmount = totalLocalAmount;
	}

	public boolean isNo() {
		return isNo;
	}

	public void setNo(boolean isNo) {
		this.isNo = isNo;
	}

	public String getPaymentOrderNo() {
		return paymentOrderNo;
	}

	public void setPaymentOrderNo(String paymentOrderNo) {
		this.paymentOrderNo = paymentOrderNo;
	}

	public double getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public double getOriginalBcAmount() {
		return originalBcAmount;
	}

	public void setOriginalBcAmount(double originalBcAmount) {
		this.originalBcAmount = originalBcAmount;
	}
	
	

	
	/**
	 * Set when this payment order was raised from a Cash / Bank Payment draft, as
	 * "draft" or "draft | voucher". Such a POR is approved by that payment's own final
	 * approval, so Payment Information shows it as read-only rather than approvable.
	 */
	private String draftNo;

	public String getDraftNo() {
		return draftNo;
	}

	public void setDraftNo(String draftNo) {
		this.draftNo = draftNo;
	}
}
