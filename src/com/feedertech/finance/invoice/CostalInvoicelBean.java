package com.feedertech.finance.invoice;

import java.util.List;

import com.feedertech.operations.documentation.BillOfLaddingBean;

public class CostalInvoicelBean {

	private String invoiceno;
	private String safeeninvoicedate;
	private String customer;
	private String subject;
	private String blno;
	private String line;
	private String currency;
	private String exchangerate;
	private String voyage;
	private double bcamount;
	private double tcamount;
	private String vessel;
	private String vesselname;
	private String pol;
	private String pod;
	private String fpod;
	private String slotsize;
	private String slotloss;
	private String company;
	private boolean skipIRN;
	private String containerno;
	private String weight;
	private String SlNo;
	private String dtlpol;
	private String dtlpod;
	private String chargetype;
	private int twentyvol;
	private int fourtyvol;
	private double twentyrate;
	private double fourtyrate;
	private String sacCode;
	private String particulars;
	private String currencydtl;
	private String type;
	private String sailingdate;
	private String safeeninvoicereferenceno;
	private String invoicedate;
	private String customername;
	private String billingterms;
	private String special;
	private boolean isBreakBulk;
	private String safeencustomercode;
	private String safeencustomername;
	private String safeenheadcode;

	private String gfscustomercode;
	private String gfscustomername;
	private String gfsheadcode;

	private List<CostalInvoicelBean> invoiceHeaderList;
	private List<CostalInvoicelBean> invoiceDetailList;
	private List<CostalInvoicelBean> invoiceContainerList;
	private List<BillOfLaddingBean> blList;
	private List<CostalInvoicelBean> customerList;

	public String getGfscustomercode() {
		return gfscustomercode;
	}

	public void setGfscustomercode(String gfscustomercode) {
		this.gfscustomercode = gfscustomercode;
	}

	public String getGfscustomername() {
		return gfscustomername;
	}

	public void setGfscustomername(String gfscustomername) {
		this.gfscustomername = gfscustomername;
	}

	public String getGfsheadcode() {
		return gfsheadcode;
	}

	public void setGfsheadcode(String gfsheadcode) {
		this.gfsheadcode = gfsheadcode;
	}

	public String getInvoiceno() {
		return invoiceno;
	}

	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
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

	public int getTwentyvol() {
		return twentyvol;
	}

	public void setTwentyvol(int twentyvol) {
		this.twentyvol = twentyvol;
	}

	public int getFourtyvol() {
		return fourtyvol;
	}

	public void setFourtyvol(int fourtyvol) {
		this.fourtyvol = fourtyvol;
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

	public String getBillingterms() {
		return billingterms;
	}

	public void setBillingterms(String billingterms) {
		this.billingterms = billingterms;
	}

	public String getSpecial() {
		return special;
	}

	public void setSpecial(String special) {
		this.special = special;
	}

	public boolean isBreakBulk() {
		return isBreakBulk;
	}

	public void setBreakBulk(boolean isBreakBulk) {
		this.isBreakBulk = isBreakBulk;
	}

	public String getSafeencustomercode() {
		return safeencustomercode;
	}

	public void setSafeencustomercode(String safeencustomercode) {
		this.safeencustomercode = safeencustomercode;
	}

	public String getSafeencustomername() {
		return safeencustomername;
	}

	public void setSafeencustomername(String safeencustomername) {
		this.safeencustomername = safeencustomername;
	}

	public String getSafeenheadcode() {
		return safeenheadcode;
	}

	public void setSafeenheadcode(String safeenheadcode) {
		this.safeenheadcode = safeenheadcode;
	}

	public List<CostalInvoicelBean> getInvoiceHeaderList() {
		return invoiceHeaderList;
	}

	public void setInvoiceHeaderList(List<CostalInvoicelBean> invoiceHeaderList) {
		this.invoiceHeaderList = invoiceHeaderList;
	}

	public List<CostalInvoicelBean> getInvoiceDetailList() {
		return invoiceDetailList;
	}

	public void setInvoiceDetailList(List<CostalInvoicelBean> invoiceDetailList) {
		this.invoiceDetailList = invoiceDetailList;
	}

	public List<CostalInvoicelBean> getInvoiceContainerList() {
		return invoiceContainerList;
	}

	public void setInvoiceContainerList(List<CostalInvoicelBean> invoiceContainerList) {
		this.invoiceContainerList = invoiceContainerList;
	}

	public List<BillOfLaddingBean> getBlList() {
		return blList;
	}

	public void setBlList(List<BillOfLaddingBean> blList) {
		this.blList = blList;
	}

	public List<CostalInvoicelBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<CostalInvoicelBean> customerList) {
		this.customerList = customerList;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getSlotsize() {
		return slotsize;
	}

	public void setSlotsize(String slotsize) {
		this.slotsize = slotsize;
	}

	public String getSlotloss() {
		return slotloss;
	}

	public void setSlotloss(String slotloss) {
		this.slotloss = slotloss;
	}

}
