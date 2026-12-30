package com.feedertech.finance.invoice.generalInvoice;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.model.UserRightsProperties;

@AuditLoggableType(tableName = "generalinvoice_hdr", formCode = "F0191")
public class GeneralInvoiceBean extends UserRightsProperties implements Serializable {

	public String InvoiceNo;
	public String InvoiceDate;
	public String Company;
	public String CompanyCode;
	public String BlRelated;
	public String dfRelated;
	public String QuotationName;
	public String QuotationNumber;
	public String CustomerName;
	public String CustomerCode;
	public String MloCode;
	public String MloName;
	public String Subject;
	public String CurrencyName;
	public String CurrencyCode;
	public String ExchangeRate;
	public String Voyage;
	public String VesselCode;
	public String colsingFlag;
	public String VesselName;
	public String ServiceCode;
	public String ServiceName;
	public int Unit20;
	public int Unit40;
	public String Pol;
	public String Pod;
	public String sailingDate;
	public String bl;
	private String baseCompany;
	private String payerAddress;
	private String voyageCode;
	private String payerCode;

	public boolean isEdit;
	public String Port;
	public int PortSequence;
	public String AccountHeadName;
	public String AccountHeadCode;
	public List<GeneralInvoiceDetailBean> GIDtl;
	public double TotalBCamount;
	public double TotalTCamount;
	private double localAmount;

	public GeneralInvoiceBean Bean;
	private String CustomerAddress;
	private String customerPhoneNo;
	private String customerFaxNo;
	private String customerEmail;
	private String CompanyAddress;
	private String CompanyPhoneNo;
	private String CompanyFaxNo;
	private String CompanyEmail;
	private String CompanyCurrency;
	private boolean chkvoyage;
	private String totalBCAmountInWords;
	private String totalTCAmountInWords;

	public List vesselList;
	public List bLlist;
	public List customerList;
	public List mloList;
	public List voyageList;
	public List portList;
	public List payerList;

	public String id;
	public String text;
	private String printOption;

	private double fromCurrency;
	private double toCurrency;

	public String accountHeadHdr;
	public String accountHeadDtl;
	private String subGrouphdr;
	private String subGroupdtl;
	private String partyInvNo;
	private String fpod;

	private boolean isVerified;
	private int count;
	private String vatAccount;
	private double vatTcAmount;
	private double vatBcAmount;
	private String vatType;
	private String vatPerc;
	private String payerShortName;
	private String isLast;
	private String dfbl;
	private List mulBl;
    private String subslot;
    public String workOrder;
    public String workOrderCode;
    private List mulLo;
    private String dflo;
    private String loadingNo;
    private List<SelectivityBean> lDFBlList;
    private List<SelectivityBean> lDFLOList;
    private String draftno;
    private String draftdt;
    private String type;
    private double bcAmt;
    private double tcAmt;
    private String createdName;
    
    private String submissionUid;
    private String uuid;
    private String uuidcheck;
    private String is72HoursPassed;
    private String status;
    
    
    private String prodsubmissionUid;
    private String produuid;
    private String produuidcheck;
    private String is72HoursPassedProd;
    private String prodstatus;
    
    private double taxableamount;
    private double taxamount;
    private double totalpayableamount;
    
    
    
	public double getTaxableamount() {
		return taxableamount;
	}

	public void setTaxableamount(double taxableamount) {
		this.taxableamount = taxableamount;
	}

	public double getTaxamount() {
		return taxamount;
	}

	public void setTaxamount(double taxamount) {
		this.taxamount = taxamount;
	}

	public double getTotalpayableamount() {
		return totalpayableamount;
	}

	public void setTotalpayableamount(double totalpayableamount) {
		this.totalpayableamount = totalpayableamount;
	}

	public String getProdsubmissionUid() {
		return prodsubmissionUid;
	}

	public void setProdsubmissionUid(String prodsubmissionUid) {
		this.prodsubmissionUid = prodsubmissionUid;
	}

	public String getProduuid() {
		return produuid;
	}

