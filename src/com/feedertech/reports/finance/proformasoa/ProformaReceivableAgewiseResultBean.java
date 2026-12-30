package com.feedertech.reports.finance.proformasoa;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class ProformaReceivableAgewiseResultBean extends BasicResultBean {

	private List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList;
	private List<ProformaReceivableAgewiseBean> lReceivableAgewiseDtlList;
	private List<ProformaReceivableAgewiseBean> keylist;
	private String fromDate;
	
     private String userId;
	public List<ProformaReceivableAgewiseBean> getlReceivableAgewiseHdrList() {
		return lReceivableAgewiseHdrList;
	}

	
	public void setlReceivableAgewiseHdrList(List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList) {
		this.lReceivableAgewiseHdrList = lReceivableAgewiseHdrList;
	}

	public List<ProformaReceivableAgewiseBean> getlReceivableAgewiseDtlList() {
		return lReceivableAgewiseDtlList;
	}

	public void setlReceivableAgewiseDtlList(List<ProformaReceivableAgewiseBean> lReceivableAgewiseDtlList) {
		this.lReceivableAgewiseDtlList = lReceivableAgewiseDtlList;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public List<ProformaReceivableAgewiseBean> getKeylist() {
		return keylist;
	}

	public void setKeylist(List<ProformaReceivableAgewiseBean> keylist) {
		this.keylist = keylist;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

}
