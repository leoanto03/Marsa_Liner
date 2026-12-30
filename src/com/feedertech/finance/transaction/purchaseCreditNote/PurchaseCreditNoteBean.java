package com.feedertech.finance.transaction.purchaseCreditNote;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.UserRightsProperties;

@AuditLoggableType(tableName = "purchase_creditnote_hdr", formCode = "F0312")
public class PurchaseCreditNoteBean extends UserRightsProperties {

	private String company_id_dtl;
	private String creditNoteNo;
	private String creditNoteCode;
	private String creditNoteDate;
	private String subAcctName;
	private String payerName;
	

	private String validCreditNoteDate;
	private String displaySignName;
	private String acctName;
	private String acctHeadCode;
	private String accountName;
	private String currencyCode;
	private double exgRate;
	private double exchangeRate;
	private String currFrom;
	private String currTo;
	private String mloName;
	private String approvedSign;
	private String invoiceNo;
	private String invoiceNumber;
	private String invoiceDate;
	private String approveStatus;
	private String location;
	private double creditAmount;
	private double creditAmountUSD;
	private String company;
	private String narration;
	private String companyCode;
	private String vesselName;
	private String voyage;
	private String vessel;
	private String voyageId;
	private String bcamountWords;
	private String tcamountWords;
	private String invCreatedUser;
	private String partyno;

	

	private String companyCurrency;
	private String rejectedRemarks;
	private double totaltc;
	private double totalbc;
	private double totalBCAmount;
	private double totalTCAmount;
	private String status;
	private double bcAmount;
	private double tcAmount;
	private double localAmount;

	private ArrayList<PuchaseCreditNoteDetailBean> credittables;
	private List<PurchaseCreditNoteBean> acctHeadList;
	private List<PurchaseCreditNoteBean> invoiceList;
	private String refNo;