	public void setProduuid(String produuid) {
		this.produuid = produuid;
	}

	public String getProduuidcheck() {
		return produuidcheck;
	}

	public void setProduuidcheck(String produuidcheck) {
		this.produuidcheck = produuidcheck;
	}

	public String getIs72HoursPassedProd() {
		return is72HoursPassedProd;
	}

	public void setIs72HoursPassedProd(String is72HoursPassedProd) {
		this.is72HoursPassedProd = is72HoursPassedProd;
	}

	public String getProdstatus() {
		return prodstatus;
	}

	public void setProdstatus(String prodstatus) {
		this.prodstatus = prodstatus;
	}

	public String getCreatedName() {
		return createdName;
	}

	public void setCreatedName(String createdName) {
		this.createdName = createdName;
	}

	public double getBcAmt() {
		return bcAmt;
	}

	public void setBcAmt(double bcAmt) {
		this.bcAmt = bcAmt;
	}

	public double getTcAmt() {
		return tcAmt;
	}

	public void setTcAmt(double tcAmt) {
		this.tcAmt = tcAmt;
	}

	public String getDraftdt() {
		return draftdt;
	}

	public void setDraftdt(String draftdt) {
		this.draftdt = draftdt;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getDraftno() {
		return draftno;
	}

	public void setDraftno(String draftno) {
		this.draftno = draftno;
	}

	public List getMulLo() {
		return mulLo;
	}

	public void setMulLo(List mulLo) {
		this.mulLo = mulLo;
	}

	public String getDflo() {
		return dflo;
	}

	public void setDflo(String dflo) {
		this.dflo = dflo;
	}

	public List<SelectivityBean> getlDFBlList() {
		return lDFBlList;
	}

	public void setlDFBlList(List<SelectivityBean> lDFBlList) {
		this.lDFBlList = lDFBlList;
	}

	public List<SelectivityBean> getlDFLOList() {
		return lDFLOList;
	}

	public void setlDFLOList(List<SelectivityBean> lDFLOList) {
		this.lDFLOList = lDFLOList;
	}

	public String getLoadingNo() {
		return loadingNo;
	}

	public void setLoadingNo(String loadingNo) {
		this.loadingNo = loadingNo;
	}

	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
	}

	public List getMulBl() {
		return mulBl;
	}

	public void setMulBl(List mulBl) {
		this.mulBl = mulBl;
	}

	public String getDfbl() {
		return dfbl;
	}

	public void setDfbl(String dfbl) {
		this.dfbl = dfbl;
	}

	public String getDfRelated() {
		return dfRelated;
	}

	public void setDfRelated(String dfRelated) {
		this.dfRelated = dfRelated;
	}

	public boolean isChkvoyage() {
		return chkvoyage;
	}

	public void setChkvoyage(boolean chkvoyage) {
		this.chkvoyage = chkvoyage;
	}

	public String getInvoiceNo() {
		return InvoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		InvoiceNo = invoiceNo;
	}

	@AuditLoggable(fieldName = "invoice_dt", displayName = "Invoice Date")
	public String getInvoiceDate() {
		return InvoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		InvoiceDate = invoiceDate;
	}

	public String getCompany() {
		return Company;
	}

	public void setCompany(String company) {
		Company = company;
	}

	@AuditLoggable(fieldName = "gi_company_code", displayName = "Company")
	public String getCompanyCode() {
		return CompanyCode;
	}

	public void setCompanyCode(String companyCode) {
		CompanyCode = companyCode;
	}

	@AuditLoggable(fieldName = "blrealted", displayName = "BLRelated")
	public String getBlRelated() {
		return BlRelated;
	}

	public void setBlRelated(String blRelated) {
		BlRelated = blRelated;
	}

	public String getCustomerName() {
		return CustomerName;
	}

	public void setCustomerName(String customerName) {
		CustomerName = customerName;
	}

	@AuditLoggable(fieldName = "customer", displayName = "Customer")
	public String getCustomerCode() {
		return CustomerCode;
	}

