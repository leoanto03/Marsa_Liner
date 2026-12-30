package com.feedertech.finance.transaction.cashbankpayment;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationBean;

@AuditLoggableType(tableName = "Cashbank_Pay_Dtl", formCode = "F0196")
public class CashBankPaymentDetailBean {

	private String cbpdtlAccountHead;
	private String accountHeadName;
	private String cbpdtlPmtOrderNo;
	private String cbpdtlCurrencyCode;
	private double cbpdtlExgRate;
	private double cbpDtlBcAmount;
	private double cbpDtlTcAmount;
	private double cbpDtlLocalAmount;
	private String scbpDtlBcAmount;
	private String scbpDtlTcAmount;
	private String scbpDtlLocalAmount;
	private String cbpdtlSubgroupCode;
	private String subGroupAcctName;
	private String cbdtlsubAccountCode;
	private String subAccountName;
	private double localAmount;
	private List<PaymentInformationBean> cbInvoiceDtl;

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
	private String fromDate;
	private String toDate;
	private String jvType;
	private String jvTypeName;
    private String docNo;

	

	// code added for inter-company transaction


	public String getJvTypeName() {
		return jvTypeName;
	}

	public void setJvTypeName(String jvTypeName) {
		this.jvTypeName = jvTypeName;
	}

	private double tcDebitAmount;
	public String getJvType() {
		return jvType;
	}

	public void setJvType(String jvType) {
		this.jvType = jvType;
	}

	private double tcCreditAmount;
	private double bcDebitAmount;
	private double bcCreditAmount;
	private String companyName;

	private String sectorName;
	private String vesselName;
	
	private String action;
	private int siNo;

	
	public int getSiNo() {
		return siNo;
	}

	public void setSiNo(int siNo) {
		this.siNo = siNo;
	}

