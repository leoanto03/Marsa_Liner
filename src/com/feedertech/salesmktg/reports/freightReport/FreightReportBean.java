package com.feedertech.salesmktg.reports.freightReport;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.transquotnew.TransQuotSelBean;

public class FreightReportBean implements Serializable {

	private String id;
	private String text;
	private String filename;
	private String mloshtname;
	private String pol;
	private String pod;
	private String pot;
	private String payerCode;
	private String validTo;
	private String validFrom;
	private String mlo;
	private String quotationtype;

	private String fromCust;
	private String validFrom1;
	private String validTo1;
	private String toCust;
	private String validFrom2;
	private String validTo2;

	private String mloshortname;
	private String validfrom;
	private String validto;
	private String rate;
	private String container;
	private String quotationNo;
	private String quatity;
	private String quotationdt;
	private String vessel;
	private String contType;
	private String voyage;
	private String custEmailId;
	private double amount;
	private String invoice;
	private String invoicedt;
	private int d20qty;
	private int d40qty;
	private int d45qty;
	private int m20qty;
	private int m40qty;
	private int m45qty;
	private int ri20qty;
	private int ri40qty;
	private int oog20qty;
	private int oog40qty;
	private int flexi20qty;
	private int flexi40qty;
	private int d20rate;
	private int d40rate;
	private int d45rate;
	private int m20rate;
	private int m40rate;
	private int m45rate;
	private int ri20rate;
	private int ri40rate;
	private int oog20rate;
	private int oog40rate;
	private int r20qty;
	private int r20rate;
	private int r40qty;
	private int r40rate;
	private int flexi20rate;
	private int flexi40rate;
	private int bafd20rate;
	private int etsd20rate;
	private int fueleud20rate;
	private String frmDate;
	private String toDate;
	private String poliso;
	private String podiso;
	private String sector;
	private String woNo;
	
	private ArrayList charges;
	private ArrayList chargesDetails;
	private List<QuotationBean> selQuotation;
	private List<TransQuotSelBean> selTransQuotation;
	private List<FreightReportBean> genQuotation;
	private String method;
	private boolean invQuotes;
	private String bason;
	private String bound;
	
	
	public String getBason() {
		return bason;
	}

	public void setBason(String bason) {
		this.bason = bason;
	}

	public int getFlexi20qty() {
		return flexi20qty;
	}

	public void setFlexi20qty(int flexi20qty) {
		this.flexi20qty = flexi20qty;
	}

	public int getFlexi40qty() {
		return flexi40qty;
	}

	public void setFlexi40qty(int flexi40qty) {
		this.flexi40qty = flexi40qty;
	}

	public int getFlexi20rate() {
		return flexi20rate;
	}

	public void setFlexi20rate(int flexi20rate) {
		this.flexi20rate = flexi20rate;
	}

	public int getFlexi40rate() {
		return flexi40rate;
	}

	public void setFlexi40rate(int flexi40rate) {
		this.flexi40rate = flexi40rate;
	}

	public int getBafd20rate() {
		return bafd20rate;
	}

	public void setBafd20rate(int bafd20rate) {
		this.bafd20rate = bafd20rate;
	}

	public int getEtsd20rate() {
		return etsd20rate;
	}

	public void setEtsd20rate(int etsd20rate) {
		this.etsd20rate = etsd20rate;
	}

	public int getFueleud20rate() {
		return fueleud20rate;
	}

	public void setFueleud20rate(int fueleud20rate) {
		this.fueleud20rate = fueleud20rate;
	}

	public boolean isInvQuotes() {
		return invQuotes;
	}

	public void setInvQuotes(boolean invQuotes) {
		this.invQuotes = invQuotes;
	}

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public List<TransQuotSelBean> getSelTransQuotation() {
		return selTransQuotation;
	}

	public void setSelTransQuotation(List<TransQuotSelBean> selTransQuotation) {
		this.selTransQuotation = selTransQuotation;
	}

	public List<QuotationBean> getSelQuotation() {
		return selQuotation;
	}

