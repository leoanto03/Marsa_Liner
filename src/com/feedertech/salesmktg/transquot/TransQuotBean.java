package com.feedertech.salesmktg.transquot;

import java.io.Serializable;
import java.util.ArrayList;

public class TransQuotBean implements Serializable {

	String quotationNo;
	String quotatondt;
	String quotatondt1;
	private String holdRls;
	private boolean holdrelease;
	
	public String getHoldRls() {
		return holdRls;
	}

	public void setHoldRls(String holdRls) {
		this.holdRls = holdRls;
	}

	public boolean isHoldrelease() {
		return holdrelease;
	}

	public void setHoldrelease(boolean holdrelease) {
		this.holdrelease = holdrelease;
	}

	String mloName;
	String createDate;
	String remarks;
	String validFrom;
	String validTill;
	String validFrom1;
	String validTill1;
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
	private String oldQuotation;
	private String portIsoCode;
	private String loginuserlocation;
	private String approveby;
	private String activeportpair;
	private boolean isactive;
private String poliso;
private String podiso;
private String verifyflag;
private String prmocst;
private boolean prmoc;
private String validCreated;
private String loginempid;
private String vesselOptr;
private String mloCategory;
private String custCategory;
private String containerType;
private String tendershare;




	public String getTendershare() {
	return tendershare;
}

public void setTendershare(String tendershare) {
	this.tendershare = tendershare;
}

	public String getContainerType() {
	return containerType;
}

public void setContainerType(String containerType) {
	this.containerType = containerType;
}

	public String getCustCategory() {
	return custCategory;
}

public void setCustCategory(String custCategory) {
	this.custCategory = custCategory;
}

	public String getMloCategory() {
	return mloCategory;
}

public void setMloCategory(String mloCategory) {
	this.mloCategory = mloCategory;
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

	/**
	 * @return the oldQuotation
	 */
	public String getOldQuotation() {
		return oldQuotation;
	}

	/**
	 * @param oldQuotation
	 *            the oldQuotation to set
	 */
	public void setOldQuotation(String oldQuotation) {
		this.oldQuotation = oldQuotation;
	}

	public String getPortIsoCode() {
		return portIsoCode;
	}

	public void setPortIsoCode(String portIsoCode) {
		this.portIsoCode = portIsoCode;
	}

	public String getLoginuserlocation() {
		return loginuserlocation;
	}

	public void setLoginuserlocation(String loginuserlocation) {
		this.loginuserlocation = loginuserlocation;
	}

	public String getApproveby() {
		return approveby;
	}

	public void setApproveby(String approveby) {
		this.approveby = approveby;
	}

	public String getActiveportpair() {
		return activeportpair;
	}

	public void setActiveportpair(String activeportpair) {
		this.activeportpair = activeportpair;
	}

	public boolean isIsactive() {
		return isactive;
	}

	public void setIsactive(boolean isactive) {
		this.isactive = isactive;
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

	public String getVerifyflag() {
		return verifyflag;
	}

	public void setVerifyflag(String verifyflag) {
		this.verifyflag = verifyflag;
	}

	public String getPrmocst() {
		return prmocst;
	}

	public void setPrmocst(String prmocst) {
		this.prmocst = prmocst;
	}

	public boolean isPrmoc() {
		return prmoc;
	}

	public void setPrmoc(boolean prmoc) {
		this.prmoc = prmoc;
	}

	public String getValidCreated() {
		return validCreated;
	}

	public void setValidCreated(String validCreated) {
		this.validCreated = validCreated;
	}

	public String getLoginempid() {
		return loginempid;
	}

	public void setLoginempid(String loginempid) {
		this.loginempid = loginempid;
	}

	public String getVesselOptr() {
		return vesselOptr;
	}

	public void setVesselOptr(String vesselOptr) {
		this.vesselOptr = vesselOptr;
	}

	public String getQuotatondt1() {
		return quotatondt1;
	}

	public void setQuotatondt1(String quotatondt1) {
		this.quotatondt1 = quotatondt1;
	}

	public String getValidFrom1() {
		return validFrom1;
	}

	public void setValidFrom1(String validFrom1) {
		this.validFrom1 = validFrom1;
	}

	public String getValidTill1() {
		return validTill1;
	}

	public void setValidTill1(String validTill1) {
		this.validTill1 = validTill1;
	}

	 
}
