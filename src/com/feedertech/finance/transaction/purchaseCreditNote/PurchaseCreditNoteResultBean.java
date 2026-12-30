package com.feedertech.finance.transaction.purchaseCreditNote;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PurchaseCreditNoteResultBean extends BasicResultBean {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<PurchaseCreditNoteBean> lCreditNoteBean;
	private List<PurchaseCreditNoteBean> lBean;

	
	
	
	public List<PurchaseCreditNoteBean> getlBean() {
		return lBean;
	}

	public void setlBean(List<PurchaseCreditNoteBean> lBean) {
		this.lBean = lBean;
	}

	private List<PurchaseCreditNoteBean> reverseList;
	private String creditNoteNo;
	private String sErrorMessage;

	private String companyCode ;
	public List<PurchaseCreditNoteBean> getlCreditNoteBean() {
		return lCreditNoteBean;
	}

	public void setlCreditNoteBean(List<PurchaseCreditNoteBean> lCreditNoteBean) {
		this.lCreditNoteBean = lCreditNoteBean;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public List<PurchaseCreditNoteBean> getReverseList() {
		return reverseList;
	}

	public void setReverseList(List<PurchaseCreditNoteBean> reverseList) {
		this.reverseList = reverseList;
	}

	public String getsErrorMessage() {
		return sErrorMessage;
	}

	public void setsErrorMessage(String sErrorMessage) {
		this.sErrorMessage = sErrorMessage;
	}

	public String getCreditNoteNo() {
		return creditNoteNo;
	}

	public void setCreditNoteNo(String creditNoteNo) {
		this.creditNoteNo = creditNoteNo;
	}
	
	private List<PurchaseCreditNoteBean> objPuCreHdrPenDraftBean;

    public List<PurchaseCreditNoteBean> getObjPuCreHdrPenDraftBean() {
		return objPuCreHdrPenDraftBean;
	}

	public void setObjPuCreHdrPenDraftBean(List<PurchaseCreditNoteBean> objPuCreHdrPenDraftBean) {
		this.objPuCreHdrPenDraftBean = objPuCreHdrPenDraftBean;
	}
	
	private List<PurchaseCreditNoteBean> objPurcreditLstBean;

    public List<PurchaseCreditNoteBean> getObjPurcreditLstBean() {
		return objPurcreditLstBean;
	}

	public void setObjPurcreditLstBean(List<PurchaseCreditNoteBean> objPurcreditLstBean) {
		this.objPurcreditLstBean = objPurcreditLstBean;
	}
	
}
