package com.feedertech.finance.transaction.debitnote;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "debitnote_dtl", formCode = "F0188")
public class DebitNoteDetailBean {

	private String drdtlAccountHead;
	private String accountHeadName;
	private String subGroupCode;
	private String subGroupName;
	private String subAcctCode;
	private String subAcctName;
	private String dtlNarration;
	private double bcAmount;
	private double tcAmount;
	private int slNo;
	private String vatCode;
	private double vatAed;
	private double vatUsd;
	private double totalBCAmount;
	private double totalTCAmount;
	private double localAmount;

	
	
	
	
	private String crdtlAccountHead;
	private String narration;
	
	private double newTcamount;
	private double oldBcamount;
	private double newBcamount;
	private String surchargeId;	
	private double  difftc;
	private double diff;
	private String cntrTypen;
	
	
	
	

/*	private double vatPerc;
	private String crdtlAccountHead;
	private String description;
		
	private int seNo;
	private String approvedSign;
	// Account Attributes implementation
	private double totaltc;
	private double totalbc;	
	private String validQuote;	
	private double oldBcamount;
	private double newBcamount;
	private String profitLoss;
	private double diff;	
	private String surchargeId;	
	private String  acctName;	
	private double  difftc;
	private double newTcamount;*/
	
	
	
	
	

	// Account attribute implementation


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

	private String voyageCode;
	public String getVatCode() {
		return vatCode;
	}

	public void setVatCode(String vatCode) {
		this.vatCode = vatCode;
	}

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
	private String vatAccount;
	

	public String getVatAccount() {
		return vatAccount;
	}

	public void setVatAccount(String vatAccount) {
		this.vatAccount = vatAccount;
	}

	@AuditLoggable(fieldName = "debitnote_account_head", displayName = "Account Head")
	public String getDrdtlAccountHead() {
		return drdtlAccountHead;
	}

	public void setDrdtlAccountHead(String drdtlAccountHead) {
		this.drdtlAccountHead = drdtlAccountHead;
	}

	public String getSubAcctCode() {
		return subAcctCode;
	}

	public void setSubAcctCode(String subAcctCode) {
		this.subAcctCode = subAcctCode;
	}

	@AuditLoggable(fieldName = "debitnote_narration", displayName = "Narration")
	public String getDtlNarration() {
		return dtlNarration;
	}

	public void setDtlNarration(String dtlNarration) {
		this.dtlNarration = dtlNarration;
	}

	public int getSlNo() {
		return slNo;
	}

	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}
	@AuditLoggable(fieldName = "voyage", displayName = "Voyage")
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

	@AuditLoggable(fieldName = "sector", displayName = "Sector")
	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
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
	@AuditLoggable(fieldName = "debitnote_amount", displayName = "BC Amount")
	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}
	@AuditLoggable(fieldName = "debitnote_amountusd", displayName = "TC Amount")
	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}
	
	public String getAccountHeadName() {
		return accountHeadName;
	}

	public String getSubGroupCode() {
		return subGroupCode;
	}

	public String getSubGroupName() {
		return subGroupName;
	}

	public String getSubAcctName() {
		return subAcctName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public void setSubGroupCode(String subGroupCode) {
		this.subGroupCode = subGroupCode;
	}

	public void setSubGroupName(String subGroupName) {
		this.subGroupName = subGroupName;
	}

	public void setSubAcctName(String subAcctName) {
		this.subAcctName = subAcctName;
	}


	public String getVesselName() {
		return vesselName;
	}
	
	public String getSectorName() {
		return sectorName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public String getCrdtlAccountHead() {
		return crdtlAccountHead;
	}

	public void setCrdtlAccountHead(String crdtlAccountHead) {
		this.crdtlAccountHead = crdtlAccountHead;
	}

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	

	public double getNewTcamount() {
		return newTcamount;
	}

	public void setNewTcamount(double newTcamount) {
		this.newTcamount = newTcamount;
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

	public String getSurchargeId() {
		return surchargeId;
	}

	public void setSurchargeId(String surchargeId) {
		this.surchargeId = surchargeId;
	}

	public double getDifftc() {
		return difftc;
	}

	public void setDifftc(double difftc) {
		this.difftc = difftc;
	}

	public double getDiff() {
		return diff;
	}

	public void setDiff(double diff) {
		this.diff = diff;
	}

	public String getCntrTypen() {
		return cntrTypen;
	}

	public void setCntrTypen(String cntrTypen) {
		this.cntrTypen = cntrTypen;
	}

	public double getLocalAmount() {
		return localAmount;
	}

	public void setLocalAmount(double localAmount) {
		this.localAmount = localAmount;
	}

	

	
	
}
