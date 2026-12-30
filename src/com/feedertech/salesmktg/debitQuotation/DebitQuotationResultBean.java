package com.feedertech.salesmktg.debitQuotation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteBean;

public class DebitQuotationResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<DebitQuotationBean> lQuotationBean;
	private List ldata;
	private String emailids;
	private String comments;
	private List<DebitNoteBean> debitList;
	public List<DebitQuotationBean> getlQuotationBean() {
		return lQuotationBean;
	}

	public void setlQuotationBean(List<DebitQuotationBean> lQuotationBean) {
		this.lQuotationBean = lQuotationBean;
	}

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

	public String getEmailids() {
		return emailids;
	}

	public void setEmailids(String emailids) {
		this.emailids = emailids;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public List<DebitNoteBean> getDebitList() {
		return debitList;
	}

	public void setDebitList(List<DebitNoteBean> debitList) {
		this.debitList = debitList;
	}

}
