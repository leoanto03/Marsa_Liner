package com.feedertech.finance.transaction.debitnote;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceBean;

public class DebitNoteResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<DebitNoteBean> lDebitNoteBean;
	private DebitNoteBean objDebitNoteBean;
	private DebitNoteBean objDebitVesselVoyageBean;
	private String filePath;
	private String debitNoteNumber;

	private List<GeneralInvoiceBean> payerList;
	
	
	
	public List<GeneralInvoiceBean> getPayerList() {
		return payerList;
	}

	public void setPayerList(List<GeneralInvoiceBean> payerList) {
		this.payerList = payerList;
	}

	public String getDebitNoteNumber() {
		return debitNoteNumber;
	}

	public void setDebitNoteNumber(String debitNoteNumber) {
		this.debitNoteNumber = debitNoteNumber;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public List<DebitNoteBean> getlDebitNoteBean() {
		return lDebitNoteBean;
	}

	public void setlDebitNoteBean(List<DebitNoteBean> lDebitNoteBean) {
		this.lDebitNoteBean = lDebitNoteBean;
	}

	public DebitNoteBean getObjDebitNoteBean() {
		return objDebitNoteBean;
	}

	public void setObjDebitNoteBean(DebitNoteBean objDebitNoteBean) {
		this.objDebitNoteBean = objDebitNoteBean;
	}

	public DebitNoteBean getObjDebitVesselVoyageBean() {
		return objDebitVesselVoyageBean;
	}

	public void setObjDebitVesselVoyageBean(DebitNoteBean objDebitVesselVoyageBean) {
		this.objDebitVesselVoyageBean = objDebitVesselVoyageBean;
	}
	
	

}