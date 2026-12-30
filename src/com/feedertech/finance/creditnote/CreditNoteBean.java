package com.feedertech.finance.creditnote;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.UserRightsProperties;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@AuditLoggableType(tableName = "creditnote_temp_hdr", formCode = "F0166")
public class CreditNoteBean extends UserRightsProperties {

	private String creditNoteCode;
	private String creditNoteDate;
	private String validCreditNoteDate;
	private String displaySignName;
	private String acctName;
	private String acctHeadCode;
	private String accountName;
	private String currencyCode;
	private double exgRate;
	private double exchangeRate;
	private String cnNumber;
	private boolean defaultcheckBoxId;
	private String currFrom;
	private String currTo;
	private String mloName;
	private String approvedSign;
	private String invoiceNo;
	private String invoiceNumber;
	private String invoiceDate;
	private String invoiceDate1;
	private String approveStatus;
	private String location;
	private double creditAmount;
	private double creditAmountUSD;
	private double totalLocalAmount;

	private String company;
	private String narration;
	private String companyCode;
	private String vesselName;
	private String voyage;
	private String localamountWords;

	private String bcamountWords;
	private String tcamountWords;
	private String sinseqinvoiceNo;
	private String withOutInv;
	private String errorMessage;
	private String old_inv_dt;
	private Double actual_inv_amt;
	private String rebilled_payer;
	private String rebilled_payer_name;
	private String created_dt;
	private String approvedate;
	private String apporved_by;
	private String user_draft_selection_dt;
	private List<QuotationFileBean> Files;
	
	private String submissionUid;
    private String uuid;
    private String uuidcheck;
    private String is72HoursPassed;
    private String prodsubmissionUid;
    private String produuid;
    private String produuidcheck;
    private String is72HoursPassedProd;
    private String prodstatus;
    private String qrcodepath;
    
	
	public String getSubmissionUid() {
		return submissionUid;
	}

