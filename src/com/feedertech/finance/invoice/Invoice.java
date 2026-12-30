package com.feedertech.finance.invoice;

import java.math.BigDecimal;
import java.util.List;

public class Invoice {
	
	private String vatCode;
	private String vatPercent;
	private boolean vatLine;
	private double vatAed;
	private double vatUsd;
	private String taxNo;
	private String vatno;
	private String vatTax;
	private String sTax;
	private String sbcTax;
	private String kkcTax;
	private String gstTax;
	
	private String vatTaxAmount;
	private String sTaxAmount;
	private String sbcTaxAmount;
	private String kkcTaxAmount;
	private String gstTaxAmount;
	
	private String vatTaxAmountUsd;
	private String sTaxAmountUsd;
	private String sbcTaxAmountUsd;
	private String kkcTaxAmountUsd;
	private String gstTaxAmountUsd;
	
	private String payTotalAmount;
	private String payTotalAmountUsd;
	
	private String sector;
	private String sectorCode;
	private String sectorName;
	private String customerId;
	private String companyName;

	private String quotNo;
	private String remarks;
	private String quotValidFrom;
	private String quotValidTo;

	private int mtQty;
	private int ldnQty;
	private int totQty;

	private String mtAmt;
	private String ldnAmt;
	private String totalAmt;
	private String totalLocalAmt;
	private String totalAedlAmt;
	private Boolean allInRate;


	public String getTotalAedlAmt() {
		return totalAedlAmt;
	}

	public void setTotalAedlAmt(String totalAedlAmt) {
		this.totalAedlAmt = totalAedlAmt;
	}

	private int m20;
	private int m40;
	private int m45;

	private int d20;
	private int d40;
	private int d45;

	private int r20;
	private int r40;

	private int oog20;
	private int oog40;

	private int rI20;
	private int rI40;
	
	private int flexi20;
	private int flexi40;
	
	private int im5120;
	private int im5140;
	
	private int oogSl;

	private BigDecimal m20rate;
	private BigDecimal m40rate;
	private BigDecimal m45rate;

	private BigDecimal d20rate;
	private BigDecimal d40rate;
	private BigDecimal d45rate;

	private BigDecimal r20rate;
	private BigDecimal r40rate;

	private BigDecimal oog20rate;
	private BigDecimal oog40rate;

	private BigDecimal rI20rate;
	private BigDecimal rI40rate;
	
	private BigDecimal flexi20rate;
	private BigDecimal flexi40rate;
	
	private BigDecimal im5120rate;
	private BigDecimal im5140rate;
	
	private BigDecimal oogSlrate;

	private String lpoFlag;
	private String lpo;
	private String coBean;
	private String coBeanFlag;
	private String title;
	private int slNo;
	private String phoneNo;
	private String paymentCenter;
	private String invoiceno;
	private String invoiceDate;
	private String comapnyName;
	private String address1;
	private String address2;
	private String faxno;
	private String officeTelephone;
	private String currency;
	private double exchangeRate;
	private double total;
	private double amttotal;
	private String agent;
	private String agentShortName;
	private String payerId;
	private String payerCountryId;
	private String customer;
	private String voyage;
	private String vessel;
	private String blno;
	private String otherbl;
	private String sailingdate;
	private String aedwords;
	private String usdwords;
	private String inrwords;

	public String getInrwords() {
		return inrwords;
	}

	public void setInrwords(String inrwords) {
		this.inrwords = inrwords;
	}

	private String strTotalAED;
	public String getStrTotalLocalAmount() {
		return strTotalLocalAmount;
	}

	public void setStrTotalLocalAmount(String strTotalLocalAmount) {
		this.strTotalLocalAmount = strTotalLocalAmount;
	}

	private String strTotalLocalAmount;

	private double strTotalLocal;



	public double getStrTotalLocal() {
		return strTotalLocal;
	}

	public void setStrTotalLocal(double strTotalLocal) {
		this.strTotalLocal = strTotalLocal;
	}

	private String strTotalUSD;
	private String locationName;
	private String officeName;
	private String footeraddr;
	private String footerphno;
	private String footerfaxno;
	private String footermail;
	private String locationId;

	private String invoiceId;

	private String portSeq;

	private String invoiceNo;

	private String customerName;
	private String payerName;
	private double totalamount;
	private double totalLocalamount;

	private String surName;
	private String surDesc;
	private double qty;
	private double rate;
	private List<Invoice> invDetailData;

