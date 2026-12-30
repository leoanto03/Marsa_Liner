package com.feedertech.finance.controlscreen.disbursementInvoice;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;

@AuditLoggableType(tableName = "VOYAGE_PROVI_ALLOC", formCode = "F0403")
public class DisbursementInvoiceBean {
private String invoiceNo;
	

public void setInvoiceNo(String invoiceNo) {
	this.invoiceNo = invoiceNo;
}

	private String puchaseInvoiceNo;
	private String puchaseInvoiceDate;
	private String puchaseInvoiceDate1;
	private String partyInvoiceNo;
	private String currency;
	private String draft;
	private String newElement="";
	private String fromDate;
	private String toDate;
	private String pda;
	private List<ProvisionalAllocationBean> files;
	private String createdt;
	private String posteddate;
	
	
	
	
	private Double totaltues;
	
	private Double openingbalancebc;
	
	private Double totalbalancebc;
	private boolean checkBasedOnPortSeq;
	
	
	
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

	public List<ProvisionalAllocationBean> getFiles() {
		return files;
	}

	public void setFiles(List<ProvisionalAllocationBean> files) {
		this.files = files;
	}
	
	public String getInvoiceNo() {
		return invoiceNo;
	}

	public String getPda() {
		return pda;
	}

	public void setPda(String pda) {
		this.pda = pda;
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

	public String getDraft() {
		return draft;
	}

	public String getNewElement() {
		return newElement;
	}

	public void setNewElement(String newElement) {
		this.newElement = newElement;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public List<DisbursementInvoiceBean> getDisbursementInvoiceList() {
		return disbursementInvoiceList;
	}

	public void setDisbursementInvoiceList(List<DisbursementInvoiceBean> disbursementInvoiceList) {
		this.disbursementInvoiceList = disbursementInvoiceList;
	}

	public List<DisbursementInvoiceBean> getDisbursementInvoiceListTerm() {
		return disbursementInvoiceListTerm;
	}

	public void setDisbursementInvoiceListTerm(List<DisbursementInvoiceBean> disbursementInvoiceListTerm) {
		this.disbursementInvoiceListTerm = disbursementInvoiceListTerm;
	}

	public void setDraft(String draft) {
		this.draft = draft;
	}

	private String description;
	private String remarks;
	private String piaNo;
	public String getPiaNo() {
		return piaNo;
	}

	public void setPiaNo(String piaNo) {
		this.piaNo = piaNo;
	}

	private String supplier;
	private String partyInvoiceDate;
	private double exchangeRate;
	private double bcAmount;
	private double bcAmountCorrected;
	public double getBcAmountCorrected() {
		return bcAmountCorrected;
	}

	public void setBcAmountCorrected(double bcAmountCorrected) {
		this.bcAmountCorrected = bcAmountCorrected;
	}

	private String purchaseOrderNo;
	private String dueDate;
	private String company;
	private double tcAmount;
	private double bcTotal;
	private double tax;
	public double getTax() {
		return tax;
	}

	public void setTax(double tax) {
		this.tax = tax;
	}

	private double tcTotal;
	private String voyageCode;
	private String voyage;
	private String port;
	private String chargeType;
	private Integer portSeq;
	private Integer slno;
	private String vessel;
	private String quotNo;

	private double localCurrencyExchangeRate;
	private double localAmount;

	private List<DisbursementInvoiceBean> disbursementInvoiceList;
	private List<DisbursementInvoiceBean> disbursementInvoiceListTerm;
	
	

	
	//private Integer portSequence;
	


	public Integer getSlno() {
		return slno;
	}

	public String getQuotNo() {
		return quotNo;
	}

	public void setQuotNo(String quotNo) {
		this.quotNo = quotNo;
	}

	public void setSlno(Integer slno) {
		this.slno = slno;
	}

	public Integer getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(Integer portSeq) {
		this.portSeq = portSeq;
	}

	public String getChargeType() {
		return chargeType;
	}

	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	private List<DisbursementInvoiceDtlBean> purchaseInvoiceDetail;
	private List<DisbursementInvoiceDtlBean> purchaseInvoiceDetailNG;
	private String companyName;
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
	private String status;
	private String monthOfYear;
	private boolean shortProvision; 
	private boolean excessProvision;
	private boolean isDelete;
	private String createdBy;
	
	private String isPartial;
	private String isFrmDraft;
	
	private String journalSector;

	private String journalVessel;
	private String journalVoyage;
	private String portSequence;
	private double journalCredit;
	
	
	public String getJournalSector() {
		return journalSector;
	}

	public void setJournalSector(String journalSector) {
		this.journalSector = journalSector;
	}

	public String getJournalVessel() {
		return journalVessel;
	}

	public void setJournalVessel(String journalVessel) {
		this.journalVessel = journalVessel;
	}

	public String getJournalVoyage() {
		return journalVoyage;
	}

	public void setJournalVoyage(String journalVoyage) {
		this.journalVoyage = journalVoyage;
	}

	public String getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}

	

	public double getJournalCredit() {
		return journalCredit;
	}

	public void setJournalCredit(double journalCredit) {
		this.journalCredit = journalCredit;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getIsPartial() {
		return isPartial;
	}

	public void setIsPartial(String isPartial) {
		this.isPartial = isPartial;
	}

	private String action;

	@AuditLoggable(fieldName = "action", displayName = "Action")
	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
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

	@AuditLoggable(fieldName = "type_of_expense", displayName = "Expense Type")
	public String getPuchaseInvoiceNo() {
		return puchaseInvoiceNo;
	}

	public void setPuchaseInvoiceNo(String puchaseInvoiceNo) {
		this.puchaseInvoiceNo = puchaseInvoiceNo;
	}

	@AuditLoggable(fieldName = "invoice_dt", displayName = "Invoice Date")
	public String getPuchaseInvoiceDate() {
		return puchaseInvoiceDate;
	}

	public void setPuchaseInvoiceDate(String puchaseInvoiceDate) {
		this.puchaseInvoiceDate = puchaseInvoiceDate;
	}

	@AuditLoggable(fieldName = "partyinvoice_no", displayName = "Party Invoice No")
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

	@AuditLoggable(fieldName = "supplier", displayName = "Agent")
	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	@AuditLoggable(fieldName = "partyInvoice_dt", displayName = "Party Invoice Date")
	public String getPartyInvoiceDate() {
		return partyInvoiceDate;
	}

	public void setPartyInvoiceDate(String partyInvoiceDate) {
		this.partyInvoiceDate = partyInvoiceDate;
	}

	@AuditLoggable(fieldName = "exchange_rate", displayName = "Exchage Rate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = "bc_amount", displayName = "BC Amount")
	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	@AuditLoggable(fieldName = "purchase_no", displayName = "Purchase Order NO")
	public String getPurchaseOrderNo() {
		return purchaseOrderNo;
	}

	public void setPurchaseOrderNo(String purchaseOrderNo) {
		this.purchaseOrderNo = purchaseOrderNo;
	}

	@AuditLoggable(fieldName = "due_dt", displayName = "Due Date")
	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	@AuditLoggable(fieldName = "company_code", displayName = "Company")
	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	@AuditLoggable(fieldName = "tc_amount", displayName = "TC Amount")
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

	public List<DisbursementInvoiceDtlBean> getPurchaseInvoiceDetail() {
		return purchaseInvoiceDetail;
	}

	public void setPurchaseInvoiceDetail(List<DisbursementInvoiceDtlBean> purchaseInvoiceDetail) {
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

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMonthOfYear() {
		return monthOfYear;
	}

	public void setMonthOfYear(String monthOfYear) {
		this.monthOfYear = monthOfYear;
	}

	public boolean isShortProvision() {
		return shortProvision;
	}

	public void setShortProvision(boolean shortProvision) {
		this.shortProvision = shortProvision;
	}

	public boolean isExcessProvision() {
		return excessProvision;
	}

	public void setExcessProvision(boolean excessProvision) {
		this.excessProvision = excessProvision;
	}

	
	public boolean isDelete() {
		return isDelete;
	}

	public void setDelete(boolean isDelete) {
		this.isDelete = isDelete;
	}

	public List<DisbursementInvoiceDtlBean> getPurchaseInvoiceDetailNG() {
		return purchaseInvoiceDetailNG;
	}

	public void setPurchaseInvoiceDetailNG(List<DisbursementInvoiceDtlBean> purchaseInvoiceDetailNG) {
		this.purchaseInvoiceDetailNG = purchaseInvoiceDetailNG;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getIsFrmDraft() {
		return isFrmDraft;
	}

	public void setIsFrmDraft(String isFrmDraft) {
		this.isFrmDraft = isFrmDraft;
	}

	public String getPuchaseInvoiceDate1() {
		return puchaseInvoiceDate1;
	}

	public void setPuchaseInvoiceDate1(String puchaseInvoiceDate1) {
		this.puchaseInvoiceDate1 = puchaseInvoiceDate1;
	}


	private String userId;
	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}
	

	private String approvedBy;
	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	
	private String disbursementCode;
	private String disbursementCodeNew;

	public String getDisbursementCodeNew() {
		return disbursementCodeNew;
	}

	public void setDisbursementCodeNew(String disbursementCodeNew) {
		this.disbursementCodeNew = disbursementCodeNew;
	}

	public String getDisbursementCode() {
		return disbursementCode;
	}

	public void setDisbursementCode(String disbursementCode) {
		this.disbursementCode = disbursementCode;
	}
	
	public String getMonDate() {
		return monDate;
	}

	public void setMonDate(String monDate) {
		this.monDate = monDate;
	}

	public Double getTotaltues() {
		return totaltues;
	}

	public void setTotaltues(Double totaltues) {
		this.totaltues = totaltues;
	}

	public List<DisbursementInvoiceBean> getAmfSplitup() {
		return amfSplitup;
	}

	public void setAmfSplitup(List<DisbursementInvoiceBean> amfSplitup) {
		this.amfSplitup = amfSplitup;
	}

	public double getTotalTues() {
		return totalTues;
	}

	public void setTotalTues(double totalTues) {
		this.totalTues = totalTues;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public double getCr() {
		return cr;
	}

	public void setCr(double cr) {
		this.cr = cr;
	}

	public double getDr() {
		return dr;
	}

	public void setDr(double dr) {
		this.dr = dr;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getSailingdt() {
		return sailingdt;
	}

	public void setSailingdt(String sailingdt) {
		this.sailingdt = sailingdt;
	}

	private String monDate;
	private List<DisbursementInvoiceBean> amfSplitup;
	private double totalTues;
	private double totalAmount;
	
	private double cr;
	private double dr;
	private String companyCode;
	private boolean success;
	private String sailingdt;
	
	private boolean tradeFlag;

	public boolean isTradeFlag() {
		return tradeFlag;
	}

	public void setTradeFlag(boolean tradeFlag) {
		this.tradeFlag = tradeFlag;
	}

	public Double getOpeningbalancebc() {
		return openingbalancebc;
	}

	public void setOpeningbalancebc(Double openingbalancebc) {
		this.openingbalancebc = openingbalancebc;
	}

	public Double getTotalbalancebc() {
		return totalbalancebc;
	}

	public void setTotalbalancebc(Double totalbalancebc) {
		this.totalbalancebc = totalbalancebc;
	}

	public boolean isCheckBasedOnPortSeq() {
		return checkBasedOnPortSeq;
	}

	public void setCheckBasedOnPortSeq(boolean checkBasedOnPortSeq) {
		this.checkBasedOnPortSeq = checkBasedOnPortSeq;
	}

	public double getLocalCurrencyExchangeRate() {
		return localCurrencyExchangeRate;
	}

	public void setLocalCurrencyExchangeRate(double localCurrencyExchangeRate) {
		this.localCurrencyExchangeRate = localCurrencyExchangeRate;
	}

	public double getLocalAmount() {
		return localAmount;
	}

	public void setLocalAmount(double localAmount) {
		this.localAmount = localAmount;
	}
	
}
