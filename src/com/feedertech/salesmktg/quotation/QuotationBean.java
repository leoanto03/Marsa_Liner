package com.feedertech.salesmktg.quotation;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Quotation", formCode = "F0147")
public class QuotationBean implements Serializable {

	private String custQuotation;
	private String custEmailId;
	private String reqStatus;
	private String quotationNo;
	private String quotatondt;
	private String mloName;
	private String createDate;
	private String remarks;
	private String validFrom;
	private String validTill;
	private String sector;
	private String portCode;
	private String mloshtname;
	private String pod;
	private String pol;
	private String mlo;
	private String validTo;
	private String surCode;
	private String surName;
	private String containerTypeId;
	private String containerTypeName;
	private String mloCode;
	private String payerCode;
	private String payername;
	private String sectorCode;
	private String sectorName;
	private String dataOfIssue;
	private String dataOfIssues;
	private String currencyCode;
	private String paymentTerms;
	private String paymentMode;
	private String payerName;
	private String mloType;
	private String typeOfCustomer;
	private String service;
	private String holdRls;
	private String woNo;
	private String customerapprovedate;
	private String modeofcrr;
	private String specialCondition;
	
	private String exchangeRate;
	private ArrayList charges;
	private ArrayList chargesDetails;
	private ArrayList potList;
	private Object mloObj;
	private int qpp_id;
	private String active;
	private String pot;
	private String transhipPort;
	private String pot1;
	private String pot2;
	private boolean oneOff;
	private boolean itsexport;
	private boolean holdrelease;
	private String termsofshipment;
	private String rateRequestNo;
	public boolean isItsexport() {
		return itsexport;
	}

	public void setItsexport(boolean itsexport) {
		this.itsexport = itsexport;
	}

	private String vessel;
	private String voyage;
	private List quotationList;
	private List polList;
	private List podList;
	private List payerList;
	private List mloList;
	private String quotationType;
	private String payment;
	private String address;
	private String slotloss;
	private String startDate;
	private String endDate;
	private String typeupdate;
	private String approveby;
	private String slotname;
	private String id;
	private String text;
	private List portList;
	private List jvQuot;
	private String portPair;
	private String updatedhistory;
	private String subslot;
	private String validCreated;
	private MultipartFile file;

	private String createdby;
	private String createddt;
	private String modifiedby;
	private String modifieddt;

	private String oldQuotationNo;
	private boolean allinrate;
	private boolean isactive;
	private String mloCategory;
	private String loginuserlocation;
	private String phcpayer;
	private String invoiceDt;
	private String status;
	private String filename;
	private String createNewQuot;
	private String acceptreject;
	private boolean tradeteam;
	private String autoapprove;
	private String thcjeapayer;
	private String thcuqrpayer;
	private String validQuot;
	private double qty1;
	private double qty2;
	private double qty3;
	private double rate1;
	private double rate2;
	private double rate3;
	private String activeportpair;
	private String approvedby;
	private String approveDate;
	private int iwspayer;
	private String phcpayerName;
	private boolean isprivate;
	private boolean trans;
	private String country;
	private String poliso;
	private String podiso;
	private List<QuotationFileBean> files;
	private String compareRQ;
	private String tendershare;
	private String checktendershare;
	private String type;
	private String sectorcompany;
	private String containerType;
	private String containerTypeBilling;
	private boolean verify;
	private boolean pcsInvoice;
	private String verifyflag;
	private boolean prmoc;
	private String teus;
	private String ipapayer;
	private String thcqahmdpayer;
	private String thcqahmdpayerName;
	private String loginempid;
	private String pricingremarks;
	private String newQuot;
	private String mtmonitoring;
	private String attachedfile;
	private String comments;
	private String custCategory;
	private String location;
	private boolean jv;
	private String invoiceFlag;
	private String thcjeapayerName;
	private String thcuqrpayerName;
	private String draft;
	private boolean select;
	private String projVolume;
	private String refQuotationNo;
	
	
	private String fromYear;
	private String toYear;
	
	private String validFromMonth;
	public String getValidFromMonth() {
		return validFromMonth;
	}

	public void setValidFromMonth(String validFromMonth) {
		this.validFromMonth = validFromMonth;
	}

	public String getValidToMonth() {
		return validToMonth;
	}

	public void setValidToMonth(String validToMonth) {
		this.validToMonth = validToMonth;
	}

