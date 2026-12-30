package com.feedertech.edi.ediTemplate;

import java.util.List;

public class EdiBean {

	private int id;
	private String columnId;
	private String columnName;
	private String templateName;
	private String section;

	private List<Object> detailData;
	private List<Object> customerData;

	private String invoiceNo;
	private String invoiceDate;
	private String customerName;
	private String payerName;
	private double totalamount;
	private double totalLocalamount;
	private String currency;
	private double exchangeRate;

	private String surName;
	private String surDesc;
	private double qty;
	private double rate;
	private List<EdiBean> invDetailData;
	private List<EdiBean> containerDetails;
	private String containerId;
	private String polIso;
	private String podIso;
	private String weight;
	private String isocode;
	private String slotsize;
	private String pol;
	private String pod;
	private String classNo;
	private String temp;
	
	private boolean diffcontainerId;
	private boolean diffpod;
	private boolean diffslotsize;
	private boolean diffweight;
	private boolean diffclassNo;
	private boolean difftemp;

	private String vessel;
	private String voyage;
	private String fileName;
	private String sailingDate;
	private String stowage;
	private String port;
	public String getVgm() {
		return vgm;
	}

	public void setVgm(String vgm) {
		this.vgm = vgm;
	}

	public String getWeightMethod() {
		return weightMethod;
	}

	public void setWeightMethod(String weightMethod) {
		this.weightMethod = weightMethod;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getSlotAc() {
		return slotAc;
	}

	public void setSlotAc(String slotAc) {
		this.slotAc = slotAc;
	}

	public String getSubSlot() {
		return subSlot;
	}

	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}

	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	public String getSlotLoss() {
		return slotLoss;
	}

	public void setSlotLoss(String slotLoss) {
		this.slotLoss = slotLoss;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getSigningParty() {
		return signingParty;
	}

	public void setSigningParty(String signingParty) {
		this.signingParty = signingParty;
	}

	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String getShipmentTerm() {
		return shipmentTerm;
	}

	public void setShipmentTerm(String shipmentTerm) {
		this.shipmentTerm = shipmentTerm;
	}
	
	private String type;
	private String vgm;
    private String weightMethod;
    private String fpod;
    private String polSeqNo;

   
    private String mlo;
    private String slotAc;
    private String subSlot;
    private String stack;
    private String slotLoss;
    private String remarks;
    private String signingParty;
    private String refNo;
    private String shipmentTerm;
    private String unNo;
	
	
	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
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

	public boolean isDiffcontainerId() {
		return diffcontainerId;
	}

	public void setDiffcontainerId(boolean diffcontainerId) {
		this.diffcontainerId = diffcontainerId;
	}

	public boolean isDiffpod() {
		return diffpod;
	}

	public void setDiffpod(boolean diffpod) {
		this.diffpod = diffpod;
	}

	public boolean isDiffslotsize() {
		return diffslotsize;
	}

	public void setDiffslotsize(boolean diffslotsize) {
		this.diffslotsize = diffslotsize;
	}

	public boolean isDiffweight() {
		return diffweight;
	}

	public void setDiffweight(boolean diffweight) {
		this.diffweight = diffweight;
	}

	public boolean isDiffclassNo() {
		return diffclassNo;
	}

	public void setDiffclassNo(boolean diffclassNo) {
		this.diffclassNo = diffclassNo;
	}

	public boolean isDifftemp() {
		return difftemp;
	}

	public void setDifftemp(boolean difftemp) {
		this.difftemp = difftemp;
	}

	public String getTemp() {
		return temp;
	}

	public void setTemp(String temp) {
		this.temp = temp;
	}

	public String getClassNo() {
		return classNo;
	}

	public void setClassNo(String classNo) {
		this.classNo = classNo;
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

	public List<Object> getDetailData() {
		return detailData;
	}

	public void setDetailData(List<Object> detailData) {
		this.detailData = detailData;
	}

	public List<Object> getCustomerData() {
		return customerData;
	}

	public void setCustomerData(List<Object> customerData) {
		this.customerData = customerData;
	}

	public String getColumnId() {
		return columnId;
	}

	public void setColumnId(String columnId) {
		this.columnId = columnId;
	}

	public String getColumnName() {
		return columnName;
	}

	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTemplateName() {
		return templateName;
	}

	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}

	public String getSection() {
		return section;
	}

	public void setSection(String section) {
		this.section = section;
	}

	private String ediInputDes;
	private String ediInputTex;
	private String ediInputSource;

	public String getEdiInputDes() {
		return ediInputDes;
	}

	public void setEdiInputDes(String ediInputDes) {
		this.ediInputDes = ediInputDes;
	}

	public String getEdiInputTex() {
		return ediInputTex;
	}

	public void setEdiInputTex(String ediInputTex) {
		this.ediInputTex = ediInputTex;
	}

	public String getEdiInputSource() {
		return ediInputSource;
	}

	public void setEdiInputSource(String ediInputSource) {
		this.ediInputSource = ediInputSource;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	public double getTotalamount() {
		return totalamount;
	}

	public void setTotalamount(double totalamount) {
		this.totalamount = totalamount;
	}

	public double getTotalLocalamount() {
		return totalLocalamount;
	}

	public void setTotalLocalamount(double totalLocalamount) {
		this.totalLocalamount = totalLocalamount;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public String getSurName() {
		return surName;
	}

	public void setSurName(String surName) {
		this.surName = surName;
	}

	public String getSurDesc() {
		return surDesc;
	}

	public void setSurDesc(String surDesc) {
		this.surDesc = surDesc;
	}

	public double getQty() {
		return qty;
	}

	public void setQty(double qty) {
		this.qty = qty;
	}

	public List<EdiBean> getInvDetailData() {
		return invDetailData;
	}

	public void setInvDetailData(List<EdiBean> invDetailData) {
		this.invDetailData = invDetailData;
	}

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
	}

	public List<EdiBean> getContainerDetails() {
		return containerDetails;
	}

	public void setContainerDetails(List<EdiBean> containerDetails) {
		this.containerDetails = containerDetails;
	}

	public String getContainerId() {
		return containerId;
	}

	public void setContainerId(String containerId) {
		this.containerId = containerId;
	}

	public String getPolIso() {
		return polIso;
	}

	public void setPolIso(String polIso) {
		this.polIso = polIso;
	}

	public String getPodIso() {
		return podIso;
	}

	public void setPodIso(String podIso) {
		this.podIso = podIso;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getIsocode() {
		return isocode;
	}

	public void setIsocode(String isocode) {
		this.isocode = isocode;
	}

	public String getSlotsize() {
		return slotsize;
	}

	public void setSlotsize(String slotsize) {
		this.slotsize = slotsize;
	}
	
	public boolean isDuplicate() {
		return duplicate;
	}

	public void setDuplicate(boolean duplicate) {
		this.duplicate = duplicate;
	}

	public boolean isMissing() {
		return missing;
	}

	public void setMissing(boolean missing) {
		this.missing = missing;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getStowage() {
		return stowage;
	}

	public void setStowage(String stowage) {
		this.stowage = stowage;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getUnNo() {
		return unNo;
	}

	public void setUnNo(String unNo) {
		this.unNo = unNo;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getPolSeqNo() {
		return polSeqNo;
	}

	public void setPolSeqNo(String polSeqNo) {
		this.polSeqNo = polSeqNo;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	private boolean duplicate;
	private boolean missing;

}
