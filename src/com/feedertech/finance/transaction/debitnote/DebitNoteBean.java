package com.feedertech.finance.transaction.debitnote;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.UserRightsProperties;


@AuditLoggableType(tableName = "debitnote_hdr", formCode = "F0188")
public class DebitNoteBean extends UserRightsProperties implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 937891552071152432L;

	private String debitNoteNo;
	private String debitNoteDate;
	private String debitNoteDate1;
	private String validDebitNoteDate;

	private int acctHeadCode;
	private String accountHeadCode;
	private String acctHeadName;
	private String acctName;
	private String strAcctHeadCode;
	private String mloName;

	private String invoiceNo;
	private String invoiceDate;
	private String narration;

	private String subAcctCode;
	private String subAcctName;

	private Double amount;
	private Double amountUSD;

	private int totalAmount;
	private int totalAmounts;
	private double tcAmount;
	private double bcAmount;
	private double localAmount;

	private String vatExist;

	private String companyCode;
	private String companyName;
	private String location;
	private String companyAddress;
	private String companyPhoneNo;
	private String companyFaxNo;
	private String companyEmail;
	private String companyCurrency;
	private String companyLocation;

	private String payerAddress;
	private String payerAddress1;
	private String payerTelNo;
	private String payerEmail;
	private String payerFaxNo;
	private String vatNo;

	private String currency;
	private String currencyCode;
	private double exchangeRate;
	
	private double totalAED;
	private double totalUSD;
	private double totalBCAmount;
	private double totalTCAmount;
	private double totalLocalAmount;

	private String totalBCAmountInWords;
	private String totalTCAmountInWords;

	private String vesselName;
	private String vesselCode;
	private String voyage;
	private String blNo;
	private String customerName;
	

	private String approvalStatus;
	private String paymentCenter;
	private String createdUser;
	private boolean isEdit;
	private String payerCode;
	private String createdBy;
	private String sectorCode;
	private double vatAed;
	private String vatCode;
	private double  vatTax;
	private double  vatUsd;
	private String customerCode;
	
	
	private String validQuote;
	private String caCount;
	private String newBl;
	private String newPol;
	private String newPod;
	
	private double creditAmount;
	private double invoiceAmount;
	private String rebillamt;
	private double credBCAmount;
	private boolean daAutoEntry;
	private String ofRefNo;
	

	private String voyageCode;
	public String MloCode;
	public String Pol;
	public String Pod;
	private String withOutInv;
	
	
	
	
	public String getWithOutInv() {
		return withOutInv;
	}

	public void setWithOutInv(String withOutInv) {
		this.withOutInv = withOutInv;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public String getMloCode() {
		return MloCode;
	}

	public void setMloCode(String mloCode) {
		MloCode = mloCode;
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

	public boolean isDaAutoEntry() {
		return daAutoEntry;
	}

	public void setDaAutoEntry(boolean daAutoEntry) {
		this.daAutoEntry = daAutoEntry;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public void setVatNo(String vatNo) {
		this.vatNo = vatNo;
	}

	public double getVatAed() {
		return vatAed;
	}

	public void setVatAed(double vatAed) {
		this.vatAed = vatAed;
	}

	public String getVatCode() {
		return vatCode;
	}

	public void setVatCode(String vatCode) {
		this.vatCode = vatCode;
	}

	private List<DebitNoteDetailBean> debittables;
	private List<DebitNoteBean> accountHeadList;
	private List<DebitNoteBean> vesselvoyagelist;
	
	private List<DebitNoteDetailBean> actualInvList;
	private List<DebitNoteDetailBean> rebillInvList;
	private List<DebitNoteDetailBean> diffInvList;

	private  String message;
	private  boolean success;
	
	private  String vatAccount;
	
	
	
	

	public String getVatAccount() {
		return vatAccount;
	}

	public void setVatAccount(String vatAccount) {
		this.vatAccount = vatAccount;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public List<DebitNoteDetailBean> getDebittables() {
		return debittables;
	}

	public void setDebittables(List<DebitNoteDetailBean> debittables) {
		this.debittables = debittables;
	}

	public List<DebitNoteBean> getAccountHeadList() {
		return accountHeadList;
	}

	public void setAccountHeadList(List<DebitNoteBean> accountHeadList) {
		this.accountHeadList = accountHeadList;
	}

	
	
	
	
	
	

	

	public double getTotalAED() {
		return totalAED;
	}

	public void setTotalAED(double totalAED) {
		this.totalAED = totalAED;
	}

	public double getTotalUSD() {
		return totalUSD;
	}

	public void setTotalUSD(double totalUSD) {
		this.totalUSD = totalUSD;
	}

	
	public double getVatTax() {
		return vatTax;
	}

	public void setVatTax(double vatTax) {
		this.vatTax = vatTax;
	}

	public double getVatUsd() {
		return vatUsd;
	}

	public void setVatUsd(double vatUsd) {
		this.vatUsd = vatUsd;
	}

	public String getSubAcctCode() {
		return subAcctCode;
	}

	public void setSubAcctCode(String subAcctCode) {
		this.subAcctCode = subAcctCode;
	}


	public String getSubAcctName() {
		return subAcctName;
	}

	public void setSubAcctName(String subAcctName) {
		this.subAcctName = subAcctName;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getValidDebitNoteDate() {
		return validDebitNoteDate;
	}

	public void setValidDebitNoteDate(String validDebitNoteDate) {
		this.validDebitNoteDate = validDebitNoteDate;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Double getAmount() {
		return amount;
	}

	public Double getAmountUSD() {
		return amountUSD;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public void setAmountUSD(Double amountUSD) {
		this.amountUSD = amountUSD;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}
	@AuditLoggable(fieldName = "debitnote_exchange_rate", displayName = "Exchange Rate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	@AuditLoggable(fieldName = "CURRENCY_CODE", displayName = "Currency Code")
	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
	@AuditLoggable(fieldName = "debitnote_date", displayName = "DebitNote Date")
	public String getDebitNoteDate() {
		return debitNoteDate;
	}

	public void setDebitNoteDate(String debitNoteDate) {
		this.debitNoteDate = debitNoteDate;
	}
	@AuditLoggable(fieldName = "debitnote_no", displayName = "Debit Note No")
	public String getDebitNoteNo() {
		return debitNoteNo;
	}

	public void setDebitNoteNo(String debitNoteNo) {
		this.debitNoteNo = debitNoteNo;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getStrAcctHeadCode() {
		return strAcctHeadCode;
	}

	public void setStrAcctHeadCode(String strAcctHeadCode) {
		this.strAcctHeadCode = strAcctHeadCode;
	}
	@AuditLoggable(fieldName = "company_code", displayName = "Company Code")
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public int getTotalAmounts() {
		return totalAmounts;
	}

	public void setTotalAmounts(int totalAmounts) {
		this.totalAmounts = totalAmounts;
	}

	public int getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(int totalAmount) {
		this.totalAmount = totalAmount;
	}
	@AuditLoggable(fieldName = "debitnote_narration", displayName = "Narration")
	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}
	@AuditLoggable(fieldName = "debitnote_invoice_no", displayName = "Invoice No")
	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	
	public int getAcctHeadCode() {
		return acctHeadCode;
	}

	public void setAcctHeadCode(int acctHeadCode) {
		this.acctHeadCode = acctHeadCode;
	}

	@AuditLoggable(fieldName = "debitnote_acct_head", displayName = "Payer")
	public String getAcctHeadName() {
		return acctHeadName;
	}

	public void setAcctHeadName(String acctHeadName) {
		this.acctHeadName = acctHeadName;
	}

	public String getApprovalStatus() {
		return approvalStatus;
	}

	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}

	private String id;
	private String text;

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

	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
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

	public String getCompanyCurrency() {
		return companyCurrency;
	}

	public void setCompanyCurrency(String companyCurrency) {
		this.companyCurrency = companyCurrency;
	}

	public double getTotalBCAmount() {
		return totalBCAmount;
	}

	public double getTotalTCAmount() {
		return totalTCAmount;
	}

	public void setTotalBCAmount(double totalBCAmount) {
		this.totalBCAmount = totalBCAmount;
	}

	public void setTotalTCAmount(double totalTCAmount) {
		this.totalTCAmount = totalTCAmount;
	}

	public String getTotalBCAmountInWords() {
		return totalBCAmountInWords;
	}

	public String getTotalTCAmountInWords() {
		return totalTCAmountInWords;
	}

	public void setTotalBCAmountInWords(String totalBCAmountInWords) {
		this.totalBCAmountInWords = totalBCAmountInWords;
	}

	public void setTotalTCAmountInWords(String totalTCAmountInWords) {
		this.totalTCAmountInWords = totalTCAmountInWords;
	}

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}


	public String getCompanyLocation() {
		return companyLocation;
	}

	public void setCompanyLocation(String companyLocation) {
		this.companyLocation = companyLocation;
	}

	public String getPayerAddress() {
		return payerAddress;
	}

	public void setPayerAddress(String payerAddress) {
		this.payerAddress = payerAddress;
	}

	public String getPayerTelNo() {
		return payerTelNo;
	}

	public void setPayerTelNo(String payerTelNo) {
		this.payerTelNo = payerTelNo;
	}

	public String getPayerEmail() {
		return payerEmail;
	}

	public void setPayerEmail(String payerEmail) {
		this.payerEmail = payerEmail;
	}

	public String getPayerFaxNo() {
		return payerFaxNo;
	}

	public void setPayerFaxNo(String payerFaxNo) {
		this.payerFaxNo = payerFaxNo;
	}
	
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getPaymentCenter() {
		return paymentCenter;
	}

	public void setPaymentCenter(String paymentCenter) {
		this.paymentCenter = paymentCenter;
	}

	public String getCreatedUser() {
		return createdUser;
	}

	public void setCreatedUser(String createdUser) {
		this.createdUser = createdUser;
	}

	public String getBlNo() {
		return blNo;
	}

	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	public List<DebitNoteBean> getVesselvoyagelist() {
		return vesselvoyagelist;
	}

	public void setVesselvoyagelist(List<DebitNoteBean> vesselvoyagelist) {
		this.vesselvoyagelist = vesselvoyagelist;
	}

	public String getPayerAddress1() {
		return payerAddress1;
	}

	public void setPayerAddress1(String payerAddress1) {
		this.payerAddress1 = payerAddress1;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getVatExist() {
		return vatExist;
	}

	public void setVatExist(String vatExist) {
		this.vatExist = vatExist;
	}

	

	public String getValidQuote() {
		return validQuote;
	}

	public void setValidQuote(String validQuote) {
		this.validQuote = validQuote;
	}

	public String getCaCount() {
		return caCount;
	}

	public void setCaCount(String caCount) {
		this.caCount = caCount;
	}

	public String getNewBl() {
		return newBl;
	}

	public void setNewBl(String newBl) {
		this.newBl = newBl;
	}

	public String getNewPol() {
		return newPol;
	}

	public void setNewPol(String newPol) {
		this.newPol = newPol;
	}

	public String getNewPod() {
		return newPod;
	}

	public void setNewPod(String newPod) {
		this.newPod = newPod;
	}

	public List<DebitNoteDetailBean> getActualInvList() {
		return actualInvList;
	}

	public void setActualInvList(List<DebitNoteDetailBean> actualInvList) {
		this.actualInvList = actualInvList;
	}

	public List<DebitNoteDetailBean> getRebillInvList() {
		return rebillInvList;
	}

	public void setRebillInvList(List<DebitNoteDetailBean> rebillInvList) {
		this.rebillInvList = rebillInvList;
	}

	public List<DebitNoteDetailBean> getDiffInvList() {
		return diffInvList;
	}

	public void setDiffInvList(List<DebitNoteDetailBean> diffInvList) {
		this.diffInvList = diffInvList;
	}

	public double getCreditAmount() {
		return creditAmount;
	}

	public void setCreditAmount(double creditAmount) {
		this.creditAmount = creditAmount;
	}

	public double getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public String getRebillamt() {
		return rebillamt;
	}

	public void setRebillamt(String rebillamt) {
		this.rebillamt = rebillamt;
	}

	public double getCredBCAmount() {
		return credBCAmount;
	}

	public void setCredBCAmount(double credBCAmount) {
		this.credBCAmount = credBCAmount;
	}

	public String getDebitNoteDate1() {
		return debitNoteDate1;
	}

	public void setDebitNoteDate1(String debitNoteDate1) {
		this.debitNoteDate1 = debitNoteDate1;
	}

	public String getOfRefNo() {
		return ofRefNo;
	}

	public void setOfRefNo(String ofRefNo) {
		this.ofRefNo = ofRefNo;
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
