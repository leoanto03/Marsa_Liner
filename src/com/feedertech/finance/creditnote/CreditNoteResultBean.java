package com.feedertech.finance.creditnote;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CreditNoteResultBean extends BasicResultBean {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<CreditNoteBean> lBulkInvBean;
	private List<CreditNoteBean> lCreditNoteBean;
	private List<CreditNoteBean> lJournalVoucherBean;
	private List<CreditNoteBean> lBulkInvBeanCN;
	private String creditNoteCode;
	/** VAT defaults resolved for a single Credit Note line (see CreditNoteController#getVatAccountCreditNote). */
	private CreditNoteDetailBean bCreditNote;


	

	private List<CreditNoteBean> lcreditNote;



	public List<CreditNoteBean> getlCreditNoteBean() {
		return lCreditNoteBean;
	}

	public void setlCreditNoteBean(List<CreditNoteBean> lCreditNoteBean) {
		this.lCreditNoteBean = lCreditNoteBean;
	}

	public List<CreditNoteBean> getlBulkInvBean() {
		return lBulkInvBean;
	}

	public void setlBulkInvBean(List<CreditNoteBean> lBulkInvBean) {
		this.lBulkInvBean = lBulkInvBean;
	}

	public List<CreditNoteBean> getlJournalVoucherBean() {
		return lJournalVoucherBean;
	}

	public void setlJournalVoucherBean(List<CreditNoteBean> lJournalVoucherBean) {
		this.lJournalVoucherBean = lJournalVoucherBean;
	}

	public List<CreditNoteBean> getLcreditNote() {
		return lcreditNote;
	}

	public void setLcreditNote(List<CreditNoteBean> lcreditNote) {
		this.lcreditNote = lcreditNote;
	}

	public List<CreditNoteBean> getlBulkInvBeanCN() {
		return lBulkInvBeanCN;
	}

	public void setlBulkInvBeanCN(List<CreditNoteBean> lBulkInvBeanCN) {
		this.lBulkInvBeanCN = lBulkInvBeanCN;
	}

	public String getCreditNoteCode() {
		return creditNoteCode;
	}

	public void setCreditNoteCode(String creditNoteCode) {
		this.creditNoteCode = creditNoteCode;
	}
	public CreditNoteDetailBean getbCreditNote() {
		return bCreditNote;
	}

	public void setbCreditNote(CreditNoteDetailBean bCreditNote) {
		this.bCreditNote = bCreditNote;
	}
}
