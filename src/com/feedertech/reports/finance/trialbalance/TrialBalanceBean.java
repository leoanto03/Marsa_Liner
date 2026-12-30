package com.feedertech.reports.finance.trialbalance;

import java.util.List;

public class TrialBalanceBean {

	String companyCode;
	String fromDate;
	String toDate;
	String subGroupCode;
	String subGroupName;
	String acctHeadCode;
	String acctHeadName;
	double creditAmount;
	double debitAmount;
	double currentBalance;
	double openingBalance;
	
	double localtotalbccredit;
	double localtotalbcdebit;
	public double getLocaltotalbccredit() {
		return localtotalbccredit;
	}

	public void setLocaltotalbccredit(double localtotalbccredit) {
		this.localtotalbccredit = localtotalbccredit;
	}

	public double getLocaltotalbcdebit() {
		return localtotalbcdebit;
	}

	public void setLocaltotalbcdebit(double localtotalbcdebit) {
		this.localtotalbcdebit = localtotalbcdebit;
	}

	public double getLocalclosingbalancebc() {
		return localclosingbalancebc;
	}

	public void setLocalclosingbalancebc(double localclosingbalancebc) {
		this.localclosingbalancebc = localclosingbalancebc;
	}

	public double getLocalopeningbalancebc() {
		return localopeningbalancebc;
	}

	public void setLocalopeningbalancebc(double localopeningbalancebc) {
		this.localopeningbalancebc = localopeningbalancebc;
	}

	double localclosingbalancebc;
	double localopeningbalancebc;
	
	String ledgerDate;
	String transactionNo;
	String filterCode;
	String relatedParty;
	// not used
	String groupCode;
	public double getCreditAmountAed() {
		return creditAmountAed;
	}

	public void setCreditAmountAed(double creditAmountAed) {
		this.creditAmountAed = creditAmountAed;
	}

	public double getDebitAmountAed() {
		return debitAmountAed;
	}

	public void setDebitAmountAed(double debitAmountAed) {
		this.debitAmountAed = debitAmountAed;
	}

	String groupName;

	String subGroupType;
	double balanceAmount;
	String subAccountCode;
	String filterSubAccountCode;
	String subAccountName;
	double creditAmountAed;
	double debitAmountAed;
	double currentBalanceAed;
	double openingBalanceAed;
	
	public double getCurrentBalanceAed() {
		return currentBalanceAed;
	}

	public void setCurrentBalanceAed(double currentBalanceAed) {
		this.currentBalanceAed = currentBalanceAed;
	}

	public double getOpeningBalanceAed() {
		return openingBalanceAed;
	}

	public void setOpeningBalanceAed(double openingBalanceAed) {
		this.openingBalanceAed = openingBalanceAed;
	}

	private List<TrialBalanceBean> lTBTransactionList;
	private List<TrialBalanceBean> lTBAccountHeadLevelList;
	private List<TrialBalanceBean> lSATransactionLevelList;

	// USD (default) | AED — drives currency-aware Excel exports
	private String currency;
	public String getCurrency() { return currency; }
	public void setCurrency(String currency) { this.currency = currency; }

	//Export Excel With Plain
	private String sg;
	private String ah;
	private String sa;
	private String openingBalBC;
	private String totalBCDebit;
	private String totalBCCredit;
	private String closingBalBC;
	private double amount;
	private double amountAed;

	private String remarks;
	
	private double openingBalBCAed;
	private double totalBCDebitAed;
	private double totalBCCreditAed;
	private double closingBalBCAed;
	
	public double getOpeningBalBCAed() {
		return openingBalBCAed;
	}

	public void setOpeningBalBCAed(double openingBalBCAed) {
		this.openingBalBCAed = openingBalBCAed;
	}

	public double getTotalBCDebitAed() {
		return totalBCDebitAed;
	}

	public void setTotalBCDebitAed(double totalBCDebitAed) {
		this.totalBCDebitAed = totalBCDebitAed;
	}

	public double getTotalBCCreditAed() {
		return totalBCCreditAed;
	}

	public void setTotalBCCreditAed(double totalBCCreditAed) {
		this.totalBCCreditAed = totalBCCreditAed;
	}

	public double getClosingBalBCAed() {
		return closingBalBCAed;
	}

	public void setClosingBalBCAed(double closingBalBCAed) {
		this.closingBalBCAed = closingBalBCAed;
	}