	private String containerId;
	private String slot_msg_dtl_id;
	private String polIso;
	private String podIso;
	private String weight;
	private String isocode;
	private String slotsize;
	private String slInvLocation;
	private String invCreatedUser;
	private String woNo;
	private String deptName;
	private String dischargeDate;
	private String conType;
	private String conSize;
	private String dc;
	private String dcimco;
	private String oog;
	private String mt;
	private String imco;
	private String rf;
	private String flexi;
	private String curType;
	private String containerNo;
	private String conType1;
	private Integer containerTypeId;
	
	private String email;
	private String podChk;
	
	private String checkGSTDate;
	
	private String checkVATDate;
	private String lumpsum_rate;
	private String schLeg;
	private boolean ssinvoice;
	private String polcheck;
	private String podcheck;
	
	

	
	public String getPolcheck() {
		return polcheck;
	}

	public void setPolcheck(String polcheck) {
		this.polcheck = polcheck;
	}

	public String getPodcheck() {
		return podcheck;
	}

	public void setPodcheck(String podcheck) {
		this.podcheck = podcheck;
	}

	public String getOtherbl() {
		return otherbl;
	}

	public void setOtherbl(String otherbl) {
		this.otherbl = otherbl;
	}

	public boolean isSsinvoice() {
		return ssinvoice;
	}

	public void setSsinvoice(boolean ssinvoice) {
		this.ssinvoice = ssinvoice;
	}

	public String getLumpsum_rate() {
		return lumpsum_rate;
	}

	public void setLumpsum_rate(String lumpsum_rate) {
		this.lumpsum_rate = lumpsum_rate;
	}

	private List<Invoice> containerDetails;
	
	private List<Invoice> conChargesList;

	public String getInvoiceno() {
		return invoiceno;
	}

	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public String getComapnyName() {
		return comapnyName;
	}