	private String validToMonth;
 	

	
	@AuditLoggable(fieldName = "Projected Volume", displayName = "Projected Volume")
	public String getProjVolume() {
		return projVolume;
	}

	public void setProjVolume(String projVolume) {
		this.projVolume = projVolume;
	}

	@AuditLoggable(fieldName = "SERVICE", displayName = "SERVICE")
	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	

	public boolean isSelect() {
		return select;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}

	public String getDraft() {
		return draft;
	}

	public void setDraft(String draft) {
		this.draft = draft;
	}

	@AuditLoggable(fieldName = "Container Type Billing", displayName = "Container Type Billing")
	public String getContainerTypeBilling() {
		return containerTypeBilling;
	}

	public void setContainerTypeBilling(String containerTypeBilling) {
		this.containerTypeBilling = containerTypeBilling;
	}

	public String getTypeOfCustomer() {
		return typeOfCustomer;
	}

	public void setTypeOfCustomer(String typeOfCustomer) {
		this.typeOfCustomer = typeOfCustomer;
	}

	public String getMloType() {
		return mloType;
	}

	public void setMloType(String mloType) {
		this.mloType = mloType;
	}

	public String getInvoiceFlag() {
		return invoiceFlag;
	}

	public void setInvoiceFlag(String invoiceFlag) {
		this.invoiceFlag = invoiceFlag;
	}

	public boolean isJv() {
		return jv;
	}