	private String accountHead;
	private String payercode;
	private String payername;
	private String subAcctCode;
	private String entitycode;
	private String coa;
	private String appid;
	private String applicationcompany;
	private String fileName;
	private boolean success;
	
	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	
	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getApplicationcompany() {
		return applicationcompany;
	}

	public void setApplicationcompany(String applicationcompany) {
		this.applicationcompany = applicationcompany;
	}

	public String getAppid() {
		return appid;
	}

	public void setAppid(String appid) {
		this.appid = appid;
	}

	public String getEntitycode() {
		return entitycode;
	}

	public void setEntitycode(String entitycode) {
		this.entitycode = entitycode;
	}

	public String getCoa() {
		return coa;
	}

	public void setCoa(String coa) {
		this.coa = coa;
	}

	public String getSubAcctCode() {
		return subAcctCode;
	}

	public void setSubAcctCode(String subAcctCode) {
		this.subAcctCode = subAcctCode;
	}

	public String getPayercode() {
		return payercode;
	}

	public void setPayercode(String payercode) {
		this.payercode = payercode;
	}

	public String getPayername() {
		return payername;
	}

	public void setPayername(String payername) {
		this.payername = payername;
	}

	public String getAccountHead() {
		return accountHead;
	}

	public void setAccountHead(String accountHead) {
		this.accountHead = accountHead;
	}

	public String getGroupCode() {
		return groupCode;
	}

	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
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

	public String getAcctHeadCode() {
		return acctHeadCode;
	}

	public void setAcctHeadCode(String acctHeadCode) {
		this.acctHeadCode = acctHeadCode;
	}

	public String getAcctHeadName() {
		return acctHeadName;
	}

	public void setAcctHeadName(String acctHeadName) {
		this.acctHeadName = acctHeadName;
	}

	public double getCreditAmount() {
		return creditAmount;
	}

	public void setCreditAmount(double creditAmount) {
		this.creditAmount = creditAmount;
	}

	public double getDebitAmount() {
		return debitAmount;
	}

	public void setDebitAmount(double debitAmount) {
		this.debitAmount = debitAmount;
	}

	public String getLedgerDate() {
		return ledgerDate;
	}

