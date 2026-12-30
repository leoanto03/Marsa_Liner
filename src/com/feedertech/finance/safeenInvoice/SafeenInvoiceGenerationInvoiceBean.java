package com.feedertech.finance.safeenInvoice;

import java.math.BigDecimal;
import java.util.List;

import com.feedertech.operations.documentation.BillOfLaddingBean;

public class SafeenInvoiceGenerationInvoiceBean {

	private String invoiceNo;
	private String refinv;
	private String invoicedate;
	private String creditnotedate;
	private String sailingdate;
	private String customer;
	private String payercode;
	private String agent;
	private String currency;
	private String blno;
	private String pol;
	private String pod;
	private String vesselid;
	private String voyage;
	private String companycode;
	private String dtlpol;
	private String dtlpod;
	private String chargetype;
	private String particulars;
	private String conatainername;
	private String chargesname;
	private String printList;
	private String payername;
	private String customername;
	private String subject;
	private String sector;
	
	private String vatAccount;
	private String vatType;
	private String vatPerc;
	private double vatBcAmount;
	private double vatTcAmount;
	private String narration;
	
	private List<SafeenInvoiceGenerationInvoiceBean> invoiceDraftDetailList;
	
	
	public String getVatAccount() {
		return vatAccount;
	}

	public void setVatAccount(String vatAccount) {
		this.vatAccount = vatAccount;
	}

	public String getVatType() {
		return vatType;
	}

	public void setVatType(String vatType) {
		this.vatType = vatType;
	}

	public String getVatPerc() {
		return vatPerc;
	}

	public void setVatPerc(String vatPerc) {
		this.vatPerc = vatPerc;
	}

	public double getVatBcAmount() {
		return vatBcAmount;
	}

	public void setVatBcAmount(double vatBcAmount) {
		this.vatBcAmount = vatBcAmount;
	}

	public double getVatTcAmount() {
		return vatTcAmount;
	}

	public void setVatTcAmount(double vatTcAmount) {
		this.vatTcAmount = vatTcAmount;
	}

	
	

	private String exchangerate;
	private double bcAmount;
	private double tcAmount;
	private double dtlbcAmount;
	private double dtltcAmount;
	private double qty;
	private double rate;
	private double totbcAmount;
	private double tottcAmount;
	private double totaltc;
	private double totalbc;
	private String safeeninvoice;

	private String totalAmt;
	private String totalLocalAmt;
	private String tcamountWords;
	private String bcamountWords;

	private int mtQty;
	private String surName;
	private String surDesc;
	private String lumpsum_rate;

	private String description;
	private String accountHeadName;
	private double tcamount;
	private double bcamount;
	private String polISOCode;
	private String podISOCode;
	private String sfcontainerType;
	private String sfcontainerno;
	private String sfslotsize;
	private String sfweight;
	private String invCreatedUser;
	
	private List<BillOfLaddingBean> printBLListDyn;
	
	
	
	public String getInvCreatedUser() {
		return invCreatedUser;
	}

	public void setInvCreatedUser(String invCreatedUser) {
		this.invCreatedUser = invCreatedUser;
	}

	public List<BillOfLaddingBean> getPrintBLListDyn() {
		return printBLListDyn;
	}

	public void setPrintBLListDyn(List<BillOfLaddingBean> printBLListDyn) {
		this.printBLListDyn = printBLListDyn;
	}

	public String getPayername() {
		return payername;
	}

	public void setPayername(String payername) {
		this.payername = payername;
	}

	public String getCustomername() {
		return customername;
	}

	public void setCustomername(String customername) {
		this.customername = customername;
	}

	public String getSfcontainerno() {
		return sfcontainerno;
	}

	public void setSfcontainerno(String sfcontainerno) {
		this.sfcontainerno = sfcontainerno;
	}

	public String getSfslotsize() {
		return sfslotsize;
	}

	public void setSfslotsize(String sfslotsize) {
		this.sfslotsize = sfslotsize;
	}

	public String getSfweight() {
		return sfweight;
	}

