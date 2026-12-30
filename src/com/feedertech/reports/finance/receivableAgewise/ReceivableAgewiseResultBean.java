package com.feedertech.reports.finance.receivableAgewise;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class ReceivableAgewiseResultBean extends BasicResultBean {

	private List<ReceivableAgewiseBean> lReceivableAgewiseHdrList;
	private List<ReceivableAgewiseBean> lReceivableAgewiseDtlList;
	private List<ReceivableAgewiseBean> keylist;
	private String fromDate;
	private List<ReceivableAgewiseBean> payerSoaList;
	private List<ReceivableAgewiseBean> ageingList;
	
     private String userId;
	public List<ReceivableAgewiseBean> getlReceivableAgewiseHdrList() {
		return lReceivableAgewiseHdrList;
	}

	
	public void setlReceivableAgewiseHdrList(List<ReceivableAgewiseBean> lReceivableAgewiseHdrList) {
		this.lReceivableAgewiseHdrList = lReceivableAgewiseHdrList;
	}

	public List<ReceivableAgewiseBean> getlReceivableAgewiseDtlList() {
		return lReceivableAgewiseDtlList;
	}

	public void setlReceivableAgewiseDtlList(List<ReceivableAgewiseBean> lReceivableAgewiseDtlList) {
		this.lReceivableAgewiseDtlList = lReceivableAgewiseDtlList;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public List<ReceivableAgewiseBean> getKeylist() {
		return keylist;
	}

	public void setKeylist(List<ReceivableAgewiseBean> keylist) {
		this.keylist = keylist;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public List<ReceivableAgewiseBean> getPayerSoaList() { return payerSoaList; }
	public void setPayerSoaList(List<ReceivableAgewiseBean> payerSoaList) { this.payerSoaList = payerSoaList; }

	public List<ReceivableAgewiseBean> getAgeingList() { return ageingList; }
	public void setAgeingList(List<ReceivableAgewiseBean> ageingList) { this.ageingList = ageingList; }

}
