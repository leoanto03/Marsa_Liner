package com.feedertech.finance.invoice.purchaseinvoice;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Purchase_Invoice_Dtl", formCode = "F0186")
public class PurchaseInvoiceDetailBean {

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
	private double fromCurrency;
	private double toCurrency;
	private String accountHeadName;
	private String subGroupName;
	private String subAccountName;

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
	private String companyShortName;
	private String assetCode;
	private String fromDate;
	private String toDate;
	
	private String voyageName;
	private String remarks;
	
	private String vatTaxAcctCode;
	private String vatTaxAcctName;
	private double vatTaxPercent;
	private double vatTaxExcRate;
	private double vatTaxAmount;
	private double vatTaxBcAmount;
	private boolean vatCheck;
	private boolean accountType;
	private String subaccountHeadCode;
	private String jvType;
	private String jvTypeName;
	private double localAmt;
	

	public String getJvTypeName() {
		return jvTypeName;
	}

	public void setJvTypeName(String jvTypeName) {
		this.jvTypeName = jvTypeName;
	}

	public String getJvType() {
		return jvType;
	}

	public void setJvType(String jvType) {
		this.jvType = jvType;
	}

	public boolean isAccountType() {
		return accountType;
	}

	public void setAccountType(boolean accountType) {
		this.accountType = accountType;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	@AuditLoggable(fieldName = "subGrpCode", displayName = "Sub Group Code")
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

	@AuditLoggable(fieldName = "accountHeadCode", displayName = "Account Code")
	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	@AuditLoggable(fieldName = "shortDetail", displayName = "shortDetail")
	public String getShortDetail() {
		return shortDetail;
	}

	public void setShortDetail(String shortDetail) {
		this.shortDetail = shortDetail;
	}

	@AuditLoggable(fieldName = "currency", displayName = "Currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@AuditLoggable(fieldName = "exchangeRate", displayName = "Exchange Rate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = "bcAmount", displayName = "BC Amount")
	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	@AuditLoggable(fieldName = "tcAmount", displayName = "TC Amount")
	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	@AuditLoggable(fieldName = "voyageCode", displayName = "Voyage Code")
	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	@AuditLoggable(fieldName = "vesselCode", displayName = "Vessel Code")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	
	@AuditLoggable(fieldName = "sectorCode", displayName = "Sector Code")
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

	@AuditLoggable(fieldName = "subAccountCode", displayName = "Sub Account Code")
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

	public String getSubGroupName() {
		return subGroupName;
	}

	public String getSubAccountName() {
		return subAccountName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public void setSubGroupName(String subGroupName) {
		this.subGroupName = subGroupName;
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

	public String getCompanyShortName() {
		return companyShortName;
	}

	public void setCompanyShortName(String companyShortName) {
		this.companyShortName = companyShortName;
	}

	public String getAssetCode() {
		return assetCode;
	}

	public void setAssetCode(String assetCode) {
		this.assetCode = assetCode;
	}

	public double getFromCurrency() {
		return fromCurrency;
	}

	public void setFromCurrency(double fromCurrency) {
		this.fromCurrency = fromCurrency;
	}

	public double getToCurrency() {
		return toCurrency;
	}

	public void setToCurrency(double toCurrency) {
		this.toCurrency = toCurrency;
	}

	public String getVoyageName() {
		return voyageName;
	}

	public void setVoyageName(String voyageName) {
		this.voyageName = voyageName;
	}

	public String getVatTaxAcctCode() {
		return vatTaxAcctCode;
	}

	public void setVatTaxAcctCode(String vatTaxAcctCode) {
		this.vatTaxAcctCode = vatTaxAcctCode;
	}

	public String getVatTaxAcctName() {
		return vatTaxAcctName;
	}

	public void setVatTaxAcctName(String vatTaxAcctName) {
		this.vatTaxAcctName = vatTaxAcctName;
	}

	public double getVatTaxPercent() {
		return vatTaxPercent;
	}

	public void setVatTaxPercent(double vatTaxPercent) {
		this.vatTaxPercent = vatTaxPercent;
	}

	public double getVatTaxExcRate() {
		return vatTaxExcRate;
	}

	public void setVatTaxExcRate(double vatTaxExcRate) {
		this.vatTaxExcRate = vatTaxExcRate;
	}

	public double getVatTaxAmount() {
		return vatTaxAmount;
	}

	public void setVatTaxAmount(double vatTaxAmount) {
		this.vatTaxAmount = vatTaxAmount;
	}
	
	public double getVatTaxBcAmount() {
		return vatTaxBcAmount;
	}

	public void setVatTaxBcAmount(double vatTaxBcAmount) {
		this.vatTaxBcAmount = vatTaxBcAmount;
	}

	public boolean isVatCheck() {
		return vatCheck;
	}

	public void setVatCheck(boolean vatCheck) {
		this.vatCheck = vatCheck;
	}

	public String getSubaccountHeadCode() {
		return subaccountHeadCode;
	}

	public void setSubaccountHeadCode(String subaccountHeadCode) {
		this.subaccountHeadCode = subaccountHeadCode;
	}

	public double getLocalAmt() {
		return localAmt;
	}

	public void setLocalAmt(double localAmt) {
		this.localAmt = localAmt;
	}
	
}