	public void setSfweight(String sfweight) {
		this.sfweight = sfweight;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	

	public String getPolISOCode() {
		return polISOCode;
	}

	public void setPolISOCode(String polISOCode) {
		this.polISOCode = polISOCode;
	}

	public String getPodISOCode() {
		return podISOCode;
	}

	public void setPodISOCode(String podISOCode) {
		this.podISOCode = podISOCode;
	}

	private String mtAmt;
	private int ldnQty;
	private String ldnAmt;
	private int totQty;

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

	private List<SafeenInvoiceGenerationInvoiceBean> safeeninvQtyList;
	private List<GeneralInvoiceBean> containerList;
	private List<SafeenInvoiceGenerationInvoiceBean> slotMsgList;
	private List<SafeenInvoiceGenerationInvoiceBean> GIDtl;
	
	

	public List<SafeenInvoiceGenerationInvoiceBean> getGIDtl() {
		return GIDtl;
	}

	public void setGIDtl(List<SafeenInvoiceGenerationInvoiceBean> gIDtl) {
		GIDtl = gIDtl;
	}

	

	

	public String getChargesname() {
		return chargesname;
	}

	public void setChargesname(String chargesname) {
		this.chargesname = chargesname;
	}

	public int getMtQty() {
		return mtQty;
	}

	public void setMtQty(int mtQty) {
		this.mtQty = mtQty;
	}

	public String getMtAmt() {
		return mtAmt;
	}

	public void setMtAmt(String mtAmt) {
		this.mtAmt = mtAmt;
	}

	public int getLdnQty() {
		return ldnQty;
	}

	public void setLdnQty(int ldnQty) {
		this.ldnQty = ldnQty;
	}

	public String getLdnAmt() {
		return ldnAmt;
	}

	public void setLdnAmt(String ldnAmt) {
		this.ldnAmt = ldnAmt;
	}

	public int getTotQty() {
		return totQty;
	}

	public void setTotQty(int totQty) {
		this.totQty = totQty;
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

	public BigDecimal getM20rate() {
		return m20rate;
	}

	public void setM20rate(BigDecimal m20rate) {
		this.m20rate = m20rate;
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

	public BigDecimal getD20rate() {
		return d20rate;
	}

	public void setD20rate(BigDecimal d20rate) {
		this.d20rate = d20rate;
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

	public BigDecimal getOogSlrate() {
		return oogSlrate;
	}

	public void setOogSlrate(BigDecimal oogSlrate) {
		this.oogSlrate = oogSlrate;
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

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getInvoicedate() {
		return invoicedate;
	}

	public void setInvoicedate(String invoicedate) {
		this.invoicedate = invoicedate;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getPayercode() {
		return payercode;
	}

	public void setPayercode(String payercode) {
		this.payercode = payercode;
	}

	public String getAgent() {
		return agent;
	}

	public void setAgent(String agent) {
		this.agent = agent;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getBlno() {
		return blno;
	}

	public void setBlno(String blno) {
		this.blno = blno;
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

	public String getVesselid() {
		return vesselid;
	}

	public void setVesselid(String vesselid) {
		this.vesselid = vesselid;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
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

	public double getDtlbcAmount() {
		return dtlbcAmount;
	}

	public void setDtlbcAmount(double dtlbcAmount) {
		this.dtlbcAmount = dtlbcAmount;
	}

	public double getDtltcAmount() {
		return dtltcAmount;
	}

	public void setDtltcAmount(double dtltcAmount) {
		this.dtltcAmount = dtltcAmount;
	}

	public String getCompanycode() {
		return companycode;
	}

	public void setCompanycode(String companycode) {
		this.companycode = companycode;
	}

	

	public String getParticulars() {
		return particulars;
	}

	public void setParticulars(String particulars) {
		this.particulars = particulars;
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

	public String getConatainername() {
		return conatainername;
	}

	public void setConatainername(String conatainername) {
		this.conatainername = conatainername;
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

	public String getLumpsum_rate() {
		return lumpsum_rate;
	}

	public void setLumpsum_rate(String lumpsum_rate) {
		this.lumpsum_rate = lumpsum_rate;
	}

	public String getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(String totalAmt) {
		this.totalAmt = totalAmt;
	}

	public String getTotalLocalAmt() {
		return totalLocalAmt;
	}

	public void setTotalLocalAmt(String totalLocalAmt) {
		this.totalLocalAmt = totalLocalAmt;
	}

	public String getPrintList() {
		return printList;
	}

	public void setPrintList(String printList) {
		this.printList = printList;
	}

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

	public String getSfcompanyFaxNo() {
		return sfcompanyFaxNo;
	}

	public void setSfcompanyFaxNo(String sfcompanyFaxNo) {
		this.sfcompanyFaxNo = sfcompanyFaxNo;
	}

	public String getSfcompanyEmail() {
		return sfcompanyEmail;
	}

	public void setSfcompanyEmail(String sfcompanyEmail) {
		this.sfcompanyEmail = sfcompanyEmail;
	}

	public String getSfpayerexgrate() {
		return sfpayerexgrate;
	}

	public void setSfpayerexgrate(String sfpayerexgrate) {
		this.sfpayerexgrate = sfpayerexgrate;
	}

	public String getSfpayercurrency() {
		return sfpayercurrency;
	}

	public void setSfpayercurrency(String sfpayercurrency) {
		this.sfpayercurrency = sfpayercurrency;
	}

	public List<SafeenInvoiceGenerationInvoiceBean> getSafeeninvQtyList() {
		return safeeninvQtyList;
	}

	public void setSafeeninvQtyList(List<SafeenInvoiceGenerationInvoiceBean> safeeninvQtyList) {
		this.safeeninvQtyList = safeeninvQtyList;
	}

	public String getTcamountWords() {
		return tcamountWords;
	}

	public void setTcamountWords(String tcamountWords) {
		this.tcamountWords = tcamountWords;
	}

	public String getBcamountWords() {
		return bcamountWords;
	}

	public void setBcamountWords(String bcamountWords) {
		this.bcamountWords = bcamountWords;
	}

	public double getTotaltc() {
		return totaltc;
	}

	public void setTotaltc(double totaltc) {
		this.totaltc = totaltc;
	}

	public double getTotalbc() {
		return totalbc;
	}

	public void setTotalbc(double totalbc) {
		this.totalbc = totalbc;
	}

	public List<SafeenInvoiceGenerationInvoiceBean> getSlotMsgList() {
		return slotMsgList;
	}

	public void setSlotMsgList(List<SafeenInvoiceGenerationInvoiceBean> slotMsgList) {
		this.slotMsgList = slotMsgList;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getSfcontainerType() {
		return sfcontainerType;
	}

	public void setSfcontainerType(String sfcontainerType) {
		this.sfcontainerType = sfcontainerType;
	}

	public double getTcamount() {
		return tcamount;
	}

	public void setTcamount(double tcamount) {
		this.tcamount = tcamount;
	}

	public double getBcamount() {
		return bcamount;
	}

	public void setBcamount(double bcamount) {
		this.bcamount = bcamount;
	}

	public String getExchangerate() {
		return exchangerate;
	}

	public void setExchangerate(String exchangerate) {
		this.exchangerate = exchangerate;
	}

	

	public List<SafeenInvoiceGenerationInvoiceBean> getInvoiceDraftDetailList() {
		return invoiceDraftDetailList;
	}

	public void setInvoiceDraftDetailList(List<SafeenInvoiceGenerationInvoiceBean> invoiceDraftDetailList) {
		this.invoiceDraftDetailList = invoiceDraftDetailList;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getSafeeninvoice() {
		return safeeninvoice;
	}

	public void setSafeeninvoice(String safeeninvoice) {
		this.safeeninvoice = safeeninvoice;
	}

	public String getSailingdate() {
		return sailingdate;
	}

	public void setSailingdate(String sailingdate) {
		this.sailingdate = sailingdate;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}




	public List<GeneralInvoiceBean> getContainerList() {
		return containerList;
	}

	public void setContainerList(List<GeneralInvoiceBean> containerList) {
		this.containerList = containerList;
	}




	public String getCreditnotedate() {
		return creditnotedate;
	}

	public void setCreditnotedate(String creditnotedate) {
		this.creditnotedate = creditnotedate;
	}




	public String getRefinv() {
		return refinv;
	}

	public void setRefinv(String refinv) {
		this.refinv = refinv;
	}




	private String sfcompanyFaxNo;
	private String sfcompanyEmail;

}