	public void setSubmissionUid(String submissionUid) {
		this.submissionUid = submissionUid;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getUuidcheck() {
		return uuidcheck;
	}

	public void setUuidcheck(String uuidcheck) {
		this.uuidcheck = uuidcheck;
	}

	public String getIs72HoursPassed() {
		return is72HoursPassed;
	}

	public void setIs72HoursPassed(String is72HoursPassed) {
		this.is72HoursPassed = is72HoursPassed;
	}

	public String getProdsubmissionUid() {
		return prodsubmissionUid;
	}

	public void setProdsubmissionUid(String prodsubmissionUid) {
		this.prodsubmissionUid = prodsubmissionUid;
	}

	public String getProduuid() {
		return produuid;
	}

	public void setProduuid(String produuid) {
		this.produuid = produuid;
	}

	public String getProduuidcheck() {
		return produuidcheck;
	}

	public void setProduuidcheck(String produuidcheck) {
		this.produuidcheck = produuidcheck;
	}

	public String getIs72HoursPassedProd() {
		return is72HoursPassedProd;
	}

	public void setIs72HoursPassedProd(String is72HoursPassedProd) {
		this.is72HoursPassedProd = is72HoursPassedProd;
	}

	public String getProdstatus() {
		return prodstatus;
	}

	public void setProdstatus(String prodstatus) {
		this.prodstatus = prodstatus;
	}

	public String getCreated_dt() {
		return created_dt;
	}

	public void setCreated_dt(String created_dt) {
		this.created_dt = created_dt;
	}

	public String getApprovedate() {
		return approvedate;
	}

	public void setApprovedate(String approvedate) {
		this.approvedate = approvedate;
	}

	public String getApporved_by() {
		return apporved_by;
	}

	public void setApporved_by(String apporved_by) {
		this.apporved_by = apporved_by;
	}

	public String getUser_draft_selection_dt() {
		return user_draft_selection_dt;
	}

	public void setUser_draft_selection_dt(String user_draft_selection_dt) {
		this.user_draft_selection_dt = user_draft_selection_dt;
	}

	public String getRebilled_payer() {
		return rebilled_payer;
	}

	public void setRebilled_payer(String rebilled_payer) {
		this.rebilled_payer = rebilled_payer;
	}

	public String getRebilled_payer_name() {
		return rebilled_payer_name;
	}

	public void setRebilled_payer_name(String rebilled_payer_name) {
		this.rebilled_payer_name = rebilled_payer_name;
	}

	public String getOld_inv_dt() {
		return old_inv_dt;
	}

	public void setOld_inv_dt(String old_inv_dt) {
		this.old_inv_dt = old_inv_dt;
	}

	public Double getActual_inv_amt() {
		return actual_inv_amt;
	}

	public void setActual_inv_amt(Double actual_inv_amt) {
		this.actual_inv_amt = actual_inv_amt;
	}

	

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public String getWithOutInv() {
		return withOutInv;
	}

	public void setWithOutInv(String withOutInv) {
		this.withOutInv = withOutInv;
	}

	public String getSinseqinvoiceNo() {
		return sinseqinvoiceNo;
	}

	public void setSinseqinvoiceNo(String sinseqinvoiceNo) {
		this.sinseqinvoiceNo = sinseqinvoiceNo;
	}

	private String companyCurrency;
	private String rejectedRemarks;
	private double totaltc;
	private double totalbc;
	private Double totalBCAmount;
	private Double totalTCAmount;
	private double invoiceAmount;
	private String status;
	private String createdUser;
	private ArrayList<CreditNoteDetailBean> credittables;
	private ArrayList<CreditNoteDetailBean> vatList;

	private List<CreditNoteBean> acctHeadList;
	private List<CreditNoteDetailBean> vatDetails;

	private List<CreditNoteDetailBean> actualInvList;
	private List<CreditNoteDetailBean> rebillInvList;
	private List<CreditNoteDetailRebillBean> rebillInvforRebillList;
	private List<CreditNoteDetailBean> diffInvList;
	private List<CreditNoteBean> invoiceList;

	
	public List<CreditNoteDetailRebillBean> getRebillInvforRebillList() {
		return rebillInvforRebillList;
	}

	public void setRebillInvforRebillList(List<CreditNoteDetailRebillBean> rebillInvforRebillList) {
		this.rebillInvforRebillList = rebillInvforRebillList;
	}

	public List<CreditNoteDetailBean> getDiffInvList() {
		return diffInvList;
	}

	public void setDiffInvList(List<CreditNoteDetailBean> diffInvList) {
		this.diffInvList = diffInvList;
	}

	private String id;
	private String text;
	private String address1;
	private String address2;
	private String phone;
	private String fax;
	private String creditInvoiceNo;
	private String companyLocation;
	private String createdBy;
	
	private String existingCreditNoteNo;
	private double credBCAmount;
	private String rebillinvoice;
	private String rebillamt;
	private String vatTax;
	private String totalvatUsd;
	private String totalvatAed;
	
	public double getRebillamnt() {
		return rebillamnt;
	}

	public void setRebillamnt(double rebillamnt) {
		this.rebillamnt = rebillamnt;
	}

	private double totalTCamt;
	private double totalBCamt;
	
	private double rebillamnt;
	private String frmDate;
	private String toDate;
	
	private String caCount;
	private String newBl;
	private String newPol;
	private String newPod;
	
	private String validQuote;
	
	
	public String getValidQuote() {
		return validQuote;
	}

	public void setValidQuote(String validQuote) {
		this.validQuote = validQuote;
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

	public String getCaCount() {
		return caCount;
	}

	public void setCaCount(String caCount) {
		this.caCount = caCount;
	}

	public List<CreditNoteDetailBean> getActualInvList() {
		return actualInvList;
	}

	public void setActualInvList(List<CreditNoteDetailBean> actualInvList) {
		this.actualInvList = actualInvList;
	}

	public List<CreditNoteDetailBean> getRebillInvList() {
		return rebillInvList;
	}

	public void setRebillInvList(List<CreditNoteDetailBean> rebillInvList) {
		this.rebillInvList = rebillInvList;
	}

	public String getFrmDate() {
		return frmDate;
	}

	public void setFrmDate(String frmDate) {
		this.frmDate = frmDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public double getTotalTCamt() {
		return totalTCamt;
	}

	public void setTotalTCamt(double totalTCamt) {
		this.totalTCamt = totalTCamt;
	}

	public double getTotalBCamt() {
		return totalBCamt;
	}

	public void setTotalBCamt(double totalBCamt) {
		this.totalBCamt = totalBCamt;
	}

	public String getTotalvatUsd() {
		return totalvatUsd;
	}

	public void setTotalvatUsd(String totalvatUsd) {
		this.totalvatUsd = totalvatUsd;
	}

	public String getTotalvatAed() {
		return totalvatAed;
	}

	public void setTotalvatAed(String totalvatAed) {
		this.totalvatAed = totalvatAed;
	}

	public List<CreditNoteDetailBean> getVatDetails() {
		return vatDetails;
	}

	public void setVatDetails(List<CreditNoteDetailBean> vatDetails) {
		this.vatDetails = vatDetails;
	}

	public ArrayList<CreditNoteDetailBean> getVatList() {
		return vatList;
	}

	public void setVatList(ArrayList<CreditNoteDetailBean> vatList) {
		this.vatList = vatList;
	}



	public String getVatTax() {
		return vatTax;
	}

	public void setVatTax(String vatTax) {
		this.vatTax = vatTax;
	}

	public String getCreditNoteCode() {
		return creditNoteCode;
	}

	public void setCreditNoteCode(String creditNoteCode) {
		this.creditNoteCode = creditNoteCode;
	}

	@AuditLoggable(fieldName = "creditnote_date", displayName = "Credit Note Date")
	public String getCreditNoteDate() {
		return creditNoteDate;
	}

	public void setCreditNoteDate(String creditNoteDate) {
		this.creditNoteDate = creditNoteDate;
	}

	public String getValidCreditNoteDate() {
		return validCreditNoteDate;
	}

	public void setValidCreditNoteDate(String validCreditNoteDate) {
		this.validCreditNoteDate = validCreditNoteDate;
	}

	public String getDisplaySignName() {
		return displaySignName;
	}

	public void setDisplaySignName(String displaySignName) {
		this.displaySignName = displaySignName;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getAcctHeadCode() {
		return acctHeadCode;
	}

	public void setAcctHeadCode(String acctHeadCode) {
		this.acctHeadCode = acctHeadCode;
	}

	@AuditLoggable(fieldName = "creditnote_acct_head", displayName = "Payer")
	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	@AuditLoggable(fieldName = "creditnote_currency", displayName = "Currency")
	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public double getExgRate() {
		return exgRate;
	}

	public void setExgRate(double exgRate) {
		this.exgRate = exgRate;
	}

	@AuditLoggable(fieldName = "creditnote_exchage_rate", displayName = "Exchange Rate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public String getCurrFrom() {
		return currFrom;
	}

	public void setCurrFrom(String currFrom) {
		this.currFrom = currFrom;
	}

	public String getCurrTo() {
		return currTo;
	}

	public void setCurrTo(String currTo) {
		this.currTo = currTo;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getApprovedSign() {
		return approvedSign;
	}

	public void setApprovedSign(String approvedSign) {
		this.approvedSign = approvedSign;
	}

	@AuditLoggable(fieldName = "creditnote_invoice_no", displayName = "invoice No")
	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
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

	public double getCreditAmount() {
		return creditAmount;
	}

	public void setCreditAmount(double creditAmount) {
		this.creditAmount = creditAmount;
	}

	public double getCreditAmountUSD() {
		return creditAmountUSD;
	}

	public void setCreditAmountUSD(double creditAmountUSD) {
		this.creditAmountUSD = creditAmountUSD;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	@AuditLoggable(fieldName = "creditnote_narration", displayName = "Narration")
	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	@AuditLoggable(fieldName = "company_code", displayName = "Company")
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getBcamountWords() {
		return bcamountWords;
	}

	public void setBcamountWords(String bcamountWords) {
		this.bcamountWords = bcamountWords;
	}

	public String getTcamountWords() {
		return tcamountWords;
	}

	public void setTcamountWords(String tcamountWords) {
		this.tcamountWords = tcamountWords;
	}

	public String getCompanyCurrency() {
		return companyCurrency;
	}

	public void setCompanyCurrency(String companyCurrency) {
		this.companyCurrency = companyCurrency;
	}

	public String getRejectedRemarks() {
		return rejectedRemarks;
	}

	public void setRejectedRemarks(String rejectedRemarks) {
		this.rejectedRemarks = rejectedRemarks;
	}

	public double getTotaltc() {
		return totaltc;
	}

	public void setTotaltc(double totaltc) {
		this.totaltc = totaltc;
	}

	public double getTotalbc() {
		return totalbc;
	}

	public void setTotalbc(double totalbc) {
		this.totalbc = totalbc;
	}

/*	public double getTotalBCAmount() {
		return totalBCAmount;
	}

	public void setTotalBCAmount(double totalBCAmount) {
		this.totalBCAmount = totalBCAmount;
	}

	public double getTotalTCAmount() {
		return totalTCAmount;
	}

	public void setTotalTCAmount(double totalTCAmount) {
		this.totalTCAmount = totalTCAmount;
	}*/

	public String getStatus() {
		return status;
	}

	public Double getTotalBCAmount() {
		return totalBCAmount;
	}

	public void setTotalBCAmount(Double totalBCAmount) {
		this.totalBCAmount = totalBCAmount;
	}

	public Double getTotalTCAmount() {
		return totalTCAmount;
	}

	public void setTotalTCAmount(Double totalTCAmount) {
		this.totalTCAmount = totalTCAmount;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public ArrayList<CreditNoteDetailBean> getCredittables() {
		return credittables;
	}

	public void setCredittables(ArrayList<CreditNoteDetailBean> credittables) {
		this.credittables = credittables;
	}

	public List<CreditNoteBean> getAcctHeadList() {
		return acctHeadList;
	}

	public void setAcctHeadList(List<CreditNoteBean> acctHeadList) {
		this.acctHeadList = acctHeadList;
	}

	public List<CreditNoteBean> getInvoiceList() {
		return invoiceList;
	}

	public void setInvoiceList(List<CreditNoteBean> invoiceList) {
		this.invoiceList = invoiceList;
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

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getFax() {
		return fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getCreditInvoiceNo() {
		return creditInvoiceNo;
	}

	public void setCreditInvoiceNo(String creditInvoiceNo) {
		this.creditInvoiceNo = creditInvoiceNo;
	}

	public String getCompanyLocation() {
		return companyLocation;
	}

	public void setCompanyLocation(String companyLocation) {
		this.companyLocation = companyLocation;
	}

	public double getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public String getCreatedUser() {
		return createdUser;
	}

	public void setCreatedUser(String createdUser) {
		this.createdUser = createdUser;
	}

	public String getExistingCreditNoteNo() {
		return existingCreditNoteNo;
	}

	public void setExistingCreditNoteNo(String existingCreditNoteNo) {
		this.existingCreditNoteNo = existingCreditNoteNo;
	}

	public double getCredBCAmount() {
		return credBCAmount;
	}

	public void setCredBCAmount(double credBCAmount) {
		this.credBCAmount = credBCAmount;
	}

	public boolean isDefaultcheckBoxId() {
		return defaultcheckBoxId;
	}

	public void setDefaultcheckBoxId(boolean defaultcheckBoxId) {
		this.defaultcheckBoxId = defaultcheckBoxId;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCnNumber() {
		return cnNumber;
	}

	public void setCnNumber(String cnNumber) {
		this.cnNumber = cnNumber;
	}

	public String getRebillinvoice() {
		return rebillinvoice;
	}

	public void setRebillinvoice(String rebillinvoice) {
		this.rebillinvoice = rebillinvoice;
	}

	public String getRebillamt() {
		return rebillamt;
	}

	public void setRebillamt(String rebillamt) {
		this.rebillamt = rebillamt;
	}

	public String getInvoiceDate1() {
		return invoiceDate1;
	}

	public void setInvoiceDate1(String invoiceDate1) {
		this.invoiceDate1 = invoiceDate1;
	}

	public List<QuotationFileBean> getFiles() {
		return Files;
	}

	public void setFiles(List<QuotationFileBean> files) {
		Files = files;
	}

	public String getQrcodepath() {
		return qrcodepath;
	}

	public void setQrcodepath(String qrcodepath) {
		this.qrcodepath = qrcodepath;
	}

	public double getTotalLocalAmount() {
		return totalLocalAmount;
	}

	public void setTotalLocalAmount(double totalLocalAmount) {
		this.totalLocalAmount = totalLocalAmount;
	}

	public String getLocalamountWords() {
		return localamountWords;
	}

	public void setLocalamountWords(String localamountWords) {
		this.localamountWords = localamountWords;
	}



	
}
