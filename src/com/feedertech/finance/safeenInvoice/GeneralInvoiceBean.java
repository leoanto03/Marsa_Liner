package com.feedertech.finance.safeenInvoice;

import java.util.List;

public class GeneralInvoiceBean {

	private String invoiceno;
	private String invoiceNo;
	private String creditnoteinvoiceno;
	private String invoicedt;
	private String safeeninvoicedate;
	private String customer;
	private String subject;
	private String blno;
	private String BlNo;
	private String line;
	private String currency;
	private String exchangerate;
	private String voyage;
	private String voyageid;
	private double bcamount;
	private double tcamount;
	private String vessel;
	private String vesselid;
	private String vesselname;
	private String pol;
	private String pod;
	private String sector;
	private String company;
	private String companycode;
	private boolean skipIRN;
	private String containerno;
	private String weight;
	private String SlNo;
	private String agent;

	private String payercode;
	private String dtlpol;
	private String dtlpod;
	private String chargetype;
	private int tues20;
	private int tues40;
	private int twentyqty;
	private int fourtyqty;
	private double twentyrate;
	private double fourtyrate;
	private String sacCode;
	private String particulars;
	private String acctheadname;
	private String currencydtl;
	private String type;
	private String sailingdate;
	private String safeeninvoicereferenceno;
	private String invoicedate;
	private String customername;
	private String mlocode;
	private String customeracctheadcode;
	private String payeracctheadcode;
	private String mloshortname;
	private String mloname;
	private String payername;
	private String payershortname;
	private String slot;
	private String slotsize;
	private String status;
	private String contrtype;
	private String vgm;
	private String polseq;
	private String description;
	private String quotationno;
	private String mainaccountcode;
	private String subgroupcode;
	private int containerid;
	private double vatexgrate;
	private double qty;
	private double rate;
	private double lumpsumrate;
	private String surid;
	private String vattype;
	private double vatperc;
	private double vatexrate;
	private double vattc;
	private double vatbc;
	private double vataed;
	private double quotcurrencyrate;
	private double ofamountaed;
	private double amountBC;
	private double amountTC;
	private double totbcAmount;
	private double tottcAmount;

	private String containerType;
	private String containerNO;
	private String imco;
	private String refer;
	private String remarks;

	private List<GeneralInvoiceBean> GeneralInvoiceDetailList;
	private List<GeneralInvoiceBean> invoiceDraftDetailList;

	private String sfinvoiceno;
	private String sfinvdate;
	private String sfcustomercode;
	private String sfcustomername;
	private String sfmloshortname;
	private String sfmloaddress;
	private String sfmloemail;
	private String sfpayercode;
	private String sfpayername;
	private String sfpayeraddress;
	private String sfpayeraddrs;
	private String sfpayershortname;
	private String sfpayfax;
	private String sfpaytelnum;
	private String sfpayemail;
	private String sfcurrency;
	private String sfexchangerate;
	private String sfblno;
	private String sfpol;
	private String sfpod;
	private String sfsubject;
	private String sfvessel;
	private String sfvoyage;
	private String sfsailingdate;
	private String sfcompany;
	private String sfcompanyCode;
	private String sfcompanynme;
	private String sfcompanyCurrency;
	private String sflocationName;
	private String sfcompanyAddress;
	private String sfcompanyPhoneNo;

	private String sfpayercurrency;
	private String sfpayerexgrate;

	public String getSfinvoiceno() {
		return sfinvoiceno;
	}

	public void setSfinvoiceno(String sfinvoiceno) {
		this.sfinvoiceno = sfinvoiceno;
	}

	public String getSfinvdate() {
		return sfinvdate;
	}

	public void setSfinvdate(String sfinvdate) {
		this.sfinvdate = sfinvdate;
	}

	public String getSfcustomercode() {
		return sfcustomercode;
	}

	public void setSfcustomercode(String sfcustomercode) {
		this.sfcustomercode = sfcustomercode;
	}

	public String getSfcustomername() {
		return sfcustomername;
	}

	public void setSfcustomername(String sfcustomername) {
		this.sfcustomername = sfcustomername;
	}

