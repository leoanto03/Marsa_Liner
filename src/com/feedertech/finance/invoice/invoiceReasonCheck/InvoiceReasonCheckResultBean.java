package com.feedertech.finance.invoice.invoiceReasonCheck;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

/**
 * Response payload for the Invoice Reason Check screen.
 *
 * Carries the dropdown lists, the BL-side detail (loading), the quotation-side
 * detail, and the computed reason explaining why the BL does / does not match
 * the quotation for invoicing. Status/message/success plumbing is inherited
 * from {@link BasicResultBean}.
 */
public class InvoiceReasonCheckResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	/* ---- dropdown payloads ---- */
	private List<SelectivityBean> lBlList;
	private List<SelectivityBean> lQuotationList;

	/* ---- BL / loading side ---- */
	private String blNo;
	private String vessel;
	private String voyage;
	private String sector;
	private String pol;
	private String polIso;
	private String pod;
	private String podIso;
	private String fpod;
	private String fpodIso;
	private String customer;
	private String slot;
	private String subSlot;
	private String stack;
	private String billingTerms;
	private String specialTerms;
	private String sailingDate;

	/* ---- quotation side ---- */
	private String quotationNo;
	private String quotePol;
	private String quotePolIso;
	private String quotePod;
	private String quotePodIso;
	private String quotePot;
	private String quotePotIso;
	private String quoteContainerType;
	private String quoteTerms;
	private String quoteType;
	private String validFrom;
	private String validTill;
	private String quotePayer;

	/* ---- outcome ---- */
	/** true = quotation matches the BL on every checked condition. */
	private boolean matched;
	/** human-readable explanation of the (mis)match. */
	private String reason;
	/** department responsible for acting on the reason (PRICING / OPERATIONS / BILLING / CREDIT CONTROL). */
	private String department;

	public List<SelectivityBean> getlBlList() {
		return lBlList;
	}

	public void setlBlList(List<SelectivityBean> lBlList) {
		this.lBlList = lBlList;
	}

	public List<SelectivityBean> getlQuotationList() {
		return lQuotationList;
	}

	public void setlQuotationList(List<SelectivityBean> lQuotationList) {
		this.lQuotationList = lQuotationList;
	}

	public String getBlNo() {
		return blNo;
	}

	public void setBlNo(String blNo) {
		this.blNo = blNo;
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

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPolIso() {
		return polIso;
	}

	public void setPolIso(String polIso) {
		this.polIso = polIso;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getPodIso() {
		return podIso;
	}

	public void setPodIso(String podIso) {
		this.podIso = podIso;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getFpodIso() {
		return fpodIso;
	}

	public void setFpodIso(String fpodIso) {
		this.fpodIso = fpodIso;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getSubSlot() {
		return subSlot;
	}

	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}

	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	public String getBillingTerms() {
		return billingTerms;
	}

	public void setBillingTerms(String billingTerms) {
		this.billingTerms = billingTerms;
	}

	public String getSpecialTerms() {
		return specialTerms;
	}

	public void setSpecialTerms(String specialTerms) {
		this.specialTerms = specialTerms;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

	public String getQuotePol() {
		return quotePol;
	}

	public void setQuotePol(String quotePol) {
		this.quotePol = quotePol;
	}

	public String getQuotePolIso() {
		return quotePolIso;
	}

	public void setQuotePolIso(String quotePolIso) {
		this.quotePolIso = quotePolIso;
	}

	public String getQuotePod() {
		return quotePod;
	}

	public void setQuotePod(String quotePod) {
		this.quotePod = quotePod;
	}

	public String getQuotePodIso() {
		return quotePodIso;
	}

	public void setQuotePodIso(String quotePodIso) {
		this.quotePodIso = quotePodIso;
	}

	public String getQuotePot() {
		return quotePot;
	}

	public void setQuotePot(String quotePot) {
		this.quotePot = quotePot;
	}

	public String getQuotePotIso() {
		return quotePotIso;
	}

	public void setQuotePotIso(String quotePotIso) {
		this.quotePotIso = quotePotIso;
	}

	public String getQuoteContainerType() {
		return quoteContainerType;
	}

	public void setQuoteContainerType(String quoteContainerType) {
		this.quoteContainerType = quoteContainerType;
	}

	public String getQuoteTerms() {
		return quoteTerms;
	}

	public void setQuoteTerms(String quoteTerms) {
		this.quoteTerms = quoteTerms;
	}

	public String getQuoteType() {
		return quoteType;
	}

	public void setQuoteType(String quoteType) {
		this.quoteType = quoteType;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	public String getValidTill() {
		return validTill;
	}

	public void setValidTill(String validTill) {
		this.validTill = validTill;
	}

	public String getQuotePayer() {
		return quotePayer;
	}

	public void setQuotePayer(String quotePayer) {
		this.quotePayer = quotePayer;
	}

	public boolean isMatched() {
		return matched;
	}

	public void setMatched(boolean matched) {
		this.matched = matched;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}
}
