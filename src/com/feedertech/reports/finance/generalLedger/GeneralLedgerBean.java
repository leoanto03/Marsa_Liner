package com.feedertech.reports.finance.generalLedger;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class GeneralLedgerBean {

	private String companyCode;
	private String companyName;
	private String fromDate;
	private String toDate;
	private String groupCode;
	private String subGroupCode;
	private String subGroupName;
	private double bcDebit;
	private double bcCredit;
	private int slNo;
	private List<String> lpayer;
	private double bcAmount;
	private String filterCode;
	private String filterSubAccountCode;
	private String allotedStaus;
	private String status;
	 private String activityCode;
private String filename;
private String sub_group_code;
private String sub_group_acct_name;
    private String supplier_code;
    private String supplier_name;

	private double tcAmount;

	private String filterAccountHeadCode;

	private String accountHeadCode;
	private String accountHeadName;
	private String voyageCode;
	private String vesselCode;
	private double tcDebit;
	private double tcCredit;
	private String ledgerDate;
	private String transactionNo;
	private String transactionDate;
	private Date transactionDateFormat;
	private String currency;
	private double exchangeRate;
	private double currentBalance;
	private double currentTCBalance;
	private String subAccountCode;
	private String subAccountName;
	private String mainAccountCode;
	private String referenceNo;
	private String narration;
	private String partyInvoiceNo;
	private String createdBy;
	private String sectorCode;
	
	private List<GeneralLedgerBean> lTransactionList;
	private List<GeneralLedgerBean> lGlList;
	private List<GeneralLedgerBean> lGeneralLedgerAHLevelList;
	private ArrayList objCompanyCodes;
	
	
	private double totalBCDebit;
	private double totalBCCredit;
	private double openingBalance;
	private double closingBalance;
	
	private double openingBalanceTC;
	private double closingBalanceTC;
	
	private String allocationStatus;
	private String allocatedTo;
	
	private String voucherNo;
	private String ledgerSeq;
	
	private Integer ledgerNo;
	private String pol;
	private String pod;
	private String pot;

	private String allocatedTo2;
	private String dueDate;
	
	private String journal_entry_number;
	private String description_of_entry;
	private String journal_entry_type;
	private String posted_by;
	private String posted_date;
	private String effective_date;
	private String manual_entry_identification;
	private String activityname;
	private String tradeflag;
	private String intercompanyJv;
	
	
	
	

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getIntercompanyJv() {
		return intercompanyJv;
	}

	public void setIntercompanyJv(String intercompanyJv) {
		this.intercompanyJv = intercompanyJv;
	}

	public String getTradeflag() {
		return tradeflag;
	}

	public void setTradeflag(String tradeflag) {
		this.tradeflag = tradeflag;
	}

	public String getActivityname() {
		return activityname;
	}

	public void setActivityname(String activityname) {
		this.activityname = activityname;
	}

	public String getActivityCode() {
		return activityCode;
	}

	public void setActivityCode(String activityCode) {
		this.activityCode = activityCode;
	}

	public String getJournal_entry_number() {
		return journal_entry_number;
	}

	public void setJournal_entry_number(String journal_entry_number) {
		this.journal_entry_number = journal_entry_number;
	}

	public String getDescription_of_entry() {
		return description_of_entry;
	}

	public void setDescription_of_entry(String description_of_entry) {
		this.description_of_entry = description_of_entry;
	}

	public String getJournal_entry_type() {
		return journal_entry_type;
	}

	public void setJournal_entry_type(String journal_entry_type) {
		this.journal_entry_type = journal_entry_type;
	}

	public String getPosted_by() {
		return posted_by;
	}

	public void setPosted_by(String posted_by) {
		this.posted_by = posted_by;
	}

	public String getPosted_date() {
		return posted_date;
	}

	public void setPosted_date(String posted_date) {
		this.posted_date = posted_date;
	}

	public String getEffective_date() {
		return effective_date;
	}

	public void setEffective_date(String effective_date) {
		this.effective_date = effective_date;
	}

	public String getManual_entry_identification() {
		return manual_entry_identification;
	}

	public void setManual_entry_identification(String manual_entry_identification) {
		this.manual_entry_identification = manual_entry_identification;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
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

	public String getSubGroupCode() {
		return subGroupCode;
	}

	public void setSubGroupCode(String subGroupCode) {
		this.subGroupCode = subGroupCode;
	}

	public String getSubGroupName() {
		return subGroupName;
	}

	public void setSubGroupName(String subGroupName) {
		this.subGroupName = subGroupName;
	}

	public double getBcDebit() {
		return bcDebit;
	}

	public void setBcDebit(double bcDebit) {
		this.bcDebit = bcDebit;
	}

	public double getBcCredit() {
		return bcCredit;
	}

	public void setBcCredit(double bcCredit) {
		this.bcCredit = bcCredit;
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

	public double getTcDebit() {
		return tcDebit;
	}

	public void setTcDebit(double tcDebit) {
		this.tcDebit = tcDebit;
	}

	public double getTcCredit() {
		return tcCredit;
	}

	public void setTcCredit(double tcCredit) {
		this.tcCredit = tcCredit;
	}

	public String getLedgerDate() {
		return ledgerDate;
	}

	public void setLedgerDate(String ledgerDate) {
		this.ledgerDate = ledgerDate;
	}

	public String getTransactionNo() {
		return transactionNo;
	}

	public void setTransactionNo(String transactionNo) {
		this.transactionNo = transactionNo;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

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

	public List<GeneralLedgerBean> getlTransactionList() {
		return lTransactionList;
	}

	public void setlTransactionList(List<GeneralLedgerBean> lTransactionList) {
		this.lTransactionList = lTransactionList;
	}

	public List<GeneralLedgerBean> getlGeneralLedgerAHLevelList() {
		return lGeneralLedgerAHLevelList;
	}

	public void setlGeneralLedgerAHLevelList(List<GeneralLedgerBean> lGeneralLedgerAHLevelList) {
		this.lGeneralLedgerAHLevelList = lGeneralLedgerAHLevelList;
	}

	public String getFilterAccountHeadCode() {
		return filterAccountHeadCode;
	}

	public void setFilterAccountHeadCode(String filterAccountHeadCode) {
		this.filterAccountHeadCode = filterAccountHeadCode;
	}

	public String getMainAccountCode() {
		return mainAccountCode;
	}

	public void setMainAccountCode(String mainAccountCode) {
		this.mainAccountCode = mainAccountCode;
	}

	public String getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public String getReferenceNo() {
		return referenceNo;
	}

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	public String getPartyInvoiceNo() {
		return partyInvoiceNo;
	}

	public double getCurrentBalance() {
		return currentBalance;
	}

	public void setCurrentBalance(double currentBalance) {
		this.currentBalance = currentBalance;
	}

	public void setPartyInvoiceNo(String partyInvoiceNo) {
		this.partyInvoiceNo = partyInvoiceNo;
	}

	public ArrayList getObjCompanyCodes() {
		return objCompanyCodes;
	}

	public void setObjCompanyCodes(ArrayList objCompanyCodes) {
		this.objCompanyCodes = objCompanyCodes;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public String getGroupCode() {
		return groupCode;
	}

	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public double getCurrentTCBalance() {
		return currentTCBalance;
	}

	public void setCurrentTCBalance(double currentTCBalance) {
		this.currentTCBalance = currentTCBalance;
	}

	public int getSlNo() {
		return slNo;
	}

	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public double getTotalBCDebit() {
		return totalBCDebit;
	}

	public void setTotalBCDebit(double totalBCDebit) {
		this.totalBCDebit = totalBCDebit;
	}

	public double getTotalBCCredit() {
		return totalBCCredit;
	}

	public void setTotalBCCredit(double totalBCCredit) {
		this.totalBCCredit = totalBCCredit;
	}

	public double getOpeningBalance() {
		return openingBalance;
	}

	public void setOpeningBalance(double openingBalance) {
		this.openingBalance = openingBalance;
	}

	public double getClosingBalance() {
		return closingBalance;
	}

	public void setClosingBalance(double closingBalance) {
		this.closingBalance = closingBalance;
	}

	public String getAllocationStatus() {
		return allocationStatus;
	}

	public void setAllocationStatus(String allocationStatus) {
		this.allocationStatus = allocationStatus;
	}

	public String getAllocatedTo() {
		return allocatedTo;
	}

	public void setAllocatedTo(String allocatedTo) {
		this.allocatedTo = allocatedTo;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public Date getTransactionDateFormat() {
		return transactionDateFormat;
	}

	public void setTransactionDateFormat(Date transactionDateFormat) {
		this.transactionDateFormat = transactionDateFormat;
	}

	public List<GeneralLedgerBean> getlGlList() {
		return lGlList;
	}

	public void setlGlList(List<GeneralLedgerBean> lGlList) {
		this.lGlList = lGlList;
	}

	public Integer getLedgerNo() {
		return ledgerNo;
	}

	public void setLedgerNo(Integer ledgerNo) {
		this.ledgerNo = ledgerNo;
	}

	public String getVoucherNo() {
		return voucherNo;
	}

	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}

	public String getLedgerSeq() {
		return ledgerSeq;
	}

	public void setLedgerSeq(String ledgerSeq) {
		this.ledgerSeq = ledgerSeq;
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

	public List<String> getLpayer() {
		return lpayer;
	}

	public void setLpayer(List<String> lpayer) {
		this.lpayer = lpayer;
	}

	public String getAllocatedTo2() {
		return allocatedTo2;
	}

	public void setAllocatedTo2(String allocatedTo2) {
		this.allocatedTo2 = allocatedTo2;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public double getOpeningBalanceTC() {
		return openingBalanceTC;
	}

	public void setOpeningBalanceTC(double openingBalanceTC) {
		this.openingBalanceTC = openingBalanceTC;
	}

	public double getClosingBalanceTC() {
		return closingBalanceTC;
	}

	public void setClosingBalanceTC(double closingBalanceTC) {
		this.closingBalanceTC = closingBalanceTC;
	}

	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	public String getFilterCode() {
		return filterCode;
	}

	public void setFilterCode(String filterCode) {
		this.filterCode = filterCode;
	}

	public String getFilterSubAccountCode() {
		return filterSubAccountCode;
	}

	public void setFilterSubAccountCode(String filterSubAccountCode) {
		this.filterSubAccountCode = filterSubAccountCode;
	}

	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	public String getAllotedStaus() {
		return allotedStaus;
	}

	public void setAllotedStaus(String allotedStaus) {
		this.allotedStaus = allotedStaus;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getSub_group_code() {
		return sub_group_code;
	}

	public void setSub_group_code(String sub_group_code) {
		this.sub_group_code = sub_group_code;
	}

	public String getSub_group_acct_name() {
		return sub_group_acct_name;
	}

	public void setSub_group_acct_name(String sub_group_acct_name) {
		this.sub_group_acct_name = sub_group_acct_name;
	}

	public String getSupplier_code() {
		return supplier_code;
	}

	public void setSupplier_code(String supplier_code) {
		this.supplier_code = supplier_code;
	}

	public String getSupplier_name() {
		return supplier_name;
	}

	public void setSupplier_name(String supplier_name) {
		this.supplier_name = supplier_name;
	}

	public String getPot() {
		return pot;
	}

	public void setPot(String pot) {
		this.pot = pot;
	}

/*	public List<String> getLpayer() {
		return lpayer;
	}

	public void setLpayer(List<String> lpayer) {
		this.lpayer = lpayer;
	}*/
	private String currencyType;
	private double localDebit;
	private double localCredit;

	private double usdOpeningBal;
	private double usdDebit;
	private double usdCredit;
	private double usdClosingBal;
	
	private double aedopeningbalance;
//	private double aedDebit;
//	private double aedCredit;
	private double aedclosingbalance;
	private double aeddebit;
	private double aedcredit;
	private double localopeningbalance;
	private double localclosingbalance;
	private double tcOpeningBal;


//	public double getAedDebit() {
//		return aedDebit;
//	}
//
//	public void setAedDebit(double aedDebit) {
//		this.aedDebit = aedDebit;
//	}
//
//	public double getAedCredit() {
//		return aedCredit;
//	}
//
//	public void setAedCredit(double aedCredit) {
//		this.aedCredit = aedCredit;
//	}



	public double getUsdOpeningBal() {
		return usdOpeningBal;
	}

	public void setUsdOpeningBal(double usdOpeningBal) {
		this.usdOpeningBal = usdOpeningBal;
	}

	public double getUsdDebit() {
		return usdDebit;
	}

	public void setUsdDebit(double usdDebit) {
		this.usdDebit = usdDebit;
	}

	public double getUsdCredit() {
		return usdCredit;
	}

	public void setUsdCredit(double usdCredit) {
		this.usdCredit = usdCredit;
	}

	public double getUsdClosingBal() {
		return usdClosingBal;
	}

	public void setUsdClosingBal(double usdClosingBal) {
		this.usdClosingBal = usdClosingBal;
	}

	public double getTcOpeningBal() {
		return tcOpeningBal;
	}

	public void setTcOpeningBal(double tcOpeningBal) {
		this.tcOpeningBal = tcOpeningBal;
	}

	public double getTcClosingBal() {
		return tcClosingBal;
	}

	public void setTcClosingBal(double tcClosingBal) {
		this.tcClosingBal = tcClosingBal;
	}

	public double getUsdOpeningBalDebit() {
		return usdOpeningBalDebit;
	}

	public void setUsdOpeningBalDebit(double usdOpeningBalDebit) {
		this.usdOpeningBalDebit = usdOpeningBalDebit;
	}

	public double getUsdOpeningBalCredit() {
		return usdOpeningBalCredit;
	}

	public void setUsdOpeningBalCredit(double usdOpeningBalCredit) {
		this.usdOpeningBalCredit = usdOpeningBalCredit;
	}

	public double getUsdClosingBalDebit() {
		return usdClosingBalDebit;
	}

	public void setUsdClosingBalDebit(double usdClosingBalDebit) {
		this.usdClosingBalDebit = usdClosingBalDebit;
	}

	public double getUsdClosingBalCredit() {
		return usdClosingBalCredit;
	}

	public void setUsdClosingBalCredit(double usdClosingBalCredit) {
		this.usdClosingBalCredit = usdClosingBalCredit;
	}

	public double getTcOpeningBalDebit() {
		return tcOpeningBalDebit;
	}

	public void setTcOpeningBalDebit(double tcOpeningBalDebit) {
		this.tcOpeningBalDebit = tcOpeningBalDebit;
	}

	public double getTcOpeningBalCredit() {
		return tcOpeningBalCredit;
	}

	public void setTcOpeningBalCredit(double tcOpeningBalCredit) {
		this.tcOpeningBalCredit = tcOpeningBalCredit;
	}

	public double getTcClosingBalDebit() {
		return tcClosingBalDebit;
	}

	public void setTcClosingBalDebit(double tcClosingBalDebit) {
		this.tcClosingBalDebit = tcClosingBalDebit;
	}

	public double getTcClosingBalCredit() {
		return tcClosingBalCredit;
	}

	public void setTcClosingBalCredit(double tcClosingBalCredit) {
		this.tcClosingBalCredit = tcClosingBalCredit;
	}

	public double getAedOpeningBalDebit() {
		return aedOpeningBalDebit;
	}

	public void setAedOpeningBalDebit(double aedOpeningBalDebit) {
		this.aedOpeningBalDebit = aedOpeningBalDebit;
	}

	public double getAedOpeningBalCredit() {
		return aedOpeningBalCredit;
	}

	public void setAedOpeningBalCredit(double aedOpeningBalCredit) {
		this.aedOpeningBalCredit = aedOpeningBalCredit;
	}

	public double getAedClosingBalDebit() {
		return aedClosingBalDebit;
	}

	public void setAedClosingBalDebit(double aedClosingBalDebit) {
		this.aedClosingBalDebit = aedClosingBalDebit;
	}

	public double getAedClosingBalCredit() {
		return aedClosingBalCredit;
	}

	public void setAedClosingBalCredit(double aedClosingBalCredit) {
		this.aedClosingBalCredit = aedClosingBalCredit;
	}

	public double getAeddebit() {
		return aeddebit;
	}

	public void setAeddebit(double aeddebit) {
		this.aeddebit = aeddebit;
	}

	public double getAedcredit() {
		return aedcredit;
	}

	public void setAedcredit(double aedcredit) {
		this.aedcredit = aedcredit;
	}

	public String getCurrencyType() {
		return currencyType;
	}

	public void setCurrencyType(String currencyType) {
		this.currencyType = currencyType;
	}

	public double getLocalDebit() {
		return localDebit;
	}

	public void setLocalDebit(double localDebit) {
		this.localDebit = localDebit;
	}

	public double getLocalCredit() {
		return localCredit;
	}

	public void setLocalCredit(double localCredit) {
		this.localCredit = localCredit;
	}

	public double getLocalopeningbalance() {
		return localopeningbalance;
	}

	public void setLocalopeningbalance(double localopeningbalance) {
		this.localopeningbalance = localopeningbalance;
	}

	public double getLocalclosingbalance() {
		return localclosingbalance;
	}

	public void setLocalclosingbalance(double localclosingbalance) {
		this.localclosingbalance = localclosingbalance;
	}

	public double getAedopeningbalance() {
		return aedopeningbalance;
	}

	public void setAedopeningbalance(double aedopeningbalance) {
		this.aedopeningbalance = aedopeningbalance;
	}

	public double getAedclosingbalance() {
		return aedclosingbalance;
	}

	public void setAedclosingbalance(double aedclosingbalance) {
		this.aedclosingbalance = aedclosingbalance;
	}

	private double tcClosingBal;

	private double usdOpeningBalDebit;
	private double usdOpeningBalCredit;
	private double usdClosingBalDebit;
	private double usdClosingBalCredit;

	private double tcOpeningBalDebit;
	private double tcOpeningBalCredit;
	private double tcClosingBalDebit;
	private double tcClosingBalCredit;

	private double aedOpeningBalDebit;
	private double aedOpeningBalCredit;
	private double aedClosingBalDebit;
	private double aedClosingBalCredit;

	// AED movement and closing balance from fn_gl_view2_op
	private double localbcdebit;
	private double localbccredit;
	private double localcurrentbalance;

	// set by the Excel export to add the Local (AED) columns
	private boolean showAedColumns;

	public boolean isShowAedColumns() {
		return showAedColumns;
	}

	public void setShowAedColumns(boolean showAedColumns) {
		this.showAedColumns = showAedColumns;
	}

	public double getLocalbcdebit() {
		return localbcdebit;
	}

	public void setLocalbcdebit(double localbcdebit) {
		this.localbcdebit = localbcdebit;
	}

	public double getLocalbccredit() {
		return localbccredit;
	}

	public void setLocalbccredit(double localbccredit) {
		this.localbccredit = localbccredit;
	}

	public double getLocalcurrentbalance() {
		return localcurrentbalance;
	}

	public void setLocalcurrentbalance(double localcurrentbalance) {
		this.localcurrentbalance = localcurrentbalance;
	}



	
	
}

