package com.feedertech.finance.reports.receivable.ChequeDepositCollection;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ChequeDepositCollectionResultBean extends BasicResultBean {

	private List<Object> chqDepoCollList;
	private List<ChequeDepositCollectionBean> lChqDepoReportList;
	private List<ChequeDepositCollectionBean> lChqDepoDtlReportList;
	private List payerList;
	public List<Object> getChqDepoCollList() {
		return chqDepoCollList;
	}
	public void setChqDepoCollList(List<Object> chqDepoCollList) {
		this.chqDepoCollList = chqDepoCollList;
	}
	public List<ChequeDepositCollectionBean> getlChqDepoReportList() {
		return lChqDepoReportList;
	}
	public void setlChqDepoReportList(List<ChequeDepositCollectionBean> lChqDepoReportList) {
		this.lChqDepoReportList = lChqDepoReportList;
	}
	public List<ChequeDepositCollectionBean> getlChqDepoDtlReportList() {
		return lChqDepoDtlReportList;
	}
	public void setlChqDepoDtlReportList(List<ChequeDepositCollectionBean> lChqDepoDtlReportList) {
		this.lChqDepoDtlReportList = lChqDepoDtlReportList;
	}
	public List getPayerList() {
		return payerList;
	}
	public void setPayerList(List payerList) {
		this.payerList = payerList;
	}
	
	
}
