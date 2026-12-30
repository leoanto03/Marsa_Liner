package com.feedertech.finance.jvoucher;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Journalvoucher_Dtl", formCode = "F0015")
public class JournalVoucherBean {

	private int slNo;
	private String accountCode;
	private String subGroupAccount;
	private String subAccountCode;
	private String id;
	private boolean tradeflag;
	private List<JournalVoucherBean> cbCBPInvoiceDtl;
	private List<JournalVoucherBean> cbCBRInvoiceDtl;
	private double invoiceAmount;
	private double paidTCAmount;
	private double paidBCAmount;
	private String invoiceNo;
	private int siNo;
	private String paymentorderno;
	private String containerTypeJV;
	private String containerno;
 	private Boolean openingBalance;
 	private String date;
 	private String mode1;
	
	
	 

	 

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getMode1() {
		return mode1;
	}

	public void setMode1(String mode1) {
		this.mode1 = mode1;
	}

	public Boolean getOpeningBalance() {
		return openingBalance;
	}

	public void setOpeningBalance(Boolean openingBalance) {
		this.openingBalance = openingBalance;
	}

	public double getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public double getPaidTCAmount() {
		return paidTCAmount;
	}

	public void setPaidTCAmount(double paidTCAmount) {
		this.paidTCAmount = paidTCAmount;
	}

	public double getPaidBCAmount() {
		return paidBCAmount;
	}

	public void setPaidBCAmount(double paidBCAmount) {
		this.paidBCAmount = paidBCAmount;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public int getSiNo() {
		return siNo;
	}

	public void setSiNo(int siNo) {
		this.siNo = siNo;
	}

	public String getPaymentorderno() {
		return paymentorderno;
	}

	public void setPaymentorderno(String paymentorderno) {
		this.paymentorderno = paymentorderno;
	}

	public String getContainerTypeJV() {
		return containerTypeJV;
	}

	public void setContainerTypeJV(String containerTypeJV) {
		this.containerTypeJV = containerTypeJV;
	}

	public String getContainerno() {
		return containerno;
	}

	public void setContainerno(String containerno) {
		this.containerno = containerno;
	}
	
	public boolean isTradeflag() {
		return tradeflag;
	}

	public void setTradeflag(boolean tradeflag) {
		this.tradeflag = tradeflag;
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

	public String getJournalNo() {
		return journalNo;
	}

	public void setJournalNo(String journalNo) {
		this.journalNo = journalNo;
	}

	private String text;
	private String journalNo;
	private String accountName;
	private String subGroupAcctName;
	private String subAccountName;
	private String createdBy;
	private String approvedby;

	private String narration;
	private String voucherDate1;
	
	private String currency;
	private double exchangeRate;
	private double tcDebitAmount;
	private double bcDebitAmount;
	private double tcCreditAmount;
	private double bcCreditAmount;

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
	private String assetCode;
	private String jvType;
	private String jvTypeName;
	private double localDebitAmount;
	private double localCreditAmount;


	public String getJvTypeName() {
		return jvTypeName;
	}

	public void setJvTypeName(String jvTypeName) {
		this.jvTypeName = jvTypeName;
	}

	// code added for inter-company transaction
	private String companyName;
	private double tcAmount;
	private double bcAmount;
	private double fromCurrency;
	private double toCurrency;
	private String vesselName;
	public String getJvType() {
		return jvType;
	}

	public void setJvType(String jvType) {
		this.jvType = jvType;
	}

	private String sectorName;
	private String refNo;
	private String voyageName;
	private String checkcc;
	


	public String getCheckcc() {
		return checkcc;
	}

	public void setCheckcc(String checkcc) {
		this.checkcc = checkcc;
	}

	public int getSlNo() {
		return slNo;
	}

	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}

	@AuditLoggable(fieldName = "accountCode", displayName = "Account Code")
	public String getAccountCode() {
		return accountCode;
	}

	public void setAccountCode(String accountCode) {
		this.accountCode = accountCode;
	}

	@AuditLoggable(fieldName = "subAccountCode", displayName = "Sub Account Code")
	public String getSubAccountCode() {
		return subAccountCode;
	}

	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
	}

	public String getAccountName() {
		return accountName;
	}

	public String getSubGroupAcctName() {
		return subGroupAcctName;
	}

