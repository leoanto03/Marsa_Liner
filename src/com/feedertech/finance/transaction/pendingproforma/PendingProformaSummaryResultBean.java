package com.feedertech.finance.transaction.pendingproforma;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PendingProformaSummaryResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;
	// dropdowns
	private List vesselList;
	private List slotList;
	private List voyageList;
	private List stackList;
	public List getStackList() {
		return stackList;
	}
	public void setStackList(List stackList) {
		this.stackList = stackList;
	}
	public List getSlotList() {
		return slotList;
	}
	public void setSlotList(List slotList) {
		this.slotList = slotList;
	}
	public List getVoyageList() {
		return voyageList;
	}
	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
//private List serviceList;
	private List polList;
	private List podList;
	private List bookdtlList;
	

	
	public List getPolList() {
		return polList;
	}
	public List getBookdtlList() {
		return bookdtlList;
	}
	public void setBookdtlList(List bookdtlList) {
		this.bookdtlList = bookdtlList;
	}
	public void setPolList(List polList) {
		this.polList = polList;
	}
	public List getPodList() {
		return podList;
	}
	public void setPodList(List podList) {
		this.podList = podList;
	}

	public List getVesselList() {
		return vesselList;
	}
	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}
	
	
	 private List <PendingProformaSummary>invoiceBean;
	public List<PendingProformaSummary> getInvoiceBean() {
		return invoiceBean;
	}
	public void setInvoiceBean(List<PendingProformaSummary> invoiceBean) {
		this.invoiceBean = invoiceBean;
	}
	
	

	
}