	public void setJv(boolean jv) {
		this.jv = jv;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getCustCategory() {
		return custCategory;
	}

	public void setCustCategory(String custCategory) {
		this.custCategory = custCategory;
	}

	public String getPot() {
		return pot;
	}

	public void setPot(String pot) {
		this.pot = pot;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public Object getMloObj() {
		return mloObj;
	}

	public void setMloObj(Object mloObj) {
		this.mloObj = mloObj;
	}

	ArrayList handson;

	public ArrayList getCharges() {
		return charges;
	}

	public void setCharges(ArrayList charges) {
		this.charges = charges;
	}

	public ArrayList getChargesDetails() {
		return chargesDetails;
	}

	public void setChargesDetails(ArrayList chargesDetails) {
		this.chargesDetails = chargesDetails;
	}

	public ArrayList getHandson() {
		return handson;
	}

	public void setHandson(ArrayList handson) {
		this.handson = handson;
	}

	@AuditLoggable(fieldName = "Currency", displayName = "Currency")
	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public String getPaymentTerms() {
		return paymentTerms;
	}

	public void setPaymentTerms(String paymentTerms) {
		this.paymentTerms = paymentTerms;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	@AuditLoggable(fieldName = "Exchange Rate", displayName = "Exchange Rate")
	public String getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = "Quot DT", displayName = "Quot DT")
	public String getDataOfIssue() {
		return dataOfIssue;
	}

	public void setDataOfIssue(String dataOfIssue) {
		this.dataOfIssue = dataOfIssue;
	}

	@AuditLoggable(fieldName = "Quot#", displayName = "Quot#")
	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

	public String getQuotatondt() {
		return quotatondt;
	}

	public void setQuotatondt(String quotatondt) {
		this.quotatondt = quotatondt;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getCreateDate() {
		return createDate;
	}

	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	public String getValidTill() {
		return validTill;
	}

	public void setValidTill(String validTill) {
		this.validTill = validTill;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getMloshtname() {
		return mloshtname;
	}

	public void setMloshtname(String mloshtname) {
		this.mloshtname = mloshtname;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}

	public String getSurCode() {
		return surCode;
	}

	public void setSurCode(String surCode) {
		this.surCode = surCode;
	}

	public String getSurName() {
		return surName;
	}

	public void setSurName(String surName) {
		this.surName = surName;
	}

	public String getContainerTypeId() {
		return containerTypeId;
	}

	public void setContainerTypeId(String containerTypeId) {
		this.containerTypeId = containerTypeId;
	}

	public String getContainerTypeName() {
		return containerTypeName;
	}

	public void setContainerTypeName(String containerTypeName) {
		this.containerTypeName = containerTypeName;
	}

	@AuditLoggable(fieldName = "Customer", displayName = "Customer")
	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	public String getPayername() {
		return payername;
	}

	public void setPayername(String payername) {
		this.payername = payername;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public int getQpp_id() {
		return qpp_id;
	}

	public void setQpp_id(int qpp_id) {
		this.qpp_id = qpp_id;
	}

	public String getTranshipPort() {
		return transhipPort;
	}

	public void setTranshipPort(String transhipPort) {
		this.transhipPort = transhipPort;
	}

	public String getPot1() {
		return pot1;
	}

	public void setPot1(String pot1) {
		this.pot1 = pot1;
	}

	public String getPot2() {
		return pot2;
	}

	public void setPot2(String pot2) {
		this.pot2 = pot2;
	}

	public String getDataOfIssues() {
		return dataOfIssues;
	}

	public void setDataOfIssues(String dataOfIssues) {
		this.dataOfIssues = dataOfIssues;
	}

	public boolean isOneOff() {
		return oneOff;
	}

	public void setOneOff(boolean oneOff) {
		this.oneOff = oneOff;
	}

	@AuditLoggable(fieldName = "Terms Of Shipment", displayName = "Terms Of Shipment")
	public String getTermsofshipment() {
		return termsofshipment;
	}

	public void setTermsofshipment(String termsofshipment) {
		this.termsofshipment = termsofshipment;
	}

	public ArrayList getPotList() {
		return potList;
	}

	public void setPotList(ArrayList potList) {
		this.potList = potList;
	}

	public List getQuotationList() {
		return quotationList;
	}

	public void setQuotationList(List quotationList) {
		this.quotationList = quotationList;
	}

	public List getPolList() {
		return polList;
	}

	public void setPolList(List polList) {
		this.polList = polList;
	}

	public List getPodList() {
		return podList;
	}

	public void setPodList(List podList) {
		this.podList = podList;
	}

	public List getPayerList() {
		return payerList;
	}

	public void setPayerList(List payerList) {
		this.payerList = payerList;
	}

	public List getMloList() {
		return mloList;
	}

	public void setMloList(List mloList) {
		this.mloList = mloList;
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

	public String getReqStatus() {
		return reqStatus;
	}

	public void setReqStatus(String reqStatus) {
		this.reqStatus = reqStatus;
	}

	public String getCustEmailId() {
		return custEmailId;
	}

	public void setCustEmailId(String custEmailId) {
		this.custEmailId = custEmailId;
	}

	public String getCustQuotation() {
		return custQuotation;
	}

	public void setCustQuotation(String custQuotation) {
		this.custQuotation = custQuotation;
	}

	@AuditLoggable(fieldName = "Vessel", displayName = "Vessel")
	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	@AuditLoggable(fieldName = "Voyage", displayName = "Voyage")
	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	@AuditLoggable(fieldName = "Quot Type", displayName = "Quot Type")
	public String getQuotationType() {
		return quotationType;
	}

	public void setQuotationType(String quotationType) {
		this.quotationType = quotationType;
	}

	public String getPayment() {
		return payment;
	}

	public void setPayment(String payment) {
		this.payment = payment;
	}

	public List<QuotationBean> getPortList() {
		return portList;
	}

	public void setPortList(List<QuotationBean> portList) {
		this.portList = portList;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * @return the jvQuot
	 */
	public List getJvQuot() {
		return jvQuot;
	}

	/**
	 * @param jvQuot
	 *            the jvQuot to set
	 */
	public void setJvQuot(List jvQuot) {
		this.jvQuot = jvQuot;
	}

	/**
	 * @return the file
	 */
	public MultipartFile getFile() {
		return file;
	}

	/**
	 * @param file
	 *            the file to set
	 */
	public void setFile(MultipartFile file) {
		this.file = file;
	}

	public String getSlotloss() {
		return slotloss;
	}

	public void setSlotloss(String slotloss) {
		this.slotloss = slotloss;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getTypeupdate() {
		return typeupdate;
	}

	public void setTypeupdate(String typeupdate) {
		this.typeupdate = typeupdate;
	}

	public String getApproveby() {
		return approveby;
	}

	public void setApproveby(String approveby) {
		this.approveby = approveby;
	}

	/**
	 * @return the portPair
	 */
	@AuditLoggable(fieldName = "Port Details", displayName = "Port Details")
	public String getPortPair() {
		return portPair;
	}

	/**
	 * @param portPair
	 *            the portPair to set
	 */
	public void setPortPair(String portPair) {
		this.portPair = portPair;
	}

	/**
	 * @return the updatedhistory
	 */
	public String getUpdatedhistory() {
		return updatedhistory;
	}

	/**
	 * @param updatedhistory
	 *            the updatedhistory to set
	 */
	public void setUpdatedhistory(String updatedhistory) {
		this.updatedhistory = updatedhistory;
	}

	/**
	 * @return the oldQuotationNo
	 */
	@AuditLoggable(fieldName = "Old Quot#", displayName = "Old Quot#")
	public String getOldQuotationNo() {
		return oldQuotationNo;
	}

	/**
	 * @param oldQuotationNo
	 *            the oldQuotationNo to set
	 */
	public void setOldQuotationNo(String oldQuotationNo) {
		this.oldQuotationNo = oldQuotationNo;
	}

	public String getCreatedby() {
		return createdby;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	public String getCreateddt() {
		return createddt;
	}

	public void setCreateddt(String createddt) {
		this.createddt = createddt;
	}

	public String getModifiedby() {
		return modifiedby;
	}

	public void setModifiedby(String modifiedby) {
		this.modifiedby = modifiedby;
	}

	public String getModifieddt() {
		return modifieddt;
	}

	public void setModifieddt(String modifieddt) {
		this.modifieddt = modifieddt;
	}

	@AuditLoggable(fieldName = "All In Rate", displayName = "All In Rate")
	public boolean isAllinrate() {
		return allinrate;
	}

	public void setAllinrate(boolean allinrate) {
		this.allinrate = allinrate;
	}

	public boolean isIsactive() {
		return isactive;
	}

	public void setIsactive(boolean isactive) {
		this.isactive = isactive;
	}

	public String getMloCategory() {
		return mloCategory;
	}

	public void setMloCategory(String mloCategory) {
		this.mloCategory = mloCategory;
	}

	public String getLoginuserlocation() {
		return loginuserlocation;
	}

	public void setLoginuserlocation(String loginuserlocation) {
		this.loginuserlocation = loginuserlocation;
	}

	/**
	 * @return the phcpayer
	 */
	public String getPhcpayer() {
		return phcpayer;
	}

	/**
	 * @param phcpayer the phcpayer to set
	 */
	public void setPhcpayer(String phcpayer) {
		this.phcpayer = phcpayer;
	}

	public String getInvoiceDt() {
		return invoiceDt;
	}

	public void setInvoiceDt(String invoiceDt) {
		this.invoiceDt = invoiceDt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getCreateNewQuot() {
		return createNewQuot;
	}

	public void setCreateNewQuot(String createNewQuot) {
		this.createNewQuot = createNewQuot;
	}

	public String getAcceptreject() {
		return acceptreject;
	}

	public void setAcceptreject(String acceptreject) {
		this.acceptreject = acceptreject;
	}

	public boolean isTradeteam() {
		return tradeteam;
	}

	public void setTradeteam(boolean tradeteam) {
		this.tradeteam = tradeteam;
	}

	public String getAutoapprove() {
		return autoapprove;
	}

	public void setAutoapprove(String autoapprove) {
		this.autoapprove = autoapprove;
	}

	public String getThcjeapayer() {
		return thcjeapayer;
	}
	@AuditLoggable(fieldName = "THCJEA Payer", displayName = "THCJEA Payer")
	public void setThcjeapayer(String thcjeapayer) {
		this.thcjeapayer = thcjeapayer;
	}

	public String getThcuqrpayer() {
		return thcuqrpayer;
	}

	public void setThcuqrpayer(String thcuqrpayer) {
		this.thcuqrpayer = thcuqrpayer;
	}

	public String getValidQuot() {
		return validQuot;
	}

	public void setValidQuot(String validQuot) {
		this.validQuot = validQuot;
	}

	@AuditLoggable(fieldName = "LUMP SUM QTY-1", displayName = "LUMP SUM QTY-1")
	public double getQty1() {
		return qty1;
	}

	public void setQty1(double qty1) {
		this.qty1 = qty1;
	}

	@AuditLoggable(fieldName = "LUMP SUM QTY-2", displayName = "LUMP SUM QTY-2")
	public double getQty2() {
		return qty2;
	}

	public void setQty2(double qty2) {
		this.qty2 = qty2;
	}

	@AuditLoggable(fieldName = "LUMP SUM QTY-3", displayName = "LUMP SUM QTY-3")
	public double getQty3() {
		return qty3;
	}

	public void setQty3(double qty3) {
		this.qty3 = qty3;
	}

	@AuditLoggable(fieldName = "LUMP SUM RATE-1", displayName = "LUMP SUM RATE-1")
	public double getRate1() {
		return rate1;
	}

	public void setRate1(double rate1) {
		this.rate1 = rate1;
	}

	@AuditLoggable(fieldName = "LUMP SUM RATE-2", displayName = "LUMP SUM RATE-2")
	public double getRate2() {
		return rate2;
	}

	public void setRate2(double rate2) {
		this.rate2 = rate2;
	}

	@AuditLoggable(fieldName = "LUMP SUM RATE-3", displayName = "LUMP SUM RATE-3")
	public double getRate3() {
		return rate3;
	}

	public void setRate3(double rate3) {
		this.rate3 = rate3;
	}

	public String getActiveportpair() {
		return activeportpair;
	}

	public void setActiveportpair(String activeportpair) {
		this.activeportpair = activeportpair;
	}

	public String getApprovedby() {
		return approvedby;
	}

	public void setApprovedby(String approvedby) {
		this.approvedby = approvedby;
	}

	public String getApproveDate() {
		return approveDate;
	}

	public void setApproveDate(String approveDate) {
		this.approveDate = approveDate;
	}

	public int getIwspayer() {
		return iwspayer;
	}

	public void setIwspayer(int iwspayer) {
		this.iwspayer = iwspayer;
	}

	@AuditLoggable(fieldName = "PHC PAYER", displayName = "PHC PAYER")
	public String getPhcpayerName() {
		return phcpayerName;
	}

	public void setPhcpayerName(String phcpayerName) {
		this.phcpayerName = phcpayerName;
	}

	@AuditLoggable(fieldName = "Private", displayName = "Private")
	public boolean isIsprivate() {
		return isprivate;
	}

	public void setIsprivate(boolean isprivate) {
		this.isprivate = isprivate;
	}

	public boolean isTrans() {
		return trans;
	}

	public void setTrans(boolean trans) {
		this.trans = trans;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public List<QuotationFileBean> getFiles() {
		return files;
	}

	public void setFiles(List<QuotationFileBean> files) {
		this.files = files;
	}

	public String getPoliso() {
		return poliso;
	}

	public void setPoliso(String poliso) {
		this.poliso = poliso;
	}

	public String getPodiso() {
		return podiso;
	}

	public void setPodiso(String podiso) {
		this.podiso = podiso;
	}

	public String getCompareRQ() {
		return compareRQ;
	}

	public void setCompareRQ(String compareRQ) {
		this.compareRQ = compareRQ;
	}

	@AuditLoggable(fieldName = "Tender Share", displayName = "Tender Share")
	public String getTendershare() {
		return tendershare;
	}

	public void setTendershare(String tendershare) {
		this.tendershare = tendershare;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getSectorcompany() {
		return sectorcompany;
	}

	public void setSectorcompany(String sectorcompany) {
		this.sectorcompany = sectorcompany;
	}

	@AuditLoggable(fieldName = "Container Type", displayName = "Container Type")
	public String getContainerType() {
		return containerType;
	}

	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	@AuditLoggable(fieldName = "Verify", displayName = "Verify")
	public boolean isVerify() {
		return verify;
	}

	public void setVerify(boolean verify) {
		this.verify = verify;
	}

	@AuditLoggable(fieldName = "Verify Flag", displayName = "Verify Flag")
	public String getVerifyflag() {
		return verifyflag;
	}

	public void setVerifyflag(String verifyflag) {
		this.verifyflag = verifyflag;
	}

	public boolean isPrmoc() {
		return prmoc;
	}

	public void setPrmoc(boolean prmoc) {
		this.prmoc = prmoc;
	}

	@AuditLoggable(fieldName = "Sub Slot", displayName = "Sub Slot")
	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
	}

	public String getSlotname() {
		return slotname;
	}

	public void setSlotname(String slotname) {
		this.slotname = slotname;
	}

	public String getValidCreated() {
		return validCreated;
	}

	public void setValidCreated(String validCreated) {
		this.validCreated = validCreated;
	}

	@AuditLoggable(fieldName = "TEUs", displayName = "TEUs")
	public String getTeus() {
		return teus;
	}

	public void setTeus(String teus) {
		this.teus = teus;
	}

	@AuditLoggable(fieldName = "THC QAHMD PAYER	", displayName = "THC QAHMD PAYER")
	public String getThcqahmdpayer() {
		return thcqahmdpayer;
	}

	public void setThcqahmdpayer(String thcqahmdpayer) {
		this.thcqahmdpayer = thcqahmdpayer;
	}

	public String getLoginempid() {
		return loginempid;
	}

	public void setLoginempid(String loginempid) {
		this.loginempid = loginempid;
	}

	@AuditLoggable(fieldName = "Pricing Reference", displayName = "Pricing Reference")
	public String getPricingremarks() {
		return pricingremarks;
	}

	public void setPricingremarks(String pricingremarks) {
		this.pricingremarks = pricingremarks;
	}

	public String getChecktendershare() {
		return checktendershare;
	}

	public void setChecktendershare(String checktendershare) {
		this.checktendershare = checktendershare;
	}

	public String getNewQuot() {
		return newQuot;
	}

	public void setNewQuot(String newQuot) {
		this.newQuot = newQuot;
	}

	@AuditLoggable(fieldName = "MT Monitoring", displayName = "MT Monitoring")
	public String getMtmonitoring() {
		return mtmonitoring;
	}

	public void setMtmonitoring(String mtmonitoring) {
		this.mtmonitoring = mtmonitoring;
	}

	public String getAttachedfile() {
		return attachedfile;
	}

	public void setAttachedfile(String attachedfile) {
		this.attachedfile = attachedfile;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getThcqahmdpayerName() {
		return thcqahmdpayerName;
	}

	public void setThcqahmdpayerName(String thcqahmdpayerName) {
		this.thcqahmdpayerName = thcqahmdpayerName;
	}

	public String getThcjeapayerName() {
		return thcjeapayerName;
	}

	public void setThcjeapayerName(String thcjeapayerName) {
		this.thcjeapayerName = thcjeapayerName;
	}

	@AuditLoggable(fieldName = "THC UQR PAYER", displayName = "THC UQR PAYER")
	public String getThcuqrpayerName() {
		return thcuqrpayerName;
	}

	public void setThcuqrpayerName(String thcuqrpayerName) {
		this.thcuqrpayerName = thcuqrpayerName;
	}

	@AuditLoggable(fieldName = "IPA PAYER", displayName = "IPA PAYER")
	public String getIpapayer() {
		return ipapayer;
	}

	public void setIpapayer(String ipapayer) {
		this.ipapayer = ipapayer;
	}

	@AuditLoggable(fieldName = "PCS Quote", displayName = "PCS Quote")
	public boolean isPcsInvoice() {
		return pcsInvoice;
	}

	public void setPcsInvoice(boolean pcsInvoice) {
		this.pcsInvoice = pcsInvoice;
	}

	public boolean isHoldrelease() {
		return holdrelease;
	}

	public void setHoldrelease(boolean holdrelease) {
		this.holdrelease = holdrelease;
	}

	public String getHoldRls() {
		return holdRls;
	}

	public void setHoldRls(String holdRls) {
		this.holdRls = holdRls;
	}

	@AuditLoggable(fieldName = "WO No", displayName = "WO No")
	public String getWoNo() {
		return woNo;
	}

	public void setWoNo(String woNo) {
		this.woNo = woNo;
	}

	public String getCustomerapprovedate() {
		return customerapprovedate;
	}

	public void setCustomerapprovedate(String customerapprovedate) {
		this.customerapprovedate = customerapprovedate;
	}

	public String getRefQuotationNo() {
		return refQuotationNo;
	}

	public void setRefQuotationNo(String refQuotationNo) {
		this.refQuotationNo = refQuotationNo;
	}

	public String getModeofcrr() {
		return modeofcrr;
	}

	public void setModeofcrr(String modeofcrr) {
		this.modeofcrr = modeofcrr;
	}

	public String getFromYear() {
		return fromYear;
	}

	public void setFromYear(String fromYear) {
		this.fromYear = fromYear;
	}

	public String getToYear() {
		return toYear;
	}

	public void setToYear(String toYear) {
		this.toYear = toYear;
	}

	public String getSpecialCondition() {
		return specialCondition;
	}

	public void setSpecialCondition(String specialCondition) {
		this.specialCondition = specialCondition;
	}

	public String getRateRequestNo() {
		return rateRequestNo;
	}

	public void setRateRequestNo(String rateRequestNo) {
		this.rateRequestNo = rateRequestNo;
	}

	
	

	           
	

}