	public String getSfmloshortname() {
		return sfmloshortname;
	}

	public void setSfmloshortname(String sfmloshortname) {
		this.sfmloshortname = sfmloshortname;
	}

	public String getSfmloaddress() {
		return sfmloaddress;
	}

	public void setSfmloaddress(String sfmloaddress) {
		this.sfmloaddress = sfmloaddress;
	}

	public String getSfmloemail() {
		return sfmloemail;
	}

	public void setSfmloemail(String sfmloemail) {
		this.sfmloemail = sfmloemail;
	}

	public String getSfpayercode() {
		return sfpayercode;
	}

	public void setSfpayercode(String sfpayercode) {
		this.sfpayercode = sfpayercode;
	}

	public String getSfpayername() {
		return sfpayername;
	}

	public void setSfpayername(String sfpayername) {
		this.sfpayername = sfpayername;
	}

	public String getSfpayeraddress() {
		return sfpayeraddress;
	}

	public void setSfpayeraddress(String sfpayeraddress) {
		this.sfpayeraddress = sfpayeraddress;
	}

	public String getSfpayeraddrs() {
		return sfpayeraddrs;
	}

	public void setSfpayeraddrs(String sfpayeraddrs) {
		this.sfpayeraddrs = sfpayeraddrs;
	}

	public String getSfpayershortname() {
		return sfpayershortname;
	}

	public void setSfpayershortname(String sfpayershortname) {
		this.sfpayershortname = sfpayershortname;
	}

	public String getSfpayfax() {
		return sfpayfax;
	}

	public void setSfpayfax(String sfpayfax) {
		this.sfpayfax = sfpayfax;
	}

	public String getSfpaytelnum() {
		return sfpaytelnum;
	}

	public void setSfpaytelnum(String sfpaytelnum) {
		this.sfpaytelnum = sfpaytelnum;
	}

	public String getSfpayemail() {
		return sfpayemail;
	}

	public void setSfpayemail(String sfpayemail) {
		this.sfpayemail = sfpayemail;
	}

	public String getSfcurrency() {
		return sfcurrency;
	}

	public void setSfcurrency(String sfcurrency) {
		this.sfcurrency = sfcurrency;
	}

	public String getSfexchangerate() {
		return sfexchangerate;
	}

	public void setSfexchangerate(String sfexchangerate) {
		this.sfexchangerate = sfexchangerate;
	}

	public String getSfblno() {
		return sfblno;
	}

	public void setSfblno(String sfblno) {
		this.sfblno = sfblno;
	}

	public String getSfpol() {
		return sfpol;
	}

	public void setSfpol(String sfpol) {
		this.sfpol = sfpol;
	}

	public String getSfpod() {
		return sfpod;
	}

	public void setSfpod(String sfpod) {
		this.sfpod = sfpod;
	}

	public String getSfsubject() {
		return sfsubject;
	}

	public void setSfsubject(String sfsubject) {
		this.sfsubject = sfsubject;
	}

	public String getSfvessel() {
		return sfvessel;
	}

	public void setSfvessel(String sfvessel) {
		this.sfvessel = sfvessel;
	}

	public String getSfvoyage() {
		return sfvoyage;
	}

	public void setSfvoyage(String sfvoyage) {
		this.sfvoyage = sfvoyage;
	}

	public String getSfsailingdate() {
		return sfsailingdate;
	}

	public void setSfsailingdate(String sfsailingdate) {
		this.sfsailingdate = sfsailingdate;
	}

	public String getSfcompany() {
		return sfcompany;
	}

	public void setSfcompany(String sfcompany) {
		this.sfcompany = sfcompany;
	}

	public String getSfcompanyCode() {
		return sfcompanyCode;
	}

	public void setSfcompanyCode(String sfcompanyCode) {
		this.sfcompanyCode = sfcompanyCode;
	}

	public String getSfcompanynme() {
		return sfcompanynme;
	}

	public void setSfcompanynme(String sfcompanynme) {
		this.sfcompanynme = sfcompanynme;
	}

