package com.feedertech.salesmktg.banbaplie;

import java.util.List;

public class BanIdbean {

	private int id;
	private String columnId;
	private String columnName;
	private String templateName;
	private String section;

	private String prefixes;
	
	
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
	private List<BanIdbean> invDetailData;
	private List<BanIdbean> containerDetails;
	private String containerId;
	private String polIso;

	private String podIso;
	private String weight;
	private String isocode;
	private String slotsize;
	private String polSequence;
	private String classNo;
	private String temp;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
	}

	public List<BanIdbean> getInvDetailData() {
		return invDetailData;
	}

	public void setInvDetailData(List<BanIdbean> invDetailData) {
		this.invDetailData = invDetailData;
	}

	public List<BanIdbean> getContainerDetails() {
		return containerDetails;
	}

	public void setContainerDetails(List<BanIdbean> containerDetails) {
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

	public String getClassNo() {
		return classNo;
	}

	public void setClassNo(String classNo) {
		this.classNo = classNo;
	}

	public String getTemp() {
		return temp;
	}

	public void setTemp(String temp) {
		this.temp = temp;
	}

	public String getPolSequence() {
		return polSequence;
	}

	public void setPolSequence(String polSequence) {
		this.polSequence = polSequence;
	}

	private static String vessel;
	private static String voyage;
	private String fileName;
	private String containerType;
	private String createdBy;
	private String createdDate;
	private String uploadType;

	private String blnumber;
	private String containerno;
	private String type;
	private String shippername;
	private String shipperaddress;
	private String consigneename;
	private String Consigneeaddress;
	private String notifiername;
	private String notifieraddress;
	private String origin;
	private String pol;
	private String pod;
	private String delivery;
	private String hscodes;
	private String commodityfull;
	private String filename;
	private String Vesselcode;
	private String voyageID;

	public String getVoyageID() {
		return voyageID;
	}

	public void setVoyageID(String voyageID) {
		this.voyageID = voyageID;
	}

	public static String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public static String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getContainerType() {
		return containerType;
	}

	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getUploadType() {
		return uploadType;
	}

	public void setUploadType(String uploadType) {
		this.uploadType = uploadType;
	}

	public String getBlnumber() {
		return blnumber;
	}

	public void setBlnumber(String blnumber) {
		this.blnumber = blnumber;
	}

	public String getContainerno() {
		return containerno;
	}

	public void setContainerno(String containerno) {
		this.containerno = containerno;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getShippername() {
		return shippername;
	}

	public void setShippername(String shippername) {
		this.shippername = shippername;
	}

	public String getShipperaddress() {
		return shipperaddress;
	}

	public void setShipperaddress(String shipperaddress) {
		this.shipperaddress = shipperaddress;
	}

	public String getConsigneename() {
		return consigneename;
	}

	public void setConsigneename(String consigneename) {
		this.consigneename = consigneename;
	}

	public String getConsigneeaddress() {
		return Consigneeaddress;
	}

	public void setConsigneeaddress(String consigneeaddress) {
		Consigneeaddress = consigneeaddress;
	}

	public String getNotifiername() {
		return notifiername;
	}

	public void setNotifiername(String notifiername) {
		this.notifiername = notifiername;
	}

	public String getNotifieraddress() {
		return notifieraddress;
	}

	public void setNotifieraddress(String notifieraddress) {
		this.notifieraddress = notifieraddress;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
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

	public String getDelivery() {
		return delivery;
	}

	public void setDelivery(String delivery) {
		this.delivery = delivery;
	}

	public String getHscodes() {
		return hscodes;
	}

	public void setHscodes(String hscodes) {
		this.hscodes = hscodes;
	}

	public String getCommodityfull() {
		return commodityfull;
	}

	public void setCommodityfull(String commodityfull) {
		this.commodityfull = commodityfull;
	}

	public String getPrefixes() {
		return prefixes;
	}

	public void setPrefixes(String prefixes) {
		this.prefixes = prefixes;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getVesselcode() {
		return Vesselcode;
	}

	public void setVesselcode(String vesselcode) {
		Vesselcode = vesselcode;
	}
}
