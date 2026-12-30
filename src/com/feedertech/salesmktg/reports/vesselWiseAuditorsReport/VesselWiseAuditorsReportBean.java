package com.feedertech.salesmktg.reports.vesselWiseAuditorsReport;

import java.util.HashMap;

public class VesselWiseAuditorsReportBean {

	private String id;
	private double text1;

	public double getText1() {
		return text1;
	}
	public void setText1(double text1) {
		this.text1 = text1;
	}
	private String text;
	private String mlocode;
	private String mloname;
	private String voyage;
	private String vessel;
	private String pol;
	private String pod;
	private String mlo;
	private String slotac;
	private String invoiceValidTo;
	private String invoiceValidFrom;
	private String validFrom;
	private String validTo;
	private String fpod;
	private String quotation;
	private String surcharge;
	private int m20qty;
	private double m20rate;
	private int m40qty;
	private double m40rate;
	private int m45qty;
	private double m45rate;
	private int d20qty;
	private double d20rate;
	private int d40qty;
	private double d40rate;
	private int d45qty;
	private double d45rate;
	private int r20qty;
	private double r20rate;
	private int r40qty;
	private double r40rate;
	private int OOG20qty;
	private int OOG40qty;
	private double OOG20rate;
	private double OOG40rate;
	private int RI20qty;
	private double RI20rate;
	private int RI40qty;
	private double RI40rate;
	private int totalteus;
	private double revenue;
	private String portCode;
	private String portSeq;
	private String invoiceQuot;
	private String phcNo;
	private String debitNo;
	private String sailingdate;
	private String remarks;
	private String oogSlot;
	private double oogAmt;
	private double phcAmt;
	private double debitAmt;
	private double totalOogAmt;
	private double totalPHCAmt;
	private double totalDebitAmt;
	private double creditAmt;
	private double totalCreditAmt;
	private String creditNo;
	private String vesselOptr;
	private String invoiceNo;
	private double invoiceAmt;
	private String sumamt;
	private HashMap<String, Double> qtyrate;
	private String filename;
	private double ladenrate;
	private double emptyrate;
	private int ladenteus;
	private int emptyteus;
	private double emptyrev;
	private double ladenrev;
	private String mloName;
	private String subject;
	
	
	public String getMloName() {
		return mloName;
	}
	public void setMloName(String mloName) {
		this.mloName = mloName;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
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
	public String getMlocode() {
		return mlocode;
	}
	public void setMlocode(String mlocode) {
		this.mlocode = mlocode;
	}
	public String getMloname() {
		return mloname;
	}
	public void setMloname(String mloname) {
		this.mloname = mloname;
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
	public String getMlo() {
		return mlo;
	}
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}
	public String getSlotac() {
		return slotac;
	}
	public void setSlotac(String slotac) {
		this.slotac = slotac;
	}
	public String getInvoiceValidTo() {
		return invoiceValidTo;
	}
	public void setInvoiceValidTo(String invoiceValidTo) {
		this.invoiceValidTo = invoiceValidTo;
	}
	public String getInvoiceValidFrom() {
		return invoiceValidFrom;
	}
	public void setInvoiceValidFrom(String invoiceValidFrom) {
		this.invoiceValidFrom = invoiceValidFrom;
	}
	public String getValidFrom() {
		return validFrom;
	}
	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}
	public String getValidTo() {
		return validTo;
	}
	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}
	public String getFpod() {
		return fpod;
	}
	public void setFpod(String fpod) {
		this.fpod = fpod;
	}
	public String getQuotation() {
		return quotation;
	}
	public void setQuotation(String quotation) {
		this.quotation = quotation;
	}
	public String getSurcharge() {
		return surcharge;
	}
	public void setSurcharge(String surcharge) {
		this.surcharge = surcharge;
	}
	public int getM20qty() {
		return m20qty;
	}
	public void setM20qty(int m20qty) {
		this.m20qty = m20qty;
	}
	public double getM20rate() {
		return m20rate;
	}
	public void setM20rate(double m20rate) {
		this.m20rate = m20rate;
	}
	public int getM40qty() {
		return m40qty;
	}
	public void setM40qty(int m40qty) {
		this.m40qty = m40qty;
	}
	public double getM40rate() {
		return m40rate;
	}
	public void setM40rate(double m40rate) {
		this.m40rate = m40rate;
	}
	public int getM45qty() {
		return m45qty;
	}
	public void setM45qty(int m45qty) {
		this.m45qty = m45qty;
	}
	public double getM45rate() {
		return m45rate;
	}
	public void setM45rate(double m45rate) {
		this.m45rate = m45rate;
	}
	public int getD20qty() {
		return d20qty;
	}
	public void setD20qty(int d20qty) {
		this.d20qty = d20qty;
	}
	public double getD20rate() {
		return d20rate;
	}
	public void setD20rate(double d20rate) {
		this.d20rate = d20rate;
	}
	public int getD40qty() {
		return d40qty;
	}
	public void setD40qty(int d40qty) {
		this.d40qty = d40qty;
	}
	public double getD40rate() {
		return d40rate;
	}
	public void setD40rate(double d40rate) {
		this.d40rate = d40rate;
	}
	public int getD45qty() {
		return d45qty;
	}
	public void setD45qty(int d45qty) {
		this.d45qty = d45qty;
	}
	public double getD45rate() {
		return d45rate;
	}
	public void setD45rate(double d45rate) {
		this.d45rate = d45rate;
	}
	public int getR20qty() {
		return r20qty;
	}
	public void setR20qty(int r20qty) {
		this.r20qty = r20qty;
	}
	public double getR20rate() {
		return r20rate;
	}
	public void setR20rate(double r20rate) {
		this.r20rate = r20rate;
	}
	public int getR40qty() {
		return r40qty;
	}
	public void setR40qty(int r40qty) {
		this.r40qty = r40qty;
	}
	public double getR40rate() {
		return r40rate;
	}
	public void setR40rate(double r40rate) {
		this.r40rate = r40rate;
	}
	public int getOOG20qty() {
		return OOG20qty;
	}
	public void setOOG20qty(int oOG20qty) {
		OOG20qty = oOG20qty;
	}
	public int getOOG40qty() {
		return OOG40qty;
	}
	public void setOOG40qty(int oOG40qty) {
		OOG40qty = oOG40qty;
	}
	public double getOOG20rate() {
		return OOG20rate;
	}
	public void setOOG20rate(double oOG20rate) {
		OOG20rate = oOG20rate;
	}
	public double getOOG40rate() {
		return OOG40rate;
	}
	public void setOOG40rate(double oOG40rate) {
		OOG40rate = oOG40rate;
	}
	public int getRI20qty() {
		return RI20qty;
	}
	public void setRI20qty(int rI20qty) {
		RI20qty = rI20qty;
	}
	public double getRI20rate() {
		return RI20rate;
	}
	public void setRI20rate(double rI20rate) {
		RI20rate = rI20rate;
	}
	public int getRI40qty() {
		return RI40qty;
	}
	public void setRI40qty(int rI40qty) {
		RI40qty = rI40qty;
	}
	public double getRI40rate() {
		return RI40rate;
	}
	public void setRI40rate(double rI40rate) {
		RI40rate = rI40rate;
	}
	public int getTotalteus() {
		return totalteus;
	}
	public void setTotalteus(int totalteus) {
		this.totalteus = totalteus;
	}
	public double getRevenue() {
		return revenue;
	}
	public void setRevenue(double revenue) {
		this.revenue = revenue;
	}
	public String getPortCode() {
		return portCode;
	}
	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	public String getPortSeq() {
		return portSeq;
	}
	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}
	public String getInvoiceQuot() {
		return invoiceQuot;
	}
	public void setInvoiceQuot(String invoiceQuot) {
		this.invoiceQuot = invoiceQuot;
	}
	public String getPhcNo() {
		return phcNo;
	}
	public void setPhcNo(String phcNo) {
		this.phcNo = phcNo;
	}
	public String getDebitNo() {
		return debitNo;
	}
	public void setDebitNo(String debitNo) {
		this.debitNo = debitNo;
	}
	public String getSailingdate() {
		return sailingdate;
	}
	public void setSailingdate(String sailingdate) {
		this.sailingdate = sailingdate;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getOogSlot() {
		return oogSlot;
	}
	public void setOogSlot(String oogSlot) {
		this.oogSlot = oogSlot;
	}
	public double getOogAmt() {
		return oogAmt;
	}
	public void setOogAmt(double oogAmt) {
		this.oogAmt = oogAmt;
	}
	public double getPhcAmt() {
		return phcAmt;
	}
	public void setPhcAmt(double phcAmt) {
		this.phcAmt = phcAmt;
	}
	public double getDebitAmt() {
		return debitAmt;
	}
	public void setDebitAmt(double debitAmt) {
		this.debitAmt = debitAmt;
	}
	public double getTotalOogAmt() {
		return totalOogAmt;
	}
	public void setTotalOogAmt(double totalOogAmt) {
		this.totalOogAmt = totalOogAmt;
	}
	public double getTotalPHCAmt() {
		return totalPHCAmt;
	}
	public void setTotalPHCAmt(double totalPHCAmt) {
		this.totalPHCAmt = totalPHCAmt;
	}
	public double getTotalDebitAmt() {
		return totalDebitAmt;
	}
	public void setTotalDebitAmt(double totalDebitAmt) {
		this.totalDebitAmt = totalDebitAmt;
	}
	public double getCreditAmt() {
		return creditAmt;
	}
	public void setCreditAmt(double creditAmt) {
		this.creditAmt = creditAmt;
	}
	public double getTotalCreditAmt() {
		return totalCreditAmt;
	}
	public void setTotalCreditAmt(double totalCreditAmt) {
		this.totalCreditAmt = totalCreditAmt;
	}
	public String getCreditNo() {
		return creditNo;
	}
	public void setCreditNo(String creditNo) {
		this.creditNo = creditNo;
	}
	public String getVesselOptr() {
		return vesselOptr;
	}
	public void setVesselOptr(String vesselOptr) {
		this.vesselOptr = vesselOptr;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public double getInvoiceAmt() {
		return invoiceAmt;
	}
	public void setInvoiceAmt(double invoiceAmt) {
		this.invoiceAmt = invoiceAmt;
	}
	public String getSumamt() {
		return sumamt;
	}
	public void setSumamt(String sumamt) {
		this.sumamt = sumamt;
	}
	public HashMap<String, Double> getQtyrate() {
		return qtyrate;
	}
	public void setQtyrate(HashMap<String, Double> qtyrate) {
		this.qtyrate = qtyrate;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public double getLadenrate() {
		return ladenrate;
	}
	public void setLadenrate(double ladenrate) {
		this.ladenrate = ladenrate;
	}
	public double getEmptyrate() {
		return emptyrate;
	}
	public void setEmptyrate(double emptyrate) {
		this.emptyrate = emptyrate;
	}
	public int getLadenteus() {
		return ladenteus;
	}
	public void setLadenteus(int ladenteus) {
		this.ladenteus = ladenteus;
	}
	public int getEmptyteus() {
		return emptyteus;
	}
	public void setEmptyteus(int emptyteus) {
		this.emptyteus = emptyteus;
	}
	public double getEmptyrev() {
		return emptyrev;
	}
	public void setEmptyrev(double emptyrev) {
		this.emptyrev = emptyrev;
	}
	public double getLadenrev() {
		return ladenrev;
	}
	public void setLadenrev(double ladenrev) {
		this.ladenrev = ladenrev;
	}

 

}
