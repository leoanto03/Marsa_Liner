package com.feedertech.finance.safeenInvoice;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.creditnote.CreditNoteSyncBean;

public class SafeenInvoiceGenerationResultBean extends BasicResultBean implements Serializable {

	private List<SafeenInvoiceGenerationBean> draftListBean; 
	private List<SafeenInvoiceGenerationInvoiceBean> draftDetailsBean;
	private List<SafeenInvoiceGenerationBean> detailsBean;
	
	
	private SafeenInvoiceGenerationInvoiceBean InvoiceViewdetails;
	
	private List<SafeenInvoiceGenerationInvoiceBean> searchList;
	
	private List<SafeenInvoiceGenerationBean> viewList;
	
	private List<CreditNoteSyncBean> creditNotesyncbean;
	private List<CreditNoteSyncBean> creditNoteInvoiceViewdetails;
	private CreditNoteSyncBean creditNoteHDRInvoiceViewdetails;
	
	
	private List<GeneralInvoiceBean> generalInvoiceDraftList; 
	private List<GeneralInvoiceBean> generalInvoiceDraftBean;
	private GeneralInvoiceBean generalInvoiceViewBean;
	private List<GeneralInvoiceBean> generalInvoiceListBena;
	
	
	public List<SafeenInvoiceGenerationBean> getDraftListBean() {
		return draftListBean;
	}

	public void setDraftListBean(List<SafeenInvoiceGenerationBean> draftListBean) {
		this.draftListBean = draftListBean;
	}

	public List<SafeenInvoiceGenerationInvoiceBean> getDraftDetailsBean() {
		return draftDetailsBean;
	}

	public void setDraftDetailsBean(List<SafeenInvoiceGenerationInvoiceBean> draftDetailsBean) {
		this.draftDetailsBean = draftDetailsBean;
	}

	public List<SafeenInvoiceGenerationBean> getDetailsBean() {
		return detailsBean;
	}

	public void setDetailsBean(List<SafeenInvoiceGenerationBean> detailsBean) {
		this.detailsBean = detailsBean;
	}

	public SafeenInvoiceGenerationInvoiceBean getInvoiceViewdetails() {
		return InvoiceViewdetails;
	}

	public void setInvoiceViewdetails(SafeenInvoiceGenerationInvoiceBean invoiceViewdetails) {
		InvoiceViewdetails = invoiceViewdetails;
	}

	public List<SafeenInvoiceGenerationInvoiceBean> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<SafeenInvoiceGenerationInvoiceBean> searchList) {
		this.searchList = searchList;
	}

	public List<CreditNoteSyncBean> getCreditNotesyncbean() {
		return creditNotesyncbean;
	}

	public void setCreditNotesyncbean(List<CreditNoteSyncBean> creditNotesyncbean) {
		this.creditNotesyncbean = creditNotesyncbean;
	}

	public List<CreditNoteSyncBean> getCreditNoteInvoiceViewdetails() {
		return creditNoteInvoiceViewdetails;
	}

	public void setCreditNoteInvoiceViewdetails(List<CreditNoteSyncBean> creditNoteInvoiceViewdetails) {
		this.creditNoteInvoiceViewdetails = creditNoteInvoiceViewdetails;
	}

	public CreditNoteSyncBean getCreditNoteHDRInvoiceViewdetails() {
		return creditNoteHDRInvoiceViewdetails;
	}

	public void setCreditNoteHDRInvoiceViewdetails(CreditNoteSyncBean creditNoteHDRInvoiceViewdetails) {
		this.creditNoteHDRInvoiceViewdetails = creditNoteHDRInvoiceViewdetails;
	}

	public List<SafeenInvoiceGenerationBean> getViewList() {
		return viewList;
	}

	public void setViewList(List<SafeenInvoiceGenerationBean> viewList) {
		this.viewList = viewList;
	}

	public List<GeneralInvoiceBean> getGeneralInvoiceDraftList() {
		return generalInvoiceDraftList;
	}

	public void setGeneralInvoiceDraftList(List<GeneralInvoiceBean> generalInvoiceDraftList) {
		this.generalInvoiceDraftList = generalInvoiceDraftList;
	}

	public List<GeneralInvoiceBean> getGeneralInvoiceDraftBean() {
		return generalInvoiceDraftBean;
	}

	public void setGeneralInvoiceDraftBean(List<GeneralInvoiceBean> generalInvoiceDraftBean) {
		this.generalInvoiceDraftBean = generalInvoiceDraftBean;
	}

	public List<GeneralInvoiceBean> getGeneralInvoiceListBena() {
		return generalInvoiceListBena;
	}

	public void setGeneralInvoiceListBena(List<GeneralInvoiceBean> generalInvoiceListBena) {
		this.generalInvoiceListBena = generalInvoiceListBena;
	}

	public GeneralInvoiceBean getGeneralInvoiceViewBean() {
		return generalInvoiceViewBean;
	}

	public void setGeneralInvoiceViewBean(GeneralInvoiceBean generalInvoiceViewBean) {
		this.generalInvoiceViewBean = generalInvoiceViewBean;
	}

	

	

	
	
	
	
}
