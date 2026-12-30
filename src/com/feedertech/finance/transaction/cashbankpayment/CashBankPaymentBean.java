package com.feedertech.finance.transaction.cashbankpayment;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.UserRightsProperties;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.jvoucher.JournalVoucherBean;

@AuditLoggableType(tableName = "Cashbank_Pay_Hdr", formCode = "F0196")
public class CashBankPaymentBean extends UserRightsProperties {

	private String cbVoucherNo;
	private String cashbankPmtDate;
	private String cashbankPmtDate1;
	private String cbpmtDate;
	private String pmtType;
	private String companyCode;
	private String companyName;
	private String companyAddress;
	private String companyCurrency;
	private String acctHeadCode;
	private String accountName;
	private String invoiceNo;

	private String  isagency;
	private String  subAccountCode;
	private String acctCurrency;
	private String currencyCode;
	private double exchangeRate;
	private double fromCurrency;
	private double toCurrency;
	private String chequeNo;
	private String chequeDate;
	private String chequeDt;
	private double currencyFraction;
	private String voyageId;
	private String voyageCode;
	private String vesselCode;
	private String vesselName;
	private String sectorId;
	private String sectorName;
	private double bcAmountHdr;
	private double tcAmountHdr;
	private String sBCAmountHdr;
	private String sTCAmountHdr;
	private String paidTo;
	private String narration;
	private String attributeName;
	private String pmtOrderNo;
	private String pmtOrderDate;
	private String pmtOrderAmount;
	private String pmtOrderName;
	private double balanceAmount;
	private double balanceAmountTC;
	private double receivedAmount;
	private double receivedAmountUSD;
	private String payOrderNo;
	private boolean tradeflag;
	private String createddate;
	private String approveddate;
//	private String chequeno;
	private double localAmount;
	private String paymentMode;
    private String docNo;
	
	
	

	private List<CashBankPaymentBean> cbpInvoiceDtl;

	

	private List<CashBankPaymentDetailBean> cbptables;
	private List<CashBankPaymentBean> lBankList;
	private String id;
	private String text;
    private String intercompanyJv;
    
    
    
	// code added for inter-company transaction
	
	
	
//	public String getChequeno() {
//		return chequeno;
//	}
//
//	public void setChequeno(String chequeno) {
//		this.chequeno = chequeno;
//	}
//	
	
	public String getCreateddate() {
		return createddate;
	}



	public void setCreateddate(String createddate) {
		this.createddate = createddate;
	}

	public String getApproveddate() {
		return approveddate;
	}

	public void setApproveddate(String approveddate) {
		this.approveddate = approveddate;
	}

	public String getIntercompanyJv() {
		return intercompanyJv;
	}

	public void setIntercompanyJv(String intercompanyJv) {
		this.intercompanyJv = intercompanyJv;
	}

	private List<JournalVoucherBean> lPaymentList;
	public boolean isTradeflag() {
		return tradeflag;
	}

	public void setTradeflag(boolean tradeflag) {
		this.tradeflag = tradeflag;
	}

	private String jvNo;

	private double tcCreditAmount;
	private double tcDebitAmount;
	private double bcCreditAmount;
	private double bcDebitAmount;
	private double bcAmountDtl;
	private double tcAmountDtl;
	private double localAmountDtl;

	private String createdBy;
	private String displayName;
	private String displayAddress;
	private String refNo;
	
	private String draftNo;
	private String draftMode;
	private String bankMode;
	private String paymentType;
	private String formCode;

	private boolean success;
	
	private String action;
	
	private String sErrorMessage;
	private Boolean fileexist;
	
	
	public String getIsagency() {
		return isagency;
	}

	public void setIsagency(String isagency) {
		this.isagency = isagency;
	}