	@AuditLoggable(fieldName = "action", displayName = "Action")
	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@AuditLoggable(fieldName = "cbpdtlAccountHead", displayName = "Account Head")
	public String getCbpdtlAccountHead() {
		return cbpdtlAccountHead;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	@AuditLoggable(fieldName = "cbpdtlPmtOrderNo", displayName = "Payment Order No")
	public String getCbpdtlPmtOrderNo() {
		return cbpdtlPmtOrderNo;
	}

	@AuditLoggable(fieldName = "cbpdtlCurrencyCode", displayName = "Currency Code")
	public String getCbpdtlCurrencyCode() {
		return cbpdtlCurrencyCode;
	}

	@AuditLoggable(fieldName = "cbpdtlExgRate", displayName = "Exchange Rate")
	public double getCbpdtlExgRate() {
		return cbpdtlExgRate;
	}

	@AuditLoggable(fieldName = "cbpDtlBcAmount", displayName = "BC Amount")
	public double getCbpDtlBcAmount() {
		return cbpDtlBcAmount;
	}

	@AuditLoggable(fieldName = "cbpDtlTcAmount", displayName = "TC Amount")
	public double getCbpDtlTcAmount() {
		return cbpDtlTcAmount;
	}

	@AuditLoggable(fieldName = "cbpdtlSubgroupCode", displayName = "TC Amount")
	public String getCbpdtlSubgroupCode() {
		return cbpdtlSubgroupCode;
	}

	public String getSubGroupAcctName() {
		return subGroupAcctName;
	}

	public void setSubGroupAcctName(String subGroupAcctName) {
		this.subGroupAcctName = subGroupAcctName;
	}

	@AuditLoggable(fieldName = "cbdtlsubAccountCode", displayName = "Sub Account Code")
	public String getCbdtlsubAccountCode() {
		return cbdtlsubAccountCode;
	}

	public String getSubAccountName() {
		return subAccountName;
	}

	@AuditLoggable(fieldName = "voyageCode", displayName = "Voyage Code")
	public String getVoyageCode() {
		return voyageCode;
	}

	@AuditLoggable(fieldName = "vesselCode", displayName = "Vessel Code")
	public String getVesselCode() {
		return vesselCode;
	}

	@AuditLoggable(fieldName = "sectorCode", displayName = "Sector Code")
	public String getSectorCode() {
		return sectorCode;
	}

	
	public String getScbpDtlBcAmount() {
		return scbpDtlBcAmount;
	}

	public void setScbpDtlBcAmount(String scbpDtlBcAmount) {
		this.scbpDtlBcAmount = scbpDtlBcAmount;
	}

	public String getScbpDtlTcAmount() {
		return scbpDtlTcAmount;
	}

	public void setScbpDtlTcAmount(String scbpDtlTcAmount) {
		this.scbpDtlTcAmount = scbpDtlTcAmount;
	}

	public String getEmployeeCode() {
		return employeeCode;
	}

	public String getPortCode() {
		return portCode;
	}

	public String getPortSequence() {
		return portSequence;
	}

	public String getDepartmentCode() {
		return departmentCode;
	}

	public String getAgentCode() {
		return agentCode;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public String getDesignationCode() {
		return designationCode;
	}

	public String getCostCenter() {
		return costCenter;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public String getQuantityGO() {
		return quantityGO;
	}

	public String getQuantityFO() {
		return quantityFO;
	}

	public void setCbpdtlAccountHead(String cbpdtlAccountHead) {
		this.cbpdtlAccountHead = cbpdtlAccountHead;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public void setCbpdtlPmtOrderNo(String cbpdtlPmtOrderNo) {
		this.cbpdtlPmtOrderNo = cbpdtlPmtOrderNo;
	}

	public void setCbpdtlCurrencyCode(String cbpdtlCurrencyCode) {
		this.cbpdtlCurrencyCode = cbpdtlCurrencyCode;
	}

	public void setCbpdtlExgRate(double cbpdtlExgRate) {
		this.cbpdtlExgRate = cbpdtlExgRate;
	}

	public void setCbpDtlBcAmount(double cbpDtlBcAmount) {
		this.cbpDtlBcAmount = cbpDtlBcAmount;
	}

	public void setCbpDtlTcAmount(double cbpDtlTcAmount) {
		this.cbpDtlTcAmount = cbpDtlTcAmount;
	}

	public void setCbpdtlSubgroupCode(String cbpdtlSubgroupCode) {
		this.cbpdtlSubgroupCode = cbpdtlSubgroupCode;
	}

	public void setCbdtlsubAccountCode(String cbdtlsubAccountCode) {
		this.cbdtlsubAccountCode = cbdtlsubAccountCode;
	}

	public void setSubAccountName(String subAccountName) {
		this.subAccountName = subAccountName;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public void setEmployeeCode(String employeeCode) {
		this.employeeCode = employeeCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}

	public void setDepartmentCode(String departmentCode) {
		this.departmentCode = departmentCode;
	}

	public void setAgentCode(String agentCode) {
		this.agentCode = agentCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public void setDesignationCode(String designationCode) {
		this.designationCode = designationCode;
	}

	public void setCostCenter(String costCenter) {
		this.costCenter = costCenter;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public void setQuantityGO(String quantityGO) {
		this.quantityGO = quantityGO;
	}

	public void setQuantityFO(String quantityFO) {
		this.quantityFO = quantityFO;
	}

	public double getTcDebitAmount() {
		return tcDebitAmount;
	}

	public void setTcDebitAmount(double tcDebitAmount) {
		this.tcDebitAmount = tcDebitAmount;
	}

	public double getTcCreditAmount() {
		return tcCreditAmount;
	}

	public void setTcCreditAmount(double tcCreditAmount) {
		this.tcCreditAmount = tcCreditAmount;
	}

	public double getBcDebitAmount() {
		return bcDebitAmount;
	}

	public void setBcDebitAmount(double bcDebitAmount) {
		this.bcDebitAmount = bcDebitAmount;
	}

	public double getBcCreditAmount() {
		return bcCreditAmount;
	}

	public void setBcCreditAmount(double bcCreditAmount) {
		this.bcCreditAmount = bcCreditAmount;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getSectorName() {
		return sectorName;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getAssetCode() {
		return assetCode;
	}

	public void setAssetCode(String assetCode) {
		this.assetCode = assetCode;
	}

	
	private String invoicedate;
	private String currency;
	private Integer exchangerate;
	
	
	

	public String getInvoicedate() {
		return invoicedate;
	}

	public void setInvoicedate(String invoicedate) {
		this.invoicedate = invoicedate;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Integer getExchangerate() {
		return exchangerate;
	}

	public void setExchangerate(Integer exchangerate) {
		this.exchangerate = exchangerate;
	}

	public double getLocalAmount() {
		return localAmount;
	}

	public void setLocalAmount(double localAmount) {
		this.localAmount = localAmount;
	}

	public String getScbpDtlLocalAmount() {
		return scbpDtlLocalAmount;
	}

	public void setScbpDtlLocalAmount(String scbpDtlLocalAmount) {
		this.scbpDtlLocalAmount = scbpDtlLocalAmount;
	}

	public double getCbpDtlLocalAmount() {
		return cbpDtlLocalAmount;
	}

	public void setCbpDtlLocalAmount(double cbpDtlLocalAmount) {
		this.cbpDtlLocalAmount = cbpDtlLocalAmount;
	}

	public List<PaymentInformationBean> getCbInvoiceDtl() {
		return cbInvoiceDtl;
	}

	public void setCbInvoiceDtl(List<PaymentInformationBean> cbInvoiceDtl) {
		this.cbInvoiceDtl = cbInvoiceDtl;
	}

	public String getDocNo() {
		return docNo;
	}

	public void setDocNo(String docNo) {
		this.docNo = docNo;
	}
	
	
}
