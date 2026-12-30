package com.feedertech.finance.invoice.lpo;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "LPO_DTL", formCode = "F3426")

public class LpoDetailBean {

	private int siNo;
	private String accountHeadCode;
	private String shortDetail;
	private String currency;
	private String vesselName;
	private String sectorName;
	private String subGrpCode;
	private String subAccountCode;
	private String id;
	private String text;
	private double exchangeRate;
	private double bcAmount;
	private double tcAmount;

	// Account Attributes implementation
	private String voyageCode;
	private String vesselCode;
	private String sectorCode;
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
	private String companyName;
	private String assetCode;

	private String accountHeadName;
	private String subGroupName;
	private String subAccountName;
	
	
	@AuditLoggable(fieldName = "SUBGROUP_CODE", displayName = "subGrpCode")


	public String getSubGrpCode() {
		return subGrpCode;
	}

	public void setSubGrpCode(String subGrpCode) {
		this.subGrpCode = subGrpCode;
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
	
	

	public int getSiNo() {
		return siNo;
	}

	public void setSiNo(int siNo) {
		this.siNo = siNo;
	}
	
	
	@AuditLoggable(fieldName = "acct_head_code", displayName = "accountHeadCode")


	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}
	
	@AuditLoggable(fieldName = "ACCT_DETAILS", displayName = "shortDetail")


	public String getShortDetail() {
		return shortDetail;
	}

	public void setShortDetail(String shortDetail) {
		this.shortDetail = shortDetail;
	}

	@AuditLoggable(fieldName = "CURRENCY", displayName = "currency")

	
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@AuditLoggable(fieldName = "EXCHANGE_RATE", displayName = "exchangeRate")

	
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = "AMOUNT_USD", displayName = "bcAmount")

	
	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	@AuditLoggable(fieldName = "AMOUNT_LOCAL", displayName = "tcAmount")

	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	@AuditLoggable(fieldName = "VOYAGE", displayName = "voyageCode")

	
	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	@AuditLoggable(fieldName = "VESSEL", displayName = "vesselCode")

	
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	@AuditLoggable(fieldName = "SECTOR", displayName = "sectorCode")

	
	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}


	
	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}


	
	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}


	
	public String getSubAccountCode() {
		return subAccountCode;
	}

	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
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

	@AuditLoggable(fieldName = "COMPANY", displayName = "companyCode")

	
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


	
	public String getAccountHeadName() {
		return accountHeadName;
	}
	
	
	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}


	
	
	public String getSubGroupName() {
		return subGroupName;
	}

	
    public void setSubGroupName(String subGroupName) {
		this.subGroupName = subGroupName;
	}


	public String getSubAccountName() {
		return subAccountName;
	}

	
     public void setSubAccountName(String subAccountName) {
		this.subAccountName = subAccountName;
	}


	
	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}


	
	public String getAssetCode() {
		return assetCode;
	}

	public void setAssetCode(String assetCode) {
		this.assetCode = assetCode;
	}

	
}
