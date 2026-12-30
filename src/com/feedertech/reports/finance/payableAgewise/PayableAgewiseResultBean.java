package com.feedertech.reports.finance.payableAgewise;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PayableAgewiseResultBean extends BasicResultBean {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private List<PayableAgewiseBean> lPayableAgewiseHdrList;
	private List<PayableAgewiseBean> lPayableAgewiseDtlList;

	// Supplier SOA popup payloads
	private List<PayableAgewiseBean> supplierSoaList;
	private List<PayableAgewiseBean> ageingList;

	public List<PayableAgewiseBean> getlPayableAgewiseHdrList() {
		return lPayableAgewiseHdrList;
	}

	public void setlPayableAgewiseHdrList(List<PayableAgewiseBean> lPayableAgewiseHdrList) {
		this.lPayableAgewiseHdrList = lPayableAgewiseHdrList;
	}

	public List<PayableAgewiseBean> getlPayableAgewiseDtlList() {
		return lPayableAgewiseDtlList;
	}

	public void setlPayableAgewiseDtlList(List<PayableAgewiseBean> lPayableAgewiseDtlList) {
		this.lPayableAgewiseDtlList = lPayableAgewiseDtlList;
	}

	public List<PayableAgewiseBean> getSupplierSoaList() {
		return supplierSoaList;
	}

	public void setSupplierSoaList(List<PayableAgewiseBean> supplierSoaList) {
		this.supplierSoaList = supplierSoaList;
	}

	public List<PayableAgewiseBean> getAgeingList() {
		return ageingList;
	}

	public void setAgeingList(List<PayableAgewiseBean> ageingList) {
		this.ageingList = ageingList;
	}

}
