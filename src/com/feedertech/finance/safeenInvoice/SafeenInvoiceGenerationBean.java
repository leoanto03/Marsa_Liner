package com.feedertech.finance.safeenInvoice;

import java.util.ArrayList;

public class SafeenInvoiceGenerationBean {

	private String InvoiceNo;
	private String safeenInvoiceDate;
	private String invoiceDate;
	private String customer;
	private String agent;
	private String subject;
	private String BlNo;
	private String line;
	private String currency;
	private double exchangerate;
	private String voyage;
	private double BcAmount;
	private double TcAmount;
	private String vessel;
	private String vesselname;
	private String pol;
	private String pod;
	private String sector;
	private String company;
	private boolean SkipIRN;
	private String sailingdate;
	private String safeenInvoiceReferenceNo;
	private String CustomerName;
	private String description;
	private String dtlpol;
	private String dtlpod;
	private String SlNo;
	private String chargeType;
	private double twentyQty;
	private double fourtyQty;
	private double twentyRate;
	private double fourtyRate;
	private boolean cninvcheck;
	private String creditnoteinvoiceno;
	private String creditnoteno;

	private String type;
	private String containerno;
	private String weight;
	private String mlocode;
	private String payercode;
	private String slot;
	private String slotsize;
	private String containertype;
	private String contrtype;
	private String status;
	private String subslot;
	private String polseq;
	private String vgm;

	private double qty;
	private double rate;
	private double lumpsumrate;
	private String surid;
	private String vattype;
	private double vatperc;
	private double quotcurrencyrate;
	private double ofamountaed;
	private double amountBC;
	private double amountTC;
	private double vatexgrate;
	private String printList;
	ArrayList GIDtl;
	private String isLast;

	public ArrayList getGIDtl() {
		return GIDtl;
	}

	public void setGIDtl(ArrayList gIDtl) {
		GIDtl = gIDtl;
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

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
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

	public String getMlocode() {
		return mlocode;
	}

	public void setMlocode(String mlocode) {
		this.mlocode = mlocode;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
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

	public String getChargeType() {
		return chargeType;
	}

	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}

	public void setFourtyRate(int fourtyRate) {
		this.fourtyRate = fourtyRate;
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

	public String getCurrencyDtl() {
		return currencyDtl;
	}

	public void setCurrencyDtl(String currencyDtl) {
		this.currencyDtl = currencyDtl;
	}

	private String sacCode;
	private String particulars;
	private String currencyDtl;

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

	public String getBlNo() {
		return BlNo;
	}

	public void setBlNo(String blNo) {
		BlNo = blNo;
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

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public double getBcAmount() {
		return BcAmount;
	}

	public void setBcAmount(double bcAmount) {
		BcAmount = bcAmount;
	}

	public double getTcAmount() {
		return TcAmount;
	}

	public void setTcAmount(double tcAmount) {
		TcAmount = tcAmount;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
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

	public String getSailingdate() {
		return sailingdate;
	}

	public void setSailingdate(String sailingdate) {
		this.sailingdate = sailingdate;
	}

	public String getSafeenInvoiceReferenceNo() {
		return safeenInvoiceReferenceNo;
	}

	public void setSafeenInvoiceReferenceNo(String safeenInvoiceReferenceNo) {
		this.safeenInvoiceReferenceNo = safeenInvoiceReferenceNo;
	}

	public String getCustomerName() {
		return CustomerName;
	}

	public void setCustomerName(String customerName) {
		CustomerName = customerName;
	}

	public String getInvoiceNo() {
		return InvoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		InvoiceNo = invoiceNo;
	}

	public String getSafeenInvoiceDate() {
		return safeenInvoiceDate;
	}

	public void setSafeenInvoiceDate(String safeenInvoiceDate) {
		this.safeenInvoiceDate = safeenInvoiceDate;
	}

	public boolean isSkipIRN() {
		return SkipIRN;
	}

	public void setSkipIRN(boolean skipIRN) {
		SkipIRN = skipIRN;
	}

	public String getSlNo() {
		return SlNo;
	}

	public void setSlNo(String slNo) {
		SlNo = slNo;
	}

	public String getSlotsize() {
		return slotsize;
	}

	public void setSlotsize(String slotsize) {
		this.slotsize = slotsize;
	}

	public String getPolseq() {
		return polseq;
	}

	public void setPolseq(String polseq) {
		this.polseq = polseq;
	}

	public String getContainertype() {
		return containertype;
	}

	public void setContainertype(String containertype) {
		this.containertype = containertype;
	}

	public String getAgent() {
		return agent;
	}

	public void setAgent(String agent) {
		this.agent = agent;
	}

	public double getExchangerate() {
		return exchangerate;
	}

	public void setExchangerate(double exchangerate) {
		this.exchangerate = exchangerate;
	}

	public double getTwentyQty() {
		return twentyQty;
	}

	public void setTwentyQty(double twentyQty) {
		this.twentyQty = twentyQty;
	}

	public double getFourtyQty() {
		return fourtyQty;
	}

	public void setFourtyQty(double fourtyQty) {
		this.fourtyQty = fourtyQty;
	}

	public double getTwentyRate() {
		return twentyRate;
	}

	public void setTwentyRate(double twentyRate) {
		this.twentyRate = twentyRate;
	}

	public double getFourtyRate() {
		return fourtyRate;
	}

	public void setFourtyRate(double fourtyRate) {
		this.fourtyRate = fourtyRate;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getVgm() {
		return vgm;
	}

	public void setVgm(String vgm) {
		this.vgm = vgm;
	}

	public String getContrtype() {
		return contrtype;
	}

	public void setContrtype(String contrtype) {
		this.contrtype = contrtype;
	}

	public double getVatexgrate() {
		return vatexgrate;
	}

	public void setVatexgrate(double vatexgrate) {
		this.vatexgrate = vatexgrate;
	}

	public String getPrintList() {
		return printList;
	}

	public void setPrintList(String printList) {
		this.printList = printList;
	}

	public String getIsLast() {
		return isLast;
	}

	public void setIsLast(String isLast) {
		this.isLast = isLast;
	}

	public String getPayercode() {
		return payercode;
	}

	public void setPayercode(String payercode) {
		this.payercode = payercode;
	}

	
	public String getCustomername() {
		return customername;
	}

	public void setCustomername(String customername) {
		this.customername = customername;
	}

	public String getSafeencurrency() {
		return safeencurrency;
	}

	public void setSafeencurrency(String safeencurrency) {
		this.safeencurrency = safeencurrency;
	}

	public boolean isCninvcheck() {
		return cninvcheck;
	}

	public void setCninvcheck(boolean cninvcheck) {
		this.cninvcheck = cninvcheck;
	}

	public String getCreditnoteinvoiceno() {
		return creditnoteinvoiceno;
	}

	public void setCreditnoteinvoiceno(String creditnoteinvoiceno) {
		this.creditnoteinvoiceno = creditnoteinvoiceno;
	}

	public String getCreditnoteno() {
		return creditnoteno;
	}

	public void setCreditnoteno(String creditnoteno) {
		this.creditnoteno = creditnoteno;
	}

	public String getVesselname() {
		return vesselname;
	}

	public void setVesselname(String vesselname) {
		this.vesselname = vesselname;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	private String customername;
	private String safeencurrency;
	
	

}