	public void setComapnyName(String comapnyName) {
		this.comapnyName = comapnyName;
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getFaxno() {
		return faxno;
	}

	public void setFaxno(String faxno) {
		this.faxno = faxno;
	}

	public String getOfficeTelephone() {
		return officeTelephone;
	}

	public void setOfficeTelephone(String officeTelephone) {
		this.officeTelephone = officeTelephone;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public double getAmttotal() {
		return amttotal;
	}

	public void setAmttotal(double amttotal) {
		this.amttotal = amttotal;
	}

	public String getAgent() {
		return agent;
	}

	public void setAgent(String agent) {
		this.agent = agent;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getBlno() {
		return blno;
	}

	public void setBlno(String blno) {
		this.blno = blno;
	}

	public String getSailingdate() {
		return sailingdate;
	}

	public void setSailingdate(String sailingdate) {
		this.sailingdate = sailingdate;
	}

	public String getAedwords() {
		return aedwords;
	}

	public void setAedwords(String aedwords) {
		this.aedwords = aedwords;
	}

	public String getUsdwords() {
		return usdwords;
	}

	public void setUsdwords(String usdwords) {
		this.usdwords = usdwords;
	}

	public String getStrTotalAED() {
		return strTotalAED;
	}

	public void setStrTotalAED(String strTotalAED) {
		this.strTotalAED = strTotalAED;
	}

	public String getStrTotalUSD() {
		return strTotalUSD;
	}

	public void setStrTotalUSD(String strTotalUSD) {
		this.strTotalUSD = strTotalUSD;
	}

	public String getLocationName() {
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}
	private String referenceNo;

	public String getReferenceNo() {
		return referenceNo;
	}

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	public String getOfficeName() {
		return officeName;
	}

	public void setOfficeName(String officeName) {
		this.officeName = officeName;
	}

	public String getFooteraddr() {
		return footeraddr;
	}

	public void setFooteraddr(String footeraddr) {
		this.footeraddr = footeraddr;
	}

	public String getFooterphno() {
		return footerphno;
	}

	public void setFooterphno(String footerphno) {
		this.footerphno = footerphno;
	}

	public String getFooterfaxno() {
		return footerfaxno;
	}

	public void setFooterfaxno(String footerfaxno) {
		this.footerfaxno = footerfaxno;
	}

	public String getFootermail() {
		return footermail;
	}

	public void setFootermail(String footermail) {
		this.footermail = footermail;
	}

	private String voyageIdwithhdr;
	private String accountHead;
	private double amountaed;
	private double amountusd;
	private String pol;
	private String pod;
	private String fpod;
	private String polId;
	private String podId;
	private String polName;
	private String podName;
	private String surid;

	public String getAccountHead() {
		return accountHead;
	}

	public void setAccountHead(String accountHead) {
		this.accountHead = accountHead;
	}

	public String getVoyageIdwithhdr() {
		return voyageIdwithhdr;
	}

	public void setVoyageIdwithhdr(String voyageIdwithhdr) {
		this.voyageIdwithhdr = voyageIdwithhdr;
	}

	public double getAmountaed() {
		return amountaed;
	}

	public void setAmountaed(double amountaed) {
		this.amountaed = amountaed;
	}

	public double getAmountusd() {
		return amountusd;
	}

	public void setAmountusd(double amountusd) {
		this.amountusd = amountusd;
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

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getSurid() {
		return surid;
	}

	public void setSurid(String surid) {
		this.surid = surid;
	}

	public String getLocationId() {
		return locationId;
	}

	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	public String getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(String invoiceId) {
		this.invoiceId = invoiceId;
	}

	public String getPaymentCenter() {
		return paymentCenter;
	}

	public void setPaymentCenter(String paymentCenter) {
		this.paymentCenter = paymentCenter;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getLpoFlag() {
		return lpoFlag;
	}

	public void setLpoFlag(String lpoFlag) {
		this.lpoFlag = lpoFlag;
	}

	public String getLpo() {
		return lpo;
	}

	public void setLpo(String lpo) {
		this.lpo = lpo;
	}

	public String getCoBean() {
		return coBean;
	}

	public void setCoBean(String coBean) {
		this.coBean = coBean;
	}

	public String getCoBeanFlag() {
		return coBeanFlag;
	}

	public void setCoBeanFlag(String coBeanFlag) {
		this.coBeanFlag = coBeanFlag;
	}

	public int getSlNo() {
		return slNo;
	}

	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}

	public String getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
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

	public List<Invoice> getInvDetailData() {
		return invDetailData;
	}

	public void setInvDetailData(List<Invoice> invDetailData) {
		this.invDetailData = invDetailData;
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

	public List<Invoice> getContainerDetails() {
		return containerDetails;
	}

	public void setContainerDetails(List<Invoice> containerDetails) {
		this.containerDetails = containerDetails;
	}

	public int getM20() {
		return m20;
	}

	public void setM20(int m20) {
		this.m20 = m20;
	}

	public int getM40() {
		return m40;
	}

	public void setM40(int m40) {
		this.m40 = m40;
	}

	public int getM45() {
		return m45;
	}

	public void setM45(int m45) {
		this.m45 = m45;
	}

	public int getD20() {
		return d20;
	}

	public void setD20(int d20) {
		this.d20 = d20;
	}

	public int getD40() {
		return d40;
	}

	public void setD40(int d40) {
		this.d40 = d40;
	}

	public int getD45() {
		return d45;
	}

	public void setD45(int d45) {
		this.d45 = d45;
	}

	public int getR20() {
		return r20;
	}

	public void setR20(int r20) {
		this.r20 = r20;
	}

	public int getR40() {
		return r40;
	}

	public void setR40(int r40) {
		this.r40 = r40;
	}

	public int getrI20() {
		return rI20;
	}

	public void setrI20(int rI20) {
		this.rI20 = rI20;
	}

	public int getrI40() {
		return rI40;
	}

	public void setrI40(int rI40) {
		this.rI40 = rI40;
	}

	public BigDecimal getM20rate() {
		return m20rate;
	}

	public void setM20rate(BigDecimal m20rate) {
		this.m20rate = m20rate;
	}



	public BigDecimal getD20rate() {
		return d20rate;
	}

	public void setD20rate(BigDecimal d20rate) {
		this.d20rate = d20rate;
	}

	

	public int getOog20() {
		return oog20;
	}

	public void setOog20(int oog20) {
		this.oog20 = oog20;
	}

	public int getOog40() {
		return oog40;
	}

	public void setOog40(int oog40) {
		this.oog40 = oog40;
	}

	


	public int getMtQty() {
		return mtQty;
	}

	public void setMtQty(int mtQty) {
		this.mtQty = mtQty;
	}

	public int getLdnQty() {
		return ldnQty;
	}

	public void setLdnQty(int ldnQty) {
		this.ldnQty = ldnQty;
	}

	public int getTotQty() {
		return totQty;
	}

	public void setTotQty(int totQty) {
		this.totQty = totQty;
	}

	public String getMtAmt() {
		return mtAmt;
	}

	public void setMtAmt(String mtAmt) {
		this.mtAmt = mtAmt;
	}

	public String getLdnAmt() {
		return ldnAmt;
	}

	public void setLdnAmt(String ldnAmt) {
		this.ldnAmt = ldnAmt;
	}

	public String getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(String totalAmt) {
		this.totalAmt = totalAmt;
	}

	public String getQuotNo() {
		return quotNo;
	}

	public void setQuotNo(String quotNo) {
		this.quotNo = quotNo;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getQuotValidFrom() {
		return quotValidFrom;
	}

	public void setQuotValidFrom(String quotValidFrom) {
		this.quotValidFrom = quotValidFrom;
	}

	public String getQuotValidTo() {
		return quotValidTo;
	}

	public void setQuotValidTo(String quotValidTo) {
		this.quotValidTo = quotValidTo;
	}

	public String getTotalLocalAmt() {
		return totalLocalAmt;
	}

	public void setTotalLocalAmt(String totalLocalAmt) {
		this.totalLocalAmt = totalLocalAmt;
	}

	public String getSlInvLocation() {
		return slInvLocation;
	}

	public void setSlInvLocation(String slInvLocation) {
		this.slInvLocation = slInvLocation;
	}

	public String getPayerId() {
		return payerId;
	}

	public void setPayerId(String payerId) {
		this.payerId = payerId;
	}

	public String getAgentShortName() {
		return agentShortName;
	}

	public void setAgentShortName(String agentShortName) {
		this.agentShortName = agentShortName;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public int getFlexi20() {
		return flexi20;
	}

	public void setFlexi20(int flexi20) {
		this.flexi20 = flexi20;
	}

	public int getFlexi40() {
		return flexi40;
	}

	public void setFlexi40(int flexi40) {
		this.flexi40 = flexi40;
	}

	public int getIm5120() {
		return im5120;
	}

	public void setIm5120(int im5120) {
		this.im5120 = im5120;
	}

	public int getIm5140() {
		return im5140;
	}

	public void setIm5140(int im5140) {
		this.im5140 = im5140;
	}

	

	public int getOogSl() {
		return oogSl;
	}

	public void setOogSl(int oogSl) {
		this.oogSl = oogSl;
	}

	public BigDecimal getOogSlrate() {
		return oogSlrate;
	}

	public void setOogSlrate(BigDecimal oogSlrate) {
		this.oogSlrate = oogSlrate;
	}

	public String getInvCreatedUser() {
		return invCreatedUser;
	}

	public void setInvCreatedUser(String invCreatedUser) {
		this.invCreatedUser = invCreatedUser;
	}

	public String getWoNo() {
		return woNo;
	}

	public void setWoNo(String woNo) {
		this.woNo = woNo;
	}

	public BigDecimal getM40rate() {
		return m40rate;
	}

	public void setM40rate(BigDecimal m40rate) {
		this.m40rate = m40rate;
	}

	public BigDecimal getM45rate() {
		return m45rate;
	}

	public void setM45rate(BigDecimal m45rate) {
		this.m45rate = m45rate;
	}

	public BigDecimal getD40rate() {
		return d40rate;
	}

	public void setD40rate(BigDecimal d40rate) {
		this.d40rate = d40rate;
	}

	public BigDecimal getD45rate() {
		return d45rate;
	}

	public void setD45rate(BigDecimal d45rate) {
		this.d45rate = d45rate;
	}

	public BigDecimal getR20rate() {
		return r20rate;
	}

	public void setR20rate(BigDecimal r20rate) {
		this.r20rate = r20rate;
	}

	public BigDecimal getR40rate() {
		return r40rate;
	}

	public void setR40rate(BigDecimal r40rate) {
		this.r40rate = r40rate;
	}

	public BigDecimal getOog20rate() {
		return oog20rate;
	}

	public void setOog20rate(BigDecimal oog20rate) {
		this.oog20rate = oog20rate;
	}

	public BigDecimal getOog40rate() {
		return oog40rate;
	}

	public void setOog40rate(BigDecimal oog40rate) {
		this.oog40rate = oog40rate;
	}

	public BigDecimal getrI20rate() {
		return rI20rate;
	}

	public void setrI20rate(BigDecimal rI20rate) {
		this.rI20rate = rI20rate;
	}

	public BigDecimal getrI40rate() {
		return rI40rate;
	}

	public void setrI40rate(BigDecimal rI40rate) {
		this.rI40rate = rI40rate;
	}

	public BigDecimal getFlexi20rate() {
		return flexi20rate;
	}

	public void setFlexi20rate(BigDecimal flexi20rate) {
		this.flexi20rate = flexi20rate;
	}

	public BigDecimal getFlexi40rate() {
		return flexi40rate;
	}

	public void setFlexi40rate(BigDecimal flexi40rate) {
		this.flexi40rate = flexi40rate;
	}

	public BigDecimal getIm5120rate() {
		return im5120rate;
	}

	public void setIm5120rate(BigDecimal im5120rate) {
		this.im5120rate = im5120rate;
	}

	public BigDecimal getIm5140rate() {
		return im5140rate;
	}

	public void setIm5140rate(BigDecimal im5140rate) {
		this.im5140rate = im5140rate;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDischargeDate() {
		return dischargeDate;
	}

	public void setDischargeDate(String dischargeDate) {
		this.dischargeDate = dischargeDate;
	}

	public String getConType() {
		return conType;
	}

	public void setConType(String conType) {
		this.conType = conType;
	}

	public String getConSize() {
		return conSize;
	}

	public void setConSize(String conSize) {
		this.conSize = conSize;
	}

	public String getDc() {
		return dc;
	}

	public void setDc(String dc) {
		this.dc = dc;
	}

	public String getDcimco() {
		return dcimco;
	}

	public void setDcimco(String dcimco) {
		this.dcimco = dcimco;
	}

	public String getOog() {
		return oog;
	}

	public void setOog(String oog) {
		this.oog = oog;
	}

	public String getMt() {
		return mt;
	}

	public void setMt(String mt) {
		this.mt = mt;
	}

	public String getImco() {
		return imco;
	}

	public void setImco(String imco) {
		this.imco = imco;
	}

	public String getRf() {
		return rf;
	}

	public void setRf(String rf) {
		this.rf = rf;
	}

	public String getCurType() {
		return curType;
	}

	public void setCurType(String curType) {
		this.curType = curType;
	}

	public List<Invoice> getConChargesList() {
		return conChargesList;
	}

	public void setConChargesList(List<Invoice> conChargesList) {
		this.conChargesList = conChargesList;
	}

	public String getContainerNo() {
		return containerNo;
	}

	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}

	public String getConType1() {
		return conType1;
	}

	public void setConType1(String conType1) {
		this.conType1 = conType1;
	}

	public Integer getContainerTypeId() {
		return containerTypeId;
	}

	public void setContainerTypeId(Integer containerTypeId) {
		this.containerTypeId = containerTypeId;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getPayerCountryId() {
		return payerCountryId;
	}

	public void setPayerCountryId(String payerCountryId) {
		this.payerCountryId = payerCountryId;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getsTax() {
		return sTax;
	}

	public void setsTax(String sTax) {
		this.sTax = sTax;
	}

	public String getSbcTax() {
		return sbcTax;
	}

	public void setSbcTax(String sbcTax) {
		this.sbcTax = sbcTax;
	}

	public String getKkcTax() {
		return kkcTax;
	}

	public void setKkcTax(String kkcTax) {
		this.kkcTax = kkcTax;
	}

	public String getGstTax() {
		return gstTax;
	}

	public void setGstTax(String gstTax) {
		this.gstTax = gstTax;
	}

	public String getsTaxAmount() {
		return sTaxAmount;
	}

	public void setsTaxAmount(String sTaxAmount) {
		this.sTaxAmount = sTaxAmount;
	}

	public String getSbcTaxAmount() {
		return sbcTaxAmount;
	}

	public void setSbcTaxAmount(String sbcTaxAmount) {
		this.sbcTaxAmount = sbcTaxAmount;
	}

	public String getKkcTaxAmount() {
		return kkcTaxAmount;
	}

	public void setKkcTaxAmount(String kkcTaxAmount) {
		this.kkcTaxAmount = kkcTaxAmount;
	}

	public String getGstTaxAmount() {
		return gstTaxAmount;
	}

	public void setGstTaxAmount(String gstTaxAmount) {
		this.gstTaxAmount = gstTaxAmount;
	}

	public String getsTaxAmountUsd() {
		return sTaxAmountUsd;
	}

	public void setsTaxAmountUsd(String sTaxAmountUsd) {
		this.sTaxAmountUsd = sTaxAmountUsd;
	}

	public String getSbcTaxAmountUsd() {
		return sbcTaxAmountUsd;
	}

	public void setSbcTaxAmountUsd(String sbcTaxAmountUsd) {
		this.sbcTaxAmountUsd = sbcTaxAmountUsd;
	}

	public String getKkcTaxAmountUsd() {
		return kkcTaxAmountUsd;
	}

	public void setKkcTaxAmountUsd(String kkcTaxAmountUsd) {
		this.kkcTaxAmountUsd = kkcTaxAmountUsd;
	}

	public String getGstTaxAmountUsd() {
		return gstTaxAmountUsd;
	}

	public void setGstTaxAmountUsd(String gstTaxAmountUsd) {
		this.gstTaxAmountUsd = gstTaxAmountUsd;
	}

	public String getPayTotalAmount() {
		return payTotalAmount;
	}

	public void setPayTotalAmount(String payTotalAmount) {
		this.payTotalAmount = payTotalAmount;
	}

	public String getPayTotalAmountUsd() {
		return payTotalAmountUsd;
	}

	public void setPayTotalAmountUsd(String payTotalAmountUsd) {
		this.payTotalAmountUsd = payTotalAmountUsd;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getPodChk() {
		return podChk;
	}

	public void setPodChk(String podChk) {
		this.podChk = podChk;
	}

	public String getCheckGSTDate() {
		return checkGSTDate;
	}

	public void setCheckGSTDate(String checkGSTDate) {
		this.checkGSTDate = checkGSTDate;
	}

	public String getVatTax() {
		return vatTax;
	}

	public void setVatTax(String vatTax) {
		this.vatTax = vatTax;
	}

	public String getVatTaxAmount() {
		return vatTaxAmount;
	}

	public void setVatTaxAmount(String vatTaxAmount) {
		this.vatTaxAmount = vatTaxAmount;
	}

	public String getCheckVATDate() {
		return checkVATDate;
	}

	public void setCheckVATDate(String checkVATDate) {
		this.checkVATDate = checkVATDate;
	}

	public String getVatTaxAmountUsd() {
		return vatTaxAmountUsd;
	}

	public void setVatTaxAmountUsd(String vatTaxAmountUsd) {
		this.vatTaxAmountUsd = vatTaxAmountUsd;
	}

	public String getTaxNo() {
		return taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public String getVatCode() {
		return vatCode;
	}

	public void setVatCode(String vatCode) {
		this.vatCode = vatCode;
	}

	public String getVatPercent() {
		return vatPercent;
	}

	public void setVatPercent(String vatPercent) {
		this.vatPercent = vatPercent;
	}

	public boolean isVatLine() {
		return vatLine;
	}

	public void setVatLine(boolean vatLine) {
		this.vatLine = vatLine;
	}

	public double getVatAed() {
		return vatAed;
	}

	public void setVatAed(double vatAed) {
		this.vatAed = vatAed;
	}

	public double getVatUsd() {
		return vatUsd;
	}

	public void setVatUsd(double vatUsd) {
		this.vatUsd = vatUsd;
	}

	public String getVatno() {
		return vatno;
	}

	public void setVatno(String vatno) {
		this.vatno = vatno;
	}

	
	private String strVatTotalAED;
	private String strVatTotalUSD;

	public String getStrVatTotalAED() {
		return strVatTotalAED;
	}

	public void setStrVatTotalAED(String strVatTotalAED) {
		this.strVatTotalAED = strVatTotalAED;
	}

	public String getStrVatTotalUSD() {
		return strVatTotalUSD;
	}

	public void setStrVatTotalUSD(String strVatTotalUSD) {
		this.strVatTotalUSD = strVatTotalUSD;
	}
	
	
	private String strTotalAEDwithVat;
	private String strLocalTotal;

	private String strTotalUSDwithVat;

	public String getStrLocalTotal() {
		return strLocalTotal;
	}

	public void setStrLocalTotal(String strLocalTotal) {
		this.strLocalTotal = strLocalTotal;
	}

	public String getStrTotalAEDwithVat() {
		return strTotalAEDwithVat;
	}

	public void setStrTotalAEDwithVat(String strTotalAEDwithVat) {
		this.strTotalAEDwithVat = strTotalAEDwithVat;
	}

	public String getStrTotalUSDwithVat() {
		return strTotalUSDwithVat;
	}

	public void setStrTotalUSDwithVat(String strTotalUSDwithVat) {
		this.strTotalUSDwithVat = strTotalUSDwithVat;
	}

	public String getSlot_msg_dtl_id() {
		return slot_msg_dtl_id;
	}

	public void setSlot_msg_dtl_id(String slot_msg_dtl_id) {
		this.slot_msg_dtl_id = slot_msg_dtl_id;
	}

	public String getSchLeg() {
		return schLeg;
	}

	public void setSchLeg(String schLeg) {
		this.schLeg = schLeg;
	}

	public String getFlexi() {
		return flexi;
	}

	public void setFlexi(String flexi) {
		this.flexi = flexi;
	}

	public String getPolName() {
		return polName;
	}

	public void setPolName(String polName) {
		this.polName = polName;
	}

	public String getPolId() {
		return polId;
	}

	public void setPolId(String polId) {
		this.polId = polId;
	}

	public String getPodId() {
		return podId;
	}

	public void setPodId(String podId) {
		this.podId = podId;
	}

	public String getPodName() {
		return podName;
	}

	public void setPodName(String podName) {
		this.podName = podName;
	}
	
	private int laden20;
	private int laden40;
	private int laden45;
	private int empty20;
	private int empty40;
	private int empty45;
	private int totLaden;
	private int totEmpty;
	private int tot20;
	private int tot40;
	private int tot45;
	private int totalcount;
	private String lineCode;

	public int getLaden20() {
		return laden20;
	}

	public void setLaden20(int laden20) {
		this.laden20 = laden20;
	}

	public int getLaden40() {
		return laden40;
	}

	public void setLaden40(int laden40) {
		this.laden40 = laden40;
	}

	public int getLaden45() {
		return laden45;
	}

	public void setLaden45(int laden45) {
		this.laden45 = laden45;
	}

	public int getEmpty20() {
		return empty20;
	}

	public void setEmpty20(int empty20) {
		this.empty20 = empty20;
	}

	public int getEmpty40() {
		return empty40;
	}

	public void setEmpty40(int empty40) {
		this.empty40 = empty40;
	}

	public int getEmpty45() {
		return empty45;
	}

	public void setEmpty45(int empty45) {
		this.empty45 = empty45;
	}

	public int getTotLaden() {
		return totLaden;
	}

	public void setTotLaden(int totLaden) {
		this.totLaden = totLaden;
	}

	public int getTotEmpty() {
		return totEmpty;
	}

	public void setTotEmpty(int totEmpty) {
		this.totEmpty = totEmpty;
	}

	public int getTot20() {
		return tot20;
	}

	public void setTot20(int tot20) {
		this.tot20 = tot20;
	}

	public int getTot40() {
		return tot40;
	}

	public void setTot40(int tot40) {
		this.tot40 = tot40;
	}

	public int getTot45() {
		return tot45;
	}

	public void setTot45(int tot45) {
		this.tot45 = tot45;
	}

	public int getTotalcount() {
		return totalcount;
	}

	public void setTotalcount(int totalcount) {
		this.totalcount = totalcount;
	}

	public String getLineCode() {
		return lineCode;
	}

	public void setLineCode(String lineCode) {
		this.lineCode = lineCode;
	}
	
	private int totFlexi;
	private int totImco;
	private int totOog;


	public int getTotFlexi() {
		return totFlexi;
	}

	public void setTotFlexi(int totFlexi) {
		this.totFlexi = totFlexi;
	}

	public int getTotImco() {
		return totImco;
	}

	public void setTotImco(int totImco) {
		this.totImco = totImco;
	}

	public int getTotOog() {
		return totOog;
	}

	public void setTotOog(int totOog) {
		this.totOog = totOog;
	}
	

	private int imco20;
	private int imco40;


	public int getImco20() {
		return imco20;
	}

	public void setImco20(int imco20) {
		this.imco20 = imco20;
	}

	public int getImco40() {
		return imco40;
	}

	public void setImco40(int imco40) {
		this.imco40 = imco40;
	}

	public Boolean getAllInRate() {
	    return allInRate;
	}
	public void setAllInRate(Boolean allInRate) {
	    this.allInRate = allInRate;
	}

	
	
	

}
