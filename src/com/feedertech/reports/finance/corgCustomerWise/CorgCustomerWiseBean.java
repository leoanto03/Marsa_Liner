package com.feedertech.reports.finance.corgCustomerWise;

import java.math.BigInteger;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.creditnote.CreditNoteDetailBean;
@AuditLoggableType(tableName = "CN Request", formCode = "F3531")
public class CorgCustomerWiseBean extends BasicResultBean{

	private String companyCode;
	private String fromDate;
	private String toDate;
	private String year;
	private String fromWeek;
	private String toWeek;
	private String week;
	private String customerCode;
	private String payerName;
	private String canumber;
	
	//rebill bean
	
	public String getBlNumber() {
		return blNumber;
	}
	public void setBlNumber(String blNumber) {
		this.blNumber = blNumber;
	}



	private String customerName;
	private String currencyName;
	private String mloName;
	private String serviceName;
	private String subject;
	private String bl;
	private String quotationNumber;
	private String vesselName;
	private String blNumber;



	private Boolean blRelated;
	
	
	
	
	// code added for getting the report results


	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCurrencyName() {
		return currencyName;
	}
	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getQuotationNumber() {
		return quotationNumber;
	}
	public void setQuotationNumber(String quotationNumber) {
		this.quotationNumber = quotationNumber;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public Boolean getBlRelated() {
		return blRelated;
	}
	public void setBlRelated(Boolean blRelated) {
		this.blRelated = blRelated;
	}
	public String getBl() {
		return bl;
	}
	public void setBl(String bl) {
		this.bl = bl;
	}
	
	
	
	private List<String> lWeekList;
	private List lBelow30List;
	private List l3045List;
	private List l4560List;
	private List lAbove60List;
	private List errors;
	
	private String mloCode;
	private String id;
	private String text;
	
	private String chartType;
	private String totalWeek;
	
	private String supplierCode;
	private String supplierName;
	
	//Rebiiled
	private String creditnoteNo;
	private String creditnoteDt;
	private String payer;
	private String narration;
	private String currency;
	private double exRate;
	private double bcAmt;
	private double tcAmt;
	private String cmpyCode;
	private String cmpyName;
	private String createdBy;
	private String createdDt;
	private String invoiceNo;
	private String invoiceDt;
	private double invoiceAmt;
	private String debitnoteNo;
	private String debitnoteDt;
	private String debitnoteInvNo;
	private double debiteNoteAmt;
	private String rebilledInv;
	private String rebilledDt;
	private double rebilledInvAmt;
	private double rebilledAmt;
	private String vessel;
	private String voyage;
	private String pol;
	private String pod;
	private String gainorloss;
	private double creditnoteAmt;
	private double invoiceAmount;
	
	private double sumOfCN;
	private double sumOfRebill;
	private double sumOfGRL;
	private double sumOfCNR;	
	private double thc;
	private double df;
	private double paid;
	private double balance;
	private Integer from;
	private Integer to;
	private String isConsolidated;
	private double numOfCN;
	
	//CN request
	private String dateRaised;
	private String mlo;
	private String invoiceDate;
	private String quoNo;
	private String revQuo;
	private String rebInvNo;
	private String service;
	private String shipDate;
	private String cnType;
	private String catCN;
	private String cnType1;
	private String catCN1;
	private String expCN;
	private String priCom;
	private String reqFee;
	private String department;
	private String person;
	private String approval;
	private String cnReqNo;
	private double rebilled_amt;
	private String invoice_dt;
	private List files;
	private String currencyCode;
	private double exgRate;
	private double exchangeRate;
	private double cnamount;
	private String creditNoteNo;
	private int count;
	private String rebill;
	private String createdby;
	private String tcamount;
	private String bcamount;
	private String pricingedit;
	private String fpod;
	private String creditnoteno;
	private double creditNoteamount;
	private double penalty;
	private String penaltypayer;
	private String penaltypayername;
  	 
	private String newBl;
	private String newPol;
	private String newPod;

	
	
	public String getCanumber() {
		return canumber;
	}
	public void setCanumber(String canumber) {
		this.canumber = canumber;
	}
	public String getNewBl() {
		return newBl;
	}
	public void setNewBl(String newBl) {
		this.newBl = newBl;
	}
	public String getNewPol() {
		return newPol;
	}
	public void setNewPol(String newPol) {
		this.newPol = newPol;
	}
	public String getNewPod() {
		return newPod;
	}
	public void setNewPod(String newPod) {
		this.newPod = newPod;
	}
	public BigInteger getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(BigInteger totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Double getCO30() {
		return CO30;
	}
	public void setCO30(Double cO30) {
		CO30 = cO30;
	}
	public Double getCO30Per() {
		return CO30Per;
	}
	public void setCO30Per(Double cO30Per) {
		CO30Per = cO30Per;
	}
	public Double getCO30to45() {
		return CO30to45;
	}
	public void setCO30to45(Double cO30to45) {
		CO30to45 = cO30to45;
	}
	public Double getCO30to45Per() {
		return CO30to45Per;
	}
	public void setCO30to45Per(Double cO30to45Per) {
		CO30to45Per = cO30to45Per;
	}
	public Double getCO45to60() {
		return CO45to60;
	}
	public void setCO45to60(Double cO45to60) {
		CO45to60 = cO45to60;
	}
	public Double getCO45to60Per() {
		return CO45to60Per;
	}
	public void setCO45to60Per(Double cO45to60Per) {
		CO45to60Per = cO45to60Per;
	}
	public Double getCO60Plus() {
		return CO60Plus;
	}
	public void setCO60Plus(Double cO60Plus) {
		CO60Plus = cO60Plus;
	}
	public Double getCO60PlusPer() {
		return CO60PlusPer;
	}
	public void setCO60PlusPer(Double cO60PlusPer) {
		CO60PlusPer = cO60PlusPer;
	}
	public Double getRemittance() {
		return remittance;
	}
	public void setRemittance(Double remittance) {
		this.remittance = remittance;
	}
	public Double getPayment() {
		return payment;
	}
	public void setPayment(Double payment) {
		this.payment = payment;
	}
	public Double getInvoicing() {
		return invoicing;
	}
	public void setInvoicing(Double invoicing) {
		this.invoicing = invoicing;
	}
	public Double getWeekly() {
		return weekly;
	}
	public void setWeekly(Double weekly) {
		this.weekly = weekly;
	}
	private BigInteger totalAmount;
	private Double CO30;
	private Double CO30Per;
	private Double CO30to45;
	private Double CO30to45Per;
	private Double CO45to60;
	private Double CO45to60Per;
	private Double CO60Plus;
	private Double CO60PlusPer;
	
	private Double remittance;
	private Double payment;
	private Double invoicing;
	private Double weekly;
	
	private Double advance;
	private Double adjusted_advance;
	
	private Double remittancePerma;
	private Double remittanceMerlin;
	private String status;
	private List<CreditNoteDetailBean> credittables;
	private List<CreditNoteDetailBean> difftables;
	
	
	
	
	public List<CreditNoteDetailBean> getDifftables() {
		return difftables;
	}
	public void setDifftables(List<CreditNoteDetailBean> difftables) {
		this.difftables = difftables;
	}
	@Override
	public List getErrors() {
		return errors;
	}
	public void setErrors(List errors) {
		this.errors = errors;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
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
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	
	public String getFromWeek() {
		return fromWeek;
	}
	public void setFromWeek(String fromWeek) {
		this.fromWeek = fromWeek;
	}
	public String getToWeek() {
		return toWeek;
	}
	public void setToWeek(String toWeek) {
		this.toWeek = toWeek;
	}
	

	public String getCustomerCode() {
		return customerCode;
	}
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public List<String> getlWeekList() {
		return lWeekList;
	}
	public void setlWeekList(List<String> lWeekList) {
		this.lWeekList = lWeekList;
	}
	public List getlBelow30List() {
		return lBelow30List;
	}
	public void setlBelow30List(List lBelow30List) {
		this.lBelow30List = lBelow30List;
	}
	public List getL3045List() {
		return l3045List;
	}
	public void setL3045List(List l3045List) {
		this.l3045List = l3045List;
	}
	public List getL4560List() {
		return l4560List;
	}
	public void setL4560List(List l4560List) {
		this.l4560List = l4560List;
	}
	public List getlAbove60List() {
		return lAbove60List;
	}
	public void setlAbove60List(List lAbove60List) {
		this.lAbove60List = lAbove60List;
	}
	public String getWeek() {
		return week;
	}
	public void setWeek(String week) {
		this.week = week;
	}
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	public String getMloCode() {
		return mloCode;
	}
	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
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
	public String getMloName() {
		return mloName;
	}
	public void setMloName(String mloName) {
		this.mloName = mloName;
	}
	public Double getAdvance() {
		return advance;
	}
	public void setAdvance(Double advance) {
		this.advance = advance;
	}
	public Double getAdjusted_advance() {
		return adjusted_advance;
	}
	public void setAdjusted_advance(Double adjusted_advance) {
		this.adjusted_advance = adjusted_advance;
	}
	public Double getRemittancePerma() {
		return remittancePerma;
	}
	public void setRemittancePerma(Double remittancePerma) {
		this.remittancePerma = remittancePerma;
	}
	public Double getRemittanceMerlin() {
		return remittanceMerlin;
	}
	public void setRemittanceMerlin(Double remittanceMerlin) {
		this.remittanceMerlin = remittanceMerlin;
	}
	public String getChartType() {
		return chartType;
	}
	public void setChartType(String chartType) {
		this.chartType = chartType;
	}
	public String getTotalWeek() {
		return totalWeek;
	}
	public void setTotalWeek(String totalWeek) {
		this.totalWeek = totalWeek;
	}
	public String getSupplierCode() {
		return supplierCode;
	}
	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
	@AuditLoggable(fieldName = "creditnoteNo", displayName = "creditnoteNo")
	public String getCreditnoteNo() {
		return creditnoteNo;
	}
	public void setCreditnoteNo(String creditnoteNo) {
		this.creditnoteNo = creditnoteNo;
	}
	public String getCreditnoteDt() {
		return creditnoteDt;
	}
	public void setCreditnoteDt(String creditnoteDt) {
		this.creditnoteDt = creditnoteDt;
	}
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public double getExRate() {
		return exRate;
	}
	public void setExRate(double exRate) {
		this.exRate = exRate;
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
	public String getCmpyCode() {
		return cmpyCode;
	}
	public void setCmpyCode(String cmpyCode) {
		this.cmpyCode = cmpyCode;
	}
	public String getCmpyName() {
		return cmpyName;
	}
	public void setCmpyName(String cmpyName) {
		this.cmpyName = cmpyName;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getCreatedDt() {
		return createdDt;
	}
	public void setCreatedDt(String createdDt) {
		this.createdDt = createdDt;
	}
	@AuditLoggable(fieldName = "invoiceNo", displayName = "invoiceNo")

	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	@AuditLoggable(fieldName = "invoiceDt", displayName = "invoiceDt")
	public String getInvoiceDt() {
		return invoiceDt;
	}
	public void setInvoiceDt(String invoiceDt) {
		this.invoiceDt = invoiceDt;
	}
	@AuditLoggable(fieldName = "invoiceAmt", displayName = "invoiceAmt")
	public double getInvoiceAmt() {
		return invoiceAmt;
	}
	public void setInvoiceAmt(double invoiceAmt) {
		this.invoiceAmt = invoiceAmt;
	}
	public String getDebitnoteNo() {
		return debitnoteNo;
	}
	public void setDebitnoteNo(String debitnoteNo) {
		this.debitnoteNo = debitnoteNo;
	}
	public String getDebitnoteDt() {
		return debitnoteDt;
	}
	public void setDebitnoteDt(String debitnoteDt) {
		this.debitnoteDt = debitnoteDt;
	}
	public String getDebitnoteInvNo() {
		return debitnoteInvNo;
	}
	public void setDebitnoteInvNo(String debitnoteInvNo) {
		this.debitnoteInvNo = debitnoteInvNo;
	}
	public double getDebiteNoteAmt() {
		return debiteNoteAmt;
	}
	public void setDebiteNoteAmt(double debiteNoteAmt) {
		this.debiteNoteAmt = debiteNoteAmt;
	}
	@AuditLoggable(fieldName = "rebilledInv", displayName = "rebilledInv")
	public String getRebilledInv() {
		return rebilledInv;
	}
	public void setRebilledInv(String rebilledInv) {
		this.rebilledInv = rebilledInv;
	}
	@AuditLoggable(fieldName = "rebilledDt", displayName = "rebilledDt")
	public String getRebilledDt() {
		return rebilledDt;
	}
	public void setRebilledDt(String rebilledDt) {
		this.rebilledDt = rebilledDt;
	}
	@AuditLoggable(fieldName = "rebilledInvAmt", displayName = "rebilledInvAmt")
	public double getRebilledInvAmt() {
		return rebilledInvAmt;
	}
	public void setRebilledInvAmt(double rebilledInvAmt) {
		this.rebilledInvAmt = rebilledInvAmt;
	}
	public double getRebilledAmt() {
		return rebilledAmt;
	}
	public void setRebilledAmt(double rebilledAmt) {
		this.rebilledAmt = rebilledAmt;
	}
	@AuditLoggable(fieldName = "vessel", displayName = "vessel")
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	@AuditLoggable(fieldName = "voyage", displayName = "voyage")
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	@AuditLoggable(fieldName = "pol", displayName = "pol")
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
	
	public String getGainorloss() {
		return gainorloss;
	}
	public void setGainorloss(String gainorloss) {
		this.gainorloss = gainorloss;
	}
	public double getCreditnoteAmt() {
		return creditnoteAmt;
	}
	public void setCreditnoteAmt(double creditnoteAmt) {
		this.creditnoteAmt = creditnoteAmt;
	}
	public double getSumOfCN() {
		return sumOfCN;
	}
	public void setSumOfCN(double sumOfCN) {
		this.sumOfCN = sumOfCN;
	}
	public double getSumOfRebill() {
		return sumOfRebill;
	}
	public void setSumOfRebill(double sumOfRebill) {
		this.sumOfRebill = sumOfRebill;
	}
	public double getSumOfGRL() {
		return sumOfGRL;
	}
	public void setSumOfGRL(double sumOfGRL) {
		this.sumOfGRL = sumOfGRL;
	}
	public double getSumOfCNR() {
		return sumOfCNR;
	}
	public void setSumOfCNR(double sumOfCNR) {
		this.sumOfCNR = sumOfCNR;
	}
	public double getThc() {
		return thc;
	}
	public void setThc(double thc) {
		this.thc = thc;
	}
	public double getDf() {
		return df;
	}
	public void setDf(double df) {
		this.df = df;
	}
	@AuditLoggable(fieldName = "status", displayName = "status")
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public double getPaid() {
		return paid;
	}
	public void setPaid(double paid) {
		this.paid = paid;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public Integer getFrom() {
		return from;
	}
	public void setFrom(Integer from) {
		this.from = from;
	}
	public Integer getTo() {
		return to;
	}
	public void setTo(Integer to) {
		this.to = to;
	}
	public String getIsConsolidated() {
		return isConsolidated;
	}
	public void setIsConsolidated(String isConsolidated) {
		this.isConsolidated = isConsolidated;
	}
	public double getNumOfCN() {
		return numOfCN;
	}
	public void setNumOfCN(double numOfCN) {
		this.numOfCN = numOfCN;
	}
	public String getDateRaised() {
		return dateRaised;
	}
	public void setDateRaised(String dateRaised) {
		this.dateRaised = dateRaised;
	}
	public String getMlo() {
		return mlo;
	}
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}
	public String getInvoiceDate() {
		return invoiceDate;
	}
	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
	public String getQuoNo() {
		return quoNo;
	}
	public void setQuoNo(String quoNo) {
		this.quoNo = quoNo;
	}
	public String getRevQuo() {
		return revQuo;
	}
	public void setRevQuo(String revQuo) {
		this.revQuo = revQuo;
	}
	public String getRebInvNo() {
		return rebInvNo;
	}
	public void setRebInvNo(String rebInvNo) {
		this.rebInvNo = rebInvNo;
	}
	public String getService() {
		return service;
	}
	public void setService(String service) {
		this.service = service;
	}
	public String getShipDate() {
		return shipDate;
	}
	public void setShipDate(String shipDate) {
		this.shipDate = shipDate;
	}
	public String getCnType() {
		return cnType;
	}
	public void setCnType(String cnType) {
		this.cnType = cnType;
	}
	public String getCatCN() {
		return catCN;
	}
	public void setCatCN(String catCN) {
		this.catCN = catCN;
	}
	public String getExpCN() {
		return expCN;
	}
	public void setExpCN(String expCN) {
		this.expCN = expCN;
	}
	public String getPriCom() {
		return priCom;
	}
	public void setPriCom(String priCom) {
		this.priCom = priCom;
	}
	public String getReqFee() {
		return reqFee;
	}
	public void setReqFee(String reqFee) {
		this.reqFee = reqFee;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getPerson() {
		return person;
	}
	public void setPerson(String person) {
		this.person = person;
	}
	@AuditLoggable(fieldName = "approval", displayName = "approval")
	public String getApproval() {
		return approval;
	}
	public void setApproval(String approval) {
		this.approval = approval;
	}
	@AuditLoggable(fieldName = "cnReqNo", displayName = "cnReqNo")
	public String getCnReqNo() {
		return cnReqNo;
	}
	public void setCnReqNo(String cnReqNo) {
		this.cnReqNo = cnReqNo;
	}
	@AuditLoggable(fieldName = "cnType1", displayName = "cnType1")
	public String getCnType1() {
		return cnType1;
	}
	public void setCnType1(String cnType1) {
		this.cnType1 = cnType1;
	}
	public String getCatCN1() {
		return catCN1;
	}
	public void setCatCN1(String catCN1) {
		this.catCN1 = catCN1;
	}
	@AuditLoggable(fieldName = "rebilled_amt", displayName = "rebilled_amt")
	public double getRebilled_amt() {
		return rebilled_amt;
	}
	public void setRebilled_amt(double rebilled_amt) {
		this.rebilled_amt = rebilled_amt;
	}
	public List getFiles() {
		return files;
	}
	public void setFiles(List files) {
		this.files = files;
	}
	public String getInvoice_dt() {
		return invoice_dt;
	}
	@AuditLoggable(fieldName = "invoice_dt", displayName = "invoice_dt")
	public void setInvoice_dt(String invoice_dt) {
		this.invoice_dt = invoice_dt;
	}
	public List<CreditNoteDetailBean> getCredittables() {
		return credittables;
	}
	public void setCredittables(List<CreditNoteDetailBean> credittables) {
		this.credittables = credittables;
	}
	@AuditLoggable(fieldName = "currencyCode", displayName = "currencyCode")
	public String getCurrencyCode() {
		return currencyCode;
	}
	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}
	public double getExgRate() {
		return exgRate;
	}
	public void setExgRate(double exgRate) {
		this.exgRate = exgRate;
	}
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	@AuditLoggable(fieldName = "cnamount", displayName = "cnamount")
	public double getCnamount() {
		return cnamount;
	}
	public void setCnamount(double cnamount) {
		this.cnamount = cnamount;
	}
	@AuditLoggable(fieldName = "creditNoteNo", displayName = "creditNoteNo")
	public String getCreditNoteNo() {
		return creditNoteNo;
	}
	public void setCreditNoteNo(String creditNoteNo) {
		this.creditNoteNo = creditNoteNo;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	public String getRebill() {
		return rebill;
	}
	public void setRebill(String rebill) {
		this.rebill = rebill;
	}
	public String getCreatedby() {
		return createdby;
	}
	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}
	public String getTcamount() {
		return tcamount;
	}
	public void setTcamount(String tcamount) {
		this.tcamount = tcamount;
	}
	public String getBcamount() {
		return bcamount;
	}
	public void setBcamount(String bcamount) {
		this.bcamount = bcamount;
	}
	public String getPricingedit() {
		return pricingedit;
	}
	public void setPricingedit(String pricingedit) {
		this.pricingedit = pricingedit;
	}
	public String getFpod() {
		return fpod;
	}
	public void setFpod(String fpod) {
		this.fpod = fpod;
	}
	public String getCreditnoteno() {
		return creditnoteno;
	}
	public void setCreditnoteno(String creditnoteno) {
		this.creditnoteno = creditnoteno;
	}
	@AuditLoggable(fieldName = "creditNoteamount", displayName = "creditNoteamount")
	public double getCreditNoteamount() {
		return creditNoteamount;
	}
	public void setCreditNoteamount(double creditNoteamount) {
		this.creditNoteamount = creditNoteamount;
	}
	@AuditLoggable(fieldName = "penalty", displayName = "penalty")
	public double getPenalty() {
		return penalty;
	}
	public void setPenalty(double penalty) {
		this.penalty = penalty;
	}
	@AuditLoggable(fieldName = "penaltypayer", displayName = "penaltypayer")
	public String getPenaltypayer() {
		return penaltypayer;
	}
	public void setPenaltypayer(String penaltypayer) {
		this.penaltypayer = penaltypayer;
	}
	public String getPenaltypayername() {
		return penaltypayername;
	}
	public void setPenaltypayername(String penaltypayername) {
		this.penaltypayername = penaltypayername;
	}
	public double getInvoiceAmount() {
		return invoiceAmount;
	}
	public void setInvoiceAmount(double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}
	 
	

		
}