	public String getSubAccountCode() {
		return subAccountCode;
	}

	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
	}

	public Boolean getFileexist() {
		return fileexist;
	}

	public void setFileexist(Boolean fileexist) {
		this.fileexist = fileexist;
	}

	@AuditLoggable(fieldName = "action", displayName = "Action")
	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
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

	@AuditLoggable(fieldName = "cbVoucherNo", displayName = "cbVoucherNo")
	public String getCbVoucherNo() {
		return cbVoucherNo;
	}

	public void setCbVoucherNo(String cbVoucherNo) {
		this.cbVoucherNo = cbVoucherNo;
	}

	@AuditLoggable(fieldName = "cashbankPmtDate", displayName = "cashbankPmtDate")
	public String getCashbankPmtDate() {
		return cashbankPmtDate;
	}

	public void setCashbankPmtDate(String cashbankPmtDate) {
		this.cashbankPmtDate = cashbankPmtDate;
	}

	public String getCbpmtDate() {
		return cbpmtDate;
	}

	public void setCbpmtDate(String cbpmtDate) {
		this.cbpmtDate = cbpmtDate;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	@AuditLoggable(fieldName = "pmtType", displayName = "pmtType")
	public String getPmtType() {
		return pmtType;
	}

	public void setPmtType(String pmtType) {
		this.pmtType = pmtType;
	}

	@AuditLoggable(fieldName = "companyName", displayName = "companyName")
	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCompanyAddress() {
		return companyAddress;
	}

	public void setCompanyAddress(String companyAddress) {
		this.companyAddress = companyAddress;
	}

	public String getCompanyCurrency() {
		return companyCurrency;
	}

	public void setCompanyCurrency(String companyCurrency) {
		this.companyCurrency = companyCurrency;
	}

	@AuditLoggable(fieldName = "chequeNo", displayName = "chequeNo")
	public String getChequeNo() {
		return chequeNo;
	}

	public void setChequeNo(String chequeNo) {
		this.chequeNo = chequeNo;
	}

	@AuditLoggable(fieldName = "chequeDate", displayName = "chequeDate")
	public String getChequeDate() {
		return chequeDate;
	}

	public void setChequeDate(String chequeDate) {
		this.chequeDate = chequeDate;
	}

	public String getChequeDt() {
		return chequeDt;
	}

	public void setChequeDt(String chequeDt) {
		this.chequeDt = chequeDt;
	}

	@AuditLoggable(fieldName = "bcAmountHdr", displayName = "bcAmountHdr")
	public double getBcAmountHdr() {
		return bcAmountHdr;
	}

	public void setBcAmountHdr(double bcAmountHdr) {
		this.bcAmountHdr = bcAmountHdr;
	}

	@AuditLoggable(fieldName = "tcAmountHdr", displayName = "tcAmountHdr")
	public double getTcAmountHdr() {
		return tcAmountHdr;
	}

	public void setTcAmountHdr(double tcAmountHdr) {
		this.tcAmountHdr = tcAmountHdr;
	}

	public String getAcctHeadCode() {
		return acctHeadCode;
	}

	public void setAcctHeadCode(String acctHeadCode) {
		this.acctHeadCode = acctHeadCode;
	}

	@AuditLoggable(fieldName = "accountName", displayName = "accountName")
	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public String getAcctCurrency() {
		return acctCurrency;
	}

	public void setAcctCurrency(String acctCurrency) {
		this.acctCurrency = acctCurrency;
	}

	@AuditLoggable(fieldName = "currencyCode", displayName = "currencyCode")
	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	@AuditLoggable(fieldName = "exchangeRate", displayName = "exchangeRate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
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

	public double getCurrencyFraction() {
		return currencyFraction;
	}

	public void setCurrencyFraction(double currencyFraction) {
		this.currencyFraction = currencyFraction;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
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

	public String getSectorId() {
		return sectorId;
	}

	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}
	
	@AuditLoggable(fieldName = "narration", displayName = "narration")
	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	@AuditLoggable(fieldName = "paidTo", displayName = "paidTo")
	public String getPaidTo() {
		return paidTo;
	}

	public void setPaidTo(String paidTo) {
		this.paidTo = paidTo;
	}

	public String getPmtOrderNo() {
		return pmtOrderNo;
	}

	public String getAttributeName() {
		return attributeName;
	}

	public void setAttributeName(String attributeName) {
		this.attributeName = attributeName;
	}

	public String getPmtOrderDate() {
		return pmtOrderDate;
	}

	public String getPmtOrderAmount() {
		return pmtOrderAmount;
	}

	public String getPmtOrderName() {
		return pmtOrderName;
	}

	public void setPmtOrderNo(String pmtOrderNo) {
		this.pmtOrderNo = pmtOrderNo;
	}

	public void setPmtOrderDate(String pmtOrderDate) {
		this.pmtOrderDate = pmtOrderDate;
	}

	public void setPmtOrderAmount(String pmtOrderAmount) {
		this.pmtOrderAmount = pmtOrderAmount;
	}

	public void setPmtOrderName(String pmtOrderName) {
		this.pmtOrderName = pmtOrderName;
	}

	public List<CashBankPaymentDetailBean> getCbptables() {
		return cbptables;
	}

	public void setCbptables(List<CashBankPaymentDetailBean> cbptables) {
		this.cbptables = cbptables;
	}

	public List<CashBankPaymentBean> getlBankList() {
		return lBankList;
	}

	public void setlBankList(List<CashBankPaymentBean> lBankList) {
		this.lBankList = lBankList;
	}

	public List<JournalVoucherBean> getlPaymentList() {
		return lPaymentList;
	}

	public void setlPaymentList(List<JournalVoucherBean> lPaymentList) {
		this.lPaymentList = lPaymentList;
	}

	public String getJvNo() {
		return jvNo;
	}

	public void setJvNo(String jvNo) {
		this.jvNo = jvNo;
	}

	public double getTcCreditAmount() {
		return tcCreditAmount;
	}

	public void setTcCreditAmount(double tcCreditAmount) {
		this.tcCreditAmount = tcCreditAmount;
	}

	public double getTcDebitAmount() {
		return tcDebitAmount;
	}

	public void setTcDebitAmount(double tcDebitAmount) {
		this.tcDebitAmount = tcDebitAmount;
	}

	public double getBcCreditAmount() {
		return bcCreditAmount;
	}

	public void setBcCreditAmount(double bcCreditAmount) {
		this.bcCreditAmount = bcCreditAmount;
	}

	public double getBcDebitAmount() {
		return bcDebitAmount;
	}

	public void setBcDebitAmount(double bcDebitAmount) {
		this.bcDebitAmount = bcDebitAmount;
	}

	public double getBcAmountDtl() {
		return bcAmountDtl;
	}

	public void setBcAmountDtl(double bcAmountDtl) {
		this.bcAmountDtl = bcAmountDtl;
	}

	public double getTcAmountDtl() {
		return tcAmountDtl;
	}

	public void setTcAmountDtl(double tcAmountDtl) {
		this.tcAmountDtl = tcAmountDtl;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	public String getDisplayAddress() {
		return displayAddress;
	}

	public void setDisplayAddress(String displayAddress) {
		this.displayAddress = displayAddress;
	}

	@AuditLoggable(fieldName = "refNo", displayName = "refNo")
	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getsBCAmountHdr() {
		return sBCAmountHdr;
	}

	public void setsBCAmountHdr(String sBCAmountHdr) {
		this.sBCAmountHdr = sBCAmountHdr;
	}

	public String getsTCAmountHdr() {
		return sTCAmountHdr;
	}

	public void setsTCAmountHdr(String sTCAmountHdr) {
		this.sTCAmountHdr = sTCAmountHdr;
	}

	public String getDraftNo() {
		return draftNo;
	}

	public void setDraftNo(String draftNo) {
		this.draftNo = draftNo;
	}

	public String getDraftMode() {
		return draftMode;
	}

	public void setDraftMode(String draftMode) {
		this.draftMode = draftMode;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getsErrorMessage() {
		return sErrorMessage;
	}

	public void setsErrorMessage(String sErrorMessage) {
		this.sErrorMessage = sErrorMessage;
	}

	public double getBalanceAmount() {
		return balanceAmount;
	}

	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}

	public double getBalanceAmountTC() {
		return balanceAmountTC;
	}

	public void setBalanceAmountTC(double balanceAmountTC) {
		this.balanceAmountTC = balanceAmountTC;
	}

	public double getReceivedAmount() {
		return receivedAmount;
	}

	public void setReceivedAmount(double receivedAmount) {
		this.receivedAmount = receivedAmount;
	}

	public double getReceivedAmountUSD() {
		return receivedAmountUSD;
	}

	public void setReceivedAmountUSD(double receivedAmountUSD) {
		this.receivedAmountUSD = receivedAmountUSD;
	}

	public String getPayOrderNo() {
		return payOrderNo;
	}

	public void setPayOrderNo(String payOrderNo) {
		this.payOrderNo = payOrderNo;
	}

	public List<CashBankPaymentBean> getCbpInvoiceDtl() {
		return cbpInvoiceDtl;
	}

	public void setCbpInvoiceDtl(List<CashBankPaymentBean> cbpInvoiceDtl) {
		this.cbpInvoiceDtl = cbpInvoiceDtl;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	private String partyInvoiceNo;

	public String getPartyInvoiceNo() {
		return partyInvoiceNo;
	}

	public void setPartyInvoiceNo(String partyInvoiceNo) {
		this.partyInvoiceNo = partyInvoiceNo;
	}

	public String getCashbankPmtDate1() {
		return cashbankPmtDate1;
	}

	public void setCashbankPmtDate1(String cashbankPmtDate1) {
		this.cashbankPmtDate1 = cashbankPmtDate1;
	}

	private String message;



	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	private List<PurchaseInvoiceListBean> invoiceFilesList;
	
	
	private List<PurchaseInvoiceListBean> files;


	public List<PurchaseInvoiceListBean> getFiles() {
		return files;
	}

	public void setFiles(List<PurchaseInvoiceListBean> files) {
		this.files = files;
	}

	public List<PurchaseInvoiceListBean> getInvoiceFilesList() {
		return invoiceFilesList;
	}

	public void setInvoiceFilesList(List<PurchaseInvoiceListBean> invoiceFilesList) {
		this.invoiceFilesList = invoiceFilesList;
	}


	private String invoicedate;
	private String currency;
	private double exchangerate;

	

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public double getExchangerate() {
		return exchangerate;
	}

	public void setExchangerate(double exchangerate) {
		this.exchangerate = exchangerate;
	}

	public String getInvoicedate() {
		return invoicedate;
	}

	public void setInvoicedate(String invoicedate) {
		this.invoicedate = invoicedate;
	}

	public double getLocalAmount() {
		return localAmount;
	}

	public void setLocalAmount(double localAmount) {
		this.localAmount = localAmount;
	}

	public double getLocalAmountDtl() {
		return localAmountDtl;
	}

	public void setLocalAmountDtl(double localAmountDtl) {
		this.localAmountDtl = localAmountDtl;
	}

	public String getBankMode() {
		return bankMode;
	}

	public void setBankMode(String bankMode) {
		this.bankMode = bankMode;
	}

	/* List columns: the reversal voucher that reversed this one (reversedBy = ACTUAL_VOUCHER_NO),
	 * and the original voucher this row reverses (reversedFor, from the self-join). */
	private String reversedBy;
	private String reversedFor;

	public String getReversedBy() {
		return reversedBy;
	}

	public void setReversedBy(String reversedBy) {
		this.reversedBy = reversedBy;
	}

	public String getReversedFor() {
		return reversedFor;
	}

	public void setReversedFor(String reversedFor) {
		this.reversedFor = reversedFor;
	}

	public String getDocNo() {
		return docNo;
	}

	public void setDocNo(String docNo) {
		this.docNo = docNo;
	}

	public String getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}

	public String getFormCode() {
		return formCode;
	}

	public void setFormCode(String formCode) {
		this.formCode = formCode;
	}





    
	
	/* ---------------------------------------------------------------------------------
	 * Two-level draft approval (Cash Payment / Bank Payment).
	 *
	 * approvalLevel  0 = awaiting Level 1, 1 = Level 1 done / awaiting Level 2.
	 * approvalStatus PENDING | REJECTED.
	 *
	 * canApproveLevel1 / canApproveLevel2 / approvalStage are not persisted - they are
	 * derived per request from cbp_approval_config for the logged-in user so the draft
	 * list can show each approver only the action that belongs to them.
	 * --------------------------------------------------------------------------------- */
	private int approvalLevel;
	private String approvalStatus;
	private String level1ApprovedBy;
	private String level1ApprovedDt;
	private String level2ApprovedBy;
	private String level2ApprovedDt;
	private String rejectedBy;
	private String rejectedDt;
	private int rejectedLevel;
	private String rejectRemarks;
	/** Each approval level's own remark; written only by that level's approve / reject. */
	private String level1Remarks;
	private String level2Remarks;

	private boolean canApproveLevel1;
	private boolean canApproveLevel2;
	private String approvalStage;

	public int getApprovalLevel() {
		return approvalLevel;
	}

	public void setApprovalLevel(int approvalLevel) {
		this.approvalLevel = approvalLevel;
	}

	public String getApprovalStatus() {
		return approvalStatus;
	}

	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}

	public String getLevel1ApprovedBy() {
		return level1ApprovedBy;
	}

	public void setLevel1ApprovedBy(String level1ApprovedBy) {
		this.level1ApprovedBy = level1ApprovedBy;
	}

	public String getLevel1ApprovedDt() {
		return level1ApprovedDt;
	}

	public void setLevel1ApprovedDt(String level1ApprovedDt) {
		this.level1ApprovedDt = level1ApprovedDt;
	}

	public String getLevel2ApprovedBy() {
		return level2ApprovedBy;
	}

	public void setLevel2ApprovedBy(String level2ApprovedBy) {
		this.level2ApprovedBy = level2ApprovedBy;
	}

	public String getLevel2ApprovedDt() {
		return level2ApprovedDt;
	}

	public void setLevel2ApprovedDt(String level2ApprovedDt) {
		this.level2ApprovedDt = level2ApprovedDt;
	}

	public String getRejectedBy() {
		return rejectedBy;
	}

	public void setRejectedBy(String rejectedBy) {
		this.rejectedBy = rejectedBy;
	}

	public String getRejectedDt() {
		return rejectedDt;
	}

	public void setRejectedDt(String rejectedDt) {
		this.rejectedDt = rejectedDt;
	}

	public int getRejectedLevel() {
		return rejectedLevel;
	}

	public void setRejectedLevel(int rejectedLevel) {
		this.rejectedLevel = rejectedLevel;
	}

	public String getLevel1Remarks() {
		return level1Remarks;
	}

	public void setLevel1Remarks(String level1Remarks) {
		this.level1Remarks = level1Remarks;
	}

	public String getLevel2Remarks() {
		return level2Remarks;
	}

	public void setLevel2Remarks(String level2Remarks) {
		this.level2Remarks = level2Remarks;
	}

	public String getRejectRemarks() {
		return rejectRemarks;
	}

	public void setRejectRemarks(String rejectRemarks) {
		this.rejectRemarks = rejectRemarks;
	}

	public boolean isCanApproveLevel1() {
		return canApproveLevel1;
	}

	public void setCanApproveLevel1(boolean canApproveLevel1) {
		this.canApproveLevel1 = canApproveLevel1;
	}

	public boolean isCanApproveLevel2() {
		return canApproveLevel2;
	}

	public void setCanApproveLevel2(boolean canApproveLevel2) {
		this.canApproveLevel2 = canApproveLevel2;
	}

	public String getApprovalStage() {
		return approvalStage;
	}

	public void setApprovalStage(String approvalStage) {
		this.approvalStage = approvalStage;
	}
	/**
	 * Lifecycle of a draft invoice allocation: 'D' while the draft is unposted, 'A' once the
	 * draft has been finally approved and the row is retained as history.
	 */
	private String allocStatus;

	public String getAllocStatus() {
		return allocStatus;
	}

	public void setAllocStatus(String allocStatus) {
		this.allocStatus = allocStatus;
	}
	/**
	 * Level 1 approver this draft is routed to, chosen by the maker from the Approval Type
	 * dropdown (view_cbp_level1_approver). Level 2 is unaffected.
	 */
	private String level1Approver;

	public String getLevel1Approver() {
		return level1Approver;
	}

	public void setLevel1Approver(String level1Approver) {
		this.level1Approver = level1Approver;
	}
	/**
	 * Whether the logged-in user may edit or delete this draft. True only for the maker,
	 * and only while the draft is un-approved - an approver seeing a draft for review has
	 * no business changing or removing someone else's voucher.
	 */
	private boolean canEdit;

	public boolean isCanEdit() {
		return canEdit;
	}

	public void setCanEdit(boolean canEdit) {
		this.canEdit = canEdit;
	}
}
