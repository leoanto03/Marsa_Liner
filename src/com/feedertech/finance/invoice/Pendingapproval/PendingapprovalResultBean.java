package com.feedertech.finance.invoice.Pendingapproval;

import java.util.List;

public class PendingapprovalResultBean {

	

	public Boolean Success;
	public String message;
	private List<PendingapprovalBean> lQuotationBean;
	
	private List<PendingapprovalBean> searchList;

	

	public List<PendingapprovalBean> getSearchList() {
		return searchList;
	}
	public void setSearchList(List<PendingapprovalBean> searchList) {
		this.searchList = searchList;
	}
	public List<PendingapprovalBean> getlQuotationBean() {
		return lQuotationBean;
	}
	public void setlQuotationBean(List<PendingapprovalBean> lQuotationBean) {
		this.lQuotationBean = lQuotationBean;
	}
	public Boolean getSuccess() {
		return Success;
	}
	public void setSuccess(Boolean success) {
		Success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	
}
