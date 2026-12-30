package com.feedertech.finance.invoice.generalInvoice;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "generalinvoice_dtl", formCode = "F0191")
public class GeneralInvoiceDetailBean {

	private String accountHead;
	private String subAccountCode;
	private String narration;
	private String narrationgl;
	private String QuotationNumber;
	private String MloName;
	private String CurrencyName;
	private String ExchangeRate;
	private String invoiceDt;
	private String Particulars;
	private String description;
	private String amount;
	private double usdAmt;
	private double localAmount;


	public String getInvoiceDt() {
		return invoiceDt;
	}

	public void setInvoiceDt(String invoiceDt) {
		this.invoiceDt = invoiceDt;
	}

	public String getParticulars() {
		return Particulars;
	}

	public void setParticulars(String particulars) {
		Particulars = particulars;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public double getUsdAmt() {
		return usdAmt;
	}

	public void setUsdAmt(double usdAmt) {
		this.usdAmt = usdAmt;
	}

	private double bcAmount;
	private double tcAmount;
	private int slNo;

	// Account Attributes implementation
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

	private String subGroupCode;
	private String subGroupName;
	private String accountHeadName;
	private String subAccountName;

	private String pol;
	private String pod;
	private String containerNo;
	private String stackSizeType;
	private double totalWeight;
	private String imco;
	private double fromCurrency;
	private double toCurrency;
	private String exvoyage;
	private double vattcamount;
	private double vatbcamount;
	private String vattype;
	
	
	private String vatAccount;
	private double vatTcAmount;
	private double vatBcAmount;
 	private String vatType;
	private String vatPerc;
	
	
	
	
	@AuditLoggable(fieldName = "VAT Account", displayName = "VAT Account")
	public String getVatAccount() {
		return vatAccount;
	}

	public void setVatAccount(String vatAccount) {
		this.vatAccount = vatAccount;
	}
	@AuditLoggable(fieldName = "VAT Tc Amount", displayName = "VAT Tc Amount")
	public double getVatTcAmount() {
		return vatTcAmount;
	}

	public void setVatTcAmount(double vatTcAmount) {
		this.vatTcAmount = vatTcAmount;
	}
	@AuditLoggable(fieldName = "VAT Bc Amount", displayName = "VAT Bc Amount")
	public double getVatBcAmount() {
		return vatBcAmount;
	}

	public void setVatBcAmount(double vatBcAmount) {
		this.vatBcAmount = vatBcAmount;
	}
	@AuditLoggable(fieldName = "VAT Type", displayName = "VAT Type")

	public String getVatType() {
		return vatType;
	}

	public void setVatType(String vatType) {
		this.vatType = vatType;
	}
	@AuditLoggable(fieldName = "VAT perc", displayName = "VAT perc")

	public String getVatPerc() {
		return vatPerc;
	}

	public void setVatPerc(String vatPerc) {
		this.vatPerc = vatPerc;
	}

	@AuditLoggable(fieldName = "invoice_dt", displayName = "Sub Account Code")
	public String getSubAccountCode() {
		return subAccountCode;
	}

	@AuditLoggable(fieldName = "sub_account_code", displayName = "Account Head")
	public String getAccountHead() {
		return accountHead;
	}

	@AuditLoggable(fieldName = "description", displayName = "Narration")
	public String getNarration() {
		return narration;
	}

	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
	}

	public void setAccountHead(String accountHead) {
		this.accountHead = accountHead;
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

	@AuditLoggable(fieldName = "bc_amount", displayName = "BC Amount")
	public double getBcAmount() {
		return bcAmount;
	}

	@AuditLoggable(fieldName = "tc_amount", displayName = "TC Amount")
	public double getTcAmount() {
		return tcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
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

	@AuditLoggable(fieldName = "Sector", displayName = "Sector")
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

	public String getSubGroupCode() {
		return subGroupCode;
	}

	public String getSubGroupName() {
		return subGroupName;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public String getSubAccountName() {
		return subAccountName;
	}

	public void setSubGroupCode(String subGroupCode) {
		this.subGroupCode = subGroupCode;
	}

	public void setSubGroupName(String subGroupName) {
		this.subGroupName = subGroupName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public void setSubAccountName(String subAccountName) {
		this.subAccountName = subAccountName;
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

	public String getContainerNo() {
		return containerNo;
	}

	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}

	public String getStackSizeType() {
		return stackSizeType;
	}

	public void setStackSizeType(String stackSizeType) {
		this.stackSizeType = stackSizeType;
	}

	public double getTotalWeight() {
		return totalWeight;
	}

	public void setTotalWeight(double totalWeight) {
		this.totalWeight = totalWeight;
	}

	public String getImco() {
		return imco;
	}

	public void setImco(String imco) {
		this.imco = imco;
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

	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	public double getVattcamount() {
		return vattcamount;
	}

	public void setVattcamount(double vattcamount) {
		this.vattcamount = vattcamount;
	}

	public double getVatbcamount() {
		return vatbcamount;
	}

	public void setVatbcamount(double vatbcamount) {
		this.vatbcamount = vatbcamount;
	}

	public String getVattype() {
		return vattype;
	}

	public void setVattype(String vattype) {
		this.vattype = vattype;
	}

	public String getNarrationgl() {
		return narrationgl;
	}

	public void setNarrationgl(String narrationgl) {
		this.narrationgl = narrationgl;
	}

	public String getQuotationNumber() {
		return QuotationNumber;
	}

	public void setQuotationNumber(String quotationNumber) {
		QuotationNumber = quotationNumber;
	}

	public String getMloName() {
		return MloName;
	}

	public void setMloName(String mloName) {
		MloName = mloName;
	}

	public String getCurrencyName() {
		return CurrencyName;
	}

	public void setCurrencyName(String currencyName) {
		CurrencyName = currencyName;
	}

	public String getExchangeRate() {
		return ExchangeRate;
	}

	public void setExchangeRate(String exchangeRate) {
		ExchangeRate = exchangeRate;
	}

	public double getLocalAmount() {
		return localAmount;
	}

	public void setLocalAmount(double localAmount) {
		this.localAmount = localAmount;
	}

	
}
