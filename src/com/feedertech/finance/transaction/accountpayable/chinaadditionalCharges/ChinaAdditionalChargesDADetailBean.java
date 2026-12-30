package com.feedertech.finance.transaction.accountpayable.chinaadditionalCharges;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "disbursement_accounting_dtl", formCode = "F0170")
public class ChinaAdditionalChargesDADetailBean {

	private String expenseType;
	private String expenseDesc;
	private String expense;
	private String acctType;
	private String invoiceNo;
	private String refId;
	private int siNo;
	private int dtlSeqId;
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
private boolean select;
	private String accountHeadName;
	private String subGroupName;
	private String subAccountName;
	private double  mty_imports_rate;
	private double  mty_exports_rate;
	private double  laden_imports_rate;
	private double  laden_exports_rate;
	private double  mty_imports_rate40;
	private double  mty_exports_rate40;
	private double  laden_imports_rate40;
	private double  mty_imports;
	private double  mty_exports;
	private double  laden_imports;
	private double  laden_exports;
	private double  total_mty_imports;
	private double  total_mty_exports;
	private double  total_laden_imports;
	private double  total_laden_exports;
	private double boxcommission;
	private double  laden_exports_rate20;
	private double  laden_exports_rate40;
	private double  laden_exports20;
	private double  laden_exports40;
	private double  total_laden_exports20;
	private double  total_laden_exports40;
	private double  mty_import20;
	private double  mty_import40;
	private double  mty_export20;
	private double  mty_export40;
	private double  laden_import20;
	private double  laden_import40;
	private double  total_mty_import20;
	private double  total_mty_import40;
	private double  total_mty_export20;
	private double  total_mty_export40;
	private double  total_laden_import20;
	private double  total_laden_import40;
	
	private String import_empty_basics_payment;
	private String export_empty_basics_payment;
	private String import_laden_basics_payment;
	private String export_laden_basics_payment;
	
	private String description;
	private Double additionalCharge;
	private String costType;
	private String voyageNo;
	

	  private Integer m20 ;
	  private Integer m40 ;
	  private Integer m45 ;
	  private Integer d20 ;
	 private Integer d40 ;
	 private Integer d45 ;
	 private Integer r20 ;
	 private Integer r40 ;
	 private Integer oog20 ;
	 private Integer oog40 ;
	 private Integer imco20 ;
	 private Integer imco40 ;
	 private Integer flexi20 ;
	 private Integer flexi40 ;
	 private Integer di20 ;
	 private Integer di40 ;
	 
		private Integer m20D;
		  private Integer m40D;
		  private Integer m45D;
		  private Integer d20D;
		 private Integer d40D;
		 private Integer d45D;
		 private Integer r20D;
		 private Integer r40D;
		 private Integer oog20D;
		 private Integer oog40D;
		 private Integer imco20D;
		 private Integer imco40D;
		 private Integer flexi20D;
		 private Integer flexi40D;
		 private Integer di20D;
		 private Integer di40D;

	

	
	//tally,stevedore,lashing,agencycrc breakup

	private double m20R; 
	private double m40R; 
	private double m45R; 
	private double d20R; 
	private double d40R; 
	private double d45R; 
	private double r20R; 
	private double r40R; 
	private double oog20R; 
	private double oog40R; 
	private double imco_20R; 
	private double imco_40R; 
	private double flexi_20R; 
	private double flexi_40R;
	private double di20R; 
	private double di40R;
	
	private double m20C; 
	private double m40C; 
	private double m45C; 
	private double d20C; 
	private double d40C; 
	private double d45C; 
	private double r20C; 
	private double r40C; 
	private double oog20C; 
	private double oog40C; 
	private double imco_20C; 
	private double imco_40C; 
	private double flexi_20C; 
	private double flexi_40C;
	private double di20C; 
	private double di40C;
	
	private double m20A; 
	private double m40A; 
	private double m45A; 
	private double d20A; 
	private double d40A; 
	private double d45A; 
	private double r20A; 
	private double r40A; 
	private double oog20A; 
	private double oog40A; 
	private double imco_20A; 
	private double imco_40A; 
	private double flexi_20A; 
	private double flexi_40A;
	private double di20A; 
	private double di40A;
	
	private double m20RD; 
	private double m40RD; 
	private double m45RD; 
	private double d20RD; 
	private double d40RD; 
	private double d45RD; 
	private double r20RD; 
	private double r40RD; 
	private double oog20RD; 
	private double oog40RD; 
	private double imco_20RD; 
	private double imco_40RD; 
	private double flexi_20RD; 
	private double flexi_40RD;
	private double di20RD; 
	private double di40RD;
	
	private double m20CD; 
	private double m40CD; 
	private double m45CD; 
	private double d20CD; 
	private double d40CD; 
	private double d45CD; 
	private double r20CD; 
	private double r40CD; 
	private double oog20CD; 
	private double oog40CD; 
	private double imco_20CD; 
	private double imco_40CD; 
	private double flexi_20CD; 
	private double flexi_40CD;
	private double di20CD; 
	private double di40CD;
	
	private double m20AD;
	private double m40AD;
	private double m45AD;
	private double d20AD;
	private double d40AD;
	private double d45AD;
	private double r20AD;
	private double r40AD;
	private double oog20AD;
	private double oog40AD;
	private double imco_20AD;
	private double imco_40AD;
	private double flexi_20AD;
	private double flexi_40AD;
	private double di20AD;
	private double di40AD;
	
	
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
	
	private Double serviceTax;
	private Double swachhBharatTax;
	private Double krishiKalyanTax;
	private Double tcTax;
	private Double bcTax;
	private Double iGST;
	private Double sGST;
	private Double cGST;
	private Boolean isInterState = null;
	
	
	private Double actualbcAmount;
	private Double actualtcAmount;
	
	
	
	
	private String chkIndTax;
	private String status;
	
