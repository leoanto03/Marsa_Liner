package com.feedertech.salesmktg.purchaseQuote;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PurchaseQuoteResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<PurchaseQuoteBean> lQuotationBean;
	private List ldata;
	
	private Integer quoteCount;
	private String approvalStatus;
	private String errorMessage;
	private String estimateCode;
	private String  estimateCodeInPurQuote;
	private String approvalStatusDate;

	public List<PurchaseQuoteBean> getlQuotationBean() {
		return lQuotationBean;
	}

	public void setlQuotationBean(List<PurchaseQuoteBean> lQuotationBean) {
		this.lQuotationBean = lQuotationBean;
	}

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

	public Integer getQuoteCount() {
		return quoteCount;
	}

	public void setQuoteCount(Integer quoteCount) {
		this.quoteCount = quoteCount;
	}

	public String getApprovalStatus() {
		return approvalStatus;
	}

	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public String getEstimateCode() {
		return estimateCode;
	}

	public void setEstimateCode(String estimateCode) {
		this.estimateCode = estimateCode;
	}

	public String getEstimateCodeInPurQuote() {
		return estimateCodeInPurQuote;
	}

	public void setEstimateCodeInPurQuote(String estimateCodeInPurQuote) {
		this.estimateCodeInPurQuote = estimateCodeInPurQuote;
	}

	public String getApprovalStatusDate() {
		return approvalStatusDate;
	}

	public void setApprovalStatusDate(String approvalStatusDate) {
		this.approvalStatusDate = approvalStatusDate;
	}
	
	

}
