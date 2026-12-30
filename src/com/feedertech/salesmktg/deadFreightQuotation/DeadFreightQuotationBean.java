package com.feedertech.salesmktg.deadFreightQuotation;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "df_quotation", formCode = "F0222")
public class DeadFreightQuotationBean implements Serializable {

	private String quotationNo;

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
	private String dfWeight;
	private String dfTo;
	private String dfAmount;
	private String mlo;

	private String service;
	private String pol;
	private String pod;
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
	private String ptrTeus;
	private String sailingDate;
	private String createdDate;
	private String oldQuotationNo;
	private String isDraft;
	private String dftues;
	
	private String holdBy;
	private String holdDate;
	private String releaseBy;
	private String releaseDate;
	
	private String cnNo;
	private String dbNo;
	private String cnNoExc;
	private String dbNoExc;
	private String refQuote;
	
	public String createdby;
	public String approvedby;
	public String approveddate;
	public String excessinvdate;
	public String dfinvdate;
	private String startport;
	private String status;
	private String isFileAtta; 
	private boolean splQuote;
	private String completionDate;
	private String validFromMonth;
	private String validToMonth;
	private String dfExcTeus;
	
	private String fromYear;
	private String toYear;
	
	
	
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

	public String getDfExcTeus() {
		return dfExcTeus;
	}

	public void setDfExcTeus(String dfExcTeus) {
		this.dfExcTeus = dfExcTeus;
	}

	public String getCompletionDate() {
		return completionDate;
	}

	public void setCompletionDate(String completionDate) {
		this.completionDate = completionDate;
	}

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

	public boolean isSplQuote() {
		return splQuote;
	}

	public void setSplQuote(boolean splQuote) {
		this.splQuote = splQuote;
	}

	public String getIsFileAtta() {
		return isFileAtta;
	}