	public String getSfcompanyCurrency() {
		return sfcompanyCurrency;
	}

	public void setSfcompanyCurrency(String sfcompanyCurrency) {
		this.sfcompanyCurrency = sfcompanyCurrency;
	}

	public String getSflocationName() {
		return sflocationName;
	}

	public void setSflocationName(String sflocationName) {
		this.sflocationName = sflocationName;
	}

	public String getSfcompanyAddress() {
		return sfcompanyAddress;
	}

	public void setSfcompanyAddress(String sfcompanyAddress) {
		this.sfcompanyAddress = sfcompanyAddress;
	}

	public String getSfcompanyPhoneNo() {
		return sfcompanyPhoneNo;
	}

	public void setSfcompanyPhoneNo(String sfcompanyPhoneNo) {
		this.sfcompanyPhoneNo = sfcompanyPhoneNo;
	}

	public String getSfpayercurrency() {
		return sfpayercurrency;
	}

	public void setSfpayercurrency(String sfpayercurrency) {
		this.sfpayercurrency = sfpayercurrency;
	}

	public String getSfpayerexgrate() {
		return sfpayerexgrate;
	}

	public void setSfpayerexgrate(String sfpayerexgrate) {
		this.sfpayerexgrate = sfpayerexgrate;
	}

	public double getTotbcAmount() {
		return totbcAmount;
	}

	public void setTotbcAmount(double totbcAmount) {
		this.totbcAmount = totbcAmount;
	}

	public double getTottcAmount() {
		return tottcAmount;
	}

	public void setTottcAmount(double tottcAmount) {
		this.tottcAmount = tottcAmount;
	}

	public String getContainerType() {
		return containerType;
	}

	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	public String getContainerNO() {
		return containerNO;
	}

	public void setContainerNO(String containerNO) {
		this.containerNO = containerNO;
	}

	public String getImco() {
		return imco;
	}

	public void setImco(String imco) {
		this.imco = imco;
	}

	public String getRefer() {
		return refer;
	}

	public void setRefer(String refer) {
		this.refer = refer;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getInvoiceno() {
		return invoiceno;
	}

	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}

	public String getInvoicedt() {
		return invoicedt;
	}

	public void setInvoicedt(String invoicedt) {
		this.invoicedt = invoicedt;
	}

	public String getSafeeninvoicedate() {
		return safeeninvoicedate;
	}

