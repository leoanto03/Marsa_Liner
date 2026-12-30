package com.feedertech.finance.transaction.remittancePaid;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.model.UserRightsProperties;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@AuditLoggableType(tableName = "Cashbank_Receipt_Hdr", formCode = "F0197")
public class RemittancePaidListBean extends UserRightsProperties {

	private String voucherNew;
	private String accountId;
	private String accountName;
	private String acctCurrency;
	private double exchangeRate;
	private String paymentMode;
	private String draftNo;
	private String draftMode;
	private String bankAcc;
	private String cashAcc;
	private String voucherNo;
	private boolean show;
	private String reversedFor ;
	private boolean hide;
	private double bcAmountHdr;
	private double tcAmountHdr;
	private String currency;
	private int currencyFraction;
	private double fromCurrency;
	private double toCurrency;
	private String narration;
	private String receivedFrom;
	private String cbReceiptDate;
	private String cbReceiptDate1;
	private String chequeDate;
	private String chequeNO;
	private String approvedBy;
	private String companyCode;
	private String companyName;
	private String compLocationName;
	private String closingDate;
	private String payerName;
	private String cashbankPmtDate;
	private double tcamount;
	private double bcamount;
	private double localAmount;

	
	
	public double getTcamount() {
		return tcamount;
	}

	public void setTcamount(double tcamount) {
		this.tcamount = tcamount;
	}

	public double getBcamount() {
		return bcamount;
	}

	public void setBcamount(double bcamount) {
		this.bcamount = bcamount;
	}

	public String getCashbankPmtDate() {
		return cashbankPmtDate;
	}

	public void setCashbankPmtDate(String cashbankPmtDate) {
		this.cashbankPmtDate = cashbankPmtDate;
	}

	public String getAllotedJv() {
		return allotedJv;
	}

	public void setAllotedJv(String allotedJv) {
		this.allotedJv = allotedJv;
	}

	private String allotedJv;
	private String setOffDate1;
	private String contraDate1;
	private String subAccountName;
	private String displayName;
	private String displayAddress;
	private String companyAddress;
	private String companyCurrency;
	private String companyPhoneNo;
	private String companyFaxNo;
	private String companyEmail;
	private String createdBy;
	private String id;
	private String text;
	private List<RemittancePaidDetailBean> cshBankDetail;
	private List<RPInvoiceAllocationBean> allocationList;

	private List<SelectivityBean> lCashBankAccountList;
	private List<RPInvoiceAllocationBean> cbInvoiceDtl;
	private String isAgent;
	private String subAccountCode;
	private String refNo;
	private String cbReceiptNo;

	// code added inter-company transaction
	String jvNo;
	double totalBcAmount;
	double totalTcAmount;
	private double totalLocalAmount;

	private List<QuotationFileBean> files;

	
	public List<QuotationFileBean> getFiles() {
		return files;
	}

	public void setFiles(List<QuotationFileBean> files) {
		this.files = files;
	}

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	@AuditLoggable(fieldName = "accountName", displayName = "Account Name")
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

	@AuditLoggable(fieldName = "exchangeRate", displayName = "Exchange Rate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = "paymentMode", displayName = "Payment Mode")
	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getBankAcc() {
		return bankAcc;
	}

	public void setBankAcc(String bankAcc) {
		this.bankAcc = bankAcc;
	}

	public String getCashAcc() {
		return cashAcc;
	}

	public void setCashAcc(String cashAcc) {
		this.cashAcc = cashAcc;
	}

	@AuditLoggable(fieldName = "voucherNo", displayName = "Voucher No")
	public String getVoucherNo() {
		return voucherNo;
	}

	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}

	public boolean isShow() {
		return show;
	}

	public void setShow(boolean show) {
		this.show = show;
	}

	public boolean isHide() {
		return hide;
	}

	public void setHide(boolean hide) {
		this.hide = hide;
	}

	@AuditLoggable(fieldName = "bcAmountHdr", displayName = "BC Amount")
	public double getBcAmountHdr() {
		return bcAmountHdr;
	}


	public void setBcAmountHdr(double bcAmountHdr) {
		this.bcAmountHdr = bcAmountHdr;
	}

	@AuditLoggable(fieldName = "tcAmountHdr", displayName = "TC Amount")
	public double getTcAmountHdr() {
		return tcAmountHdr;
	}

	public void setTcAmountHdr(double tcAmountHdr) {
		this.tcAmountHdr = tcAmountHdr;
	}

