package com.feedertech.salesmktg.deadFreightProvision;

import java.util.ArrayList;
import java.util.List;

public class DeadFreightProvisionBean {

	private String quotationNo;
	private String journalVoucherNo;
	private String company;

	private String mloName;

	private String validFrom;
	private String validTill;

	private String validFrom1;
	private String validTill1;
	private String portCode;
	private String mloshtname;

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
	private String dfInvoiceNo;
	private String excessInvoiceNo;
	private boolean autoInvoice;

	private String currency;
	private String dfRate;
	private String vesselId;;
	private String voyage;
	private String dfFrom;
	private String remarks;
	private String dfTeus;
	private String dfptw;
	private String dfWeight;
	private String dfTo;
	private double dfAmount;
	private String mlo;

	private String service;
	private String pol;
	private String pod;
	private String polIso;
	private String podIso;
	private String subValidfroms;
	private String subValidTos;
	private String teus;
	private String weight;

	private String payerName;
	private String exchangeRate;
	private String operatorCode;

	private List polhdr;
	private List podhdr;
	private String holdRls;
	private boolean holdrelease;

	private String dftype;
	private String baf;
	private String bafDetails;
	private String customerName;
	private String type;
	private String premarks;
	private String exvol;
	private String option;
	private String mtRate;
	private String mtTeus;
	private String sailingDate;
	private String createdDate;
	private String oldQuotationNo;
	private String isDraft;

	ArrayList charges;
	ArrayList chargesDetails;
	ArrayList potList;
	Object mloObj;
	private int qpp_id;

	private String voyageId;
	private String perteusempty;
	private String perteusladen;
	List quotationList;

	List polList;
	List podList;
	List payerList;
	List mloList;
	List portList;
	private ArrayList handson;
	private ArrayList handsonweight;

	private String id;
	private String text;

	private String customer;
	private String startvoyage;
	private String endvoyage;
	private String dfEnd;
	private String active;
	private String fileName;
	private String filePath;
	private List files;
	private List<DeadFreightProvisionBeanFile> lBean;
	private String customerCode;
	private String sector;
	private double dfInvoiceAmt;
	private double excessInvoiceAmt;
	private String quotjv;
	private String dfinvoice;
	private String invoiceNo;
	private String invoiceAmt;
	
	private String invoiceVoy;
	private String invVoy;
	private String invNo;
	private String sport;
	private String alloctw;
	private String ldnRate;
	private String mtyRate;

	
	
	public String getAlloctw() {
		return alloctw;
	}

	public void setAlloctw(String alloctw) {
		this.alloctw = alloctw;
	}

	

	public String getLdnRate() {
		return ldnRate;
	}

	public void setLdnRate(String ldnRate) {
		this.ldnRate = ldnRate;
	}

	public String getMtyRate() {
		return mtyRate;
	}

	public void setMtyRate(String mtyRate) {
		this.mtyRate = mtyRate;
	}

	public String getSport() {
		return sport;
	}

	public void setSport(String sport) {
		this.sport = sport;
	}

	public String getInvoiceVoy() {
		return invoiceVoy;
	}

	public void setInvoiceVoy(String invoiceVoy) {
		this.invoiceVoy = invoiceVoy;
	}

	public String getInvVoy() {
		return invVoy;
	}

	public void setInvVoy(String invVoy) {
		this.invVoy = invVoy;
	}

	public String getInvNo() {
		return invNo;
	}