	private String id;
	private String text;
	private String jvNo;
	private String pcnDate;
	private boolean fileexist;
	private boolean isDelete;
	private String createdt;
	private String posteddate;
	private String createdby;
	private String approvedby;
	
	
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
	public String getCreatedby() {
		return createdby;
	}
	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}
	public String getApprovedby() {
		return approvedby;
	}
	public void setApprovedby(String approvedby) {
		this.approvedby = approvedby;
	}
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
	public boolean isDelete() {
		return isDelete;
	}
	public void setDelete(boolean isDelete) {
		this.isDelete = isDelete;
	}
	public boolean isFileexist() {
		return fileexist;
	}
	public void setFileexist(boolean fileexist) {
		this.fileexist = fileexist;
	}
	public String getCompany_id_dtl() {
		return company_id_dtl;
	}
	public void setCompany_id_dtl(String company_id_dtl) {
		this.company_id_dtl = company_id_dtl;
	}
	@AuditLoggable(fieldName = "PUR_CN_REF_NO", displayName = "Credit Note Number")
	public String getCreditNoteNo() {
		return creditNoteNo;
	}
	public void setCreditNoteNo(String creditNoteNo) {
		this.creditNoteNo = creditNoteNo;
	}
	public String getCreditNoteCode() {
		return creditNoteCode;
	}
	public void setCreditNoteCode(String creditNoteCode) {
		this.creditNoteCode = creditNoteCode;
	}
	@AuditLoggable(fieldName = "pur_creditnote_date", displayName = "Credit Note Date")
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
	public String getAccountName() {
		return accountName;
	}
	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}
	@AuditLoggable(fieldName = "pur_creditnote_currency", displayName = "Currency")
	public String getCurrencyCode() {
		return currencyCode;
	}
	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}
	@AuditLoggable(fieldName = "PUR_CREDITNOTE_RATE", displayName = "Exchange Rate")
	public double getExgRate() {
		return exgRate;
	}
	public void setExgRate(double exgRate) {
		this.exgRate = exgRate;
	}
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
	@AuditLoggable(fieldName = "PUR_CREDITNOTE_PURCHASE_NO", displayName = "Invoice Number")
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	@AuditLoggable(fieldName = "PUR_CREDITNOTE_PURCHASE_NO", displayName = "Invoice Number")
	public String getInvoiceNumber() {
		return invoiceNumber;
	}
	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}
	@AuditLoggable(fieldName = "PUR_CREDITNOTE_PURCHASE_NO", displayName = "Invoice Date")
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
	@AuditLoggable(fieldName = "PUR_CREDITNOTE_NARRATION", displayName = "Narration")
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	@AuditLoggable(fieldName = "pur_company_code", displayName = "Company")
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
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	@AuditLoggable(fieldName = "PUR_CN_VOYAGE", displayName = "Voyage")
	public String getVoyageId() {
		return voyageId;
	}
	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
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
	public String getInvCreatedUser() {
		return invCreatedUser;
	}
	public void setInvCreatedUser(String invCreatedUser) {
		this.invCreatedUser = invCreatedUser;
	}
	public String getPartyno() {
		return partyno;
	}
	public void setPartyno(String partyno) {
		this.partyno = partyno;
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
	public double getTotalBCAmount() {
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
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public double getBcAmount() {
		return bcAmount;
	}
	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}
	public double getTcAmount() {
		return tcAmount;
	}
	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}
	public ArrayList<PuchaseCreditNoteDetailBean> getCredittables() {
		return credittables;
	}
	public void setCredittables(ArrayList<PuchaseCreditNoteDetailBean> credittables) {
		this.credittables = credittables;
	}
	public List<PurchaseCreditNoteBean> getAcctHeadList() {
		return acctHeadList;
	}
	public void setAcctHeadList(List<PurchaseCreditNoteBean> acctHeadList) {
		this.acctHeadList = acctHeadList;
	}
	public List<PurchaseCreditNoteBean> getInvoiceList() {
		return invoiceList;
	}
	public void setInvoiceList(List<PurchaseCreditNoteBean> invoiceList) {
		this.invoiceList = invoiceList;
	}
	public String getRefNo() {
		return refNo;
	}
	public void setRefNo(String refNo) {
		this.refNo = refNo;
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
	public String getPcnDate() {
		return pcnDate;
	}
	public void setPcnDate(String pcnDate) {
		this.pcnDate = pcnDate;
	}
	public String getSubAcctName() {
		return subAcctName;
	}
	public void setSubAcctName(String subAcctName) {
		this.subAcctName = subAcctName;
	}
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}


	public boolean daAutoEntry;
	public boolean isDaAutoEntry() {
		return daAutoEntry;
	}
	public void setDaAutoEntry(boolean daAutoEntry) {
		this.daAutoEntry = daAutoEntry;
	}
	
	private String createdDt;
	private String createdName;
	private String supplier;

    public String getCreatedDt() {
		return createdDt;
	}
	public void setCreatedDt(String createdDt) {
		this.createdDt = createdDt;
	}
	public String getCreatedName() {
		return createdName;
	}
	public void setCreatedName(String createdName) {
		this.createdName = createdName;
	}
	public String getSupplier() {
		return supplier;
	}
	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}
	 
	private List<PuchaseCreditNoteDetailBean> purchaseCreditNoteDetail;


	public List<PuchaseCreditNoteDetailBean> getPurchaseCreditNoteDetail() {
		return purchaseCreditNoteDetail;
	}
	public void setPurchaseCreditNoteDetail(List<PuchaseCreditNoteDetailBean> purchaseCreditNoteDetail) {
		this.purchaseCreditNoteDetail = purchaseCreditNoteDetail;
	}
	
	private List<PurchaseCreditNoteBean> fileList;
	private String filename;
	private String filepath;
	private List<PurchaseCreditNoteBean> fileuploadlist;
	private Integer filecount;

	public List<PurchaseCreditNoteBean> getFileList() {
		return fileList;
	}
	public void setFileList(List<PurchaseCreditNoteBean> fileList) {
		this.fileList = fileList;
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
	public List<PurchaseCreditNoteBean> getFileuploadlist() {
		return fileuploadlist;
	}
	public void setFileuploadlist(List<PurchaseCreditNoteBean> fileuploadlist) {
		this.fileuploadlist = fileuploadlist;
	}
	
	private String countcheck;

    public String getCountcheck() {
		return countcheck;
	}
	public void setCountcheck(String countcheck) {
		this.countcheck = countcheck;
	}
	
	private String invoiceno;

    public String getInvoiceno() {
		return invoiceno;
	}
	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}
	public Integer getFilecount() {
		return filecount;
	}
	public void setFilecount(Integer filecount) {
		this.filecount = filecount;
	}
	
	private String message;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	private boolean tradeFlag;

	public boolean isTradeFlag() {
		return tradeFlag;
	}
	public void setTradeFlag(boolean tradeFlag) {
		this.tradeFlag = tradeFlag;
	}
	public String getQrcodepath() {
		return qrcodepath;
	}
	public void setQrcodepath(String qrcodepath) {
		this.qrcodepath = qrcodepath;
	}
	public double getLocalAmount() {
		return localAmount;
	}
	public void setLocalAmount(double localAmount) {
		this.localAmount = localAmount;
	}
	
}