	@AuditLoggable(fieldName = "currency", displayName = "Currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@AuditLoggable(fieldName = "narration", displayName = "Narration")
	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	@AuditLoggable(fieldName = "receivedFrom", displayName = "Received From")
	public String getReceivedFrom() {
		return receivedFrom;
	}

	public void setReceivedFrom(String receivedFrom) {
		this.receivedFrom = receivedFrom;
	}

	@AuditLoggable(fieldName = "cbReceiptDate", displayName = "CB Receipt Date")
	public String getCbReceiptDate() {
		return cbReceiptDate;
	}

	public void setCbReceiptDate(String cbReceiptDate) {
		this.cbReceiptDate = cbReceiptDate;
	}

	@AuditLoggable(fieldName = "chequeDate", displayName = "Cheque Date")
	public String getChequeDate() {
		return chequeDate;
	}

	public void setChequeDate(String chequeDate) {
		this.chequeDate = chequeDate;
	}

	@AuditLoggable(fieldName = "chequeNO", displayName = "Cheque NO")
	public String getChequeNO() {
		return chequeNO;
	}

	public void setChequeNO(String chequeNO) {
		this.chequeNO = chequeNO;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	
	@AuditLoggable(fieldName = "companyCode", displayName = "Company Code")
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getCompanyName() {
		return companyName;
	}

	public String getCompLocationName() {
		return compLocationName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public void setCompLocationName(String compLocationName) {
		this.compLocationName = compLocationName;
	}

	public List<RemittancePaidDetailBean> getCshBankDetail() {
		return cshBankDetail;
	}

	public void setCshBankDetail(List<RemittancePaidDetailBean> cshBankDetail) {
		this.cshBankDetail = cshBankDetail;
	}

	public String getCbReceiptNo() {
		return cbReceiptNo;
	}

	public void setCbReceiptNo(String cbReceiptNo) {
		this.cbReceiptNo = cbReceiptNo;
	}

	public List<SelectivityBean> getlCashBankAccountList() {
		return lCashBankAccountList;
	}

	public void setlCashBankAccountList(List<SelectivityBean> lCashBankAccountList) {
		this.lCashBankAccountList = lCashBankAccountList;
	}

	public String getCompanyAddress() {
		return companyAddress;
	}

	public String getCompanyCurrency() {
		return companyCurrency;
	}

	public void setCompanyAddress(String companyAddress) {
		this.companyAddress = companyAddress;
	}

	public void setCompanyCurrency(String companyCurrency) {
		this.companyCurrency = companyCurrency;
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

	public void setCompanyPhoneNo(String companyPhoneNo) {
		this.companyPhoneNo = companyPhoneNo;
	}

	public void setCompanyFaxNo(String companyFaxNo) {
		this.companyFaxNo = companyFaxNo;
	}

	public void setCompanyEmail(String companyEmail) {
		this.companyEmail = companyEmail;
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

	public String getJvNo() {
		return jvNo;
	}

	public void setJvNo(String jvNo) {
		this.jvNo = jvNo;
	}

	public double getTotalBcAmount() {
		return totalBcAmount;
	}

	public void setTotalBcAmount(double totalBcAmount) {
		this.totalBcAmount = totalBcAmount;
	}

	public double getTotalTcAmount() {
		return totalTcAmount;
	}

	public void setTotalTcAmount(double totalTcAmount) {
		this.totalTcAmount = totalTcAmount;
	}

	public List<RPInvoiceAllocationBean> getCbInvoiceDtl() {
		return cbInvoiceDtl;
	}

	public void setCbInvoiceDtl(List<RPInvoiceAllocationBean> cbInvoiceDtl) {
		this.cbInvoiceDtl = cbInvoiceDtl;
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

	@AuditLoggable(fieldName = "isAgent", displayName = "Is Agent")
	public String getIsAgent() {
		return isAgent;
	}

	public void setIsAgent(String isAgent) {
		this.isAgent = isAgent;
	}

	@AuditLoggable(fieldName = "subAccountCode", displayName = "Sub Account Code")
	public String getSubAccountCode() {
		return subAccountCode;
	}

	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
	}

	public String getSubAccountName() {
		return subAccountName;
	}

	public void setSubAccountName(String subAccountName) {
		this.subAccountName = subAccountName;
	}

	@AuditLoggable(fieldName = "refNo", displayName = "Ref No")
	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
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

	public int getCurrencyFraction() {
		return currencyFraction;
	}

	public void setCurrencyFraction(int currencyFraction) {
		this.currencyFraction = currencyFraction;
	}

	public String getDraftMode() {
		return draftMode;
	}

	public void setDraftMode(String draftMode) {
		this.draftMode = draftMode;
	}

	public String getDraftNo() {
		return draftNo;
	}

	public void setDraftNo(String draftNo) {
		this.draftNo = draftNo;
	}

	public String getReversedFor() {
		return reversedFor;
	}

	public void setReversedFor(String reversedFor) {
		this.reversedFor = reversedFor;
	}

	public String getClosingDate() {
		return closingDate;
	}

	public void setClosingDate(String closingDate) {
		this.closingDate = closingDate;
	}

	public String getVoucherNew() {
		return voucherNew;
	}

	public void setVoucherNew(String voucherNew) {
		this.voucherNew = voucherNew;
	}

	public List<RPInvoiceAllocationBean> getAllocationList() {
		return allocationList;
	}

	public void setAllocationList(List<RPInvoiceAllocationBean> allocationList) {
		this.allocationList = allocationList;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	public String getCbReceiptDate1() {
		return cbReceiptDate1;
	}

	public void setCbReceiptDate1(String cbReceiptDate1) {
		this.cbReceiptDate1 = cbReceiptDate1;
	}

	public String getContraDate1() {
		return contraDate1;
	}

	public void setContraDate1(String contraDate1) {
		this.contraDate1 = contraDate1;
	}

	public String getSetOffDate1() {
		return setOffDate1;
	}

	public void setSetOffDate1(String setOffDate1) {
		this.setOffDate1 = setOffDate1;
	}

	public double getLocalAmount() {
		return localAmount;
	}

	public void setLocalAmount(double localAmount) {
		this.localAmount = localAmount;
	}

	public double getTotalLocalAmount() {
		return totalLocalAmount;
	}

	public void setTotalLocalAmount(double totalLocalAmount) {
		this.totalLocalAmount = totalLocalAmount;
	}



}