	public void setInvNo(String invNo) {
		this.invNo = invNo;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getInvoiceAmt() {
		return invoiceAmt;
	}

	public void setInvoiceAmt(String invoiceAmt) {
		this.invoiceAmt = invoiceAmt;
	}

	public String getDfptw() {
		return dfptw;
	}

	public void setDfptw(String dfptw) {
		this.dfptw = dfptw;
	}

	public String getDfinvoice() {
		return dfinvoice;
	}

	public void setDfinvoice(String dfinvoice) {
		this.dfinvoice = dfinvoice;
	}

	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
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

	public String getDfInvoiceNo() {
		return dfInvoiceNo;
	}

	public void setDfInvoiceNo(String dfInvoiceNo) {
		this.dfInvoiceNo = dfInvoiceNo;
	}

	public String getExcessInvoiceNo() {
		return excessInvoiceNo;
	}

	public void setExcessInvoiceNo(String excessInvoiceNo) {
		this.excessInvoiceNo = excessInvoiceNo;
	}

	public boolean isAutoInvoice() {
		return autoInvoice;
	}

	public void setAutoInvoice(boolean autoInvoice) {
		this.autoInvoice = autoInvoice;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getDfRate() {
		return dfRate;
	}

	public void setDfRate(String dfRate) {
		this.dfRate = dfRate;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getDfFrom() {
		return dfFrom;
	}

	public void setDfFrom(String dfFrom) {
		this.dfFrom = dfFrom;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getDfTeus() {
		return dfTeus;
	}

	public void setDfTeus(String dfTeus) {
		this.dfTeus = dfTeus;
	}

	public String getDfWeight() {
		return dfWeight;
	}

	public void setDfWeight(String dfWeight) {
		this.dfWeight = dfWeight;
	}

	public String getDfTo() {
		return dfTo;
	}

	public void setDfTo(String dfTo) {
		this.dfTo = dfTo;
	}

	

	public double getDfAmount() {
		return dfAmount;
	}

	public void setDfAmount(double dfAmount) {
		this.dfAmount = dfAmount;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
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

	public String getSubValidfroms() {
		return subValidfroms;
	}

	public void setSubValidfroms(String subValidfroms) {
		this.subValidfroms = subValidfroms;
	}

	public String getSubValidTos() {
		return subValidTos;
	}

	public void setSubValidTos(String subValidTos) {
		this.subValidTos = subValidTos;
	}

	public String getTeus() {
		return teus;
	}

	public void setTeus(String teus) {
		this.teus = teus;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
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

	public String getOperatorCode() {
		return operatorCode;
	}

	public void setOperatorCode(String operatorCode) {
		this.operatorCode = operatorCode;
	}

	public List getPolhdr() {
		return polhdr;
	}

	public void setPolhdr(List polhdr) {
		this.polhdr = polhdr;
	}

	public List getPodhdr() {
		return podhdr;
	}

	public void setPodhdr(List podhdr) {
		this.podhdr = podhdr;
	}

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

	public String getDftype() {
		return dftype;
	}

	public void setDftype(String dftype) {
		this.dftype = dftype;
	}

	public String getBaf() {
		return baf;
	}

	public void setBaf(String baf) {
		this.baf = baf;
	}

	public String getBafDetails() {
		return bafDetails;
	}

	public void setBafDetails(String bafDetails) {
		this.bafDetails = bafDetails;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getPremarks() {
		return premarks;
	}

	public void setPremarks(String premarks) {
		this.premarks = premarks;
	}

	public String getExvol() {
		return exvol;
	}

	public void setExvol(String exvol) {
		this.exvol = exvol;
	}

	public String getOption() {
		return option;
	}

	public void setOption(String option) {
		this.option = option;
	}

	public String getMtRate() {
		return mtRate;
	}

	public void setMtRate(String mtRate) {
		this.mtRate = mtRate;
	}

	public String getMtTeus() {
		return mtTeus;
	}

	public void setMtTeus(String mtTeus) {
		this.mtTeus = mtTeus;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getOldQuotationNo() {
		return oldQuotationNo;
	}

	public void setOldQuotationNo(String oldQuotationNo) {
		this.oldQuotationNo = oldQuotationNo;
	}

	public String getIsDraft() {
		return isDraft;
	}

	public void setIsDraft(String isDraft) {
		this.isDraft = isDraft;
	}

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

	public ArrayList getPotList() {
		return potList;
	}

	public void setPotList(ArrayList potList) {
		this.potList = potList;
	}

	public Object getMloObj() {
		return mloObj;
	}

	public void setMloObj(Object mloObj) {
		this.mloObj = mloObj;
	}

	public int getQpp_id() {
		return qpp_id;
	}

	public void setQpp_id(int qpp_id) {
		this.qpp_id = qpp_id;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getPerteusempty() {
		return perteusempty;
	}

	public void setPerteusempty(String perteusempty) {
		this.perteusempty = perteusempty;
	}

	public String getPerteusladen() {
		return perteusladen;
	}

	public void setPerteusladen(String perteusladen) {
		this.perteusladen = perteusladen;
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

	public List getPortList() {
		return portList;
	}

	public void setPortList(List portList) {
		this.portList = portList;
	}

	public ArrayList getHandson() {
		return handson;
	}

	public void setHandson(ArrayList handson) {
		this.handson = handson;
	}

	public ArrayList getHandsonweight() {
		return handsonweight;
	}

	public void setHandsonweight(ArrayList handsonweight) {
		this.handsonweight = handsonweight;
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

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getStartvoyage() {
		return startvoyage;
	}

	public void setStartvoyage(String startvoyage) {
		this.startvoyage = startvoyage;
	}

	public String getEndvoyage() {
		return endvoyage;
	}

	public void setEndvoyage(String endvoyage) {
		this.endvoyage = endvoyage;
	}

	public String getDfEnd() {
		return dfEnd;
	}

	public void setDfEnd(String dfEnd) {
		this.dfEnd = dfEnd;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public List getFiles() {
		return files;
	}

	public void setFiles(List files) {
		this.files = files;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public List<DeadFreightProvisionBeanFile> getlBean() {
		return lBean;
	}

	public void setlBean(List<DeadFreightProvisionBeanFile> lBean) {
		this.lBean = lBean;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public double getDfInvoiceAmt() {
		return dfInvoiceAmt;
	}

	public void setDfInvoiceAmt(double dfInvoiceAmt) {
		this.dfInvoiceAmt = dfInvoiceAmt;
	}

	public double getExcessInvoiceAmt() {
		return excessInvoiceAmt;
	}

	public void setExcessInvoiceAmt(double excessInvoiceAmt) {
		this.excessInvoiceAmt = excessInvoiceAmt;
	}

	public String getJournalVoucherNo() {
		return journalVoucherNo;
	}

	public void setJournalVoucherNo(String journalVoucherNo) {
		this.journalVoucherNo = journalVoucherNo;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	

	public String getQuotjv() {
		return quotjv;
	}

	public void setQuotjv(String quotjv) {
		this.quotjv = quotjv;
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
}
