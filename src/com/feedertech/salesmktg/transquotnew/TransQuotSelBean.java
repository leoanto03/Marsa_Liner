package com.feedertech.salesmktg.transquotnew;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@AuditLoggableType(tableName = "T/S Quotation", formCode = "F0148")
public class TransQuotSelBean implements Serializable {

	String quotationNo;
	String quotatondt;
	String mloName;
	String createDate;
	String remarks;
	String validFrom;
	String validTill;
	String sector;
	String portCode;
	String portName;
	String portDesc;
	String mloshtname;
	String pod;
	String pol;
	String mlo;
	String validTo;
	String surCode;
	String surName;
	String containerTypeId;
	String containerTypeName;
	String mloCode;
	String payerCode;
	String payername;
	String sectorCode;
	String sectorName;
	String dataOfIssue;
	String dataOfIssues;
	String currencyCode;
	String paymentTerms;
	String paymentMode;
	String payerName;
	String exchangeRate;
	ArrayList charges;
	ArrayList chargesDetails;
	ArrayList potList;
	ArrayList serviceList;
	Object mloObj;
	int qpp_id;
	String active;
	String pot;
	String transhipPort;
	String pot1;
	String pot2;
	boolean oneOff;
	String termsofshipment;
	String quotationType;
	String vessel;
	String voyage;
	private String id;
	private String text;
	private String payerAddress;
	private String mloAddress;
	private String typeupdate;
	private String startDate;
	private String endDate;
	private String approveby;
	private String updateHistory;
	private String validRemarks;
	private String oldQuotation;
	private String subslot;
	private String slotname;
	private String createdby;
	private String createddt;
	private String modifiedby;
	private String modifieddt;
	private String tsData;
	private boolean allinrate;
	private String phcPayer;
	private String phcPayerName;
	private String custEmailId;
	private String reqStatus;
	private String created_quot_no;
	private String thcuqrpayer;
	private String thcjeapayer;
	private String customerapprovedate;
	String pot3;
	String pot4;
	private double qty1;
	private double qty2;
	private double qty3;
	private double rate1;
	private double rate2;
	private double rate3;
	private String activeportpair;
	private String approvedby;
	private String approveDate;
	private String invoiceDt;
	private boolean isprivate;
	private List<QuotationFileBean> files;
	private String poliso;
	private String podiso;
	private boolean prmoc;
	private boolean tsJalAc;
	private String compareRQ;
	private String containerType;
	private String containerTypeBilling;
	private boolean pcsInvoice;
	private boolean verify;
	private String createdDate;
	private String teus;
    private String pricingremarks;
    private String tremarks;
    private String newQuot;
    private List jvQuot;
    private String tendershare;
	private String status;
	private boolean jv;
	private String comments;
	private String woNo;
	private String projVolume;
	private String refQuotationNo;
	
	
   
	public String getProjVolume() {
		return projVolume;
	}

	public void setProjVolume(String projVolume) {
		this.projVolume = projVolume;
	}

	public String getComments() {
			return comments;
		}

		public void setComments(String comments) {
			this.comments = comments;
		}

	public boolean isJv() {
		return jv;
	}

