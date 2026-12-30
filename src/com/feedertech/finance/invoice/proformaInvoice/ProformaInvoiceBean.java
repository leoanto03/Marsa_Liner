package com.feedertech.finance.invoice.proformaInvoice;

import java.util.List;

public class ProformaInvoiceBean {

	private String freightInvoice;
	private String ref_no;
	private String slotCont;
	private String flsCont;

	public String getCreated_dt() {
		return created_dt;
	}

	public void setCreated_dt(String created_dt) {
		this.created_dt = created_dt;
	}

	private String createdBy;
	private String userId;
	private String invoiceDate;
	private String invoiceDate1;
	
	
	private String created_dt;
	private String vessel;
	private String voyage;
	private List vesselname;
	private List voyageNo;

	private String deleted;
	private String deactivated;
	private String normal;
	public String getDeleted() {
		return deleted;
	}

	public void setDeleted(String deleted) {
		this.deleted = deleted;
	}

	public String getDeactivated() {
		return deactivated;
	}

	public void setDeactivated(String deactivated) {
		this.deactivated = deactivated;
	}

	public String getNormal() {
		return normal;
	}

	public void setNormal(String normal) {
		this.normal = normal;
	}

	// private String sectorId;
	private List sectorName;
	private List activityName;
	private List port;
	// private String portseq;
	private List slotAc;
	private String mloCode;
	private List mloName;
	private List blNo;
	private String pol;
	private String pod;
	private String pot;
	private String actualPayer;
	private String mlo;
	private String validTill;
	private String quotationNo;
	private List company;
	private String slot;
	private String sailingDate;
	private List quotation;
	private double usdamount;
	private double myramount;
	private String deleteMode;

	private String allotedReceipt;

	public String getAllotedReceipt() {
		return allotedReceipt;
	}

	public void setAllotedReceipt(String allotedReceipt) {
		this.allotedReceipt = allotedReceipt;
	}

	public double getUsdamount() {
		return usdamount;
	}

	public void setUsdamount(double usdamount) {
		this.usdamount = usdamount;
	}

	public double getMyramount() {
		return myramount;
	}

	public void setMyramount(double myramount) {
		this.myramount = myramount;
	}

	// private String payerId;
	private String payerCode;
	private String remarks;
	private String mloNameQuo;
	private String payerName;
	private String currency;
	private double exchangeRate;
	private String currencyFrom;
	private String currencyTo;
	private String msg;
	// private String containerId;
	// private String containerNam;
	private String surChrgId;
	private String surChrgNam;
	private List rateList;
	private boolean active;
	private String select;
	private float total;

	private String id;
	private String text;
	private String companyName;
	private String companyCode;
	private String validInvcDate;
	private String year;
	private String vesselid;
	private String voyageCode;
	private String service;
	private String activity;
	private String polPort;
	private String slotId;
	private String customerMlo;
	private String blno;
	private String otherblno;
	private String reason;
	private String invoiceNo;
	private String quationNo;
	private String customer;

	private String printList;
	private String loadingId;
	private String fromDate;
	private String toDate;
	private String woNo;
	private String check;

	// private String totalRate;
	private int slNo;

	private String containerNo;
	
	

	public String getOtherblno() {
		return otherblno;
	}

	public void setOtherblno(String otherblno) {
		this.otherblno = otherblno;
	}