	public String getSubAccountName() {
		return subAccountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public void setSubGroupAcctName(String subGroupAcctName) {
		this.subGroupAcctName = subGroupAcctName;
	}

	public void setSubAccountName(String subAccountName) {
		this.subAccountName = subAccountName;
	}

	@AuditLoggable(fieldName = "narration", displayName = "Narration")
	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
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

	@AuditLoggable(fieldName = "tcDebitAmount", displayName = "TC Debit Amount")
	public double getTcDebitAmount() {
		return tcDebitAmount;
	}

	public void setTcDebitAmount(double tcDebitAmount) {
		this.tcDebitAmount = tcDebitAmount;
	}

	@AuditLoggable(fieldName = "bcDebitAmount", displayName = "BC Debit Amount")
	public double getBcDebitAmount() {
		return bcDebitAmount;
	}

	public void setBcDebitAmount(double bcDebitAmount) {
		this.bcDebitAmount = bcDebitAmount;
	}

	@AuditLoggable(fieldName = "tcCreditAmount", displayName = "TC Credit Amount")
	public double getTcCreditAmount() {
		return tcCreditAmount;
	}
	
	public void setTcCreditAmount(double tcCreditAmount) {
		this.tcCreditAmount = tcCreditAmount;
	}

	@AuditLoggable(fieldName = "bcCreditAmount", displayName = "BC Credit Amount")
	public double getBcCreditAmount() {
		return bcCreditAmount;
	}

	public void setBcCreditAmount(double bcCreditAmount) {
		this.bcCreditAmount = bcCreditAmount;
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

	@AuditLoggable(fieldName = "companyCode", displayName = "Company Code")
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

	public String getSubGroupAccount() {
		return subGroupAccount;
	}

	public void setSubGroupAccount(String subGroupAccount) {
		this.subGroupAccount = subGroupAccount;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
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

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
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

	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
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

	/**
	 * @return the voyageName
	 */
	public String getVoyageName() {
		return voyageName;
	}

	/**
	 * @param voyageName the voyageName to set
	 */
	public void setVoyageName(String voyageName) {
		this.voyageName = voyageName;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getVoucherDate1() {
		return voucherDate1;
	}

	public void setVoucherDate1(String voucherDate1) {
		this.voucherDate1 = voucherDate1;
	}

	
	private String autoFlag;

	public String getAutoFlag() {
		return autoFlag;
	}

	public void setAutoFlag(String autoFlag) {
		this.autoFlag = autoFlag;
	}

	public String getApprovedby() {
		return approvedby;
	}

	public void setApprovedby(String approvedby) {
		this.approvedby = approvedby;
	}

	public List<JournalVoucherBean> getCbCBPInvoiceDtl() {
		return cbCBPInvoiceDtl;
	}

	public void setCbCBPInvoiceDtl(List<JournalVoucherBean> cbCBPInvoiceDtl) {
		this.cbCBPInvoiceDtl = cbCBPInvoiceDtl;
	}

	public List<JournalVoucherBean> getCbCBRInvoiceDtl() {
		return cbCBRInvoiceDtl;
	}

	public void setCbCBRInvoiceDtl(List<JournalVoucherBean> cbCBRInvoiceDtl) {
		this.cbCBRInvoiceDtl = cbCBRInvoiceDtl;
	}

	public double getLocalDebitAmount() {
		return localDebitAmount;
	}

	public void setLocalDebitAmount(double localDebitAmount) {
		this.localDebitAmount = localDebitAmount;
	}

	public double getLocalCreditAmount() {
		return localCreditAmount;
	}

	public void setLocalCreditAmount(double localCreditAmount) {
		this.localCreditAmount = localCreditAmount;
	}

	 
	
	

	/** AED for this line: what the journal screen sent, else worked out the way that screen does it. */
	public double aedDebit() {
		return toAed(localDebitAmount, tcDebitAmount, bcDebitAmount);
	}

	public double aedCredit() {
		return toAed(localCreditAmount, tcCreditAmount, bcCreditAmount);
	}

	// not getters, so they stay out of the JSON
	private double toAed(double sent, double tc, double bc) {
		if (sent != 0) {
			return sent;
		}
		if (currency != null && currency.toUpperCase().contains("AED") && tc != 0) {
			return tc;
		}
		return Math.round(bc * 3.6725 * 1000) / 1000.0;
	}
}