	public void setLedgerDate(String ledgerDate) {
		this.ledgerDate = ledgerDate;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getSubGroupType() {
		return subGroupType;
	}

	public void setSubGroupType(String subGroupType) {
		this.subGroupType = subGroupType;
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

	public double getCurrentBalance() {
		return currentBalance;
	}

	public void setCurrentBalance(double currentBalance) {
		this.currentBalance = currentBalance;
	}

	public double getBalanceAmount() {
		return balanceAmount;
	}

	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}

	public double getOpeningBalance() {
		return openingBalance;
	}

	public void setOpeningBalance(double openingBalance) {
		this.openingBalance = openingBalance;
	}

	public String getTransactionNo() {
		return transactionNo;
	}

	public void setTransactionNo(String transactionNo) {
		this.transactionNo = transactionNo;
	}

	public List<TrialBalanceBean> getlTBTransactionList() {
		return lTBTransactionList;
	}

	public void setlTBTransactionList(List<TrialBalanceBean> lTBTransactionList) {
		this.lTBTransactionList = lTBTransactionList;
	}

	public List<TrialBalanceBean> getlTBAccountHeadLevelList() {
		return lTBAccountHeadLevelList;
	}

	public void setlTBAccountHeadLevelList(List<TrialBalanceBean> lTBAccountHeadLevelList) {
		this.lTBAccountHeadLevelList = lTBAccountHeadLevelList;
	}

	public String getFilterCode() {
		return filterCode;
	}

	public void setFilterCode(String filterCode) {
		this.filterCode = filterCode;
	}

	public String getRelatedParty() {
		return relatedParty;
	}

	public void setRelatedParty(String relatedParty) {
		this.relatedParty = relatedParty;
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

	public List<TrialBalanceBean> getlSATransactionLevelList() {
		return lSATransactionLevelList;
	}

	public void setlSATransactionLevelList(List<TrialBalanceBean> lSATransactionLevelList) {
		this.lSATransactionLevelList = lSATransactionLevelList;
	}

	public String getFilterSubAccountCode() {
		return filterSubAccountCode;
	}

	public void setFilterSubAccountCode(String filterSubAccountCode) {
		this.filterSubAccountCode = filterSubAccountCode;
	}

	public String getSg() {
		return sg;
	}

	public void setSg(String sg) {
		this.sg = sg;
	}

	public String getAh() {
		return ah;
	}

	public void setAh(String ah) {
		this.ah = ah;
	}

	public String getSa() {
		return sa;
	}

	public void setSa(String sa) {
		this.sa = sa;
	}

	public String getOpeningBalBC() {
		return openingBalBC;
	}

	public void setOpeningBalBC(String openingBalBC) {
		this.openingBalBC = openingBalBC;
	}

	public String getTotalBCDebit() {
		return totalBCDebit;
	}

	public void setTotalBCDebit(String totalBCDebit) {
		this.totalBCDebit = totalBCDebit;
	}

	public String getTotalBCCredit() {
		return totalBCCredit;
	}

	public void setTotalBCCredit(String totalBCCredit) {
		this.totalBCCredit = totalBCCredit;
	}

	public String getClosingBalBC() {
		return closingBalBC;
	}

	public void setClosingBalBC(String closingBalBC) {
		this.closingBalBC = closingBalBC;
	}

	String transactionDate;
	String narration;

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	public String getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public double getAmountAed() {
		return amountAed;
	}

	public void setAmountAed(double amountAed) {
		this.amountAed = amountAed;
	}
	
	
	double usdOpeningBalDebit;
	double usdOpeningBalCredit;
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

	double usdClosingBalDebit;
	double usdClosingBalCredit;

	/*
	 * Type on the Trial Balance screen is two independent choices: whether the
	 * sub groups with no figures are listed, and which layout is printed.
	 */

	/** Nil handling : list every sub group, or only the ones that moved. */
	public static final String TYPE_WITH_NIL = "WITHNIL";
	public static final String TYPE_WITHOUT_NIL = "WITHOUTNIL";

	/** Layout : group head wise statement, or the sub group drill down. */
	public static final String TYPE_CONCISE = "CONCISE";
	public static final String TYPE_DETAILED = "DETAILED";

	/**
	 * Row kinds emitted by the printed statements.
	 *
	 * Concise uses SECTION / DETAIL / SECTIONTOTAL / GRANDTOTAL.
	 * Detailed expands a level further and adds SUBGROUP / SUBTOTAL, so the shape is
	 * SECTION > SUBGROUP > DETAIL... > SUBTOTAL > SECTIONTOTAL > GRANDTOTAL.
	 */
	public static final String ROW_SECTION = "SECTION";
	public static final String ROW_SUB_GROUP = "SUBGROUP";
	public static final String ROW_DETAIL = "DETAIL";
	public static final String ROW_SUB_TOTAL = "SUBTOTAL";
	public static final String ROW_SECTION_TOTAL = "SECTIONTOTAL";
	public static final String ROW_GRAND_TOTAL = "GRANDTOTAL";

	// ---- Type : nil handling (WITHNIL / WITHOUTNIL) ----
	String nilType;

	// ---- Type : layout (CONCISE / DETAILED) ----
	String viewType;

	// ---- Concise (group head wise) layout ----
	String groupHeadCode;
	String groupHeadName;
	int groupHeadId;
	String rowType;
	String particulars;

	public String getNilType() {
		return nilType;
	}

	public void setNilType(String nilType) {
		this.nilType = nilType;
	}

	public String getViewType() {
		return viewType;
	}

	public void setViewType(String viewType) {
		this.viewType = viewType;
	}

	/** True when the screen asked for the sub groups with no figures as well. */
	public boolean isWithNil() {
		return TYPE_WITH_NIL.equalsIgnoreCase(nilType);
	}

	public String getGroupHeadCode() {
		return groupHeadCode;
	}

	public void setGroupHeadCode(String groupHeadCode) {
		this.groupHeadCode = groupHeadCode;
	}

	public String getGroupHeadName() {
		return groupHeadName;
	}

	public void setGroupHeadName(String groupHeadName) {
		this.groupHeadName = groupHeadName;
	}

	public int getGroupHeadId() {
		return groupHeadId;
	}

	public void setGroupHeadId(int groupHeadId) {
		this.groupHeadId = groupHeadId;
	}

	public String getRowType() {
		return rowType;
	}

	public void setRowType(String rowType) {
		this.rowType = rowType;
	}

	public String getParticulars() {
		return particulars;
	}

	public void setParticulars(String particulars) {
		this.particulars = particulars;
	}
}