	public String getContainerNo() {
		return containerNo;
	}

	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}

	public List getQuotation() {
		return quotation;
	}

	public void setQuotation(List quotation) {
		this.quotation = quotation;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public int getSlNo() {
		return slNo;
	}

	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}

	// public String getTotalRate() {
	// return totalRate;
	// }
	//
	// public void setTotalRate(String totalRate) {
	// this.totalRate = totalRate;
	// }

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getActivity() {
		return activity;
	}

	public void setActivity(String activity) {
		this.activity = activity;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getValidInvcDate() {
		return validInvcDate;
	}

	public void setValidInvcDate(String validInvcDate) {
		this.validInvcDate = validInvcDate;
	}

	public String getVesselid() {
		return vesselid;
	}

	public void setVesselid(String vesselid) {
		this.vesselid = vesselid;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public String getPolPort() {
		return polPort;
	}

	public void setPolPort(String polPort) {
		this.polPort = polPort;
	}

	public String getSlotId() {
		return slotId;
	}

	public void setSlotId(String slotId) {
		this.slotId = slotId;
	}

	public String getCustomerMlo() {
		return customerMlo;
	}

	public void setCustomerMlo(String customerMlo) {
		this.customerMlo = customerMlo;
	}

	public String getBlno() {
		return blno;
	}

	public void setBlno(String blno) {
		this.blno = blno;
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

	// public String getVesselid() {
	// return vesselid;
	// }
	//
	// public void setVesselid(String vesselid) {
	// this.vesselid = vesselid;
	// }

	public List getRateList() {
		return rateList;
	}

	public void setRateList(List rateList) {
		this.rateList = rateList;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public float getTotal() {
		return total;
	}

	public void setTotal(float total) {
		this.total = total;
	}

	public String getSelect() {
		return select;
	}

	public void setSelect(String select) {
		this.select = select;
	}

	public String getSurChrgNam() {
		return surChrgNam;
	}

	public void setSurChrgNam(String surChrgNam) {
		this.surChrgNam = surChrgNam;
	}

	public String getSurChrgId() {
		return surChrgId;
	}

	public void setSurChrgId(String surChrgId) {
		this.surChrgId = surChrgId;
	}

	// public String getContainerId() {
	// return containerId;
	// }
	//
	// public void setContainerId(String containerId) {
	// this.containerId = containerId;
	// }
	//
	// public String getContainerNam() {
	// return containerNam;
	// }
	//
	// public void setContainerNam(String containerNam) {
	// this.containerNam = containerNam;
	// }

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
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

	public String getCurrencyFrom() {
		return currencyFrom;
	}

	public void setCurrencyFrom(String currencyFrom) {
		this.currencyFrom = currencyFrom;
	}

	public String getCurrencyTo() {
		return currencyTo;
	}

	public void setCurrencyTo(String currencyTo) {
		this.currencyTo = currencyTo;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	public String getMloNameQuo() {
		return mloNameQuo;
	}

	public void setMloNameQuo(String mloNameQuo) {
		this.mloNameQuo = mloNameQuo;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	// public String getPayerId() {
	// return payerId;
	// }
	//
	// public void setPayerId(String payerId) {
	// this.payerId = payerId;
	// }

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public List getCompany() {
		return company;
	}

	public void setCompany(List company) {
		this.company = company;
	}

	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

	public String getValidTill() {
		return validTill;
	}

	public void setValidTill(String validTill) {
		this.validTill = validTill;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getActualPayer() {
		return actualPayer;
	}

	public void setActualPayer(String actualPayer) {
		this.actualPayer = actualPayer;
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

	public String getPot() {
		return pot;
	}

	public void setPot(String pot) {
		this.pot = pot;
	}

	public List getBlNo() {
		return blNo;
	}

	public void setBlNo(List blNo) {
		this.blNo = blNo;
	}

	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	public List getMloName() {
		return mloName;
	}

	public void setMloName(List mloName) {
		this.mloName = mloName;
	}

	public List getSlotAc() {
		return slotAc;
	}

	public void setSlotAc(List slotAc) {
		this.slotAc = slotAc;
	}

	// public String getPortseq() {
	// return portseq;
	// }
	//
	// public void setPortseq(String portseq) {
	// this.portseq = portseq;
	// }

	public List getPort() {
		return port;
	}

	public void setPort(List port) {
		this.port = port;
	}

	// public String getSectorId() {
	// return sectorId;
	// }
	//
	// public void setSectorId(String sectorId) {
	// this.sectorId = sectorId;
	// }

	public List getSectorName() {
		return sectorName;
	}

	public void setSectorName(List sectorName) {
		this.sectorName = sectorName;
	}

	public List getActivityName() {
		return activityName;
	}

	public void setActivityName(List activityName) {
		this.activityName = activityName;
	}

	public List getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(List voyageNo) {
		this.voyageNo = voyageNo;
	}

	public List getVesselname() {
		return vesselname;
	}

	public void setVesselname(List vesselname) {
		this.vesselname = vesselname;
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

	public String getQuationNo() {
		return quationNo;
	}

	public void setQuationNo(String quationNo) {
		this.quationNo = quationNo;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getPrintList() {
		return printList;
	}

	public void setPrintList(String printList) {
		this.printList = printList;
	}

	public String getLoadingId() {
		return loadingId;
	}

	public void setLoadingId(String loadingId) {
		this.loadingId = loadingId;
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

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getSlotCont() {
		return slotCont;
	}

	public void setSlotCont(String slotCont) {
		this.slotCont = slotCont;
	}

	public String getFlsCont() {
		return flsCont;
	}

	public void setFlsCont(String flsCont) {
		this.flsCont = flsCont;
	}

	public String getWoNo() {
		return woNo;
	}

	public void setWoNo(String woNo) {
		this.woNo = woNo;
	}

	public String getCheck() {
		return check;
	}

	public void setCheck(String check) {
		this.check = check;
	}

	public String getRef_no() {
		return ref_no;
	}

	public void setRef_no(String ref_no) {
		this.ref_no = ref_no;
	}

	public String getFreightInvoice() {
		return freightInvoice;
	}

	public void setFreightInvoice(String freightInvoice) {
		this.freightInvoice = freightInvoice;
	}

	public String getDeleteMode() {
		return deleteMode;
	}

	public void setDeleteMode(String deleteMode) {
		this.deleteMode = deleteMode;
	}

	public String getInvoiceDate1() {
		return invoiceDate1;
	}

	public void setInvoiceDate1(String invoiceDate1) {
		this.invoiceDate1 = invoiceDate1;
	}

	// public String getBlno() {
	// return blno;
	// }
	//
	// public void setBlno(String blno) {
	// this.blno = blno;
	// }

}
