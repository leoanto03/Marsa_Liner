package com.feedertech.finance.invoice.dfInvoice.copy;

import java.util.List;

public class DfInvoiceBean {

	private String freightInvoice;
	private String ref_no;
	private String slotCont;
	private String flsCont;
	private String period;
	private String quotation_no;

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
	private String voyageNo;

	private String deleted;
	private String deactivated;
	private String normal;
	private String status;
	private String type;
	private String dfjvnumber;
	private String dfreversejv;
	private String showType;
	
	
	
	public String getShowType() {
		return showType;
	}

	public void setShowType(String showType) {
		this.showType = showType;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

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

	 private String sectorId;
	private List sectorName;
	private List activityName;
	private List port;
	// private String portseq;
	private List slotAc;
	private String mloCode;
	private List blNo;
	private String qppId;
	private String pol;
	private String pod;
	private String pot;
	private String actualPayer;
	private String mlo;
	private String mloName;
	private String validTill;
	private String quotationNo;
	private List company;
	private String slot;
	private String sailingDate;
	private List quotation;
	private double usdamount;
	private double myramount;
	private String deleteMode;
	private String narration;
	private String accountHead;
	private String invoiceDt;
	private String quotNo;
	private String consol_quot; 

	private String allotedReceipt;

	
	public String getConsol_quot() {
		return consol_quot;
	}

	public void setConsol_quot(String consol_quot) {
		this.consol_quot = consol_quot;
	}

	public String getQuotNo() {
		return quotNo;
	}

	public void setQuotNo(String quotNo) {
		this.quotNo = quotNo;
	}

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
	private double bcAmount;
	private double tcAmount;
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
	private String sector;
	private String workOrder;
	private float totaAmt;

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
	private String reason;
	private String invoiceNo;
	private String quationNo;
	private String customer;

	private String printList;
	private String loadingId;
	private String fromDate;
	private String toDate;
	private String woNo;
	private boolean check;
	private int slNo;
	private String containerNo;
	private String excessno;
	private double excessamt;

	// private String totalRate;
	
	
	public String getExcessno() {
		return excessno;
	}

	public void setExcessno(String excessno) {
		this.excessno = excessno;
	}

	public double getExcessamt() {
		return excessamt;
	}

	public void setExcessamt(double excessamt) {
		this.excessamt = excessamt;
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

	public boolean getCheck() {
		return check;
	}

	public void setCheck(boolean check) {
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

	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getSectorId() {
		return sectorId;
	}

	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}

	public String getQppId() {
		return qppId;
	}

	public void setQppId(String qppId) {
		this.qppId = qppId;
	}

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	public String getAccountHead() {
		return accountHead;
	}

	public void setAccountHead(String accountHead) {
		this.accountHead = accountHead;
	}

	
	public String exno;



	public String getExno() {
		return exno;
	}

	public void setExno(String exno) {
		this.exno = exno;
	}
	
	private String filename;



	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}
	// public String getBlno() {
	// return blno;
	// }
	//
	// public void setBlno(String blno) {
	// this.blno = blno;
	// }

	public String getInvoiceDt() {
		return invoiceDt;
	}

	public void setInvoiceDt(String invoiceDt) {
		this.invoiceDt = invoiceDt;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getWorkOrder() {
		return workOrder;
	}

	public void setWorkOrder(String workOrder) {
		this.workOrder = workOrder;
	}

	public float getTotaAmt() {
		return totaAmt;
	}

	public void setTotaAmt(float totaAmt) {
		this.totaAmt = totaAmt;
	}

	public String getDfjvnumber() {
		return dfjvnumber;
	}

	public void setDfjvnumber(String dfjvnumber) {
		this.dfjvnumber = dfjvnumber;
	}

	public String getDfreversejv() {
		return dfreversejv;
	}

	public void setDfreversejv(String dfreversejv) {
		this.dfreversejv = dfreversejv;
	}

	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public String getQuotation_no() {
		return quotation_no;
	}

	public void setQuotation_no(String quotation_no) {
		this.quotation_no = quotation_no;
	}


}
