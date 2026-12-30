package com.feedertech.finance.jvoucher;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.UserRightsProperties;

@AuditLoggableType(tableName = "Journalvoucher_Hdr", formCode = "F0015")
public class JournalVoucherDTO extends UserRightsProperties {

	private String jvNumber;
	private String dataOfIssue;
	private String narration;
	private String company;
	private String companyCode;
	private String companyLocation;
	private String checkCC;
	private Boolean fileexist;
	private String filename;
	private String invoiceno;
	private Integer filecount;
	private List<JournalVoucherDTO> fileList;
	private String reversedfor;
	private boolean tradeflag;
	private String rotation_number;
	private String load_rotation;
	private String boxpol;
	private String boxpod;
	private String createdt;
	private String posteddate;
	private String closermodule;
	private boolean otherCostModule;
	private String journalNo;
	private Integer jvTypeID;
	private List<JournalVoucherDTO> dateList;
//	private String monthCount;
//	private List<JournalVoucherDTO> datetables;
	private double totalLocalCreditAmt;
	private double totalLocaDebitAmt;
	private Boolean openingBalance;

	// JV list/draft amount columns (summed per JV from journalvoucher_dtl)
	private double tcDebit;   // SUM(journal_debit)
	private double tcCredit;  // SUM(journal_credit)
	private double bcDebit;   // SUM(journal_debitusd)
	private double bcCredit;  // SUM(journal_creditusd)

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
	
	
	 

	public Boolean getOpeningBalance() {
		return openingBalance;
	}

	public void setOpeningBalance(Boolean openingBalance) {
		this.openingBalance = openingBalance;
	}

	public String getClosermodule() {
		return closermodule;
	}

	public void setClosermodule(String closermodule) {
		this.closermodule = closermodule;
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

	public String getBoxpol() {
		return boxpol;
	}

	public void setBoxpol(String boxpol) {
		this.boxpol = boxpol;
	}

	public String getBoxpod() {
		return boxpod;
	}

	public void setBoxpod(String boxpod) {
		this.boxpod = boxpod;
	}

	public boolean isTradeflag() {
		return tradeflag;
	}

	public void setTradeflag(boolean tradeflag) {
		this.tradeflag = tradeflag;
	}
	
	
	
	public String getReversedfor() {
		return reversedfor;
	}

	public void setReversedfor(String reversedfor) {
		this.reversedfor = reversedfor;
	}

	public String getInvoiceno() {
		return invoiceno;
	}

	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}

	public List<JournalVoucherDTO> getFileList() {
		return fileList;
	}