	public void setCustomerCode(String customerCode) {
		CustomerCode = customerCode;
	}

	public String getMloCode() {
		return MloCode;
	}

	public void setMloCode(String mloCode) {
		MloCode = mloCode;
	}

	public String getMloName() {
		return MloName;
	}

	public void setMloName(String mloName) {
		MloName = mloName;
	}

	@AuditLoggable(fieldName = "subject", displayName = "Subject")
	public String getSubject() {
		return Subject;
	}

	public void setSubject(String subject) {
		Subject = subject;
	}

	public String getCurrencyName() {
		return CurrencyName;
	}

	public void setCurrencyName(String currencyName) {
		CurrencyName = currencyName;
	}

	@AuditLoggable(fieldName = "currency", displayName = "Currency")
	public String getCurrencyCode() {
		return CurrencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		CurrencyCode = currencyCode;
	}

	@AuditLoggable(fieldName = "exchange_rate", displayName = "Exchange Rate")
	public String getExchangeRate() {
		return ExchangeRate;
	}

	public void setExchangeRate(String exchangeRate) {
		ExchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = "voyage_code", displayName = "Voyage")
	public String getVoyage() {
		return Voyage;
	}

	public void setVoyage(String voyage) {
		Voyage = voyage;
	}

	@AuditLoggable(fieldName = "vessel", displayName = "Vessel")
	public String getVesselCode() {
		return VesselCode;
	}

	public void setVesselCode(String vesselCode) {
		VesselCode = vesselCode;
	}

	public String getVesselName() {
		return VesselName;
	}

	public void setVesselName(String vesselName) {
		VesselName = vesselName;
	}

	@AuditLoggable(fieldName = "", displayName = "Service")
	public String getServiceCode() {
		return ServiceCode;
	}

	public void setServiceCode(String serviceCode) {
		ServiceCode = serviceCode;
	}

	@AuditLoggable(fieldName = "sector", displayName = "Service")
	public String getServiceName() {
		return ServiceName;
	}

	public void setServiceName(String serviceName) {
		ServiceName = serviceName;
	}

	@AuditLoggable(fieldName = "tues_20", displayName = "Units 20'")
	public int getUnit20() {
		return Unit20;
	}

	public void setUnit20(int unit20) {
		Unit20 = unit20;
	}

	@AuditLoggable(fieldName = "tues_40", displayName = "units 40'")
	public int getUnit40() {
		return Unit40;
	}

	public void setUnit40(int unit40) {
		Unit40 = unit40;
	}

	@AuditLoggable(fieldName = "pol", displayName = "POL")
	public String getPol() {
		return Pol;
	}

	public void setPol(String pol) {
		Pol = pol;
	}

	@AuditLoggable(fieldName = "pod", displayName = "POD")
	public String getPod() {
		return Pod;
	}

	public void setPod(String pod) {
		Pod = pod;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getPort() {
		return Port;
	}

	public void setPort(String port) {
		Port = port;
	}

	public int getPortSequence() {
		return PortSequence;
	}

	public void setPortSequence(int portSequence) {
		PortSequence = portSequence;
	}

	public String getAccountHeadName() {
		return AccountHeadName;
	}

	public void setAccountHeadName(String accountHeadName) {
		AccountHeadName = accountHeadName;
	}

	public String getAccountHeadCode() {
		return AccountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		AccountHeadCode = accountHeadCode;
	}

	public List getbLlist() {
		return bLlist;
	}

	public void setbLlist(List bLlist) {
		this.bLlist = bLlist;
	}

	public List getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List customerList) {
		this.customerList = customerList;
	}

	public List getMloList() {
		return mloList;
	}