	public void setSelQuotation(List<QuotationBean> selQuotation) {
		this.selQuotation = selQuotation;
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

	public String getPoliso() {
		return poliso;
	}

	public void setPoliso(String poliso) {
		this.poliso = poliso;
	}

	public String getPodiso() {
		return podiso;
	}

	public void setPodiso(String podiso) {
		this.podiso = podiso;
	}

	public String getFrmDate() {
		return frmDate;
	}

	public void setFrmDate(String frmDate) {
		this.frmDate = frmDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	/**
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * @return the text
	 */
	public String getText() {
		return text;
	}

	/**
	 * @return the filename
	 */
	public String getFilename() {
		return filename;
	}

	/**
	 * @return the mloshtname
	 */
	public String getMloshtname() {
		return mloshtname;
	}

	/**
	 * @return the pol
	 */
	public String getPol() {
		return pol;
	}

	/**
	 * @return the pod
	 */
	public String getPod() {
		return pod;
	}

	/**
	 * @return the payerCode
	 */
	public String getPayerCode() {
		return payerCode;
	}

	/**
	 * @return the validTo
	 */
	public String getValidTo() {
		return validTo;
	}

	/**
	 * @return the validFrom
	 */
	public String getValidFrom() {
		return validFrom;
	}

	/**
	 * @return the mlo
	 */
	public String getMlo() {
		return mlo;
	}

	/**
	 * @return the fromCust
	 */
	public String getFromCust() {
		return fromCust;
	}

	/**
	 * @return the validFrom1
	 */
	public String getValidFrom1() {
		return validFrom1;
	}

	/**
	 * @return the validTo1
	 */
	public String getValidTo1() {
		return validTo1;
	}

	/**
	 * @return the toCust
	 */
	public String getToCust() {
		return toCust;
	}

	/**
	 * @return the validFrom2
	 */
	public String getValidFrom2() {
		return validFrom2;
	}

	/**
	 * @return the validTo2
	 */
	public String getValidTo2() {
		return validTo2;
	}

	/**
	 * @return the mloshortname
	 */
	public String getMloshortname() {
		return mloshortname;
	}

	/**
	 * @return the validfrom
	 */
	public String getValidfrom() {
		return validfrom;
	}

	/**
	 * @return the validto
	 */
	public String getValidto() {
		return validto;
	}

	/**
	 * @return the rate
	 */
	public String getRate() {
		return rate;
	}

	/**
	 * @return the container
	 */
	public String getContainer() {
		return container;
	}

	/**
	 * @return the quotationNo
	 */
	public String getQuotationNo() {
		return quotationNo;
	}

	/**
	 * @return the quatity
	 */
	public String getQuatity() {
		return quatity;
	}

	/**
	 * @return the quotationdt
	 */
	public String getQuotationdt() {
		return quotationdt;
	}

	/**
	 * @return the contType
	 */
	public String getContType() {
		return contType;
	}

	/**
	 * @return the voyage
	 */
	public String getVoyage() {
		return voyage;
	}

	/**
	 * @return the amount
	 */
	public double getAmount() {
		return amount;
	}

	/**
	 * @return the invoice
	 */
	public String getInvoice() {
		return invoice;
	}

	/**
	 * @return the invoicedt
	 */
	public String getInvoicedt() {
		return invoicedt;
	}

	/**
	 * @return the d20qty
	 */
	public int getD20qty() {
		return d20qty;
	}

	/**
	 * @return the d40qty
	 */
	public int getD40qty() {
		return d40qty;
	}

	/**
	 * @return the d45qty
	 */
	public int getD45qty() {
		return d45qty;
	}

	/**
	 * @return the m20qty
	 */
	public int getM20qty() {
		return m20qty;
	}

	/**
	 * @return the m40qty
	 */
	public int getM40qty() {
		return m40qty;
	}

	/**
	 * @return the m45qty
	 */
	public int getM45qty() {
		return m45qty;
	}

	/**
	 * @return the ri20qty
	 */
	public int getRi20qty() {
		return ri20qty;
	}

	/**
	 * @return the ri40qty
	 */
	public int getRi40qty() {
		return ri40qty;
	}

	/**
	 * @return the oog20qty
	 */
	public int getOog20qty() {
		return oog20qty;
	}

	/**
	 * @return the oog40qty
	 */
	public int getOog40qty() {
		return oog40qty;
	}

	/**
	 * @return the d20rate
	 */
	public int getD20rate() {
		return d20rate;
	}

	/**
	 * @return the d40rate
	 */
	public int getD40rate() {
		return d40rate;
	}

	/**
	 * @return the d45rate
	 */
	public int getD45rate() {
		return d45rate;
	}

	/**
	 * @return the m20rate
	 */
	public int getM20rate() {
		return m20rate;
	}

	/**
	 * @return the m40rate
	 */
	public int getM40rate() {
		return m40rate;
	}

	/**
	 * @return the m45rate
	 */
	public int getM45rate() {
		return m45rate;
	}

	/**
	 * @return the ri20rate
	 */
	public int getRi20rate() {
		return ri20rate;
	}

	/**
	 * @return the ri40rate
	 */
	public int getRi40rate() {
		return ri40rate;
	}

	/**
	 * @return the oog20rate
	 */
	public int getOog20rate() {
		return oog20rate;
	}

	/**
	 * @return the oog40rate
	 */
	public int getOog40rate() {
		return oog40rate;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * @param text
	 *            the text to set
	 */
	public void setText(String text) {
		this.text = text;
	}

	/**
	 * @param filename
	 *            the filename to set
	 */
	public void setFilename(String filename) {
		this.filename = filename;
	}

	/**
	 * @param mloshtname
	 *            the mloshtname to set
	 */
	public void setMloshtname(String mloshtname) {
		this.mloshtname = mloshtname;
	}

	/**
	 * @param pol
	 *            the pol to set
	 */
	public void setPol(String pol) {
		this.pol = pol;
	}

	/**
	 * @param pod
	 *            the pod to set
	 */
	public void setPod(String pod) {
		this.pod = pod;
	}

	/**
	 * @param payerCode
	 *            the payerCode to set
	 */
	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	/**
	 * @param validTo
	 *            the validTo to set
	 */
	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}

	/**
	 * @param validFrom
	 *            the validFrom to set
	 */
	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	/**
	 * @param mlo
	 *            the mlo to set
	 */
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	/**
	 * @param fromCust
	 *            the fromCust to set
	 */
	public void setFromCust(String fromCust) {
		this.fromCust = fromCust;
	}

	/**
	 * @param validFrom1
	 *            the validFrom1 to set
	 */
	public void setValidFrom1(String validFrom1) {
		this.validFrom1 = validFrom1;
	}

	/**
	 * @param validTo1
	 *            the validTo1 to set
	 */
	public void setValidTo1(String validTo1) {
		this.validTo1 = validTo1;
	}

	/**
	 * @param toCust
	 *            the toCust to set
	 */
	public void setToCust(String toCust) {
		this.toCust = toCust;
	}

	/**
	 * @param validFrom2
	 *            the validFrom2 to set
	 */
	public void setValidFrom2(String validFrom2) {
		this.validFrom2 = validFrom2;
	}

	/**
	 * @param validTo2
	 *            the validTo2 to set
	 */
	public void setValidTo2(String validTo2) {
		this.validTo2 = validTo2;
	}

	/**
	 * @param mloshortname
	 *            the mloshortname to set
	 */
	public void setMloshortname(String mloshortname) {
		this.mloshortname = mloshortname;
	}

	/**
	 * @param validfrom
	 *            the validfrom to set
	 */
	public void setValidfrom(String validfrom) {
		this.validfrom = validfrom;
	}

	/**
	 * @param validto
	 *            the validto to set
	 */
	public void setValidto(String validto) {
		this.validto = validto;
	}

	/**
	 * @param rate
	 *            the rate to set
	 */
	public void setRate(String rate) {
		this.rate = rate;
	}

	/**
	 * @param container
	 *            the container to set
	 */
	public void setContainer(String container) {
		this.container = container;
	}

	/**
	 * @param quotationNo
	 *            the quotationNo to set
	 */
	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

	/**
	 * @param quatity
	 *            the quatity to set
	 */
	public void setQuatity(String quatity) {
		this.quatity = quatity;
	}

	/**
	 * @param quotationdt
	 *            the quotationdt to set
	 */
	public void setQuotationdt(String quotationdt) {
		this.quotationdt = quotationdt;
	}

	/**
	 * @param contType
	 *            the contType to set
	 */
	public void setContType(String contType) {
		this.contType = contType;
	}

	/**
	 * @param voyage
	 *            the voyage to set
	 */
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	/**
	 * @param amount
	 *            the amount to set
	 */
	public void setAmount(double amount) {
		this.amount = amount;
	}

	/**
	 * @param invoice
	 *            the invoice to set
	 */
	public void setInvoice(String invoice) {
		this.invoice = invoice;
	}

	/**
	 * @param invoicedt
	 *            the invoicedt to set
	 */
	public void setInvoicedt(String invoicedt) {
		this.invoicedt = invoicedt;
	}

	/**
	 * @param d20qty
	 *            the d20qty to set
	 */
	public void setD20qty(int d20qty) {
		this.d20qty = d20qty;
	}

	/**
	 * @param d40qty
	 *            the d40qty to set
	 */
	public void setD40qty(int d40qty) {
		this.d40qty = d40qty;
	}

	/**
	 * @param d45qty
	 *            the d45qty to set
	 */
	public void setD45qty(int d45qty) {
		this.d45qty = d45qty;
	}

	/**
	 * @param m20qty
	 *            the m20qty to set
	 */
	public void setM20qty(int m20qty) {
		this.m20qty = m20qty;
	}

	/**
	 * @param m40qty
	 *            the m40qty to set
	 */
	public void setM40qty(int m40qty) {
		this.m40qty = m40qty;
	}

	/**
	 * @param m45qty
	 *            the m45qty to set
	 */
	public void setM45qty(int m45qty) {
		this.m45qty = m45qty;
	}

	/**
	 * @param ri20qty
	 *            the ri20qty to set
	 */
	public void setRi20qty(int ri20qty) {
		this.ri20qty = ri20qty;
	}

	/**
	 * @param ri40qty
	 *            the ri40qty to set
	 */
	public void setRi40qty(int ri40qty) {
		this.ri40qty = ri40qty;
	}

	/**
	 * @param oog20qty
	 *            the oog20qty to set
	 */
	public void setOog20qty(int oog20qty) {
		this.oog20qty = oog20qty;
	}

	/**
	 * @param oog40qty
	 *            the oog40qty to set
	 */
	public void setOog40qty(int oog40qty) {
		this.oog40qty = oog40qty;
	}

	/**
	 * @param d20rate
	 *            the d20rate to set
	 */
	public void setD20rate(int d20rate) {
		this.d20rate = d20rate;
	}

	/**
	 * @param d40rate
	 *            the d40rate to set
	 */
	public void setD40rate(int d40rate) {
		this.d40rate = d40rate;
	}

	/**
	 * @param d45rate
	 *            the d45rate to set
	 */
	public void setD45rate(int d45rate) {
		this.d45rate = d45rate;
	}

	/**
	 * @param m20rate
	 *            the m20rate to set
	 */
	public void setM20rate(int m20rate) {
		this.m20rate = m20rate;
	}

	/**
	 * @param m40rate
	 *            the m40rate to set
	 */
	public void setM40rate(int m40rate) {
		this.m40rate = m40rate;
	}

	/**
	 * @param m45rate
	 *            the m45rate to set
	 */
	public void setM45rate(int m45rate) {
		this.m45rate = m45rate;
	}

	/**
	 * @param ri20rate
	 *            the ri20rate to set
	 */
	public void setRi20rate(int ri20rate) {
		this.ri20rate = ri20rate;
	}

	/**
	 * @param ri40rate
	 *            the ri40rate to set
	 */
	public void setRi40rate(int ri40rate) {
		this.ri40rate = ri40rate;
	}

	/**
	 * @param oog20rate
	 *            the oog20rate to set
	 */
	public void setOog20rate(int oog20rate) {
		this.oog20rate = oog20rate;
	}

	/**
	 * @param oog40rate
	 *            the oog40rate to set
	 */
	public void setOog40rate(int oog40rate) {
		this.oog40rate = oog40rate;
	}

	/**
	 * @return the vessel
	 */
	public String getVessel() {
		return vessel;
	}

	/**
	 * @param vessel
	 *            the vessel to set
	 */
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	/**
	 * @return the r20qty
	 */
	public int getR20qty() {
		return r20qty;
	}

	/**
	 * @return the r20rate
	 */
	public int getR20rate() {
		return r20rate;
	}

	/**
	 * @return the r40qty
	 */
	public int getR40qty() {
		return r40qty;
	}

	/**
	 * @return the r40rate
	 */
	public int getR40rate() {
		return r40rate;
	}

	/**
	 * @param r20qty
	 *            the r20qty to set
	 */
	public void setR20qty(int r20qty) {
		this.r20qty = r20qty;
	}

	/**
	 * @param r20rate
	 *            the r20rate to set
	 */
	public void setR20rate(int r20rate) {
		this.r20rate = r20rate;
	}

	/**
	 * @param r40qty
	 *            the r40qty to set
	 */
	public void setR40qty(int r40qty) {
		this.r40qty = r40qty;
	}

	/**
	 * @param r40rate
	 *            the r40rate to set
	 */
	public void setR40rate(int r40rate) {
		this.r40rate = r40rate;
	}

	public String getCustEmailId() {
		return custEmailId;
	}

	public void setCustEmailId(String custEmailId) {
		this.custEmailId = custEmailId;
	}

	public List<FreightReportBean> getGenQuotation() {
		return genQuotation;
	}

	public void setGenQuotation(List<FreightReportBean> genQuotation) {
		this.genQuotation = genQuotation;
	}

	public String getPot() {
		return pot;
	}

	public void setPot(String pot) {
		this.pot = pot;
	}

	public String getWoNo() {
		return woNo;
	}

	public void setWoNo(String woNo) {
		this.woNo = woNo;
	}

	public String getQuotationtype() {
		return quotationtype;
	}

	public void setQuotationtype(String quotationtype) {
		this.quotationtype = quotationtype;
	}

	public String getBound() {
		return bound;
	}

	public void setBound(String bound) {
		this.bound = bound;
	}


}