	public void setSafeeninvoicedate(String safeeninvoicedate) {
		this.safeeninvoicedate = safeeninvoicedate;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getBlno() {
		return blno;
	}

	public void setBlno(String blno) {
		this.blno = blno;
	}

	public String getLine() {
		return line;
	}

	public void setLine(String line) {
		this.line = line;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getExchangerate() {
		return exchangerate;
	}

	public void setExchangerate(String exchangerate) {
		this.exchangerate = exchangerate;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getVoyageid() {
		return voyageid;
	}

	public void setVoyageid(String voyageid) {
		this.voyageid = voyageid;
	}

	public double getBcamount() {
		return bcamount;
	}

	public void setBcamount(double bcamount) {
		this.bcamount = bcamount;
	}

	public double getTcamount() {
		return tcamount;
	}

	public void setTcamount(double tcamount) {
		this.tcamount = tcamount;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVesselname() {
		return vesselname;
	}

	public void setVesselname(String vesselname) {
		this.vesselname = vesselname;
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

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public boolean isSkipIRN() {
		return skipIRN;
	}

	public void setSkipIRN(boolean skipIRN) {
		this.skipIRN = skipIRN;
	}

	public String getContainerno() {
		return containerno;
	}

	public void setContainerno(String containerno) {
		this.containerno = containerno;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getSlNo() {
		return SlNo;
	}

	public void setSlNo(String slNo) {
		SlNo = slNo;
	}

	public String getAgent() {
		return agent;
	}

	public void setAgent(String agent) {
		this.agent = agent;
	}

	public String getPayercode() {
		return payercode;
	}

	public void setPayercode(String payercode) {
		this.payercode = payercode;
	}

	public String getDtlpol() {
		return dtlpol;
	}

	public void setDtlpol(String dtlpol) {
		this.dtlpol = dtlpol;
	}

	public String getDtlpod() {
		return dtlpod;
	}

	public void setDtlpod(String dtlpod) {
		this.dtlpod = dtlpod;
	}

	public String getChargetype() {
		return chargetype;
	}

	public void setChargetype(String chargetype) {
		this.chargetype = chargetype;
	}

	public int getTues20() {
		return tues20;
	}

	public void setTues20(int tues20) {
		this.tues20 = tues20;
	}

	public int getTues40() {
		return tues40;
	}

	public void setTues40(int tues40) {
		this.tues40 = tues40;
	}

	public int getTwentyqty() {
		return twentyqty;
	}

	public void setTwentyqty(int twentyqty) {
		this.twentyqty = twentyqty;
	}

	public int getFourtyqty() {
		return fourtyqty;
	}

	public void setFourtyqty(int fourtyqty) {
		this.fourtyqty = fourtyqty;
	}

	public double getTwentyrate() {
		return twentyrate;
	}

	public void setTwentyrate(double twentyrate) {
		this.twentyrate = twentyrate;
	}

	public double getFourtyrate() {
		return fourtyrate;
	}

	public void setFourtyrate(double fourtyrate) {
		this.fourtyrate = fourtyrate;
	}

	public String getSacCode() {
		return sacCode;
	}

	public void setSacCode(String sacCode) {
		this.sacCode = sacCode;
	}

	public String getParticulars() {
		return particulars;
	}

	public void setParticulars(String particulars) {
		this.particulars = particulars;
	}

	public String getCurrencydtl() {
		return currencydtl;
	}

	public void setCurrencydtl(String currencydtl) {
		this.currencydtl = currencydtl;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getSailingdate() {
		return sailingdate;
	}

	public void setSailingdate(String sailingdate) {
		this.sailingdate = sailingdate;
	}

	public String getSafeeninvoicereferenceno() {
		return safeeninvoicereferenceno;
	}

	public void setSafeeninvoicereferenceno(String safeeninvoicereferenceno) {
		this.safeeninvoicereferenceno = safeeninvoicereferenceno;
	}

	public String getInvoicedate() {
		return invoicedate;
	}

	public void setInvoicedate(String invoicedate) {
		this.invoicedate = invoicedate;
	}

	public String getCustomername() {
		return customername;
	}

	public void setCustomername(String customername) {
		this.customername = customername;
	}

	public String getMlocode() {
		return mlocode;
	}

	public void setMlocode(String mlocode) {
		this.mlocode = mlocode;
	}

	public String getCustomeracctheadcode() {
		return customeracctheadcode;
	}

	public void setCustomeracctheadcode(String customeracctheadcode) {
		this.customeracctheadcode = customeracctheadcode;
	}

	public String getPayeracctheadcode() {
		return payeracctheadcode;
	}

	public void setPayeracctheadcode(String payeracctheadcode) {
		this.payeracctheadcode = payeracctheadcode;
	}

	public String getMloshortname() {
		return mloshortname;
	}

	public void setMloshortname(String mloshortname) {
		this.mloshortname = mloshortname;
	}

	public String getMloname() {
		return mloname;
	}

	public void setMloname(String mloname) {
		this.mloname = mloname;
	}

	public String getPayername() {
		return payername;
	}

	public void setPayername(String payername) {
		this.payername = payername;
	}

	public String getPayershortname() {
		return payershortname;
	}

	public void setPayershortname(String payershortname) {
		this.payershortname = payershortname;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getSlotsize() {
		return slotsize;
	}

	public void setSlotsize(String slotsize) {
		this.slotsize = slotsize;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getContrtype() {
		return contrtype;
	}

	public void setContrtype(String contrtype) {
		this.contrtype = contrtype;
	}

	public String getVgm() {
		return vgm;
	}

	public void setVgm(String vgm) {
		this.vgm = vgm;
	}

	public String getPolseq() {
		return polseq;
	}

	public void setPolseq(String polseq) {
		this.polseq = polseq;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getQuotationno() {
		return quotationno;
	}

	public void setQuotationno(String quotationno) {
		this.quotationno = quotationno;
	}

	public String getMainaccountcode() {
		return mainaccountcode;
	}

	public void setMainaccountcode(String mainaccountcode) {
		this.mainaccountcode = mainaccountcode;
	}

	public String getSubgroupcode() {
		return subgroupcode;
	}

	public void setSubgroupcode(String subgroupcode) {
		this.subgroupcode = subgroupcode;
	}

	public int getContainerid() {
		return containerid;
	}

	public void setContainerid(int containerid) {
		this.containerid = containerid;
	}

	public double getVatexgrate() {
		return vatexgrate;
	}

	public void setVatexgrate(double vatexgrate) {
		this.vatexgrate = vatexgrate;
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

	public double getLumpsumrate() {
		return lumpsumrate;
	}

	public void setLumpsumrate(double lumpsumrate) {
		this.lumpsumrate = lumpsumrate;
	}

	public String getSurid() {
		return surid;
	}

	public void setSurid(String surid) {
		this.surid = surid;
	}

	public String getVattype() {
		return vattype;
	}

	public void setVattype(String vattype) {
		this.vattype = vattype;
	}

	public double getVatperc() {
		return vatperc;
	}

	public void setVatperc(double vatperc) {
		this.vatperc = vatperc;
	}

	public double getVatexrate() {
		return vatexrate;
	}

	public void setVatexrate(double vatexrate) {
		this.vatexrate = vatexrate;
	}

	public double getVattc() {
		return vattc;
	}

	public void setVattc(double vattc) {
		this.vattc = vattc;
	}

	public double getVatbc() {
		return vatbc;
	}

	public void setVatbc(double vatbc) {
		this.vatbc = vatbc;
	}

	public double getVataed() {
		return vataed;
	}

	public void setVataed(double vataed) {
		this.vataed = vataed;
	}

	public double getQuotcurrencyrate() {
		return quotcurrencyrate;
	}

	public void setQuotcurrencyrate(double quotcurrencyrate) {
		this.quotcurrencyrate = quotcurrencyrate;
	}

	public double getOfamountaed() {
		return ofamountaed;
	}

	public void setOfamountaed(double ofamountaed) {
		this.ofamountaed = ofamountaed;
	}

	public double getAmountBC() {
		return amountBC;
	}

	public void setAmountBC(double amountBC) {
		this.amountBC = amountBC;
	}

	public double getAmountTC() {
		return amountTC;
	}

	public void setAmountTC(double amountTC) {
		this.amountTC = amountTC;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getVesselid() {
		return vesselid;
	}

	public void setVesselid(String vesselid) {
		this.vesselid = vesselid;
	}

	public String getCompanycode() {
		return companycode;
	}

	public void setCompanycode(String companycode) {
		this.companycode = companycode;
	}

	public List<GeneralInvoiceBean> getGeneralInvoiceDetailList() {
		return GeneralInvoiceDetailList;
	}

	public void setGeneralInvoiceDetailList(List<GeneralInvoiceBean> generalInvoiceDetailList) {
		GeneralInvoiceDetailList = generalInvoiceDetailList;
	}

	public List<GeneralInvoiceBean> getInvoiceDraftDetailList() {
		return invoiceDraftDetailList;
	}

	public void setInvoiceDraftDetailList(List<GeneralInvoiceBean> invoiceDraftDetailList) {
		this.invoiceDraftDetailList = invoiceDraftDetailList;
	}

	public String getAcctheadname() {
		return acctheadname;
	}

	public void setAcctheadname(String acctheadname) {
		this.acctheadname = acctheadname;
	}

	public String getBlNo() {
		return BlNo;
	}

	public void setBlNo(String blNo) {
		BlNo = blNo;
	}

	public String getCreditnoteinvoiceno() {
		return creditnoteinvoiceno;
	}

	public void setCreditnoteinvoiceno(String creditnoteinvoiceno) {
		this.creditnoteinvoiceno = creditnoteinvoiceno;
	}

}