	public void setMloList(List mloList) {
		this.mloList = mloList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	public List getPortList() {
		return portList;
	}

	public void setPortList(List portList) {
		this.portList = portList;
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

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	@AuditLoggable(fieldName = "emp_id", displayName = "BL")
	public String getBl() {
		return bl;
	}

	public void setBl(String bl) {
		this.bl = bl;
	}

	public double getTotalBCamount() {
		return TotalBCamount;
	}

	public void setTotalBCamount(double totalBCamount) {
		TotalBCamount = totalBCamount;
	}

	public double getTotalTCamount() {
		return TotalTCamount;
	}

	public void setTotalTCamount(double totalTCamount) {
		TotalTCamount = totalTCamount;
	}

	public List getVesselList() {
		return vesselList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	public List<GeneralInvoiceDetailBean> getGIDtl() {
		return GIDtl;
	}

	public void setGIDtl(List<GeneralInvoiceDetailBean> gIDtl) {
		GIDtl = gIDtl;
	}

	public String getBaseCompany() {
		return baseCompany;
	}

	public void setBaseCompany(String baseCompany) {
		this.baseCompany = baseCompany;
	}

	public String getPayerAddress() {
		return payerAddress;
	}

	public void setPayerAddress(String payerAddress) {
		this.payerAddress = payerAddress;
	}

	public String getCustomerAddress() {
		return CustomerAddress;
	}

	public String getCustomerPhoneNo() {
		return customerPhoneNo;
	}

	public String getCustomerFaxNo() {
		return customerFaxNo;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public String getCompanyAddress() {
		return CompanyAddress;
	}

	public String getCompanyPhoneNo() {
		return CompanyPhoneNo;
	}

	public String getCompanyFaxNo() {
		return CompanyFaxNo;
	}

	public String getCompanyEmail() {
		return CompanyEmail;
	}

	public void setCustomerAddress(String customerAddress) {
		CustomerAddress = customerAddress;
	}

	public void setCustomerPhoneNo(String customerPhoneNo) {
		this.customerPhoneNo = customerPhoneNo;
	}

	public void setCustomerFaxNo(String customerFaxNo) {
		this.customerFaxNo = customerFaxNo;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public void setCompanyAddress(String companyAddress) {
		CompanyAddress = companyAddress;
	}

	public void setCompanyPhoneNo(String companyPhoneNo) {
		CompanyPhoneNo = companyPhoneNo;
	}

	public void setCompanyFaxNo(String companyFaxNo) {
		CompanyFaxNo = companyFaxNo;
	}

	public void setCompanyEmail(String companyEmail) {
		CompanyEmail = companyEmail;
	}

	public String getCompanyCurrency() {
		return CompanyCurrency;
	}

	public void setCompanyCurrency(String companyCurrency) {
		CompanyCurrency = companyCurrency;
	}

	public String getTotalBCAmountInWords() {
		return totalBCAmountInWords;
	}

	public String getTotalTCAmountInWords() {
		return totalTCAmountInWords;
	}

	public void setTotalBCAmountInWords(String totalBCAmountInWords) {
		this.totalBCAmountInWords = totalBCAmountInWords;
	}

	public void setTotalTCAmountInWords(String totalTCAmountInWords) {
		this.totalTCAmountInWords = totalTCAmountInWords;
	}

	public String getPrintOption() {
		return printOption;
	}

	public void setPrintOption(String printOption) {
		this.printOption = printOption;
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

	public String getAccountHeadHdr() {
		return accountHeadHdr;
	}

	public void setAccountHeadHdr(String accountHeadHdr) {
		this.accountHeadHdr = accountHeadHdr;
	}

	public String getAccountHeadDtl() {
		return accountHeadDtl;
	}

	public void setAccountHeadDtl(String accountHeadDtl) {
		this.accountHeadDtl = accountHeadDtl;
	}

	public String getSubGrouphdr() {
		return subGrouphdr;
	}

	public void setSubGrouphdr(String subGrouphdr) {
		this.subGrouphdr = subGrouphdr;
	}

	public String getSubGroupdtl() {
		return subGroupdtl;
	}

	public void setSubGroupdtl(String subGroupdtl) {
		this.subGroupdtl = subGroupdtl;
	}

	public String getPartyInvNo() {
		return partyInvNo;
	}

	public void setPartyInvNo(String partyInvNo) {
		this.partyInvNo = partyInvNo;
	}

	public boolean isVerified() {
		return isVerified;
	}

	public void setVerified(boolean isVerified) {
		this.isVerified = isVerified;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public String getQuotationName() {
		return QuotationName;
	}

	public void setQuotationName(String quotationName) {
		QuotationName = quotationName;
	}

	public String getQuotationNumber() {
		return QuotationNumber;
	}

	public void setQuotationNumber(String quotationNumber) {
		QuotationNumber = quotationNumber;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getVatAccount() {
		return vatAccount;
	}

	public void setVatAccount(String vatAccount) {
		this.vatAccount = vatAccount;
	}

	public double getVatTcAmount() {
		return vatTcAmount;
	}

	public void setVatTcAmount(double vatTcAmount) {
		this.vatTcAmount = vatTcAmount;
	}

	public double getVatBcAmount() {
		return vatBcAmount;
	}

	public void setVatBcAmount(double vatBcAmount) {
		this.vatBcAmount = vatBcAmount;
	}

	public String getVatType() {
		return vatType;
	}

	public void setVatType(String vatType) {
		this.vatType = vatType;
	}

	public String getVatPerc() {
		return vatPerc;
	}

	public void setVatPerc(String vatPerc) {
		this.vatPerc = vatPerc;
	}

	public String getPayerShortName() {
		return payerShortName;
	}

	public void setPayerShortName(String payerShortName) {
		this.payerShortName = payerShortName;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	public List getPayerList() {
		return payerList;
	}

	public void setPayerList(List payerList) {
		this.payerList = payerList;
	}

	public String getColsingFlag() {
		return colsingFlag;
	}

	public void setColsingFlag(String colsingFlag) {
		this.colsingFlag = colsingFlag;
	}

	public GeneralInvoiceBean getBean() {
		return Bean;
	}

	public void setBean(GeneralInvoiceBean bean) {
		Bean = bean;
	}

	public String getIsLast() {
		return isLast;
	}

	public void setIsLast(String isLast) {
		this.isLast = isLast;
	}

	public String getWorkOrder() {
		return workOrder;
	}

	public void setWorkOrder(String workOrder) {
		this.workOrder = workOrder;
	}

	public String getWorkOrderCode() {
		return workOrderCode;
	}

	public void setWorkOrderCode(String workOrderCode) {
		this.workOrderCode = workOrderCode;
	}

	private String draftType;
	
	public String getDraftType() {
		return draftType;
	}

	public void setDraftType(String draftType) {
		this.draftType = draftType;
	}
	
	private Integer filecount;

    public Integer getFilecount() {
		return filecount;
	}

	public void setFilecount(Integer filecount) {
		this.filecount = filecount;
	}
	
	private List<GeneralInvoiceBean> fileList;

	public List<GeneralInvoiceBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<GeneralInvoiceBean> fileList) {
		this.fileList = fileList;
	}
	
	private String filename;
	private String filePath;

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	
	private double provisionAmt;

	// Name of the employee who created the invoice; shown in the General Invoice list.
	private String createdBy;

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public double getProvisionAmt() {
		return provisionAmt;
	}

	public void setProvisionAmt(double provisionAmt) {
		this.provisionAmt = provisionAmt;
	}

	public String getSubmissionUid() {
		return submissionUid;
	}

	public void setSubmissionUid(String submissionUid) {
		this.submissionUid = submissionUid;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getUuidcheck() {
		return uuidcheck;
	}

	public void setUuidcheck(String uuidcheck) {
		this.uuidcheck = uuidcheck;
	}

	public String getIs72HoursPassed() {
		return is72HoursPassed;
	}

	public void setIs72HoursPassed(String is72HoursPassed) {
		this.is72HoursPassed = is72HoursPassed;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public double getLocalAmount() {
		return localAmount;
	}

	public void setLocalAmount(double localAmount) {
		this.localAmount = localAmount;
	}
	
	

}
