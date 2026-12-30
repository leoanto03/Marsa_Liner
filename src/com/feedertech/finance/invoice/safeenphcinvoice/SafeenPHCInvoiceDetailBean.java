package com.feedertech.finance.invoice.safeenphcinvoice;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "phc_invoice_dtl", formCode = "F0259")
public class SafeenPHCInvoiceDetailBean {

	private boolean select;
	private String crdtlAccountHead;
	private String accountHeadName;
	private String description;
	private String subAcctCode;
	private String subAcctName;
	private String narration;
	private double bcamount;
	private double tcamount;
	private int slNo;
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

	private String surchargeCode;
	private String pol;
	private String pod;
	private String polISOCode;
	private String podISOCode;
	private String slotMsgDtlId;
	private String mloName;
	private String sailingDate;
	private String containerNumber;
	private String slotSize;
	private int stowage;
	private double weight;
	private String containerType;
	private String imcoCode;
	private String refer;
	/* Code added for PHC */

	private double conRate;
	private String conType;

	private String service;
	private String noOfCon;
	private boolean isSucess;
	private String remarks;

	@AuditLoggable(fieldName = "account_head", displayName = "Account Head")
	public String getCrdtlAccountHead() {
		return crdtlAccountHead;
	}

	public void setCrdtlAccountHead(String crdtlAccountHead) {
		this.crdtlAccountHead = crdtlAccountHead;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getSubAcctCode() {
		return subAcctCode;
	}

	public void setSubAcctCode(String subAcctCode) {
		this.subAcctCode = subAcctCode;
	}

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	@AuditLoggable(fieldName = "bc_amount", displayName = "BC Amount")
	public double getBcamount() {
		return bcamount;
	}

	public void setBcamount(double bcamount) {
		this.bcamount = bcamount;
	}

	@AuditLoggable(fieldName = "tc_amount", displayName = "TC Amount")
	public double getTcamount() {
		return tcamount;
	}

	public void setTcamount(double tcamount) {
		this.tcamount = tcamount;
	}

	public int getSlNo() {
		return slNo;
	}

	public void setSlNo(int slNo) {
		this.slNo = slNo;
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

	public String getApprovedSign() {
		return approvedSign;
	}

	public void setApprovedSign(String approvedSign) {
		this.approvedSign = approvedSign;
	}

	public double getTotalbc() {
		return totalbc;
	}

	public void setTotalbc(double totalbc) {
		this.totalbc = totalbc;
	}

	public double getTotaltc() {
		return totaltc;
	}

	public void setTotaltc(double totaltc) {
		this.totaltc = totaltc;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public String getSubAcctName() {
		return subAcctName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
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

	@AuditLoggable(fieldName = "rate", displayName = "Rate")
	public double getConRate() {
		return conRate;
	}

	public void setConRate(double conRate) {
		this.conRate = conRate;
	}

	@AuditLoggable(fieldName = "con_type", displayName = "Con.Type")
	public String getConType() {
		return conType;
	}

	public void setConType(String conType) {
		this.conType = conType;
	}

	@AuditLoggable(fieldName = "service", displayName = "Service")
	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	@AuditLoggable(fieldName = "no_of_con", displayName = "No Of Con")
	public String getNoOfCon() {
		return noOfCon;
	}

	public void setNoOfCon(String noOfCon) {
		this.noOfCon = noOfCon;
	}

	public boolean isSucess() {
		return isSucess;
	}

	public void setSucess(boolean isSucess) {
		this.isSucess = isSucess;
	}

	public String getSurchargeCode() {
		return surchargeCode;
	}

	public String getPol() {
		return pol;
	}

	public String getPod() {
		return pod;
	}

	public void setSurchargeCode(String surchargeCode) {
		this.surchargeCode = surchargeCode;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getSlotMsgDtlId() {
		return slotMsgDtlId;
	}

	public String getMloName() {
		return mloName;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public String getContainerNumber() {
		return containerNumber;
	}

	public int getStowage() {
		return stowage;
	}

	public double getWeight() {
		return weight;
	}

	public String getContainerType() {
		return containerType;
	}

	public String getImcoCode() {
		return imcoCode;
	}

	public String getRefer() {
		return refer;
	}

	public void setSlotMsgDtlId(String slotMsgDtlId) {
		this.slotMsgDtlId = slotMsgDtlId;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public void setContainerNumber(String containerNumber) {
		this.containerNumber = containerNumber;
	}

	public void setStowage(int stowage) {
		this.stowage = stowage;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	public void setImcoCode(String imcoCode) {
		this.imcoCode = imcoCode;
	}

	public void setRefer(String refer) {
		this.refer = refer;
	}

	public String getSlotSize() {
		return slotSize;
	}

	public void setSlotSize(String slotSize) {
		this.slotSize = slotSize;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getPolISOCode() {
		return polISOCode;
	}

	public String getPodISOCode() {
		return podISOCode;
	}

	public void setPolISOCode(String polISOCode) {
		this.polISOCode = polISOCode;
	}

	public void setPodISOCode(String podISOCode) {
		this.podISOCode = podISOCode;
	}

	public boolean isSelect() {
		return select;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}

	
}
