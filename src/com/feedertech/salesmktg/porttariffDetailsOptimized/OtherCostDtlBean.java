package com.feedertech.salesmktg.porttariffDetailsOptimized;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLoggable;

public class OtherCostDtlBean {
	
	private String accountHeadCode;
	private String accountHeadName;
	private String crAccountHeadCode;
	private String crAccountHeadName;
	private String costType;
	private String currency;
	private String voyageclose;
	private double exchangeRate;
	private double bcAmount;
	private double bcAmountApproved;
	public double getBcAmountApproved() {
		return bcAmountApproved;
	}

	public void setBcAmountApproved(double bcAmountApproved) {
		this.bcAmountApproved = bcAmountApproved;
	}

	private double tcAmount;
	private double bcAmountbal;
	private double tcAmountbal;
	private double bcAmountcrt;
	private double tcAmountcrt;
	private String otherRemarks;
	private String journalNo;
	private String port;
	private String pod;
	private int polSeq;
	private int podSeq;
	private int slNo;	
	private String drSubAccountCode;
	private String drSubAccountName;
	private String crSubAccountCode;
	private String crSubAccountName;
	private boolean otheraccountcheckap;
	private boolean otheraccountcheck;
	private String purchasequotno;
	private String approvedDt;
	private String statusApprove;
	private boolean pendingWPRClosed;
	private int portSequence;

	public String getStatusApprove() {
		return statusApprove;
	}

	public void setStatusApprove(String statusApprove) {
		this.statusApprove = statusApprove;
	}

	public String getApprovedDt() {
		return approvedDt;
	}

	public void setApprovedDt(String approvedDt) {
		this.approvedDt = approvedDt;
	}

	@AuditLoggable(fieldName = "acct_head_code", displayName = "Account Head Code")
	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	@AuditLoggable(fieldName = "currency", displayName = "Currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@AuditLoggable(fieldName = "exchange_rate", displayName = "Exchange Rate")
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

	@AuditLoggable(fieldName = "tc_amount", displayName = "TC Amount")
	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	@AuditLoggable(fieldName = "other_remarks", displayName = "Other Remarks")
	public String getOtherRemarks() {
		return otherRemarks;
	}

	public void setOtherRemarks(String otherRemarks) {
		this.otherRemarks = otherRemarks;
	}

	@AuditLoggable(fieldName = "costype", displayName = "Cost Type")
	public String getCostType() {
		return costType;
	}

	public void setCostType(String costType) {
		this.costType = costType;
	}

	public String getJournalNo() {
		return journalNo;
	}

	public void setJournalNo(String journalNo) {
		this.journalNo = journalNo;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getCrAccountHeadCode() {
		return crAccountHeadCode;
	}

	public void setCrAccountHeadCode(String crAccountHeadCode) {
		this.crAccountHeadCode = crAccountHeadCode;
	}

	public String getCrAccountHeadName() {
		return crAccountHeadName;
	}

	public void setCrAccountHeadName(String crAccountHeadName) {
		this.crAccountHeadName = crAccountHeadName;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public int getSlNo() {
		return slNo;
	}

	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}

	public int getPolSeq() {
		return polSeq;
	}

	public void setPolSeq(int polSeq) {
		this.polSeq = polSeq;
	}

	public int getPodSeq() {
		return podSeq;
	}

	public void setPodSeq(int podSeq) {
		this.podSeq = podSeq;
	}

	public String getDrSubAccountCode() {
		return drSubAccountCode;
	}

	public void setDrSubAccountCode(String drSubAccountCode) {
		this.drSubAccountCode = drSubAccountCode;
	}

	public String getDrSubAccountName() {
		return drSubAccountName;
	}

	public void setDrSubAccountName(String drSubAccountName) {
		this.drSubAccountName = drSubAccountName;
	}

	public String getCrSubAccountCode() {
		return crSubAccountCode;
	}

	public void setCrSubAccountCode(String crSubAccountCode) {
		this.crSubAccountCode = crSubAccountCode;
	}

	public String getCrSubAccountName() {
		return crSubAccountName;
	}

	public void setCrSubAccountName(String crSubAccountName) {
		this.crSubAccountName = crSubAccountName;
	}

	public boolean isOtheraccountcheckap() {
		return otheraccountcheckap;
	}

	public void setOtheraccountcheckap(boolean otheraccountcheckap) {
		this.otheraccountcheckap = otheraccountcheckap;
	}

	public boolean isOtheraccountcheck() {
		return otheraccountcheck;
	}

	public void setOtheraccountcheck(boolean otheraccountcheck) {
		this.otheraccountcheck = otheraccountcheck;
	}

	public String getPurchasequotno() {
		return purchasequotno;
	}

	public void setPurchasequotno(String purchasequotno) {
		this.purchasequotno = purchasequotno;
	}

	public double getBcAmountbal() {
		return bcAmountbal;
	}

	public void setBcAmountbal(double bcAmountbal) {
		this.bcAmountbal = bcAmountbal;
	}

	public double getTcAmountbal() {
		return tcAmountbal;
	}

	public void setTcAmountbal(double tcAmountbal) {
		this.tcAmountbal = tcAmountbal;
	}

	public double getBcAmountcrt() {
		return bcAmountcrt;
	}

	public void setBcAmountcrt(double bcAmountcrt) {
		this.bcAmountcrt = bcAmountcrt;
	}

	public double getTcAmountcrt() {
		return tcAmountcrt;
	}

	public void setTcAmountcrt(double tcAmountcrt) {
		this.tcAmountcrt = tcAmountcrt;
	}

	public double miscCost;
	
	public double getMiscCost() {
		return miscCost;
	}

	public void setMiscCost(double miscCost) {
		this.miscCost = miscCost;
	}

	public String getVoyageclose() {
		return voyageclose;
	}

	public void setVoyageclose(String voyageclose) {
		this.voyageclose = voyageclose;
	}
	
	private String miscCostRemarks;
	
	public String getMiscCostRemarks() {
		return miscCostRemarks;
	}

	public void setMiscCostRemarks(String miscCostRemarks) {
		this.miscCostRemarks = miscCostRemarks;
	}
	
	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	private String voyageCode;
	

	private List files_Dlt;
	
	public List getFiles_Dlt() {
		return files_Dlt;
	}
	public void setFiles_Dlt(List files_Dlt) {
		this.files_Dlt = files_Dlt;
	}

	private List<MultipartFile> files;
	
	public List<MultipartFile> getFiles() {
		return files;
	}
	public void setFiles(List<MultipartFile> files) {
		this.files = files;
	}
	
	public int getOtherCostDltId() {
		return otherCostDltId;
	}

	public void setOtherCostDltId(int otherCostDltId) {
		this.otherCostDltId = otherCostDltId;
	}

	public boolean getPendingWPRClosed() {
		return pendingWPRClosed;
	}

	public void setPendingWPRClosed(boolean pendingWPRClosed) {
		this.pendingWPRClosed = pendingWPRClosed;
	}

	private int otherCostDltId;
	
	public int getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(int portSequence) {
		this.portSequence = portSequence;
	}	
	
	private String vesselOptr;
	private String createdDate;
	private String companyCode;
	private String activityCode;
	private String sectorCode;
	private String vesselCode;
	
	public String getVesselOptr() {
		return vesselOptr;
	}

	public void setVesselOptr(String vesselOptr) {
		this.vesselOptr = vesselOptr;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getActivityCode() {
		return activityCode;
	}

	public void setActivityCode(String activityCode) {
		this.activityCode = activityCode;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

}