	public void setIsFileAtta(String isFileAtta) {
		this.isFileAtta = isFileAtta;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStartport() {
		return startport;
	}

	public void setStartport(String startport) {
		this.startport = startport;
	}

	public String getCreatedby() {
		return createdby;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	public String getApprovedby() {
		return approvedby;
	}

	public void setApprovedby(String approvedby) {
		this.approvedby = approvedby;
	}

	public String getApproveddate() {
		return approveddate;
	}

	public void setApproveddate(String approveddate) {
		this.approveddate = approveddate;
	}

	public String getExcessinvdate() {
		return excessinvdate;
	}

	public void setExcessinvdate(String excessinvdate) {
		this.excessinvdate = excessinvdate;
	}

	public String getDfinvdate() {
		return dfinvdate;
	}

	public void setDfinvdate(String dfinvdate) {
		this.dfinvdate = dfinvdate;
	}

	public String getRefQuote() {
		return refQuote;
	}

	public void setRefQuote(String refQuote) {
		this.refQuote = refQuote;
	}

	public String getCnNoExc() {
		return cnNoExc;
	}

	public void setCnNoExc(String cnNoExc) {
		this.cnNoExc = cnNoExc;
	}

	public String getDbNoExc() {
		return dbNoExc;
	}

	public void setDbNoExc(String dbNoExc) {
		this.dbNoExc = dbNoExc;
	}

	public String getCnNo() {
		return cnNo;
	}

	public void setCnNo(String cnNo) {
		this.cnNo = cnNo;
	}

	public String getDbNo() {
		return dbNo;
	}

	public void setDbNo(String dbNo) {
		this.dbNo = dbNo;
	}

	public String getPtrTeus() {
		return ptrTeus;
	}

	public void setPtrTeus(String ptrTeus) {
		this.ptrTeus = ptrTeus;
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

	public String getDfWeight() {
		return dfWeight;
	}

	public void setDfWeight(String dfWeight) {
		this.dfWeight = dfWeight;
	}

	public String getOption() {
		return option;
	}

	public void setOption(String option) {
		this.option = option;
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

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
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

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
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

	public String getOperatorCode() {
		return operatorCode;
	}

	public void setOperatorCode(String operatorCode) {
		this.operatorCode = operatorCode;
	}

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
	private List delfiles;
	private List<DeadFreightQuotationBeanFile> lBean;
	private String customerCode;
	private String sector;
	private double dfInvoiceAmt;
	private double excessInvoiceAmt;
	
	
	

	public List getDelfiles() {
		return delfiles;
	}

	public void setDelfiles(List delfiles) {
		this.delfiles = delfiles;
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

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public List getFiles() {
		return files;
	}

	public void setFiles(List files) {
		this.files = files;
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

	public List<DeadFreightQuotationBeanFile> getlBean() {
		return lBean;
	}

	public void setlBean(List<DeadFreightQuotationBeanFile> lBean) {
		this.lBean = lBean;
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

	@AuditLoggable(fieldName = "surchage_id", displayName = "Types of Charges")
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

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@AuditLoggable(fieldName = "rate", displayName = "DF Rate")
	public String getDfRate() {
		return dfRate;
	}

	public void setDfRate(String dfRate) {
		this.dfRate = dfRate;
	}

	@AuditLoggable(fieldName = "voyage_id", displayName = "Voyage")
	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	@AuditLoggable(fieldName = "from_dr", displayName = "DF From")
	public String getDfFrom() {
		return dfFrom;
	}

	public void setDfFrom(String dfFrom) {
		this.dfFrom = dfFrom;
	}

	@AuditLoggable(fieldName = "remarks", displayName = "Remarks")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@AuditLoggable(fieldName = "df_teus", displayName = "DF Teus")
	public String getDfTeus() {
		return dfTeus;
	}

	public void setDfTeus(String dfTeus) {
		this.dfTeus = dfTeus;
	}

	@AuditLoggable(fieldName = "to_dt", displayName = "To Date")
	public String getDfTo() {
		return dfTo;
	}

	public void setDfTo(String dfTo) {
		this.dfTo = dfTo;
	}

	@AuditLoggable(fieldName = "df_amount", displayName = "DF Amount")
	public String getDfAmount() {
		return dfAmount;
	}

	public void setDfAmount(String dfAmount) {
		this.dfAmount = dfAmount;
	}

	@AuditLoggable(fieldName = "mlo_id", displayName = "Customer")
	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	@AuditLoggable(fieldName = "sector", displayName = "Sector")
	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	@AuditLoggable(fieldName = "pol", displayName = "Pol")
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	@AuditLoggable(fieldName = "pod", displayName = "Pod")
	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	@AuditLoggable(fieldName = "valid_from", displayName = "Valid From")
	public String getSubValidfroms() {
		return subValidfroms;
	}

	public void setSubValidfroms(String subValidfroms) {
		this.subValidfroms = subValidfroms;
	}

	@AuditLoggable(fieldName = "valid_till", displayName = "Valid To")
	public String getSubValidTos() {
		return subValidTos;
	}

	public void setSubValidTos(String subValidTos) {
		this.subValidTos = subValidTos;
	}

	@AuditLoggable(fieldName = "teus", displayName = "Tues")
	public String getTeus() {
		return teus;
	}

	public void setTeus(String teus) {
		this.teus = teus;
	}

	@AuditLoggable(fieldName = "weight", displayName = "Weight")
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

	@AuditLoggable(fieldName = "per_due_empty", displayName = "Per Tues For Empty")
	public String getPerteusempty() {
		return perteusempty;
	}

	public void setPerteusempty(String perteusempty) {
		this.perteusempty = perteusempty;
	}

	@AuditLoggable(fieldName = "per_tue_laden", displayName = "Per Tues For Laden")
	public String getPerteusladen() {
		return perteusladen;
	}

	public void setPerteusladen(String perteusladen) {
		this.perteusladen = perteusladen;
	}

	public List getPortList() {
		return portList;
	}

	public void setPortList(List portList) {
		this.portList = portList;
	}
	@AuditLoggable(fieldName = "customer", displayName = "customer")
	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}
	@AuditLoggable(fieldName = "START VOYAGE", displayName = "START VOYAGE")
	public String getStartvoyage() {
		return startvoyage;
	}

	public void setStartvoyage(String startvoyage) {
		this.startvoyage = startvoyage;
	}
	@AuditLoggable(fieldName = "END VOYAGE", displayName = "END VOYAGE")

	public String getEndvoyage() {
		return endvoyage;
	}

	public void setEndvoyage(String endvoyage) {
		this.endvoyage = endvoyage;
	}
	@AuditLoggable(fieldName = "END DATE", displayName = "END DATE")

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

	public boolean isAutoInvoice() {
		return autoInvoice;
	}

	public void setAutoInvoice(boolean autoInvoice) {
		this.autoInvoice = autoInvoice;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getDfInvoiceNo() {
		return dfInvoiceNo;
	}

	public void setDfInvoiceNo(String dfInvoiceNo) {
		this.dfInvoiceNo = dfInvoiceNo;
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

	public String getExcessInvoiceNo() {
		return excessInvoiceNo;
	}

	public void setExcessInvoiceNo(String excessInvoiceNo) {
		this.excessInvoiceNo = excessInvoiceNo;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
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

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getDftues() {
		return dftues;
	}

	public void setDftues(String dftues) {
		this.dftues = dftues;
	}

	public String getHoldBy() {
		return holdBy;
	}

	public void setHoldBy(String holdBy) {
		this.holdBy = holdBy;
	}

	public String getHoldDate() {
		return holdDate;
	}

	public void setHoldDate(String holdDate) {
		this.holdDate = holdDate;
	}

	public String getReleaseBy() {
		return releaseBy;
	}

	public void setReleaseBy(String releaseBy) {
		this.releaseBy = releaseBy;
	}

	public String getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(String releaseDate) {
		this.releaseDate = releaseDate;
	}

}