	public void setFileList(List<JournalVoucherDTO> fileList) {
		this.fileList = fileList;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public Boolean getFileexist() {
		return fileexist;
	}

	public void setFileexist(Boolean fileexist) {
		this.fileexist = fileexist;
	}
	
	public Integer getFilecount() {
		return filecount;
	}

	public void setFilecount(Integer filecount) {
		this.filecount = filecount;
	}

	public String getCheckCC() {
		return checkCC;
	}

	public void setCheckCC(String checkCC) {
		this.checkCC = checkCC;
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

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	//For DF
	private String customer;
	private String voyageCode;
	private String vesselCode;
	private String sectorCode;
	
	private double totalbcCredit;
	private double totalbcDebit;
	
	
	
	
	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getJvDraftNumber() {
		return jvDraftNumber;
	}

	public void setJvDraftNumber(String jvDraftNumber) {
		this.jvDraftNumber = jvDraftNumber;
	}

	public String getDraftMode() {
		return draftMode;
	}

	public void setDraftMode(String draftMode) {
		this.draftMode = draftMode;
	}

	private String jvDraftNumber;
	private String draftMode;
	private String jvDate;
	private List<JournalVoucherBean> tables;

	private String id;
	private String text;
	private String currency;
	private double ExchangeRate;

	private String companyAddress;
	private String companyCurrency;
	private String companyPhoneNo;
	private String companyFaxNo;
	private String companyEmail;
	private String displayName;
	private String displayAddress;

	private double totalTcDebitAmt;
	private double totalBcDebitAmt;
	private double totalTcCreditAmt;
	private double totalBcCreditAmt;
	private double tcAmount;
	private double bcAmount;
	private String approvedby;
	
	
	
	

	public String getApprovedby() {
		return approvedby;
	}

	public void setApprovedby(String approvedby) {
		this.approvedby = approvedby;
	}

	public String getPtotalTcDebitAmt() {
		return ptotalTcDebitAmt;
	}

	public void setPtotalTcDebitAmt(String ptotalTcDebitAmt) {
		this.ptotalTcDebitAmt = ptotalTcDebitAmt;
	}

	public String getPtotalBcDebitAmt() {
		return ptotalBcDebitAmt;
	}

	public void setPtotalBcDebitAmt(String ptotalBcDebitAmt) {
		this.ptotalBcDebitAmt = ptotalBcDebitAmt;
	}

	public String getPtotalTcCreditAmt() {
		return ptotalTcCreditAmt;
	}

	public void setPtotalTcCreditAmt(String ptotalTcCreditAmt) {
		this.ptotalTcCreditAmt = ptotalTcCreditAmt;
	}

	public String getPtotalBcCreditAmt() {
		return ptotalBcCreditAmt;
	}

	public void setPtotalBcCreditAmt(String ptotalBcCreditAmt) {
		this.ptotalBcCreditAmt = ptotalBcCreditAmt;
	}

	public String getPtcAmount() {
		return ptcAmount;
	}

	public void setPtcAmount(String ptcAmount) {
		this.ptcAmount = ptcAmount;
	}

	public String getPbcAmount() {
		return pbcAmount;
	}

	public void setPbcAmount(String pbcAmount) {
		this.pbcAmount = pbcAmount;
	}

	private String ptotalTcDebitAmt;
	private String ptotalBcDebitAmt;
	private String ptotalTcCreditAmt;
	private String ptotalBcCreditAmt;
	private String ptcAmount;
	private String pbcAmount;
	
	
	
	
	private String createdBy;
	private String refNo;
	private String dataOfIssue1;
	private String createdName;
	private boolean isDelete;
	private boolean success;
	
	

	// code added for inter-company transaction
	
	public boolean isDelete() {
		return isDelete;
	}

	public void setDelete(boolean isDelete) {
		this.isDelete = isDelete;
	}

	private Integer ledgerNo;

	@AuditLoggable(fieldName = "jvNumber", displayName = "Journal No")
	public String getJvNumber() {
		return jvNumber;
	}

	public void setJvNumber(String jvNumber) {
		this.jvNumber = jvNumber;
	}

	@AuditLoggable(fieldName = "dataOfIssue", displayName = "Journal Date")
	public String getDataOfIssue() {
		return dataOfIssue;
	}

	public void setDataOfIssue(String dataOfIssue) {
		this.dataOfIssue = dataOfIssue;
	}

	@AuditLoggable(fieldName = "narration", displayName = "Narration")
	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getCompanyLocation() {
		return companyLocation;
	}

	public void setCompanyLocation(String companyLocation) {
		this.companyLocation = companyLocation;
	}

	public boolean getSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public List<JournalVoucherBean> getTables() {
		return tables;
	}

	public void setTables(List<JournalVoucherBean> tables) {
		this.tables = tables;
	}

	public String getJvDate() {
		return jvDate;
	}

	public void setJvDate(String jvDate) {
		this.jvDate = jvDate;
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

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public double getExchangeRate() {
		return ExchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		ExchangeRate = exchangeRate;
	}

	public String getCompanyAddress() {
		return companyAddress;
	}

	public String getCompanyCurrency() {
		return companyCurrency;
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

	public void setCompanyCurrency(String companyCurrency) {
		this.companyCurrency = companyCurrency;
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

	public double getTotalTcDebitAmt() {
		return totalTcDebitAmt;
	}

	public double getTotalBcDebitAmt() {
		return totalBcDebitAmt;
	}

	public double getTotalTcCreditAmt() {
		return totalTcCreditAmt;
	}

	public double getTotalBcCreditAmt() {
		return totalBcCreditAmt;
	}

	public void setTotalTcDebitAmt(double totalTcDebitAmt) {
		this.totalTcDebitAmt = totalTcDebitAmt;
	}

	public void setTotalBcDebitAmt(double totalBcDebitAmt) {
		this.totalBcDebitAmt = totalBcDebitAmt;
	}

	public void setTotalTcCreditAmt(double totalTcCreditAmt) {
		this.totalTcCreditAmt = totalTcCreditAmt;
	}

	public void setTotalBcCreditAmt(double totalBcCreditAmt) {
		this.totalBcCreditAmt = totalBcCreditAmt;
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

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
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

	@AuditLoggable(fieldName = "refNo", displayName = "Ref No")
	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public Integer getLedgerNo() {
		return ledgerNo;
	}

	public void setLedgerNo(Integer ledgerNo) {
		this.ledgerNo = ledgerNo;
	}

	public double getTotalbcCredit() {
		return totalbcCredit;
	}

	public void setTotalbcCredit(double totalbcCredit) {
		this.totalbcCredit = totalbcCredit;
	}

	public double getTotalbcDebit() {
		return totalbcDebit;
	}

	public void setTotalbcDebit(double totalbcDebit) {
		this.totalbcDebit = totalbcDebit;
	}
	
	
	private String autoFlag;

	public String getAutoFlag() {
		return autoFlag;
	}

	public void setAutoFlag(String autoFlag) {
		this.autoFlag = autoFlag;
	}

	public String getDataOfIssue1() {
		return dataOfIssue1;
	}

	public void setDataOfIssue1(String dataOfIssue1) {
		this.dataOfIssue1 = dataOfIssue1;
	}

	public String getCreatedName() {
		return createdName;
	}

	public void setCreatedName(String createdName) {
		this.createdName = createdName;
	}

	private List<JournalVoucherDTO> fileuploadlist;
	private String filepath;

    public String getFilepath() {
		return filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}

	public List<JournalVoucherDTO> getFileuploadlist() {
		return fileuploadlist;
	}

	public void setFileuploadlist(List<JournalVoucherDTO> fileuploadlist) {
		this.fileuploadlist = fileuploadlist;
	}
	
	private String countcheck;

    public String getCountcheck() {
		return countcheck;
	}

	public void setCountcheck(String countcheck) {
		this.countcheck = countcheck;
	}
	
	private String formCode;

    public String getFormCode() {
		return formCode;
	}

	public void setFormCode(String formCode) {
		this.formCode = formCode;
	}
	
	private String uploadflag;


	public String getUploadflag() {
		return uploadflag;
	}

	public void setUploadflag(String uploadflag) {
		this.uploadflag = uploadflag;
	}

	public String getRotation_number() {
		return rotation_number;
	}

	public void setRotation_number(String rotation_number) {
		this.rotation_number = rotation_number;
	}

	public String getLoad_rotation() {
		return load_rotation;
	}

	public void setLoad_rotation(String load_rotation) {
		this.load_rotation = load_rotation;
	}

	public boolean getOtherCostModule() {
		return otherCostModule;
	}

	public void setOtherCostModule(boolean otherCostModule) {
		this.otherCostModule = otherCostModule;
	}

	public String getJournalNo() {
		return journalNo;
	}

	public void setJournalNo(String journalNo) {
		this.journalNo = journalNo;
	}

	public List<JournalVoucherDTO> getDateList() {
		return dateList;
	}

	public void setDateList(List<JournalVoucherDTO> dateList) {
		this.dateList = dateList;
	}

	public Integer getJvTypeID() {
		return jvTypeID;
	}

	public void setJvTypeID(Integer jvTypeID) {
		this.jvTypeID = jvTypeID;
	}

	public double getTotalLocalCreditAmt() {
		return totalLocalCreditAmt;
	}

	public void setTotalLocalCreditAmt(double totalLocalCreditAmt) {
		this.totalLocalCreditAmt = totalLocalCreditAmt;
	}

	public double getTotalLocaDebitAmt() {
		return totalLocaDebitAmt;
	}

	public void setTotalLocaDebitAmt(double totalLocaDebitAmt) {
		this.totalLocaDebitAmt = totalLocaDebitAmt;
	}

	private List<JvRevenueInvDtlBean> jvInvoiceDtl;

	public List<JvRevenueInvDtlBean> getJvInvoiceDtl() {
		return jvInvoiceDtl;
	}

	public void setJvInvoiceDtl(List<JvRevenueInvDtlBean> jvInvoiceDtl) {
		this.jvInvoiceDtl = jvInvoiceDtl;
	}

	/** Trade Creditors (20010001) invoice allocations of this JV - jv_creditor_inv_dtl / _temp. */
	private List<JvCreditorInvDtlBean> jvCreditorInvoiceDtl;

	public List<JvCreditorInvDtlBean> getJvCreditorInvoiceDtl() {
		return jvCreditorInvoiceDtl;
	}

	public void setJvCreditorInvoiceDtl(List<JvCreditorInvDtlBean> jvCreditorInvoiceDtl) {
		this.jvCreditorInvoiceDtl = jvCreditorInvoiceDtl;
	}

}
