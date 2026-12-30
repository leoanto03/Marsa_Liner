package com.feedertech.finance.transaction.cashbankreceipt;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Cashbank_Receipt_Dtl", formCode = "F0197")
public class CashBankReceiptDetailBean {

	private int siNo;
	private String subgroupcode;
	private String subAccountCode;
	private String acctName;
	private String shortDetail;
	private String currency;
	private double exgRate;
	private double fromCurrency;
	private double toCurrency;
	private double bcamount;
	private double tcamount;
	private double localAmount;

	private String acctHeadCode;
	private String subGroupAcctName;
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
	private String jvType;
	private String vesselName;
	private String sectorName;
	private String receiptCode;
	private List<CBInvoiceAllocationBean> cbInvoiceDtl;
	// code added for inter-company transaction
	private String companyName;
	private String companyName1;
	private String docNo;

	
private Boolean isTradeDebtors;
	

	public Boolean getIsTradeDebtors() {
		return isTradeDebtors;
	}
	public void setIsTradeDebtors(Boolean isTradeDebtors) {
		this.isTradeDebtors = isTradeDebtors;
	}

	public String getJvTypeName() {
		return jvTypeName;
	}

	public void setJvTypeName(String jvTypeName) {
		this.jvTypeName = jvTypeName;
	}

	private String jvTypeName;

	public String getJvType() {
		return jvType;
	}

	public void setJvType(String jvType) {
		this.jvType = jvType;
	}

	@AuditLoggable(fieldName = "siNo", displayName = "Sl No")
	public int getSiNo() {
		return siNo;
	}

	public void setSiNo(int siNo) {
		this.siNo = siNo;
	}

	@AuditLoggable(fieldName = "subgroupcode", displayName = "Sub Group Code")
	public String getSubgroupcode() {
		return subgroupcode;
	}

	public void setSubgroupcode(String subgroupcode) {
		this.subgroupcode = subgroupcode;
	}

	public String getSubAccountCode() {
		return subAccountCode;
	}

	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
	}

	@AuditLoggable(fieldName = "acctName", displayName = "Account Name")
	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	@AuditLoggable(fieldName = "shortDetail", displayName = "Short Detail")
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

	@AuditLoggable(fieldName = "exgRate", displayName = "Exchange Rate")
	public double getExgRate() {
		return exgRate;
	}

	public void setExgRate(double exgRate) {
		this.exgRate = exgRate;
	}

	@AuditLoggable(fieldName = "bcamount", displayName = "BC Amount")
	public double getBcamount() {
		return bcamount;
	}

	public void setBcamount(double bcamount) {
		this.bcamount = bcamount;
	}

	@AuditLoggable(fieldName = "tcamount", displayName = "TC Amount")
	public double getTcamount() {
		return tcamount;
	}

	public void setTcamount(double tcamount) {
		this.tcamount = tcamount;
	}

	public String getAcctHeadCode() {
		return acctHeadCode;
	}

	public String getSubGroupAcctName() {
		return subGroupAcctName;
	}

	public String getSubAccountName() {
		return subAccountName;
	}

	public void setAcctHeadCode(String acctHeadCode) {
		this.acctHeadCode = acctHeadCode;
	}

	public void setSubGroupAcctName(String subGroupAcctName) {
		this.subGroupAcctName = subGroupAcctName;
	}

	public void setSubAccountName(String subAccountName) {
		this.subAccountName = subAccountName;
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

	@AuditLoggable(fieldName = "companyCode", displayName = "Company")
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

	public List<CBInvoiceAllocationBean> getCbInvoiceDtl() {
		return cbInvoiceDtl;
	}

	public void setCbInvoiceDtl(List<CBInvoiceAllocationBean> cbInvoiceDtl) {
		this.cbInvoiceDtl = cbInvoiceDtl;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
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

	public String getReceiptCode() {
		return receiptCode;
	}

	public void setReceiptCode(String receiptCode) {
		this.receiptCode = receiptCode;
	}

	public String getCompanyName1() {
		return companyName1;
	}

	public void setCompanyName1(String companyName1) {
		this.companyName1 = companyName1;
	}
	
	private double tcDebitAmount;
	private double bcDebitAmount;
	private double tcCreditAmount;
	private double bcCreditAmount;
	private double tcAmountForSetOff;
	private double bcAmountForSetOff;
	private String subAcctCode;
	
	private String cb_setoff_alloc_Inv;
	
	public double getTcDebitAmount() {
		return tcDebitAmount;
	}

	public void setTcDebitAmount(double tcDebitAmount) {
		this.tcDebitAmount = tcDebitAmount;
	}

	public double getBcDebitAmount() {
		return bcDebitAmount;
	}

	public void setBcDebitAmount(double bcDebitAmount) {
		this.bcDebitAmount = bcDebitAmount;
	}

	public double getTcCreditAmount() {
		return tcCreditAmount;
	}

	public void setTcCreditAmount(double tcCreditAmount) {
		this.tcCreditAmount = tcCreditAmount;
	}

	public double getBcCreditAmount() {
		return bcCreditAmount;
	}

	public void setBcCreditAmount(double bcCreditAmount) {
		this.bcCreditAmount = bcCreditAmount;
	}

	public double getTcAmountForSetOff() {
		return tcAmountForSetOff;
	}

	public void setTcAmountForSetOff(double tcAmountForSetOff) {
		this.tcAmountForSetOff = tcAmountForSetOff;
	}

	public double getBcAmountForSetOff() {
		return bcAmountForSetOff;
	}

	public void setBcAmountForSetOff(double bcAmountForSetOff) {
		this.bcAmountForSetOff = bcAmountForSetOff;
	}

	public String getSubAcctCode() {
		return subAcctCode;
	}

	public void setSubAcctCode(String subAcctCode) {
		this.subAcctCode = subAcctCode;
	}
	
	private String accountName;

	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}
	
	private double exchangeRate;

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	
	private String shortName;

	public String getShortName() {
		return shortName;
	}

	public void setShortName(String shortName) {
		this.shortName = shortName;
	}

	public String getCb_setoff_alloc_Inv() {
		return cb_setoff_alloc_Inv;
	}

	public void setCb_setoff_alloc_Inv(String cb_setoff_alloc_Inv) {
		this.cb_setoff_alloc_Inv = cb_setoff_alloc_Inv;
	}
	public double getLocalAmount() {
		return localAmount;
	}
	public void setLocalAmount(double localAmount) {
		this.localAmount = localAmount;
	}
	public String getDocNo() {
		return docNo;
	}
	public void setDocNo(String docNo) {
		this.docNo = docNo;
	}

	
}