	private String expenseTypeOpr;
	private String expenseDescOpr;
	private String expenseOpr;
	private String acctTypeOpr;
	private String invoiceNoOpr;
	private String refIdOpr;
	private int siNoOpr;
	private int dtlSeqIdOpr;
	private String accountHeadCodeOpr;
	private String shortDetailOpr;
	private String currencyOpr;
	private String vesselNameOpr;
	private String sectorNameOpr;
	private String subGrpCodeOpr;
	private String subAccountCodeOpr;
	
	private double exchangeRateOpr;
	private double bcAmountOpr;
	private double tcAmountOpr;

	private String accountHeadNameOpr;
	private String subGroupNameOpr;
	private String subAccountNameOpr;

	// Account Attributes implementation
	private String voyageCodeOpr;
	private String vesselCodeOpr;
	private String sectorCodeOpr;
	private String employeeCodeOpr;
	private String portCodeOpr;
	private String portSequenceOpr;
	private String departmentCodeOpr;
	private String agentCodeOpr;
	private String countryCodeOpr;
	private String customerCodeOpr;
	private String supplierCodeOpr;
	private String designationCodeOpr;
	private String costCenterOpr;
	private String companyCodeOpr;
	private String quantityGOOpr;
	private String quantityFOOpr;
	private String remarks;
	private String remarksOpr;
	
	
	
	private Double serviceTaxOpr;
	private Double swachhBharatTaxOpr;
	private Double krishiKalyanTaxOpr;
	private Double tcTaxOpr;
	private Double bcTaxOpr;
	private Double iGSTOpr;
	private Double sGSTOpr;
	private Double cGSTOpr;
	private Boolean isInterStateOpr = null;
	private boolean rowDisabled;
	
	private Double actualbcAmountOpr;
	private Double actualtcAmountOpr;
	
	
	
	
	private String chkIndTaxOpr;
	private String statusOpr;
	private String portseq;

	private boolean checkExist;

	
	public boolean isCheckExist() {
		return checkExist;
	}

	public void setCheckExist(boolean checkExist) {
		this.checkExist = checkExist;
	}

	public String getPortseq() {
		return portseq;
	}

	public void setPortseq(String portseq) {
		this.portseq = portseq;
	}

	public String getChkIndTax() {
		return chkIndTax;
	}

	public void setChkIndTax(String chkIndTax) {
		this.chkIndTax = chkIndTax;
	}

	@AuditLoggable(fieldName = "type_of_expense", displayName = "Expense Type")
	public String getExpenseType() {
		return expenseType;
	}

	public void setExpenseType(String expenseType) {
		this.expenseType = expenseType;
	}

	public String getAcctType() {
		return acctType;
	}

	public void setAcctType(String acctType) {
		this.acctType = acctType;
	}

	@AuditLoggable(fieldName = "inv_no", displayName = "Invoice No")
	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	@AuditLoggable(fieldName = "ref_id", displayName = "Ref.Id")
	public String getRefId() {
		return refId;
	}

	public void setRefId(String refId) {
		this.refId = refId;
	}

	public int getSiNo() {
		return siNo;
	}

	public void setSiNo(int siNo) {
		this.siNo = siNo;
	}

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	public String getShortDetail() {
		return shortDetail;
	}