	public void setJv(boolean jv) {
		this.jv = jv;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getContainerTypeBilling() {
	return containerTypeBilling;
}

public void setContainerTypeBilling(String containerTypeBilling) {
	this.containerTypeBilling = containerTypeBilling;
}

	public String getTendershare() {
	return tendershare;
}

public void setTendershare(String tendershare) {
	this.tendershare = tendershare;
}

	public List getJvQuot() {
	return jvQuot;
}

public void setJvQuot(List jvQuot) {
	this.jvQuot = jvQuot;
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
	ArrayList heading;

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

	public String getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public String getDataOfIssue() {
		return dataOfIssue;
	}

	public void setDataOfIssue(String dataOfIssue) {
		this.dataOfIssue = dataOfIssue;
	}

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

	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	public String getPortDesc() {
		return portDesc;
	}

	public void setPortDesc(String portDesc) {
		this.portDesc = portDesc;
	}

	public String getQuotationType() {
		return quotationType;
	}

	public void setQuotationType(String quotationType) {
		this.quotationType = quotationType;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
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

	public ArrayList getServiceList() {
		return serviceList;
	}

	public void setServiceList(ArrayList serviceList) {
		this.serviceList = serviceList;
	}

	public ArrayList getHeading() {
		return heading;
	}

	public void setHeading(ArrayList heading) {
		this.heading = heading;
	}

	public String getPayerAddress() {
		return payerAddress;
	}

	public void setPayerAddress(String payerAddress) {
		this.payerAddress = payerAddress;
	}

	public String getMloAddress() {
		return mloAddress;
	}

	public void setMloAddress(String mloAddress) {
		this.mloAddress = mloAddress;
	}

	/**
	 * @return the typeupdate
	 */
	public String getTypeupdate() {
		return typeupdate;
	}

	/**
	 * @param typeupdate
	 *            the typeupdate to set
	 */
	public void setTypeupdate(String typeupdate) {
		this.typeupdate = typeupdate;
	}

	/**
	 * @return the startDate
	 */
	public String getStartDate() {
		return startDate;
	}

	/**
	 * @return the endDate
	 */
	public String getEndDate() {
		return endDate;
	}

	/**
	 * @param startDate
	 *            the startDate to set
	 */
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	/**
	 * @param endDate
	 *            the endDate to set
	 */
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	/**
	 * @return the approveby
	 */
	public String getApproveby() {
		return approveby;
	}

	/**
	 * @param approveby
	 *            the approveby to set
	 */
	public void setApproveby(String approveby) {
		this.approveby = approveby;
	}

	/**
	 * @return the updateHistory
	 */
	public String getUpdateHistory() {
		return updateHistory;
	}

	/**
	 * @param updateHistory
	 *            the updateHistory to set
	 */
	public void setUpdateHistory(String updateHistory) {
		this.updateHistory = updateHistory;
	}

	/**
	 * @return the validRemarks
	 */
	public String getValidRemarks() {
		return validRemarks;
	}

	/**
	 * @param validRemarks
	 *            the validRemarks to set
	 */
	public void setValidRemarks(String validRemarks) {
		this.validRemarks = validRemarks;
	}

	public String getOldQuotation() {
		return oldQuotation;
	}

	public void setOldQuotation(String oldQuotation) {
		this.oldQuotation = oldQuotation;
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

	@AuditLoggable(fieldName = "TSQUOTDATA", displayName = "TSQUOTDATA")
	public String getTsData() {
		return tsData;
	}

	public void setTsData(String tsData) {
		this.tsData = tsData;
	}

	public boolean isAllinrate() {
		return allinrate;
	}

	public void setAllinrate(boolean allinrate) {
		this.allinrate = allinrate;
	}

	/**
	 * @return the phcPayer
	 */
	public String getPhcPayer() {
		return phcPayer;
	}

	/**
	 * @param phcPayer the phcPayer to set
	 */
	public void setPhcPayer(String phcPayer) {
		this.phcPayer = phcPayer;
	}

	public String getCustEmailId() {
		return custEmailId;
	}

	public void setCustEmailId(String custEmailId) {
		this.custEmailId = custEmailId;
	}

	public String getReqStatus() {
		return reqStatus;
	}

	public void setReqStatus(String reqStatus) {
		this.reqStatus = reqStatus;
	}

	public String getCreated_quot_no() {
		return created_quot_no;
	}

	public void setCreated_quot_no(String created_quot_no) {
		this.created_quot_no = created_quot_no;
	}

	public String getThcuqrpayer() {
		return thcuqrpayer;
	}

	public void setThcuqrpayer(String thcuqrpayer) {
		this.thcuqrpayer = thcuqrpayer;
	}

	public String getThcjeapayer() {
		return thcjeapayer;
	}

	public void setThcjeapayer(String thcjeapayer) {
		this.thcjeapayer = thcjeapayer;
	}

	public String getPot3() {
		return pot3;
	}

	public void setPot3(String pot3) {
		this.pot3 = pot3;
	}

	public String getPot4() {
		return pot4;
	}

	public void setPot4(String pot4) {
		this.pot4 = pot4;
	}

	public double getQty1() {
		return qty1;
	}

	public void setQty1(double qty1) {
		this.qty1 = qty1;
	}

	public double getQty2() {
		return qty2;
	}

	public void setQty2(double qty2) {
		this.qty2 = qty2;
	}

	public double getQty3() {
		return qty3;
	}

	public void setQty3(double qty3) {
		this.qty3 = qty3;
	}

	public double getRate1() {
		return rate1;
	}

	public void setRate1(double rate1) {
		this.rate1 = rate1;
	}

	public double getRate2() {
		return rate2;
	}

	public void setRate2(double rate2) {
		this.rate2 = rate2;
	}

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

	public String getInvoiceDt() {
		return invoiceDt;
	}

	public void setInvoiceDt(String invoiceDt) {
		this.invoiceDt = invoiceDt;
	}

	public boolean isIsprivate() {
		return isprivate;
	}

	public void setIsprivate(boolean isprivate) {
		this.isprivate = isprivate;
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

	public boolean isPrmoc() {
		return prmoc;
	}

	public void setPrmoc(boolean prmoc) {
		this.prmoc = prmoc;
	}

	public String getCompareRQ() {
		return compareRQ;
	}

	public void setCompareRQ(String compareRQ) {
		this.compareRQ = compareRQ;
	}

	public String getContainerType() {
		return containerType;
	}

	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	public boolean isVerify() {
		return verify;
	}

	public void setVerify(boolean verify) {
		this.verify = verify;
	}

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

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getTeus() {
		return teus;
	}

	public void setTeus(String teus) {
		this.teus = teus;
	}

	public String getPhcPayerName() {
		return phcPayerName;
	}

	public void setPhcPayerName(String phcPayerName) {
		this.phcPayerName = phcPayerName;
	}

	public String getPricingremarks() {
		return pricingremarks;
	}

	public void setPricingremarks(String pricingremarks) {
		this.pricingremarks = pricingremarks;
	}

	public String getNewQuot() {
		return newQuot;
	}

	public void setNewQuot(String newQuot) {
		this.newQuot = newQuot;
	}

	public String getTremarks() {
		return tremarks;
	}

	public void setTremarks(String tremarks) {
		this.tremarks = tremarks;
	}

	public boolean isTsJalAc() {
		return tsJalAc;
	}

	public void setTsJalAc(boolean tsJalAc) {
		this.tsJalAc = tsJalAc;
	}

	public boolean isPcsInvoice() {
		return pcsInvoice;
	}

	public void setPcsInvoice(boolean pcsInvoice) {
		this.pcsInvoice = pcsInvoice;
	}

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

	
}
