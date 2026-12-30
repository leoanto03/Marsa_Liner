package com.feedertech.finance.creditnote;

import com.feedertech.common.auditlog.AuditLoggable;

public class CreditNoteDetailRebillBean {
	private String vatCode;
	private double vatAed;
	private double vatUsd;
	private double vatPerc;
	private String crdtlAccountHead;
	private String accountHeadName;
	private String description;
	private String subAcctCode;
	private String subAcctName;
	private String narration;
	private double bcAmount;
	private double tcAmount;
	private String vatAccount;
	private String vatType;
	private int slNo;
	private int seNo;
	private String accountHead;

	private String approvedSign;

	// Account Attributes implementation
	private double totaltc;
	private double totalbc;
	private String voyageCode;
	private String vesselCode;
	private String vesselName;
	private String sectorCode;
	private String sectorName;
	private String employeeCode;
	private String portCode;
	private String portSequence;
	private String departmentCode;
	private String agentCode;
	private String countryCode;
	private String customerCode;
	private String supplierCode;
	private String designationCode;
	private String costCenter;
	private String companyCode;
	private String quantityGO;
	private String quantityFO;
	private String validQuote;
	
	private double oldBcamount;
	private double newBcamount;
	private String profitLoss;
	private double diff;
	
	private String surchargeId;
	
	private String  acctName;
	
	private double  difftc;
	private double newTcamount;
	
	
	
	public String getAccountHead() {
		return accountHead;
	}

	public void setAccountHead(String accountHead) {
		this.accountHead = accountHead;
	}

	public double getDifftc() {
		return difftc;
	}

	public void setDifftc(double difftc) {
		this.difftc = difftc;
	}

	public double getNewTcamount() {
		return newTcamount;
	}

	public void setNewTcamount(double newTcamount) {
		this.newTcamount = newTcamount;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getSurchargeId() {
		return surchargeId;
	}

	public void setSurchargeId(String surchargeId) {
		this.surchargeId = surchargeId;
	}

	public double getDiff() {
		return diff;
	}

	public void setDiff(double diff) {
		this.diff = diff;
	}

	public double getOldBcamount() {
		return oldBcamount;
	}

	public void setOldBcamount(double oldBcamount) {
		this.oldBcamount = oldBcamount;
	}

	public double getNewBcamount() {
		return newBcamount;
	}

	public void setNewBcamount(double newBcamount) {
		this.newBcamount = newBcamount;
	}

	public String getProfitLoss() {
		return profitLoss;
	}

	public void setProfitLoss(String profitLoss) {
		this.profitLoss = profitLoss;
	}

	@AuditLoggable(fieldName = "creditnote_account_head", displayName = "Account Head")

	
	public String getCrdtlAccountHead() {
		return crdtlAccountHead;
	}

	public String getValidQuote() {
		return validQuote;
	}

	public void setValidQuote(String validQuote) {
		this.validQuote = validQuote;
	}

	public double getVatPerc() {
		return vatPerc;
	}

	public void setVatPerc(double vatPerc) {
		this.vatPerc = vatPerc;
	}

	public int getSeNo() {
		return seNo;
	}

	public void setSeNo(int seNo) {
		this.seNo = seNo;
	}

	public String getVatCode() {
		return vatCode;
	}

	public void setVatCode(String vatCode) {
		this.vatCode = vatCode;
	}

	public double getVatAed() {
		return vatAed;
	}

	public void setVatAed(double vatAed) {
		this.vatAed = vatAed;
	}

	public double getVatUsd() {
		return vatUsd;
	}

	public void setVatUsd(double vatUsd) {
		this.vatUsd = vatUsd;
	}

	public void setCrdtlAccountHead(String crdtlAccountHead) {
		this.crdtlAccountHead = crdtlAccountHead;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@AuditLoggable(fieldName = "sub_account_code", displayName = "Sub Account")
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

	@AuditLoggable(fieldName = "creditnote_narration", displayName = "Narration")
	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}
	
	
	public int getSlNo() {
		return slNo;
	}

	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}

	public String getApprovedSign() {
		return approvedSign;
	}
	@AuditLoggable(fieldName = "CREDITNOTE_AMOUNTUSD", displayName = "BC Amount")
	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	@AuditLoggable(fieldName = "CREDITNOTE_AMOUNT", displayName = "TC Amount")
	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	public String getVatAccount() {
		return vatAccount;
	}

	public void setVatAccount(String vatAccount) {
		this.vatAccount = vatAccount;
	}

	public String getVatType() {
		return vatType;
	}

	public void setVatType(String vatType) {
		this.vatType = vatType;
	}

	public void setApprovedSign(String approvedSign) {
		this.approvedSign = approvedSign;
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

	@AuditLoggable(fieldName = "voyage", displayName = "Voyage")
	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	@AuditLoggable(fieldName = "vessel", displayName = "Vessel")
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

	@AuditLoggable(fieldName = "sector", displayName = "Sector")
	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public String getEmployeeCode() {
		return employeeCode;
	}

	public void setEmployeeCode(String employeeCode) {
		this.employeeCode = employeeCode;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}

	public String getDepartmentCode() {
		return departmentCode;
	}

	public void setDepartmentCode(String departmentCode) {
		this.departmentCode = departmentCode;
	}

	public String getAgentCode() {
		return agentCode;
	}

	public void setAgentCode(String agentCode) {
		this.agentCode = agentCode;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public String getDesignationCode() {
		return designationCode;
	}

	public void setDesignationCode(String designationCode) {
		this.designationCode = designationCode;
	}

	public String getCostCenter() {
		return costCenter;
	}

	public void setCostCenter(String costCenter) {
		this.costCenter = costCenter;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getQuantityGO() {
		return quantityGO;
	}

	public void setQuantityGO(String quantityGO) {
		this.quantityGO = quantityGO;
	}

	public String getQuantityFO() {
		return quantityFO;
	}

	public void setQuantityFO(String quantityFO) {
		this.quantityFO = quantityFO;
	}


}