	public void setShortDetail(String shortDetail) {
		this.shortDetail = shortDetail;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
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

	public String getSubGrpCode() {
		return subGrpCode;
	}

	public void setSubGrpCode(String subGrpCode) {
		this.subGrpCode = subGrpCode;
	}

	public String getSubAccountCode() {
		return subAccountCode;
	}

	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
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

	@AuditLoggable(fieldName = "exchange_rate", displayName = "Exchange Rate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = "amount_usd", displayName = "BC Amount")
	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	@AuditLoggable(fieldName = "amount_local", displayName = "TC Amount")
	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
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

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	@AuditLoggable(fieldName = "expense_code", displayName = "Expense")
	public String getExpense() {
		return expense;
	}

	public void setExpense(String expense) {
		this.expense = expense;
	}

	public String getExpenseDesc() {
		return expenseDesc;
	}

	public void setExpenseDesc(String expenseDesc) {
		this.expenseDesc = expenseDesc;
	}

	public int getDtlSeqId() {
		return dtlSeqId;
	}

	public void setDtlSeqId(int dtlSeqId) {
		this.dtlSeqId = dtlSeqId;
	}

	public Double getServiceTax() {
		return serviceTax;
	}

	public void setServiceTax(Double serviceTax) {
		this.serviceTax = serviceTax;
	}

	public Double getSwachhBharatTax() {
		return swachhBharatTax;
	}

	public void setSwachhBharatTax(Double swachhBharatTax) {
		this.swachhBharatTax = swachhBharatTax;
	}

	public Double getKrishiKalyanTax() {
		return krishiKalyanTax;
	}

	public void setKrishiKalyanTax(Double krishiKalyanTax) {
		this.krishiKalyanTax = krishiKalyanTax;
	}

	public Double getTcTax() {
		return tcTax;
	}

	public void setTcTax(Double tcTax) {
		this.tcTax = tcTax;
	}

	public Double getBcTax() {
		return bcTax;
	}

	public void setBcTax(Double bcTax) {
		this.bcTax = bcTax;
	}

	public Double getiGST() {
		return iGST;
	}

	public void setiGST(Double iGST) {
		this.iGST = iGST;
	}

	public Double getsGST() {
		return sGST;
	}

	public void setsGST(Double sGST) {
		this.sGST = sGST;
	}

	public Double getcGST() {
		return cGST;
	}

	public void setcGST(Double cGST) {
		this.cGST = cGST;
	}

	public Boolean getIsInterState() {
		return isInterState;
	}

	public void setIsInterState(Boolean isInterState) {
		this.isInterState = isInterState;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Double getActualbcAmount() {
		return actualbcAmount;
	}

	public void setActualbcAmount(Double actualbcAmount) {
		this.actualbcAmount = actualbcAmount;
	}

	public Double getActualtcAmount() {
		return actualtcAmount;
	}

	public void setActualtcAmount(Double actualtcAmount) {
		this.actualtcAmount = actualtcAmount;
	}

	public String getExpenseTypeOpr() {
		return expenseTypeOpr;
	}

	public void setExpenseTypeOpr(String expenseTypeOpr) {
		this.expenseTypeOpr = expenseTypeOpr;
	}

	public String getExpenseDescOpr() {
		return expenseDescOpr;
	}

	public void setExpenseDescOpr(String expenseDescOpr) {
		this.expenseDescOpr = expenseDescOpr;
	}

	public String getExpenseOpr() {
		return expenseOpr;
	}

	public void setExpenseOpr(String expenseOpr) {
		this.expenseOpr = expenseOpr;
	}

	public String getAcctTypeOpr() {
		return acctTypeOpr;
	}

	public void setAcctTypeOpr(String acctTypeOpr) {
		this.acctTypeOpr = acctTypeOpr;
	}

	public String getInvoiceNoOpr() {
		return invoiceNoOpr;
	}

	public void setInvoiceNoOpr(String invoiceNoOpr) {
		this.invoiceNoOpr = invoiceNoOpr;
	}

	public String getRefIdOpr() {
		return refIdOpr;
	}

	public void setRefIdOpr(String refIdOpr) {
		this.refIdOpr = refIdOpr;
	}

	public int getSiNoOpr() {
		return siNoOpr;
	}

	public void setSiNoOpr(int siNoOpr) {
		this.siNoOpr = siNoOpr;
	}

	public int getDtlSeqIdOpr() {
		return dtlSeqIdOpr;
	}

	public void setDtlSeqIdOpr(int dtlSeqIdOpr) {
		this.dtlSeqIdOpr = dtlSeqIdOpr;
	}

	public String getAccountHeadCodeOpr() {
		return accountHeadCodeOpr;
	}

	public void setAccountHeadCodeOpr(String accountHeadCodeOpr) {
		this.accountHeadCodeOpr = accountHeadCodeOpr;
	}

	public String getShortDetailOpr() {
		return shortDetailOpr;
	}

	public void setShortDetailOpr(String shortDetailOpr) {
		this.shortDetailOpr = shortDetailOpr;
	}

	public String getCurrencyOpr() {
		return currencyOpr;
	}

	public void setCurrencyOpr(String currencyOpr) {
		this.currencyOpr = currencyOpr;
	}

	public String getVesselNameOpr() {
		return vesselNameOpr;
	}

	public void setVesselNameOpr(String vesselNameOpr) {
		this.vesselNameOpr = vesselNameOpr;
	}

	public String getSectorNameOpr() {
		return sectorNameOpr;
	}

	public void setSectorNameOpr(String sectorNameOpr) {
		this.sectorNameOpr = sectorNameOpr;
	}

	public String getSubGrpCodeOpr() {
		return subGrpCodeOpr;
	}

	public void setSubGrpCodeOpr(String subGrpCodeOpr) {
		this.subGrpCodeOpr = subGrpCodeOpr;
	}

	public String getSubAccountCodeOpr() {
		return subAccountCodeOpr;
	}

	public void setSubAccountCodeOpr(String subAccountCodeOpr) {
		this.subAccountCodeOpr = subAccountCodeOpr;
	}

	public double getExchangeRateOpr() {
		return exchangeRateOpr;
	}

	public void setExchangeRateOpr(double exchangeRateOpr) {
		this.exchangeRateOpr = exchangeRateOpr;
	}

	public double getBcAmountOpr() {
		return bcAmountOpr;
	}

	public void setBcAmountOpr(double bcAmountOpr) {
		this.bcAmountOpr = bcAmountOpr;
	}

	public double getTcAmountOpr() {
		return tcAmountOpr;
	}

	public void setTcAmountOpr(double tcAmountOpr) {
		this.tcAmountOpr = tcAmountOpr;
	}

	public String getAccountHeadNameOpr() {
		return accountHeadNameOpr;
	}

	public void setAccountHeadNameOpr(String accountHeadNameOpr) {
		this.accountHeadNameOpr = accountHeadNameOpr;
	}

	public String getSubGroupNameOpr() {
		return subGroupNameOpr;
	}

	public void setSubGroupNameOpr(String subGroupNameOpr) {
		this.subGroupNameOpr = subGroupNameOpr;
	}

	public String getSubAccountNameOpr() {
		return subAccountNameOpr;
	}

	public void setSubAccountNameOpr(String subAccountNameOpr) {
		this.subAccountNameOpr = subAccountNameOpr;
	}

	public String getVoyageCodeOpr() {
		return voyageCodeOpr;
	}

	public void setVoyageCodeOpr(String voyageCodeOpr) {
		this.voyageCodeOpr = voyageCodeOpr;
	}

	public String getVesselCodeOpr() {
		return vesselCodeOpr;
	}

	public void setVesselCodeOpr(String vesselCodeOpr) {
		this.vesselCodeOpr = vesselCodeOpr;
	}

	public String getSectorCodeOpr() {
		return sectorCodeOpr;
	}

	public void setSectorCodeOpr(String sectorCodeOpr) {
		this.sectorCodeOpr = sectorCodeOpr;
	}

	public String getEmployeeCodeOpr() {
		return employeeCodeOpr;
	}

	public void setEmployeeCodeOpr(String employeeCodeOpr) {
		this.employeeCodeOpr = employeeCodeOpr;
	}

	public String getPortCodeOpr() {
		return portCodeOpr;
	}

	public void setPortCodeOpr(String portCodeOpr) {
		this.portCodeOpr = portCodeOpr;
	}

	public String getPortSequenceOpr() {
		return portSequenceOpr;
	}

	public void setPortSequenceOpr(String portSequenceOpr) {
		this.portSequenceOpr = portSequenceOpr;
	}

	public String getDepartmentCodeOpr() {
		return departmentCodeOpr;
	}

	public void setDepartmentCodeOpr(String departmentCodeOpr) {
		this.departmentCodeOpr = departmentCodeOpr;
	}

	public String getAgentCodeOpr() {
		return agentCodeOpr;
	}

	public void setAgentCodeOpr(String agentCodeOpr) {
		this.agentCodeOpr = agentCodeOpr;
	}

	public String getCountryCodeOpr() {
		return countryCodeOpr;
	}

	public void setCountryCodeOpr(String countryCodeOpr) {
		this.countryCodeOpr = countryCodeOpr;
	}

	public String getCustomerCodeOpr() {
		return customerCodeOpr;
	}

	public void setCustomerCodeOpr(String customerCodeOpr) {
		this.customerCodeOpr = customerCodeOpr;
	}

	public String getSupplierCodeOpr() {
		return supplierCodeOpr;
	}

	public void setSupplierCodeOpr(String supplierCodeOpr) {
		this.supplierCodeOpr = supplierCodeOpr;
	}

	public String getDesignationCodeOpr() {
		return designationCodeOpr;
	}

	public void setDesignationCodeOpr(String designationCodeOpr) {
		this.designationCodeOpr = designationCodeOpr;
	}

	public String getCostCenterOpr() {
		return costCenterOpr;
	}

	public void setCostCenterOpr(String costCenterOpr) {
		this.costCenterOpr = costCenterOpr;
	}

	public String getCompanyCodeOpr() {
		return companyCodeOpr;
	}

	public void setCompanyCodeOpr(String companyCodeOpr) {
		this.companyCodeOpr = companyCodeOpr;
	}

	public String getQuantityGOOpr() {
		return quantityGOOpr;
	}

	public void setQuantityGOOpr(String quantityGOOpr) {
		this.quantityGOOpr = quantityGOOpr;
	}

	public String getQuantityFOOpr() {
		return quantityFOOpr;
	}

	public void setQuantityFOOpr(String quantityFOOpr) {
		this.quantityFOOpr = quantityFOOpr;
	}

	public Double getServiceTaxOpr() {
		return serviceTaxOpr;
	}

	public void setServiceTaxOpr(Double serviceTaxOpr) {
		this.serviceTaxOpr = serviceTaxOpr;
	}

	public Double getSwachhBharatTaxOpr() {
		return swachhBharatTaxOpr;
	}

	public void setSwachhBharatTaxOpr(Double swachhBharatTaxOpr) {
		this.swachhBharatTaxOpr = swachhBharatTaxOpr;
	}

	public Double getKrishiKalyanTaxOpr() {
		return krishiKalyanTaxOpr;
	}

	public void setKrishiKalyanTaxOpr(Double krishiKalyanTaxOpr) {
		this.krishiKalyanTaxOpr = krishiKalyanTaxOpr;
	}

	public Double getTcTaxOpr() {
		return tcTaxOpr;
	}

	public void setTcTaxOpr(Double tcTaxOpr) {
		this.tcTaxOpr = tcTaxOpr;
	}

	public Double getBcTaxOpr() {
		return bcTaxOpr;
	}

	public void setBcTaxOpr(Double bcTaxOpr) {
		this.bcTaxOpr = bcTaxOpr;
	}

	public Double getiGSTOpr() {
		return iGSTOpr;
	}

	public void setiGSTOpr(Double iGSTOpr) {
		this.iGSTOpr = iGSTOpr;
	}

	public Double getsGSTOpr() {
		return sGSTOpr;
	}

	public void setsGSTOpr(Double sGSTOpr) {
		this.sGSTOpr = sGSTOpr;
	}

	public Double getcGSTOpr() {
		return cGSTOpr;
	}

	public void setcGSTOpr(Double cGSTOpr) {
		this.cGSTOpr = cGSTOpr;
	}

	public Boolean getIsInterStateOpr() {
		return isInterStateOpr;
	}

	public void setIsInterStateOpr(Boolean isInterStateOpr) {
		this.isInterStateOpr = isInterStateOpr;
	}

	public Double getActualbcAmountOpr() {
		return actualbcAmountOpr;
	}

	public void setActualbcAmountOpr(Double actualbcAmountOpr) {
		this.actualbcAmountOpr = actualbcAmountOpr;
	}

	public Double getActualtcAmountOpr() {
		return actualtcAmountOpr;
	}

	public void setActualtcAmountOpr(Double actualtcAmountOpr) {
		this.actualtcAmountOpr = actualtcAmountOpr;
	}

	public String getChkIndTaxOpr() {
		return chkIndTaxOpr;
	}

	public void setChkIndTaxOpr(String chkIndTaxOpr) {
		this.chkIndTaxOpr = chkIndTaxOpr;
	}

	public String getStatusOpr() {
		return statusOpr;
	}

	public void setStatusOpr(String statusOpr) {
		this.statusOpr = statusOpr;
	}

	public boolean isSelect() {
		return select;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}

	public double getMty_imports_rate() {
		return mty_imports_rate;
	}

	public void setMty_imports_rate(double mty_imports_rate) {
		this.mty_imports_rate = mty_imports_rate;
	}

	public double getMty_exports_rate() {
		return mty_exports_rate;
	}

	public void setMty_exports_rate(double mty_exports_rate) {
		this.mty_exports_rate = mty_exports_rate;
	}

	public double getLaden_imports_rate() {
		return laden_imports_rate;
	}

	public void setLaden_imports_rate(double laden_imports_rate) {
		this.laden_imports_rate = laden_imports_rate;
	}

	public double getLaden_exports_rate() {
		return laden_exports_rate;
	}

	public void setLaden_exports_rate(double laden_exports_rate) {
		this.laden_exports_rate = laden_exports_rate;
	}

	public double getMty_imports() {
		return mty_imports;
	}

	public void setMty_imports(double mty_imports) {
		this.mty_imports = mty_imports;
	}

	public double getMty_exports() {
		return mty_exports;
	}

	public void setMty_exports(double mty_exports) {
		this.mty_exports = mty_exports;
	}

	public double getLaden_imports() {
		return laden_imports;
	}

	public void setLaden_imports(double laden_imports) {
		this.laden_imports = laden_imports;
	}

	public double getLaden_exports() {
		return laden_exports;
	}

	public void setLaden_exports(double laden_exports) {
		this.laden_exports = laden_exports;
	}

	public double getTotal_mty_imports() {
		return total_mty_imports;
	}

	public void setTotal_mty_imports(double total_mty_imports) {
		this.total_mty_imports = total_mty_imports;
	}

	public double getTotal_mty_exports() {
		return total_mty_exports;
	}

	public void setTotal_mty_exports(double total_mty_exports) {
		this.total_mty_exports = total_mty_exports;
	}

	public double getTotal_laden_imports() {
		return total_laden_imports;
	}

	public void setTotal_laden_imports(double total_laden_imports) {
		this.total_laden_imports = total_laden_imports;
	}

	public double getTotal_laden_exports() {
		return total_laden_exports;
	}

	public void setTotal_laden_exports(double total_laden_exports) {
		this.total_laden_exports = total_laden_exports;
	}

	public double getBoxcommission() {
		return boxcommission;
	}

	public void setBoxcommission(double boxcommission) {
		this.boxcommission = boxcommission;
	}

	public boolean isRowDisabled() {
		return rowDisabled;
	}

	public void setRowDisabled(boolean rowDisabled) {
		this.rowDisabled = rowDisabled;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getRemarksOpr() {
		return remarksOpr;
	}

	public void setRemarksOpr(String remarksOpr) {
		this.remarksOpr = remarksOpr;
	}

	public double getLaden_exports_rate20() {
		return laden_exports_rate20;
	}

	public void setLaden_exports_rate20(double laden_exports_rate20) {
		this.laden_exports_rate20 = laden_exports_rate20;
	}

	public double getLaden_exports_rate40() {
		return laden_exports_rate40;
	}

	public void setLaden_exports_rate40(double laden_exports_rate40) {
		this.laden_exports_rate40 = laden_exports_rate40;
	}

	public double getLaden_exports20() {
		return laden_exports20;
	}

	public void setLaden_exports20(double laden_exports20) {
		this.laden_exports20 = laden_exports20;
	}

	public double getLaden_exports40() {
		return laden_exports40;
	}

	public void setLaden_exports40(double laden_exports40) {
		this.laden_exports40 = laden_exports40;
	}

	public double getTotal_laden_exports20() {
		return total_laden_exports20;
	}

	public void setTotal_laden_exports20(double total_laden_exports20) {
		this.total_laden_exports20 = total_laden_exports20;
	}

	public double getTotal_laden_exports40() {
		return total_laden_exports40;
	}

	public void setTotal_laden_exports40(double total_laden_exports40) {
		this.total_laden_exports40 = total_laden_exports40;
	}

	public double getMty_import20() {
		return mty_import20;
	}

	public void setMty_import20(double mty_import20) {
		this.mty_import20 = mty_import20;
	}

	public double getMty_import40() {
		return mty_import40;
	}

	public void setMty_import40(double mty_import40) {
		this.mty_import40 = mty_import40;
	}

	public double getMty_export20() {
		return mty_export20;
	}

	public void setMty_export20(double mty_export20) {
		this.mty_export20 = mty_export20;
	}

	public double getMty_export40() {
		return mty_export40;
	}

	public void setMty_export40(double mty_export40) {
		this.mty_export40 = mty_export40;
	}

	public double getLaden_import20() {
		return laden_import20;
	}

	public void setLaden_import20(double laden_import20) {
		this.laden_import20 = laden_import20;
	}

	public double getLaden_import40() {
		return laden_import40;
	}

	public void setLaden_import40(double laden_import40) {
		this.laden_import40 = laden_import40;
	}

	public double getTotal_mty_import20() {
		return total_mty_import20;
	}

	public void setTotal_mty_import20(double total_mty_import20) {
		this.total_mty_import20 = total_mty_import20;
	}

	public double getTotal_mty_import40() {
		return total_mty_import40;
	}

	public void setTotal_mty_import40(double total_mty_import40) {
		this.total_mty_import40 = total_mty_import40;
	}

	public double getTotal_mty_export20() {
		return total_mty_export20;
	}

	public void setTotal_mty_export20(double total_mty_export20) {
		this.total_mty_export20 = total_mty_export20;
	}

	public double getTotal_mty_export40() {
		return total_mty_export40;
	}

	public void setTotal_mty_export40(double total_mty_export40) {
		this.total_mty_export40 = total_mty_export40;
	}

	public double getTotal_laden_import20() {
		return total_laden_import20;
	}

	public void setTotal_laden_import20(double total_laden_import20) {
		this.total_laden_import20 = total_laden_import20;
	}

	public double getTotal_laden_import40() {
		return total_laden_import40;
	}

	public void setTotal_laden_import40(double total_laden_import40) {
		this.total_laden_import40 = total_laden_import40;
	}

	public double getM20R() {
		return m20R;
	}

	public void setM20R(double m20r) {
		m20R = m20r;
	}

	public double getM40R() {
		return m40R;
	}

	public void setM40R(double m40r) {
		m40R = m40r;
	}

	public double getM45R() {
		return m45R;
	}

	public void setM45R(double m45r) {
		m45R = m45r;
	}

	public double getD20R() {
		return d20R;
	}

	public void setD20R(double d20r) {
		d20R = d20r;
	}

	public double getD40R() {
		return d40R;
	}

	public void setD40R(double d40r) {
		d40R = d40r;
	}

	public double getD45R() {
		return d45R;
	}

	public void setD45R(double d45r) {
		d45R = d45r;
	}

	public double getR20R() {
		return r20R;
	}

	public void setR20R(double r20r) {
		r20R = r20r;
	}

	public double getR40R() {
		return r40R;
	}

	public void setR40R(double r40r) {
		r40R = r40r;
	}

	public double getOog20R() {
		return oog20R;
	}

	public void setOog20R(double oog20r) {
		oog20R = oog20r;
	}

	public double getOog40R() {
		return oog40R;
	}

	public void setOog40R(double oog40r) {
		oog40R = oog40r;
	}

	public double getImco_20R() {
		return imco_20R;
	}

	public void setImco_20R(double imco_20r) {
		imco_20R = imco_20r;
	}

	public double getImco_40R() {
		return imco_40R;
	}

	public void setImco_40R(double imco_40r) {
		imco_40R = imco_40r;
	}

	public double getFlexi_20R() {
		return flexi_20R;
	}

	public void setFlexi_20R(double flexi_20r) {
		flexi_20R = flexi_20r;
	}

	public double getFlexi_40R() {
		return flexi_40R;
	}

	public void setFlexi_40R(double flexi_40r) {
		flexi_40R = flexi_40r;
	}

	public double getDi20R() {
		return di20R;
	}

	public void setDi20R(double di20r) {
		di20R = di20r;
	}

	public double getDi40R() {
		return di40R;
	}

	public void setDi40R(double di40r) {
		di40R = di40r;
	}

	public double getM20C() {
		return m20C;
	}

	public void setM20C(double m20c) {
		m20C = m20c;
	}

	public double getM40C() {
		return m40C;
	}

	public void setM40C(double m40c) {
		m40C = m40c;
	}

	public double getM45C() {
		return m45C;
	}

	public void setM45C(double m45c) {
		m45C = m45c;
	}

	public double getD20C() {
		return d20C;
	}

	public void setD20C(double d20c) {
		d20C = d20c;
	}

	public double getD40C() {
		return d40C;
	}

	public void setD40C(double d40c) {
		d40C = d40c;
	}

	public double getD45C() {
		return d45C;
	}

	public void setD45C(double d45c) {
		d45C = d45c;
	}

	public double getR20C() {
		return r20C;
	}

	public void setR20C(double r20c) {
		r20C = r20c;
	}

	public double getR40C() {
		return r40C;
	}

	public void setR40C(double r40c) {
		r40C = r40c;
	}

	public double getOog20C() {
		return oog20C;
	}

	public void setOog20C(double oog20c) {
		oog20C = oog20c;
	}

	public double getOog40C() {
		return oog40C;
	}

	public void setOog40C(double oog40c) {
		oog40C = oog40c;
	}

	public double getImco_20C() {
		return imco_20C;
	}

	public void setImco_20C(double imco_20c) {
		imco_20C = imco_20c;
	}

	public double getImco_40C() {
		return imco_40C;
	}

	public void setImco_40C(double imco_40c) {
		imco_40C = imco_40c;
	}

	public double getFlexi_20C() {
		return flexi_20C;
	}

	public void setFlexi_20C(double flexi_20c) {
		flexi_20C = flexi_20c;
	}

	public double getFlexi_40C() {
		return flexi_40C;
	}

	public void setFlexi_40C(double flexi_40c) {
		flexi_40C = flexi_40c;
	}

	public double getDi20C() {
		return di20C;
	}

	public void setDi20C(double di20c) {
		di20C = di20c;
	}

	public double getDi40C() {
		return di40C;
	}

	public void setDi40C(double di40c) {
		di40C = di40c;
	}

	public double getM20A() {
		return m20A;
	}

	public void setM20A(double m20a) {
		m20A = m20a;
	}

	public double getM40A() {
		return m40A;
	}

	public void setM40A(double m40a) {
		m40A = m40a;
	}

	public double getM45A() {
		return m45A;
	}

	public void setM45A(double m45a) {
		m45A = m45a;
	}

	public double getD20A() {
		return d20A;
	}

	public void setD20A(double d20a) {
		d20A = d20a;
	}

	public double getD40A() {
		return d40A;
	}

	public void setD40A(double d40a) {
		d40A = d40a;
	}

	public double getD45A() {
		return d45A;
	}

	public void setD45A(double d45a) {
		d45A = d45a;
	}

	public double getR20A() {
		return r20A;
	}

	public void setR20A(double r20a) {
		r20A = r20a;
	}

	public double getR40A() {
		return r40A;
	}

	public void setR40A(double r40a) {
		r40A = r40a;
	}

	public double getOog20A() {
		return oog20A;
	}

	public void setOog20A(double oog20a) {
		oog20A = oog20a;
	}

	public double getOog40A() {
		return oog40A;
	}

	public void setOog40A(double oog40a) {
		oog40A = oog40a;
	}

	public double getImco_20A() {
		return imco_20A;
	}

	public void setImco_20A(double imco_20a) {
		imco_20A = imco_20a;
	}

	public double getImco_40A() {
		return imco_40A;
	}

	public void setImco_40A(double imco_40a) {
		imco_40A = imco_40a;
	}

	public double getFlexi_20A() {
		return flexi_20A;
	}

	public void setFlexi_20A(double flexi_20a) {
		flexi_20A = flexi_20a;
	}

	public double getFlexi_40A() {
		return flexi_40A;
	}

	public void setFlexi_40A(double flexi_40a) {
		flexi_40A = flexi_40a;
	}

	public double getDi20A() {
		return di20A;
	}

	public void setDi20A(double di20a) {
		di20A = di20a;
	}

	public double getDi40A() {
		return di40A;
	}

	public void setDi40A(double di40a) {
		di40A = di40a;
	}

	public double getM20RD() {
		return m20RD;
	}

	public void setM20RD(double m20rd) {
		m20RD = m20rd;
	}

	public double getM40RD() {
		return m40RD;
	}

	public void setM40RD(double m40rd) {
		m40RD = m40rd;
	}

	public double getM45RD() {
		return m45RD;
	}

	public void setM45RD(double m45rd) {
		m45RD = m45rd;
	}

	public double getD20RD() {
		return d20RD;
	}

	public void setD20RD(double d20rd) {
		d20RD = d20rd;
	}

	public double getD40RD() {
		return d40RD;
	}

	public void setD40RD(double d40rd) {
		d40RD = d40rd;
	}

	public double getD45RD() {
		return d45RD;
	}

	public void setD45RD(double d45rd) {
		d45RD = d45rd;
	}

	public double getR20RD() {
		return r20RD;
	}

	public void setR20RD(double r20rd) {
		r20RD = r20rd;
	}

	public double getR40RD() {
		return r40RD;
	}

	public void setR40RD(double r40rd) {
		r40RD = r40rd;
	}

	public double getOog20RD() {
		return oog20RD;
	}

	public void setOog20RD(double oog20rd) {
		oog20RD = oog20rd;
	}

	public double getOog40RD() {
		return oog40RD;
	}

	public void setOog40RD(double oog40rd) {
		oog40RD = oog40rd;
	}

	public double getImco_20RD() {
		return imco_20RD;
	}

	public void setImco_20RD(double imco_20rd) {
		imco_20RD = imco_20rd;
	}

	public double getImco_40RD() {
		return imco_40RD;
	}

	public void setImco_40RD(double imco_40rd) {
		imco_40RD = imco_40rd;
	}

	public double getFlexi_20RD() {
		return flexi_20RD;
	}

	public void setFlexi_20RD(double flexi_20rd) {
		flexi_20RD = flexi_20rd;
	}

	public double getFlexi_40RD() {
		return flexi_40RD;
	}

	public void setFlexi_40RD(double flexi_40rd) {
		flexi_40RD = flexi_40rd;
	}

	public double getDi20RD() {
		return di20RD;
	}

	public void setDi20RD(double di20rd) {
		di20RD = di20rd;
	}

	public double getDi40RD() {
		return di40RD;
	}

	public void setDi40RD(double di40rd) {
		di40RD = di40rd;
	}

	public double getM20CD() {
		return m20CD;
	}

	public void setM20CD(double m20cd) {
		m20CD = m20cd;
	}

	public double getM40CD() {
		return m40CD;
	}

	public void setM40CD(double m40cd) {
		m40CD = m40cd;
	}

	public double getM45CD() {
		return m45CD;
	}

	public void setM45CD(double m45cd) {
		m45CD = m45cd;
	}

	public double getD20CD() {
		return d20CD;
	}

	public void setD20CD(double d20cd) {
		d20CD = d20cd;
	}

	public double getD40CD() {
		return d40CD;
	}

	public void setD40CD(double d40cd) {
		d40CD = d40cd;
	}

	public double getD45CD() {
		return d45CD;
	}

	public void setD45CD(double d45cd) {
		d45CD = d45cd;
	}

	public double getR20CD() {
		return r20CD;
	}

	public void setR20CD(double r20cd) {
		r20CD = r20cd;
	}

	public double getR40CD() {
		return r40CD;
	}

	public void setR40CD(double r40cd) {
		r40CD = r40cd;
	}

	public double getOog20CD() {
		return oog20CD;
	}

	public void setOog20CD(double oog20cd) {
		oog20CD = oog20cd;
	}

	public double getOog40CD() {
		return oog40CD;
	}

	public void setOog40CD(double oog40cd) {
		oog40CD = oog40cd;
	}

	public double getImco_20CD() {
		return imco_20CD;
	}

	public void setImco_20CD(double imco_20cd) {
		imco_20CD = imco_20cd;
	}

	public double getImco_40CD() {
		return imco_40CD;
	}

	public void setImco_40CD(double imco_40cd) {
		imco_40CD = imco_40cd;
	}

	public double getFlexi_20CD() {
		return flexi_20CD;
	}

	public void setFlexi_20CD(double flexi_20cd) {
		flexi_20CD = flexi_20cd;
	}

	public double getFlexi_40CD() {
		return flexi_40CD;
	}

	public void setFlexi_40CD(double flexi_40cd) {
		flexi_40CD = flexi_40cd;
	}

	public double getDi20CD() {
		return di20CD;
	}

	public void setDi20CD(double di20cd) {
		di20CD = di20cd;
	}

	public double getDi40CD() {
		return di40CD;
	}

	public void setDi40CD(double di40cd) {
		di40CD = di40cd;
	}

	public double getM20AD() {
		return m20AD;
	}

	public void setM20AD(double m20ad) {
		m20AD = m20ad;
	}

	public double getM40AD() {
		return m40AD;
	}

	public void setM40AD(double m40ad) {
		m40AD = m40ad;
	}

	public double getM45AD() {
		return m45AD;
	}

	public void setM45AD(double m45ad) {
		m45AD = m45ad;
	}

	public double getD20AD() {
		return d20AD;
	}

	public void setD20AD(double d20ad) {
		d20AD = d20ad;
	}

	public double getD40AD() {
		return d40AD;
	}

	public void setD40AD(double d40ad) {
		d40AD = d40ad;
	}

	public double getD45AD() {
		return d45AD;
	}

	public void setD45AD(double d45ad) {
		d45AD = d45ad;
	}

	public double getR20AD() {
		return r20AD;
	}

	public void setR20AD(double r20ad) {
		r20AD = r20ad;
	}

	public double getR40AD() {
		return r40AD;
	}

	public void setR40AD(double r40ad) {
		r40AD = r40ad;
	}

	public double getOog20AD() {
		return oog20AD;
	}

	public void setOog20AD(double oog20ad) {
		oog20AD = oog20ad;
	}

	public double getOog40AD() {
		return oog40AD;
	}

	public void setOog40AD(double oog40ad) {
		oog40AD = oog40ad;
	}

	public double getImco_20AD() {
		return imco_20AD;
	}

	public void setImco_20AD(double imco_20ad) {
		imco_20AD = imco_20ad;
	}

	public double getImco_40AD() {
		return imco_40AD;
	}

	public void setImco_40AD(double imco_40ad) {
		imco_40AD = imco_40ad;
	}

	public double getFlexi_20AD() {
		return flexi_20AD;
	}

	public void setFlexi_20AD(double flexi_20ad) {
		flexi_20AD = flexi_20ad;
	}

	public double getFlexi_40AD() {
		return flexi_40AD;
	}

	public void setFlexi_40AD(double flexi_40ad) {
		flexi_40AD = flexi_40ad;
	}

	public double getDi20AD() {
		return di20AD;
	}

	public void setDi20AD(double di20ad) {
		di20AD = di20ad;
	}

	public double getDi40AD() {
		return di40AD;
	}

	public void setDi40AD(double di40ad) {
		di40AD = di40ad;
	}

	public String getImport_empty_basics_payment() {
		return import_empty_basics_payment;
	}

	public void setImport_empty_basics_payment(String import_empty_basics_payment) {
		this.import_empty_basics_payment = import_empty_basics_payment;
	}

	public String getExport_empty_basics_payment() {
		return export_empty_basics_payment;
	}

	public void setExport_empty_basics_payment(String export_empty_basics_payment) {
		this.export_empty_basics_payment = export_empty_basics_payment;
	}

	public String getImport_laden_basics_payment() {
		return import_laden_basics_payment;
	}

	public void setImport_laden_basics_payment(String import_laden_basics_payment) {
		this.import_laden_basics_payment = import_laden_basics_payment;
	}

	public String getExport_laden_basics_payment() {
		return export_laden_basics_payment;
	}

	public void setExport_laden_basics_payment(String export_laden_basics_payment) {
		this.export_laden_basics_payment = export_laden_basics_payment;
	}

	public double getMty_imports_rate40() {
		return mty_imports_rate40;
	}

	public void setMty_imports_rate40(double mty_imports_rate40) {
		this.mty_imports_rate40 = mty_imports_rate40;
	}

	public double getMty_exports_rate40() {
		return mty_exports_rate40;
	}

	public void setMty_exports_rate40(double mty_exports_rate40) {
		this.mty_exports_rate40 = mty_exports_rate40;
	}

	public double getLaden_imports_rate40() {
		return laden_imports_rate40;
	}

	public void setLaden_imports_rate40(double laden_imports_rate40) {
		this.laden_imports_rate40 = laden_imports_rate40;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getAdditionalCharge() {
		return additionalCharge;
	}

	public void setAdditionalCharge(Double additionalCharge) {
		this.additionalCharge = additionalCharge;
	}

	public Integer getM20() {
		return m20;
	}

	public void setM20(Integer m20) {
		this.m20 = m20;
	}

	public Integer getM40() {
		return m40;
	}

	public void setM40(Integer m40) {
		this.m40 = m40;
	}

	public Integer getM45() {
		return m45;
	}

	public void setM45(Integer m45) {
		this.m45 = m45;
	}

	public Integer getD20() {
		return d20;
	}

	public void setD20(Integer d20) {
		this.d20 = d20;
	}

	public Integer getD40() {
		return d40;
	}

	public void setD40(Integer d40) {
		this.d40 = d40;
	}

	public Integer getD45() {
		return d45;
	}

	public void setD45(Integer d45) {
		this.d45 = d45;
	}

	public Integer getR20() {
		return r20;
	}

	public void setR20(Integer r20) {
		this.r20 = r20;
	}

	public Integer getR40() {
		return r40;
	}

	public void setR40(Integer r40) {
		this.r40 = r40;
	}

	public Integer getOog20() {
		return oog20;
	}

	public void setOog20(Integer oog20) {
		this.oog20 = oog20;
	}

	public Integer getOog40() {
		return oog40;
	}

	public void setOog40(Integer oog40) {
		this.oog40 = oog40;
	}

	public Integer getImco20() {
		return imco20;
	}

	public void setImco20(Integer imco20) {
		this.imco20 = imco20;
	}

	public Integer getImco40() {
		return imco40;
	}

	public void setImco40(Integer imco40) {
		this.imco40 = imco40;
	}

	public Integer getFlexi20() {
		return flexi20;
	}

	public void setFlexi20(Integer flexi20) {
		this.flexi20 = flexi20;
	}

	public Integer getFlexi40() {
		return flexi40;
	}

	public void setFlexi40(Integer flexi40) {
		this.flexi40 = flexi40;
	}

	public Integer getDi20() {
		return di20;
	}

	public void setDi20(Integer di20) {
		this.di20 = di20;
	}

	public Integer getDi40() {
		return di40;
	}

	public void setDi40(Integer di40) {
		this.di40 = di40;
	}

	public String getCostType() {
		return costType;
	}

	public void setCostType(String costType) {
		this.costType = costType;
	}

	public Integer getM20D() {
		return m20D;
	}

	public void setM20D(Integer m20d) {
		m20D = m20d;
	}

	public Integer getM40D() {
		return m40D;
	}

	public void setM40D(Integer m40d) {
		m40D = m40d;
	}

	public Integer getM45D() {
		return m45D;
	}

	public void setM45D(Integer m45d) {
		m45D = m45d;
	}

	public Integer getD20D() {
		return d20D;
	}

	public void setD20D(Integer d20d) {
		d20D = d20d;
	}

	public Integer getD40D() {
		return d40D;
	}

	public void setD40D(Integer d40d) {
		d40D = d40d;
	}

	public Integer getD45D() {
		return d45D;
	}

	public void setD45D(Integer d45d) {
		d45D = d45d;
	}

	public Integer getR20D() {
		return r20D;
	}

	public void setR20D(Integer r20d) {
		r20D = r20d;
	}

	public Integer getR40D() {
		return r40D;
	}

	public void setR40D(Integer r40d) {
		r40D = r40d;
	}

	public Integer getOog20D() {
		return oog20D;
	}

	public void setOog20D(Integer oog20d) {
		oog20D = oog20d;
	}

	public Integer getOog40D() {
		return oog40D;
	}

	public void setOog40D(Integer oog40d) {
		oog40D = oog40d;
	}

	public Integer getImco20D() {
		return imco20D;
	}

	public void setImco20D(Integer imco20d) {
		imco20D = imco20d;
	}

	public Integer getImco40D() {
		return imco40D;
	}

	public void setImco40D(Integer imco40d) {
		imco40D = imco40d;
	}

	public Integer getFlexi20D() {
		return flexi20D;
	}

	public void setFlexi20D(Integer flexi20d) {
		flexi20D = flexi20d;
	}

	public Integer getFlexi40D() {
		return flexi40D;
	}

	public void setFlexi40D(Integer flexi40d) {
		flexi40D = flexi40d;
	}

	public Integer getDi20D() {
		return di20D;
	}

	public void setDi20D(Integer di20d) {
		di20D = di20d;
	}

	public Integer getDi40D() {
		return di40D;
	}

	public void setDi40D(Integer di40d) {
		di40D = di40d;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	
	

	

}
